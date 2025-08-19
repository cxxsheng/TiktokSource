package com.ss.android.ugc.aweme.closefriends.moment3.container.route;

import X.C1405460mZJ;
import X.C1406100maL;
import X.InterfaceC1404250mXM;
import X.InterfaceC1405450mZI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import kotlin.Pair;

/* loaded from: classes24.dex */
public class MomentFeedPageParam extends FeedParam {
    public static final C1406100maL Companion = new Object() { // from class: X.0maL
    };
    public String cfNoticeUid;
    public String circleSource;
    public long clickEntryTimeStamp;
    public int colorRingReadStatus;
    public String commentCid;
    public String commentTab;
    public Pair<Integer, Integer> customAnim;
    public InterfaceC1405450mZI dataNode;
    public String enterMethod;
    public String enterType;
    public Integer headCount;
    public Integer innersource;
    public Long insertCursor;
    public String insertUidForVisitorPanel;
    public String insertedAwemeId;
    public String isBackToMessage;
    public boolean isFromDiggNotice;
    public Boolean isFromMomentTab;
    public Integer isFromSelfItem;
    public boolean isFromUpdateNoticeBobble;
    public boolean isMyNotesCellPublish;
    public Boolean isRecheck;
    public boolean landingToNotesTab;
    public String lastAid;
    public String message;
    public String momentCalendarPicPath;
    public Boolean needFrameHolder;
    public boolean needShowReadItemCover;
    public Long publishCalendarTime;
    public Integer relationTag;
    public C1405460mZJ repoParam;
    public InterfaceC1404250mXM repository;
    public String shootEnterFrom;
    public String shootWay;
    public boolean shouldOpenVisitorPanel;
    public boolean showDefaultEnterAnim;
    public boolean showShareAnimEnter;
    public boolean showShareAnimExit;
    public Integer source;
    public StoryFeedPageParam storyFeedPageParam;
    public int transitionScene;
    public String userId;
    public Long userTimeStamp;

    public final C1405460mZJ getRepoParam() {
        return null;
    }

    public final void setRepoParam(C1405460mZJ c1405460mZJ) {
    }

    public final String getCfNoticeUid() {
        return this.cfNoticeUid;
    }

    public final String getCircleSource() {
        return this.circleSource;
    }

    public final long getClickEntryTimeStamp() {
        return this.clickEntryTimeStamp;
    }

    public final int getColorRingReadStatus() {
        return this.colorRingReadStatus;
    }

    public final String getCommentCid() {
        return this.commentCid;
    }

    public final String getCommentTab() {
        return this.commentTab;
    }

    public final Pair<Integer, Integer> getCustomAnim() {
        return this.customAnim;
    }

    public final InterfaceC1405450mZI getDataNode() {
        return this.dataNode;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterType() {
        return this.enterType;
    }

    public final Integer getHeadCount() {
        return this.headCount;
    }

    public final Integer getInnersource() {
        return this.innersource;
    }

    public final Long getInsertCursor() {
        return this.insertCursor;
    }

    public final String getInsertUidForVisitorPanel() {
        return this.insertUidForVisitorPanel;
    }

    public final String getInsertedAwemeId() {
        return this.insertedAwemeId;
    }

    public final boolean getLandingToNotesTab() {
        return this.landingToNotesTab;
    }

    public final String getLastAid() {
        return this.lastAid;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMomentCalendarPicPath() {
        return this.momentCalendarPicPath;
    }

    public final Boolean getNeedFrameHolder() {
        return this.needFrameHolder;
    }

    public final boolean getNeedShowReadItemCover() {
        return this.needShowReadItemCover;
    }

    public final Long getPublishCalendarTime() {
        return this.publishCalendarTime;
    }

    public final Integer getRelationTag() {
        return this.relationTag;
    }

    public final InterfaceC1404250mXM getRepository() {
        return this.repository;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final boolean getShouldOpenVisitorPanel() {
        return this.shouldOpenVisitorPanel;
    }

    public final boolean getShowDefaultEnterAnim() {
        return this.showDefaultEnterAnim;
    }

    public final boolean getShowShareAnimEnter() {
        return this.showShareAnimEnter;
    }

    public final boolean getShowShareAnimExit() {
        return this.showShareAnimExit;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final StoryFeedPageParam getStoryFeedPageParam() {
        return this.storyFeedPageParam;
    }

    public final int getTransitionScene() {
        return this.transitionScene;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final Long getUserTimeStamp() {
        return this.userTimeStamp;
    }

    public final String isBackToMessage() {
        return this.isBackToMessage;
    }

    public final boolean isFromDiggNotice() {
        return this.isFromDiggNotice;
    }

    public final Boolean isFromMomentTab() {
        return this.isFromMomentTab;
    }

    public final Integer isFromSelfItem() {
        return this.isFromSelfItem;
    }

    public final boolean isFromUpdateNoticeBobble() {
        return this.isFromUpdateNoticeBobble;
    }

    public final boolean isMyNotesCellPublish() {
        return this.isMyNotesCellPublish;
    }

    public final Boolean isRecheck() {
        return this.isRecheck;
    }

    public MomentFeedPageParam() {
        setRateType(1);
        setPageSize(20);
        setVideoType(-1);
        setCount(10);
        setCommentLabelType(-1);
        setUnreadCount(-1);
        setSearchGuideDuration(-1);
        setFromRecommendCardImprOrder(-1);
        setInitIndex(-1);
        setEnterFromHashCode(-1);
        setAwemeCreateTime(-1L);
        setFromAwemeType(-1);
        setIndex(-1);
        setNoticeAtMeMsgSubType(-1);
        setMsgTypeFromNoticePage(0);
        setNeedScroll(true);
        setEnterBarFrom("");
        setChallengeTabName("");
        setCommentListTab(-1);
        setAwemeType(ProfileManager.VERSION);
        setSpecialTopicRegion("");
        setEnterFrom("");
        setPageType(35000);
        this.isFromMomentTab = Boolean.FALSE;
        this.headCount = 0;
        this.relationTag = -1;
        this.shootWay = "close_friends_moment";
        this.showDefaultEnterAnim = true;
    }

    public final void setBackToMessage(String str) {
        this.isBackToMessage = str;
    }

    public final void setCfNoticeUid(String str) {
        this.cfNoticeUid = str;
    }

    public final void setCircleSource(String str) {
        this.circleSource = str;
    }

    public final void setClickEntryTimeStamp(long j) {
        this.clickEntryTimeStamp = j;
    }

    public final void setColorRingReadStatus(int i) {
        this.colorRingReadStatus = i;
    }

    public final void setCommentCid(String str) {
        this.commentCid = str;
    }

    public final void setCommentTab(String str) {
        this.commentTab = str;
    }

    public final void setCustomAnim(Pair<Integer, Integer> pair) {
        this.customAnim = pair;
    }

    public final void setDataNode(InterfaceC1405450mZI interfaceC1405450mZI) {
        this.dataNode = interfaceC1405450mZI;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEnterType(String str) {
        this.enterType = str;
    }

    public final void setFromDiggNotice(boolean z) {
        this.isFromDiggNotice = z;
    }

    public final void setFromMomentTab(Boolean bool) {
        this.isFromMomentTab = bool;
    }

    public final void setFromSelfItem(Integer num) {
        this.isFromSelfItem = num;
    }

    public final void setFromUpdateNoticeBobble(boolean z) {
        this.isFromUpdateNoticeBobble = z;
    }

    public final void setHeadCount(Integer num) {
        this.headCount = num;
    }

    public final void setInnersource(Integer num) {
        this.innersource = num;
    }

    public final void setInsertCursor(Long l) {
        this.insertCursor = l;
    }

    public final void setInsertUidForVisitorPanel(String str) {
        this.insertUidForVisitorPanel = str;
    }

    public final void setInsertedAwemeId(String str) {
        this.insertedAwemeId = str;
    }

    public final void setLandingToNotesTab(boolean z) {
        this.landingToNotesTab = z;
    }

    public final void setLastAid(String str) {
        this.lastAid = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setMomentCalendarPicPath(String str) {
        this.momentCalendarPicPath = str;
    }

    public final void setMyNotesCellPublish(boolean z) {
        this.isMyNotesCellPublish = z;
    }

    public final void setNeedFrameHolder(Boolean bool) {
        this.needFrameHolder = bool;
    }

    public final void setNeedShowReadItemCover(boolean z) {
        this.needShowReadItemCover = z;
    }

    public final void setPublishCalendarTime(Long l) {
        this.publishCalendarTime = l;
    }

    public final void setRecheck(Boolean bool) {
        this.isRecheck = bool;
    }

    public final void setRelationTag(Integer num) {
        this.relationTag = num;
    }

    public final void setRepository(InterfaceC1404250mXM interfaceC1404250mXM) {
        this.repository = interfaceC1404250mXM;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setShouldOpenVisitorPanel(boolean z) {
        this.shouldOpenVisitorPanel = z;
    }

    public final void setShowDefaultEnterAnim(boolean z) {
        this.showDefaultEnterAnim = z;
    }

    public final void setShowShareAnimEnter(boolean z) {
        this.showShareAnimEnter = z;
    }

    public final void setShowShareAnimExit(boolean z) {
        this.showShareAnimExit = z;
    }

    public final void setSource(Integer num) {
        this.source = num;
    }

    public final void setStoryFeedPageParam(StoryFeedPageParam storyFeedPageParam) {
        this.storyFeedPageParam = storyFeedPageParam;
    }

    public final void setTransitionScene(int i) {
        this.transitionScene = i;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setUserTimeStamp(Long l) {
        this.userTimeStamp = l;
    }
}
