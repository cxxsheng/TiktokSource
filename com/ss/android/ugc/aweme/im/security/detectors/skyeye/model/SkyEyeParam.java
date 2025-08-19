package com.ss.android.ugc.aweme.im.security.detectors.skyeye.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SkyEyeParam implements Parcelable {
    public static final Parcelable.Creator<SkyEyeParam> CREATOR = new Parcelable.Creator<SkyEyeParam>() { // from class: X.0zyD
        @Override // android.os.Parcelable.Creator
        public final SkyEyeParam[] newArray(int i) {
            return new SkyEyeParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SkyEyeParam createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new SkyEyeParam(string, string2, numValueOf, parcel.readString());
        }
    };

    @SerializedName("key")
    public final String a;

    @SerializedName("text")
    public final String b;

    @SerializedName("next_config_id")
    public final Integer c;

    @SerializedName("target")
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        Integer num = this.c;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.d);
    }

    public final Integer LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.d;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final String getKey() {
        return this.a;
    }

    public SkyEyeParam() {
        this(null, null, null, null);
    }

    public SkyEyeParam(String str, String str2, Integer num, String str3) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
    }
}
