package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class CardEntryDiamondStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CardEntryDiamondStruct> CREATOR = new C445510HSg(CardEntryDiamondStruct.class);

    @SerializedName("icon_type")
    public int icnoType;

    @SerializedName("dynamic_icon")
    public UrlModel iconDynamic;

    @SerializedName("static_icon")
    public UrlModel iconStatic;

    @SerializedName("forced_display")
    public boolean isBeInstall;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.iconStatic, i);
        parcel.writeParcelable(this.iconDynamic, i);
        parcel.writeString(this.text);
        parcel.writeInt(this.icnoType);
        parcel.writeByte(this.isBeInstall ? (byte) 1 : (byte) 0);
    }

    public final int getIcnoType() {
        return this.icnoType;
    }

    public final UrlModel getIconDynamic() {
        return this.iconDynamic;
    }

    public final UrlModel getIconStatic() {
        return this.iconStatic;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isBeInstall() {
        return this.isBeInstall;
    }

    public CardEntryDiamondStruct() {
        this.text = "";
    }

    public final void setBeInstall(boolean z) {
        this.isBeInstall = z;
    }

    public final void setIcnoType(int i) {
        this.icnoType = i;
    }

    public final void setIconDynamic(UrlModel urlModel) {
        this.iconDynamic = urlModel;
    }

    public final void setIconStatic(UrlModel urlModel) {
        this.iconStatic = urlModel;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public CardEntryDiamondStruct(Parcel parcel) {
        boolean z;
        this.text = "";
        this.iconStatic = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.iconDynamic = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.text = parcel.readString();
        this.icnoType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isBeInstall = z;
    }
}
