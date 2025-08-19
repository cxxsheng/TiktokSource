package com.ss.android.ugc.aweme.miniluna.idl.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetSongMaker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetSongMaker implements Parcelable {
    public static final Parcelable.Creator<NetSongMaker> CREATOR = new Parcelable.Creator<NetSongMaker>() { // from class: X.1Au5
        @Override // android.os.Parcelable.Creator
        public final NetSongMaker[] newArray(int i) {
            return new NetSongMaker[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetSongMaker createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new NetSongMaker();
        }
    };

    @SerializedName("artist_id")
    public String artistId;

    @SerializedName("name")
    public String name;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getArtistId() {
        return this.artistId;
    }

    public final String getName() {
        return this.name;
    }

    public final void setArtistId(String str) {
        this.artistId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }
}
