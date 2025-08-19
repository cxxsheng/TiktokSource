package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;

/* loaded from: classes6.dex */
public class SimplifyOnceViewState extends C05I4 {
    public final BaseContent content;
    public final Message msg;
    public final Boolean showMsgBubble;

    public BaseContent getContent() {
        return this.content;
    }

    public Message getMsg() {
        return this.msg;
    }

    public Boolean getShowMsgBubble() {
        return this.showMsgBubble;
    }

    public SimplifyOnceViewState() {
        this(null, null, Boolean.FALSE);
    }

    public SimplifyOnceViewState(BaseContent baseContent, Message message, Boolean bool) {
        this.content = baseContent;
        this.msg = message;
        this.showMsgBubble = bool;
    }
}
