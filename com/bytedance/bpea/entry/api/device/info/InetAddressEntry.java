package com.bytedance.bpea.entry.api.device.info;

import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS841S0100000_10;

/* loaded from: classes3.dex */
public final class InetAddressEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final String getHostAddress(Inet4Address inet4Address, Cert cert) {
        return Companion.getHostAddress(inet4Address, cert);
    }

    @JvmStatic
    public static final String getHostAddress(Inet6Address inet6Address, Cert cert) {
        return Companion.getHostAddress(inet6Address, cert);
    }

    @JvmStatic
    public static final String getHostAddress(InetAddress inetAddress, Cert cert) {
        return Companion.getHostAddress(inetAddress, cert);
    }

    @JvmStatic
    public static final String getHostAddressUnsafe(Inet4Address inet4Address, Cert cert) {
        return Companion.getHostAddressUnsafe(inet4Address, cert);
    }

    @JvmStatic
    public static final String getHostAddressUnsafe(Inet6Address inet6Address, Cert cert) {
        return Companion.getHostAddressUnsafe(inet6Address, cert);
    }

    @JvmStatic
    public static final String getHostAddressUnsafe(InetAddress inetAddress, Cert cert) {
        return Companion.getHostAddressUnsafe(inetAddress, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final String getHostAddress(Inet4Address inet4Address, Cert cert) {
            try {
                return InetAddressEntry.Companion.getHostAddressUnsafe(inet4Address, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.InetAddressEntry$Companion", "ghosadd", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getHostAddressUnsafe(InetAddress inetAddress, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_inetAddress_getHostAddress", 102400), new ALambdaS841S0100000_10(inetAddress, 39));
        }

        @JvmStatic
        public final String getHostAddress(InetAddress inetAddress, Cert cert) {
            try {
                return InetAddressEntry.Companion.getHostAddressUnsafe(inetAddress, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.InetAddressEntry$Companion", "ghosadd", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getHostAddressUnsafe(final Inet6Address inet6Address, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_inet6Address_getHostAddress", 100027), new Function0<String>() { // from class: com.bytedance.bpea.entry.api.device.info.InetAddressEntry$Companion$getHostAddressUnsafe$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static String com_bytedance_bpea_entry_api_device_info_InetAddressEntry$Companion$getHostAddressUnsafe$3_1706819115_java_net_Inet6Address_getHostAddress(Inet6Address inet6Address2) {
                    if (HeliosOptimize.shouldSkip(100028, inet6Address2)) {
                        return inet6Address2.getHostAddress();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(100028, inet6Address2, objArr)) {
                        return inet6Address2.getHostAddress();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                    extraInfo.setHashTokenValue(1706819115);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(100028, "java/net/Inet6Address", "getHostAddress", inet6Address2, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(100028, "java/net/Inet6Address", "getHostAddress", inet6Address2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String hostAddress = inet6Address2.getHostAddress();
                    heliosApiHook.postInvoke(100028, "java/net/Inet6Address", "getHostAddress", inet6Address2, objArr, hostAddress, extraInfo, true);
                    return hostAddress;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    return com_bytedance_bpea_entry_api_device_info_InetAddressEntry$Companion$getHostAddressUnsafe$3_1706819115_java_net_Inet6Address_getHostAddress(inet6Address);
                }
            });
        }

        @JvmStatic
        public final String getHostAddress(Inet6Address inet6Address, Cert cert) {
            try {
                return InetAddressEntry.Companion.getHostAddressUnsafe(inet6Address, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.InetAddressEntry$Companion", "ghosadd", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getHostAddressUnsafe(final Inet4Address inet4Address, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_inet4Address_getHostAddress", 100028), new Function0<String>() { // from class: com.bytedance.bpea.entry.api.device.info.InetAddressEntry$Companion$getHostAddressUnsafe$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static String com_bytedance_bpea_entry_api_device_info_InetAddressEntry$Companion$getHostAddressUnsafe$2_1706819114_java_net_Inet4Address_getHostAddress(Inet4Address inet4Address2) {
                    if (HeliosOptimize.shouldSkip(100027, inet4Address2)) {
                        return inet4Address2.getHostAddress();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(100027, inet4Address2, objArr)) {
                        return inet4Address2.getHostAddress();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                    extraInfo.setHashTokenValue(1706819114);
                    extraInfo.psm = 1;
                    Result resultPreInvoke = heliosApiHook.preInvoke(100027, "java/net/Inet4Address", "getHostAddress", inet4Address2, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(100027, "java/net/Inet4Address", "getHostAddress", inet4Address2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String hostAddress = inet4Address2.getHostAddress();
                    heliosApiHook.postInvoke(100027, "java/net/Inet4Address", "getHostAddress", inet4Address2, objArr, hostAddress, extraInfo, true);
                    return hostAddress;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    return com_bytedance_bpea_entry_api_device_info_InetAddressEntry$Companion$getHostAddressUnsafe$2_1706819114_java_net_Inet4Address_getHostAddress(inet4Address);
                }
            });
        }
    }
}
