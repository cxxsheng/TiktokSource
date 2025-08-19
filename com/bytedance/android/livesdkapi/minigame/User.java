package com.bytedance.android.livesdkapi.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class User implements Serializable {

    @SerializedName("avatar_thumb")
    public ImageModel avatarThumb;

    @SerializedName("fansclub")
    public Fansclub fansclub;

    @SerializedName("follow_status")
    public long followStatus;

    @SerializedName("id")
    public String id;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("user_honor")
    public UserHonor userHonor;

    public final User copy(String str, ImageModel imageModel, String id, UserHonor userHonor, Fansclub fansclub, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new User(str, imageModel, id, userHonor, fansclub, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof User)) {
            return false;
        }
        User user = (User) obj;
        return Intrinsics.areEqual(this.nickName, user.nickName) && Intrinsics.areEqual(this.avatarThumb, user.avatarThumb) && Intrinsics.areEqual(this.id, user.id) && Intrinsics.areEqual(this.userHonor, user.userHonor) && Intrinsics.areEqual(this.fansclub, user.fansclub) && this.followStatus == user.followStatus;
    }

    public int hashCode() {
        String str = this.nickName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ImageModel imageModel = this.avatarThumb;
        int iHashCode2 = (((iHashCode + (imageModel == null ? 0 : imageModel.hashCode())) * 31) + this.id.hashCode()) * 31;
        UserHonor userHonor = this.userHonor;
        int iHashCode3 = (iHashCode2 + (userHonor == null ? 0 : userHonor.hashCode())) * 31;
        Fansclub fansclub = this.fansclub;
        int iHashCode4 = (iHashCode3 + (fansclub != null ? fansclub.hashCode() : 0)) * 31;
        long j = this.followStatus;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("User(nickName=");
        sb.append(this.nickName);
        sb.append(", avatarThumb=");
        sb.append(this.avatarThumb);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", userHonor=");
        sb.append(this.userHonor);
        sb.append(", fansclub=");
        sb.append(this.fansclub);
        sb.append(", followStatus=");
        sb.append(this.followStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final Fansclub getFansclub() {
        return this.fansclub;
    }

    public final long getFollowStatus() {
        return this.followStatus;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final UserHonor getUserHonor() {
        return this.userHonor;
    }

    public User() {
        this(null, null, "0", null, null, 0L);
    }

    public final void setAvatarThumb(ImageModel imageModel) {
        this.avatarThumb = imageModel;
    }

    public final void setFansclub(Fansclub fansclub) {
        this.fansclub = fansclub;
    }

    public final void setFollowStatus(long j) {
        this.followStatus = j;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setUserHonor(UserHonor userHonor) {
        this.userHonor = userHonor;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public User(String str, ImageModel imageModel, String id, UserHonor userHonor, Fansclub fansclub, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.nickName = str;
        this.avatarThumb = imageModel;
        this.id = id;
        this.userHonor = userHonor;
        this.fansclub = fansclub;
        this.followStatus = j;
    }
}
