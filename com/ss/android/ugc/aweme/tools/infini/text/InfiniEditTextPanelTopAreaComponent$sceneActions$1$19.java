package com.ss.android.ugc.aweme.tools.infini.text;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$19 extends FunctionReferenceImpl implements Function1<List<? extends String>, Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$19(Object obj) {
        super(1, obj, InfiniEditTextPanelTopAreaComponent.class, "touchScalePreviewInputView", "touchScalePreviewInputView(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
        invoke2((List<String>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<String> list) {
        ((InfiniEditTextPanelTopAreaComponent) this.receiver).x0().rb0(list);
    }
}
