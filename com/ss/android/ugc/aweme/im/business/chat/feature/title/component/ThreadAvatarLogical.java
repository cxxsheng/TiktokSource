package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C1723450uqC;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadAvatarLogical extends ChatAvatarLogical {
    public final ThreadSessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        updateState();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        updateState();
        initActiveView();
    }

    private final void updateState() {
        setState(new ALambdaS918S0100000_34(C1723450uqC.LIZ().LJII(this.sessionInfo.getAttachedConversationId()), 471));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical
    public void initActiveView() {
        boolean online;
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.CHAT_PULL, this.sessionInfo.getConversationId());
        if (groupActiveInfoLJIIIZ != null) {
            online = groupActiveInfoLJIIIZ.getOnline();
        } else {
            online = false;
        }
        updateActiveView(online, this.sessionInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadAvatarLogical(InjectionAware injectionAware, ThreadSessionInfo sessionInfo) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.sessionInfo = sessionInfo;
    }
}
