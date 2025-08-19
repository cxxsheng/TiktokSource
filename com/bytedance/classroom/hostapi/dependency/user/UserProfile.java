package com.bytedance.classroom.hostapi.dependency.user;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UserProfile {
    public final String bindPhone;
    public final AvatarModel largeAvatar;
    public final String name;
    public final String nickName;
    public final String secUserId;
    public final AvatarModel thumbAvatar;
    public final String userId;

    public final UserProfile copy(String str, String str2, String str3, String str4, String str5, AvatarModel avatarModel, AvatarModel avatarModel2) {
        return new UserProfile(str, str2, str3, str4, str5, avatarModel, avatarModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserProfile)) {
            return false;
        }
        UserProfile userProfile = (UserProfile) obj;
        return Intrinsics.areEqual(this.userId, userProfile.userId) && Intrinsics.areEqual(this.secUserId, userProfile.secUserId) && Intrinsics.areEqual(this.name, userProfile.name) && Intrinsics.areEqual(this.nickName, userProfile.nickName) && Intrinsics.areEqual(this.bindPhone, userProfile.bindPhone) && Intrinsics.areEqual(this.largeAvatar, userProfile.largeAvatar) && Intrinsics.areEqual(this.thumbAvatar, userProfile.thumbAvatar);
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secUserId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nickName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bindPhone;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        AvatarModel avatarModel = this.largeAvatar;
        int iHashCode6 = (iHashCode5 + (avatarModel == null ? 0 : avatarModel.hashCode())) * 31;
        AvatarModel avatarModel2 = this.thumbAvatar;
        return iHashCode6 + (avatarModel2 != null ? avatarModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserProfile(userId=");
        sb.append(this.userId);
        sb.append(", secUserId=");
        sb.append(this.secUserId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", bindPhone=");
        sb.append(this.bindPhone);
        sb.append(", largeAvatar=");
        sb.append(this.largeAvatar);
        sb.append(", thumbAvatar=");
        sb.append(this.thumbAvatar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBindPhone() {
        return this.bindPhone;
    }

    public final AvatarModel getLargeAvatar() {
        return this.largeAvatar;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final AvatarModel getThumbAvatar() {
        return this.thumbAvatar;
    }

    public final String getUserId() {
        return this.userId;
    }

    public UserProfile(String str, String str2, String str3, String str4, String str5, AvatarModel avatarModel, AvatarModel avatarModel2) {
        this.userId = str;
        this.secUserId = str2;
        this.name = str3;
        this.nickName = str4;
        this.bindPhone = str5;
        this.largeAvatar = avatarModel;
        this.thumbAvatar = avatarModel2;
    }
}
