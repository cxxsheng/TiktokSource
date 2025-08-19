package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CreatorInfo implements Serializable {

    @SerializedName("avatar")
    public final ImageUrlStruct avatar;

    @SerializedName("nick_name")
    public final String nickName;

    @SerializedName("user_id")
    public final String userId;

    public final CreatorInfo copy(String str, String str2, ImageUrlStruct imageUrlStruct) {
        return new CreatorInfo(str, str2, imageUrlStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreatorInfo)) {
            return false;
        }
        CreatorInfo creatorInfo = (CreatorInfo) obj;
        return Intrinsics.areEqual(this.userId, creatorInfo.userId) && Intrinsics.areEqual(this.nickName, creatorInfo.nickName) && Intrinsics.areEqual(this.avatar, creatorInfo.avatar);
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageUrlStruct imageUrlStruct = this.avatar;
        return iHashCode2 + (imageUrlStruct != null ? imageUrlStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreatorInfo(userId=");
        sb.append(this.userId);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageUrlStruct getAvatar() {
        return this.avatar;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getUserId() {
        return this.userId;
    }

    public CreatorInfo() {
        this(null, null, null);
    }

    public CreatorInfo(String str, String str2, ImageUrlStruct imageUrlStruct) {
        this.userId = str;
        this.nickName = str2;
        this.avatar = imageUrlStruct;
    }
}
