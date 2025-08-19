package com.ss.android.ugc.aweme.apibean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.apibean.LunaComplianceInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LunaComplianceInfo implements Parcelable {
    public static final Parcelable.Creator<LunaComplianceInfo> CREATOR = new Parcelable.Creator<LunaComplianceInfo>() { // from class: X.0voD
        @Override // android.os.Parcelable.Creator
        public final LunaComplianceInfo[] newArray(int i) {
            return new LunaComplianceInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LunaComplianceInfo createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new LunaComplianceInfo(string, string2, numValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("AppID")
    public final String a;

    @SerializedName("AppName")
    public final String b;

    @SerializedName("CacheLevel")
    public final Integer c;

    @SerializedName("channel_name")
    public final String d;

    @SerializedName("DeveloperInfo")
    public final String e;

    @SerializedName("DisplayName")
    public final String f;

    @SerializedName("IconURL")
    public final String g;

    @SerializedName("OS")
    public final String h;

    @SerializedName("PrivacyPolicyName")
    public final String i;

    @SerializedName("PrivacyPolicyURL")
    public final String j;

    @SerializedName("PrivilegeListName")
    public final String k;

    @SerializedName("PrivilegeListURL")
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("FeatureDescName")
    public final String f8606m;

    @SerializedName("FeatureDescURL")
    public final String n;

    @SerializedName("TrackShortLink")
    public final String o;

    @SerializedName("Token")
    public final String p;

    @SerializedName("UpdatedTime")
    public final String q;

    @SerializedName("VersionCode")
    public final String r;

    @SerializedName("VersionName")
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("RegistrationInfo")
    public final String f8607t;

    @SerializedName("RegistrationInfoURL")
    public final String u;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LunaComplianceInfo)) {
            return false;
        }
        LunaComplianceInfo lunaComplianceInfo = (LunaComplianceInfo) obj;
        return Intrinsics.areEqual(this.a, lunaComplianceInfo.a) && Intrinsics.areEqual(this.b, lunaComplianceInfo.b) && Intrinsics.areEqual(this.c, lunaComplianceInfo.c) && Intrinsics.areEqual(this.d, lunaComplianceInfo.d) && Intrinsics.areEqual(this.e, lunaComplianceInfo.e) && Intrinsics.areEqual(this.f, lunaComplianceInfo.f) && Intrinsics.areEqual(this.g, lunaComplianceInfo.g) && Intrinsics.areEqual(this.h, lunaComplianceInfo.h) && Intrinsics.areEqual(this.i, lunaComplianceInfo.i) && Intrinsics.areEqual(this.j, lunaComplianceInfo.j) && Intrinsics.areEqual(this.k, lunaComplianceInfo.k) && Intrinsics.areEqual(this.l, lunaComplianceInfo.l) && Intrinsics.areEqual(this.f8606m, lunaComplianceInfo.f8606m) && Intrinsics.areEqual(this.n, lunaComplianceInfo.n) && Intrinsics.areEqual(this.o, lunaComplianceInfo.o) && Intrinsics.areEqual(this.p, lunaComplianceInfo.p) && Intrinsics.areEqual(this.q, lunaComplianceInfo.q) && Intrinsics.areEqual(this.r, lunaComplianceInfo.r) && Intrinsics.areEqual(this.s, lunaComplianceInfo.s) && Intrinsics.areEqual(this.f8607t, lunaComplianceInfo.f8607t) && Intrinsics.areEqual(this.u, lunaComplianceInfo.u);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.i;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.k;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.l;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f8606m;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.n;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.o;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.p;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.q;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.r;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.s;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.f8607t;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.u;
        return iHashCode20 + (str20 != null ? str20.hashCode() : 0);
    }

    public final String toString() {
        return "LunaComplianceInfo(appId=" + this.a + ", appName=" + this.b + ", cacheLevel=" + this.c + ", channelName=" + this.d + ", developerInfo=" + this.e + ", displayName=" + this.f + ", iconURL=" + this.g + ", os=" + this.h + ", privacyPolicyName=" + this.i + ", privacyPolicyURL=" + this.j + ", privilegeListName=" + this.k + ", privilegeListURL=" + this.l + ", featureDescName=" + this.f8606m + ", featureDescURL=" + this.n + ", trackShortLink=" + this.o + ", token=" + this.p + ", updatedTime=" + this.q + ", versionCode=" + this.r + ", versionName=" + this.s + ", registrationInfo=" + this.f8607t + ", registrationInfoURL=" + this.u + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        Integer num = this.c;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeString(this.g);
        dest.writeString(this.h);
        dest.writeString(this.i);
        dest.writeString(this.j);
        dest.writeString(this.k);
        dest.writeString(this.l);
        dest.writeString(this.f8606m);
        dest.writeString(this.n);
        dest.writeString(this.o);
        dest.writeString(this.p);
        dest.writeString(this.q);
        dest.writeString(this.r);
        dest.writeString(this.s);
        dest.writeString(this.f8607t);
        dest.writeString(this.u);
    }

    public final String LIZ() {
        return this.d;
    }

    public final String LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.f;
    }

    public final String LIZLLL() {
        return this.f8606m;
    }

    public final String LJ() {
        return this.n;
    }

    public final String LJFF() {
        return this.g;
    }

    public final String LJI() {
        return this.i;
    }

    public final String LJII() {
        return this.j;
    }

    public final String LJIIIIZZ() {
        return this.k;
    }

    public final String LJIIIZ() {
        return this.l;
    }

    public final String LJIIJ() {
        return this.f8607t;
    }

    public final String LJIIJJI() {
        return this.u;
    }

    public final String LJIIL() {
        return this.r;
    }

    public final String LJIILIIL() {
        return this.s;
    }

    public LunaComplianceInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public LunaComplianceInfo(String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.f8606m = str12;
        this.n = str13;
        this.o = str14;
        this.p = str15;
        this.q = str16;
        this.r = str17;
        this.s = str18;
        this.f8607t = str19;
        this.u = str20;
    }
}
