package com.bytedance.android.shopping.store.home.entity;

import X.C598520NSt;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECStoreProductListConfig implements Serializable {
    public static final C598520NSt Companion = new Object() { // from class: X.0NSt
    };
    public static final long serialVersionUID = 1;

    @SerializedName("click_products")
    public String clickProducts;

    @SerializedName("cursor")
    public Long cursor;

    @SerializedName("custom_id_type")
    public Integer customIdType;

    @SerializedName("custom_ids")
    public String customIds;

    @SerializedName("entrances")
    public String entrances;

    @SerializedName("goods_type")
    public Long goodsType;

    @SerializedName("key_word")
    public String keyWord;

    @SerializedName("material_id")
    public String materialId;

    @SerializedName("pass_through_api")
    public String passThroughApi;

    @SerializedName("pick_type")
    public Integer pickType;

    @SerializedName("select_params")
    public String selectParams;

    @SerializedName("shuffle_product_ids")
    public String shuffleProductIds;

    @SerializedName("size")
    public Long size;

    @SerializedName("sort")
    public Integer sort;

    @SerializedName("sort_type")
    public Long sortType;

    @SerializedName("tab_visit_his")
    public String tabVisitHis = "";

    @SerializedName("tmp_id")
    public String tmpId;

    @SerializedName("token")
    public String token;

    public final String getClickProducts() {
        return this.clickProducts;
    }

    public final Long getCursor() {
        return this.cursor;
    }

    public final Integer getCustomIdType() {
        return this.customIdType;
    }

    public final String getCustomIds() {
        return this.customIds;
    }

    public final String getEntrances() {
        return this.entrances;
    }

    public final Long getGoodsType() {
        return this.goodsType;
    }

    public final String getKeyWord() {
        return this.keyWord;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getPassThroughApi() {
        return this.passThroughApi;
    }

    public final Integer getPickType() {
        return this.pickType;
    }

    public final String getSelectParams() {
        return this.selectParams;
    }

    public final String getShuffleProductIds() {
        return this.shuffleProductIds;
    }

    public final Long getSize() {
        return this.size;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final Long getSortType() {
        return this.sortType;
    }

    public final String getTabVisitHis() {
        return this.tabVisitHis;
    }

    public final String getTmpId() {
        return this.tmpId;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setClickProducts(String str) {
        this.clickProducts = str;
    }

    public final void setCursor(Long l) {
        this.cursor = l;
    }

    public final void setCustomIdType(Integer num) {
        this.customIdType = num;
    }

    public final void setCustomIds(String str) {
        this.customIds = str;
    }

    public final void setEntrances(String str) {
        this.entrances = str;
    }

    public final void setGoodsType(Long l) {
        this.goodsType = l;
    }

    public final void setKeyWord(String str) {
        this.keyWord = str;
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setPassThroughApi(String str) {
        this.passThroughApi = str;
    }

    public final void setPickType(Integer num) {
        this.pickType = num;
    }

    public final void setSelectParams(String str) {
        this.selectParams = str;
    }

    public final void setShuffleProductIds(String str) {
        this.shuffleProductIds = str;
    }

    public final void setSize(Long l) {
        this.size = l;
    }

    public final void setSort(Integer num) {
        this.sort = num;
    }

    public final void setSortType(Long l) {
        this.sortType = l;
    }

    public final void setTabVisitHis(String str) {
        this.tabVisitHis = str;
    }

    public final void setTmpId(String str) {
        this.tmpId = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }
}
