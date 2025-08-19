package com.bytedance.jedi.model.guava.cache;

import X.AbstractC328510CnW;
import X.C1GH1;
import X.C1GH2;
import X.C1GH3;
import X.C1GH4;
import X.C1GH5;
import X.C1GH6;
import X.C1GH7;
import X.C1GH8;
import X.C1GH9;
import X.C1GHA;
import X.C1GHB;
import X.C1GHC;
import X.C1GHD;
import X.C212727186o;
import X.C2333661GGj;
import X.C2333671GGk;
import X.C2333801GGx;
import X.C346110Dao;
import X.InterfaceC2333681GGl;
import X.InterfaceC337630D5i;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.model.guava.base.Equivalence;
import com.bytedance.jedi.model.guava.cache.CacheBuilder;
import com.bytedance.jedi.model.guava.cache.LocalCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes47.dex */
public final class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    public static final Logger u = Logger.getLogger(LocalCache.class.getName());
    public static final C346110Dao v = new C1GH4<Object, Object>() { // from class: X.0Dao
        @Override // X.C1GH4
        public final C1GH7<Object, Object> LIZ() {
            return null;
        }

        @Override // X.C1GH4
        public final C1GH4<Object, Object> LIZIZ(ReferenceQueue<Object> referenceQueue, Object obj, C1GH7<Object, Object> c1gh7) {
            return this;
        }

        @Override // X.C1GH4
        public final void LIZJ() {
        }

        @Override // X.C1GH4
        public final Object get() {
            return null;
        }

        @Override // X.C1GH4
        public final int getWeight() {
            return 0;
        }

        @Override // X.C1GH4
        public final boolean isActive() {
            return false;
        }

        @Override // X.C1GH4
        public final void isLoading() {
        }
    };
    public static final C1GH1 w = new AbstractQueue<Object>() { // from class: X.1GH1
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
            return new HashSet().iterator();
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
    public final InterfaceC2333681GGl<K, V> j;
    public final long k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final long f7876m;
    public final Queue<RemovalNotification<K, V>> n;
    public final InterfaceC337630D5i<K, V> o;
    public final AbstractC328510CnW p;
    public final EntryFactory q;
    public C2333671GGk r;
    public C2333661GGj s;

    /* renamed from: t, reason: collision with root package name */
    public C1GH3 f7877t;

    public static class LocalManualCache<K, V> implements Cache<K, V>, Serializable {
        public static final long serialVersionUID = 1;
        public final LocalCache<K, V> localCache;

        public LocalManualCache() {
            throw null;
        }

        @Override // com.bytedance.jedi.model.guava.cache.Cache
        public ConcurrentMap<K, V> asMap() {
            return this.localCache;
        }

        @Override // com.bytedance.jedi.model.guava.cache.Cache
        public void invalidateAll() {
            this.localCache.clear();
        }

        public void cleanUp() {
            for (Segment<K, V> segment : this.localCache.c) {
                segment.cleanUp();
            }
        }

        public long size() {
            long jMax = 0;
            for (int i = 0; i < this.localCache.c.length; i++) {
                jMax += Math.max(0, r6[i].count);
            }
            return jMax;
        }

        public void putAll(Map<? extends K, ? extends V> map) {
            this.localCache.putAll(map);
        }

        public LocalManualCache(CacheBuilder<? super K, ? super V> cacheBuilder) {
            this.localCache = new LocalCache<>(cacheBuilder);
        }

        @Override // com.bytedance.jedi.model.guava.cache.Cache
        public void invalidate(Object obj) {
            obj.getClass();
            this.localCache.remove(obj);
        }

        @Override // com.bytedance.jedi.model.guava.cache.Cache
        public V getIfPresent(Object obj) {
            LocalCache<K, V> localCache = this.localCache;
            localCache.getClass();
            obj.getClass();
            int iLIZLLL = localCache.LIZLLL(obj);
            return localCache.LJI(iLIZLLL).get(obj, iLIZLLL);
        }

        public void invalidateAll(Iterable<?> iterable) {
            LocalCache<K, V> localCache = this.localCache;
            localCache.getClass();
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                localCache.remove(it.next());
            }
        }

        @Override // com.bytedance.jedi.model.guava.cache.Cache
        public void put(K k, V v) {
            this.localCache.put(k, v);
        }
    }

    public static class Segment<K, V> extends ReentrantLock {
        public final Queue<C1GH7<K, V>> accessQueue;
        public volatile int count;
        public final ReferenceQueue<K> keyReferenceQueue;
        public final LocalCache<K, V> map;
        public final long maxSegmentWeight;
        public int modCount;
        public final AtomicInteger readCount = new AtomicInteger();
        public final Queue<C1GH7<K, V>> recencyQueue;
        public volatile AtomicReferenceArray<C1GH7<K, V>> table;
        public int threshold;
        public long totalWeight;
        public final ReferenceQueue<V> valueReferenceQueue;
        public final Queue<C1GH7<K, V>> writeQueue;

        public void postWriteCleanup() {
            runUnlockedCleanup();
        }

        public void cleanUp() {
            runLockedCleanup(this.map.p.LIZ());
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
                C1GH7<K, V> c1gh7Poll = this.recencyQueue.poll();
                if (c1gh7Poll != null) {
                    if (this.accessQueue.contains(c1gh7Poll)) {
                        this.accessQueue.add(c1gh7Poll);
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
                    C1GH7<K, V> c1gh7 = (C1GH7) referencePoll;
                    LocalCache<K, V> localCache = this.map;
                    localCache.getClass();
                    int hash = c1gh7.getHash();
                    localCache.LJI(hash).reclaimKey(c1gh7, hash);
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
                    C1GH4<K, V> c1gh4 = (C1GH4) referencePoll;
                    LocalCache<K, V> localCache = this.map;
                    localCache.getClass();
                    C1GH7<K, V> c1gh7LIZ = c1gh4.LIZ();
                    int hash = c1gh7LIZ.getHash();
                    localCache.LJI(hash).reclaimValue(c1gh7LIZ.getKey(), hash, c1gh4);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        public C1GH7<K, V> getNextEvictable() {
            for (C1GH7<K, V> c1gh7 : this.accessQueue) {
                if (c1gh7.getValueReference().getWeight() > 0) {
                    return c1gh7;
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
                            CatcherTrace.reportThrowable(th, "c.b.jed.mo.guava.ca.LocalCache", "processPendingNotifications", "java/lang/Throwable", ProfileManager.VERSION);
                            LocalCache.u.log(Level.WARNING, "Exception thrown by removal listener", th);
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        public void expand() {
            AtomicReferenceArray<C1GH7<K, V>> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.count;
            AtomicReferenceArray<C1GH7<K, V>> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                C1GH7<K, V> next = atomicReferenceArray.get(i2);
                if (next != null) {
                    C1GH7<K, V> next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        C1GH7<K, V> c1gh7 = next;
                        do {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                c1gh7 = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        } while (next2 != null);
                        atomicReferenceArrayNewEntryArray.set(hash, c1gh7);
                        while (next != c1gh7) {
                            int hash3 = next.getHash() & length2;
                            C1GH7<K, V> c1gh7CopyEntry = copyEntry(next, atomicReferenceArrayNewEntryArray.get(hash3));
                            if (c1gh7CopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, c1gh7CopyEntry);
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
                    preWriteCleanup(this.map.p.LIZ());
                    AtomicReferenceArray<C1GH7<K, V>> atomicReferenceArray = this.table;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        for (C1GH7<K, V> next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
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

        public AtomicReferenceArray<C1GH7<K, V>> newEntryArray(int i) {
            return new AtomicReferenceArray<>(i);
        }

        public C1GH7<K, V> getFirst(int i) {
            return this.table.get(i & (r1.length() - 1));
        }

        public void initTable(AtomicReferenceArray<C1GH7<K, V>> atomicReferenceArray) {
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

        public void removeCollectedEntry(C1GH7<K, V> c1gh7) {
            enqueueNotification(c1gh7.getKey(), c1gh7.getHash(), c1gh7.getValueReference().get(), c1gh7.getValueReference().getWeight(), RemovalCause.COLLECTED);
            this.writeQueue.remove(c1gh7);
            this.accessQueue.remove(c1gh7);
        }

        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    long jLIZ = this.map.p.LIZ();
                    AtomicReferenceArray<C1GH7<K, V>> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i = 0; i < length; i++) {
                        for (C1GH7<K, V> next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next, jLIZ);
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

        public void evictEntries(C1GH7<K, V> c1gh7) {
            if (!this.map.LIZ()) {
                return;
            }
            drainRecencyQueue();
            if (c1gh7.getValueReference().getWeight() > this.maxSegmentWeight && !removeEntry(c1gh7, c1gh7.getHash(), RemovalCause.SIZE)) {
                throw new AssertionError();
            }
            while (this.totalWeight > this.maxSegmentWeight) {
                C1GH7<K, V> nextEvictable = getNextEvictable();
                if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
            }
        }

        public void expireEntries(long j) {
            C1GH7<K, V> c1gh7Peek;
            C1GH7<K, V> c1gh7Peek2;
            drainRecencyQueue();
            do {
                c1gh7Peek = this.writeQueue.peek();
                if (c1gh7Peek == null || !this.map.LJ(c1gh7Peek, j)) {
                    do {
                        c1gh7Peek2 = this.accessQueue.peek();
                        if (c1gh7Peek2 == null || !this.map.LJ(c1gh7Peek2, j)) {
                            return;
                        }
                    } while (removeEntry(c1gh7Peek2, c1gh7Peek2.getHash(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (removeEntry(c1gh7Peek, c1gh7Peek.getHash(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        public void recordLockedRead(C1GH7<K, V> c1gh7, long j) {
            if (this.map.LIZIZ()) {
                c1gh7.setAccessTime(j);
            }
            this.accessQueue.add(c1gh7);
        }

        public void recordRead(C1GH7<K, V> c1gh7, long j) {
            if (this.map.LIZIZ()) {
                c1gh7.setAccessTime(j);
            }
            this.recencyQueue.add(c1gh7);
        }

        public C1GH7<K, V> removeEntryFromChain(C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
            int i = this.count;
            C1GH7<K, V> next = c1gh72.getNext();
            while (c1gh7 != c1gh72) {
                C1GH7<K, V> c1gh7CopyEntry = copyEntry(c1gh7, next);
                if (c1gh7CopyEntry != null) {
                    next = c1gh7CopyEntry;
                } else {
                    removeCollectedEntry(c1gh7);
                    i--;
                }
                c1gh7 = c1gh7.getNext();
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
                C1GH7<K, V> liveEntry = getLiveEntry(obj, i, this.map.p.LIZ());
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

        public C1GH7<K, V> copyEntry(C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
            if (c1gh7.getKey() == null) {
                return null;
            }
            C1GH4<K, V> valueReference = c1gh7.getValueReference();
            V v = valueReference.get();
            if (v == null && valueReference.isActive()) {
                return null;
            }
            C1GH7<K, V> c1gh7CopyEntry = this.map.q.copyEntry(this, c1gh7, c1gh72);
            c1gh7CopyEntry.setValueReference(valueReference.LIZIZ(this.valueReferenceQueue, v, c1gh7CopyEntry));
            return c1gh7CopyEntry;
        }

        public V get(Object obj, int i) {
            try {
                if (this.count != 0) {
                    long jLIZ = this.map.p.LIZ();
                    C1GH7<K, V> liveEntry = getLiveEntry(obj, i, jLIZ);
                    if (liveEntry == null) {
                        return null;
                    }
                    V v = liveEntry.getValueReference().get();
                    if (v != null) {
                        recordRead(liveEntry, jLIZ);
                        return v;
                    }
                    tryDrainReferenceQueues();
                }
                return null;
            } finally {
                postReadCleanup();
            }
        }

        public C1GH7<K, V> getEntry(Object obj, int i) {
            for (C1GH7<K, V> first = getFirst(i); first != null; first = first.getNext()) {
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

        public V getLiveValue(C1GH7<K, V> c1gh7, long j) {
            if (c1gh7.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v = c1gh7.getValueReference().get();
            if (v == null) {
                tryDrainReferenceQueues();
                return null;
            }
            if (this.map.LJ(c1gh7, j)) {
                tryExpireEntries(j);
                return null;
            }
            return v;
        }

        public boolean reclaimKey(C1GH7<K, V> c1gh7, int i) {
            lock();
            try {
                AtomicReferenceArray<C1GH7<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1GH7<K, V> c1gh72 = atomicReferenceArray.get(length);
                for (C1GH7<K, V> next = c1gh72; next != null; next = next.getNext()) {
                    if (next == c1gh7) {
                        this.modCount++;
                        C1GH7<K, V> c1gh7RemoveValueFromChain = removeValueFromChain(c1gh72, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                        int i2 = this.count - 1;
                        atomicReferenceArray.set(length, c1gh7RemoveValueFromChain);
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
        
            r11 = com.bytedance.jedi.model.guava.cache.RemovalCause.EXPLICIT;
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
        
            r11 = com.bytedance.jedi.model.guava.cache.RemovalCause.COLLECTED;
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
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r0 = r4.map     // Catch: java.lang.Throwable -> L75
                X.0CnW r0 = r0.p     // Catch: java.lang.Throwable -> L75
                long r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L75
                r4.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L75
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GH7<K, V>> r3 = r4.table     // Catch: java.lang.Throwable -> L75
                int r0 = r3.length()     // Catch: java.lang.Throwable -> L75
                int r2 = r0 + (-1)
                r8 = r14
                r2 = r2 & r8
                java.lang.Object r5 = r3.get(r2)     // Catch: java.lang.Throwable -> L75
                X.1GH7 r5 = (X.C1GH7) r5     // Catch: java.lang.Throwable -> L75
                r6 = r5
            L20:
                r1 = 0
                if (r6 == 0) goto L6e
                java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L75
                int r0 = r6.getHash()     // Catch: java.lang.Throwable -> L75
                if (r0 != r8) goto L62
                if (r7 == 0) goto L62
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r0 = r4.map     // Catch: java.lang.Throwable -> L75
                com.bytedance.jedi.model.guava.base.Equivalence<java.lang.Object> r0 = r0.e     // Catch: java.lang.Throwable -> L75
                boolean r0 = r0.equivalent(r13, r7)     // Catch: java.lang.Throwable -> L75
                if (r0 == 0) goto L62
                X.1GH4 r10 = r6.getValueReference()     // Catch: java.lang.Throwable -> L75
                java.lang.Object r9 = r10.get()     // Catch: java.lang.Throwable -> L75
                if (r9 == 0) goto L59
                com.bytedance.jedi.model.guava.cache.RemovalCause r11 = com.bytedance.jedi.model.guava.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L75
            L45:
                int r0 = r4.modCount     // Catch: java.lang.Throwable -> L75
                int r0 = r0 + 1
                r4.modCount = r0     // Catch: java.lang.Throwable -> L75
                X.1GH7 r1 = r4.removeValueFromChain(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L75
                int r0 = r4.count     // Catch: java.lang.Throwable -> L75
                int r0 = r0 + (-1)
                r3.set(r2, r1)     // Catch: java.lang.Throwable -> L75
                r4.count = r0     // Catch: java.lang.Throwable -> L75
                goto L67
            L59:
                boolean r0 = r10.isActive()     // Catch: java.lang.Throwable -> L75
                if (r0 == 0) goto L6e
                com.bytedance.jedi.model.guava.cache.RemovalCause r11 = com.bytedance.jedi.model.guava.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L75
                goto L45
            L62:
                X.1GH7 r6 = r6.getNext()     // Catch: java.lang.Throwable -> L75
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.jedi.model.guava.cache.LocalCache.Segment.remove(java.lang.Object, int):java.lang.Object");
        }

        public C1GH7<K, V> newEntry(K k, int i, C1GH7<K, V> c1gh7) {
            EntryFactory entryFactory = this.map.q;
            k.getClass();
            return entryFactory.newEntry(this, k, i, c1gh7);
        }

        public C1GH7<K, V> getLiveEntry(Object obj, int i, long j) {
            C1GH7<K, V> entry = getEntry(obj, i);
            if (entry == null) {
                return null;
            }
            if (this.map.LJ(entry, j)) {
                tryExpireEntries(j);
                return null;
            }
            return entry;
        }

        public void recordWrite(C1GH7<K, V> c1gh7, int i, long j) {
            drainRecencyQueue();
            this.totalWeight += i;
            if (this.map.LIZIZ()) {
                c1gh7.setAccessTime(j);
            }
            if (this.map.LJFF()) {
                c1gh7.setWriteTime(j);
            }
            this.accessQueue.add(c1gh7);
            this.writeQueue.add(c1gh7);
        }

        public Segment(LocalCache<K, V> localCache, int i, long j) {
            boolean z;
            ReferenceQueue<K> referenceQueue;
            Queue<C1GH7<K, V>> concurrentLinkedQueue;
            Queue<C1GH7<K, V>> c1gh8;
            Queue<C1GH7<K, V>> c1gh9;
            this.map = localCache;
            this.maxSegmentWeight = j;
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
                concurrentLinkedQueue = LocalCache.w;
            }
            this.recencyQueue = concurrentLinkedQueue;
            if (localCache.LIZJ()) {
                c1gh8 = new C1GH8<>();
            } else {
                c1gh8 = LocalCache.w;
            }
            this.writeQueue = c1gh8;
            if (localCache.LJIIIZ()) {
                c1gh9 = new C1GH9<>();
            } else {
                c1gh9 = LocalCache.w;
            }
            this.accessQueue = c1gh9;
        }

        public boolean removeEntry(C1GH7<K, V> c1gh7, int i, RemovalCause removalCause) {
            AtomicReferenceArray<C1GH7<K, V>> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            C1GH7<K, V> c1gh72 = atomicReferenceArray.get(length);
            for (C1GH7<K, V> next = c1gh72; next != null; next = next.getNext()) {
                if (next == c1gh7) {
                    this.modCount++;
                    C1GH7<K, V> c1gh7RemoveValueFromChain = removeValueFromChain(c1gh72, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), removalCause);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, c1gh7RemoveValueFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        }

        public boolean reclaimValue(K k, int i, C1GH4<K, V> c1gh4) {
            lock();
            try {
                AtomicReferenceArray<C1GH7<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1GH7<K, V> c1gh7 = atomicReferenceArray.get(length);
                for (C1GH7<K, V> next = c1gh7; next != null; next = next.getNext()) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.e.equivalent(k, key)) {
                        if (next.getValueReference() == c1gh4) {
                            this.modCount++;
                            C1GH7<K, V> c1gh7RemoveValueFromChain = removeValueFromChain(c1gh7, next, key, i, c1gh4.get(), c1gh4, RemovalCause.COLLECTED);
                            int i2 = this.count - 1;
                            atomicReferenceArray.set(length, c1gh7RemoveValueFromChain);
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
        
            r13 = com.bytedance.jedi.model.guava.cache.RemovalCause.EXPLICIT;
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
        
            r13 = com.bytedance.jedi.model.guava.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
        
            if (r13 == com.bytedance.jedi.model.guava.cache.RemovalCause.EXPLICIT) goto L22;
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
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L86
                X.0CnW r0 = r0.p     // Catch: java.lang.Throwable -> L86
                long r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L86
                r6.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L86
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GH7<K, V>> r3 = r6.table     // Catch: java.lang.Throwable -> L86
                int r2 = r3.length()     // Catch: java.lang.Throwable -> L86
                r4 = 1
                int r2 = r2 - r4
                r10 = r16
                r2 = r2 & r10
                java.lang.Object r7 = r3.get(r2)     // Catch: java.lang.Throwable -> L86
                X.1GH7 r7 = (X.C1GH7) r7     // Catch: java.lang.Throwable -> L86
                r8 = r7
            L21:
                r1 = 0
                if (r8 == 0) goto L7f
                java.lang.Object r9 = r8.getKey()     // Catch: java.lang.Throwable -> L86
                int r0 = r8.getHash()     // Catch: java.lang.Throwable -> L86
                if (r0 != r10) goto L70
                if (r9 == 0) goto L70
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L86
                com.bytedance.jedi.model.guava.base.Equivalence<java.lang.Object> r0 = r0.e     // Catch: java.lang.Throwable -> L86
                boolean r0 = r0.equivalent(r15, r9)     // Catch: java.lang.Throwable -> L86
                if (r0 == 0) goto L70
                X.1GH4 r12 = r8.getValueReference()     // Catch: java.lang.Throwable -> L86
                java.lang.Object r11 = r12.get()     // Catch: java.lang.Throwable -> L86
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L86
                com.bytedance.jedi.model.guava.base.Equivalence<java.lang.Object> r0 = r0.f     // Catch: java.lang.Throwable -> L86
                r5 = r17
                boolean r0 = r0.equivalent(r5, r11)     // Catch: java.lang.Throwable -> L86
                if (r0 == 0) goto L65
                com.bytedance.jedi.model.guava.cache.RemovalCause r13 = com.bytedance.jedi.model.guava.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L86
            L50:
                int r0 = r6.modCount     // Catch: java.lang.Throwable -> L86
                int r0 = r0 + 1
                r6.modCount = r0     // Catch: java.lang.Throwable -> L86
                X.1GH7 r1 = r6.removeValueFromChain(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L86
                int r0 = r6.count     // Catch: java.lang.Throwable -> L86
                int r0 = r0 - r4
                r3.set(r2, r1)     // Catch: java.lang.Throwable -> L86
                r6.count = r0     // Catch: java.lang.Throwable -> L86
                com.bytedance.jedi.model.guava.cache.RemovalCause r0 = com.bytedance.jedi.model.guava.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L86
                goto L75
            L65:
                if (r11 != 0) goto L7f
                boolean r0 = r12.isActive()     // Catch: java.lang.Throwable -> L86
                if (r0 == 0) goto L7f
                com.bytedance.jedi.model.guava.cache.RemovalCause r13 = com.bytedance.jedi.model.guava.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L86
                goto L50
            L70:
                X.1GH7 r8 = r8.getNext()     // Catch: java.lang.Throwable -> L86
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.jedi.model.guava.cache.LocalCache.Segment.remove(java.lang.Object, int, java.lang.Object):boolean");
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
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r0 = r6.map     // Catch: java.lang.Throwable -> L96
                X.0CnW r0 = r0.p     // Catch: java.lang.Throwable -> L96
                long r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L96
                r6.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L96
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GH7<K, V>> r3 = r6.table     // Catch: java.lang.Throwable -> L96
                int r2 = r3.length()     // Catch: java.lang.Throwable -> L96
                int r2 = r2 + (-1)
                r10 = r22
                r2 = r2 & r10
                java.lang.Object r7 = r3.get(r2)     // Catch: java.lang.Throwable -> L96
                X.1GH7 r7 = (X.C1GH7) r7     // Catch: java.lang.Throwable -> L96
                r8 = r7
            L22:
                r5 = 0
                if (r8 == 0) goto L8f
                java.lang.Object r9 = r8.getKey()     // Catch: java.lang.Throwable -> L96
                int r4 = r8.getHash()     // Catch: java.lang.Throwable -> L96
                if (r4 != r10) goto L63
                if (r9 == 0) goto L63
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r4 = r6.map     // Catch: java.lang.Throwable -> L96
                com.bytedance.jedi.model.guava.base.Equivalence<java.lang.Object> r4 = r4.e     // Catch: java.lang.Throwable -> L96
                r13 = r21
                boolean r4 = r4.equivalent(r13, r9)     // Catch: java.lang.Throwable -> L96
                if (r4 == 0) goto L63
                X.1GH4 r12 = r8.getValueReference()     // Catch: java.lang.Throwable -> L96
                java.lang.Object r11 = r12.get()     // Catch: java.lang.Throwable -> L96
                if (r11 != 0) goto L68
                boolean r0 = r12.isActive()     // Catch: java.lang.Throwable -> L96
                if (r0 == 0) goto L8f
                int r0 = r6.modCount     // Catch: java.lang.Throwable -> L96
                int r0 = r0 + 1
                r6.modCount = r0     // Catch: java.lang.Throwable -> L96
                com.bytedance.jedi.model.guava.cache.RemovalCause r13 = com.bytedance.jedi.model.guava.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L96
                X.1GH7 r1 = r6.removeValueFromChain(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L96
                int r0 = r6.count     // Catch: java.lang.Throwable -> L96
                int r0 = r0 + (-1)
                r3.set(r2, r1)     // Catch: java.lang.Throwable -> L96
                r6.count = r0     // Catch: java.lang.Throwable -> L96
                goto L8f
            L63:
                X.1GH7 r8 = r8.getNext()     // Catch: java.lang.Throwable -> L96
                goto L22
            L68:
                int r2 = r6.modCount     // Catch: java.lang.Throwable -> L96
                int r2 = r2 + 1
                r6.modCount = r2     // Catch: java.lang.Throwable -> L96
                int r16 = r12.getWeight()     // Catch: java.lang.Throwable -> L96
                com.bytedance.jedi.model.guava.cache.RemovalCause r17 = com.bytedance.jedi.model.guava.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> L96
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.jedi.model.guava.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object):java.lang.Object");
        }

        public void setValue(C1GH7<K, V> c1gh7, K k, V v, long j) {
            boolean z;
            C1GH4<K, V> valueReference = c1gh7.getValueReference();
            int iWeigh = this.map.j.weigh(k, v);
            if (iWeigh >= 0) {
                z = true;
            } else {
                z = false;
            }
            C212727186o.LIZIZ(z, "Weights must be non-negative");
            c1gh7.setValueReference(this.map.h.referenceValue(this, c1gh7, v, iWeigh));
            recordWrite(c1gh7, iWeigh, j);
            valueReference.LIZJ();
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
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r0 = r8.map     // Catch: java.lang.Throwable -> Ld4
                X.0CnW r0 = r0.p     // Catch: java.lang.Throwable -> Ld4
                long r0 = r0.LIZ()     // Catch: java.lang.Throwable -> Ld4
                r8.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> Ld4
                int r2 = r8.count     // Catch: java.lang.Throwable -> Ld4
                int r3 = r2 + 1
                int r2 = r8.threshold     // Catch: java.lang.Throwable -> Ld4
                if (r3 <= r2) goto L1b
                r8.expand()     // Catch: java.lang.Throwable -> Ld4
            L1b:
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GH7<K, V>> r4 = r8.table     // Catch: java.lang.Throwable -> Ld4
                int r2 = r4.length()     // Catch: java.lang.Throwable -> Ld4
                int r2 = r2 + (-1)
                r10 = r21
                r3 = r10 & r2
                java.lang.Object r5 = r4.get(r3)     // Catch: java.lang.Throwable -> Ld4
                X.1GH7 r5 = (X.C1GH7) r5     // Catch: java.lang.Throwable -> Ld4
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
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r2 = r8.map     // Catch: java.lang.Throwable -> Ld4
                com.bytedance.jedi.model.guava.base.Equivalence<java.lang.Object> r2 = r2.e     // Catch: java.lang.Throwable -> Ld4
                boolean r2 = r2.equivalent(r9, r6)     // Catch: java.lang.Throwable -> Ld4
                if (r2 == 0) goto L85
                X.1GH4 r3 = r14.getValueReference()     // Catch: java.lang.Throwable -> Ld4
                java.lang.Object r11 = r3.get()     // Catch: java.lang.Throwable -> Ld4
                if (r11 != 0) goto L8a
                int r2 = r8.modCount     // Catch: java.lang.Throwable -> Ld4
                int r2 = r2 + 1
                r8.modCount = r2     // Catch: java.lang.Throwable -> Ld4
                boolean r2 = r3.isActive()     // Catch: java.lang.Throwable -> Ld4
                if (r2 == 0) goto L79
                int r12 = r3.getWeight()     // Catch: java.lang.Throwable -> Ld4
                com.bytedance.jedi.model.guava.cache.RemovalCause r13 = com.bytedance.jedi.model.guava.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> Ld4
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
                X.1GH7 r14 = r14.getNext()     // Catch: java.lang.Throwable -> Ld4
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
                com.bytedance.jedi.model.guava.cache.RemovalCause r13 = com.bytedance.jedi.model.guava.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> Ld4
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
                X.1GH7 r14 = r8.newEntry(r9, r10, r5)     // Catch: java.lang.Throwable -> Ld4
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.jedi.model.guava.cache.LocalCache.Segment.put(java.lang.Object, int, java.lang.Object, boolean):java.lang.Object");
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
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r0 = r7.map     // Catch: java.lang.Throwable -> La3
                X.0CnW r0 = r0.p     // Catch: java.lang.Throwable -> La3
                long r0 = r0.LIZ()     // Catch: java.lang.Throwable -> La3
                r7.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> La3
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GH7<K, V>> r3 = r7.table     // Catch: java.lang.Throwable -> La3
                int r2 = r3.length()     // Catch: java.lang.Throwable -> La3
                r6 = 1
                int r2 = r2 - r6
                r11 = r21
                r2 = r2 & r11
                java.lang.Object r8 = r3.get(r2)     // Catch: java.lang.Throwable -> La3
                X.1GH7 r8 = (X.C1GH7) r8     // Catch: java.lang.Throwable -> La3
                r9 = r8
            L22:
                r5 = 0
                if (r9 == 0) goto L9c
                java.lang.Object r10 = r9.getKey()     // Catch: java.lang.Throwable -> La3
                int r4 = r9.getHash()     // Catch: java.lang.Throwable -> La3
                if (r4 != r11) goto L62
                if (r10 == 0) goto L62
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r4 = r7.map     // Catch: java.lang.Throwable -> La3
                com.bytedance.jedi.model.guava.base.Equivalence<java.lang.Object> r4 = r4.e     // Catch: java.lang.Throwable -> La3
                r14 = r20
                boolean r4 = r4.equivalent(r14, r10)     // Catch: java.lang.Throwable -> La3
                if (r4 == 0) goto L62
                X.1GH4 r13 = r9.getValueReference()     // Catch: java.lang.Throwable -> La3
                java.lang.Object r12 = r13.get()     // Catch: java.lang.Throwable -> La3
                if (r12 != 0) goto L67
                boolean r0 = r13.isActive()     // Catch: java.lang.Throwable -> La3
                if (r0 == 0) goto L9c
                int r0 = r7.modCount     // Catch: java.lang.Throwable -> La3
                int r0 = r0 + 1
                r7.modCount = r0     // Catch: java.lang.Throwable -> La3
                com.bytedance.jedi.model.guava.cache.RemovalCause r14 = com.bytedance.jedi.model.guava.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> La3
                X.1GH7 r1 = r7.removeValueFromChain(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> La3
                int r0 = r7.count     // Catch: java.lang.Throwable -> La3
                int r0 = r0 - r6
                r3.set(r2, r1)     // Catch: java.lang.Throwable -> La3
                r7.count = r0     // Catch: java.lang.Throwable -> La3
                goto L9c
            L62:
                X.1GH7 r9 = r9.getNext()     // Catch: java.lang.Throwable -> La3
                goto L22
            L67:
                com.bytedance.jedi.model.guava.cache.LocalCache<K, V> r2 = r7.map     // Catch: java.lang.Throwable -> La3
                com.bytedance.jedi.model.guava.base.Equivalence<java.lang.Object> r2 = r2.f     // Catch: java.lang.Throwable -> La3
                r3 = r22
                boolean r2 = r2.equivalent(r3, r12)     // Catch: java.lang.Throwable -> La3
                if (r2 == 0) goto L99
                int r2 = r7.modCount     // Catch: java.lang.Throwable -> La3
                int r2 = r2 + 1
                r7.modCount = r2     // Catch: java.lang.Throwable -> La3
                int r17 = r13.getWeight()     // Catch: java.lang.Throwable -> La3
                com.bytedance.jedi.model.guava.cache.RemovalCause r18 = com.bytedance.jedi.model.guava.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> La3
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.jedi.model.guava.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
        }

        public void enqueueNotification(K k, int i, V v, int i2, RemovalCause removalCause) {
            this.totalWeight -= i2;
            if (this.map.n != LocalCache.w) {
                this.map.n.offer(RemovalNotification.create(k, v, removalCause));
            }
        }

        public C1GH7<K, V> removeValueFromChain(C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72, K k, int i, V v, C1GH4<K, V> c1gh4, RemovalCause removalCause) {
            enqueueNotification(k, i, v, c1gh4.getWeight(), removalCause);
            this.writeQueue.remove(c1gh72);
            this.accessQueue.remove(c1gh72);
            c1gh4.isLoading();
            return removeEntryFromChain(c1gh7, c1gh72);
        }
    }

    public final class c0 implements Map.Entry<K, V> {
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

        public c0(K k, V v) {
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
        public AtomicReferenceArray<C1GH7<K, V>> d;
        public C1GH7<K, V> e;
        public LocalCache<K, V>.c0 f;
        public LocalCache<K, V>.c0 g;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f != null) {
                return true;
            }
            return false;
        }

        public final LocalCache<K, V>.c0 LIZJ() {
            LocalCache<K, V>.c0 c0Var = this.f;
            if (c0Var != null) {
                this.g = c0Var;
                LIZ();
                return this.g;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            LocalCache<K, V>.c0 c0Var = this.g;
            if (c0Var != null) {
                LocalCache.this.remove(c0Var.a);
                this.g = null;
                return;
            }
            throw new IllegalStateException();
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
                java.util.concurrent.atomic.AtomicReferenceArray<X.1GH7<K, V>> r1 = r3.d
                int r0 = r2 + (-1)
                r3.b = r0
                java.lang.Object r0 = r1.get(r2)
                X.1GH7 r0 = (X.C1GH7) r0
                r3.e = r0
                if (r0 == 0) goto L0
                boolean r0 = r3.LIZIZ(r0)
                r1 = 1
                if (r0 != 0) goto L31
                X.1GH7<K, V> r0 = r3.e
                if (r0 == 0) goto L0
            L20:
                X.1GH7 r0 = r0.getNext()
                r3.e = r0
                if (r0 == 0) goto L0
                boolean r0 = r3.LIZIZ(r0)
                if (r0 != 0) goto L31
                X.1GH7<K, V> r0 = r3.e
                goto L20
            L31:
                return r1
            L32:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.jedi.model.guava.cache.LocalCache.h.LIZLLL():boolean");
        }

        public final void LIZ() {
            this.f = null;
            C1GH7<K, V> c1gh7 = this.e;
            if (c1gh7 != null) {
                while (true) {
                    C1GH7<K, V> next = c1gh7.getNext();
                    this.e = next;
                    if (next == null) {
                        break;
                    } else if (LIZIZ(next)) {
                        return;
                    } else {
                        c1gh7 = this.e;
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

        public final boolean LIZIZ(C1GH7<K, V> c1gh7) {
            V v;
            try {
                long jLIZ = LocalCache.this.p.LIZ();
                K key = c1gh7.getKey();
                LocalCache localCache = LocalCache.this;
                localCache.getClass();
                if (c1gh7.getKey() != null && (v = c1gh7.getValueReference().get()) != null && !localCache.LJ(c1gh7, jLIZ)) {
                    this.f = new c0(key, v);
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
    /* loaded from: classes53.dex */
    public static final class NullEntry implements C1GH7<Object, Object> {
        public static final /* synthetic */ NullEntry[] $VALUES;
        public static final NullEntry INSTANCE;

        @Override // X.C1GH7
        public long getAccessTime() {
            return 0L;
        }

        @Override // X.C1GH7
        public int getHash() {
            return 0;
        }

        @Override // X.C1GH7
        public Object getKey() {
            return null;
        }

        @Override // X.C1GH7
        public C1GH7<Object, Object> getNext() {
            return null;
        }

        @Override // X.C1GH7
        public C1GH7<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // X.C1GH7
        public C1GH7<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // X.C1GH7
        public C1GH7<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // X.C1GH7
        public C1GH7<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // X.C1GH7
        public C1GH4<Object, Object> getValueReference() {
            return null;
        }

        @Override // X.C1GH7
        public long getWriteTime() {
            return 0L;
        }

        @Override // X.C1GH7
        public void setAccessTime(long j) {
        }

        @Override // X.C1GH7
        public void setNextInAccessQueue(C1GH7<Object, Object> c1gh7) {
        }

        @Override // X.C1GH7
        public void setNextInWriteQueue(C1GH7<Object, Object> c1gh7) {
        }

        @Override // X.C1GH7
        public void setPreviousInAccessQueue(C1GH7<Object, Object> c1gh7) {
        }

        @Override // X.C1GH7
        public void setPreviousInWriteQueue(C1GH7<Object, Object> c1gh7) {
        }

        @Override // X.C1GH7
        public void setValueReference(C1GH4<Object, Object> c1gh4) {
        }

        @Override // X.C1GH7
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
        C1GH3 c1gh3 = this.f7877t;
        if (c1gh3 == null) {
            LocalCache<K, V>.c<Map.Entry<K, V>> cVar = new LocalCache<K, V>.c<Map.Entry<K, V>>(this) { // from class: X.1GH3
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public final Iterator<Map.Entry<K, V>> iterator() {
                    final LocalCache localCache = this.b;
                    return new LocalCache<K, V>.h<Map.Entry<K, V>>(localCache) { // from class: X.1GHN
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
            this.f7877t = cVar;
            return cVar;
        }
        return c1gh3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        C2333671GGk c2333671GGk = this.r;
        if (c2333671GGk == null) {
            LocalCache<K, V>.c<K> cVar = new LocalCache<K, V>.c<K>(this) { // from class: X.1GGk
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public final Iterator<K> iterator() {
                    final LocalCache localCache = this.b;
                    return new LocalCache<K, V>.h<K>(localCache) { // from class: X.1GHO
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
            this.r = cVar;
            return cVar;
        }
        return c2333671GGk;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        C2333661GGj c2333661GGj = this.s;
        if (c2333661GGj == null) {
            AbstractCollection<V> abstractCollection = new AbstractCollection<V>(this) { // from class: X.1GGj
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
                    final LocalCache localCache = this.b;
                    return new LocalCache<K, V>.h<V>(localCache) { // from class: X.1GHP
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
            this.s = abstractCollection;
            return abstractCollection;
        }
        return c2333661GGj;
    }

    public final boolean LJFF() {
        if (LIZJ() || this.f7876m > 0) {
            return true;
        }
        return false;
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

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long jMax = 0;
        for (int i = 0; i < this.c.length; i++) {
            jMax += Math.max(0, r6[i].count);
        }
        if (jMax > 2147483647L) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        if (jMax < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) jMax;
    }

    public final Segment<K, V> LJI(int i) {
        return this.c[(i >>> this.b) & this.a];
    }

    public static <E> ArrayList<E> LJIIIIZZ(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        Iterator<E> it = collection.iterator();
        it.getClass();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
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
        long jLIZ = this.p.LIZ();
        Segment<K, V>[] segmentArr = this.c;
        long j = -1;
        int i = 0;
        do {
            long j2 = 0;
            for (Segment<K, V> segment : segmentArr) {
                AtomicReferenceArray<C1GH7<K, V>> atomicReferenceArray = segment.table;
                for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                    for (C1GH7<K, V> next = atomicReferenceArray.get(i2); next != null; next = next.getNext()) {
                        V liveValue = segment.getLiveValue(next, jLIZ);
                        if (liveValue != null && this.f.equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
                j2 += segment.modCount;
            }
            if (j2 == j) {
                return false;
            }
            i++;
            j = j2;
        } while (i < 3);
        return false;
    }

    public LocalCache(CacheBuilder<? super K, ? super V> cacheBuilder) {
        long j;
        Queue<RemovalNotification<K, V>> concurrentLinkedQueue;
        AbstractC328510CnW abstractC328510CnW;
        boolean z;
        boolean z2;
        int i = cacheBuilder.LIZIZ;
        this.d = Math.min(i == -1 ? 4 : i, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        Strength strength = Strength.STRONG;
        C2333801GGx.LIZ(strength);
        this.g = strength;
        C2333801GGx.LIZ(strength);
        this.h = strength;
        C2333801GGx.LIZ(strength);
        Equivalence<Object> equivalenceDefaultEquivalence = strength.defaultEquivalence();
        C2333801GGx.LIZ(equivalenceDefaultEquivalence);
        this.e = equivalenceDefaultEquivalence;
        C2333801GGx.LIZ(strength);
        Equivalence<Object> equivalenceDefaultEquivalence2 = strength.defaultEquivalence();
        C2333801GGx.LIZ(equivalenceDefaultEquivalence2);
        this.f = equivalenceDefaultEquivalence2;
        if (cacheBuilder.LJ != 0 && cacheBuilder.LJFF != 0) {
            j = cacheBuilder.LIZJ;
        } else {
            j = 0;
        }
        this.i = j;
        CacheBuilder.OneWeigher oneWeigher = CacheBuilder.OneWeigher.INSTANCE;
        C2333801GGx.LIZ(oneWeigher);
        this.j = oneWeigher;
        long j2 = cacheBuilder.LJFF;
        this.k = j2 == -1 ? 0L : j2;
        long j3 = cacheBuilder.LJ;
        this.l = j3 == -1 ? 0L : j3;
        long j4 = cacheBuilder.LJI;
        this.f7876m = j4 != -1 ? j4 : 0L;
        CacheBuilder.NullListener nullListener = CacheBuilder.NullListener.INSTANCE;
        C2333801GGx.LIZ(nullListener);
        this.o = nullListener;
        if (nullListener == nullListener) {
            concurrentLinkedQueue = w;
        } else {
            concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        }
        this.n = concurrentLinkedQueue;
        int i2 = 0;
        int i3 = 1;
        if (!LJFF() && !LIZIZ()) {
            abstractC328510CnW = CacheBuilder.LJII;
        } else {
            abstractC328510CnW = AbstractC328510CnW.LIZ;
        }
        this.p = abstractC328510CnW;
        if (!LJIIIZ() && !LIZIZ()) {
            z = false;
        } else {
            z = true;
        }
        if (!LIZJ() && !LJFF()) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q = EntryFactory.getFactory(strength, z, z2);
        int i4 = cacheBuilder.LIZ;
        int iMin = Math.min(i4 == -1 ? 16 : i4, 1073741824);
        if (LIZ() && oneWeigher == oneWeigher) {
            iMin = (int) Math.min(iMin, j);
        }
        int i5 = 0;
        int i6 = 1;
        while (i6 < this.d && (!LIZ() || i6 * 20 <= this.i)) {
            i5++;
            i6 <<= 1;
        }
        this.b = 32 - i5;
        this.a = i6 - 1;
        this.c = new Segment[i6];
        int i7 = iMin / i6;
        while (i3 < (i7 * i6 < iMin ? i7 + 1 : i7)) {
            i3 <<= 1;
        }
        if (LIZ()) {
            long j5 = this.i;
            long j6 = i6;
            long j7 = (j5 / j6) + 1;
            long j8 = j5 % j6;
            while (true) {
                Segment<K, V>[] segmentArr = this.c;
                if (i2 < segmentArr.length) {
                    if (i2 == j8) {
                        j7--;
                    }
                    segmentArr[i2] = new Segment<>(this, i3, j7);
                    i2++;
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                Segment<K, V>[] segmentArr2 = this.c;
                if (i2 < segmentArr2.length) {
                    segmentArr2[i2] = new Segment<>(this, i3, -1L);
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V getOrDefault(Object obj, V v2) {
        V v3 = get(obj);
        if (v3 != null) {
            return v3;
        }
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k, V v2) {
        k.getClass();
        v2.getClass();
        int iLIZLLL = LIZLLL(k);
        return LJI(iLIZLLL).put(k, iLIZLLL, v2, false);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V putIfAbsent(K k, V v2) {
        k.getClass();
        v2.getClass();
        int iLIZLLL = LIZLLL(k);
        return LJI(iLIZLLL).put(k, iLIZLLL, v2, true);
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
    public final V replace(K k, V v2) {
        k.getClass();
        v2.getClass();
        int iLIZLLL = LIZLLL(k);
        return LJI(iLIZLLL).replace(k, iLIZLLL, v2);
    }

    public enum EntryFactory {
        STRONG { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory.1
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> newEntry(Segment<K, V> segment, K k, int i, C1GH7<K, V> c1gh7) {
                return new C1GHB(k, i, c1gh7);
            }
        },
        STRONG_ACCESS { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory.2
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> copyEntry(Segment<K, V> segment, C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
                C1GH7<K, V> c1gh7CopyEntry = super.copyEntry(segment, c1gh7, c1gh72);
                copyAccessEntry(c1gh7, c1gh7CopyEntry);
                return c1gh7CopyEntry;
            }

            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GH7<K, V> c1gh7) {
                return new C1GHB<K, V>(k, i, c1gh7) { // from class: X.1GHI
                    public volatile long e = Long.MAX_VALUE;
                    public C1GH7<K, V> f;
                    public C1GH7<K, V> g;

                    @Override // X.C1GHH, X.C1GH7
                    public final long getAccessTime() {
                        return this.e;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final C1GH7<K, V> getNextInAccessQueue() {
                        return this.f;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final C1GH7<K, V> getPreviousInAccessQueue() {
                        return this.g;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setAccessTime(long j) {
                        this.e = j;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setNextInAccessQueue(C1GH7<K, V> c1gh72) {
                        this.f = c1gh72;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setPreviousInAccessQueue(C1GH7<K, V> c1gh72) {
                        this.g = c1gh72;
                    }

                    {
                        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                        this.f = nullEntry;
                        this.g = nullEntry;
                    }
                };
            }
        },
        STRONG_WRITE { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory.3
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> copyEntry(Segment<K, V> segment, C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
                C1GH7<K, V> c1gh7CopyEntry = super.copyEntry(segment, c1gh7, c1gh72);
                copyWriteEntry(c1gh7, c1gh7CopyEntry);
                return c1gh7CopyEntry;
            }

            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GH7<K, V> c1gh7) {
                return new C1GHB<K, V>(k, i, c1gh7) { // from class: X.1GHK
                    public volatile long e = Long.MAX_VALUE;
                    public C1GH7<K, V> f;
                    public C1GH7<K, V> g;

                    @Override // X.C1GHH, X.C1GH7
                    public final C1GH7<K, V> getNextInWriteQueue() {
                        return this.f;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final C1GH7<K, V> getPreviousInWriteQueue() {
                        return this.g;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final long getWriteTime() {
                        return this.e;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setNextInWriteQueue(C1GH7<K, V> c1gh72) {
                        this.f = c1gh72;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setPreviousInWriteQueue(C1GH7<K, V> c1gh72) {
                        this.g = c1gh72;
                    }

                    @Override // X.C1GHH, X.C1GH7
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
        STRONG_ACCESS_WRITE { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory.4
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> copyEntry(Segment<K, V> segment, C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
                C1GH7<K, V> c1gh7CopyEntry = super.copyEntry(segment, c1gh7, c1gh72);
                copyAccessEntry(c1gh7, c1gh7CopyEntry);
                copyWriteEntry(c1gh7, c1gh7CopyEntry);
                return c1gh7CopyEntry;
            }

            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GH7<K, V> c1gh7) {
                return new C1GHB<K, V>(k, i, c1gh7) { // from class: X.1GHJ
                    public volatile long e = Long.MAX_VALUE;
                    public C1GH7<K, V> f;
                    public C1GH7<K, V> g;
                    public volatile long h;
                    public C1GH7<K, V> i;
                    public C1GH7<K, V> j;

                    @Override // X.C1GHH, X.C1GH7
                    public final long getAccessTime() {
                        return this.e;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final C1GH7<K, V> getNextInAccessQueue() {
                        return this.f;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final C1GH7<K, V> getNextInWriteQueue() {
                        return this.i;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final C1GH7<K, V> getPreviousInAccessQueue() {
                        return this.g;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final C1GH7<K, V> getPreviousInWriteQueue() {
                        return this.j;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final long getWriteTime() {
                        return this.h;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setAccessTime(long j) {
                        this.e = j;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setNextInAccessQueue(C1GH7<K, V> c1gh72) {
                        this.f = c1gh72;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setNextInWriteQueue(C1GH7<K, V> c1gh72) {
                        this.i = c1gh72;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setPreviousInAccessQueue(C1GH7<K, V> c1gh72) {
                        this.g = c1gh72;
                    }

                    @Override // X.C1GHH, X.C1GH7
                    public final void setPreviousInWriteQueue(C1GH7<K, V> c1gh72) {
                        this.j = c1gh72;
                    }

                    @Override // X.C1GHH, X.C1GH7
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
        WEAK { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory.5
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> newEntry(Segment<K, V> segment, K k, int i, C1GH7<K, V> c1gh7) {
                return new C1GH2(i, c1gh7, k, segment.keyReferenceQueue);
            }
        },
        WEAK_ACCESS { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory.6
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> copyEntry(Segment<K, V> segment, C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
                C1GH7<K, V> c1gh7CopyEntry = super.copyEntry(segment, c1gh7, c1gh72);
                copyAccessEntry(c1gh7, c1gh7CopyEntry);
                return c1gh7CopyEntry;
            }

            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GH7<K, V> c1gh7) {
                final ReferenceQueue<K> referenceQueue = segment.keyReferenceQueue;
                return new C1GH2<K, V>(i, c1gh7, k, referenceQueue) { // from class: X.1GHE
                    public volatile long d = Long.MAX_VALUE;
                    public C1GH7<K, V> e;
                    public C1GH7<K, V> f;

                    @Override // X.C1GH2, X.C1GH7
                    public final long getAccessTime() {
                        return this.d;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final C1GH7<K, V> getNextInAccessQueue() {
                        return this.e;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final C1GH7<K, V> getPreviousInAccessQueue() {
                        return this.f;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setAccessTime(long j) {
                        this.d = j;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setNextInAccessQueue(C1GH7<K, V> c1gh72) {
                        this.e = c1gh72;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setPreviousInAccessQueue(C1GH7<K, V> c1gh72) {
                        this.f = c1gh72;
                    }

                    {
                        LocalCache.NullEntry nullEntry = LocalCache.NullEntry.INSTANCE;
                        this.e = nullEntry;
                        this.f = nullEntry;
                    }
                };
            }
        },
        WEAK_WRITE { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory.7
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> copyEntry(Segment<K, V> segment, C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
                C1GH7<K, V> c1gh7CopyEntry = super.copyEntry(segment, c1gh7, c1gh72);
                copyWriteEntry(c1gh7, c1gh7CopyEntry);
                return c1gh7CopyEntry;
            }

            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GH7<K, V> c1gh7) {
                final ReferenceQueue<K> referenceQueue = segment.keyReferenceQueue;
                return new C1GH2<K, V>(i, c1gh7, k, referenceQueue) { // from class: X.1GHG
                    public volatile long d = Long.MAX_VALUE;
                    public C1GH7<K, V> e;
                    public C1GH7<K, V> f;

                    @Override // X.C1GH2, X.C1GH7
                    public final C1GH7<K, V> getNextInWriteQueue() {
                        return this.e;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final C1GH7<K, V> getPreviousInWriteQueue() {
                        return this.f;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final long getWriteTime() {
                        return this.d;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setNextInWriteQueue(C1GH7<K, V> c1gh72) {
                        this.e = c1gh72;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setPreviousInWriteQueue(C1GH7<K, V> c1gh72) {
                        this.f = c1gh72;
                    }

                    @Override // X.C1GH2, X.C1GH7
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
        WEAK_ACCESS_WRITE { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory.8
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> copyEntry(Segment<K, V> segment, C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
                C1GH7<K, V> c1gh7CopyEntry = super.copyEntry(segment, c1gh7, c1gh72);
                copyAccessEntry(c1gh7, c1gh7CopyEntry);
                copyWriteEntry(c1gh7, c1gh7CopyEntry);
                return c1gh7CopyEntry;
            }

            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.EntryFactory
            public <K, V> C1GH7<K, V> newEntry(Segment<K, V> segment, final K k, final int i, final C1GH7<K, V> c1gh7) {
                final ReferenceQueue<K> referenceQueue = segment.keyReferenceQueue;
                return new C1GH2<K, V>(i, c1gh7, k, referenceQueue) { // from class: X.1GHF
                    public volatile long d = Long.MAX_VALUE;
                    public C1GH7<K, V> e;
                    public C1GH7<K, V> f;
                    public volatile long g;
                    public C1GH7<K, V> h;
                    public C1GH7<K, V> i;

                    @Override // X.C1GH2, X.C1GH7
                    public final long getAccessTime() {
                        return this.d;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final C1GH7<K, V> getNextInAccessQueue() {
                        return this.e;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final C1GH7<K, V> getNextInWriteQueue() {
                        return this.h;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final C1GH7<K, V> getPreviousInAccessQueue() {
                        return this.f;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final C1GH7<K, V> getPreviousInWriteQueue() {
                        return this.i;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final long getWriteTime() {
                        return this.g;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setAccessTime(long j) {
                        this.d = j;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setNextInAccessQueue(C1GH7<K, V> c1gh72) {
                        this.e = c1gh72;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setNextInWriteQueue(C1GH7<K, V> c1gh72) {
                        this.h = c1gh72;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setPreviousInAccessQueue(C1GH7<K, V> c1gh72) {
                        this.f = c1gh72;
                    }

                    @Override // X.C1GH2, X.C1GH7
                    public final void setPreviousInWriteQueue(C1GH7<K, V> c1gh72) {
                        this.i = c1gh72;
                    }

                    @Override // X.C1GH2, X.C1GH7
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

        public abstract <K, V> C1GH7<K, V> newEntry(Segment<K, V> segment, K k, int i, C1GH7<K, V> c1gh7);

        public <K, V> void copyAccessEntry(C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
            c1gh72.setAccessTime(c1gh7.getAccessTime());
            C1GH7<K, V> previousInAccessQueue = c1gh7.getPreviousInAccessQueue();
            previousInAccessQueue.setNextInAccessQueue(c1gh72);
            c1gh72.setPreviousInAccessQueue(previousInAccessQueue);
            C1GH7<K, V> nextInAccessQueue = c1gh7.getNextInAccessQueue();
            c1gh72.setNextInAccessQueue(nextInAccessQueue);
            nextInAccessQueue.setPreviousInAccessQueue(c1gh72);
            NullEntry nullEntry = NullEntry.INSTANCE;
            c1gh7.setNextInAccessQueue(nullEntry);
            c1gh7.setPreviousInAccessQueue(nullEntry);
        }

        public <K, V> void copyWriteEntry(C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
            c1gh72.setWriteTime(c1gh7.getWriteTime());
            C1GH7<K, V> previousInWriteQueue = c1gh7.getPreviousInWriteQueue();
            previousInWriteQueue.setNextInWriteQueue(c1gh72);
            c1gh72.setPreviousInWriteQueue(previousInWriteQueue);
            C1GH7<K, V> nextInWriteQueue = c1gh7.getNextInWriteQueue();
            c1gh72.setNextInWriteQueue(nextInWriteQueue);
            nextInWriteQueue.setPreviousInWriteQueue(c1gh72);
            NullEntry nullEntry = NullEntry.INSTANCE;
            c1gh7.setNextInWriteQueue(nullEntry);
            c1gh7.setPreviousInWriteQueue(nullEntry);
        }

        EntryFactory(C346110Dao c346110Dao) {
        }

        public <K, V> C1GH7<K, V> copyEntry(Segment<K, V> segment, C1GH7<K, V> c1gh7, C1GH7<K, V> c1gh72) {
            return newEntry(segment, c1gh7.getKey(), c1gh7.getHash(), c1gh72);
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

    public final boolean LJ(C1GH7<K, V> c1gh7, long j) {
        c1gh7.getClass();
        if (LIZIZ() && j - c1gh7.getAccessTime() >= this.k) {
            return true;
        }
        if (LIZJ() && j - c1gh7.getWriteTime() >= this.l) {
            return true;
        }
        return false;
    }

    public enum Strength {
        STRONG { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.Strength.1
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.equals();
            }

            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.Strength
            public <K, V> C1GH4<K, V> referenceValue(Segment<K, V> segment, C1GH7<K, V> c1gh7, final V v, final int i) {
                if (i == 1) {
                    return new C1GHA(v);
                }
                return new C1GHA<K, V>(v, i) { // from class: X.1GHQ
                    public final int b;

                    @Override // X.C1GHA, X.C1GH4
                    public final int getWeight() {
                        return this.b;
                    }

                    {
                        this.b = i;
                    }
                };
            }
        },
        SOFT { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.Strength.2
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.Strength
            public <K, V> C1GH4<K, V> referenceValue(Segment<K, V> segment, C1GH7<K, V> c1gh7, V v, int i) {
                if (i == 1) {
                    return new C1GH5(segment.valueReferenceQueue, v, c1gh7);
                }
                return new C1GHD(i, c1gh7, v, segment.valueReferenceQueue);
            }
        },
        WEAK { // from class: com.bytedance.jedi.model.guava.cache.LocalCache.Strength.3
            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.bytedance.jedi.model.guava.cache.LocalCache.Strength
            public <K, V> C1GH4<K, V> referenceValue(Segment<K, V> segment, C1GH7<K, V> c1gh7, V v, int i) {
                if (i == 1) {
                    return new C1GH6(segment.valueReferenceQueue, v, c1gh7);
                }
                return new C1GHC(i, c1gh7, v, segment.valueReferenceQueue);
            }
        };

        Strength() {
            throw null;
        }

        public abstract Equivalence<Object> defaultEquivalence();

        public abstract <K, V> C1GH4<K, V> referenceValue(Segment<K, V> segment, C1GH7<K, V> c1gh7, V v, int i);

        Strength(C346110Dao c346110Dao) {
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(K k, V v2, V v3) {
        k.getClass();
        v3.getClass();
        if (v2 == null) {
            return false;
        }
        int iLIZLLL = LIZLLL(k);
        return LJI(iLIZLLL).replace(k, iLIZLLL, v2, v3);
    }
}
