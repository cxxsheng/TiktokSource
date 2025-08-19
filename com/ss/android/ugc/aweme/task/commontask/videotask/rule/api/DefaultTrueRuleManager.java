package com.ss.android.ugc.aweme.task.commontask.videotask.rule.api;

import X.InterfaceC1102140eg5;
import X.InterfaceC1102410egW;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DefaultTrueRuleManager implements InterfaceC1102140eg5 {
    @Override // X.InterfaceC1102140eg5
    public void bindRule(InterfaceC1102410egW task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
    }

    @Override // X.InterfaceC1102140eg5
    public boolean onFinishClick(String str) {
        return false;
    }

    @Override // X.InterfaceC1102140eg5
    public void unbind() {
    }
}
