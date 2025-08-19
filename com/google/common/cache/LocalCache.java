package com.google.common.cache;

import X.AnonymousClass1881;
import X.C0G4Q;
import X.C1634590sWs;
import X.C1GG8;
import X.C1GG9;
import X.C1GGB;
import X.C1GGC;
import X.C1GGD;
import X.C1GGE;
import X.C1GGF;
import X.C1GGK;
import X.C1GGR;
import X.C1GGU;
import X.C1GGV;
import X.C1GGW;
import X.C1GGX;
import X.C1GGZ;
import X.C212757187s;
import X.C212758187t;
import X.C2333521GFv;
import X.C2333531GFw;
import X.C2333541GFx;
import X.C2333651GGi;
import X.InterfaceC2333601GGd;
import X.InterfaceC2333611GGe;
import X.InterfaceC2333631GGg;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Ticker;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LocalCache;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes47.dex */
public final class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    public static final Logger w = Logger.getLogger(LocalCache.class.getName());
    public static final C2333531GFw x = new C1GG8<Object, Object>() { // from class: X.1GFw
        @Override // X.C1GG8
        public final C1GGV<Object, Object> LIZ() {
            return null;
        }

        @Override // X.C1GG8
        public final void LIZIZ(Object obj) {
        }

        @Override // X.C1GG8
        public final Object LIZJ() {
            return null;
        }

        @Override // X.C1GG8
        public final C1GG8<Object, Object> LIZLLL(ReferenceQueue<Object> referenceQueue, Object obj, C1GGV<Object, Object> c1ggv) {
            return this;
        }

        @Override // X.C1GG8
        public final Object get() {
            return null;
        }

        @Override // X.C1GG8
        public final int getWeight() {
            return 0;
        }

        @Override // X.C1GG8
        public final boolean isActive() {
            return false;
        }

        @Override // X.C1GG8
        public final boolean isLoading() {
            return false;
        }
    };
    public static final AnonymousClass1881 y = new AbstractQueue<Object>() { // from class: X.1881
        @Override // java.util.Queue
        public final boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public final Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public final Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<Object> iterator() {
            return ImmutableSet.of().iterator();
        }
    };
    public final int a;
    public final int b;
    public final Segment<K, V>[] c;
    public final int d;
    public final Equivalence<Object> e;
    public final Equivalence<Object> f;
    public final Strength g;
    public final Strength h;
    public final long i;
    public final InterfaceC2333631GGg<K, V> j;
    public final long k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final long f8176m;
    public final Queue<RemovalNotification<K, V>> n;
    public final InterfaceC2333601GGd<K, V> o;
    public final Ticker p;
    public final EntryFactory q;
    public final InterfaceC2333611GGe r;
    public final CacheLoader<? super K, V> s;

    /* renamed from: t, reason: collision with root package name */
    public C1GGZ f8177t;
    public C2333651GGi u;
    public C1GGX v;

    public static class LocalManualCache<K, V> implements Cache<K, V>, Serializable {
        public static final long serialVersionUID = 1;
        public final LocalCache<K, V> localCache;

        @Override // com.google.common.cache.Cache
        public ConcurrentMap<K, V> asMap() {
            return this.localCache;
        }

        @Override // com.google.common.cache.Cache
        public void invalidateAll() {
            this.localCache.clear();
        }

        public Object writeReplace() {
            return new ManualSerializationProxy(this.localCache);
        }

        @Override // com.google.common.cache.Cache
        public void cleanUp() {
            for (Segment<K, V> segment : this.localCache.c) {
                segment.cleanUp();
            }
        }

        @Override // com.google.common.cache.Cache
        public long size() {
            long jMax = 0;
            for (int i = 0; i < this.localCache.c.length; i++) {
                jMax += Math.max(0, r6[i].count);
            }
            return jMax;
        }

        @Override // com.google.common.cache.Cache
        public C212757187s stats() {
            C212758187t c212758187t = new C212758187t();
            c212758187t.LJI(this.localCache.r);
            for (Segment<K, V> segment : this.localCache.c) {
                c212758187t.LJI(segment.statsCounter);
            }
            return c212758187t.LIZIZ();
        }

        public LocalManualCache(LocalCache<K, V> localCache) {
            this.localCache = localCache;
        }

        @Override // com.google.common.cache.Cache
        public void putAll(Map<? extends K, ? extends V> map) {
            this.localCache.putAll(map);
        }

        public LocalManualCache(CacheBuilder<? super K, ? super V> cacheBuilder) {
            this(new LocalCache(cacheBuilder));
        }

        @Override // com.google.common.cache.Cache
        public void invalidate(Object obj) {
            Preconditions.checkNotNull(obj);
            this.localCache.remove(obj);
        }

        @Override // com.google.common.cache.Cache
        public void invalidateAll(Iterable<?> iterable) {
            LocalCache<K, V> localCache = this.localCache;
            localCache.getClass();
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                localCache.remove(it.next());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.cache.Cache
        public ImmutableMap<K, V> getAllPresent(Iterable<?> iterable) {
            LocalCache<K, V> localCache = this.localCache;
            localCache.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i = 0;
            int i2 = 0;
            for (Object obj : iterable) {
                V v = localCache.get(obj);
                if (v == null) {
                    i2++;
                } else {
                    linkedHashMap.put(obj, v);
                    i++;
                }
            }
            localCache.r.LIZ(i);
            localCache.r.LJ(i2);
            return ImmutableMap.copyOf((Map) linkedHashMap);
        }

        @Override // com.google.common.cache.Cache
        public V getIfPresent(Object obj) {
            LocalCache<K, V> localCache = this.localCache;
            localCache.getClass();
            Preconditions.checkNotNull(obj);
            int iLIZLLL = localCache.LIZLLL(obj);
            V v = localCache.LJI(iLIZLLL).get(obj, iLIZLLL);
            if (v == null) {
                localCache.r.LJ(1);
                return v;
            }
            localCache.r.LIZ(1);
            return v;
        }

        @Override // com.google.common.cache.Cache
        public void put(K k, V v) {
            this.localCache.put(k, v);
        }

        @Override // com.google.common.cache.Cache
        public V get(K k, Callable<? extends V> callable) {
            Preconditions.checkNotNull(callable);
            LocalCache<K, V> localCache = this.localCache;
            C2333541GFx c2333541GFx = new C2333541GFx(callable);
            localCache.getClass();
            Preconditions.checkNotNull(k);
            int iLIZLLL = localCache.LIZLLL(k);
            return localCache.LJI(iLIZLLL).get(k, iLIZLLL, c2333541GFx);
        }
    }

    public static class ManualSerializationProxy<K, V> extends C1GGW<K, V> implements Serializable {
        public static final long serialVersionUID = 1;
        public final int concurrencyLevel;
        public transient Cache<K, V> delegate;
        public final long expireAfterAccessNanos;
        public final long expireAfterWriteNanos;
        public final Equivalence<Object> keyEquivalence;
        public final Strength keyStrength;
        public final CacheLoader<? super K, V> loader;
        public final long maxWeight;
        public final InterfaceC2333601GGd<? super K, ? super V> removalListener;
        public final Ticker ticker;
        public final Equivalence<Object> valueEquivalence;
        public final Strength valueStrength;
        public final InterfaceC2333631GGg<K, V> weigher;

        private Object readResolve() {
            return this.delegate;
        }

        @Override // X.C1GGW, X.AnonymousClass1856
        public Cache<K, V> delegate() {
            return this.delegate;
        }

        @Override // X.C1GGW, X.AnonymousClass1856
        public /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        public CacheBuilder<K, V> recreateCacheBuilder() {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            CacheBuilder<K, V> cacheBuilder = (CacheBuilder<K, V>) CacheBuilder.newBuilder();
            Strength strength = this.keyStrength;
            Strength strength2 = cacheBuilder.LJI;
            boolean z11 = true;
            if (strength2 == null) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z, "Key strength was already set to %s", strength2);
            Preconditions.checkNotNull(strength);
            cacheBuilder.LJI = strength;
            Strength strength3 = this.valueStrength;
            Strength strength4 = cacheBuilder.LJII;
            if (strength4 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            Preconditions.checkState(z2, "Value strength was already set to %s", strength4);
            Preconditions.checkNotNull(strength3);
            cacheBuilder.LJII = strength3;
            Equivalence<Object> equivalence = this.keyEquivalence;
            Equivalence<Object> equivalence2 = cacheBuilder.LJIIJJI;
            if (equivalence2 == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            Preconditions.checkState(z3, "key equivalence was already set to %s", equivalence2);
            Preconditions.checkNotNull(equivalence);
            cacheBuilder.LJIIJJI = equivalence;
            Equivalence<Object> equivalence3 = this.valueEquivalence;
            Equivalence<Object> equivalence4 = cacheBuilder.LJIIL;
            if (equivalence4 == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            Preconditions.checkState(z4, "value equivalence was already set to %s", equivalence4);
            Preconditions.checkNotNull(equivalence3);
            cacheBuilder.LJIIL = equivalence3;
            cacheBuilder.LIZ(this.concurrencyLevel);
            cacheBuilder.LIZJ(this.removalListener);
            cacheBuilder.LIZ = false;
            long j = this.expireAfterWriteNanos;
            if (j > 0) {
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long j2 = cacheBuilder.LJIIIIZZ;
                if (j2 == -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Preconditions.checkState(z10, "expireAfterWrite was already set to %s ns", j2);
                Preconditions.checkArgument(true, "duration cannot be negative: %s %s", j, (Object) timeUnit);
                cacheBuilder.LJIIIIZZ = timeUnit.toNanos(j);
            }
            long j3 = this.expireAfterAccessNanos;
            if (j3 > 0) {
                cacheBuilder.LIZIZ(j3, TimeUnit.NANOSECONDS);
            }
            InterfaceC2333631GGg<K, V> interfaceC2333631GGg = this.weigher;
            if (interfaceC2333631GGg != CacheBuilder.OneWeigher.INSTANCE) {
                if (cacheBuilder.LJFF == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Preconditions.checkState(z5);
                if (cacheBuilder.LIZ) {
                    long j4 = cacheBuilder.LIZLLL;
                    if (j4 == -1) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    Preconditions.checkState(z9, "weigher can not be combined with maximum size", j4);
                }
                Preconditions.checkNotNull(interfaceC2333631GGg);
                cacheBuilder.LJFF = interfaceC2333631GGg;
                long j5 = this.maxWeight;
                if (j5 != -1) {
                    long j6 = cacheBuilder.LJ;
                    if (j6 == -1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Preconditions.checkState(z6, "maximum weight was already set to %s", j6);
                    long j7 = cacheBuilder.LIZLLL;
                    if (j7 == -1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    Preconditions.checkState(z7, "maximum size was already set to %s", j7);
                    cacheBuilder.LJ = j5;
                    if (j5 >= 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    Preconditions.checkArgument(z8, "maximum weight must not be negative");
                }
            } else {
                long j8 = this.maxWeight;
                if (j8 != -1) {
                    cacheBuilder.maximumSize(j8);
                }
            }
            Ticker ticker = this.ticker;
            if (ticker != null) {
                if (cacheBuilder.LJIILJJIL != null) {
                    z11 = false;
                }
                Preconditions.checkState(z11);
                Preconditions.checkNotNull(ticker);
                cacheBuilder.LJIILJJIL = ticker;
            }
            return cacheBuilder;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = (Cache<K, V>) recreateCacheBuilder().build();
        }

        public ManualSerializationProxy(LocalCache<K, V> localCache) {
            Strength strength = localCache.g;
            Strength strength2 = localCache.h;
            Equivalence<Object> equivalence = localCache.e;
            Equivalence<Object> equivalence2 = localCache.f;
            long j = localCache.l;
            long j2 = localCache.k;
            long j3 = localCache.i;
            InterfaceC2333631GGg<K, V> interfaceC2333631GGg = localCache.j;
            int i = localCache.d;
            InterfaceC2333601GGd<K, V> interfaceC2333601GGd = localCache.o;
            Ticker ticker = localCache.p;
            CacheLoader<? super K, V> cacheLoader = localCache.s;
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.expireAfterWriteNanos = j;
            this.expireAfterAccessNanos = j2;
            this.maxWeight = j3;
            this.weigher = interfaceC2333631GGg;
            this.concurrencyLevel = i;
            this.removalListener = interfaceC2333601GGd;
            this.ticker = (ticker == Ticker.systemTicker() || ticker == CacheBuilder.LJIJ) ? null : ticker;
            this.loader = cacheLoader;
        }
    }

    public static class Segment<K, V> extends ReentrantLock {
        public final Queue<C1GGV<K, V>> accessQueue;
        public volatile int count;
        public final ReferenceQueue<K> keyReferenceQueue;
        public final LocalCache<K, V> map;
        public final long maxSegmentWeight;
        public int modCount;
        public final AtomicInteger readCount = new AtomicInteger();
        public final Queue<C1GGV<K, V>> recencyQueue;
        public final InterfaceC2333611GGe statsCounter;
        public volatile AtomicReferenceArray<C1GGV<K, V>> table;
        public int threshold;
        public long totalWeight;
        public final ReferenceQueue<V> valueReferenceQueue;
        public final Queue<C1GGV<K, V>> writeQueue;

        public void postWriteCleanup() {
            runUnlockedCleanup();
        }

        public void cleanUp() {
            runLockedCleanup(this.map.p.read());
            runUnlockedCleanup();
        }

        public void clearKeyReferenceQueue() {
            while (this.keyReferenceQueue.poll() != null) {
            }
        }

        public void clearValueReferenceQueue() {
            while (this.valueReferenceQueue.poll() != null) {
            }
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                cleanUp();
            }
        }

        public void clearReferenceQueues() {
            Strength strength = this.map.g;
            Strength strength2 = Strength.STRONG;
            if (strength != strength2) {
                clearKeyReferenceQueue();
            }
            if (this.map.h != strength2) {
                clearValueReferenceQueue();
            }
        }

        public void drainRecencyQueue() {
            while (true) {
                C1GGV<K, V> c1ggvPoll = this.recencyQueue.poll();
                if (c1ggvPoll != null) {
                    if (this.accessQueue.contains(c1ggvPoll)) {
                        this.accessQueue.add(c1ggvPoll);
                    }
                } else {
                    return;
                }
            }
        }

        public void drainReferenceQueues() {
            Strength strength = this.map.g;
            Strength strength2 = Strength.STRONG;
            if (strength != strength2) {
                drainKeyReferenceQueue();
            }
            if (this.map.h != strength2) {
                drainValueReferenceQueue();
            }
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public void drainKeyReferenceQueue() {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = this.keyReferenceQueue.poll();
                if (referencePoll != null) {
                    C1GGV<K, V> c1ggv = (C1GGV) referencePoll;
                    LocalCache<K, V> localCache = this.map;
                    localCache.getClass();
                    int hash = c1ggv.getHash();
                    localCache.LJI(hash).reclaimKey(c1ggv, hash);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        public void drainValueReferenceQueue() {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = this.valueReferenceQueue.poll();
                if (referencePoll != null) {
                    C1GG8<K, V> c1gg8 = (C1GG8) referencePoll;
                    LocalCache<K, V> localCache = this.map;
                    localCache.getClass();
                    C1GGV<K, V> c1ggvLIZ = c1gg8.LIZ();
                    int hash = c1ggvLIZ.getHash();
                    localCache.LJI(hash).reclaimValue(c1ggvLIZ.getKey(), hash, c1gg8);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        public C1GGV<K, V> getNextEvictable() {
            for (C1GGV<K, V> c1ggv : this.accessQueue) {
                if (c1ggv.getValueReference().getWeight() > 0) {
                    return c1ggv;
                }
            }
            throw new AssertionError();
        }

        public void runUnlockedCleanup() {
            if (!isHeldByCurrentThread()) {
                LocalCache<K, V> localCache = this.map;
                while (true) {
                    RemovalNotification<K, V> removalNotificationPoll = localCache.n.poll();
                    if (removalNotificationPoll != null) {
                        try {
                            localCache.o.onRemoval(removalNotificationPoll);
                        } catch (Throwable th) {
                            LocalCache.w.log(Level.WARNING, "Exception thrown by removal listener", th);
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        public void expand() {
            AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.count;
            AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                C1GGV<K, V> next = atomicReferenceArray.get(i2);
                if (next != null) {
                    C1GGV<K, V> next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        C1GGV<K, V> c1ggv = next;
                        do {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                c1ggv = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        } while (next2 != null);
                        atomicReferenceArrayNewEntryArray.set(hash, c1ggv);
                        while (next != c1ggv) {
                            int hash3 = next.getHash() & length2;
                            C1GGV<K, V> c1ggvCopyEntry = copyEntry(next, atomicReferenceArrayNewEntryArray.get(hash3));
                            if (c1ggvCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, c1ggvCopyEntry);
                            } else {
                                removeCollectedEntry(next);
                                i--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayNewEntryArray;
            this.count = i;
        }

        public void clear() {
            RemovalCause removalCause;
            if (this.count != 0) {
                lock();
                try {
                    preWriteCleanup(this.map.p.read());
                    AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = this.table;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        for (C1GGV<K, V> next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            if (next.getValueReference().isActive()) {
                                K key = next.getKey();
                                V v = next.getValueReference().get();
                                if (key == null || v == null) {
                                    removalCause = RemovalCause.COLLECTED;
                                } else {
                                    removalCause = RemovalCause.EXPLICIT;
                                }
                                enqueueNotification(key, next.getHash(), v, next.getValueReference().getWeight(), removalCause);
                            }
                        }
                    }
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    clearReferenceQueues();
                    this.writeQueue.clear();
                    this.accessQueue.clear();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                    postWriteCleanup();
                }
            }
        }

        public void preWriteCleanup(long j) {
            runLockedCleanup(j);
        }

        public AtomicReferenceArray<C1GGV<K, V>> newEntryArray(int i) {
            return new AtomicReferenceArray<>(i);
        }

        public C1GGV<K, V> getFirst(int i) {
            return this.table.get(i & (r1.length() - 1));
        }

        public void initTable(AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray) {
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.threshold = length;
            if (this.map.j == CacheBuilder.OneWeigher.INSTANCE && length == this.maxSegmentWeight) {
                this.threshold = length + 1;
            }
            this.table = atomicReferenceArray;
        }

        public void runLockedCleanup(long j) {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                    expireEntries(j);
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public void tryExpireEntries(long j) {
            if (tryLock()) {
                try {
                    expireEntries(j);
                } finally {
                    unlock();
                }
            }
        }

        public void removeCollectedEntry(C1GGV<K, V> c1ggv) {
            enqueueNotification(c1ggv.getKey(), c1ggv.getHash(), c1ggv.getValueReference().get(), c1ggv.getValueReference().getWeight(), RemovalCause.COLLECTED);
            this.writeQueue.remove(c1ggv);
            this.accessQueue.remove(c1ggv);
        }

        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    long j = this.map.p.read();
                    AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i = 0; i < length; i++) {
                        for (C1GGV<K, V> next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next, j);
                            if (liveValue != null && this.map.f.equivalent(obj, liveValue)) {
                                postReadCleanup();
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        public void evictEntries(C1GGV<K, V> c1ggv) {
            if (!this.map.LIZ()) {
                return;
            }
            drainRecencyQueue();
            if (c1ggv.getValueReference().getWeight() > this.maxSegmentWeight && !removeEntry(c1ggv, c1ggv.getHash(), RemovalCause.SIZE)) {
                throw new AssertionError();
            }
            while (this.totalWeight > this.maxSegmentWeight) {
                C1GGV<K, V> nextEvictable = getNextEvictable();
                if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
            }
        }

        public void expireEntries(long j) {
            C1GGV<K, V> c1ggvPeek;
            C1GGV<K, V> c1ggvPeek2;
            drainRecencyQueue();
            do {
                c1ggvPeek = this.writeQueue.peek();
                if (c1ggvPeek == null || !this.map.LJ(c1ggvPeek, j)) {
                    do {
                        c1ggvPeek2 = this.accessQueue.peek();
                        if (c1ggvPeek2 == null || !this.map.LJ(c1ggvPeek2, j)) {
                            return;
                        }
                    } while (removeEntry(c1ggvPeek2, c1ggvPeek2.getHash(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (removeEntry(c1ggvPeek, c1ggvPeek.getHash(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        public void recordLockedRead(C1GGV<K, V> c1ggv, long j) {
            if (this.map.LIZIZ()) {
                c1ggv.setAccessTime(j);
            }
            this.accessQueue.add(c1ggv);
        }

        public void recordRead(C1GGV<K, V> c1ggv, long j) {
            if (this.map.LIZIZ()) {
                c1ggv.setAccessTime(j);
            }
            this.recencyQueue.add(c1ggv);
        }

        public C1GGV<K, V> removeEntryFromChain(C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
            int i = this.count;
            C1GGV<K, V> next = c1ggv2.getNext();
            while (c1ggv != c1ggv2) {
                C1GGV<K, V> c1ggvCopyEntry = copyEntry(c1ggv, next);
                if (c1ggvCopyEntry != null) {
                    next = c1ggvCopyEntry;
                } else {
                    removeCollectedEntry(c1ggv);
                    i--;
                }
                c1ggv = c1ggv.getNext();
            }
            this.count = i;
            return next;
        }

        public boolean containsKey(Object obj, int i) {
            try {
                boolean z = false;
                if (this.count == 0) {
                    return false;
                }
                C1GGV<K, V> liveEntry = getLiveEntry(obj, i, this.map.p.read());
                if (liveEntry == null) {
                    return false;
                }
                if (liveEntry.getValueReference().get() != null) {
                    z = true;
                }
                return z;
            } finally {
                postReadCleanup();
            }
        }

        public C1GGV<K, V> copyEntry(C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
            if (c1ggv.getKey() == null) {
                return null;
            }
            C1GG8<K, V> valueReference = c1ggv.getValueReference();
            V v = valueReference.get();
            if (v == null && valueReference.isActive()) {
                return null;
            }
            C1GGV<K, V> c1ggvCopyEntry = this.map.q.copyEntry(this, c1ggv, c1ggv2);
            c1ggvCopyEntry.setValueReference(valueReference.LIZLLL(this.valueReferenceQueue, v, c1ggvCopyEntry));
            return c1ggvCopyEntry;
        }

        public C1GGV<K, V> getEntry(Object obj, int i) {
            for (C1GGV<K, V> first = getFirst(i); first != null; first = first.getNext()) {
                if (first.getHash() == i) {
                    K key = first.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.e.equivalent(obj, key)) {
                        return first;
                    }
                }
            }
            return null;
        }

        public V getLiveValue(C1GGV<K, V> c1ggv, long j) {
            if (c1ggv.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v = c1ggv.getValueReference().get();
            if (v == null) {
                tryDrainReferenceQueues();
                return null;
            }
            if (this.map.LJ(c1ggv, j)) {
                tryExpireEntries(j);
                return null;
            }
            return v;
        }

        public boolean reclaimKey(C1GGV<K, V> c1ggv, int i) {
            lock();
            try {
                AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1GGV<K, V> c1ggv2 = atomicReferenceArray.get(length);
                for (C1GGV<K, V> next = c1ggv2; next != null; next = next.getNext()) {
                    if (next == c1ggv) {
                        this.modCount++;
                        C1GGV<K, V> c1ggvRemoveValueFromChain = removeValueFromChain(c1ggv2, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                        int i2 = this.count - 1;
                        atomicReferenceArray.set(length, c1ggvRemoveValueFromChain);
                        this.count = i2;
                        return true;
                    }
                }
                unlock();
                postWriteCleanup();
                return false;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
        
            r10 = r6.getValueReference();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
        
            if (r9 == null) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        
            r11 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        
            r12.modCount++;
            r1 = removeValueFromChain(r5, r6, r7, r14, r9, r10, r11);
            r0 = r12.count - 1;
            r3.set(r2, r1);
            r12.count = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r10.isActive() == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
        
            r11 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
        
            return r9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public V remove(java.lang.Object r13, int r14) {
            /*
                r12 = this;
                r4 = r12
                r4.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r4.map     // Catch: java.lang.Throwable -> L75
                com.google.common.base.Ticker r0 = r0.p     // Catch: java.lang.Throwable -> L75
                long r0 = r0.read()     // Catch: java.lang.Throwable -> L75
                r4.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L75
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GGV<K, V>> r3 = r4.table     // Catch: java.lang.Throwable -> L75
                int r0 = r3.length()     // Catch: java.lang.Throwable -> L75
                int r2 = r0 + (-1)
                r8 = r14
                r2 = r2 & r8
                java.lang.Object r5 = r3.get(r2)     // Catch: java.lang.Throwable -> L75
                X.1GGV r5 = (X.C1GGV) r5     // Catch: java.lang.Throwable -> L75
                r6 = r5
            L20:
                r1 = 0
                if (r6 == 0) goto L6e
                java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L75
                int r0 = r6.getHash()     // Catch: java.lang.Throwable -> L75
                if (r0 != r8) goto L62
                if (r7 == 0) goto L62
                com.google.common.cache.LocalCache<K, V> r0 = r4.map     // Catch: java.lang.Throwable -> L75
                com.google.common.base.Equivalence<java.lang.Object> r0 = r0.e     // Catch: java.lang.Throwable -> L75
                boolean r0 = r0.equivalent(r13, r7)     // Catch: java.lang.Throwable -> L75
                if (r0 == 0) goto L62
                X.1GG8 r10 = r6.getValueReference()     // Catch: java.lang.Throwable -> L75
                java.lang.Object r9 = r10.get()     // Catch: java.lang.Throwable -> L75
                if (r9 == 0) goto L59
                com.google.common.cache.RemovalCause r11 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L75
            L45:
                int r0 = r4.modCount     // Catch: java.lang.Throwable -> L75
                int r0 = r0 + 1
                r4.modCount = r0     // Catch: java.lang.Throwable -> L75
                X.1GGV r1 = r4.removeValueFromChain(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L75
                int r0 = r4.count     // Catch: java.lang.Throwable -> L75
                int r0 = r0 + (-1)
                r3.set(r2, r1)     // Catch: java.lang.Throwable -> L75
                r4.count = r0     // Catch: java.lang.Throwable -> L75
                goto L67
            L59:
                boolean r0 = r10.isActive()     // Catch: java.lang.Throwable -> L75
                if (r0 == 0) goto L6e
                com.google.common.cache.RemovalCause r11 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L75
                goto L45
            L62:
                X.1GGV r6 = r6.getNext()     // Catch: java.lang.Throwable -> L75
                goto L20
            L67:
                r4.unlock()
                r4.postWriteCleanup()
                return r9
            L6e:
                r4.unlock()
                r4.postWriteCleanup()
                return r1
            L75:
                r0 = move-exception
                r4.unlock()
                r4.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int):java.lang.Object");
        }

        /* JADX WARN: Not initialized variable reg: 2, insn: 0x003e: INVOKE (r2 I:com.google.common.cache.LocalCache$Segment) VIRTUAL call: com.google.common.cache.LocalCache.Segment.postReadCleanup():void A[MD:():void (m)] (LINE:33947710), block:B:17:0x003e */
        public V get(Object obj, int i) {
            Segment segmentPostReadCleanup;
            try {
                if (this.count != 0) {
                    long j = this.map.p.read();
                    C1GGV<K, V> liveEntry = getLiveEntry(obj, i, j);
                    if (liveEntry == null) {
                        postReadCleanup();
                        return null;
                    }
                    V v = liveEntry.getValueReference().get();
                    if (v != null) {
                        recordRead(liveEntry, j);
                        V vScheduleRefresh = scheduleRefresh(liveEntry, liveEntry.getKey(), i, v, j, this.map.s);
                        postReadCleanup();
                        return vScheduleRefresh;
                    }
                    tryDrainReferenceQueues();
                }
                postReadCleanup();
                return null;
            } catch (Throwable th) {
                segmentPostReadCleanup.postReadCleanup();
                throw th;
            }
        }

        public C1GGV<K, V> newEntry(K k, int i, C1GGV<K, V> c1ggv) {
            EntryFactory entryFactory = this.map.q;
            Preconditions.checkNotNull(k);
            return entryFactory.newEntry(this, k, i, c1ggv);
        }

        public C1GGV<K, V> getLiveEntry(Object obj, int i, long j) {
            C1GGV<K, V> entry = getEntry(obj, i);
            if (entry == null) {
                return null;
            }
            if (this.map.LJ(entry, j)) {
                tryExpireEntries(j);
                return null;
            }
            return entry;
        }

        public void recordWrite(C1GGV<K, V> c1ggv, int i, long j) {
            drainRecencyQueue();
            this.totalWeight += i;
            if (this.map.LIZIZ()) {
                c1ggv.setAccessTime(j);
            }
            if (this.map.LJFF()) {
                c1ggv.setWriteTime(j);
            }
            this.accessQueue.add(c1ggv);
            this.writeQueue.add(c1ggv);
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x006a: INVOKE (r3 I:com.google.common.cache.LocalCache$Segment) VIRTUAL call: com.google.common.cache.LocalCache.Segment.postReadCleanup():void A[MD:():void (m)] (LINE:50659434), block:B:31:0x006a */
        public V get(K k, int i, CacheLoader<? super K, V> cacheLoader) {
            Segment segmentPostReadCleanup;
            C1GGV<K, V> entry;
            Preconditions.checkNotNull(k);
            Preconditions.checkNotNull(cacheLoader);
            try {
                try {
                    if (this.count != 0 && (entry = getEntry(k, i)) != null) {
                        long j = this.map.p.read();
                        V liveValue = getLiveValue(entry, j);
                        if (liveValue != null) {
                            recordRead(entry, j);
                            this.statsCounter.LIZ(1);
                            V vScheduleRefresh = scheduleRefresh(entry, k, i, liveValue, j, cacheLoader);
                            postReadCleanup();
                            return vScheduleRefresh;
                        }
                        C1GG8<K, V> valueReference = entry.getValueReference();
                        if (valueReference.isLoading()) {
                            V vWaitForLoadingValue = waitForLoadingValue(entry, k, valueReference);
                            postReadCleanup();
                            return vWaitForLoadingValue;
                        }
                    }
                    V vLockedGetOrLoad = lockedGetOrLoad(k, i, cacheLoader);
                    postReadCleanup();
                    return vLockedGetOrLoad;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (!(cause instanceof Error)) {
                        if (cause instanceof RuntimeException) {
                            throw new UncheckedExecutionException(cause);
                        }
                        throw e;
                    }
                    throw new ExecutionError((Error) cause);
                }
            } catch (Throwable th) {
                segmentPostReadCleanup.postReadCleanup();
                throw th;
            }
        }

        public boolean removeEntry(C1GGV<K, V> c1ggv, int i, RemovalCause removalCause) {
            AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            C1GGV<K, V> c1ggv2 = atomicReferenceArray.get(length);
            for (C1GGV<K, V> next = c1ggv2; next != null; next = next.getNext()) {
                if (next == c1ggv) {
                    this.modCount++;
                    C1GGV<K, V> c1ggvRemoveValueFromChain = removeValueFromChain(c1ggv2, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), removalCause);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, c1ggvRemoveValueFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        }

        public boolean removeLoadingValue(K k, int i, C2333521GFv<K, V> c2333521GFv) {
            lock();
            try {
                AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1GGV<K, V> c1ggv = atomicReferenceArray.get(length);
                C1GGV<K, V> next = c1ggv;
                while (true) {
                    if (next == null) {
                        break;
                    }
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.e.equivalent(k, key)) {
                        if (next.getValueReference() == c2333521GFv) {
                            if (c2333521GFv.isActive()) {
                                next.setValueReference(c2333521GFv.a);
                            } else {
                                atomicReferenceArray.set(length, removeEntryFromChain(c1ggv, next));
                            }
                            return true;
                        }
                    } else {
                        next = next.getNext();
                    }
                }
                return false;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        public V waitForLoadingValue(C1GGV<K, V> c1ggv, K k, C1GG8<K, V> c1gg8) {
            if (c1gg8.isLoading()) {
                Preconditions.checkState(!Thread.holdsLock(c1ggv), "Recursive load of: %s", k);
                try {
                    V vLIZJ = c1gg8.LIZJ();
                    if (vLIZJ != null) {
                        recordRead(c1ggv, this.map.p.read());
                        return vLIZJ;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CacheLoader returned null for key ");
                    sb.append(k);
                    sb.append(".");
                    throw new CacheLoader.InvalidCacheLoadException(StringBuilderCache.release(sb));
                } finally {
                    this.statsCounter.LJ(1);
                }
            }
            throw new AssertionError();
        }

        public C2333521GFv<K, V> insertLoadingValueReference(K k, int i, boolean z) {
            lock();
            try {
                long j = this.map.p.read();
                preWriteCleanup(j);
                AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1GGV<K, V> c1ggv = (C1GGV) atomicReferenceArray.get(length);
                for (C1GGV next = c1ggv; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.e.equivalent(k, key)) {
                        C1GG8<K, V> valueReference = next.getValueReference();
                        if (!valueReference.isLoading() && (!z || j - next.getWriteTime() >= this.map.f8176m)) {
                            this.modCount++;
                            C2333521GFv<K, V> c2333521GFv = new C2333521GFv<>(valueReference);
                            next.setValueReference(c2333521GFv);
                            return c2333521GFv;
                        }
                        unlock();
                        postWriteCleanup();
                        return null;
                    }
                }
                this.modCount++;
                C2333521GFv<K, V> c2333521GFv2 = new C2333521GFv<>();
                C1GGV<K, V> c1ggvNewEntry = newEntry(k, i, c1ggv);
                c1ggvNewEntry.setValueReference(c2333521GFv2);
                atomicReferenceArray.set(length, c1ggvNewEntry);
                return c2333521GFv2;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
        
            if (r0 == false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0097, code lost:
        
            r2 = new X.C2333521GFv<>();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
        
            if (r3 != null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x009e, code lost:
        
            r3 = newEntry(r19, r20, r4);
            r3.setValueReference(r2);
            r8.set(r5, r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a9, code lost:
        
            r3.setValueReference(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
        
            if (r0 == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
        
            monitor-enter(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00b5, code lost:
        
            r1 = loadSync(r19, r20, r2, r21);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00bb, code lost:
        
            monitor-exit(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00c1, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00c5, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00c6, code lost:
        
            r18.statsCounter.LJ(1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00cb, code lost:
        
            throw r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00d0, code lost:
        
            return waitForLoadingValue(r3, r19, r9);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public V lockedGetOrLoad(K r19, int r20, com.google.common.cache.CacheLoader<? super K, V> r21) {
            /*
                r18 = this;
                r12 = r18
                r12.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r12.map     // Catch: java.lang.Throwable -> Ld1
                com.google.common.base.Ticker r0 = r0.p     // Catch: java.lang.Throwable -> Ld1
                long r0 = r0.read()     // Catch: java.lang.Throwable -> Ld1
                r12.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> Ld1
                int r2 = r12.count     // Catch: java.lang.Throwable -> Ld1
                r6 = 1
                int r10 = r2 + (-1)
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GGV<K, V>> r8 = r12.table     // Catch: java.lang.Throwable -> Ld1
                int r2 = r8.length()     // Catch: java.lang.Throwable -> Ld1
                int r2 = r2 - r6
                r14 = r20
                r5 = r14 & r2
                java.lang.Object r4 = r8.get(r5)     // Catch: java.lang.Throwable -> Ld1
                X.1GGV r4 = (X.C1GGV) r4     // Catch: java.lang.Throwable -> Ld1
                r3 = r4
            L27:
                r2 = 0
                r7 = r19
                if (r3 == 0) goto L91
                java.lang.Object r13 = r3.getKey()     // Catch: java.lang.Throwable -> Ld1
                int r9 = r3.getHash()     // Catch: java.lang.Throwable -> Ld1
                if (r9 != r14) goto L4d
                if (r13 == 0) goto L4d
                com.google.common.cache.LocalCache<K, V> r9 = r12.map     // Catch: java.lang.Throwable -> Ld1
                com.google.common.base.Equivalence<java.lang.Object> r9 = r9.e     // Catch: java.lang.Throwable -> Ld1
                boolean r9 = r9.equivalent(r7, r13)     // Catch: java.lang.Throwable -> Ld1
                if (r9 == 0) goto L4d
                X.1GG8 r9 = r3.getValueReference()     // Catch: java.lang.Throwable -> Ld1
                boolean r11 = r9.isLoading()     // Catch: java.lang.Throwable -> Ld1
                if (r11 == 0) goto L54
                goto L52
            L4d:
                X.1GGV r3 = r3.getNext()     // Catch: java.lang.Throwable -> Ld1
                goto L27
            L52:
                r0 = 0
                goto L95
            L54:
                java.lang.Object r15 = r9.get()     // Catch: java.lang.Throwable -> Ld1
                if (r15 != 0) goto L70
                int r16 = r9.getWeight()     // Catch: java.lang.Throwable -> Ld1
                com.google.common.cache.RemovalCause r17 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> Ld1
                r12.enqueueNotification(r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Ld1
            L63:
                java.util.Queue<X.1GGV<K, V>> r0 = r12.writeQueue     // Catch: java.lang.Throwable -> Ld1
                r0.remove(r3)     // Catch: java.lang.Throwable -> Ld1
                java.util.Queue<X.1GGV<K, V>> r0 = r12.accessQueue     // Catch: java.lang.Throwable -> Ld1
                r0.remove(r3)     // Catch: java.lang.Throwable -> Ld1
                r12.count = r10     // Catch: java.lang.Throwable -> Ld1
                goto L94
            L70:
                com.google.common.cache.LocalCache<K, V> r11 = r12.map     // Catch: java.lang.Throwable -> Ld1
                boolean r11 = r11.LJ(r3, r0)     // Catch: java.lang.Throwable -> Ld1
                if (r11 == 0) goto L82
                int r16 = r9.getWeight()     // Catch: java.lang.Throwable -> Ld1
                com.google.common.cache.RemovalCause r17 = com.google.common.cache.RemovalCause.EXPIRED     // Catch: java.lang.Throwable -> Ld1
                r12.enqueueNotification(r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Ld1
                goto L63
            L82:
                r12.recordLockedRead(r3, r0)     // Catch: java.lang.Throwable -> Ld1
                X.1GGe r0 = r12.statsCounter     // Catch: java.lang.Throwable -> Ld1
                r0.LIZ(r6)     // Catch: java.lang.Throwable -> Ld1
                r12.unlock()
                r12.postWriteCleanup()
                return r15
            L91:
                r0 = 1
                r9 = r2
                goto L95
            L94:
                r0 = 1
            L95:
                if (r0 == 0) goto Lac
                X.1GFv r2 = new X.1GFv     // Catch: java.lang.Throwable -> Ld1
                r2.<init>()     // Catch: java.lang.Throwable -> Ld1
                if (r3 != 0) goto La9
                X.1GGV r3 = r12.newEntry(r7, r14, r4)     // Catch: java.lang.Throwable -> Ld1
                r3.setValueReference(r2)     // Catch: java.lang.Throwable -> Ld1
                r8.set(r5, r3)     // Catch: java.lang.Throwable -> Ld1
                goto Lac
            La9:
                r3.setValueReference(r2)     // Catch: java.lang.Throwable -> Ld1
            Lac:
                r12.unlock()
                r12.postWriteCleanup()
                if (r0 == 0) goto Lcc
                monitor-enter(r3)     // Catch: java.lang.Throwable -> Lc5
                r0 = r21
                java.lang.Object r1 = r12.loadSync(r7, r14, r2, r0)     // Catch: java.lang.Throwable -> Lc2
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc2
                X.1GGe r0 = r12.statsCounter
                r0.LJ(r6)
                return r1
            Lc2:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc2
                throw r0     // Catch: java.lang.Throwable -> Lc5
            Lc5:
                r1 = move-exception
                X.1GGe r0 = r12.statsCounter
                r0.LJ(r6)
                throw r1
            Lcc:
                java.lang.Object r0 = r12.waitForLoadingValue(r3, r7, r9)
                return r0
            Ld1:
                r0 = move-exception
                r12.unlock()
                r12.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.lockedGetOrLoad(java.lang.Object, int, com.google.common.cache.CacheLoader):java.lang.Object");
        }

        public boolean reclaimValue(K k, int i, C1GG8<K, V> c1gg8) {
            lock();
            try {
                AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1GGV<K, V> c1ggv = atomicReferenceArray.get(length);
                for (C1GGV<K, V> next = c1ggv; next != null; next = next.getNext()) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.e.equivalent(k, key)) {
                        if (next.getValueReference() == c1gg8) {
                            this.modCount++;
                            C1GGV<K, V> c1ggvRemoveValueFromChain = removeValueFromChain(c1ggv, next, key, i, c1gg8.get(), c1gg8, RemovalCause.COLLECTED);
                            int i2 = this.count - 1;
                            atomicReferenceArray.set(length, c1ggvRemoveValueFromChain);
                            this.count = i2;
                            return true;
                        }
                        unlock();
                        if (!isHeldByCurrentThread()) {
                            postWriteCleanup();
                        }
                        return false;
                    }
                }
                unlock();
                if (!isHeldByCurrentThread()) {
                    postWriteCleanup();
                }
                return false;
            } finally {
                unlock();
                if (!isHeldByCurrentThread()) {
                    postWriteCleanup();
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
        
            r12 = r8.getValueReference();
            r11 = r12.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
        
            if (r14.map.f.equivalent(r17, r11) == false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
        
            r13 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            r14.modCount++;
            r1 = removeValueFromChain(r7, r8, r9, r16, r11, r12, r13);
            r0 = r14.count - 1;
            r3.set(r2, r1);
            r14.count = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
        
            if (r11 != null) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
        
            if (r12.isActive() == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
        
            r13 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
        
            if (r13 == com.google.common.cache.RemovalCause.EXPLICIT) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
        
            r4 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
        
            return r4;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean remove(java.lang.Object r15, int r16, java.lang.Object r17) {
            /*
                r14 = this;
                r6 = r14
                r6.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L86
                com.google.common.base.Ticker r0 = r0.p     // Catch: java.lang.Throwable -> L86
                long r0 = r0.read()     // Catch: java.lang.Throwable -> L86
                r6.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L86
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GGV<K, V>> r3 = r6.table     // Catch: java.lang.Throwable -> L86
                int r2 = r3.length()     // Catch: java.lang.Throwable -> L86
                r4 = 1
                int r2 = r2 - r4
                r10 = r16
                r2 = r2 & r10
                java.lang.Object r7 = r3.get(r2)     // Catch: java.lang.Throwable -> L86
                X.1GGV r7 = (X.C1GGV) r7     // Catch: java.lang.Throwable -> L86
                r8 = r7
            L21:
                r1 = 0
                if (r8 == 0) goto L7f
                java.lang.Object r9 = r8.getKey()     // Catch: java.lang.Throwable -> L86
                int r0 = r8.getHash()     // Catch: java.lang.Throwable -> L86
                if (r0 != r10) goto L70
                if (r9 == 0) goto L70
                com.google.common.cache.LocalCache<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L86
                com.google.common.base.Equivalence<java.lang.Object> r0 = r0.e     // Catch: java.lang.Throwable -> L86
                boolean r0 = r0.equivalent(r15, r9)     // Catch: java.lang.Throwable -> L86
                if (r0 == 0) goto L70
                X.1GG8 r12 = r8.getValueReference()     // Catch: java.lang.Throwable -> L86
                java.lang.Object r11 = r12.get()     // Catch: java.lang.Throwable -> L86
                com.google.common.cache.LocalCache<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L86
                com.google.common.base.Equivalence<java.lang.Object> r0 = r0.f     // Catch: java.lang.Throwable -> L86
                r5 = r17
                boolean r0 = r0.equivalent(r5, r11)     // Catch: java.lang.Throwable -> L86
                if (r0 == 0) goto L65
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L86
            L50:
                int r0 = r6.modCount     // Catch: java.lang.Throwable -> L86
                int r0 = r0 + 1
                r6.modCount = r0     // Catch: java.lang.Throwable -> L86
                X.1GGV r1 = r6.removeValueFromChain(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L86
                int r0 = r6.count     // Catch: java.lang.Throwable -> L86
                int r0 = r0 - r4
                r3.set(r2, r1)     // Catch: java.lang.Throwable -> L86
                r6.count = r0     // Catch: java.lang.Throwable -> L86
                com.google.common.cache.RemovalCause r0 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L86
                goto L75
            L65:
                if (r11 != 0) goto L7f
                boolean r0 = r12.isActive()     // Catch: java.lang.Throwable -> L86
                if (r0 == 0) goto L7f
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L86
                goto L50
            L70:
                X.1GGV r8 = r8.getNext()     // Catch: java.lang.Throwable -> L86
                goto L21
            L75:
                if (r13 == r0) goto L78
                r4 = 0
            L78:
                r6.unlock()
                r6.postWriteCleanup()
                return r4
            L7f:
                r6.unlock()
                r6.postWriteCleanup()
                return r1
            L86:
                r0 = move-exception
                r6.unlock()
                r6.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int, java.lang.Object):boolean");
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public V replace(K r21, int r22, V r23) {
            /*
                r20 = this;
                r6 = r20
                r6.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L96
                com.google.common.base.Ticker r0 = r0.p     // Catch: java.lang.Throwable -> L96
                long r0 = r0.read()     // Catch: java.lang.Throwable -> L96
                r6.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L96
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GGV<K, V>> r3 = r6.table     // Catch: java.lang.Throwable -> L96
                int r2 = r3.length()     // Catch: java.lang.Throwable -> L96
                int r2 = r2 + (-1)
                r10 = r22
                r2 = r2 & r10
                java.lang.Object r7 = r3.get(r2)     // Catch: java.lang.Throwable -> L96
                X.1GGV r7 = (X.C1GGV) r7     // Catch: java.lang.Throwable -> L96
                r8 = r7
            L22:
                r5 = 0
                if (r8 == 0) goto L8f
                java.lang.Object r9 = r8.getKey()     // Catch: java.lang.Throwable -> L96
                int r4 = r8.getHash()     // Catch: java.lang.Throwable -> L96
                if (r4 != r10) goto L63
                if (r9 == 0) goto L63
                com.google.common.cache.LocalCache<K, V> r4 = r6.map     // Catch: java.lang.Throwable -> L96
                com.google.common.base.Equivalence<java.lang.Object> r4 = r4.e     // Catch: java.lang.Throwable -> L96
                r13 = r21
                boolean r4 = r4.equivalent(r13, r9)     // Catch: java.lang.Throwable -> L96
                if (r4 == 0) goto L63
                X.1GG8 r12 = r8.getValueReference()     // Catch: java.lang.Throwable -> L96
                java.lang.Object r11 = r12.get()     // Catch: java.lang.Throwable -> L96
                if (r11 != 0) goto L68
                boolean r0 = r12.isActive()     // Catch: java.lang.Throwable -> L96
                if (r0 == 0) goto L8f
                int r0 = r6.modCount     // Catch: java.lang.Throwable -> L96
                int r0 = r0 + 1
                r6.modCount = r0     // Catch: java.lang.Throwable -> L96
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L96
                X.1GGV r1 = r6.removeValueFromChain(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L96
                int r0 = r6.count     // Catch: java.lang.Throwable -> L96
                int r0 = r0 + (-1)
                r3.set(r2, r1)     // Catch: java.lang.Throwable -> L96
                r6.count = r0     // Catch: java.lang.Throwable -> L96
                goto L8f
            L63:
                X.1GGV r8 = r8.getNext()     // Catch: java.lang.Throwable -> L96
                goto L22
            L68:
                int r2 = r6.modCount     // Catch: java.lang.Throwable -> L96
                int r2 = r2 + 1
                r6.modCount = r2     // Catch: java.lang.Throwable -> L96
                int r16 = r12.getWeight()     // Catch: java.lang.Throwable -> L96
                com.google.common.cache.RemovalCause r17 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> L96
                r12 = r6
                r14 = r10
                r15 = r11
                r12.enqueueNotification(r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L96
                r17 = r23
                r14 = r6
                r15 = r8
                r16 = r13
                r18 = r0
                r14.setValue(r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L96
                r6.evictEntries(r8)     // Catch: java.lang.Throwable -> L96
                r6.unlock()
                r6.postWriteCleanup()
                return r11
            L8f:
                r6.unlock()
                r6.postWriteCleanup()
                return r5
            L96:
                r0 = move-exception
                r6.unlock()
                r6.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object):java.lang.Object");
        }

        public V loadSync(K k, int i, C2333521GFv<K, V> c2333521GFv, CacheLoader<? super K, V> cacheLoader) {
            return getAndRecordStats(k, i, c2333521GFv, c2333521GFv.LJ(k, cacheLoader));
        }

        public ListenableFuture<V> loadAsync(final K k, final int i, final C2333521GFv<K, V> c2333521GFv, CacheLoader<? super K, V> cacheLoader) {
            final C0G4Q c0g4qLJ = c2333521GFv.LJ(k, cacheLoader);
            c0g4qLJ.LIZLLL(MoreExecutors.directExecutor(), new Runnable() { // from class: X.1GG4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.e.getAndRecordStats(k, i, c2333521GFv, c0g4qLJ);
                    } catch (Throwable th) {
                        LocalCache.w.log(Level.WARNING, "Exception thrown during refresh", th);
                        c2333521GFv.b.LJIIL(th);
                    }
                }
            });
            return c0g4qLJ;
        }

        public V refresh(K k, int i, CacheLoader<? super K, V> cacheLoader, boolean z) {
            C2333521GFv<K, V> c2333521GFvInsertLoadingValueReference = insertLoadingValueReference(k, i, z);
            if (c2333521GFvInsertLoadingValueReference == null) {
                return null;
            }
            ListenableFuture<V> listenableFutureLoadAsync = loadAsync(k, i, c2333521GFvInsertLoadingValueReference, cacheLoader);
            if (listenableFutureLoadAsync.isDone()) {
                try {
                    return (V) C1634590sWs.LIZ(listenableFutureLoadAsync);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        public void setValue(C1GGV<K, V> c1ggv, K k, V v, long j) {
            boolean z;
            C1GG8<K, V> valueReference = c1ggv.getValueReference();
            int iWeigh = this.map.j.weigh(k, v);
            if (iWeigh >= 0) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z, "Weights must be non-negative");
            c1ggv.setValueReference(this.map.h.referenceValue(this, c1ggv, v, iWeigh));
            recordWrite(c1ggv, iWeigh, j);
            valueReference.LIZIZ(v);
        }

        public Segment(LocalCache<K, V> localCache, int i, long j, InterfaceC2333611GGe interfaceC2333611GGe) {
            boolean z;
            ReferenceQueue<K> referenceQueue;
            Queue<C1GGV<K, V>> concurrentLinkedQueue;
            Queue<C1GGV<K, V>> c1ggu;
            Queue<C1GGV<K, V>> c1ggr;
            this.map = localCache;
            this.maxSegmentWeight = j;
            Preconditions.checkNotNull(interfaceC2333611GGe);
            this.statsCounter = interfaceC2333611GGe;
            initTable(newEntryArray(i));
            Strength strength = localCache.g;
            Strength strength2 = Strength.STRONG;
            if (strength != strength2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                referenceQueue = new ReferenceQueue<>();
            } else {
                referenceQueue = null;
            }
            this.keyReferenceQueue = referenceQueue;
            this.valueReferenceQueue = localCache.h != strength2 ? new ReferenceQueue<>() : null;
            if (localCache.LJIIIZ()) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
            } else {
                concurrentLinkedQueue = LocalCache.y;
            }
            this.recencyQueue = concurrentLinkedQueue;
            if (localCache.LIZJ()) {
                c1ggu = new C1GGU<>();
            } else {
                c1ggu = LocalCache.y;
            }
            this.writeQueue = c1ggu;
            if (localCache.LJIIIZ()) {
                c1ggr = new C1GGR<>();
            } else {
                c1ggr = LocalCache.y;
            }
            this.accessQueue = c1ggr;
        }

        public V getAndRecordStats(K k, int i, C2333521GFv<K, V> c2333521GFv, ListenableFuture<V> listenableFuture) throws Throwable {
            V v;
            try {
                v = (V) C1634590sWs.LIZ(listenableFuture);
                try {
                    if (v != null) {
                        this.statsCounter.LIZLLL(c2333521GFv.c.elapsed(TimeUnit.NANOSECONDS));
                        storeLoadedValue(k, i, c2333521GFv, v);
                        return v;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CacheLoader returned null for key ");
                    sb.append(k);
                    sb.append(".");
                    throw new CacheLoader.InvalidCacheLoadException(StringBuilderCache.release(sb));
                } catch (Throwable th) {
                    th = th;
                    if (v == null) {
                        this.statsCounter.LJFF(c2333521GFv.c.elapsed(TimeUnit.NANOSECONDS));
                        removeLoadingValue(k, i, c2333521GFv);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                v = null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00d3, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public V put(K r20, int r21, V r22, boolean r23) {
            /*
                r19 = this;
                r8 = r19
                r8.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r8.map     // Catch: java.lang.Throwable -> Ld4
                com.google.common.base.Ticker r0 = r0.p     // Catch: java.lang.Throwable -> Ld4
                long r0 = r0.read()     // Catch: java.lang.Throwable -> Ld4
                r8.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> Ld4
                int r2 = r8.count     // Catch: java.lang.Throwable -> Ld4
                int r3 = r2 + 1
                int r2 = r8.threshold     // Catch: java.lang.Throwable -> Ld4
                if (r3 <= r2) goto L1b
                r8.expand()     // Catch: java.lang.Throwable -> Ld4
            L1b:
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GGV<K, V>> r4 = r8.table     // Catch: java.lang.Throwable -> Ld4
                int r2 = r4.length()     // Catch: java.lang.Throwable -> Ld4
                int r2 = r2 + (-1)
                r10 = r21
                r3 = r10 & r2
                java.lang.Object r5 = r4.get(r3)     // Catch: java.lang.Throwable -> Ld4
                X.1GGV r5 = (X.C1GGV) r5     // Catch: java.lang.Throwable -> Ld4
                r14 = r5
            L2e:
                r7 = 0
                r16 = r22
                r9 = r20
                if (r14 == 0) goto Lb0
                java.lang.Object r6 = r14.getKey()     // Catch: java.lang.Throwable -> Ld4
                int r2 = r14.getHash()     // Catch: java.lang.Throwable -> Ld4
                if (r2 != r10) goto L85
                if (r6 == 0) goto L85
                com.google.common.cache.LocalCache<K, V> r2 = r8.map     // Catch: java.lang.Throwable -> Ld4
                com.google.common.base.Equivalence<java.lang.Object> r2 = r2.e     // Catch: java.lang.Throwable -> Ld4
                boolean r2 = r2.equivalent(r9, r6)     // Catch: java.lang.Throwable -> Ld4
                if (r2 == 0) goto L85
                X.1GG8 r3 = r14.getValueReference()     // Catch: java.lang.Throwable -> Ld4
                java.lang.Object r11 = r3.get()     // Catch: java.lang.Throwable -> Ld4
                if (r11 != 0) goto L8a
                int r2 = r8.modCount     // Catch: java.lang.Throwable -> Ld4
                int r2 = r2 + 1
                r8.modCount = r2     // Catch: java.lang.Throwable -> Ld4
                boolean r2 = r3.isActive()     // Catch: java.lang.Throwable -> Ld4
                if (r2 == 0) goto L79
                int r12 = r3.getWeight()     // Catch: java.lang.Throwable -> Ld4
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> Ld4
                r8.enqueueNotification(r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Ld4
                r13 = r8
                r15 = r9
                r17 = r0
                r13.setValue(r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Ld4
                int r0 = r8.count     // Catch: java.lang.Throwable -> Ld4
            L73:
                r8.count = r0     // Catch: java.lang.Throwable -> Ld4
                r8.evictEntries(r14)     // Catch: java.lang.Throwable -> Ld4
                goto Lcd
            L79:
                r13 = r8
                r15 = r9
                r17 = r0
                r13.setValue(r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Ld4
                int r0 = r8.count     // Catch: java.lang.Throwable -> Ld4
                int r0 = r0 + 1
                goto L73
            L85:
                X.1GGV r14 = r14.getNext()     // Catch: java.lang.Throwable -> Ld4
                goto L2e
            L8a:
                if (r23 == 0) goto L90
                r8.recordLockedRead(r14, r0)     // Catch: java.lang.Throwable -> Ld4
                goto La9
            L90:
                int r2 = r8.modCount     // Catch: java.lang.Throwable -> Ld4
                int r2 = r2 + 1
                r8.modCount = r2     // Catch: java.lang.Throwable -> Ld4
                int r12 = r3.getWeight()     // Catch: java.lang.Throwable -> Ld4
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> Ld4
                r8.enqueueNotification(r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Ld4
                r13 = r8
                r15 = r9
                r17 = r0
                r13.setValue(r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Ld4
                r8.evictEntries(r14)     // Catch: java.lang.Throwable -> Ld4
            La9:
                r8.unlock()
                r8.postWriteCleanup()
                return r11
            Lb0:
                int r2 = r8.modCount     // Catch: java.lang.Throwable -> Ld4
                int r2 = r2 + 1
                r8.modCount = r2     // Catch: java.lang.Throwable -> Ld4
                X.1GGV r14 = r8.newEntry(r9, r10, r5)     // Catch: java.lang.Throwable -> Ld4
                r13 = r8
                r15 = r9
                r17 = r0
                r13.setValue(r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Ld4
                r4.set(r3, r14)     // Catch: java.lang.Throwable -> Ld4
                int r0 = r8.count     // Catch: java.lang.Throwable -> Ld4
                int r0 = r0 + 1
                r8.count = r0     // Catch: java.lang.Throwable -> Ld4
                r8.evictEntries(r14)     // Catch: java.lang.Throwable -> Ld4
            Lcd:
                r8.unlock()
                r8.postWriteCleanup()
                return r7
            Ld4:
                r0 = move-exception
                r8.unlock()
                r8.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.put(java.lang.Object, int, java.lang.Object, boolean):java.lang.Object");
        }

        public boolean storeLoadedValue(K k, int i, C2333521GFv<K, V> c2333521GFv, V v) {
            RemovalCause removalCause;
            Segment<K, V> segment = this;
            segment.lock();
            try {
                long j = segment.map.p.read();
                segment.preWriteCleanup(j);
                int i2 = segment.count + 1;
                if (i2 > segment.threshold) {
                    segment.expand();
                    i2 = segment.count + 1;
                }
                AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = segment.table;
                int length = i & (atomicReferenceArray.length() - 1);
                C1GGV<K, V> c1ggv = atomicReferenceArray.get(length);
                C1GGV<K, V> next = c1ggv;
                while (true) {
                    if (next != null) {
                        K key = next.getKey();
                        if (next.getHash() == i && key != null && segment.map.e.equivalent(k, key)) {
                            C1GG8<K, V> valueReference = next.getValueReference();
                            V v2 = valueReference.get();
                            if (c2333521GFv == valueReference || (v2 == null && valueReference != LocalCache.x)) {
                                segment.modCount++;
                                if (c2333521GFv.isActive()) {
                                    if (v2 == null) {
                                        removalCause = RemovalCause.COLLECTED;
                                    } else {
                                        removalCause = RemovalCause.REPLACED;
                                    }
                                    segment.enqueueNotification(k, i, v2, c2333521GFv.getWeight(), removalCause);
                                    i2--;
                                }
                                segment = segment;
                                segment.setValue(next, k, v, j);
                                segment.count = i2;
                                segment.evictEntries(next);
                            } else {
                                segment.enqueueNotification(k, i, v, 0, RemovalCause.REPLACED);
                                return false;
                            }
                        } else {
                            next = next.getNext();
                        }
                    } else {
                        segment.modCount++;
                        C1GGV<K, V> c1ggvNewEntry = segment.newEntry(k, i, c1ggv);
                        segment.setValue(c1ggvNewEntry, k, v, j);
                        atomicReferenceArray.set(length, c1ggvNewEntry);
                        segment.count = i2;
                        segment.evictEntries(c1ggvNewEntry);
                        break;
                    }
                }
                return true;
            } finally {
                segment.unlock();
                segment.postWriteCleanup();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00a2, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean replace(K r20, int r21, V r22, V r23) {
            /*
                r19 = this;
                r7 = r19
                r7.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r7.map     // Catch: java.lang.Throwable -> La3
                com.google.common.base.Ticker r0 = r0.p     // Catch: java.lang.Throwable -> La3
                long r0 = r0.read()     // Catch: java.lang.Throwable -> La3
                r7.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> La3
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GGV<K, V>> r3 = r7.table     // Catch: java.lang.Throwable -> La3
                int r2 = r3.length()     // Catch: java.lang.Throwable -> La3
                r6 = 1
                int r2 = r2 - r6
                r11 = r21
                r2 = r2 & r11
                java.lang.Object r8 = r3.get(r2)     // Catch: java.lang.Throwable -> La3
                X.1GGV r8 = (X.C1GGV) r8     // Catch: java.lang.Throwable -> La3
                r9 = r8
            L22:
                r5 = 0
                if (r9 == 0) goto L9c
                java.lang.Object r10 = r9.getKey()     // Catch: java.lang.Throwable -> La3
                int r4 = r9.getHash()     // Catch: java.lang.Throwable -> La3
                if (r4 != r11) goto L62
                if (r10 == 0) goto L62
                com.google.common.cache.LocalCache<K, V> r4 = r7.map     // Catch: java.lang.Throwable -> La3
                com.google.common.base.Equivalence<java.lang.Object> r4 = r4.e     // Catch: java.lang.Throwable -> La3
                r14 = r20
                boolean r4 = r4.equivalent(r14, r10)     // Catch: java.lang.Throwable -> La3
                if (r4 == 0) goto L62
                X.1GG8 r13 = r9.getValueReference()     // Catch: java.lang.Throwable -> La3
                java.lang.Object r12 = r13.get()     // Catch: java.lang.Throwable -> La3
                if (r12 != 0) goto L67
                boolean r0 = r13.isActive()     // Catch: java.lang.Throwable -> La3
                if (r0 == 0) goto L9c
                int r0 = r7.modCount     // Catch: java.lang.Throwable -> La3
                int r0 = r0 + 1
                r7.modCount = r0     // Catch: java.lang.Throwable -> La3
                com.google.common.cache.RemovalCause r14 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> La3
                X.1GGV r1 = r7.removeValueFromChain(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> La3
                int r0 = r7.count     // Catch: java.lang.Throwable -> La3
                int r0 = r0 - r6
                r3.set(r2, r1)     // Catch: java.lang.Throwable -> La3
                r7.count = r0     // Catch: java.lang.Throwable -> La3
                goto L9c
            L62:
                X.1GGV r9 = r9.getNext()     // Catch: java.lang.Throwable -> La3
                goto L22
            L67:
                com.google.common.cache.LocalCache<K, V> r2 = r7.map     // Catch: java.lang.Throwable -> La3
                com.google.common.base.Equivalence<java.lang.Object> r2 = r2.f     // Catch: java.lang.Throwable -> La3
                r3 = r22
                boolean r2 = r2.equivalent(r3, r12)     // Catch: java.lang.Throwable -> La3
                if (r2 == 0) goto L99
                int r2 = r7.modCount     // Catch: java.lang.Throwable -> La3
                int r2 = r2 + 1
                r7.modCount = r2     // Catch: java.lang.Throwable -> La3
                int r17 = r13.getWeight()     // Catch: java.lang.Throwable -> La3
                com.google.common.cache.RemovalCause r18 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> La3
                r13 = r7
                r15 = r11
                r16 = r12
                r13.enqueueNotification(r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> La3
                r11 = r23
                r8 = r7
                r9 = r9
                r10 = r14
                r12 = r0
                r8.setValue(r9, r10, r11, r12)     // Catch: java.lang.Throwable -> La3
                r7.evictEntries(r9)     // Catch: java.lang.Throwable -> La3
                r7.unlock()
                r7.postWriteCleanup()
                return r6
            L99:
                r7.recordLockedRead(r9, r0)     // Catch: java.lang.Throwable -> La3
            L9c:
                r7.unlock()
                r7.postWriteCleanup()
                return r5
            La3:
                r0 = move-exception
                r7.unlock()
                r7.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
        }

        public void enqueueNotification(K k, int i, V v, int i2, RemovalCause removalCause) {
            this.totalWeight -= i2;
            if (removalCause.wasEvicted()) {
                this.statsCounter.LIZJ();
            }
            if (this.map.n != LocalCache.y) {
                this.map.n.offer(RemovalNotification.create(k, v, removalCause));
            }
        }

        public V scheduleRefresh(C1GGV<K, V> c1ggv, K k, int i, V v, long j, CacheLoader<? super K, V> cacheLoader) {
            V vRefresh;
            if (this.map.f8176m > 0 && j - c1ggv.getWriteTime() > this.map.f8176m && !c1ggv.getValueReference().isLoading() && (vRefresh = refresh(k, i, cacheLoader, true)) != null) {
                return vRefresh;
            }
            return v;
        }

        public C1GGV<K, V> removeValueFromChain(C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2, K k, int i, V v, C1GG8<K, V> c1gg8, RemovalCause removalCause) {
            enqueueNotification(k, i, v, c1gg8.getWeight(), removalCause);
            this.writeQueue.remove(c1ggv2);
            this.accessQueue.remove(c1ggv2);
            if (c1gg8.isLoading()) {
                c1gg8.LIZIZ(null);
                return c1ggv;
            }
            return removeEntryFromChain(c1ggv, c1ggv2);
        }
    }

    /* loaded from: classes39.dex */
    public final class d0 implements Map.Entry<K, V> {
        public final K a;
        public V b;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append("=");
            sb.append(this.b);
            return StringBuilderCache.release(sb);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            V v2 = (V) LocalCache.this.put(this.a, v);
            this.b = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (!this.a.equals(entry.getKey()) || !this.b.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        public d0(K k, V v) {
            this.a = k;
            this.b = v;
        }
    }

    public abstract class c<T> extends AbstractSet<T> {
        public final ConcurrentMap<?, ?> a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final Object[] toArray() {
            return LocalCache.LJIIIIZZ(this).toArray();
        }

        public c(ConcurrentMap concurrentMap) {
            this.a = concurrentMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.LJIIIIZZ(this).toArray(eArr);
        }
    }

    public abstract class h<T> implements Iterator<T> {
        public int a;
        public int b = -1;
        public Segment<K, V> c;
        public AtomicReferenceArray<C1GGV<K, V>> d;
        public C1GGV<K, V> e;
        public LocalCache<K, V>.d0 f;
        public LocalCache<K, V>.d0 g;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f != null) {
                return true;
            }
            return false;
        }

        public final LocalCache<K, V>.d0 LIZJ() {
            LocalCache<K, V>.d0 d0Var = this.f;
            if (d0Var != null) {
                this.g = d0Var;
                LIZ();
                return this.g;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            boolean z;
            if (this.g != null) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z);
            LocalCache.this.remove(this.g.a);
            this.g = null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0000, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LIZLLL() {
            /*
                r3 = this;
            L0:
                int r2 = r3.b
                r0 = 0
                if (r2 < 0) goto L32
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GGV<K, V>> r1 = r3.d
                int r0 = r2 + (-1)
                r3.b = r0
                java.lang.Object r0 = r1.get(r2)
                X.1GGV r0 = (X.C1GGV) r0
                r3.e = r0
                if (r0 == 0) goto L0
                boolean r0 = r3.LIZIZ(r0)
                r1 = 1
                if (r0 != 0) goto L31
                X.1GGV<K, V> r0 = r3.e
                if (r0 == 0) goto L0
            L20:
                X.1GGV r0 = r0.getNext()
                r3.e = r0
                if (r0 == 0) goto L0
                boolean r0 = r3.LIZIZ(r0)
                if (r0 != 0) goto L31
                X.1GGV<K, V> r0 = r3.e
                goto L20
            L31:
                return r1
            L32:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.h.LIZLLL():boolean");
        }

        public final void LIZ() {
            this.f = null;
            C1GGV<K, V> c1ggv = this.e;
            if (c1ggv != null) {
                while (true) {
                    C1GGV<K, V> next = c1ggv.getNext();
                    this.e = next;
                    if (next == null) {
                        break;
                    } else if (LIZIZ(next)) {
                        return;
                    } else {
                        c1ggv = this.e;
                    }
                }
            }
            if (LIZLLL()) {
                return;
            }
            while (true) {
                int i = this.a;
                if (i >= 0) {
                    Segment<K, V>[] segmentArr = LocalCache.this.c;
                    this.a = i - 1;
                    Segment<K, V> segment = segmentArr[i];
                    this.c = segment;
                    if (segment.count != 0) {
                        this.d = this.c.table;
                        this.b = r0.length() - 1;
                        if (LIZLLL()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        public h() {
            this.a = LocalCache.this.c.length - 1;
            LIZ();
        }

        public final boolean LIZIZ(C1GGV<K, V> c1ggv) {
            V v;
            try {
                long j = LocalCache.this.p.read();
                K key = c1ggv.getKey();
                LocalCache localCache = LocalCache.this;
                localCache.getClass();
                if (c1ggv.getKey() != null && (v = c1ggv.getValueReference().get()) != null && !localCache.LJ(c1ggv, j)) {
                    this.f = new d0(key, v);
                    this.c.postReadCleanup();
                    return true;
                }
                this.c.postReadCleanup();
                return false;
            } catch (Throwable th) {
                this.c.postReadCleanup();
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NullEntry implements C1GGV<Object, Object> {
        public static final /* synthetic */ NullEntry[] $VALUES;
        public static final NullEntry INSTANCE;

        @Override // X.C1GGV
        public long getAccessTime() {
            return 0L;
        }

        @Override // X.C1GGV
        public int getHash() {
            return 0;
        }

        @Override // X.C1GGV
        public Object getKey() {
            return null;
        }

        @Override // X.C1GGV
        public C1GGV<Object, Object> getNext() {
            return null;
        }

        @Override // X.C1GGV
        public C1GGV<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // X.C1GGV
        public C1GGV<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // X.C1GGV
        public C1GGV<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // X.C1GGV
        public C1GGV<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // X.C1GGV
        public C1GG8<Object, Object> getValueReference() {
            return null;
        }

        @Override // X.C1GGV
        public long getWriteTime() {
            return 0L;
        }

        @Override // X.C1GGV
        public void setAccessTime(long j) {
        }

        @Override // X.C1GGV
        public void setNextInAccessQueue(C1GGV<Object, Object> c1ggv) {
        }

        @Override // X.C1GGV
        public void setNextInWriteQueue(C1GGV<Object, Object> c1ggv) {
        }

        @Override // X.C1GGV
        public void setPreviousInAccessQueue(C1GGV<Object, Object> c1ggv) {
        }

        @Override // X.C1GGV
        public void setPreviousInWriteQueue(C1GGV<Object, Object> c1ggv) {
        }

        @Override // X.C1GGV
        public void setValueReference(C1GG8<Object, Object> c1gg8) {
        }

        @Override // X.C1GGV
        public void setWriteTime(long j) {
        }

        static {
            NullEntry nullEntry = new NullEntry();
            INSTANCE = nullEntry;
            $VALUES = new NullEntry[]{nullEntry};
        }

        public static NullEntry[] values() {
            return (NullEntry[]) $VALUES.clone();
        }

        public static NullEntry valueOf(String str) {
            return (NullEntry) Enum.valueOf(NullEntry.class, str);
        }
    }

    public final boolean LIZ() {
        if (this.i >= 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.k > 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.l > 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        if (!LIZIZ() && !LIZ()) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (Segment<K, V> segment : this.c) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        C1GGX c1ggx = this.v;
        if (c1ggx == null) {
            LocalCache<K, V>.c<Map.Entry<K, V>> cVar = new LocalCache<K, V>.c<Map.Entry<K, V>>(this) { // from class: X.1GGX
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public final Iterator<Map.Entry<K, V>> iterator() {
                    final LocalCache localCache = this.b;
                    return new LocalCache<K, V>.h<Map.Entry<K, V>>(localCache) { // from class: X.1GGa
                        @Override // java.util.Iterator
                        public final Object next() {
                            return LIZJ();
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean remove(Object obj) {
                    Map.Entry entry;
                    Object key;
                    if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || !this.b.remove(key, entry.getValue())) {
                        return false;
                    }
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean contains(Object obj) {
                    Map.Entry entry;
                    Object key;
                    Object obj2;
                    if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = this.b.get(key)) == null || !this.b.f.equivalent(entry.getValue(), obj2)) {
                        return false;
                    }
                    return true;
                }
            };
            this.v = cVar;
            return cVar;
        }
        return c1ggx;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        C1GGZ c1ggz = this.f8177t;
        if (c1ggz == null) {
            LocalCache<K, V>.c<K> cVar = new LocalCache<K, V>.c<K>(this) { // from class: X.1GGZ
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public final Iterator<K> iterator() {
                    final LocalCache localCache = this.b;
                    return new LocalCache<K, V>.h<K>(localCache) { // from class: X.1GGb
                        @Override // java.util.Iterator
                        public final K next() {
                            return LIZJ().a;
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean contains(Object obj) {
                    return this.a.containsKey(obj);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean remove(Object obj) {
                    if (this.a.remove(obj) != null) {
                        return true;
                    }
                    return false;
                }
            };
            this.f8177t = cVar;
            return cVar;
        }
        return c1ggz;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        C2333651GGi c2333651GGi = this.u;
        if (c2333651GGi == null) {
            AbstractCollection<V> abstractCollection = new AbstractCollection<V>(this) { // from class: X.1GGi
                public final ConcurrentMap<?, ?> a;

                @Override // java.util.AbstractCollection, java.util.Collection
                public final void clear() {
                    this.a.clear();
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final boolean isEmpty() {
                    return this.a.isEmpty();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
                public final Iterator<V> iterator() {
                    return new LocalCache<K, V>.h<V>(this.b) { // from class: X.1GGc
                        @Override // java.util.Iterator
                        public final V next() {
                            return LIZJ().b;
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final int size() {
                    return this.a.size();
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final Object[] toArray() {
                    return LocalCache.LJIIIIZZ(this).toArray();
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final boolean contains(Object obj) {
                    return this.a.containsValue(obj);
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final <E> E[] toArray(E[] eArr) {
                    return (E[]) LocalCache.LJIIIIZZ(this).toArray(eArr);
                }

                {
                    this.a = this;
                }
            };
            this.u = abstractCollection;
            return abstractCollection;
        }
        return c2333651GGi;
    }

    public final boolean LJFF() {
        if (LIZJ() || this.f8176m > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long jMax = 0;
        for (int i = 0; i < this.c.length; i++) {
            jMax += Math.max(0, r6[i].count);
        }
        return Ints.LIZ(jMax);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        Segment<K, V>[] segmentArr = this.c;
        long j = 0;
        for (int i = 0; i < segmentArr.length; i++) {
            if (segmentArr[i].count != 0) {
                return false;
            }
            j += segmentArr[i].modCount;
        }
        if (j != 0) {
            for (int i2 = 0; i2 < segmentArr.length; i2++) {
                if (segmentArr[i2].count != 0) {
                    return false;
                }
                j -= segmentArr[i2].modCount;
            }
            if (j != 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final Segment<K, V> LJI(int i) {
        return this.c[(i >>> this.b) & this.a];
    }

    public static <E> ArrayList<E> LJIIIIZZ(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        Iterators.LIZ(arrayList, collection.iterator());
        return arrayList;
    }

    public final int LIZLLL(Object obj) {
        int iHash = this.e.hash(obj);
        int i = iHash + ((iHash << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = i4 + (i4 << 2) + (i4 << 14);
        return i5 ^ (i5 >>> 16);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iLIZLLL = LIZLLL(obj);
        return LJI(iLIZLLL).containsKey(obj, iLIZLLL);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iLIZLLL = LIZLLL(obj);
        return LJI(iLIZLLL).get(obj, iLIZLLL);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iLIZLLL = LIZLLL(obj);
        return LJI(iLIZLLL).remove(obj, iLIZLLL);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        long j = this.p.read();
        Segment<K, V>[] segmentArr = this.c;
        long j2 = -1;
        int i = 0;
        do {
            long j3 = 0;
            for (Segment<K, V> segment : segmentArr) {
                AtomicReferenceArray<C1GGV<K, V>> atomicReferenceArray = segment.table;
                for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                    for (C1GGV<K, V> next = atomicReferenceArray.get(i2); next != null; next = next.getNext()) {
                        V liveValue = segment.getLiveValue(next, j);
                        if (liveValue != null && this.f.equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
                j3 += segment.modCount;
            }
            if (j3 == j2) {
                return false;
            }
            i++;
            j2 = j3;
        } while (i < 3);
        return false;
    }

    public LocalCache(CacheBuilder cacheBuilder) {
        long j;
        Queue<RemovalNotification<K, V>> concurrentLinkedQueue;
        boolean z;
        boolean z2;
        boolean z3;
        int i = cacheBuilder.LIZJ;
        this.d = Math.min(i == -1 ? 4 : i, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        Strength strength = cacheBuilder.LJI;
        Strength strength2 = Strength.STRONG;
        Strength strength3 = (Strength) MoreObjects.firstNonNull(strength, strength2);
        this.g = strength3;
        this.h = (Strength) MoreObjects.firstNonNull(cacheBuilder.LJII, strength2);
        this.e = (Equivalence) MoreObjects.firstNonNull(cacheBuilder.LJIIJJI, ((Strength) MoreObjects.firstNonNull(cacheBuilder.LJI, strength2)).defaultEquivalence());
        this.f = (Equivalence) MoreObjects.firstNonNull(cacheBuilder.LJIIL, ((Strength) MoreObjects.firstNonNull(cacheBuilder.LJII, strength2)).defaultEquivalence());
        if (cacheBuilder.LJIIIIZZ != 0 && cacheBuilder.LJIIIZ != 0) {
            if (cacheBuilder.LJFF == null) {
                j = cacheBuilder.LIZLLL;
            } else {
                j = cacheBuilder.LJ;
            }
        } else {
            j = 0;
        }
        this.i = j;
        InterfaceC2333631GGg<? super K, ? super V> interfaceC2333631GGg = cacheBuilder.LJFF;
        CacheBuilder.OneWeigher oneWeigher = CacheBuilder.OneWeigher.INSTANCE;
        InterfaceC2333631GGg<K, V> interfaceC2333631GGg2 = (InterfaceC2333631GGg) MoreObjects.firstNonNull(interfaceC2333631GGg, oneWeigher);
        this.j = interfaceC2333631GGg2;
        long j2 = cacheBuilder.LJIIIZ;
        this.k = j2 == -1 ? 0L : j2;
        long j3 = cacheBuilder.LJIIIIZZ;
        this.l = j3 == -1 ? 0L : j3;
        long j4 = cacheBuilder.LJIIJ;
        this.f8176m = j4 != -1 ? j4 : 0L;
        InterfaceC2333601GGd<? super K, ? super V> interfaceC2333601GGd = cacheBuilder.LJIILIIL;
        CacheBuilder.NullListener nullListener = CacheBuilder.NullListener.INSTANCE;
        InterfaceC2333601GGd<K, V> interfaceC2333601GGd2 = (InterfaceC2333601GGd) MoreObjects.firstNonNull(interfaceC2333601GGd, nullListener);
        this.o = interfaceC2333601GGd2;
        if (interfaceC2333601GGd2 == nullListener) {
            concurrentLinkedQueue = y;
        } else {
            concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        }
        this.n = concurrentLinkedQueue;
        int i2 = 1;
        if (!LJFF() && !LIZIZ()) {
            z = false;
        } else {
            z = true;
        }
        Ticker tickerSystemTicker = cacheBuilder.LJIILJJIL;
        if (tickerSystemTicker == null) {
            if (z) {
                tickerSystemTicker = Ticker.systemTicker();
            } else {
                tickerSystemTicker = CacheBuilder.LJIJ;
            }
        }
        this.p = tickerSystemTicker;
        if (!LJIIIZ() && !LIZIZ()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!LIZJ() && !LJFF()) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.q = EntryFactory.getFactory(strength3, z2, z3);
        this.r = cacheBuilder.LJIILL.get();
        this.s = null;
        int i3 = cacheBuilder.LIZIZ;
        int iMin = Math.min(i3 == -1 ? 16 : i3, 1073741824);
        if (LIZ() && interfaceC2333631GGg2 == oneWeigher) {
            iMin = Math.min(iMin, (int) j);
        }
        int i4 = 0;
        int i5 = 1;
        while (i5 < this.d && (!LIZ() || i5 * 20 <= this.i)) {
            i4++;
            i5 <<= 1;
        }
        this.b = 32 - i4;
        this.a = i5 - 1;
        this.c = new Segment[i5];
        int i6 = iMin / i5;
        while (i2 < (i6 * i5 < iMin ? i6 + 1 : i6)) {
            i2 <<= 1;
        }
        if (LIZ()) {
            long j5 = this.i;
            long j6 = i5;
            long j7 = (j5 / j6) + 1;
            long j8 = j5 % j6;
            int i7 = 0;
            while (true) {
                Segment<K, V>[] segmentArr = this.c;
                if (i7 < segmentArr.length) {
                    if (i7 == j8) {
                        j7--;
                    }
                    segmentArr[i7] = new Segment<>(this, i2, j7, cacheBuilder.LJIILL.get());
                    i7++;
                } else {
                    return;
                }
            }
        } else {
            int i8 = 0;
            while (true) {
                Segment<K, V>[] segmentArr2 = this.c;
                if (i8 < segmentArr2.length) {
                    segmentArr2[i8] = new Segment<>(this, i2, -1L, cacheBuilder.LJIILL.get());
                    i8++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        if (v2 != null) {
            return v2;
        }
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        Preconditions.checkNotNull(k);
        Preconditions.checkNotNull(v);
        int iLIZLLL = LIZLLL(k);
        return LJI(iLIZLLL).put(k, iLIZLLL, v, false);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V putIfAbsent(K k, V v) {
        Preconditions.checkNotNull(k);
        Preconditions.checkNotNull(v);
        int iLIZLLL = LIZLLL(k);
        return LJI(iLIZLLL).put(k, iLIZLLL, v, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            int iLIZLLL = LIZLLL(obj);
            return LJI(iLIZLLL).remove(obj, iLIZLLL, obj2);
        }
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V replace(K k, V v) {
        Preconditions.checkNotNull(k);
        Preconditions.checkNotNull(v);
        int iLIZLLL = LIZLLL(k);
        return LJI(iLIZLLL).replace(k, iLIZLLL, v);
    }

    public enum EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> newEntry(Segment<K, V> segment, K k, int i, C1GGV<K, V> c1ggv) {
                return new C1GGK(k, i, c1ggv);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> copyEntry(Segment<K, V> segment, C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
                C1GGV<K, V> c1ggvCopyEntry = super.copyEntry(segment, c1ggv, c1ggv2);
                copyAccessEntry(c1ggv, c1ggvCopyEntry);
                return c1ggvCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GGV<K, V> c1ggv) {
                return new C1GGK<K, V>(k, i, c1ggv) { // from class: X.1GGL
                    public volatile long e = Long.MAX_VALUE;
                    public C1GGV<K, V> f;
                    public C1GGV<K, V> g;

                    @Override // X.C1GGJ, X.C1GGV
                    public final long getAccessTime() {
                        return this.e;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final C1GGV<K, V> getNextInAccessQueue() {
                        return this.f;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final C1GGV<K, V> getPreviousInAccessQueue() {
                        return this.g;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setAccessTime(long j) {
                        this.e = j;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setNextInAccessQueue(C1GGV<K, V> c1ggv2) {
                        this.f = c1ggv2;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setPreviousInAccessQueue(C1GGV<K, V> c1ggv2) {
                        this.g = c1ggv2;
                    }

                    {
                        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                        this.f = nullEntry;
                        this.g = nullEntry;
                    }
                };
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> copyEntry(Segment<K, V> segment, C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
                C1GGV<K, V> c1ggvCopyEntry = super.copyEntry(segment, c1ggv, c1ggv2);
                copyWriteEntry(c1ggv, c1ggvCopyEntry);
                return c1ggvCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GGV<K, V> c1ggv) {
                return new C1GGK<K, V>(k, i, c1ggv) { // from class: X.1GGN
                    public volatile long e = Long.MAX_VALUE;
                    public C1GGV<K, V> f;
                    public C1GGV<K, V> g;

                    @Override // X.C1GGJ, X.C1GGV
                    public final C1GGV<K, V> getNextInWriteQueue() {
                        return this.f;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final C1GGV<K, V> getPreviousInWriteQueue() {
                        return this.g;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final long getWriteTime() {
                        return this.e;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setNextInWriteQueue(C1GGV<K, V> c1ggv2) {
                        this.f = c1ggv2;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setPreviousInWriteQueue(C1GGV<K, V> c1ggv2) {
                        this.g = c1ggv2;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setWriteTime(long j) {
                        this.e = j;
                    }

                    {
                        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                        this.f = nullEntry;
                        this.g = nullEntry;
                    }
                };
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> copyEntry(Segment<K, V> segment, C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
                C1GGV<K, V> c1ggvCopyEntry = super.copyEntry(segment, c1ggv, c1ggv2);
                copyAccessEntry(c1ggv, c1ggvCopyEntry);
                copyWriteEntry(c1ggv, c1ggvCopyEntry);
                return c1ggvCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GGV<K, V> c1ggv) {
                return new C1GGK<K, V>(k, i, c1ggv) { // from class: X.1GGM
                    public volatile long e = Long.MAX_VALUE;
                    public C1GGV<K, V> f;
                    public C1GGV<K, V> g;
                    public volatile long h;
                    public C1GGV<K, V> i;
                    public C1GGV<K, V> j;

                    @Override // X.C1GGJ, X.C1GGV
                    public final long getAccessTime() {
                        return this.e;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final C1GGV<K, V> getNextInAccessQueue() {
                        return this.f;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final C1GGV<K, V> getNextInWriteQueue() {
                        return this.i;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final C1GGV<K, V> getPreviousInAccessQueue() {
                        return this.g;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final C1GGV<K, V> getPreviousInWriteQueue() {
                        return this.j;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final long getWriteTime() {
                        return this.h;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setAccessTime(long j) {
                        this.e = j;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setNextInAccessQueue(C1GGV<K, V> c1ggv2) {
                        this.f = c1ggv2;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setNextInWriteQueue(C1GGV<K, V> c1ggv2) {
                        this.i = c1ggv2;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setPreviousInAccessQueue(C1GGV<K, V> c1ggv2) {
                        this.g = c1ggv2;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setPreviousInWriteQueue(C1GGV<K, V> c1ggv2) {
                        this.j = c1ggv2;
                    }

                    @Override // X.C1GGJ, X.C1GGV
                    public final void setWriteTime(long j) {
                        this.h = j;
                    }

                    {
                        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                        this.f = nullEntry;
                        this.g = nullEntry;
                        this.h = Long.MAX_VALUE;
                        this.i = nullEntry;
                        this.j = nullEntry;
                    }
                };
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> newEntry(Segment<K, V> segment, K k, int i, C1GGV<K, V> c1ggv) {
                return new C1GGF(i, c1ggv, k, segment.keyReferenceQueue);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> copyEntry(Segment<K, V> segment, C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
                C1GGV<K, V> c1ggvCopyEntry = super.copyEntry(segment, c1ggv, c1ggv2);
                copyAccessEntry(c1ggv, c1ggvCopyEntry);
                return c1ggvCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GGV<K, V> c1ggv) {
                final ReferenceQueue<K> referenceQueue = segment.keyReferenceQueue;
                return new C1GGF<K, V>(i, c1ggv, k, referenceQueue) { // from class: X.1GGG
                    public volatile long d = Long.MAX_VALUE;
                    public C1GGV<K, V> e;
                    public C1GGV<K, V> f;

                    @Override // X.C1GGF, X.C1GGV
                    public final long getAccessTime() {
                        return this.d;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final C1GGV<K, V> getNextInAccessQueue() {
                        return this.e;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final C1GGV<K, V> getPreviousInAccessQueue() {
                        return this.f;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setAccessTime(long j) {
                        this.d = j;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setNextInAccessQueue(C1GGV<K, V> c1ggv2) {
                        this.e = c1ggv2;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setPreviousInAccessQueue(C1GGV<K, V> c1ggv2) {
                        this.f = c1ggv2;
                    }

                    {
                        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                        this.e = nullEntry;
                        this.f = nullEntry;
                    }
                };
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> copyEntry(Segment<K, V> segment, C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
                C1GGV<K, V> c1ggvCopyEntry = super.copyEntry(segment, c1ggv, c1ggv2);
                copyWriteEntry(c1ggv, c1ggvCopyEntry);
                return c1ggvCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GGV<K, V> c1ggv) {
                final ReferenceQueue<K> referenceQueue = segment.keyReferenceQueue;
                return new C1GGF<K, V>(i, c1ggv, k, referenceQueue) { // from class: X.1GGI
                    public volatile long d = Long.MAX_VALUE;
                    public C1GGV<K, V> e;
                    public C1GGV<K, V> f;

                    @Override // X.C1GGF, X.C1GGV
                    public final C1GGV<K, V> getNextInWriteQueue() {
                        return this.e;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final C1GGV<K, V> getPreviousInWriteQueue() {
                        return this.f;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final long getWriteTime() {
                        return this.d;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setNextInWriteQueue(C1GGV<K, V> c1ggv2) {
                        this.e = c1ggv2;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setPreviousInWriteQueue(C1GGV<K, V> c1ggv2) {
                        this.f = c1ggv2;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setWriteTime(long j) {
                        this.d = j;
                    }

                    {
                        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                        this.e = nullEntry;
                        this.f = nullEntry;
                    }
                };
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> copyEntry(Segment<K, V> segment, C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
                C1GGV<K, V> c1ggvCopyEntry = super.copyEntry(segment, c1ggv, c1ggv2);
                copyAccessEntry(c1ggv, c1ggvCopyEntry);
                copyWriteEntry(c1ggv, c1ggvCopyEntry);
                return c1ggvCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> C1GGV<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GGV<K, V> c1ggv) {
                final ReferenceQueue<K> referenceQueue = segment.keyReferenceQueue;
                return new C1GGF<K, V>(i, c1ggv, k, referenceQueue) { // from class: X.1GGH
                    public volatile long d = Long.MAX_VALUE;
                    public C1GGV<K, V> e;
                    public C1GGV<K, V> f;
                    public volatile long g;
                    public C1GGV<K, V> h;
                    public C1GGV<K, V> i;

                    @Override // X.C1GGF, X.C1GGV
                    public final long getAccessTime() {
                        return this.d;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final C1GGV<K, V> getNextInAccessQueue() {
                        return this.e;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final C1GGV<K, V> getNextInWriteQueue() {
                        return this.h;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final C1GGV<K, V> getPreviousInAccessQueue() {
                        return this.f;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final C1GGV<K, V> getPreviousInWriteQueue() {
                        return this.i;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final long getWriteTime() {
                        return this.g;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setAccessTime(long j) {
                        this.d = j;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setNextInAccessQueue(C1GGV<K, V> c1ggv2) {
                        this.e = c1ggv2;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setNextInWriteQueue(C1GGV<K, V> c1ggv2) {
                        this.h = c1ggv2;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setPreviousInAccessQueue(C1GGV<K, V> c1ggv2) {
                        this.f = c1ggv2;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setPreviousInWriteQueue(C1GGV<K, V> c1ggv2) {
                        this.i = c1ggv2;
                    }

                    @Override // X.C1GGF, X.C1GGV
                    public final void setWriteTime(long j) {
                        this.g = j;
                    }

                    {
                        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                        this.e = nullEntry;
                        this.f = nullEntry;
                        this.g = Long.MAX_VALUE;
                        this.h = nullEntry;
                        this.i = nullEntry;
                    }
                };
            }
        };

        public static final EntryFactory[] factories = {STRONG, STRONG_ACCESS, STRONG_WRITE, STRONG_ACCESS_WRITE, WEAK, WEAK_ACCESS, WEAK_WRITE, WEAK_ACCESS_WRITE};

        EntryFactory() {
            throw null;
        }

        public abstract <K, V> C1GGV<K, V> newEntry(Segment<K, V> segment, K k, int i, C1GGV<K, V> c1ggv);

        public <K, V> void copyAccessEntry(C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
            c1ggv2.setAccessTime(c1ggv.getAccessTime());
            C1GGV<K, V> previousInAccessQueue = c1ggv.getPreviousInAccessQueue();
            previousInAccessQueue.setNextInAccessQueue(c1ggv2);
            c1ggv2.setPreviousInAccessQueue(previousInAccessQueue);
            C1GGV<K, V> nextInAccessQueue = c1ggv.getNextInAccessQueue();
            c1ggv2.setNextInAccessQueue(nextInAccessQueue);
            nextInAccessQueue.setPreviousInAccessQueue(c1ggv2);
            NullEntry nullEntry = NullEntry.INSTANCE;
            c1ggv.setNextInAccessQueue(nullEntry);
            c1ggv.setPreviousInAccessQueue(nullEntry);
        }

        public <K, V> void copyWriteEntry(C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
            c1ggv2.setWriteTime(c1ggv.getWriteTime());
            C1GGV<K, V> previousInWriteQueue = c1ggv.getPreviousInWriteQueue();
            previousInWriteQueue.setNextInWriteQueue(c1ggv2);
            c1ggv2.setPreviousInWriteQueue(previousInWriteQueue);
            C1GGV<K, V> nextInWriteQueue = c1ggv.getNextInWriteQueue();
            c1ggv2.setNextInWriteQueue(nextInWriteQueue);
            nextInWriteQueue.setPreviousInWriteQueue(c1ggv2);
            NullEntry nullEntry = NullEntry.INSTANCE;
            c1ggv.setNextInWriteQueue(nullEntry);
            c1ggv.setPreviousInWriteQueue(nullEntry);
        }

        EntryFactory(C2333531GFw c2333531GFw) {
        }

        public <K, V> C1GGV<K, V> copyEntry(Segment<K, V> segment, C1GGV<K, V> c1ggv, C1GGV<K, V> c1ggv2) {
            return newEntry(segment, c1ggv.getKey(), c1ggv.getHash(), c1ggv2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static EntryFactory getFactory(Strength strength, boolean z, boolean z2) {
            char c;
            int i = 0;
            if (strength == Strength.WEAK) {
                c = 4;
            } else {
                c = 0;
            }
            boolean z3 = c | (z ? 1 : 0);
            if (z2) {
                i = 2;
            }
            return factories[z3 | i];
        }
    }

    public final boolean LJ(C1GGV<K, V> c1ggv, long j) {
        Preconditions.checkNotNull(c1ggv);
        if (LIZIZ() && j - c1ggv.getAccessTime() >= this.k) {
            return true;
        }
        if (LIZJ() && j - c1ggv.getWriteTime() >= this.l) {
            return true;
        }
        return false;
    }

    public enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.equals();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> C1GG8<K, V> referenceValue(Segment<K, V> segment, C1GGV<K, V> c1ggv, final V v, final int i) {
                if (i == 1) {
                    return new C1GG9(v);
                }
                return new C1GG9<K, V>(v, i) { // from class: X.1GGA
                    public final int b;

                    @Override // X.C1GG9, X.C1GG8
                    public final int getWeight() {
                        return this.b;
                    }

                    {
                        this.b = i;
                    }
                };
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> C1GG8<K, V> referenceValue(Segment<K, V> segment, C1GGV<K, V> c1ggv, V v, int i) {
                if (i == 1) {
                    return new C1GGB(segment.valueReferenceQueue, v, c1ggv);
                }
                return new C1GGC(i, c1ggv, v, segment.valueReferenceQueue);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> C1GG8<K, V> referenceValue(Segment<K, V> segment, C1GGV<K, V> c1ggv, V v, int i) {
                if (i == 1) {
                    return new C1GGD(segment.valueReferenceQueue, v, c1ggv);
                }
                return new C1GGE(i, c1ggv, v, segment.valueReferenceQueue);
            }
        };

        Strength() {
            throw null;
        }

        public abstract Equivalence<Object> defaultEquivalence();

        public abstract <K, V> C1GG8<K, V> referenceValue(Segment<K, V> segment, C1GGV<K, V> c1ggv, V v, int i);

        Strength(C2333531GFw c2333531GFw) {
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(K k, V v, V v2) {
        Preconditions.checkNotNull(k);
        Preconditions.checkNotNull(v2);
        if (v == null) {
            return false;
        }
        int iLIZLLL = LIZLLL(k);
        return LJI(iLIZLLL).replace(k, iLIZLLL, v, v2);
    }
}
