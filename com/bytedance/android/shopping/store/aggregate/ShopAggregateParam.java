package com.bytedance.android.shopping.store.aggregate;

import com.bytedance.android.shopping.store.home.api.StoreBaseParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopAggregateParam extends StoreBaseParam {
    public String categoryId;
    public String classificationTabType;
    public String entranceInfo;
    public String metaInfo;
    public Integer pageHeightPercent;
    public String pageParams;
    public String pageVersion;
    public int productCnt;
    public final String secShopId;
    public int selectIndex;
    public String shopId;
    public boolean showAddCart;
    public String sourceBtmToken;
    public String tabLabel;
    public String tabName;
    public String tabNameSecond;
    public String tagData;

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getClassificationTabType() {
        return this.classificationTabType;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getMetaInfo() {
        return this.metaInfo;
    }

    public final Integer getPageHeightPercent() {
        return this.pageHeightPercent;
    }

    public final String getPageParams() {
        return this.pageParams;
    }

    public final String getPageVersion() {
        return this.pageVersion;
    }

    public final int getProductCnt() {
        return this.productCnt;
    }

    public final String getSecShopId() {
        return this.secShopId;
    }

    public final int getSelectIndex() {
        return this.selectIndex;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final boolean getShowAddCart() {
        return this.showAddCart;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getTabLabel() {
        return this.tabLabel;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTabNameSecond() {
        return this.tabNameSecond;
    }

    public final String getTagData() {
        return this.tagData;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setClassificationTabType(String str) {
        this.classificationTabType = str;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setMetaInfo(String str) {
        this.metaInfo = str;
    }

    public final void setPageHeightPercent(Integer num) {
        this.pageHeightPercent = num;
    }

    public final void setPageParams(String str) {
        this.pageParams = str;
    }

    public final void setPageVersion(String str) {
        this.pageVersion = str;
    }

    public final void setProductCnt(int i) {
        this.productCnt = i;
    }

    public final void setSelectIndex(int i) {
        this.selectIndex = i;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShowAddCart(boolean z) {
        this.showAddCart = z;
    }

    public final void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public final void setTabNameSecond(String str) {
        this.tabNameSecond = str;
    }

    public final void setTagData(String str) {
        this.tagData = str;
    }

    public final void setTabLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabLabel = str;
    }

    public ShopAggregateParam(String secShopId) {
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        this.secShopId = secShopId;
        this.pageHeightPercent = 73;
        this.tabLabel = "";
    }
}
