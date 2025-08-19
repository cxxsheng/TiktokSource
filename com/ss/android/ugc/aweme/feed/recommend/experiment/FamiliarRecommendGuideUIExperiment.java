package com.ss.android.ugc.aweme.feed.recommend.experiment;

import X.C2253551D2g;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("familiar_recommend_to_friends_entrance_label_config")
/* loaded from: classes44.dex */
public final class FamiliarRecommendGuideUIExperiment {

    @Group(isDefault = true, value = "default")
    public static final C2253551D2g LIZ = new C2253551D2g("推荐给朋友", "试试推荐给粉丝", "再次推荐", 1, false, 15.0d, true, 0, 0, false, 0, 0, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(169));

    public static final C2253551D2g LIZ() {
        return (C2253551D2g) LIZIZ.getValue();
    }
}
