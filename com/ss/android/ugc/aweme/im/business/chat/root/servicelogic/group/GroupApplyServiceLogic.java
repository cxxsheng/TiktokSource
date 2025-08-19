package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1723450uqC;
import X.InterfaceC1728110uxi;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupApplyServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII != null) {
            long jLJLILLLLZI = ConversationExtKt.LJLILLLLZI(conversationLJII);
            if (jLJLILLLLZI > 0) {
                ConversationExtKt.LLLII(conversationLJII, "a:new_enter_group_read", String.valueOf(jLJLILLLLZI), true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupApplyServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
