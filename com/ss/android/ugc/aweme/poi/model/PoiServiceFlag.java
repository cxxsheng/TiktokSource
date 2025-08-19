package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class PoiServiceFlag implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiServiceFlag> CREATOR = new C445510HSg(PoiServiceFlag.class);

    @SerializedName("service_icon_type")
    public Integer iconType;

    @SerializedName("service_type")
    public Integer type;

    @SerializedName("icon")
    public UrlModel urlModel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        parcel.writeParcelable(this.urlModel, i);
        if (this.iconType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.iconType.intValue());
        }
    }

    public final Integer getIconType() {
        return this.iconType;
    }

    public final Integer getType() {
        return this.type;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public PoiServiceFlag() {
        this(null, null, null);
    }

    public final void setIconType(Integer num) {
        this.iconType = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUrlModel(UrlModel urlModel) {
        this.urlModel = urlModel;
    }

    public PoiServiceFlag(Parcel parcel) {
        this(null, null, null);
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
        this.urlModel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.iconType = null;
        } else {
            this.iconType = Integer.valueOf(parcel.readInt());
        }
    }

    public PoiServiceFlag(Integer num, UrlModel urlModel, Integer num2) {
        this.type = num;
        this.urlModel = urlModel;
        this.iconType = num2;
    }
}
