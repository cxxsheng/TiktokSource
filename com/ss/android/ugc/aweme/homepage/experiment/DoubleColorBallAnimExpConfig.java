package com.ss.android.ugc.aweme.homepage.experiment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes30.dex */
public final class DoubleColorBallAnimExpConfig implements Parcelable {
    public static final Parcelable.Creator<DoubleColorBallAnimExpConfig> CREATOR = new C445510HSg(DoubleColorBallAnimExpConfig.class);

    @SerializedName("enable")
    public Boolean a;

    @SerializedName("support_scene_list")
    public String[] b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        byte b;
        if (this.a == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.a.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeStringArray(this.b);
    }

    public final Boolean LIZ() {
        return this.a;
    }

    public final String[] LIZIZ() {
        return this.b;
    }

    public DoubleColorBallAnimExpConfig() {
        this.a = Boolean.FALSE;
    }

    public DoubleColorBallAnimExpConfig(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this.a = Boolean.FALSE;
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.a = boolValueOf;
        this.b = parcel.createStringArray();
    }
}
