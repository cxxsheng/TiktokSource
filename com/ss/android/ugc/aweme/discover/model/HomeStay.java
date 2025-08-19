package com.ss.android.ugc.aweme.discover.model;

import X.C0G0D;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class HomeStay implements Serializable {

    @SerializedName("doc_id")
    public final String docId;

    @SerializedName("icon_url")
    public final UrlModel homeStayIcon;

    @SerializedName("roomtype_list")
    public final List<RoomType> roomType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("view_more_url")
    public final String viewMore;

    public final HomeStay copy(String str, String str2, String str3, UrlModel urlModel, List<RoomType> list) {
        return new HomeStay(str, str2, str3, urlModel, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeStay)) {
            return false;
        }
        HomeStay homeStay = (HomeStay) obj;
        return Intrinsics.areEqual(this.viewMore, homeStay.viewMore) && Intrinsics.areEqual(this.title, homeStay.title) && Intrinsics.areEqual(this.docId, homeStay.docId) && Intrinsics.areEqual(this.homeStayIcon, homeStay.homeStayIcon) && Intrinsics.areEqual(this.roomType, homeStay.roomType);
    }

    public int hashCode() {
        String str = this.viewMore;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.docId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.homeStayIcon;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        List<RoomType> list = this.roomType;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeStay(viewMore=");
        sb.append(this.viewMore);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", docId=");
        sb.append(this.docId);
        sb.append(", homeStayIcon=");
        sb.append(this.homeStayIcon);
        sb.append(", roomType=");
        sb.append(this.roomType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDocId() {
        return this.docId;
    }

    public final UrlModel getHomeStayIcon() {
        return this.homeStayIcon;
    }

    public final List<RoomType> getRoomType() {
        return this.roomType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getViewMore() {
        return this.viewMore;
    }

    public HomeStay() {
        this("", "", "", null, new ArrayList());
    }

    public final int getSize() {
        return C0G0D.LIZ(this.roomType).size();
    }

    public final boolean isShowMore() {
        if (!TextUtils.isEmpty(this.viewMore) && getSize() > 2) {
            return true;
        }
        return false;
    }

    public HomeStay(String str, String str2, String str3, UrlModel urlModel, List<RoomType> list) {
        this.viewMore = str;
        this.title = str2;
        this.docId = str3;
        this.homeStayIcon = urlModel;
        this.roomType = list;
    }
}
