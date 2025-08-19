package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FeedLiveShareCommandStruct implements Serializable {

    @SerializedName("room_member_avatars")
    public List<? extends UrlModel> avatarList;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("blocked")
    public boolean isBlocked;

    @SerializedName("secret")
    public boolean isPrivate;

    @SerializedName("avatar")
    public UrlModel roomOwnerAvatar;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("total_user")
    public int totalUserCount;

    @SerializedName("user_id")
    public String userId;

    public final FeedLiveShareCommandStruct copy(String str, String str2, boolean z, int i, List<? extends UrlModel> list, UrlModel urlModel, boolean z2, int i2) {
        return new FeedLiveShareCommandStruct(str, str2, z, i, list, urlModel, z2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedLiveShareCommandStruct)) {
            return false;
        }
        FeedLiveShareCommandStruct feedLiveShareCommandStruct = (FeedLiveShareCommandStruct) obj;
        return Intrinsics.areEqual(this.userId, feedLiveShareCommandStruct.userId) && Intrinsics.areEqual(this.secUid, feedLiveShareCommandStruct.secUid) && this.isPrivate == feedLiveShareCommandStruct.isPrivate && this.followStatus == feedLiveShareCommandStruct.followStatus && Intrinsics.areEqual(this.avatarList, feedLiveShareCommandStruct.avatarList) && Intrinsics.areEqual(this.roomOwnerAvatar, feedLiveShareCommandStruct.roomOwnerAvatar) && this.isBlocked == feedLiveShareCommandStruct.isBlocked && this.totalUserCount == feedLiveShareCommandStruct.totalUserCount;
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secUid;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isPrivate ? 1231 : 1237)) * 31) + this.followStatus) * 31;
        List<? extends UrlModel> list = this.avatarList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        UrlModel urlModel = this.roomOwnerAvatar;
        return ((((iHashCode3 + (urlModel != null ? urlModel.hashCode() : 0)) * 31) + (this.isBlocked ? 1231 : 1237)) * 31) + this.totalUserCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedLiveShareCommandStruct(userId=");
        sb.append(this.userId);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", isPrivate=");
        sb.append(this.isPrivate);
        sb.append(", followStatus=");
        sb.append(this.followStatus);
        sb.append(", avatarList=");
        sb.append(this.avatarList);
        sb.append(", roomOwnerAvatar=");
        sb.append(this.roomOwnerAvatar);
        sb.append(", isBlocked=");
        sb.append(this.isBlocked);
        sb.append(", totalUserCount=");
        sb.append(this.totalUserCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<UrlModel> getAvatarList() {
        return this.avatarList;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final UrlModel getRoomOwnerAvatar() {
        return this.roomOwnerAvatar;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final int getTotalUserCount() {
        return this.totalUserCount;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final boolean isBlocked() {
        return this.isBlocked;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public FeedLiveShareCommandStruct() {
        this(null, null, false, 0, null, null, false, 0);
    }

    public final void setAvatarList(List<? extends UrlModel> list) {
        this.avatarList = list;
    }

    public final void setBlocked(boolean z) {
        this.isBlocked = z;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setPrivate(boolean z) {
        this.isPrivate = z;
    }

    public final void setRoomOwnerAvatar(UrlModel urlModel) {
        this.roomOwnerAvatar = urlModel;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setTotalUserCount(int i) {
        this.totalUserCount = i;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public FeedLiveShareCommandStruct(String str, String str2, boolean z, int i, List<? extends UrlModel> list, UrlModel urlModel, boolean z2, int i2) {
        this.userId = str;
        this.secUid = str2;
        this.isPrivate = z;
        this.followStatus = i;
        this.avatarList = list;
        this.roomOwnerAvatar = urlModel;
        this.isBlocked = z2;
        this.totalUserCount = i2;
    }
}
