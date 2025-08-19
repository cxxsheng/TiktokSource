package com.ss.bytertc.base.media;

import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.bytertc.base.media.RTCVSyncHelper;

/* loaded from: classes46.dex */
public class RTCVSyncHelper {

    public static class ChoreographerFrameCallback implements Choreographer.FrameCallback {
        public long nativeCallbackHandle;
        public String renderTaskUUID;

        public void resetCallback() {
            this.nativeCallbackHandle = 0L;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            if (this.nativeCallbackHandle != 0) {
                Choreographer choreographer = Choreographer.getInstance();
                if (choreographer != null) {
                    choreographer.postFrameCallback(this);
                }
                RTCNativeFunctions.nativeNotifyVSyncDoFrame(this.nativeCallbackHandle, this.renderTaskUUID);
            }
        }
    }

    public static void unregisterVSyncCallback(Object obj) {
        if (obj instanceof ChoreographerFrameCallback) {
            ((ChoreographerFrameCallback) obj).resetCallback();
        }
    }

    public static /* synthetic */ void lambda$registerVSyncCallback$0(ChoreographerFrameCallback choreographerFrameCallback) {
        Choreographer choreographer = Choreographer.getInstance();
        if (choreographer != null) {
            choreographer.postFrameCallback(choreographerFrameCallback);
        } else {
            RXLogging.e("RTCVSyncHelper", "Choreographer.getInstance() return null");
        }
    }

    public static Object registerVSyncCallback(long j, String str) {
        if (j == 0) {
            return null;
        }
        final ChoreographerFrameCallback choreographerFrameCallback = new ChoreographerFrameCallback();
        choreographerFrameCallback.nativeCallbackHandle = j;
        choreographerFrameCallback.renderTaskUUID = str;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RTCVSyncHelper_registerVSyncCallback");
        transmitHandler.post(new Runnable() { // from class: X.1Dpn
            @Override // java.lang.Runnable
            public final void run() {
                RTCVSyncHelper.lambda$registerVSyncCallback$0(choreographerFrameCallback);
            }
        });
        return choreographerFrameCallback;
    }
}
