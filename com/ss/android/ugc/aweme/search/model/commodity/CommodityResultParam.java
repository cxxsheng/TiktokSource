package com.ss.android.ugc.aweme.search.model.commodity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class CommodityResultParam implements Serializable, Cloneable {
    public transient List<? extends JSONObject> a;
    public boolean clearLastFormat;
    public Map<String, ? extends Object> ecomBtmMap;
    public Map<String, ? extends Object> filterLogInfo;
    public String filterOptionId;
    public String filterOptionType;
    public boolean isBannerSearch;
    public boolean isBannerSelect;
    public boolean isSearchFromSort = true;
    public String mFilterOption;
    public String mFilterOptionListStr;
    public String mFilterOptionNum;
    public String mFilterOptionRank;
    public String mGuideSearchWord;
    public String mIsHidden;
    public Boolean mNeedAppendGuideSearchWord;
    public String mOriginSearchId;
    public String mSortBy;
    public String mSortParams;
    public String mTabSearchType;
    public String preTabSearchParams;
    public String resultsFormat;
    public String searchForceInsertInfo;

    public final boolean getClearLastFormat() {
        return this.clearLastFormat;
    }

    public final Map<String, Object> getEcomBtmMap() {
        return this.ecomBtmMap;
    }

    public final Map<String, Object> getFilterLogInfo() {
        return this.filterLogInfo;
    }

    public final String getFilterOption() {
        return this.mFilterOption;
    }

    public final String getFilterOptionId() {
        return this.filterOptionId;
    }

    public final String getFilterOptionListStr() {
        return this.mFilterOptionListStr;
    }

    public final String getFilterOptionNum() {
        return this.mFilterOptionNum;
    }

    public final String getFilterOptionRank() {
        return this.mFilterOptionRank;
    }

    public final String getFilterOptionType() {
        return this.filterOptionType;
    }

    public final String getGuideSearchWord() {
        return this.mGuideSearchWord;
    }

    public final boolean getIsBannerSearch() {
        return this.isBannerSearch;
    }

    public final boolean getIsBannerSelect() {
        return this.isBannerSelect;
    }

    public final String getIsHidden() {
        return this.mIsHidden;
    }

    public final String getOriginSearchId() {
        return this.mOriginSearchId;
    }

    public final String getPreTabSearchParams() {
        return this.preTabSearchParams;
    }

    public final String getResultsFormat() {
        return this.resultsFormat;
    }

    public final String getSearchForceInsertInfo() {
        return this.searchForceInsertInfo;
    }

    public final String getSortBy() {
        return this.mSortBy;
    }

    public final String getSortParams() {
        return this.mSortParams;
    }

    public final String getTabSearchType() {
        return this.mTabSearchType;
    }

    public final boolean isSearchFromSort() {
        return this.isSearchFromSort;
    }

    public Object clone() {
        return super.clone();
    }

    public final List<JSONObject> getFilterOptionTotalList() {
        List list = this.a;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final boolean needAppendGuideSearchWord() {
        Boolean bool = this.mNeedAppendGuideSearchWord;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final CommodityResultParam copy() {
        CommodityResultParam commodityResultParam = new CommodityResultParam();
        commodityResultParam.mOriginSearchId = this.mOriginSearchId;
        commodityResultParam.mSortParams = this.mSortParams;
        commodityResultParam.a = this.a;
        commodityResultParam.mSortBy = this.mSortBy;
        commodityResultParam.mFilterOption = this.mFilterOption;
        commodityResultParam.filterOptionId = this.filterOptionId;
        commodityResultParam.filterOptionType = this.filterOptionType;
        commodityResultParam.preTabSearchParams = this.preTabSearchParams;
        commodityResultParam.searchForceInsertInfo = this.searchForceInsertInfo;
        commodityResultParam.isSearchFromSort = this.isSearchFromSort;
        commodityResultParam.isBannerSearch = this.isBannerSearch;
        commodityResultParam.isBannerSelect = this.isBannerSelect;
        return commodityResultParam;
    }

    public final void setClearLastFormat(boolean z) {
        this.clearLastFormat = z;
    }

    public final void setEcomBtmMap(Map<String, ? extends Object> map) {
        this.ecomBtmMap = map;
    }

    public final void setFilterLogInfo(Map<String, ? extends Object> map) {
        this.filterLogInfo = map;
    }

    public final CommodityResultParam setFilterOption(String str) {
        this.mFilterOption = str;
        return this;
    }

    public final void setFilterOptionId(String str) {
        this.filterOptionId = str;
    }

    public final CommodityResultParam setFilterOptionListStr(String str) {
        this.mFilterOptionListStr = str;
        return this;
    }

    public final CommodityResultParam setFilterOptionNum(String str) {
        this.mFilterOptionNum = str;
        return this;
    }

    public final CommodityResultParam setFilterOptionRank(String str) {
        this.mFilterOptionRank = str;
        return this;
    }

    public final CommodityResultParam setFilterOptionTotalList(List<? extends JSONObject> list) {
        this.a = list;
        return this;
    }

    public final void setFilterOptionType(String str) {
        this.filterOptionType = str;
    }

    public final CommodityResultParam setGuideSearchWord(String str) {
        this.mGuideSearchWord = str;
        return this;
    }

    public final void setIsBannerSearch(boolean z) {
        this.isBannerSearch = z;
    }

    public final void setIsBannerSelect(boolean z) {
        this.isBannerSelect = z;
    }

    public final CommodityResultParam setIsHidden(String str) {
        this.mIsHidden = str;
        return this;
    }

    public final CommodityResultParam setNeedAppendGuideSearchWord(Boolean bool) {
        this.mNeedAppendGuideSearchWord = bool;
        return this;
    }

    public final CommodityResultParam setOriginSearchId(String str) {
        this.mOriginSearchId = str;
        return this;
    }

    public final void setSearchFromSort(boolean z) {
        this.isSearchFromSort = z;
    }

    public final CommodityResultParam setSortBy(String str) {
        this.mSortBy = str;
        return this;
    }

    public final CommodityResultParam setTabSearchType(String str) {
        this.mTabSearchType = str;
        return this;
    }

    public final CommodityResultParam setPreTabSearchParams(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.preTabSearchParams = params;
        return this;
    }

    public final CommodityResultParam setResultsFormat(String resultsFormat) {
        Intrinsics.checkNotNullParameter(resultsFormat, "resultsFormat");
        this.resultsFormat = resultsFormat;
        return this;
    }

    public final CommodityResultParam setSearchForceInsertInfo(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.searchForceInsertInfo = params;
        return this;
    }

    public final CommodityResultParam setSortParams(String str) {
        this.mSortParams = str;
        if (str == null) {
            setFilterOptionTotalList(null);
        }
        return this;
    }
}
