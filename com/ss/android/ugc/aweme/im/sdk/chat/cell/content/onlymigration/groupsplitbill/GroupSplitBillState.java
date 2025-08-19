package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.groupsplitbill;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupSplitBillState extends C05I4 {
    public final GroupSplitBillContent content;
    public final Message msg;

    public final GroupSplitBillContent component1$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message component2$aweme_fund_impl_release() {
        return this.msg;
    }

    public final GroupSplitBillState copy(GroupSplitBillContent groupSplitBillContent, Message message) {
        return new GroupSplitBillState(groupSplitBillContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupSplitBillState)) {
            return false;
        }
        GroupSplitBillState groupSplitBillState = (GroupSplitBillState) obj;
        return Intrinsics.areEqual(this.content, groupSplitBillState.content) && Intrinsics.areEqual(this.msg, groupSplitBillState.msg);
    }

    public int hashCode() {
        GroupSplitBillContent groupSplitBillContent = this.content;
        int iHashCode = (groupSplitBillContent == null ? 0 : groupSplitBillContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupSplitBillState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GroupSplitBillContent getContent$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message getMsg$aweme_fund_impl_release() {
        return this.msg;
    }

    public GroupSplitBillState() {
        this(null, null);
    }

    public GroupSplitBillState(GroupSplitBillContent groupSplitBillContent, Message message) {
        this.content = groupSplitBillContent;
        this.msg = message;
    }
}
