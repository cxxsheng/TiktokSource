package com.ss.android.ugc.aweme.enterprise.servicerating;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ServiceRatingCommentUser implements Serializable {

    @SerializedName("avatar")
    public final String avatar;

    @SerializedName("has_clue")
    public final Boolean hasClue;

    @SerializedName("nick_name")
    public final String nickName;

    public final ServiceRatingCommentUser copy(String str, String str2, Boolean bool) {
        return new ServiceRatingCommentUser(str, str2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceRatingCommentUser)) {
            return false;
        }
        ServiceRatingCommentUser serviceRatingCommentUser = (ServiceRatingCommentUser) obj;
        return Intrinsics.areEqual(this.nickName, serviceRatingCommentUser.nickName) && Intrinsics.areEqual(this.avatar, serviceRatingCommentUser.avatar) && Intrinsics.areEqual(this.hasClue, serviceRatingCommentUser.hasClue);
    }

    public int hashCode() {
        String str = this.nickName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.avatar;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.hasClue;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceRatingCommentUser(nickName=");
        sb.append(this.nickName);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", hasClue=");
        sb.append(this.hasClue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final Boolean getHasClue() {
        return this.hasClue;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public ServiceRatingCommentUser() {
        this("", "", Boolean.FALSE);
    }

    public ServiceRatingCommentUser(String str, String str2, Boolean bool) {
        this.nickName = str;
        this.avatar = str2;
        this.hasClue = bool;
    }
}
