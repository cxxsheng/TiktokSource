package com.ss.android.ugc.aweme.shortvideo.cocreate.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSettingDataStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoSettingDataStruct implements Parcelable {
    public static final Parcelable.Creator<CoSettingDataStruct> CREATOR = new Parcelable.Creator<CoSettingDataStruct>() { // from class: X.0Gna
        @Override // android.os.Parcelable.Creator
        public final CoSettingDataStruct[] newArray(int i) {
            return new CoSettingDataStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoSettingDataStruct createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            CoCreatorRoleStruct coCreatorRoleStructCreateFromParcel;
            ArrayList arrayList2;
            CoCreatorRoleStruct coCreatorRoleStructCreateFromParcel2;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i4 = parcel.readInt();
                arrayList = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    if (parcel.readInt() == 0) {
                        coCreatorRoleStructCreateFromParcel = null;
                    } else {
                        coCreatorRoleStructCreateFromParcel = CoCreatorRoleStruct.CREATOR.createFromParcel(parcel);
                    }
                    arrayList.add(coCreatorRoleStructCreateFromParcel);
                }
            }
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i8 = parcel.readInt();
                arrayList2 = new ArrayList(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    if (parcel.readInt() == 0) {
                        coCreatorRoleStructCreateFromParcel2 = null;
                    } else {
                        coCreatorRoleStructCreateFromParcel2 = CoCreatorRoleStruct.CREATOR.createFromParcel(parcel);
                    }
                    arrayList2.add(coCreatorRoleStructCreateFromParcel2);
                }
            }
            String string = parcel.readString();
            int i10 = parcel.readInt();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new CoSettingDataStruct(i, i2, i3, arrayList, i6, i7, arrayList2, string, i10, string2, numValueOf, numValueOf2, parcel.readString());
        }
    };

    @SerializedName("entry_status")
    public int a;

    @SerializedName("cert_status")
    public int b;

    @SerializedName("max_role_num")
    public int c;

    @SerializedName("roles")
    public List<CoCreatorRoleStruct> d;

    @SerializedName("album_entry_status")
    public int e;

    @SerializedName("album_cert_status")
    public int f;

    @SerializedName("album_roles")
    public List<CoCreatorRoleStruct> g;

    @SerializedName("restriction_msg")
    public String h;

    @SerializedName("external_contribute_status")
    public int i;

    @SerializedName("external_restriction_msg")
    public String j;

    @SerializedName("co_publish_times")
    public Integer k;

    @SerializedName("total_co_publish_times")
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("without_permission_reason")
    public String f12373m;

    public final void LJIILIIL() {
        this.c = 5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoSettingDataStruct)) {
            return false;
        }
        CoSettingDataStruct coSettingDataStruct = (CoSettingDataStruct) obj;
        return this.a == coSettingDataStruct.a && this.b == coSettingDataStruct.b && this.c == coSettingDataStruct.c && Intrinsics.areEqual(this.d, coSettingDataStruct.d) && this.e == coSettingDataStruct.e && this.f == coSettingDataStruct.f && Intrinsics.areEqual(this.g, coSettingDataStruct.g) && Intrinsics.areEqual(this.h, coSettingDataStruct.h) && this.i == coSettingDataStruct.i && Intrinsics.areEqual(this.j, coSettingDataStruct.j) && Intrinsics.areEqual(this.k, coSettingDataStruct.k) && Intrinsics.areEqual(this.l, coSettingDataStruct.l) && Intrinsics.areEqual(this.f12373m, coSettingDataStruct.f12373m);
    }

    public final int hashCode() {
        int i = ((((this.a * 31) + this.b) * 31) + this.c) * 31;
        List<CoCreatorRoleStruct> list = this.d;
        int iHashCode = (((((i + (list == null ? 0 : list.hashCode())) * 31) + this.e) * 31) + this.f) * 31;
        List<CoCreatorRoleStruct> list2 = this.g;
        int iHashCode2 = (((((((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + this.h.hashCode()) * 31) + this.i) * 31) + this.j.hashCode()) * 31;
        Integer num = this.k;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.l;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f12373m;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "CoSettingDataStruct(entryStatus=" + this.a + ", certStatus=" + this.b + ", maxCreatorNum=" + this.c + ", roles=" + this.d + ", albumEntryStatus=" + this.e + ", albumCertStatus=" + this.f + ", albumRoles=" + this.g + ", restrictionMsg=" + this.h + ", externalContributeStatus=" + this.i + ", externalRestrictionMsg=" + this.j + ", publishLeftTimes=" + this.k + ", totalCoPublishTimes=" + this.l + ", withoutPermissionReason=" + this.f12373m + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        List<CoCreatorRoleStruct> list = this.d;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            for (CoCreatorRoleStruct coCreatorRoleStruct : list) {
                if (coCreatorRoleStruct == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    coCreatorRoleStruct.writeToParcel(dest, i);
                }
            }
        }
        dest.writeInt(this.e);
        dest.writeInt(this.f);
        List<CoCreatorRoleStruct> list2 = this.g;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            for (CoCreatorRoleStruct coCreatorRoleStruct2 : list2) {
                if (coCreatorRoleStruct2 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    coCreatorRoleStruct2.writeToParcel(dest, i);
                }
            }
        }
        dest.writeString(this.h);
        dest.writeInt(this.i);
        dest.writeString(this.j);
        Integer num = this.k;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.l;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.f12373m);
    }

    public final int LIZ() {
        return this.f;
    }

    public final int LIZIZ() {
        return this.e;
    }

    public final List<CoCreatorRoleStruct> LIZJ() {
        return this.g;
    }

    public final int LIZLLL() {
        return this.b;
    }

    public final int LJ() {
        return this.a;
    }

    public final int LJFF() {
        return this.i;
    }

    public final String LJI() {
        return this.j;
    }

    public final int LJII() {
        return this.c;
    }

    public final Integer LJIIIIZZ() {
        return this.k;
    }

    public final String LJIIIZ() {
        return this.h;
    }

    public final List<CoCreatorRoleStruct> LJIIJ() {
        return this.d;
    }

    public final Integer LJIIJJI() {
        return this.l;
    }

    public final String LJIIL() {
        return this.f12373m;
    }

    public CoSettingDataStruct() {
        this(0, 0, 0, null, 0, 0, null, "", 0, "", null, null, null);
    }

    public CoSettingDataStruct(int i, int i2, int i3, List<CoCreatorRoleStruct> list, int i4, int i5, List<CoCreatorRoleStruct> list2, String restrictionMsg, int i6, String externalRestrictionMsg, Integer num, Integer num2, String str) {
        Intrinsics.checkNotNullParameter(restrictionMsg, "restrictionMsg");
        Intrinsics.checkNotNullParameter(externalRestrictionMsg, "externalRestrictionMsg");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = list;
        this.e = i4;
        this.f = i5;
        this.g = list2;
        this.h = restrictionMsg;
        this.i = i6;
        this.j = externalRestrictionMsg;
        this.k = num;
        this.l = num2;
        this.f12373m = str;
    }
}
