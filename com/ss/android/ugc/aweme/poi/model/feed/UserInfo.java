package com.ss.android.ugc.aweme.poi.model.feed;

import X.C20602815ct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UserInfo implements Serializable {
    public static final C20602815ct Companion = new Object() { // from class: X.15ct
    };
    public static final long serialVersionUID = 1;

    @SerializedName("avatar_frame_center_url")
    public final String avatarFrameCenterUrl;

    @SerializedName("user_basic_info")
    public PoiSimpleUserStruct basicInfo;

    @SerializedName("redirect_url")
    public final String redirectUrl;

    @SerializedName("user_tags_v2")
    public final List<RateTag> userTags;

    public final UserInfo copy(PoiSimpleUserStruct poiSimpleUserStruct, List<RateTag> list, String redirectUrl, String str) {
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        return new UserInfo(poiSimpleUserStruct, list, redirectUrl, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) obj;
        return Intrinsics.areEqual(this.basicInfo, userInfo.basicInfo) && Intrinsics.areEqual(this.userTags, userInfo.userTags) && Intrinsics.areEqual(this.redirectUrl, userInfo.redirectUrl) && Intrinsics.areEqual(this.avatarFrameCenterUrl, userInfo.avatarFrameCenterUrl);
    }

    public int hashCode() {
        PoiSimpleUserStruct poiSimpleUserStruct = this.basicInfo;
        int iHashCode = (poiSimpleUserStruct == null ? 0 : poiSimpleUserStruct.hashCode()) * 31;
        List<RateTag> list = this.userTags;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.redirectUrl.hashCode()) * 31;
        String str = this.avatarFrameCenterUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo(basicInfo=");
        sb.append(this.basicInfo);
        sb.append(", userTags=");
        sb.append(this.userTags);
        sb.append(", redirectUrl=");
        sb.append(this.redirectUrl);
        sb.append(", avatarFrameCenterUrl=");
        sb.append(this.avatarFrameCenterUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarFrameCenterUrl() {
        return this.avatarFrameCenterUrl;
    }

    public final PoiSimpleUserStruct getBasicInfo() {
        return this.basicInfo;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final List<RateTag> getUserTags() {
        return this.userTags;
    }

    public UserInfo() {
        this(null, null, "", null);
    }

    public final void setBasicInfo(PoiSimpleUserStruct poiSimpleUserStruct) {
        this.basicInfo = poiSimpleUserStruct;
    }

    public UserInfo(PoiSimpleUserStruct poiSimpleUserStruct, List<RateTag> list, String redirectUrl, String str) {
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        this.basicInfo = poiSimpleUserStruct;
        this.userTags = list;
        this.redirectUrl = redirectUrl;
        this.avatarFrameCenterUrl = str;
    }
}
