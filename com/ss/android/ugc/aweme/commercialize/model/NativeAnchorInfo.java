package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class NativeAnchorInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<NativeAnchorInfo> CREATOR = new C445510HSg(NativeAnchorInfo.class);

    @SerializedName("local_ad_type")
    public Integer localAdType;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("user_latitude")
    public Double userLatitude;

    @SerializedName("user_longitude")
    public Double userLongitude;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.localAdType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.localAdType.intValue());
        }
        parcel.writeString(this.openUrl);
        if (this.userLatitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.userLatitude.doubleValue());
        }
        if (this.userLongitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.userLongitude.doubleValue());
        }
    }

    public NativeAnchorInfo() {
    }

    public final Integer getLocalAdType() {
        return this.localAdType;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final Double getUserLatitude() {
        return this.userLatitude;
    }

    public final Double getUserLongitude() {
        return this.userLongitude;
    }

    public final void setLocalAdType(Integer num) {
        this.localAdType = num;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setUserLatitude(Double d) {
        this.userLatitude = d;
    }

    public final void setUserLongitude(Double d) {
        this.userLongitude = d;
    }

    public NativeAnchorInfo(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.localAdType = null;
        } else {
            this.localAdType = Integer.valueOf(parcel.readInt());
        }
        this.openUrl = parcel.readString();
        if (parcel.readByte() == 0) {
            this.userLatitude = null;
        } else {
            this.userLatitude = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() == 0) {
            this.userLongitude = null;
        } else {
            this.userLongitude = Double.valueOf(parcel.readDouble());
        }
    }
}
