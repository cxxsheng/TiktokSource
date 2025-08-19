package com.ss.android.ugc.aweme.mix.model;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes28.dex */
public class MixVideoParam implements Serializable {
    public String aid;
    public boolean cacheFromDisk;
    public boolean compensateVideoPlayEvent;
    public String compilationEnterMethod;
    public String compilationPageType;
    public String enterMethod;
    public String enterSource;
    public transient Bundle extra;
    public String feedAid;
    public String feedAuthorId;
    public String feedGroupIdForMixVideo;
    public int flowStartPositionInGeneralSearch;
    public int ifHint;
    public boolean isFeedMixBar;
    public boolean isReportPlayTimeInDetail;
    public boolean isXTabPage;
    public String listItemId;
    public String logExtra;
    public String mEventType;
    public String mUserId;
    public String mixFromGroupId;
    public String mixId;
    public MixStruct mixInfo;
    public int offlineType;
    public int photoPosition;
    public String preMixId;
    public String previousPage;
    public String searchId;
    public String searchKeyword;
    public String searchListId;
    public String searchResultId;
    public boolean showMixCollectHint;
    public String sourceBtmToken;
    public String trackParamsExtra;
    public String twoPreviousPage;
    public VideoViewLocation videoViewLocation;
    public String originCompilationEntrance = "";
    public boolean isShowDialogMixList = true;
    public String structureEnterMethod = "";
    public long enterEpisode = 1;
    public HashMap<String, String> logExtraMap = new HashMap<>();
    public int adapterHashCode = -1;
    public boolean watchedMonitor = false;
    public boolean isMultiFeedMixSection = false;
    public Float XTabPageVideoProgress = Float.valueOf(-1.0f);

    public int getAdapterHashCode() {
        return this.adapterHashCode;
    }

    public String getAid() {
        return this.aid;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public String getEnterSource() {
        return this.enterSource;
    }

    public String getEventType() {
        return this.mEventType;
    }

    public String getFeedGroupIdForMixVideo() {
        return this.feedGroupIdForMixVideo;
    }

    public int getIfHint() {
        return this.ifHint;
    }

    public String getListItemId() {
        return this.listItemId;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public String getMixFromGroupId() {
        return this.mixFromGroupId;
    }

    public MixStruct getMixInfo() {
        return this.mixInfo;
    }

    public int getOfflineType() {
        return this.offlineType;
    }

    public int getPhotoPosition() {
        return this.photoPosition;
    }

    public String getPreviousPage() {
        return this.previousPage;
    }

    public String getSearchId() {
        return this.searchId;
    }

    public String getSearchKeyword() {
        return this.searchKeyword;
    }

    public String getSearchListId() {
        return this.searchListId;
    }

    public String getSearchResultId() {
        return this.searchResultId;
    }

    public String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public String getStructureEnterMethod() {
        return this.structureEnterMethod;
    }

    public String getTrackParamsExtra() {
        return this.trackParamsExtra;
    }

    public String getTwoPreviousPage() {
        return this.twoPreviousPage;
    }

    public String getUserId() {
        return this.mUserId;
    }

    public Float getXTabPageVideoProgress() {
        return this.XTabPageVideoProgress;
    }

    public boolean isCacheFromDisk() {
        return this.cacheFromDisk;
    }

    public boolean isFeedMixBar() {
        return this.isFeedMixBar;
    }

    public boolean isMultiFeedMixSection() {
        return this.isMultiFeedMixSection;
    }

    public boolean isReportPlayTimeInDetail() {
        return this.isReportPlayTimeInDetail;
    }

    public boolean isShowDialogMixList() {
        return this.isShowDialogMixList;
    }

    public boolean isWatchedMonitor() {
        return this.watchedMonitor;
    }

    public boolean isXTabPage() {
        return this.isXTabPage;
    }

    public long getEnterEpisodeNum() {
        MixStatisStruct mixStatisStruct;
        MixStruct mixStruct = this.mixInfo;
        if (mixStruct != null && (mixStatisStruct = mixStruct.statis) != null) {
            return mixStatisStruct.currentEpisode;
        }
        return 0L;
    }

    public String getMixName() {
        MixStruct mixStruct = this.mixInfo;
        if (mixStruct != null) {
            return mixStruct.mixName;
        }
        return "";
    }

    public long getUpdatedToEpisode() {
        MixStatisStruct mixStatisStruct;
        MixStruct mixStruct = this.mixInfo;
        if (mixStruct != null && (mixStatisStruct = mixStruct.statis) != null) {
            return mixStatisStruct.updatedToEpisode;
        }
        return 0L;
    }

    public String getMixId() {
        String str = this.mixId;
        if (str != null && !TextUtils.isEmpty(str)) {
            return this.mixId;
        }
        MixStruct mixStruct = this.mixInfo;
        if (mixStruct != null) {
            return mixStruct.mixId;
        }
        return null;
    }

    public MixVideoParam setAdapterHashCode(int i) {
        this.adapterHashCode = i;
        return this;
    }

    public MixVideoParam setAid(String str) {
        this.aid = str;
        return this;
    }

    public void setCacheFromDisk(boolean z) {
        this.cacheFromDisk = z;
    }

    public MixVideoParam setCompensateVideoPlayEvent(boolean z) {
        this.compensateVideoPlayEvent = z;
        return this;
    }

    public MixVideoParam setEnterMethod(String str) {
        this.enterMethod = str;
        return this;
    }

    public MixVideoParam setEnterSource(String str) {
        this.enterSource = str;
        return this;
    }

    public MixVideoParam setEventType(String str) {
        this.mEventType = str;
        return this;
    }

    public MixVideoParam setFeedGroupIdForMixVideo(String str) {
        this.feedGroupIdForMixVideo = str;
        return this;
    }

    public MixVideoParam setFeedMixBar(boolean z) {
        this.isFeedMixBar = z;
        return this;
    }

    public void setIfHint(int i) {
        this.ifHint = i;
    }

    public MixVideoParam setListItemId(String str) {
        this.listItemId = str;
        return this;
    }

    public MixVideoParam setLogExtra(String str) {
        this.logExtra = str;
        return this;
    }

    public MixVideoParam setMixFromGroupId(String str) {
        this.mixFromGroupId = str;
        return this;
    }

    public void setMixId(String str) {
        this.mixId = str;
    }

    public MixVideoParam setMixInfo(MixStruct mixStruct) {
        this.mixInfo = mixStruct;
        return this;
    }

    public void setMultiFeedMixSection(boolean z) {
        this.isMultiFeedMixSection = z;
    }

    public void setOfflineType(int i) {
        this.offlineType = i;
    }

    public void setPhotoPosition(int i) {
        this.photoPosition = i;
    }

    public MixVideoParam setPreMixId(String str) {
        this.preMixId = str;
        return this;
    }

    public MixVideoParam setPreviousPage(String str) {
        this.previousPage = str;
        return this;
    }

    public MixVideoParam setReportPlayTimeInDetail(boolean z) {
        this.isReportPlayTimeInDetail = z;
        return this;
    }

    public MixVideoParam setSearchId(String str) {
        this.searchId = str;
        return this;
    }

    public MixVideoParam setSearchKeyword(String str) {
        this.searchKeyword = str;
        return this;
    }

    public MixVideoParam setSearchListId(String str) {
        this.searchListId = str;
        return this;
    }

    public MixVideoParam setSearchResultId(String str) {
        this.searchResultId = str;
        return this;
    }

    public MixVideoParam setShowDialogMixList(boolean z) {
        this.isShowDialogMixList = z;
        return this;
    }

    public void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    public MixVideoParam setStructureEnterMethod(String str) {
        this.structureEnterMethod = str;
        return this;
    }

    public MixVideoParam setTrackParamsExtra(String str) {
        this.trackParamsExtra = str;
        return this;
    }

    public MixVideoParam setTwoPreviousPage(String str) {
        this.twoPreviousPage = str;
        return this;
    }

    public MixVideoParam setUserId(String str) {
        this.mUserId = str;
        return this;
    }

    public MixVideoParam setWatchedMonitor(boolean z) {
        this.watchedMonitor = z;
        return this;
    }

    public MixVideoParam setXTabPage(boolean z) {
        this.isXTabPage = z;
        return this;
    }

    public MixVideoParam setXTabPageVideoProgress(Float f) {
        this.XTabPageVideoProgress = f;
        return this;
    }
}
