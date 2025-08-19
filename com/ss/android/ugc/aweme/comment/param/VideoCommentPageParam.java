package com.ss.android.ugc.aweme.comment.param;

import X.C1052170dNU;
import X.C1053670dPu;
import X.C1054120dQd;
import X.InterfaceC1028790clm;
import X.InterfaceC1033230csw;
import X.InterfaceC1051180dLt;
import X.InterfaceC1051350dMA;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC2209508eQ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.settings.CommentAudioPlayerNewApiSettings;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoCommentPageParam extends CommentPageParam<VideoCommentPageParam> implements InterfaceC1028790clm, Cloneable {
    public static final C1054120dQd Companion = new Object() { // from class: X.0dQd
    };
    public static final long serialVersionUID = -8706130331733501305L;
    public transient ImagePageConfig a;
    public CommentStruct adCommentStruct;
    public String aidOfCommentReplyVideo;
    public boolean atVideo;
    public int awemeType;
    public transient BravoInputConfig b;
    public BravoCommengLongPanelConfig bravoLongPanelConfig;
    public String browsePanelTitlePre;
    public String browseRecordStatus;
    public int buttonCacheMissCount;
    public transient IHeaderViewDependency c;
    public boolean canShowTimeComment;
    public String closeCommentLandingPage;
    public String collectUserIds;
    public long commentCount;
    public CommentListPanelConfig commentListPanelConfig;
    public final CommentListScene commentListScene;
    public int consumeFirstLevelCommentFirstShowCount;
    public Set<String> consumeFirstLevelSet;
    public Set<Integer> consumeIndexs;
    public int containerType;
    public String creationId;
    public String creativeId;
    public double currentPlayDuration;
    public CommentColorMode customColorMode;
    public Integer customEmptyStatusViewHeight;
    public Long customHeight;
    public String customLoadEmptyText;
    public List<String> customLongPanelConfig;
    public transient InterfaceC1051180dLt d;
    public transient InputContent e;
    public String enterCommentMethod;
    public String enterFrom;
    public String enterMethod;
    public String eventType;
    public Map<String, Object> extra;
    public transient InterfaceC1051350dMA f;
    public Long favoriteCommentTimestamp;
    public FeedLiveShareParams feedLiveShareParams;
    public int firstCacheMissCount;
    public int forceLoadReplyForCid;
    public boolean forceOpenBottomComment;
    public FriendRoomCommentMobParams friendRoomCommentMobParams;
    public String fromGroupId;
    public int fromLocal;
    public String fromPage;
    public transient OnShowHeightChangeListener g;
    public transient InterfaceC2209508eQ h;
    public boolean hideAllReplyHeader;
    public boolean hideCommentTitle;
    public boolean hideDiggBuryLayout;
    public boolean hideFirstCmtLabel;
    public boolean hideHeaderLayout;
    public boolean hideStoryBottomDivider;
    public int hideStyle;
    public boolean hideTopBarBtn;
    public String hintCids;
    public transient InterfaceC1058130dX6 i;
    public boolean ignoreVideoBehavior;
    public String insertBrowseUserIds;
    public String insertCids;
    public String insertLikeUserIds;
    public String insertProductCids;
    public String insertRefId;
    public boolean isAd;
    public boolean isCommentClose;
    public boolean isCommentFromMe;
    public boolean isCommentLimited;
    public boolean isCommentListFullScreen;
    public boolean isDoLongClickActionInner;
    public boolean isEmptyShowText;
    public boolean isEnableComment;
    public boolean isEnterFullScreen;
    public boolean isFanNumFiveThousands;
    public boolean isFirstOpenByAuto;
    public boolean isFirstPlayCompleted;
    public boolean isFirstVideoInLandscape;
    public boolean isForceHideKeyboard;
    public boolean isForceOpenReply;
    public boolean isForceRefresh;
    public boolean isFromLogin;
    public boolean isFromPostCommentPreload;
    public boolean isFromPreload;
    public Boolean isFullScreenBtnShow;
    public boolean isHideEmptyPanelBtn;
    public boolean isHideVideoDesc;
    public boolean isHotPlayer;
    public boolean isInFlow;
    public boolean isInFlowExposedShare;
    public boolean isInSplitContainer;
    public boolean isLandscapeSlide;
    public int isLandscapeStatus;
    public int isLongItem;
    public boolean isMyProfile;
    public boolean isSearchAiOriginal;
    public boolean isShowEmojiPanel;
    public boolean isShowImagePanel;
    public boolean isShowMentionPanel;
    public boolean isSlidesDetail;
    public boolean isStory;
    public boolean isStoryListPlayer;
    public transient InterfaceC1058140dX7 j;
    public transient Aweme k;
    public transient Object l;
    public String labelText;
    public String labelTracking;
    public int labelType;
    public int locatePageType;
    public String logPb;
    public Set<String> longPanelDisableTagsStrategies;
    public String longPanelStrategy;
    public String longPressItemGroupStrategy;
    public boolean longPressSupportShareIm;

    /* renamed from: m, reason: collision with root package name */
    public transient InterfaceC1052840dOZ f9003m;
    public Map<String, Object> mobExtra;
    public transient InterfaceC1033230csw n;
    public int nearbySubEnterFrom;
    public final NotLoginParam notLoginParam;
    public String noticeAccountType;
    public int openFromType;
    public int orientationMode;
    public String originEventTypeFromPreload;
    public int pageType;
    public String poiFSceneType;
    public String poiFTaskName;
    public String poiFTaskToken;
    public String previousPage;
    public String previousPagePosition;
    public int queryCount;
    public String relatedVideoClickEnterMethod;
    public int replyCacheMissCount;
    public boolean requestFromOnTouch;
    public String requestId;
    public String scene;
    public String searchId;
    public String searchParams;
    public String searchResultId;
    public String shareImSchema;
    public boolean showGrabber;
    public boolean showInDialog;
    public boolean showReplyWithInsert;
    public SlidesDetailCommentParams slidesDetailCommentParams;
    public int slidesPhotoPosition;
    public int source;
    public String tabName;
    public String uriStr;
    public boolean useSingleTab;
    public Integer withStingType;

    public static /* synthetic */ void getContainerType$annotations() {
    }

    public static /* synthetic */ void getHideStyle$annotations() {
    }

    public static /* synthetic */ void getLongPanelDisableTagsStrategies$annotations() {
    }

    public static /* synthetic */ void getLongPanelStrategy$annotations() {
    }

    @Deprecated(message = "废弃字段，业务侧不应该再通过这个字段透传埋点参数，详见：https://bytedance.larkoffice.com/wiki/TtWNwep4fi8SwlkeVfuc93gSnsb")
    public static /* synthetic */ void getMobExtra$annotations() {
    }

    @Deprecated(message = "废弃字段，业务侧不应该再使用这个参数透传埋点，详见：https://bytedance.larkoffice.com/wiki/TtWNwep4fi8SwlkeVfuc93gSnsb")
    public static /* synthetic */ void getSearchParams$annotations() {
    }

    public final boolean getAtVideo() {
        return this.atVideo;
    }

    public final int getAwemeType() {
        return this.awemeType;
    }

    public final BravoInputConfig getBravoInputConfig() {
        return this.b;
    }

    public final BravoCommengLongPanelConfig getBravoLongPanelConfig() {
        return this.bravoLongPanelConfig;
    }

    public final String getBrowsePanelTitlePre() {
        return this.browsePanelTitlePre;
    }

    public final String getBrowseRecordStatus() {
        return this.browseRecordStatus;
    }

    public final int getButtonCacheMissCount() {
        return this.buttonCacheMissCount;
    }

    public final boolean getCanShowTimeComment() {
        return this.canShowTimeComment;
    }

    public final String getCloseCommentLandingPage() {
        return this.closeCommentLandingPage;
    }

    public final String getCollectUserIds() {
        return this.collectUserIds;
    }

    public final long getCommentCount() {
        return this.commentCount;
    }

    public final InterfaceC1052840dOZ getCommentHostAwemePlayerDelegate() {
        return this.f9003m;
    }

    public final CommentListScene getCommentListScene() {
        return this.commentListScene;
    }

    public final InterfaceC1051350dMA getCommentTrackNode() {
        return this.f;
    }

    public final int getConsumeFirstLevelCommentFirstShowCount() {
        return this.consumeFirstLevelCommentFirstShowCount;
    }

    public final Set<String> getConsumeFirstLevelSet() {
        return this.consumeFirstLevelSet;
    }

    public final Set<Integer> getConsumeIndexs() {
        return this.consumeIndexs;
    }

    public final int getContainerType() {
        return this.containerType;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final double getCurrentPlayDuration() {
        return this.currentPlayDuration;
    }

    public final CommentColorMode getCustomColorMode() {
        return this.customColorMode;
    }

    public final Integer getCustomEmptyStatusViewHeight() {
        return this.customEmptyStatusViewHeight;
    }

    public final Long getCustomHeight() {
        return this.customHeight;
    }

    public final String getCustomLoadEmptyText() {
        return this.customLoadEmptyText;
    }

    public final List<String> getCustomLongPanelConfig() {
        return this.customLongPanelConfig;
    }

    public final InterfaceC1033230csw getDataRequest() {
        return this.n;
    }

    public final InputContent getDefaultInputContent() {
        return this.e;
    }

    public final String getEnterCommentMethod() {
        return this.enterCommentMethod;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final InterfaceC1051180dLt getExternalAbility() {
        return this.d;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final Long getFavoriteCommentTimestamp() {
        return this.favoriteCommentTimestamp;
    }

    public final FeedLiveShareParams getFeedLiveShareParams() {
        return this.feedLiveShareParams;
    }

    public final Object getFeedPlayerContext() {
        return this.l;
    }

    public final int getFirstCacheMissCount() {
        return this.firstCacheMissCount;
    }

    public final int getForceLoadReplyForCid() {
        return this.forceLoadReplyForCid;
    }

    public final boolean getForceOpenBottomComment() {
        return this.forceOpenBottomComment;
    }

    public final FriendRoomCommentMobParams getFriendRoomCommentMobParams() {
        return this.friendRoomCommentMobParams;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final int getFromLocal() {
        return this.fromLocal;
    }

    public final String getFromPage() {
        return this.fromPage;
    }

    public final IHeaderViewDependency getHeaderDependency() {
        return this.c;
    }

    public final boolean getHideAllReplyHeader() {
        return this.hideAllReplyHeader;
    }

    public final boolean getHideCommentTitle() {
        return this.hideCommentTitle;
    }

    public final boolean getHideDiggBuryLayout() {
        return this.hideDiggBuryLayout;
    }

    public final boolean getHideFirstCmtLabel() {
        return this.hideFirstCmtLabel;
    }

    public final boolean getHideHeaderLayout() {
        return this.hideHeaderLayout;
    }

    public final boolean getHideStoryBottomDivider() {
        return this.hideStoryBottomDivider;
    }

    public final int getHideStyle() {
        return this.hideStyle;
    }

    public final boolean getHideTopBarBtn() {
        return this.hideTopBarBtn;
    }

    public final String getHintCids() {
        return this.hintCids;
    }

    public final boolean getIgnoreVideoBehavior() {
        return this.ignoreVideoBehavior;
    }

    public final ImagePageConfig getImagePageConfig() {
        return this.a;
    }

    public final Aweme getInnerAweme() {
        return this.k;
    }

    public final String getInsertBrowseUserIds() {
        return this.insertBrowseUserIds;
    }

    public final String getInsertCids() {
        return this.insertCids;
    }

    public final String getInsertLikeUserIds() {
        return this.insertLikeUserIds;
    }

    public final String getInsertProductCids() {
        return this.insertProductCids;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final String getLabelTracking() {
        return this.labelTracking;
    }

    public final int getLabelType() {
        return this.labelType;
    }

    public final int getLocatePageType() {
        return this.locatePageType;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    public final Set<String> getLongPanelDisableTagsStrategies() {
        return this.longPanelDisableTagsStrategies;
    }

    public final String getLongPanelStrategy() {
        return this.longPanelStrategy;
    }

    public final String getLongPressItemGroupStrategy() {
        return this.longPressItemGroupStrategy;
    }

    public final boolean getLongPressSupportShareIm() {
        return this.longPressSupportShareIm;
    }

    public final Map<String, Object> getMobExtra() {
        return this.mobExtra;
    }

    public final int getNearbySubEnterFrom() {
        return this.nearbySubEnterFrom;
    }

    public final NotLoginParam getNotLoginParam() {
        return this.notLoginParam;
    }

    public final String getNoticeAccountType() {
        return this.noticeAccountType;
    }

    public final InterfaceC2209508eQ getOnCommentTransYStartListener() {
        return this.h;
    }

    public final InterfaceC1058130dX6 getOnPanelHeightChangeListener() {
        return this.i;
    }

    public final InterfaceC1058140dX7 getOnPanelTransYStartListener() {
        return this.j;
    }

    public final OnShowHeightChangeListener getOnShowHeightChangeListener() {
        return this.g;
    }

    public final int getOpenFromType() {
        return this.openFromType;
    }

    public final int getOrientationMode() {
        return this.orientationMode;
    }

    public final String getOriginEventTypeFromPreload() {
        return this.originEventTypeFromPreload;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final String getPoiFSceneType() {
        return this.poiFSceneType;
    }

    public final String getPoiFTaskName() {
        return this.poiFTaskName;
    }

    public final String getPoiFTaskToken() {
        return this.poiFTaskToken;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getPreviousPagePosition() {
        return this.previousPagePosition;
    }

    public final int getQueryCount() {
        return this.queryCount;
    }

    public final String getRelatedVideoClickEnterMethod() {
        return this.relatedVideoClickEnterMethod;
    }

    public final int getReplyCacheMissCount() {
        return this.replyCacheMissCount;
    }

    public final boolean getRequestFromOnTouch() {
        return this.requestFromOnTouch;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public final String getShareImSchema() {
        return this.shareImSchema;
    }

    public final boolean getShowGrabber() {
        return this.showGrabber;
    }

    public final boolean getShowInDialog() {
        return this.showInDialog;
    }

    public final boolean getShowReplyWithInsert() {
        return this.showReplyWithInsert;
    }

    public final SlidesDetailCommentParams getSlidesDetailCommentParams() {
        return this.slidesDetailCommentParams;
    }

    public final int getSlidesPhotoPosition() {
        return this.slidesPhotoPosition;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getUriStr() {
        return this.uriStr;
    }

    public final boolean getUseSingleTab() {
        return this.useSingleTab;
    }

    public final Integer getWithStingType() {
        return this.withStingType;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public final boolean isCommentClose() {
        return this.isCommentClose;
    }

    public final boolean isCommentFromMe() {
        return this.isCommentFromMe;
    }

    public final boolean isCommentLimited() {
        return this.isCommentLimited;
    }

    public final boolean isCommentListFullScreen() {
        return this.isCommentListFullScreen;
    }

    public final boolean isDoLongClickActionInner() {
        return this.isDoLongClickActionInner;
    }

    public final boolean isEmptyShowText() {
        return this.isEmptyShowText;
    }

    public final boolean isEnableComment() {
        return this.isEnableComment;
    }

    public final boolean isEnterFullScreen() {
        return this.isEnterFullScreen;
    }

    public final boolean isFanNumFiveThousands() {
        return this.isFanNumFiveThousands;
    }

    public final boolean isFirstOpenByAuto() {
        return this.isFirstOpenByAuto;
    }

    public final boolean isFirstPlayCompleted() {
        return this.isFirstPlayCompleted;
    }

    public final boolean isFirstVideoInLandscape() {
        return this.isFirstVideoInLandscape;
    }

    public final boolean isForceHideKeyboard() {
        return this.isForceHideKeyboard;
    }

    public final boolean isForceOpenReply() {
        return this.isForceOpenReply;
    }

    public final boolean isForceRefresh() {
        return this.isForceRefresh;
    }

    public final boolean isFromLogin() {
        return this.isFromLogin;
    }

    public final boolean isFromPostCommentPreload() {
        return this.isFromPostCommentPreload;
    }

    public final boolean isFromPreload() {
        return this.isFromPreload;
    }

    public final Boolean isFullScreenBtnShow() {
        return this.isFullScreenBtnShow;
    }

    public final boolean isHideEmptyPanelBtn() {
        return this.isHideEmptyPanelBtn;
    }

    public final boolean isHideVideoDesc() {
        return this.isHideVideoDesc;
    }

    public final boolean isHotPlayer() {
        return this.isHotPlayer;
    }

    public final boolean isInFlow() {
        return this.isInFlow;
    }

    public final boolean isInFlowExposedShare() {
        return this.isInFlowExposedShare;
    }

    public final boolean isInSplitContainer() {
        return this.isInSplitContainer;
    }

    public final boolean isLandscapeSlide() {
        return this.isLandscapeSlide;
    }

    public final int isLandscapeStatus() {
        return this.isLandscapeStatus;
    }

    public final int isLongItem() {
        return this.isLongItem;
    }

    public final boolean isMyProfile() {
        return this.isMyProfile;
    }

    public final boolean isSearchAiOriginal() {
        return this.isSearchAiOriginal;
    }

    public final boolean isShowEmojiPanel() {
        return this.isShowEmojiPanel;
    }

    public final boolean isShowImagePanel() {
        return this.isShowImagePanel;
    }

    public final boolean isShowMentionPanel() {
        return this.isShowMentionPanel;
    }

    public final boolean isStory() {
        return this.isStory;
    }

    public final boolean isStoryListPlayer() {
        return this.isStoryListPlayer;
    }

    public final boolean showReplyWithInsertCid() {
        return this.showReplyWithInsert;
    }

    public final String getAidOfCommentReplyVideo() {
        String str = this.aidOfCommentReplyVideo;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getInsertRefId() {
        String str = this.insertRefId;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getScene() {
        String str = this.scene;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean isLandscape() {
        if (this.isLandscapeStatus == 1) {
            return true;
        }
        return false;
    }

    public final boolean isSlidesDetail() {
        SlidesDetailCommentParams slidesDetailCommentParams = this.slidesDetailCommentParams;
        if (slidesDetailCommentParams != null) {
            return slidesDetailCommentParams.isSlidesDetail();
        }
        return false;
    }

    public final CommentListPanelConfig getCommentListPanelConfig() {
        if (this.commentListPanelConfig == null) {
            CommentListPanelConfig.Companion.getClass();
            this.commentListPanelConfig = new C1052170dNU().LIZ();
        }
        return this.commentListPanelConfig;
    }

    public final String getCommentTag() {
        String str = this.eventType;
        if (!Intrinsics.areEqual(str, "opus") && !Intrinsics.areEqual(str, "collection")) {
            return this.eventType;
        }
        if (this.isMyProfile) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    public final CommentStruct getAdCommentStruct() {
        CommentStruct commentStruct = this.adCommentStruct;
        UrlModel avatarIcon = null;
        if (commentStruct == null) {
            return null;
        }
        commentStruct.setAwemeId(getGroupId());
        User user = new User();
        user.setUid(getAuthorUid());
        CommentStruct commentStruct2 = this.adCommentStruct;
        if (commentStruct2 != null) {
            avatarIcon = commentStruct2.getAvatarIcon();
        }
        user.setAvatarThumb(avatarIcon);
        CommentStruct commentStruct3 = this.adCommentStruct;
        if (commentStruct3 != null) {
            commentStruct3.setUser(user);
        }
        CommentStruct commentStruct4 = this.adCommentStruct;
        if (commentStruct4 != null) {
            commentStruct4.setCommentType(10);
        }
        return this.adCommentStruct;
    }

    public final String getEnterFrom() {
        if (TextUtils.isEmpty(this.enterFrom)) {
            int i = this.pageType;
            if (i != 1000) {
                if (i != 1001) {
                    if (i != 2000) {
                        if (i != 2001) {
                            return this.eventType;
                        }
                        return "others_collection";
                    }
                    return "others_homepage";
                }
                return "personal_collection";
            }
            return "personal_homepage";
        }
        return this.enterFrom;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public VideoCommentPageParam m815clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam");
            VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) objClone;
            videoCommentPageParam.setSource(this.source);
            videoCommentPageParam.setEnterFrom(getEnterFrom());
            videoCommentPageParam.setOpenFromType(this.openFromType);
            videoCommentPageParam.setOrientationMode(this.orientationMode);
            videoCommentPageParam.setRequestId(this.requestId);
            videoCommentPageParam.setMyProfile(this.isMyProfile);
            videoCommentPageParam.setEnableComment(this.isEnableComment);
            videoCommentPageParam.setPageType(this.pageType);
            videoCommentPageParam.setPreviousPage(this.previousPage);
            videoCommentPageParam.setPreviousPagePosition(this.previousPagePosition);
            videoCommentPageParam.setCommentClose(this.isCommentClose);
            videoCommentPageParam.setCommentLimited(this.isCommentLimited);
            videoCommentPageParam.setLongItem(this.isLongItem);
            videoCommentPageParam.setEnterMethod(this.enterMethod);
            videoCommentPageParam.setRelatedVideoClickEnterMethod(this.relatedVideoClickEnterMethod);
            videoCommentPageParam.setTabName(this.tabName);
            videoCommentPageParam.setEnterFullScreen(this.isEnterFullScreen);
            videoCommentPageParam.setShowEmojiPanel(this.isShowEmojiPanel);
            videoCommentPageParam.setShowMentionPanel(this.isShowMentionPanel);
            videoCommentPageParam.setShowImagePanel(this.isShowImagePanel);
            videoCommentPageParam.setCreationId(this.creationId);
            videoCommentPageParam.setCommentCount(this.commentCount);
            videoCommentPageParam.setFromGroupId(this.fromGroupId);
            videoCommentPageParam.setStoryListPlayer(this.isStoryListPlayer);
            videoCommentPageParam.setStory(this.isStory);
            videoCommentPageParam.setScene(getScene());
            videoCommentPageParam.setAtVideo(this.atVideo);
            videoCommentPageParam.isSlidesDetail = isSlidesDetail();
            videoCommentPageParam.setSlidesDetailCommentParams(this.slidesDetailCommentParams);
            videoCommentPageParam.setCustomColorMode(this.customColorMode);
            videoCommentPageParam.setFanNumFiveThousands(this.isFanNumFiveThousands);
            videoCommentPageParam.setEnterCommentMethod(this.enterCommentMethod);
            videoCommentPageParam.setLogPb(this.logPb);
            videoCommentPageParam.setHideVideoDesc(this.isHideVideoDesc);
            videoCommentPageParam.setEmptyShowText(this.isEmptyShowText);
            videoCommentPageParam.setCloseCommentLandingPage(this.closeCommentLandingPage);
            videoCommentPageParam.setAd(this.isAd);
            videoCommentPageParam.setHideHeaderLayout(this.hideHeaderLayout);
            videoCommentPageParam.setHideDiggBuryLayout(this.hideDiggBuryLayout);
            videoCommentPageParam.setHideCommentTitle(this.hideCommentTitle);
            videoCommentPageParam.setHideTopBarBtn(this.hideTopBarBtn);
            videoCommentPageParam.setHideAllReplyHeader(this.hideAllReplyHeader);
            videoCommentPageParam.setUseSingleTab(this.useSingleTab);
            videoCommentPageParam.setLongPressSupportShareIm(this.longPressSupportShareIm);
            videoCommentPageParam.setShowGrabber(this.showGrabber);
            return videoCommentPageParam;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.par1.vid133", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            Object objClone2 = super.clone();
            Intrinsics.checkNotNull(objClone2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam");
            return (VideoCommentPageParam) objClone2;
        }
    }

    public final void setBravoInputConfig(BravoInputConfig bravoInputConfig) {
        this.b = bravoInputConfig;
    }

    public final void setBravoLongPanelConfig(BravoCommengLongPanelConfig bravoCommengLongPanelConfig) {
        this.bravoLongPanelConfig = bravoCommengLongPanelConfig;
    }

    public final void setBrowsePanelTitlePre(String str) {
        this.browsePanelTitlePre = str;
    }

    public final void setButtonCacheMissCount(int i) {
        this.buttonCacheMissCount = i;
    }

    public final void setCommentListFullScreen(boolean z) {
        this.isCommentListFullScreen = z;
    }

    public final void setCommentTrackNode(InterfaceC1051350dMA interfaceC1051350dMA) {
        this.f = interfaceC1051350dMA;
    }

    public final void setConsumeFirstLevelCommentFirstShowCount(int i) {
        this.consumeFirstLevelCommentFirstShowCount = i;
    }

    public final void setContainerType(int i) {
        this.containerType = i;
    }

    public final void setCreativeId(String str) {
        this.creativeId = str;
    }

    public final void setCustomEmptyStatusViewHeight(Integer num) {
        this.customEmptyStatusViewHeight = num;
    }

    public final void setCustomHeight(Long l) {
        this.customHeight = l;
    }

    public final void setCustomLongPanelConfig(List<String> list) {
        this.customLongPanelConfig = list;
    }

    public final void setDataRequest(InterfaceC1033230csw interfaceC1033230csw) {
        this.n = interfaceC1033230csw;
    }

    public final void setExternalAbility(InterfaceC1051180dLt interfaceC1051180dLt) {
        this.d = interfaceC1051180dLt;
    }

    public final void setFeedPlayerContext(Object obj) {
        this.l = obj;
    }

    public final void setFirstCacheMissCount(int i) {
        this.firstCacheMissCount = i;
    }

    public final void setForceOpenBottomComment(boolean z) {
        this.forceOpenBottomComment = z;
    }

    public final void setFromLocal(int i) {
        this.fromLocal = i;
    }

    public final void setFromLogin(boolean z) {
        this.isFromLogin = z;
    }

    public final void setFromPage(String str) {
        this.fromPage = str;
    }

    public final void setFromPostCommentPreload(boolean z) {
        this.isFromPostCommentPreload = z;
    }

    public final void setFromPreload(boolean z) {
        this.isFromPreload = z;
    }

    public final void setFullScreenBtnShow(Boolean bool) {
        this.isFullScreenBtnShow = bool;
    }

    public final void setHeaderDependency(IHeaderViewDependency iHeaderViewDependency) {
        this.c = iHeaderViewDependency;
    }

    public final void setHideStyle(int i) {
        this.hideStyle = i;
    }

    public final void setImagePageConfig(ImagePageConfig imagePageConfig) {
        this.a = imagePageConfig;
    }

    public final void setInsertProductCids(String str) {
        this.insertProductCids = str;
    }

    public final void setInsertRefId(String str) {
        this.insertRefId = str;
    }

    public final void setOriginEventTypeFromPreload(String str) {
        this.originEventTypeFromPreload = str;
    }

    public final void setReplyCacheMissCount(int i) {
        this.replyCacheMissCount = i;
    }

    public final void setRequestFromOnTouch(boolean z) {
        this.requestFromOnTouch = z;
    }

    public final void setSearchAiOriginal(boolean z) {
        this.isSearchAiOriginal = z;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public final void setShowInDialog(boolean z) {
        this.showInDialog = z;
    }

    public final void setSlidesDetail(boolean z) {
        this.isSlidesDetail = z;
    }

    public final void setWithStingType(Integer num) {
        this.withStingType = num;
    }

    public final void setConsumeFirstLevelSet(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.consumeFirstLevelSet = set;
    }

    public final void setConsumeIndexs(Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.consumeIndexs = set;
    }

    public final void setLongPanelDisableTagsStrategies(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.longPanelDisableTagsStrategies = set;
    }

    public final void setLongPanelStrategy(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.longPanelStrategy = str;
    }

    public final void setLongPressItemGroupStrategy(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.longPressItemGroupStrategy = str;
    }

    public final void setShareImSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shareImSchema = str;
    }

    public final void setSlidesDetailCommentParams(SlidesDetailCommentParams slidesDetailCommentParams) {
        boolean zIsSlidesDetail;
        this.slidesDetailCommentParams = slidesDetailCommentParams;
        if (slidesDetailCommentParams != null) {
            zIsSlidesDetail = slidesDetailCommentParams.isSlidesDetail();
        } else {
            zIsSlidesDetail = false;
        }
        this.isSlidesDetail = zIsSlidesDetail;
    }

    public final VideoCommentPageParam forceRefresh(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceRefresh ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isForceRefresh = z;
        return this;
    }

    public final String getShareSchema(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.shareImSchema);
        sb.append("&reply_id=");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final boolean isSearchShowCommentStyle(int i) {
        Object obj = this.extra.get("search_show_comment_style");
        if (obj instanceof Integer) {
            return Intrinsics.areEqual(obj, Integer.valueOf(i));
        }
        return false;
    }

    public final void setAd(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAd ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isAd = z;
    }

    public final void setAdCommentStruct(CommentStruct commentStruct) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adCommentStruct ");
        sb.append(commentStruct);
        StringBuilderCache.release(sb);
        this.adCommentStruct = commentStruct;
    }

    public final void setAidOfCommentReplyVideo(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aidOfCommentReplyVideo ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.aidOfCommentReplyVideo = str;
    }

    public final void setAtVideo(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("atVideo ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.atVideo = z;
    }

    public final void setAwemeType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeType ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.awemeType = i;
    }

    public final void setBrowseRecordStatus(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("browseRecordStatus ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.browseRecordStatus = str;
    }

    public final void setCanShowTimeComment(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowTimeComment ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.canShowTimeComment = z;
    }

    public final void setCloseCommentLandingPage(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeCommentLandingPage ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.closeCommentLandingPage = str;
    }

    public final void setCollectUserIds(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectUserIds ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.collectUserIds = str;
    }

    public final void setCommentClose(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCommentClose ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isCommentClose = z;
    }

    public final void setCommentCount(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commentCount ");
        sb.append(j);
        StringBuilderCache.release(sb);
        this.commentCount = j;
    }

    public final void setCommentFromMe(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCommentFromMe ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isCommentFromMe = z;
    }

    public final void setCommentHostAwemePlayerDelegate(InterfaceC1052840dOZ interfaceC1052840dOZ) {
        if (((Boolean) CommentAudioPlayerNewApiSettings.LIZ.getValue()).booleanValue()) {
            if (!(interfaceC1052840dOZ instanceof C1053670dPu)) {
                interfaceC1052840dOZ = new C1053670dPu(interfaceC1052840dOZ);
            }
            this.f9003m = interfaceC1052840dOZ;
        }
    }

    public final void setCommentLimited(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCommentLimited ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isCommentLimited = z;
    }

    public final void setCommentListPanelConfig(CommentListPanelConfig commentListPanelConfig) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commentListPanelConfig ");
        sb.append(commentListPanelConfig);
        StringBuilderCache.release(sb);
        this.commentListPanelConfig = commentListPanelConfig;
    }

    public final void setCreationId(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("creationId ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.creationId = str;
    }

    public final void setCurrentPlayDuration(double d) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentPlayDuration ");
        sb.append(d);
        StringBuilderCache.release(sb);
        this.currentPlayDuration = d;
    }

    public final void setCustomColorMode(CommentColorMode commentColorMode) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("customColorMode ");
        sb.append(commentColorMode);
        StringBuilderCache.release(sb);
        this.customColorMode = commentColorMode;
    }

    public final void setCustomLoadEmptyText(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("customLoadEmptyText ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.customLoadEmptyText = str;
    }

    public final void setDefaultInputContent(InputContent inputContent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("defaultInputContent ");
        sb.append(inputContent);
        StringBuilderCache.release(sb);
        this.e = inputContent;
    }

    public final void setDoLongClickActionInner(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isDoLongClickActionInner ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isDoLongClickActionInner = z;
    }

    public final void setEmptyShowText(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEmptyShowText ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isEmptyShowText = z;
    }

    public final void setEnableComment(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableComment ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isEnableComment = z;
    }

    public final void setEnterCommentMethod(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterCommentMethod ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.enterCommentMethod = str;
    }

    public final void setEnterFrom(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFrom ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.enterFrom = str;
    }

    public final void setEnterFullScreen(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnterFullScreen ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isEnterFullScreen = z;
    }

    public final void setEnterMethod(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterMethod ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.enterMethod = str;
    }

    public final void setEventType(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eventType ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.eventType = str;
    }

    public final void setFanNumFiveThousands(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFanNumFiveThousands ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isFanNumFiveThousands = z;
    }

    public final void setFavoriteCommentTimestamp(Long l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("favoriteCommentTimestamp ");
        sb.append(l);
        StringBuilderCache.release(sb);
        this.favoriteCommentTimestamp = l;
    }

    public final void setFeedLiveShareParams(FeedLiveShareParams feedLiveShareParams) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedLiveShareParams ");
        sb.append(feedLiveShareParams);
        StringBuilderCache.release(sb);
        this.feedLiveShareParams = feedLiveShareParams;
    }

    public final void setFirstOpenByAuto(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFirstOpenByAuto ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isFirstOpenByAuto = z;
    }

    public final void setFirstPlayCompleted(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFirstPlayCompleted ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isFirstPlayCompleted = z;
    }

    public final void setFirstVideoInLandscape(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("firstVideoInLandscape ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isFirstVideoInLandscape = z;
    }

    public final void setForceHideKeyboard(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isForceHideKeyboard ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isForceHideKeyboard = z;
    }

    public final void setForceLoadReplyForCid(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceLoadReply ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.forceLoadReplyForCid = i;
    }

    public final void setForceOpenReply(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isForceOpenReply ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isForceOpenReply = z;
    }

    public final void setFriendRoomCommentMobParams(FriendRoomCommentMobParams friendRoomCommentMobParams) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("friendRoomCommentMobParams ");
        sb.append(friendRoomCommentMobParams);
        StringBuilderCache.release(sb);
        this.friendRoomCommentMobParams = friendRoomCommentMobParams;
    }

    public final void setFromGroupId(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fromGroupId ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.fromGroupId = str;
    }

    public final void setHideAllReplyHeader(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideAllReplyHeader ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.hideAllReplyHeader = z;
    }

    public final void setHideCommentTitle(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideCommentTitle ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.hideCommentTitle = z;
    }

    public final void setHideDiggBuryLayout(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideDiggBuryLayout ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.hideDiggBuryLayout = z;
    }

    public final void setHideEmptyPanelBtn(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHideEmptyPanelBtn ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isHideEmptyPanelBtn = z;
    }

    public final void setHideFirstCmtLabel(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideFirstPublishLabel ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.hideFirstCmtLabel = z;
    }

    public final void setHideHeaderLayout(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideHeaderLayout ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.hideHeaderLayout = z;
    }

    public final void setHideStoryBottomDivider(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideStoryBottomDivider ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.hideStoryBottomDivider = z;
    }

    public final void setHideTopBarBtn(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideRightTopBtn ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.hideTopBarBtn = z;
    }

    public final void setHideVideoDesc(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideVideoDesc ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isHideVideoDesc = z;
    }

    public final void setHintCids(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hintCids ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.hintCids = str;
    }

    public final void setHotPlayer(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHotPlayer ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isHotPlayer = z;
    }

    public final void setIgnoreVideoBehavior(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ignoreVideoBehavior ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.ignoreVideoBehavior = z;
    }

    public final void setInFlow(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInFlow ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isInFlow = z;
    }

    public final void setInFlowExposedShare(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInFlowExposedShare ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isInFlowExposedShare = z;
    }

    public final void setInSplitContainer(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInSplitContainer ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isInSplitContainer = z;
    }

    public final void setInnerAweme(Aweme aweme) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("innerAweme ");
        sb.append(aweme);
        StringBuilderCache.release(sb);
        this.k = aweme;
    }

    public final void setInsertBrowseUserIds(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertBrowseUserIds ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.insertBrowseUserIds = str;
    }

    public final void setInsertLikeUserIds(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertLikeUserIds ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.insertLikeUserIds = str;
    }

    public final void setLabelText(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("labelText ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.labelText = str;
    }

    public final void setLabelTracking(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("labelTracking ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.labelTracking = str;
    }

    public final void setLabelType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("labelType ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.labelType = i;
    }

    public final void setLandscapeSlide(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLandscapeSlide ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isLandscapeSlide = z;
    }

    public final void setLandscapeStatus(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLandscapeStatus ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.isLandscapeStatus = i;
    }

    public final void setLocatePageType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("locatePageType ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.locatePageType = i;
    }

    public final void setLogPb(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logPb ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.logPb = str;
    }

    public final void setLongItem(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLongItem ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.isLongItem = i;
    }

    public final void setLongPressSupportShareIm(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("longPressSupportShareIm ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.longPressSupportShareIm = z;
    }

    public final void setMyProfile(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("myProfile ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isMyProfile = z;
    }

    public final void setNearbySubEnterFrom(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nearbySubEnterFrom ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.nearbySubEnterFrom = i;
    }

    public final void setNoticeAccountType(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("noticeAccountType ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.noticeAccountType = str;
    }

    public final void setOnCommentTransYStartListener(InterfaceC2209508eQ interfaceC2209508eQ) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCommentTransYStartListener ");
        sb.append(interfaceC2209508eQ);
        StringBuilderCache.release(sb);
        this.h = interfaceC2209508eQ;
    }

    public final void setOnPanelHeightChangeListener(InterfaceC1058130dX6 interfaceC1058130dX6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPanelHeightChangeListener ");
        sb.append(interfaceC1058130dX6);
        StringBuilderCache.release(sb);
        this.i = interfaceC1058130dX6;
    }

    public final void setOnPanelTransYStartListener(InterfaceC1058140dX7 interfaceC1058140dX7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPanelTransYStartListener ");
        sb.append(interfaceC1058140dX7);
        StringBuilderCache.release(sb);
        this.j = interfaceC1058140dX7;
    }

    public final void setOnShowHeightChangeListener(OnShowHeightChangeListener onShowHeightChangeListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowHeightChangeListener ");
        sb.append(onShowHeightChangeListener);
        StringBuilderCache.release(sb);
        this.g = onShowHeightChangeListener;
    }

    public final void setOpenFromType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openFromType ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.openFromType = i;
    }

    public final void setOrientationMode(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOrientationMode ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.orientationMode = i;
    }

    public final void setPageType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageType ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.pageType = i;
    }

    public final void setPoiFSceneType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poiFSceneType ");
        sb.append(value);
        StringBuilderCache.release(sb);
        this.poiFSceneType = value;
    }

    public final void setPoiFTaskName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poiFTaskName ");
        sb.append(value);
        StringBuilderCache.release(sb);
        this.poiFTaskName = value;
    }

    public final void setPoiFTaskToken(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poiFTaskToken ");
        sb.append(value);
        StringBuilderCache.release(sb);
        this.poiFTaskToken = value;
    }

    public final void setPreviousPage(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("previousPage ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.previousPage = str;
    }

    public final void setPreviousPagePosition(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("previousPagePosition ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.previousPagePosition = str;
    }

    public final void setQueryCount(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryCount ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.queryCount = i;
    }

    public final void setRelatedVideoClickEnterMethod(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("relatedVideoClickEnterMethod ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.relatedVideoClickEnterMethod = str;
    }

    public final void setRequestId(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestId ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.requestId = str;
    }

    public final void setScene(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.scene = str;
    }

    public final void setSearchId(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchId ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.searchId = str;
    }

    public final void setSearchResultId(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchResultId ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.searchResultId = str;
    }

    public final void setShowEmojiPanel(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShowEmojiPanel ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isShowEmojiPanel = z;
    }

    public final void setShowGrabber(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGrabber ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.showGrabber = z;
    }

    public final void setShowImagePanel(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShowImagePanel ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isShowImagePanel = z;
    }

    public final void setShowMentionPanel(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShowMentionPanel ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isShowMentionPanel = z;
    }

    public final void setShowReplyWithInsert(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showReplyWithInsert ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.showReplyWithInsert = z;
    }

    public final void setSlidesPhotoPosition(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slidesPhotoPosition ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.slidesPhotoPosition = i;
    }

    public final void setSource(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.source = i;
    }

    public final void setStory(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isStory ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isStory = z;
    }

    public final void setStoryListPlayer(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isStoryListPlayer ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.isStoryListPlayer = z;
    }

    public final void setTabName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tabName ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.tabName = str;
    }

    public final void setUriStr(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uriStr ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.uriStr = str;
    }

    public final void setUseSingleTab(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("userSingleTab ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.useSingleTab = z;
    }

    public final VideoCommentPageParam setExtra(Map<String, Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExtra ");
        sb.append(map);
        StringBuilderCache.release(sb);
        if (map == null) {
            return this;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            setExtra(entry.getKey(), entry.getValue());
        }
        this.extra = map;
        return this;
    }

    @Deprecated(message = "废弃字段，业务侧不应该再通过这个字段透传埋点参数，详见：https://bytedance.larkoffice.com/wiki/TtWNwep4fi8SwlkeVfuc93gSnsb")
    public final VideoCommentPageParam setMobExtra(Map<String, Object> map) {
        if (map == null) {
            return this;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            setMobExtra(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Deprecated(message = "废弃字段，业务侧不应该再通过这个字段透传埋点参数，详见：https://bytedance.larkoffice.com/wiki/TtWNwep4fi8SwlkeVfuc93gSnsb")
    public final VideoCommentPageParam setMobExtra(String str, Object obj) {
        if (str != null && obj != null) {
            this.mobExtra.put(str, obj);
        }
        return this;
    }

    public final VideoCommentPageParam setExtra(String str, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExtra ");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (str != null && obj != null) {
            this.extra.put(str, obj);
        }
        return this;
    }

    public final VideoCommentPageParam setInsertCids(String str, boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInsertCids insertCids ");
        sb.append(str);
        sb.append(" showReply  ");
        sb.append(z);
        sb.append(" forceOpenReply ");
        sb.append(z2);
        StringBuilderCache.release(sb);
        this.insertCids = str;
        setShowReplyWithInsert(z);
        setForceOpenReply(z2);
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCommentPageParam(String str, String str2, int i, CommentListScene commentListScene) {
        super(str);
        Intrinsics.checkNotNullParameter(commentListScene, "commentListScene");
        this.commentListScene = commentListScene;
        this.shareImSchema = "";
        this.poiFTaskName = "";
        this.poiFTaskToken = "";
        this.poiFSceneType = "";
        this.locatePageType = -1;
        this.longPanelStrategy = "default";
        this.longPressItemGroupStrategy = "DEFAULT";
        this.longPanelDisableTagsStrategies = new LinkedHashSet();
        this.scene = "";
        this.awemeType = -1;
        this.hideStyle = -1;
        this.labelType = -1;
        this.extra = new HashMap();
        this.mobExtra = new HashMap();
        this.notLoginParam = new NotLoginParam();
        this.consumeIndexs = new HashSet();
        this.consumeFirstLevelSet = new HashSet();
        this.longPressSupportShareIm = true;
        this.queryCount = -1;
        setEventType(str2);
        setPageType(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCommentPageParam ");
        sb.append(str);
        StringBuilderCache.release(sb);
    }
}
