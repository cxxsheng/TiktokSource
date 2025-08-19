package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("comment_quick_gif_recommend_input_search")
/* loaded from: classes32.dex */
public final class CommentQuickGifRecommendInputSearchExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(438));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1 && ((Boolean) AutoRecommendPanelShowGifEnableSetting.LIZ.getValue()).booleanValue() && ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn()) {
            return true;
        }
        return false;
    }
}
