package com.ss.android.ugc.aweme.emoji.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class XEmojiRawData implements Serializable {

    @SerializedName("user_xmojis")
    public final List<XEmoji> allXEmojis;

    @SerializedName("default_xmojis")
    public final List<XEmoji> defaultXEmojis;

    @SerializedName("icon")
    public final UserXEmojiIcon tabIcon;

    @SerializedName("total_count")
    public final long totalCount;

    public final XEmojiRawData copy(List<XEmoji> list, UserXEmojiIcon userXEmojiIcon, long j, List<XEmoji> list2) {
        return new XEmojiRawData(list, userXEmojiIcon, j, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XEmojiRawData)) {
            return false;
        }
        XEmojiRawData xEmojiRawData = (XEmojiRawData) obj;
        return Intrinsics.areEqual(this.allXEmojis, xEmojiRawData.allXEmojis) && Intrinsics.areEqual(this.tabIcon, xEmojiRawData.tabIcon) && this.totalCount == xEmojiRawData.totalCount && Intrinsics.areEqual(this.defaultXEmojis, xEmojiRawData.defaultXEmojis);
    }

    public int hashCode() {
        List<XEmoji> list = this.allXEmojis;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        UserXEmojiIcon userXEmojiIcon = this.tabIcon;
        int iHashCode2 = userXEmojiIcon == null ? 0 : userXEmojiIcon.hashCode();
        long j = this.totalCount;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<XEmoji> list2 = this.defaultXEmojis;
        return i + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XEmojiRawData(allXEmojis=");
        sb.append(this.allXEmojis);
        sb.append(", tabIcon=");
        sb.append(this.tabIcon);
        sb.append(", totalCount=");
        sb.append(this.totalCount);
        sb.append(", defaultXEmojis=");
        sb.append(this.defaultXEmojis);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<XEmoji> getAllXEmojis() {
        return this.allXEmojis;
    }

    public final List<XEmoji> getDefaultXEmojis() {
        return this.defaultXEmojis;
    }

    public final UserXEmojiIcon getTabIcon() {
        return this.tabIcon;
    }

    public final long getTotalCount() {
        return this.totalCount;
    }

    public XEmojiRawData(List<XEmoji> list, UserXEmojiIcon userXEmojiIcon, long j, List<XEmoji> list2) {
        this.allXEmojis = list;
        this.tabIcon = userXEmojiIcon;
        this.totalCount = j;
        this.defaultXEmojis = list2;
    }
}
