package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.utils;

import X.C1026280chj;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment;
import com.ss.android.ugc.aweme.homepage.feedtabguide.exp.FeedTabGuideConfigExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoToMallUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(250));

    public static boolean LIZ(Aweme aweme) {
        boolean z;
        boolean z2;
        boolean z3;
        IECHostService iECHostService;
        Integer type;
        Integer numLIZIZ;
        AnchorInfo anchorInfo;
        Integer type2;
        C1026280chj c1026280chj = C1026280chj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("!FeedTabLandingExperiment.isDefault = ");
        boolean z4 = FeedTabLandingExperiment.LIZJ;
        sb.append(!z4);
        sb.append(" ecHostService?.getRecommendStatus() == true = ");
        Lazy lazy = LIZ;
        IECHostService iECHostService2 = (IECHostService) lazy.getValue();
        if (iECHostService2 != null && iECHostService2.getRecommendStatus()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" !(aweme?.anchorInfo != null && aweme.anchorInfo?.type != AnchorInfo.SHOP) = ");
        AnchorInfo anchorInfo2 = null;
        if (aweme != null) {
            anchorInfo2 = aweme.getAnchorInfo();
        }
        if (anchorInfo2 == null || ((anchorInfo = aweme.getAnchorInfo()) != null && (type2 = anchorInfo.getType()) != null && type2.intValue() == 3)) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(" aweme?.awemeType != Constants.IAwemeType.LIVE = ");
        if (aweme != null && aweme.getAwemeType() == 101) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(!z3);
        String content = StringBuilderCache.release(sb);
        c1026280chj.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        if ((!z4 || ((numLIZIZ = FeedTabGuideConfigExperiment.LIZ().LIZIZ()) != null && numLIZIZ.intValue() == 1)) && (iECHostService = (IECHostService) lazy.getValue()) != null && iECHostService.getRecommendStatus()) {
            if (aweme != null) {
                if (aweme.getAnchorInfo() != null) {
                    AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
                    if (anchorInfo3 != null && (type = anchorInfo3.getType()) != null && type.intValue() == 3) {
                    }
                } else if (aweme != null) {
                }
                if (aweme.getAwemeType() == 101) {
                }
            }
            return true;
        }
        return false;
    }
}
