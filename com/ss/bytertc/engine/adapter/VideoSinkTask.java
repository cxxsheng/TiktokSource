package com.ss.bytertc.engine.adapter;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes3.dex */
public class VideoSinkTask extends TransmitHandlerThread {
    public CallbackRunnable _d_p;
    public Handler mHandler;
    public Object mLock;

    public VideoSinkTask() {
        super("VideoSinkTaskManager", 0);
        this.mLock = new Object();
    }

    public void exit() {
        synchronized (this.mLock) {
            quitSafely();
            this.mHandler = null;
        }
    }

    public void init() {
        synchronized (this.mLock) {
            try {
                ThreadMethodProxy.start(this);
                TransmitHandler transmitHandler = new TransmitHandler(getLooper());
                QmiHandler.setName2(transmitHandler, "VideoSinkTask_init_mHandler");
                this.mHandler = transmitHandler;
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.ada.vid215", "in", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                throw new IllegalStateException("videosink task create thread failed as out of memory");
            }
        }
    }

    public void post(Runnable runnable) {
        synchronized (this.mLock) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(runnable);
            }
        }
    }

    public void postDelayed(Runnable runnable, long j) {
        synchronized (this.mLock) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.postDelayed(runnable, j);
            }
        }
    }
}
