package com.ss.android.ugc.aweme.tools.infini.aienhance.animation;

import X.AbstractC767230TwU;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.SwipeAnimationImageView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class AiEnhanceAnimationComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<SwipeAnimationImageView> {
    public AiEnhanceAnimationComponent$sceneActions$1$2(Object obj) {
        super(0, obj, AiEnhanceAnimationComponent.class, "getWindowAnimView", "getWindowAnimView()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/view/SwipeAnimationImageView;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final SwipeAnimationImageView invoke() {
        AiEnhanceAnimationComponent aiEnhanceAnimationComponent = (AiEnhanceAnimationComponent) this.receiver;
        AbstractC767230TwU activeWindow = ((InfiniWindowsPreviewApi) aiEnhanceAnimationComponent.c.getValue(aiEnhanceAnimationComponent, AiEnhanceAnimationComponent.l[0])).FW0().getActiveWindow();
        if (activeWindow != null) {
            return activeWindow.LIZ();
        }
        return null;
    }
}
