package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1716570uf6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_fresco_preload_control")
/* loaded from: classes29.dex */
public final class ImFrescoPreloadControlExp {

    @Group(isDefault = true, value = "线上")
    public static final C1716570uf6 LIZ = new C1716570uf6(false, 10, 15, UserPublishActiveness.INVALID_VALUE);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(555));

    public static final boolean LIZ() {
        return ((C1716570uf6) LIZIZ.getValue()).LIZIZ();
    }
}
