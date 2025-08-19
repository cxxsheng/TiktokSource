package com.ss.android.ugc.aweme.feed.model;

import X.C798902xU;
import X.InterfaceC1290660ja9;
import X.InterfaceC1292640jdL;
import X.InterfaceC1331780keT;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.longvideo.WatchHistory;
import com.ss.android.ugc.aweme.feed.model.poi.PoiClassInfoStruct;
import com.ss.android.ugc.aweme.feed.model.poi.PoiOpTabStruct;
import com.ss.android.ugc.aweme.poi.model.PoiOpCardStruct;
import com.ss.android.ugc.single.idl_minifier.IdlIdentifiable;
import com.ss.ugc.aweme.ChallengeCardStruct;
import com.ss.ugc.aweme.ChimeVideoInfo;
import com.ss.ugc.aweme.ClientCacheStrategy;
import com.ss.ugc.aweme.HotsoonInfoFeed;
import com.ss.ugc.aweme.PlacerDebugFilterInfo;
import com.ss.ugc.aweme.RelatedFeedExtraStruct;
import com.ss.ugc.aweme.RelatedXiguaGuideStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes44.dex */
public class FeedItemList implements InterfaceC1331780keT, InterfaceC1292640jdL, InterfaceC1290660ja9, IdlIdentifiable {
    public static final ProtoAdapter<FeedItemList> ADAPTER = new Protobufaweme_v2_feed_responseAdapter();
    public volatile boolean appendCache;

    @SerializedName("aweme_acl")
    public AwemeACLShare awemeACLShareInfo;

    @SerializedName("block_code")
    public int blockCode;

    @SerializedName("cache_item_ids")
    public String cacheItemIds;

    @SerializedName("challenge_card_list")
    public List<ChallengeCardStruct> challengeCardStructList;

    @SerializedName("chime_video_list")
    public List<ChimeVideoInfo> chimeVideoList;
    public String cityCode;

    @SerializedName("client_cache_strategy")
    public ClientCacheStrategy clientCacheStrategy;

    @SerializedName("content_sdk_filter_items")
    public String contentSdkFilterItems;

    @SerializedName("current_city")
    public NearbyCityBean currentCity;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("DebugInfo")
    public String debuginfo;

    @SerializedName("disable_adjust_for_cache")
    public Boolean disableAdjustForCache;

    @SerializedName("disabled_item_ids")
    public List<String> disableItemIds;

    @SerializedName("enable_client_ads_strategy")
    public Boolean enableClientAdsStrategy;

    @SerializedName("enable_re_rank")
    public boolean enableReRank;

    @SerializedName("enable_splash_show")
    public Boolean enableSplashShow;

    @SerializedName("error_code")
    public int error_code;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra;

    @SerializedName("extra_info")
    public String extraInfo;
    public int fetchType;

    @SerializedName("filter_infos")
    public List<PlacerDebugFilterInfo> filterInfos;

    @SerializedName("first_item_ids")
    public String firstItemIds;

    @SerializedName("forward_has_more")
    public int forwardHasMore;

    @SerializedName("has_locate_item")
    public boolean hasLocateItem;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("is_hiding_invalid_item")
    public int hidingInvalidItem;

    @SerializedName("home_model")
    public Integer homeModel;

    @SerializedName("guide_word")
    public HotSearchGuideWord hotSearchGuideWord;

    @SerializedName("hotsoon_text")
    public String hotSoonText;

    @SerializedName("hotsoon_filtered_count")
    public int hotsoonFilteredCount;

    @SerializedName("hotsoon_has_more")
    public int hotsoonHasMore;

    @SerializedName("hotsoon_info_feed")
    public HotsoonInfoFeed hotsoonInfoFeed;

    @SerializedName("invalid_item_count")
    public int invalidItemCount;

    @SerializedName("invalid_item_id_list")
    public List<String> invalidItemIdList;

    @SerializedName("invalid_item_text")
    public String invalidItemText;

    @SerializedName("is_clear_invalid_item")
    public int isClearInvalidItem;
    public boolean isFromUnusedFeed;

    @SerializedName("aweme_list")
    public List<Aweme> items;

    @SerializedName("locate_from")
    public int locateFrom;

    @SerializedName("locate_item_available")
    public boolean locateItemAvailable;

    @SerializedName("locate_item_cursor")
    public long locateItemCursor;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName(alternate = {"max_time"}, value = "max_cursor")
    public long maxCursor;

    @SerializedName(alternate = {"min_time"}, value = "min_cursor")
    public long minCursor;
    public transient Long networkInfoKey;

    @SerializedName("offset")
    public int offset;

    @SerializedName("page_id")
    public String pageId;

    @SerializedName("pitaya_features")
    public String pitayaFeatures;

    @SerializedName("pitaya_type")
    public int pitayaType;

    @SerializedName("poi_class_info_list")
    public List<PoiClassInfoStruct> poiClassInfoStructList;

    @SerializedName("poi_op_card_list")
    public List<PoiOpCardStruct> poiOpCardStructs;

    @SerializedName("poi_op_tab_list")
    public List<PoiOpTabStruct> poiOpTabStructs;

    @SerializedName("post_serial")
    public int postSerial;

    @SerializedName("post_serial_show_style")
    public int postSerialShowStyle;

    @SerializedName("preload_ads")
    public List<Aweme> preloadAds;

    @SerializedName("preload_awemes")
    public List<Aweme> preloadAwemes;

    @SerializedName("pull_toast")
    public String pullToast;

    @SerializedName("rec_follow_unread_cnt")
    public int recFollowUnreadCnt;

    @SerializedName("refresh_clear")
    public int refreshClear;

    @SerializedName("related_feed_extra")
    public RelatedFeedExtraStruct relatedFeedExtra;

    @SerializedName("related_item_diversion_style")
    public int relatedItemDiversionStyle;

    @SerializedName("related_item_diversion_type")
    public int relatedItemDiversionType;

    @SerializedName("related_xigua_guide_info")
    public RelatedXiguaGuideStruct relatedXiguaGuideInfo;

    @SerializedName("remain_item_ids")
    public String remainItemIds;
    public volatile boolean replaceFake;

    @SerializedName("replace_series_cover")
    public int replaceSeriesCover;

    @SerializedName("rid")
    public String requestId;

    @SerializedName("request_item_cursor")
    public long requestItemCursor;

    @SerializedName("sati_param_for_card")
    public String satiParamForCard;

    @SerializedName("sati_param_for_pitaya")
    public String satiParamForPitaya;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("aggr_shared_story")
    public boolean sharedStory;

    @SerializedName("shopping_inner_slogan")
    public String shoppingInnerSlogan;

    @SerializedName("status_code")
    public int status_code;

    @SerializedName("status_msg")
    public String status_msg;

    @SerializedName("time_query_anchor_id")
    public String timelineAnchorAid;

    @SerializedName("time_list")
    public List<String> timelineData;

    @SerializedName("uid")
    public String uid;

    @SerializedName("not_login_module")
    public ProfileUnLoginPostGuide unLoginGuide;

    @SerializedName("latest_history")
    public WatchHistory watchHistory;

    @SerializedName("locate_offset")
    public int locateOffset = -1;

    @SerializedName("provider")
    public String provider = "";
    public Map<String, String> localExtra = new HashMap();

    @Override // com.ss.android.ugc.single.idl_minifier.IdlIdentifiable
    public final /* synthetic */ String getIdlIdentifier() {
        return IdlIdentifiable.CC.$default$getIdlIdentifier(this);
    }

    @Override // com.ss.android.ugc.single.idl_minifier.IdlIdentifiable
    public final /* synthetic */ void setIdlIdentifier(String str) {
        IdlIdentifiable.CC.$default$setIdlIdentifier(this, str);
    }

    public void setReplaceFake() {
        this.replaceFake = true;
    }

    public AwemeACLShare getAwemeACLShareInfo() {
        return this.awemeACLShareInfo;
    }

    public int getBlockCode() {
        return this.blockCode;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public NearbyCityBean getCurrentCity() {
        return this.currentCity;
    }

    public long getCursor() {
        return this.cursor;
    }

    public List<String> getDisableItemIds() {
        return this.disableItemIds;
    }

    @Override // X.InterfaceC1292640jdL
    public int getErrorCode() {
        return this.error_code;
    }

    @Override // X.InterfaceC1292640jdL
    public Extra getExtra() {
        return this.extra;
    }

    public int getFetchType() {
        return this.fetchType;
    }

    public int getForwardHasMore() {
        return this.forwardHasMore;
    }

    public int getHasMore() {
        return this.hasMore;
    }

    public int getHidingInvalidItem() {
        return this.hidingInvalidItem;
    }

    public HotSearchGuideWord getHotSearchGuideWord() {
        return this.hotSearchGuideWord;
    }

    public String getHotSoonText() {
        return this.hotSoonText;
    }

    public int getHotsoonFilteredCount() {
        return this.hotsoonFilteredCount;
    }

    public int getHotsoonHasMore() {
        return this.hotsoonHasMore;
    }

    public int getInvalidItemCount() {
        return this.invalidItemCount;
    }

    public List<String> getInvalidItemIdList() {
        return this.invalidItemIdList;
    }

    public String getInvalidItemText() {
        return this.invalidItemText;
    }

    public int getIsClearInvalidItem() {
        return this.isClearInvalidItem;
    }

    public List<Aweme> getItems() {
        return this.items;
    }

    public Map<String, String> getLocalExtra() {
        return this.localExtra;
    }

    public int getLocateFrom() {
        return this.locateFrom;
    }

    public long getLocateItemCursor() {
        return this.locateItemCursor;
    }

    public int getLocateOffset() {
        return this.locateOffset;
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

    public Long getNetworkInfoKey() {
        return this.networkInfoKey;
    }

    public String getPitayaFeatures() {
        return this.pitayaFeatures;
    }

    public int getPitayaType() {
        return this.pitayaType;
    }

    public List<PoiClassInfoStruct> getPoiClassInfoStructList() {
        return this.poiClassInfoStructList;
    }

    public int getPostSerial() {
        return this.postSerial;
    }

    public int getPostSerialShowStyle() {
        return this.postSerialShowStyle;
    }

    public List<Aweme> getPreloadAds() {
        return this.preloadAds;
    }

    public List<Aweme> getPreloadAwemes() {
        return this.preloadAwemes;
    }

    public String getProvider() {
        return this.provider;
    }

    public String getPullToast() {
        return this.pullToast;
    }

    public int getRecFollowUnreadCnt() {
        return this.recFollowUnreadCnt;
    }

    public int getRefreshClear() {
        return this.refreshClear;
    }

    public int getReplaceSeriesCover() {
        return this.replaceSeriesCover;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    public long getRequestItemCursor() {
        return this.requestItemCursor;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public boolean getSharedStory() {
        return this.sharedStory;
    }

    public String getShoppingInnerSlogan() {
        return this.shoppingInnerSlogan;
    }

    @Override // X.InterfaceC1292640jdL
    public int getStatusCode() {
        return this.status_code;
    }

    @Override // X.InterfaceC1292640jdL
    public String getStatusMsg() {
        return this.status_msg;
    }

    public String getTimelineAnchorAid() {
        return this.timelineAnchorAid;
    }

    public List<String> getTimelineData() {
        return this.timelineData;
    }

    public String getUid() {
        return this.uid;
    }

    public ProfileUnLoginPostGuide getUnLoginGuide() {
        return this.unLoginGuide;
    }

    public WatchHistory getWatchHistory() {
        return this.watchHistory;
    }

    public boolean isEnableReRank() {
        return this.enableReRank;
    }

    public boolean isFromUnusedFeed() {
        return this.isFromUnusedFeed;
    }

    public boolean isHasLocateItem() {
        return this.hasLocateItem;
    }

    public boolean isLocateItemAvailable() {
        return this.locateItemAvailable;
    }

    public boolean isForwardHasMore() {
        if (this.forwardHasMore == 1) {
            return true;
        }
        return false;
    }

    public boolean isHasMore() {
        if (this.hasMore == 1) {
            return true;
        }
        return false;
    }

    public boolean isRefreshClear() {
        if (this.refreshClear == 1) {
            return true;
        }
        return false;
    }

    public void resetForceAppend() {
        this.replaceFake = false;
        this.appendCache = false;
    }

    public boolean isForceAppend() {
        if (!this.replaceFake && !this.appendCache) {
            return false;
        }
        return true;
    }

    public int size() {
        List<Aweme> list = this.items;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public FeedItemList m841clone() {
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.minCursor = this.minCursor;
        feedItemList.maxCursor = this.maxCursor;
        feedItemList.cursor = this.cursor;
        feedItemList.hasMore = this.hasMore;
        feedItemList.items = C798902xU.LIZ(this.items);
        feedItemList.requestId = this.requestId;
        feedItemList.refreshClear = this.refreshClear;
        feedItemList.extra = this.extra;
        feedItemList.status_code = this.status_code;
        feedItemList.status_msg = this.status_msg;
        feedItemList.error_code = this.error_code;
        feedItemList.currentCity = this.currentCity;
        feedItemList.poiClassInfoStructList = this.poiClassInfoStructList;
        feedItemList.poiOpTabStructs = this.poiOpTabStructs;
        feedItemList.poiOpCardStructs = this.poiOpCardStructs;
        feedItemList.challengeCardStructList = this.challengeCardStructList;
        feedItemList.blockCode = this.blockCode;
        feedItemList.hotSearchGuideWord = this.hotSearchGuideWord;
        feedItemList.preloadAds = this.preloadAds;
        feedItemList.fetchType = this.fetchType;
        feedItemList.replaceFake = this.replaceFake;
        feedItemList.appendCache = this.appendCache;
        feedItemList.localExtra = this.localExtra;
        feedItemList.isFromUnusedFeed = this.isFromUnusedFeed;
        feedItemList.logPb = this.logPb;
        feedItemList.cityCode = this.cityCode;
        feedItemList.invalidItemCount = this.invalidItemCount;
        feedItemList.hidingInvalidItem = this.hidingInvalidItem;
        feedItemList.invalidItemText = this.invalidItemText;
        feedItemList.awemeACLShareInfo = this.awemeACLShareInfo;
        feedItemList.pitayaType = this.pitayaType;
        feedItemList.pitayaFeatures = this.pitayaFeatures;
        feedItemList.sharedStory = this.sharedStory;
        feedItemList.unLoginGuide = this.unLoginGuide;
        feedItemList.locateFrom = this.locateFrom;
        feedItemList.locateOffset = this.locateOffset;
        feedItemList.locateItemAvailable = this.locateItemAvailable;
        feedItemList.forwardHasMore = this.forwardHasMore;
        feedItemList.provider = this.provider;
        return feedItemList;
    }

    public void setAppendCache(boolean z) {
        this.appendCache = z;
    }

    public void setAwemeACLShareInfo(AwemeACLShare awemeACLShare) {
        this.awemeACLShareInfo = awemeACLShare;
    }

    public void setBlockCode(int i) {
        this.blockCode = i;
    }

    public void setCurrentCity(NearbyCityBean nearbyCityBean) {
        this.currentCity = nearbyCityBean;
    }

    public void setCursor(long j) {
        this.cursor = j;
    }

    public void setDisableItemIds(List<String> list) {
        this.disableItemIds = list;
    }

    public void setEnableReRank(boolean z) {
        this.enableReRank = z;
    }

    public void setExtra(Extra extra) {
        this.extra = extra;
    }

    public void setFetchType(int i) {
        this.fetchType = i;
    }

    public void setForwardHasMore(int i) {
        this.forwardHasMore = i;
    }

    public void setFromUnusedFeed(boolean z) {
        this.isFromUnusedFeed = z;
    }

    public void setHasLocateItem(boolean z) {
        this.hasLocateItem = z;
    }

    public void setHasMore(int i) {
        this.hasMore = i;
    }

    public void setHidingInvalidItem(int i) {
        this.hidingInvalidItem = i;
    }

    public void setHotSearchGuideWord(HotSearchGuideWord hotSearchGuideWord) {
        this.hotSearchGuideWord = hotSearchGuideWord;
    }

    public void setHotSoonText(String str) {
        this.hotSoonText = str;
    }

    public void setHotsoonFilteredCount(int i) {
        this.hotsoonFilteredCount = i;
    }

    public void setHotsoonHasMore(int i) {
        this.hotsoonHasMore = i;
    }

    public void setInvalidItemCount(int i) {
        this.invalidItemCount = i;
    }

    public void setInvalidItemIdList(List<String> list) {
        this.invalidItemIdList = list;
    }

    public void setInvalidItemText(String str) {
        this.invalidItemText = str;
    }

    public void setIsClearInvalidItem(int i) {
        this.isClearInvalidItem = i;
    }

    public void setItems(List<Aweme> list) {
        this.items = list;
    }

    public void setLocateFrom(int i) {
        this.locateFrom = i;
    }

    public void setLocateItemAvailable(boolean z) {
        this.locateItemAvailable = z;
    }

    public void setLocateItemCursor(long j) {
        this.locateItemCursor = j;
    }

    public void setLocateOffset(int i) {
        this.locateOffset = i;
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

    @Override // X.InterfaceC1290660ja9
    public void setNetworkInfoKey(Long l) {
        this.networkInfoKey = l;
    }

    public void setPitayaFeatures(String str) {
        this.pitayaFeatures = str;
    }

    public void setPitayaType(int i) {
        this.pitayaType = i;
    }

    public void setPoiClassInfoStructList(List<PoiClassInfoStruct> list) {
        this.poiClassInfoStructList = list;
    }

    public void setPostSerial(int i) {
        this.postSerial = i;
    }

    public void setPreloadAds(List<Aweme> list) {
        this.preloadAds = list;
    }

    public void setPreloadAwemes(List<Aweme> list) {
        this.preloadAwemes = list;
    }

    public void setProvider(String str) {
        this.provider = str;
    }

    public void setRefreshClear(int i) {
        this.refreshClear = i;
    }

    public void setReplaceSeriesCover(int i) {
        this.replaceSeriesCover = i;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setRequestItemCursor(long j) {
        this.requestItemCursor = j;
    }

    public void setSharedStory(boolean z) {
        this.sharedStory = z;
    }

    public void setShoppingInnerSlogan(String str) {
        this.shoppingInnerSlogan = str;
    }

    public void setTimelineAnchorAid(String str) {
        this.timelineAnchorAid = str;
    }

    public void setTimelineData(List<String> list) {
        this.timelineData = list;
    }

    public void setUnLoginGuide(ProfileUnLoginPostGuide profileUnLoginPostGuide) {
        this.unLoginGuide = profileUnLoginPostGuide;
    }

    public void setWatchHistory(WatchHistory watchHistory) {
        this.watchHistory = watchHistory;
    }

    public boolean isCurrentCity(String str) {
        if (TextUtils.isEmpty(this.cityCode)) {
            return false;
        }
        return this.cityCode.equalsIgnoreCase(str);
    }

    public void setCityCode(String str) {
        if (TextUtils.isEmpty(str)) {
            NearbyCityBean nearbyCityBean = this.currentCity;
            if (nearbyCityBean != null) {
                this.cityCode = nearbyCityBean.getCode();
                return;
            }
            return;
        }
        this.cityCode = str;
    }

    public void setLocalExtra(String str, String str2) {
        this.localExtra.put(str, str2);
    }
}
