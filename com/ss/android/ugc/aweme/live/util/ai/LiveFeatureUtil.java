package com.ss.android.ugc.aweme.live.util.ai;

import X.C1104700ekD;
import X.C18BX;
import X.C459410HtA;
import X.InterfaceC21684919n2;
import X.InterfaceC912590ZkM;
import Y.AConsumerS131S0100000_44;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LiveFeatureUtil implements InterfaceC21684919n2 {
    public static final LiveFeatureUtil LIZ = new LiveFeatureUtil();
    public static C18BX LIZIZ;
    public static boolean LIZJ;

    static {
        InterfaceC912590ZkM featureManager;
        Lazy lazy = ServiceCache.LIZ;
        boolean z = false;
        IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            AhaUtil.Companion.getClass();
            new C459410HtA();
            if (C459410HtA.LJ() == 64) {
                z = true;
            }
            featureManager.LJIILL("is_64_apk", Boolean.valueOf(z), FeatureType.DYNAMIC);
        }
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS131S0100000_44((Function1) AFLambdaS380S0000000_22.get$arr$(236), 58));
    }

    @Override // X.InterfaceC21684919n2
    public final boolean LIZIZ(C1104700ekD log) {
        Intrinsics.checkNotNullParameter(log, "log");
        C18BX c18bx = LIZIZ;
        if (c18bx != null) {
            c18bx.LIZIZ(log.LIZIZ, log.LIZ, log.LIZJ);
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC21684919n2
    public final boolean LIZ(C1104700ekD log, String channelId) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        C18BX c18bx = LIZIZ;
        if (c18bx != null) {
            c18bx.LIZ();
            return true;
        }
        return true;
    }
}
