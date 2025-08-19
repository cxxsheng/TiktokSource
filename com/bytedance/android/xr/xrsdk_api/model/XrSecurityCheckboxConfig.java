package com.bytedance.android.xr.xrsdk_api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xr.xrsdk_api.model.XrSecurityCheckboxConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class XrSecurityCheckboxConfig implements Parcelable {
    public static final Parcelable.Creator<XrSecurityCheckboxConfig> CREATOR = new Parcelable.Creator<XrSecurityCheckboxConfig>() { // from class: X.0eYq
        @Override // android.os.Parcelable.Creator
        public final XrSecurityCheckboxConfig[] newArray(int i) {
            return new XrSecurityCheckboxConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final XrSecurityCheckboxConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new XrSecurityCheckboxConfig(string, numValueOf);
        }
    };

    @SerializedName("value")
    public String a;

    @SerializedName("next_toast")
    public Integer b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        Integer num = this.b;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public XrSecurityCheckboxConfig() {
        this(null, null);
    }

    public XrSecurityCheckboxConfig(String str, Integer num) {
        this.a = str;
        this.b = num;
    }
}
