package com.ss.android.ugc.aweme.social.familiarrecommend.exp;

import X.C19450410wV;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("profile_recommend_tip_config")
/* loaded from: classes33.dex */
public final class ProfileRecommendTipSettings {
    public static final ProfileRecommendTipSettings LIZ = new ProfileRecommendTipSettings();

    @Group("默认配置")
    public static final C19450410wV LIZIZ = new C19450410wV(true, "你推荐过的作品，仅互关朋友可见", 3, 24);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(687));
}
