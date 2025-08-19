package com.ss.android.ttve.nativePort;

import X.C1764230vty;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.runtime.VERuntime;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes30.dex */
public class TESystemUtils {
    public static int getOutputAudioDeviceType() {
        new C1764230vty();
        return C1764230vty.LIZ().ordinal();
    }

    public static boolean hasLowLatencyFeature() {
        PackageManager packageManager;
        Context context = VERuntime.getInstance().getContext();
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            return false;
        }
        return packageManager.hasSystemFeature("android.hardware.audio.low_latency");
    }

    public static Pair<Integer, Integer> getSuggestedOutputProperty() {
        Context context = VERuntime.getInstance().getContext();
        if (context == null) {
            return null;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        String property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        String property2 = audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        try {
            return new Pair<>(Integer.valueOf(Integer.parseInt(property)), Integer.valueOf(Integer.parseInt(property2)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.nativePort.TESystemUtils", "getSuggestedOutputProperty", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static int getAudioTrackBufferSize(int i) {
        return AudioTrack.getMinBufferSize(i, 12, 2);
    }

    public static int getOutputLatency(int i) throws SecurityException {
        Method declaredMethod;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.media.AudioSystem");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null || (declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getOutputLatency", Integer.TYPE)) == null) {
                return 0;
            }
            declaredMethod.setAccessible(true);
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{Integer.valueOf(i)})).intValue();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.nativePort.TESystemUtils", "getOutputLatency", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttve.nativePort.TESystemUtils", "getOutputLatency", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return 0;
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ttve.nativePort.TESystemUtils", "getOutputLatency", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return 0;
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.ttve.nativePort.TESystemUtils", "getOutputLatency", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            return 0;
        }
    }
}
