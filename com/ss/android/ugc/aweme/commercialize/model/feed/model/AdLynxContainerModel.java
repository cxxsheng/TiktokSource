package com.ss.android.ugc.aweme.commercialize.model.feed.model;

import X.C1573180qvp;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.utils.JsonToStringAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes26.dex */
public final class AdLynxContainerModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdLynxContainerModel> CREATOR = new C445510HSg(AdLynxContainerModel.class);
    public static final C1573180qvp Companion = new Object() { // from class: X.0qvp
    };

    @Expose(deserialize = false, serialize = false)
    public transient String a;
    public transient boolean b;

    @SerializedName("button_style")
    public int buttonStyle;

    @SerializedName("egg_type")
    public int eggType;

    @SerializedName("feed_card_type")
    public Integer feedCardType;

    @SerializedName("font_scale_type")
    public Integer fontScaleType;

    @SerializedName("gecko_info_list")
    public List<AdLynxGeckoInfo> geckoInfoList;

    @SerializedName("lynx_raw_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String lynxRawData;

    @SerializedName("lynx_type")
    public int lynxType;

    @SerializedName("page_height")
    public float pageHeight;

    @SerializedName("is_quick_slide")
    public boolean quickSlide;

    @SerializedName("quick_slide_params")
    public String quickSlideParams;

    @SerializedName("scene_type")
    public int sceneType;

    @SerializedName("show_button_color_seconds")
    public int showButtonColorSeconds;

    @SerializedName("show_button_seconds")
    public int showButtonSeconds;

    @SerializedName("template_url")
    public String templateUrl;

    @SerializedName("web_icon_url")
    public UrlModel webIconUrl;

    @SerializedName("z_index_type")
    public int zIndexType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.lynxType);
        parcel.writeString(this.templateUrl);
        parcel.writeString(this.lynxRawData);
        parcel.writeInt(this.buttonStyle);
        parcel.writeInt(this.zIndexType);
        parcel.writeInt(this.showButtonColorSeconds);
        parcel.writeInt(this.showButtonSeconds);
        parcel.writeTypedList(this.geckoInfoList);
        parcel.writeByte(this.quickSlide ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.webIconUrl, i);
        parcel.writeInt(this.eggType);
        parcel.writeString(this.quickSlideParams);
        parcel.writeFloat(this.pageHeight);
        parcel.writeInt(this.sceneType);
        if (this.feedCardType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.feedCardType.intValue());
        }
        if (this.fontScaleType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.fontScaleType.intValue());
        }
    }

    public final int getButtonStyle() {
        return this.buttonStyle;
    }

    public final int getEggType() {
        return this.eggType;
    }

    public final Integer getFeedCardType() {
        return this.feedCardType;
    }

    public final Integer getFontScaleType() {
        return this.fontScaleType;
    }

    public final List<AdLynxGeckoInfo> getGeckoInfoList() {
        return this.geckoInfoList;
    }

    public final String getLynxRawData() {
        return this.lynxRawData;
    }

    public final int getLynxType() {
        return this.lynxType;
    }

    public final float getPageHeight() {
        return this.pageHeight;
    }

    public final boolean getQuickSlide() {
        return this.quickSlide;
    }

    public final String getQuickSlideParams() {
        return this.quickSlideParams;
    }

    public final String getRefer() {
        return this.a;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final int getShowButtonColorSeconds() {
        return this.showButtonColorSeconds;
    }

    public final int getShowButtonSeconds() {
        return this.showButtonSeconds;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final UrlModel getWebIconUrl() {
        return this.webIconUrl;
    }

    public final int getZIndexType() {
        return this.zIndexType;
    }

    public final boolean isFastSlideBind() {
        return this.b;
    }

    public AdLynxContainerModel() {
        this.pageHeight = 0.413f;
        this.fontScaleType = 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx_type:");
        sb.append(this.lynxType);
        sb.append(",template_url:");
        sb.append(this.templateUrl);
        sb.append(",lynx_raw_data:");
        sb.append(this.lynxRawData);
        sb.append(",button_style:");
        sb.append(this.buttonStyle);
        sb.append(",scene_type:");
        sb.append(this.sceneType);
        return StringBuilderCache.release(sb);
    }

    public final void setButtonStyle(int i) {
        this.buttonStyle = i;
    }

    public final void setEggType(int i) {
        this.eggType = i;
    }

    public final void setFastSlideBind(boolean z) {
        this.b = z;
    }

    public final void setFeedCardType(Integer num) {
        this.feedCardType = num;
    }

    public final void setFontScaleType(Integer num) {
        this.fontScaleType = num;
    }

    public final void setGeckoInfoList(List<AdLynxGeckoInfo> list) {
        this.geckoInfoList = list;
    }

    public final void setLynxRawData(String str) {
        this.lynxRawData = str;
    }

    public final void setLynxType(int i) {
        this.lynxType = i;
    }

    public final void setPageHeight(float f) {
        this.pageHeight = f;
    }

    public final void setQuickSlide(boolean z) {
        this.quickSlide = z;
    }

    public final void setQuickSlideParams(String str) {
        this.quickSlideParams = str;
    }

    public final void setRefer(String str) {
        this.a = str;
    }

    public final void setSceneType(int i) {
        this.sceneType = i;
    }

    public final void setShowButtonColorSeconds(int i) {
        this.showButtonColorSeconds = i;
    }

    public final void setShowButtonSeconds(int i) {
        this.showButtonSeconds = i;
    }

    public final void setTemplateUrl(String str) {
        this.templateUrl = str;
    }

    public final void setWebIconUrl(UrlModel urlModel) {
        this.webIconUrl = urlModel;
    }

    public final void setZIndexType(int i) {
        this.zIndexType = i;
    }

    public AdLynxContainerModel(Parcel parcel) {
        this.pageHeight = 0.413f;
        this.fontScaleType = 0;
        this.lynxType = parcel.readInt();
        this.templateUrl = parcel.readString();
        this.lynxRawData = parcel.readString();
        this.buttonStyle = parcel.readInt();
        this.zIndexType = parcel.readInt();
        this.showButtonColorSeconds = parcel.readInt();
        this.showButtonSeconds = parcel.readInt();
        this.geckoInfoList = parcel.createTypedArrayList(AdLynxGeckoInfo.CREATOR);
        this.quickSlide = parcel.readByte() != 0;
        this.webIconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.eggType = parcel.readInt();
        this.quickSlideParams = parcel.readString();
        this.pageHeight = parcel.readFloat();
        this.sceneType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.feedCardType = null;
        } else {
            this.feedCardType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.fontScaleType = null;
        } else {
            this.fontScaleType = Integer.valueOf(parcel.readInt());
        }
    }
}
