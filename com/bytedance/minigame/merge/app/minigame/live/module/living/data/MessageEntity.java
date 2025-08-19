package com.bytedance.minigame.merge.app.minigame.live.module.living.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MessageEntity {

    @SerializedName("button")
    public final String button;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("subtype")
    public final int subType;

    @SerializedName("type")
    public final int type;

    public final MessageEntity copy(String content, int i, int i2, String button) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(button, "button");
        return new MessageEntity(content, i, i2, button);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageEntity(content=");
        sb.append(this.content);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", subType=");
        sb.append(this.subType);
        sb.append(", button=");
        sb.append(this.button);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getButton() {
        return this.button;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getSubType() {
        return this.subType;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageEntity)) {
            return false;
        }
        return Intrinsics.areEqual(this.content, ((MessageEntity) obj).content);
    }

    public MessageEntity(String content, int i, int i2, String button) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(button, "button");
        this.content = content;
        this.type = i;
        this.subType = i2;
        this.button = button;
    }
}
