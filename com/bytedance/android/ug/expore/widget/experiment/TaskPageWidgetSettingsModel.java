package com.bytedance.android.ug.expore.widget.experiment;

import X.C1117700f5B;
import X.C1120020f8v;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageWidgetSettingsModel {

    @SerializedName("big_bubble_url")
    public final String bigBubbleUrl;

    @SerializedName("blank_area_url")
    public final String blankAreaUrl;

    @SerializedName("check_time_interval")
    public final long checkTimeInterval;

    @SerializedName("config_version")
    public final String configVersion;

    @SerializedName("enable_update_app_widget_time")
    public final boolean enableUpdateAppWidgetTime;

    @SerializedName("task_page_widget_guide_video_cover")
    public final C1117700f5B guideVideoCoverModel;

    @SerializedName("is_enable_float_premission")
    public final boolean isEnableFloatPremission;

    @SerializedName("is_enable_video_guide")
    public final boolean isEnableVideoGuide;

    @SerializedName("max_check_install_count")
    public final int maxCheckInstallCount;

    @SerializedName("miui_widget_refresh_interval")
    public final Long miuiWidgetRefreshInterval;

    @SerializedName("not_support_request_pin_model")
    public final boolean notSupportRequestPinModel;

    @SerializedName("not_support_system_widget")
    public final boolean notSupportSystemWidget;

    @SerializedName("refresh_period")
    public final long refreshPeriod;

    @SerializedName("small_bubble_url")
    public final String smallBubbleUrl;

    @SerializedName("task_page_widget_float_guide_video")
    public final List<C1120020f8v> taskPageWidgetFloatGuideVideoRes;

    @SerializedName("task_page_widget_guide_video_res")
    public final Map<String, String> taskPageWidgetGuideVideoResMap;

    @SerializedName("update_app_widget_time")
    public final long updateAppWidgetTime;

    @SerializedName("update_app_widget_time_scene")
    public final List<String> updateAppWidgetTimeScene;

    @SerializedName("user_tips_url")
    public final String userTipsUrl;

    public TaskPageWidgetSettingsModel() {
        this(null, false, false, 0L, null, null, null, 0, 0L, false, false, false, 0L, null, null, null, null, null, null, 524287, null);
    }

    public final TaskPageWidgetSettingsModel copy(String str, boolean z, boolean z2, long j, Map<String, String> map, C1117700f5B guideVideoCoverModel, List<C1120020f8v> list, int i, long j2, boolean z3, boolean z4, boolean z5, long j3, List<String> list2, String str2, String str3, String str4, String str5, Long l) {
        Intrinsics.checkNotNullParameter(guideVideoCoverModel, "guideVideoCoverModel");
        return new TaskPageWidgetSettingsModel(str, z, z2, j, map, guideVideoCoverModel, list, i, j2, z3, z4, z5, j3, list2, str2, str3, str4, str5, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskPageWidgetSettingsModel)) {
            return false;
        }
        TaskPageWidgetSettingsModel taskPageWidgetSettingsModel = (TaskPageWidgetSettingsModel) obj;
        return Intrinsics.areEqual(this.configVersion, taskPageWidgetSettingsModel.configVersion) && this.isEnableVideoGuide == taskPageWidgetSettingsModel.isEnableVideoGuide && this.isEnableFloatPremission == taskPageWidgetSettingsModel.isEnableFloatPremission && this.refreshPeriod == taskPageWidgetSettingsModel.refreshPeriod && Intrinsics.areEqual(this.taskPageWidgetGuideVideoResMap, taskPageWidgetSettingsModel.taskPageWidgetGuideVideoResMap) && Intrinsics.areEqual(this.guideVideoCoverModel, taskPageWidgetSettingsModel.guideVideoCoverModel) && Intrinsics.areEqual(this.taskPageWidgetFloatGuideVideoRes, taskPageWidgetSettingsModel.taskPageWidgetFloatGuideVideoRes) && this.maxCheckInstallCount == taskPageWidgetSettingsModel.maxCheckInstallCount && this.checkTimeInterval == taskPageWidgetSettingsModel.checkTimeInterval && this.notSupportRequestPinModel == taskPageWidgetSettingsModel.notSupportRequestPinModel && this.notSupportSystemWidget == taskPageWidgetSettingsModel.notSupportSystemWidget && this.enableUpdateAppWidgetTime == taskPageWidgetSettingsModel.enableUpdateAppWidgetTime && this.updateAppWidgetTime == taskPageWidgetSettingsModel.updateAppWidgetTime && Intrinsics.areEqual(this.updateAppWidgetTimeScene, taskPageWidgetSettingsModel.updateAppWidgetTimeScene) && Intrinsics.areEqual(this.bigBubbleUrl, taskPageWidgetSettingsModel.bigBubbleUrl) && Intrinsics.areEqual(this.blankAreaUrl, taskPageWidgetSettingsModel.blankAreaUrl) && Intrinsics.areEqual(this.smallBubbleUrl, taskPageWidgetSettingsModel.smallBubbleUrl) && Intrinsics.areEqual(this.userTipsUrl, taskPageWidgetSettingsModel.userTipsUrl) && Intrinsics.areEqual(this.miuiWidgetRefreshInterval, taskPageWidgetSettingsModel.miuiWidgetRefreshInterval);
    }

    public int hashCode() {
        String str = this.configVersion;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.isEnableVideoGuide ? 1231 : 1237)) * 31;
        int i = this.isEnableFloatPremission ? 1231 : 1237;
        long j = this.refreshPeriod;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, String> map = this.taskPageWidgetGuideVideoResMap;
        int iHashCode2 = (((i2 + (map == null ? 0 : map.hashCode())) * 31) + this.guideVideoCoverModel.hashCode()) * 31;
        List<C1120020f8v> list = this.taskPageWidgetFloatGuideVideoRes;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.maxCheckInstallCount) * 31;
        long j2 = this.checkTimeInterval;
        int i3 = (((((iHashCode3 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.notSupportRequestPinModel ? 1231 : 1237)) * 31) + (this.notSupportSystemWidget ? 1231 : 1237)) * 31;
        int i4 = this.enableUpdateAppWidgetTime ? 1231 : 1237;
        long j3 = this.updateAppWidgetTime;
        int i5 = (((i3 + i4) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        List<String> list2 = this.updateAppWidgetTimeScene;
        int iHashCode4 = (i5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.bigBubbleUrl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.blankAreaUrl;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.smallBubbleUrl;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.userTipsUrl;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.miuiWidgetRefreshInterval;
        return iHashCode8 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "TaskPageWidgetSettingsModel(configVersion=" + this.configVersion + ", isEnableVideoGuide=" + this.isEnableVideoGuide + ", isEnableFloatPremission=" + this.isEnableFloatPremission + ", refreshPeriod=" + this.refreshPeriod + ", taskPageWidgetGuideVideoResMap=" + this.taskPageWidgetGuideVideoResMap + ", guideVideoCoverModel=" + this.guideVideoCoverModel + ", taskPageWidgetFloatGuideVideoRes=" + this.taskPageWidgetFloatGuideVideoRes + ", maxCheckInstallCount=" + this.maxCheckInstallCount + ", checkTimeInterval=" + this.checkTimeInterval + ", notSupportRequestPinModel=" + this.notSupportRequestPinModel + ", notSupportSystemWidget=" + this.notSupportSystemWidget + ", enableUpdateAppWidgetTime=" + this.enableUpdateAppWidgetTime + ", updateAppWidgetTime=" + this.updateAppWidgetTime + ", updateAppWidgetTimeScene=" + this.updateAppWidgetTimeScene + ", bigBubbleUrl=" + this.bigBubbleUrl + ", blankAreaUrl=" + this.blankAreaUrl + ", smallBubbleUrl=" + this.smallBubbleUrl + ", userTipsUrl=" + this.userTipsUrl + ", miuiWidgetRefreshInterval=" + this.miuiWidgetRefreshInterval + ')';
    }

    public final String getBigBubbleUrl() {
        return this.bigBubbleUrl;
    }

    public final String getBlankAreaUrl() {
        return this.blankAreaUrl;
    }

    public final long getCheckTimeInterval() {
        return this.checkTimeInterval;
    }

    public final String getConfigVersion() {
        return this.configVersion;
    }

    public final boolean getEnableUpdateAppWidgetTime() {
        return this.enableUpdateAppWidgetTime;
    }

    public final C1117700f5B getGuideVideoCoverModel() {
        return this.guideVideoCoverModel;
    }

    public final int getMaxCheckInstallCount() {
        return this.maxCheckInstallCount;
    }

    public final Long getMiuiWidgetRefreshInterval() {
        return this.miuiWidgetRefreshInterval;
    }

    public final boolean getNotSupportRequestPinModel() {
        return this.notSupportRequestPinModel;
    }

    public final boolean getNotSupportSystemWidget() {
        return this.notSupportSystemWidget;
    }

    public final long getRefreshPeriod() {
        return this.refreshPeriod;
    }

    public final String getSmallBubbleUrl() {
        return this.smallBubbleUrl;
    }

    public final List<C1120020f8v> getTaskPageWidgetFloatGuideVideoRes() {
        return this.taskPageWidgetFloatGuideVideoRes;
    }

    public final Map<String, String> getTaskPageWidgetGuideVideoResMap() {
        return this.taskPageWidgetGuideVideoResMap;
    }

    public final long getUpdateAppWidgetTime() {
        return this.updateAppWidgetTime;
    }

    public final List<String> getUpdateAppWidgetTimeScene() {
        return this.updateAppWidgetTimeScene;
    }

    public final String getUserTipsUrl() {
        return this.userTipsUrl;
    }

    public final boolean isEnableFloatPremission() {
        return this.isEnableFloatPremission;
    }

    public final boolean isEnableVideoGuide() {
        return this.isEnableVideoGuide;
    }

    public TaskPageWidgetSettingsModel(String str, boolean z, boolean z2, long j, Map<String, String> map, C1117700f5B guideVideoCoverModel, List<C1120020f8v> list, int i, long j2, boolean z3, boolean z4, boolean z5, long j3, List<String> list2, String str2, String str3, String str4, String str5, Long l) {
        Intrinsics.checkNotNullParameter(guideVideoCoverModel, "guideVideoCoverModel");
        this.configVersion = str;
        this.isEnableVideoGuide = z;
        this.isEnableFloatPremission = z2;
        this.refreshPeriod = j;
        this.taskPageWidgetGuideVideoResMap = map;
        this.guideVideoCoverModel = guideVideoCoverModel;
        this.taskPageWidgetFloatGuideVideoRes = list;
        this.maxCheckInstallCount = i;
        this.checkTimeInterval = j2;
        this.notSupportRequestPinModel = z3;
        this.notSupportSystemWidget = z4;
        this.enableUpdateAppWidgetTime = z5;
        this.updateAppWidgetTime = j3;
        this.updateAppWidgetTimeScene = list2;
        this.bigBubbleUrl = str2;
        this.blankAreaUrl = str3;
        this.smallBubbleUrl = str4;
        this.userTipsUrl = str5;
        this.miuiWidgetRefreshInterval = l;
    }

    public TaskPageWidgetSettingsModel(String str, boolean z, boolean z2, long j, Map map, C1117700f5B c1117700f5B, List list, int i, long j2, boolean z3, boolean z4, boolean z5, long j3, List list2, String str2, String str3, String str4, String str5, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "2" : str, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? 1800000L : j, (i2 & 16) != 0 ? MapsKt__MapsKt.mapOf(TuplesKt.to("default_1", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_default_1.mp4"), TuplesKt.to("default_2", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_default_2.mp4"), TuplesKt.to("default_3", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_default_3.mp4"), TuplesKt.to("default_4", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_default_4.mp4"), TuplesKt.to("huawei_1", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_huawei_1.mp4"), TuplesKt.to("huawei_2", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_huawei_2.mp4"), TuplesKt.to("oppo_1", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_oppo_1.mp4"), TuplesKt.to("oppo_2", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_oppo_2.mp4"), TuplesKt.to("vivo_1", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_vivo_1.mp4"), TuplesKt.to("vivo_2", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/coin_widget_guide_android_vivo_2.mp4")) : map, (i2 & 32) != 0 ? C1117700f5B.LIZJ : c1117700f5B, (i2 & 64) != 0 ? CollectionsKt__CollectionsJVMKt.listOf(C1120020f8v.LJII) : list, (i2 & 128) == 0 ? i : 3, (i2 & 256) != 0 ? 200L : j2, (i2 & 512) != 0 ? false : z3, (i2 & 1024) != 0 ? false : z4, (i2 & 2048) == 0 ? z5 : false, (i2 & 4096) != 0 ? ImSdkSlowDbOpCostLimitSettings.DEFAULT : j3, (i2 & 8192) != 0 ? CollectionsKt__CollectionsJVMKt.listOf("onAppBackground") : list2, (i2 & 16384) != 0 ? "snssdk2329://feed" : str2, (32768 & i2) == 0 ? str3 : "snssdk2329://feed", (65536 & i2) != 0 ? "sslocal://router/proxy?_proxy_id_=luckycat_withdraw_page&_schema_params_=enter_from%3Dtask_page_widget%26bdx_monitor_append_params%3D%7B%22page_enter_from%22%3A%22task_page_widget%22%7D" : str4, (131072 & i2) != 0 ? "aweme://webview/?url=https%3A%2F%2Flf26-cdn-tos.draftstatic.com%2Fobj%2Fies-hotsoon-draft%2Faweme_lite_widget%2F90df438d-efa1-47fa-886d-bdfbf2714f7e.html%3Ftitle_color%3D51200C%26title%3D%E5%B8%B8%E8%A7%81%E9%97%AE%E9%A2%98%26loading_bgcolor%3DFFF7E4%26status_bar_color%3DFFF7E4%26hide_back_button%3D1%26nav_bar_color%3DFFF7E4%26status_font_dark%3D1%26hybrid_sdk_version%3Dbullet" : str5, (i2 & 262144) != 0 ? Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) : l);
    }
}
