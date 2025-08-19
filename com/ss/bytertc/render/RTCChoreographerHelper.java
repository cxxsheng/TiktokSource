package com.ss.bytertc.render;

import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.render.RTCChoreographerHelper;

/* loaded from: classes46.dex */
public class RTCChoreographerHelper {
    public static native void nativeOnVSync(long j, long j2);

    public static class RTCChoreographerCallback implements Choreographer.FrameCallback {
        public long nativeInstance;

        public void resetCallback() {
            this.nativeInstance = 0L;
        }

        public RTCChoreographerCallback(long j) {
            this.nativeInstance = j;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            long j2 = this.nativeInstance;
            if (j2 != 0) {
                RTCChoreographerHelper.nativeOnVSync(j2, j);
            }
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public static boolean isMainThread() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void lambda$registerVSyncCallback$0(RTCChoreographerCallback rTCChoreographerCallback) {
        Choreographer choreographer = Choreographer.getInstance();
        if (choreographer != null) {
            choreographer.postFrameCallback(rTCChoreographerCallback);
        } else {
            RXLogging.e("RTCVSyncHelper", "Choreographer.getInstance() return null");
        }
    }

    public static /* synthetic */ void lambda$unregisterVSyncCallback$1(Object obj) {
        if (Choreographer.getInstance() != null) {
            Choreographer.getInstance().removeFrameCallback((RTCChoreographerCallback) obj);
        } else {
            RXLogging.e("RTCVSyncHelper", "Choreographer.getInstance() return null");
        }
    }

    public static Object registerVSyncCallback(long j) {
        if (j == 0) {
            return null;
        }
        final RTCChoreographerCallback rTCChoreographerCallback = new RTCChoreographerCallback(j);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RTCChoreographerHelper_registerVSyncCallback");
        transmitHandler.post(new Runnable() { // from class: X.1Dpo
            @Override // java.lang.Runnable
            public final void run() {
                RTCChoreographerHelper.lambda$registerVSyncCallback$0(rTCChoreographerCallback);
            }
        });
        return rTCChoreographerCallback;
    }

    public static void unregisterVSyncCallback(final Object obj) {
        if (obj instanceof RTCChoreographerCallback) {
            ((RTCChoreographerCallback) obj).resetCallback();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "RTCChoreographerHelper_unregisterVSyncCallback");
            transmitHandler.post(new Runnable() { // from class: X.1Dpp
                @Override // java.lang.Runnable
                public final void run() {
                    RTCChoreographerHelper.lambda$unregisterVSyncCallback$1(obj);
                }
            });
        }
    }
}
