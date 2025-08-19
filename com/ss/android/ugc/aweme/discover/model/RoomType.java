package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RoomType implements Serializable {

    @SerializedName("cover_url")
    public final UrlModel coverUrl;

    @SerializedName("detail_url")
    public final String detailUrl;

    @SerializedName("hotel_id")
    public final Long homeStayId;

    @SerializedName("hotel_name")
    public final String homeStayName;

    @SerializedName("price")
    public final long price;

    @SerializedName("roomtype_id")
    public final Long roomTypeId;

    @SerializedName("roomtype_name")
    public final String roomTypeName;

    public final RoomType copy(Long l, String str, Long l2, String str2, UrlModel urlModel, String str3, long j) {
        return new RoomType(l, str, l2, str2, urlModel, str3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomType)) {
            return false;
        }
        RoomType roomType = (RoomType) obj;
        return Intrinsics.areEqual(this.homeStayId, roomType.homeStayId) && Intrinsics.areEqual(this.homeStayName, roomType.homeStayName) && Intrinsics.areEqual(this.roomTypeId, roomType.roomTypeId) && Intrinsics.areEqual(this.roomTypeName, roomType.roomTypeName) && Intrinsics.areEqual(this.coverUrl, roomType.coverUrl) && Intrinsics.areEqual(this.detailUrl, roomType.detailUrl) && this.price == roomType.price;
    }

    public int hashCode() {
        Long l = this.homeStayId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.homeStayName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.roomTypeId;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.roomTypeName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.coverUrl;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.detailUrl;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.price;
        return iHashCode6 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomType(homeStayId=");
        sb.append(this.homeStayId);
        sb.append(", homeStayName=");
        sb.append(this.homeStayName);
        sb.append(", roomTypeId=");
        sb.append(this.roomTypeId);
        sb.append(", roomTypeName=");
        sb.append(this.roomTypeName);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", detailUrl=");
        sb.append(this.detailUrl);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final Long getHomeStayId() {
        return this.homeStayId;
    }

    public final String getHomeStayName() {
        return this.homeStayName;
    }

    public final long getPrice() {
        return this.price;
    }

    public final Long getRoomTypeId() {
        return this.roomTypeId;
    }

    public final String getRoomTypeName() {
        return this.roomTypeName;
    }

    public RoomType() {
        this(null, null, null, "", null, null, 0L);
    }

    public RoomType(Long l, String str, Long l2, String str2, UrlModel urlModel, String str3, long j) {
        this.homeStayId = l;
        this.homeStayName = str;
        this.roomTypeId = l2;
        this.roomTypeName = str2;
        this.coverUrl = urlModel;
        this.detailUrl = str3;
        this.price = j;
    }
}
