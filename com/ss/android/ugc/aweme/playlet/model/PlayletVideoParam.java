package com.ss.android.ugc.aweme.playlet.model;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.exp.PlayletSchemaKeyConfig;
import com.ss.android.ugc.aweme.playlet.common.SeriesTabEnum;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes28.dex */
public class PlayletVideoParam implements Serializable {
    public Float XTabPageVideoProgress;
    public String activeTab;
    public String advertiseParam;
    public String aid;
    public String anchorLogExtra;
    public String bizParam;
    public String chatType;
    public HashMap<String, String> customAllParams;
    public HashMap<String, String> customCurrentParams;
    public boolean doAdaptionWhenInit;
    public boolean enableTransferAnim;
    public String entPaidUgParam;
    public EnterData enterData;
    public String enterEntrance;
    public String enterFromMerge;
    public String enterMethod;
    public String enterMethodForPerformance;
    public String enterMethodValue;
    public int enterPageType;
    public String enterSource;
    public int enterType;
    public String entrance;
    public String feedGroupIdForPlayletVideo;
    public String firstPage;
    public String firstPageOpenWay;
    public Float forceResumePlayVideoProgress;
    public String fromAuthorId;
    public String fromContentId;
    public String fromContentType;
    public String fromCustomPush;
    public String gdLabel;
    public String growthDeepEvent;
    public String highlighAwemeId;
    public String highlighItemId;
    public int inspireTypeByGoldTask;
    public boolean isAutoUnlockOpen;
    public boolean isFeedPlayletBar;
    public boolean isForceResumePlay;
    public boolean isReportPlayTimeInDetail;
    public boolean isSharePlayer;
    public boolean isXTabPage;
    public String listItemId;
    public String logExtra;
    public long mEnterEpisode;
    public String mEventType;
    public String mUserId;
    public int needHistory;
    public Boolean needScroll;
    public String originPlayletId;
    public int outerVideoViewTop;
    public String playletId;
    public String popupSchema;
    public Long preCurrentEpisode;
    public long preCurrentSeriesAwemeIndex;
    public int preCurrentSeriesMaterialType;
    public int preloadDataMode;
    public String preloadTicket;
    public String previousPage;
    public PlayletPushLandingParam pushLandingParams;
    public int rankNum;
    public String recommendInfo;
    public List<PlayletSchemaKeyConfig> schemaParams;
    public String searchId;
    public String searchListId;
    public String searchResultId;
    public long seriesAwemeIndex;
    public String seriesFeedGroupId;
    public String seriesFromGroupId;
    public SeriesStructV2 seriesInfo;
    public int sessionId;
    public String shareTicketParams;
    public boolean startFromNextEpisode;
    public long startTimeStamp;
    public String strategyType;
    public String subEnterMethod;
    public String tabName;
    public long totalDuration;
    public long totalEpisode;
    public String trackParamsExtra;
    public String transferParams;
    public String twoPreviousPage;
    public String ugPendantPanyType;
    public long watchedEpisode;
    public boolean isShowDialogPlayletList = true;
    public ArrayList<String> hasWatchedSeriesId = new ArrayList<>();

    public String getActiveTab() {
        return this.activeTab;
    }

    public String getAdvertiseParam() {
        return this.advertiseParam;
    }

    public String getAid() {
        return this.aid;
    }

    public String getAnchorLogExtra() {
        return this.anchorLogExtra;
    }

    public String getBizParam() {
        return this.bizParam;
    }

    public String getChatType() {
        return this.chatType;
    }

    public HashMap<String, String> getCustomAllParams() {
        return this.customAllParams;
    }

    public HashMap<String, String> getCustomCurrentParams() {
        return this.customCurrentParams;
    }

    public String getEntPaidUgParam() {
        return this.entPaidUgParam;
    }

    public EnterData getEnterData() {
        return this.enterData;
    }

    public String getEnterEntrance() {
        return this.enterEntrance;
    }

    public long getEnterEpisode() {
        return this.mEnterEpisode;
    }

    public String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public String getEnterMethodForPerformance() {
        return this.enterMethodForPerformance;
    }

    public String getEnterMethodValue() {
        return this.enterMethodValue;
    }

    public int getEnterPageType() {
        return this.enterPageType;
    }

    public String getEnterSource() {
        return this.enterSource;
    }

    public int getEnterType() {
        return this.enterType;
    }

    public String getEventType() {
        return this.mEventType;
    }

    public String getFeedGroupIdForPlayletVideo() {
        return this.feedGroupIdForPlayletVideo;
    }

    public String getFirstPage() {
        return this.firstPage;
    }

    public String getFirstPageOpenWay() {
        return this.firstPageOpenWay;
    }

    public Float getForceResumePlayVideoProgress() {
        return this.forceResumePlayVideoProgress;
    }

    public String getFromAuthorId() {
        return this.fromAuthorId;
    }

    public String getFromContentId() {
        return this.fromContentId;
    }

    public String getFromContentType() {
        return this.fromContentType;
    }

    public String getGdLabel() {
        return this.gdLabel;
    }

    public String getGrowthDeepEvent() {
        return this.growthDeepEvent;
    }

    public ArrayList<String> getHasWatchedSeriesId() {
        return this.hasWatchedSeriesId;
    }

    public String getHighlighAwemeId() {
        return this.highlighAwemeId;
    }

    public String getHighlighItemId() {
        return this.highlighItemId;
    }

    public int getInspireTypeByGoldTask() {
        return this.inspireTypeByGoldTask;
    }

    public boolean getIsAutoUnlockOpen() {
        return this.isAutoUnlockOpen;
    }

    public boolean getIsForceResumePlay() {
        return this.isForceResumePlay;
    }

    public String getListItemId() {
        return this.listItemId;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public int getNeedHistory() {
        return this.needHistory;
    }

    public Boolean getNeedScroll() {
        return this.needScroll;
    }

    public String getOriginPlayletId() {
        return this.originPlayletId;
    }

    public int getOuterVideoViewTop() {
        return this.outerVideoViewTop;
    }

    public String getPlayletId() {
        return this.playletId;
    }

    public SeriesStructV2 getPlayletInfo() {
        return this.seriesInfo;
    }

    public String getPopupSchema() {
        return this.popupSchema;
    }

    public long getPreCurrentSeriesAwemeIndex() {
        return this.preCurrentSeriesAwemeIndex;
    }

    public int getPreCurrentSeriesMaterialType() {
        return this.preCurrentSeriesMaterialType;
    }

    public int getPreloadDataMode() {
        return this.preloadDataMode;
    }

    public String getPreloadTicket() {
        return this.preloadTicket;
    }

    public String getPreviousPage() {
        return this.previousPage;
    }

    public PlayletPushLandingParam getPushLandingParams() {
        return this.pushLandingParams;
    }

    public int getRankNum() {
        return this.rankNum;
    }

    public String getRecommendInfo() {
        return this.recommendInfo;
    }

    public List<PlayletSchemaKeyConfig> getSchemaParams() {
        return this.schemaParams;
    }

    public String getSearchId() {
        return this.searchId;
    }

    public String getSearchListId() {
        return this.searchListId;
    }

    public String getSearchResultId() {
        return this.searchResultId;
    }

    public String getSeriesFeedGroupId() {
        return this.seriesFeedGroupId;
    }

    public String getSeriesFromGroupId() {
        return this.seriesFromGroupId;
    }

    public SeriesStructV2 getSeriesInfo() {
        return this.seriesInfo;
    }

    public int getSessionId() {
        return this.sessionId;
    }

    public String getShareTicketParams() {
        return this.shareTicketParams;
    }

    public boolean getStartFromNextEpisode() {
        return this.startFromNextEpisode;
    }

    public long getStartTimeStamp() {
        return this.startTimeStamp;
    }

    public String getStrategyType() {
        return this.strategyType;
    }

    public String getSubEnterMethod() {
        return this.subEnterMethod;
    }

    public String getTabName() {
        return this.tabName;
    }

    public long getTotalDuration() {
        return this.totalDuration;
    }

    public long getTotalEpisode() {
        return this.totalEpisode;
    }

    public String getTrackParamsExtra() {
        return this.trackParamsExtra;
    }

    public String getTransferParams() {
        return this.transferParams;
    }

    public String getTwoPreviousPage() {
        return this.twoPreviousPage;
    }

    public String getUgPendantPanyType() {
        return this.ugPendantPanyType;
    }

    public String getUserId() {
        return this.mUserId;
    }

    public long getWatchedEpisode() {
        return this.watchedEpisode;
    }

    public Float getXTabPageVideoProgress() {
        return this.XTabPageVideoProgress;
    }

    public boolean isDoAdaptionWhenInit() {
        return this.doAdaptionWhenInit;
    }

    public boolean isEnableTransferAnim() {
        return this.enableTransferAnim;
    }

    public boolean isFeedPlayletBar() {
        return this.isFeedPlayletBar;
    }

    public String isFromCustomPush() {
        return this.fromCustomPush;
    }

    public boolean isReportPlayTimeInDetail() {
        return this.isReportPlayTimeInDetail;
    }

    public boolean isSharePlayer() {
        return this.isSharePlayer;
    }

    public boolean isShowDialogPlayletList() {
        return this.isShowDialogPlayletList;
    }

    public boolean isXTabPage() {
        return this.isXTabPage;
    }

    public String getEntrance() {
        String str = this.entrance;
        if (str == null) {
            return "unknow";
        }
        return str;
    }

    public long getEnterEpisodeNum() {
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            return seriesStatsStruct.currentEpisode;
        }
        return 0L;
    }

    public String getPlayletName() {
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null) {
            return seriesStructV2.seriesName;
        }
        return "";
    }

    public String getSeriesId() {
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null) {
            return seriesStructV2.seriesId;
        }
        return null;
    }

    public String getSeriesName() {
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null) {
            return seriesStructV2.seriesName;
        }
        return null;
    }

    public long getUpdatedToEpisode() {
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV2 = this.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            return seriesStatsStruct.updatedToEpisode;
        }
        return 0L;
    }

    public long getInitialIndex() {
        long j = this.seriesAwemeIndex;
        if (j > 0) {
            return j;
        }
        if (getEnterEpisodeNum() > 0) {
            return getEnterEpisodeNum();
        }
        return this.mEnterEpisode;
    }

    public long getPreCurrentEpisode() {
        if (this.preCurrentEpisode.longValue() > 0) {
            return this.preCurrentEpisode.longValue();
        }
        if (getEnterEpisodeNum() > 0) {
            return getEnterEpisodeNum();
        }
        long j = this.mEnterEpisode;
        if (j <= 0) {
            return 0L;
        }
        return j;
    }

    public PlayletVideoParam() {
        Float fValueOf = Float.valueOf(-1.0f);
        this.XTabPageVideoProgress = fValueOf;
        this.seriesAwemeIndex = -1L;
        this.preCurrentSeriesAwemeIndex = -1L;
        this.preCurrentSeriesMaterialType = -1;
        this.forceResumePlayVideoProgress = fValueOf;
        this.sessionId = -1;
        this.rankNum = -1;
        this.preCurrentEpisode = -1L;
        this.outerVideoViewTop = Integer.MIN_VALUE;
        this.needHistory = 0;
        this.startFromNextEpisode = false;
        this.isAutoUnlockOpen = false;
        this.totalDuration = 0L;
        this.totalEpisode = 0L;
        this.watchedEpisode = 0L;
        this.ugPendantPanyType = "";
        this.isSharePlayer = false;
        this.enterPageType = 1008611;
        this.activeTab = SeriesTabEnum.SELECT_EPISODE.getValue();
        this.needScroll = null;
    }

    public HashMap<String, String> getPlayletCenterSourceLogParams() {
        HashMap<String, String> map = new HashMap<>();
        PlayletCenterSourceHolder.INSTANCE.getClass();
        if (PlayletCenterSourceHolder.LIZIZ() != null) {
            map.putAll(PlayletCenterSourceHolder.LIZIZ());
        }
        if (!TextUtils.isEmpty(this.firstPage)) {
            map.put("first_page", this.firstPage);
        }
        if (!TextUtils.isEmpty(this.subEnterMethod)) {
            map.put("sub_enter_method", this.subEnterMethod);
        }
        if (!TextUtils.isEmpty(this.entrance)) {
            map.put("entrance", this.entrance);
        }
        int i = this.rankNum;
        if (i > -1) {
            map.put("rank_num", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(this.previousPage)) {
            map.put("previous_page", this.previousPage);
        }
        if (!TextUtils.isEmpty(this.enterMethod)) {
            map.put("enter_method", this.enterMethod);
        }
        if (!TextUtils.isEmpty(this.firstPageOpenWay)) {
            map.put("first_page_openway", this.firstPageOpenWay);
        }
        if (!TextUtils.isEmpty(this.enterEntrance)) {
            map.put("enter_entrance", this.enterEntrance);
        }
        return map;
    }

    public void setActiveTab(String str) {
        this.activeTab = str;
    }

    public void setAdvertiseParam(String str) {
        this.advertiseParam = str;
    }

    public PlayletVideoParam setAid(String str) {
        this.aid = str;
        return this;
    }

    public void setAnchorLogExtra(String str) {
        this.anchorLogExtra = str;
    }

    public void setBizParam(String str) {
        this.bizParam = str;
    }

    public void setChatType(String str) {
        this.chatType = str;
    }

    public void setCustomAllParams(HashMap<String, String> map) {
        this.customAllParams = map;
    }

    public void setCustomCurrentParams(HashMap<String, String> map) {
        this.customCurrentParams = map;
    }

    public void setDoAdaptionWhenInit(boolean z) {
        this.doAdaptionWhenInit = z;
    }

    public PlayletVideoParam setEnableTransferAnim(boolean z) {
        this.enableTransferAnim = z;
        return this;
    }

    public void setEntPaidUgParam(String str) {
        this.entPaidUgParam = str;
    }

    public void setEnterData(EnterData enterData) {
        this.enterData = enterData;
    }

    public void setEnterEntrance(String str) {
        this.enterEntrance = str;
    }

    public PlayletVideoParam setEnterEpisode(long j) {
        this.mEnterEpisode = j;
        return this;
    }

    public void setEnterFromMerge(String str) {
        this.enterFromMerge = str;
    }

    public void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public void setEnterMethodForPerformance(String str) {
        this.enterMethodForPerformance = str;
    }

    public void setEnterMethodValue(String str) {
        this.enterMethodValue = str;
    }

    public void setEnterPageType(int i) {
        this.enterPageType = i;
    }

    public PlayletVideoParam setEnterSource(String str) {
        this.enterSource = str;
        return this;
    }

    public void setEnterType(int i) {
        this.enterType = i;
    }

    public PlayletVideoParam setEntrance(String str) {
        this.entrance = str;
        return this;
    }

    public PlayletVideoParam setEventType(String str) {
        this.mEventType = str;
        return this;
    }

    public PlayletVideoParam setFeedGroupIdForPlayletVideo(String str) {
        this.feedGroupIdForPlayletVideo = str;
        return this;
    }

    public PlayletVideoParam setFeedPlayletBar(boolean z) {
        this.isFeedPlayletBar = z;
        return this;
    }

    public void setFirstPage(String str) {
        this.firstPage = str;
    }

    public void setFirstPageOpenWay(String str) {
        this.firstPageOpenWay = str;
    }

    public PlayletVideoParam setForceResumePlayVideoProgress(Float f) {
        this.forceResumePlayVideoProgress = f;
        return this;
    }

    public void setFromAuthorId(String str) {
        this.fromAuthorId = str;
    }

    public void setFromContentId(String str) {
        this.fromContentId = str;
    }

    public void setFromContentType(String str) {
        this.fromContentType = str;
    }

    public void setFromCustomPush(String str) {
        this.fromCustomPush = str;
    }

    public void setGdLabel(String str) {
        this.gdLabel = str;
    }

    public void setGrowthDeepEvent(String str) {
        this.growthDeepEvent = str;
    }

    public void setHasWatchedSeriesId(ArrayList<String> arrayList) {
        this.hasWatchedSeriesId = arrayList;
    }

    public void setHighlighAwemeId(String str) {
        this.highlighAwemeId = str;
    }

    public void setHighlighItemId(String str) {
        this.highlighItemId = str;
    }

    public void setInspireTypeByGoldTask(int i) {
        this.inspireTypeByGoldTask = i;
    }

    public void setIsAutoUnlockOpen(boolean z) {
        this.isAutoUnlockOpen = z;
    }

    public PlayletVideoParam setIsForceResumePlay(boolean z) {
        this.isForceResumePlay = z;
        return this;
    }

    public PlayletVideoParam setListItemId(String str) {
        this.listItemId = str;
        return this;
    }

    public PlayletVideoParam setLogExtra(String str) {
        this.logExtra = str;
        return this;
    }

    public void setNeedHistory(int i) {
        this.needHistory = i;
    }

    public void setNeedScroll(Boolean bool) {
        this.needScroll = bool;
    }

    public void setOriginPlayletId(String str) {
        this.originPlayletId = str;
    }

    public void setOuterVideoViewTop(int i) {
        this.outerVideoViewTop = i;
    }

    public void setPlayletId(String str) {
        this.playletId = str;
    }

    public PlayletVideoParam setPlayletInfo(SeriesStructV2 seriesStructV2) {
        this.seriesInfo = seriesStructV2;
        return this;
    }

    public void setPopupSchema(String str) {
        this.popupSchema = str;
    }

    public void setPreCurrentSeriesAwemeIndex(long j) {
        this.preCurrentSeriesAwemeIndex = j;
    }

    public void setPreCurrentSeriesMaterialType(int i) {
        this.preCurrentSeriesMaterialType = i;
    }

    public void setPreloadDataMode(int i) {
        this.preloadDataMode = i;
    }

    public void setPreloadTicket(String str) {
        this.preloadTicket = str;
    }

    public PlayletVideoParam setPreviousPage(String str) {
        this.previousPage = str;
        return this;
    }

    public void setPushLandingParams(PlayletPushLandingParam playletPushLandingParam) {
        this.pushLandingParams = playletPushLandingParam;
    }

    public void setRankNum(int i) {
        this.rankNum = i;
    }

    public void setRecommendInfo(String str) {
        this.recommendInfo = str;
    }

    public PlayletVideoParam setReportPlayTimeInDetail(boolean z) {
        this.isReportPlayTimeInDetail = z;
        return this;
    }

    public void setSchemaParams(List<PlayletSchemaKeyConfig> list) {
        this.schemaParams = list;
    }

    public PlayletVideoParam setSearchId(String str) {
        this.searchId = str;
        return this;
    }

    public PlayletVideoParam setSearchListId(String str) {
        this.searchListId = str;
        return this;
    }

    public PlayletVideoParam setSearchResultId(String str) {
        this.searchResultId = str;
        return this;
    }

    public void setSeriesAwemeIndex(long j) {
        this.seriesAwemeIndex = j;
    }

    public PlayletVideoParam setSeriesFeedGroupId(String str) {
        this.seriesFeedGroupId = str;
        return this;
    }

    public PlayletVideoParam setSeriesFromGroupId(String str) {
        this.seriesFromGroupId = str;
        return this;
    }

    public PlayletVideoParam setSeriesInfo(SeriesStructV2 seriesStructV2) {
        this.seriesInfo = seriesStructV2;
        return this;
    }

    public void setSessionId(int i) {
        this.sessionId = i;
    }

    public void setSharePlayer(boolean z) {
        this.isSharePlayer = z;
    }

    public void setShareTicketParams(String str) {
        this.shareTicketParams = str;
    }

    public PlayletVideoParam setShowDialogPlayletList(boolean z) {
        this.isShowDialogPlayletList = z;
        return this;
    }

    public void setStartFromNextEpisode(boolean z) {
        this.startFromNextEpisode = z;
    }

    public PlayletVideoParam setStartTimeStamp(long j) {
        this.startTimeStamp = j;
        return this;
    }

    public void setStrategyType(String str) {
        this.strategyType = str;
    }

    public void setSubEnterMethod(String str) {
        this.subEnterMethod = str;
    }

    public PlayletVideoParam setTabName(String str) {
        this.tabName = str;
        return this;
    }

    public void setTotalDuration(long j) {
        this.totalDuration = j;
    }

    public void setTotalEpisode(long j) {
        this.totalEpisode = j;
    }

    public PlayletVideoParam setTrackParamsExtra(String str) {
        this.trackParamsExtra = str;
        return this;
    }

    public void setTransferParams(String str) {
        this.transferParams = str;
    }

    public PlayletVideoParam setTwoPreviousPage(String str) {
        this.twoPreviousPage = str;
        return this;
    }

    public void setUgPendantPanyType(String str) {
        this.ugPendantPanyType = str;
    }

    public PlayletVideoParam setUserId(String str) {
        this.mUserId = str;
        return this;
    }

    public void setWatchedEpisode(long j) {
        this.watchedEpisode = j;
    }

    public PlayletVideoParam setXTabPage(boolean z) {
        this.isXTabPage = z;
        return this;
    }

    public PlayletVideoParam setXTabPageVideoProgress(Float f) {
        this.XTabPageVideoProgress = f;
        return this;
    }

    public void addHasWatchedSeriesId(String str) {
        this.hasWatchedSeriesId.add(str);
    }

    public void setPreCurrentEpisode(long j) {
        this.preCurrentEpisode = Long.valueOf(j);
    }
}
