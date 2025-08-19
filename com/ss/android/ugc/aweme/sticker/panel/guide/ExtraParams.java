package com.ss.android.ugc.aweme.sticker.panel.guide;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;

/* loaded from: classes49.dex */
public class ExtraParams implements Parcelable {
    public static final Parcelable.Creator<ExtraParams> CREATOR = new Parcelable.Creator<ExtraParams>() { // from class: X.1Hjl
        @Override // android.os.Parcelable.Creator
        public final ExtraParams[] newArray(int i) {
            return new ExtraParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ExtraParams createFromParcel(Parcel parcel) {
            return new ExtraParams(parcel);
        }
    };

    @SerializedName("clickable_open_url")
    public String clickableOpenUrl;

    @SerializedName("clickable_web_url")
    public String clickableWebUrl;

    @SerializedName("gif_type")
    public int gifType;

    @SerializedName("interaction_icon")
    public String interactionIcon;

    @SerializedName("interaction_text")
    public String interactionText;

    @SerializedName("interaction_type")
    public int interactionType;

    @SerializedName("interaction_url")
    public String interactionUrl;

    @SerializedName("lottie_type")
    public int lottieType;

    @SerializedName("manual_close")
    public int manualClose;

    @SerializedName("prop_offline_toast")
    public String offlineToast;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ExtraParams() {
    }

    public String getClickableOpenUrl() {
        return this.clickableOpenUrl;
    }

    public String getClickableWebUrl() {
        return this.clickableWebUrl;
    }

    public String getInteractionIcon() {
        return this.interactionIcon;
    }

    public String getInteractionText() {
        return this.interactionText;
    }

    public int getInteractionType() {
        return this.interactionType;
    }

    public String getInteractionUrl() {
        return this.interactionUrl;
    }

    public String getOfflineToast() {
        return this.offlineToast;
    }

    public boolean isGifValid() {
        int i = this.gifType;
        if (1 == i || 2 == i) {
            return true;
        }
        return false;
    }

    public boolean isLottieValid() {
        int i = this.lottieType;
        if (1 == i || 2 == i) {
            return true;
        }
        return false;
    }

    public boolean isUrlInteractionStickerValid() {
        if (this.interactionType == 1 && !TextUtils.isEmpty(this.interactionText)) {
            if (!TextUtils.isEmpty(this.interactionUrl) || !TextUtils.isEmpty(this.clickableOpenUrl) || !TextUtils.isEmpty(this.clickableWebUrl)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void setClickableOpenUrl(String str) {
        this.clickableOpenUrl = str;
    }

    public void setClickableWebUrl(String str) {
        this.clickableWebUrl = str;
    }

    public void setInteractionIcon(String str) {
        this.interactionIcon = str;
    }

    public void setInteractionText(String str) {
        this.interactionText = str;
    }

    public void setInteractionType(int i) {
        this.interactionType = i;
    }

    public void setInteractionUrl(String str) {
        this.interactionUrl = str;
    }

    public void setOfflineToast(String str) {
        this.offlineToast = str;
    }

    public ExtraParams(Parcel parcel) {
        this.gifType = parcel.readInt();
        this.interactionType = parcel.readInt();
        this.interactionText = parcel.readString();
        this.interactionIcon = parcel.readString();
        this.interactionUrl = parcel.readString();
        this.clickableOpenUrl = parcel.readString();
        this.clickableWebUrl = parcel.readString();
        this.offlineToast = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.gifType);
        parcel.writeInt(this.interactionType);
        parcel.writeString(this.interactionText);
        parcel.writeString(this.interactionIcon);
        parcel.writeString(this.interactionUrl);
        parcel.writeString(this.clickableOpenUrl);
        parcel.writeString(this.clickableWebUrl);
        parcel.writeString(this.offlineToast);
    }
}
