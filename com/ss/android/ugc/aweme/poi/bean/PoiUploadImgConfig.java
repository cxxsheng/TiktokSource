package com.ss.android.ugc.aweme.poi.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PoiUploadImgConfig implements Parcelable {
    public static final Parcelable.Creator<PoiUploadImgConfig> CREATOR = new C445510HSg(PoiUploadImgConfig.class);

    @SerializedName("reward_tip")
    public final String a;

    @SerializedName("reward_icon")
    public final String b;

    @SerializedName("sub_title")
    public final String c;

    @SerializedName("example_text")
    public final String d;

    @SerializedName("example_url")
    public final String e;

    @SerializedName("rule_description")
    public final String f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiUploadImgConfig)) {
            return false;
        }
        PoiUploadImgConfig poiUploadImgConfig = (PoiUploadImgConfig) obj;
        return Intrinsics.areEqual(this.a, poiUploadImgConfig.a) && Intrinsics.areEqual(this.b, poiUploadImgConfig.b) && Intrinsics.areEqual(this.c, poiUploadImgConfig.c) && Intrinsics.areEqual(this.d, poiUploadImgConfig.d) && Intrinsics.areEqual(this.e, poiUploadImgConfig.e) && Intrinsics.areEqual(this.f, poiUploadImgConfig.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUploadImgConfig(rewardTip=");
        sb.append(this.a);
        sb.append(", rewardIcon=");
        sb.append(this.b);
        sb.append(", subTitle=");
        sb.append(this.c);
        sb.append(", exampleText=");
        sb.append(this.d);
        sb.append(", exampleUrl=");
        sb.append(this.e);
        sb.append(", ruleDescription=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
    }

    public final String LIZ() {
        return this.d;
    }

    public final String LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final String LIZLLL() {
        return this.a;
    }

    public final String LJ() {
        return this.f;
    }

    public final String LJFF() {
        return this.c;
    }

    public PoiUploadImgConfig() {
        this(null, null, null, null, null, null);
    }

    public PoiUploadImgConfig(Parcel parcel) {
        this(null, null, null, null, null, null);
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
    }

    public PoiUploadImgConfig(String str, String str2, String str3, String str4, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
    }
}
