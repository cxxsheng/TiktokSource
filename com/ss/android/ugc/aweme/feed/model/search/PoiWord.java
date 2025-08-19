package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PoiWord implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiWord> CREATOR = new C445510HSg(PoiWord.class);

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("icon_height")
    public final String iconHeight;

    @SerializedName("icon_width")
    public final String iconWidth;

    @SerializedName("schema")
    public String schema;

    @SerializedName("source")
    public String source;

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
        parcel.writeString(this.word);
        parcel.writeString(this.schema);
        parcel.writeString(this.wordId);
        parcel.writeString(this.source);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.iconWidth);
        parcel.writeString(this.iconHeight);
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getIconHeight() {
        return this.iconHeight;
    }

    public final String getIconWidth() {
        return this.iconWidth;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getWordId() {
        return this.wordId;
    }

    public PoiWord() {
        this.word = "";
        this.schema = "";
        this.wordId = "";
        this.source = "";
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setWord(String str) {
        this.word = str;
    }

    public final void setWordId(String str) {
        this.wordId = str;
    }

    public PoiWord(Parcel parcel) {
        this.word = "";
        this.schema = "";
        this.wordId = "";
        this.source = "";
        this.word = parcel.readString();
        this.schema = parcel.readString();
        this.wordId = parcel.readString();
        this.source = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.iconWidth = parcel.readString();
        this.iconHeight = parcel.readString();
    }
}
