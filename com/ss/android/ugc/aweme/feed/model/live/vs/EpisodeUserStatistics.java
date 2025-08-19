package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class EpisodeUserStatistics implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodeUserStatistics> CREATOR = new C445510HSg(EpisodeUserStatistics.class);

    @SerializedName("watch_duration")
    public long watchDuration;

    @SerializedName("watch_ratio")
    public float watchRatio;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.watchDuration);
        parcel.writeFloat(this.watchRatio);
    }

    public EpisodeUserStatistics() {
    }

    public EpisodeUserStatistics(Parcel parcel) {
        this.watchDuration = parcel.readLong();
        this.watchRatio = parcel.readFloat();
    }
}
