package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleChatCallUI extends ChatCallUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatCallLogical provideLogic() {
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        InjectionAware injectionAware = getInjectionAware();
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        SingleChatCallLogic singleChatCallLogic = new SingleChatCallLogic(injectionAware, (SingleSessionInfo) sessionInfo);
        setChatCallLogical(singleChatCallLogic);
        return singleChatCallLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatCallUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
