package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class RoomData implements Serializable, Parcelable {
    public static final Parcelable.Creator<RoomData> CREATOR = new C445510HSg(RoomData.class);

    @SerializedName("episode_extra")
    public Episode episodeExtra;

    @SerializedName("id")
    public String id;

    @SerializedName("live_type_vs_live")
    public boolean liveTypeVsLive;

    @SerializedName("live_type_vs_premiere")
    public boolean liveTypeVsPremiere;

    @SerializedName("owner_user_id")
    public long ownerUserId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeByte(this.liveTypeVsLive ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.liveTypeVsPremiere ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.episodeExtra, i);
        parcel.writeLong(this.ownerUserId);
    }

    public final Episode getEpisodeExtra() {
        return this.episodeExtra;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getLiveTypeVsLive() {
        return this.liveTypeVsLive;
    }

    public final boolean getLiveTypeVsPremiere() {
        return this.liveTypeVsPremiere;
    }

    public final long getOwnerUserId() {
        return this.ownerUserId;
    }

    public RoomData() {
        this.ownerUserId = -1L;
    }

    public final int getStage() {
        EpisodeMod episodeMod;
        Episode episode = this.episodeExtra;
        if (episode != null && (episodeMod = episode.mode) != null) {
            return episodeMod.stage;
        }
        return 0;
    }

    public final void setEpisodeExtra(Episode episode) {
        this.episodeExtra = episode;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLiveTypeVsLive(boolean z) {
        this.liveTypeVsLive = z;
    }

    public final void setLiveTypeVsPremiere(boolean z) {
        this.liveTypeVsPremiere = z;
    }

    public final void setOwnerUserId(long j) {
        this.ownerUserId = j;
    }

    public RoomData(Parcel parcel) {
        boolean z;
        this.ownerUserId = -1L;
        this.id = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.liveTypeVsLive = z;
        this.liveTypeVsPremiere = parcel.readByte() != 0;
        this.episodeExtra = (Episode) parcel.readParcelable(Episode.class.getClassLoader());
        this.ownerUserId = parcel.readLong();
    }
}
