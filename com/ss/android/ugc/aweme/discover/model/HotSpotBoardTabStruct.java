package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class HotSpotBoardTabStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<HotSpotBoardTabStruct> CREATOR = new C445510HSg(HotSpotBoardTabStruct.class);

    @SerializedName("board_sub_type")
    public String mBoardSubType;

    @SerializedName("board_type")
    public int mBoardType;

    @SerializedName("header")
    public String mHeader;

    @SerializedName("hide_list_name")
    public boolean mHideListName;

    @SerializedName("icon")
    public UrlModel mIcon;

    @SerializedName("icon_light")
    public UrlModel mIconLight;

    @SerializedName("tab_name")
    public String mTabName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mBoardType);
        parcel.writeString(this.mBoardSubType);
        parcel.writeString(this.mTabName);
        parcel.writeString(this.mHeader);
        parcel.writeByte(this.mHideListName ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.mIcon, i);
        parcel.writeParcelable(this.mIconLight, i);
    }

    public HotSpotBoardTabStruct() {
    }

    public final String getMBoardSubType() {
        return this.mBoardSubType;
    }

    public final int getMBoardType() {
        return this.mBoardType;
    }

    public final String getMHeader() {
        return this.mHeader;
    }

    public final boolean getMHideListName() {
        return this.mHideListName;
    }

    public final UrlModel getMIcon() {
        return this.mIcon;
    }

    public final UrlModel getMIconLight() {
        return this.mIconLight;
    }

    public final String getMTabName() {
        return this.mTabName;
    }

    public final void setMBoardSubType(String str) {
        this.mBoardSubType = str;
    }

    public final void setMBoardType(int i) {
        this.mBoardType = i;
    }

    public final void setMHeader(String str) {
        this.mHeader = str;
    }

    public final void setMHideListName(boolean z) {
        this.mHideListName = z;
    }

    public final void setMIcon(UrlModel urlModel) {
        this.mIcon = urlModel;
    }

    public final void setMIconLight(UrlModel urlModel) {
        this.mIconLight = urlModel;
    }

    public final void setMTabName(String str) {
        this.mTabName = str;
    }

    public final boolean isSame(HotSpotBoardTabStruct hotSpotBoardTabStruct) {
        if (hotSpotBoardTabStruct == null || this.mBoardType != hotSpotBoardTabStruct.mBoardType || !TextUtils.equals(this.mBoardSubType, hotSpotBoardTabStruct.mBoardSubType)) {
            return false;
        }
        return true;
    }

    public HotSpotBoardTabStruct(Parcel parcel) {
        boolean z;
        this.mBoardType = parcel.readInt();
        this.mBoardSubType = parcel.readString();
        this.mTabName = parcel.readString();
        this.mHeader = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mHideListName = z;
        this.mIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.mIconLight = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
