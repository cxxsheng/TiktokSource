package com.ss.bytertc.audio.device.hwearback.ovm;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes41.dex */
public class OVMKaraokeMediaHelper {
    public Object helper;
    public Map<String, Method> methodCache = new ConcurrentHashMap();

    public void closeKTVDevice() {
        try {
            Method method = getMethod("closeKTVDevice", new Class[0]);
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[0]);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "closeKTVDevice", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "closeKTVDevice operate not allowed", th);
        }
    }

    public String getKaraokeSupportParameters() {
        try {
            Method method = getMethod("getKaraokeSupportParameters", new Class[0]);
            if (method != null) {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[0]);
            }
            return "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "getKaraokeSupportParameters", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "getKaraokeSupportParameters operate not allowed", th);
            return "";
        }
    }

    public int getListenRecordSame() {
        try {
            Method method = getMethod("getListenRecordSame", new Class[0]);
            if (method != null) {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[0])).intValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "getListenRecordSame", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "getListenRecordSame operate not allowed", th);
        }
        return 0;
    }

    public int getMicVolParam() {
        try {
            Method method = getMethod("getMicVolParam", new Class[0]);
            if (method != null) {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[0])).intValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "getMicVolParam", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "getMicVolParam operate not allowed", th);
        }
        return 0;
    }

    public int getPlayFeedbackParam() {
        try {
            Method method = getMethod("getPlayFeedbackParam", new Class[0]);
            if (method != null) {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[0])).intValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "getPlayFeedbackParam", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "getPlayFeedbackParam operate not allowed", th);
        }
        return 0;
    }

    public int getVersion() {
        try {
            Method method = getMethod("getVersion", new Class[0]);
            if (method != null) {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[0])).intValue();
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "gve", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "getPlayFeedbackParam operate not allowed", th);
            return -1;
        }
    }

    public boolean isDeviceSupportKaraoke() {
        try {
            Method method = getMethod("isDeviceSupportKaraoke", new Class[0]);
            if (method != null) {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[0])).booleanValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "isDeviceSupportKaraoke", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "isDeviceSupportKaraoke operate not allowed", th);
        }
        return false;
    }

    public void openKTVDevice() {
        try {
            Method method = getMethod("openKTVDevice", new Class[0]);
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[0]);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "openKTVDevice", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "openKTVDevice operate not allowed", th);
        }
    }

    public OVMKaraokeMediaHelper(Object obj) {
        this.helper = obj;
    }

    public static OVMKaraokeMediaHelper create(Context context) {
        try {
            return new OVMKaraokeMediaHelper(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.itgsa.opensdk.mediaunit.KaraokeMediaHelper").getConstructor(Context.class).newInstance(context));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "c", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public boolean isAppSupportKaraoke(String str) {
        try {
            Method method = getMethod("isAppSupportKaraoke", String.class);
            if (method != null) {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[]{str})).booleanValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "isAppSupportKaraoke", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "isAppSupportKaraoke operate not allowed", th);
        }
        return false;
    }

    public void setEqualizerType(int i) {
        try {
            Method method = getMethod("setEqualizerType", Integer.TYPE);
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[]{Integer.valueOf(i)});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "setEqualizerType", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            RXLogging.e("OVMKaraokeMediaHelper", "setEqualizerType operate not allowed", th);
        }
    }

    public void setListenRecordSame(int i) {
        try {
            Method method = getMethod("setListenRecordSame", Integer.TYPE);
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[]{Integer.valueOf(i)});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "setListenRecordSame", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "setListenRecordSame operate not allowed", th);
        }
    }

    public void setMicVolParam(int i) {
        try {
            Method method = getMethod("setMicVolParam", Integer.TYPE);
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[]{Integer.valueOf(i)});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "setMicVolParam", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "setMicVolParam operate not allowed", th);
        }
    }

    public void setMixerSoundType(int i) {
        try {
            Method method = getMethod("setMixerSoundType", Integer.TYPE);
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[]{Integer.valueOf(i)});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "setMixerSoundType", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "setMixerSoundType operate not allowed", th);
        }
    }

    public void setPlayFeedbackParam(int i) {
        try {
            Method method = getMethod("setPlayFeedbackParam", Integer.TYPE);
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.helper, new Object[]{Integer.valueOf(i)});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "setPlayFeedbackParam", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", "setPlayFeedbackParam operate not allowed", th);
        }
    }

    private Method getMethod(String str, Class<?>... clsArr) {
        Method method = this.methodCache.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method method2 = this.helper.getClass().getMethod(str, clsArr);
            this.methodCache.put(str, method2);
            return method2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.OVMKaraokeMediaHelper", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("OVMKaraokeMediaHelper", O.C("Can not get method: ", str), th);
            return null;
        }
    }
}
