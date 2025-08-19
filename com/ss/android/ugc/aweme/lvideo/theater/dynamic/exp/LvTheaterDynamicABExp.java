package com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("enable_lv_theater_dynamic")
/* loaded from: classes40.dex */
public final class LvTheaterDynamicABExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
