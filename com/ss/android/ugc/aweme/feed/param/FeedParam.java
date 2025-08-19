package com.ss.android.ugc.aweme.feed.param;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.DanmakuParam;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.SearchFeedParam;
import com.ss.android.ugc.aweme.music.model.DemonstrationContent;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class FeedParam implements Serializable {
    public String accountType;
    public String activityId;
    public int activityVideoType;
    public String aid;
    public Pair<String, String> anchorAid;
    public String anchorId;
    public String authorName;
    public String avatarBtmId;
    public String avatarBtmPageId;
    public long awemeCreateTime;
    public String awemeType;
    public List<String> blueDotList;
    public String bottomBarLynxUrl;
    public List<String> browseUserList;
    public String campaignActId;
    public String campaignTaskId;
    public String campaignToken;
    public String campaignType;
    public String carrierType;
    public int cellDetailType;
    public String cellId;
    public String challengeId;
    public String challengeProfileFrom;
    public int challengeSortType;
    public String challengeTabName;
    public int channelId;
    public String cid;
    public String cidFromSearch;
    public String cids;
    public String cityName;
    public boolean clickEnterDetail;
    public String collectUserIdStr;
    public String columnType;
    public int commentDeleted;
    public boolean commentForceOpenReply;
    public boolean commentFromMe;
    public String commentLabelText;
    public String commentLabelTracking;
    public int commentUnvisible;
    public String commentUriEnterMethod;
    public String compilationPageType;
    public String contentSource;
    public String convName;
    public int count;
    public float coverHeight;
    public float coverWidth;
    public String creationId;
    public Boolean csrWatchType;
    public int cursor;
    public HashMap<String, String> customAllParams;
    public HashMap<String, String> customCurrentParams;
    public String dataType;
    public String dcm;
    public DemonstrationContent demonstrationContent;
    public String detailTitleText;
    public int douAwemeCount;
    public int douCurAwemeIndex;
    public String downloadUrl;
    public String duetFrom;
    public Long ecClickJumpTime;
    public String ecJumpTag;
    public boolean ecNewContainer;
    public String ecPageName;
    public String ecParams;
    public String ecPendantParams;
    public boolean ecShouldHideBottomBar;
    public String ecomLiveParams;
    public String enterBarFrom;
    public String enterFrom;
    public int enterFromHashCode;
    public String enterFromMerge;
    public String enterFromRequestId;
    public String entranceInfo;
    public String eventType;
    public boolean exposeSharerMsg;
    public boolean fanNumFiveThousands;
    public String feedGroupIdForMixVideo;
    public int feedType;
    public String feedsAwemeId;
    public List<Integer> filterAwemeTypeList;
    public FavoritesFolderInfo folderInfo;
    public boolean forceDeepReelBar;
    public boolean forceSyncPlayer;
    public String from;
    public boolean fromAdsActivity;
    public String fromAuthorId;
    public int fromAwemeType;
    public String fromClickLiveCommodity;
    public String fromContentId;
    public String fromContentType;
    public String fromDetailGid;
    public String fromEntrance;
    public String fromGroupId;
    public int fromRecommendCard;
    public String fromTokenType;
    public List<User> fromUserList;
    public String gdLabel;
    public String gqToken;
    public boolean hasLatestFollowingUser;
    public int hasMore;
    public String hashTagName;
    public String helloCardType;
    public String hotEnterMethod;
    public String hotSearch;
    public boolean hotSpotSyncPlayer;
    public String ids;
    public String imChatType;
    public String imConversationId;
    public String imFromUserId;
    public String imGroupOwnerId;
    public String imGroupOwnerIdType;
    public String imGroupType;
    public String imPrivateType;
    public String imRealAwemeId;
    public String imShareId;
    public String imToUserId;
    public String imageTempId;
    public int index;
    public int initIndex;
    public String insertCid;
    public int inspireTypeByGoldTask;
    public boolean isAdSpot;
    public boolean isAtVideo;
    public boolean isCameraComment;
    public boolean isChain;
    public boolean isCommerceHybridPage;
    public boolean isCommerceMallVideoStyle;
    public boolean isCommerceNewProductCardStyle;
    public boolean isEnterDetailFromCardClick;
    public boolean isFresh;
    public boolean isFromChatDetail;
    public boolean isFromHotSearchRanking;
    public boolean isFromNearbyRedEnvelope;
    public boolean isFromPoiDou;
    public boolean isFromPoiTradeDou;
    public boolean isFromPostList;
    public boolean isFromSearchTopic;
    public boolean isFromSharedAlbum;
    public boolean isFromVideoShare;
    public boolean isHotSearch;
    public boolean isInFsMode;
    public boolean isInMentionFeed;
    public boolean isKolVideoListPage;
    public boolean isMyProfile;
    public boolean isOuterPush;
    public boolean isPoiCollectionVideoDetail;
    public boolean isRecommend;
    public boolean isRelatedVideo;
    public boolean isSearchInnerReRank;
    public boolean isShareMergeCanSlide;
    public boolean isShowFollowReqeustBottomBar;
    public boolean isStory;
    public int isTravelTips;
    public Boolean isTrending;
    public boolean isTrendsFeed;
    public boolean isVideoDiary;
    public String itemIdList;
    public String jumpEnterFrom;
    public String launchEventType;
    public int level1CommentDeleted;
    public String likeEnterMethod;
    public List<String> likeUserList;
    public int listQueryType;
    public int liteRewardCoin;
    public String liveEnterMethod;
    public String liveEnterMethodValue;
    public String livePopType;
    public String liveRoomStructStreamData;
    public int lvAutoOpenOrderPage;
    public String mAidFromCommentReply;
    public String mAidOfCommentReply;
    public String mChatRoomPlayingRealAid;
    public long mCircleId;
    public int mCommentListTab;
    public String mDuetGroupId;
    public Aweme mDuetOriginAweme;
    public String mDuetOriginId;
    public int mDuetVideoDuration;
    public String mImprId;
    public boolean mIsFromChatRoomPlaying;
    public String mListItemId;
    public String mListResultType;
    public String mLiveReason;
    public Object mObject;
    public String mOriginDuetResourceUri;
    public String mPopGoodsDetail;
    public String mSchoolId;
    public SearchFeedParam mSearchFeedParam;
    public String mSearchId;
    public String mSearchListId;
    public String mSearchParams;
    public String mSearchResultId;
    public String mSearchThirdItemId;
    public String mSearchType;
    public String mShouldNotShowPanel;
    public boolean mShowShareToDiaryButton;
    public String mSpecialTopicRegion;
    public boolean mVideoFromDcd;
    public String maxCursor;
    public String mentionPlayMethod;
    public String mentionedUserId;
    public String microAppId;
    public String minCursor;
    public String mixCompilationPlayMethod;
    public String momentId;
    public String musicFeedEnterFrom;
    public String musicId;
    public String mvId;
    public int needAutoShowAnchorPage;
    public boolean needShowDonation;
    public String newSourceId;
    public String newSourceType;
    public int noticeType;
    public String operatorClzName;
    public String oringinType;
    public String outAwemeId;
    public String outFlowOrder;
    public int pageSize;
    public String pitayaOpenFeSchema;
    public int pitayaOpenShare;
    public int pitayaTaskType;
    public boolean playletDanmakuShow;
    public String playletEntrance;
    public String playletId;
    public String playletSchemaBizParam;
    public String playletSchemaTransferParams;
    public String playletVideoPlayMethod;
    public PoiFeedParam poiFeedParam;
    public String preCompilationId;
    public String preEnterMethod;
    public String preloadData;
    public String previousMethod;
    public String previousPage;
    public String processId;
    public String productId;
    public String profileEventMapJson;
    public ProfileToFeedDetailParam profileToFeedDetailParam;
    public String promotionId;
    public String pushId;
    public String pushParams;
    public String queryAwemeMode;
    public int rateType;
    public Map<String, AwemeRawAd> rawAdMap;
    public String reactSessionId;
    public String recReasonFromRecommendCard;
    public String recomType;
    public String referCommodityId;
    public String referSeedId;
    public String referSeedName;
    public String relatedId;
    public boolean reportPlayTimeInDetail;
    public String reqIdFromRecommendCard;
    public String rpEnterFrom;
    public String rpMsgUUid;
    public String rpReflowFrom;
    public SearchDragSwipeParam searchDragSwipeParam;
    public String searchFromCardType;
    public int searchGuideDelay;
    public int searchGuideDuration;
    public String searchKeyword;
    public String searchPage;
    public int searchResultLevel;
    public String secUid;
    public String selectedUid;
    public String seriesId;
    public String serverJumpLvSchema;
    public String shareParamLinkId;
    public String shareParamSecUserId;
    public String shareParamUserId;
    public String shareParamUtmSource;
    public String shareSearchPlayerId;
    public String shareUidForCard;
    public UrlModel shareUserAvatarUrl;
    public long shareUserDid;
    public String shareUserId;
    public String shareUserNickName;
    public String shareUserSecUid;
    public int shareWithTime;
    public boolean shouldShowSearchGuide;
    public boolean showCommentAfterOpen;
    public boolean showCommerceSwipeGesture;
    public boolean showInterestChoose;
    public boolean showShareAfterOpen;
    public boolean showVote;
    public int showingCoverTopLeftCorner;
    public String soloKtvSongId;
    public String sourceBtmToken;
    public String spuId;
    public String stickerId;
    public String structureEnterMethod;
    public String subTabType;
    public String tabName;
    public String tabText;
    public int taskType;
    public String topCommentId;
    public String traceSessionId;
    public String tracker;
    public int trendingRank;
    public Long trendsId;
    public String tutorialId;
    public int type;
    public String uid;
    public List<String> uidList;
    public int unreadCount;
    public boolean usePoiDouStyleB;
    public List<String> userList;
    public long videoCurrentPosition;
    public String videoDiaryUrl;
    public String videoShareHightLight;
    public int videoType;
    public String vsEnterFrom;
    public String vsEntranceType;
    public String vsGroupId;
    public String vsResultId;
    public String vsSessionId;
    public String yszCid;
    public String paymentEntranceKey = "";
    public HashMap<String, String> extra = new HashMap<>();
    public HashMap<String, String> logExtra = new HashMap<>();
    public List<String> eventTrackSourceList = null;
    public int pageType = 0;
    public int commentLabelType = -1;
    public String previousPagePosition = "other_places";
    public ShootParam shootParam = null;
    public DanmakuParam mDanmakuParam = null;
    public boolean enableSlidesRelated = true;
    public String playletFromGroupId = null;
    public String commentFeedFromPage = null;
    public String commentFeedFromAid = null;
    public String photosDisableAutoPlayAid = null;
    public String photosKeepPlayerPauseAid = null;
    public String hashTagFromGroupId = null;
    public String firstPage = null;
    public String homePageUserId = "";
    public boolean isFromProfileMention = false;
    public String serverInnerJumpParams = null;
    public int collectFeedback = 0;
    public String enterMethodValue = "click";
    public long optionId = -1;
    public Boolean isDetailPreviewLiveViewHolder = Boolean.FALSE;
    public boolean isFromMessageInFamiliar = false;
    public boolean shouldSyncPlayStatusFromRelatedVideo = false;
    public String openSelectionPanel = "";
    public boolean paidliveDirectDelivery = false;
    public boolean disableDoubleClick = false;
    public boolean disableSwipeToLeft = true;
    public boolean needScroll = true;
    public int contentCount = 0;
    public int currentIndex = 0;
    public int fromIndex = 0;
    public boolean isAutoPlay = true;
    public String toUserId = null;
    public String refId = "";
    public String authorId = "";
    public int forceLoadReplyForCid = 0;
    public VideoCutDetailParam videoCutDetailParam = null;
    public String mixPicType = "";
    public long compilationOrder = 0;
    public long compilationFromOrder = 0;
    public boolean fromPush = false;
    public String profileUid = "";
    public String profileSecUid = "";
    public Integer specialFollowStatus = null;
    public Long favoriteCommentTimestamp = null;
    public int favoriteCommentNewCommentCount = 0;
    public int favoriteCommentPageSource = 0;
    public Long drawOrderSearch = -1L;
    public String poiLiveParam = "";
    public String poiLiveEnvParam = "";
    public int initPhotoPosition = 0;
    public boolean isChallengeCollectBottomBarShow = false;
    public int commentOpenFromType = 0;
    public int recommendRank = -1;
    public Map<String, Integer> recommendRankMap = null;
    public String scene = "";
    public boolean skipFirstVideoContinuePlay = false;
    public boolean mlChannelBackInsert = false;
    public float videoEntranceSpeed = 0.0f;
    public boolean enableDetailActivityVideoCoverTransition = false;
    public int similarAdType = 0;
    public String multiTitle = "";
    public int msgTypeFromNoticePage = 0;
    public int noticeAtMeMsgSubType = -1;
    public int nearbySubEnterFrom = 0;
    public String nearbyInnerPageSearchType = "";
    public String grouponSignInEnterMethod = "";
    public int fromRecommendCardImprOrder = -1;
    public long fansCountFromRecommendCard = 0;
    public String sceneFrom = "";
    public boolean isFromOuterPush = false;
    public String subScene = null;
    public boolean isFromBarFirstVideo = false;
    public boolean isBasicSeekBar = false;
    public HashMap<String, String> awemeRequestParams = new HashMap<>();
    public boolean isFromForwardSticker = false;
    public boolean isShareText = false;
    public boolean isShareVideo = false;

    public boolean isSearchTopic() {
        return true;
    }

    public boolean ecShouldHideBottomBar() {
        return this.ecShouldHideBottomBar;
    }

    public boolean enableMLChannelBackInsert() {
        return this.mlChannelBackInsert;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public String getActivityId() {
        return this.activityId;
    }

    public int getActivityVideoType() {
        return this.activityVideoType;
    }

    public String getAid() {
        return this.aid;
    }

    public String getAidFromCommentReply() {
        return this.mAidFromCommentReply;
    }

    public String getAidOfCommentReply() {
        return this.mAidOfCommentReply;
    }

    public Pair<String, String> getAnchorAid() {
        return this.anchorAid;
    }

    public String getAnchorId() {
        return this.anchorId;
    }

    public boolean getAtVideo() {
        return this.isAtVideo;
    }

    public String getAuthorId() {
        return this.authorId;
    }

    public String getAuthorName() {
        return this.authorName;
    }

    public String getAvatarBtmId() {
        return this.avatarBtmId;
    }

    public String getAvatarBtmPageId() {
        return this.avatarBtmPageId;
    }

    public long getAwemeCreateTime() {
        return this.awemeCreateTime;
    }

    public HashMap<String, String> getAwemeRequestParams() {
        return this.awemeRequestParams;
    }

    public String getAwemeType() {
        return this.awemeType;
    }

    public List<String> getBlueDotList() {
        return this.blueDotList;
    }

    public String getBottomBarLynxUrl() {
        return this.bottomBarLynxUrl;
    }

    public List<String> getBrowseUserList() {
        return this.browseUserList;
    }

    public String getCarrierType() {
        return this.carrierType;
    }

    public int getCellDetailType() {
        return this.cellDetailType;
    }

    public String getCellId() {
        return this.cellId;
    }

    public String getChallengeId() {
        return this.challengeId;
    }

    public String getChallengeProfileFrom() {
        return this.challengeProfileFrom;
    }

    public int getChallengeSortType() {
        return this.challengeSortType;
    }

    public String getChallengeTabName() {
        return this.challengeTabName;
    }

    public int getChannelId() {
        return this.channelId;
    }

    public String getChatRoomPlayingRealAid() {
        return this.mChatRoomPlayingRealAid;
    }

    public String getCid() {
        return this.cid;
    }

    public String getCidFromSearch() {
        return this.cidFromSearch;
    }

    public String getCids() {
        return this.cids;
    }

    public long getCircleId() {
        return this.mCircleId;
    }

    public int getCollectFeedback() {
        return this.collectFeedback;
    }

    public String getCollectUserIdStr() {
        return this.collectUserIdStr;
    }

    public String getColumnType() {
        return this.columnType;
    }

    public int getCommentDeleted() {
        return this.commentDeleted;
    }

    public String getCommentFeedFromAid() {
        return this.commentFeedFromAid;
    }

    public String getCommentFeedFromPage() {
        return this.commentFeedFromPage;
    }

    public String getCommentLabelText() {
        return this.commentLabelText;
    }

    public String getCommentLabelTracking() {
        return this.commentLabelTracking;
    }

    public int getCommentLabelType() {
        return this.commentLabelType;
    }

    public int getCommentListTab() {
        return this.mCommentListTab;
    }

    public int getCommentOpenFromType() {
        return this.commentOpenFromType;
    }

    public int getCommentUnvisible() {
        return this.commentUnvisible;
    }

    public String getCommentUriEnterMethod() {
        return this.commentUriEnterMethod;
    }

    public long getCompilationFromOrder() {
        return this.compilationFromOrder;
    }

    public long getCompilationOrder() {
        return this.compilationOrder;
    }

    public String getCompilationPageType() {
        return this.compilationPageType;
    }

    public int getContentCount() {
        return this.contentCount;
    }

    public String getContentSource() {
        return this.contentSource;
    }

    public String getConvName() {
        return this.convName;
    }

    public int getCount() {
        return this.count;
    }

    public float getCoverHeight() {
        return this.coverHeight;
    }

    public float getCoverWidth() {
        return this.coverWidth;
    }

    public String getCreationId() {
        return this.creationId;
    }

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    public int getCursor() {
        return this.cursor;
    }

    public DanmakuParam getDanmakuParam() {
        return this.mDanmakuParam;
    }

    public String getDataType() {
        return this.dataType;
    }

    public String getDcm() {
        return this.dcm;
    }

    public DemonstrationContent getDemonstrationContent() {
        return this.demonstrationContent;
    }

    public String getDetailTitleText() {
        return this.detailTitleText;
    }

    public int getDouAwemeCount() {
        return this.douAwemeCount;
    }

    public int getDouCurAwemeIndex() {
        return this.douCurAwemeIndex;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getDuetFrom() {
        return this.duetFrom;
    }

    public String getDuetGroupId() {
        return this.mDuetGroupId;
    }

    public Aweme getDuetOriginAweme() {
        return this.mDuetOriginAweme;
    }

    public String getDuetOriginId() {
        return this.mDuetOriginId;
    }

    public int getDuetVideoDuration() {
        return this.mDuetVideoDuration;
    }

    public Long getECClickJumpTime() {
        return this.ecClickJumpTime;
    }

    public String getECJumpTag() {
        return this.ecJumpTag;
    }

    public String getEcPageName() {
        return this.ecPageName;
    }

    public String getEcParams() {
        return this.ecParams;
    }

    public String getEcPendantParams() {
        return this.ecPendantParams;
    }

    public String getEcomLiveParams() {
        return this.ecomLiveParams;
    }

    public String getEnterBarFrom() {
        return this.enterBarFrom;
    }

    public String getEnterFrom() {
        return this.enterFrom;
    }

    public int getEnterFromHashCode() {
        return this.enterFromHashCode;
    }

    public String getEnterFromRequestId() {
        return this.enterFromRequestId;
    }

    public String getEnterMethodValue() {
        return this.enterMethodValue;
    }

    public String getEntranceInfo() {
        return this.entranceInfo;
    }

    public List<String> getEventTrackSourceList() {
        return this.eventTrackSourceList;
    }

    public String getEventType() {
        return this.eventType;
    }

    public HashMap<String, String> getExtra() {
        return this.extra;
    }

    public long getFansCountFromRecommendCard() {
        return this.fansCountFromRecommendCard;
    }

    public int getFavoriteCommentNewCommentCount() {
        return this.favoriteCommentNewCommentCount;
    }

    public int getFavoriteCommentPageSource() {
        return this.favoriteCommentPageSource;
    }

    public Long getFavoriteCommentTimestamp() {
        return this.favoriteCommentTimestamp;
    }

    public String getFeedGroupIdForMixVideo() {
        return this.feedGroupIdForMixVideo;
    }

    public int getFeedType() {
        return this.feedType;
    }

    public String getFeedsAwemeId() {
        return this.feedsAwemeId;
    }

    public List<Integer> getFilterAwemeTypeList() {
        return this.filterAwemeTypeList;
    }

    public String getFirstPage() {
        return this.firstPage;
    }

    public FavoritesFolderInfo getFolderInfo() {
        return this.folderInfo;
    }

    public boolean getForceDeepReelBar() {
        return this.forceDeepReelBar;
    }

    public int getForceLoadReplyForCid() {
        return this.forceLoadReplyForCid;
    }

    public String getFrom() {
        return this.from;
    }

    public int getFromAwemeType() {
        return this.fromAwemeType;
    }

    public String getFromClickLiveCommodity() {
        return this.fromClickLiveCommodity;
    }

    public String getFromDetailGid() {
        return this.fromDetailGid;
    }

    public String getFromEntrance() {
        return this.fromEntrance;
    }

    public String getFromGroupId() {
        return this.fromGroupId;
    }

    public int getFromIndex() {
        return this.fromIndex;
    }

    public int getFromRecommendCard() {
        return this.fromRecommendCard;
    }

    public int getFromRecommendCardImprOrder() {
        return this.fromRecommendCardImprOrder;
    }

    public String getFromTokenType() {
        return this.fromTokenType;
    }

    public List<User> getFromUserList() {
        return this.fromUserList;
    }

    public String getGQToken() {
        return this.gqToken;
    }

    public String getGdLabel() {
        return this.gdLabel;
    }

    public String getGrouponSignInEnterMethod() {
        return this.grouponSignInEnterMethod;
    }

    public int getHasMore() {
        return this.hasMore;
    }

    public String getHashTagFromGroupId() {
        return this.hashTagFromGroupId;
    }

    public String getHashTagName() {
        return this.hashTagName;
    }

    public String getHelloCardType() {
        return this.helloCardType;
    }

    public String getHomePageUserId() {
        return this.homePageUserId;
    }

    public String getHotEnterMethod() {
        return this.hotEnterMethod;
    }

    public String getHotSearch() {
        return this.hotSearch;
    }

    public String getIds() {
        return this.ids;
    }

    public String getImChatType() {
        return this.imChatType;
    }

    public String getImConversationId() {
        return this.imConversationId;
    }

    public String getImFromUserId() {
        return this.imFromUserId;
    }

    public String getImGroupOwnerId() {
        return this.imGroupOwnerId;
    }

    public String getImGroupOwnerIdType() {
        return this.imGroupOwnerIdType;
    }

    public String getImGroupType() {
        return this.imGroupType;
    }

    public String getImPrivateType() {
        return this.imPrivateType;
    }

    public String getImRealAwemeId() {
        return this.imRealAwemeId;
    }

    public String getImShareId() {
        return this.imShareId;
    }

    public String getImToUserId() {
        return this.imToUserId;
    }

    public String getImageTempId() {
        return this.imageTempId;
    }

    public int getIndex() {
        return this.index;
    }

    public int getInitIndex() {
        return this.initIndex;
    }

    public int getInitPhotoPosition() {
        return this.initPhotoPosition;
    }

    public String getInsertCid() {
        return this.insertCid;
    }

    public int getInspireTypeByGoldTask() {
        return this.inspireTypeByGoldTask;
    }

    public boolean getIsFromMessageInFamiliar() {
        return this.isFromMessageInFamiliar;
    }

    public boolean getIsFromOuterPush() {
        return this.isFromOuterPush;
    }

    public boolean getIsInMentionFeed() {
        return this.isInMentionFeed;
    }

    public int getIsTravelTips() {
        return this.isTravelTips;
    }

    public String getItemIdList() {
        return this.itemIdList;
    }

    public String getJumpEnterFrom() {
        return this.jumpEnterFrom;
    }

    public String getLaunchEventType() {
        return this.launchEventType;
    }

    public int getLevel1CommentDeleted() {
        return this.level1CommentDeleted;
    }

    public String getLikeEnterMethod() {
        return this.likeEnterMethod;
    }

    public List<String> getLikeUserList() {
        return this.likeUserList;
    }

    public String getListItemId() {
        return this.mListItemId;
    }

    public int getListQueryType() {
        return this.listQueryType;
    }

    public String getListResultType() {
        return this.mListResultType;
    }

    public int getLiteRewardCoin() {
        return this.liteRewardCoin;
    }

    public String getLiveEnterMethodValue() {
        return this.liveEnterMethodValue;
    }

    public String getLivePopType() {
        return this.livePopType;
    }

    public String getLiveReason() {
        return this.mLiveReason;
    }

    public String getLiveRoomStructStreamData() {
        return this.liveRoomStructStreamData;
    }

    public HashMap<String, String> getLogExtra() {
        return this.logExtra;
    }

    public int getLvAutoOpenOrderPage() {
        return this.lvAutoOpenOrderPage;
    }

    public String getMaxCursor() {
        return this.maxCursor;
    }

    public String getMentionPlayMethod() {
        return this.mentionPlayMethod;
    }

    public String getMentionedUserId() {
        return this.mentionedUserId;
    }

    public String getMicroAppId() {
        return this.microAppId;
    }

    public String getMinCursor() {
        return this.minCursor;
    }

    public String getMixCompilationPlayMethod() {
        return this.mixCompilationPlayMethod;
    }

    public String getMixPicType() {
        return this.mixPicType;
    }

    public String getMomentId() {
        return this.momentId;
    }

    public int getMsgTypeFromNoticePage() {
        return this.msgTypeFromNoticePage;
    }

    public String getMultiTitle() {
        return this.multiTitle;
    }

    public String getMusicFeedEnterFrom() {
        return this.musicFeedEnterFrom;
    }

    public String getMusicId() {
        return this.musicId;
    }

    public String getMvId() {
        return this.mvId;
    }

    public String getNearbyInnerPageSearchType() {
        return this.nearbyInnerPageSearchType;
    }

    public int getNearbySubEnterFrom() {
        return this.nearbySubEnterFrom;
    }

    public boolean getNeedShowDonation() {
        return this.needShowDonation;
    }

    public String getNewSourceId() {
        return this.newSourceId;
    }

    public String getNewSourceType() {
        return this.newSourceType;
    }

    public int getNoticeAtMeMsgSubType() {
        return this.noticeAtMeMsgSubType;
    }

    public int getNoticeType() {
        return this.noticeType;
    }

    public Object getObject() {
        return this.mObject;
    }

    public String getOpenSelectionPanel() {
        return this.openSelectionPanel;
    }

    public String getOperatorClzName() {
        return this.operatorClzName;
    }

    public long getOptionId() {
        return this.optionId;
    }

    public String getOriginDuetResourceUri() {
        return this.mOriginDuetResourceUri;
    }

    public String getOringinType() {
        return this.oringinType;
    }

    public String getOutAwemeId() {
        return this.outAwemeId;
    }

    public String getOutFlowOrder() {
        return this.outFlowOrder;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public int getPageType() {
        return this.pageType;
    }

    public String getPaymentEntranceKey() {
        return this.paymentEntranceKey;
    }

    public String getPhotosDisableAutoPlayAid() {
        return this.photosDisableAutoPlayAid;
    }

    public String getPhotosKeepPlayerPauseAid() {
        return this.photosKeepPlayerPauseAid;
    }

    public String getPitayaOpenFeSchema() {
        return this.pitayaOpenFeSchema;
    }

    public int getPitayaOpenShare() {
        return this.pitayaOpenShare;
    }

    public int getPitayaTaskType() {
        return this.pitayaTaskType;
    }

    public String getPlayletEntrance() {
        return this.playletEntrance;
    }

    public String getPlayletFromGroupId() {
        return this.playletFromGroupId;
    }

    public String getPlayletSchemaBizParam() {
        return this.playletSchemaBizParam;
    }

    public String getPlayletSchemaTransferParams() {
        return this.playletSchemaTransferParams;
    }

    public String getPoiLiveEnvParam() {
        return this.poiLiveEnvParam;
    }

    public String getPoiLiveParam() {
        return this.poiLiveParam;
    }

    public String getPopGoodsDetail() {
        return this.mPopGoodsDetail;
    }

    public String getPreCompilationId() {
        return this.preCompilationId;
    }

    public String getPreEnterMethod() {
        return this.preEnterMethod;
    }

    public String getPreloadData() {
        return this.preloadData;
    }

    public String getPreviousMethod() {
        return this.previousMethod;
    }

    public String getPreviousPage() {
        return this.previousPage;
    }

    public String getPreviousPagePosition() {
        return this.previousPagePosition;
    }

    public String getProcessId() {
        return this.processId;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getProfileEventMapJson() {
        return this.profileEventMapJson;
    }

    public String getProfileSecUid() {
        return this.profileSecUid;
    }

    public ProfileToFeedDetailParam getProfileToFeedDetailParam() {
        return this.profileToFeedDetailParam;
    }

    public String getProfileUid() {
        return this.profileUid;
    }

    public String getPromotionId() {
        return this.promotionId;
    }

    public String getPushId() {
        return this.pushId;
    }

    public String getPushParams() {
        return this.pushParams;
    }

    public String getQueryAwemeMode() {
        return this.queryAwemeMode;
    }

    public int getRateType() {
        return this.rateType;
    }

    public Map<String, AwemeRawAd> getRawAdMap() {
        return this.rawAdMap;
    }

    public String getReactSessionId() {
        return this.reactSessionId;
    }

    public String getReasonFromRecommendCard() {
        return this.recReasonFromRecommendCard;
    }

    public String getRecomType() {
        return this.recomType;
    }

    public int getRecommendRank() {
        return this.recommendRank;
    }

    public String getRefId() {
        return this.refId;
    }

    public String getReferCommodityId() {
        return this.referCommodityId;
    }

    public String getReferSeedId() {
        return this.referSeedId;
    }

    public String getReferSeedName() {
        return this.referSeedName;
    }

    public String getRelatedId() {
        return this.relatedId;
    }

    public String getReqIdFromRecommendCard() {
        return this.reqIdFromRecommendCard;
    }

    public String getRpEnterFrom() {
        return this.rpEnterFrom;
    }

    public String getRpMsgUUid() {
        return this.rpMsgUUid;
    }

    public String getRpReflowFrom() {
        return this.rpReflowFrom;
    }

    public String getScene() {
        return this.scene;
    }

    public String getSceneFrom() {
        return this.sceneFrom;
    }

    public String getSchoolId() {
        return this.mSchoolId;
    }

    public SearchDragSwipeParam getSearchDragSwipeParam() {
        return this.searchDragSwipeParam;
    }

    public String getSearchFromCardType() {
        return this.searchFromCardType;
    }

    public int getSearchGuideDelay() {
        return this.searchGuideDelay;
    }

    public int getSearchGuideDuration() {
        return this.searchGuideDuration;
    }

    public String getSearchId() {
        return this.mSearchId;
    }

    public String getSearchKeyword() {
        return this.searchKeyword;
    }

    public String getSearchListId() {
        return this.mSearchListId;
    }

    public String getSearchPage() {
        return this.searchPage;
    }

    public String getSearchParams() {
        return this.mSearchParams;
    }

    public String getSearchResultId() {
        return this.mSearchResultId;
    }

    public int getSearchResultLevel() {
        return this.searchResultLevel;
    }

    public String getSearchThirdItemId() {
        return this.mSearchThirdItemId;
    }

    public String getSearchType() {
        return this.mSearchType;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public String getSelectedUid() {
        return this.selectedUid;
    }

    public String getSeriesId() {
        return this.seriesId;
    }

    public String getServerInnerJumpParams() {
        return this.serverInnerJumpParams;
    }

    public String getServerJumpLvSchema() {
        return this.serverJumpLvSchema;
    }

    public String getShareParamLinkId() {
        return this.shareParamLinkId;
    }

    public String getShareParamSecUserId() {
        return this.shareParamSecUserId;
    }

    public String getShareParamUserId() {
        return this.shareParamUserId;
    }

    public String getShareParamUtmSource() {
        return this.shareParamUtmSource;
    }

    public String getShareSearchPlayerId() {
        return this.shareSearchPlayerId;
    }

    public String getShareUidForCard() {
        return this.shareUidForCard;
    }

    public UrlModel getShareUserAvatarUrl() {
        return this.shareUserAvatarUrl;
    }

    public long getShareUserDid() {
        return this.shareUserDid;
    }

    public String getShareUserId() {
        return this.shareUserId;
    }

    public String getShareUserNickName() {
        return this.shareUserNickName;
    }

    public String getShareUserSecUid() {
        return this.shareUserSecUid;
    }

    public int getShareWithTime() {
        return this.shareWithTime;
    }

    public ShootParam getShootParam() {
        return this.shootParam;
    }

    public String getShouldNotShowPanel() {
        return this.mShouldNotShowPanel;
    }

    public boolean getShowShareToDiaryButton() {
        return this.mShowShareToDiaryButton;
    }

    public int getShowingCoverTopLeftCorner() {
        return this.showingCoverTopLeftCorner;
    }

    public int getSimilarAdType() {
        return this.similarAdType;
    }

    public String getSoloKtvSongId() {
        return this.soloKtvSongId;
    }

    public String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public Integer getSpecialFollowStatus() {
        return this.specialFollowStatus;
    }

    public String getSpecialTopicRegion() {
        return this.mSpecialTopicRegion;
    }

    public String getSpuId() {
        return this.spuId;
    }

    public String getStickerId() {
        return this.stickerId;
    }

    public String getStructureEnterMethod() {
        return this.structureEnterMethod;
    }

    public String getSubScene() {
        return this.subScene;
    }

    public String getSubTabType() {
        return this.subTabType;
    }

    public String getTabName() {
        return this.tabName;
    }

    public String getTabText() {
        return this.tabText;
    }

    public int getTaskType() {
        return this.taskType;
    }

    public String getToUserId() {
        return this.toUserId;
    }

    public String getTopCommentId() {
        return this.topCommentId;
    }

    public String getTraceSessionId() {
        return this.traceSessionId;
    }

    public String getTracker() {
        return this.tracker;
    }

    public Boolean getTrending() {
        return this.isTrending;
    }

    public int getTrendingRank() {
        return this.trendingRank;
    }

    public Long getTrendsId() {
        return this.trendsId;
    }

    public String getTutorialId() {
        return this.tutorialId;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public List<String> getUidList() {
        return this.uidList;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }

    public List<String> getUserList() {
        return this.userList;
    }

    public long getVideoCurrentPosition() {
        return this.videoCurrentPosition;
    }

    public VideoCutDetailParam getVideoCutDetailParam() {
        return this.videoCutDetailParam;
    }

    public String getVideoDiaryUrl() {
        return this.videoDiaryUrl;
    }

    public float getVideoEntranceSpeed() {
        return this.videoEntranceSpeed;
    }

    public String getVideoShareHightLight() {
        return this.videoShareHightLight;
    }

    public int getVideoType() {
        return this.videoType;
    }

    public String getVsEnterFrom() {
        return this.vsEnterFrom;
    }

    public String getVsEntranceType() {
        return this.vsEntranceType;
    }

    public String getVsGroupId() {
        return this.vsGroupId;
    }

    public String getVsResultId() {
        return this.vsResultId;
    }

    public String getVsSessionId() {
        return this.vsSessionId;
    }

    public String getYszCid() {
        return this.yszCid;
    }

    public String getmImprId() {
        return this.mImprId;
    }

    public boolean isAdSpot() {
        return this.isAdSpot;
    }

    public boolean isAutoPlay() {
        return this.isAutoPlay;
    }

    public boolean isBasicSeekBar() {
        return this.isBasicSeekBar;
    }

    public boolean isCameraComment() {
        return this.isCameraComment;
    }

    public boolean isChain() {
        return this.isChain;
    }

    public boolean isChallengeCollectBottomBarShow() {
        return this.isChallengeCollectBottomBarShow;
    }

    public boolean isClickEnterDetail() {
        return this.clickEnterDetail;
    }

    public boolean isCommentForceOpenReply() {
        return this.commentForceOpenReply;
    }

    public boolean isCommentFromMe() {
        return this.commentFromMe;
    }

    public boolean isCommerceHybridPage() {
        return this.isCommerceHybridPage;
    }

    public boolean isCommerceMallVideoStyle() {
        return this.isCommerceMallVideoStyle;
    }

    public boolean isCommerceNewProductCardStyle() {
        return this.isCommerceNewProductCardStyle;
    }

    public boolean isDisableDoubleClick() {
        return this.disableDoubleClick;
    }

    public boolean isDisableSwipeToLeft() {
        return this.disableSwipeToLeft;
    }

    public boolean isEcNewContainer() {
        return this.ecNewContainer;
    }

    public boolean isEnableDetailActivityVideoCoverTransition() {
        return this.enableDetailActivityVideoCoverTransition;
    }

    public boolean isEnableSlidesRelated() {
        return this.enableSlidesRelated;
    }

    public boolean isEnterDetailFromCardClick() {
        return this.isEnterDetailFromCardClick;
    }

    public boolean isExposeSharerMsg() {
        return this.exposeSharerMsg;
    }

    public boolean isFanNumFiveThousands() {
        return this.fanNumFiveThousands;
    }

    public boolean isForceSyncPlayer() {
        return this.forceSyncPlayer;
    }

    public boolean isFresh() {
        return this.isFresh;
    }

    public boolean isFromAdsActivity() {
        return this.fromAdsActivity;
    }

    public boolean isFromBarFirstVideo() {
        return this.isFromBarFirstVideo;
    }

    public boolean isFromChatDetail() {
        return this.isFromChatDetail;
    }

    public boolean isFromChatRoomPlaying() {
        return this.mIsFromChatRoomPlaying;
    }

    public boolean isFromForwardSticker() {
        return this.isFromForwardSticker;
    }

    public boolean isFromHotSearchRanking() {
        return this.isFromHotSearchRanking;
    }

    public boolean isFromNearbyRedEnvelope() {
        return this.isFromNearbyRedEnvelope;
    }

    public boolean isFromPoiDou() {
        return this.isFromPoiDou;
    }

    public boolean isFromPoiTradeDou() {
        return this.isFromPoiTradeDou;
    }

    public boolean isFromPostList() {
        return this.isFromPostList;
    }

    public boolean isFromProfileMention() {
        return this.isFromProfileMention;
    }

    public boolean isFromSharedAlbum() {
        return this.isFromSharedAlbum;
    }

    public boolean isFromVideoShare() {
        return this.isFromVideoShare;
    }

    public boolean isHasLatestFollowingUser() {
        return this.hasLatestFollowingUser;
    }

    public boolean isHotSpotSyncPlayer() {
        return this.hotSpotSyncPlayer;
    }

    public boolean isInFsMode() {
        return this.isInFsMode;
    }

    public boolean isKolVideoListPage() {
        return this.isKolVideoListPage;
    }

    public boolean isMyProfile() {
        return this.isMyProfile;
    }

    public boolean isNeedScroll() {
        return this.needScroll;
    }

    public boolean isOuterPush() {
        return this.isOuterPush;
    }

    public boolean isPaidliveDirectDelivery() {
        return this.paidliveDirectDelivery;
    }

    public boolean isPoiCollectionVideoDetail() {
        return this.isPoiCollectionVideoDetail;
    }

    public boolean isRecommend() {
        return this.isRecommend;
    }

    public boolean isRelatedVideo() {
        return this.isRelatedVideo;
    }

    public boolean isReportPlayTimeInDetail() {
        return this.reportPlayTimeInDetail;
    }

    public boolean isSearchInnerReRank() {
        return this.isSearchInnerReRank;
    }

    public boolean isShareMergeCanSlide() {
        return this.isShareMergeCanSlide;
    }

    public boolean isShareText() {
        return this.isShareText;
    }

    public boolean isShareVideo() {
        return this.isShareVideo;
    }

    public boolean isShouldShowSearchGuide() {
        return this.shouldShowSearchGuide;
    }

    public boolean isShowCommentAfterOpen() {
        return this.showCommentAfterOpen;
    }

    public boolean isShowCommerceSwipeGesture() {
        return this.showCommerceSwipeGesture;
    }

    public boolean isShowFollowReqeustBottomBar() {
        return this.isShowFollowReqeustBottomBar;
    }

    public boolean isShowInterestChoose() {
        return this.showInterestChoose;
    }

    public boolean isShowShareAfterOpen() {
        return this.showShareAfterOpen;
    }

    public boolean isShowVote() {
        return this.showVote;
    }

    public boolean isStory() {
        return this.isStory;
    }

    public boolean isTrendsFeed() {
        return this.isTrendsFeed;
    }

    public boolean isVideoDiary() {
        return this.isVideoDiary;
    }

    public boolean isVideoFromDcd() {
        return this.mVideoFromDcd;
    }

    public boolean getIsFromPushAndReset() {
        boolean z = this.fromPush;
        this.fromPush = false;
        return z;
    }

    public boolean getPlayletDanmakuShow() {
        boolean z = this.playletDanmakuShow;
        this.playletDanmakuShow = false;
        return z;
    }

    public Set<Integer> getSplitSet() {
        return this.poiFeedParam.getSplitList();
    }

    public boolean hasTask() {
        if (this.taskType != 0) {
            return true;
        }
        return false;
    }

    public int isNeedAutoShowAnchorPage() {
        int i = this.needAutoShowAnchorPage;
        this.needAutoShowAnchorPage = 0;
        return i;
    }

    public String pollMixCompilationPlayMethod() {
        String str = this.mixCompilationPlayMethod;
        this.mixCompilationPlayMethod = null;
        return str;
    }

    public boolean shouldSyncPlayStatusFromRelatedVideo() {
        return this.shouldSyncPlayStatusFromRelatedVideo;
    }

    public String getBackendType() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getBackendType();
    }

    public String getCardType() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getCardType();
    }

    public String getCityCode() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getCityCode();
    }

    public String getCityName() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getCity();
    }

    public String getCollectCount() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getCollectCount();
    }

    public UrlModel getCover() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return new UrlModel();
        }
        return poiFeedParam.getCover();
    }

    public String getCurPoiLat() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getCurPoiLat();
    }

    public String getCurPoiLng() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getCurPoiLng();
    }

    public String getDistrictCode() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getDistrictCode();
    }

    public String getDouCityCode() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getDouCityCode();
    }

    public String getFromGroupIdByPoi() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getFromGroupId();
    }

    public String getNoticeAccountType() {
        return this.logExtra.get("account_type");
    }

    public String getObjectId() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getObjectId();
    }

    public String getPagePoiBackendType() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getPagePoiBackendType();
    }

    public String getPagePoiId() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getPagePoiId();
    }

    public String getPlayletVideoPlayMethod() {
        String str = this.playletVideoPlayMethod;
        this.playletVideoPlayMethod = null;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getPoiFTask() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null) {
            return poiFeedParam.getFTask();
        }
        return "";
    }

    public PoiFeedParam getPoiFeedParam() {
        if (this.poiFeedParam == null) {
            this.poiFeedParam = new PoiFeedParam();
        }
        return this.poiFeedParam;
    }

    public String getPoiId() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getPoiId();
    }

    public String getPoiName() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getPoiName();
    }

    public String getPoiPageType() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getPoiPageType();
    }

    public String getPoiTabType() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getPoiTabType();
    }

    public int getSceneType() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return 0;
        }
        return poiFeedParam.getSceneType();
    }

    public SearchFeedParam getSearchFeedParam() {
        SearchFeedParam searchFeedParam = this.mSearchFeedParam;
        if (searchFeedParam != null) {
            return searchFeedParam;
        }
        return new SearchFeedParam();
    }

    public Long getStreetAwemeId() {
        long streetAwemeId;
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            streetAwemeId = 0;
        } else {
            streetAwemeId = poiFeedParam.getStreetAwemeId();
        }
        return Long.valueOf(streetAwemeId);
    }

    public String getStreetId() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getStreetId();
    }

    public double getStreetLatitude() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return 0.0d;
        }
        return poiFeedParam.getStreetLatitude();
    }

    public double getStreetLongitude() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return 0.0d;
        }
        return poiFeedParam.getStreetLongitude();
    }

    public String getStreetName() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getStreetName();
    }

    public String getSubClass() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getSubClass();
    }

    public String getViewCount() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.getViewCount();
    }

    public boolean isFromPoiFEFeed() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.getVideoStyle() > 0) {
            return true;
        }
        return false;
    }

    public boolean isFromPoiOgcCard() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.isFromOgcCard()) {
            return true;
        }
        return false;
    }

    public boolean isHotSpot() {
        if (TextUtils.isEmpty(this.hotSearch) && !this.isFromHotSearchRanking) {
            return false;
        }
        return true;
    }

    public String isImportantPoi() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam == null) {
            return "";
        }
        return poiFeedParam.isImportantPoi();
    }

    public boolean isPoiTalent() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.isFromTalent()) {
            return true;
        }
        return false;
    }

    public boolean isShowFlippedRestaurant() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.isShowFlippedRestaurant()) {
            return true;
        }
        return false;
    }

    public boolean isShowPoiLynxCard() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.isShowLynxFeedCard()) {
            return true;
        }
        return false;
    }

    public boolean isShowPoiNews() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.isShowPoiNews()) {
            return true;
        }
        return false;
    }

    public boolean isShowRoomBook() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.isShowRoomBook()) {
            return true;
        }
        return false;
    }

    public boolean isShowVideoRank() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.isShowVideoRank()) {
            return true;
        }
        return false;
    }

    public boolean needCache() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null) {
            return poiFeedParam.getNeedCache();
        }
        return false;
    }

    public PoiAddress getAddress() {
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.getAddress() != null) {
            return this.poiFeedParam.getAddress();
        }
        return new PoiAddress("");
    }

    public Boolean isCity() {
        boolean z;
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.isCity()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isCollected() {
        boolean z;
        PoiFeedParam poiFeedParam = this.poiFeedParam;
        if (poiFeedParam != null && poiFeedParam.isCollected()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isFromFollowStore() {
        String str = this.enterFrom;
        if (str != null && str.equals("xtab_follow_page")) {
            return true;
        }
        return false;
    }

    public boolean hasExclusivePoiWidget() {
        if (!isShowVideoRank() && !isShowRoomBook() && !isShowFlippedRestaurant() && !isShowPoiLynxCard()) {
            if (this.isFromPoiDou && this.usePoiDouStyleB) {
                return true;
            }
            return false;
        }
        return true;
    }

    public Boolean isFromStore() {
        boolean zEquals;
        try {
            zEquals = "shop".equals(JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(this.tracker), "entrance_info"), "store_type"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.par1.fee284", "isfsto1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            zEquals = false;
        }
        return Boolean.valueOf(zEquals);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedParam{from='");
        sb.append(this.from);
        sb.append('\'');
        sb.append(", eventType='");
        sb.append(this.eventType);
        sb.append('\'');
        sb.append(", launchEventType='");
        sb.append(this.launchEventType);
        sb.append('\'');
        sb.append(", extra=");
        sb.append(this.logExtra);
        sb.append(", pageType=");
        sb.append(this.pageType);
        sb.append(", aid='");
        sb.append(this.aid);
        sb.append('\'');
        sb.append(", ids='");
        sb.append(this.ids);
        sb.append('\'');
        sb.append(", cids='");
        sb.append(this.cids);
        sb.append('\'');
        sb.append(", pushParams='");
        sb.append(this.pushParams);
        sb.append('\'');
        sb.append(", cid='");
        sb.append(this.cid);
        sb.append('\'');
        sb.append(", yszCid='");
        sb.append(this.yszCid);
        sb.append('\'');
        sb.append(", poiId='");
        sb.append(getPoiId());
        sb.append('\'');
        sb.append(", spuId='");
        sb.append(this.spuId);
        sb.append('\'');
        sb.append(", rateType=");
        sb.append(this.rateType);
        sb.append(", pageSize=");
        sb.append(this.pageSize);
        sb.append(", enterFromRequestId='");
        sb.append(this.enterFromRequestId);
        sb.append('\'');
        sb.append(", previousPage='");
        sb.append(this.previousPage);
        sb.append('\'');
        sb.append(", enterBarFrom='");
        sb.append(this.enterBarFrom);
        sb.append('\'');
        sb.append(", isMyProfile=");
        sb.append(this.isMyProfile);
        sb.append(", isFromPostList=");
        sb.append(this.isFromPostList);
        sb.append(", shareUserId='");
        sb.append(this.shareUserId);
        sb.append('\'');
        sb.append(", challengeProfileFrom='");
        sb.append(this.challengeProfileFrom);
        sb.append('\'');
        sb.append(", likeEnterMethod='");
        sb.append(this.likeEnterMethod);
        sb.append('\'');
        sb.append(", contentSource='");
        sb.append(this.contentSource);
        sb.append('\'');
        sb.append(", previousPagePosition='");
        sb.append(this.previousPagePosition);
        sb.append('\'');
        sb.append(", searchKeyword='");
        sb.append(this.searchKeyword);
        sb.append('\'');
        sb.append(", topCommentId='");
        sb.append(this.topCommentId);
        sb.append('\'');
        sb.append(", processId='");
        sb.append(this.processId);
        sb.append('\'');
        sb.append(", isTrending=");
        sb.append(this.isTrending);
        sb.append(", cityCode='");
        sb.append(getCityCode());
        sb.append('\'');
        sb.append(", showVideoRank=");
        sb.append(isShowVideoRank());
        sb.append(", showRoomBook=");
        sb.append(isShowRoomBook());
        sb.append(", districtCode='");
        sb.append(getDistrictCode());
        sb.append('\'');
        sb.append(", subClass='");
        sb.append(getSubClass());
        sb.append('\'');
        sb.append(", backendType='");
        sb.append(getBackendType());
        sb.append('\'');
        sb.append(", pagePoiId='");
        sb.append(getPagePoiId());
        sb.append('\'');
        sb.append(", userList=");
        sb.append(this.userList);
        sb.append(", poiTabType='");
        sb.append(getPoiTabType());
        sb.append('\'');
        sb.append(", streetId='");
        sb.append(getStreetId());
        sb.append('\'');
        sb.append(", streetName='");
        sb.append(getStreetName());
        sb.append('\'');
        sb.append(", streetLongitude=");
        sb.append(getStreetLongitude());
        sb.append(", streetLatitude=");
        sb.append(getStreetLatitude());
        sb.append(", streetAwemeId=");
        sb.append(getStreetAwemeId());
        sb.append(", showPoiNews=");
        sb.append(isShowPoiNews());
        sb.append(", cardType='");
        sb.append(getCardType());
        sb.append('\'');
        sb.append(", objectId='");
        sb.append(getObjectId());
        sb.append('\'');
        sb.append(", poiPageType='");
        sb.append(getPageType());
        sb.append('\'');
        sb.append(", curPoiLat='");
        sb.append(getCurPoiLat());
        sb.append('\'');
        sb.append(", curPoiLng='");
        sb.append(getCurPoiLng());
        sb.append('\'');
        sb.append(", uid='");
        sb.append(this.uid);
        sb.append('\'');
        sb.append(", secUid='");
        sb.append(this.secUid);
        sb.append('\'');
        sb.append(", musicId='");
        sb.append(this.musicId);
        sb.append('\'');
        sb.append(", challengeId='");
        sb.append(this.challengeId);
        sb.append('\'');
        sb.append(", mvId='");
        sb.append(this.mvId);
        sb.append('\'');
        sb.append(", channelId=");
        sb.append(this.channelId);
        sb.append(", enterMethodValue='");
        sb.append(this.enterMethodValue);
        sb.append('\'');
        sb.append(", videoType=");
        sb.append(this.videoType);
        sb.append(", isTravelTips=");
        sb.append(this.isTravelTips);
        sb.append(", queryAwemeMode='");
        sb.append(this.queryAwemeMode);
        sb.append('\'');
        sb.append(", accountType='");
        sb.append(this.accountType);
        sb.append('\'');
        sb.append(", tabName='");
        sb.append(this.tabName);
        sb.append('\'');
        sb.append(", promotionId='");
        sb.append(this.promotionId);
        sb.append('\'');
        sb.append(", productId='");
        sb.append(this.productId);
        sb.append('\'');
        sb.append(", carrierType='");
        sb.append(this.carrierType);
        sb.append('\'');
        sb.append(", referSeedId='");
        sb.append(this.referSeedId);
        sb.append('\'');
        sb.append(", referSeedName='");
        sb.append(this.referSeedName);
        sb.append('\'');
        sb.append(", dataType='");
        sb.append(this.dataType);
        sb.append('\'');
        sb.append(", entranceInfo='");
        sb.append(this.entranceInfo);
        sb.append('\'');
        sb.append(", stickerId='");
        sb.append(this.stickerId);
        sb.append('\'');
        sb.append(", relatedId='");
        sb.append(this.relatedId);
        sb.append('\'');
        sb.append(", fromAdsActivity=");
        sb.append(this.fromAdsActivity);
        sb.append(", feedsAwemeId='");
        sb.append(this.feedsAwemeId);
        sb.append('\'');
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", isRecommend=");
        sb.append(this.isRecommend);
        sb.append(", cellId='");
        sb.append(this.cellId);
        sb.append('\'');
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", hotEnterMethod='");
        sb.append(this.hotEnterMethod);
        sb.append('\'');
        sb.append(", taskType=");
        sb.append(this.taskType);
        sb.append(", showCommentAfterOpen=");
        sb.append(this.showCommentAfterOpen);
        sb.append(", showShareAfterOpen=");
        sb.append(this.showShareAfterOpen);
        sb.append(", tutorialId='");
        sb.append(this.tutorialId);
        sb.append('\'');
        sb.append(", creationId='");
        sb.append(this.creationId);
        sb.append('\'');
        sb.append(", microAppId='");
        sb.append(this.microAppId);
        sb.append('\'');
        sb.append(", hashTagName='");
        sb.append(this.hashTagName);
        sb.append('\'');
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", showVote=");
        sb.append(this.showVote);
        sb.append(", hotSearch='");
        sb.append(this.hotSearch);
        sb.append('\'');
        sb.append(", itemIdList='");
        sb.append(this.itemIdList);
        sb.append('\'');
        sb.append(", isHotSearch=");
        sb.append(this.isHotSearch);
        sb.append(", isAdSpot=");
        sb.append(this.isAdSpot);
        sb.append(", outAwemeId='");
        sb.append(this.outAwemeId);
        sb.append('\'');
        sb.append(", activityId='");
        sb.append(this.activityId);
        sb.append('\'');
        sb.append(", newSourceType='");
        sb.append(this.newSourceType);
        sb.append('\'');
        sb.append(", newSourceId='");
        sb.append(this.newSourceId);
        sb.append('\'');
        sb.append(", reactSessionId='");
        sb.append(this.reactSessionId);
        sb.append('\'');
        sb.append(", commentDeleted=");
        sb.append(this.commentDeleted);
        sb.append(", level1CommentDeleted=");
        sb.append(this.level1CommentDeleted);
        sb.append(", commentForceOpenReply=");
        sb.append(this.commentForceOpenReply);
        sb.append(", fromGroupId='");
        sb.append(this.fromGroupId);
        sb.append('\'');
        sb.append(", referCommodityId='");
        sb.append(this.referCommodityId);
        sb.append('\'');
        sb.append(", challengeTabName='");
        sb.append(this.challengeTabName);
        sb.append('\'');
        sb.append(", mVideoFromDcd=");
        sb.append(this.mVideoFromDcd);
        sb.append(", mSearchResultId='");
        sb.append(this.mSearchResultId);
        sb.append('\'');
        sb.append(", mListResultType='");
        sb.append(this.mListResultType);
        sb.append('\'');
        sb.append(", mListItemId='");
        sb.append(this.mListItemId);
        sb.append('\'');
        sb.append(", mSearchThirdItemId='");
        sb.append(this.mSearchThirdItemId);
        sb.append('\'');
        sb.append(", mImprId='");
        sb.append(this.mImprId);
        sb.append('\'');
        sb.append(", uidList=");
        sb.append(this.uidList);
        sb.append(", blueDotList=");
        sb.append(this.blueDotList);
        sb.append(", selectedUid='");
        sb.append(this.selectedUid);
        sb.append('\'');
        sb.append(", hasLatestFollowingUser=");
        sb.append(this.hasLatestFollowingUser);
        sb.append(", fromRecommendCard=");
        sb.append(this.fromRecommendCard);
        sb.append(", authorName='");
        sb.append(this.authorName);
        sb.append('\'');
        sb.append(", mIsFromChatRoomPlaying=");
        sb.append(this.mIsFromChatRoomPlaying);
        sb.append(", mChatRoomPlayingRealAid='");
        sb.append(this.mChatRoomPlayingRealAid);
        sb.append('\'');
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", mSpecialTopicRegion='");
        sb.append(this.mSpecialTopicRegion);
        sb.append('\'');
        sb.append(", mObject=");
        sb.append(this.mObject);
        sb.append(", isChain=");
        sb.append(this.isChain);
        sb.append(", tracker='");
        sb.append(this.tracker);
        sb.append('\'');
        sb.append(", tabText='");
        sb.append(this.tabText);
        sb.append('\'');
        sb.append(", cellDetailType=");
        sb.append(this.cellDetailType);
        sb.append(", detailTitleText='");
        sb.append(this.detailTitleText);
        sb.append('\'');
        sb.append(", videoCurrentPosition=");
        sb.append(this.videoCurrentPosition);
        sb.append(", isFromHotSearchRanking=");
        sb.append(this.isFromHotSearchRanking);
        sb.append(", isFromSearchTopic=");
        sb.append(this.isFromSearchTopic);
        sb.append(", shareParamUtmSource=");
        sb.append(this.shareParamUtmSource);
        sb.append(", shareParamLinkId=");
        sb.append(this.shareParamLinkId);
        sb.append(", shareParamUserId=");
        sb.append(this.shareParamUserId);
        sb.append(", enableDetailActivityVideoCoverTransition=");
        sb.append(this.enableDetailActivityVideoCoverTransition);
        sb.append(", momentId=");
        sb.append(this.momentId);
        sb.append(", commentUnvisible=");
        sb.append(this.commentUnvisible);
        sb.append(", mixCompilationPlayMethod=");
        sb.append(this.mixCompilationPlayMethod);
        sb.append(", preCompilationId=");
        sb.append(this.preCompilationId);
        sb.append(", fromClickLiveCommodity=");
        sb.append(this.fromClickLiveCommodity);
        sb.append(", shouldShowSearchGuide=");
        sb.append(this.shouldShowSearchGuide);
        sb.append(", searchGuideDelay=");
        sb.append(this.searchGuideDelay);
        sb.append(", searchGuideDuration=");
        sb.append(this.searchGuideDuration);
        sb.append(", isChallengeCollectBottomBarShow=");
        sb.append(this.isChallengeCollectBottomBarShow);
        sb.append(", paidliveDirectDelivery=");
        sb.append(this.paidliveDirectDelivery);
        sb.append(", isVideoDiary=");
        sb.append(this.isVideoDiary);
        sb.append(", videoDiaryUrl=");
        sb.append(this.videoDiaryUrl);
        sb.append(", minCursor=");
        sb.append(this.minCursor);
        sb.append(", maxCursor=");
        sb.append(this.maxCursor);
        sb.append(", first_page=");
        sb.append(this.firstPage);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public FeedParam setAccountType(String str) {
        this.accountType = str;
        return this;
    }

    public FeedParam setActivityId(String str) {
        this.activityId = str;
        return this;
    }

    public FeedParam setActivityVideoType(int i) {
        this.activityVideoType = i;
        return this;
    }

    public FeedParam setAdSpot(boolean z) {
        this.isAdSpot = z;
        return this;
    }

    public FeedParam setAid(String str) {
        this.aid = str;
        return this;
    }

    public FeedParam setAidFromCommentReply(String str) {
        this.mAidFromCommentReply = str;
        return this;
    }

    public FeedParam setAidOfCommentReply(String str) {
        this.mAidOfCommentReply = str;
        return this;
    }

    public FeedParam setAnchorAid(Pair<String, String> pair) {
        this.anchorAid = pair;
        return this;
    }

    public FeedParam setAnchorId(String str) {
        this.anchorId = str;
        return this;
    }

    public FeedParam setAtVideo(boolean z) {
        this.isAtVideo = z;
        return this;
    }

    public FeedParam setAuthorId(String str) {
        this.authorId = str;
        return this;
    }

    public FeedParam setAuthorName(String str) {
        this.authorName = str;
        return this;
    }

    public void setAutoPlay(boolean z) {
        this.isAutoPlay = z;
    }

    public FeedParam setAvatarBtmId(String str) {
        this.avatarBtmId = str;
        return this;
    }

    public FeedParam setAvatarBtmPageId(String str) {
        this.avatarBtmPageId = str;
        return this;
    }

    public FeedParam setAwemeCreateTime(long j) {
        this.awemeCreateTime = j;
        return this;
    }

    public FeedParam setAwemeRequestParams(HashMap<String, String> map) {
        this.awemeRequestParams = map;
        return this;
    }

    public FeedParam setAwemeType(String str) {
        this.awemeType = str;
        return this;
    }

    public FeedParam setBlueDotList(List<String> list) {
        this.blueDotList = list;
        return this;
    }

    public FeedParam setBottomBarLynxUrl(String str) {
        this.bottomBarLynxUrl = str;
        return this;
    }

    public FeedParam setBrowseUserList(List<String> list) {
        this.browseUserList = list;
        return this;
    }

    public void setCameraComment(boolean z) {
        this.isCameraComment = z;
    }

    public FeedParam setCarrierType(String str) {
        this.carrierType = str;
        return this;
    }

    public FeedParam setCellDetailType(int i) {
        this.cellDetailType = i;
        return this;
    }

    public FeedParam setCellId(String str) {
        this.cellId = str;
        return this;
    }

    public FeedParam setChain(boolean z) {
        this.isChain = z;
        return this;
    }

    public FeedParam setChallengeCollectBottomBarShow(boolean z) {
        this.isChallengeCollectBottomBarShow = z;
        return this;
    }

    public FeedParam setChallengeId(String str) {
        this.challengeId = str;
        return this;
    }

    public FeedParam setChallengeProfileFrom(String str) {
        this.challengeProfileFrom = str;
        return this;
    }

    public FeedParam setChallengeSortType(int i) {
        this.challengeSortType = i;
        return this;
    }

    public FeedParam setChallengeTabName(String str) {
        this.challengeTabName = str;
        return this;
    }

    public FeedParam setChannelId(int i) {
        this.channelId = i;
        return this;
    }

    public FeedParam setChatRoomPlayingRealAid(String str) {
        this.mChatRoomPlayingRealAid = str;
        return this;
    }

    public FeedParam setCid(String str) {
        this.cid = str;
        return this;
    }

    public FeedParam setCidFromSearch(String str) {
        this.cidFromSearch = str;
        return this;
    }

    public FeedParam setCids(String str) {
        this.cids = str;
        return this;
    }

    public FeedParam setCircleId(long j) {
        this.mCircleId = j;
        return this;
    }

    public FeedParam setClickEnterDetail(boolean z) {
        this.clickEnterDetail = z;
        return this;
    }

    public FeedParam setCollectFeedback(int i) {
        this.collectFeedback = i;
        return this;
    }

    public FeedParam setCollectUserIdStr(String str) {
        this.collectUserIdStr = str;
        return this;
    }

    public FeedParam setColumnType(String str) {
        this.columnType = str;
        return this;
    }

    public FeedParam setCommentDeleted(int i) {
        this.commentDeleted = i;
        return this;
    }

    public FeedParam setCommentFeedFromAid(String str) {
        this.commentFeedFromAid = str;
        return this;
    }

    public FeedParam setCommentFeedFromPage(String str) {
        this.commentFeedFromPage = str;
        return this;
    }

    public FeedParam setCommentForceOpenReply(boolean z) {
        this.commentForceOpenReply = z;
        return this;
    }

    public FeedParam setCommentFromMe(boolean z) {
        this.commentFromMe = z;
        return this;
    }

    public FeedParam setCommentLabelText(String str) {
        this.commentLabelText = str;
        return this;
    }

    public FeedParam setCommentLabelTracking(String str) {
        this.commentLabelTracking = str;
        return this;
    }

    public FeedParam setCommentLabelType(int i) {
        this.commentLabelType = i;
        return this;
    }

    public FeedParam setCommentListTab(int i) {
        this.mCommentListTab = i;
        return this;
    }

    public FeedParam setCommentOpenFromType(int i) {
        this.commentOpenFromType = i;
        return this;
    }

    public FeedParam setCommentUnvisible(int i) {
        this.commentUnvisible = i;
        return this;
    }

    public FeedParam setCommentUriEnterMethod(String str) {
        this.commentUriEnterMethod = str;
        return this;
    }

    public FeedParam setCommerceHybridPage(boolean z) {
        this.isCommerceHybridPage = z;
        return this;
    }

    public FeedParam setCommerceMallVideoStyle(boolean z) {
        this.isCommerceMallVideoStyle = z;
        return this;
    }

    public FeedParam setCommerceNewProductCardStyle(boolean z) {
        this.isCommerceNewProductCardStyle = z;
        return this;
    }

    public void setCompilationFromOrder(long j) {
        this.compilationFromOrder = j;
    }

    public void setCompilationOrder(long j) {
        this.compilationOrder = j;
    }

    public void setCompilationPageType(String str) {
        this.compilationPageType = str;
    }

    public void setContentCount(int i) {
        this.contentCount = i;
    }

    public FeedParam setContentSource(String str) {
        this.contentSource = str;
        return this;
    }

    public FeedParam setConvName(String str) {
        this.convName = str;
        return this;
    }

    public FeedParam setCount(int i) {
        this.count = i;
        return this;
    }

    public FeedParam setCoverHeight(float f) {
        this.coverHeight = f;
        return this;
    }

    public FeedParam setCoverWidth(float f) {
        this.coverWidth = f;
        return this;
    }

    public FeedParam setCreationId(String str) {
        this.creationId = str;
        return this;
    }

    public void setCurrentIndex(int i) {
        this.currentIndex = i;
    }

    public FeedParam setCursor(int i) {
        this.cursor = i;
        return this;
    }

    public FeedParam setDanmakuParam(DanmakuParam danmakuParam) {
        this.mDanmakuParam = danmakuParam;
        return this;
    }

    public FeedParam setDataType(String str) {
        this.dataType = str;
        return this;
    }

    public FeedParam setDcm(String str) {
        this.dcm = str;
        return this;
    }

    public FeedParam setDemonstrationContent(DemonstrationContent demonstrationContent) {
        this.demonstrationContent = demonstrationContent;
        return this;
    }

    public FeedParam setDetailTitleText(String str) {
        this.detailTitleText = str;
        return this;
    }

    public FeedParam setDisableDoubleClick(boolean z) {
        this.disableDoubleClick = z;
        return this;
    }

    public FeedParam setDisableSwipeToLeft(boolean z) {
        this.disableSwipeToLeft = z;
        return this;
    }

    public FeedParam setDouAwemeCount(int i) {
        this.douAwemeCount = i;
        return this;
    }

    public FeedParam setDouCurAwemeIndex(int i) {
        this.douCurAwemeIndex = i;
        return this;
    }

    public FeedParam setDownloadUrl(String str) {
        this.downloadUrl = str;
        return this;
    }

    public FeedParam setDuetFrom(String str) {
        this.duetFrom = str;
        return this;
    }

    public FeedParam setDuetGroupId(String str) {
        this.mDuetGroupId = str;
        return this;
    }

    public FeedParam setDuetOriginAweme(Aweme aweme) {
        this.mDuetOriginAweme = aweme;
        return this;
    }

    public FeedParam setDuetOriginId(String str) {
        this.mDuetOriginId = str;
        return this;
    }

    public FeedParam setDuetVideoDuration(int i) {
        this.mDuetVideoDuration = i;
        return this;
    }

    public FeedParam setECClickJumpTime(Long l) {
        this.ecClickJumpTime = l;
        return this;
    }

    public FeedParam setECJumpTag(String str) {
        this.ecJumpTag = str;
        return this;
    }

    public FeedParam setEcContainer(boolean z) {
        this.ecNewContainer = z;
        return this;
    }

    public void setEcPageName(String str) {
        this.ecPageName = str;
    }

    public FeedParam setEcParams(String str) {
        this.ecParams = str;
        return this;
    }

    public FeedParam setEcPendantParams(String str) {
        this.ecPendantParams = str;
        return this;
    }

    public FeedParam setEcShouldHideBottomBar(boolean z) {
        this.ecShouldHideBottomBar = z;
        return this;
    }

    public FeedParam setEcomLiveParams(String str) {
        this.ecomLiveParams = str;
        return this;
    }

    public FeedParam setEnableDetailActivityVideoCoverTransition(boolean z) {
        this.enableDetailActivityVideoCoverTransition = z;
        return this;
    }

    public FeedParam setEnableSlidesRelated(boolean z) {
        this.enableSlidesRelated = z;
        return this;
    }

    public FeedParam setEnterBarFrom(String str) {
        this.enterBarFrom = str;
        return this;
    }

    public FeedParam setEnterDetailFromCardClick(boolean z) {
        this.isEnterDetailFromCardClick = z;
        return this;
    }

    public FeedParam setEnterFrom(String str) {
        this.enterFrom = str;
        return this;
    }

    public FeedParam setEnterFromHashCode(int i) {
        this.enterFromHashCode = i;
        return this;
    }

    public FeedParam setEnterFromRequestId(String str) {
        this.enterFromRequestId = str;
        return this;
    }

    public FeedParam setEntranceInfo(String str) {
        this.entranceInfo = str;
        return this;
    }

    public void setEventTrackSourceList(List<String> list) {
        this.eventTrackSourceList = list;
    }

    public FeedParam setExposeSharerMsg(boolean z) {
        this.exposeSharerMsg = z;
        return this;
    }

    public FeedParam setExtra(HashMap<String, String> map) {
        this.extra = map;
        return this;
    }

    public FeedParam setFanNumFiveThousands(boolean z) {
        this.fanNumFiveThousands = z;
        return this;
    }

    public FeedParam setFansCountFromRecommendCard(long j) {
        this.fansCountFromRecommendCard = j;
        return this;
    }

    public FeedParam setFavoriteCommentNewCommentCount(int i) {
        this.favoriteCommentNewCommentCount = i;
        return this;
    }

    public FeedParam setFavoriteCommentPageSource(int i) {
        this.favoriteCommentPageSource = i;
        return this;
    }

    public FeedParam setFavoriteCommentTimestamp(Long l) {
        this.favoriteCommentTimestamp = l;
        return this;
    }

    public FeedParam setFeedGroupIdForMixVideo(String str) {
        this.feedGroupIdForMixVideo = str;
        return this;
    }

    public void setFeedType(int i) {
        this.feedType = i;
    }

    public FeedParam setFeedsAwemeId(String str) {
        this.feedsAwemeId = str;
        return this;
    }

    public FeedParam setFilterAwemeTypeList(List<Integer> list) {
        this.filterAwemeTypeList = list;
        return this;
    }

    public void setFirstPage(String str) {
        this.firstPage = str;
    }

    public FeedParam setFolderInfo(FavoritesFolderInfo favoritesFolderInfo) {
        this.folderInfo = favoritesFolderInfo;
        return this;
    }

    public void setForceDeepReelBar(boolean z) {
        this.forceDeepReelBar = z;
    }

    public FeedParam setForceLoadReplyForCid(int i) {
        this.forceLoadReplyForCid = i;
        return this;
    }

    public FeedParam setForceSyncPlayer(boolean z) {
        this.forceSyncPlayer = z;
        return this;
    }

    public void setFresh(boolean z) {
        this.isFresh = z;
    }

    public FeedParam setFrom(String str) {
        this.from = str;
        return this;
    }

    public FeedParam setFromAdsActivity(boolean z) {
        this.fromAdsActivity = z;
        return this;
    }

    public FeedParam setFromAwemeType(int i) {
        this.fromAwemeType = i;
        return this;
    }

    public void setFromBarFirstVideo(boolean z) {
        this.isFromBarFirstVideo = z;
    }

    public FeedParam setFromChatDetail(boolean z) {
        this.isFromChatDetail = z;
        return this;
    }

    public FeedParam setFromClickLiveCommodity(String str) {
        this.fromClickLiveCommodity = str;
        return this;
    }

    public FeedParam setFromDetailGid(String str) {
        this.fromDetailGid = str;
        return this;
    }

    public FeedParam setFromEntrance(String str) {
        this.fromEntrance = str;
        return this;
    }

    public FeedParam setFromForwardSticker(boolean z) {
        this.isFromForwardSticker = z;
        return this;
    }

    public FeedParam setFromGroupId(String str) {
        this.fromGroupId = str;
        return this;
    }

    public FeedParam setFromHotSearchRanking(boolean z) {
        this.isFromHotSearchRanking = z;
        return this;
    }

    public void setFromIndex(int i) {
        this.fromIndex = i;
    }

    public FeedParam setFromNearbyRedEnvelope(boolean z) {
        this.isFromNearbyRedEnvelope = z;
        return this;
    }

    public FeedParam setFromPoiDou(boolean z) {
        this.isFromPoiDou = z;
        return this;
    }

    public FeedParam setFromPoiTradeDou(boolean z) {
        this.isFromPoiTradeDou = z;
        return this;
    }

    public FeedParam setFromPostList(boolean z) {
        this.isFromPostList = z;
        return this;
    }

    public void setFromProfileMention(boolean z) {
        this.isFromProfileMention = z;
    }

    public FeedParam setFromPush(boolean z) {
        this.fromPush = z;
        return this;
    }

    public FeedParam setFromRecommendCard(int i) {
        this.fromRecommendCard = i;
        return this;
    }

    public FeedParam setFromRecommendCardImprOrder(int i) {
        this.fromRecommendCardImprOrder = i;
        return this;
    }

    public FeedParam setFromSharedAlbum(boolean z) {
        this.isFromSharedAlbum = z;
        return this;
    }

    public FeedParam setFromTokenType(String str) {
        this.fromTokenType = str;
        return this;
    }

    public FeedParam setFromUserList(List<User> list) {
        this.fromUserList = list;
        return this;
    }

    public FeedParam setFromVideoShare(boolean z) {
        this.isFromVideoShare = z;
        return this;
    }

    public FeedParam setGQToken(String str) {
        this.gqToken = str;
        return this;
    }

    public FeedParam setGdLabel(String str) {
        this.gdLabel = str;
        return this;
    }

    public FeedParam setGroupOwnerId(String str) {
        this.imGroupOwnerId = str;
        return this;
    }

    public FeedParam setGroupOwnerIdType(String str) {
        this.imGroupOwnerIdType = str;
        return this;
    }

    public void setGrouponSignInEnterMethod(String str) {
        this.grouponSignInEnterMethod = str;
    }

    public FeedParam setHasLatestFollowingUser(boolean z) {
        this.hasLatestFollowingUser = z;
        return this;
    }

    public FeedParam setHasMore(int i) {
        this.hasMore = i;
        return this;
    }

    public FeedParam setHashTagFromGroupId(String str) {
        this.hashTagFromGroupId = str;
        return this;
    }

    public FeedParam setHashTagName(String str) {
        this.hashTagName = str;
        return this;
    }

    public FeedParam setHelloCardType(String str) {
        this.helloCardType = str;
        return this;
    }

    public void setHomePageUserId(String str) {
        this.homePageUserId = str;
    }

    public FeedParam setHotEnterMethod(String str) {
        this.hotEnterMethod = str;
        return this;
    }

    public FeedParam setHotSearch(String str) {
        this.hotSearch = str;
        return this;
    }

    public FeedParam setHotSpotSyncPlayer(boolean z) {
        this.hotSpotSyncPlayer = z;
        return this;
    }

    public FeedParam setIds(String str) {
        this.ids = str;
        return this;
    }

    public FeedParam setImChatType(String str) {
        this.imChatType = str;
        return this;
    }

    public FeedParam setImConversationId(String str) {
        this.imConversationId = str;
        return this;
    }

    public FeedParam setImFromUserId(String str) {
        this.imFromUserId = str;
        return this;
    }

    public FeedParam setImGroupType(String str) {
        this.imGroupType = str;
        return this;
    }

    public FeedParam setImPrivateType(String str) {
        this.imPrivateType = str;
        return this;
    }

    public FeedParam setImRealAwemeId(String str) {
        this.imRealAwemeId = str;
        return this;
    }

    public FeedParam setImShareId(String str) {
        this.imShareId = str;
        return this;
    }

    public FeedParam setImToUserId(String str) {
        this.imToUserId = str;
        return this;
    }

    public FeedParam setImageTempId(String str) {
        this.imageTempId = str;
        return this;
    }

    public void setInFsMode(boolean z) {
        this.isInFsMode = z;
    }

    public FeedParam setIndex(int i) {
        this.index = i;
        return this;
    }

    public FeedParam setInitIndex(int i) {
        this.initIndex = i;
        return this;
    }

    public FeedParam setInitPhotoPosition(int i) {
        this.initPhotoPosition = i;
        return this;
    }

    public FeedParam setInsertCid(String str) {
        this.insertCid = str;
        return this;
    }

    public void setInspireTypeByGoldTask(int i) {
        this.inspireTypeByGoldTask = i;
    }

    public void setIsBasicSeekBar(boolean z) {
        this.isBasicSeekBar = z;
    }

    public FeedParam setIsFromChatRoomPlaying(boolean z) {
        this.mIsFromChatRoomPlaying = z;
        return this;
    }

    public FeedParam setIsFromMessageInFamiliar(boolean z) {
        this.isFromMessageInFamiliar = z;
        return this;
    }

    public FeedParam setIsFromSearchTopic(boolean z) {
        this.isFromSearchTopic = z;
        return this;
    }

    public FeedParam setIsInMentionFeed(boolean z) {
        this.isInMentionFeed = z;
        return this;
    }

    public FeedParam setIsOuterPush(boolean z) {
        this.isOuterPush = z;
        return this;
    }

    public FeedParam setIsShareMergeCanSlide(boolean z) {
        this.isShareMergeCanSlide = z;
        return this;
    }

    public FeedParam setIsStory(boolean z) {
        this.isStory = z;
        return this;
    }

    public FeedParam setIsTravelTips(int i) {
        this.isTravelTips = i;
        return this;
    }

    public FeedParam setIsVideoDiary(boolean z) {
        this.isVideoDiary = z;
        return this;
    }

    public FeedParam setItemIdList(String str) {
        this.itemIdList = str;
        return this;
    }

    public FeedParam setJumpEnterFrom(String str) {
        this.jumpEnterFrom = str;
        return this;
    }

    public FeedParam setKolVideoListPage(boolean z) {
        this.isKolVideoListPage = z;
        return this;
    }

    public FeedParam setLevel1CommentDeleted(int i) {
        this.level1CommentDeleted = i;
        return this;
    }

    public FeedParam setLikeEnterMethod(String str) {
        this.likeEnterMethod = str;
        return this;
    }

    public FeedParam setLikeUserList(List<String> list) {
        this.likeUserList = list;
        return this;
    }

    public FeedParam setListItemId(String str) {
        this.mListItemId = str;
        return this;
    }

    public void setListQueryType(int i) {
        this.listQueryType = i;
    }

    public FeedParam setListResultType(String str) {
        this.mListResultType = str;
        return this;
    }

    public FeedParam setLiteRewardCoin(int i) {
        this.liteRewardCoin = i;
        return this;
    }

    public FeedParam setLivePopType(String str) {
        this.livePopType = str;
        return this;
    }

    public FeedParam setLiveReason(String str) {
        this.mLiveReason = str;
        return this;
    }

    public FeedParam setLiveRoomStructStreamData(String str) {
        this.liveRoomStructStreamData = str;
        return this;
    }

    public FeedParam setLogExtra(HashMap<String, String> map) {
        this.logExtra = map;
        return this;
    }

    public FeedParam setLvAutoOpenOrderPage(int i) {
        this.lvAutoOpenOrderPage = i;
        return this;
    }

    public FeedParam setMLChannelBackInsertEnable(boolean z) {
        this.mlChannelBackInsert = z;
        return this;
    }

    public FeedParam setMaxCursor(String str) {
        this.maxCursor = str;
        return this;
    }

    public FeedParam setMentionPlayMethod(String str) {
        this.mentionPlayMethod = str;
        return this;
    }

    public FeedParam setMentionedUserId(String str) {
        this.mentionedUserId = str;
        return this;
    }

    public FeedParam setMicroAppId(String str) {
        this.microAppId = str;
        return this;
    }

    public FeedParam setMinCursor(String str) {
        this.minCursor = str;
        return this;
    }

    public FeedParam setMixCompilationPlayMethod(String str) {
        this.mixCompilationPlayMethod = str;
        return this;
    }

    public void setMixPicType(String str) {
        this.mixPicType = str;
    }

    public FeedParam setMomentId(String str) {
        this.momentId = str;
        return this;
    }

    public FeedParam setMsgTypeFromNoticePage(int i) {
        this.msgTypeFromNoticePage = i;
        return this;
    }

    public FeedParam setMultiTitle(String str) {
        this.multiTitle = str;
        return this;
    }

    public void setMusicFeedEnterFrom(String str) {
        this.musicFeedEnterFrom = str;
    }

    public FeedParam setMusicId(String str) {
        this.musicId = str;
        return this;
    }

    public FeedParam setMvId(String str) {
        this.mvId = str;
        return this;
    }

    public FeedParam setMyProfile(boolean z) {
        this.isMyProfile = z;
        return this;
    }

    public FeedParam setNearbyInnerPageSearchType(String str) {
        this.nearbyInnerPageSearchType = str;
        return this;
    }

    public FeedParam setNearbySubEnterFrom(int i) {
        this.nearbySubEnterFrom = i;
        return this;
    }

    public FeedParam setNeedAutoShowAnchorPage(int i) {
        this.needAutoShowAnchorPage = i;
        return this;
    }

    public FeedParam setNeedScroll(boolean z) {
        this.needScroll = z;
        return this;
    }

    public FeedParam setNeedShowDonation(boolean z) {
        this.needShowDonation = z;
        return this;
    }

    public FeedParam setNewSourceId(String str) {
        this.newSourceId = str;
        return this;
    }

    public FeedParam setNewSourceType(String str) {
        this.newSourceType = str;
        return this;
    }

    public FeedParam setNoticeAtMeMsgSubType(int i) {
        this.noticeAtMeMsgSubType = i;
        return this;
    }

    public FeedParam setNoticeType(int i) {
        this.noticeType = i;
        return this;
    }

    public FeedParam setObject(Object obj) {
        this.mObject = obj;
        return this;
    }

    public void setOpenSelectionPanel(String str) {
        this.openSelectionPanel = str;
    }

    public FeedParam setOperatorClzName(String str) {
        this.operatorClzName = str;
        return this;
    }

    public FeedParam setOptionId(long j) {
        this.optionId = j;
        return this;
    }

    public FeedParam setOriginDuetResourceUri(String str) {
        this.mOriginDuetResourceUri = str;
        return this;
    }

    public FeedParam setOriginType(String str) {
        this.oringinType = str;
        return this;
    }

    public FeedParam setOutAwemeId(String str) {
        this.outAwemeId = str;
        return this;
    }

    public void setOutFlowOrder(String str) {
        this.outFlowOrder = str;
    }

    public FeedParam setPageSize(int i) {
        this.pageSize = i;
        return this;
    }

    public FeedParam setPageType(int i) {
        this.pageType = i;
        return this;
    }

    public FeedParam setPaidliveDirectDelivery(boolean z) {
        this.paidliveDirectDelivery = z;
        return this;
    }

    public void setPaymentEntranceKey(String str) {
        this.paymentEntranceKey = str;
    }

    public FeedParam setPhotosDisableAutoPlayAid(String str) {
        this.photosDisableAutoPlayAid = str;
        return this;
    }

    public FeedParam setPhotosKeepPlayerPauseAid(String str) {
        this.photosKeepPlayerPauseAid = str;
        return this;
    }

    public FeedParam setPitayaOpenFeSchema(String str) {
        this.pitayaOpenFeSchema = str;
        return this;
    }

    public FeedParam setPitayaOpenShare(int i) {
        this.pitayaOpenShare = i;
        return this;
    }

    public FeedParam setPitayaTaskType(int i) {
        this.pitayaTaskType = i;
        return this;
    }

    public FeedParam setPlayletDanmakuShow(boolean z) {
        this.playletDanmakuShow = z;
        return this;
    }

    public FeedParam setPlayletEntrance(String str) {
        this.playletEntrance = str;
        return this;
    }

    public void setPlayletFromGroupId(String str) {
        this.playletFromGroupId = str;
    }

    public FeedParam setPlayletSchemaBizParam(String str) {
        this.playletSchemaBizParam = str;
        return this;
    }

    public FeedParam setPlayletSchemaTransferParams(String str) {
        this.playletSchemaTransferParams = str;
        return this;
    }

    public FeedParam setPlayletVieoPlayMethod(String str) {
        this.playletVideoPlayMethod = str;
        return this;
    }

    public FeedParam setPoiCollectionVideoDetail(boolean z) {
        this.isPoiCollectionVideoDetail = z;
        return this;
    }

    public FeedParam setPoiFeedParam(PoiFeedParam poiFeedParam) {
        this.poiFeedParam = poiFeedParam;
        return this;
    }

    public FeedParam setPoiLiveEnvParam(String str) {
        this.poiLiveEnvParam = str;
        return this;
    }

    public FeedParam setPoiLiveParam(String str) {
        this.poiLiveParam = str;
        return this;
    }

    public FeedParam setPopGoodsDetail(String str) {
        this.mPopGoodsDetail = str;
        return this;
    }

    public FeedParam setPreCompilationId(String str) {
        this.preCompilationId = str;
        return this;
    }

    public FeedParam setPreEnterMethod(String str) {
        this.preEnterMethod = str;
        return this;
    }

    public FeedParam setPreloadData(String str) {
        this.preloadData = str;
        return this;
    }

    public void setPreviousMethod(String str) {
        this.previousMethod = str;
    }

    public FeedParam setPreviousPage(String str) {
        this.previousPage = str;
        return this;
    }

    public FeedParam setPreviousPagePosition(String str) {
        this.previousPagePosition = str;
        return this;
    }

    public FeedParam setProcessId(String str) {
        this.processId = str;
        return this;
    }

    public FeedParam setProductId(String str) {
        this.productId = str;
        return this;
    }

    public FeedParam setProfileEventMapJson(String str) {
        this.profileEventMapJson = str;
        return this;
    }

    public FeedParam setProfileSecUid(String str) {
        this.profileSecUid = str;
        return this;
    }

    public FeedParam setProfileToFeedDetailParam(ProfileToFeedDetailParam profileToFeedDetailParam) {
        this.profileToFeedDetailParam = profileToFeedDetailParam;
        return this;
    }

    public FeedParam setProfileUid(String str) {
        this.profileUid = str;
        return this;
    }

    public FeedParam setPromotionId(String str) {
        this.promotionId = str;
        return this;
    }

    public FeedParam setPushId(String str) {
        this.pushId = str;
        return this;
    }

    public FeedParam setPushParams(String str) {
        this.pushParams = str;
        return this;
    }

    public FeedParam setQueryAwemeMode(String str) {
        this.queryAwemeMode = str;
        return this;
    }

    public FeedParam setRateType(int i) {
        this.rateType = i;
        return this;
    }

    public FeedParam setRawAdMap(Map<String, AwemeRawAd> map) {
        this.rawAdMap = map;
        return this;
    }

    public FeedParam setReactSessionId(String str) {
        this.reactSessionId = str;
        return this;
    }

    public FeedParam setReasonFromRecommendCard(String str) {
        this.recReasonFromRecommendCard = str;
        return this;
    }

    public FeedParam setRecomType(String str) {
        this.recomType = str;
        return this;
    }

    public FeedParam setRecommend(boolean z) {
        this.isRecommend = z;
        return this;
    }

    public FeedParam setRecommendRank(int i) {
        this.recommendRank = i;
        return this;
    }

    public FeedParam setRecommendRankMap(Map<String, Integer> map) {
        this.recommendRankMap = map;
        return this;
    }

    public FeedParam setRefId(String str) {
        this.refId = str;
        return this;
    }

    public FeedParam setReferCommodityId(String str) {
        this.referCommodityId = str;
        return this;
    }

    public FeedParam setReferSeedId(String str) {
        this.referSeedId = str;
        return this;
    }

    public FeedParam setReferSeedName(String str) {
        this.referSeedName = str;
        return this;
    }

    public FeedParam setRelatedId(String str) {
        this.relatedId = str;
        return this;
    }

    public void setRelatedVideo(boolean z) {
        this.isRelatedVideo = z;
    }

    public FeedParam setReportPlayTimeInDetail(boolean z) {
        this.reportPlayTimeInDetail = z;
        return this;
    }

    public FeedParam setReqIdFromRecommendCard(String str) {
        this.reqIdFromRecommendCard = str;
        return this;
    }

    public FeedParam setRpEnterFrom(String str) {
        this.rpEnterFrom = str;
        return this;
    }

    public FeedParam setRpMsgUUid(String str) {
        this.rpMsgUUid = str;
        return this;
    }

    public FeedParam setRpReflowFrom(String str) {
        this.rpReflowFrom = str;
        return this;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public FeedParam setSceneFrom(String str) {
        this.sceneFrom = str;
        return this;
    }

    public FeedParam setSchoolId(String str) {
        this.mSchoolId = str;
        return this;
    }

    public FeedParam setSearchDragSwipeParam(SearchDragSwipeParam searchDragSwipeParam) {
        this.searchDragSwipeParam = searchDragSwipeParam;
        return this;
    }

    public FeedParam setSearchFeedParam(SearchFeedParam searchFeedParam) {
        this.mSearchFeedParam = searchFeedParam;
        return this;
    }

    public FeedParam setSearchFromCardType(String str) {
        this.searchFromCardType = str;
        return this;
    }

    public FeedParam setSearchGuideDelay(int i) {
        this.searchGuideDelay = i;
        return this;
    }

    public FeedParam setSearchGuideDuration(int i) {
        this.searchGuideDuration = i;
        return this;
    }

    public FeedParam setSearchId(String str) {
        this.mSearchId = str;
        return this;
    }

    public FeedParam setSearchInnerReRank(boolean z) {
        this.isSearchInnerReRank = z;
        return this;
    }

    public FeedParam setSearchKeyword(String str) {
        this.searchKeyword = str;
        return this;
    }

    public FeedParam setSearchListId(String str) {
        this.mSearchListId = str;
        return this;
    }

    public FeedParam setSearchPage(String str) {
        this.searchPage = str;
        return this;
    }

    public FeedParam setSearchParams(String str) {
        this.mSearchParams = str;
        return this;
    }

    public FeedParam setSearchResultId(String str) {
        this.mSearchResultId = str;
        return this;
    }

    public FeedParam setSearchResultLevel(int i) {
        this.searchResultLevel = i;
        return this;
    }

    public FeedParam setSearchThirdItemId(String str) {
        this.mSearchThirdItemId = str;
        return this;
    }

    public FeedParam setSearchType(String str) {
        this.mSearchType = str;
        return this;
    }

    public FeedParam setSecUid(String str) {
        this.secUid = str;
        return this;
    }

    public FeedParam setSelectedUid(String str) {
        this.selectedUid = str;
        return this;
    }

    public FeedParam setSeriesId(String str) {
        this.seriesId = str;
        return this;
    }

    public FeedParam setServerInnerJumpParams(String str) {
        this.serverInnerJumpParams = str;
        return this;
    }

    public FeedParam setServerJumpLvSchema(String str) {
        this.serverJumpLvSchema = str;
        return this;
    }

    public FeedParam setShareParamLinkId(String str) {
        this.shareParamLinkId = str;
        return this;
    }

    public FeedParam setShareParamSecUserId(String str) {
        this.shareParamSecUserId = str;
        return this;
    }

    public FeedParam setShareParamUserId(String str) {
        this.shareParamUserId = str;
        return this;
    }

    public FeedParam setShareParamUtmSource(String str) {
        this.shareParamUtmSource = str;
        return this;
    }

    public FeedParam setShareSearchPlayerId(String str) {
        this.shareSearchPlayerId = str;
        return this;
    }

    public FeedParam setShareText(boolean z) {
        this.isShareText = z;
        return this;
    }

    public FeedParam setShareUidForCard(String str) {
        this.shareUidForCard = str;
        return this;
    }

    public FeedParam setShareUserAvatarUrl(UrlModel urlModel) {
        this.shareUserAvatarUrl = urlModel;
        return this;
    }

    public FeedParam setShareUserDid(long j) {
        this.shareUserDid = j;
        return this;
    }

    public FeedParam setShareUserId(String str) {
        this.shareUserId = str;
        return this;
    }

    public FeedParam setShareUserNickName(String str) {
        this.shareUserNickName = str;
        return this;
    }

    public FeedParam setShareUserSecUid(String str) {
        this.shareUserSecUid = str;
        return this;
    }

    public FeedParam setShareVideo(boolean z) {
        this.isShareVideo = z;
        return this;
    }

    public FeedParam setShareWithTime(int i) {
        this.shareWithTime = i;
        return this;
    }

    public FeedParam setShootParam(ShootParam shootParam) {
        this.shootParam = shootParam;
        return this;
    }

    public FeedParam setShouldNotShowPanel(String str) {
        this.mShouldNotShowPanel = str;
        return this;
    }

    public FeedParam setShouldShowSearchGuide(boolean z) {
        this.shouldShowSearchGuide = z;
        return this;
    }

    public FeedParam setShowCommentAfterOpen(boolean z) {
        this.showCommentAfterOpen = z;
        return this;
    }

    public FeedParam setShowCommerceSwipeGesture(boolean z) {
        this.showCommerceSwipeGesture = z;
        return this;
    }

    public void setShowFollowReqeustBottomBar(boolean z) {
        this.isShowFollowReqeustBottomBar = z;
    }

    public FeedParam setShowInterestChoose(boolean z) {
        this.showInterestChoose = z;
        return this;
    }

    public FeedParam setShowShareAfterOpen(boolean z) {
        this.showShareAfterOpen = z;
        return this;
    }

    public FeedParam setShowShareToDiaryButton(boolean z) {
        this.mShowShareToDiaryButton = z;
        return this;
    }

    public FeedParam setShowVote(boolean z) {
        this.showVote = z;
        return this;
    }

    public FeedParam setShowingCoverTopLeftCorner(int i) {
        this.showingCoverTopLeftCorner = i;
        return this;
    }

    public FeedParam setSimilarAdType(int i) {
        this.similarAdType = i;
        return this;
    }

    public FeedParam setSkipFirstContinuePlay(boolean z) {
        this.skipFirstVideoContinuePlay = z;
        return this;
    }

    public FeedParam setSoloKtvSongId(String str) {
        this.soloKtvSongId = str;
        return this;
    }

    public FeedParam setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
        return this;
    }

    public void setSpecialFollowStatus(Integer num) {
        this.specialFollowStatus = num;
    }

    public FeedParam setSpecialTopicRegion(String str) {
        this.mSpecialTopicRegion = str;
        return this;
    }

    public FeedParam setSpuId(String str) {
        this.spuId = str;
        return this;
    }

    public FeedParam setStickerId(String str) {
        this.stickerId = str;
        return this;
    }

    public FeedParam setStructureEnterMethod(String str) {
        this.structureEnterMethod = str;
        return this;
    }

    public FeedParam setSubScene(String str) {
        this.subScene = str;
        return this;
    }

    public FeedParam setSubTabType(String str) {
        this.subTabType = str;
        return this;
    }

    public FeedParam setTabName(String str) {
        this.tabName = str;
        return this;
    }

    public FeedParam setTabText(String str) {
        this.tabText = str;
        return this;
    }

    public FeedParam setTaskType(int i) {
        this.taskType = i;
        return this;
    }

    public FeedParam setToUserId(String str) {
        this.toUserId = str;
        return this;
    }

    public FeedParam setTopCommentId(String str) {
        this.topCommentId = str;
        return this;
    }

    public FeedParam setTraceSessionId(String str) {
        this.traceSessionId = str;
        return this;
    }

    public FeedParam setTracker(String str) {
        this.tracker = str;
        return this;
    }

    public FeedParam setTrending(Boolean bool) {
        this.isTrending = bool;
        return this;
    }

    public void setTrendingRank(int i) {
        this.trendingRank = i;
    }

    public void setTrendsFeed(boolean z) {
        this.isTrendsFeed = z;
    }

    public FeedParam setTrendsId(Long l) {
        this.trendsId = l;
        return this;
    }

    public FeedParam setTutorialId(String str) {
        this.tutorialId = str;
        return this;
    }

    public FeedParam setType(int i) {
        this.type = i;
        return this;
    }

    public FeedParam setUid(String str) {
        this.uid = str;
        return this;
    }

    public FeedParam setUidList(List<String> list) {
        this.uidList = list;
        return this;
    }

    public FeedParam setUnreadCount(int i) {
        this.unreadCount = i;
        return this;
    }

    public FeedParam setUsePoiDouStyleB(boolean z) {
        this.usePoiDouStyleB = z;
        return this;
    }

    public FeedParam setUserList(List<String> list) {
        this.userList = list;
        return this;
    }

    public FeedParam setVideoCurrentPosition(long j) {
        this.videoCurrentPosition = j;
        return this;
    }

    public FeedParam setVideoCutDetailParam(VideoCutDetailParam videoCutDetailParam) {
        this.videoCutDetailParam = videoCutDetailParam;
        return this;
    }

    public FeedParam setVideoDiaryUrl(String str) {
        this.videoDiaryUrl = str;
        return this;
    }

    public FeedParam setVideoEntranceSpeed(float f) {
        this.videoEntranceSpeed = f;
        return this;
    }

    public FeedParam setVideoFromDcd(boolean z) {
        this.mVideoFromDcd = z;
        return this;
    }

    public FeedParam setVideoShareHightLight(String str) {
        this.videoShareHightLight = str;
        return this;
    }

    public FeedParam setVideoType(int i) {
        this.videoType = i;
        return this;
    }

    public FeedParam setVsEnterFrom(String str) {
        this.vsEnterFrom = str;
        return this;
    }

    public FeedParam setVsEntranceType(String str) {
        this.vsEntranceType = str;
        return this;
    }

    public FeedParam setVsGroupId(String str) {
        this.vsGroupId = str;
        return this;
    }

    public FeedParam setVsResultId(String str) {
        this.vsResultId = str;
        return this;
    }

    public FeedParam setVsSessionId(String str) {
        this.vsSessionId = str;
        return this;
    }

    public FeedParam setYszCid(String str) {
        this.yszCid = str;
        return this;
    }

    public FeedParam setmImprId(String str) {
        this.mImprId = str;
        return this;
    }

    public FeedParam shouldSyncPlayStatusFromRelatedVideo(boolean z) {
        this.shouldSyncPlayStatusFromRelatedVideo = z;
        return this;
    }

    public FeedParam setIsFromOuterPush(Boolean bool) {
        this.isFromOuterPush = bool.booleanValue();
        return this;
    }

    public FeedParam setEnterMethodValue(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.enterMethodValue = str;
        }
        return this;
    }

    public FeedParam setLiveEnterMethodValue(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.liveEnterMethodValue = str;
        }
        return this;
    }

    public int getRecommendRank(String str) {
        Map<String, Integer> map;
        if (str != null && (map = this.recommendRankMap) != null && map.containsKey(str)) {
            return this.recommendRankMap.get(str).intValue();
        }
        return -1;
    }

    public FeedParam setEventType(String str) {
        this.eventType = str;
        if (TextUtils.isEmpty(this.launchEventType) && !TextUtils.isEmpty(str)) {
            this.launchEventType = str;
        }
        return this;
    }

    public boolean skipContinuePlay(String str) {
        if (str != null && str.equals(getAid())) {
            return this.skipFirstVideoContinuePlay;
        }
        return false;
    }
}
