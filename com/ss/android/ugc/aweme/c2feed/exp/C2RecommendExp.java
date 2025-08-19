package com.ss.android.ugc.aweme.c2feed.exp;

import X.C2205031BBq;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("double_column_recommend_exp")
/* loaded from: classes42.dex */
public final class C2RecommendExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C2205031BBq LIZ = new C2205031BBq();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(89));

    public static C2205031BBq LIZ() {
        return (C2205031BBq) LIZIZ.getValue();
    }
}
