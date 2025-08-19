package com.facebook.datasource;

import X.C1885090z2u;
import X.C335901By;
import android.os.Message;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.image.IECImageOptService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.ss.android.ugc.aweme.ab.ImageOptAB;
import com.ss.android.ugc.aweme.ab.image.ProgressUpdateOptAB;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECImageMainHandlerOptAB;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.FrescoLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public abstract class AbstractDataSource<T> implements DataSource<T> {
    public boolean LIZIZ;
    public T LIZJ;
    public Throwable LIZLLL;
    public float LJ;
    public DataSourceStatus LIZ = DataSourceStatus.IN_PROGRESS;
    public final ConcurrentLinkedQueue<Pair<DataSubscriber<T>, Executor>> LJFF = new ConcurrentLinkedQueue<>();

    /* loaded from: classes13.dex */
    public enum DataSourceStatus {
        IN_PROGRESS,
        SUCCESS,
        FAILURE
    }

    public void LIZ(T t2) {
    }

    @Override // com.facebook.datasource.DataSource
    public boolean hasMultipleResults() {
        return false;
    }

    @Override // com.facebook.datasource.DataSource
    public synchronized Throwable getFailureCause() {
        return this.LIZLLL;
    }

    @Override // com.facebook.datasource.DataSource
    public synchronized float getProgress() {
        return this.LJ;
    }

    @Override // com.facebook.datasource.DataSource
    public synchronized T getResult() {
        return this.LIZJ;
    }

    @Override // com.facebook.datasource.DataSource
    public synchronized boolean isClosed() {
        return this.LIZIZ;
    }

    @Override // com.facebook.datasource.DataSource
    public synchronized boolean hasFailed() {
        boolean z;
        if (this.LIZ != DataSourceStatus.FAILURE) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    @Override // com.facebook.datasource.DataSource
    public synchronized boolean hasResult() {
        boolean z;
        if (this.LIZJ == null) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    @Override // com.facebook.datasource.DataSource
    public synchronized boolean isFinished() {
        boolean z;
        if (this.LIZ == DataSourceStatus.IN_PROGRESS) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LJ() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isClosed()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto Lf
            boolean r0 = r1.isFinished()     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            monitor-exit(r1)
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.AbstractDataSource.LJ():boolean");
    }

    public final void LIZIZ() {
        boolean zHasFailed = hasFailed();
        boolean zLJ = LJ();
        Iterator<Pair<DataSubscriber<T>, Executor>> it = this.LJFF.iterator();
        while (it.hasNext()) {
            Pair<DataSubscriber<T>, Executor> next = it.next();
            com_facebook_datasource_AbstractDataSource_com_ss_android_ugc_aweme_lancet_FrescoLancet_notifyDataSubscriber(this, (DataSubscriber) next.first, (Executor) next.second, zHasFailed, zLJ);
        }
    }

    @Override // com.facebook.datasource.DataSource
    public boolean close() {
        synchronized (this) {
            if (this.LIZIZ) {
                return false;
            }
            this.LIZIZ = true;
            T t2 = this.LIZJ;
            this.LIZJ = null;
            if (t2 != null) {
                LIZ(t2);
            }
            if (!isFinished()) {
                LIZIZ();
            }
            synchronized (this) {
                this.LJFF.clear();
            }
            return true;
        }
    }

    public void com_facebook_datasource_AbstractDataSource__notifyProgressUpdate$___twin___() {
        Iterator<Pair<DataSubscriber<T>, Executor>> it = this.LJFF.iterator();
        while (it.hasNext()) {
            Pair<DataSubscriber<T>, Executor> next = it.next();
            final DataSubscriber dataSubscriber = (DataSubscriber) next.first;
            ((Executor) next.second).execute(new Runnable() { // from class: X.0z2t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    dataSubscriber.onProgressUpdate(this.b);
                }
            });
        }
    }

    public boolean LIZJ(Throwable th) {
        synchronized (this) {
            if (!this.LIZIZ && this.LIZ == DataSourceStatus.IN_PROGRESS) {
                this.LIZ = DataSourceStatus.FAILURE;
                this.LIZLLL = th;
                LIZIZ();
                return true;
            }
            return false;
        }
    }

    public static void com_facebook_datasource_AbstractDataSource_com_ss_android_ugc_aweme_lancet_FrescoLancet_notifyProgressUpdate(AbstractDataSource abstractDataSource) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            abstractDataSource.com_facebook_datasource_AbstractDataSource__notifyProgressUpdate$___twin___();
        } else if (!((Boolean) ProgressUpdateOptAB.LIZIZ.getValue()).booleanValue() || C335901By.LIZ.contains(FrescoLancet.sTopActivityName)) {
            abstractDataSource.com_facebook_datasource_AbstractDataSource__notifyProgressUpdate$___twin___();
        }
    }

    public boolean setProgress(float f) {
        synchronized (this) {
            if (this.LIZIZ || this.LIZ != DataSourceStatus.IN_PROGRESS) {
                return false;
            }
            if (f < this.LJ) {
                return false;
            }
            this.LJ = f;
            com_facebook_datasource_AbstractDataSource_com_ss_android_ugc_aweme_lancet_FrescoLancet_notifyProgressUpdate(this);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0028, code lost:
    
        LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(T r4, boolean r5) {
        /*
            r3 = this;
            r2 = 0
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L46
            boolean r0 = r3.LIZIZ     // Catch: java.lang.Throwable -> L39
            if (r0 != 0) goto L2d
            com.facebook.datasource.AbstractDataSource$DataSourceStatus r1 = r3.LIZ     // Catch: java.lang.Throwable -> L39
            com.facebook.datasource.AbstractDataSource$DataSourceStatus r0 = com.facebook.datasource.AbstractDataSource.DataSourceStatus.IN_PROGRESS     // Catch: java.lang.Throwable -> L39
            if (r1 != r0) goto L2d
            if (r5 == 0) goto L16
            com.facebook.datasource.AbstractDataSource$DataSourceStatus r0 = com.facebook.datasource.AbstractDataSource.DataSourceStatus.SUCCESS     // Catch: java.lang.Throwable -> L39
            r3.LIZ = r0     // Catch: java.lang.Throwable -> L39
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.LJ = r0     // Catch: java.lang.Throwable -> L39
        L16:
            T r1 = r3.LIZJ     // Catch: java.lang.Throwable -> L39
            if (r1 == r4) goto L21
            r3.LIZJ = r4     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r0 = move-exception
            goto L37
        L1f:
            r4 = r1
            goto L22
        L21:
            r4 = r2
        L22:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            if (r4 == 0) goto L28
            r3.LIZ(r4)
        L28:
            r0 = 1
            r3.LIZIZ()
            return r0
        L2d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            if (r4 == 0) goto L33
            r3.LIZ(r4)
        L33:
            r0 = 0
            return r0
        L35:
            r0 = move-exception
            r1 = r4
        L37:
            r2 = r1
            goto L3a
        L39:
            r0 = move-exception
        L3a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            r0 = move-exception
            goto L3a
        L3e:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3f:
            r0 = move-exception
            if (r2 == 0) goto L45
            r3.LIZ(r2)
        L45:
            throw r0
        L46:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.AbstractDataSource.LIZLLL(java.lang.Object, boolean):boolean");
    }

    @Override // com.facebook.datasource.DataSource
    public void subscribe(DataSubscriber<T> dataSubscriber, Executor executor) {
        boolean z;
        Preconditions.checkNotNull(dataSubscriber);
        Preconditions.checkNotNull(executor);
        synchronized (this) {
            if (this.LIZIZ) {
                return;
            }
            if (this.LIZ == DataSourceStatus.IN_PROGRESS) {
                this.LJFF.add(Pair.create(dataSubscriber, executor));
            }
            if (!hasResult() && !isFinished() && !LJ()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                com_facebook_datasource_AbstractDataSource_com_ss_android_ugc_aweme_lancet_FrescoLancet_notifyDataSubscriber(this, dataSubscriber, executor, hasFailed(), LJ());
            }
        }
    }

    public void com_facebook_datasource_AbstractDataSource__notifyDataSubscriber$___twin___(final DataSubscriber<T> dataSubscriber, Executor executor, final boolean z, final boolean z2) {
        if (C1885090z2u.LIZ && !z && !z2 && !(executor instanceof UiThreadImmediateExecutorService)) {
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AbstractDataSource_isMainThread");
            if (threadCurrentThread != ThreadMethodProxy.getLooperThread(transmitHandler.getLooper())) {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "AbstractDataSource_com_facebook_datasource_AbstractDataSource__notifyDataSubscriber$___twin____mainHandler");
                Message messageObtain = Message.obtain(transmitHandler2, new Runnable() { // from class: X.0z2s
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        dataSubscriber.onNewResult(this.b);
                    }
                });
                messageObtain.setAsynchronous(true);
                if (AsyncStackHandler.sendMessageAtFrontOfQueue(transmitHandler2, messageObtain)) {
                    return;
                }
            }
        }
        executor.execute(new Runnable() { // from class: X.0z2r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    dataSubscriber.onFailure(this.d);
                } else if (z2) {
                    dataSubscriber.onCancellation(this.d);
                } else {
                    dataSubscriber.onNewResult(this.d);
                }
            }
        });
    }

    public static void com_facebook_datasource_AbstractDataSource_com_ss_android_ugc_aweme_commerce_sdk_lancet_ECImageLancet_notifyDataSubscriber(AbstractDataSource abstractDataSource, DataSubscriber dataSubscriber, Executor executor, boolean z, boolean z2) {
        IECImageOptService iECImageOptService;
        try {
            if (ECImageMainHandlerOptAB.LIZ(abstractDataSource, z, z2) && (iECImageOptService = (IECImageOptService) ServiceManager.get().getService(IECImageOptService.class)) != null) {
                if (iECImageOptService.notifyDataSubscriber(dataSubscriber, executor, z, z2, abstractDataSource)) {
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void com_facebook_datasource_AbstractDataSource_com_ss_android_ugc_aweme_lancet_FrescoLancet_notifyDataSubscriber(AbstractDataSource abstractDataSource, DataSubscriber dataSubscriber, Executor executor, boolean z, boolean z2) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            com_facebook_datasource_AbstractDataSource_com_ss_android_ugc_aweme_commerce_sdk_lancet_ECImageLancet_notifyDataSubscriber(abstractDataSource, dataSubscriber, executor, z, z2);
            return;
        }
        if (ImageOptAB.LIZ() && !(dataSubscriber instanceof BaseBitmapDataSubscriber)) {
            if (z) {
                dataSubscriber.onFailure(abstractDataSource);
                return;
            } else if (z2) {
                dataSubscriber.onCancellation(abstractDataSource);
                return;
            } else {
                dataSubscriber.onNewResult(abstractDataSource);
                return;
            }
        }
        com_facebook_datasource_AbstractDataSource_com_ss_android_ugc_aweme_commerce_sdk_lancet_ECImageLancet_notifyDataSubscriber(abstractDataSource, dataSubscriber, executor, z, z2);
    }
}
