package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.RequestZTConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_sdk_request_zt")
/* loaded from: classes37.dex */
public final class SDKRequestZTExperiment {
    public static final SDKRequestZTExperiment INSTANCE = new SDKRequestZTExperiment();

    @Group(isDefault = true, value = "使用线上验证方式")
    public static final RequestZTConfig DEFAULT = new RequestZTConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(47));

    public final RequestZTConfig getDEFAULT() {
        return DEFAULT;
    }

    public final RequestZTConfig getValue() {
        return (RequestZTConfig) value$delegate.getValue();
    }
}
