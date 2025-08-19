package com.ss.android.ugc.aweme.tools.infini.tag;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniTagPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniTagPanelComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniTagPanelComponent.class, "hideTagPanel", "hideTagPanel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((InfiniTagPanelComponent) this.receiver).HC();
    }
}
