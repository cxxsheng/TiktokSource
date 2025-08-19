package com.bytedance.bpea.entry.api.device.info;

import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS841S0100000_10;

/* loaded from: classes3.dex */
public final class NetworkInfoEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final String getExtraInfo(NetworkInfo networkInfo, Cert cert) {
        return Companion.getExtraInfo(networkInfo, cert);
    }

    @JvmStatic
    public static final String getExtraInfoUnsafe(NetworkInfo networkInfo, Cert cert) {
        return Companion.getExtraInfoUnsafe(networkInfo, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final String getExtraInfo(NetworkInfo networkInfo, Cert cert) {
            try {
                return NetworkInfoEntry.Companion.getExtraInfoUnsafe(networkInfo, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.NetworkInfoEntry$Companion", "gexi", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getExtraInfoUnsafe(NetworkInfo networkInfo, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_networkInfo_getExtraInfo", 102026), new ALambdaS841S0100000_10(networkInfo, 40));
        }
    }
}
