package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class TeenRelatedSearch implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenRelatedSearch> CREATOR = new C445510HSg(TeenRelatedSearch.class);

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("prefix_title")
    public final String prefixTitle;

    @SerializedName("word")
    public final TeenSearchWord searchWord;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.prefixTitle);
        parcel.writeParcelable(this.searchWord, i);
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getPrefixTitle() {
        return this.prefixTitle;
    }

    public final TeenSearchWord getSearchWord() {
        return this.searchWord;
    }

    public TeenRelatedSearch() {
        this(null, null, null);
    }

    public TeenRelatedSearch(Parcel parcel) {
        this(null, null, null);
        this.iconUrl = parcel.readString();
        this.prefixTitle = parcel.readString();
        this.searchWord = (TeenSearchWord) parcel.readParcelable(TeenSearchWord.class.getClassLoader());
    }

    public TeenRelatedSearch(String str, String str2, TeenSearchWord teenSearchWord) {
        this.iconUrl = str;
        this.prefixTitle = str2;
        this.searchWord = teenSearchWord;
    }
}
