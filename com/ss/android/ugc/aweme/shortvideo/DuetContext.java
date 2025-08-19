package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ui.EmbaddedWindowInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DuetContext implements Parcelable {
    public static final Parcelable.Creator<DuetContext> CREATOR = new Parcelable.Creator<DuetContext>() { // from class: X.03Vg
        @Override // android.os.Parcelable.Creator
        public final DuetContext[] newArray(int i) {
            return new DuetContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DuetContext createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Integer numValueOf4;
            boolean z5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(parcel.readParcelable(DuetContext.class.getClassLoader()));
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = parcel.readInt();
            String string7 = parcel.readString();
            int i6 = parcel.readInt();
            Effect effect = (Effect) parcel.readParcelable(DuetContext.class.getClassLoader());
            String string8 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i7 = parcel.readInt();
            String string9 = parcel.readString();
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string12 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolValueOf = Boolean.valueOf(z5);
            }
            return new DuetContext(string, string2, string3, string4, f, f2, z, i, i2, string5, string6, arrayList, z2, i5, string7, i6, effect, string8, z3, z4, i7, string9, numValueOf, string10, string11, numValueOf2, string12, numValueOf3, numValueOf4, boolValueOf);
        }
    };
    public String A;
    public Integer B;
    public Integer C;
    public Boolean D;
    public String a;
    public String b;
    public String c;
    public String d;
    public float e;
    public float f;
    public boolean g;
    public int h;
    public int i;
    public String j;
    public String k;
    public List<EmbaddedWindowInfo> l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f12348m;
    public final int n;
    public String o;
    public int p;
    public final Effect q;
    public String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12349t;
    public int u;
    public String v;
    public Integer w;
    public String x;
    public String y;
    public Integer z;

    public DuetContext() {
        this(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DuetContext)) {
            return false;
        }
        DuetContext duetContext = (DuetContext) obj;
        return Intrinsics.areEqual(this.a, duetContext.a) && Intrinsics.areEqual(this.b, duetContext.b) && Intrinsics.areEqual(this.c, duetContext.c) && Intrinsics.areEqual(this.d, duetContext.d) && Float.compare(this.e, duetContext.e) == 0 && Float.compare(this.f, duetContext.f) == 0 && this.g == duetContext.g && this.h == duetContext.h && this.i == duetContext.i && Intrinsics.areEqual(this.j, duetContext.j) && Intrinsics.areEqual(this.k, duetContext.k) && Intrinsics.areEqual(this.l, duetContext.l) && this.f12348m == duetContext.f12348m && this.n == duetContext.n && Intrinsics.areEqual(this.o, duetContext.o) && this.p == duetContext.p && Intrinsics.areEqual(this.q, duetContext.q) && Intrinsics.areEqual(this.r, duetContext.r) && this.s == duetContext.s && this.f12349t == duetContext.f12349t && this.u == duetContext.u && Intrinsics.areEqual(this.v, duetContext.v) && Intrinsics.areEqual(this.w, duetContext.w) && Intrinsics.areEqual(this.x, duetContext.x) && Intrinsics.areEqual(this.y, duetContext.y) && Intrinsics.areEqual(this.z, duetContext.z) && Intrinsics.areEqual(this.A, duetContext.A) && Intrinsics.areEqual(this.B, duetContext.B) && Intrinsics.areEqual(this.C, duetContext.C) && Intrinsics.areEqual(this.D, duetContext.D);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (((((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Float.floatToIntBits(this.e)) * 31) + Float.floatToIntBits(this.f)) * 31) + (this.g ? 1231 : 1237)) * 31) + this.h) * 31) + this.i) * 31;
        String str5 = this.j;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.k;
        int iHashCode6 = (((((((((((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.l.hashCode()) * 31) + (this.f12348m ? 1231 : 1237)) * 31) + this.n) * 31) + this.o.hashCode()) * 31) + this.p) * 31;
        Effect effect = this.q;
        int iHashCode7 = (iHashCode6 + (effect == null ? 0 : effect.hashCode())) * 31;
        String str7 = this.r;
        int iHashCode8 = (((((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.s ? 1231 : 1237)) * 31) + (this.f12349t ? 1231 : 1237)) * 31) + this.u) * 31;
        String str8 = this.v;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.w;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.x;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.y;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.z;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str11 = this.A;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num3 = this.B;
        int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.C;
        int iHashCode16 = (iHashCode15 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool = this.D;
        return iHashCode16 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "DuetContext(duetFromChallengeName=" + this.a + ", duetFromAwemeId=" + this.b + ", duetVideoPath=" + this.c + ", duetAudioPath=" + this.d + ", veSuggestHumanVolume=" + this.e + ", veSuggestVideoVolume=" + this.f + ", successEnableAEC=" + this.g + ", duetVideoWidth=" + this.h + ", duetVideoHeight=" + this.i + ", duetLayout=" + this.j + ", duetLayoutInfoJson=" + this.k + ", windowInfoList=" + this.l + ", micDefaultState=" + this.f12348m + ", isFromDuetSticker=" + this.n + ", duetLayoutMode=" + this.o + ", layoutDirection=" + this.p + ", defaultDuetLayout=" + this.q + ", duetOriginId=" + this.r + ", isDuetSing=" + this.s + ", isDuetUpload=" + this.f12349t + ", duetUploadType=" + this.u + ", chorusMethod=" + this.v + ", duetGroupDuration=" + this.w + ", duetGroupId=" + this.x + ", duetOrigianlGroupId=" + this.y + ", materialMediaType=" + this.z + ", originDuetResourceUri=" + this.A + ", duetCreateMediaType=" + this.B + ", duetCreateDuration=" + this.C + ", duetDefaultProp=" + this.D + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeFloat(this.e);
        dest.writeFloat(this.f);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeInt(this.h);
        dest.writeInt(this.i);
        dest.writeString(this.j);
        dest.writeString(this.k);
        List<EmbaddedWindowInfo> list = this.l;
        dest.writeInt(list.size());
        Iterator<EmbaddedWindowInfo> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeInt(this.f12348m ? 1 : 0);
        dest.writeInt(this.n);
        dest.writeString(this.o);
        dest.writeInt(this.p);
        dest.writeParcelable(this.q, i);
        dest.writeString(this.r);
        dest.writeInt(this.s ? 1 : 0);
        dest.writeInt(this.f12349t ? 1 : 0);
        dest.writeInt(this.u);
        dest.writeString(this.v);
        Integer num = this.w;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.x);
        dest.writeString(this.y);
        Integer num2 = this.z;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.A);
        Integer num3 = this.B;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.C;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Boolean bool = this.D;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public /* synthetic */ DuetContext(int i) {
        this(null, null, null, null, 1.0f, 1.0f, false, 0, 0, null, null, new ArrayList(), false, 0, "", 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null);
    }

    public DuetContext(String str, String str2, String str3, String str4, float f, float f2, boolean z, int i, int i2, String str5, String str6, List<EmbaddedWindowInfo> windowInfoList, boolean z2, int i3, String duetLayoutMode, int i4, Effect effect, String str7, boolean z3, boolean z4, int i5, String str8, Integer num, String str9, String str10, Integer num2, String str11, Integer num3, Integer num4, Boolean bool) {
        Intrinsics.checkNotNullParameter(windowInfoList, "windowInfoList");
        Intrinsics.checkNotNullParameter(duetLayoutMode, "duetLayoutMode");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = f;
        this.f = f2;
        this.g = z;
        this.h = i;
        this.i = i2;
        this.j = str5;
        this.k = str6;
        this.l = windowInfoList;
        this.f12348m = z2;
        this.n = i3;
        this.o = duetLayoutMode;
        this.p = i4;
        this.q = effect;
        this.r = str7;
        this.s = z3;
        this.f12349t = z4;
        this.u = i5;
        this.v = str8;
        this.w = num;
        this.x = str9;
        this.y = str10;
        this.z = num2;
        this.A = str11;
        this.B = num3;
        this.C = num4;
        this.D = bool;
    }
}
