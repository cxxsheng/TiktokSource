package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import X.C1848080y5D;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareVsLiveContent extends ShareLiveContent {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("episode_group_id")
    public Long episodeGroupId;

    @SerializedName("episode_preview_text")
    public String episodePreviewText;

    @SerializedName("episode_season_id")
    public Long episodeSeasonId;

    @SerializedName("episode_update_status")
    public Integer episodeUpdateStatus;

    @SerializedName("is_merge_vs")
    public boolean isMergeVS;

    @SerializedName("replay_id")
    public String replayId;

    @SerializedName("room_episode_period")
    public String roomEpisode;

    @SerializedName("room_episode_id")
    public Long roomEpisodeId;

    @SerializedName("room_record_subtype")
    public Integer roomRecordSubtype;

    @SerializedName("room_record_type")
    public Integer roomRecordType;

    @SerializedName("room_stage_type")
    public Integer roomStageType;

    @SerializedName("room_title")
    public String roomTitle;

    @SerializedName("room_video_type")
    public Integer roomVideoType;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Long getEpisodeGroupId() {
        return this.episodeGroupId;
    }

    public final String getEpisodePreviewText() {
        return this.episodePreviewText;
    }

    public final Long getEpisodeSeasonId() {
        return this.episodeSeasonId;
    }

    public final Integer getEpisodeUpdateStatus() {
        return this.episodeUpdateStatus;
    }

    public final String getReplayId() {
        return this.replayId;
    }

    public final String getRoomEpisode() {
        return this.roomEpisode;
    }

    public final Long getRoomEpisodeId() {
        return this.roomEpisodeId;
    }

    public final Integer getRoomRecordSubtype() {
        return this.roomRecordSubtype;
    }

    public final Integer getRoomRecordType() {
        return this.roomRecordType;
    }

    public final Integer getRoomStageType() {
        return this.roomStageType;
    }

    public final String getRoomTitle() {
        return this.roomTitle;
    }

    public final Integer getRoomVideoType() {
        return this.roomVideoType;
    }

    public final boolean isMergeVS() {
        return this.isMergeVS;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (((byte) ContentParseSetting.LIZJ().LJIILIIL()) + ((byte) (ContentParseSetting.LIZJ().LJIIJ() + ContentParseSetting.LIZ())) + ContentParseSetting.LIZ());
    }

    public ShareVsLiveContent() {
        this.roomStageType = 0;
        this.roomRecordType = 0;
        this.roomVideoType = 0;
        this.roomRecordSubtype = 0;
        this.roomEpisode = "";
        this.roomEpisodeId = 0L;
        this.roomTitle = "";
        this.episodeGroupId = 0L;
        this.episodeSeasonId = 0L;
        this.episodeUpdateStatus = 0;
        this.episodePreviewText = "";
        this.replayId = "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ce3));
            sb.append(' ');
            sb.append(this.roomTitle);
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ce3);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ce2, this.roomTitle);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        long jLongValue;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        long jLongValue2;
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("live_episode");
        String roomId = getRoomId();
        if (roomId == null) {
            roomId = "";
        }
        builder.LIZIZ = roomId;
        SharePackage sharePackage = new SharePackage(builder);
        Bundle extras = sharePackage.getExtras();
        extras.putString("room_id", getRoomId());
        extras.putString("live_id", getRoomOwnerId());
        extras.putSerializable("video_cover", getRoomCover());
        extras.putString("author_name", getRoomOwnerName());
        extras.putSerializable("thumb_for_share", getRoomOwnerAvatar());
        extras.putString("room_title", this.roomTitle);
        extras.putString("room_episode", this.roomEpisode);
        Long l = this.roomEpisodeId;
        long jLongValue3 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        extras.putLong("id", jLongValue);
        Integer num = this.roomStageType;
        int iIntValue5 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        extras.putInt("episode_stage_type", iIntValue);
        Integer num2 = this.roomVideoType;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        extras.putInt("episode_record_type", iIntValue2);
        Integer num3 = this.roomRecordType;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        extras.putInt("episode_type", iIntValue3);
        Integer num4 = this.roomRecordSubtype;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        extras.putInt("episode_sub_type", iIntValue4);
        Long l2 = this.episodeGroupId;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        extras.putLong("vs_ep_group_id", jLongValue2);
        Long l3 = this.episodeSeasonId;
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        }
        extras.putLong("vs_season_id", jLongValue3);
        Integer num5 = this.episodeUpdateStatus;
        if (num5 != null) {
            iIntValue5 = num5.intValue();
        }
        extras.putInt("vs_episode_update_status", iIntValue5);
        extras.putString("vs_episode_preview_text", this.episodePreviewText);
        return sharePackage;
    }

    public static final class CREATOR implements Parcelable.Creator<ShareVsLiveContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShareVsLiveContent[] newArray(int i) {
            return new ShareVsLiveContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShareVsLiveContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareVsLiveContent(parcel);
        }
    }

    public final void setEpisodeGroupId(Long l) {
        this.episodeGroupId = l;
    }

    public final void setEpisodePreviewText(String str) {
        this.episodePreviewText = str;
    }

    public final void setEpisodeSeasonId(Long l) {
        this.episodeSeasonId = l;
    }

    public final void setEpisodeUpdateStatus(Integer num) {
        this.episodeUpdateStatus = num;
    }

    public final void setMergeVS(boolean z) {
        this.isMergeVS = z;
    }

    public final void setReplayId(String str) {
        this.replayId = str;
    }

    public final void setRoomEpisode(String str) {
        this.roomEpisode = str;
    }

    public final void setRoomEpisodeId(Long l) {
        this.roomEpisodeId = l;
    }

    public final void setRoomRecordSubtype(Integer num) {
        this.roomRecordSubtype = num;
    }

    public final void setRoomRecordType(Integer num) {
        this.roomRecordType = num;
    }

    public final void setRoomStageType(Integer num) {
        this.roomStageType = num;
    }

    public final void setRoomTitle(String str) {
        this.roomTitle = str;
    }

    public final void setRoomVideoType(Integer num) {
        this.roomVideoType = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVsLiveContent(Parcel parcel) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Long l;
        Long l2;
        Long l3;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.roomStageType = 0;
        this.roomRecordType = 0;
        this.roomVideoType = 0;
        this.roomRecordSubtype = 0;
        this.roomEpisode = "";
        this.roomEpisodeId = 0L;
        this.roomTitle = "";
        this.episodeGroupId = 0L;
        this.episodeSeasonId = 0L;
        this.episodeUpdateStatus = 0;
        this.episodePreviewText = "";
        this.replayId = "";
        Class cls = Integer.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        if (value instanceof Integer) {
            num = (Integer) value;
        } else {
            num = null;
        }
        this.roomStageType = num;
        Object value2 = parcel.readValue(cls.getClassLoader());
        if (value2 instanceof Integer) {
            num2 = (Integer) value2;
        } else {
            num2 = null;
        }
        this.roomRecordType = num2;
        Object value3 = parcel.readValue(cls.getClassLoader());
        if (value3 instanceof Integer) {
            num3 = (Integer) value3;
        } else {
            num3 = null;
        }
        this.roomVideoType = num3;
        Object value4 = parcel.readValue(cls.getClassLoader());
        if (value4 instanceof Integer) {
            num4 = (Integer) value4;
        } else {
            num4 = null;
        }
        this.roomRecordSubtype = num4;
        this.roomEpisode = parcel.readString();
        Class cls2 = Long.TYPE;
        Object value5 = parcel.readValue(cls2.getClassLoader());
        if (value5 instanceof Long) {
            l = (Long) value5;
        } else {
            l = null;
        }
        this.roomEpisodeId = l;
        this.roomTitle = parcel.readString();
        Object value6 = parcel.readValue(cls2.getClassLoader());
        if (value6 instanceof Long) {
            l2 = (Long) value6;
        } else {
            l2 = null;
        }
        this.episodeGroupId = l2;
        Object value7 = parcel.readValue(cls2.getClassLoader());
        if (value7 instanceof Long) {
            l3 = (Long) value7;
        } else {
            l3 = null;
        }
        this.episodeSeasonId = l3;
        this.isMergeVS = parcel.readByte() != 0;
        Object value8 = parcel.readValue(cls.getClassLoader());
        this.episodeUpdateStatus = value8 instanceof Integer ? (Integer) value8 : null;
        this.episodePreviewText = parcel.readString();
        this.replayId = parcel.readString();
    }

    public static final class Companion {
        public static final Companion INSTANCE = new Companion();
        public static final Map<Integer, String> episodeStageTypeMap = MapsKt__MapsKt.mapOf(TuplesKt.to(0, "unknown"), TuplesKt.to(1, "live"), TuplesKt.to(2, "premiere"), TuplesKt.to(3, "record"));
        public static final Map<Integer, String> episodeRecordTypeMap = MapsKt__MapsKt.mapOf(TuplesKt.to(0, "unknown"), TuplesKt.to(1, "formal"), TuplesKt.to(2, "special"));
        public static final Map<Integer, String> episodeRecordSubtypeMap = MapsKt__MapsKt.mapOf(TuplesKt.to(0, "unknown"), TuplesKt.to(1, LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to(2, "pilot_file"), TuplesKt.to(3, "vs_match"));

        public static final class StageType {
            public static final StageType INSTANCE = new StageType();
        }

        public static final class VideoType {
            public static final VideoType INSTANCE = new VideoType();
        }

        @JvmStatic
        public static final ShareVsLiveContent fromSharePackage(SharePackage sharePackage) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            ShareVsLiveContent shareVsLiveContent = new ShareVsLiveContent();
            shareVsLiveContent.setRoomId(String.valueOf(sharePackage.getExtras().getLong("room_id")));
            shareVsLiveContent.setRoomOwnerId(sharePackage.getExtras().getString("live_id"));
            shareVsLiveContent.setRoomSecOwnerId(sharePackage.getExtras().getString("sec_user_id"));
            shareVsLiveContent.setRoomOwnerName(sharePackage.getExtras().getString("author_name"));
            Serializable serializable = sharePackage.getExtras().getSerializable("thumb_for_share");
            boolean z = serializable instanceof UrlModel;
            if (z) {
                shareVsLiveContent.setRoomOwnerAvatar((UrlModel) serializable);
            }
            shareVsLiveContent.setPushDetail(sharePackage.getExtras().getString("author_name"));
            if (sharePackage.getExtras().containsKey("room_title")) {
                shareVsLiveContent.setRoomDesc(sharePackage.getExtras().getString("room_title"));
            }
            Serializable serializable2 = sharePackage.getExtras().getSerializable("video_cover");
            Long lValueOf2 = null;
            if (serializable2 instanceof UrlModel) {
                shareVsLiveContent.setRoomCover((UrlModel) serializable2);
            } else if (z) {
                shareVsLiveContent.setRoomCover((UrlModel) serializable);
            } else {
                shareVsLiveContent.setRoomCover(null);
            }
            shareVsLiveContent.setRoomTitle(sharePackage.getExtras().getString("room_title"));
            shareVsLiveContent.setRoomEpisode(sharePackage.getExtras().getString("room_episode"));
            shareVsLiveContent.setRoomEpisodeId(Long.valueOf(sharePackage.getExtras().getLong("id")));
            shareVsLiveContent.setRoomStageType(Integer.valueOf(sharePackage.getExtras().getInt("episode_stage_type")));
            shareVsLiveContent.setRoomRecordType(Integer.valueOf(sharePackage.getExtras().getInt("episode_type")));
            shareVsLiveContent.setRoomVideoType(Integer.valueOf(sharePackage.getExtras().getInt("episode_record_type")));
            shareVsLiveContent.setRoomRecordSubtype(Integer.valueOf(sharePackage.getExtras().getInt("episode_sub_type")));
            String string = sharePackage.getExtras().getString("vs_ep_group_id");
            if (string != null) {
                lValueOf = Long.valueOf(Long.parseLong(string));
            } else {
                lValueOf = null;
            }
            shareVsLiveContent.setEpisodeGroupId(lValueOf);
            String string2 = sharePackage.getExtras().getString("vs_season_id");
            if (string2 != null) {
                lValueOf2 = Long.valueOf(Long.parseLong(string2));
            }
            shareVsLiveContent.setEpisodeSeasonId(lValueOf2);
            shareVsLiveContent.setMergeVS(sharePackage.getExtras().getBoolean("is_vs_merge", false));
            shareVsLiveContent.setEpisodeUpdateStatus(Integer.valueOf(sharePackage.getExtras().getInt("vs_episode_update_status")));
            shareVsLiveContent.setEpisodePreviewText(sharePackage.getExtras().getString("vs_episode_preview_text"));
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            C1848080y5D c1848080y5DExtractLiveFromSharePackage = platformAbility.getShare().extractLiveFromSharePackage(sharePackage);
            if (c1848080y5DExtractLiveFromSharePackage != null) {
                shareVsLiveContent.setCollectionid(c1848080y5DExtractLiveFromSharePackage.LIZ.get(platformAbility.getShare().getKEY_COLLECTION_ID()));
                shareVsLiveContent.setTabId(c1848080y5DExtractLiveFromSharePackage.LIZ.get(platformAbility.getShare().getKEY_TAB_ID()));
                shareVsLiveContent.setReplayId(c1848080y5DExtractLiveFromSharePackage.LIZ.get(platformAbility.getShare().getREPLAY_ID()));
            }
            return shareVsLiveContent;
        }

        @JvmStatic
        public static final String getPlayStatus(Integer num, Integer num2) {
            if (num != null) {
                if (num.intValue() == 1) {
                    return "living";
                }
                if (num != null) {
                    if (num.intValue() == 2) {
                        return "premiere_ing";
                    }
                    if (num.intValue() == 3 && num2 != null && num2.intValue() == 2) {
                        return "last_content";
                    }
                    return "";
                }
                return "";
            }
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i);
        dest.writeValue(this.roomStageType);
        dest.writeValue(this.roomRecordType);
        dest.writeValue(this.roomVideoType);
        dest.writeValue(this.roomRecordSubtype);
        dest.writeString(this.roomEpisode);
        dest.writeValue(this.roomEpisodeId);
        dest.writeString(this.roomTitle);
        dest.writeValue(this.episodeGroupId);
        dest.writeValue(this.episodeSeasonId);
        dest.writeByte(this.isMergeVS ? (byte) 1 : (byte) 0);
        dest.writeValue(this.episodeUpdateStatus);
        dest.writeString(this.episodePreviewText);
        dest.writeString(this.replayId);
    }
}
