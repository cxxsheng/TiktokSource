package com.bytedance.android.xr.xrsdk_api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xr.xrsdk_api.model.XrSecurityConfigParam;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class XrSecurityConfigParam implements Parcelable {
    public static final Parcelable.Creator<XrSecurityConfigParam> CREATOR = new Parcelable.Creator<XrSecurityConfigParam>() { // from class: X.0eYt
        @Override // android.os.Parcelable.Creator
        public final XrSecurityConfigParam[] newArray(int i) {
            return new XrSecurityConfigParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final XrSecurityConfigParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new XrSecurityConfigParam(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("key")
    public String a;

    @SerializedName("text")
    public String b;

    @SerializedName("target")
    public String c;

    @SerializedName("color")
    public String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
    }

    public final String LIZ() {
        return this.d;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final String getKey() {
        return this.a;
    }

    public XrSecurityConfigParam() {
        this(null, null, null, null);
    }

    public XrSecurityConfigParam(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }
}
