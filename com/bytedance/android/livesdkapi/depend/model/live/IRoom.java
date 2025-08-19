package com.bytedance.android.livesdkapi.depend.model.live;

import X.C06WB;
import X.C0C2R;
import X.InterfaceC1593910rTG;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IRoomIntroLabel;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.strategy.AdStrategyFeatures;
import com.bytedance.android.livesdkapi.depend.model.DesireInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfoBase;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.RoomStreamDataObject;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes50.dex */
public interface IRoom extends InterfaceC1593910rTG, FlexModel<IRoom>, Serializable, IRoomBase {
    public static final long ROOM_TYPE_OFFICIAL_ACTIVITY = 1;

    void addGameStickerType(Integer num);

    boolean allowGift();

    IBaseUser authorFlex();

    String buildPullUrl();

    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    RoomExtra extra();

    long getAcquaintanceStatus();

    ActivityRoomSkinInfo getActivityRoomSkinInfo();

    AdStrategyFeatures getAdStrategyFeatures();

    Map<String, String> getAnchorABMap();

    Map<String, String> getAnchorAbMapFlex();

    String getAnchorAbValue(String str);

    IAnchorData getAnchorData();

    String getAnchorId();

    AnchorTabLabel getAnchorTabLabel();

    int getAnchorTabType();

    IRoomAppearance getAppearanceFlex();

    ILabelInfo getAssistLabel();

    String getAudienceType();

    long getAutoCover();

    IImageModel getBackground();

    IBaseUser getBaseOwner();

    IRoomBasisData getBasisRoomData();

    int getBusinessLive();

    ICircleInfo getCircleInfo();

    String getClientVersion();

    CommentaryRoomInfo getCommentaryRoomInfo();

    int getCompoundSceneType();

    String getCompoundStreamData();

    IImageModel getContentLabel();

    String getContentTag();

    IImageModel getCover();

    String getCoverUrl();

    long getCreateTime();

    DesireInfo getDesireInfo();

    long getDiggCount();

    String getDistanceCity();

    String getDistanceKm();

    String getDygamePromoteInstanceId();

    ILabelInfo getDynamicLabel();

    String getEnterLogId();

    IEpisodeExtraInfo getEpisodeComponentData();

    IEpisodeExtraInfo getEpisodeExtra();

    /* bridge */ /* synthetic */ IEpisodeExtraInfoBase getEpisodeExtra();

    IPreviewExposeData getExposeData();

    IExtension getExtension();

    IExtension getExtensionFlex();

    int getFansMessageStyle();

    long getFinishTime();

    int getFollowMessageStyle();

    IGameCPData getGameCPData();

    Set<Integer> getGameStickerTypes();

    Long getGameTagId();

    int getGiftMessageStyle();

    boolean getHasCommerceGoods();

    long getHasGamePromote();

    long getId();

    String getIdStr();

    Long getInitTime();

    String getIntroduction();

    String getItemExplicitInfo();

    String getLabels();

    long getLandscapeCommentStyle();

    long getLayoutExt();

    String getLifeShareId();

    ILinkInitResult getLinkInitResult();

    Map<String, Long> getLinkMap();

    long getLinkMicLayout();

    int getLinkMicScene();

    com.bytedance.android.livesdk.link.model.ILinkerDetail getLinkerDetail();

    ILinkerUsers getLinkerUsers();

    int getLinkmicDisplayType();

    ILiveHashTagInfo getLiveHashTagInfo();

    String getLiveHashTagJsonStr();

    String getLivePlatformSource();

    String getLiveReason();

    long getLiveRoomMode();

    String getLiveRoomStampsJson();

    ILiveStatusInfo getLiveStatusInfo();

    boolean getLiveTypeVsLive();

    boolean getLiveTypeVsPremiere();

    String getLog_pb();

    int getMosaicStatusFlex();

    String getMultiStreamData();

    String getMultiStreamDataFromPool();

    String getMultiStreamDefaultQualitySdkKey();

    C06WB getOfficialChannelExtraInfo();

    IOfficialChannelInfo getOfficialChannelInfo();

    long getOfficialChannelUid();

    String getOfficialChannelUidString();

    IImageModel getOperationLabel();

    int getOrientation();

    IRoomOthersData getOthers();

    IBaseUser getOwner();

    String getOwnerUserIdString();

    PSSelectedMessageInfo getPSSelectedMessageInfo();

    IPaidLiveData getPaidLiveData();

    int getPlatform();

    long getPreEnterTime();

    String getPrivateInfo();

    PublicScreenSpeedConfig getPublicScreenSpeedConfig();

    int getPullType();

    int getRedEnvelopeNumber();

    IRelevantRecommendation getRelevantRecommendationFlex();

    IReplayInfo getReplayInfo();

    String getRequestId();

    IRoomAuthStatus getRoomAuthStatus();

    IRoomCart getRoomCart();

    RoomGameData getRoomGameData();

    long getRoomId();

    RoomIMInfo getRoomImInfo();

    RoomInteractData getRoomInteractData();

    IRoomIntroLabel getRoomIntroLabel();

    int getRoomLayout();

    IRoomOthersData getRoomOthers();

    String getRoomRevenueOpenGameAppId();

    List<C0C2R> getRoomStamps();

    RoomStreamDataObject getRoomStreamDataObject();

    int getRoomVisibilityRange();

    IRoomSpecificSceneTypeInfo getSceneTypeInfo();

    int getShareMessageStyle();

    String getShareUrl();

    ShortTermIndicatorConfig getShortTermIndicatorConfig();

    String getSourceType();

    long getStartTimeFlex();

    IRoomStats getStats();

    int getStatus();

    List<String> getStrategyFeatWhitelist();

    long getStreamCloseTime();

    long getStreamId();

    LiveMode getStreamType();

    IBaseStreamUrl getStreamUrl();

    IBaseStreamUrlExtra getStreamUrlExtra();

    IStreamUrlExtra getStreamUrlExtraSafely();

    IStreamUrlExtra getStreamUrlExtraSafelyFlex();

    String getTitle();

    ILiveToolbarData getToolbarData();

    ILiveNearbyTVInfo getTvInfo();

    int getUserCount();

    int getVRType();

    String getVid();

    String getVideoFeedTag();

    RoomViewStats getViewStats();

    IVoiceLiveTheme getVoiceLiveTheme();

    boolean hasCommerceGoods();

    boolean hasValidImInfo();

    void init();

    boolean isCompoundScene();

    /* synthetic */ boolean isD3Room();

    String isEcomCart();

    boolean isEnableChat(boolean z);

    boolean isFromRecommendCard();

    boolean isGameCPRoom();

    int isGameRoom();

    boolean isGuestAnchor(String str);

    /* synthetic */ boolean isKoiRoom();

    boolean isLifeLocal();

    boolean isLiveTypeAudio();

    boolean isLiveTypeSandbox();

    /* synthetic */ boolean isMatchRoom();

    @Override // X.InterfaceC1593910rTG
    /* synthetic */ boolean isMediaRoom();

    /* synthetic */ boolean isMergeFirstShow();

    @Override // X.InterfaceC1593910rTG
    /* synthetic */ boolean isMergeVSRoom();

    boolean isOfficialChannelRoom();

    boolean isOfficialType();

    boolean isPaidRoom();

    boolean isPaidSubscribeRoom();

    boolean isPullUrlValid();

    boolean isReplay();

    boolean isScreenshot();

    boolean isSofaRoom();

    /* synthetic */ boolean isStar();

    boolean isSupportCamera();

    boolean isTemplateEnable();

    boolean isThirdParty();

    boolean isThirdPartyFlex();

    boolean isUnionLiveInfoNotNull();

    boolean isUnionLiveRoom();

    boolean isVideoCameraVersion();

    boolean isVipRoom();

    boolean isVrRoom();

    boolean isVsLive();

    /* synthetic */ boolean isVsRoom();

    boolean isWithLinkMic();

    boolean replay();

    void setAnchorTabLabel(AnchorTabLabel anchorTabLabel);

    void setAnchorTabType(int i);

    void setBaseOwner(IBaseUser iBaseUser);

    void setBaseStreamUrl(IBaseStreamUrl iBaseStreamUrl);

    void setBasisRoomData(IRoomBasisData iRoomBasisData);

    void setEnterLogId(String str);

    void setId(long j);

    void setIdStr(String str);

    void setIntroduction(String str);

    void setLinkInitResult(ILinkInitResult iLinkInitResult);

    void setLiveRoomStampsInfo(List<C0C2R> list);

    void setLiveRoomStampsJson(String str);

    void setLog_pb(String str);

    void setOwner(IBaseUser iBaseUser);

    void setPullType(int i);

    void setRequestId(String str);

    void setRoomStreamDataObject(RoomStreamDataObject roomStreamDataObject);

    void setShortTitle(String str);

    void setStatus(int i);

    void setStreamId(long j);

    void setTitle(String str);

    void setVoiceLiveTheme(IVoiceLiveTheme iVoiceLiveTheme);

    /* renamed from: com.bytedance.android.livesdkapi.depend.model.live.IRoom$-CC, reason: invalid class name */
    /* loaded from: classes34.dex */
    public final /* synthetic */ class CC {
        public static boolean isValid(IRoom iRoom) {
            if (iRoom != null && iRoom.getId() > 0 && iRoom.getOwner() != null) {
                return true;
            }
            return false;
        }

        public static String $default$getCoverUrl(IRoom iRoom) {
            IImageModel cover = iRoom.getCover();
            if (cover != null && cover.getUrls() != null && cover.getUrls().size() > 0 && cover.getUrls().get(0) != null) {
                return cover.getUrls().get(0);
            }
            return "";
        }
    }
}
