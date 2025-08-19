package com.ss.avframework.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AudioLoudnessCalculator {

    public interface EventListener {
        void onError(int i, String str);

        void onSuccess(double d);
    }

    public static native String nativeCalculateLoudness(String str);

    public static void calcLoudness(final String str, final EventListener eventListener) {
        final SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSJavaAudioLoudnessThread");
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        safeHandlerThreadLockThread.getHandler().post(new Runnable() { // from class: com.ss.avframework.utils.AudioLoudnessCalculator.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AudioLoudnessCalculator.parseLoudnessMessage(AudioLoudnessCalculator.nativeCalculateLoudness(str), eventListener);
                SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThreadLockThread);
            }
        });
    }

    public static void parseLoudnessMessage(String str, EventListener eventListener) {
        try {
            double d = JSONObjectProtectorUtils.getDouble(new JSONObject(str), "loudness");
            AVLog.ioi("AudioLoudnessCalculator", "loudness: " + d);
            eventListener.onSuccess(d);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.AudioLoudnessCalculator", "parseLoudnessMessage", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
