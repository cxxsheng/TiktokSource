package com.google.common.collect;

import X.AbstractC212756187r;
import X.AbstractConcurrentMapC212716186d;
import X.AnonymousClass1854;
import X.C185E;
import X.C1I77;
import X.C1I7C;
import X.C1I7D;
import X.C1I7E;
import X.C1I7F;
import X.C1I7J;
import X.C1I7K;
import X.C1I7L;
import X.C1I7M;
import X.C1I7O;
import X.C1I7P;
import X.C1I7Q;
import X.C1I7R;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMaker;
import com.google.common.collect.MapMakerInternalMap;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.primitives.Ints;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes49.dex */
public class MapMakerInternalMap<K, V, E extends C1I7O<K, V, E>, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    public static final C1I7M<Object, Object, C1I7R> UNSET_WEAK_VALUE_REFERENCE = new C1I7M<Object, Object, C1I7R>() { // from class: X.1I7Q
        @Override // X.C1I7M
        public final /* bridge */ /* synthetic */ C1I7O LIZ() {
            return null;
        }

        @Override // X.C1I7M
        public final void clear() {
        }

        @Override // X.C1I7M
        public final Object get() {
            return null;
        }

        @Override // X.C1I7M
        public final C1I7M LIZIZ(ReferenceQueue referenceQueue, C1I7P c1i7p) {
            return this;
        }
    };
    public static final long serialVersionUID = 5;
    public final int concurrencyLevel;
    public final transient C1I77<K, V, E, S> entryHelper;
    public transient Set<Map.Entry<K, V>> entrySet;
    public final Equivalence<Object> keyEquivalence;
    public transient Set<K> keySet;
    public final transient int segmentMask;
    public final transient int segmentShift;
    public final transient Segment<K, V, E, S>[] segments;
    public transient Collection<V> values;

    public static int rehash(int i) {
        int i2 = i + ((i << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    /* loaded from: classes39.dex */
    public static abstract class AbstractSerializationProxy<K, V> extends AbstractConcurrentMapC212716186d<K, V> implements Serializable {
        public static final long serialVersionUID = 3;
        public final int concurrencyLevel;
        public transient ConcurrentMap<K, V> delegate;
        public final Equivalence<Object> keyEquivalence;
        public final Strength keyStrength;
        public final Equivalence<Object> valueEquivalence;
        public final Strength valueStrength;

        @Override // X.AbstractConcurrentMapC212716186d, X.AnonymousClass1855, X.AnonymousClass1856
        public ConcurrentMap<K, V> delegate() {
            return this.delegate;
        }

        @Override // X.AbstractConcurrentMapC212716186d, X.AnonymousClass1855, X.AnonymousClass1856
        public /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // X.AbstractConcurrentMapC212716186d, X.AnonymousClass1855, X.AnonymousClass1856
        public /* bridge */ /* synthetic */ Map delegate() {
            return delegate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void readEntries(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.delegate.put(object, objectInputStream.readObject());
            }
        }

        public void writeMapTo(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.delegate.size());
            for (Map.Entry<K, V> entry : this.delegate.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }

        public MapMaker readMapMaker(ObjectInputStream objectInputStream) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            int i = objectInputStream.readInt();
            MapMaker mapMaker = new MapMaker();
            int i2 = mapMaker.LIZIZ;
            boolean z6 = false;
            if (i2 == -1) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z, "initial capacity was already set to %s", i2);
            if (i >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Preconditions.checkArgument(z2);
            mapMaker.LIZIZ = i;
            mapMaker.LIZLLL(this.keyStrength);
            Strength strength = this.valueStrength;
            Strength strength2 = mapMaker.LJ;
            if (strength2 == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            Preconditions.checkState(z3, "Value strength was already set to %s", strength2);
            Preconditions.checkNotNull(strength);
            mapMaker.LJ = strength;
            if (strength != Strength.STRONG) {
                mapMaker.LIZ = true;
            }
            Equivalence<Object> equivalence = this.keyEquivalence;
            Equivalence<Object> equivalence2 = mapMaker.LJFF;
            if (equivalence2 == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            Preconditions.checkState(z4, "key equivalence was already set to %s", equivalence2);
            Preconditions.checkNotNull(equivalence);
            mapMaker.LJFF = equivalence;
            mapMaker.LIZ = true;
            int i3 = this.concurrencyLevel;
            int i4 = mapMaker.LIZJ;
            if (i4 == -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            Preconditions.checkState(z5, "concurrency level was already set to %s", i4);
            if (i3 > 0) {
                z6 = true;
            }
            Preconditions.checkArgument(z6);
            mapMaker.LIZJ = i3;
            return mapMaker;
        }

        public AbstractSerializationProxy(Strength strength, Strength strength2, Equivalence<Object> equivalence, Equivalence<Object> equivalence2, int i, ConcurrentMap<K, V> concurrentMap) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.concurrencyLevel = i;
            this.delegate = concurrentMap;
        }
    }

    public static abstract class Segment<K, V, E extends C1I7O<K, V, E>, S extends Segment<K, V, E, S>> extends ReentrantLock {
        public volatile int count;
        public final MapMakerInternalMap<K, V, E, S> map;
        public final int maxSegmentSize;
        public int modCount;
        public final AtomicInteger readCount = new AtomicInteger();
        public volatile AtomicReferenceArray<E> table;
        public int threshold;

        public abstract E castForTesting(C1I7O<K, V, ?> c1i7o);

        public void maybeClearReferenceQueues() {
        }

        public void maybeDrainReferenceQueues() {
        }

        public abstract S self();

        public void preWriteCleanup() {
            runLockedCleanup();
        }

        public void runCleanup() {
            runLockedCleanup();
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        public void runLockedCleanup() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public void clear() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, null);
                    }
                    maybeClearReferenceQueues();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                }
            }
        }

        public void expand() {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.count;
            AtomicReferenceArray<E> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                E next = atomicReferenceArray.get(i2);
                if (next != null) {
                    C1I7O next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        C1I7O c1i7o = next;
                        do {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                c1i7o = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        } while (next2 != null);
                        atomicReferenceArrayNewEntryArray.set(hash, c1i7o);
                        while (next != c1i7o) {
                            int hash3 = next.getHash() & length2;
                            C1I7O c1i7oCopyEntry = copyEntry(next, (C1I7O) atomicReferenceArrayNewEntryArray.get(hash3));
                            if (c1i7oCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, c1i7oCopyEntry);
                            } else {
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

        public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        public V getLiveValueForTesting(C1I7O<K, V, ?> c1i7o) {
            castForTesting(c1i7o);
            return getLiveValue(c1i7o);
        }

        public C1I7M<K, V, E> getWeakValueReferenceForTesting(C1I7O<K, V, ?> c1i7o) {
            throw new AssertionError();
        }

        public AtomicReferenceArray<E> newEntryArray(int i) {
            return new AtomicReferenceArray<>(i);
        }

        public boolean removeTableEntryForTesting(C1I7O<K, V, ?> c1i7o) {
            castForTesting(c1i7o);
            return removeEntryForTesting(c1i7o);
        }

        public static <K, V, E extends C1I7O<K, V, E>> boolean isCollected(E e) {
            if (e.getValue() == null) {
                return true;
            }
            return false;
        }

        public E getFirst(int i) {
            return this.table.get(i & (r1.length() - 1));
        }

        public void drainKeyReferenceQueue(ReferenceQueue<K> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll != null) {
                    this.map.reclaimKey((C1I7O) referencePoll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        public void drainValueReferenceQueue(ReferenceQueue<V> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll != null) {
                    this.map.reclaimValue((C1I7M) referencePoll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        public V getLiveValue(E e) {
            if (e.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v = (V) e.getValue();
            if (v == null) {
                tryDrainReferenceQueues();
                return null;
            }
            return v;
        }

        public void initTable(AtomicReferenceArray<E> atomicReferenceArray) {
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.threshold = length;
            if (length == this.maxSegmentSize) {
                this.threshold = length + 1;
            }
            this.table = atomicReferenceArray;
        }

        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i = 0; i < length; i++) {
                        for (E next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next);
                            if (liveValue != null && this.map.valueEquivalence().equivalent(obj, liveValue)) {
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

        public boolean removeEntryForTesting(E e) {
            int hash = e.getHash();
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = hash & (atomicReferenceArray.length() - 1);
            C1I7O c1i7o = (C1I7O) atomicReferenceArray.get(length);
            for (C1I7O next = c1i7o; next != null; next = next.getNext()) {
                if (next == e) {
                    this.modCount++;
                    C1I7O c1i7oRemoveFromChain = removeFromChain(c1i7o, next);
                    int i = this.count - 1;
                    atomicReferenceArray.set(length, c1i7oRemoveFromChain);
                    this.count = i;
                    return true;
                }
            }
            return false;
        }

        public E getLiveEntry(Object obj, int i) {
            return (E) getEntry(obj, i);
        }

        public C1I7M<K, V, E> newWeakValueReferenceForTesting(C1I7O<K, V, ?> c1i7o, V v) {
            throw new AssertionError();
        }

        public void setWeakValueReferenceForTesting(C1I7O<K, V, ?> c1i7o, C1I7M<K, V, ? extends C1I7O<K, V, ?>> c1i7m) {
            throw new AssertionError();
        }

        public E copyEntry(E e, E e2) {
            C1I77<K, V, E, S> c1i77 = this.map.entryHelper;
            self();
            return (E) c1i77.LIZJ(this, e, e2);
        }

        public E removeFromChainForTesting(C1I7O<K, V, ?> c1i7o, C1I7O<K, V, ?> c1i7o2) {
            castForTesting(c1i7o);
            castForTesting(c1i7o2);
            return (E) removeFromChain(c1i7o, c1i7o2);
        }

        public void setTableEntryForTesting(int i, C1I7O<K, V, ?> c1i7o) {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            castForTesting(c1i7o);
            atomicReferenceArray.set(i, c1i7o);
        }

        public void setValue(E e, V v) {
            C1I77<K, V, E, S> c1i77 = this.map.entryHelper;
            self();
            c1i77.LJ(this, e, v);
        }

        public void setValueForTesting(C1I7O<K, V, ?> c1i7o, V v) {
            C1I77<K, V, E, S> c1i77 = this.map.entryHelper;
            self();
            castForTesting(c1i7o);
            c1i77.LJ(this, c1i7o, v);
        }

        public boolean containsKey(Object obj, int i) {
            try {
                boolean z = false;
                if (this.count == 0) {
                    return false;
                }
                C1I7O liveEntry = getLiveEntry(obj, i);
                if (liveEntry != null) {
                    if (liveEntry.getValue() != null) {
                        z = true;
                    }
                }
                return z;
            } finally {
                postReadCleanup();
            }
        }

        public E copyForTesting(C1I7O<K, V, ?> c1i7o, C1I7O<K, V, ?> c1i7o2) {
            C1I77<K, V, E, S> c1i77 = this.map.entryHelper;
            self();
            castForTesting(c1i7o);
            castForTesting(c1i7o2);
            return (E) c1i77.LIZJ(this, c1i7o, c1i7o2);
        }

        public V get(Object obj, int i) {
            try {
                C1I7O liveEntry = getLiveEntry(obj, i);
                if (liveEntry == null) {
                    postReadCleanup();
                    return null;
                }
                V v = (V) liveEntry.getValue();
                if (v == null) {
                    tryDrainReferenceQueues();
                }
                return v;
            } finally {
                postReadCleanup();
            }
        }

        public E removeFromChain(E e, E e2) {
            int i = this.count;
            E e3 = (E) e2.getNext();
            while (e != e2) {
                C1I7O c1i7oCopyEntry = copyEntry(e, e3);
                if (c1i7oCopyEntry != null) {
                    e3 = (E) c1i7oCopyEntry;
                } else {
                    i--;
                }
                e = (E) e.getNext();
            }
            this.count = i;
            return e3;
        }

        public E getEntry(Object obj, int i) {
            if (this.count != 0) {
                for (E e = (E) getFirst(i); e != null; e = (E) e.getNext()) {
                    if (e.getHash() == i) {
                        Object key = e.getKey();
                        if (key == null) {
                            tryDrainReferenceQueues();
                        } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                            return e;
                        }
                    }
                }
                return null;
            }
            return null;
        }

        public boolean reclaimKey(E e, int i) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = i & (atomicReferenceArray.length() - 1);
                C1I7O c1i7o = (C1I7O) atomicReferenceArray.get(length);
                for (C1I7O next = c1i7o; next != null; next = next.getNext()) {
                    if (next == e) {
                        this.modCount++;
                        C1I7O c1i7oRemoveFromChain = removeFromChain(c1i7o, next);
                        int i2 = this.count - 1;
                        atomicReferenceArray.set(length, c1i7oRemoveFromChain);
                        this.count = i2;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        public V remove(Object obj, int i) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1I7O c1i7o = (C1I7O) atomicReferenceArray.get(length);
                for (C1I7O next = c1i7o; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        V v = (V) next.getValue();
                        if (v == null && !isCollected(next)) {
                            return null;
                        }
                        this.modCount++;
                        C1I7O c1i7oRemoveFromChain = removeFromChain(c1i7o, next);
                        int i2 = this.count - 1;
                        atomicReferenceArray.set(length, c1i7oRemoveFromChain);
                        this.count = i2;
                        return v;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public E newEntryForTesting(K k, int i, C1I7O<K, V, ?> c1i7o) {
            C1I77<K, V, E, S> c1i77 = this.map.entryHelper;
            self();
            castForTesting(c1i7o);
            return (E) c1i77.LJFF(this, k, i, c1i7o);
        }

        public Segment(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i, int i2) {
            this.map = mapMakerInternalMap;
            this.maxSegmentSize = i2;
            initTable(newEntryArray(i));
        }

        public boolean clearValueForTesting(K k, int i, C1I7M<K, V, ? extends C1I7O<K, V, ?>> c1i7m) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1I7O c1i7o = (C1I7O) atomicReferenceArray.get(length);
                for (C1I7O next = c1i7o; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        if (((C1I7P) next).getValueReference() != c1i7m) {
                            return false;
                        }
                        atomicReferenceArray.set(length, removeFromChain(c1i7o, next));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean reclaimValue(K k, int i, C1I7M<K, V, E> c1i7m) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1I7O c1i7o = (C1I7O) atomicReferenceArray.get(length);
                for (C1I7O next = c1i7o; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        if (((C1I7P) next).getValueReference() != c1i7m) {
                            return false;
                        }
                        this.modCount++;
                        C1I7O c1i7oRemoveFromChain = removeFromChain(c1i7o, next);
                        int i2 = this.count - 1;
                        atomicReferenceArray.set(length, c1i7oRemoveFromChain);
                        this.count = i2;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
        
            if (r8.map.valueEquivalence().equivalent(r11, r4.getValue()) == false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            r6 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
        
            if (isCollected(r4) != false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            r8.modCount++;
            r1 = removeFromChain(r5, r4);
            r0 = r8.count - 1;
            r3.set(r2, r1);
            r8.count = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
        
            return r6;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean remove(java.lang.Object r9, int r10, java.lang.Object r11) {
            /*
                r8 = this;
                r8.lock()
                r8.preWriteCleanup()     // Catch: java.lang.Throwable -> L6b
                java.util.concurrent.atomic.AtomicReferenceArray<E extends X.1I7O<K, V, E>> r3 = r8.table     // Catch: java.lang.Throwable -> L6b
                int r2 = r3.length()     // Catch: java.lang.Throwable -> L6b
                r7 = 1
                int r2 = r2 - r7
                r2 = r2 & r10
                java.lang.Object r5 = r3.get(r2)     // Catch: java.lang.Throwable -> L6b
                X.1I7O r5 = (X.C1I7O) r5     // Catch: java.lang.Throwable -> L6b
                r4 = r5
            L16:
                r6 = 0
                if (r4 == 0) goto L67
                java.lang.Object r1 = r4.getKey()     // Catch: java.lang.Throwable -> L6b
                int r0 = r4.getHash()     // Catch: java.lang.Throwable -> L6b
                if (r0 != r10) goto L40
                if (r1 == 0) goto L40
                com.google.common.collect.MapMakerInternalMap<K, V, E extends X.1I7O<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap$Segment<K, V, E, S>> r0 = r8.map     // Catch: java.lang.Throwable -> L6b
                com.google.common.base.Equivalence<java.lang.Object> r0 = r0.keyEquivalence     // Catch: java.lang.Throwable -> L6b
                boolean r0 = r0.equivalent(r9, r1)     // Catch: java.lang.Throwable -> L6b
                if (r0 == 0) goto L40
                java.lang.Object r1 = r4.getValue()     // Catch: java.lang.Throwable -> L6b
                com.google.common.collect.MapMakerInternalMap<K, V, E extends X.1I7O<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap$Segment<K, V, E, S>> r0 = r8.map     // Catch: java.lang.Throwable -> L6b
                com.google.common.base.Equivalence r0 = r0.valueEquivalence()     // Catch: java.lang.Throwable -> L6b
                boolean r0 = r0.equivalent(r11, r1)     // Catch: java.lang.Throwable -> L6b
                if (r0 == 0) goto L47
                goto L45
            L40:
                X.1I7O r4 = r4.getNext()     // Catch: java.lang.Throwable -> L6b
                goto L16
            L45:
                r6 = 1
                goto L51
            L47:
                boolean r0 = isCollected(r4)     // Catch: java.lang.Throwable -> L6b
                if (r0 != 0) goto L51
                r8.unlock()
                return r6
            L51:
                int r0 = r8.modCount     // Catch: java.lang.Throwable -> L6b
                int r0 = r0 + 1
                r8.modCount = r0     // Catch: java.lang.Throwable -> L6b
                X.1I7O r1 = r8.removeFromChain(r5, r4)     // Catch: java.lang.Throwable -> L6b
                int r0 = r8.count     // Catch: java.lang.Throwable -> L6b
                int r0 = r0 - r7
                r3.set(r2, r1)     // Catch: java.lang.Throwable -> L6b
                r8.count = r0     // Catch: java.lang.Throwable -> L6b
                r8.unlock()
                return r6
            L67:
                r8.unlock()
                return r6
            L6b:
                r0 = move-exception
                r8.unlock()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.MapMakerInternalMap.Segment.remove(java.lang.Object, int, java.lang.Object):boolean");
        }

        public V replace(K k, int i, V v) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1I7O c1i7o = (C1I7O) atomicReferenceArray.get(length);
                for (C1I7O next = c1i7o; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        V v2 = (V) next.getValue();
                        if (v2 == null) {
                            if (isCollected(next)) {
                                this.modCount++;
                                C1I7O c1i7oRemoveFromChain = removeFromChain(c1i7o, next);
                                int i2 = this.count - 1;
                                atomicReferenceArray.set(length, c1i7oRemoveFromChain);
                                this.count = i2;
                            }
                            return null;
                        }
                        this.modCount++;
                        setValue(next, v);
                        return v2;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public V put(K k, int i, V v, boolean z) {
            lock();
            try {
                preWriteCleanup();
                int i2 = this.count + 1;
                if (i2 > this.threshold) {
                    expand();
                    i2 = this.count + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1I7O c1i7o = (C1I7O) atomicReferenceArray.get(length);
                for (C1I7O next = c1i7o; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        V v2 = (V) next.getValue();
                        if (v2 == null) {
                            this.modCount++;
                            setValue(next, v);
                            this.count = this.count;
                            return null;
                        }
                        if (z) {
                            return v2;
                        }
                        this.modCount++;
                        setValue(next, v);
                        return v2;
                    }
                }
                this.modCount++;
                C1I77<K, V, E, S> c1i77 = this.map.entryHelper;
                self();
                C1I7O c1i7oLJFF = c1i77.LJFF(this, k, i, c1i7o);
                setValue(c1i7oLJFF, v);
                atomicReferenceArray.set(length, c1i7oLJFF);
                this.count = i2;
                return null;
            } finally {
                unlock();
            }
        }

        public boolean replace(K k, int i, V v, V v2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                C1I7O c1i7o = (C1I7O) atomicReferenceArray.get(length);
                for (C1I7O next = c1i7o; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        Object value = next.getValue();
                        if (value == null) {
                            if (isCollected(next)) {
                                this.modCount++;
                                C1I7O c1i7oRemoveFromChain = removeFromChain(c1i7o, next);
                                int i2 = this.count - 1;
                                atomicReferenceArray.set(length, c1i7oRemoveFromChain);
                                this.count = i2;
                            }
                            return false;
                        }
                        if (!this.map.valueEquivalence().equivalent(v, value)) {
                            return false;
                        }
                        this.modCount++;
                        setValue(next, v2);
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }
    }

    /* loaded from: classes39.dex */
    public static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        public static final long serialVersionUID = 3;

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).LIZJ();
            readEntries(objectInputStream);
        }

        public SerializationProxy(Strength strength, Strength strength2, Equivalence<Object> equivalence, Equivalence<Object> equivalence2, int i, ConcurrentMap<K, V> concurrentMap) {
            super(strength, strength2, equivalence, equivalence2, i, concurrentMap);
        }
    }

    public static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, C1I7D<K, V>, StrongKeyWeakValueSegment<K, V>> {
        public final ReferenceQueue<V> queueForValues;

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ Segment self() {
            self();
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7D<K, V> castForTesting(C1I7O<K, V, ?> c1i7o) {
            return (C1I7D) c1i7o;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7M<K, V, C1I7D<K, V>> getWeakValueReferenceForTesting(C1I7O<K, V, ?> c1i7o) {
            return castForTesting((C1I7O) c1i7o).d;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7M<K, V, C1I7D<K, V>> newWeakValueReferenceForTesting(C1I7O<K, V, ?> c1i7o, V v) {
            return new C1I7F(this.queueForValues, v, castForTesting((C1I7O) c1i7o));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(C1I7O<K, V, ?> c1i7o, C1I7M<K, V, ? extends C1I7O<K, V, ?>> c1i7m) {
            C1I7D<K, V> c1i7dCastForTesting = castForTesting((C1I7O) c1i7o);
            C1I7M<K, V, C1I7D<K, V>> c1i7m2 = c1i7dCastForTesting.d;
            c1i7dCastForTesting.d = c1i7m;
            c1i7m2.clear();
        }

        public StrongKeyWeakValueSegment(MapMakerInternalMap<K, V, C1I7D<K, V>, StrongKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
            this.queueForValues = new ReferenceQueue<>();
        }
    }

    public static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, C1I7K<K>, WeakKeyDummyValueSegment<K>> {
        public final ReferenceQueue<K> queueForKeys;

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ Segment self() {
            self();
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7K<K> castForTesting(C1I7O<K, MapMaker.Dummy, ?> c1i7o) {
            return (C1I7K) c1i7o;
        }

        public WeakKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, C1I7K<K>, WeakKeyDummyValueSegment<K>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
            this.queueForKeys = new ReferenceQueue<>();
        }
    }

    public static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, C1I7E<K, V>, WeakKeyStrongValueSegment<K, V>> {
        public final ReferenceQueue<K> queueForKeys;

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ Segment self() {
            self();
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7E<K, V> castForTesting(C1I7O<K, V, ?> c1i7o) {
            return (C1I7E) c1i7o;
        }

        public WeakKeyStrongValueSegment(MapMakerInternalMap<K, V, C1I7E<K, V>, WeakKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
            this.queueForKeys = new ReferenceQueue<>();
        }
    }

    public static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, C1I7C<K, V>, WeakKeyWeakValueSegment<K, V>> {
        public final ReferenceQueue<K> queueForKeys;
        public final ReferenceQueue<V> queueForValues;

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ Segment self() {
            self();
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7C<K, V> castForTesting(C1I7O<K, V, ?> c1i7o) {
            return (C1I7C) c1i7o;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7M<K, V, C1I7C<K, V>> getWeakValueReferenceForTesting(C1I7O<K, V, ?> c1i7o) {
            return castForTesting((C1I7O) c1i7o).c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7M<K, V, C1I7C<K, V>> newWeakValueReferenceForTesting(C1I7O<K, V, ?> c1i7o, V v) {
            return new C1I7F(this.queueForValues, v, castForTesting((C1I7O) c1i7o));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(C1I7O<K, V, ?> c1i7o, C1I7M<K, V, ? extends C1I7O<K, V, ?>> c1i7m) {
            C1I7C<K, V> c1i7cCastForTesting = castForTesting((C1I7O) c1i7o);
            C1I7M<K, V, C1I7C<K, V>> c1i7m2 = c1i7cCastForTesting.c;
            c1i7cCastForTesting.c = c1i7m;
            c1i7m2.clear();
        }

        public WeakKeyWeakValueSegment(MapMakerInternalMap<K, V, C1I7C<K, V>, WeakKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
            this.queueForKeys = new ReferenceQueue<>();
            this.queueForValues = new ReferenceQueue<>();
        }
    }

    /* loaded from: classes39.dex */
    public final class x extends AnonymousClass1854<K, V> {
        public final K a;
        public V b;

        @Override // X.AnonymousClass1854, java.util.Map.Entry
        public final K getKey() {
            return this.a;
        }

        @Override // X.AnonymousClass1854, java.util.Map.Entry
        public final V getValue() {
            return this.b;
        }

        @Override // X.AnonymousClass1854, java.util.Map.Entry
        public final int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        @Override // X.AnonymousClass1854, java.util.Map.Entry
        public final V setValue(V v) {
            V v2 = (V) MapMakerInternalMap.this.put(this.a, v);
            this.b = v;
            return v2;
        }

        @Override // X.AnonymousClass1854, java.util.Map.Entry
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

        public x(K k, V v) {
            this.a = k;
            this.b = v;
        }
    }

    public static <K, V, E extends C1I7O<K, V, E>> C1I7M<K, V, E> unsetWeakValueReference() {
        return (C1I7M<K, V, E>) UNSET_WEAK_VALUE_REFERENCE;
    }

    public static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, C1I7L<K>, StrongKeyDummyValueSegment<K>> {
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ Segment self() {
            self();
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7L<K> castForTesting(C1I7O<K, MapMaker.Dummy, ?> c1i7o) {
            return (C1I7L) c1i7o;
        }

        public StrongKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, C1I7L<K>, StrongKeyDummyValueSegment<K>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }
    }

    public static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, C1I7J<K, V>, StrongKeyStrongValueSegment<K, V>> {
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ Segment self() {
            self();
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C1I7J<K, V> castForTesting(C1I7O<K, V, ?> c1i7o) {
            return (C1I7J) c1i7o;
        }

        public StrongKeyStrongValueSegment(MapMakerInternalMap<K, V, C1I7J<K, V>, StrongKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }
    }

    public abstract class g<T> implements Iterator<T> {
        public int a;
        public int b = -1;
        public Segment<K, V, E, S> c;
        public AtomicReferenceArray<E> d;
        public E e;
        public MapMakerInternalMap<K, V, E, S>.x f;
        public MapMakerInternalMap<K, V, E, S>.x g;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f != null) {
                return true;
            }
            return false;
        }

        public final MapMakerInternalMap<K, V, E, S>.x LIZJ() {
            MapMakerInternalMap<K, V, E, S>.x xVar = this.f;
            if (xVar != null) {
                this.g = xVar;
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
            C185E.LIZJ(z);
            MapMakerInternalMap.this.remove(this.g.a);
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
                java.util.concurrent.atomic.AtomicReferenceArray<E extends X.1I7O<K, V, E>> r1 = r3.d
                int r0 = r2 + (-1)
                r3.b = r0
                java.lang.Object r0 = r1.get(r2)
                X.1I7O r0 = (X.C1I7O) r0
                r3.e = r0
                if (r0 == 0) goto L0
                boolean r0 = r3.LIZIZ(r0)
                r1 = 1
                if (r0 != 0) goto L31
                E extends X.1I7O<K, V, E> r0 = r3.e
                if (r0 == 0) goto L0
            L20:
                X.1I7O r0 = r0.getNext()
                r3.e = r0
                if (r0 == 0) goto L0
                boolean r0 = r3.LIZIZ(r0)
                if (r0 != 0) goto L31
                E extends X.1I7O<K, V, E> r0 = r3.e
                goto L20
            L31:
                return r1
            L32:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.MapMakerInternalMap.g.LIZLLL():boolean");
        }

        public final void LIZ() {
            this.f = null;
            E e = this.e;
            if (e != null) {
                while (true) {
                    E e2 = (E) e.getNext();
                    this.e = e2;
                    if (e2 == null) {
                        break;
                    } else if (LIZIZ(e2)) {
                        return;
                    } else {
                        e = this.e;
                    }
                }
            }
            if (LIZLLL()) {
                return;
            }
            while (true) {
                int i = this.a;
                if (i >= 0) {
                    Segment<K, V, E, S>[] segmentArr = MapMakerInternalMap.this.segments;
                    this.a = i - 1;
                    Segment<K, V, E, S> segment = segmentArr[i];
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

        public g() {
            this.a = MapMakerInternalMap.this.segments.length - 1;
            LIZ();
        }

        public final boolean LIZIZ(E e) {
            try {
                Object key = e.getKey();
                Object liveValue = MapMakerInternalMap.this.getLiveValue(e);
                if (liveValue != null) {
                    this.f = new x(key, liveValue);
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

    public Strength keyStrength() {
        return this.entryHelper.LIZ();
    }

    public Strength valueStrength() {
        return this.entryHelper.LIZIZ();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V, E, S> segment : this.segments) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set == null) {
            AbstractC212756187r<Map.Entry<K, V>> abstractC212756187r = new AbstractC212756187r<Map.Entry<K, V>>() { // from class: X.1I73
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final void clear() {
                    this.a.clear();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean isEmpty() {
                    return this.a.isEmpty();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public final Iterator<Map.Entry<K, V>> iterator() {
                    final MapMakerInternalMap mapMakerInternalMap = this.a;
                    return new MapMakerInternalMap<K, V, E, S>.g<Map.Entry<K, V>>(mapMakerInternalMap) { // from class: X.1I74
                        @Override // java.util.Iterator
                        public final Object next() {
                            return LIZJ();
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final int size() {
                    return this.a.size();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean remove(Object obj) {
                    Map.Entry entry;
                    Object key;
                    if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || !this.a.remove(key, entry.getValue())) {
                        return false;
                    }
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean contains(Object obj) {
                    Map.Entry entry;
                    Object key;
                    Object obj2;
                    if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = this.a.get(key)) == null || !this.a.valueEquivalence().equivalent(entry.getValue(), obj2)) {
                        return false;
                    }
                    return true;
                }
            };
            this.entrySet = abstractC212756187r;
            return abstractC212756187r;
        }
        return set;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set == null) {
            AbstractC212756187r<K> abstractC212756187r = new AbstractC212756187r<K>() { // from class: X.1I72
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final void clear() {
                    this.a.clear();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean isEmpty() {
                    return this.a.isEmpty();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public final Iterator<K> iterator() {
                    final MapMakerInternalMap mapMakerInternalMap = this.a;
                    return new MapMakerInternalMap<K, V, E, S>.g<K>(mapMakerInternalMap) { // from class: X.1I75
                        @Override // java.util.Iterator
                        public final K next() {
                            return LIZJ().a;
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final int size() {
                    return this.a.size();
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
            this.keySet = abstractC212756187r;
            return abstractC212756187r;
        }
        return set;
    }

    public Equivalence<Object> valueEquivalence() {
        return this.entryHelper.LIZIZ().defaultEquivalence();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection == null) {
            AbstractCollection<V> abstractCollection = new AbstractCollection<V>() { // from class: X.1I4e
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
                    final MapMakerInternalMap mapMakerInternalMap = this.a;
                    return new MapMakerInternalMap<K, V, E, S>.g<V>(mapMakerInternalMap) { // from class: X.1I76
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
                    return MapMakerInternalMap.toArrayList(this).toArray();
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final boolean contains(Object obj) {
                    return this.a.containsValue(obj);
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final <T> T[] toArray(T[] tArr) {
                    return (T[]) MapMakerInternalMap.toArrayList(this).toArray(tArr);
                }
            };
            this.values = abstractCollection;
            return abstractCollection;
        }
        return collection;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j = 0;
        for (int i = 0; i < this.segments.length; i++) {
            j += r5[i].count;
        }
        return Ints.LIZ(j);
    }

    public Object writeReplace() {
        return new SerializationProxy(this.entryHelper.LIZ(), this.entryHelper.LIZIZ(), this.keyEquivalence, this.entryHelper.LIZIZ().defaultEquivalence(), this.concurrencyLevel, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V, E, S>[] segmentArr = this.segments;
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

    public final Segment<K, V, E, S>[] newSegmentArray(int i) {
        return new Segment[i];
    }

    public V getLiveValue(E e) {
        V v;
        if (e.getKey() == null || (v = (V) e.getValue()) == null) {
            return null;
        }
        return v;
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    public void reclaimKey(E e) {
        int hash = e.getHash();
        segmentFor(hash).reclaimKey(e, hash);
    }

    public Segment<K, V, E, S> segmentFor(int i) {
        return this.segments[(i >>> this.segmentShift) & this.segmentMask];
    }

    public static <E> ArrayList<E> toArrayList(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        Iterators.LIZ(arrayList, collection.iterator());
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).containsKey(obj, iHash);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).get(obj, iHash);
    }

    public E getEntry(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return (E) segmentFor(iHash).getEntry(obj, iHash);
    }

    public boolean isLiveForTesting(C1I7O<K, V, ?> c1i7o) {
        if (segmentFor(c1i7o.getHash()).getLiveValueForTesting(c1i7o) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reclaimValue(C1I7M<K, V, E> c1i7m) {
        C1I7O c1i7oLIZ = c1i7m.LIZ();
        int hash = c1i7oLIZ.getHash();
        segmentFor(hash).reclaimValue(c1i7oLIZ.getKey(), hash, c1i7m);
    }

    public static <K> MapMakerInternalMap<K, MapMaker.Dummy, ? extends C1I7O<K, MapMaker.Dummy, ?>, ?> createWithDummyValues(MapMaker mapMaker) {
        Strength strengthLIZ = mapMaker.LIZ();
        Strength strength = Strength.STRONG;
        if (strengthLIZ == strength && mapMaker.LIZIZ() == strength) {
            return new MapMakerInternalMap<>(mapMaker, new C1I77<K, MapMaker.Dummy, C1I7L<K>, StrongKeyDummyValueSegment<K>>() { // from class: X.1I7H
                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZ() {
                    return MapMakerInternalMap.Strength.STRONG;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZIZ() {
                    return MapMakerInternalMap.Strength.STRONG;
                }

                @Override // X.C1I77
                public final /* bridge */ /* synthetic */ void LJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, MapMaker.Dummy dummy) {
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Segment LIZLLL(MapMakerInternalMap mapMakerInternalMap, int i, int i2) {
                    return new MapMakerInternalMap.StrongKeyDummyValueSegment(mapMakerInternalMap, i, i2);
                }

                @Override // X.C1I77
                public final C1I7O LIZJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, C1I7O c1i7o2) {
                    C1I7N c1i7n = (C1I7N) c1i7o;
                    c1i7n.getClass();
                    return new C1I7L(c1i7n.a, c1i7n.b, (C1I7L) c1i7o2);
                }

                @Override // X.C1I77
                public final C1I7O LJFF(MapMakerInternalMap.Segment segment, Object obj, int i, C1I7O c1i7o) {
                    return new C1I7L(obj, i, (C1I7L) c1i7o);
                }
            });
        }
        Strength strengthLIZ2 = mapMaker.LIZ();
        Strength strength2 = Strength.WEAK;
        if (strengthLIZ2 == strength2 && mapMaker.LIZIZ() == strength) {
            return new MapMakerInternalMap<>(mapMaker, new C1I77<K, MapMaker.Dummy, C1I7K<K>, WeakKeyDummyValueSegment<K>>() { // from class: X.1I78
                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZ() {
                    return MapMakerInternalMap.Strength.WEAK;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZIZ() {
                    return MapMakerInternalMap.Strength.STRONG;
                }

                @Override // X.C1I77
                public final /* bridge */ /* synthetic */ void LJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, MapMaker.Dummy dummy) {
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Segment LIZLLL(MapMakerInternalMap mapMakerInternalMap, int i, int i2) {
                    return new MapMakerInternalMap.WeakKeyDummyValueSegment(mapMakerInternalMap, i, i2);
                }

                @Override // X.C1I77
                public final C1I7O LIZJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, C1I7O c1i7o2) {
                    MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
                    C1I7G c1i7g = (C1I7G) c1i7o;
                    C1I7K c1i7k = (C1I7K) c1i7o2;
                    if (c1i7g.get() == null) {
                        return null;
                    }
                    return new C1I7K(weakKeyDummyValueSegment.queueForKeys, c1i7g.get(), c1i7g.a, c1i7k);
                }

                @Override // X.C1I77
                public final C1I7O LJFF(MapMakerInternalMap.Segment segment, Object obj, int i, C1I7O c1i7o) {
                    return new C1I7K(((MapMakerInternalMap.WeakKeyDummyValueSegment) segment).queueForKeys, obj, i, (C1I7K) c1i7o);
                }
            });
        }
        if (mapMaker.LIZIZ() == strength2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash);
    }

    public static <K, V> MapMakerInternalMap<K, V, ? extends C1I7O<K, V, ?>, ?> create(MapMaker mapMaker) {
        Strength strengthLIZ = mapMaker.LIZ();
        Strength strength = Strength.STRONG;
        if (strengthLIZ == strength && mapMaker.LIZIZ() == strength) {
            return new MapMakerInternalMap<>(mapMaker, new C1I77<K, V, C1I7J<K, V>, StrongKeyStrongValueSegment<K, V>>() { // from class: X.1I7I
                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZ() {
                    return MapMakerInternalMap.Strength.STRONG;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZIZ() {
                    return MapMakerInternalMap.Strength.STRONG;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Segment LIZLLL(MapMakerInternalMap mapMakerInternalMap, int i, int i2) {
                    return new MapMakerInternalMap.StrongKeyStrongValueSegment(mapMakerInternalMap, i, i2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1I77
                public final void LJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, Object obj) {
                    ((C1I7J) c1i7o).d = obj;
                }

                @Override // X.C1I77
                public final C1I7O LIZJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, C1I7O c1i7o2) {
                    C1I7J c1i7j = (C1I7J) c1i7o;
                    c1i7j.getClass();
                    C1I7J c1i7j2 = new C1I7J(c1i7j.a, c1i7j.b, (C1I7J) c1i7o2);
                    c1i7j2.d = c1i7j.d;
                    return c1i7j2;
                }

                @Override // X.C1I77
                public final C1I7O LJFF(MapMakerInternalMap.Segment segment, Object obj, int i, C1I7O c1i7o) {
                    return new C1I7J(obj, i, (C1I7J) c1i7o);
                }
            });
        }
        if (mapMaker.LIZ() == strength && mapMaker.LIZIZ() == Strength.WEAK) {
            return new MapMakerInternalMap<>(mapMaker, new C1I77<K, V, C1I7D<K, V>, StrongKeyWeakValueSegment<K, V>>() { // from class: X.1I7B
                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZ() {
                    return MapMakerInternalMap.Strength.STRONG;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZIZ() {
                    return MapMakerInternalMap.Strength.WEAK;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Segment LIZLLL(MapMakerInternalMap mapMakerInternalMap, int i, int i2) {
                    return new MapMakerInternalMap.StrongKeyWeakValueSegment(mapMakerInternalMap, i, i2);
                }

                @Override // X.C1I77
                public final void LJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, Object obj) {
                    C1I7D c1i7d = (C1I7D) c1i7o;
                    ReferenceQueue<V> referenceQueue = ((MapMakerInternalMap.StrongKeyWeakValueSegment) segment).queueForValues;
                    C1I7M<K, V, C1I7D<K, V>> c1i7m = c1i7d.d;
                    c1i7d.d = new C1I7F(referenceQueue, obj, c1i7d);
                    c1i7m.clear();
                }

                @Override // X.C1I77
                public final C1I7O LIZJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, C1I7O c1i7o2) {
                    MapMakerInternalMap.StrongKeyWeakValueSegment strongKeyWeakValueSegment = (MapMakerInternalMap.StrongKeyWeakValueSegment) segment;
                    C1I7D c1i7d = (C1I7D) c1i7o;
                    C1I7D c1i7d2 = (C1I7D) c1i7o2;
                    if (MapMakerInternalMap.Segment.isCollected(c1i7d)) {
                        return null;
                    }
                    ReferenceQueue<V> referenceQueue = strongKeyWeakValueSegment.queueForValues;
                    c1i7d.getClass();
                    C1I7D c1i7d3 = new C1I7D(c1i7d.a, c1i7d.b, c1i7d2);
                    c1i7d3.d = c1i7d.d.LIZIZ(referenceQueue, c1i7d3);
                    return c1i7d3;
                }

                @Override // X.C1I77
                public final C1I7O LJFF(MapMakerInternalMap.Segment segment, Object obj, int i, C1I7O c1i7o) {
                    return new C1I7D(obj, i, (C1I7D) c1i7o);
                }
            });
        }
        Strength strengthLIZ2 = mapMaker.LIZ();
        Strength strength2 = Strength.WEAK;
        if (strengthLIZ2 == strength2 && mapMaker.LIZIZ() == strength) {
            return new MapMakerInternalMap<>(mapMaker, new C1I77<K, V, C1I7E<K, V>, WeakKeyStrongValueSegment<K, V>>() { // from class: X.1I79
                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZ() {
                    return MapMakerInternalMap.Strength.WEAK;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZIZ() {
                    return MapMakerInternalMap.Strength.STRONG;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Segment LIZLLL(MapMakerInternalMap mapMakerInternalMap, int i, int i2) {
                    return new MapMakerInternalMap.WeakKeyStrongValueSegment(mapMakerInternalMap, i, i2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1I77
                public final void LJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, Object obj) {
                    ((C1I7E) c1i7o).c = obj;
                }

                @Override // X.C1I77
                public final C1I7O LIZJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, C1I7O c1i7o2) {
                    MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
                    C1I7E c1i7e = (C1I7E) c1i7o;
                    C1I7E c1i7e2 = (C1I7E) c1i7o2;
                    if (c1i7e.get() == null) {
                        return null;
                    }
                    C1I7E c1i7e3 = new C1I7E(weakKeyStrongValueSegment.queueForKeys, c1i7e.get(), c1i7e.a, c1i7e2);
                    c1i7e3.c = c1i7e.c;
                    return c1i7e3;
                }

                @Override // X.C1I77
                public final C1I7O LJFF(MapMakerInternalMap.Segment segment, Object obj, int i, C1I7O c1i7o) {
                    return new C1I7E(((MapMakerInternalMap.WeakKeyStrongValueSegment) segment).queueForKeys, obj, i, (C1I7E) c1i7o);
                }
            });
        }
        if (mapMaker.LIZ() == strength2 && mapMaker.LIZIZ() == strength2) {
            return new MapMakerInternalMap<>(mapMaker, new C1I77<K, V, C1I7C<K, V>, WeakKeyWeakValueSegment<K, V>>() { // from class: X.1I7A
                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZ() {
                    return MapMakerInternalMap.Strength.WEAK;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Strength LIZIZ() {
                    return MapMakerInternalMap.Strength.WEAK;
                }

                @Override // X.C1I77
                public final MapMakerInternalMap.Segment LIZLLL(MapMakerInternalMap mapMakerInternalMap, int i, int i2) {
                    return new MapMakerInternalMap.WeakKeyWeakValueSegment(mapMakerInternalMap, i, i2);
                }

                @Override // X.C1I77
                public final void LJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, Object obj) {
                    C1I7C c1i7c = (C1I7C) c1i7o;
                    ReferenceQueue<V> referenceQueue = ((MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForValues;
                    C1I7M<K, V, C1I7C<K, V>> c1i7m = c1i7c.c;
                    c1i7c.c = new C1I7F(referenceQueue, obj, c1i7c);
                    c1i7m.clear();
                }

                @Override // X.C1I77
                public final C1I7O LIZJ(MapMakerInternalMap.Segment segment, C1I7O c1i7o, C1I7O c1i7o2) {
                    MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
                    C1I7C c1i7c = (C1I7C) c1i7o;
                    C1I7C c1i7c2 = (C1I7C) c1i7o2;
                    if (c1i7c.get() != null && !MapMakerInternalMap.Segment.isCollected(c1i7c)) {
                        ReferenceQueue<K> referenceQueue = weakKeyWeakValueSegment.queueForKeys;
                        ReferenceQueue<V> referenceQueue2 = weakKeyWeakValueSegment.queueForValues;
                        C1I7C c1i7c3 = new C1I7C(referenceQueue, c1i7c.get(), c1i7c.a, c1i7c2);
                        c1i7c3.c = c1i7c.c.LIZIZ(referenceQueue2, c1i7c3);
                        return c1i7c3;
                    }
                    return null;
                }

                @Override // X.C1I77
                public final C1I7O LJFF(MapMakerInternalMap.Segment segment, Object obj, int i, C1I7O c1i7o) {
                    return new C1I7C(((MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForKeys, obj, i, (C1I7C) c1i7o);
                }
            });
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j = -1;
        int i = 0;
        do {
            long j2 = 0;
            for (Segment<K, V, E, S> segment : segmentArr) {
                AtomicReferenceArray<E> atomicReferenceArray = segment.table;
                for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                    for (E next = atomicReferenceArray.get(i2); next != null; next = next.getNext()) {
                        V liveValue = segment.getLiveValue(next);
                        if (liveValue != null && valueEquivalence().equivalent(obj, liveValue)) {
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

    public Segment<K, V, E, S> createSegment(int i, int i2) {
        return this.entryHelper.LIZLLL(this, i, i2);
    }

    public E copyEntry(E e, E e2) {
        return (E) segmentFor(e.getHash()).copyEntry(e, e2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Preconditions.checkNotNull(k);
        Preconditions.checkNotNull(v);
        int iHash = hash(k);
        return segmentFor(iHash).put(k, iHash, v, false);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k, V v) {
        Preconditions.checkNotNull(k);
        Preconditions.checkNotNull(v);
        int iHash = hash(k);
        return segmentFor(iHash).put(k, iHash, v, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            int iHash = hash(obj);
            return segmentFor(iHash).remove(obj, iHash, obj2);
        }
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k, V v) {
        Preconditions.checkNotNull(k);
        Preconditions.checkNotNull(v);
        int iHash = hash(k);
        return segmentFor(iHash).replace(k, iHash, v);
    }

    public MapMakerInternalMap(MapMaker mapMaker, C1I77<K, V, E, S> c1i77) {
        int i = mapMaker.LIZJ;
        this.concurrencyLevel = Math.min(i == -1 ? 4 : i, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        this.keyEquivalence = (Equivalence) MoreObjects.firstNonNull(mapMaker.LJFF, mapMaker.LIZ().defaultEquivalence());
        this.entryHelper = c1i77;
        int i2 = mapMaker.LIZIZ;
        int iMin = Math.min(i2 == -1 ? 16 : i2, 1073741824);
        int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        int i6 = 0;
        while (i5 < this.concurrencyLevel) {
            i6++;
            i5 <<= 1;
        }
        this.segmentShift = 32 - i6;
        this.segmentMask = i5 - 1;
        this.segments = newSegmentArray(i5);
        int i7 = iMin / i5;
        while (i3 < (i5 * i7 < iMin ? i7 + 1 : i7)) {
            i3 <<= 1;
        }
        while (true) {
            Segment<K, V, E, S>[] segmentArr = this.segments;
            if (i4 < segmentArr.length) {
                segmentArr[i4] = createSegment(i3, -1);
                i4++;
            } else {
                return;
            }
        }
    }

    public enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.equals();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }
        };

        Strength() {
            throw null;
        }

        public abstract Equivalence<Object> defaultEquivalence();

        Strength(C1I7Q c1i7q) {
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k, V v, V v2) {
        Preconditions.checkNotNull(k);
        Preconditions.checkNotNull(v2);
        if (v == null) {
            return false;
        }
        int iHash = hash(k);
        return segmentFor(iHash).replace(k, iHash, v, v2);
    }
}
