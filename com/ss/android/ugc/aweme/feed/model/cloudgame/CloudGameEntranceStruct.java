package com.ss.android.ugc.aweme.feed.model.cloudgame;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class CloudGameEntranceStruct implements Serializable, Parcelable {

    @SerializedName("button_color")
    public String buttonColor;

    @SerializedName("button_title")
    public String buttonTitle;

    @SerializedName("sticker_info_url")
    public String stickerInfoUrl;

    @SerializedName("show_sticker_time")
    public Integer stickerTime;

    @SerializedName("sticker_title")
    public String stickerTitle;
    public static final Parcelable.Creator<CloudGameEntranceStruct> CREATOR = new C445510HSg(CloudGameEntranceStruct.class);
    public static final ProtoAdapter<CloudGameEntranceStruct> ADAPTER = new ProtobufCloudGameEntranceStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.buttonColor);
        parcel.writeString(this.buttonTitle);
        parcel.writeString(this.stickerInfoUrl);
        parcel.writeString(this.stickerTitle);
        if (this.stickerTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.stickerTime.intValue());
        }
    }

    public String getButtonColor() {
        return this.buttonColor;
    }

    public String getButtonTitle() {
        return this.buttonTitle;
    }

    public String getStickerInfoUrl() {
        return this.stickerInfoUrl;
    }

    public Integer getStickerTime() {
        return this.stickerTime;
    }

    public String getStickerTitle() {
        return this.stickerTitle;
    }

    public CloudGameEntranceStruct() {
        this.buttonColor = "";
        this.buttonTitle = "";
        this.stickerTime = 0;
    }

    public CloudGameEntranceStruct(Parcel parcel) {
        Integer numValueOf;
        this.buttonColor = "";
        this.buttonTitle = "";
        this.stickerTime = 0;
        this.buttonColor = parcel.readString();
        this.buttonTitle = parcel.readString();
        this.stickerInfoUrl = parcel.readString();
        this.stickerTitle = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.stickerTime = numValueOf;
    }
}
