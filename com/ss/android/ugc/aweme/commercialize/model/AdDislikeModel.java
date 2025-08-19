package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class AdDislikeModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdDislikeModel> CREATOR = new C445510HSg(AdDislikeModel.class);

    @SerializedName("dislike_url")
    public String adxUrl;

    @SerializedName("banner_url")
    public String bannerUrl;

    @SerializedName("freq_control")
    public DislikeFreqControl freqControl;

    @SerializedName("label_clickable")
    public boolean labelClickable;

    @SerializedName("name")
    public String name;

    @SerializedName("style_type")
    public int styleType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.adxUrl);
        parcel.writeByte(this.labelClickable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.styleType);
        parcel.writeString(this.bannerUrl);
        parcel.writeParcelable(this.freqControl, i);
    }

    public final String getAdxUrl() {
        return this.adxUrl;
    }

    public final String getBannerUrl() {
        return this.bannerUrl;
    }

    public final DislikeFreqControl getFreqControl() {
        return this.freqControl;
    }

    public final boolean getLabelClickable() {
        return this.labelClickable;
    }

    public final String getName() {
        return this.name;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public AdDislikeModel() {
        this.bannerUrl = "";
    }

    public final void setAdxUrl(String str) {
        this.adxUrl = str;
    }

    public final void setBannerUrl(String str) {
        this.bannerUrl = str;
    }

    public final void setFreqControl(DislikeFreqControl dislikeFreqControl) {
        this.freqControl = dislikeFreqControl;
    }

    public final void setLabelClickable(boolean z) {
        this.labelClickable = z;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setStyleType(int i) {
        this.styleType = i;
    }

    public AdDislikeModel(Parcel parcel) {
        boolean z;
        this.bannerUrl = "";
        this.name = parcel.readString();
        this.adxUrl = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.labelClickable = z;
        this.styleType = parcel.readInt();
        this.bannerUrl = parcel.readString();
        this.freqControl = (DislikeFreqControl) parcel.readParcelable(DislikeFreqControl.class.getClassLoader());
    }

    public final String getDislikeUrl(int i) {
        if (!TextUtils.isEmpty(this.adxUrl)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.adxUrl);
            sb.append("&is_long_press=");
            sb.append(i);
            sb.append("&enter_from=");
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return null;
    }
}
