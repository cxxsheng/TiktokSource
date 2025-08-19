package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AlbumRecommendModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumRecommendModel> CREATOR = new Creator();

    @SerializedName("recommend_key_words")
    public final List<String> recommendKeywords;

    @SerializedName("recommend_text")
    public final String recommendText;

    @SerializedName("recommend_title")
    public final String recommendTitle;

    @SerializedName("recommend_type")
    public final int recommendType;

    public final AlbumRecommendModel copy(String str, List<String> list, String str2, int i) {
        return new AlbumRecommendModel(str, list, str2, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumRecommendModel)) {
            return false;
        }
        AlbumRecommendModel albumRecommendModel = (AlbumRecommendModel) obj;
        return Intrinsics.areEqual(this.recommendText, albumRecommendModel.recommendText) && Intrinsics.areEqual(this.recommendKeywords, albumRecommendModel.recommendKeywords) && Intrinsics.areEqual(this.recommendTitle, albumRecommendModel.recommendTitle) && this.recommendType == albumRecommendModel.recommendType;
    }

    public int hashCode() {
        String str = this.recommendText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.recommendKeywords;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.recommendTitle;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.recommendType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumRecommendModel(recommendText=");
        sb.append(this.recommendText);
        sb.append(", recommendKeywords=");
        sb.append(this.recommendKeywords);
        sb.append(", recommendTitle=");
        sb.append(this.recommendTitle);
        sb.append(", recommendType=");
        sb.append(this.recommendType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.recommendText);
        dest.writeStringList(this.recommendKeywords);
        dest.writeString(this.recommendTitle);
        dest.writeInt(this.recommendType);
    }

    public final List<String> getRecommendKeywords() {
        return this.recommendKeywords;
    }

    public final String getRecommendText() {
        return this.recommendText;
    }

    public final String getRecommendTitle() {
        return this.recommendTitle;
    }

    public final int getRecommendType() {
        return this.recommendType;
    }

    public AlbumRecommendModel() {
        this(null, null, null, 0);
    }

    public static final class Creator implements Parcelable.Creator<AlbumRecommendModel> {
        @Override // android.os.Parcelable.Creator
        public final AlbumRecommendModel[] newArray(int i) {
            return new AlbumRecommendModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumRecommendModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AlbumRecommendModel(parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readInt());
        }
    }

    public AlbumRecommendModel(String str, List<String> list, String str2, int i) {
        this.recommendText = str;
        this.recommendKeywords = list;
        this.recommendTitle = str2;
        this.recommendType = i;
    }
}
