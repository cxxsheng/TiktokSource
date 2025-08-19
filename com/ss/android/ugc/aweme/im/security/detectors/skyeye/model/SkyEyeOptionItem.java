package com.ss.android.ugc.aweme.im.security.detectors.skyeye.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeOptionItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SkyEyeOptionItem implements Parcelable {
    public static final Parcelable.Creator<SkyEyeOptionItem> CREATOR = new Parcelable.Creator<SkyEyeOptionItem>() { // from class: X.0eXd
        @Override // android.os.Parcelable.Creator
        public final SkyEyeOptionItem[] newArray(int i) {
            return new SkyEyeOptionItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SkyEyeOptionItem createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new SkyEyeOptionItem(numValueOf, string, string2, boolValueOf);
        }
    };

    @SerializedName("id")
    public final Integer a;

    @SerializedName("text")
    public final String b;

    @SerializedName("report_value")
    public final String c;

    @SerializedName("default_choose")
    public final Boolean d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.a;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.b);
        dest.writeString(this.c);
        Boolean bool = this.d;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean LIZ() {
        return this.d;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.b;
    }

    public SkyEyeOptionItem() {
        this(null, null, null, null);
    }

    public SkyEyeOptionItem(Integer num, String str, String str2, Boolean bool) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = bool;
    }
}
