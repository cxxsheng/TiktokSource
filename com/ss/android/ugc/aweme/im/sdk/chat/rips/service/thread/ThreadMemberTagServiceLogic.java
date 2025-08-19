package com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread;

import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberTagServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadMemberTagServiceLogic extends GroupMemberTagServiceLogic {
    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberTagServiceLogic
    public final String LJJ() {
        ThreadSessionInfo threadSessionInfo;
        String attachedConversationId;
        SessionInfo sessionInfo = this.c;
        if (!(sessionInfo instanceof ThreadSessionInfo) || (threadSessionInfo = (ThreadSessionInfo) sessionInfo) == null || (attachedConversationId = threadSessionInfo.getAttachedConversationId()) == null) {
            return "";
        }
        return attachedConversationId;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberTagServiceLogic
    public final void LJIL() {
        if (LJJIFFI()) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "fetchGroupMemberTagInfo interceptFetchGroupMemberTagInfo true", null);
        } else {
            if (LJIIZILJ() || LJIJI()) {
                return;
            }
            LJIJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadMemberTagServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
