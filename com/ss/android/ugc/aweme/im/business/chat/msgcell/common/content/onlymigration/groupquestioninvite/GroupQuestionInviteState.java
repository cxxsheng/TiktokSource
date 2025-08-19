package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupquestioninvite;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupQuestionInviteState extends C05I4 {
    public final Message message;

    public final GroupQuestionInviteState copy(Message message) {
        return new GroupQuestionInviteState(message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GroupQuestionInviteState) && Intrinsics.areEqual(this.message, ((GroupQuestionInviteState) obj).message);
    }

    public int hashCode() {
        Message message = this.message;
        if (message == null) {
            return 0;
        }
        return message.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupQuestionInviteState(message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMessage() {
        return this.message;
    }

    public GroupQuestionInviteState() {
        this(null);
    }

    public GroupQuestionInviteState(Message message) {
        this.message = message;
    }
}
