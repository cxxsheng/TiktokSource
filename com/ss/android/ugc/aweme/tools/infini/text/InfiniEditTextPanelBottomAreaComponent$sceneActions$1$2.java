package com.ss.android.ugc.aweme.tools.infini.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelBottomAreaComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public InfiniEditTextPanelBottomAreaComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniEditTextPanelBottomAreaComponent.class, "requestTextTemplateListWithKey", "requestTextTemplateListWithKey(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InfiniEditTextPanelBottomAreaComponent) this.receiver).G1(p0);
    }
}
