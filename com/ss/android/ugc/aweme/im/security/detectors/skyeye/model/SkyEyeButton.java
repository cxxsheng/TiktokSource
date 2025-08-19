package com.ss.android.ugc.aweme.im.security.detectors.skyeye.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SkyEyeButton implements Parcelable {
    public static final Parcelable.Creator<SkyEyeButton> CREATOR = new Parcelable.Creator<SkyEyeButton>() { // from class: X.0vnE
        @Override // android.os.Parcelable.Creator
        public final SkyEyeButton[] newArray(int i) {
            return new SkyEyeButton[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SkyEyeButton createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            boolean z2 = true;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            return new SkyEyeButton(string, string2, arrayListCreateStringArrayList, numValueOf, boolValueOf, boolValueOf2);
        }
    };

    @SerializedName("text")
    public final String a;

    @SerializedName("report_value")
    public final String b;

    @SerializedName("actions")
    public final List<String> c;

    @SerializedName("next_config_id")
    public final Integer d;

    @SerializedName("highlight")
    public final Boolean e;

    @SerializedName("require_option_select")
    public final Boolean f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeStringList(this.c);
        Integer num = this.d;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.e;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.f;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final List<String> LIZ() {
        return this.c;
    }

    public final Boolean LIZIZ() {
        return this.e;
    }

    public final Integer LIZJ() {
        return this.d;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public final Boolean LJ() {
        return this.f;
    }

    public final String LJFF() {
        return this.a;
    }

    public SkyEyeButton() {
        this(null, null, null, null, null, null);
    }

    public SkyEyeButton(String str, String str2, List<String> list, Integer num, Boolean bool, Boolean bool2) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = num;
        this.e = bool;
        this.f = bool2;
    }
}
