package com.relax;

import X.C2380301Hzt;
import Y.ARunnableS388S0100000_52;
import android.os.Looper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.relax.BackendWorker;
import com.relax.BackendWorkerJNI;
import com.relax.embedding.LLog;
import com.relax.embedding.module.NativeModuleRegistry;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;

/* loaded from: classes49.dex */
public class BackendWorker {
    public BackendWorkerJNI LIZ;
    public volatile Looper LIZIZ;
    public byte[] LIZJ;
    public TransmitHandler LIZLLL;
    public TransmitThread LJ;
    public ArrayList<Runnable> LJFF;

    public BackendWorker() {
        LJ(new BackendWorkerJNI());
    }

    public final boolean LIZIZ() {
        if (Looper.myLooper() != this.LIZIZ) {
            LLog.e("BackendWorker must work on a consistent thread. If you create BackendWorker on a background thread, you must use it in the same worker thread unless the BackendWorker instance has been bind to ui thread. If runtime instance has been bind to ui thread, you must use it in ui thread.");
            return false;
        }
        return true;
    }

    public final void LIZ() {
        LIZJ(new Runnable() { // from class: X.1Hzo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TransmitHandler transmitHandler;
                if (!C0H30.LIZIZ.booleanValue()) {
                    NativeModuleRegistry.unregisterFunction(this.a.LIZ.LIZIZ, "");
                }
                BackendWorkerJNI backendWorkerJNI = this.a.LIZ;
                if (backendWorkerJNI != null) {
                    backendWorkerJNI.LJI();
                    BackendWorker backendWorker = this.a;
                    backendWorker.LIZ = null;
                    backendWorker.LIZJ = null;
                }
                BackendWorker backendWorker2 = this.a;
                if (backendWorker2.LJ != null && (transmitHandler = backendWorker2.LIZLLL) != null) {
                    ThreadMethodProxy.quitSafely(transmitHandler.getLooper());
                }
            }
        });
        TransmitThread transmitThread = this.LJ;
        if (transmitThread != null) {
            try {
                try {
                    ThreadMethodProxy.join(transmitThread);
                } catch (InterruptedException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(e.getStackTrace().toString());
                    LLog.e(StringBuilderCache.release(sb));
                }
            } finally {
                this.LJ = null;
            }
        }
    }

    public BackendWorker(BackendWorkerJNI backendWorkerJNI) {
        LJ(backendWorkerJNI);
    }

    public final synchronized void LIZLLL(final C2380301Hzt c2380301Hzt) {
        LIZJ(new Runnable() { // from class: X.1Hzp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BackendWorkerJNI backendWorkerJNI = this.b.LIZ;
                if (backendWorkerJNI != null) {
                    backendWorkerJNI.LIZJ = c2380301Hzt;
                }
            }
        });
    }

    public BackendWorker(boolean z) {
        if (z) {
            TransmitThread transmitThread = new TransmitThread(new ARunnableS388S0100000_52(this, 6));
            this.LJ = transmitThread;
            ThreadMethodProxy.start(transmitThread);
            return;
        }
        LJ(new BackendWorkerJNI());
    }

    public final void LIZJ(Runnable runnable) {
        synchronized (this) {
            if (this.LIZIZ != null && Looper.myLooper() == this.LIZIZ) {
                runnable.run();
            } else {
                TransmitHandler transmitHandler = this.LIZLLL;
                if (transmitHandler != null) {
                    transmitHandler.post(runnable);
                } else {
                    if (this.LJFF == null) {
                        this.LJFF = new ArrayList<>();
                    }
                    this.LJFF.add(runnable);
                }
            }
        }
    }

    public final void LJ(BackendWorkerJNI backendWorkerJNI) {
        synchronized (this) {
            this.LIZIZ = Looper.myLooper();
            TransmitHandler transmitHandler = new TransmitHandler(this.LIZIZ);
            QmiHandler.setName2(transmitHandler, "BackendWorker_syncInit_mHandler");
            this.LIZLLL = transmitHandler;
        }
        if (this.LIZIZ == null) {
            LLog.e("BackendWorker has no loop");
        }
        this.LIZ = backendWorkerJNI;
    }
}
