package com.ss.android.ugc.aweme.specact.pendant.manager;

import X.C1103080ehb;
import X.InterfaceC1101640efH;
import X.InterfaceC1102410egW;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.match.MatchRuleManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantTaskTrigger extends MatchRuleManager {
    public static final C1103080ehb Companion = new Object() { // from class: X.0ehb
    };
    public static Function0<Boolean> businessCondition = AFLambdaS323S0000000_25.get$arr$(475);

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.match.MatchRuleManager, X.InterfaceC1102150eg6
    public void onCreate(InterfaceC1102410egW task, InterfaceC1101640efH delegate) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        super.onCreate(task, delegate);
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void bindRule(InterfaceC1102410egW task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        super.bindRule(task, new ALambdaS498S0200000_25(this, (PendantTaskTrigger) onRuleChange, (Function1<? super Boolean, Unit>) 49));
    }
}
