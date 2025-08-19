package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecustominformationinput;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterpriseCustomInformationInputState extends EnterpriseCustomerServiceBaseState {
    public final EnterpriseIMCustomerServiceContent content;
    public final Message msg;

    public final EnterpriseCustomInformationInputState copy(EnterpriseIMCustomerServiceContent enterpriseIMCustomerServiceContent, Message message) {
        return new EnterpriseCustomInformationInputState(enterpriseIMCustomerServiceContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseCustomInformationInputState)) {
            return false;
        }
        EnterpriseCustomInformationInputState enterpriseCustomInformationInputState = (EnterpriseCustomInformationInputState) obj;
        return Intrinsics.areEqual(this.content, enterpriseCustomInformationInputState.content) && Intrinsics.areEqual(this.msg, enterpriseCustomInformationInputState.msg);
    }

    public int hashCode() {
        EnterpriseIMCustomerServiceContent enterpriseIMCustomerServiceContent = this.content;
        int iHashCode = (enterpriseIMCustomerServiceContent == null ? 0 : enterpriseIMCustomerServiceContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseCustomInformationInputState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseState, com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public EnterpriseIMCustomerServiceContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseState, com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public Message getMsg() {
        return this.msg;
    }

    public EnterpriseCustomInformationInputState() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseState, com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public /* bridge */ /* synthetic */ EnterpriseIMBaseContent getContent() {
        return getContent();
    }

    public EnterpriseCustomInformationInputState(EnterpriseIMCustomerServiceContent enterpriseIMCustomerServiceContent, Message message) {
        super(enterpriseIMCustomerServiceContent, message);
        this.content = enterpriseIMCustomerServiceContent;
        this.msg = message;
    }
}
