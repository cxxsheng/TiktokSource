package com.ss.android.ugc.aweme.newhubble.model;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.search.model.QueryContentType;
import com.ss.android.ugc.aweme.search.model.hubble.HubbleNewFrameworkSessionHistoryParam;
import com.ss.android.ugc.aweme.search.model.hubble.HubbleQueryVoiceInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchData implements Serializable {
    public final transient NextLiveData<Boolean> a;
    public final transient NextLiveData<Boolean> b;
    public String correctKeyword;
    public int disableGaokaoEntry;
    public final String enterFromSecond;
    public boolean forceCloseDeepThink;
    public boolean forceCloseSuperAgent;
    public final String historyConversationId;
    public final String historySearchId;
    public final UrlModel imageInfo;
    public boolean isCachedSearchData;
    public boolean isDeepSearch;
    public boolean isFromInspirationData;
    public boolean isSuperAgent;
    public final String keyword;
    public String lastGroupId;
    public final String originSource;
    public String pageUuid;
    public int position;
    public final QueryContentType queryContentType;
    public String searchId;
    public long searchSendTime;
    public long searchSessionStartTime;
    public String searchSource;
    public boolean sendSSERequest;
    public final HubbleNewFrameworkSessionHistoryParam sessionHistoryParam;
    public final VisualSearchData visualSearchData;
    public final HubbleQueryVoiceInfo voiceInfo;

    public final String getCorrectKeyword() {
        return this.correctKeyword;
    }

    public final int getDisableGaokaoEntry() {
        return this.disableGaokaoEntry;
    }

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final boolean getForceCloseDeepThink() {
        return this.forceCloseDeepThink;
    }

    public final boolean getForceCloseSuperAgent() {
        return this.forceCloseSuperAgent;
    }

    public final String getHistoryConversationId() {
        return this.historyConversationId;
    }

    public final String getHistorySearchId() {
        return this.historySearchId;
    }

    public final UrlModel getImageInfo() {
        return this.imageInfo;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getLastGroupId() {
        return this.lastGroupId;
    }

    public final String getOriginSource() {
        return this.originSource;
    }

    public final String getPageUuid() {
        return this.pageUuid;
    }

    public final int getPosition() {
        return this.position;
    }

    public final QueryContentType getQueryContentType() {
        return this.queryContentType;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final long getSearchSendTime() {
        return this.searchSendTime;
    }

    public final long getSearchSessionStartTime() {
        return this.searchSessionStartTime;
    }

    public final String getSearchSource() {
        return this.searchSource;
    }

    public final boolean getSendSSERequest() {
        return this.sendSSERequest;
    }

    public final HubbleNewFrameworkSessionHistoryParam getSessionHistoryParam() {
        return this.sessionHistoryParam;
    }

    public final VisualSearchData getVisualSearchData() {
        return this.visualSearchData;
    }

    public final HubbleQueryVoiceInfo getVoiceInfo() {
        return this.voiceInfo;
    }

    public final boolean isCachedSearchData() {
        return this.isCachedSearchData;
    }

    public final boolean isDeepSearch() {
        return this.isDeepSearch;
    }

    public final boolean isFromInspirationData() {
        return this.isFromInspirationData;
    }

    public final NextLiveData<Boolean> isHistoricalRecord() {
        return this.a;
    }

    public final NextLiveData<Boolean> isSelected() {
        return this.b;
    }

    public final boolean isSuperAgent() {
        return this.isSuperAgent;
    }

    public final boolean isImageSearch() {
        if (this.queryContentType != QueryContentType.IMAGE_TEXT && this.imageInfo == null) {
            return false;
        }
        return true;
    }

    public final SearchData copy() {
        String str = this.keyword;
        int i = this.position;
        String str2 = this.pageUuid;
        UrlModel urlModel = this.imageInfo;
        String str3 = this.searchSource;
        QueryContentType queryContentType = this.queryContentType;
        String str4 = this.originSource;
        VisualSearchData visualSearchData = this.visualSearchData;
        boolean z = this.sendSSERequest;
        String str5 = this.historySearchId;
        String str6 = this.historyConversationId;
        return new SearchData(str, null, new NextLiveData(Boolean.FALSE), new NextLiveData(Boolean.FALSE), i, str2, urlModel, null, str3, System.currentTimeMillis(), System.currentTimeMillis(), null, queryContentType, false, false, false, false, null, false, 0, str4, this.enterFromSecond, false, visualSearchData, z, str5, str6, null);
    }

    public final void setCachedSearchData(boolean z) {
        this.isCachedSearchData = z;
    }

    public final void setCorrectKeyword(String str) {
        this.correctKeyword = str;
    }

    public final void setDeepSearch(boolean z) {
        this.isDeepSearch = z;
    }

    public final void setDisableGaokaoEntry(int i) {
        this.disableGaokaoEntry = i;
    }

    public final void setForceCloseDeepThink(boolean z) {
        this.forceCloseDeepThink = z;
    }

    public final void setForceCloseSuperAgent(boolean z) {
        this.forceCloseSuperAgent = z;
    }

    public final void setFromInspirationData(boolean z) {
        this.isFromInspirationData = z;
    }

    public final void setLastGroupId(String str) {
        this.lastGroupId = str;
    }

    public final void setPageUuid(String str) {
        this.pageUuid = str;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setSearchSendTime(long j) {
        this.searchSendTime = j;
    }

    public final void setSearchSessionStartTime(long j) {
        this.searchSessionStartTime = j;
    }

    public final void setSearchSource(String str) {
        this.searchSource = str;
    }

    public final void setSendSSERequest(boolean z) {
        this.sendSSERequest = z;
    }

    public final void setSuperAgent(boolean z) {
        this.isSuperAgent = z;
    }

    public SearchData(String keyword, String str, NextLiveData<Boolean> isHistoricalRecord, NextLiveData<Boolean> isSelected, int i, String str2, UrlModel urlModel, HubbleQueryVoiceInfo hubbleQueryVoiceInfo, String str3, long j, long j2, String str4, QueryContentType queryContentType, boolean z, boolean z2, boolean z3, boolean z4, String str5, boolean z5, int i2, String str6, String str7, boolean z6, VisualSearchData visualSearchData, boolean z7, String str8, String str9, HubbleNewFrameworkSessionHistoryParam hubbleNewFrameworkSessionHistoryParam) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(isHistoricalRecord, "isHistoricalRecord");
        Intrinsics.checkNotNullParameter(isSelected, "isSelected");
        Intrinsics.checkNotNullParameter(queryContentType, "queryContentType");
        this.keyword = keyword;
        this.correctKeyword = str;
        this.a = isHistoricalRecord;
        this.b = isSelected;
        this.position = i;
        this.pageUuid = str2;
        this.imageInfo = urlModel;
        this.voiceInfo = hubbleQueryVoiceInfo;
        this.searchSource = str3;
        this.searchSendTime = j;
        this.searchSessionStartTime = j2;
        this.searchId = str4;
        this.queryContentType = queryContentType;
        this.isDeepSearch = z;
        this.isSuperAgent = z2;
        this.forceCloseDeepThink = z3;
        this.forceCloseSuperAgent = z4;
        this.lastGroupId = str5;
        this.isCachedSearchData = z5;
        this.disableGaokaoEntry = i2;
        this.originSource = str6;
        this.enterFromSecond = str7;
        this.isFromInspirationData = z6;
        this.visualSearchData = visualSearchData;
        this.sendSSERequest = z7;
        this.historySearchId = str8;
        this.historyConversationId = str9;
        this.sessionHistoryParam = hubbleNewFrameworkSessionHistoryParam;
    }
}
