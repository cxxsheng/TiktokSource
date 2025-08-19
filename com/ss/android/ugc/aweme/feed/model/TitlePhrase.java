package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes21.dex */
public final class TitlePhrase implements Serializable, Parcelable {
    public static final Parcelable.Creator<TitlePhrase> CREATOR = new C445510HSg(TitlePhrase.class);

    @SerializedName("phrase")
    public String phrase;

    @SerializedName("source")
    public int source;

    @SerializedName("tag")
    public String tag;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.phrase);
        parcel.writeString(this.tag);
        parcel.writeInt(this.source);
    }

    public TitlePhrase() {
    }

    public final String getPhrase() {
        return this.phrase;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setPhrase(String str) {
        this.phrase = str;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public TitlePhrase(Parcel parcel) {
        this.phrase = parcel.readString();
        this.tag = parcel.readString();
        this.source = parcel.readInt();
    }
}
