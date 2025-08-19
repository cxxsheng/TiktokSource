package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class NativeButtonTags implements Serializable, Parcelable {
    public static final Parcelable.Creator<NativeButtonTags> CREATOR = new C445510HSg(NativeButtonTags.class);

    @SerializedName("icon")
    public String icon;

    @SerializedName("phrase")
    public String phrase;

    @SerializedName("source")
    public int source;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.phrase);
        parcel.writeString(this.icon);
        parcel.writeInt(this.source);
    }

    public NativeButtonTags() {
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getPhrase() {
        return this.phrase;
    }

    public final int getSource() {
        return this.source;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setPhrase(String str) {
        this.phrase = str;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public NativeButtonTags(Parcel parcel) {
        this.phrase = parcel.readString();
        this.icon = parcel.readString();
        this.source = parcel.readInt();
    }
}
