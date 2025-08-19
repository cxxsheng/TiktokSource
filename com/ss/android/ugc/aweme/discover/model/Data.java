package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class Data implements Serializable, Parcelable {
    public static final Parcelable.Creator<Data> CREATOR = new C445510HSg(Data.class);

    @SerializedName("card_tags")
    public List<CardTag> cardTags;

    @SerializedName("common_tab_config")
    public List<HotspotTabConfig> commonTabConfig;

    @SerializedName("hotspot_tab_config")
    public List<HotspotTabConfig> hotSpotTabConfig;

    @SerializedName("recom_extra_info")
    public PopularRecommendConfig popularRecommendConfig;

    @SerializedName("rs_extra_info")
    public final RsExtraInfo rsExtraInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.rsExtraInfo, i);
        parcel.writeTypedList(this.cardTags);
        parcel.writeTypedList(this.hotSpotTabConfig);
        parcel.writeTypedList(this.commonTabConfig);
        parcel.writeParcelable(this.popularRecommendConfig, i);
    }

    public Data() {
    }

    public final List<CardTag> getCardTags() {
        return this.cardTags;
    }

    public final List<HotspotTabConfig> getCommonTabConfig() {
        return this.commonTabConfig;
    }

    public final List<HotspotTabConfig> getHotSpotTabConfig() {
        return this.hotSpotTabConfig;
    }

    public final PopularRecommendConfig getPopularRecommendConfig() {
        return this.popularRecommendConfig;
    }

    public final RsExtraInfo getRsExtraInfo() {
        return this.rsExtraInfo;
    }

    public final void setCardTags(List<CardTag> list) {
        this.cardTags = list;
    }

    public final void setCommonTabConfig(List<HotspotTabConfig> list) {
        this.commonTabConfig = list;
    }

    public final void setHotSpotTabConfig(List<HotspotTabConfig> list) {
        this.hotSpotTabConfig = list;
    }

    public final void setPopularRecommendConfig(PopularRecommendConfig popularRecommendConfig) {
        this.popularRecommendConfig = popularRecommendConfig;
    }

    public Data(Parcel parcel) {
        this.rsExtraInfo = (RsExtraInfo) parcel.readParcelable(RsExtraInfo.class.getClassLoader());
        this.cardTags = parcel.createTypedArrayList(CardTag.CREATOR);
        Parcelable.Creator<HotspotTabConfig> creator = HotspotTabConfig.CREATOR;
        this.hotSpotTabConfig = parcel.createTypedArrayList(creator);
        this.commonTabConfig = parcel.createTypedArrayList(creator);
        this.popularRecommendConfig = (PopularRecommendConfig) parcel.readParcelable(PopularRecommendConfig.class.getClassLoader());
    }
}
