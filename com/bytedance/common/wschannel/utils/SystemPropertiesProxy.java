package com.bytedance.common.wschannel.utils;

import android.os.SystemProperties;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class SystemPropertiesProxy {
    public Object mSystemProperties;

    private Object getSystemProperties() {
        if (this.mSystemProperties == null) {
            synchronized (SystemPropertiesProxy.class) {
                if (this.mSystemProperties == null) {
                    try {
                        this.mSystemProperties = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").newInstance();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.SystemPropertiesProxy", "getSystemProperties", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        }
        return this.mSystemProperties;
    }

    public String get(String str) {
        try {
            return SystemProperties.get(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.SystemPropertiesProxy", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                Object systemProperties = getSystemProperties();
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(systemProperties.getClass().getMethod(FetchV3Method.METHOD_GET, String.class), systemProperties, new Object[]{str});
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.SystemPropertiesProxy", "g", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ut.SystemPropertiesProxy", "g", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
    }

    public Boolean getBoolean(String str, boolean z) {
        try {
            return Boolean.valueOf(SystemProperties.getBoolean(str, z));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.SystemPropertiesProxy", "gboo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                Object systemProperties = getSystemProperties();
                return (Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(systemProperties.getClass().getMethod("getBoolean", String.class, Boolean.TYPE), systemProperties, new Object[]{str, Boolean.valueOf(z)});
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.SystemPropertiesProxy", "gboo", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ut.SystemPropertiesProxy", "gboo", "java/lang/Throwable", ProfileManager.VERSION);
                return Boolean.valueOf(z);
            }
        }
    }

    public Integer getInt(String str, int i) {
        try {
            return Integer.valueOf(SystemProperties.getInt(str, i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.SystemPropertiesProxy", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                Object systemProperties = getSystemProperties();
                return (Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(systemProperties.getClass().getMethod("getInt", String.class, Integer.TYPE), systemProperties, new Object[]{str, Integer.valueOf(i)});
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.SystemPropertiesProxy", "gint3", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ut.SystemPropertiesProxy", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
                return Integer.valueOf(i);
            }
        }
    }

    public Long getLong(String str, long j) {
        try {
            return Long.valueOf(SystemProperties.getLong(str, j));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.SystemPropertiesProxy", "glon", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                Object systemProperties = getSystemProperties();
                return (Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(systemProperties.getClass().getMethod("getLong", String.class, Integer.TYPE), systemProperties, new Object[]{str, Long.valueOf(j)});
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.SystemPropertiesProxy", "glon", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ut.SystemPropertiesProxy", "glon", "java/lang/Throwable", ProfileManager.VERSION);
                return Long.valueOf(j);
            }
        }
    }

    public String get(String str, String str2) {
        try {
            return SystemProperties.get(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.SystemPropertiesProxy", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                Object systemProperties = getSystemProperties();
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(systemProperties.getClass().getMethod(FetchV3Method.METHOD_GET, String.class, String.class), systemProperties, new Object[]{str, str2});
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.SystemPropertiesProxy", "g", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ut.SystemPropertiesProxy", "g", "java/lang/Throwable", ProfileManager.VERSION);
                return str2;
            }
        }
    }
}
