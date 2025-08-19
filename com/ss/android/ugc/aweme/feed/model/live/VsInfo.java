package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public final class VsInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<VsInfo> CREATOR = new C445510HSg(VsInfo.class);

    @SerializedName("episodes")
    public List<RelevantEpisode> episodes;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.episodes);
    }

    public VsInfo() {
    }

    public final List<RelevantEpisode> getEpisodes() {
        return this.episodes;
    }

    public final void setEpisodes(List<RelevantEpisode> list) {
        this.episodes = list;
    }

    public VsInfo(Parcel parcel) {
        this.episodes = parcel.createTypedArrayList(RelevantEpisode.CREATOR);
    }
}
