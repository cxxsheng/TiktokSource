package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C961050b0W;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("im_disable_action_exp")
/* loaded from: classes17.dex */
public final class ABIMDisableActionExp {

    @Group(isDefault = true, value = "对照组")
    public static final C961050b0W LIZ = new C961050b0W(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(686));

    public static boolean LIZ() {
        return ((C961050b0W) LIZIZ.getValue()).LIZ();
    }
}
