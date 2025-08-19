package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class TabSetting implements Serializable, Parcelable {
    public static final Parcelable.Creator<TabSetting> CREATOR = new C445510HSg(TabSetting.class);

    @SerializedName("aggregation_tab")
    public AggregationTab aggregationTab;

    @SerializedName("brand_tab")
    public BrandTab brandTab;

    @SerializedName("enterprise_tab")
    public EnterpriseTab enterpriseTab;

    @SerializedName("hide_like_tab")
    public boolean hideLikeTab;

    @SerializedName("private_tab")
    public PrivateTab privateTab;

    @SerializedName("shop_tab")
    public ShopTab shopTab;

    @SerializedName("variety_tab")
    public VarietyTab varietyTab;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.hideLikeTab ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.brandTab, i);
        parcel.writeParcelable(this.enterpriseTab, i);
        parcel.writeParcelable(this.aggregationTab, i);
        parcel.writeParcelable(this.privateTab, i);
        parcel.writeParcelable(this.shopTab, i);
        parcel.writeParcelable(this.varietyTab, i);
    }

    public TabSetting() {
    }

    public AggregationTab getAggregationTab() {
        return this.aggregationTab;
    }

    public BrandTab getBrandTab() {
        return this.brandTab;
    }

    public EnterpriseTab getEnterpriseTab() {
        return this.enterpriseTab;
    }

    public PrivateTab getPrivateTab() {
        return this.privateTab;
    }

    public VarietyTab getVarietyTab() {
        return this.varietyTab;
    }

    public boolean isHideLikeTab() {
        return this.hideLikeTab;
    }

    public void setAggregationTab(AggregationTab aggregationTab) {
        this.aggregationTab = aggregationTab;
    }

    public void setBrandTab(BrandTab brandTab) {
        this.brandTab = brandTab;
    }

    public void setEnterpriseTab(EnterpriseTab enterpriseTab) {
        this.enterpriseTab = enterpriseTab;
    }

    public void setHideLikeTab(boolean z) {
        this.hideLikeTab = z;
    }

    public void setVarietyTab(VarietyTab varietyTab) {
        this.varietyTab = varietyTab;
    }

    public TabSetting(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hideLikeTab = z;
        this.brandTab = (BrandTab) parcel.readParcelable(BrandTab.class.getClassLoader());
        this.enterpriseTab = (EnterpriseTab) parcel.readParcelable(EnterpriseTab.class.getClassLoader());
        this.aggregationTab = (AggregationTab) parcel.readParcelable(AggregationTab.class.getClassLoader());
        this.privateTab = (PrivateTab) parcel.readParcelable(PrivateTab.class.getClassLoader());
        this.shopTab = (ShopTab) parcel.readParcelable(ShopTab.class.getClassLoader());
        this.varietyTab = (VarietyTab) parcel.readParcelable(VarietyTab.class.getClassLoader());
    }
}
