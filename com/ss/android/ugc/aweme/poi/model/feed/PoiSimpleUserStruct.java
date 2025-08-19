package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiSimpleUserStruct implements Serializable {

    @SerializedName("avatar_thumb")
    public final UrlModel avatar;

    @SerializedName("avatar_frame")
    public final PoiAvatarFrameStruct avatarFrame;

    @SerializedName("FollowStatus")
    public final int followStatus;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("uid")
    public final String uid;

    public final PoiSimpleUserStruct copy(String str, String str2, String str3, UrlModel urlModel, PoiAvatarFrameStruct poiAvatarFrameStruct, int i) {
        return new PoiSimpleUserStruct(str, str2, str3, urlModel, poiAvatarFrameStruct, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSimpleUserStruct)) {
            return false;
        }
        PoiSimpleUserStruct poiSimpleUserStruct = (PoiSimpleUserStruct) obj;
        return Intrinsics.areEqual(this.uid, poiSimpleUserStruct.uid) && Intrinsics.areEqual(this.secUid, poiSimpleUserStruct.secUid) && Intrinsics.areEqual(this.nickName, poiSimpleUserStruct.nickName) && Intrinsics.areEqual(this.avatar, poiSimpleUserStruct.avatar) && Intrinsics.areEqual(this.avatarFrame, poiSimpleUserStruct.avatarFrame) && this.followStatus == poiSimpleUserStruct.followStatus;
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secUid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.avatar;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        PoiAvatarFrameStruct poiAvatarFrameStruct = this.avatarFrame;
        return ((iHashCode4 + (poiAvatarFrameStruct != null ? poiAvatarFrameStruct.hashCode() : 0)) * 31) + this.followStatus;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSimpleUserStruct(uid=");
        sb.append(this.uid);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", avatarFrame=");
        sb.append(this.avatarFrame);
        sb.append(", followStatus=");
        sb.append(this.followStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final PoiAvatarFrameStruct getAvatarFrame() {
        return this.avatarFrame;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public PoiSimpleUserStruct() {
        this(null, null, null, null, null, 0);
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public PoiSimpleUserStruct(String str, String str2, String str3, UrlModel urlModel, PoiAvatarFrameStruct poiAvatarFrameStruct, int i) {
        this.uid = str;
        this.secUid = str2;
        this.nickName = str3;
        this.avatar = urlModel;
        this.avatarFrame = poiAvatarFrameStruct;
        this.followStatus = i;
    }
}
