package com.ss.android.ugc.aweme.sticker.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class HashtagStruct implements Serializable, Parcelable {

    @SerializedName("city_code")
    public int cityCode;

    @SerializedName("city_name")
    public String cityName;

    @SerializedName("hashtag_id")
    public String hashtagId;

    @SerializedName("hashtag_name")
    public String hashtagName;

    @SerializedName("hashtag_new_style")
    public boolean hashtagNewStyle;

    @SerializedName("inspiration_id")
    public String inspirationId;

    @SerializedName("is_commerce")
    public boolean isCommerce;

    @SerializedName("is_join_mode")
    public boolean isJoinMode;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("ugc_schema")
    public String ugcSchema;
    public static final Parcelable.Creator<HashtagStruct> CREATOR = new C445510HSg(HashtagStruct.class);
    public static final ProtoAdapter<HashtagStruct> ADAPTER = new ProtobufHashTagStickerStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.hashtagId);
        parcel.writeString(this.hashtagName);
        parcel.writeInt(this.cityCode);
        parcel.writeString(this.cityName);
        parcel.writeString(this.stickerId);
        parcel.writeByte(this.isCommerce ? (byte) 1 : (byte) 0);
        parcel.writeString(this.inspirationId);
        parcel.writeByte(this.hashtagNewStyle ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isJoinMode ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ugcSchema);
    }

    public int getCityCode() {
        return this.cityCode;
    }

    public String getCityName() {
        return this.cityName;
    }

    public String getHashtagId() {
        return this.hashtagId;
    }

    public String getHashtagName() {
        return this.hashtagName;
    }

    public String getStickerId() {
        return this.stickerId;
    }

    public boolean isCommerce() {
        return this.isCommerce;
    }

    public HashtagStruct() {
        this.hashtagId = "";
        this.hashtagName = "";
        this.cityName = "";
        this.stickerId = "";
        this.inspirationId = "";
    }

    public void setCityCode(int i) {
        this.cityCode = i;
    }

    public void setCityName(String str) {
        this.cityName = str;
    }

    public void setCommerce(boolean z) {
        this.isCommerce = z;
    }

    public void setHashtagId(String str) {
        this.hashtagId = str;
    }

    public void setHashtagName(String str) {
        this.hashtagName = str;
    }

    public void setStickerId(String str) {
        this.stickerId = str;
    }

    public HashtagStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        this.hashtagId = "";
        this.hashtagName = "";
        this.cityName = "";
        this.stickerId = "";
        this.inspirationId = "";
        this.hashtagId = parcel.readString();
        this.hashtagName = parcel.readString();
        this.cityCode = parcel.readInt();
        this.cityName = parcel.readString();
        this.stickerId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isCommerce = z;
        this.inspirationId = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hashtagNewStyle = z2;
        this.isJoinMode = parcel.readByte() != 0;
        this.ugcSchema = parcel.readString();
    }

    public HashtagStruct(String str, String str2) {
        this.cityName = "";
        this.stickerId = "";
        this.inspirationId = "";
        this.hashtagId = str;
        this.hashtagName = str2;
    }
}
