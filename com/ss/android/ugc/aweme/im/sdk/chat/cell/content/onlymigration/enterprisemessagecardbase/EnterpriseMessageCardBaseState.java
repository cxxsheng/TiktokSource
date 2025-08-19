package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent;

/* loaded from: classes29.dex */
public class EnterpriseMessageCardBaseState extends C05I4 {
    public final EnterpriseIMBaseContent content;
    public final Message msg;

    public EnterpriseIMBaseContent getContent() {
        return this.content;
    }

    public Message getMsg() {
        return this.msg;
    }

    public EnterpriseMessageCardBaseState() {
        this(null, null);
    }

    public EnterpriseMessageCardBaseState(EnterpriseIMBaseContent enterpriseIMBaseContent, Message message) {
        this.content = enterpriseIMBaseContent;
        this.msg = message;
    }
}
