package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class LandingPageSheet implements Serializable, Parcelable {
    public static final Parcelable.Creator<LandingPageSheet> CREATOR = new C445510HSg(LandingPageSheet.class);

    @SerializedName("height_ratio")
    public Float heightRatio;

    @SerializedName("keyboard_show_height_ratio")
    public Float keyboardKeyboardShowHeightRatio;

    @SerializedName("landing_page_sheet_type")
    public int landingPageSheetType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.heightRatio == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.heightRatio.floatValue());
        }
        parcel.writeInt(this.landingPageSheetType);
        if (this.keyboardKeyboardShowHeightRatio == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.keyboardKeyboardShowHeightRatio.floatValue());
        }
    }

    public final Float getHeightRatio() {
        return this.heightRatio;
    }

    public final Float getKeyboardKeyboardShowHeightRatio() {
        return this.keyboardKeyboardShowHeightRatio;
    }

    public final int getLandingPageSheetType() {
        return this.landingPageSheetType;
    }

    public LandingPageSheet() {
        this.heightRatio = Float.valueOf(0.68f);
    }

    public final void setHeightRatio(Float f) {
        this.heightRatio = f;
    }

    public final void setKeyboardKeyboardShowHeightRatio(Float f) {
        this.keyboardKeyboardShowHeightRatio = f;
    }

    public final void setLandingPageSheetType(int i) {
        this.landingPageSheetType = i;
    }

    public LandingPageSheet(Parcel parcel) {
        this.heightRatio = Float.valueOf(0.68f);
        if (parcel.readByte() == 0) {
            this.heightRatio = null;
        } else {
            this.heightRatio = Float.valueOf(parcel.readFloat());
        }
        this.landingPageSheetType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.keyboardKeyboardShowHeightRatio = null;
        } else {
            this.keyboardKeyboardShowHeightRatio = Float.valueOf(parcel.readFloat());
        }
    }
}
