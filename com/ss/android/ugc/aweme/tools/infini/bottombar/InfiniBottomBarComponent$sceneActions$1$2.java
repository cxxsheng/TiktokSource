package com.ss.android.ugc.aweme.tools.infini.bottombar;

import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniBottomBarComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<String> {
    public InfiniBottomBarComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniBottomBarComponent.class, "onNextText", "onNextText()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        EditNextBtnConfig nextBtnConfig = ((InfiniBottomBarComponent) this.receiver).getCreationData().getUiConfigData().getNextBtnConfig();
        if (nextBtnConfig != null) {
            return nextBtnConfig.getText();
        }
        return null;
    }
}
