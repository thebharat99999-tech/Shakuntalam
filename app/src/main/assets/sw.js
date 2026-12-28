/**
 * Shakuntalam Progressive Web App (PWA) Service Worker
 * Strategy: Network-First (Always fetches the latest updates when online, falls back to cache when offline)
 */
const CACHE_NAME = 'shakuntalam-pwa-live-v2030.4';
const CORE_PRECACHE_URLS = [
  '/',
  '/index.html',
  '/manifest.json',
  '/icon-192.svg',
  '/icon-512.svg'
];

// Install: Pre-cache essential shell assets and immediately activate the newest service worker
self.addEventListener('install', (event) => {
  self.skipWaiting();
  event.waitUntil(
    caches.open(CACHE_NAME).then((cache) => {
      return cache.addAll(CORE_PRECACHE_URLS).catch(() => Promise.resolve());
    })
  );
});

// Activate: Clean up any old caches and take immediate control of all open clients
self.addEventListener('activate', (event) => {
  event.waitUntil(
    caches.keys().then((cacheNames) => {
      return Promise.all(
        cacheNames
          .filter((name) => name !== CACHE_NAME)
          .map((oldCache) => caches.delete(oldCache))
      );
    }).then(() => self.clients.claim())
  );
});

// Fetch: Always fetch the latest updates from the network when online (Network-First with no-store revalidate)
self.addEventListener('fetch', (event) => {
  const { request } = event;

  // Only handle GET requests over HTTP/HTTPS
  if (request.method !== 'GET' || !request.url.startsWith('http')) {
    return;
  }

  event.respondWith(
    (async () => {
      try {
        // Always bypass stale browser HTTP cache to fetch the latest online version
        const freshRequest = new Request(request, { cache: 'no-store' });
        const networkResponse = await fetch(freshRequest);

        // If valid response received while online, update the PWA cache and return fresh response
        if (networkResponse && networkResponse.ok) {
          const cache = await caches.open(CACHE_NAME);
          cache.put(request, networkResponse.clone());
        }
        return networkResponse;
      } catch (networkError) {
        // Offline fallback: serve the most recently cached copy
        const cachedResponse = await caches.match(request);
        if (cachedResponse) {
          return cachedResponse;
        }
        if (request.mode === 'navigate') {
          const fallbackIndex = await caches.match('/index.html');
          if (fallbackIndex) {
            return fallbackIndex;
          }
        }
        throw networkError;
      }
    })()
  );
});

// Listen for instant update messages from the application
self.addEventListener('message', (event) => {
  if (event.data && (event.data.type === 'SKIP_WAITING' || event.data.type === 'FORCE_UPDATE_SYNC')) {
    self.skipWaiting();
  }
});
