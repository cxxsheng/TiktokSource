package com.ss.android.ugc.aweme.task.commontask.videotask.rule.match;

import X.InterfaceC1101640efH;
import X.InterfaceC1102150eg6;
import X.InterfaceC1102410egW;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class MatchRuleManager extends BaseRuleManager implements InterfaceC1102150eg6 {
    public final String TAG = "MatchRuleManager";

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public boolean getDefaultRuleValue() {
        return true;
    }

    @Override // X.InterfaceC1102150eg6
    public void onDestory() {
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public boolean operateRule(boolean z, boolean z2) {
        return z && z2;
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public Object getRuleData(InterfaceC1102410egW task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return task.LIZLLL().LJII();
    }

    public void onCreate(InterfaceC1102410egW task, InterfaceC1101640efH delegate) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        bindRule(task, new ALambdaS498S0200000_25(delegate, this, 57));
    }
}
