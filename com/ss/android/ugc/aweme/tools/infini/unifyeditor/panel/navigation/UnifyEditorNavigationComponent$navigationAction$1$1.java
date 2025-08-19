package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.navigation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorNavigationComponent$navigationAction$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public UnifyEditorNavigationComponent$navigationAction$1$1(Object obj) {
        super(0, obj, UnifyEditorNavigationComponent.class, "onCancelClick", "onCancelClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((UnifyEditorNavigationComponent) this.receiver).t0().m70(true);
    }
}
