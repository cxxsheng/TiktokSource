package com.ss.android.ugc.aweme.helper.imagex;

import X.C1886740z5Z;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ecom_search_image_url_transform_enable")
/* loaded from: classes32.dex */
public final class CommoditySearchImageExperiments {

    @Group(isDefault = true, value = "保持线上逻辑")
    public static final C1886740z5Z LIZ = new C1886740z5Z(0, 0, new ImageUrlTransformConfig());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS335S0000000_37.get$arr$(473));

    @JvmStatic
    public static final boolean LIZ() {
        return !Intrinsics.areEqual(((C1886740z5Z) LIZIZ.getValue()).LIZIZ(), LIZ.LIZIZ());
    }
}
