package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class WikipediaInfo implements Serializable, Parcelable {

    @SerializedName("keyword")
    public String keyword;

    @SerializedName("lang")
    public String lang;

    @SerializedName("url")
    public String url;
    public static final Parcelable.Creator<WikipediaInfo> CREATOR = new C445510HSg(WikipediaInfo.class);
    public static final ProtoAdapter<WikipediaInfo> ADAPTER = new ProtobufAnchorWikipediaStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.keyword);
        parcel.writeString(this.lang);
        parcel.writeString(this.url);
    }

    public WikipediaInfo() {
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getLang() {
        return this.lang;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setLang(String str) {
        this.lang = str;
    }

    public WikipediaInfo(Parcel parcel) {
        this.keyword = parcel.readString();
        this.lang = parcel.readString();
        this.url = parcel.readString();
    }
}
