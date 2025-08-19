package com.ss.android.ugc.aweme.feed.model.ad;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class AsyncAdInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AsyncAdInfo> CREATOR = new C445510HSg(AsyncAdInfo.class);

    @SerializedName("async_get_ad_ts")
    public long asyncGetAdTs;

    @SerializedName("is_async_ad")
    public boolean isAsyncAd;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isAsyncAd ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.asyncGetAdTs);
    }

    public final long getAsyncGetAdTs() {
        return this.asyncGetAdTs;
    }

    public final boolean isAsyncAd() {
        return this.isAsyncAd;
    }

    public AsyncAdInfo() {
        this.asyncGetAdTs = -1L;
    }

    public final void setAsyncAd(boolean z) {
        this.isAsyncAd = z;
    }

    public final void setAsyncGetAdTs(long j) {
        this.asyncGetAdTs = j;
    }

    public AsyncAdInfo(Parcel parcel) {
        boolean z;
        this.asyncGetAdTs = -1L;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isAsyncAd = z;
        this.asyncGetAdTs = parcel.readLong();
    }
}
