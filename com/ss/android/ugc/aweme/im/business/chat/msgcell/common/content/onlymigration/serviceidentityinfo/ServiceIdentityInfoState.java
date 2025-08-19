package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ServiceIdentityInfoState extends C05I4 {
    public final OfficialIdentityInfoContent content;
    public final Message msg;

    public final OfficialIdentityInfoContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ServiceIdentityInfoState copy(OfficialIdentityInfoContent officialIdentityInfoContent, Message message) {
        return new ServiceIdentityInfoState(officialIdentityInfoContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceIdentityInfoState)) {
            return false;
        }
        ServiceIdentityInfoState serviceIdentityInfoState = (ServiceIdentityInfoState) obj;
        return Intrinsics.areEqual(this.content, serviceIdentityInfoState.content) && Intrinsics.areEqual(this.msg, serviceIdentityInfoState.msg);
    }

    public int hashCode() {
        OfficialIdentityInfoContent officialIdentityInfoContent = this.content;
        int iHashCode = (officialIdentityInfoContent == null ? 0 : officialIdentityInfoContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceIdentityInfoState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final OfficialIdentityInfoContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ServiceIdentityInfoState() {
        this(null, null);
    }

    public ServiceIdentityInfoState(OfficialIdentityInfoContent officialIdentityInfoContent, Message message) {
        this.content = officialIdentityInfoContent;
        this.msg = message;
    }
}
