package com.ss.android.ugc.aweme.follow.presenter;

import X.C1024430cek;
import X.InterfaceC1290090jZE;
import X.InterfaceC1331780keT;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.follow.FollowFeedUpdateReminder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes36.dex */
public class FollowFeedList extends BaseResponse implements Cloneable, InterfaceC1331780keT, InterfaceC1290090jZE {

    @SerializedName("already_last_view")
    public int alreadyLastView;

    @SerializedName("already_xdays_guide")
    public int alreadyXDaysGuide;

    @SerializedName("blank_panel_text")
    public String blankPanelText;

    @SerializedName("snapshot_control")
    public int cacheControl;

    @SerializedName("snapshot_control_v2")
    public int cacheControlV2;
    public long cursor;

    @SerializedName("err_msg")
    public String errMsg;

    @SerializedName("feed_type")
    public int feedType;

    @SerializedName("fetch_recommend")
    public int fetchRecommend;

    @SerializedName("update_reminder")
    public FollowFeedUpdateReminder followFeedUpdateReminder;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("is_recommend")
    public int isRecommend;

    @SerializedName("is_recommend_interested_flow")
    public boolean isRecommendInterestedFlow;
    public String jsonData;

    @SerializedName("last_view")
    public C1024430cek lastViewData;
    public int level;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("data")
    public List<FollowFeed> mItems;

    @SerializedName("max_cursor")
    public long maxCursor;

    @SerializedName("min_cursor")
    public long minCursor;

    @SerializedName("mock_info_filtered_text")
    public String mockInfoFilteredText;

    @SerializedName("need_change_snapshot")
    public int needCache;

    @SerializedName("need_delete_snapshot")
    public int needDeleteCache;

    @SerializedName("new_item_count")
    public int newItemCount;

    @SerializedName("new_room_count")
    public int newLiveCount;

    @SerializedName("rerank_type")
    public int nextRerankType;

    @SerializedName("refresh_cache_timeout")
    public int refreshCacheTimeout;

    @SerializedName("rid")
    public String requestId;

    @SerializedName("up_phone_notice")
    public int upPhoneNotice;

    @SerializedName("update_item_count")
    public int updateItemCount;

    @SerializedName("use_backup")
    public boolean useBackup;

    @SerializedName("xdays_guide")
    public C1024430cek xDaysGuide;

    public int getAlreadyLastView() {
        return this.alreadyLastView;
    }

    public int getAlreadyXDaysGuide() {
        return this.alreadyXDaysGuide;
    }

    public String getBlankPanelText() {
        return this.blankPanelText;
    }

    public long getCursor() {
        return this.cursor;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public int getFeedType() {
        return this.feedType;
    }

    public int getFetchRecommend() {
        return this.fetchRecommend;
    }

    public FollowFeedUpdateReminder getFollowFeedUpdateReminder() {
        return this.followFeedUpdateReminder;
    }

    public int getHasMore() {
        return this.hasMore;
    }

    public int getIsRecommend() {
        return this.isRecommend;
    }

    public List<FollowFeed> getItems() {
        return this.mItems;
    }

    public C1024430cek getLastViewData() {
        return this.lastViewData;
    }

    public int getLevel() {
        return this.level;
    }

    public LogPbBean getLogPb() {
        return this.logPb;
    }

    public long getMaxCursor() {
        return this.maxCursor;
    }

    public long getMinCursor() {
        return this.minCursor;
    }

    public String getMockInfoFilteredText() {
        return this.mockInfoFilteredText;
    }

    public int getNewItemCount() {
        return this.newItemCount;
    }

    public int getNewLiveCount() {
        return this.newLiveCount;
    }

    public int getNextRerankType() {
        return this.nextRerankType;
    }

    public int getRefreshCacheTimeout() {
        return this.refreshCacheTimeout;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    public int getUpPhoneNotice() {
        return this.upPhoneNotice;
    }

    public int getUpdateItemCount() {
        return this.updateItemCount;
    }

    public C1024430cek getXDaysGuide() {
        return this.xDaysGuide;
    }

    public boolean isRecommendInterestedFlow() {
        return this.isRecommendInterestedFlow;
    }

    public boolean isUseBackup() {
        return this.useBackup;
    }

    public boolean isHasMore() {
        if (this.hasMore == 1) {
            return true;
        }
        return false;
    }

    public boolean needCache() {
        if (this.needCache == 1) {
            return true;
        }
        return false;
    }

    public boolean needDeleteCache() {
        if (this.needDeleteCache == 1) {
            return true;
        }
        return false;
    }

    public boolean needUseCache() {
        if (this.cacheControlV2 == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public FollowFeedList m847clone() {
        try {
            FollowFeedList followFeedList = (FollowFeedList) super.clone();
            followFeedList.errMsg = this.errMsg;
            followFeedList.hasMore = this.hasMore;
            followFeedList.minCursor = this.minCursor;
            followFeedList.maxCursor = this.maxCursor;
            followFeedList.requestId = this.requestId;
            followFeedList.mItems = (ArrayList) ((ArrayList) this.mItems).clone();
            followFeedList.fetchRecommend = this.fetchRecommend;
            followFeedList.logPb = this.logPb;
            followFeedList.cursor = this.cursor;
            followFeedList.level = this.level;
            followFeedList.lastViewData = this.lastViewData;
            followFeedList.newItemCount = this.newItemCount;
            followFeedList.newLiveCount = this.newLiveCount;
            followFeedList.feedType = this.feedType;
            followFeedList.updateItemCount = this.updateItemCount;
            followFeedList.blankPanelText = this.blankPanelText;
            followFeedList.isRecommendInterestedFlow = this.isRecommendInterestedFlow;
            followFeedList.refreshCacheTimeout = this.refreshCacheTimeout;
            followFeedList.alreadyXDaysGuide = this.alreadyXDaysGuide;
            followFeedList.xDaysGuide = this.xDaysGuide;
            followFeedList.useBackup = this.useBackup;
            return followFeedList;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre.fol33", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public void setAlreadyLastView(int i) {
        this.alreadyLastView = i;
    }

    public void setAlreadyXDaysGuide(int i) {
        this.alreadyXDaysGuide = i;
    }

    public void setBlankPanelText(String str) {
        this.blankPanelText = str;
    }

    public void setCursor(long j) {
        this.cursor = j;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setFeedType(int i) {
        this.feedType = i;
    }

    public void setFetchRecommend(int i) {
        this.fetchRecommend = i;
    }

    public void setHasMore(int i) {
        this.hasMore = i;
    }

    public void setIsRecommend(int i) {
        this.isRecommend = i;
    }

    public void setItems(List<FollowFeed> list) {
        this.mItems = list;
    }

    @Override // X.InterfaceC1290090jZE
    public void setJsonData(String str) {
        this.jsonData = str;
    }

    public void setLastViewData(C1024430cek c1024430cek) {
        this.lastViewData = c1024430cek;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setMaxCursor(long j) {
        this.maxCursor = j;
    }

    public void setMinCursor(long j) {
        this.minCursor = j;
    }

    public void setNewItemCount(int i) {
        this.newItemCount = i;
    }

    public void setNewLiveCount(int i) {
        this.newLiveCount = i;
    }

    public void setNextRerankType(int i) {
        this.nextRerankType = i;
    }

    public void setRefreshCacheTimeout(int i) {
        this.refreshCacheTimeout = i;
    }

    public void setUpPhoneNotice(int i) {
        this.upPhoneNotice = i;
    }

    public void setUpdateItemCount(int i) {
        this.updateItemCount = i;
    }

    public void setUseBackup(boolean z) {
        this.useBackup = z;
    }

    public void setXDaysGuide(C1024430cek c1024430cek) {
        this.xDaysGuide = c1024430cek;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        this.requestId = str;
        Iterator<FollowFeed> it = this.mItems.iterator();
        while (it.hasNext()) {
            it.next().setRequestId(str);
        }
    }
}
