package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_relation_query_filter")
/* loaded from: classes31.dex */
public final class IMRelationQueryFilterExperiment {

    @Group(isDefault = true, value = "线上")
    public static final int DISABLE = 0;

    @Group("启动拦截")
    public static final int ENABLE = 1;
    public static final IMRelationQueryFilterExperiment INSTANCE = new IMRelationQueryFilterExperiment();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(464));

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
