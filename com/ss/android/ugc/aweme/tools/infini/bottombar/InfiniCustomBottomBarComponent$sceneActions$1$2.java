package com.ss.android.ugc.aweme.tools.infini.bottombar;

import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniCustomBottomBarComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<String> {
    public InfiniCustomBottomBarComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniCustomBottomBarComponent.class, "onNextText", "onNextText()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        FlowControl flowControl = ((InfiniCustomBottomBarComponent) this.receiver).e;
        if (flowControl != null) {
            return flowControl.getBtnText();
        }
        return null;
    }
}
