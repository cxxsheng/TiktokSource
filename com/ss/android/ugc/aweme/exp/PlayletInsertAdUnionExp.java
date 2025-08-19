package com.ss.android.ugc.aweme.exp;

import X.C20028813Id;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("playlet_insert_ad_union_exp")
/* loaded from: classes36.dex */
public final class PlayletInsertAdUnionExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C20028813Id LIZ = new C20028813Id();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(263));

    public static C20028813Id LIZ() {
        return (C20028813Id) LIZIZ.getValue();
    }
}
