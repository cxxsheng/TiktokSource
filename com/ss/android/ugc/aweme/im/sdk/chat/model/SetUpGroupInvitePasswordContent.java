package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SetUpGroupInvitePasswordContent extends BaseContent {
    public final String conversationId;
    public final int shareType;

    public final String getConversationId() {
        return this.conversationId;
    }

    public final int getShareType() {
        return this.shareType;
    }

    public final void setMsgHint(String str) {
        this.msgHint = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        if (message != null) {
            if (message.getMsgType() == 9995) {
                this.msgHint = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114bda);
            } else if (message.getMsgType() == 1008) {
                this.msgHint = C1740710vI2.LIZJ().getString(R.string.__res_0x7f117b0e);
                return this;
            }
        }
        return this;
    }

    public SetUpGroupInvitePasswordContent(String conversationId, int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.conversationId = conversationId;
        this.shareType = i;
    }
}
