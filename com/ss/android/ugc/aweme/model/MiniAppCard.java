package com.ss.android.ugc.aweme.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class MiniAppCard implements Serializable, Parcelable {

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("text")
    public String text;

    @SerializedName("wait_time")
    public int waitTime;
    public static final Parcelable.Creator<MiniAppCard> CREATOR = new C445510HSg(MiniAppCard.class);
    public static final ProtoAdapter<MiniAppCard> ADAPTER = new ProtobufMicroAppCardStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.text);
        parcel.writeInt(this.waitTime);
    }

    public MiniAppCard() {
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getText() {
        return this.text;
    }

    public int getWaitTime() {
        return this.waitTime;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setWaitTime(int i) {
        this.waitTime = i;
    }

    public MiniAppCard(Parcel parcel) {
        this.imageUrl = parcel.readString();
        this.text = parcel.readString();
        this.waitTime = parcel.readInt();
    }

    public MiniAppCard(String str, String str2, int i) {
        this.imageUrl = str;
        this.text = str2;
        this.waitTime = i;
    }
}
