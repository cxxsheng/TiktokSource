package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("AWESplashIntelligentRequestConfig")
/* loaded from: classes40.dex */
public final class SplashSmartStartUpAb {

    @Group(isDefault = true, value = "不进行抖音开屏实时请求实验")
    public static final SplashSmartStartUpModel LIZ;
    public static final Lazy LIZIZ;

    static {
        SplashSmartStartUpModel.Companion.getClass();
        LIZ = SplashSmartStartUpModel.DEFAULT;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(45));
    }
}
