package com.ss.android.ugc.aweme.feed.model.live;

import X.C09E0;
import X.C445510HSg;
import X.InterfaceC1331780keT;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.TVStationRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeMod;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes51.dex */
public class NewLiveRoomStruct extends ModelChecker implements InterfaceC1331780keT, Serializable {
    public static final Parcelable.Creator<NewLiveRoomStruct> CREATOR = new C445510HSg(NewLiveRoomStruct.class);

    @SerializedName("acquaintance_status")
    public long acquaintanceStatus;

    @SerializedName("AnchorABMap")
    public Map<String, String> anchorAbMap;

    @SerializedName("assist_label")
    public LabelInfo assistLabel;

    @SerializedName("auto_cover")
    public long autoCover;

    @SerializedName("background")
    public LiveImageModel background;
    public Challenge challenge;

    @SerializedName("challenge_info")
    public String challengeInfo;

    @SerializedName("client_version")
    public String clientVersion;

    @SerializedName("content_label")
    public LiveImageModel contentLabel;

    @SerializedName("content_tag")
    public String contentTag;

    @SerializedName("dynamic_label")
    public LabelInfo dynamicLabel;

    @SerializedName("episode_extra")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public NewEpisodeStruct episodeExtra;
    public String errorMsg;

    @SerializedName("game_cp")
    public GameCPData gameCPData;

    @SerializedName("group_id")
    public long groupId;

    @SerializedName("has_commerce_goods")
    public boolean hasCommerceGoods;

    @SerializedName(alternate = {"id"}, value = "room_id")
    public long id;

    @SerializedName("is_official_channel_room")
    public boolean isOfficialChannelRoom;

    @SerializedName("live_type_official")
    public boolean isOfficialType;

    @SerializedName("live_type_screenshot")
    public boolean isScreenshot;

    @SerializedName("live_type_third_party")
    public boolean isThirdParty;

    @SerializedName("layout")
    public long layout;

    @SerializedName("linkmic_layout")
    public long linkMicLayout;

    @SerializedName("linker_detail")
    public LinkerDetail linkerDetail;

    @SerializedName("linker_map")
    public Map<String, Long> linkerMap;

    @SerializedName("linker_users")
    public LinkerUsers linkerUsers;

    @SerializedName("linkmic_display_type")
    public int linkmicDisplayType;

    @SerializedName("item_explicit_info")
    public String liveRecommendInfo;

    @SerializedName("live_room_mode")
    public long liveRoomMode;

    @SerializedName("live_status_info")
    public LiveStatusInfo liveStatusInfo;

    @SerializedName("live_type_audio")
    public boolean liveTypeAudio;

    @SerializedName("live_type_vs_live")
    public boolean liveTypeVsLive;

    @SerializedName("live_type_vs_premiere")
    public boolean liveTypeVsPremiere;

    @SerializedName("luckymoney_num")
    public int luckymoneyNum;

    @SerializedName("appearance")
    public Appearance mAppearance;
    public String mRequestId;
    public long mUserFrom;
    public String message;

    @SerializedName("operation_label")
    public LiveImageModel operationLabel;

    @SerializedName("owner")
    public LiveUser owner;

    @SerializedName("owner_user_id")
    public long ownerUserId;

    @SerializedName("paid_live_data")
    public PaidLiveData paidLiveData;

    @SerializedName("os_type")
    public int platform;

    @SerializedName("pre_enter_time")
    public long preEnterTime;

    @SerializedName("preview_expose")
    public PreviewExposeData previewExposeData;

    @SerializedName("private_info")
    public String privateInfo;
    public String prompts;

    @SerializedName("relevant_recommendation")
    public RelevantRecommendation relevantRecommendation;

    @SerializedName(alternate = {"cover"}, value = "room_cover")
    public UrlModel roomCover;

    @SerializedName("room_layout")
    public int roomLayout;

    @SerializedName("stats")
    public IRoomStats roomStas;
    public int roomType;

    @SerializedName("scene_info_type")
    public SceneInfoType sceneInfoType;

    @SerializedName("scene_type_info")
    public RoomSpecificSceneTypeInfo sceneTypeInfo;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("status")
    public int status;
    public int status_code;
    public String status_msg;

    @SerializedName("stream_url")
    public LiveStreamUrl stream_url;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("tv")
    public TVStationRoomStruct tvStationRoomStruct;
    public long userId;

    @SerializedName("user_count")
    public int user_count;

    @SerializedName("video_feed_tag")
    public String videoFeedTag;

    @SerializedName("AudioRoomBGImage")
    public VoiceLiveTheme voiceLiveTheme;

    @SerializedName("with_linkmic")
    public boolean withLinkmic;

    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.mUserFrom);
        parcel.writeString(this.mRequestId);
        parcel.writeInt(this.status_code);
        parcel.writeString(this.message);
        parcel.writeString(this.status_msg);
        parcel.writeString(this.prompts);
        parcel.writeLong(this.userId);
        parcel.writeInt(this.roomType);
        parcel.writeLong(this.id);
        parcel.writeInt(this.status);
        parcel.writeParcelable(this.owner, i);
        parcel.writeString(this.title);
        parcel.writeInt(this.user_count);
        parcel.writeParcelable(this.roomCover, i);
        parcel.writeByte(this.liveTypeAudio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isThirdParty ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isScreenshot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOfficialType ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.liveTypeVsLive ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.liveTypeVsPremiere ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.ownerUserId);
        parcel.writeString(this.videoFeedTag);
        parcel.writeByte(this.withLinkmic ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.stream_url, i);
        parcel.writeString(this.liveRecommendInfo);
        parcel.writeString(this.clientVersion);
        parcel.writeInt(this.platform);
        parcel.writeInt(this.roomLayout);
        parcel.writeLong(this.layout);
        parcel.writeString(this.privateInfo);
        parcel.writeParcelable(this.tvStationRoomStruct, i);
        parcel.writeString(this.challengeInfo);
        parcel.writeParcelable(this.contentLabel, i);
        parcel.writeParcelable(this.operationLabel, i);
        parcel.writeString(this.contentTag);
        parcel.writeLong(this.linkMicLayout);
        parcel.writeLong(this.autoCover);
        parcel.writeLong(this.preEnterTime);
        parcel.writeInt(this.luckymoneyNum);
        parcel.writeParcelable(this.linkerUsers, i);
        parcel.writeParcelable(this.voiceLiveTheme, i);
        parcel.writeParcelable(this.background, i);
        parcel.writeInt(this.linkmicDisplayType);
        parcel.writeByte(this.isOfficialChannelRoom ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.linkerMap);
        parcel.writeParcelable(this.episodeExtra, i);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.liveRoomMode);
        parcel.writeMap(this.anchorAbMap);
        parcel.writeLong(this.acquaintanceStatus);
        parcel.writeParcelable(this.assistLabel, i);
        parcel.writeParcelable(this.dynamicLabel, i);
        parcel.writeParcelable(this.previewExposeData, i);
        parcel.writeParcelable(this.mAppearance, i);
        parcel.writeParcelable(this.liveStatusInfo, i);
        parcel.writeParcelable(this.paidLiveData, i);
        parcel.writeParcelable(this.relevantRecommendation, i);
        parcel.writeByte(this.hasCommerceGoods ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.sceneInfoType, i);
        parcel.writeParcelable(this.linkerDetail, i);
        parcel.writeParcelable(this.gameCPData, i);
        parcel.writeParcelable(this.sceneTypeInfo, i);
        parcel.writeParcelable(this.challenge, i);
        parcel.writeString(this.errorMsg);
        parcel.writeLong(this.groupId);
    }

    public String getChallengeInfo() {
        return this.challengeInfo;
    }

    public LiveImageModel getContentLabel() {
        return this.contentLabel;
    }

    public String getContentTag() {
        return this.contentTag;
    }

    public int getLuckymoneyNum() {
        return this.luckymoneyNum;
    }

    public LiveImageModel getOperationLabel() {
        return this.operationLabel;
    }

    public String getPrivateInfo() {
        return this.privateInfo;
    }

    public RelevantRecommendation getRelevantRecommendation() {
        return this.relevantRecommendation;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.mRequestId;
    }

    public RoomSpecificSceneTypeInfo getSceneTypeInfo() {
        return this.sceneTypeInfo;
    }

    public LiveStreamUrl getStreamUrl() {
        return this.stream_url;
    }

    public long getUserFrom() {
        return this.mUserFrom;
    }

    public boolean isHasCommerceGoods() {
        return this.hasCommerceGoods;
    }

    public NewLiveRoomStruct() {
        this.roomType = 3;
    }

    public boolean getAutoCover() {
        if (this.autoCover == 1) {
            return true;
        }
        return false;
    }

    public LiveStreamUrlExtra getStreamUrlExtra() {
        LiveStreamUrl liveStreamUrl = this.stream_url;
        if (liveStreamUrl == null) {
            return null;
        }
        return liveStreamUrl.getExtra();
    }

    public LiveStreamUrlExtra getStreamUrlExtraSafely() {
        LiveStreamUrlExtra streamUrlExtra = getStreamUrlExtra();
        if (streamUrlExtra == null) {
            return new LiveStreamUrlExtra();
        }
        return streamUrlExtra;
    }

    public boolean isFinish() {
        if (this.status == 4) {
            return true;
        }
        return false;
    }

    public boolean isPullUrlValid() {
        LiveStreamUrl liveStreamUrl = this.stream_url;
        if (liveStreamUrl != null && !TextUtils.isEmpty(liveStreamUrl.rtmp_pull_url)) {
            return true;
        }
        return false;
    }

    public String getSdkParams() {
        LiveStreamUrl liveStreamUrl = this.stream_url;
        if (liveStreamUrl == null) {
            return null;
        }
        return getSdkParams(liveStreamUrl.defaultQualityName);
    }

    public void init() {
        LiveStreamUrl liveStreamUrl = this.stream_url;
        if (liveStreamUrl != null) {
            liveStreamUrl.validatePullUrl();
            if (this.stream_url.getLiveCoreSDKData() != null) {
                this.stream_url.validateMultiPullData();
            }
        }
    }

    public boolean isMergeVSRoom() {
        EpisodeMod episodeMod;
        NewEpisodeStruct newEpisodeStruct = this.episodeExtra;
        if (newEpisodeStruct != null && (episodeMod = newEpisodeStruct.mod) != null) {
            int i = episodeMod.stage;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public Challenge getChallenge() {
        try {
            if (this.challenge == null) {
                this.challenge = (Challenge) C09E0.LIZ().fromJson(this.challengeInfo, Challenge.class);
            }
            return this.challenge;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.new82", "gcha4", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public String getMultiStreamData() {
        LiveStreamUrl liveStreamUrl = this.stream_url;
        if (liveStreamUrl != null && liveStreamUrl.getLiveCoreSDKData() != null && this.stream_url.getLiveCoreSDKData().getPullData() != null) {
            return this.stream_url.getLiveCoreSDKData().getPullData().getStreamData();
        }
        return null;
    }

    public String getMultiStreamDefaultQualitySdkKey() {
        LiveStreamUrl liveStreamUrl = this.stream_url;
        if (liveStreamUrl != null && liveStreamUrl.getLiveCoreSDKData() != null && this.stream_url.getLiveCoreSDKData().getDefaultQuality() != null) {
            return this.stream_url.getLiveCoreSDKData().getDefaultQuality().sdkKey;
        }
        return null;
    }

    public LiveRoomStruct roomStructConstructor() {
        NewVSCameraInfo newVSCameraInfo;
        boolean z;
        LiveRoomStruct liveRoomStruct = new LiveRoomStruct();
        StreamUrlStruct streamUrlStruct = new StreamUrlStruct();
        LiveStreamUrl liveStreamUrl = this.stream_url;
        if (liveStreamUrl != null) {
            streamUrlStruct.liveCoreSDKData = liveStreamUrl.liveCoreSDKData;
            streamUrlStruct.liveStreamUrlExtra = getStreamUrlExtraSafely();
            LiveStreamUrl liveStreamUrl2 = this.stream_url;
            streamUrlStruct.mCandidateResolutionList = liveStreamUrl2.candidateResolution;
            streamUrlStruct.mDefaultResolution = liveStreamUrl2.defaultResolution;
            streamUrlStruct.mFlvPullUrlMap = liveStreamUrl2.flvPullUrl;
            streamUrlStruct.provider = liveStreamUrl2.provider;
            streamUrlStruct.rtmp_pull_url = liveStreamUrl2.rtmp_pull_url;
            streamUrlStruct.rtmp_push_url = liveStreamUrl2.rtmp_push_url;
            streamUrlStruct.sid = liveStreamUrl2.id;
            streamUrlStruct.sdkParams = getSdkParams();
            LiveStreamUrl liveStreamUrl3 = this.stream_url;
            streamUrlStruct.streamOrientation = liveStreamUrl3.streamOrientation;
            streamUrlStruct.play = liveStreamUrl3.play;
            streamUrlStruct.pullDatas = liveStreamUrl3.pullDatas;
        }
        User user = new User();
        LiveUser liveUser = this.owner;
        if (liveUser != null) {
            user.setUid(String.valueOf(liveUser.id));
            user.setSecUid(this.owner.secUid);
            user.setGender(this.owner.gender);
            user.setShortId(String.valueOf(this.owner.shortId));
            user.setNickname(this.owner.nickname);
            user.setAvatarLarger(this.owner.avatarLarger);
            user.setAvatarMedium(this.owner.avatarMedium);
            user.setAvatarThumb(this.owner.avatarThumb);
            if (this.owner.secret == 1) {
                z = true;
            } else {
                z = false;
            }
            user.setSecret(z);
            FollowInfo followInfo = this.owner.followInfo;
            if (followInfo != null) {
                user.setFollowStatus((int) followInfo.followStatus);
            }
            user.setUniqueId(this.owner.uniqueId);
            LiveUser liveUser2 = this.owner;
            user.mAuthenticationInfo = liveUser2.mAuthenticationInfo;
            user.setRemarkName(liveUser2.remarkName);
        }
        IRoomStats iRoomStats = this.roomStas;
        if (iRoomStats != null) {
            liveRoomStruct.mRoomStats = iRoomStats;
            liveRoomStruct.total_user = iRoomStats.getTotalUser();
        }
        liveRoomStruct.id = this.id;
        liveRoomStruct.status = this.status;
        liveRoomStruct.owner = user;
        liveRoomStruct.title = this.title;
        liveRoomStruct.user_count = this.user_count;
        liveRoomStruct.roomCover = this.roomCover;
        liveRoomStruct.liveTypeAudio = this.liveTypeAudio;
        liveRoomStruct.isThirdParty = this.isThirdParty;
        liveRoomStruct.isScreenshot = this.isScreenshot;
        liveRoomStruct.isOfficialType = this.isOfficialType;
        liveRoomStruct.liveTypeVsLive = Boolean.valueOf(this.liveTypeVsLive);
        liveRoomStruct.liveTypeVsPremiere = Boolean.valueOf(this.liveTypeVsPremiere);
        liveRoomStruct.ownerUserId = this.ownerUserId;
        liveRoomStruct.videoFeedTag = this.videoFeedTag;
        liveRoomStruct.withLinkmic = this.withLinkmic;
        liveRoomStruct.stream_url = streamUrlStruct;
        liveRoomStruct.clientVersion = this.clientVersion;
        liveRoomStruct.platform = this.platform;
        liveRoomStruct.tvStationRoomStruct = this.tvStationRoomStruct;
        liveRoomStruct.challengeInfo = this.challengeInfo;
        liveRoomStruct.roomLayout = this.roomLayout;
        liveRoomStruct.contentLabel = this.contentLabel;
        liveRoomStruct.operationLabel = this.operationLabel;
        liveRoomStruct.contentTag = this.contentTag;
        liveRoomStruct.linkMicLayout = this.linkMicLayout;
        liveRoomStruct.autoCover = this.autoCover;
        liveRoomStruct.preEnterTime = this.preEnterTime;
        liveRoomStruct.luckymoneyNum = this.luckymoneyNum;
        liveRoomStruct.linkmicDisplayType = this.linkmicDisplayType;
        liveRoomStruct.linkerUsers = this.linkerUsers;
        liveRoomStruct.voiceLiveTheme = this.voiceLiveTheme;
        liveRoomStruct.background = this.background;
        liveRoomStruct.isOfficialChannelRoom = this.isOfficialChannelRoom;
        liveRoomStruct.linkerMap = this.linkerMap;
        liveRoomStruct.liveRecommendInfo = this.liveRecommendInfo;
        NewEpisodeStruct newEpisodeStruct = this.episodeExtra;
        liveRoomStruct.episodeExtra = newEpisodeStruct;
        if (newEpisodeStruct != null && (newVSCameraInfo = newEpisodeStruct.newPriorityCameraInfo) != null) {
            newEpisodeStruct.priorityCameraInfo = newVSCameraInfo.convertToVSCameraInfo();
        }
        liveRoomStruct.start_time = this.startTime;
        liveRoomStruct.liveRoomMode = this.liveRoomMode;
        liveRoomStruct.acquaintanceStatus = this.acquaintanceStatus;
        liveRoomStruct.anchorAbMap = this.anchorAbMap;
        liveRoomStruct.assistLabel = this.assistLabel;
        liveRoomStruct.dynamicLabel = this.dynamicLabel;
        liveRoomStruct.liveStatusInfo = this.liveStatusInfo;
        liveRoomStruct.previewExposeData = this.previewExposeData;
        liveRoomStruct.paidLiveData = this.paidLiveData;
        liveRoomStruct.mAppearance = this.mAppearance;
        liveRoomStruct.relevantRecommendation = this.relevantRecommendation;
        liveRoomStruct.hasCommerceGoods = this.hasCommerceGoods;
        liveRoomStruct.linkerDetail = this.linkerDetail;
        liveRoomStruct.layout = this.layout;
        liveRoomStruct.privateInfo = this.privateInfo;
        liveRoomStruct.gameCPData = this.gameCPData;
        liveRoomStruct.sceneTypeInfo = this.sceneTypeInfo;
        return liveRoomStruct;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewLiveRoomStruct{mUserFrom=");
        sb.append(this.mUserFrom);
        sb.append(", mRequestId='");
        sb.append(this.mRequestId);
        sb.append('\'');
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(", message='");
        sb.append(this.message);
        sb.append('\'');
        sb.append(", status_msg='");
        sb.append(this.status_msg);
        sb.append('\'');
        sb.append(", prompts='");
        sb.append(this.prompts);
        sb.append('\'');
        sb.append(", userId=");
        sb.append(this.userId);
        sb.append(", roomType=");
        sb.append(this.roomType);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", owner=");
        sb.append(this.owner);
        sb.append(", title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", user_count=");
        sb.append(this.user_count);
        sb.append(", roomCover=");
        sb.append(this.roomCover);
        sb.append(", liveTypeAudio=");
        sb.append(this.liveTypeAudio);
        sb.append(", isThirdParty=");
        sb.append(this.isThirdParty);
        sb.append(", isScreenshot=");
        sb.append(this.isScreenshot);
        sb.append(", isOfficialType=");
        sb.append(this.isOfficialType);
        sb.append(", liveTypeVsLive=");
        sb.append(this.liveTypeVsLive);
        sb.append(", liveTypeVsPremiere=");
        sb.append(this.liveTypeVsPremiere);
        sb.append(", ownerUserId=");
        sb.append(this.ownerUserId);
        sb.append(", videoFeedTag='");
        sb.append(this.videoFeedTag);
        sb.append('\'');
        sb.append(", withLinkmic=");
        sb.append(this.withLinkmic);
        sb.append(", stream_url=");
        sb.append(this.stream_url);
        sb.append(", clientVersion='");
        sb.append(this.clientVersion);
        sb.append('\'');
        sb.append(", platform=");
        sb.append(this.platform);
        sb.append(", tvStationRoomStruct=");
        sb.append(this.tvStationRoomStruct);
        sb.append(", errorMsg='");
        sb.append(this.errorMsg);
        sb.append('\'');
        sb.append(", autoCover='");
        sb.append(this.autoCover);
        sb.append('\'');
        sb.append(", preEnterTime='");
        sb.append(this.preEnterTime);
        sb.append('\'');
        sb.append(",luckyMoneyNum='");
        sb.append(this.luckymoneyNum);
        sb.append('\'');
        sb.append(",liveRoomMode='");
        sb.append(this.liveRoomMode);
        sb.append('\'');
        sb.append(",acquaintanceStatus='");
        sb.append(this.acquaintanceStatus);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setChallengeInfo(String str) {
        this.challengeInfo = str;
    }

    public void setContentLabel(LiveImageModel liveImageModel) {
        this.contentLabel = liveImageModel;
    }

    public void setContentTag(String str) {
        this.contentTag = str;
    }

    public void setHasCommerceGoods(boolean z) {
        this.hasCommerceGoods = z;
    }

    public void setLuckymoneyNum(int i) {
        this.luckymoneyNum = i;
    }

    public void setOperationLabel(LiveImageModel liveImageModel) {
        this.operationLabel = liveImageModel;
    }

    public void setRelevantRecommendation(RelevantRecommendation relevantRecommendation) {
        this.relevantRecommendation = relevantRecommendation;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        this.mRequestId = str;
    }

    public void setStreamUrl(LiveStreamUrl liveStreamUrl) {
        this.stream_url = liveStreamUrl;
    }

    public void setUserFrom(long j) {
        this.mUserFrom = j;
    }

    public String getSdkParams(String str) {
        LiveStreamUrl liveStreamUrl = this.stream_url;
        if (liveStreamUrl == null) {
            return null;
        }
        return liveStreamUrl.sdkParamsMap.get(str);
    }

    public static boolean isValid(NewLiveRoomStruct newLiveRoomStruct) {
        if (newLiveRoomStruct != null && newLiveRoomStruct.id > 0 && newLiveRoomStruct.owner != null) {
            return true;
        }
        return false;
    }

    public NewLiveRoomStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        super(parcel);
        this.roomType = 3;
        this.mUserFrom = parcel.readLong();
        this.mRequestId = parcel.readString();
        this.status_code = parcel.readInt();
        this.message = parcel.readString();
        this.status_msg = parcel.readString();
        this.prompts = parcel.readString();
        this.userId = parcel.readLong();
        this.roomType = parcel.readInt();
        this.id = parcel.readLong();
        this.status = parcel.readInt();
        this.owner = (LiveUser) parcel.readParcelable(LiveUser.class.getClassLoader());
        this.title = parcel.readString();
        this.user_count = parcel.readInt();
        this.roomCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.liveTypeAudio = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isThirdParty = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isScreenshot = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isOfficialType = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.liveTypeVsLive = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.liveTypeVsPremiere = z6;
        this.ownerUserId = parcel.readLong();
        this.videoFeedTag = parcel.readString();
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.withLinkmic = z7;
        this.stream_url = (LiveStreamUrl) parcel.readParcelable(LiveStreamUrl.class.getClassLoader());
        this.liveRecommendInfo = parcel.readString();
        this.clientVersion = parcel.readString();
        this.platform = parcel.readInt();
        this.roomLayout = parcel.readInt();
        this.layout = parcel.readLong();
        this.privateInfo = parcel.readString();
        this.tvStationRoomStruct = (TVStationRoomStruct) parcel.readParcelable(TVStationRoomStruct.class.getClassLoader());
        this.challengeInfo = parcel.readString();
        this.contentLabel = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.operationLabel = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.contentTag = parcel.readString();
        this.linkMicLayout = parcel.readLong();
        this.autoCover = parcel.readLong();
        this.preEnterTime = parcel.readLong();
        this.luckymoneyNum = parcel.readInt();
        this.linkerUsers = (LinkerUsers) parcel.readParcelable(LinkerUsers.class.getClassLoader());
        this.voiceLiveTheme = (VoiceLiveTheme) parcel.readParcelable(VoiceLiveTheme.class.getClassLoader());
        this.background = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.linkmicDisplayType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.isOfficialChannelRoom = z8;
        this.linkerMap = parcel.readHashMap(NewLiveRoomStruct.class.getClassLoader());
        this.episodeExtra = (NewEpisodeStruct) parcel.readParcelable(NewEpisodeStruct.class.getClassLoader());
        this.startTime = parcel.readLong();
        this.liveRoomMode = parcel.readLong();
        this.anchorAbMap = parcel.readHashMap(NewLiveRoomStruct.class.getClassLoader());
        this.acquaintanceStatus = parcel.readLong();
        this.assistLabel = (LabelInfo) parcel.readParcelable(LabelInfo.class.getClassLoader());
        this.dynamicLabel = (LabelInfo) parcel.readParcelable(LabelInfo.class.getClassLoader());
        this.previewExposeData = (PreviewExposeData) parcel.readParcelable(PreviewExposeData.class.getClassLoader());
        this.mAppearance = (Appearance) parcel.readParcelable(Appearance.class.getClassLoader());
        this.liveStatusInfo = (LiveStatusInfo) parcel.readParcelable(LiveStatusInfo.class.getClassLoader());
        this.paidLiveData = (PaidLiveData) parcel.readParcelable(PaidLiveData.class.getClassLoader());
        this.relevantRecommendation = (RelevantRecommendation) parcel.readParcelable(RelevantRecommendation.class.getClassLoader());
        this.hasCommerceGoods = parcel.readByte() != 0;
        this.sceneInfoType = (SceneInfoType) parcel.readParcelable(SceneInfoType.class.getClassLoader());
        this.linkerDetail = (LinkerDetail) parcel.readParcelable(LinkerDetail.class.getClassLoader());
        this.gameCPData = (GameCPData) parcel.readParcelable(GameCPData.class.getClassLoader());
        this.sceneTypeInfo = (RoomSpecificSceneTypeInfo) parcel.readParcelable(RoomSpecificSceneTypeInfo.class.getClassLoader());
        this.challenge = (Challenge) parcel.readParcelable(Challenge.class.getClassLoader());
        this.errorMsg = parcel.readString();
        this.groupId = parcel.readLong();
    }
}
