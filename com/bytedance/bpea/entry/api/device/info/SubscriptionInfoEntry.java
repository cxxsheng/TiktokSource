package com.bytedance.bpea.entry.api.device.info;

import android.telephony.SubscriptionInfo;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS841S0100000_10;

/* loaded from: classes3.dex */
public final class SubscriptionInfoEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final String getIccId(SubscriptionInfo subscriptionInfo, Cert cert) {
        return Companion.getIccId(subscriptionInfo, cert);
    }

    @JvmStatic
    public static final String getIccIdUnsafe(SubscriptionInfo subscriptionInfo, Cert cert) {
        return Companion.getIccIdUnsafe(subscriptionInfo, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final String getIccId(SubscriptionInfo subscriptionInfo, Cert cert) {
            try {
                return SubscriptionInfoEntry.Companion.getIccIdUnsafe(subscriptionInfo, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SubscriptionInfoEntry$Companion", "giccid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getIccIdUnsafe(SubscriptionInfo subscriptionInfo, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_subscriptionInfo_getIccId", 101500), new ALambdaS841S0100000_10(subscriptionInfo, 45));
        }
    }
}
