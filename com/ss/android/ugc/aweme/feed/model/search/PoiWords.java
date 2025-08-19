package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class PoiWords implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiWords> CREATOR = new C445510HSg(PoiWords.class);

    @SerializedName("tips")
    public String tips;

    @SerializedName("words")
    public List<PoiWord> words;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tips);
        parcel.writeTypedList(this.words);
    }

    public final String getTips() {
        return this.tips;
    }

    public final List<PoiWord> getWords() {
        return this.words;
    }

    public PoiWords() {
        this.tips = "";
    }

    public final void setTips(String str) {
        this.tips = str;
    }

    public final void setWords(List<PoiWord> list) {
        this.words = list;
    }

    public PoiWords(Parcel parcel) {
        this.tips = "";
        this.tips = parcel.readString();
        this.words = parcel.createTypedArrayList(PoiWord.CREATOR);
    }
}
