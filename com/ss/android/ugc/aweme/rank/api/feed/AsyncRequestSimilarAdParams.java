package com.ss.android.ugc.aweme.rank.api.feed;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class AsyncRequestSimilarAdParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<AsyncRequestSimilarAdParams> CREATOR = new C445510HSg(AsyncRequestSimilarAdParams.class);

    @SerializedName("async_get_ad_type")
    public final int asyncGetAdType;

    @SerializedName("landing_page_stay_seconds")
    public final int landingPageStayDuration;

    @SerializedName("lynx_fail_seconds")
    public final int lynxFailSeconds;

    @SerializedName("lynx_video_preload_count")
    public final int lynxVideoPreloadCount;

    @SerializedName("lynx_video_preload_enable")
    public final boolean lynxVideoPreloadEnable;

    @SerializedName("lynx_video_preload_size")
    public final int lynxVideoPreloadSize;

    @SerializedName("similar_ad_gap")
    public final int similarAdGap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.asyncGetAdType);
        parcel.writeInt(this.similarAdGap);
        parcel.writeInt(this.landingPageStayDuration);
        parcel.writeInt(this.lynxFailSeconds);
        parcel.writeByte(this.lynxVideoPreloadEnable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.lynxVideoPreloadSize);
        parcel.writeInt(this.lynxVideoPreloadCount);
    }

    public final int getAsyncGetAdType() {
        return this.asyncGetAdType;
    }

    public final int getLandingPageStayDuration() {
        return this.landingPageStayDuration;
    }

    public final int getLynxFailSeconds() {
        return this.lynxFailSeconds;
    }

    public final int getLynxVideoPreloadCount() {
        return this.lynxVideoPreloadCount;
    }

    public final boolean getLynxVideoPreloadEnable() {
        return this.lynxVideoPreloadEnable;
    }

    public final int getLynxVideoPreloadSize() {
        return this.lynxVideoPreloadSize;
    }

    public final int getSimilarAdGap() {
        return this.similarAdGap;
    }

    public AsyncRequestSimilarAdParams() {
        this(0, -1, 3, 2, false, 512000, 1);
    }

    public AsyncRequestSimilarAdParams(Parcel parcel) {
        boolean z;
        this(0, -1, 3, 2, false, 512000, 1);
        this.asyncGetAdType = parcel.readInt();
        this.similarAdGap = parcel.readInt();
        this.landingPageStayDuration = parcel.readInt();
        this.lynxFailSeconds = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.lynxVideoPreloadEnable = z;
        this.lynxVideoPreloadSize = parcel.readInt();
        this.lynxVideoPreloadCount = parcel.readInt();
    }

    public AsyncRequestSimilarAdParams(int i, int i2, int i3, int i4, boolean z, int i5, int i6) {
        this.asyncGetAdType = i;
        this.similarAdGap = i2;
        this.landingPageStayDuration = i3;
        this.lynxFailSeconds = i4;
        this.lynxVideoPreloadEnable = z;
        this.lynxVideoPreloadSize = i5;
        this.lynxVideoPreloadCount = i6;
    }
}
