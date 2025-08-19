package com.bytedance.android.xr.xrsdk_api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xr.xrsdk_api.model.XrSecurityButtonConfig;
import com.bytedance.android.xr.xrsdk_api.model.XrSecurityConfigParam;
import com.bytedance.android.xr.xrsdk_api.model.XrSecurityInterventionConfig;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class XrSecurityInterventionConfig implements Parcelable {
    public static final Parcelable.Creator<XrSecurityInterventionConfig> CREATOR = new Parcelable.Creator<XrSecurityInterventionConfig>() { // from class: X.0eYs
        @Override // android.os.Parcelable.Creator
        public final XrSecurityInterventionConfig[] newArray(int i) {
            return new XrSecurityInterventionConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final XrSecurityInterventionConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList arrayList3 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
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
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(XrSecurityConfigParam.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(XrSecurityButtonConfig.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i5 = parcel.readInt();
                arrayList3 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList3.add(XrSecurityInterventionConfig.CREATOR.createFromParcel(parcel));
                }
            }
            return new XrSecurityInterventionConfig(string, string2, numValueOf, boolValueOf, string3, string4, numValueOf2, numValueOf3, arrayList, arrayList2, arrayList3);
        }
    };

    @SerializedName("head_image_url")
    public String a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("toast_id")
    public Integer c;

    @SerializedName("has_picture")
    public Boolean d;

    @SerializedName("text")
    public String e;

    @SerializedName("note_text")
    public String f;

    @SerializedName("notice_type")
    public Integer g;

    @SerializedName("wait_time")
    public Integer h;

    @SerializedName("params")
    public List<XrSecurityConfigParam> i;

    @SerializedName("buttons")
    public List<XrSecurityButtonConfig> j;

    @SerializedName("toast_list")
    public List<XrSecurityInterventionConfig> k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        Integer num = this.c;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.d;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.e);
        dest.writeString(this.f);
        Integer num2 = this.g;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.h;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        List<XrSecurityConfigParam> list = this.i;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<XrSecurityConfigParam> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        List<XrSecurityButtonConfig> list2 = this.j;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<XrSecurityButtonConfig> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i);
            }
        }
        List<XrSecurityInterventionConfig> list3 = this.k;
        if (list3 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list3.size());
        Iterator<XrSecurityInterventionConfig> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, i);
        }
    }

    public final List<XrSecurityButtonConfig> LIZ() {
        return this.j;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final List<XrSecurityConfigParam> LIZJ() {
        return this.i;
    }

    public final String LIZLLL() {
        return this.e;
    }

    public final String LJ() {
        return this.b;
    }

    public XrSecurityInterventionConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public XrSecurityInterventionConfig(String str, String str2, Integer num, Boolean bool, String str3, String str4, Integer num2, Integer num3, List<XrSecurityConfigParam> list, List<XrSecurityButtonConfig> list2, List<XrSecurityInterventionConfig> list3) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = bool;
        this.e = str3;
        this.f = str4;
        this.g = num2;
        this.h = num3;
        this.i = list;
        this.j = list2;
        this.k = list3;
    }
}
