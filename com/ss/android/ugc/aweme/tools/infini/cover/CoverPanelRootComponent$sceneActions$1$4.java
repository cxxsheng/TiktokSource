package com.ss.android.ugc.aweme.tools.infini.cover;

import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverTemplateExpandState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class CoverPanelRootComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<CoverTemplateExpandState, Unit> {
    public CoverPanelRootComponent$sceneActions$1$4(Object obj) {
        super(1, obj, CoverPanelRootComponent.class, "panelTouchMove", "panelTouchMove(Lcom/ss/android/ugc/aweme/tools/infini/cover/selector/utils/CoverTemplateExpandState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CoverTemplateExpandState coverTemplateExpandState) {
        invoke2(coverTemplateExpandState);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CoverTemplateExpandState p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CoverPanelRootComponent) this.receiver).x0(p0);
    }
}
