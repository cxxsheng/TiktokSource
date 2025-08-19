package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.dockbar;

import X.C681100Qgr;
import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class AIGCDockUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public AIGCDockUIComponent$sceneActions$1$3(Object obj) {
        super(1, obj, C681100Qgr.class, "showOrHideAlbumIcon", "showOrHideAlbumIcon(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        uIStateComponent.setState(new ALambdaS26S0010000_16(z, 19));
    }
}
