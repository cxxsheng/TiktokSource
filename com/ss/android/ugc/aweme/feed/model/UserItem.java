package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.social.relation.Story24BlurStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UserItem {

    @SerializedName("aweme")
    public final Aweme aweme;

    @SerializedName("story24_blur_cover")
    public final Story24BlurStruct story24BlurCover;

    @SerializedName("story24_cover")
    public final Story24BlurStruct story24Cover;

    @SerializedName("type")
    public final int type;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserItem)) {
            return false;
        }
        UserItem userItem = (UserItem) obj;
        return this.type == userItem.type && Intrinsics.areEqual(this.aweme, userItem.aweme) && Intrinsics.areEqual(this.story24BlurCover, userItem.story24BlurCover) && Intrinsics.areEqual(this.story24Cover, userItem.story24Cover);
    }

    public final int hashCode() {
        int i = this.type * 31;
        Aweme aweme = this.aweme;
        int iHashCode = (i + (aweme == null ? 0 : aweme.hashCode())) * 31;
        Story24BlurStruct story24BlurStruct = this.story24BlurCover;
        int iHashCode2 = (iHashCode + (story24BlurStruct == null ? 0 : story24BlurStruct.hashCode())) * 31;
        Story24BlurStruct story24BlurStruct2 = this.story24Cover;
        return iHashCode2 + (story24BlurStruct2 != null ? story24BlurStruct2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserItem(type=");
        sb.append(this.type);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(", story24BlurCover=");
        sb.append(this.story24BlurCover);
        sb.append(", story24Cover=");
        sb.append(this.story24Cover);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final Story24BlurStruct LIZIZ() {
        return this.story24Cover;
    }

    public UserItem() {
        this(0, null, null, null);
    }

    public UserItem(int i, Aweme aweme, Story24BlurStruct story24BlurStruct, Story24BlurStruct story24BlurStruct2) {
        this.type = i;
        this.aweme = aweme;
        this.story24BlurCover = story24BlurStruct;
        this.story24Cover = story24BlurStruct2;
    }
}
