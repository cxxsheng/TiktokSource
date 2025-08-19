package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMergeCoverItem implements Serializable {

    @SerializedName("msgid")
    public long msgId;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("text")
    public String text;

    private Object[] getObjects() {
        return new Object[]{this.text, Long.valueOf(this.msgId), this.nickName};
    }

    public final ShareMergeCoverItem copy(String text, long j, String nickName) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        return new ShareMergeCoverItem(text, j, nickName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareMergeCoverItem) {
            return CheckNpe.checkEqual(((ShareMergeCoverItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareMergeCoverItem:%s,%s,%s", getObjects());
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getText() {
        return this.text;
    }

    public ShareMergeCoverItem() {
        this("", 0L, "");
    }

    public final void setMsgId(long j) {
        this.msgId = j;
    }

    public final void setNickName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public ShareMergeCoverItem(String text, long j, String nickName) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.text = text;
        this.msgId = j;
        this.nickName = nickName;
    }
}
