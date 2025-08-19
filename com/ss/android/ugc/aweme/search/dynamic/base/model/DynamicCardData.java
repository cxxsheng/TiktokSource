package com.ss.android.ugc.aweme.search.dynamic.base.model;

import X.AbstractC881080Yad;
import X.C0YXZ;
import X.C0YYE;
import X.C887740YlN;
import X.InterfaceC1204960hLv;
import X.InterfaceC1331780keT;
import X.InterfaceC869200XwZ;
import X.InterfaceC888570Ymi;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.patch.PatchElement;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.discover.mixfeed.LogControl;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendShowStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLayoutTypeExp;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData;
import com.ss.android.ugc.aweme.search.gson.OrgJSONObjectAdapter;
import com.ss.android.ugc.aweme.search.model.CardProtocalStruct;
import com.ss.android.ugc.aweme.search.model.ISearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.SearchCardTypeId;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.card.FeedbackData;
import com.ss.android.ugc.aweme.search.model.card.HostData;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.ugc.android.cachalot.api.ICommonSubBusinessData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class DynamicCardData extends SearchDynamicPatch implements ISearchData, C0YXZ, FeedbackData, InterfaceC888570Ymi, C0YYE, InterfaceC1331780keT, IDynamicServerData, ICommonSubBusinessData, ISearchPrefetchResource, InterfaceC1204960hLv {

    @SerializedName("conversation_id")
    public String _conversationId;

    @SerializedName("conversation_info")
    public AiConversationSearchInfo _conversationInfo;

    @SerializedName("need_save_history")
    public Integer _needSaveHistory;

    @SerializedName("use_client_style")
    public Boolean _use_client_style;

    @SerializedName("ala_src")
    public String alaSrc;

    @SerializedName("bytesync_data")
    public List<String> bytesyncData;

    @SerializedName("card_type_id")
    public SearchCardTypeId cardExtra;
    public boolean cardHeightPosted;

    @SerializedName("card_id")
    public final String cardId;
    public ReadableMap commonData;

    @SerializedName("doc_type")
    public int docType;
    public transient ChannelLogData e;
    public transient boolean f;

    @SerializedName("fold_id")
    public String foldId;

    @SerializedName("fold_id_list")
    public List<String> foldIdList;

    @Expose(deserialize = false, serialize = false)
    public transient Map<Object, ? extends Set<String>> h;
    public HostData hostDataF;

    @SerializedName("impression_server_log")
    public JsonObject impressionServerLog;
    public String inFeedAwemeId;

    @SerializedName("is_fold")
    public Boolean isFold;

    @SerializedName("is_from_ai")
    public boolean isFromAI;

    @SerializedName("is_from_feed")
    public boolean isFromFeed;
    public boolean isFromPreload;

    @SerializedName("item_pitaya_param")
    @JsonAdapter(OrgJSONObjectAdapter.class)
    public JSONObject itemPitayaParam;
    public transient PopularRecommendData j;
    public transient PopularRecommendShowStatus k;

    @SerializedName("like_list")
    public List<? extends User> likeList;
    public ReadableMap logExtraFromHorizontal;
    public LogPbBean logPbBean;
    public String mCardIdInOut;

    @SerializedName("card_protocal_struct")
    public CardProtocalStruct mCardProtocalStruct;
    public boolean mIsFullSpan;

    @SerializedName("log_control")
    public LogControl mLogControl;
    public boolean mNeedDoubleColumnUpperDivider;
    public boolean mNeedSkipRank;
    public String mRequestId;

    @SerializedName("prefetch_resource")
    public final SearchPrefetchResource mSearchPrefetchResource;

    @SerializedName("log_data")
    public Map<String, String> mServerLogData;

    @SerializedName("subcard_common_data")
    public Map<String, ? extends Object> mSubcardCommonData;

    @SerializedName("ops")
    public PatchElement patchOps;

    @SerializedName("pre_real_card_name")
    public String preRealCardName;

    @SerializedName("provider_doc_id_str")
    public final String providerDocIdStr;

    @SerializedName("ai_search_real_time_req")
    public JsonObject realTimeReq;

    @SerializedName("send_back")
    public String sendBack;

    @SerializedName("skip_bytesync")
    public boolean skipBytesync;

    @SerializedName("ui_info")
    public SearchCardUiInfo uiInfo;

    @SerializedName("web_load_use_height")
    public Integer webLoadUseHeight;

    @SerializedName("with_bytesync")
    public boolean withByteSync;
    public transient SearchDynamicPatch c = this;
    public Integer statusHistoryLynxCard = -1;

    @SerializedName("provider_doc_id")
    public long providerDocId = -1;

    @SerializedName("fp")
    public String fpStr = "";
    public transient int d = -1;
    public int rankInSubList = -1;
    public int totalCountInParent = -1;
    public int parentRank = -1;
    public int rank = -1;
    public boolean needDivider = true;
    public transient DynamicDataType g = DynamicDataType.LYNX;
    public int mLayoutType = -1;
    public Map<String, String> mParentLayoutInfo = new LinkedHashMap();
    public int page = -1;

    @SerializedName("show_type")
    public String showType = "new_load";
    public final transient C887740YlN i = new AbstractC881080Yad() { // from class: X.0YlN
        public final boolean LIZJ = true;

        @Override // X.AbstractC881080Yad
        public final boolean LIZ() {
            return this.LIZJ;
        }
    };

    @Override // com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData
    public Object getBusinessData() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.FeedbackData
    public String getFeedbackUrl() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.FeedbackData
    public InterfaceC869200XwZ getSearchCardInfo_() {
        return null;
    }

    @Override // X.C0YXZ
    public boolean isLynx() {
        return true;
    }

    @Override // X.InterfaceC1204960hLv
    public Boolean checkIsFold() {
        return this.isFold;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public String getAlaSrc() {
        return this.alaSrc;
    }

    public final List<String> getBytesyncData() {
        return this.bytesyncData;
    }

    public final boolean getCardHeightPosted() {
        return this.cardHeightPosted;
    }

    public String getCardId() {
        return this.cardId;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public String getCardIdInOut() {
        return this.mCardIdInOut;
    }

    @Override // X.C0YYE
    public int getCardRankInSubList() {
        return this.rankInSubList;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public AbstractC881080Yad getCardStatusContext() {
        return this.i;
    }

    @Override // X.C0YYE
    public int getCardTotalCountInParent() {
        return this.totalCountInParent;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public SearchCardTypeId getCardTypeId() {
        return this.cardExtra;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public ChannelLogData getChannelLogData() {
        return this.e;
    }

    public final ReadableMap getCommonDataMap() {
        return this.commonData;
    }

    @Override // X.InterfaceC1204960hLv
    public String getConversationId() {
        return this._conversationId;
    }

    @Override // X.InterfaceC1204960hLv
    public AiConversationSearchInfo getConversationInfo() {
        return this._conversationInfo;
    }

    public final DynamicDataType getDataType() {
        return this.g;
    }

    public final Map<Object, Set<String>> getDirtyFields() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public int getDocType() {
        return this.docType;
    }

    public final int getDoubleColumnLayoutType() {
        return this.d;
    }

    public final SearchDynamicPatch getDynamicPatch() {
        return this.c;
    }

    public final String getFoldId() {
        return this.foldId;
    }

    public final List<String> getFoldIdList() {
        return this.foldIdList;
    }

    @Override // com.ss.ugc.android.cachalot.api.ICommonSubBusinessData
    public String getFp() {
        return this.fpStr;
    }

    public final String getFpStr() {
        return this.fpStr;
    }

    public final boolean getFromChunk() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public HostData getHostData() {
        return this.hostDataF;
    }

    public final HostData getHostDataF() {
        return this.hostDataF;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public JsonObject getImpressionJsonObject() {
        return this.impressionServerLog;
    }

    public final JsonObject getImpressionServerLog() {
        return this.impressionServerLog;
    }

    public final String getInFeedAwemeId() {
        return this.inFeedAwemeId;
    }

    public final JSONObject getItemPitayaParam() {
        return this.itemPitayaParam;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public int getLayoutType() {
        return this.mLayoutType;
    }

    public final List<User> getLikeList() {
        return this.likeList;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public LogControl getLogControl() {
        return this.mLogControl;
    }

    public final ReadableMap getLogExtraMap() {
        return this.logExtraFromHorizontal;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public final CardProtocalStruct getMCardProtocalStruct() {
        return this.mCardProtocalStruct;
    }

    public final AbstractC881080Yad getMCardStatusContext() {
        return this.i;
    }

    public final LogControl getMLogControl() {
        return this.mLogControl;
    }

    public final boolean getMNeedSkipRank() {
        return this.mNeedSkipRank;
    }

    public final boolean getNeedDivider() {
        return this.needDivider;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public boolean getNeedDoubleColumnUpperDivider() {
        return this.mNeedDoubleColumnUpperDivider;
    }

    @Override // X.InterfaceC888570Ymi
    public boolean getNeedSkipRank() {
        return this.mNeedSkipRank;
    }

    @Override // com.ss.ugc.android.cachalot.api.ICommonSubBusinessData
    public PatchElement getOps() {
        return this.patchOps;
    }

    public final int getPage() {
        return this.page;
    }

    public Map<String, String> getParentLayoutInfo() {
        return this.mParentLayoutInfo;
    }

    public final int getParentRank() {
        return this.parentRank;
    }

    public final PatchElement getPatchOps() {
        return this.patchOps;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public PopularRecommendData getPopularRecommendData() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public PopularRecommendShowStatus getPopularRecommendShowStatus() {
        return this.k;
    }

    public final String getPreRealCardName() {
        return this.preRealCardName;
    }

    @Override // com.ss.android.ugc.aweme.search.model.ISearchPrefetchResource
    public SearchPrefetchResource getPrefetchResource() {
        return this.mSearchPrefetchResource;
    }

    public final long getProviderDocId() {
        return this.providerDocId;
    }

    public final String getProviderDocIdStr() {
        return this.providerDocIdStr;
    }

    public final int getRank() {
        return this.rank;
    }

    public final int getRankInSubList() {
        return this.rankInSubList;
    }

    public final JsonObject getRealTimeReq() {
        return this.realTimeReq;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.mRequestId;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.FeedbackData
    public SearchCardUiInfo getSearchCardUiInfo() {
        return this.uiInfo;
    }

    @Override // X.C0YXZ
    public SearchDynamicPatch getSearchDynamicPatch() {
        return this.c;
    }

    public final String getSendBack() {
        return this.sendBack;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public String getSendBackStr() {
        return this.sendBack;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData, com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public Map<String, String> getServerLogData() {
        return this.mServerLogData;
    }

    public final String getShowType() {
        return this.showType;
    }

    public final boolean getSkipBytesync() {
        return this.skipBytesync;
    }

    public final Integer getStatusHistoryLynxCard() {
        return this.statusHistoryLynxCard;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public Map<String, Object> getSubcardCommonData() {
        return this.mSubcardCommonData;
    }

    public final int getTotalCountInParent() {
        return this.totalCountInParent;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public SearchCardUiInfo getUIInfo() {
        return this.uiInfo;
    }

    public final SearchCardUiInfo getUiInfo() {
        return this.uiInfo;
    }

    public final Integer getWebLoadUseHeight() {
        return this.webLoadUseHeight;
    }

    public final boolean getWithByteSync() {
        return this.withByteSync;
    }

    public final String get_conversationId() {
        return this._conversationId;
    }

    public final AiConversationSearchInfo get_conversationInfo() {
        return this._conversationInfo;
    }

    public final Integer get_needSaveHistory() {
        return this._needSaveHistory;
    }

    public final Boolean get_use_client_style() {
        return this._use_client_style;
    }

    public final Boolean isFold() {
        return this.isFold;
    }

    public final boolean isFromAI() {
        return this.isFromAI;
    }

    public final boolean isFromFeed() {
        return this.isFromFeed;
    }

    public final boolean isFromPreload() {
        return this.isFromPreload;
    }

    @Override // X.InterfaceC1204960hLv
    public String obtainFoldId() {
        return this.foldId;
    }

    @Override // X.C0YYE
    public SearchCardUiInfo obtainUiInfo() {
        return this.uiInfo;
    }

    @Override // X.C0YYE
    public boolean enableCardQuality() {
        return !this.isFromAI;
    }

    public SearchAdData getAdData() {
        return getAdData();
    }

    public final List<String> getByteSyncData() {
        List<String> list = this.bytesyncData;
        if (list != null) {
            return list;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.model.SearchDynamicPatch, com.ss.android.ugc.aweme.search.model.card.FeedbackData
    public boolean isShowFeedback() {
        return super.isShowFeedback();
    }

    public final String getGeneralCardName() {
        SearchCardTypeId searchCardTypeId = this.cardExtra;
        if (searchCardTypeId != null) {
            return searchCardTypeId.getCardName();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData
    public String getTypeName() {
        SearchDynamicPatch searchDynamicPatch = this.c;
        if (searchDynamicPatch != null) {
            return searchDynamicPatch.getCardTypeName();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData
    public String getUrl() {
        SearchDynamicPatch searchDynamicPatch = this.c;
        if (searchDynamicPatch != null) {
            return searchDynamicPatch.getSchema();
        }
        return null;
    }

    @Override // X.InterfaceC1204960hLv
    public boolean isUseClientStyle() {
        return Intrinsics.areEqual(this._use_client_style, Boolean.TRUE);
    }

    @Override // X.InterfaceC1204960hLv
    public boolean needSaveHistory() {
        Integer num = this._needSaveHistory;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public boolean isFullSpan() {
        if (SearchLayoutTypeExp.INSTANCE.isOpen()) {
            if (this.mLayoutType == 1) {
                return true;
            }
            return false;
        }
        return this.mIsFullSpan;
    }

    public final void noDivider() {
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo == null) {
            SearchCardUiInfo searchCardUiInfo2 = new SearchCardUiInfo();
            searchCardUiInfo2.setHideDivider(1);
            this.uiInfo = searchCardUiInfo2;
            return;
        }
        searchCardUiInfo.setHideDivider(1);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch
    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int i;
        int i2;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14 = ((super.hashCode() * 31) + getAwemeIndex()) * 31;
        String waterfallLayoutSchema = getWaterfallLayoutSchema();
        int iHashCode15 = 0;
        if (waterfallLayoutSchema != null) {
            iHashCode = waterfallLayoutSchema.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = (iHashCode14 + iHashCode) * 31;
        String waterfallLayoutSingleSchema = getWaterfallLayoutSingleSchema();
        if (waterfallLayoutSingleSchema != null) {
            iHashCode2 = waterfallLayoutSingleSchema.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i4 = (i3 + iHashCode2) * 31;
        String str = this.fallbackLynxSchema;
        if (str != null) {
            iHashCode3 = str.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int filteredInVideoDetail = (((i4 + iHashCode3) * 31) + getFilteredInVideoDetail()) * 31;
        Map<String, Object> map = this.subcardCommonData;
        if (map != null) {
            iHashCode4 = map.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i5 = (filteredInVideoDetail + iHashCode4) * 31;
        JSONObject rawDataJson = getRawDataJson();
        if (rawDataJson != null) {
            iHashCode5 = rawDataJson.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i6 = (i5 + iHashCode5) * 31;
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo != null) {
            iHashCode6 = searchCardUiInfo.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (i6 + iHashCode6) * 31;
        Map<String, String> map2 = this.mServerLogData;
        if (map2 != null) {
            iHashCode7 = map2.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i8 = (i7 + iHashCode7) * 31;
        Map<String, ? extends Object> map3 = this.mSubcardCommonData;
        if (map3 != null) {
            iHashCode8 = map3.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i9 = (i8 + iHashCode8) * 31;
        List<? extends User> list = this.likeList;
        if (list != null) {
            iHashCode9 = list.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i10 = (i9 + iHashCode9) * 31;
        LogPbBean logPbBean = getLogPbBean();
        if (logPbBean != null) {
            iHashCode10 = logPbBean.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i11 = (i10 + iHashCode10) * 31;
        ChannelLogData channelLogData = this.e;
        if (channelLogData != null) {
            iHashCode11 = channelLogData.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i12 = (((((((((i11 + iHashCode11) * 31) + this.rankInSubList) * 31) + this.totalCountInParent) * 31) + this.parentRank) * 31) + this.rank) * 31;
        int i13 = 1231;
        if (this.needDivider) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i14 = (i12 + i) * 31;
        if (this.f) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i15 = (i14 + i2) * 31;
        ReadableMap readableMap = this.commonData;
        if (readableMap != null) {
            iHashCode12 = readableMap.hashCode();
        } else {
            iHashCode12 = 0;
        }
        int i16 = (i15 + iHashCode12) * 31;
        ReadableMap readableMap2 = this.logExtraFromHorizontal;
        if (readableMap2 != null) {
            iHashCode13 = readableMap2.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int i17 = (i16 + iHashCode13) * 31;
        LogControl logControl = this.mLogControl;
        if (logControl != null) {
            iHashCode15 = logControl.hashCode();
        }
        int i18 = (i17 + iHashCode15) * 31;
        if (!this.cardHeightPosted) {
            i13 = 1237;
        }
        return i18 + i13;
    }

    public void setAlaSrc(String str) {
        this.alaSrc = str;
    }

    public final void setBytesyncData(List<String> list) {
        this.bytesyncData = list;
    }

    public final void setCardHeightPosted(boolean z) {
        this.cardHeightPosted = z;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setCardIdInOut(String str) {
        this.mCardIdInOut = str;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public void setChannelLogData(ChannelLogData channelLogData) {
        this.e = channelLogData;
    }

    public final void setCommonDataMap(ReadableMap readableMap) {
        this.commonData = readableMap;
    }

    @Override // X.InterfaceC1204960hLv
    public void setConversationId(String str) {
        this._conversationId = str;
    }

    @Override // X.InterfaceC1204960hLv
    public void setConversationInfo(AiConversationSearchInfo aiConversationSearchInfo) {
        this._conversationInfo = aiConversationSearchInfo;
    }

    public final void setDirtyFields(Map<Object, ? extends Set<String>> map) {
        this.h = map;
    }

    public void setDocType(int i) {
        this.docType = i;
    }

    public final void setDoubleColumnLayoutType(int i) {
        this.d = i;
    }

    public final void setDynamicPatch(SearchDynamicPatch searchDynamicPatch) {
        this.c = searchDynamicPatch;
    }

    public final void setFold(Boolean bool) {
        this.isFold = bool;
    }

    public final void setFoldId(String str) {
        this.foldId = str;
    }

    public final void setFoldIdList(List<String> list) {
        this.foldIdList = list;
    }

    public final void setFpStr(String str) {
        this.fpStr = str;
    }

    public final void setFromAI(boolean z) {
        this.isFromAI = z;
    }

    public final void setFromChunk(boolean z) {
        this.f = z;
    }

    public final void setFromFeed(boolean z) {
        this.isFromFeed = z;
    }

    public final void setFromPreload(boolean z) {
        this.isFromPreload = z;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setFullSpan(boolean z) {
        this.mIsFullSpan = z;
    }

    public final void setHostDataF(HostData hostData) {
        this.hostDataF = hostData;
    }

    public final void setImpressionServerLog(JsonObject jsonObject) {
        this.impressionServerLog = jsonObject;
    }

    public final void setInFeedAwemeId(String str) {
        this.inFeedAwemeId = str;
    }

    public final void setItemPitayaParam(JSONObject jSONObject) {
        this.itemPitayaParam = jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setLayoutType(int i) {
        this.mLayoutType = i;
    }

    public final void setLikeList(List<? extends User> list) {
        this.likeList = list;
    }

    public void setLogControl(LogControl logControl) {
        this.mLogControl = logControl;
    }

    public final void setLogExtraMap(ReadableMap readableMap) {
        this.logExtraFromHorizontal = readableMap;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setLogPbBean(LogPbBean logPbBean) {
        this.logPbBean = logPbBean;
    }

    public final void setMCardProtocalStruct(CardProtocalStruct cardProtocalStruct) {
        this.mCardProtocalStruct = cardProtocalStruct;
    }

    public final void setMLogControl(LogControl logControl) {
        this.mLogControl = logControl;
    }

    public final void setMNeedSkipRank(boolean z) {
        this.mNeedSkipRank = z;
    }

    public final void setNeedDivider(boolean z) {
        this.needDivider = z;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setNeedDoubleColumnUpperDivider(boolean z) {
        this.mNeedDoubleColumnUpperDivider = z;
    }

    @Override // X.InterfaceC888570Ymi
    public void setNeedSkipRank(boolean z) {
        this.mNeedSkipRank = z;
    }

    public final void setPage(int i) {
        this.page = i;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setParentLayoutInfo(Map<String, String> map) {
        this.mParentLayoutInfo = map;
    }

    public final void setParentRank(int i) {
        this.parentRank = i;
    }

    public final void setPatchOps(PatchElement patchElement) {
        this.patchOps = patchElement;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setPopularRecommendData(PopularRecommendData popularRecommendData) {
        this.j = popularRecommendData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setPopularRecommendShowStatus(PopularRecommendShowStatus popularRecommendShowStatus) {
        this.k = popularRecommendShowStatus;
    }

    public final void setPreRealCardName(String str) {
        this.preRealCardName = str;
    }

    public final void setProviderDocId(long j) {
        this.providerDocId = j;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setRankInSubList(int i) {
        this.rankInSubList = i;
    }

    public final void setRealTimeReq(JsonObject jsonObject) {
        this.realTimeReq = jsonObject;
    }

    public final void setSendBack(String str) {
        this.sendBack = str;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public void setSendBackStr(String str) {
        this.sendBack = str;
    }

    public void setServerLogData(Map<String, String> map) {
        this.mServerLogData = map;
    }

    public final void setSkipBytesync(boolean z) {
        this.skipBytesync = z;
    }

    public final void setStatusHistoryLynxCard(Integer num) {
        this.statusHistoryLynxCard = num;
    }

    public void setSubcardCommonData(Map<String, ? extends Object> map) {
        this.mSubcardCommonData = map;
    }

    public final void setTotalCountInParent(int i) {
        this.totalCountInParent = i;
    }

    public final void setUiInfo(SearchCardUiInfo searchCardUiInfo) {
        this.uiInfo = searchCardUiInfo;
    }

    public final void setWebLoadUseHeight(Integer num) {
        this.webLoadUseHeight = num;
    }

    public final void setWithByteSync(boolean z) {
        this.withByteSync = z;
    }

    public final void set_conversationId(String str) {
        this._conversationId = str;
    }

    public final void set_conversationInfo(AiConversationSearchInfo aiConversationSearchInfo) {
        this._conversationInfo = aiConversationSearchInfo;
    }

    public final void set_needSaveHistory(Integer num) {
        this._needSaveHistory = num;
    }

    public final void set_use_client_style(Boolean bool) {
        this._use_client_style = bool;
    }

    public final void setDataType(DynamicDataType dynamicDataType) {
        Intrinsics.checkNotNullParameter(dynamicDataType, "<set-?>");
        this.g = dynamicDataType;
    }

    public void setSaveHistory(int i) {
        this._needSaveHistory = Integer.valueOf(i);
    }

    public final void setShowType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showType = str;
    }

    @Override // X.InterfaceC1204960hLv
    public void setUseClientStyle(boolean z) {
        this._use_client_style = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC1204960hLv
    public void updateIsFold(boolean z) {
        this.isFold = Boolean.valueOf(z);
    }

    @Override // X.C0YYE
    public void setAlignStyleLayout(int i) {
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo == null) {
            searchCardUiInfo = new SearchCardUiInfo();
            this.uiInfo = searchCardUiInfo;
        }
        searchCardUiInfo.setAlignStyleLayout(i);
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public String getSchemaCompat(boolean z) {
        SearchCardUiInfo searchCardUiInfo;
        String waterfallLayoutSchema;
        if (z && (searchCardUiInfo = getSearchCardUiInfo()) != null && searchCardUiInfo.isWaterfallLayout() == 1) {
            SearchDynamicPatch searchDynamicPatch = this.c;
            if (searchDynamicPatch != null && (waterfallLayoutSchema = searchDynamicPatch.getWaterfallLayoutSchema()) != null) {
                return waterfallLayoutSchema;
            }
            SearchDynamicPatch searchDynamicPatch2 = this.c;
            if (searchDynamicPatch2 != null) {
                return searchDynamicPatch2.getSchema();
            }
        } else {
            SearchDynamicPatch searchDynamicPatch3 = this.c;
            if (searchDynamicPatch3 != null) {
                return searchDynamicPatch3.getSchema();
            }
        }
        return null;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        this.mRequestId = str;
        SearchDynamicPatch searchDynamicPatch = this.c;
        if (searchDynamicPatch != null && searchDynamicPatch.getAwemeList() != null) {
            SearchDynamicPatch searchDynamicPatch2 = this.c;
            Intrinsics.checkNotNull(searchDynamicPatch2);
            for (Aweme aweme : searchDynamicPatch2.getAwemeList()) {
                if (aweme != null) {
                    aweme.setRequestId(str);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch
    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(DynamicCardData.class, cls) || !super.equals(obj)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData");
        DynamicCardData dynamicCardData = (DynamicCardData) obj;
        if (getAwemeIndex() == dynamicCardData.getAwemeIndex() && getFilteredInVideoDetail() == dynamicCardData.getFilteredInVideoDetail() && Intrinsics.areEqual(getWaterfallLayoutSchema(), dynamicCardData.getWaterfallLayoutSchema()) && Intrinsics.areEqual(getWaterfallLayoutSingleSchema(), dynamicCardData.getWaterfallLayoutSingleSchema()) && Intrinsics.areEqual(this.fallbackLynxSchema, dynamicCardData.fallbackLynxSchema) && Intrinsics.areEqual(this.uiInfo, dynamicCardData.uiInfo) && Intrinsics.areEqual(this.mServerLogData, dynamicCardData.mServerLogData) && Intrinsics.areEqual(this.mSubcardCommonData, dynamicCardData.mSubcardCommonData) && Intrinsics.areEqual(this.likeList, dynamicCardData.likeList) && Intrinsics.areEqual(getLogPbBean(), dynamicCardData.getLogPbBean()) && Intrinsics.areEqual(this.e, dynamicCardData.e) && this.rankInSubList == dynamicCardData.rankInSubList && this.totalCountInParent == dynamicCardData.totalCountInParent && this.parentRank == dynamicCardData.parentRank && this.rank == dynamicCardData.rank && this.needDivider == dynamicCardData.needDivider && this.f == dynamicCardData.f && Intrinsics.areEqual(this.commonData, dynamicCardData.commonData) && Intrinsics.areEqual(this.logExtraFromHorizontal, dynamicCardData.logExtraFromHorizontal) && Intrinsics.areEqual(this.mLogControl, dynamicCardData.mLogControl) && this.cardHeightPosted == dynamicCardData.cardHeightPosted) {
            return true;
        }
        return false;
    }
}
