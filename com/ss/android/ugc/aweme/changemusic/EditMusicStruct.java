package com.ss.android.ugc.aweme.changemusic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;

/* loaded from: classes11.dex */
public class EditMusicStruct implements Parcelable {
    public static final Parcelable.Creator<EditMusicStruct> CREATOR = new Parcelable.Creator<EditMusicStruct>() { // from class: X.0Th0
        @Override // android.os.Parcelable.Creator
        public final EditMusicStruct[] newArray(int i) {
            return new EditMusicStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditMusicStruct createFromParcel(Parcel parcel) {
            return new EditMusicStruct(parcel);
        }
    };

    @SerializedName("is_clear_music_beats")
    public boolean isClearMusicBeats;

    @SerializedName("is_image_beat")
    public Boolean isImageBeat;

    @SerializedName("loop")
    public int loop;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("music_rec_type")
    public String musicRecType;

    @SerializedName("music_show_rank")
    public int musicShowRank;

    @SerializedName("times")
    public MusicTimeStruct times;

    @SerializedName("volume")
    public String volume;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Boolean getImageBeat() {
        return this.isImageBeat;
    }

    public int getLoop() {
        return this.loop;
    }

    public String getMusicId() {
        return this.musicId;
    }

    public String getMusicRecType() {
        return this.musicRecType;
    }

    public int getMusicShowRank() {
        return this.musicShowRank;
    }

    public MusicTimeStruct getTimes() {
        return this.times;
    }

    public String getVolume() {
        return this.volume;
    }

    public boolean isClearMusicBeats() {
        return this.isClearMusicBeats;
    }

    public void setClearMusicBeats(boolean z) {
        this.isClearMusicBeats = z;
    }

    public void setImageBeat(Boolean bool) {
        this.isImageBeat = bool;
    }

    public void setLoop(int i) {
        this.loop = i;
    }

    public void setMusicId(String str) {
        this.musicId = str;
    }

    public void setMusicRecType(String str) {
        this.musicRecType = str;
    }

    public void setMusicShowRank(int i) {
        this.musicShowRank = i;
    }

    public void setTimes(MusicTimeStruct musicTimeStruct) {
        this.times = musicTimeStruct;
    }

    public void setVolume(String str) {
        this.volume = str;
    }

    public EditMusicStruct(Parcel parcel) {
        boolean z;
        this.musicId = parcel.readString();
        this.volume = parcel.readString();
        this.loop = parcel.readInt();
        this.times = (MusicTimeStruct) parcel.readParcelable(MusicTimeStruct.class.getClassLoader());
        this.musicRecType = parcel.readString();
        this.musicShowRank = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.isImageBeat = null;
        } else {
            if (parcel.readInt() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.isImageBeat = Boolean.valueOf(z);
        }
        if (parcel.readInt() == 1) {
            this.isClearMusicBeats = true;
        } else {
            this.isClearMusicBeats = false;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.musicId);
        parcel.writeString(this.volume);
        parcel.writeInt(this.loop);
        parcel.writeParcelable(this.times, i);
        parcel.writeString(this.musicRecType);
        parcel.writeInt(this.musicShowRank);
        Boolean bool = this.isImageBeat;
        if (bool == null) {
            parcel.writeInt(0);
        } else if (bool.booleanValue()) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(2);
        }
        if (this.isClearMusicBeats) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
        }
    }

    public EditMusicStruct(String str, String str2, int i, MusicTimeStruct musicTimeStruct, String str3, int i2, Boolean bool, boolean z) {
        this.musicId = str;
        this.volume = str2;
        this.loop = i;
        this.times = musicTimeStruct;
        this.musicRecType = str3;
        this.musicShowRank = i2;
        this.isImageBeat = bool;
        this.isClearMusicBeats = z;
    }
}
