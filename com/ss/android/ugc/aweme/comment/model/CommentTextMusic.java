package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;

/* loaded from: classes54.dex */
public final class CommentTextMusic implements Parcelable {
    public static final Parcelable.Creator<CommentTextMusic> CREATOR = new C445510HSg(CommentTextMusic.class);

    @SerializedName("jump_type")
    public final int jumpType;

    @SerializedName("music_id")
    public final Long musicId;

    @SerializedName("music_info")
    public final Music musicInfo;

    @SerializedName("music_status")
    public final int musicStatus;

    public CommentTextMusic(Parcel parcel) {
        this.musicStatus = parcel.readInt();
        this.musicId = parcel.readByte() == 0 ? null : Long.valueOf(parcel.readLong());
        this.jumpType = parcel.readInt();
        this.musicInfo = (Music) parcel.readParcelable(Music.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.musicStatus);
        if (this.musicId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.musicId.longValue());
        }
        parcel.writeInt(this.jumpType);
        parcel.writeParcelable(this.musicInfo, i);
    }

    public CommentTextMusic(int i, Long l, int i2, Music music) {
        this.musicStatus = i;
        this.musicId = l;
        this.jumpType = i2;
        this.musicInfo = music;
    }
}
