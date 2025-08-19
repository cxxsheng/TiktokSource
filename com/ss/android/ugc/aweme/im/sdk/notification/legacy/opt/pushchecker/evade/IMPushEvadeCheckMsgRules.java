package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.evade;

import X.AbstractC20455214uB;
import X.C2246801Cq3;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;

/* loaded from: classes44.dex */
public final class IMPushEvadeCheckMsgRules extends AbstractC20455214uB {
    public Message LJFF;

    @CheckStage
    public final CheckResult checkCallMsg() {
        String conversationId;
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        Message message = this.LJFF;
        if (message == null || (conversationId = message.getConversationId()) == null) {
            conversationId = "";
        }
        if (C2246801Cq3.LJIIIZ(conversationId, true)) {
            return new CheckResult(false, "chat_call");
        }
        return null;
    }
}
