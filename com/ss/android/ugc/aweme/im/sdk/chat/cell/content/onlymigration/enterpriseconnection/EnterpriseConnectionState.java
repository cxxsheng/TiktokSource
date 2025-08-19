package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseconnection;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.customerservice.EnterpriseIMConnectionContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterpriseConnectionState extends EnterpriseMessageCardBaseState {
    public final EnterpriseIMConnectionContent content;
    public final Message msg;

    public final EnterpriseConnectionState copy(EnterpriseIMConnectionContent enterpriseIMConnectionContent, Message message) {
        return new EnterpriseConnectionState(enterpriseIMConnectionContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseConnectionState)) {
            return false;
        }
        EnterpriseConnectionState enterpriseConnectionState = (EnterpriseConnectionState) obj;
        return Intrinsics.areEqual(this.content, enterpriseConnectionState.content) && Intrinsics.areEqual(this.msg, enterpriseConnectionState.msg);
    }

    public int hashCode() {
        EnterpriseIMConnectionContent enterpriseIMConnectionContent = this.content;
        int iHashCode = (enterpriseIMConnectionContent == null ? 0 : enterpriseIMConnectionContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseConnectionState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public EnterpriseIMConnectionContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public Message getMsg() {
        return this.msg;
    }

    public EnterpriseConnectionState() {
        this(null, null);
    }

    public EnterpriseConnectionState(EnterpriseIMConnectionContent enterpriseIMConnectionContent, Message message) {
        super(enterpriseIMConnectionContent, message);
        this.content = enterpriseIMConnectionContent;
        this.msg = message;
    }
}
