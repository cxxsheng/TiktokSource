package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.OneClickFilmConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class OneClickFilmConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<OneClickFilmConfig> CREATOR = new Parcelable.Creator<OneClickFilmConfig>() { // from class: X.0Glc
        @Override // android.os.Parcelable.Creator
        public final OneClickFilmConfig[] newArray(int i) {
            return new OneClickFilmConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OneClickFilmConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OneClickFilmConfig(parcel.createStringArrayList(), parcel.readString());
        }
    };

    @SerializedName("music_id_list")
    public List<String> musicIdList;

    @SerializedName("mv_source")
    public String mvSource;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.musicIdList);
        dest.writeString(this.mvSource);
    }

    public final List<String> getMusicIdList() {
        return this.musicIdList;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public OneClickFilmConfig() {
        this(new ArrayList(), null);
    }

    public final void setMvSource(String str) {
        this.mvSource = str;
    }

    public final void setMusicIdList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.musicIdList = list;
    }

    public OneClickFilmConfig(List<String> musicIdList, String str) {
        Intrinsics.checkNotNullParameter(musicIdList, "musicIdList");
        this.musicIdList = musicIdList;
        this.mvSource = str;
    }
}
