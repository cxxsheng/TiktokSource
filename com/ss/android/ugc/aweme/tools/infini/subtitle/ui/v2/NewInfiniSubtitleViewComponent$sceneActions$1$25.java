package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C0SPH;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$25 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$25(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "showConsole", "showConsole()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C0SPH c0sphZ0 = ((NewInfiniSubtitleViewComponent) this.receiver).z0();
        if (c0sphZ0 != null) {
            c0sphZ0.sb1();
        }
    }
}
