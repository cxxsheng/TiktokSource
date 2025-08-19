package com.facebook.imagepipeline.memory;

import X.C1889150z9S;
import X.C1889730zAO;
import X.C1890720zBz;
import X.C1890770zC4;
import X.InterfaceC1888860z8z;
import X.InterfaceC1889020z9F;
import X.InterfaceC1890790zC6;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.MemoryTrimType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* loaded from: classes32.dex */
public abstract class BasePool<V> implements InterfaceC1888860z8z<V> {
    public final Class<?> a = getClass();
    public final InterfaceC1889020z9F b;
    public final C1889730zAO c;
    public final SparseArray<C1890720zBz<V>> d;
    public boolean e;
    public final C1890770zC4 f;
    public final C1890770zC4 g;
    public final InterfaceC1890790zC6 h;
    public final Set<V> mInUseValues;

    public abstract V LIZ(int i);

    public abstract void LIZLLL(V v);

    public abstract int LJI(int i);

    public abstract int LJII(V v);

    public abstract int LJIIIIZZ(int i);

    public final synchronized void LIZJ() {
        boolean z;
        if (LJIIJ() && this.g.LIZIZ != 0) {
            z = false;
        } else {
            z = true;
        }
        Preconditions.checkState(z);
    }

    public final synchronized boolean LJIIJ() {
        boolean z;
        if (this.f.LIZIZ + this.g.LIZIZ > this.c.maxSizeSoftCap) {
            z = true;
            this.h.onSoftCapReached();
        } else {
            z = false;
        }
        return z;
    }

    public final synchronized void LJIIZILJ() {
        if (LJIIJ()) {
            LJIILLIIL(this.c.maxSizeSoftCap);
        }
    }

    public final void LJIILIIL() {
        if (FLog.isLoggable(2)) {
            FLog.v(this.a, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.f.LIZ), Integer.valueOf(this.f.LIZIZ), Integer.valueOf(this.g.LIZ), Integer.valueOf(this.g.LIZIZ));
        }
    }

    public final List<C1890720zBz<V>> LJIILL() {
        ArrayList arrayList = new ArrayList(this.d.size());
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            C1890720zBz<V> c1890720zBzValueAt = this.d.valueAt(i);
            int i2 = c1890720zBzValueAt.mItemSize;
            int i3 = c1890720zBzValueAt.mMaxLength;
            int inUseCount = c1890720zBzValueAt.getInUseCount();
            if (((LinkedList) c1890720zBzValueAt.LIZ).size() > 0) {
                arrayList.add(c1890720zBzValueAt);
            }
            SparseArray<C1890720zBz<V>> sparseArray = this.d;
            LJIIIIZZ(i2);
            sparseArray.setValueAt(i, new C1890720zBz<>(i2, i3, inUseCount, this.c.fixBucketsReinitialization));
        }
        return arrayList;
    }

    public boolean LJIIJJI(V v) {
        Preconditions.checkNotNull(v);
        return true;
    }

    public final synchronized C1890720zBz<V> LJFF(int i) {
        return this.d.get(i);
    }

    public synchronized V LJIIIZ(C1890720zBz<V> c1890720zBz) {
        return c1890720zBz.get();
    }

    public static class InvalidSizeException extends RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        public InvalidSizeException(Object obj) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid size: ");
            sb.append(obj.toString());
            super(StringBuilderCache.release(sb));
        }
    }

    public C1890720zBz<V> LJIILJJIL(int i) {
        LJIIIIZZ(i);
        return new C1890720zBz<>(i, UserPublishActiveness.INVALID_VALUE, 0, this.c.fixBucketsReinitialization);
    }

    public final synchronized boolean LIZIZ(int i) {
        C1889730zAO c1889730zAO = this.c;
        int i2 = c1889730zAO.maxSizeHardCap;
        int i3 = this.f.LIZIZ;
        if (i > i2 - i3) {
            this.h.onHardCapReached();
            return false;
        }
        int i4 = c1889730zAO.maxSizeSoftCap;
        if (i > i4 - (i3 + this.g.LIZIZ)) {
            LJIILLIIL(i4 - i);
        }
        if (i > i2 - (this.f.LIZIZ + this.g.LIZIZ)) {
            this.h.onHardCapReached();
            return false;
        }
        return true;
    }

    public final synchronized C1890720zBz<V> LJ(int i) {
        C1890720zBz<V> c1890720zBz = this.d.get(i);
        if (c1890720zBz == null && this.e) {
            if (FLog.isLoggable(2)) {
                FLog.v(this.a, "creating new bucket %s", Integer.valueOf(i));
            }
            C1890720zBz<V> c1890720zBzLJIILJJIL = LJIILJJIL(i);
            this.d.put(i, c1890720zBzLJIILJJIL);
            return c1890720zBzLJIILJJIL;
        }
        return c1890720zBz;
    }

    public final synchronized void LJIIL(SparseIntArray sparseIntArray) {
        Preconditions.checkNotNull(sparseIntArray);
        this.d.clear();
        SparseIntArray sparseIntArray2 = this.c.bucketSizes;
        if (sparseIntArray2 != null) {
            for (int i = 0; i < sparseIntArray2.size(); i++) {
                int iKeyAt = sparseIntArray2.keyAt(i);
                int iValueAt = sparseIntArray2.valueAt(i);
                int i2 = sparseIntArray.get(iKeyAt, 0);
                SparseArray<C1890720zBz<V>> sparseArray = this.d;
                LJIIIIZZ(iKeyAt);
                sparseArray.put(iKeyAt, new C1890720zBz<>(iKeyAt, iValueAt, i2, this.c.fixBucketsReinitialization));
            }
            this.e = false;
        } else {
            this.e = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.facebook.imagepipeline.memory.BasePool, com.facebook.imagepipeline.memory.BasePool<V>] */
    @Override // com.facebook.common.memory.MemoryTrimmable
    public void trim(MemoryTrimType memoryTrimType) {
        int i;
        ArrayList arrayListLJIILL;
        synchronized (this) {
            if (this.c.fixBucketsReinitialization) {
                arrayListLJIILL = LJIILL();
            } else {
                ArrayList arrayList = new ArrayList(this.d.size());
                SparseIntArray sparseIntArray = new SparseIntArray();
                for (int i2 = 0; i2 < this.d.size(); i2++) {
                    C1890720zBz<V> c1890720zBzValueAt = this.d.valueAt(i2);
                    if (((LinkedList) c1890720zBzValueAt.LIZ).size() > 0) {
                        arrayList.add(c1890720zBzValueAt);
                    }
                    sparseIntArray.put(this.d.keyAt(i2), c1890720zBzValueAt.getInUseCount());
                }
                LJIIL(sparseIntArray);
                arrayListLJIILL = arrayList;
            }
            this.g.reset();
            LJIILIIL();
        }
        for (i = 0; i < arrayListLJIILL.size(); i++) {
            C1890720zBz c1890720zBz = (C1890720zBz) arrayListLJIILL.get(i);
            while (true) {
                Object objPop = c1890720zBz.pop();
                if (objPop == null) {
                    break;
                } else {
                    LIZLLL(objPop);
                }
            }
        }
    }

    public final synchronized void LJIILLIIL(int i) {
        int i2 = this.f.LIZIZ;
        int i3 = this.g.LIZIZ;
        int iMin = Math.min((i2 + i3) - i, i3);
        if (iMin <= 0) {
            return;
        }
        if (FLog.isLoggable(2)) {
            FLog.v(this.a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i), Integer.valueOf(this.f.LIZIZ + this.g.LIZIZ), Integer.valueOf(iMin));
        }
        LJIILIIL();
        for (int i4 = 0; i4 < this.d.size() && iMin > 0; i4++) {
            C1890720zBz<V> c1890720zBzValueAt = this.d.valueAt(i4);
            do {
                V vPop = c1890720zBzValueAt.pop();
                if (vPop != null) {
                    LIZLLL(vPop);
                    int i5 = c1890720zBzValueAt.mItemSize;
                    iMin -= i5;
                    this.g.decrement(i5);
                }
            } while (iMin > 0);
        }
        LJIILIIL();
        if (FLog.isLoggable(2)) {
            FLog.v(this.a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i), Integer.valueOf(this.f.LIZIZ + this.g.LIZIZ));
        }
    }

    @Override // X.InterfaceC1888860z8z
    public V get(int i) throws Throwable {
        V vLIZ;
        V vLJIIIZ;
        LIZJ();
        int iLJI = LJI(i);
        synchronized (this) {
            C1890720zBz<V> c1890720zBzLJ = LJ(iLJI);
            if (c1890720zBzLJ != null && (vLJIIIZ = LJIIIZ(c1890720zBzLJ)) != null) {
                Preconditions.checkState(this.mInUseValues.add(vLJIIIZ));
                int iLJII = LJII(vLJIIIZ);
                LJIIIIZZ(iLJII);
                this.f.increment(iLJII);
                this.g.decrement(iLJII);
                this.h.onValueReuse(iLJII);
                LJIILIIL();
                if (FLog.isLoggable(2)) {
                    FLog.v(this.a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(vLJIIIZ)), Integer.valueOf(iLJII));
                }
                return vLJIIIZ;
            }
            LJIIIIZZ(iLJI);
            if (LIZIZ(iLJI)) {
                this.f.increment(iLJI);
                if (c1890720zBzLJ != null) {
                    c1890720zBzLJ.incrementInUseCount();
                }
                try {
                    vLIZ = LIZ(iLJI);
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f.decrement(iLJI);
                        C1890720zBz<V> c1890720zBzLJ2 = LJ(iLJI);
                        if (c1890720zBzLJ2 != null) {
                            c1890720zBzLJ2.decrementInUseCount();
                        }
                        if (!Error.class.isInstance(th)) {
                            if (!RuntimeException.class.isInstance(th)) {
                                vLIZ = null;
                            } else {
                                throw ((Throwable) RuntimeException.class.cast(th));
                            }
                        } else {
                            throw ((Throwable) Error.class.cast(th));
                        }
                    }
                }
                synchronized (this) {
                    Preconditions.checkState(this.mInUseValues.add(vLIZ));
                    LJIIZILJ();
                    this.h.onAlloc(iLJI);
                    LJIILIIL();
                    if (FLog.isLoggable(2)) {
                        FLog.v(this.a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(vLIZ)), Integer.valueOf(iLJI));
                    }
                }
                return vLIZ;
            }
            throw new PoolSizeViolationException(this.c.maxSizeHardCap, this.f.LIZIZ, this.g.LIZIZ, iLJI);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0089 A[Catch: all -> 0x00ab, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0018, B:7:0x003b, B:8:0x003e, B:11:0x0042, B:13:0x0048, B:15:0x004e, B:17:0x0054, B:19:0x006c, B:20:0x0080, B:21:0x0083, B:23:0x0089, B:24:0x009c), top: B:29:0x000b }] */
    @Override // X.InterfaceC1888860z8z, com.facebook.common.references.ResourceReleaser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void release(V r7) {
        /*
            r6 = this;
            com.facebook.common.internal.Preconditions.checkNotNull(r7)
            int r4 = r6.LJII(r7)
            r6.LJIIIIZZ(r4)
            monitor-enter(r6)
            X.0zBz r2 = r6.LJFF(r4)     // Catch: java.lang.Throwable -> Lab
            java.util.Set<V> r0 = r6.mInUseValues     // Catch: java.lang.Throwable -> Lab
            boolean r0 = r0.remove(r7)     // Catch: java.lang.Throwable -> Lab
            r1 = 2
            if (r0 != 0) goto L40
            java.lang.Class<?> r5 = r6.a     // Catch: java.lang.Throwable -> Lab
            java.lang.String r3 = "release (free, value unrecognized) (object, size) = (%x, %s)"
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lab
            int r0 = java.lang.System.identityHashCode(r7)     // Catch: java.lang.Throwable -> Lab
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lab
            r0 = 0
            r2[r0] = r1     // Catch: java.lang.Throwable -> Lab
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lab
            r0 = 1
            r2[r0] = r1     // Catch: java.lang.Throwable -> Lab
            com.facebook.common.logging.FLog.e(r5, r3, r2)     // Catch: java.lang.Throwable -> Lab
            r6.LIZLLL(r7)     // Catch: java.lang.Throwable -> Lab
            X.0zC6 r0 = r6.h     // Catch: java.lang.Throwable -> Lab
            r0.onFree(r4)     // Catch: java.lang.Throwable -> Lab
        L3b:
            r6.LJIILIIL()     // Catch: java.lang.Throwable -> Lab
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lab
            goto Laa
        L40:
            if (r2 == 0) goto L83
            boolean r0 = r2.isMaxLengthExceeded()     // Catch: java.lang.Throwable -> Lab
            if (r0 != 0) goto L80
            boolean r0 = r6.LJIIJ()     // Catch: java.lang.Throwable -> Lab
            if (r0 != 0) goto L80
            boolean r0 = r6.LJIIJJI(r7)     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto L80
            r2.release(r7)     // Catch: java.lang.Throwable -> Lab
            X.0zC4 r0 = r6.g     // Catch: java.lang.Throwable -> Lab
            r0.increment(r4)     // Catch: java.lang.Throwable -> Lab
            X.0zC4 r0 = r6.f     // Catch: java.lang.Throwable -> Lab
            r0.decrement(r4)     // Catch: java.lang.Throwable -> Lab
            X.0zC6 r0 = r6.h     // Catch: java.lang.Throwable -> Lab
            r0.onValueRelease(r4)     // Catch: java.lang.Throwable -> Lab
            boolean r0 = com.facebook.common.logging.FLog.isLoggable(r1)     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto L3b
            java.lang.Class<?> r3 = r6.a     // Catch: java.lang.Throwable -> Lab
            java.lang.String r2 = "release (reuse) (object, size) = (%x, %s)"
            int r0 = java.lang.System.identityHashCode(r7)     // Catch: java.lang.Throwable -> Lab
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lab
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lab
            com.facebook.common.logging.FLog.v(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lab
            goto L3b
        L80:
            r2.decrementInUseCount()     // Catch: java.lang.Throwable -> Lab
        L83:
            boolean r0 = com.facebook.common.logging.FLog.isLoggable(r1)     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto L9c
            java.lang.Class<?> r3 = r6.a     // Catch: java.lang.Throwable -> Lab
            java.lang.String r2 = "release (free) (object, size) = (%x, %s)"
            int r0 = java.lang.System.identityHashCode(r7)     // Catch: java.lang.Throwable -> Lab
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lab
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lab
            com.facebook.common.logging.FLog.v(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lab
        L9c:
            r6.LIZLLL(r7)     // Catch: java.lang.Throwable -> Lab
            X.0zC4 r0 = r6.f     // Catch: java.lang.Throwable -> Lab
            r0.decrement(r4)     // Catch: java.lang.Throwable -> Lab
            X.0zC6 r0 = r6.h     // Catch: java.lang.Throwable -> Lab
            r0.onFree(r4)     // Catch: java.lang.Throwable -> Lab
            goto L3b
        Laa:
            return
        Lab:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lab
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.memory.BasePool.release(java.lang.Object):void");
    }

    public BasePool(InterfaceC1889020z9F interfaceC1889020z9F, C1889730zAO c1889730zAO, InterfaceC1890790zC6 interfaceC1890790zC6) {
        Preconditions.checkNotNull(interfaceC1889020z9F);
        this.b = interfaceC1889020z9F;
        Preconditions.checkNotNull(c1889730zAO);
        C1889730zAO c1889730zAO2 = c1889730zAO;
        this.c = c1889730zAO2;
        C1889150z9S.setMaxSizeHardCap(c1889730zAO2.maxSizeHardCap);
        Preconditions.checkNotNull(interfaceC1890790zC6);
        this.h = interfaceC1890790zC6;
        SparseArray<C1890720zBz<V>> sparseArray = new SparseArray<>();
        this.d = sparseArray;
        if (c1889730zAO2.fixBucketsReinitialization) {
            synchronized (this) {
                SparseIntArray sparseIntArray = c1889730zAO2.bucketSizes;
                if (sparseIntArray != null) {
                    sparseArray.clear();
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        int iKeyAt = sparseIntArray.keyAt(i);
                        int iValueAt = sparseIntArray.valueAt(i);
                        SparseArray<C1890720zBz<V>> sparseArray2 = this.d;
                        LJIIIIZZ(iKeyAt);
                        sparseArray2.put(iKeyAt, new C1890720zBz<>(iKeyAt, iValueAt, 0, this.c.fixBucketsReinitialization));
                    }
                    this.e = false;
                } else {
                    this.e = true;
                }
            }
        } else {
            LJIIL(new SparseIntArray(0));
        }
        this.mInUseValues = Collections.newSetFromMap(new IdentityHashMap());
        this.g = new C1890770zC4();
        this.f = new C1890770zC4();
    }

    public static class PoolSizeViolationException extends RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        public PoolSizeViolationException(int i, int i2, int i3, int i4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Pool hard cap violation? Hard cap = ");
            sb.append(i);
            sb.append(" Used size = ");
            sb.append(i2);
            sb.append(" Free size = ");
            sb.append(i3);
            sb.append(" Request size = ");
            sb.append(i4);
            super(StringBuilderCache.release(sb));
        }
    }
}
