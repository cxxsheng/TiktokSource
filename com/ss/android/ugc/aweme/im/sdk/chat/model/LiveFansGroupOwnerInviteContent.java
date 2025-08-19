package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LiveFansGroupOwnerInviteContent extends BaseContent {
    public final String conversationId;

    public final String getConversationId() {
        return this.conversationId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        this.msgHint = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143c8);
    }

    public final void setMsgHint(String str) {
        if (str == null) {
            str = "";
        }
        this.msgHint = str;
    }

    public LiveFansGroupOwnerInviteContent(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.conversationId = conversationId;
    }
}
