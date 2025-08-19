package com.ss.android.ugc.aweme.tools.infini.previewbottombar;

import X.C2274291DtI;
import com.bytedance.als.LogicComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class CustomInfiniPreviewBottomBarComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public CustomInfiniPreviewBottomBarComponent$sceneActions$1$4(Object obj) {
        super(0, obj, CustomInfiniPreviewBottomBarComponent.class, "onCloseFriendPublishStoryClick", "onCloseFriendPublishStoryClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        LogicComponent logicComponent = (LogicComponent) this.receiver;
        logicComponent.getClass();
        C2274291DtI.LJ(logicComponent).setResult(1004);
        C2274291DtI.LJ(logicComponent).finish();
    }
}
