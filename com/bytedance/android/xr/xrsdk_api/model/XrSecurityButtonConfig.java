package com.bytedance.android.xr.xrsdk_api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xr.xrsdk_api.model.XrSecurityButtonConfig;
import com.bytedance.android.xr.xrsdk_api.model.XrSecurityCheckboxConfig;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class XrSecurityButtonConfig implements Parcelable {
    public static final Parcelable.Creator<XrSecurityButtonConfig> CREATOR = new Parcelable.Creator<XrSecurityButtonConfig>() { // from class: X.0eYr
        @Override // android.os.Parcelable.Creator
        public final XrSecurityButtonConfig[] newArray(int i) {
            return new XrSecurityButtonConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final XrSecurityButtonConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(XrSecurityCheckboxConfig.CREATOR.createFromParcel(parcel));
                }
            }
            return new XrSecurityButtonConfig(numValueOf, string, arrayList);
        }
    };

    @SerializedName("button_type")
    public Integer a;

    @SerializedName("text")
    public String b;

    @SerializedName("checkbox")
    public List<XrSecurityCheckboxConfig> c;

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
        List<XrSecurityCheckboxConfig> list = this.c;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<XrSecurityCheckboxConfig> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final String LIZ() {
        return this.b;
    }

    public XrSecurityButtonConfig() {
        this(null, null, null);
    }

    public XrSecurityButtonConfig(Integer num, String str, List<XrSecurityCheckboxConfig> list) {
        this.a = num;
        this.b = str;
        this.c = list;
    }
}
