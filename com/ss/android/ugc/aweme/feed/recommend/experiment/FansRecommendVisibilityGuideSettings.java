package com.ss.android.ugc.aweme.feed.recommend.experiment;

import X.C18FH;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("fans_recommend_visibility_guide_config")
/* loaded from: classes40.dex */
public final class FansRecommendVisibilityGuideSettings {

    @Group(isDefault = true, value = "线上")
    public static final C18FH LIZ = new C18FH(null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS342S0000000_44.get$arr$(549));

    public static C18FH LIZ() {
        return (C18FH) LIZIZ.getValue();
    }
}
