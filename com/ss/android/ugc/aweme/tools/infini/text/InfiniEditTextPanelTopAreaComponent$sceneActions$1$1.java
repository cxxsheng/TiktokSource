package com.ss.android.ugc.aweme.tools.infini.text;

import X.AbstractC740640Suh;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<AbstractC740640Suh, Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$1(Object obj) {
        super(1, obj, InfiniEditTextPanelTopAreaComponent.class, "quitPanel", "quitPanel(Lcom/ss/android/ugc/aweme/sticker/TextStickerHidePanelFrom;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC740640Suh abstractC740640Suh) {
        invoke2(abstractC740640Suh);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC740640Suh p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InfiniEditTextPanelTopAreaComponent) this.receiver).F0(p0);
    }
}
