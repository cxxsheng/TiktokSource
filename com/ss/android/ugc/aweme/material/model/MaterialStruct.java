package com.ss.android.ugc.aweme.material.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MaterialStruct implements Parcelable {
    public static final Parcelable.Creator<MaterialStruct> CREATOR = new Parcelable.Creator<MaterialStruct>() { // from class: X.0FvD
        @Override // android.os.Parcelable.Creator
        public final MaterialStruct[] newArray(int i) {
            return new MaterialStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MaterialStruct createFromParcel(Parcel parcel) {
            Long lValueOf;
            Long lValueOf2;
            Long lValueOf3;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Long lValueOf4 = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            Video video = (Video) parcel.readSerializable();
            String string2 = parcel.readString();
            User user = (User) parcel.readSerializable();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf3 = null;
            } else {
                lValueOf3 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                lValueOf4 = Long.valueOf(parcel.readLong());
            }
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new MaterialStruct(string, lValueOf, lValueOf2, video, string2, user, string3, lValueOf3, lValueOf4, i, z, parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("material_id")
    public final String a;

    @SerializedName("material_count")
    public final Long b;

    @SerializedName("usage_amount")
    public final Long c;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Video d;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String e;

    @SerializedName("author")
    public final User f;

    @SerializedName("desc")
    public final String g;

    @SerializedName("material_type")
    public Long h;

    @SerializedName("template_type")
    public Long i;
    public int j;

    @SerializedName("is_collected")
    public boolean k;

    @SerializedName("free_paid_template")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("paid_template_tips")
    public String f11187m;

    @SerializedName("paid_template_tips_style")
    public String n;

    @SerializedName("server_jump_lv_schema")
    public final String o;

    @SerializedName("download_url")
    public final String p;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialStruct)) {
            return false;
        }
        MaterialStruct materialStruct = (MaterialStruct) obj;
        return Intrinsics.areEqual(this.a, materialStruct.a) && Intrinsics.areEqual(this.b, materialStruct.b) && Intrinsics.areEqual(this.c, materialStruct.c) && Intrinsics.areEqual(this.d, materialStruct.d) && Intrinsics.areEqual(this.e, materialStruct.e) && Intrinsics.areEqual(this.f, materialStruct.f) && Intrinsics.areEqual(this.g, materialStruct.g) && Intrinsics.areEqual(this.h, materialStruct.h) && Intrinsics.areEqual(this.i, materialStruct.i) && this.j == materialStruct.j && this.k == materialStruct.k && this.l == materialStruct.l && Intrinsics.areEqual(this.f11187m, materialStruct.f11187m) && Intrinsics.areEqual(this.n, materialStruct.n) && Intrinsics.areEqual(this.o, materialStruct.o) && Intrinsics.areEqual(this.p, materialStruct.p);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Video video = this.d;
        int iHashCode4 = (iHashCode3 + (video == null ? 0 : video.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        User user = this.f;
        int iHashCode6 = (iHashCode5 + (user == null ? 0 : user.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.h;
        int iHashCode8 = (iHashCode7 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.i;
        int iHashCode9 = (((((((iHashCode8 + (l4 == null ? 0 : l4.hashCode())) * 31) + this.j) * 31) + (this.k ? 1231 : 1237)) * 31) + this.l) * 31;
        String str4 = this.f11187m;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.p;
        return iHashCode12 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "MaterialStruct(materialId=" + this.a + ", materialCount=" + this.b + ", usageAmount=" + this.c + ", video=" + this.d + ", title=" + this.e + ", author=" + this.f + ", desc=" + this.g + ", materialType=" + this.h + ", templateType=" + this.i + ", inSearch=" + this.j + ", isCollect=" + this.k + ", freePaidTemplate=" + this.l + ", paidTemplateTips=" + this.f11187m + ", paidTemplateTipsColor=" + this.n + ", serverJumpLvSchema=" + this.o + ", downloadUrl=" + this.p + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        Long l = this.b;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.c;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeSerializable(this.d);
        dest.writeString(this.e);
        dest.writeSerializable(this.f);
        dest.writeString(this.g);
        Long l3 = this.h;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
        Long l4 = this.i;
        if (l4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l4.longValue());
        }
        dest.writeInt(this.j);
        dest.writeInt(this.k ? 1 : 0);
        dest.writeInt(this.l);
        dest.writeString(this.f11187m);
        dest.writeString(this.n);
        dest.writeString(this.o);
        dest.writeString(this.p);
    }

    public final User LIZ() {
        return this.f;
    }

    public final String LIZIZ() {
        return this.g;
    }

    public final String LIZJ() {
        return this.p;
    }

    public final int LIZLLL() {
        return this.l;
    }

    public final Long LJ() {
        return this.b;
    }

    public final String LJFF() {
        return this.a;
    }

    public final Long LJI() {
        return this.h;
    }

    public final String LJII() {
        return this.f11187m;
    }

    public final String LJIIIIZZ() {
        return this.n;
    }

    public final String LJIIIZ() {
        return this.o;
    }

    public final Long LJIIJ() {
        return this.i;
    }

    public final String LJIIJJI() {
        return this.e;
    }

    public final Long LJIIL() {
        return this.c;
    }

    public final Video LJIILIIL() {
        return this.d;
    }

    public final boolean LJIILJJIL() {
        return this.k;
    }

    public MaterialStruct() {
        this(null, null, null, null, null, null, null, null, null, 0, false, -1, null, null, null, null);
    }

    public final void LJIILL(boolean z) {
        this.k = z;
    }

    public final void LJIILLIIL(Long l) {
        this.h = l;
    }

    public final void LJIIZILJ(Long l) {
        this.i = l;
    }

    public MaterialStruct(String str, Long l, Long l2, Video video, String str2, User user, String str3, Long l3, Long l4, int i, boolean z, int i2, String str4, String str5, String str6, String str7) {
        this.a = str;
        this.b = l;
        this.c = l2;
        this.d = video;
        this.e = str2;
        this.f = user;
        this.g = str3;
        this.h = l3;
        this.i = l4;
        this.j = i;
        this.k = z;
        this.l = i2;
        this.f11187m = str4;
        this.n = str5;
        this.o = str6;
        this.p = str7;
    }
}
