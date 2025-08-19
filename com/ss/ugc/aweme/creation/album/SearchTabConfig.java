package com.ss.ugc.aweme.creation.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.album.AlbumTabSearchType;
import com.ss.ugc.aweme.creation.album.SearchTabConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class SearchTabConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<SearchTabConfig> CREATOR = new Parcelable.Creator<SearchTabConfig>() { // from class: X.0GeQ
        @Override // android.os.Parcelable.Creator
        public final SearchTabConfig[] newArray(int i) {
            return new SearchTabConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SearchTabConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SearchTabConfig(parcel.readString(), parcel.createStringArrayList(), parcel.readString(), AlbumTabSearchType.valueOf(parcel.readString()));
        }
    };

    @SerializedName("recommend_key_words")
    public List<String> recommendKeyWords;

    @SerializedName("recommend_text")
    public String recommendText;

    @SerializedName("recommend_title")
    public String recommendTitle;

    @SerializedName("recommend_type")
    public AlbumTabSearchType recommendType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.recommendText);
        dest.writeStringList(this.recommendKeyWords);
        dest.writeString(this.recommendTitle);
        dest.writeString(this.recommendType.name());
    }

    public final List<String> getRecommendKeyWords() {
        return this.recommendKeyWords;
    }

    public final String getRecommendText() {
        return this.recommendText;
    }

    public final String getRecommendTitle() {
        return this.recommendTitle;
    }

    public final AlbumTabSearchType getRecommendType() {
        return this.recommendType;
    }

    public SearchTabConfig() {
        this(null, new ArrayList(), null, AlbumTabSearchType.TEXT_SEARCH);
    }

    public final void setRecommendText(String str) {
        this.recommendText = str;
    }

    public final void setRecommendTitle(String str) {
        this.recommendTitle = str;
    }

    public final void setRecommendKeyWords(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recommendKeyWords = list;
    }

    public final void setRecommendType(AlbumTabSearchType albumTabSearchType) {
        Intrinsics.checkNotNullParameter(albumTabSearchType, "<set-?>");
        this.recommendType = albumTabSearchType;
    }

    public SearchTabConfig(String str, List<String> recommendKeyWords, String str2, AlbumTabSearchType recommendType) {
        Intrinsics.checkNotNullParameter(recommendKeyWords, "recommendKeyWords");
        Intrinsics.checkNotNullParameter(recommendType, "recommendType");
        this.recommendText = str;
        this.recommendKeyWords = recommendKeyWords;
        this.recommendTitle = str2;
        this.recommendType = recommendType;
    }
}
