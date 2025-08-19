package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupChainsTextState extends C05I4 {
    public final GroupChainsContent content;
    public final boolean isJoinShow;
    public final boolean isSelfMessage;
    public final Message msg;
    public final CharSequence text;
    public final int textColor;

    public final GroupChainsTextState copy(Message message, GroupChainsContent groupChainsContent, CharSequence charSequence, int i, boolean z, boolean z2) {
        return new GroupChainsTextState(message, groupChainsContent, charSequence, i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupChainsTextState)) {
            return false;
        }
        GroupChainsTextState groupChainsTextState = (GroupChainsTextState) obj;
        return Intrinsics.areEqual(this.msg, groupChainsTextState.msg) && Intrinsics.areEqual(this.content, groupChainsTextState.content) && Intrinsics.areEqual(this.text, groupChainsTextState.text) && this.textColor == groupChainsTextState.textColor && this.isSelfMessage == groupChainsTextState.isSelfMessage && this.isJoinShow == groupChainsTextState.isJoinShow;
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        GroupChainsContent groupChainsContent = this.content;
        int iHashCode2 = (iHashCode + (groupChainsContent == null ? 0 : groupChainsContent.hashCode())) * 31;
        CharSequence charSequence = this.text;
        return ((((((iHashCode2 + (charSequence != null ? charSequence.hashCode() : 0)) * 31) + this.textColor) * 31) + (this.isSelfMessage ? 1231 : 1237)) * 31) + (this.isJoinShow ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupChainsTextState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", text=");
        sb.append((Object) this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", isSelfMessage=");
        sb.append(this.isSelfMessage);
        sb.append(", isJoinShow=");
        sb.append(this.isJoinShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GroupChainsContent getContent() {
        return this.content;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final boolean isJoinShow() {
        return this.isJoinShow;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    public GroupChainsTextState() {
        this(null, null, null, -1, false, false);
    }

    public GroupChainsTextState(Message message, GroupChainsContent groupChainsContent, CharSequence charSequence, int i, boolean z, boolean z2) {
        this.msg = message;
        this.content = groupChainsContent;
        this.text = charSequence;
        this.textColor = i;
        this.isSelfMessage = z;
        this.isJoinShow = z2;
    }
}
