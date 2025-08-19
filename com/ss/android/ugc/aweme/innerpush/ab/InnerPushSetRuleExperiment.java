package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("inner_push_exp_exit_rules")
/* loaded from: classes40.dex */
public final class InnerPushSetRuleExperiment {
    public static final InnerPushSetRuleExperiment INSTANCE = new InnerPushSetRuleExperiment();

    @Group(isDefault = true, value = "对照组")
    public static final InnerPushExitInfo[] DEFAULT = new InnerPushExitInfo[0];
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(691));

    public final InnerPushExitInfo[] getDEFAULT() {
        return DEFAULT;
    }

    private final InnerPushExitInfo[] getValue() {
        return (InnerPushExitInfo[]) value$delegate.getValue();
    }

    public final List<InnerPushExitInfo> getConfig() {
        return ArraysKt___ArraysKt.toList(getValue());
    }
}
