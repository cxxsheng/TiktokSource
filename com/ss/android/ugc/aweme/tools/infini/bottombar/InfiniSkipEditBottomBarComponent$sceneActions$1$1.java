package com.ss.android.ugc.aweme.tools.infini.bottombar;

import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniSkipEditBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniSkipEditBottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniSkipEditBottomBarComponent.class, "imagePublishClick", "imagePublishClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniSkipEditBottomBarComponent infiniSkipEditBottomBarComponent = (InfiniSkipEditBottomBarComponent) this.receiver;
        ((InfiniNextApi) infiniSkipEditBottomBarComponent.f.getValue(infiniSkipEditBottomBarComponent, InfiniSkipEditBottomBarComponent.i[2])).AK();
    }
}
