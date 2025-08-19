package com.ss.android.ugc.aweme.emoji.xemoji.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.model.UserXEmojiIcon;
import com.ss.android.ugc.aweme.emoji.model.XEmoji;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class XEmojiResponse extends BaseResponse {

    @SerializedName("user_xmojis")
    public final List<XEmoji> a;

    @SerializedName("icon")
    public final UserXEmojiIcon b;

    @SerializedName("total_count")
    public final long c;

    @SerializedName("version")
    public final long d;

    @SerializedName("next_cursor")
    public final long e;

    @SerializedName("has_more")
    public final boolean f;

    @SerializedName("default_xmojis")
    public final List<XEmoji> g;

    @SerializedName("render_status")
    public final Integer h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XEmojiResponse)) {
            return false;
        }
        XEmojiResponse xEmojiResponse = (XEmojiResponse) obj;
        return Intrinsics.areEqual(this.a, xEmojiResponse.a) && Intrinsics.areEqual(this.b, xEmojiResponse.b) && this.c == xEmojiResponse.c && this.d == xEmojiResponse.d && this.e == xEmojiResponse.e && this.f == xEmojiResponse.f && Intrinsics.areEqual(this.g, xEmojiResponse.g) && Intrinsics.areEqual(this.h, xEmojiResponse.h);
    }

    public final int hashCode() {
        List<XEmoji> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        UserXEmojiIcon userXEmojiIcon = this.b;
        int iHashCode2 = userXEmojiIcon == null ? 0 : userXEmojiIcon.hashCode();
        long j = this.c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        int i3 = (((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1231 : 1237)) * 31;
        List<XEmoji> list2 = this.g;
        int iHashCode3 = (i3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.h;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XEmojiResponse(allXEmojis=");
        sb.append(this.a);
        sb.append(", tabIcon=");
        sb.append(this.b);
        sb.append(", totalCount=");
        sb.append(this.c);
        sb.append(", version=");
        sb.append(this.d);
        sb.append(", nextCursor=");
        sb.append(this.e);
        sb.append(", hasMore=");
        sb.append(this.f);
        sb.append(", defaultXmojis=");
        sb.append(this.g);
        sb.append(", renderStatus=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<XEmoji> LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<XEmoji> LJJLIIIJLLLLLLLZ() {
        return this.g;
    }

    public final Integer LJJLIIJ() {
        return this.h;
    }

    public final UserXEmojiIcon LJJLJ() {
        return this.b;
    }

    public final long LJJLJLI() {
        return this.c;
    }

    public XEmojiResponse(List<XEmoji> list, UserXEmojiIcon userXEmojiIcon, long j, long j2, long j3, boolean z, List<XEmoji> list2, Integer num) {
        this.a = list;
        this.b = userXEmojiIcon;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = z;
        this.g = list2;
        this.h = num;
    }
}
