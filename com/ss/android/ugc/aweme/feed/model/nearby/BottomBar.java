package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BottomBar implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomBar> CREATOR = new C445510HSg(BottomBar.class);

    @SerializedName("custom_text")
    public final String customText;

    @SerializedName("detail_url")
    public final String detailUrl;

    @SerializedName("poi_device_distance_m_min")
    public final String distanceMin;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("l1_name")
    public final String nameL1;

    @SerializedName("l2_name")
    public final String nameL2;

    @SerializedName("l3_name")
    public final String nameL3;

    public final BottomBar copy(String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6) {
        return new BottomBar(str, urlModel, str2, str3, str4, str5, str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomBar)) {
            return false;
        }
        BottomBar bottomBar = (BottomBar) obj;
        return Intrinsics.areEqual(this.customText, bottomBar.customText) && Intrinsics.areEqual(this.icon, bottomBar.icon) && Intrinsics.areEqual(this.detailUrl, bottomBar.detailUrl) && Intrinsics.areEqual(this.nameL1, bottomBar.nameL1) && Intrinsics.areEqual(this.nameL2, bottomBar.nameL2) && Intrinsics.areEqual(this.nameL3, bottomBar.nameL3) && Intrinsics.areEqual(this.distanceMin, bottomBar.distanceMin);
    }

    public int hashCode() {
        String str = this.customText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.icon;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.detailUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nameL1;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nameL2;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.nameL3;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.distanceMin;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBar(customText=");
        sb.append(this.customText);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", detailUrl=");
        sb.append(this.detailUrl);
        sb.append(", nameL1=");
        sb.append(this.nameL1);
        sb.append(", nameL2=");
        sb.append(this.nameL2);
        sb.append(", nameL3=");
        sb.append(this.nameL3);
        sb.append(", distanceMin=");
        sb.append(this.distanceMin);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.customText);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.detailUrl);
        parcel.writeString(this.nameL1);
        parcel.writeString(this.nameL2);
        parcel.writeString(this.nameL3);
        parcel.writeString(this.distanceMin);
    }

    public final String getCustomText() {
        return this.customText;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final String getDistanceMin() {
        return this.distanceMin;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getNameL1() {
        return this.nameL1;
    }

    public final String getNameL2() {
        return this.nameL2;
    }

    public final String getNameL3() {
        return this.nameL3;
    }

    public BottomBar() {
        this(null, null, null, null, null, null, null);
    }

    public BottomBar(Parcel parcel) {
        this(null, null, null, null, null, null, null);
        this.customText = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.detailUrl = parcel.readString();
        this.nameL1 = parcel.readString();
        this.nameL2 = parcel.readString();
        this.nameL3 = parcel.readString();
        this.distanceMin = parcel.readString();
    }

    public BottomBar(String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6) {
        this.customText = str;
        this.icon = urlModel;
        this.detailUrl = str2;
        this.nameL1 = str3;
        this.nameL2 = str4;
        this.nameL3 = str5;
        this.distanceMin = str6;
    }
}
