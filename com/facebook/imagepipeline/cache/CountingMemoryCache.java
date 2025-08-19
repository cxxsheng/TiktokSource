package com.facebook.imagepipeline.cache;

import X.C1886910z5q;
import X.C1888470z8M;
import X.C1889410z9s;
import X.C1890650zBs;
import X.C1890660zBt;
import X.InterfaceC1885200z35;
import X.InterfaceC1889430z9u;
import X.InterfaceC1890420zBV;
import X.InterfaceC1890710zBy;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.memory.MemoryTrimType;
import com.facebook.common.memory.MemoryTrimmable;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes32.dex */
public class CountingMemoryCache<K, V> implements MemoryCache<K, V>, MemoryTrimmable {
    public static final long PARAMS_INTERCHECK_INTERVAL_MS = TimeUnit.MINUTES.toMillis(5);
    public static boolean isForceRunInSubThread;
    public final InterfaceC1890420zBV mCacheTrimStrategy;
    public final C1890650zBs<K, C1890660zBt<K, V>> mCachedEntries;
    public final C1890650zBs<K, C1890660zBt<K, V>> mExclusiveEntries;
    public MemoryCacheParams mMemoryCacheParams;
    public final Supplier<MemoryCacheParams> mMemoryCacheParamsSupplier;
    public final InterfaceC1890710zBy<V> mValueDescriptor;
    public final Map<Bitmap, Object> mOtherEntries = new WeakHashMap();
    public long mLastCacheParamsCheck = SystemClock.uptimeMillis();

    public C1890650zBs<K, C1890660zBt<K, V>> getCachedEntries() {
        return this.mCachedEntries;
    }

    public synchronized int getCount() {
        return this.mCachedEntries.getCount();
    }

    public synchronized int getEvictionQueueCount() {
        return this.mExclusiveEntries.getCount();
    }

    public synchronized int getEvictionQueueSizeInBytes() {
        return this.mExclusiveEntries.getSizeInBytes();
    }

    public synchronized int getSizeInBytes() {
        return this.mCachedEntries.getSizeInBytes();
    }

    public synchronized int getInUseCount() {
        return this.mCachedEntries.getCount() - this.mExclusiveEntries.getCount();
    }

    public synchronized int getInUseSizeInBytes() {
        return this.mCachedEntries.getSizeInBytes() - this.mExclusiveEntries.getSizeInBytes();
    }

    public void clear() {
        ArrayList<C1890660zBt<K, V>> arrayListClear;
        ArrayList<C1890660zBt<K, V>> arrayListClear2;
        synchronized (this) {
            arrayListClear = this.mExclusiveEntries.clear();
            arrayListClear2 = this.mCachedEntries.clear();
            makeOrphans(arrayListClear2);
        }
        maybeClose(arrayListClear2);
        maybeNotifyExclusiveEntryRemoval(arrayListClear);
        maybeUpdateCacheParams();
        if (this.mMemoryCacheParams.mOptReuseMemoryCache) {
            C1888470z8M.clearReuseBitmapCacheMap();
        }
    }

    public void maybeEvictEntries() {
        synchronized (this) {
            MemoryCacheParams memoryCacheParams = this.mMemoryCacheParams;
            int iMin = Math.min(memoryCacheParams.maxEvictionQueueEntries, memoryCacheParams.maxCacheEntries - getInUseCount());
            MemoryCacheParams memoryCacheParams2 = this.mMemoryCacheParams;
            trimExclusivelyOwnedEntries(iMin, Math.min(memoryCacheParams2.maxEvictionQueueSize, memoryCacheParams2.getMaxCacheSize() - getInUseSizeInBytes()));
        }
    }

    public synchronized void maybeUpdateCacheParams() {
        if (this.mLastCacheParamsCheck + PARAMS_INTERCHECK_INTERVAL_MS > SystemClock.uptimeMillis()) {
            return;
        }
        this.mLastCacheParamsCheck = SystemClock.uptimeMillis();
        this.mMemoryCacheParams = this.mMemoryCacheParamsSupplier.get();
    }

    private InterfaceC1890710zBy<C1890660zBt<K, V>> wrapValueDescriptor(final InterfaceC1890710zBy<V> interfaceC1890710zBy) {
        return new InterfaceC1890710zBy<C1890660zBt<K, V>>() { // from class: X.0zBw
            @Override // X.InterfaceC1890710zBy
            public int getSizeInBytes(C1890660zBt<K, V> c1890660zBt) {
                return interfaceC1890710zBy.getSizeInBytes(c1890660zBt.valueRef.get());
            }
        };
    }

    public static <K, V> void maybeNotifyExclusiveEntryInsertion(C1890660zBt<K, V> c1890660zBt) {
        InterfaceC1889430z9u<K> interfaceC1889430z9u;
        if (c1890660zBt != null && (interfaceC1889430z9u = c1890660zBt.observer) != null) {
            ((C1889410z9s) interfaceC1889430z9u).onExclusivityChanged((Object) c1890660zBt.key, true);
        }
    }

    public static <K, V> void maybeNotifyExclusiveEntryRemoval(C1890660zBt<K, V> c1890660zBt) {
        InterfaceC1889430z9u<K> interfaceC1889430z9u;
        if (c1890660zBt != null && (interfaceC1889430z9u = c1890660zBt.observer) != null) {
            ((C1889410z9s) interfaceC1889430z9u).onExclusivityChanged((Object) c1890660zBt.key, false);
        }
    }

    public synchronized boolean contains(K k) {
        return this.mCachedEntries.contains(k);
    }

    private synchronized void makeOrphan(C1890660zBt<K, V> c1890660zBt) {
        boolean z;
        if (!this.mMemoryCacheParams.mMemoryCacheOpt) {
            Preconditions.checkNotNull(c1890660zBt);
            if (!c1890660zBt.isOrphan) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z);
        } else if (c1890660zBt != null) {
        }
        c1890660zBt.isOrphan = true;
    }

    private synchronized void makeOrphans(ArrayList<C1890660zBt<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<C1890660zBt<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                makeOrphan(it.next());
            }
        }
    }

    private void maybeClose(ArrayList<C1890660zBt<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<C1890660zBt<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                CloseableReference.closeSafely((CloseableReference<?>) referenceToClose(it.next()));
            }
        }
    }

    private void maybeNotifyExclusiveEntryRemoval(ArrayList<C1890660zBt<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<C1890660zBt<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                maybeNotifyExclusiveEntryRemoval(it.next());
            }
        }
    }

    private synchronized CloseableReference<V> newClientReference(final C1890660zBt<K, V> c1890660zBt) {
        increaseClientCount(c1890660zBt);
        return CloseableReference.of(c1890660zBt.valueRef.get(), new ResourceReleaser<V>() { // from class: X.0z6C
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.facebook.common.references.ResourceReleaser
            public void release(V v) {
                if (v instanceof CloseableStaticBitmap) {
                    C1887100z69.LIZIZ().release(((CloseableBitmap) v).getUnderlyingBitmap());
                }
                this.b.releaseClientReference(c1890660zBt);
            }
        });
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public synchronized boolean contains(InterfaceC1885200z35<K> interfaceC1885200z35) {
        return !this.mCachedEntries.getMatchingEntries(interfaceC1885200z35).isEmpty();
    }

    public synchronized void decreaseClientCountNew(C1890660zBt<K, V> c1890660zBt) {
        boolean z;
        Preconditions.checkNotNull(c1890660zBt);
        if (!this.mMemoryCacheParams.mMemoryCacheOpt) {
            if (c1890660zBt.clientCount > 0) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z);
            c1890660zBt.clientCount = 0;
        }
    }

    public synchronized boolean maybeAddToExclusives(C1890660zBt<K, V> c1890660zBt) {
        if (c1890660zBt == null) {
            return false;
        }
        if (c1890660zBt.isOrphan || c1890660zBt.clientCount != 0) {
            return false;
        }
        this.mExclusiveEntries.put(c1890660zBt.key, c1890660zBt);
        return true;
    }

    public synchronized CloseableReference<V> referenceToClose(C1890660zBt<K, V> c1890660zBt) {
        CloseableReference<V> closeableReference;
        if (!this.mMemoryCacheParams.mMemoryCacheOpt) {
            Preconditions.checkNotNull(c1890660zBt);
        }
        if (c1890660zBt != null && c1890660zBt.isOrphan && c1890660zBt.clientCount == 0) {
            closeableReference = c1890660zBt.valueRef;
        } else {
            closeableReference = null;
        }
        return closeableReference;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean canCacheNewValue(V r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            X.0zBy<V> r0 = r4.mValueDescriptor     // Catch: java.lang.Throwable -> L2a
            int r3 = r0.getSizeInBytes(r5)     // Catch: java.lang.Throwable -> L2a
            com.facebook.imagepipeline.cache.MemoryCacheParams r0 = r4.mMemoryCacheParams     // Catch: java.lang.Throwable -> L2a
            int r0 = r0.maxCacheEntrySize     // Catch: java.lang.Throwable -> L2a
            if (r3 > r0) goto L27
            int r1 = r4.getInUseCount()     // Catch: java.lang.Throwable -> L2a
            com.facebook.imagepipeline.cache.MemoryCacheParams r0 = r4.mMemoryCacheParams     // Catch: java.lang.Throwable -> L2a
            int r0 = r0.maxCacheEntries     // Catch: java.lang.Throwable -> L2a
            r2 = 1
            int r0 = r0 - r2
            if (r1 > r0) goto L27
            int r1 = r4.getInUseSizeInBytes()     // Catch: java.lang.Throwable -> L2a
            com.facebook.imagepipeline.cache.MemoryCacheParams r0 = r4.mMemoryCacheParams     // Catch: java.lang.Throwable -> L2a
            int r0 = r0.getMaxCacheSize()     // Catch: java.lang.Throwable -> L2a
            int r0 = r0 - r3
            if (r1 > r0) goto L27
            goto L28
        L27:
            r2 = 0
        L28:
            monitor-exit(r4)
            return r2
        L2a:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.cache.CountingMemoryCache.canCacheNewValue(java.lang.Object):boolean");
    }

    private synchronized void increaseClientCount(C1890660zBt<K, V> c1890660zBt) {
        boolean z;
        if (!this.mMemoryCacheParams.mMemoryCacheOpt) {
            Preconditions.checkNotNull(c1890660zBt);
            if (!c1890660zBt.isOrphan) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z);
        } else if (c1890660zBt != null) {
        }
        c1890660zBt.clientCount++;
    }

    public synchronized void decreaseClientCount(C1890660zBt<K, V> c1890660zBt) {
        boolean z;
        if (!this.mMemoryCacheParams.mMemoryCacheOpt) {
            Preconditions.checkNotNull(c1890660zBt);
            if (c1890660zBt.clientCount > 0) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z);
        } else if (c1890660zBt != null) {
        }
        c1890660zBt.clientCount--;
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public CloseableReference<V> get(K k) {
        C1890660zBt<K, V> c1890660zBtRemove;
        CloseableReference<V> closeableReferenceNewClientReference;
        Preconditions.checkNotNull(k);
        synchronized (this) {
            c1890660zBtRemove = this.mExclusiveEntries.remove(k);
            C1890660zBt<K, V> c1890660zBt = this.mCachedEntries.get(k);
            if (c1890660zBt != null) {
                closeableReferenceNewClientReference = newClientReference(c1890660zBt);
            } else {
                closeableReferenceNewClientReference = null;
            }
        }
        maybeNotifyExclusiveEntryRemoval(c1890660zBtRemove);
        maybeUpdateCacheParams();
        maybeEvictEntries();
        return closeableReferenceNewClientReference;
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public int removeAll(InterfaceC1885200z35<K> interfaceC1885200z35) {
        ArrayList<C1890660zBt<K, V>> arrayListRemoveAll;
        ArrayList<C1890660zBt<K, V>> arrayListRemoveAll2;
        synchronized (this) {
            arrayListRemoveAll = this.mExclusiveEntries.removeAll(interfaceC1885200z35);
            arrayListRemoveAll2 = this.mCachedEntries.removeAll(interfaceC1885200z35);
            makeOrphans(arrayListRemoveAll2);
        }
        maybeClose(arrayListRemoveAll2);
        maybeNotifyExclusiveEntryRemoval(arrayListRemoveAll);
        maybeUpdateCacheParams();
        maybeEvictEntries();
        if (this.mMemoryCacheParams.mOptReuseMemoryCache) {
            C1888470z8M.clearReuseBitmapCacheMap();
        }
        return arrayListRemoveAll2.size();
    }

    @Override // com.facebook.common.memory.MemoryTrimmable
    public void trim(MemoryTrimType memoryTrimType) {
        double trimRatio = this.mCacheTrimStrategy.getTrimRatio(memoryTrimType);
        synchronized (this) {
            trimExclusivelyOwnedEntries(UserPublishActiveness.INVALID_VALUE, Math.max(0, ((int) (this.mCachedEntries.getSizeInBytes() * (1.0d - trimRatio))) - getInUseSizeInBytes()));
        }
        maybeUpdateCacheParams();
        maybeEvictEntries();
    }

    private void releaseClientReferenceNew(final C1890660zBt<K, V> c1890660zBt) {
        boolean zMaybeAddToExclusives;
        CloseableReference<V> closeableReferenceReferenceToClose;
        boolean zMaybeAddToExclusives2;
        CloseableReference<V> closeableReferenceReferenceToClose2;
        if (!this.mMemoryCacheParams.mMemoryCacheOpt) {
            Preconditions.checkNotNull(c1890660zBt);
        }
        if (isForceRunInSubThread) {
            if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                synchronized (this) {
                    decreaseClientCountNew(c1890660zBt);
                    zMaybeAddToExclusives2 = maybeAddToExclusives(c1890660zBt);
                    closeableReferenceReferenceToClose2 = referenceToClose(c1890660zBt);
                }
                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceReferenceToClose2);
                if (!zMaybeAddToExclusives2) {
                    c1890660zBt = null;
                }
                maybeNotifyExclusiveEntryInsertion(c1890660zBt);
                maybeUpdateCacheParams();
                maybeEvictEntries();
                return;
            }
            C1886910z5q.getIOExecutor().execute(new Runnable() { // from class: X.0zBv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    boolean zMaybeAddToExclusives3;
                    CloseableReference closeableReferenceReferenceToClose3;
                    C1890660zBt c1890660zBt2;
                    synchronized (this) {
                        this.b.decreaseClientCountNew(c1890660zBt);
                        zMaybeAddToExclusives3 = this.b.maybeAddToExclusives(c1890660zBt);
                        closeableReferenceReferenceToClose3 = this.b.referenceToClose(c1890660zBt);
                    }
                    CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceReferenceToClose3);
                    if (zMaybeAddToExclusives3) {
                        c1890660zBt2 = c1890660zBt;
                    } else {
                        c1890660zBt2 = null;
                    }
                    CountingMemoryCache.maybeNotifyExclusiveEntryInsertion(c1890660zBt2);
                    this.b.maybeUpdateCacheParams();
                    this.b.maybeEvictEntries();
                }
            });
            return;
        }
        synchronized (this) {
            decreaseClientCountNew(c1890660zBt);
            zMaybeAddToExclusives = maybeAddToExclusives(c1890660zBt);
            closeableReferenceReferenceToClose = referenceToClose(c1890660zBt);
        }
        CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceReferenceToClose);
        if (!zMaybeAddToExclusives) {
            c1890660zBt = null;
        }
        maybeNotifyExclusiveEntryInsertion(c1890660zBt);
        maybeUpdateCacheParams();
        maybeEvictEntries();
    }

    public void clearByPercentage(Double d) {
        double dDoubleValue = d.doubleValue();
        synchronized (this) {
            int iMax = Math.max(0, (int) (this.mCachedEntries.getSizeInBytes() * (1.0d - dDoubleValue)));
            while (this.mCachedEntries.getSizeInBytes() > iMax) {
                K firstKey = this.mCachedEntries.getFirstKey();
                if (firstKey != null) {
                    C1890660zBt<K, V> c1890660zBtRemove = this.mCachedEntries.remove(firstKey);
                    C1890660zBt<K, V> c1890660zBtRemove2 = this.mExclusiveEntries.remove(firstKey);
                    if (this.mMemoryCacheParams.mOptReuseMemoryCache) {
                        C1888470z8M.removeReuseBitmapCache(firstKey.toString());
                    }
                    if (c1890660zBtRemove != null) {
                        makeOrphan(c1890660zBtRemove);
                        CloseableReference.closeSafely((CloseableReference<?>) referenceToClose(c1890660zBtRemove));
                    }
                    if (c1890660zBtRemove2 != null) {
                        maybeNotifyExclusiveEntryRemoval(c1890660zBtRemove2);
                    }
                } else {
                    return;
                }
            }
            maybeUpdateCacheParams();
        }
    }

    public void releaseClientReference(final C1890660zBt<K, V> c1890660zBt) {
        boolean zMaybeAddToExclusives;
        CloseableReference<V> closeableReferenceReferenceToClose;
        boolean zMaybeAddToExclusives2;
        CloseableReference<V> closeableReferenceReferenceToClose2;
        if (!this.mMemoryCacheParams.mMemoryCacheOpt) {
            Preconditions.checkNotNull(c1890660zBt);
        }
        if (isForceRunInSubThread) {
            if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                synchronized (this) {
                    decreaseClientCount(c1890660zBt);
                    zMaybeAddToExclusives2 = maybeAddToExclusives(c1890660zBt);
                    closeableReferenceReferenceToClose2 = referenceToClose(c1890660zBt);
                }
                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceReferenceToClose2);
                if (!zMaybeAddToExclusives2) {
                    c1890660zBt = null;
                }
                maybeNotifyExclusiveEntryInsertion(c1890660zBt);
                maybeUpdateCacheParams();
                maybeEvictEntries();
                return;
            }
            C1886910z5q.getIOExecutor().execute(new Runnable() { // from class: X.0zBu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    boolean zMaybeAddToExclusives3;
                    CloseableReference closeableReferenceReferenceToClose3;
                    C1890660zBt c1890660zBt2;
                    synchronized (this) {
                        this.b.decreaseClientCount(c1890660zBt);
                        zMaybeAddToExclusives3 = this.b.maybeAddToExclusives(c1890660zBt);
                        closeableReferenceReferenceToClose3 = this.b.referenceToClose(c1890660zBt);
                    }
                    CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceReferenceToClose3);
                    if (zMaybeAddToExclusives3) {
                        c1890660zBt2 = c1890660zBt;
                    } else {
                        c1890660zBt2 = null;
                    }
                    CountingMemoryCache.maybeNotifyExclusiveEntryInsertion(c1890660zBt2);
                    this.b.maybeUpdateCacheParams();
                    this.b.maybeEvictEntries();
                }
            });
            return;
        }
        synchronized (this) {
            decreaseClientCount(c1890660zBt);
            zMaybeAddToExclusives = maybeAddToExclusives(c1890660zBt);
            closeableReferenceReferenceToClose = referenceToClose(c1890660zBt);
        }
        CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceReferenceToClose);
        if (!zMaybeAddToExclusives) {
            c1890660zBt = null;
        }
        maybeNotifyExclusiveEntryInsertion(c1890660zBt);
        maybeUpdateCacheParams();
        maybeEvictEntries();
    }

    public int removeAllForExclusive(InterfaceC1885200z35<K> interfaceC1885200z35) {
        ArrayList<C1890660zBt<K, V>> arrayListRemoveAll;
        K k;
        ArrayList<C1890660zBt<K, V>> arrayList = new ArrayList<>();
        synchronized (this) {
            arrayListRemoveAll = this.mExclusiveEntries.removeAll(interfaceC1885200z35);
            for (int i = 0; i < arrayListRemoveAll.size(); i++) {
                C1890660zBt<K, V> c1890660zBt = arrayListRemoveAll.get(i);
                arrayList.add(this.mCachedEntries.remove(c1890660zBt.key));
                if (this.mMemoryCacheParams.mOptReuseMemoryCache && (k = c1890660zBt.key) != null) {
                    C1888470z8M.removeReuseBitmapCache(k.toString());
                }
            }
        }
        maybeClose(arrayList);
        maybeNotifyExclusiveEntryRemoval(arrayListRemoveAll);
        maybeUpdateCacheParams();
        maybeEvictEntries();
        return arrayList.size();
    }

    public CloseableReference<V> reuse(K k) {
        C1890660zBt<K, V> c1890660zBtRemove;
        CloseableReference<V> closeableReference;
        boolean z;
        Preconditions.checkNotNull(k);
        synchronized (this) {
            c1890660zBtRemove = this.mExclusiveEntries.remove(k);
            closeableReference = null;
            z = false;
            if (c1890660zBtRemove != null) {
                C1890660zBt<K, V> c1890660zBtRemove2 = this.mCachedEntries.remove(k);
                if (this.mMemoryCacheParams.mOptReuseMemoryCache) {
                    C1888470z8M.removeReuseBitmapCache(k.toString());
                }
                if (!this.mMemoryCacheParams.mMemoryCacheOpt) {
                    Preconditions.checkNotNull(c1890660zBtRemove2);
                    if (c1890660zBtRemove2.clientCount == 0) {
                        z = true;
                    }
                    Preconditions.checkState(z);
                } else {
                    if (c1890660zBtRemove2 != null) {
                    }
                    z = true;
                }
                closeableReference = c1890660zBtRemove2.valueRef;
                z = true;
            }
        }
        if (z) {
            maybeNotifyExclusiveEntryRemoval(c1890660zBtRemove);
        }
        return closeableReference;
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public CloseableReference<V> cache(K k, CloseableReference<V> closeableReference) {
        return cache(k, closeableReference, null);
    }

    private synchronized void trimExclusivelyOwnedEntries(int i, int i2) {
        int iMax = Math.max(i, 0);
        int iMax2 = Math.max(i2, 0);
        if (this.mExclusiveEntries.getCount() <= iMax && this.mExclusiveEntries.getSizeInBytes() <= iMax2) {
            return;
        }
        while (true) {
            if (this.mExclusiveEntries.getCount() > iMax || this.mExclusiveEntries.getSizeInBytes() > iMax2) {
                K firstKey = this.mExclusiveEntries.getFirstKey();
                if (firstKey != null) {
                    this.mExclusiveEntries.remove(firstKey);
                    C1890660zBt<K, V> c1890660zBtRemove = this.mCachedEntries.remove(firstKey);
                    if (this.mMemoryCacheParams.mOptReuseMemoryCache) {
                        C1888470z8M.removeReuseBitmapCache(firstKey.toString());
                    }
                    if (c1890660zBtRemove != null) {
                        makeOrphan(c1890660zBtRemove);
                        CloseableReference.closeSafely((CloseableReference<?>) referenceToClose(c1890660zBtRemove));
                        maybeNotifyExclusiveEntryRemoval(c1890660zBtRemove);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public CountingMemoryCache(InterfaceC1890710zBy<V> interfaceC1890710zBy, InterfaceC1890420zBV interfaceC1890420zBV, Supplier<MemoryCacheParams> supplier) {
        this.mValueDescriptor = interfaceC1890710zBy;
        this.mExclusiveEntries = new C1890650zBs<>(wrapValueDescriptor(interfaceC1890710zBy));
        this.mCachedEntries = new C1890650zBs<>(wrapValueDescriptor(interfaceC1890710zBy));
        this.mCacheTrimStrategy = interfaceC1890420zBV;
        this.mMemoryCacheParamsSupplier = supplier;
        this.mMemoryCacheParams = supplier.get();
    }

    public CloseableReference<V> cache(K k, CloseableReference<V> closeableReference, InterfaceC1889430z9u<K> interfaceC1889430z9u) {
        C1890660zBt<K, V> c1890660zBtRemove;
        CloseableReference<V> closeableReferenceNewClientReference;
        CloseableReference<V> closeableReferenceReferenceToClose;
        Preconditions.checkNotNull(k);
        Preconditions.checkNotNull(closeableReference);
        maybeUpdateCacheParams();
        synchronized (this) {
            c1890660zBtRemove = this.mExclusiveEntries.remove(k);
            C1890660zBt<K, V> c1890660zBtRemove2 = this.mCachedEntries.remove(k);
            closeableReferenceNewClientReference = null;
            if (c1890660zBtRemove2 != null) {
                makeOrphan(c1890660zBtRemove2);
                closeableReferenceReferenceToClose = referenceToClose(c1890660zBtRemove2);
            } else {
                closeableReferenceReferenceToClose = null;
            }
            int sizeInBytes = this.mValueDescriptor.getSizeInBytes(closeableReference.get());
            if (canCacheNewValue(closeableReference.get())) {
                C1890660zBt<K, V> c1890660zBt = new C1890660zBt<>(k, closeableReference, interfaceC1889430z9u);
                this.mCachedEntries.put(k, c1890660zBt);
                closeableReferenceNewClientReference = newClientReference(c1890660zBt);
            } else {
                MemoryCacheParams memoryCacheParams = this.mMemoryCacheParams;
                if (memoryCacheParams.mMemoryCacheOpt && sizeInBytes < Math.min(Math.min(memoryCacheParams.getMaxCacheSize(), this.mMemoryCacheParams.maxCacheEntrySize), this.mMemoryCacheParams.maxOptEntrySize)) {
                    while (!canCacheNewValue(closeableReference.get())) {
                        K firstKey = this.mCachedEntries.getFirstKey();
                        releaseClientReferenceNew(this.mCachedEntries.get(firstKey));
                        this.mCachedEntries.remove(firstKey);
                        if (this.mMemoryCacheParams.mOptReuseMemoryCache && firstKey != null) {
                            C1888470z8M.removeReuseBitmapCache(firstKey.toString());
                        }
                    }
                    C1890660zBt<K, V> c1890660zBt2 = new C1890660zBt<>(k, closeableReference, interfaceC1889430z9u);
                    this.mCachedEntries.put(k, c1890660zBt2);
                    closeableReferenceNewClientReference = newClientReference(c1890660zBt2);
                }
            }
        }
        CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceReferenceToClose);
        maybeNotifyExclusiveEntryRemoval(c1890660zBtRemove);
        maybeEvictEntries();
        return closeableReferenceNewClientReference;
    }
}
