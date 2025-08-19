package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C1723450uqC;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.GroupBotsChangeServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.enterchat.callupschema.GroupTaskCallUpServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.CheckExchangeAnswerServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.GroupChatDynamicConfLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.GroupChatInvalidServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAVCallServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupCreateErrorServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupInfoOtherAbParamServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupPushGuideServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSendUserActionServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSetManagerServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupShareAbilityRecallServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupShowDialogServiceLogic;
import com.ss.android.ugc.aweme.im.group.impl.business.album.logic.SharedAlbumServiceLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChatRoomRootLogic2 extends ChatRoomRootLogic2 {
    public final Conversation conversation;

    public final Conversation getConversation() {
        return this.conversation;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootLogic2, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS918S0100000_34(this, 651));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatRoomRootLogic2(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.conversation = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootLogic2
    public boolean serviceLogicCanOptInner(Class<? extends RipsServiceLogic> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (super.serviceLogicCanOptInner(clazz) || Intrinsics.areEqual(clazz, GroupAVCallServiceLogic.class) || Intrinsics.areEqual(clazz, GroupCreateErrorServiceLogic.class) || Intrinsics.areEqual(clazz, GroupChatDynamicConfLogic.class) || Intrinsics.areEqual(clazz, GroupPushGuideServiceLogic.class) || Intrinsics.areEqual(clazz, GroupSendUserActionServiceLogic.class) || Intrinsics.areEqual(clazz, GroupShowDialogServiceLogic.class) || Intrinsics.areEqual(clazz, GroupShareAbilityRecallServiceLogic.class) || Intrinsics.areEqual(clazz, GroupInfoOtherAbParamServiceLogic.class) || Intrinsics.areEqual(clazz, GroupChatInvalidServiceLogic.class) || Intrinsics.areEqual(clazz, GroupTaskCallUpServiceLogic.class) || Intrinsics.areEqual(clazz, GroupSetManagerServiceLogic.class) || Intrinsics.areEqual(clazz, CheckExchangeAnswerServiceLogic.class) || Intrinsics.areEqual(clazz, SharedAlbumServiceLogic.class) || Intrinsics.areEqual(clazz, GroupBotsChangeServiceLogic.class)) {
            return true;
        }
        return false;
    }
}
