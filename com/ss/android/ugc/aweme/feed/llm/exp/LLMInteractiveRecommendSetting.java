package com.ss.android.ugc.aweme.feed.llm.exp;

import X.C2240371Cfg;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("llm_interactive_recommend_setting")
/* loaded from: classes44.dex */
public final class LLMInteractiveRecommendSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final C2240371Cfg LIZ = new C2240371Cfg();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(163));

    public static C2240371Cfg LIZ() {
        return (C2240371Cfg) LIZIZ.getValue();
    }
}
