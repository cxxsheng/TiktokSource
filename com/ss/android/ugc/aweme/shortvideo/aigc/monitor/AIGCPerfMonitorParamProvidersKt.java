package com.ss.android.ugc.aweme.shortvideo.aigc.monitor;

import O.O;
import X.C0GK2;
import X.C0GNG;
import X.C0GNP;
import X.C0GNQ;
import X.C13B7;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCPerfMonitorParamProvidersKt {
    public static final Function1<C0GNP, List<C0GNQ>> LIZ() {
        return AFLambdaS362S0000000_9.get$arr$(335);
    }

    public static final void LIZJ(C0GK2 c0gk2) {
        Intrinsics.checkNotNullParameter(c0gk2, "<this>");
        try {
            C13B7 networkQuality = TTNetInit.getNetworkQuality();
            if (networkQuality != null) {
                c0gk2.param("common_net_quality_http_rtt", String.valueOf(networkQuality.LIZIZ));
                c0gk2.param("common_net_quality_transport_rtt", String.valueOf(networkQuality.LIZ));
                c0gk2.param("common_net_quality_download_speed", String.valueOf(networkQuality.LIZJ));
            }
            c0gk2.param("common_net_quality_connect_type", String.valueOf(TTNetInit.getEffectiveConnectionType()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.aig.mon.AIGCPerfMonitorParamProvidersKt", "provideNetworkStatusParams", "java/lang/Throwable", ProfileManager.VERSION);
            Log.e("aigc_core", O.C("addNetworkStatusParams error, msg:", th.getMessage()));
        }
    }

    public static final void LIZIZ(C0GK2 c0gk2, C0GNG c0gng) {
        Intrinsics.checkNotNullParameter(c0gk2, "<this>");
        if (c0gng == null) {
            return;
        }
        c0gk2.param("pic_cnt", c0gng.getMobParams().getBusinessMobParams().getPicCnt());
        c0gk2.param("video_cnt", c0gng.getMobParams().getBusinessMobParams().getVideoCnt());
        c0gk2.param("file_size", Math.round(c0gng.LIZJ().LIZ / 1024.0d));
    }
}
