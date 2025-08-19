package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("im_imageview_opt")
/* loaded from: classes45.dex */
public final class ABImImageViewExperiment {
    public static final ImImageViewOpt LIZ = new ImImageViewOpt(false, false);

    @Group(isDefault = true, value = "开启")
    public static final ImImageViewOpt LIZIZ = new ImImageViewOpt(true, true);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(573));

    @JvmStatic
    public static final boolean LIZ() {
        return ((ImImageViewOpt) LIZJ.getValue()).getOpen();
    }
}
