package com.ss.android.ugc.aweme.apibean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SongListOwnerInfo implements Serializable {

    @SerializedName("avatar_larger")
    public UrlModel avatar;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("uid")
    public String uid;

    public final SongListOwnerInfo copy(String str, String str2, UrlModel urlModel, String str3) {
        return new SongListOwnerInfo(str, str2, urlModel, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongListOwnerInfo)) {
            return false;
        }
        SongListOwnerInfo songListOwnerInfo = (SongListOwnerInfo) obj;
        return Intrinsics.areEqual(this.uid, songListOwnerInfo.uid) && Intrinsics.areEqual(this.nickname, songListOwnerInfo.nickname) && Intrinsics.areEqual(this.avatar, songListOwnerInfo.avatar) && Intrinsics.areEqual(this.secUid, songListOwnerInfo.secUid);
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickname;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.avatar;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.secUid;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SongListOwnerInfo(uid=");
        sb.append(this.uid);
        sb.append(", nickname=");
        sb.append(this.nickname);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public SongListOwnerInfo() {
        this(null, null, null, null);
    }

    public final void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public SongListOwnerInfo(String str, String str2, UrlModel urlModel, String str3) {
        this.uid = str;
        this.nickname = str2;
        this.avatar = urlModel;
        this.secUid = str3;
    }
}
