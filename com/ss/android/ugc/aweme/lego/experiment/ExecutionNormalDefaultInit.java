package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_execution_normal_default_init")
/* loaded from: classes21.dex */
public final class ExecutionNormalDefaultInit implements ExecutionValueProvider {

    @Group(isDefault = true, value = "默认值")
    public static final long DEFAULT = 0;
    public static final String REPO_EXECUTION_NORMAL_DEFAULT_INIT = "repo_execution_normal_default_init";
    public static final ExecutionNormalDefaultInit INSTANCE = new ExecutionNormalDefaultInit();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1044));

    @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
    public ExecutionValue value() {
        return getValue();
    }

    private final ExecutionValue getValue() {
        return (ExecutionValue) value$delegate.getValue();
    }
}
