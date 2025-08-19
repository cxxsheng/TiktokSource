package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class SearchMusicPosition implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchMusicPosition> CREATOR = new C445510HSg(SearchMusicPosition.class);

    @SerializedName("video_title_pos_begin")
    public int begin;

    @SerializedName("video_title_pos_end")
    public int end;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.begin);
        parcel.writeInt(this.end);
    }

    public SearchMusicPosition() {
    }

    public int getBegin() {
        return this.begin;
    }

    public int getEnd() {
        return this.end;
    }

    public Position transfer() {
        Position position = new Position();
        position.begin = this.begin;
        position.end = this.end - 1;
        return position;
    }

    public void setBegin(int i) {
        this.begin = i;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public SearchMusicPosition(Parcel parcel) {
        this.begin = parcel.readInt();
        this.end = parcel.readInt();
    }
}
