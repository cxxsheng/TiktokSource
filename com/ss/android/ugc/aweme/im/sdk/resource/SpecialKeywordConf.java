package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes29.dex */
public final class SpecialKeywordConf implements Parcelable {
    public static final Parcelable.Creator<SpecialKeywordConf> CREATOR = new C445510HSg(SpecialKeywordConf.class);

    @SerializedName("keyword")
    public List<String> a;

    @SerializedName("info")
    public List<SpecialInfo> b;

    @SerializedName("in_advance")
    public Boolean c;

    @SerializedName("trigger_type")
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeStringList(this.a);
        parcel.writeTypedList(this.b);
        if (this.c == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.c.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.d);
    }

    public SpecialKeywordConf() {
    }

    public final Boolean LIZ() {
        return this.c;
    }

    public final List<String> LIZIZ() {
        return this.a;
    }

    public final List<SpecialInfo> LIZJ() {
        return this.b;
    }

    public final String LIZLLL() {
        return this.d;
    }

    public SpecialKeywordConf(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this.a = parcel.createStringArrayList();
        this.b = parcel.createTypedArrayList(SpecialInfo.CREATOR);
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
        this.c = boolValueOf;
        this.d = parcel.readString();
    }
}
