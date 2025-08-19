package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class LiveKtvSongInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveKtvSongInfo> CREATOR = new C445510HSg(LiveKtvSongInfo.class);

    @SerializedName("author_id")
    public long authorId;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.idStr);
        parcel.writeLong(this.authorId);
    }

    public LiveKtvSongInfo() {
    }

    public final long getAuthorId() {
        return this.authorId;
    }

    public final long getId() {
        return this.id;
    }

    public final String getIdStr() {
        return this.idStr;
    }

    public final void setAuthorId(long j) {
        this.authorId = j;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setIdStr(String str) {
        this.idStr = str;
    }

    public LiveKtvSongInfo(Parcel parcel) {
        this.id = parcel.readLong();
        this.idStr = parcel.readString();
        this.authorId = parcel.readLong();
    }
}
