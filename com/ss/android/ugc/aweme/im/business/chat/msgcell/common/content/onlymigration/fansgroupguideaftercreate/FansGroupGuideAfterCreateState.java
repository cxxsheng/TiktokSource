package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SetUpGroupInvitePasswordContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FansGroupGuideAfterCreateState extends C05I4 {
    public final SetUpGroupInvitePasswordContent content;
    public final Message msg;

    public final SetUpGroupInvitePasswordContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final FansGroupGuideAfterCreateState copy(SetUpGroupInvitePasswordContent setUpGroupInvitePasswordContent, Message message) {
        return new FansGroupGuideAfterCreateState(setUpGroupInvitePasswordContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FansGroupGuideAfterCreateState)) {
            return false;
        }
        FansGroupGuideAfterCreateState fansGroupGuideAfterCreateState = (FansGroupGuideAfterCreateState) obj;
        return Intrinsics.areEqual(this.content, fansGroupGuideAfterCreateState.content) && Intrinsics.areEqual(this.msg, fansGroupGuideAfterCreateState.msg);
    }

    public int hashCode() {
        SetUpGroupInvitePasswordContent setUpGroupInvitePasswordContent = this.content;
        int iHashCode = (setUpGroupInvitePasswordContent == null ? 0 : setUpGroupInvitePasswordContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansGroupGuideAfterCreateState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SetUpGroupInvitePasswordContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public FansGroupGuideAfterCreateState() {
        this(null, null);
    }

    public FansGroupGuideAfterCreateState(SetUpGroupInvitePasswordContent setUpGroupInvitePasswordContent, Message message) {
        this.content = setUpGroupInvitePasswordContent;
        this.msg = message;
    }
}
