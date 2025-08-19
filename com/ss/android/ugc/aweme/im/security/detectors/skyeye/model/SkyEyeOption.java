package com.ss.android.ugc.aweme.im.security.detectors.skyeye.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeOption;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeOptionItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SkyEyeOption implements Parcelable {
    public static final Parcelable.Creator<SkyEyeOption> CREATOR = new Parcelable.Creator<SkyEyeOption>() { // from class: X.0eXe
        @Override // android.os.Parcelable.Creator
        public final SkyEyeOption[] newArray(int i) {
            return new SkyEyeOption[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SkyEyeOption createFromParcel(Parcel parcel) {
            Integer numValueOf;
            SkyEyeOptionItem skyEyeOptionItemCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    if (parcel.readInt() == 0) {
                        skyEyeOptionItemCreateFromParcel = null;
                    } else {
                        skyEyeOptionItemCreateFromParcel = SkyEyeOptionItem.CREATOR.createFromParcel(parcel);
                    }
                    arrayList2.add(skyEyeOptionItemCreateFromParcel);
                }
                arrayList = arrayList2;
            }
            return new SkyEyeOption(numValueOf, arrayList);
        }
    };

    @SerializedName("select_type")
    public final Integer a;

    @SerializedName("items")
    public final List<SkyEyeOptionItem> b;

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
        List<SkyEyeOptionItem> list = this.b;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        for (SkyEyeOptionItem skyEyeOptionItem : list) {
            if (skyEyeOptionItem == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                skyEyeOptionItem.writeToParcel(dest, i);
            }
        }
    }

    public final List<SkyEyeOptionItem> LIZ() {
        return this.b;
    }

    public final Integer LIZIZ() {
        return this.a;
    }

    public SkyEyeOption() {
        this(null, null);
    }

    public SkyEyeOption(Integer num, List<SkyEyeOptionItem> list) {
        this.a = num;
        this.b = list;
    }
}
