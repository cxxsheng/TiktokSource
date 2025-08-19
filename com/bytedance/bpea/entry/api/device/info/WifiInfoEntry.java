package com.bytedance.bpea.entry.api.device.info;

import android.net.wifi.WifiInfo;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS841S0100000_10;

/* loaded from: classes3.dex */
public final class WifiInfoEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final String getBSSID(WifiInfo wifiInfo, Cert cert) {
        return Companion.getBSSID(wifiInfo, cert);
    }

    @JvmStatic
    public static final String getBSSIDUnsafe(WifiInfo wifiInfo, Cert cert) {
        return Companion.getBSSIDUnsafe(wifiInfo, cert);
    }

    @JvmStatic
    public static final Integer getIpAddress(WifiInfo wifiInfo, Cert cert) {
        return Companion.getIpAddress(wifiInfo, cert);
    }

    @JvmStatic
    public static final int getIpAddressUnsafe(WifiInfo wifiInfo, Cert cert) {
        return Companion.getIpAddressUnsafe(wifiInfo, cert);
    }

    @JvmStatic
    public static final String getMacAddress(WifiInfo wifiInfo, Cert cert) {
        return Companion.getMacAddress(wifiInfo, cert);
    }

    @JvmStatic
    public static final String getMacAddressUnsafe(WifiInfo wifiInfo, Cert cert) {
        return Companion.getMacAddressUnsafe(wifiInfo, cert);
    }

    @JvmStatic
    public static final String getSSID(WifiInfo wifiInfo, Cert cert) {
        return Companion.getSSID(wifiInfo, cert);
    }

    @JvmStatic
    public static final String getSSIDUnsafe(WifiInfo wifiInfo, Cert cert) {
        return Companion.getSSIDUnsafe(wifiInfo, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final String getBSSID(WifiInfo wifiInfo, Cert cert) {
            try {
                return WifiInfoEntry.Companion.getBSSIDUnsafe(wifiInfo, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.WifiInfoEntry$Companion", "getBSSID", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getBSSIDUnsafe(WifiInfo wifiInfo, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_wifiInfo_getBSSID", 101100), new ALambdaS841S0100000_10(wifiInfo, 74));
        }

        @JvmStatic
        public final Integer getIpAddress(WifiInfo wifiInfo, Cert cert) {
            int iValueOf = 0;
            try {
                iValueOf = Integer.valueOf(WifiInfoEntry.Companion.getIpAddressUnsafe(wifiInfo, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.WifiInfoEntry$Companion", "getIpAddress", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }

        @JvmStatic
        public final int getIpAddressUnsafe(WifiInfo wifiInfo, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_wifiInfo_getIpAddress", 102304), new ALambdaS841S0100000_10(wifiInfo, 75))).intValue();
        }

        @JvmStatic
        public final String getMacAddress(WifiInfo wifiInfo, Cert cert) {
            try {
                return WifiInfoEntry.Companion.getMacAddressUnsafe(wifiInfo, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.WifiInfoEntry$Companion", "gmacadd", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getMacAddressUnsafe(WifiInfo wifiInfo, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_wifiInfo_getMacAddress", 101700), new ALambdaS841S0100000_10(wifiInfo, 76));
        }

        @JvmStatic
        public final String getSSID(WifiInfo wifiInfo, Cert cert) {
            try {
                return WifiInfoEntry.Companion.getSSIDUnsafe(wifiInfo, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.WifiInfoEntry$Companion", "gssid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getSSIDUnsafe(WifiInfo wifiInfo, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_wifiInfo_getSSID", 101000), new ALambdaS837S0100000_6(wifiInfo, 245));
        }
    }
}
