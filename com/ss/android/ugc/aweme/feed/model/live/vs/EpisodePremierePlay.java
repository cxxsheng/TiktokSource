package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public class EpisodePremierePlay implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodePremierePlay> CREATOR = new C445510HSg(EpisodePremierePlay.class);

    @SerializedName("highlights")
    public List<EpisodeHighLight> highlights;

    @SerializedName("play_type")
    public int playType;

    @SerializedName("start_time")
    public long startTime;

    public static class EpisodePremierePlayType {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.highlights);
        parcel.writeInt(this.playType);
        parcel.writeLong(this.startTime);
    }

    public EpisodePremierePlay() {
    }

    public EpisodePremierePlay(Parcel parcel) {
        this.highlights = parcel.createTypedArrayList(EpisodeHighLight.CREATOR);
        this.playType = parcel.readInt();
        this.startTime = parcel.readLong();
    }
}
