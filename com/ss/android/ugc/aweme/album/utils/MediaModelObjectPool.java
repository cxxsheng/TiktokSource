package com.ss.android.ugc.aweme.album.utils;

import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import android.app.Application;
import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MediaModelObjectPool implements ByteXGenericLifecycleObserver {
    public static boolean e;
    public static final MediaModelObjectPool a = new MediaModelObjectPool();
    public static LongSparseArray<MyMediaModel> b = new LongSparseArray<>();
    public static final Application c = C2268221DjV.LIZIZ();
    public static final ReentrantReadWriteLock d = new ReentrantReadWriteLock();
    public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(142));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LIZ();
    }

    public static SparseArray LIZIZ() {
        return (SparseArray) f.getValue();
    }

    public final void LIZ() {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = d;
            reentrantReadWriteLock.writeLock().lock();
            b.clear();
            b = new LongSparseArray<>();
            C1G59.LIZLLL(C418110GKw.LIZIZ, "MediaRepoManager", "scene onDestroy() called, MediaModelObjectPool clear() called");
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            d.writeLock().unlock();
            throw th;
        }
    }

    public final MyMediaModel LIZLLL(long j) {
        return b.get(j);
    }

    public final void LJFF(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(lifecycleOwner, ReportExperiment.MASK_REPORT));
    }

    public static MyMediaModel LJ(long j) {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = d;
            reentrantReadWriteLock.readLock().lock();
            if (b.indexOfKey(j) >= 0) {
                MyMediaModel myMediaModel = b.get(j);
                reentrantReadWriteLock.readLock().unlock();
                return myMediaModel;
            }
            reentrantReadWriteLock.readLock().unlock();
            return null;
        } catch (Throwable th) {
            d.readLock().unlock();
            throw th;
        }
    }

    public static MyMediaModel LIZJ(long j) {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = d;
            reentrantReadWriteLock.readLock().lock();
            if (b.indexOfKey(j) >= 0) {
                MyMediaModel myMediaModel = b.get(j);
                if (myMediaModel == null) {
                    myMediaModel = new MyMediaModel(j);
                }
                reentrantReadWriteLock.readLock().unlock();
                return myMediaModel;
            }
            reentrantReadWriteLock.readLock().unlock();
            try {
                reentrantReadWriteLock.writeLock().lock();
                MyMediaModel myMediaModel2 = new MyMediaModel(j);
                b.put(j, myMediaModel2);
                reentrantReadWriteLock.writeLock().unlock();
                return myMediaModel2;
            } catch (Throwable th) {
                d.writeLock().unlock();
                throw th;
            }
        } catch (Throwable th2) {
            d.readLock().unlock();
            throw th2;
        }
    }
}
