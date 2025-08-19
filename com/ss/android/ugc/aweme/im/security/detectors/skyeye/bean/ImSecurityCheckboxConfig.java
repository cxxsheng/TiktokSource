package com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityCheckboxConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImSecurityCheckboxConfig implements Parcelable {
    public static final Parcelable.Creator<ImSecurityCheckboxConfig> CREATOR = new Parcelable.Creator<ImSecurityCheckboxConfig>() { // from class: X.0vnj
        @Override // android.os.Parcelable.Creator
        public final ImSecurityCheckboxConfig[] newArray(int i) {
            return new ImSecurityCheckboxConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImSecurityCheckboxConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new ImSecurityCheckboxConfig(string, string2, numValueOf);
        }
    };

    @SerializedName("value")
    public final String a;

    @SerializedName("report_value")
    public final String b;

    @SerializedName("next_toast")
    public final Integer c;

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
    }

    public final Integer LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final String LIZJ() {
        return this.a;
    }

    public ImSecurityCheckboxConfig() {
        this(null, null, null);
    }

    public ImSecurityCheckboxConfig(String str, String str2, Integer num) {
        this.a = str;
        this.b = str2;
        this.c = num;
    }
}
