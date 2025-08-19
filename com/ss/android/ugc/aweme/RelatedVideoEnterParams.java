package com.ss.android.ugc.aweme;

import X.C10D6;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.model.router.DanmakuRelatedParams;
import com.ss.android.ugc.aweme.model.router.LongVideoRelatedParams;
import com.ss.android.ugc.aweme.model.router.MediumVideoRelatedParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoEnterPlayerParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import com.ss.android.ugc.aweme.model.router.TCRInfoParams;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.android.ugc.aweme.utils.TrackerParamsAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelatedVideoEnterParams implements Parcelable, C10D6 {
    public static final Parcelable.Creator<RelatedVideoEnterParams> CREATOR = new Parcelable.Creator<RelatedVideoEnterParams>() { // from class: X.10CW
        @Override // android.os.Parcelable.Creator
        public final RelatedVideoEnterParams[] newArray(int i) {
            return new RelatedVideoEnterParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RelatedVideoEnterParams createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            DanmakuRelatedParams danmakuRelatedParamsCreateFromParcel;
            MediumVideoRelatedParams mediumVideoRelatedParamsCreateFromParcel;
            LongVideoRelatedParams longVideoRelatedParamsCreateFromParcel;
            RelatedVideoExtraParams relatedVideoExtraParamsCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams = (RelatedVideoEnterPlayerParams) parcel.readSerializable();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i2 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            int i4 = parcel.readInt();
            if (parcel.readInt() == 0) {
                danmakuRelatedParamsCreateFromParcel = null;
            } else {
                danmakuRelatedParamsCreateFromParcel = DanmakuRelatedParams.CREATOR.createFromParcel(parcel);
            }
            DanmakuRelatedParams danmakuRelatedParams = danmakuRelatedParamsCreateFromParcel;
            if (parcel.readInt() == 0) {
                mediumVideoRelatedParamsCreateFromParcel = null;
            } else {
                mediumVideoRelatedParamsCreateFromParcel = MediumVideoRelatedParams.CREATOR.createFromParcel(parcel);
            }
            MediumVideoRelatedParams mediumVideoRelatedParams = mediumVideoRelatedParamsCreateFromParcel;
            if (parcel.readInt() == 0) {
                longVideoRelatedParamsCreateFromParcel = null;
            } else {
                longVideoRelatedParamsCreateFromParcel = LongVideoRelatedParams.CREATOR.createFromParcel(parcel);
            }
            LongVideoRelatedParams longVideoRelatedParams = longVideoRelatedParamsCreateFromParcel;
            if (parcel.readInt() == 0) {
                relatedVideoExtraParamsCreateFromParcel = null;
            } else {
                relatedVideoExtraParamsCreateFromParcel = RelatedVideoExtraParams.CREATOR.createFromParcel(parcel);
            }
            return new RelatedVideoEnterParams(string, string2, string3, string4, string5, string6, string7, string8, relatedVideoEnterPlayerParams, string9, string10, i, linkedHashMap, i4, danmakuRelatedParams, mediumVideoRelatedParams, longVideoRelatedParams, relatedVideoExtraParamsCreateFromParcel, (TCRInfoParams) parcel.readParcelable(RelatedVideoEnterParams.class.getClassLoader()), parcel.readString());
        }
    };

    @SerializedName("aweme_id")
    public final String a;

    @SerializedName("album_id")
    public String b;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String c;

    @SerializedName("from_page")
    public final String d;

    @SerializedName("author_sec_uid")
    public String e;

    @SerializedName("previous_page")
    public String f;

    @SerializedName("entrance_aweme_id")
    public String g;

    @SerializedName("landing_tab")
    public String h;

    @SerializedName("related_video_enter_player_params")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public RelatedVideoEnterPlayerParams i;

    @SerializedName("related_video_source")
    public String j;

    @SerializedName("enter_method")
    public String k;

    @SerializedName("enter_page_type")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("tracker_params")
    @JsonAdapter(TrackerParamsAdapter.class)
    public Map<String, String> f8377m;

    @SerializedName("show_order")
    public int n;

    @SerializedName("danmaku_related_params")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public DanmakuRelatedParams o;

    @SerializedName("medium_video_params")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public MediumVideoRelatedParams p;

    @SerializedName("long_video_params")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public LongVideoRelatedParams q;

    @SerializedName("extra_related_params")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public RelatedVideoExtraParams r;

    @SerializedName("tcr_match_info")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public TCRInfoParams s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("innerplay_enter_method")
    public String f8378t;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelatedVideoEnterParams)) {
            return false;
        }
        RelatedVideoEnterParams relatedVideoEnterParams = (RelatedVideoEnterParams) obj;
        return Intrinsics.areEqual(this.a, relatedVideoEnterParams.a) && Intrinsics.areEqual(this.b, relatedVideoEnterParams.b) && Intrinsics.areEqual(this.c, relatedVideoEnterParams.c) && Intrinsics.areEqual(this.d, relatedVideoEnterParams.d) && Intrinsics.areEqual(this.e, relatedVideoEnterParams.e) && Intrinsics.areEqual(this.f, relatedVideoEnterParams.f) && Intrinsics.areEqual(this.g, relatedVideoEnterParams.g) && Intrinsics.areEqual(this.h, relatedVideoEnterParams.h) && Intrinsics.areEqual(this.i, relatedVideoEnterParams.i) && Intrinsics.areEqual(this.j, relatedVideoEnterParams.j) && Intrinsics.areEqual(this.k, relatedVideoEnterParams.k) && this.l == relatedVideoEnterParams.l && Intrinsics.areEqual(this.f8377m, relatedVideoEnterParams.f8377m) && this.n == relatedVideoEnterParams.n && Intrinsics.areEqual(this.o, relatedVideoEnterParams.o) && Intrinsics.areEqual(this.p, relatedVideoEnterParams.p) && Intrinsics.areEqual(this.q, relatedVideoEnterParams.q) && Intrinsics.areEqual(this.r, relatedVideoEnterParams.r) && Intrinsics.areEqual(this.s, relatedVideoEnterParams.s) && Intrinsics.areEqual(this.f8378t, relatedVideoEnterParams.f8378t);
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
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.h;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams = this.i;
        int iHashCode9 = (iHashCode8 + (relatedVideoEnterPlayerParams == null ? 0 : relatedVideoEnterPlayerParams.hashCode())) * 31;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.k;
        int iHashCode11 = (((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.l) * 31;
        Map<String, String> map = this.f8377m;
        int iHashCode12 = (((iHashCode11 + (map == null ? 0 : map.hashCode())) * 31) + this.n) * 31;
        DanmakuRelatedParams danmakuRelatedParams = this.o;
        int iHashCode13 = (iHashCode12 + (danmakuRelatedParams == null ? 0 : danmakuRelatedParams.hashCode())) * 31;
        MediumVideoRelatedParams mediumVideoRelatedParams = this.p;
        int iHashCode14 = (iHashCode13 + (mediumVideoRelatedParams == null ? 0 : mediumVideoRelatedParams.hashCode())) * 31;
        LongVideoRelatedParams longVideoRelatedParams = this.q;
        int iHashCode15 = (iHashCode14 + (longVideoRelatedParams == null ? 0 : longVideoRelatedParams.hashCode())) * 31;
        RelatedVideoExtraParams relatedVideoExtraParams = this.r;
        int iHashCode16 = (iHashCode15 + (relatedVideoExtraParams == null ? 0 : relatedVideoExtraParams.hashCode())) * 31;
        TCRInfoParams tCRInfoParams = this.s;
        int iHashCode17 = (iHashCode16 + (tCRInfoParams == null ? 0 : tCRInfoParams.hashCode())) * 31;
        String str11 = this.f8378t;
        return iHashCode17 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return "RelatedVideoEnterParams(awemeId=" + this.a + ", albumId=" + this.b + ", scene=" + this.c + ", fromPage=" + this.d + ", enterAuthorSecUid=" + this.e + ", previousPage=" + this.f + ", entranceAwemeId=" + this.g + ", landingTab=" + this.h + ", enterPlayerParams=" + this.i + ", relatedAwemeSource=" + this.j + ", enterMethod=" + this.k + ", enterPageType=" + this.l + ", trackerParamsMap=" + this.f8377m + ", showOrder=" + this.n + ", danmakuRelatedParams=" + this.o + ", mediumVideoRelatedParams=" + this.p + ", longVideoRelatedParams=" + this.q + ", extraParams=" + this.r + ", tcrMatchInfo=" + this.s + ", innerEnterMethod=" + this.f8378t + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeString(this.g);
        dest.writeString(this.h);
        dest.writeSerializable(this.i);
        dest.writeString(this.j);
        dest.writeString(this.k);
        dest.writeInt(this.l);
        Map<String, String> map = this.f8377m;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeInt(this.n);
        DanmakuRelatedParams danmakuRelatedParams = this.o;
        if (danmakuRelatedParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            danmakuRelatedParams.writeToParcel(dest, i);
        }
        MediumVideoRelatedParams mediumVideoRelatedParams = this.p;
        if (mediumVideoRelatedParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mediumVideoRelatedParams.writeToParcel(dest, i);
        }
        LongVideoRelatedParams longVideoRelatedParams = this.q;
        if (longVideoRelatedParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            longVideoRelatedParams.writeToParcel(dest, i);
        }
        RelatedVideoExtraParams relatedVideoExtraParams = this.r;
        if (relatedVideoExtraParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            relatedVideoExtraParams.writeToParcel(dest, i);
        }
        dest.writeParcelable(this.s, i);
        dest.writeString(this.f8378t);
    }

    public final String LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.k;
    }

    public final RelatedVideoEnterPlayerParams LIZJ() {
        return this.i;
    }

    public final RelatedVideoExtraParams LIZLLL() {
        return this.r;
    }

    public final String LJ() {
        return this.d;
    }

    public final LongVideoRelatedParams LJFF() {
        return this.q;
    }

    public final MediumVideoRelatedParams LJI() {
        return this.p;
    }

    public final String LJII() {
        return this.f;
    }

    public final String LJIIIIZZ() {
        return this.c;
    }

    public final String getAwemeId() {
        return this.a;
    }

    public final void LJIIZILJ() {
        this.f = "lvideo_page";
    }

    public final void LJIJ() {
        this.j = "0";
    }

    public RelatedVideoEnterParams() {
        this(null, null, null, "", "", "", "", "related", null, "0", null, 65, null, -1, null, null, null, new RelatedVideoExtraParams(), null, null);
    }

    public final void LJIIIZ(String str) {
        this.b = str;
    }

    public final void LJIIJ(DanmakuRelatedParams danmakuRelatedParams) {
        this.o = danmakuRelatedParams;
    }

    public final void LJIIJJI(String str) {
        this.e = str;
    }

    public final void LJIIL(String str) {
        this.k = str;
    }

    public final void LJIILIIL(RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams) {
        this.i = relatedVideoEnterPlayerParams;
    }

    public final void LJIILJJIL(String str) {
        this.g = str;
    }

    public final void LJIILL(String str) {
        this.h = str;
    }

    public final void LJIILLIIL(LongVideoRelatedParams longVideoRelatedParams) {
        this.q = longVideoRelatedParams;
    }

    public final void LJIJI(Map<String, String> map) {
        this.f8377m = map;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Java文件使用")
    public RelatedVideoEnterParams(String str, String str2, String fromPage) {
        this(str, null, str2, fromPage, "", "", "", "related", null, "0", null, 65, null, -1, null, null, null, new RelatedVideoExtraParams(), null, null);
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
    }

    public RelatedVideoEnterParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams, String str9, String str10, int i, Map<String, String> map, int i2, DanmakuRelatedParams danmakuRelatedParams, MediumVideoRelatedParams mediumVideoRelatedParams, LongVideoRelatedParams longVideoRelatedParams, RelatedVideoExtraParams relatedVideoExtraParams, TCRInfoParams tCRInfoParams, String str11) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = relatedVideoEnterPlayerParams;
        this.j = str9;
        this.k = str10;
        this.l = i;
        this.f8377m = map;
        this.n = i2;
        this.o = danmakuRelatedParams;
        this.p = mediumVideoRelatedParams;
        this.q = longVideoRelatedParams;
        this.r = relatedVideoExtraParams;
        this.s = tCRInfoParams;
        this.f8378t = str11;
    }
}
