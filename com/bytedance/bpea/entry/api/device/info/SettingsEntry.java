package com.bytedance.bpea.entry.api.device.info;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS841S0100000_10;

/* loaded from: classes3.dex */
public final class SettingsEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final String getAndroidId(Context context, Cert cert) {
        return Companion.getAndroidId(context, cert);
    }

    @JvmStatic
    public static final String getAndroidIdUnsafe(Context context, Cert cert) {
        return Companion.getAndroidIdUnsafe(context, cert);
    }

    @JvmStatic
    public static final String getOAID(Context context, Cert cert) {
        return Companion.getOAID(context, cert);
    }

    @JvmStatic
    public static final String getOAIDUnsafe(Context context, Cert cert) {
        return Companion.getOAIDUnsafe(context, cert);
    }

    @JvmStatic
    public static final String getSecureAndroidId(Context context, Cert cert) {
        return Companion.getSecureAndroidId(context, cert);
    }

    @JvmStatic
    public static final String getSecureAndroidIdUnsafe(Context context, Cert cert) {
        return Companion.getSecureAndroidIdUnsafe(context, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final String getAndroidId(Context context, Cert cert) {
            try {
                return SettingsEntry.Companion.getAndroidIdUnsafe(context, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SettingsEntry$Companion", "ganid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getAndroidIdUnsafe(Context context, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_settings_getAndroidId", 102003), new ALambdaS841S0100000_10(context, 42));
        }

        @JvmStatic
        public final String getOAID(Context context, Cert cert) {
            try {
                return SettingsEntry.Companion.getOAIDUnsafe(context, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SettingsEntry$Companion", "getOAID", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getOAIDUnsafe(Context context, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_settings_getOAID", 102027), new ALambdaS841S0100000_10(context, 43));
        }

        @JvmStatic
        public final String getSecureAndroidId(Context context, Cert cert) {
            try {
                return SettingsEntry.Companion.getSecureAndroidIdUnsafe(context, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SettingsEntry$Companion", "getSecureAndroidId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getSecureAndroidIdUnsafe(Context context, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_settings_secure_getAndroidId", 102004), new ALambdaS841S0100000_10(context, 44));
        }
    }
}
