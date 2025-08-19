package com.ss.android.ugc.aweme.search.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes22.dex */
public class HotSpotParam implements Serializable, Cloneable {
    public static int sBASE = 22;
    public String YSZCid;
    public transient String a;
    public int albumPosition;
    public String awemeId;
    public String backTo;
    public String bizKey;
    public HashMap<String, String> bizParams;
    public String boardSubType;
    public int boardType;
    public String cardKey;
    public String cityCode;
    public List<HotSearchDataSource> dataSource;
    public int enterFromHashCode;
    public String enterMethod;
    public boolean forbidChangeHotspot;
    public boolean fromWeakHotspot;
    public String guideSearchBaseWord;
    public boolean hideListName;
    public boolean hideSpotPanelTabs;
    public String hotListParam;
    public HotSearchAwemeListModel hotSearchListModel;
    public int index;
    public int intermediatePageIndex;
    public boolean isAd;
    public boolean isFromNewNearbyTag;
    public boolean isFromSearchTimeLine;
    public boolean isOpenNewSearchContainer;
    public boolean isTrending;
    public String itemIdList;
    public boolean jumpToRankTop;
    public String keyword;
    public String listItemId;
    public String liveActionType;
    public String logExtraStr;
    public boolean needResetSearchLynxCache;
    public String newNearByFrom;
    public String outAwemeId;
    public String parentId;
    public String parentWord;
    public int position;
    public String previousPage;
    public int rankInList;
    public String reactId;
    public String realSearchWord;
    public String refer;
    public int searchFrom;
    public String searchId;
    public String searchResultId;
    public String sentenceId;
    public String sessionId;
    public boolean shouldOpenRankList;
    public boolean showCommentBar;
    public boolean showSpotPanel;
    public String source;
    public String sugType;
    public int wordType;
    public String entryName = "unknow";
    public boolean forceToHotSpotDetail = true;
    public String enterFrom = "";
    public boolean anchorToAweme = true;
    public int timeLineItemType = 2;
    public Long timeLineItemAwemeId = 0L;
    public HashMap<String, String> extra = new HashMap<>();
    public HashMap<String, String> extraInHotList = new HashMap<>();
    public HashMap<String, String> logExtra = new HashMap<>();
    public int flowStartPositionInGeneralSearch = 0;

    public int getAlbumPosition() {
        return this.albumPosition;
    }

    public String getAwemeId() {
        return this.awemeId;
    }

    public String getBackTo() {
        return this.backTo;
    }

    public String getBizKey() {
        return this.bizKey;
    }

    public HashMap<String, String> getBizParams() {
        return this.bizParams;
    }

    public String getBoardSubType() {
        return this.boardSubType;
    }

    public int getBoardType() {
        return this.boardType;
    }

    public String getCardKey() {
        return this.cardKey;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public List<HotSearchDataSource> getDataSource() {
        return this.dataSource;
    }

    public String getDataSourceStr() {
        return this.a;
    }

    public String getEnterFrom() {
        return this.enterFrom;
    }

    public int getEnterFromHashCode() {
        return this.enterFromHashCode;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public String getEntryName() {
        return this.entryName;
    }

    public HashMap<String, String> getExtra() {
        return this.extra;
    }

    public HashMap<String, String> getExtraInHotList() {
        return this.extraInHotList;
    }

    public int getFlowStartPositionInGeneralSearch() {
        return this.flowStartPositionInGeneralSearch;
    }

    public boolean getFromNewNearbyTag() {
        return this.isFromNewNearbyTag;
    }

    public String getHotListParam() {
        return this.hotListParam;
    }

    public HotSearchAwemeListModel getHotSearchListModel() {
        return this.hotSearchListModel;
    }

    public int getIndex() {
        return this.index;
    }

    public String getItemIdList() {
        return this.itemIdList;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getListItemId() {
        return this.listItemId;
    }

    public String getLiveActionType() {
        return this.liveActionType;
    }

    public HashMap<String, String> getLogExtra() {
        return this.logExtra;
    }

    public String getLogExtraStr() {
        return this.logExtraStr;
    }

    public String getNewNearByFrom() {
        return this.newNearByFrom;
    }

    public String getOutAwemeId() {
        return this.outAwemeId;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getParentWord() {
        return this.parentWord;
    }

    public int getPosition() {
        return this.position;
    }

    public String getPreviousPage() {
        return this.previousPage;
    }

    public int getRankInList() {
        return this.rankInList;
    }

    public String getReactId() {
        return this.reactId;
    }

    public String getRealSearchWord() {
        return this.realSearchWord;
    }

    public String getRefer() {
        return this.refer;
    }

    public int getSearchFrom() {
        return this.searchFrom;
    }

    public String getSearchId() {
        return this.searchId;
    }

    public String getSearchResultId() {
        return this.searchResultId;
    }

    public String getSentenceId() {
        return this.sentenceId;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSource() {
        return this.source;
    }

    public String getSugType() {
        return this.sugType;
    }

    public Long getTimeLineItemAwemeId() {
        return this.timeLineItemAwemeId;
    }

    public int getTimeLineItemType() {
        return this.timeLineItemType;
    }

    public boolean getTrending() {
        return this.isTrending;
    }

    public int getWordType() {
        return this.wordType;
    }

    public boolean isAd() {
        return this.isAd;
    }

    public boolean isAnchorToAweme() {
        return this.anchorToAweme;
    }

    public boolean isForbidChangeHotspot() {
        return this.forbidChangeHotspot;
    }

    public boolean isForceToHotSpotDetail() {
        return this.forceToHotSpotDetail;
    }

    public boolean isFromSearchTimeLine() {
        return this.isFromSearchTimeLine;
    }

    public boolean isFromWeakHotspot() {
        return this.fromWeakHotspot;
    }

    public boolean isHideSpotPanelTabs() {
        return this.hideSpotPanelTabs;
    }

    public boolean isJumpToRankTop() {
        return this.jumpToRankTop;
    }

    public boolean isNeedResetSearchLynxCache() {
        return this.needResetSearchLynxCache;
    }

    public boolean isOpenNewSearchContainer() {
        return this.isOpenNewSearchContainer;
    }

    public boolean isShouldOpenRankList() {
        return this.shouldOpenRankList;
    }

    public boolean isShowCommentBar() {
        return this.showCommentBar;
    }

    public boolean isShowSpotPanel() {
        return this.showSpotPanel;
    }

    public Boolean getHideListName() {
        return Boolean.valueOf(this.hideListName);
    }

    public int getId() {
        int iHashCode;
        int i = this.index * 31;
        String str = this.keyword;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return i + iHashCode;
    }

    public String getYSZCid() {
        if (!TextUtils.isEmpty(this.YSZCid)) {
            return this.YSZCid;
        }
        return "";
    }

    public Map<String, String> getMobLogMap() {
        HashMap map = new HashMap();
        if (this.extra.get("hotspot_params") != null) {
            map.put("hotspot_params", this.extra.get("hotspot_params"));
        }
        if (this.extra.get("search_params") != null) {
            map.put("search_params", this.extra.get("search_params"));
        }
        return map;
    }

    public HotSpotParam copy() {
        try {
            return (HotSpotParam) clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.hot12", "cop", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            HotSpotParam hotSpotParam = new HotSpotParam();
            hotSpotParam.keyword = this.keyword;
            hotSpotParam.enterFrom = this.enterFrom;
            hotSpotParam.index = this.index;
            hotSpotParam.enterMethod = this.enterMethod;
            hotSpotParam.guideSearchBaseWord = this.guideSearchBaseWord;
            hotSpotParam.backTo = this.backTo;
            hotSpotParam.intermediatePageIndex = this.intermediatePageIndex;
            hotSpotParam.isAd = this.isAd;
            hotSpotParam.isOpenNewSearchContainer = this.isOpenNewSearchContainer;
            hotSpotParam.searchFrom = this.searchFrom;
            hotSpotParam.position = this.position;
            hotSpotParam.isTrending = this.isTrending;
            hotSpotParam.source = this.source;
            hotSpotParam.previousPage = this.previousPage;
            hotSpotParam.rankInList = this.rankInList;
            hotSpotParam.realSearchWord = this.realSearchWord;
            hotSpotParam.itemIdList = this.itemIdList;
            hotSpotParam.outAwemeId = this.outAwemeId;
            hotSpotParam.wordType = this.wordType;
            hotSpotParam.enterFromHashCode = this.enterFromHashCode;
            hotSpotParam.liveActionType = this.liveActionType;
            return hotSpotParam;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotParam{searchFrom=");
        sb.append(this.searchFrom);
        sb.append(", isOpenNewSearchContainer=");
        sb.append(this.isOpenNewSearchContainer);
        sb.append(", source='");
        sb.append(this.source);
        sb.append('\'');
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", searchResultId='");
        sb.append(this.searchResultId);
        sb.append('\'');
        sb.append(", searchId='");
        sb.append(this.searchId);
        sb.append('\'');
        sb.append(", previousPage='");
        sb.append(this.previousPage);
        sb.append('\'');
        sb.append(", enterMethod='");
        sb.append(this.enterMethod);
        sb.append('\'');
        sb.append(", intermediatePageIndex=");
        sb.append(this.intermediatePageIndex);
        sb.append(", enterFrom='");
        sb.append(this.enterFrom);
        sb.append('\'');
        sb.append(", isTrending=");
        sb.append(this.isTrending);
        sb.append(", rankInList=");
        sb.append(this.rankInList);
        sb.append(", backTo='");
        sb.append(this.backTo);
        sb.append('\'');
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", refer='");
        sb.append(this.refer);
        sb.append('\'');
        sb.append(", sugType='");
        sb.append(this.sugType);
        sb.append('\'');
        sb.append(", wordType=");
        sb.append(this.wordType);
        sb.append(", reactId='");
        sb.append(this.reactId);
        sb.append('\'');
        sb.append(", shouldOpenRankList=");
        sb.append(this.shouldOpenRankList);
        sb.append(", boardType=");
        sb.append(this.boardType);
        sb.append(", boardSubType='");
        sb.append(this.boardSubType);
        sb.append('\'');
        sb.append(", hotListParam='");
        sb.append(this.hotListParam);
        sb.append('\'');
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", logExtraStr='");
        sb.append(this.logExtraStr);
        sb.append('\'');
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", keyword='");
        sb.append(this.keyword);
        sb.append('\'');
        sb.append(", realSearchWord='");
        sb.append(this.realSearchWord);
        sb.append('\'');
        sb.append(", itemIdList='");
        sb.append(this.itemIdList);
        sb.append('\'');
        sb.append(", guideSearchBaseWord='");
        sb.append(this.guideSearchBaseWord);
        sb.append('\'');
        sb.append(", listItemId='");
        sb.append(this.listItemId);
        sb.append('\'');
        sb.append(", outAwemeId='");
        sb.append(this.outAwemeId);
        sb.append('\'');
        sb.append(", isAd=");
        sb.append(this.isAd);
        sb.append(", isFromNewNearbyTag=");
        sb.append(this.isFromNewNearbyTag);
        sb.append(", newNearByFrom='");
        sb.append(this.newNearByFrom);
        sb.append('\'');
        sb.append(", cityCode='");
        sb.append(this.cityCode);
        sb.append('\'');
        sb.append(", liveActionType='");
        sb.append(this.liveActionType);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public HotSpotParam setAd(boolean z) {
        this.isAd = z;
        return this;
    }

    public HotSpotParam setAlbumPosition(int i) {
        this.albumPosition = i;
        return this;
    }

    public HotSpotParam setAnchorToAweme(boolean z) {
        this.anchorToAweme = z;
        return this;
    }

    public HotSpotParam setAwemeId(String str) {
        this.awemeId = str;
        return this;
    }

    public void setBackTo(String str) {
        this.backTo = str;
    }

    public HotSpotParam setBizKey(String str) {
        this.bizKey = str;
        return this;
    }

    public HotSpotParam setBizParams(HashMap<String, String> map) {
        this.bizParams = map;
        return this;
    }

    public HotSpotParam setBoardSubType(String str) {
        this.boardSubType = str;
        return this;
    }

    public HotSpotParam setBoardType(int i) {
        this.boardType = i;
        return this;
    }

    public HotSpotParam setCardKey(String str) {
        this.cardKey = str;
        return this;
    }

    public HotSpotParam setCityCode(String str) {
        this.cityCode = str;
        return this;
    }

    public HotSpotParam setDataSource(List<HotSearchDataSource> list) {
        this.dataSource = list;
        return this;
    }

    public HotSpotParam setEnterFrom(String str) {
        this.enterFrom = str;
        return this;
    }

    public HotSpotParam setEnterFromHashCode(int i) {
        this.enterFromHashCode = i;
        return this;
    }

    public HotSpotParam setEnterMethod(String str) {
        this.enterMethod = str;
        return this;
    }

    public HotSpotParam setEntryName(String str) {
        this.entryName = str;
        return this;
    }

    public HotSpotParam setExtra(HashMap<String, String> map) {
        this.extra = map;
        return this;
    }

    public HotSpotParam setExtraInHotList(HashMap<String, String> map) {
        this.extraInHotList = map;
        return this;
    }

    public HotSpotParam setFlowStartPositionInGeneralSearch(int i) {
        this.flowStartPositionInGeneralSearch = i;
        return this;
    }

    public HotSpotParam setForbidChangeHotspot(boolean z) {
        this.forbidChangeHotspot = z;
        return this;
    }

    public HotSpotParam setForceToHotSpotDetail(boolean z) {
        this.forceToHotSpotDetail = z;
        return this;
    }

    public HotSpotParam setFromNewNearbyTag(boolean z) {
        this.isFromNewNearbyTag = z;
        return this;
    }

    public HotSpotParam setFromSearchTimeLine(boolean z) {
        this.isFromSearchTimeLine = z;
        return this;
    }

    public HotSpotParam setFromWeakHotspot(boolean z) {
        this.fromWeakHotspot = z;
        return this;
    }

    public HotSpotParam setHideSpotPanelTabs(boolean z) {
        this.hideSpotPanelTabs = z;
        return this;
    }

    public HotSpotParam setHotListParam(String str) {
        this.hotListParam = str;
        return this;
    }

    public HotSpotParam setHotSearchListModel(HotSearchAwemeListModel hotSearchAwemeListModel) {
        this.hotSearchListModel = hotSearchAwemeListModel;
        return this;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public HotSpotParam setItemIdList(String str) {
        this.itemIdList = str;
        return this;
    }

    public HotSpotParam setJumpToRankTop(boolean z) {
        this.jumpToRankTop = z;
        return this;
    }

    public HotSpotParam setKeyword(String str) {
        this.keyword = str;
        return this;
    }

    public HotSpotParam setListItemId(String str) {
        this.listItemId = str;
        return this;
    }

    public HotSpotParam setLiveActionType(String str) {
        this.liveActionType = str;
        return this;
    }

    public HotSpotParam setLogExtra(HashMap<String, String> map) {
        this.logExtra = map;
        return this;
    }

    public HotSpotParam setLogExtraStr(String str) {
        this.logExtraStr = str;
        return this;
    }

    public HotSpotParam setNeedResetSearchLynxCache(boolean z) {
        this.needResetSearchLynxCache = z;
        return this;
    }

    public HotSpotParam setNewNearByFrom(String str) {
        this.newNearByFrom = str;
        return this;
    }

    public HotSpotParam setOpenNewSearchContainer(boolean z) {
        this.isOpenNewSearchContainer = z;
        return this;
    }

    public HotSpotParam setOutAwemeId(String str) {
        this.outAwemeId = str;
        return this;
    }

    public HotSpotParam setParentId(String str) {
        this.parentId = str;
        return this;
    }

    public HotSpotParam setParentWord(String str) {
        this.parentWord = str;
        return this;
    }

    public HotSpotParam setPosition(int i) {
        this.position = i;
        return this;
    }

    public HotSpotParam setPreviousPage(String str) {
        this.previousPage = str;
        return this;
    }

    public void setRankInList(int i) {
        this.rankInList = i;
    }

    public HotSpotParam setReactId(String str) {
        this.reactId = str;
        return this;
    }

    public HotSpotParam setRealSearchWord(String str) {
        this.realSearchWord = str;
        return this;
    }

    public HotSpotParam setRefer(String str) {
        this.refer = str;
        return this;
    }

    public HotSpotParam setSearchFrom(int i) {
        this.searchFrom = i;
        return this;
    }

    public HotSpotParam setSearchId(String str) {
        this.searchId = str;
        return this;
    }

    public HotSpotParam setSearchResultId(String str) {
        this.searchResultId = str;
        return this;
    }

    public HotSpotParam setSentenceId(String str) {
        this.sentenceId = str;
        return this;
    }

    public HotSpotParam setSessionId(String str) {
        this.sessionId = str;
        return this;
    }

    public HotSpotParam setShouldOpenRankList(boolean z) {
        this.shouldOpenRankList = z;
        return this;
    }

    public HotSpotParam setShowCommentBar(boolean z) {
        this.showCommentBar = z;
        return this;
    }

    public HotSpotParam setShowSpotPanel(boolean z) {
        this.showSpotPanel = z;
        return this;
    }

    public HotSpotParam setSource(String str) {
        this.source = str;
        return this;
    }

    public HotSpotParam setSugType(String str) {
        this.sugType = str;
        return this;
    }

    public HotSpotParam setTimeLineItemAwemeId(Long l) {
        this.timeLineItemAwemeId = l;
        return this;
    }

    public HotSpotParam setTimeLineItemType(int i) {
        this.timeLineItemType = i;
        return this;
    }

    public HotSpotParam setWordType(int i) {
        this.wordType = i;
        return this;
    }

    public HotSpotParam setYSZCid(String str) {
        this.YSZCid = str;
        return this;
    }

    public HotSpotParam setHideListName(Boolean bool) {
        this.hideListName = bool.booleanValue();
        return this;
    }

    public HotSpotParam setTrending(Boolean bool) {
        this.isTrending = bool.booleanValue();
        return this;
    }

    public HotSpotParam setDataSourceStr(String str) {
        this.a = str;
        try {
            GsonProvider gsonProvider = GsonProvider.CC.get();
            if (gsonProvider == null) {
                return this;
            }
            this.dataSource = (List) gsonProvider.getGson().fromJson(str, new TypeToken<List<HotSearchDataSource>>() { // from class: X.0hiQ
            }.getType());
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.mo.hot12", "sedsostr2", "java/lang/Throwable", ProfileManager.VERSION);
            return this;
        }
    }
}
