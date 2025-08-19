package com.ss.android.ugc.aweme.feed.model.live;

import X.C09E0;
import X.C445510HSg;
import X.InterfaceC1331780keT;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.TVStationRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.LiveCoreSDKData;
import com.ss.android.ugc.aweme.feed.model.live.StreamUrlStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeMod;
import com.ss.android.ugc.aweme.profile.model.AuthenticationInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public class LiveRoomStruct extends ModelChecker implements InterfaceC1331780keT, Serializable {

    @SerializedName("acquaintance_status")
    public long acquaintanceStatus;

    @SerializedName("additional_stream_url")
    public StreamUrlStruct additional_stream_url;

    @SerializedName("AnchorABMap")
    public Map<String, String> anchorAbMap;

    @SerializedName("assist_label")
    public LabelInfo assistLabel;
    public long autoCover;

    @SerializedName("background")
    public LiveImageModel background;
    public Challenge challenge;

    @SerializedName("challenge_info")
    public String challengeInfo;

    @SerializedName("client_version")
    public String clientVersion;

    @SerializedName("coins")
    public int coins;

    @SerializedName("content_label")
    public LiveImageModel contentLabel;

    @SerializedName("content_tag")
    public String contentTag;

    @SerializedName("create_time")
    public long create_time;

    @SerializedName("digg_count")
    public int digg_count;

    @SerializedName("distance")
    public String distance;

    @SerializedName("dynamic_cover")
    public UrlModel dynamicCover;

    @SerializedName("dynamic_label")
    public LabelInfo dynamicLabel;

    @SerializedName("episode_extra")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public Episode episodeExtra;
    public String errorMsg;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("finish_time")
    public long finish_time;
    public int fromInnerPush;

    @SerializedName("game_cp")
    public GameCPData gameCPData;

    @SerializedName("has_commerce_goods")
    public boolean hasCommerceGoods;

    @SerializedName(alternate = {"id"}, value = "room_id")
    public long id;

    @SerializedName("in_sandbox")
    public boolean inSandbox;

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

    @SerializedName("live_total_time")
    public long liveTotalTime;

    @SerializedName("live_type_audio")
    public boolean liveTypeAudio;

    @SerializedName("live_type_linkmic")
    public Boolean liveTypeLinkmic;

    @SerializedName("live_type_normal")
    public Boolean liveTypeNormal;

    @SerializedName("live_type_sandbox")
    public Boolean liveTypeSandbox;

    @SerializedName("live_type_vs_live")
    public Boolean liveTypeVsLive;

    @SerializedName("live_type_vs_premiere")
    public Boolean liveTypeVsPremiere;

    @SerializedName("luckymoney_num")
    public int luckymoneyNum;

    @SerializedName("appearance")
    public Appearance mAppearance;
    public String mRequestId;

    @SerializedName("stats")
    public IRoomStats mRoomStats;
    public long mUserFrom;
    public String message;

    @SerializedName("new_fans_count")
    public int newFansCount;

    @SerializedName("operation_label")
    public LiveImageModel operationLabel;

    @SerializedName("owner")
    public User owner;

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

    @SerializedName("activity")
    public RoomBuilding roomActivity;

    @SerializedName(alternate = {"cover"}, value = "room_cover")
    public UrlModel roomCover;

    @SerializedName("room_layout")
    public int roomLayout;
    public int roomType;

    @SerializedName("room_type_tag")
    public String roomTypeTag;

    @SerializedName("scene_type_info")
    public RoomSpecificSceneTypeInfo sceneTypeInfo;

    @SerializedName("share_info")
    public ShareInfo share_info;

    @SerializedName("start_time")
    public long start_time;

    @SerializedName("status")
    public int status;
    public int status_code;
    public String status_msg;

    @SerializedName("stream_id")
    public long stream_id;

    @SerializedName("stream_url")
    public StreamUrlStruct stream_url;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("total_user")
    public int total_user;

    @SerializedName("total_user_count")
    public int total_user_count;

    @SerializedName("tv_station_room")
    public TVStationRoomStruct tvStationRoomStruct;
    public long userId;

    @SerializedName("user_count")
    public int user_count;

    @SerializedName("video_feed_tag")
    public String videoFeedTag;

    @SerializedName("AudioRoomBGImage")
    public VoiceLiveTheme voiceLiveTheme;

    @SerializedName("webp_cover")
    public UrlModel webpCover;

    @SerializedName("with_linkmic")
    public boolean withLinkmic;
    public static final Parcelable.Creator<LiveRoomStruct> CREATOR = new C445510HSg(LiveRoomStruct.class);
    public static final ProtoAdapter<LiveRoomStruct> ADAPTER = new ProtobufWebcastRoomStructV2Adapter();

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
        parcel.writeLong(this.autoCover);
        parcel.writeLong(this.id);
        parcel.writeInt(this.status);
        parcel.writeParcelable(this.owner, i);
        parcel.writeString(this.title);
        parcel.writeInt(this.user_count);
        parcel.writeLong(this.create_time);
        parcel.writeLong(this.finish_time);
        parcel.writeLong(this.start_time);
        parcel.writeLong(this.stream_id);
        parcel.writeParcelable(this.additional_stream_url, i);
        parcel.writeParcelable(this.share_info, i);
        parcel.writeInt(this.digg_count);
        parcel.writeInt(this.coins);
        parcel.writeByte(this.inSandbox ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.total_user_count);
        parcel.writeParcelable(this.roomActivity, i);
        parcel.writeParcelable(this.roomCover, i);
        parcel.writeString(this.roomTypeTag);
        parcel.writeInt(this.newFansCount);
        parcel.writeByte(this.liveTypeAudio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isThirdParty ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isScreenshot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOfficialType ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.liveTotalTime);
        parcel.writeLong(this.ownerUserId);
        parcel.writeString(this.videoFeedTag);
        parcel.writeByte(this.withLinkmic ? (byte) 1 : (byte) 0);
        parcel.writeString(this.distance);
        parcel.writeParcelable(this.stream_url, i);
        parcel.writeString(this.clientVersion);
        parcel.writeInt(this.platform);
        parcel.writeInt(this.roomLayout);
        parcel.writeLong(this.layout);
        parcel.writeString(this.privateInfo);
        parcel.writeInt(this.total_user);
        parcel.writeParcelable(this.tvStationRoomStruct, i);
        parcel.writeString(this.challengeInfo);
        parcel.writeParcelable(this.contentLabel, i);
        parcel.writeParcelable(this.operationLabel, i);
        parcel.writeString(this.contentTag);
        parcel.writeLong(this.linkMicLayout);
        parcel.writeLong(this.preEnterTime);
        parcel.writeInt(this.luckymoneyNum);
        parcel.writeInt(this.linkmicDisplayType);
        parcel.writeParcelable(this.linkerUsers, i);
        parcel.writeParcelable(this.voiceLiveTheme, i);
        parcel.writeParcelable(this.background, i);
        parcel.writeMap(this.linkerMap);
        parcel.writeMap(this.anchorAbMap);
        parcel.writeLong(this.liveRoomMode);
        parcel.writeLong(this.acquaintanceStatus);
        parcel.writeByte(this.isOfficialChannelRoom ? (byte) 1 : (byte) 0);
        parcel.writeString(this.liveRecommendInfo);
        parcel.writeParcelable(this.assistLabel, i);
        parcel.writeParcelable(this.dynamicLabel, i);
        parcel.writeParcelable(this.previewExposeData, i);
        parcel.writeParcelable(this.mAppearance, i);
        parcel.writeParcelable(this.liveStatusInfo, i);
        parcel.writeParcelable(this.paidLiveData, i);
        parcel.writeParcelable(this.relevantRecommendation, i);
        parcel.writeByte(this.hasCommerceGoods ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.linkerDetail, i);
        parcel.writeParcelable(this.sceneTypeInfo, i);
        parcel.writeParcelable(this.gameCPData, i);
        parcel.writeParcelable(this.challenge, i);
        parcel.writeInt(this.fromInnerPush);
        parcel.writeString(this.errorMsg);
        parcel.writeParcelable(this.dynamicCover, i);
        parcel.writeParcelable(this.webpCover, i);
        parcel.writeString(this.extra);
        if (this.liveTypeNormal == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.liveTypeNormal.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.liveTypeLinkmic == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.liveTypeLinkmic.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.liveTypeSandbox == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.liveTypeSandbox.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.liveTypeVsLive == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.liveTypeVsLive.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.liveTypeVsPremiere == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.liveTypeVsPremiere.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.episodeExtra, i);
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

    public RelevantRecommendation getRelevantRecommendation() {
        return this.relevantRecommendation;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.mRequestId;
    }

    public String getRoomTypeTag() {
        return this.roomTypeTag;
    }

    public RoomSpecificSceneTypeInfo getSceneTypeInfo() {
        return this.sceneTypeInfo;
    }

    public long getUserFrom() {
        return this.mUserFrom;
    }

    public boolean isHasCommerceGoods() {
        return this.hasCommerceGoods;
    }

    public LiveRoomStruct() {
        this.roomType = 3;
    }

    public boolean isMediaRoom() {
        if (this.roomLayout == 1) {
            return true;
        }
        return false;
    }

    public LiveCoreSDKData.Clip getCameraCLip() {
        LiveCoreSDKData.Extension extension = getExtension();
        if (extension != null) {
            return extension.cameraClip;
        }
        return null;
    }

    public LiveCoreSDKData.Clip getGameLip() {
        LiveCoreSDKData.Extension extension = getExtension();
        if (extension != null) {
            return extension.gameClip;
        }
        return null;
    }

    public LiveStreamUrlExtra getStreamUrlExtra() {
        StreamUrlStruct streamUrlStruct = this.stream_url;
        if (streamUrlStruct == null) {
            return null;
        }
        return streamUrlStruct.liveStreamUrlExtra;
    }

    public LiveStreamUrlExtra getStreamUrlExtraSafely() {
        LiveStreamUrlExtra streamUrlExtra = getStreamUrlExtra();
        if (streamUrlExtra == null) {
            return new LiveStreamUrlExtra();
        }
        return streamUrlExtra;
    }

    public boolean isCompoundScene() {
        LiveCoreSDKData.PullData realPullData = getRealPullData(true);
        if (realPullData != null && realPullData.kind == 2) {
            return true;
        }
        return false;
    }

    public boolean isFinish() {
        if (this.status == 4) {
            return true;
        }
        return false;
    }

    public boolean isPullUrlValid() {
        StreamUrlStruct streamUrlStruct = this.stream_url;
        if (streamUrlStruct != null && !TextUtils.isEmpty(streamUrlStruct.rtmp_pull_url)) {
            return true;
        }
        return false;
    }

    public long getAnchorId() {
        User user = this.owner;
        if (user != null && !TextUtils.isEmpty(user.getUid())) {
            return Long.parseLong(this.owner.getUid());
        }
        return 0L;
    }

    public String getDecryptLicence() {
        LiveCoreSDKData liveCoreSDKData;
        StreamUrlStruct streamUrlStruct = this.stream_url;
        if (streamUrlStruct != null && (liveCoreSDKData = streamUrlStruct.liveCoreSDKData) != null && liveCoreSDKData.getPullData() != null) {
            return this.stream_url.liveCoreSDKData.getPullData().decryptLicence;
        }
        return null;
    }

    public String getDecryptUrl() {
        LiveCoreSDKData liveCoreSDKData;
        StreamUrlStruct streamUrlStruct = this.stream_url;
        if (streamUrlStruct != null && (liveCoreSDKData = streamUrlStruct.liveCoreSDKData) != null && liveCoreSDKData.getPullData() != null) {
            return this.stream_url.liveCoreSDKData.getPullData().decryptUrl;
        }
        return null;
    }

    public String getMultiStreamData() {
        LiveCoreSDKData liveCoreSDKData;
        StreamUrlStruct streamUrlStruct = this.stream_url;
        if (streamUrlStruct != null && (liveCoreSDKData = streamUrlStruct.liveCoreSDKData) != null && liveCoreSDKData.getPullData() != null) {
            return this.stream_url.liveCoreSDKData.getPullData().getStreamData();
        }
        return null;
    }

    public String getMultiStreamDefaultQualitySdkKey() {
        LiveCoreSDKData liveCoreSDKData;
        StreamUrlStruct streamUrlStruct = this.stream_url;
        if (streamUrlStruct != null && (liveCoreSDKData = streamUrlStruct.liveCoreSDKData) != null && liveCoreSDKData.getDefaultQuality() != null) {
            return this.stream_url.liveCoreSDKData.getDefaultQuality().sdkKey;
        }
        return null;
    }

    public boolean isMergeVSFirstShow() {
        EpisodeMod episodeMod;
        Episode episode = this.episodeExtra;
        if (episode != null && (episodeMod = episode.mod) != null && episodeMod.stage == 2) {
            return true;
        }
        return false;
    }

    public boolean isMergeVSRoom() {
        EpisodeMod episodeMod;
        Episode episode = this.episodeExtra;
        if (episode != null && (episodeMod = episode.mod) != null) {
            int i = episodeMod.stage;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isVsLive() {
        EpisodeMod episodeMod;
        Episode episode = this.episodeExtra;
        if (episode != null && (episodeMod = episode.mode) != null) {
            int i = episodeMod.stage;
            if (i == 1 || i == 2 || i == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    private LiveCoreSDKData.Extension getExtension() {
        StreamUrlStruct.PlaySetting playSetting;
        String str;
        LiveCoreSDKData.PullData pullData;
        LiveCoreSDKData.Extension extension = null;
        try {
            StreamUrlStruct streamUrlStruct = this.stream_url;
            Map<String, LiveCoreSDKData.PullData> map = streamUrlStruct.pullDatas;
            if (map == null || (playSetting = streamUrlStruct.play) == null || (str = playSetting.vertical) == null || (pullData = map.get(str)) == null) {
                return null;
            }
            extension = pullData.extension;
            return extension;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.l.LiveRoomStruct", "gext5", "java/lang/Throwable", ProfileManager.VERSION);
            return extension;
        }
    }

    public Challenge getChallenge() {
        try {
            Challenge challenge = this.challenge;
            if (challenge == null) {
                LiveChallenge liveChallenge = (LiveChallenge) C09E0.LIZ().fromJson(this.challengeInfo, LiveChallenge.class);
                if (liveChallenge != null) {
                    this.challenge = liveChallenge.LIZ();
                }
                return this.challenge;
            }
            return challenge;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.LiveRoomStruct", "gcha4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public boolean isTcMediaLive() {
        AuthenticationInfo authenticationInfo;
        List<Integer> list;
        User user = this.owner;
        if (user != null && (authenticationInfo = user.mAuthenticationInfo) != null && (list = authenticationInfo.levelList) != null && list.size() == 2) {
            if (list.get(0).intValue() == 1 && list.get(1).intValue() == 2) {
                return true;
            }
            if (list.get(0).intValue() == 1 && list.get(1).intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomStruct{mUserFrom=");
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
        sb.append(", create_time=");
        sb.append(this.create_time);
        sb.append(", finish_time=");
        sb.append(this.finish_time);
        sb.append(", stream_id=");
        sb.append(this.stream_id);
        sb.append(", additional_stream_url=");
        sb.append(this.additional_stream_url);
        sb.append(", share_info=");
        sb.append(this.share_info);
        sb.append(", digg_count=");
        sb.append(this.digg_count);
        sb.append(", coins=");
        sb.append(this.coins);
        sb.append(", inSandbox=");
        sb.append(this.inSandbox);
        sb.append(", total_user_count=");
        sb.append(this.total_user_count);
        sb.append(", roomActivity=");
        sb.append(this.roomActivity);
        sb.append(", roomCover=");
        sb.append(this.roomCover);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", roomTypeTag='");
        sb.append(this.roomTypeTag);
        sb.append('\'');
        sb.append(", newFansCount=");
        sb.append(this.newFansCount);
        sb.append(", liveTypeAudio=");
        sb.append(this.liveTypeAudio);
        sb.append(", isThirdParty=");
        sb.append(this.isThirdParty);
        sb.append(", isScreenshot=");
        sb.append(this.isScreenshot);
        sb.append(", isOfficialType=");
        sb.append(this.isOfficialType);
        sb.append(", liveTotalTime=");
        sb.append(this.liveTotalTime);
        sb.append(", ownerUserId=");
        sb.append(this.ownerUserId);
        sb.append(", videoFeedTag='");
        sb.append(this.videoFeedTag);
        sb.append('\'');
        sb.append(", withLinkmic=");
        sb.append(this.withLinkmic);
        sb.append(", distance='");
        sb.append(this.distance);
        sb.append('\'');
        sb.append(", stream_url=");
        sb.append(this.stream_url);
        sb.append(", clientVersion='");
        sb.append(this.clientVersion);
        sb.append('\'');
        sb.append(", platform=");
        sb.append(this.platform);
        sb.append(", errorMsg='");
        sb.append(this.errorMsg);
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

    public void setUserFrom(long j) {
        this.mUserFrom = j;
    }

    public String getCompoundStreamData(boolean z) {
        LiveCoreSDKData.PullData realPullData = getRealPullData(z);
        if (realPullData == null) {
            return getMultiStreamData();
        }
        return realPullData.streamData;
    }

    public static boolean isValid(LiveRoomStruct liveRoomStruct) {
        if (liveRoomStruct != null && liveRoomStruct.id > 0 && liveRoomStruct.owner != null) {
            return true;
        }
        return false;
    }

    private LiveCoreSDKData.PullData getRealPullData(boolean z) {
        StreamUrlStruct.PlaySetting playSetting;
        String str;
        Map<String, LiveCoreSDKData.PullData> map;
        try {
            StreamUrlStruct streamUrlStruct = this.stream_url;
            if (streamUrlStruct == null || (playSetting = streamUrlStruct.play) == null) {
                return null;
            }
            if (z) {
                str = playSetting.vertical;
            } else {
                str = playSetting.horizontal;
            }
            if (!"main".equals(str) && (map = this.stream_url.pullDatas) != null) {
                return map.get(str);
            }
            return this.stream_url.liveCoreSDKData.pullData;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.LiveRoomStruct", "grea1puld", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public LiveRoomStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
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
        this.autoCover = parcel.readLong();
        this.id = parcel.readLong();
        this.status = parcel.readInt();
        this.owner = (User) parcel.readParcelable(User.class.getClassLoader());
        this.title = parcel.readString();
        this.user_count = parcel.readInt();
        this.create_time = parcel.readLong();
        this.finish_time = parcel.readLong();
        this.start_time = parcel.readLong();
        this.stream_id = parcel.readLong();
        this.additional_stream_url = (StreamUrlStruct) parcel.readParcelable(StreamUrlStruct.class.getClassLoader());
        this.share_info = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        this.digg_count = parcel.readInt();
        this.coins = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.inSandbox = z;
        this.total_user_count = parcel.readInt();
        this.roomActivity = (RoomBuilding) parcel.readParcelable(RoomBuilding.class.getClassLoader());
        this.roomCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.roomTypeTag = parcel.readString();
        this.newFansCount = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.liveTypeAudio = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isThirdParty = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isScreenshot = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isOfficialType = z5;
        this.liveTotalTime = parcel.readLong();
        this.ownerUserId = parcel.readLong();
        this.videoFeedTag = parcel.readString();
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.withLinkmic = z6;
        this.distance = parcel.readString();
        this.stream_url = (StreamUrlStruct) parcel.readParcelable(StreamUrlStruct.class.getClassLoader());
        this.clientVersion = parcel.readString();
        this.platform = parcel.readInt();
        this.roomLayout = parcel.readInt();
        this.layout = parcel.readLong();
        this.privateInfo = parcel.readString();
        this.total_user = parcel.readInt();
        this.tvStationRoomStruct = (TVStationRoomStruct) parcel.readParcelable(TVStationRoomStruct.class.getClassLoader());
        this.challengeInfo = parcel.readString();
        this.contentLabel = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.operationLabel = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.contentTag = parcel.readString();
        this.linkMicLayout = parcel.readLong();
        this.preEnterTime = parcel.readLong();
        this.luckymoneyNum = parcel.readInt();
        this.linkmicDisplayType = parcel.readInt();
        this.linkerUsers = (LinkerUsers) parcel.readParcelable(LinkerUsers.class.getClassLoader());
        this.voiceLiveTheme = (VoiceLiveTheme) parcel.readParcelable(VoiceLiveTheme.class.getClassLoader());
        this.background = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.linkerMap = parcel.readHashMap(LiveRoomStruct.class.getClassLoader());
        this.anchorAbMap = parcel.readHashMap(LiveRoomStruct.class.getClassLoader());
        this.liveRoomMode = parcel.readLong();
        this.acquaintanceStatus = parcel.readLong();
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.isOfficialChannelRoom = z7;
        this.liveRecommendInfo = parcel.readString();
        this.assistLabel = (LabelInfo) parcel.readParcelable(LabelInfo.class.getClassLoader());
        this.dynamicLabel = (LabelInfo) parcel.readParcelable(LabelInfo.class.getClassLoader());
        this.previewExposeData = (PreviewExposeData) parcel.readParcelable(PreviewExposeData.class.getClassLoader());
        this.mAppearance = (Appearance) parcel.readParcelable(Appearance.class.getClassLoader());
        this.liveStatusInfo = (LiveStatusInfo) parcel.readParcelable(LiveStatusInfo.class.getClassLoader());
        this.paidLiveData = (PaidLiveData) parcel.readParcelable(PaidLiveData.class.getClassLoader());
        this.relevantRecommendation = (RelevantRecommendation) parcel.readParcelable(RelevantRecommendation.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.hasCommerceGoods = z8;
        this.linkerDetail = (LinkerDetail) parcel.readParcelable(LinkerDetail.class.getClassLoader());
        this.sceneTypeInfo = (RoomSpecificSceneTypeInfo) parcel.readParcelable(RoomSpecificSceneTypeInfo.class.getClassLoader());
        this.gameCPData = (GameCPData) parcel.readParcelable(GameCPData.class.getClassLoader());
        this.challenge = (Challenge) parcel.readParcelable(Challenge.class.getClassLoader());
        this.fromInnerPush = parcel.readInt();
        this.errorMsg = parcel.readString();
        this.dynamicCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.webpCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.extra = parcel.readString();
        if (parcel.readByte() == 0) {
            this.liveTypeNormal = null;
        } else {
            if (parcel.readByte() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.liveTypeNormal = Boolean.valueOf(z9);
        }
        if (parcel.readByte() == 0) {
            this.liveTypeLinkmic = null;
        } else {
            if (parcel.readByte() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.liveTypeLinkmic = Boolean.valueOf(z10);
        }
        if (parcel.readByte() == 0) {
            this.liveTypeSandbox = null;
        } else {
            if (parcel.readByte() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.liveTypeSandbox = Boolean.valueOf(z11);
        }
        if (parcel.readByte() == 0) {
            this.liveTypeVsLive = null;
        } else {
            if (parcel.readByte() != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.liveTypeVsLive = Boolean.valueOf(z12);
        }
        if (parcel.readByte() == 0) {
            this.liveTypeVsPremiere = null;
        } else {
            this.liveTypeVsPremiere = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.episodeExtra = (Episode) parcel.readParcelable(Episode.class.getClassLoader());
    }
}
