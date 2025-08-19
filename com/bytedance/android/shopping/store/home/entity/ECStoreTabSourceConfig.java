package com.bytedance.android.shopping.store.home.entity;

import X.C599560NWt;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECStoreTabSourceConfig implements Serializable {
    public static final C599560NWt Companion = new C599560NWt();

    @SerializedName("activate_pick_type")
    public int activatePickType;

    @SerializedName("activate_sort_type")
    public Integer activeSortType;

    @SerializedName("activate_tab_type")
    public Integer activeTabType;

    @SerializedName("custom_id_type")
    public Integer customIdType;

    @SerializedName("custom_ids")
    public String customIds;

    @SerializedName("entrance_location")
    public String entranceLocation;

    @SerializedName("source_product_id")
    public String sourceProductId;

    @SerializedName("pre_store_group_type")
    public String storeGroupType;

    @SerializedName("pre_store_source_page")
    public String storeSourcePage;

    public final int getActivatePickType() {
        return this.activatePickType;
    }

    public final Integer getActiveSortType() {
        return this.activeSortType;
    }

    public final Integer getActiveTabType() {
        return this.activeTabType;
    }

    public final Integer getCustomIdType() {
        return this.customIdType;
    }

    public final String getCustomIds() {
        return this.customIds;
    }

    public final String getEntranceLocation() {
        return this.entranceLocation;
    }

    public final String getSourceProductId() {
        return this.sourceProductId;
    }

    public final String getStoreGroupType() {
        return this.storeGroupType;
    }

    public final String getStoreSourcePage() {
        return this.storeSourcePage;
    }

    public final void setActivatePickType(int i) {
        this.activatePickType = i;
    }

    public final void setActiveSortType(Integer num) {
        this.activeSortType = num;
    }

    public final void setActiveTabType(Integer num) {
        this.activeTabType = num;
    }

    public final void setCustomIdType(Integer num) {
        this.customIdType = num;
    }

    public final void setCustomIds(String str) {
        this.customIds = str;
    }

    public final void setEntranceLocation(String str) {
        this.entranceLocation = str;
    }

    public final void setSourceProductId(String str) {
        this.sourceProductId = str;
    }

    public final void setStoreGroupType(String str) {
        this.storeGroupType = str;
    }

    public final void setStoreSourcePage(String str) {
        this.storeSourcePage = str;
    }
}
