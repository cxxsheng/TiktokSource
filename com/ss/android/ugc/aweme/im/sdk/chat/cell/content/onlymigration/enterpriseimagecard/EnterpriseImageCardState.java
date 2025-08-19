package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image.EnterpriseImageCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterpriseImageCardState extends EnterpriseMessageCardBaseState {
    public final EnterpriseImageCardContent content;
    public final Message msg;

    public final EnterpriseImageCardState copy(EnterpriseImageCardContent enterpriseImageCardContent, Message message) {
        return new EnterpriseImageCardState(enterpriseImageCardContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseImageCardState)) {
            return false;
        }
        EnterpriseImageCardState enterpriseImageCardState = (EnterpriseImageCardState) obj;
        return Intrinsics.areEqual(this.content, enterpriseImageCardState.content) && Intrinsics.areEqual(this.msg, enterpriseImageCardState.msg);
    }

    public int hashCode() {
        EnterpriseImageCardContent enterpriseImageCardContent = this.content;
        int iHashCode = (enterpriseImageCardContent == null ? 0 : enterpriseImageCardContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseImageCardState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public EnterpriseImageCardContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public Message getMsg() {
        return this.msg;
    }

    public EnterpriseImageCardState() {
        this(null, null);
    }

    public EnterpriseImageCardState(EnterpriseImageCardContent enterpriseImageCardContent, Message message) {
        super(enterpriseImageCardContent, message);
        this.content = enterpriseImageCardContent;
        this.msg = message;
    }
}
