package com.bytedance.android.xrsdk.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrEmojiContent {

    @SerializedName("display_name")
    public final String displayName;

    @SerializedName("emoji")
    public final Object emoji;

    @SerializedName("image_id")
    public final Long imageId;

    public final XrEmojiContent copy(Long l, String str, Object obj) {
        return new XrEmojiContent(l, str, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrEmojiContent)) {
            return false;
        }
        XrEmojiContent xrEmojiContent = (XrEmojiContent) obj;
        return Intrinsics.areEqual(this.imageId, xrEmojiContent.imageId) && Intrinsics.areEqual(this.displayName, xrEmojiContent.displayName) && Intrinsics.areEqual(this.emoji, xrEmojiContent.emoji);
    }

    public int hashCode() {
        Long l = this.imageId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.displayName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.emoji;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrEmojiContent(imageId=");
        sb.append(this.imageId);
        sb.append(", displayName=");
        sb.append(this.displayName);
        sb.append(", emoji=");
        sb.append(this.emoji);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Object getEmoji() {
        return this.emoji;
    }

    public final Long getImageId() {
        return this.imageId;
    }

    public XrEmojiContent() {
        this(-1L, "", null);
    }

    public XrEmojiContent(Long l, String str, Object obj) {
        this.imageId = l;
        this.displayName = str;
        this.emoji = obj;
    }
}
