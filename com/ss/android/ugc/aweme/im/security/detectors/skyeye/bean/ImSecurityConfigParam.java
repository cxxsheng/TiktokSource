package com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityConfigParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ImSecurityConfigParam implements Parcelable {
    public static final Parcelable.Creator<ImSecurityConfigParam> CREATOR = new Parcelable.Creator<ImSecurityConfigParam>() { // from class: X.0zyC
        @Override // android.os.Parcelable.Creator
        public final ImSecurityConfigParam[] newArray(int i) {
            return new ImSecurityConfigParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImSecurityConfigParam createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new ImSecurityConfigParam(numValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("param_type")
    public final Integer a;

    @SerializedName("key")
    public final String b;

    @SerializedName("text")
    public final String c;

    @SerializedName("color")
    public final String d;

    @SerializedName("target")
    public String e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.a;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
    }

    public final String LIZ() {
        return this.e;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final String getKey() {
        return this.b;
    }

    public ImSecurityConfigParam() {
        this(null, null, null, null, null);
    }

    public final void LIZJ(String str) {
        this.e = str;
    }

    public ImSecurityConfigParam(Integer num, String str, String str2, String str3, String str4) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }
}
