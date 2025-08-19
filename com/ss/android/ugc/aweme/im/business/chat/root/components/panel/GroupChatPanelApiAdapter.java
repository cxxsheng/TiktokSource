package com.ss.android.ugc.aweme.im.business.chat.root.components.panel;

import X.C1711230uWU;
import X.C1723450uqC;
import X.C514850K0y;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAVCallServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChatPanelApiAdapter {
    public Context LIZ = null;
    public GroupChatBusinessServiceLogic LIZIZ = null;
    public ConversationInfoServiceLogic LIZJ = null;
    public GroupAVCallServiceLogic LIZLLL = null;
    public Function0<GroupAVCallServiceLogic> LJ = null;

    public final boolean LIZIZ() {
        GroupSilentServiceLogic groupSilentServiceLogic;
        Member member;
        Context context = this.LIZ;
        if (context != null && (groupSilentServiceLogic = (GroupSilentServiceLogic) RipsDslKt.getRipsService(context, GroupSilentServiceLogic.class, RipsScene.ChatRoom)) != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupSilentServiceLogic.LJIIZILJ());
            if (conversationLJII != null) {
                member = conversationLJII.getMember();
            } else {
                member = null;
            }
            return C1711230uWU.LIZLLL(member);
        }
        return false;
    }

    public GroupChatPanelApiAdapter(Object obj) {
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, Observer<InfoOtherResponse> observer) {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        GroupChatBusinessServiceLogic groupChatBusinessServiceLogic = this.LIZIZ;
        if (groupChatBusinessServiceLogic != null && (mutableLiveData = groupChatBusinessServiceLogic.c) != null) {
            mutableLiveData.observe(lifecycleOwner, new C514850K0y(new ALambdaS918S0100000_34(observer, (Observer<InfoOtherResponse>) 662)));
        }
    }
}
