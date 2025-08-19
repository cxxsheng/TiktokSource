package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RateReplyUserInfo implements Serializable {

    @SerializedName("avatar")
    public final UrlModel avatar;

    @SerializedName("click_event")
    public final TagClickEvent clickEvent;

    @SerializedName("nick_name")
    public final String nickName;

    @SerializedName("user_tags")
    public final List<RateTag> userTags;

    public final RateReplyUserInfo copy(UrlModel urlModel, String str, List<RateTag> list, TagClickEvent tagClickEvent) {
        return new RateReplyUserInfo(urlModel, str, list, tagClickEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RateReplyUserInfo)) {
            return false;
        }
        RateReplyUserInfo rateReplyUserInfo = (RateReplyUserInfo) obj;
        return Intrinsics.areEqual(this.avatar, rateReplyUserInfo.avatar) && Intrinsics.areEqual(this.nickName, rateReplyUserInfo.nickName) && Intrinsics.areEqual(this.userTags, rateReplyUserInfo.userTags) && Intrinsics.areEqual(this.clickEvent, rateReplyUserInfo.clickEvent);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatar;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.nickName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<RateTag> list = this.userTags;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        TagClickEvent tagClickEvent = this.clickEvent;
        return iHashCode3 + (tagClickEvent != null ? tagClickEvent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateReplyUserInfo(avatar=");
        sb.append(this.avatar);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", userTags=");
        sb.append(this.userTags);
        sb.append(", clickEvent=");
        sb.append(this.clickEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final TagClickEvent getClickEvent() {
        return this.clickEvent;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final List<RateTag> getUserTags() {
        return this.userTags;
    }

    public RateReplyUserInfo() {
        this(null, null, null, null);
    }

    public RateReplyUserInfo(UrlModel urlModel, String str, List<RateTag> list, TagClickEvent tagClickEvent) {
        this.avatar = urlModel;
        this.nickName = str;
        this.userTags = list;
        this.clickEvent = tagClickEvent;
    }
}
