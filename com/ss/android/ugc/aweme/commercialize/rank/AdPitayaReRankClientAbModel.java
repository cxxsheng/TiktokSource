package com.ss.android.ugc.aweme.commercialize.rank;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.rank.api.feed.AsyncRequestSimilarAdParams;
import com.ss.android.ugc.aweme.rank.api.feed.FeedAsyncFetchConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AdPitayaReRankClientAbModel implements Parcelable {
    public static final Parcelable.Creator<AdPitayaReRankClientAbModel> CREATOR = new C445510HSg(AdPitayaReRankClientAbModel.class);
    public static final AdPitayaReRankClientAbModel H = new AdPitayaReRankClientAbModel(false, false, false, "Awemedemo_adjustawemelist", true, 60, 5.0f, false, false, false, false, false, false, false, true, new JsonObject(), false, true, false, 2, false, true, false, 12, CollectionsKt__CollectionsKt.emptyList(), false, false, new FeedAsyncFetchConfig(false, 10, 10, 30, 3, 10, 3, false, false, new AsyncRequestSimilarAdParams(0, -1, 3, 2, false, 512000, 1), false, 819200, false, false), "", 30, 30, false, false);

    @SerializedName("enable_serial_thread")
    public final boolean A;

    @SerializedName("async_request_ad_params")
    public final FeedAsyncFetchConfig B;

    @SerializedName("un_sampling_event_name")
    public final String C;

    @SerializedName("new_cache_max_count")
    public final int D;

    @SerializedName("new_cache_expire_time")
    public final int E;

    @SerializedName("enable_insert_hide_second_version")
    public final boolean F;

    @SerializedName("enable_group_trace_alog")
    public final boolean G;

    @SerializedName("enable_pitaya_re_rank")
    public final boolean a;

    @SerializedName("enable_client_ai_replace_hide")
    public final boolean b;

    @SerializedName("enable_pitaya_re_rank_fake")
    public final boolean c;

    @SerializedName("business_name")
    public final String d;

    @SerializedName("check_before_run")
    public final boolean e;

    @SerializedName("run_period")
    public final long f;

    @SerializedName("min_run_interval")
    public final float g;

    @SerializedName("enable_report_list")
    public final boolean h;

    @SerializedName("enable_selected_pipeline")
    public final boolean i;

    @SerializedName("enable_complete_pipeline")
    public final boolean j;

    @SerializedName("enable_load_more_pipeline")
    public final boolean k;

    @SerializedName("enable_timer")
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("enable_report_func")
    public final boolean f9202m;

    @SerializedName("enable_report_error_only")
    public final boolean n;

    @SerializedName("enable_report_all")
    public final boolean o;

    @SerializedName("pitaya_re_rank_ab_params")
    public final JsonObject p;

    @SerializedName("enable_static_template")
    public final boolean q;

    @SerializedName("enable_report_live_gap")
    public final boolean r;

    @SerializedName("enable_report_live_gap_success")
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("min_live_gap_count")
    public final int f9203t;

    @SerializedName("enable_collect_hided_live")
    public final boolean u;

    @SerializedName("enable_duplication")
    public final boolean v;

    @SerializedName("enable_change_next_aweme")
    public final boolean w;

    @SerializedName("observe_aweme_limit")
    public final int x;

    @SerializedName("context_target_business_versions")
    public final List<Integer> y;

    @SerializedName("unable_observe_change_next")
    public final boolean z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdPitayaReRankClientAbModel)) {
            return false;
        }
        AdPitayaReRankClientAbModel adPitayaReRankClientAbModel = (AdPitayaReRankClientAbModel) obj;
        return this.a == adPitayaReRankClientAbModel.a && this.b == adPitayaReRankClientAbModel.b && this.c == adPitayaReRankClientAbModel.c && Intrinsics.areEqual(this.d, adPitayaReRankClientAbModel.d) && this.e == adPitayaReRankClientAbModel.e && this.f == adPitayaReRankClientAbModel.f && Float.compare(this.g, adPitayaReRankClientAbModel.g) == 0 && this.h == adPitayaReRankClientAbModel.h && this.i == adPitayaReRankClientAbModel.i && this.j == adPitayaReRankClientAbModel.j && this.k == adPitayaReRankClientAbModel.k && this.l == adPitayaReRankClientAbModel.l && this.f9202m == adPitayaReRankClientAbModel.f9202m && this.n == adPitayaReRankClientAbModel.n && this.o == adPitayaReRankClientAbModel.o && Intrinsics.areEqual(this.p, adPitayaReRankClientAbModel.p) && this.q == adPitayaReRankClientAbModel.q && this.r == adPitayaReRankClientAbModel.r && this.s == adPitayaReRankClientAbModel.s && this.f9203t == adPitayaReRankClientAbModel.f9203t && this.u == adPitayaReRankClientAbModel.u && this.v == adPitayaReRankClientAbModel.v && this.w == adPitayaReRankClientAbModel.w && this.x == adPitayaReRankClientAbModel.x && Intrinsics.areEqual(this.y, adPitayaReRankClientAbModel.y) && this.z == adPitayaReRankClientAbModel.z && this.A == adPitayaReRankClientAbModel.A && Intrinsics.areEqual(this.B, adPitayaReRankClientAbModel.B) && Intrinsics.areEqual(this.C, adPitayaReRankClientAbModel.C) && this.D == adPitayaReRankClientAbModel.D && this.E == adPitayaReRankClientAbModel.E && this.F == adPitayaReRankClientAbModel.F && this.G == adPitayaReRankClientAbModel.G;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a ? 1231 : 1237) * 31) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d.hashCode()) * 31;
        int i = this.e ? 1231 : 1237;
        long j = this.f;
        int iFloatToIntBits = (((((((((((((((((((((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.g)) * 31) + (this.h ? 1231 : 1237)) * 31) + (this.i ? 1231 : 1237)) * 31) + (this.j ? 1231 : 1237)) * 31) + (this.k ? 1231 : 1237)) * 31) + (this.l ? 1231 : 1237)) * 31) + (this.f9202m ? 1231 : 1237)) * 31) + (this.n ? 1231 : 1237)) * 31) + (this.o ? 1231 : 1237)) * 31;
        JsonObject jsonObject = this.p;
        return ((((((((((((((((((((((((((((((((((iFloatToIntBits + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31) + (this.q ? 1231 : 1237)) * 31) + (this.r ? 1231 : 1237)) * 31) + (this.s ? 1231 : 1237)) * 31) + this.f9203t) * 31) + (this.u ? 1231 : 1237)) * 31) + (this.v ? 1231 : 1237)) * 31) + (this.w ? 1231 : 1237)) * 31) + this.x) * 31) + this.y.hashCode()) * 31) + (this.z ? 1231 : 1237)) * 31) + (this.A ? 1231 : 1237)) * 31) + this.B.hashCode()) * 31) + this.C.hashCode()) * 31) + this.D) * 31) + this.E) * 31) + (this.F ? 1231 : 1237)) * 31) + (this.G ? 1231 : 1237);
    }

    public final String toString() {
        return "AdPitayaReRankClientAbModel(enablePitayaReRank=" + this.a + ", enablePitayaReplaceHide=" + this.b + ", enablePitayaReRankFake=" + this.c + ", packageName=" + this.d + ", checkBeforeRun=" + this.e + ", runPeriod=" + this.f + ", minRunInterval=" + this.g + ", enableReportList=" + this.h + ", enableSelectedPipeline=" + this.i + ", enableCompletePipeline=" + this.j + ", enableLoadMorePipeline=" + this.k + ", enableTimer=" + this.l + ", enableReportFunc=" + this.f9202m + ", enableReportErrorOnly=" + this.n + ", enableReportAll=" + this.o + ", pitayaReRankAbParams=" + this.p + ", enableStaticParamTemplate=" + this.q + ", reportLiveGapEnable=" + this.r + ", reportLiveGapSuccessEnable=" + this.s + ", minLiveGapCount=" + this.f9203t + ", enableCollectHidedLive=" + this.u + ", enableDuplicate=" + this.v + ", enableChangeNextAweme=" + this.w + ", observerAwemeLimit=" + this.x + ", contextTargetBusinessVersions=" + this.y + ", unableObserverChangeNext=" + this.z + ", enableSerialThread=" + this.A + ", asyncRequestAdParams=" + this.B + ", unSamplingEventName=" + this.C + ", newCacheMaxCount=" + this.D + ", newCacheExpireTime=" + this.E + ", enableInsertHideSecondVersion=" + this.F + ", enableGroupTraceALog=" + this.G + ')';
    }

    public final FeedAsyncFetchConfig LIZ() {
        return this.B;
    }

    public final boolean LIZIZ() {
        return this.e;
    }

    public final List<Integer> LIZJ() {
        return this.y;
    }

    public final boolean LIZLLL() {
        return this.w;
    }

    public final boolean LJ() {
        return this.u;
    }

    public final boolean LJFF() {
        return this.j;
    }

    public final boolean LJI() {
        return this.v;
    }

    public final boolean LJII() {
        return this.G;
    }

    public final boolean LJIIIIZZ() {
        return this.F;
    }

    public final boolean LJIIIZ() {
        return this.k;
    }

    public final boolean LJIIJ() {
        return this.a;
    }

    public final boolean LJIIJJI() {
        return this.c;
    }

    public final boolean LJIIL() {
        return this.b;
    }

    public final boolean LJIILIIL() {
        return this.o;
    }

    public final boolean LJIILJJIL() {
        return this.n;
    }

    public final boolean LJIILL() {
        return this.f9202m;
    }

    public final boolean LJIILLIIL() {
        return this.h;
    }

    public final boolean LJIIZILJ() {
        return this.i;
    }

    public final boolean LJIJ() {
        return this.A;
    }

    public final boolean LJIJI() {
        return this.q;
    }

    public final boolean LJIJJ() {
        return this.l;
    }

    public final int LJIJJLI() {
        return this.f9203t;
    }

    public final float LJIL() {
        return this.g;
    }

    public final int LJJ() {
        return this.E;
    }

    public final int LJJI() {
        return this.D;
    }

    public final int LJJIFFI() {
        return this.x;
    }

    public final String LJJII() {
        return this.d;
    }

    public final JsonObject LJJIII() {
        return this.p;
    }

    public final boolean LJJIIJ() {
        return this.r;
    }

    public final boolean LJJIIJZLJL() {
        return this.s;
    }

    public final long LJJIIZ() {
        return this.f;
    }

    public final String LJJIIZI() {
        return this.C;
    }

    public final boolean LJJIJ() {
        return this.z;
    }

    public AdPitayaReRankClientAbModel() {
        this(false, false, false, "Awemedemo_adjustawemelist", true, 60L, 5.0f, false, false, false, false, false, false, false, true, new JsonObject(), false, true, false, 2, false, true, false, 12, CollectionsKt__CollectionsKt.emptyList(), false, false, new FeedAsyncFetchConfig(false, 10, 10, 30, 3, 10, 3, false, false, new AsyncRequestSimilarAdParams(0, -1, 3, 2, false, 512000, 1), false, 819200L, false, false), "", 30, 30, false, false);
    }

    static {
        new AdPitayaReRankClientAbModel(true, false, false, "Awemedemo_adjustawemelist", true, 60L, 5.0f, false, false, false, false, false, false, false, true, new JsonObject(), false, true, false, 2, false, true, false, 12, CollectionsKt__CollectionsKt.emptyList(), false, false, new FeedAsyncFetchConfig(false, 10, 10, 30, 3, 10, 3, false, false, new AsyncRequestSimilarAdParams(0, -1, 3, 2, false, 512000, 1), false, 819200L, false, false), "", 30, 30, false, false);
    }

    public AdPitayaReRankClientAbModel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        this(false, false, false, "Awemedemo_adjustawemelist", true, 60L, 5.0f, false, false, false, false, false, false, false, true, new JsonObject(), false, true, false, 2, false, true, false, 12, CollectionsKt__CollectionsKt.emptyList(), false, false, new FeedAsyncFetchConfig(false, 10, 10, 30, 3, 10, 3, false, false, new AsyncRequestSimilarAdParams(0, -1, 3, 2, false, 512000, 1), false, 819200L, false, false), "", 30, 30, false, false);
        this.a = parcel.readByte() != 0;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.e = z3;
        this.f = parcel.readLong();
        this.g = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.h = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.i = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.j = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.k = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.l = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f9202m = z9;
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.n = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.o = z11;
        this.p = (JsonObject) GsonUtil.fromJson(parcel.readString(), JsonObject.class);
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.q = z12;
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.r = z13;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.s = z14;
        this.f9203t = parcel.readInt();
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.u = z15;
        if (parcel.readByte() != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.v = z16;
        if (parcel.readByte() != 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.w = z17;
        this.x = parcel.readInt();
        this.y = parcel.readArrayList(AdPitayaReRankClientAbModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.z = z18;
        if (parcel.readByte() != 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        this.A = z19;
        this.B = (FeedAsyncFetchConfig) parcel.readParcelable(FeedAsyncFetchConfig.class.getClassLoader());
        this.C = parcel.readString();
        this.D = parcel.readInt();
        this.E = parcel.readInt();
        if (parcel.readByte() != 0) {
            z20 = true;
        } else {
            z20 = false;
        }
        this.F = z20;
        this.G = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String json;
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeString(this.d);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f);
        parcel.writeFloat(this.g);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9202m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        JsonObject jsonObject = this.p;
        if (jsonObject == null) {
            json = null;
        } else {
            json = GsonUtil.toJson(jsonObject);
        }
        parcel.writeString(json);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f9203t);
        parcel.writeByte(this.u ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.w ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.x);
        parcel.writeList(this.y);
        parcel.writeByte(this.z ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.B, i);
        parcel.writeString(this.C);
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.G ? (byte) 1 : (byte) 0);
    }

    public AdPitayaReRankClientAbModel(boolean z, boolean z2, boolean z3, String packageName, boolean z4, long j, float f, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, JsonObject jsonObject, boolean z13, boolean z14, boolean z15, int i, boolean z16, boolean z17, boolean z18, int i2, List<Integer> contextTargetBusinessVersions, boolean z19, boolean z20, FeedAsyncFetchConfig asyncRequestAdParams, String unSamplingEventName, int i3, int i4, boolean z21, boolean z22) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(contextTargetBusinessVersions, "contextTargetBusinessVersions");
        Intrinsics.checkNotNullParameter(asyncRequestAdParams, "asyncRequestAdParams");
        Intrinsics.checkNotNullParameter(unSamplingEventName, "unSamplingEventName");
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = packageName;
        this.e = z4;
        this.f = j;
        this.g = f;
        this.h = z5;
        this.i = z6;
        this.j = z7;
        this.k = z8;
        this.l = z9;
        this.f9202m = z10;
        this.n = z11;
        this.o = z12;
        this.p = jsonObject;
        this.q = z13;
        this.r = z14;
        this.s = z15;
        this.f9203t = i;
        this.u = z16;
        this.v = z17;
        this.w = z18;
        this.x = i2;
        this.y = contextTargetBusinessVersions;
        this.z = z19;
        this.A = z20;
        this.B = asyncRequestAdParams;
        this.C = unSamplingEventName;
        this.D = i3;
        this.E = i4;
        this.F = z21;
        this.G = z22;
    }
}
