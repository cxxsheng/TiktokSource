package com.ss.android.ugc.aweme.shortvideo;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.OcrLocation;
import com.ss.android.ugc.aweme.feed.model.VPAInfo;
import com.ss.android.ugc.aweme.shortvideo.ab.GsonAVUploadMiscOptAB;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.shortvideo.model.OpenPlatformStruct;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.Lazy;

/* loaded from: classes49.dex */
public class AVUploadMiscInfoStruct implements Serializable {

    @SerializedName("activity_feed_json")
    public String activityFeedJson;

    @SerializedName("all_mv")
    public String allMv;

    @SerializedName("common_business_mob")
    public String commonBusinessMobJson;

    @SerializedName("diamond_game_id")
    public String diamondGameId;

    @SerializedName("hproject_info")
    public F2ProjectInfo f2ProjectInfo;

    @SerializedName("green_screen")
    public int greenScreen;

    @SerializedName("has_native_text_template")
    public int hasNativeTextTemplate;

    @SerializedName("koi_fish")
    public int koiFish;

    @SerializedName("status_template_id")
    public String mStatusId;

    @SerializedName("video_tag")
    public int mVideoTag;

    @SerializedName("music_begin_time")
    public String musicBeginTime;

    @SerializedName("mv_info")
    public MvModel mvInfo;

    @SerializedName("mv_name")
    public String mvName;

    @SerializedName("mv_id")
    public String mvThemeId;

    @SerializedName("mv_type")
    public int mvType;

    @SerializedName("mv_upload_type")
    public String mvUploadType;

    @SerializedName("ocr_location")
    public String ocrLocation;

    @SerializedName("vimo_info")
    public OpenPlatformStruct vimoInfo;

    @SerializedName("welfare_activity_id")
    public String welfareActivityId;

    @SerializedName("vpa_info")
    public VPAInfo vpaInfo = new VPAInfo(false, 0);

    @SerializedName("original_group_id")
    public String originalGroupId = GeckoXAdapter.INVALID_BUCKET_ID;

    @SerializedName("original_gid_distance")
    public int originalGidDistance = 0;

    @SerializedName("is_teen_video")
    public int isTeenVideo = 0;

    public static class F2ProjectInfo implements Serializable {

        @SerializedName("icon_url")
        public UrlModel iconUrl;

        @SerializedName("schema_url")
        public String schemaUrl;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;
    }

    public int getOriginalGidDistance() {
        return this.originalGidDistance;
    }

    public String getOriginalGroupId() {
        return this.originalGroupId;
    }

    public boolean isTeenModeVideo() {
        if (this.isTeenVideo == 1) {
            return true;
        }
        return false;
    }

    public boolean hasVimoInfo() {
        OpenPlatformStruct openPlatformStruct = this.vimoInfo;
        if (openPlatformStruct != null && !TextUtils.isEmpty(openPlatformStruct.getLink()) && !TextUtils.isEmpty(this.vimoInfo.getName())) {
            return true;
        }
        return false;
    }

    public OcrLocation getOcrLocation() {
        if (TextUtils.isEmpty(this.ocrLocation)) {
            return null;
        }
        try {
            return (OcrLocation) new Gson().fromJson(this.ocrLocation, OcrLocation.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.avu", "gocloc1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public void setOriginalGidDistance(int i) {
        this.originalGidDistance = i;
    }

    public void setOriginalGroupId(String str) {
        this.originalGroupId = str;
    }

    public static AVUploadMiscInfoStruct createStruct(String str) {
        Gson gson;
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
        if (TextUtils.isEmpty(str)) {
            return aVUploadMiscInfoStruct;
        }
        try {
            Lazy lazy = GsonAVUploadMiscOptAB.LIZ;
            if (((Boolean) GsonAVUploadMiscOptAB.LIZ.getValue()).booleanValue()) {
                gson = GsonProvider.CC.get().getGson();
            } else {
                gson = new Gson();
            }
            return (AVUploadMiscInfoStruct) gson.fromJson(str, AVUploadMiscInfoStruct.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.avu", "cstr5", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return aVUploadMiscInfoStruct;
        }
    }
}
