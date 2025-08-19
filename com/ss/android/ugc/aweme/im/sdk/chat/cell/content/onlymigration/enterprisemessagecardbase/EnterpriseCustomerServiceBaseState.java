package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent;

/* loaded from: classes29.dex */
public class EnterpriseCustomerServiceBaseState extends EnterpriseMessageCardBaseState {
    public final EnterpriseIMCustomerServiceContent content;
    public final Message msg;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public EnterpriseIMCustomerServiceContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public Message getMsg() {
        return this.msg;
    }

    public EnterpriseCustomerServiceBaseState() {
        this(null, null);
    }

    public EnterpriseCustomerServiceBaseState(EnterpriseIMCustomerServiceContent enterpriseIMCustomerServiceContent, Message message) {
        super(enterpriseIMCustomerServiceContent, message);
        this.content = enterpriseIMCustomerServiceContent;
        this.msg = message;
    }
}
