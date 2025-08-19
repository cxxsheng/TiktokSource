package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchVideoPhWord implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchVideoPhWord> CREATOR = new C445510HSg(SearchVideoPhWord.class);

    @SerializedName("word")
    public String word;

    @SerializedName("word_id")
    public String wordId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.wordId);
        parcel.writeString(this.word);
    }

    public SearchVideoPhWord() {
    }

    public final String getWord() {
        return this.word;
    }

    public final String getWordId() {
        return this.wordId;
    }

    public final void setWord(String str) {
        this.word = str;
    }

    public final void setWordId(String str) {
        this.wordId = str;
    }

    public SearchVideoPhWord(Parcel parcel) {
        this.wordId = parcel.readString();
        this.word = parcel.readString();
    }
}
