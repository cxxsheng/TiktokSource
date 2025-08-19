package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_sdk_reuse_im_sdk_client")
/* loaded from: classes37.dex */
public final class ImSdkReuseImSdkClientExperiment {

    @Group(isDefault = true, value = "关闭")
    public static final boolean DISABLE = false;

    @Group("开启")
    public static final boolean ENABLE = true;
    public static final ImSdkReuseImSdkClientExperiment INSTANCE = new ImSdkReuseImSdkClientExperiment();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(45));

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
