package com.bytedance.bpea.entry.api.device.info;

import android.net.NetworkCapabilities;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public final class NetworkCapabilitiesEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final Integer getLinkDownstreamBandwidthKbps(NetworkCapabilities networkCapabilities, Cert cert) {
        return Companion.getLinkDownstreamBandwidthKbps(networkCapabilities, cert);
    }

    @JvmStatic
    public static final int getLinkDownstreamBandwidthKbpsUnsafe(NetworkCapabilities networkCapabilities, Cert cert) {
        return Companion.getLinkDownstreamBandwidthKbpsUnsafe(networkCapabilities, cert);
    }

    @JvmStatic
    public static final Integer getLinkUpstreamBandwidthKbps(NetworkCapabilities networkCapabilities, Cert cert) {
        return Companion.getLinkUpstreamBandwidthKbps(networkCapabilities, cert);
    }

    @JvmStatic
    public static final int getLinkUpstreamBandwidthKbpsUnsafe(NetworkCapabilities networkCapabilities, Cert cert) {
        return Companion.getLinkUpstreamBandwidthKbpsUnsafe(networkCapabilities, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final Integer getLinkDownstreamBandwidthKbps(NetworkCapabilities networkCapabilities, Cert cert) {
            int iValueOf = -1;
            try {
                iValueOf = Integer.valueOf(NetworkCapabilitiesEntry.Companion.getLinkDownstreamBandwidthKbpsUnsafe(networkCapabilities, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.NetworkCapabilitiesEntry$Companion", "getLinkDownstreamBandwidthKbps", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }

        @JvmStatic
        public final int getLinkDownstreamBandwidthKbpsUnsafe(NetworkCapabilities networkCapabilities, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_networkCapabilities_getLinkDownstreamBandwidthKbpsUnsafe", 102024), new ALambdaS851S0100000_20(networkCapabilities, 60))).intValue();
        }

        @JvmStatic
        public final Integer getLinkUpstreamBandwidthKbps(NetworkCapabilities networkCapabilities, Cert cert) {
            int iValueOf = -1;
            try {
                iValueOf = Integer.valueOf(NetworkCapabilitiesEntry.Companion.getLinkUpstreamBandwidthKbpsUnsafe(networkCapabilities, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.NetworkCapabilitiesEntry$Companion", "getLinkUpstreamBandwidthKbps", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }

        @JvmStatic
        public final int getLinkUpstreamBandwidthKbpsUnsafe(NetworkCapabilities networkCapabilities, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_networkCapabilities_getLinkUpstreamBandwidthKbpsUnsafe", 102025), new ALambdaS851S0100000_20(networkCapabilities, 61))).intValue();
        }
    }
}
