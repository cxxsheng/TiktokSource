package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes28.dex */
public final class ImageAdData implements Serializable, Parcelable {
    public static final Parcelable.Creator<ImageAdData> CREATOR = new C445510HSg(ImageAdData.class);

    @SerializedName("image_ad_type")
    public int adType;

    @SerializedName("change_color_position")
    public int changeColorPosition;

    @SerializedName("hide_desc_area")
    public boolean hideDescArea;

    @SerializedName("hide_native_card")
    public int hideNativeCard;

    @SerializedName("native_card_show_position")
    public int nativeCardShowPosition;

    @SerializedName("product_data_map")
    public Map<String, ImageProductData> productDataMap;

    @SerializedName("progress_bar_area")
    public List<ProgressBarConfig> progressBarAreaConfigs;

    @SerializedName("show_button_position")
    public int showButtonPosition;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.adType);
        parcel.writeInt(this.hideNativeCard);
        parcel.writeInt(this.nativeCardShowPosition);
        parcel.writeInt(this.showButtonPosition);
        parcel.writeInt(this.changeColorPosition);
        parcel.writeByte(this.hideDescArea ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.productDataMap);
        parcel.writeTypedList(this.progressBarAreaConfigs);
    }

    public final int getAdType() {
        return this.adType;
    }

    public final int getChangeColorPosition() {
        return this.changeColorPosition;
    }

    public final boolean getHideDescArea() {
        return this.hideDescArea;
    }

    public final int getHideNativeCard() {
        return this.hideNativeCard;
    }

    public final int getNativeCardShowPosition() {
        return this.nativeCardShowPosition;
    }

    public final Map<String, ImageProductData> getProductDataMap() {
        return this.productDataMap;
    }

    public final List<ProgressBarConfig> getProgressBarAreaConfigs() {
        return this.progressBarAreaConfigs;
    }

    public final int getShowButtonPosition() {
        return this.showButtonPosition;
    }

    public ImageAdData() {
        this.showButtonPosition = -1;
        this.changeColorPosition = -1;
    }

    public final void setAdType(int i) {
        this.adType = i;
    }

    public final void setChangeColorPosition(int i) {
        this.changeColorPosition = i;
    }

    public final void setHideDescArea(boolean z) {
        this.hideDescArea = z;
    }

    public final void setHideNativeCard(int i) {
        this.hideNativeCard = i;
    }

    public final void setNativeCardShowPosition(int i) {
        this.nativeCardShowPosition = i;
    }

    public final void setProductDataMap(Map<String, ImageProductData> map) {
        this.productDataMap = map;
    }

    public final void setProgressBarAreaConfigs(List<ProgressBarConfig> list) {
        this.progressBarAreaConfigs = list;
    }

    public final void setShowButtonPosition(int i) {
        this.showButtonPosition = i;
    }

    public ImageAdData(Parcel parcel) {
        boolean z;
        this.showButtonPosition = -1;
        this.changeColorPosition = -1;
        this.adType = parcel.readInt();
        this.hideNativeCard = parcel.readInt();
        this.nativeCardShowPosition = parcel.readInt();
        this.showButtonPosition = parcel.readInt();
        this.changeColorPosition = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hideDescArea = z;
        this.productDataMap = parcel.readHashMap(ImageAdData.class.getClassLoader());
        this.progressBarAreaConfigs = parcel.createTypedArrayList(ProgressBarConfig.CREATOR);
    }
}
