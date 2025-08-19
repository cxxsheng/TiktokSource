package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PkState extends C05I4 {
    public final String chatType;
    public final EmojiContent emojiContent;
    public final String groupType;
    public final Boolean isSender;
    public final Message message;
    public final Boolean supportRandomEmojiPK;

    public final PkState copy(EmojiContent emojiContent, Message message, Boolean bool, Boolean bool2, String str, String str2) {
        return new PkState(emojiContent, message, bool, bool2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PkState)) {
            return false;
        }
        PkState pkState = (PkState) obj;
        return Intrinsics.areEqual(this.emojiContent, pkState.emojiContent) && Intrinsics.areEqual(this.message, pkState.message) && Intrinsics.areEqual(this.isSender, pkState.isSender) && Intrinsics.areEqual(this.supportRandomEmojiPK, pkState.supportRandomEmojiPK) && Intrinsics.areEqual(this.groupType, pkState.groupType) && Intrinsics.areEqual(this.chatType, pkState.chatType);
    }

    public int hashCode() {
        EmojiContent emojiContent = this.emojiContent;
        int iHashCode = (emojiContent == null ? 0 : emojiContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        Boolean bool = this.isSender;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.supportRandomEmojiPK;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.groupType;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.chatType;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkState(emojiContent=");
        sb.append(this.emojiContent);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", supportRandomEmojiPK=");
        sb.append(this.supportRandomEmojiPK);
        sb.append(", groupType=");
        sb.append(this.groupType);
        sb.append(", chatType=");
        sb.append(this.chatType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getChatType() {
        return this.chatType;
    }

    public final EmojiContent getEmojiContent() {
        return this.emojiContent;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final Boolean getSupportRandomEmojiPK() {
        return this.supportRandomEmojiPK;
    }

    public final Boolean isSender() {
        return this.isSender;
    }

    public PkState() {
        this(null, null, null, null, null, null);
    }

    public PkState(EmojiContent emojiContent, Message message, Boolean bool, Boolean bool2, String str, String str2) {
        this.emojiContent = emojiContent;
        this.message = message;
        this.isSender = bool;
        this.supportRandomEmojiPK = bool2;
        this.groupType = str;
        this.chatType = str2;
    }
}
