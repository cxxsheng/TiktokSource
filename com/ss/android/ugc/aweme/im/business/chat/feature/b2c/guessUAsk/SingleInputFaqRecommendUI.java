package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleInputFaqRecommendUI extends InputFaqRecommendUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendUI, com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public InputFaqRecommendLogic provideLogic() {
        return new SingleInputFaqRecommendLogic(getInjectionAware());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleInputFaqRecommendUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
