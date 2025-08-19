package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$38 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$38(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "saveStyle", "saveStyle()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        if (Intrinsics.areEqual(newInfiniSubtitleViewComponent.h, "style") || Intrinsics.areEqual(newInfiniSubtitleViewComponent.h, "edit_single")) {
            newInfiniSubtitleViewComponent.c1();
        }
    }
}
