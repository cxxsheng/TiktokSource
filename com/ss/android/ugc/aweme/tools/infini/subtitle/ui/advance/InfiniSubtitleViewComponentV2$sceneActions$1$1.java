package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniSubtitleViewComponentV2.class, "cancel", "cancel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniSubtitleViewComponentV2 infiniSubtitleViewComponentV2 = (InfiniSubtitleViewComponentV2) this.receiver;
        infiniSubtitleViewComponentV2.E0(false);
        infiniSubtitleViewComponentV2.x0().cancel();
        infiniSubtitleViewComponentV2.f13510t.setValue(Boolean.TRUE);
    }
}
