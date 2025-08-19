package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@ABKey("inner_push_performance_opt")
/* loaded from: classes44.dex */
public final class InnerPushOptExp {
    public static final InnerPushOptExp INSTANCE = new InnerPushOptExp();

    @Group(isDefault = true, value = "默认")
    public static final OptConfig DEFAULT = new OptConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(357));

    public final OptConfig getDEFAULT() {
        return DEFAULT;
    }

    private final OptConfig getValue() {
        return (OptConfig) value$delegate.getValue();
    }

    public final boolean optClassPreload() {
        return Intrinsics.areEqual(getValue().getClassPreloadOpt(), Boolean.TRUE);
    }

    public final boolean optContentView() {
        return Intrinsics.areEqual(getValue().getContentViewOpt(), Boolean.TRUE);
    }

    public final boolean optImPushThread() {
        return Intrinsics.areEqual(getValue().getImPushThreadOpt(), Boolean.TRUE);
    }

    public final boolean optNitaPreload() {
        return Intrinsics.areEqual(getValue().getNitaPreloadOpt(), Boolean.TRUE);
    }

    public final boolean optRepeatBind() {
        return Intrinsics.areEqual(getValue().getRepeatBindOpt(), Boolean.TRUE);
    }
}
