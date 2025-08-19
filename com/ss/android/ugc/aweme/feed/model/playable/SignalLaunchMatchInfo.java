package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class SignalLaunchMatchInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SignalLaunchMatchInfo> CREATOR = new C445510HSg(SignalLaunchMatchInfo.class);

    @SerializedName("adv_id")
    public long advId;

    @SerializedName("devide_id")
    public long devideId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.advId);
        parcel.writeLong(this.devideId);
    }

    public SignalLaunchMatchInfo() {
    }

    public final long getAdvId() {
        return this.advId;
    }

    public final long getDevideId() {
        return this.devideId;
    }

    public final void setAdvId(long j) {
        this.advId = j;
    }

    public final void setDevideId(long j) {
        this.devideId = j;
    }

    public SignalLaunchMatchInfo(Parcel parcel) {
        this.advId = parcel.readLong();
        this.devideId = parcel.readLong();
    }
}
