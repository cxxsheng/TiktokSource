package com.ss.android.ugc.aweme.feed.experiment;

import X.C1919470zwM;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey(preciseExperiment = true, value = "personal_recommend_back_new_config")
/* loaded from: classes33.dex */
public final class PersonalRecommendBottomBarConfig {
    public static final PersonalRecommendBottomBarConfig LIZ = new PersonalRecommendBottomBarConfig();

    @Group(isDefault = true, value = "线上对照-无个性化推荐交互底bar")
    public static final C1919470zwM LIZIZ = new C1919470zwM(false, 3, 24, 7, 5);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(282));

    public static boolean LIZ() {
        return ((C1919470zwM) LIZJ.getValue()).LJFF();
    }
}
