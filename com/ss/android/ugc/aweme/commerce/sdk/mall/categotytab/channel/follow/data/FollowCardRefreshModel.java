package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FollowCardRefreshModel {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("feed_type")
    public Integer feedType;

    @SerializedName("room_id")
    public String roomId;

    public final FollowCardRefreshModel copy(Integer num, String str, String str2) {
        return new FollowCardRefreshModel(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowCardRefreshModel)) {
            return false;
        }
        FollowCardRefreshModel followCardRefreshModel = (FollowCardRefreshModel) obj;
        return Intrinsics.areEqual(this.feedType, followCardRefreshModel.feedType) && Intrinsics.areEqual(this.roomId, followCardRefreshModel.roomId) && Intrinsics.areEqual(this.authorId, followCardRefreshModel.authorId);
    }

    public int hashCode() {
        Integer num = this.feedType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.roomId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.authorId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowCardRefreshModel(feedType=");
        sb.append(this.feedType);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", authorId=");
        sb.append(this.authorId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final Integer getFeedType() {
        return this.feedType;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public FollowCardRefreshModel() {
        this(null, null, null);
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setFeedType(Integer num) {
        this.feedType = num;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public FollowCardRefreshModel(Integer num, String str, String str2) {
        this.feedType = num;
        this.roomId = str;
        this.authorId = str2;
    }
}
