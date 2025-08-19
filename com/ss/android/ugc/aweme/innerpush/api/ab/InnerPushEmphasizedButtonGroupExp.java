package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("inner_push_emphasized_button_group_list")
/* loaded from: classes44.dex */
public final class InnerPushEmphasizedButtonGroupExp {
    public static final InnerPushEmphasizedButtonGroupExp INSTANCE = new InnerPushEmphasizedButtonGroupExp();

    @Group(isDefault = true, value = "默认")
    public static final EmphasizedButtonGroup DEFAULT = new EmphasizedButtonGroup();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(351));

    public final EmphasizedButtonGroup getDEFAULT() {
        return DEFAULT;
    }

    public final EmphasizedButtonGroup getValue() {
        return (EmphasizedButtonGroup) value$delegate.getValue();
    }
}
