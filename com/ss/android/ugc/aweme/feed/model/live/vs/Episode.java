package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public class Episode implements Serializable, Parcelable {
    public static final Parcelable.Creator<Episode> CREATOR = new C445510HSg(Episode.class);

    @SerializedName("background")
    public LiveImageModel background;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("cover_vertical")
    public LiveImageModel coverVertical;

    @SerializedName("current_period")
    public String currentPeriod;

    @SerializedName("episode_basic_info")
    public EpisodeBasicInfo episodeBasicInfo;

    @SerializedName("stats")
    public EpisodeStats episodeTopRightStats;

    @SerializedName("play_control")
    public EpisodePremierePlay firstShowPlayControl;

    @SerializedName("start_hl_first")
    public boolean highLightFirst;

    @SerializedName("highlights")
    public List<EpisodeHighLight> highlights;

    @SerializedName("episode_id")
    public long id;

    @SerializedName("episode_id_str")
    public String idStr;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("latest_period")
    public long latestPeriod;

    @SerializedName("owner")
    public LiveUser liveUser;

    @SerializedName("mod")
    public EpisodeMod mod;

    @SerializedName(alternate = {"episode_type"}, value = "episode_mod")
    public EpisodeMod mode;

    @SerializedName("operation_place_text_list")
    public List<String> operationLabels;

    @Expose(deserialize = false, serialize = false)
    public transient User owner;

    @SerializedName("owner_user_id")
    public long ownerUserId;

    @SerializedName("paid_info")
    public EpisodePaidInfo paidInfo;
    public String preloadResolutionName;

    @SerializedName("preview_background")
    public LiveImageModel previewBackground;

    @SerializedName("preview_bottom")
    public EpisodePreviewBottom previewBottom;

    @SerializedName("preview_image")
    public EpisodePreviewImage previewImage;
    public VSCameraInfo priorityCameraInfo;

    @SerializedName("relation_place_text")
    public String relationLabel;

    @SerializedName("paid_live")
    public ReplayPaidInfo replayPaidInfo;

    @Expose(deserialize = false, serialize = false)
    public transient LiveRoomStruct room;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("season_id")
    public String seasonId;

    @SerializedName("season_watch_info")
    public WatchInfo seasonWatchInfo;

    @SerializedName("show_name")
    public String showName;

    @SerializedName("start_hl")
    public EpisodeStartHighLight startHighLight;

    @SerializedName("statistics")
    public EpisodeStatistics statistics;

    @SerializedName("style")
    public int style;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_statistics")
    public EpisodeUserStatistics userStatistics;

    @SerializedName("video_info")
    public EpisodeVideo video;

    @SerializedName("vs_watermark")
    public VSWatermark vsWatermark;

    @SerializedName("watch_info")
    public WatchInfo watchInfo;

    @SerializedName("watch_period")
    public long watchPeriod;

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mode, i);
        parcel.writeString(this.showName);
        parcel.writeString(this.currentPeriod);
        parcel.writeLong(this.watchPeriod);
        parcel.writeLong(this.latestPeriod);
        parcel.writeParcelable(this.paidInfo, i);
        parcel.writeParcelable(this.replayPaidInfo, i);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.watchInfo, i);
        parcel.writeLong(this.id);
        parcel.writeString(this.idStr);
        parcel.writeString(this.itemId);
        parcel.writeString(this.relationLabel);
        parcel.writeStringList(this.operationLabels);
        parcel.writeString(this.seasonId);
        parcel.writeParcelable(this.liveUser, i);
        parcel.writeLong(this.ownerUserId);
        parcel.writeParcelable(this.background, i);
        parcel.writeParcelable(this.previewBackground, i);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.coverVertical, i);
        parcel.writeParcelable(this.video, i);
        parcel.writeTypedList(this.highlights);
        parcel.writeParcelable(this.startHighLight, i);
        parcel.writeByte(this.highLightFirst ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.statistics, i);
        parcel.writeParcelable(this.firstShowPlayControl, i);
        parcel.writeLong(this.roomId);
        parcel.writeParcelable(this.userStatistics, i);
        parcel.writeInt(this.style);
        parcel.writeParcelable(this.previewImage, i);
        parcel.writeString(this.preloadResolutionName);
        parcel.writeParcelable(this.previewBottom, i);
        parcel.writeParcelable(this.vsWatermark, i);
        parcel.writeParcelable(this.mod, i);
        parcel.writeParcelable(this.episodeBasicInfo, i);
        parcel.writeParcelable(this.seasonWatchInfo, i);
        parcel.writeParcelable(this.priorityCameraInfo, i);
        parcel.writeParcelable(this.episodeTopRightStats, i);
    }

    public String getPreloadResolutionName() {
        return this.preloadResolutionName;
    }

    public Episode() {
        this.highLightFirst = true;
    }

    public boolean isValid() {
        LiveUser liveUser;
        if (this.id > 0 && (liveUser = this.liveUser) != null && liveUser.id > 0 && !TextUtils.isEmpty(liveUser.getSecUid())) {
            return true;
        }
        return false;
    }

    public User getOwner() {
        boolean z;
        User user = this.owner;
        if (user != null) {
            return user;
        }
        if (this.liveUser != null) {
            User user2 = new User();
            this.owner = user2;
            user2.setUid(String.valueOf(this.liveUser.id));
            this.owner.setSecUid(this.liveUser.secUid);
            this.owner.setShortId(String.valueOf(this.liveUser.shortId));
            this.owner.setNickname(this.liveUser.nickname);
            this.owner.setAvatarLarger(this.liveUser.avatarLarge);
            this.owner.setAvatarMedium(this.liveUser.avatarMedium);
            this.owner.setAvatarThumb(this.liveUser.avatarThumb);
            User user3 = this.owner;
            if (this.liveUser.secret == 1) {
                z = true;
            } else {
                z = false;
            }
            user3.setSecret(z);
            this.owner.setUniqueId(this.liveUser.uniqueId);
            FollowInfo followInfo = this.liveUser.followInfo;
            if (followInfo != null) {
                this.owner.setFollowStatus((int) followInfo.followStatus);
            }
        }
        return this.owner;
    }

    public void setOwner(User user) {
        this.owner = user;
    }

    public void setPreloadResolutionName(String str) {
        this.preloadResolutionName = str;
    }

    public Episode(Parcel parcel) {
        this.highLightFirst = true;
        this.mode = (EpisodeMod) parcel.readParcelable(EpisodeMod.class.getClassLoader());
        this.showName = parcel.readString();
        this.currentPeriod = parcel.readString();
        this.watchPeriod = parcel.readLong();
        this.latestPeriod = parcel.readLong();
        this.paidInfo = (EpisodePaidInfo) parcel.readParcelable(EpisodePaidInfo.class.getClassLoader());
        this.replayPaidInfo = (ReplayPaidInfo) parcel.readParcelable(ReplayPaidInfo.class.getClassLoader());
        this.title = parcel.readString();
        this.watchInfo = (WatchInfo) parcel.readParcelable(WatchInfo.class.getClassLoader());
        this.id = parcel.readLong();
        this.idStr = parcel.readString();
        this.itemId = parcel.readString();
        this.relationLabel = parcel.readString();
        this.operationLabels = parcel.createStringArrayList();
        this.seasonId = parcel.readString();
        this.liveUser = (LiveUser) parcel.readParcelable(LiveUser.class.getClassLoader());
        this.ownerUserId = parcel.readLong();
        this.background = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.previewBackground = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverVertical = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.video = (EpisodeVideo) parcel.readParcelable(EpisodeVideo.class.getClassLoader());
        this.highlights = parcel.createTypedArrayList(EpisodeHighLight.CREATOR);
        this.startHighLight = (EpisodeStartHighLight) parcel.readParcelable(EpisodeStartHighLight.class.getClassLoader());
        this.highLightFirst = parcel.readByte() != 0;
        this.statistics = (EpisodeStatistics) parcel.readParcelable(EpisodeStatistics.class.getClassLoader());
        this.firstShowPlayControl = (EpisodePremierePlay) parcel.readParcelable(EpisodePremierePlay.class.getClassLoader());
        this.roomId = parcel.readLong();
        this.userStatistics = (EpisodeUserStatistics) parcel.readParcelable(EpisodeUserStatistics.class.getClassLoader());
        this.style = parcel.readInt();
        this.previewImage = (EpisodePreviewImage) parcel.readParcelable(EpisodePreviewImage.class.getClassLoader());
        this.preloadResolutionName = parcel.readString();
        this.previewBottom = (EpisodePreviewBottom) parcel.readParcelable(EpisodePreviewBottom.class.getClassLoader());
        this.vsWatermark = (VSWatermark) parcel.readParcelable(VSWatermark.class.getClassLoader());
        this.mod = (EpisodeMod) parcel.readParcelable(EpisodeMod.class.getClassLoader());
        this.episodeBasicInfo = (EpisodeBasicInfo) parcel.readParcelable(EpisodeBasicInfo.class.getClassLoader());
        this.seasonWatchInfo = (WatchInfo) parcel.readParcelable(WatchInfo.class.getClassLoader());
        this.priorityCameraInfo = (VSCameraInfo) parcel.readParcelable(VSCameraInfo.class.getClassLoader());
        this.episodeTopRightStats = (EpisodeStats) parcel.readParcelable(EpisodeStats.class.getClassLoader());
    }
}
