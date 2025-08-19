package com.ss.android.ugc.aweme.im.security.detectors.skyeye.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeButton;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeOption;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeParam;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeUiConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SkyEyeUiConfig implements Parcelable {
    public static final Parcelable.Creator<SkyEyeUiConfig> CREATOR = new Parcelable.Creator<SkyEyeUiConfig>() { // from class: X.0zyX
        @Override // android.os.Parcelable.Creator
        public final SkyEyeUiConfig[] newArray(int i) {
            return new SkyEyeUiConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SkyEyeUiConfig createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            ArrayList arrayList;
            SkyEyeParam skyEyeParamCreateFromParcel;
            ArrayList arrayList2;
            SkyEyeButton skyEyeButtonCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z2 = true;
            SkyEyeOption skyEyeOptionCreateFromParcel = null;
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
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    if (parcel.readInt() == 0) {
                        skyEyeParamCreateFromParcel = null;
                    } else {
                        skyEyeParamCreateFromParcel = SkyEyeParam.CREATOR.createFromParcel(parcel);
                    }
                    arrayList.add(skyEyeParamCreateFromParcel);
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    if (parcel.readInt() == 0) {
                        skyEyeButtonCreateFromParcel = null;
                    } else {
                        skyEyeButtonCreateFromParcel = SkyEyeButton.CREATOR.createFromParcel(parcel);
                    }
                    arrayList2.add(skyEyeButtonCreateFromParcel);
                }
            }
            if (parcel.readInt() != 0) {
                skyEyeOptionCreateFromParcel = SkyEyeOption.CREATOR.createFromParcel(parcel);
            }
            return new SkyEyeUiConfig(string, string2, string3, boolValueOf, boolValueOf2, arrayList, arrayList2, skyEyeOptionCreateFromParcel);
        }
    };

    @SerializedName("head_image_url")
    public final String a;

    @SerializedName("text")
    public final String b;

    @SerializedName("desc")
    public final String c;

    @SerializedName("desc_need_left_alignment")
    public final Boolean d;

    @SerializedName("can_be_close")
    public final Boolean e;

    @SerializedName("params")
    public final List<SkyEyeParam> f;

    @SerializedName("buttons")
    public final List<SkyEyeButton> g;

    @SerializedName("option")
    public final SkyEyeOption h;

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
        Boolean bool = this.d;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.e;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        List<SkyEyeParam> list = this.f;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            for (SkyEyeParam skyEyeParam : list) {
                if (skyEyeParam == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    skyEyeParam.writeToParcel(dest, i);
                }
            }
        }
        List<SkyEyeButton> list2 = this.g;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            for (SkyEyeButton skyEyeButton : list2) {
                if (skyEyeButton == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    skyEyeButton.writeToParcel(dest, i);
                }
            }
        }
        SkyEyeOption skyEyeOption = this.h;
        if (skyEyeOption == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            skyEyeOption.writeToParcel(dest, i);
        }
    }

    public final List<SkyEyeButton> LIZ() {
        return this.g;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final Boolean LIZJ() {
        return this.d;
    }

    public final String LIZLLL() {
        return this.a;
    }

    public final SkyEyeOption LJ() {
        return this.h;
    }

    public final List<SkyEyeParam> LJFF() {
        return this.f;
    }

    public final String LJI() {
        return this.b;
    }

    public SkyEyeUiConfig() {
        this(null, null, null, null, null, null, null, null);
    }

    public SkyEyeUiConfig(String str, String str2, String str3, Boolean bool, Boolean bool2, List<SkyEyeParam> list, List<SkyEyeButton> list2, SkyEyeOption skyEyeOption) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bool;
        this.e = bool2;
        this.f = list;
        this.g = list2;
        this.h = skyEyeOption;
    }
}
