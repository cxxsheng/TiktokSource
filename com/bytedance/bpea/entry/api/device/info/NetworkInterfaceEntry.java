package com.bytedance.bpea.entry.api.device.info;

import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.NetworkInterface;
import java.util.Enumeration;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;

/* loaded from: classes3.dex */
public final class NetworkInterfaceEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final byte[] getHardwareAddress(NetworkInterface networkInterface, Cert cert) {
        return Companion.getHardwareAddress(networkInterface, cert);
    }

    @JvmStatic
    public static final byte[] getHardwareAddressUnsafe(NetworkInterface networkInterface, Cert cert) {
        return Companion.getHardwareAddressUnsafe(networkInterface, cert);
    }

    @JvmStatic
    public static final Enumeration<NetworkInterface> getNetworkInterfaces(Cert cert) {
        return Companion.getNetworkInterfaces(cert);
    }

    @JvmStatic
    public static final Enumeration<NetworkInterface> getNetworkInterfacesUnsafe(Cert cert) {
        return Companion.getNetworkInterfacesUnsafe(cert);
    }

    public static final class Companion {
        @JvmStatic
        public final Enumeration<NetworkInterface> getNetworkInterfaces(Cert cert) {
            try {
                return NetworkInterfaceEntry.Companion.getNetworkInterfacesUnsafe(cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.NetworkInterfaceEntry$Companion", "gnetint25", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Enumeration<NetworkInterface> getNetworkInterfacesUnsafe(Cert cert) {
            return (Enumeration) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_networkInterface_getNetworkInterfaces", 100016), AFLambdaS306S0000000_10.get$arr$(50));
        }

        @JvmStatic
        public final byte[] getHardwareAddress(NetworkInterface networkInterface, Cert cert) {
            try {
                return NetworkInterfaceEntry.Companion.getHardwareAddressUnsafe(networkInterface, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.NetworkInterfaceEntry$Companion", "gharadd", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final byte[] getHardwareAddressUnsafe(NetworkInterface networkInterface, Cert cert) {
            return (byte[]) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_networkInterface_getHardwareAddress", 101701), new ALambdaS841S0100000_10(networkInterface, 41));
        }
    }
}
