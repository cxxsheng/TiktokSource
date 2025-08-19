package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;

/* loaded from: classes29.dex */
public class BaseIncentiveInviteState extends C05I4 {
    public final IncentiveContent content;
    public final Message msg;

    public IncentiveContent getContent() {
        return this.content;
    }

    public Message getMsg() {
        return this.msg;
    }

    public BaseIncentiveInviteState() {
        this(null, null);
    }

    public BaseIncentiveInviteState(IncentiveContent incentiveContent, Message message) {
        this.content = incentiveContent;
        this.msg = message;
    }
}
