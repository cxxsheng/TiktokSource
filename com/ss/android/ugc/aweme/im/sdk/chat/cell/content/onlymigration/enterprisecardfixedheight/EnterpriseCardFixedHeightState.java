package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecardfixedheight;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardWithFixedHeightContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterpriseCardFixedHeightState extends EnterpriseMessageCardBaseState {
    public final EnterpriseCustomizedCardWithFixedHeightContent content;
    public final Message msg;

    public final EnterpriseCardFixedHeightState copy(EnterpriseCustomizedCardWithFixedHeightContent enterpriseCustomizedCardWithFixedHeightContent, Message message) {
        return new EnterpriseCardFixedHeightState(enterpriseCustomizedCardWithFixedHeightContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseCardFixedHeightState)) {
            return false;
        }
        EnterpriseCardFixedHeightState enterpriseCardFixedHeightState = (EnterpriseCardFixedHeightState) obj;
        return Intrinsics.areEqual(this.content, enterpriseCardFixedHeightState.content) && Intrinsics.areEqual(this.msg, enterpriseCardFixedHeightState.msg);
    }

    public int hashCode() {
        EnterpriseCustomizedCardWithFixedHeightContent enterpriseCustomizedCardWithFixedHeightContent = this.content;
        int iHashCode = (enterpriseCustomizedCardWithFixedHeightContent == null ? 0 : enterpriseCustomizedCardWithFixedHeightContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseCardFixedHeightState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public EnterpriseCustomizedCardWithFixedHeightContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public Message getMsg() {
        return this.msg;
    }

    public EnterpriseCardFixedHeightState() {
        this(null, null);
    }

    public EnterpriseCardFixedHeightState(EnterpriseCustomizedCardWithFixedHeightContent enterpriseCustomizedCardWithFixedHeightContent, Message message) {
        super(enterpriseCustomizedCardWithFixedHeightContent, message);
        this.content = enterpriseCustomizedCardWithFixedHeightContent;
        this.msg = message;
    }
}
