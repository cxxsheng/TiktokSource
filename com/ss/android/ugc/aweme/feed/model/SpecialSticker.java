package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class SpecialSticker implements Serializable, Parcelable {

    @SerializedName("compliance_data")
    public String complianceData;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("link")
    public String linkUrl;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("sticker_type")
    public int stickerType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public static final Parcelable.Creator<SpecialSticker> CREATOR = new C445510HSg(SpecialSticker.class);
    public static final ProtoAdapter<SpecialSticker> ADAPTER = new ProtobufSpecialStickerStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.stickerType);
        parcel.writeString(this.linkUrl);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.stickerId);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeString(this.complianceData);
    }

    public SpecialSticker() {
    }

    public String getComplianceData() {
        return this.complianceData;
    }

    public UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getStickerId() {
        return this.stickerId;
    }

    public int getStickerType() {
        return this.stickerType;
    }

    public String getTitle() {
        return this.title;
    }

    public void setComplianceData(String str) {
        this.complianceData = str;
    }

    public void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public void setStickerId(String str) {
        this.stickerId = str;
    }

    public void setStickerType(int i) {
        this.stickerType = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public SpecialSticker(Parcel parcel) {
        this.stickerType = parcel.readInt();
        this.linkUrl = parcel.readString();
        this.openUrl = parcel.readString();
        this.title = parcel.readString();
        this.stickerId = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.complianceData = parcel.readString();
    }
}
