package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class MusicCardData implements Serializable, Parcelable {
    public static final Parcelable.Creator<MusicCardData> CREATOR = new C445510HSg(MusicCardData.class);
    public static final Companion Companion = new Companion();

    @SerializedName("artist_id")
    public String artistId;

    @SerializedName("artist_name")
    public String artistName;

    @SerializedName("music_tab_style")
    public int musicCardStyle;

    @SerializedName("self_switch")
    public int selfSwitch;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.artistId);
        parcel.writeString(this.artistName);
        parcel.writeInt(this.musicCardStyle);
        parcel.writeInt(this.selfSwitch);
    }

    public final String getArtistId() {
        return this.artistId;
    }

    public final String getArtistName() {
        return this.artistName;
    }

    public final int getMusicCardStyle() {
        return this.musicCardStyle;
    }

    public final int getSelfSwitch() {
        return this.selfSwitch;
    }

    public MusicCardData() {
        this.artistName = "";
    }

    public final boolean useNewSelfSwitch() {
        if (this.selfSwitch == 1) {
            return true;
        }
        return false;
    }

    public final boolean useMergedMusicCardTab() {
        String str;
        if (this.musicCardStyle != 2 || (str = this.artistId) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final boolean useMusicCardTab() {
        String str;
        if (this.musicCardStyle != 1 || (str = this.artistId) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final void setArtistId(String str) {
        this.artistId = str;
    }

    public final void setArtistName(String str) {
        this.artistName = str;
    }

    public final void setMusicCardStyle(int i) {
        this.musicCardStyle = i;
    }

    public final void setSelfSwitch(int i) {
        this.selfSwitch = i;
    }

    public MusicCardData(Parcel parcel) {
        this.artistName = "";
        this.artistId = parcel.readString();
        this.artistName = parcel.readString();
        this.musicCardStyle = parcel.readInt();
        this.selfSwitch = parcel.readInt();
    }
}
