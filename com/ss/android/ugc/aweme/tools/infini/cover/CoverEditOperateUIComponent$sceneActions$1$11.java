package com.ss.android.ugc.aweme.tools.infini.cover;

import X.InterfaceC766270Tuw;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverTemplateExpandState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverEditOperateUIComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function1<CoverTemplateExpandState, Unit> {
    public CoverEditOperateUIComponent$sceneActions$1$11(Object obj) {
        super(1, obj, CoverEditOperateUIComponent.class, "updateCoverTemplateExpandState", "updateCoverTemplateExpandState(Lcom/ss/android/ugc/aweme/tools/infini/cover/selector/utils/CoverTemplateExpandState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CoverTemplateExpandState coverTemplateExpandState) {
        invoke2(coverTemplateExpandState);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CoverTemplateExpandState p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        CoverEditOperateUIComponent coverEditOperateUIComponent = (CoverEditOperateUIComponent) this.receiver;
        InterfaceC766270Tuw interfaceC766270Tuw = (InterfaceC766270Tuw) coverEditOperateUIComponent.r.getValue(coverEditOperateUIComponent, CoverEditOperateUIComponent.L[12]);
        if (interfaceC766270Tuw != null) {
            interfaceC766270Tuw.Nj0(p0);
        }
    }
}
