package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class EpisodePreviewBottom implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodePreviewBottom> CREATOR = new C445510HSg(EpisodePreviewBottom.class);

    @SerializedName("latest_period_str")
    public String latestPeriodStr;

    @SerializedName("watch_period_str")
    public String watchPeriodStr;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.watchPeriodStr);
        parcel.writeString(this.latestPeriodStr);
    }

    public EpisodePreviewBottom() {
    }

    public EpisodePreviewBottom(Parcel parcel) {
        this.watchPeriodStr = parcel.readString();
        this.latestPeriodStr = parcel.readString();
    }
}
