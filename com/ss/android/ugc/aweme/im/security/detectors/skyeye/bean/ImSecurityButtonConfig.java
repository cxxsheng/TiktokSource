package com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityCheckboxConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImSecurityButtonConfig implements Parcelable {
    public static final Parcelable.Creator<ImSecurityButtonConfig> CREATOR = new Parcelable.Creator<ImSecurityButtonConfig>() { // from class: X.0vni
        @Override // android.os.Parcelable.Creator
        public final ImSecurityButtonConfig[] newArray(int i) {
            return new ImSecurityButtonConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImSecurityButtonConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Integer numValueOf2;
            ArrayList arrayList;
            ImSecurityCheckboxConfig imSecurityCheckboxConfigCreateFromParcel;
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            boolean z2 = false;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    if (parcel.readInt() == 0) {
                        imSecurityCheckboxConfigCreateFromParcel = null;
                    } else {
                        imSecurityCheckboxConfigCreateFromParcel = ImSecurityCheckboxConfig.CREATOR.createFromParcel(parcel);
                    }
                    arrayList.add(imSecurityCheckboxConfigCreateFromParcel);
                }
            }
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
                if (parcel.readInt() != 0) {
                    z2 = true;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            return new ImSecurityButtonConfig(numValueOf, string, string2, numValueOf2, arrayListCreateStringArrayList, arrayList, boolValueOf, boolValueOf2);
        }
    };

    @SerializedName("button_type")
    public final Integer a;

    @SerializedName("text")
    public final String b;

    @SerializedName("report_value")
    public final String c;

    @SerializedName("next_toast_index")
    public final Integer d;

    @SerializedName("actions")
    public final List<String> e;

    @SerializedName("checkbox")
    public final List<ImSecurityCheckboxConfig> f;

    @SerializedName("highlight")
    public final Boolean g;

    @SerializedName("require_option_select")
    public final Boolean h;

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
        Integer num2 = this.d;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeStringList(this.e);
        List<ImSecurityCheckboxConfig> list = this.f;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            for (ImSecurityCheckboxConfig imSecurityCheckboxConfig : list) {
                if (imSecurityCheckboxConfig == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    imSecurityCheckboxConfig.writeToParcel(dest, i);
                }
            }
        }
        Boolean bool = this.g;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.h;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final List<String> LIZ() {
        return this.e;
    }

    public final Integer LIZIZ() {
        return this.a;
    }

    public final List<ImSecurityCheckboxConfig> LIZJ() {
        return this.f;
    }

    public final Boolean LIZLLL() {
        return this.g;
    }

    public final Integer LJ() {
        return this.d;
    }

    public final String LJFF() {
        return this.c;
    }

    public final Boolean LJI() {
        return this.h;
    }

    public final String LJII() {
        return this.b;
    }

    public ImSecurityButtonConfig() {
        this(null, null, null, null, null, null, null, null);
    }

    public ImSecurityButtonConfig(Integer num, String str, String str2, Integer num2, List<String> list, List<ImSecurityCheckboxConfig> list2, Boolean bool, Boolean bool2) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = num2;
        this.e = list;
        this.f = list2;
        this.g = bool;
        this.h = bool2;
    }
}
