package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchQualityOptimization implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchQualityOptimization> CREATOR = new C445510HSg(SearchQualityOptimization.class);

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("is_anchor_style")
    public boolean isAnchorStyle;

    @SerializedName("should_show_long_convert_button")
    public boolean shouldShowLongConvertButton;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAnchorStyle ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.shouldShowLongConvertButton ? (byte) 1 : (byte) 0);
    }

    public SearchQualityOptimization() {
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getShouldShowLongConvertButton() {
        return this.shouldShowLongConvertButton;
    }

    public final boolean isAnchorStyle() {
        return this.isAnchorStyle;
    }

    public final void setAnchorStyle(boolean z) {
        this.isAnchorStyle = z;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setShouldShowLongConvertButton(boolean z) {
        this.shouldShowLongConvertButton = z;
    }

    public SearchQualityOptimization(Parcel parcel) {
        boolean z;
        boolean z2;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enable = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isAnchorStyle = z2;
        this.shouldShowLongConvertButton = parcel.readByte() != 0;
    }
}
