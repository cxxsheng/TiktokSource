package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C1719280ujT;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.PopTipComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.MarkReadComponent;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class GroupChatRoomRootUI2 extends ChatRoomRootUI2 {
    public final GroupSessionInfo groupSessionInfo;

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2, com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final GroupSessionInfo getGroupSessionInfo() {
        return this.groupSessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2, com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        RipsDslKt.scopedData(this, new ALambdaS918S0100000_34(this, 652));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ChatRoomRootLogic2 provideLogic() {
        return new GroupChatRoomRootLogic2(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2
    public C1719280ujT buildRootComponentWrapper() {
        RipsGroupRootImComponent ripsGroupRootImComponent = new RipsGroupRootImComponent(getInjectionAware());
        ripsGroupRootImComponent.LJIIL(new GroupChatComponent());
        ripsGroupRootImComponent.LJIIL(new PopTipComponent(getSessionInfo()));
        ripsGroupRootImComponent.LJIIL(new MarkReadComponent(this.groupSessionInfo.getConversationId()));
        return ripsGroupRootImComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatRoomRootUI2(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = getSessionInfo();
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        this.groupSessionInfo = (GroupSessionInfo) sessionInfo;
    }
}
