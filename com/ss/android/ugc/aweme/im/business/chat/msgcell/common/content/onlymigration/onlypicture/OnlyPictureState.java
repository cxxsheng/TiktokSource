package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onlypicture;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OnlyPictureState extends C05I4 {
    public final OnlyPictureContent content;
    public final Message msg;

    public final OnlyPictureContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final OnlyPictureState copy(OnlyPictureContent onlyPictureContent, Message message) {
        return new OnlyPictureState(onlyPictureContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlyPictureState)) {
            return false;
        }
        OnlyPictureState onlyPictureState = (OnlyPictureState) obj;
        return Intrinsics.areEqual(this.content, onlyPictureState.content) && Intrinsics.areEqual(this.msg, onlyPictureState.msg);
    }

    public int hashCode() {
        OnlyPictureContent onlyPictureContent = this.content;
        int iHashCode = (onlyPictureContent == null ? 0 : onlyPictureContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnlyPictureState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final OnlyPictureContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public OnlyPictureState() {
        this(null, null);
    }

    public OnlyPictureState(OnlyPictureContent onlyPictureContent, Message message) {
        this.content = onlyPictureContent;
        this.msg = message;
    }
}
