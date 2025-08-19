package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class TeenSearchWord implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenSearchWord> CREATOR = new C445510HSg(TeenSearchWord.class);

    @SerializedName("id")
    public final String id;

    @SerializedName("word")
    public final String word;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.word);
    }

    public final String getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public TeenSearchWord() {
        this(null, null);
    }

    public TeenSearchWord(Parcel parcel) {
        this(null, null);
        this.id = parcel.readString();
        this.word = parcel.readString();
    }

    public TeenSearchWord(String str, String str2) {
        this.id = str;
        this.word = str2;
    }
}
