package com.ss.android.ugc.aweme.im.security.detectors.skyeye.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeUiConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SkyEyeContentConfig implements Parcelable {
    public static final Parcelable.Creator<SkyEyeContentConfig> CREATOR = new Parcelable.Creator<SkyEyeContentConfig>() { // from class: X.0zyZ
        @Override // android.os.Parcelable.Creator
        public final SkyEyeContentConfig[] newArray(int i) {
            return new SkyEyeContentConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SkyEyeContentConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Integer numValueOf2;
            SkyEyeUiConfig skyEyeUiConfigCreateFromParcel;
            SkyEyeContentConfig skyEyeContentConfigCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                skyEyeUiConfigCreateFromParcel = null;
            } else {
                skyEyeUiConfigCreateFromParcel = SkyEyeUiConfig.CREATOR.createFromParcel(parcel);
            }
            SkyEyeUiConfig skyEyeUiConfig = skyEyeUiConfigCreateFromParcel;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    if (parcel.readInt() == 0) {
                        skyEyeContentConfigCreateFromParcel = null;
                    } else {
                        skyEyeContentConfigCreateFromParcel = SkyEyeContentConfig.CREATOR.createFromParcel(parcel);
                    }
                    arrayList2.add(skyEyeContentConfigCreateFromParcel);
                }
                arrayList = arrayList2;
            }
            return new SkyEyeContentConfig(numValueOf, numValueOf2, skyEyeUiConfig, arrayList);
        }
    };

    @SerializedName("id")
    public final Integer a;

    @SerializedName("ui_type")
    public final Integer b;

    @SerializedName("ui_config")
    public final SkyEyeUiConfig c;

    @SerializedName("next_configs")
    public final List<SkyEyeContentConfig> d;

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
        Integer num2 = this.b;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        SkyEyeUiConfig skyEyeUiConfig = this.c;
        if (skyEyeUiConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            skyEyeUiConfig.writeToParcel(dest, i);
        }
        List<SkyEyeContentConfig> list = this.d;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        for (SkyEyeContentConfig skyEyeContentConfig : list) {
            if (skyEyeContentConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                skyEyeContentConfig.writeToParcel(dest, i);
            }
        }
    }

    public final Integer LIZ() {
        return this.a;
    }

    public final List<SkyEyeContentConfig> LIZIZ() {
        return this.d;
    }

    public final SkyEyeUiConfig LIZJ() {
        return this.c;
    }

    public final Integer LIZLLL() {
        return this.b;
    }

    public SkyEyeContentConfig() {
        this(null, null, null, null);
    }

    public SkyEyeContentConfig(Integer num, Integer num2, SkyEyeUiConfig skyEyeUiConfig, List<SkyEyeContentConfig> list) {
        this.a = num;
        this.b = num2;
        this.c = skyEyeUiConfig;
        this.d = list;
    }
}
