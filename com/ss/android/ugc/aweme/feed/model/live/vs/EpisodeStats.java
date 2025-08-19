package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class EpisodeStats implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodeStats> CREATOR = new C445510HSg(EpisodeStats.class);

    @SerializedName("up_right_stats_str")
    public String upRightStatusStr;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.upRightStatusStr);
    }

    public final String getUpRightStatusStr() {
        return this.upRightStatusStr;
    }

    public EpisodeStats() {
        this.upRightStatusStr = "";
    }

    public final void setUpRightStatusStr(String str) {
        this.upRightStatusStr = str;
    }

    public EpisodeStats(Parcel parcel) {
        this.upRightStatusStr = "";
        this.upRightStatusStr = parcel.readString();
    }
}
