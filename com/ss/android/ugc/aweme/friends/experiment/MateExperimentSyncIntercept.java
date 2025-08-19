package com.ss.android.ugc.aweme.friends.experiment;

import X.C1288920jXL;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mate.experiment.MateEnableExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MateExperimentSyncIntercept implements InterfaceC1291470jbS {
    public static final Map<Integer, String> LIZ;

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/familiar/feed/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v2/familiar/preload/feed/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/user/profile/self/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/user/profile/other/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v2/follow/feed/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/aweme/post/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/notice/multi/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/notice/count/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v2/user/center/plan");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/social/count/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v2/feed/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v2/user/recommend/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/user/following/group/list/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/social/user/item/rec/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/story/feed/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/commit/cf/user/");
        linkedHashMap.put(Integer.valueOf(linkedHashMap.hashCode()), "/aweme/v1/social/familiar/settings/");
        LIZ = linkedHashMap;
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        String str;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            Map<Integer, String> map = LIZ;
            if (map.isEmpty()) {
                return;
            }
            if (!((LinkedHashMap) map).containsValue(request.LIZIZ.LJFF.LIZ())) {
                return;
            }
            C1288920jXL c1288920jXL = request.LIZJ;
            Map<String, Integer> map2 = MateEnableExperiment.LIZ;
            if (MateEnableExperiment.LIZ()) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
            c1288920jXL.LIZ("x-is-hit-mate", str);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fri.ex.mat30", "hre", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
