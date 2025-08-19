package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadChatAvatarUI extends ChatAvatarUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatAvatarLogical provideLogic() {
        ThreadSessionInfo threadSessionInfo;
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        if (!(obj instanceof ThreadSessionInfo) || (threadSessionInfo = (ThreadSessionInfo) obj) == null) {
            return null;
        }
        return new ThreadAvatarLogical(getInjectionAware(), threadSessionInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadChatAvatarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
