package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleUI;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChatTitleUI extends ChatTitleUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatTitleLogical provideLogic() {
        GroupSessionInfo groupSessionInfo;
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        if (!(obj instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) obj) == null) {
            return null;
        }
        return new GroupTitleLogical(getInjectionAware(), groupSessionInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
