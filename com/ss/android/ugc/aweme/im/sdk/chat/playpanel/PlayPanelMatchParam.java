package com.ss.android.ugc.aweme.im.sdk.chat.playpanel;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class PlayPanelMatchParam implements Serializable, Parcelable {
    public static final Parcelable.Creator<PlayPanelMatchParam> CREATOR = new C445510HSg(PlayPanelMatchParam.class);

    @SerializedName("key")
    public String key;

    @SerializedName("resource")
    public String resource;

    @SerializedName("source")
    public String source;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeString(this.source);
        parcel.writeString(this.resource);
    }

    public PlayPanelMatchParam() {
    }

    public final String getKey() {
        return this.key;
    }

    public final String getResource() {
        return this.resource;
    }

    public final String getSource() {
        return this.source;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setResource(String str) {
        this.resource = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public PlayPanelMatchParam(Parcel parcel) {
        this.key = parcel.readString();
        this.source = parcel.readString();
        this.resource = parcel.readString();
    }
}
