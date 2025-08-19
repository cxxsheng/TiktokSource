package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra;

import X.C0TMB;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorExtraComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public TitleEditorExtraComponent$sceneActions$1$3(Object obj) {
        super(0, obj, TitleEditorExtraComponent.class, "onToggleEditorExpandStatesClick", "onToggleEditorExpandStatesClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C0TMB c0tmbU0 = ((TitleEditorExtraComponent) this.receiver).u0();
        if (c0tmbU0 != null) {
            c0tmbU0.PA();
        }
    }
}
