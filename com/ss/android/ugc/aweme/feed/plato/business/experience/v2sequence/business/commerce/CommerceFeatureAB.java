package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.commerce;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("fanta_commerce_feature_ab")
/* loaded from: classes12.dex */
public final class CommerceFeatureAB {

    @Group(isDefault = true, value = "default")
    public static final CommerceFeatureConfig LIZ = new CommerceFeatureConfig(SetsKt__SetsJVMKt.setOf("homepage_hot"), SetsKt__SetsJVMKt.setOf("homepage_hot"), SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "livesdk_live_show"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(458));
}
