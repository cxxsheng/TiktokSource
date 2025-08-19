package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class CommerceStickerInfo implements Serializable, Parcelable {

    @SerializedName("commerce_sticker_id")
    public long commerceStickerId;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("letters")
    public String letters;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("web_url")
    public String webUrl;

    @SerializedName("web_url_title")
    public String webUrlTitle;
    public static final Parcelable.Creator<CommerceStickerInfo> CREATOR = new C445510HSg(CommerceStickerInfo.class);
    public static final ProtoAdapter<CommerceStickerInfo> ADAPTER = new ProtobufAwemeCommerceStickerStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.commerceStickerId);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeString(this.letters);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.webUrlTitle);
    }

    public CommerceStickerInfo() {
    }

    public long getCommerceStickerId() {
        return this.commerceStickerId;
    }

    public UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public String getLetters() {
        return this.letters;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public String getWebUrlTitle() {
        return this.webUrlTitle;
    }

    public boolean enable() {
        if (this.iconUrl != null && !TextUtils.isEmpty(this.letters)) {
            if (TextUtils.isEmpty(this.webUrl) && TextUtils.isEmpty(this.openUrl)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public void setCommerceStickerId(long j) {
        this.commerceStickerId = j;
    }

    public void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public void setLetters(String str) {
        this.letters = str;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public void setWebUrlTitle(String str) {
        this.webUrlTitle = str;
    }

    public CommerceStickerInfo(Parcel parcel) {
        this.commerceStickerId = parcel.readLong();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.letters = parcel.readString();
        this.openUrl = parcel.readString();
        this.webUrl = parcel.readString();
        this.webUrlTitle = parcel.readString();
    }
}
