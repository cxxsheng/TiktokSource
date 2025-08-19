package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LifeFeedSpuCardShareInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeFeedSpuCardShareInfo> CREATOR = new C445510HSg(LifeFeedSpuCardShareInfo.class);

    @SerializedName("activity_price")
    public String activityPrice;

    @SerializedName("images")
    public List<? extends UrlModel> images;

    @SerializedName("origin_price")
    public String originPrice;

    @SerializedName("schema")
    public String schema;

    @SerializedName("share_source")
    public Integer shareSource;

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public String type;

    public final LifeFeedSpuCardShareInfo copy(String str, String str2, String str3, String str4, List<? extends UrlModel> list, String str5, String str6, Integer num) {
        return new LifeFeedSpuCardShareInfo(str, str2, str3, str4, list, str5, str6, num);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeFeedSpuCardShareInfo)) {
            return false;
        }
        LifeFeedSpuCardShareInfo lifeFeedSpuCardShareInfo = (LifeFeedSpuCardShareInfo) obj;
        return Intrinsics.areEqual(this.type, lifeFeedSpuCardShareInfo.type) && Intrinsics.areEqual(this.title, lifeFeedSpuCardShareInfo.title) && Intrinsics.areEqual(this.subtitle, lifeFeedSpuCardShareInfo.subtitle) && Intrinsics.areEqual(this.schema, lifeFeedSpuCardShareInfo.schema) && Intrinsics.areEqual(this.images, lifeFeedSpuCardShareInfo.images) && Intrinsics.areEqual(this.activityPrice, lifeFeedSpuCardShareInfo.activityPrice) && Intrinsics.areEqual(this.originPrice, lifeFeedSpuCardShareInfo.originPrice) && Intrinsics.areEqual(this.shareSource, lifeFeedSpuCardShareInfo.shareSource);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.schema;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<? extends UrlModel> list = this.images;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.activityPrice;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.originPrice;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.shareSource;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFeedSpuCardShareInfo(type=");
        sb.append(this.type);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", images=");
        sb.append(this.images);
        sb.append(", activityPrice=");
        sb.append(this.activityPrice);
        sb.append(", originPrice=");
        sb.append(this.originPrice);
        sb.append(", shareSource=");
        sb.append(this.shareSource);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.schema);
        parcel.writeTypedList(this.images);
        parcel.writeString(this.activityPrice);
        parcel.writeString(this.originPrice);
        if (this.shareSource == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.shareSource.intValue());
        }
    }

    public final String getActivityPrice() {
        return this.activityPrice;
    }

    public final List<UrlModel> getImages() {
        return this.images;
    }

    public final String getOriginPrice() {
        return this.originPrice;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getShareSource() {
        return this.shareSource;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public LifeFeedSpuCardShareInfo() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setActivityPrice(String str) {
        this.activityPrice = str;
    }

    public final void setImages(List<? extends UrlModel> list) {
        this.images = list;
    }

    public final void setOriginPrice(String str) {
        this.originPrice = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShareSource(Integer num) {
        this.shareSource = num;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public LifeFeedSpuCardShareInfo(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null, null, null, null, null);
        this.type = parcel.readString();
        this.title = parcel.readString();
        this.subtitle = parcel.readString();
        this.schema = parcel.readString();
        this.images = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.activityPrice = parcel.readString();
        this.originPrice = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.shareSource = numValueOf;
    }

    public LifeFeedSpuCardShareInfo(String str, String str2, String str3, String str4, List<? extends UrlModel> list, String str5, String str6, Integer num) {
        this.type = str;
        this.title = str2;
        this.subtitle = str3;
        this.schema = str4;
        this.images = list;
        this.activityPrice = str5;
        this.originPrice = str6;
        this.shareSource = num;
    }
}
