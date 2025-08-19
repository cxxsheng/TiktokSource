package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecard;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterpriseCardState extends EnterpriseMessageCardBaseState {
    public final EnterpriseCustomizedCardContent content;
    public final Message msg;

    public final EnterpriseCardState copy(EnterpriseCustomizedCardContent enterpriseCustomizedCardContent, Message message) {
        return new EnterpriseCardState(enterpriseCustomizedCardContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseCardState)) {
            return false;
        }
        EnterpriseCardState enterpriseCardState = (EnterpriseCardState) obj;
        return Intrinsics.areEqual(this.content, enterpriseCardState.content) && Intrinsics.areEqual(this.msg, enterpriseCardState.msg);
    }

    public int hashCode() {
        EnterpriseCustomizedCardContent enterpriseCustomizedCardContent = this.content;
        int iHashCode = (enterpriseCustomizedCardContent == null ? 0 : enterpriseCustomizedCardContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseCardState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public EnterpriseCustomizedCardContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public Message getMsg() {
        return this.msg;
    }

    public EnterpriseCardState() {
        this(null, null);
    }

    public EnterpriseCardState(EnterpriseCustomizedCardContent enterpriseCustomizedCardContent, Message message) {
        super(enterpriseCustomizedCardContent, message);
        this.content = enterpriseCustomizedCardContent;
        this.msg = message;
    }
}
