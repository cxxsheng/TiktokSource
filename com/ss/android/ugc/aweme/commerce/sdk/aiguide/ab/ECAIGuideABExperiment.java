package com.ss.android.ugc.aweme.commerce.sdk.aiguide.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@NoCache
@ABKey("commerce_llm_shopping_guide_ab_params")
/* loaded from: classes38.dex */
public final class ECAIGuideABExperiment {

    @Group(isDefault = true, value = "对照组")
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(77));
}
