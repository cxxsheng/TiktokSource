package com.ss.android.ugc.aweme.rank.api.feed;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedAsyncFetchConfig implements Parcelable {
    public static final Parcelable.Creator<FeedAsyncFetchConfig> CREATOR = new C445510HSg(FeedAsyncFetchConfig.class);

    @SerializedName("enable_async_get_ad")
    public final boolean a;

    @SerializedName("async_async_request_interval")
    public final int b;

    @SerializedName("async_normal_request_interval")
    public final int c;

    @SerializedName("server_no_response_time")
    public final int d;

    @SerializedName("server_no_response_num")
    public final int e;

    @SerializedName("no_response_request_interval")
    public final int f;

    @SerializedName("async_ad_request_floor_backwards")
    public final int g;

    @SerializedName("use_new_async_get_ad")
    public final boolean h;

    @SerializedName("enable_async_same_ad")
    public final boolean i;

    @SerializedName("async_request_similar_ad_params")
    public final AsyncRequestSimilarAdParams j;

    @SerializedName("enable_async_ad_preload")
    public final boolean k;

    @SerializedName("async_ad_preload_size")
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("do_not_insert")
    public final boolean f11942m;

    @SerializedName("enable_cache_ad_preload")
    public final boolean n;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedAsyncFetchConfig)) {
            return false;
        }
        FeedAsyncFetchConfig feedAsyncFetchConfig = (FeedAsyncFetchConfig) obj;
        return this.a == feedAsyncFetchConfig.a && this.b == feedAsyncFetchConfig.b && this.c == feedAsyncFetchConfig.c && this.d == feedAsyncFetchConfig.d && this.e == feedAsyncFetchConfig.e && this.f == feedAsyncFetchConfig.f && this.g == feedAsyncFetchConfig.g && this.h == feedAsyncFetchConfig.h && this.i == feedAsyncFetchConfig.i && Intrinsics.areEqual(this.j, feedAsyncFetchConfig.j) && this.k == feedAsyncFetchConfig.k && this.l == feedAsyncFetchConfig.l && this.f11942m == feedAsyncFetchConfig.f11942m && this.n == feedAsyncFetchConfig.n;
    }

    public final int hashCode() {
        int i = (((((((((((((((((this.a ? 1231 : 1237) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + (this.h ? 1231 : 1237)) * 31) + (this.i ? 1231 : 1237)) * 31;
        AsyncRequestSimilarAdParams asyncRequestSimilarAdParams = this.j;
        int iHashCode = (i + (asyncRequestSimilarAdParams == null ? 0 : asyncRequestSimilarAdParams.hashCode())) * 31;
        int i2 = this.k ? 1231 : 1237;
        long j = this.l;
        return ((((((iHashCode + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.f11942m ? 1231 : 1237)) * 31) + (this.n ? 1231 : 1237);
    }

    public final String toString() {
        return "FeedAsyncFetchConfig(enableAsyncGetAd=" + this.a + ", asyncRequestInterval=" + this.b + ", normalRequestInterval=" + this.c + ", serverNoResponseTime=" + this.d + ", serverNoResponseNum=" + this.e + ", noResponseRequestInterval=" + this.f + ", asyncAdRequestFloorBackwards=" + this.g + ", enableNewAsyncGetAd=" + this.h + ", enableAsyncSimilarAd=" + this.i + ", asyncRequestSimilarParams=" + this.j + ", enableAsyncAdPreload=" + this.k + ", asyncAdPreloadSize=" + this.l + ", doNotInsert=" + this.f11942m + ", enableCacheAdPreload=" + this.n + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.j, i);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.l);
        parcel.writeByte(this.f11942m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
    }

    public final long LIZ() {
        return this.l;
    }

    public final int LIZIZ() {
        return this.g;
    }

    public final int LIZJ() {
        return this.b;
    }

    public final AsyncRequestSimilarAdParams LIZLLL() {
        return this.j;
    }

    public final boolean LJ() {
        return this.f11942m;
    }

    public final boolean LJFF() {
        return this.k;
    }

    public final boolean LJI() {
        return this.a;
    }

    public final boolean LJII() {
        return this.i;
    }

    public final boolean LJIIIIZZ() {
        return this.n;
    }

    public final boolean LJIIIZ() {
        return this.h;
    }

    public final int LJIIJ() {
        return this.f;
    }

    public final int LJIIJJI() {
        return this.c;
    }

    public final int LJIIL() {
        return this.e;
    }

    public final int LJIILIIL() {
        return this.d;
    }

    public final boolean LJIILJJIL() {
        AsyncRequestSimilarAdParams asyncRequestSimilarAdParams = this.j;
        if (asyncRequestSimilarAdParams == null || asyncRequestSimilarAdParams.getSimilarAdGap() != 0) {
            return false;
        }
        return true;
    }

    public final boolean LJIILL() {
        AsyncRequestSimilarAdParams asyncRequestSimilarAdParams = this.j;
        if (asyncRequestSimilarAdParams == null || asyncRequestSimilarAdParams.getSimilarAdGap() != 1) {
            return false;
        }
        return true;
    }

    public FeedAsyncFetchConfig() {
        this(false, 10, 10, 30, 3, 10, 3, false, false, new AsyncRequestSimilarAdParams(0, -1, 3, 2, false, 512000, 1), false, 819200L, false, false);
    }

    public FeedAsyncFetchConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this(false, 10, 10, 30, 3, 10, 3, false, false, new AsyncRequestSimilarAdParams(0, -1, 3, 2, false, 512000, 1), false, 819200L, false, false);
        this.a = parcel.readByte() != 0;
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.i = z2;
        this.j = (AsyncRequestSimilarAdParams) parcel.readParcelable(AsyncRequestSimilarAdParams.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.k = z3;
        this.l = parcel.readLong();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.f11942m = z4;
        this.n = parcel.readByte() != 0;
    }

    public FeedAsyncFetchConfig(boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2, boolean z3, AsyncRequestSimilarAdParams asyncRequestSimilarAdParams, boolean z4, long j, boolean z5, boolean z6) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = z2;
        this.i = z3;
        this.j = asyncRequestSimilarAdParams;
        this.k = z4;
        this.l = j;
        this.f11942m = z5;
        this.n = z6;
    }
}
