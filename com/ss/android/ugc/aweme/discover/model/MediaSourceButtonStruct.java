package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class MediaSourceButtonStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<MediaSourceButtonStruct> CREATOR = new C445510HSg(MediaSourceButtonStruct.class);

    @SerializedName("aid")
    public String aid;

    @SerializedName("button_type")
    public int buttonType;

    @SerializedName("eid")
    public String eid;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("has_perchase_url")
    public boolean isBuy;

    @SerializedName("name")
    public final String name;

    @SerializedName("schema")
    public String schema;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.name);
        parcel.writeInt(this.buttonType);
        parcel.writeString(this.schema);
        parcel.writeByte(this.isBuy ? (byte) 1 : (byte) 0);
        parcel.writeString(this.eid);
        parcel.writeString(this.aid);
    }

    public final String getAid() {
        return this.aid;
    }

    public final int getButtonType() {
        return this.buttonType;
    }

    public final String getEid() {
        return this.eid;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean isBuy() {
        return this.isBuy;
    }

    public final boolean isOrigin() {
        if (this.buttonType == 1) {
            return true;
        }
        return false;
    }

    public MediaSourceButtonStruct() {
        this.name = "";
        this.buttonType = 1;
        this.schema = "";
    }

    public final boolean isMiniApp() {
        if (this.buttonType == 2) {
            return true;
        }
        return false;
    }

    public final boolean isMix() {
        if (this.buttonType == 3) {
            return true;
        }
        return false;
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setButtonType(int i) {
        this.buttonType = i;
    }

    public final void setBuy(boolean z) {
        this.isBuy = z;
    }

    public final void setEid(String str) {
        this.eid = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public MediaSourceButtonStruct(Parcel parcel) {
        this.name = "";
        this.buttonType = 1;
        this.schema = "";
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.name = parcel.readString();
        this.buttonType = parcel.readInt();
        this.schema = parcel.readString();
        this.isBuy = parcel.readByte() != 0;
        this.eid = parcel.readString();
        this.aid = parcel.readString();
    }
}
