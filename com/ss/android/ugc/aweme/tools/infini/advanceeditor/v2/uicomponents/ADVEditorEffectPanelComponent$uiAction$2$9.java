package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorEffectPanelComponent$uiAction$2$9(Object obj) {
        super(0, obj, ADVEditorEffectPanelComponent.class, "retry", "retry()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((ADVEditorEffectPanelComponent) this.receiver).x0().getEffectSource().LJ(true, false);
    }
}
