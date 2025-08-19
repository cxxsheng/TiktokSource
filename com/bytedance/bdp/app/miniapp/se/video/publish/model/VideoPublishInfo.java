package com.bytedance.bdp.app.miniapp.se.video.publish.model;

import X.C1808070x2g;
import X.InterfaceC1807930x2S;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.video.anchor.AnchorType;
import com.bytedance.bdp.app.miniapp.se.video.anchor.VideoPoiAnchorInfo;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoAppInfo;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.CustomSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.HashtagSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.MentionSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.TextSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.HashtagTitleMarker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.MentionTitleMarker;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoPublishInfo implements Serializable, InterfaceC1807930x2S<VideoPublishExtraInfo> {

    @SerializedName("appInfo")
    public final VideoAppInfo appInfo;

    @SerializedName("customStickers")
    public final List<CustomSticker> customStickers;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("from")
    public final String from;

    @SerializedName("hashtagStickers")
    public final List<HashtagSticker> hashtagStickers;

    @SerializedName("hashtagTitleMarkers")
    public final List<HashtagTitleMarker> hashtagTitleMarkers;

    @SerializedName("mentionStickers")
    public final List<MentionSticker> mentionStickers;

    @SerializedName("mentionTitleMarkers")
    public final List<MentionTitleMarker> mentionTitleMarkers;

    @SerializedName("taskIds")
    public final List<String> taskIds;

    @SerializedName("textStickers")
    public final List<TextSticker> textStickers;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("videoDuration")
    public final int videoDuration;

    @SerializedName("videoPath")
    public String videoPath;

    public final VideoPublishInfo copy(VideoAppInfo appInfo, String from, String str, String str2, List<String> list, int i, List<TextSticker> list2, List<HashtagSticker> list3, List<MentionSticker> list4, List<CustomSticker> list5, List<MentionTitleMarker> list6, List<HashtagTitleMarker> list7, String str3) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(from, "from");
        return new VideoPublishInfo(appInfo, from, str, str2, list, i, list2, list3, list4, list5, list6, list7, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoPublishInfo)) {
            return false;
        }
        VideoPublishInfo videoPublishInfo = (VideoPublishInfo) obj;
        return Intrinsics.areEqual(this.appInfo, videoPublishInfo.appInfo) && Intrinsics.areEqual(this.from, videoPublishInfo.from) && Intrinsics.areEqual(this.title, videoPublishInfo.title) && Intrinsics.areEqual(this.videoPath, videoPublishInfo.videoPath) && Intrinsics.areEqual(this.taskIds, videoPublishInfo.taskIds) && this.videoDuration == videoPublishInfo.videoDuration && Intrinsics.areEqual(this.textStickers, videoPublishInfo.textStickers) && Intrinsics.areEqual(this.hashtagStickers, videoPublishInfo.hashtagStickers) && Intrinsics.areEqual(this.mentionStickers, videoPublishInfo.mentionStickers) && Intrinsics.areEqual(this.customStickers, videoPublishInfo.customStickers) && Intrinsics.areEqual(this.mentionTitleMarkers, videoPublishInfo.mentionTitleMarkers) && Intrinsics.areEqual(this.hashtagTitleMarkers, videoPublishInfo.hashtagTitleMarkers) && Intrinsics.areEqual(this.extra, videoPublishInfo.extra);
    }

    public int hashCode() {
        int iHashCode = ((this.appInfo.hashCode() * 31) + this.from.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.videoPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.taskIds;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.videoDuration) * 31;
        List<TextSticker> list2 = this.textStickers;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<HashtagSticker> list3 = this.hashtagStickers;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<MentionSticker> list4 = this.mentionStickers;
        int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<CustomSticker> list5 = this.customStickers;
        int iHashCode8 = (iHashCode7 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<MentionTitleMarker> list6 = this.mentionTitleMarkers;
        int iHashCode9 = (iHashCode8 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<HashtagTitleMarker> list7 = this.hashtagTitleMarkers;
        int iHashCode10 = (iHashCode9 + (list7 == null ? 0 : list7.hashCode())) * 31;
        String str3 = this.extra;
        return iHashCode10 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "VideoPublishInfo(appInfo=" + this.appInfo + ", from=" + this.from + ", title=" + this.title + ", videoPath=" + this.videoPath + ", taskIds=" + this.taskIds + ", videoDuration=" + this.videoDuration + ", textStickers=" + this.textStickers + ", hashtagStickers=" + this.hashtagStickers + ", mentionStickers=" + this.mentionStickers + ", customStickers=" + this.customStickers + ", mentionTitleMarkers=" + this.mentionTitleMarkers + ", hashtagTitleMarkers=" + this.hashtagTitleMarkers + ", extra=" + this.extra + ')';
    }

    public final class VideoPublishExtraInfo extends VideoExtraInfo<VideoPublishExtraInfo> {
        public final String challengeId;
        public final String hotSpot;
        public final String hotSpotId;
        public final String musicId;
        public final VideoPoiAnchorInfo poiAnchorInfo;
        public final String stickerId;

        public final String getChallengeId() {
            return this.challengeId;
        }

        public final String getHotSpot() {
            return this.hotSpot;
        }

        public final String getHotSpotId() {
            return this.hotSpotId;
        }

        public final String getMusicId() {
            return this.musicId;
        }

        public final VideoPoiAnchorInfo getPoiAnchorInfo() {
            return this.poiAnchorInfo;
        }

        public final String getStickerId() {
            return this.stickerId;
        }

        public final int getAppType() {
            return getExtraJson().optInt("app_type");
        }

        public final boolean hasAllSelfMountPermission() {
            if (getExtraJson().optInt("all_self_selection") == 1) {
                return true;
            }
            return false;
        }

        public final boolean hasTalentTasks() {
            if (getExtraJson().optInt("match_anchor_selection") == 1) {
                return true;
            }
            return false;
        }

        public final boolean isShowMicroAppMountEntrance() {
            if (getExtraJson().optInt("show_microapp_mount_entrance", 1) == 1) {
                return true;
            }
            return false;
        }

        public final VideoPublishExtraInfo removePoiInfo() {
            return remove("poi_info");
        }

        public final VideoPublishExtraInfo removeSpuId() {
            return remove("spu_id");
        }

        public final AnchorType getAnchorType() {
            C1808070x2g c1808070x2g = AnchorType.Companion;
            String strOptString = getExtraJson().optString("anchorType");
            Intrinsics.checkNotNullExpressionValue(strOptString, "extraJson.optString(Vide…nts.ExtraKey.ANCHOR_TYPE)");
            c1808070x2g.getClass();
            if (!TextUtils.isEmpty(strOptString)) {
                for (AnchorType anchorType : AnchorType.values()) {
                    if (Intrinsics.areEqual(anchorType.getType(), strOptString)) {
                        return anchorType;
                    }
                }
                AnchorType anchorType2 = AnchorType.INVALID;
                if (anchorType2 != null) {
                    return anchorType2;
                }
            }
            if (TextUtils.isEmpty(this.poiAnchorInfo.getSpuId()) && !this.poiAnchorInfo.hasPoiInfo()) {
                return AnchorType.APP;
            }
            return AnchorType.POI;
        }

        @Override // com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo
        public VideoPublishExtraInfo copy(String str) {
            return VideoPublishInfo.this.new VideoPublishExtraInfo(str);
        }

        public final VideoPublishExtraInfo setHideMicroAppAnchorEntrance(boolean z) {
            return put("hide_micro_app_anchor_entrance", Boolean.valueOf(z));
        }

        public final VideoPublishExtraInfo setPaiDouyinTestEnable(boolean z) {
            String str;
            if (z) {
                str = "2";
            } else {
                str = "0";
            }
            return put("pai_douyin_test", str);
        }

        public VideoPublishExtraInfo(String str) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            super(str, VideoPublishInfo.this.getAppInfo());
            String strOptString = getExtraJson().optString("spu_id", null);
            int iOptInt = getExtraJson().optInt("poi_type", 0);
            JSONObject jSONObjectOptJSONObject = getExtraJson().optJSONObject("poi_info");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            this.poiAnchorInfo = new VideoPoiAnchorInfo(strOptString, iOptInt, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            String it = getExtraJson().optString("sticker_id");
            Intrinsics.checkNotNullExpressionValue(it, "it");
            this.stickerId = it.length() <= 0 ? null : it;
            String it2 = getExtraJson().optString("musicId");
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            this.musicId = it2.length() <= 0 ? null : it2;
            String it3 = getExtraJson().optString("challengeId");
            Intrinsics.checkNotNullExpressionValue(it3, "it");
            this.challengeId = it3.length() <= 0 ? null : it3;
            String it4 = getExtraJson().optString("related_hot_sentence");
            Intrinsics.checkNotNullExpressionValue(it4, "it");
            this.hotSpot = it4.length() <= 0 ? null : it4;
            String it5 = getExtraJson().optString("sentence_id");
            Intrinsics.checkNotNullExpressionValue(it5, "it");
            this.hotSpotId = it5.length() > 0 ? it5 : null;
        }
    }

    public final VideoAppInfo getAppInfo() {
        return this.appInfo;
    }

    public final List<CustomSticker> getCustomStickers() {
        return this.customStickers;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getFrom() {
        return this.from;
    }

    public final List<HashtagSticker> getHashtagStickers() {
        return this.hashtagStickers;
    }

    public final List<HashtagTitleMarker> getHashtagTitleMarkers() {
        return this.hashtagTitleMarkers;
    }

    public final List<MentionSticker> getMentionStickers() {
        return this.mentionStickers;
    }

    public final List<MentionTitleMarker> getMentionTitleMarkers() {
        return this.mentionTitleMarkers;
    }

    public final List<String> getTaskIds() {
        return this.taskIds;
    }

    public final List<TextSticker> getTextStickers() {
        return this.textStickers;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    @Override // X.InterfaceC1807930x2S
    public VideoPublishExtraInfo getExtraInfo() {
        return new VideoPublishExtraInfo(this.extra);
    }

    public final void setVideoPath(String str) {
        this.videoPath = str;
    }

    public VideoPublishInfo(VideoAppInfo appInfo, String from, String str, String str2, List<String> list, int i, List<TextSticker> list2, List<HashtagSticker> list3, List<MentionSticker> list4, List<CustomSticker> list5, List<MentionTitleMarker> list6, List<HashtagTitleMarker> list7, String str3) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(from, "from");
        this.appInfo = appInfo;
        this.from = from;
        this.title = str;
        this.videoPath = str2;
        this.taskIds = list;
        this.videoDuration = i;
        this.textStickers = list2;
        this.hashtagStickers = list3;
        this.mentionStickers = list4;
        this.customStickers = list5;
        this.mentionTitleMarkers = list6;
        this.hashtagTitleMarkers = list7;
        this.extra = str3;
    }
}
