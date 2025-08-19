package com.ss.android.ugc.aweme.search.model;

import X.C1181130gjU;
import X.C1IUN;
import X.InterfaceC1171580gU5;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.model.contentfilter.ContentFilterResultParam;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class SearchResultParam implements Serializable, Cloneable {
    public static final long serialVersionUID = 1;
    public transient JSONObject a;
    public int activityCode;
    public String baseKeyword;
    public String boxImprId;
    public String clientEngineExtra;
    public String clientServerExtra;
    public String clientServerPassForOnce;
    public String currentRenderItemDataId;
    public String currentRenderItemDataIds;
    public boolean deepSearch;
    public int deepThink;
    public int disableForecast;
    public int doubleColumnMode;
    public int doubleSingleSwitchTimes;
    public Map<Integer, String> dynamicTabSort;
    public Map<String, Object> ecomBtmMap;
    public String ecomSearchAllPassThrough;
    public String ecomSearchPassThrough;
    public String enterMethod;
    public String enterType;
    public String envType;
    public String extra;
    public String extraCommentSearch;
    public FilterOption filterOption;
    public Boolean firstPassiveSearch;
    public int fragmentCode;
    public String fromAlaSrc;
    public String fromCardId;
    public String fromDocType;
    public String fromLogId;
    public String fromSearchResultId;
    public String generalGoodAladdinWords;
    public String generalGoodClickArea;
    public String gsTabContent;
    public String gsTabId;
    public String guideSearchBaseWord;
    public boolean hotspotWeakHideStyle;
    public String iconType;
    public UrlModel imageSearchInfo;
    public int index;
    public Boolean isAfterLocate;
    public boolean isDirectJump;
    public boolean isFromCommodityGuideSearch;
    public boolean isFromHangingWordSearch;
    public boolean isFromPredict;
    public Boolean isFromUserTraining;
    public boolean isHidden;
    public boolean isOffsite;
    public boolean isOpenNewSearchContainer;
    public String keyword;
    public String lastChannel;
    public String lastSearchDocType;
    public String lastSearchGroupId;
    public CommodityResultParam mCommodityResultParam;
    public ContentFilterResultParam mContentFilterResultParam;
    public SearchTimeParam mTimeParam;
    public int manualSearchTriggerType;
    public NearbyPageType nearbyPageType;
    public String originSearchId;
    public String preSearchKeyword;
    public String preSearchResultId;
    public String predictId;
    public String prefetchType;
    public String previousTabForPressPredict;
    public String qrecImprId;
    public String qrecQueryId;
    public QueryContentType queryContentType;
    public QueryCorrectInfo queryCorrectInfo;
    public Map<String, String> rebackParams;
    public String respFrom;
    public String saleStyle;
    public String saleTextContent;
    public String saleType;
    public String scrollTo;
    public SearchEnterParam searchEnterParam;
    public Boolean searchResultBack;
    public long searchSendTime;
    public int showGold;
    public String spuId;
    public String subChannel;
    public String sugType;
    public String tabName;
    public String targetTab;
    public String toastExtra;
    public String tokenType;
    public String transEventExtra;
    public int vosDuration;
    public String vosId;
    public int vosSoftVad;
    public String vosTouchType;
    public String widgetWordsReason;
    public String wordReason;
    public String wordType;
    public String searchFrom = "";
    public int needCorrect = 1;
    public boolean needPrefetch = true;
    public int gsTabPosition = -1;
    public int deepThinkPre = -1;
    public String enterPageType = "other";
    public String doubleColumnModeScene = "";
    public String feedTabFrom = "";
    public List<String> keywordList = new ArrayList();
    public String rawKeywordList = null;
    public Map<String, Object> extraInfo = null;
    public String suggestWordsExtra = null;

    public String getBaseKeyword() {
        return this.baseKeyword;
    }

    public String getBoxImprId() {
        return this.boxImprId;
    }

    public String getClientEngineExtra() {
        return this.clientEngineExtra;
    }

    public String getClientServerExtra() {
        return this.clientServerExtra;
    }

    public String getClientServerPassForOnce() {
        return this.clientServerPassForOnce;
    }

    public String getCurrentRenderItemDataId() {
        return this.currentRenderItemDataId;
    }

    public String getCurrentRenderItemDataIds() {
        return this.currentRenderItemDataIds;
    }

    public boolean getDeepSearch() {
        return this.deepSearch;
    }

    public int getDeepThink() {
        return this.deepThink;
    }

    public int getDeepThinkPre() {
        return this.deepThinkPre;
    }

    public int getDisableForecast() {
        return this.disableForecast;
    }

    public int getDoubleColumnMode() {
        return this.doubleColumnMode;
    }

    public String getDoubleColumnModeScene() {
        return this.doubleColumnModeScene;
    }

    public int getDoubleSingleSwitchTimes() {
        return this.doubleSingleSwitchTimes;
    }

    public Map<String, Object> getEcomBtmMap() {
        return this.ecomBtmMap;
    }

    public String getEcomSearchAllPassThrough() {
        return this.ecomSearchAllPassThrough;
    }

    public String getEcomSearchPassThrough() {
        return this.ecomSearchPassThrough;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public String getEnterPageType() {
        return this.enterPageType;
    }

    public String getEnterType() {
        return this.enterType;
    }

    public String getEnvType() {
        return this.envType;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getExtraCommentSearch() {
        return this.extraCommentSearch;
    }

    public Map<String, Object> getExtraInfo() {
        return this.extraInfo;
    }

    public String getFeedTabFrom() {
        return this.feedTabFrom;
    }

    public FilterOption getFilterOption() {
        return this.filterOption;
    }

    public Boolean getFirstPassiveSearch() {
        return this.firstPassiveSearch;
    }

    public String getFromAlaSrc() {
        return this.fromAlaSrc;
    }

    public String getFromCardId() {
        return this.fromCardId;
    }

    public String getFromDocType() {
        return this.fromDocType;
    }

    public String getFromLogId() {
        return this.fromLogId;
    }

    public String getFromSearchResultId() {
        return this.fromSearchResultId;
    }

    public String getGeneralGoodAladdinWords() {
        return this.generalGoodAladdinWords;
    }

    public String getGeneralGoodClickArea() {
        return this.generalGoodClickArea;
    }

    public String getGsTabContent() {
        return this.gsTabContent;
    }

    public String getGsTabId() {
        return this.gsTabId;
    }

    public int getGsTabPosition() {
        return this.gsTabPosition;
    }

    public String getIconType() {
        return this.iconType;
    }

    public UrlModel getImageSearchInfo() {
        return this.imageSearchInfo;
    }

    public int getIndex() {
        return this.index;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public List<String> getKeywordList() {
        return this.keywordList;
    }

    public String getLastChannel() {
        return this.lastChannel;
    }

    public String getLastSearchDocType() {
        return this.lastSearchDocType;
    }

    public String getLastSearchGroupId() {
        return this.lastSearchGroupId;
    }

    public JSONObject getLynxExtra() {
        return this.a;
    }

    public int getManualSearchTriggerType() {
        return this.manualSearchTriggerType;
    }

    public int getNeedCorrect() {
        return this.needCorrect;
    }

    public boolean getNeedPrefetch() {
        return this.needPrefetch;
    }

    public String getOriginSearchId() {
        return this.originSearchId;
    }

    public String getPreSearchKeyword() {
        return this.preSearchKeyword;
    }

    public String getPreSearchResultId() {
        return this.preSearchResultId;
    }

    public String getPrefetchType() {
        return this.prefetchType;
    }

    public String getPreviousTabForPressPredict() {
        return this.previousTabForPressPredict;
    }

    public String getQrecImprId() {
        return this.qrecImprId;
    }

    public String getQrecQueryId() {
        return this.qrecQueryId;
    }

    public QueryContentType getQueryContentType() {
        return this.queryContentType;
    }

    public String getRawKeywordList() {
        return this.rawKeywordList;
    }

    public String getRespFrom() {
        return this.respFrom;
    }

    public String getSaleStyle() {
        return this.saleStyle;
    }

    public String getSaleTextContent() {
        return this.saleTextContent;
    }

    public String getSaleType() {
        return this.saleType;
    }

    public String getSearchFrom() {
        return this.searchFrom;
    }

    public Boolean getSearchResultBack() {
        return this.searchResultBack;
    }

    public long getSearchSendTime() {
        return this.searchSendTime;
    }

    public int getShowGold() {
        return this.showGold;
    }

    public String getSpuId() {
        return this.spuId;
    }

    public String getSubChannel() {
        return this.subChannel;
    }

    public String getSugType() {
        return this.sugType;
    }

    public String getSuggestWordsExtra() {
        return this.suggestWordsExtra;
    }

    public SearchTimeParam getTimeParam() {
        return this.mTimeParam;
    }

    public String getToastExtra() {
        return this.toastExtra;
    }

    public String getTokenType() {
        return this.tokenType;
    }

    public String getTransEventExtra() {
        return this.transEventExtra;
    }

    public String getUniquePredictId() {
        return this.predictId;
    }

    public int getVosDuration() {
        return this.vosDuration;
    }

    public String getVosId() {
        return this.vosId;
    }

    public int getVosSoftVad() {
        return this.vosSoftVad;
    }

    public String getVosTouchType() {
        return this.vosTouchType;
    }

    public String getWidgetWordsReason() {
        return this.widgetWordsReason;
    }

    public String getWordReason() {
        return this.wordReason;
    }

    public String getWordType() {
        return this.wordType;
    }

    public boolean isDirectJump() {
        return this.isDirectJump;
    }

    public boolean isFromPredict() {
        return this.isFromPredict;
    }

    public Boolean isFromUserTraining() {
        return this.isFromUserTraining;
    }

    public boolean isHidden() {
        return this.isHidden;
    }

    public boolean isOffsite() {
        return this.isOffsite;
    }

    public boolean isOpenNewSearchContainer() {
        return this.isOpenNewSearchContainer;
    }

    public String getGuideSearchBaseWord() {
        String str = this.guideSearchBaseWord;
        if (str == null) {
            return this.keyword;
        }
        return str;
    }

    public Boolean getHotspotWeakHideStyle() {
        return Boolean.valueOf(this.hotspotWeakHideStyle);
    }

    public void resetContentFilterResultParam() {
        this.mContentFilterResultParam = new ContentFilterResultParam();
    }

    public boolean fromHangingWordSearch() {
        return "hanging_word".equals(this.searchFrom);
    }

    public CommodityResultParam getCommodityResultParam() {
        if (this.mCommodityResultParam == null) {
            this.mCommodityResultParam = new CommodityResultParam();
        }
        return this.mCommodityResultParam;
    }

    public ContentFilterResultParam getContentFilterResultParam() {
        if (this.mContentFilterResultParam == null) {
            this.mContentFilterResultParam = new ContentFilterResultParam();
        }
        return this.mContentFilterResultParam;
    }

    public String getSearchSource() {
        if (!TextUtils.isEmpty(this.enterMethod)) {
            return this.enterMethod;
        }
        return this.searchFrom;
    }

    public Boolean isAfterLocate() {
        boolean zBooleanValue = this.isAfterLocate.booleanValue();
        this.isAfterLocate = Boolean.FALSE;
        return Boolean.valueOf(zBooleanValue);
    }

    public boolean isFromCommodityGuideSearch() {
        if (!this.isFromCommodityGuideSearch && !fromGuideSearch()) {
            return false;
        }
        return true;
    }

    public boolean isFromHangingWordSearch() {
        if (!this.isFromHangingWordSearch && !fromHangingWordSearch()) {
            return false;
        }
        return true;
    }

    public boolean isManualSearch() {
        return InterfaceC1171580gU5.LIZIZ.contains(getSearchSource());
    }

    public boolean fromGuideSearch() {
        if (!"guide_search".equals(this.searchFrom) && !"guide_search_feedbar_multi".equals(this.searchFrom)) {
            return false;
        }
        return true;
    }

    public String getSearchEnterFromSecond() {
        SearchEnterParam searchEnterParam = this.searchEnterParam;
        if (searchEnterParam != null && !TextUtils.isEmpty(searchEnterParam.getEnterFromSecond())) {
            return this.searchEnterParam.getEnterFromSecond();
        }
        return "";
    }

    public SearchEnterParam getSearchEnterParam() {
        if (this.searchEnterParam == null) {
            C1181130gjU.LJ("SearchResultParam", "searchEnterParam is null, get From currentSearchPageEnterParam");
            this.searchEnterParam = C1IUN.LIZJ.LLIIIILZ();
        }
        return this.searchEnterParam;
    }

    public String getSearchPreviousPage() {
        SearchEnterParam searchEnterParam = this.searchEnterParam;
        if (searchEnterParam != null && !TextUtils.isEmpty(searchEnterParam.getPreviousPage())) {
            return this.searchEnterParam.getPreviousPage();
        }
        return "";
    }

    public String getRebackParams() {
        Map<String, String> map = this.rebackParams;
        String json = null;
        if (map != null && !map.isEmpty()) {
            try {
                json = new Gson().toJson(this.rebackParams);
                return json;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea34", "greb2p", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return json;
    }

    public String getSearchEnterFromPage() {
        SearchEnterParam searchEnterParam = this.searchEnterParam;
        if (searchEnterParam != null && !TextUtils.isEmpty(searchEnterParam.getEnterSearchFrom())) {
            return this.searchEnterParam.getEnterSearchFrom();
        }
        return "";
    }

    public SearchResultParam() {
        Boolean bool = Boolean.FALSE;
        this.isAfterLocate = bool;
        this.firstPassiveSearch = bool;
        this.disableForecast = 0;
        this.vosId = null;
        this.vosTouchType = null;
        this.searchResultBack = null;
        this.imageSearchInfo = null;
        this.queryContentType = null;
        this.deepSearch = false;
        this.searchSendTime = 0L;
        this.envType = null;
        C1IUN c1iun = C1IUN.LIZJ;
        this.searchEnterParam = c1iun.LLIIIILZ();
        this.clientEngineExtra = c1iun.LLLLLL().appendSeriesInfo(null, this.searchEnterParam);
    }

    public SearchResultParam copy() {
        try {
            return (SearchResultParam) clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea34", "cop", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.keyword = this.keyword;
            searchResultParam.index = this.index;
            searchResultParam.tabName = this.tabName;
            searchResultParam.activityCode = this.activityCode;
            searchResultParam.fragmentCode = this.fragmentCode;
            searchResultParam.enterMethod = this.enterMethod;
            searchResultParam.filterOption = this.filterOption;
            searchResultParam.guideSearchBaseWord = this.guideSearchBaseWord;
            searchResultParam.isOpenNewSearchContainer = this.isOpenNewSearchContainer;
            searchResultParam.searchFrom = this.searchFrom;
            searchResultParam.sugType = this.sugType;
            searchResultParam.needCorrect = this.needCorrect;
            searchResultParam.mCommodityResultParam = this.mCommodityResultParam;
            searchResultParam.mContentFilterResultParam = this.mContentFilterResultParam;
            searchResultParam.tokenType = this.tokenType;
            searchResultParam.subChannel = this.subChannel;
            searchResultParam.lastChannel = this.lastChannel;
            searchResultParam.clientServerPassForOnce = this.clientServerPassForOnce;
            return searchResultParam;
        }
    }

    public SearchResultParam deepCopy() {
        SearchResultParam searchResultParamCopy = copy();
        ContentFilterResultParam contentFilterResultParam = this.mContentFilterResultParam;
        if (contentFilterResultParam != null) {
            searchResultParamCopy.mContentFilterResultParam = contentFilterResultParam.copy();
        }
        CommodityResultParam commodityResultParam = this.mCommodityResultParam;
        if (commodityResultParam != null) {
            searchResultParamCopy.mCommodityResultParam = commodityResultParam.copy();
        }
        if (this.dynamicTabSort != null) {
            HashMap map = new HashMap();
            searchResultParamCopy.dynamicTabSort = map;
            map.putAll(this.dynamicTabSort);
        }
        if (this.a != null) {
            try {
                searchResultParamCopy.a = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.a));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea34", "deecop", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        FilterOption filterOption = this.filterOption;
        if (filterOption != null) {
            searchResultParamCopy.filterOption = filterOption.copy();
        }
        if (this.ecomBtmMap != null) {
            HashMap map2 = new HashMap();
            searchResultParamCopy.ecomBtmMap = map2;
            map2.putAll(this.ecomBtmMap);
        }
        ArrayList arrayList = new ArrayList();
        searchResultParamCopy.keywordList = arrayList;
        arrayList.addAll(this.keywordList);
        if (this.extraInfo != null) {
            HashMap map3 = new HashMap();
            searchResultParamCopy.extraInfo = map3;
            map3.putAll(this.extraInfo);
        }
        QueryCorrectInfo queryCorrectInfo = this.queryCorrectInfo;
        if (queryCorrectInfo != null) {
            searchResultParamCopy.queryCorrectInfo = queryCorrectInfo.copy();
        }
        if (this.rebackParams != null) {
            HashMap map4 = new HashMap();
            searchResultParamCopy.rebackParams = map4;
            map4.putAll(this.rebackParams);
        }
        return searchResultParamCopy;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchResultParam{searchFrom='");
        sb.append(this.searchFrom);
        sb.append('\'');
        sb.append(", isOpenNewSearchContainer=");
        sb.append(this.isOpenNewSearchContainer);
        sb.append(", enterMethod='");
        sb.append(this.enterMethod);
        sb.append('\'');
        sb.append(", searchEnterParam=");
        sb.append(this.searchEnterParam);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", targetTab='");
        sb.append(this.targetTab);
        sb.append('\'');
        sb.append(", tokenType='");
        sb.append(this.tokenType);
        sb.append('\'');
        sb.append(", sugType='");
        sb.append(this.sugType);
        sb.append('\'');
        sb.append(", needCorrect=");
        sb.append(this.needCorrect);
        sb.append(", filterOption=");
        sb.append(this.filterOption);
        sb.append(", keyword='");
        sb.append(this.keyword);
        sb.append('\'');
        sb.append(", guideSearchBaseWord='");
        sb.append(this.guideSearchBaseWord);
        sb.append('\'');
        sb.append(", extraCommentSearch='");
        sb.append(this.extraCommentSearch);
        sb.append('\'');
        sb.append(", toastExtra='");
        sb.append(this.toastExtra);
        sb.append('\'');
        sb.append(", needPrefetch=");
        sb.append(this.needPrefetch);
        sb.append(", isDirectJump=");
        sb.append(this.isDirectJump);
        sb.append(", mCommodityResultParam=");
        sb.append(this.mCommodityResultParam);
        sb.append(", mTimeParam=");
        sb.append(this.mTimeParam);
        sb.append(", mContentFilterResultParam='");
        sb.append(this.mContentFilterResultParam);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryUpdateClientEngineExtra() throws org.json.JSONException {
        /*
            r9 = this;
            int r1 = X.C228800nj.LIZ
            r0 = 1
            if (r1 == r0) goto L18
            r0 = 2
            if (r1 == r0) goto L15
            r0 = 3
            if (r1 == r0) goto L12
            com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource r1 = com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource.NONE
        Ld:
            com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource r0 = com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource.NONE
            if (r1 != r0) goto L1b
            return
        L12:
            com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource r1 = com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource.BOTH
            goto Ld
        L15:
            com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource r1 = com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource.SCHEMA
            goto Ld
        L18:
            com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource r1 = com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource.NATIVE
            goto Ld
        L1b:
            java.lang.String r0 = X.C1171560gU3.LIZ()
            boolean r0 = r0.isEmpty()
            java.lang.String r7 = "pitaya_upload_info"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "trucliengex"
            java.lang.String r3 = "c.s.a.u.aw.sea.mo.sea34"
            java.lang.String r8 = ""
            if (r0 != 0) goto L48
            com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource r0 = com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource.SCHEMA
            if (r1 == r0) goto L48
            java.lang.String r2 = X.C1171560gU3.LIZ()
        L39:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L9a
            java.lang.String r0 = "{}"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L9a
            goto L7b
        L48:
            com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource r0 = com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource.NATIVE
            if (r1 == r0) goto L79
            java.lang.String r0 = r9.transEventExtra
            if (r0 == 0) goto L79
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L79
            java.lang.String r1 = r9.transEventExtra     // Catch: java.lang.Exception -> L75
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.JsonParseUtils.LIZJ(r1, r0)     // Catch: java.lang.Exception -> L75
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L75
            java.lang.Object r0 = r1.get(r7)     // Catch: java.lang.Exception -> L75
            boolean r0 = r0 instanceof java.util.Map     // Catch: java.lang.Exception -> L75
            if (r0 == 0) goto L79
            java.lang.String r0 = "aweme_ecom_search_refresh"
            java.lang.Object r2 = r1.getOrDefault(r0, r8)     // Catch: java.lang.Exception -> L75
            boolean r0 = r2 instanceof java.lang.String     // Catch: java.lang.Exception -> L75
            if (r0 == 0) goto L79
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L75
            goto L39
        L75:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L79:
            r2 = r8
            goto L39
        L7b:
            java.lang.String r0 = r9.clientEngineExtra     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto L8d
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L96
            java.lang.String r0 = r9.clientEngineExtra     // Catch: java.lang.Exception -> L96
            r1.<init>(r0)     // Catch: java.lang.Exception -> L96
            r1.putOpt(r7, r2)     // Catch: java.lang.Exception -> L96
            java.lang.String r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)     // Catch: java.lang.Exception -> L96
        L8d:
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> L96
            if (r0 != 0) goto L9a
            r9.clientEngineExtra = r8     // Catch: java.lang.Exception -> L96
            return
        L96:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.model.SearchResultParam.tryUpdateClientEngineExtra():void");
    }

    public SearchResultParam setBaseKeyword(String str) {
        this.baseKeyword = str;
        return this;
    }

    public SearchResultParam setBoxImprId(String str) {
        this.boxImprId = str;
        return this;
    }

    public void setClientServerExtra(String str) {
        this.clientServerExtra = str;
    }

    public void setClientServerPassForOnce(String str) {
        this.clientServerPassForOnce = str;
    }

    public void setCurrentRenderItemDataId(String str) {
        this.currentRenderItemDataId = str;
    }

    public SearchResultParam setDeepSearch(boolean z) {
        this.deepSearch = z;
        return this;
    }

    public SearchResultParam setDeepThink(int i) {
        this.deepThink = i;
        return this;
    }

    public SearchResultParam setDeepThinkPre(int i) {
        this.deepThinkPre = i;
        return this;
    }

    public SearchResultParam setDisableForecast(int i) {
        this.disableForecast = i;
        return this;
    }

    public void setDoubleColumnMode(int i) {
        this.doubleColumnMode = i;
    }

    public void setDoubleColumnModeScene(String str) {
        this.doubleColumnModeScene = str;
    }

    public void setDoubleSingleSwitchTimes(int i) {
        this.doubleSingleSwitchTimes = i;
    }

    public void setEcomBtmMap(Map<String, Object> map) {
        this.ecomBtmMap = map;
    }

    public void setEcomSearchAllPassThrough(String str) {
        this.ecomSearchAllPassThrough = str;
    }

    public void setEcomSearchPassThrough(String str) {
        this.ecomSearchPassThrough = str;
    }

    public SearchResultParam setEnterMethod(String str) {
        this.enterMethod = str;
        return this;
    }

    public SearchResultParam setEnterPageType(String str) {
        this.enterPageType = str;
        return this;
    }

    public SearchResultParam setEnterType(String str) {
        this.enterType = str;
        return this;
    }

    public SearchResultParam setEnvType(String str) {
        this.envType = str;
        return this;
    }

    public SearchResultParam setExtra(String str) {
        this.extra = str;
        return this;
    }

    public SearchResultParam setExtraCommentSearch(String str) {
        this.extraCommentSearch = str;
        return this;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.extraInfo = map;
    }

    public void setFeedTabFrom(String str) {
        this.feedTabFrom = str;
    }

    public SearchResultParam setFilterOption(FilterOption filterOption) {
        this.filterOption = filterOption;
        return this;
    }

    public SearchResultParam setFirstPassiveSearch(Boolean bool) {
        this.firstPassiveSearch = bool;
        return this;
    }

    public void setFromAlaSrc(String str) {
        this.fromAlaSrc = str;
    }

    public void setFromCardId(String str) {
        this.fromCardId = str;
    }

    public void setFromDocType(String str) {
        this.fromDocType = str;
    }

    public void setFromLogId(String str) {
        this.fromLogId = str;
    }

    public void setFromSearchResultId(String str) {
        this.fromSearchResultId = str;
    }

    public void setGeneralGoodAladdinWords(String str) {
        this.generalGoodAladdinWords = str;
    }

    public void setGeneralGoodClickArea(String str) {
        this.generalGoodClickArea = str;
    }

    public void setGsTabContent(String str) {
        this.gsTabContent = str;
    }

    public void setGsTabId(String str) {
        this.gsTabId = str;
    }

    public void setGsTabPosition(int i) {
        this.gsTabPosition = i;
    }

    public SearchResultParam setGuideSearchBaseWord(String str) {
        this.guideSearchBaseWord = str;
        return this;
    }

    public void setHidden(boolean z) {
        this.isHidden = z;
    }

    public SearchResultParam setIconType(String str) {
        this.iconType = str;
        return this;
    }

    public SearchResultParam setImageSearchInfo(UrlModel urlModel) {
        this.imageSearchInfo = urlModel;
        return this;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public void setIsAfterLocate(Boolean bool) {
        this.isAfterLocate = bool;
    }

    public SearchResultParam setIsDirectJump(boolean z) {
        this.isDirectJump = z;
        return this;
    }

    public void setIsFromCommodityGuideSearch(boolean z) {
        this.isFromCommodityGuideSearch = z;
    }

    public void setIsFromHangingWordSearch(boolean z) {
        this.isFromHangingWordSearch = z;
    }

    public void setIsFromPredict(boolean z) {
        this.isFromPredict = z;
    }

    public void setIsFromUserTraining(Boolean bool) {
        this.isFromUserTraining = bool;
    }

    public SearchResultParam setKeyword(String str) {
        this.keyword = str;
        return this;
    }

    public SearchResultParam setKeywordList(List<String> list) {
        this.keywordList = list;
        return this;
    }

    public void setLastChannel(String str) {
        this.lastChannel = str;
    }

    public SearchResultParam setLastSearchDocType(String str) {
        this.lastSearchDocType = str;
        return this;
    }

    public SearchResultParam setLastSearchGroupId(String str) {
        this.lastSearchGroupId = str;
        return this;
    }

    public void setLynxExtra(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public SearchResultParam setManualSearchTriggerType(int i) {
        this.manualSearchTriggerType = i;
        return this;
    }

    public SearchResultParam setNeedCorrect(int i) {
        this.needCorrect = i;
        return this;
    }

    public SearchResultParam setNeedPrefetch(boolean z) {
        this.needPrefetch = z;
        return this;
    }

    public void setOffsite(boolean z) {
        this.isOffsite = z;
    }

    public SearchResultParam setOpenNewSearchContainer(boolean z) {
        this.isOpenNewSearchContainer = z;
        return this;
    }

    public void setOriginSearchId(String str) {
        this.originSearchId = str;
    }

    public SearchResultParam setPreSearchKeyword(String str) {
        this.preSearchKeyword = str;
        return this;
    }

    public SearchResultParam setPreSearchResultId(String str) {
        this.preSearchResultId = str;
        return this;
    }

    public SearchResultParam setPrefetchType(String str) {
        this.prefetchType = str;
        return this;
    }

    public SearchResultParam setPreviousTabForPressPredict(String str) {
        this.previousTabForPressPredict = str;
        return this;
    }

    public SearchResultParam setQrecImprId(String str) {
        this.qrecImprId = str;
        return this;
    }

    public SearchResultParam setQrecQueryId(String str) {
        this.qrecQueryId = str;
        return this;
    }

    public SearchResultParam setQueryContentType(QueryContentType queryContentType) {
        this.queryContentType = queryContentType;
        return this;
    }

    public SearchResultParam setRawKeywordList(String str) {
        this.rawKeywordList = str;
        return this;
    }

    public SearchResultParam setRespFrom(String str) {
        this.respFrom = str;
        return this;
    }

    public void setSaleStyle(String str) {
        this.saleStyle = str;
    }

    public void setSaleTextContent(String str) {
        this.saleTextContent = str;
    }

    public void setSaleType(String str) {
        this.saleType = str;
    }

    public void setSearchResultBack(Boolean bool) {
        this.searchResultBack = bool;
    }

    public SearchResultParam setSearchSendTime(long j) {
        this.searchSendTime = j;
        return this;
    }

    public SearchResultParam setShowGold(int i) {
        this.showGold = i;
        return this;
    }

    public void setSpuId(String str) {
        this.spuId = str;
    }

    public SearchResultParam setSubChannel(String str) {
        this.subChannel = str;
        return this;
    }

    public SearchResultParam setSugType(String str) {
        this.sugType = str;
        return this;
    }

    public void setSuggestWordsExtra(String str) {
        this.suggestWordsExtra = str;
    }

    public SearchResultParam setTimeParam(SearchTimeParam searchTimeParam) {
        this.mTimeParam = searchTimeParam;
        return this;
    }

    public SearchResultParam setToastExtra(String str) {
        this.toastExtra = str;
        return this;
    }

    public SearchResultParam setTokenType(String str) {
        this.tokenType = str;
        return this;
    }

    public SearchResultParam setTransEventExtra(String str) {
        this.transEventExtra = str;
        return this;
    }

    public SearchResultParam setUniquePredictId(String str) {
        this.predictId = str;
        return this;
    }

    public SearchResultParam setVosDuration(int i) {
        this.vosDuration = i;
        return this;
    }

    public SearchResultParam setVosId(String str) {
        this.vosId = str;
        return this;
    }

    public void setVosSoftVad(int i) {
        this.vosSoftVad = i;
    }

    public SearchResultParam setVosTouchType(String str) {
        this.vosTouchType = str;
        return this;
    }

    public SearchResultParam setWidgetWordsReason(String str) {
        this.widgetWordsReason = str;
        return this;
    }

    public SearchResultParam setWordReason(String str) {
        this.wordReason = str;
        return this;
    }

    public SearchResultParam setWordType(String str) {
        this.wordType = str;
        return this;
    }

    public SearchResultParam setHotspotWeakHideStyle(Boolean bool) {
        this.hotspotWeakHideStyle = bool.booleanValue();
        return this;
    }

    public SearchResultParam setSearchEnterParam(SearchEnterParam searchEnterParam) {
        if (searchEnterParam != null) {
            this.searchEnterParam = searchEnterParam;
        }
        return this;
    }

    public void setClientEngineExtra(String str) {
        this.clientEngineExtra = C1IUN.LIZJ.LLLLLL().appendSeriesInfo(str, this.searchEnterParam);
    }

    public void setCurrentRenderItemDataIds(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.currentRenderItemDataIds = str;
        }
    }

    public static String getSearchEnterFromPage(SearchEnterParam searchEnterParam) {
        if (searchEnterParam != null && !TextUtils.isEmpty(searchEnterParam.getEnterSearchFrom())) {
            return searchEnterParam.getEnterSearchFrom();
        }
        return "";
    }

    public SearchResultParam setSearchFrom(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.searchFrom = str;
            ISearchService.Companion companion = ISearchService.LIZ;
            companion.getClass();
            ISearchService.Companion.LIZ(companion).a0(str);
        }
        return this;
    }

    public SearchResultParam setRebackParams(Map<String, String> map) {
        Map<String, String> map2;
        if (map == null || map.isEmpty() || ((map2 = this.rebackParams) != null && !map2.isEmpty())) {
            return this;
        }
        if (this.rebackParams == null) {
            this.rebackParams = new HashMap();
        }
        this.rebackParams.putAll(map);
        return this;
    }
}
