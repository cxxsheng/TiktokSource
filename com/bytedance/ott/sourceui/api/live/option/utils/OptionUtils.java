package com.bytedance.ott.sourceui.api.live.option.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ott.sourceui.api.bean.HostThemeMode;
import com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo;
import com.bytedance.ott.sourceui.api.live.option.OptionResolutionViewInfo;
import com.bytedance.ott.sourceui.api.live.option.OptionSearchViewInfo;
import com.bytedance.ott.sourceui.api.live.option.OptionUrlInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionControlViewBackgroundInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionDeviceSelectedUIInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionSearchTimeoutInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionViewBackgroundInfo;
import com.bytedance.ott.sourceui.api.utils.extension.CastSourceUIDepndExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class OptionUtils {
    public static OptionControlViewInfo darkModeOptionControlViewInfo = null;
    public static OptionResolutionViewInfo darkModeOptionResolutionViewInfo = null;
    public static OptionSearchViewInfo darkModeOptionSearchViewInfo = null;
    public static OptionControlViewInfo optionControlViewInfo = null;
    public static OptionResolutionViewInfo optionResolutionViewInfo = null;
    public static OptionSearchViewInfo optionSearchViewInfo = null;
    public static String optionSettings = null;
    public static final OptionUtils INSTANCE = new OptionUtils();
    public static String dataKey = "ui_setting";
    public static final String dyFeedtestSettings = "{\n\t\"status_code\": 0,\n\t\"status_msg\": \"SUCCESS\",\n\t\"ui_conf\": \"{\\\"control_panel\\\":{\\\"middle_panel\\\":{\\\"background\\\":{\\\"color\\\":\\\"#CC000000\\\"},\\\"panel_img\\\":\\\"https://p5.xsj.wasu.tv/obj/tv-public-image/xsg_1682319922280.png\\\"},\\\"full_panel\\\":{\\\"background\\\":{\\\"color\\\":\\\"#CC000000\\\"},\\\"panel_img\\\":\\\"https://p5.xsj.wasu.tv/obj/tv-public-image/xsg_1682320236943.png\\\"},\\\"feedback\\\":{\\\"display\\\":1,\\\"schema\\\":\\\"aweme://webview/?url=https%3A%2F%2Fxgfe.snssdk.com%2Fxigua_tv%2Fmobile_h5%2Fpage%2Fcast_feedback%3Fscene_id%26source%26screencast_sdk%26status_font_dark%3D0&disable_bounce=1&hide_nav_bar=1&loading_bgcolor=121212&status_bar_color=121212&status_font_dark=0\\\"}},\\\"search_panel\\\":{\\\"background_vertical\\\":{\\\"color\\\":\\\"#f3f3f4\\\"},\\\"background_horizon\\\":{\\\"color\\\":\\\"#00000000\\\"},\\\"feedback\\\":{\\\"display\\\":1,\\\"schema\\\":\\\"aweme://webview/?url=https%3A%2F%2Fxgfe.snssdk.com%2Fxigua_tv%2Fmobile_h5%2Fpage%2Fcast_feedback%3Fscene_id%26source%26screencast_sdk%26status_font_dark%3D0&disable_bounce=1&hide_nav_bar=1&loading_bgcolor=121212&status_bar_color=121212&status_font_dark=0\\\"},\\\"search_timeout\\\":{\\\"general_timeout_ms\\\":10000,\\\"only_timeout_ms\\\":5000},\\\"help_schema\\\":\\\"aweme://webview/?url=https%3A%2F%2Fxgfe.snssdk.com%2Ffeoffline%2Ftv_activity_mobile%2Fprojection_help.html%3Faid%3D1128%26enter_from%3Ddouyin_search%26scene_id%3D101%26enable_video_landscape%3D1%26loading_bgcolor%3D121212%26title_color%3Dffffff%26hide_nav_bar%3D1%26status_bar_color%3D121212%26status_font_dark%3D0%26container_bgcolor%3D121212%26bundle_webview_background%3D121212&disable_bounce=1\\\",\\\"device_selection_button\\\":{\\\"background_vertical\\\":{\\\"color\\\":\\\"#ffffff\\\"},\\\"background_horizon\\\":{\\\"color\\\":\\\"#00000000\\\"},\\\"selection_color\\\":\\\"#fe2c55\\\"},\\\"result_panels\\\":[{\\\"success\\\":3,\\\"network\\\":2,\\\"only_config\\\":1,\\\"recommend_solution_title\\\":\\\"抖音官方电视应用，投屏更流畅、更稳定\\\",\\\"other_solution_title\\\":\\\"其他设备\\\"},{\\\"success\\\":1,\\\"network\\\":2,\\\"only_config\\\":1,\\\"recommend_solution_title\\\":\\\"抖音官方电视应用，投屏更流畅、更稳定\\\",\\\"other_solution_title\\\":\\\"其他设备\\\"},{\\\"success\\\":1,\\\"network\\\":2,\\\"only_config\\\":2,\\\"recommend_solution_title\\\":\\\"此内容为鲜时光专享投屏内容\\\"}]},\\\"resolution_setting\\\":{\\\"resolution_selection_button\\\":{\\\"text_color\\\":\\\"#161823\\\",\\\"selection_color\\\":\\\"#fe2c55\\\"}}}\"\n}";
    public static final String testSettings = "";

    public final String getDyFeedtestSettings() {
        return dyFeedtestSettings;
    }

    public final String getTestSettings() {
        return testSettings;
    }

    private final void parseSettings() {
        parseOptionControlViewInfo();
        parseOptionResolutionViewInfo();
        parseOptionSearchViewInfo();
    }

    private final void parseOptionResolutionViewInfo() {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        String strOptString2 = null;
        optionResolutionViewInfo = null;
        String str = optionSettings;
        if (str != null) {
            JSONObject settingJSON = getSettingJSON(str);
            if (settingJSON != null && (jSONObjectOptJSONObject = settingJSON.optJSONObject("resolution_setting")) != null) {
                strOptString = jSONObjectOptJSONObject.optString("text_color");
                strOptString2 = jSONObjectOptJSONObject.optString("selection_color");
            } else {
                strOptString = null;
            }
            String str2 = dataKey;
            int iHashCode = str2.hashCode();
            if (iHashCode != 752999577) {
                if (iHashCode != 1875766355) {
                    if (iHashCode != 2022764453 || !str2.equals("ui_setting")) {
                        return;
                    }
                } else if (!str2.equals("uisetting_light")) {
                    return;
                }
                optionResolutionViewInfo = new OptionResolutionViewInfo(checkEmpty(strOptString), checkEmpty(strOptString2));
                return;
            }
            if (!str2.equals("uisetting_dark")) {
                return;
            }
            darkModeOptionResolutionViewInfo = new OptionResolutionViewInfo(checkEmpty(strOptString), checkEmpty(strOptString2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void parseOptionControlViewInfo() {
        /*
            r10 = this;
            r2 = 0
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionControlViewInfo = r2
            java.lang.String r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings
            if (r0 == 0) goto L86
            org.json.JSONObject r1 = r10.getSettingJSON(r0)
            if (r1 == 0) goto Lad
            java.lang.String r0 = "control_panel"
            org.json.JSONObject r4 = r1.optJSONObject(r0)
            if (r4 == 0) goto Lae
            java.lang.String r0 = "bottom_panel"
            org.json.JSONObject r0 = r4.optJSONObject(r0)
        L1b:
            com.bytedance.ott.sourceui.api.live.option.suboption.OptionControlViewBackgroundInfo r5 = r10.getControlViewBackgroundInfo(r0)
            if (r4 == 0) goto Laa
            java.lang.String r0 = "middle_panel"
            org.json.JSONObject r0 = r4.optJSONObject(r0)
        L27:
            com.bytedance.ott.sourceui.api.live.option.suboption.OptionControlViewBackgroundInfo r6 = r10.getControlViewBackgroundInfo(r0)
            if (r4 == 0) goto La8
            java.lang.String r0 = "full_panel"
            org.json.JSONObject r0 = r4.optJSONObject(r0)
        L33:
            com.bytedance.ott.sourceui.api.live.option.suboption.OptionControlViewBackgroundInfo r7 = r10.getControlViewBackgroundInfo(r0)
            java.lang.String r3 = "feedback"
            if (r4 == 0) goto L47
            org.json.JSONObject r1 = r4.optJSONObject(r3)
            if (r1 == 0) goto L47
            java.lang.String r0 = "schema"
            java.lang.String r2 = r1.optString(r0)
        L47:
            r1 = 0
            if (r4 == 0) goto L5a
            org.json.JSONObject r3 = r4.optJSONObject(r3)
            if (r3 == 0) goto L5a
            java.lang.String r0 = "display"
            int r3 = r3.optInt(r0, r1)
            r0 = 1
            if (r3 != r0) goto L5a
            r1 = 1
        L5a:
            java.lang.String r4 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.dataKey
            int r3 = r4.hashCode()
            r0 = 752999577(0x2ce1dc99, float:6.419376E-12)
            if (r3 == r0) goto L90
            r0 = 1875766355(0x6fcdec53, float:1.2746025E29)
            if (r3 == r0) goto L87
            r0 = 2022764453(0x7890efa5, float:2.3517229E34)
            if (r3 != r0) goto L86
            java.lang.String r0 = "ui_setting"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L86
        L77:
            com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo r4 = new com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo
            java.lang.String r8 = r10.checkEmpty(r2)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r1)
            r4.<init>(r5, r6, r7, r8, r9)
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionControlViewInfo = r4
        L86:
            return
        L87:
            java.lang.String r0 = "uisetting_light"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L86
            goto L77
        L90:
            java.lang.String r0 = "uisetting_dark"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L86
            com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo r4 = new com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo
            java.lang.String r8 = r10.checkEmpty(r2)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r1)
            r4.<init>(r5, r6, r7, r8, r9)
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.darkModeOptionControlViewInfo = r4
            return
        La8:
            r0 = r2
            goto L33
        Laa:
            r0 = r2
            goto L27
        Lad:
            r4 = r2
        Lae:
            r0 = r2
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.parseOptionControlViewInfo():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0231 A[PHI: r9 r13 r15 r40 r41
      0x0231: PHI (r9v3 java.lang.String) = 
      (r9v1 java.lang.String)
      (r9v5 java.lang.String)
      (r9v5 java.lang.String)
      (r9v5 java.lang.String)
      (r9v5 java.lang.String)
      (r9v5 java.lang.String)
     binds: [B:42:0x00ea, B:52:0x011c, B:53:0x011e, B:55:0x0126, B:59:0x0136, B:61:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x0231: PHI (r13v3 java.lang.String) = 
      (r13v1 java.lang.String)
      (r13v1 java.lang.String)
      (r13v1 java.lang.String)
      (r13v1 java.lang.String)
      (r13v6 java.lang.String)
      (r13v6 java.lang.String)
     binds: [B:42:0x00ea, B:52:0x011c, B:53:0x011e, B:55:0x0126, B:59:0x0136, B:61:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x0231: PHI (r15v3 java.lang.String) = 
      (r15v1 java.lang.String)
      (r15v5 java.lang.String)
      (r15v5 java.lang.String)
      (r15v5 java.lang.String)
      (r15v5 java.lang.String)
      (r15v5 java.lang.String)
     binds: [B:42:0x00ea, B:52:0x011c, B:53:0x011e, B:55:0x0126, B:59:0x0136, B:61:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x0231: PHI (r40v3 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>) = 
      (r40v1 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r40v5 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r40v5 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r40v5 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r40v5 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r40v5 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
     binds: [B:42:0x00ea, B:52:0x011c, B:53:0x011e, B:55:0x0126, B:59:0x0136, B:61:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x0231: PHI (r41v3 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>) = 
      (r41v1 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r41v1 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r41v1 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r41v1 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r41v5 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
      (r41v5 java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo>)
     binds: [B:42:0x00ea, B:52:0x011c, B:53:0x011e, B:55:0x0126, B:59:0x0136, B:61:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[PHI: r5 r32
      0x005e: PHI (r5v14 org.json.JSONObject) = (r5v1 org.json.JSONObject), (r5v15 org.json.JSONObject) binds: [B:119:0x0254, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r32v2 boolean) = (r32v0 boolean), (r32v3 boolean) binds: [B:119:0x0254, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void parseOptionSearchViewInfo() {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.parseOptionSearchViewInfo():void");
    }

    public final OptionUrlInfo getOptionUrlInfo(String str) {
        getSettingJSON(str);
        return null;
    }

    private final String checkEmpty(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    private final JSONObject getSettingJSON(String str) {
        try {
            return new JSONObject(str).optJSONObject(dataKey);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.l.opt1.ut.OptionUtils", "getSettingJSON", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    private final OptionSearchTimeoutInfo getSearchTimeoutInfo(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new OptionSearchTimeoutInfo(Long.valueOf(jSONObject.optLong("general_timeout_ms", ImSdkSlowDbOpCostLimitSettings.DEFAULT)), Long.valueOf(jSONObject.optLong("general_xsg_timeout_ms", 2000L)), Long.valueOf(jSONObject.optLong("only_timeout_ms", PageSessionHandleDelay.DEFAULT)));
        }
        return null;
    }

    private final OptionControlViewBackgroundInfo getControlViewBackgroundInfo(JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("background");
            String strOptString = jSONObjectOptJSONObject.optString("color");
            String strOptString2 = jSONObjectOptJSONObject.optString("gradient");
            String strOptString3 = jSONObjectOptJSONObject.optString("img");
            String strOptString4 = jSONObject.optString("panel_img");
            String strOptString5 = jSONObject.optString("failed_text");
            OptionUtils optionUtils = INSTANCE;
            return new OptionControlViewBackgroundInfo(new OptionViewBackgroundInfo(optionUtils.checkEmpty(strOptString), optionUtils.checkEmpty(strOptString2), optionUtils.checkEmpty(strOptString3)), optionUtils.checkEmpty(strOptString4), optionUtils.checkEmpty(strOptString5));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca A[PHI: r11
      0x00ca: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v6 java.lang.String) binds: [B:54:0x00c6, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionBannerInfo> getBannerInfoList(org.json.JSONObject r27) {
        /*
            r26 = this;
            r6 = 0
            r1 = r27
            if (r1 == 0) goto Ld4
            java.lang.String r0 = "banners"
            org.json.JSONArray r5 = r1.optJSONArray(r0)
        Lb:
            r4 = 0
            if (r5 == 0) goto Ld1
            int r3 = r5.length()
        L12:
            r2 = r6
            r1 = 0
        L14:
            if (r1 >= r3) goto Ld7
            if (r5 == 0) goto Lcd
            org.json.JSONObject r9 = r5.optJSONObject(r1)
            if (r9 == 0) goto Lce
            java.lang.String r0 = "banner_type"
            int r0 = r9.optInt(r0, r4)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
        L28:
            java.lang.String r8 = "img"
            if (r9 == 0) goto La6
            org.json.JSONObject r7 = r9.optJSONObject(r8)
            if (r7 == 0) goto Lc5
            java.lang.String r0 = "img_vertical"
            java.lang.String r11 = r7.optString(r0)
        L38:
            org.json.JSONObject r7 = r9.optJSONObject(r8)
            if (r7 == 0) goto Lca
            java.lang.String r0 = "img_horizon"
            java.lang.String r8 = r7.optString(r0)
        L44:
            if (r11 == 0) goto La6
            int r0 = r11.length()
            if (r0 == 0) goto La6
            if (r8 == 0) goto La6
            int r0 = r8.length()
            if (r0 == 0) goto La6
            java.lang.String r12 = ".gif"
            r7 = 2
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r11, r12, r4, r7, r6)
            if (r0 == 0) goto Lba
            r10 = r11
            r11 = r6
        L5f:
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r8, r12, r4, r7, r6)
            if (r0 == 0) goto Laf
            r7 = r8
            r8 = r6
        L67:
            if (r9 == 0) goto Lad
            java.lang.String r0 = "schema"
            java.lang.String r0 = r9.optString(r0)
        L6f:
            if (r2 != 0) goto L76
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L76:
            com.bytedance.ott.sourceui.api.live.option.suboption.OptionBannerInfo r14 = new com.bytedance.ott.sourceui.api.live.option.suboption.OptionBannerInfo
            r9 = r26
            java.lang.String r15 = r9.checkEmpty(r11)
            java.lang.String r16 = r9.checkEmpty(r10)
            java.lang.String r17 = r9.checkEmpty(r0)
            java.lang.String r18 = r9.checkEmpty(r8)
            java.lang.String r19 = r9.checkEmpty(r7)
            java.lang.String r20 = r9.checkEmpty(r0)
            if (r13 == 0) goto Laa
            int r25 = r13.intValue()
        L98:
            r21 = r6
            r22 = r6
            r23 = r6
            r24 = r6
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r2.add(r14)
        La6:
            int r1 = r1 + 1
            goto L14
        Laa:
            r25 = 0
            goto L98
        Lad:
            r0 = r6
            goto L6f
        Laf:
            int r0 = r8.length()
            if (r0 <= 0) goto Lb7
            r7 = r6
            goto L67
        Lb7:
            r8 = r6
            r7 = r6
            goto L67
        Lba:
            int r0 = r11.length()
            if (r0 <= 0) goto Lc2
            r10 = r6
            goto L5f
        Lc2:
            r11 = r6
            r10 = r6
            goto L5f
        Lc5:
            r11 = r6
            if (r9 == 0) goto Lca
            goto L38
        Lca:
            r8 = r6
            goto L44
        Lcd:
            r9 = r6
        Lce:
            r13 = r6
            goto L28
        Ld1:
            r3 = 0
            goto L12
        Ld4:
            r5 = r6
            goto Lb
        Ld7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.getBannerInfoList(org.json.JSONObject):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b A[PHI: r2
      0x007b: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:29:0x0078, B:23:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo> getXsgDeviceLabelInfoList(org.json.JSONObject r17) {
        /*
            r16 = this;
            r15 = 0
            r1 = r17
            if (r1 == 0) goto L84
            java.lang.String r0 = "banners"
            org.json.JSONArray r0 = r1.optJSONArray(r0)
            if (r0 == 0) goto L84
            r6 = 0
            org.json.JSONObject r1 = r0.optJSONObject(r6)
            if (r1 == 0) goto L84
            java.lang.String r0 = "labels"
            org.json.JSONArray r5 = r1.optJSONArray(r0)
            if (r5 == 0) goto L81
            int r4 = r5.length()
        L20:
            r3 = r15
        L21:
            if (r6 >= r4) goto L83
            if (r5 == 0) goto L7d
            org.json.JSONObject r10 = r5.optJSONObject(r6)
            if (r10 == 0) goto L7e
            java.lang.String r0 = "text"
            java.lang.String r9 = r10.optString(r0)
            java.lang.String r0 = "text_color"
            java.lang.String r8 = r10.optString(r0)
        L37:
            java.lang.String r7 = "background"
            if (r10 == 0) goto L77
            org.json.JSONObject r1 = r10.optJSONObject(r7)
            if (r1 == 0) goto L77
            java.lang.String r0 = "color"
            java.lang.String r2 = r1.optString(r0)
        L47:
            org.json.JSONObject r1 = r10.optJSONObject(r7)
            if (r1 == 0) goto L7b
            java.lang.String r0 = "gradient_color"
            java.lang.String r1 = r1.optString(r0)
        L53:
            if (r3 != 0) goto L5a
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L5a:
            com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo r10 = new com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.INSTANCE
            java.lang.String r11 = r0.checkEmpty(r9)
            java.lang.String r12 = r0.checkEmpty(r8)
            java.lang.String r14 = r0.checkEmpty(r2)
            java.lang.String r13 = r0.checkEmpty(r1)
            r10.<init>(r11, r12, r13, r14, r15)
            r3.add(r10)
            int r6 = r6 + 1
            goto L21
        L77:
            r2 = r15
            if (r10 == 0) goto L7b
            goto L47
        L7b:
            r1 = r15
            goto L53
        L7d:
            r10 = r15
        L7e:
            r9 = r15
            r8 = r15
            goto L37
        L81:
            r4 = 0
            goto L20
        L83:
            return r3
        L84:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.getXsgDeviceLabelInfoList(org.json.JSONObject):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[PHI: r13
      0x00ab: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v4 java.lang.String) binds: [B:32:0x00a8, B:28:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.ott.sourceui.api.live.option.suboption.OptionInstallXsgGuideInfo getXsgGuideInfo(org.json.JSONObject r25) {
        /*
            r24 = this;
            r1 = r25
            if (r1 == 0) goto Ld9
            java.lang.String r0 = "banners"
            org.json.JSONArray r0 = r1.optJSONArray(r0)
            if (r0 == 0) goto Ld9
            r10 = 0
            org.json.JSONObject r11 = r0.optJSONObject(r10)
            if (r11 == 0) goto Ld9
            java.lang.String r9 = "text"
            java.lang.String r7 = r11.optString(r9)
            java.lang.String r8 = "text_color"
            java.lang.String r6 = r11.optString(r8)
            java.lang.String r0 = "text_arrow_img"
            java.lang.String r5 = r11.optString(r0)
            java.lang.String r0 = "schema"
            java.lang.String r17 = r11.optString(r0)
            java.lang.String r2 = "img"
            org.json.JSONObject r1 = r11.optJSONObject(r2)
            if (r1 == 0) goto Lb3
            java.lang.String r0 = "img_vertical"
            java.lang.String r4 = r1.optString(r0)
        L39:
            org.json.JSONObject r1 = r11.optJSONObject(r2)
            if (r1 == 0) goto Lb1
            java.lang.String r0 = "img_horizon"
            java.lang.String r3 = r1.optString(r0)
        L45:
            java.util.ArrayList r16 = new java.util.ArrayList
            r16.<init>()
            java.lang.String r0 = "labels"
            org.json.JSONArray r2 = r11.optJSONArray(r0)
            if (r2 == 0) goto Lb5
            int r1 = r2.length()
        L56:
            if (r10 >= r1) goto Lb5
            if (r2 == 0) goto Lad
            org.json.JSONObject r12 = r2.optJSONObject(r10)
            if (r12 == 0) goto Lae
            java.lang.String r15 = r12.optString(r9)
            java.lang.String r14 = r12.optString(r8)
        L68:
            java.lang.String r11 = "background"
            if (r12 == 0) goto La7
            org.json.JSONObject r13 = r12.optJSONObject(r11)
            if (r13 == 0) goto La7
            java.lang.String r0 = "color"
            java.lang.String r13 = r13.optString(r0)
        L78:
            org.json.JSONObject r11 = r12.optJSONObject(r11)
            if (r11 == 0) goto Lab
            java.lang.String r0 = "gradient_color"
            java.lang.String r12 = r11.optString(r0)
        L84:
            com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo r0 = new com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils r11 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.INSTANCE
            java.lang.String r19 = r11.checkEmpty(r15)
            java.lang.String r20 = r11.checkEmpty(r14)
            java.lang.String r22 = r11.checkEmpty(r13)
            java.lang.String r21 = r11.checkEmpty(r12)
            r23 = 0
            r18 = r0
            r18.<init>(r19, r20, r21, r22, r23)
            r11 = r16
            r11.add(r0)
            int r10 = r10 + 1
            goto L56
        La7:
            r13 = 0
            if (r12 == 0) goto Lab
            goto L78
        Lab:
            r12 = 0
            goto L84
        Lad:
            r12 = 0
        Lae:
            r15 = 0
            r14 = 0
            goto L68
        Lb1:
            r3 = 0
            goto L45
        Lb3:
            r4 = 0
            goto L39
        Lb5:
            com.bytedance.ott.sourceui.api.live.option.suboption.OptionInstallXsgGuideInfo r8 = new com.bytedance.ott.sourceui.api.live.option.suboption.OptionInstallXsgGuideInfo
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils r1 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.INSTANCE
            java.lang.String r9 = r1.checkEmpty(r4)
            java.lang.String r10 = r1.checkEmpty(r3)
            java.lang.String r11 = r1.checkEmpty(r7)
            java.lang.String r12 = r1.checkEmpty(r6)
            java.lang.String r13 = r1.checkEmpty(r5)
            r0 = r17
            java.lang.String r15 = r1.checkEmpty(r0)
            r14 = r16
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            return r8
        Ld9:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.getXsgGuideInfo(org.json.JSONObject):com.bytedance.ott.sourceui.api.live.option.suboption.OptionInstallXsgGuideInfo");
    }

    private final OptionDeviceSelectedUIInfo getDeviceSelectedInfo(JSONObject jSONObject, boolean z) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        String str;
        String strOptString3 = null;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
        if (jSONObjectOptJSONObject2 != null) {
            strOptString = jSONObjectOptJSONObject2.optString("color");
        } else {
            strOptString = null;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("background");
        if (jSONObjectOptJSONObject3 != null) {
            strOptString2 = jSONObjectOptJSONObject3.optString("gradient_color");
        } else {
            strOptString2 = null;
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("background");
        if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("img")) != null) {
            if (z) {
                str = "img_horizon";
            } else {
                str = "img_vertical";
            }
            strOptString3 = jSONObjectOptJSONObject.optString(str);
        }
        String strOptString4 = jSONObject.optString("selection_color");
        OptionUtils optionUtils = INSTANCE;
        return new OptionDeviceSelectedUIInfo(optionUtils.checkEmpty(strOptString), optionUtils.checkEmpty(strOptString2), optionUtils.checkEmpty(strOptString3), optionUtils.checkEmpty(strOptString4), null);
    }

    private final OptionViewBackgroundInfo getSearchViewBackgroundInfo(JSONObject jSONObject, boolean z) {
        String str;
        String str2;
        String str3;
        String strOptString = null;
        if (jSONObject == null) {
            return null;
        }
        if (z) {
            str = "horizon_color";
        } else {
            str = "color";
        }
        String strOptString2 = jSONObject.optString(str);
        if (z) {
            str2 = "horizon_gradient_color";
        } else {
            str2 = "gradient_color";
        }
        String strOptString3 = jSONObject.optString(str2);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("img");
        if (jSONObjectOptJSONObject != null) {
            if (z) {
                str3 = "img_horizon";
            } else {
                str3 = "img_vertical";
            }
            strOptString = jSONObjectOptJSONObject.optString(str3);
        }
        OptionUtils optionUtils = INSTANCE;
        return new OptionViewBackgroundInfo(optionUtils.checkEmpty(strOptString2), optionUtils.checkEmpty(strOptString3), optionUtils.checkEmpty(strOptString));
    }

    private final void setDataKey(int i, HostThemeMode hostThemeMode, Boolean bool) {
        String str;
        if (CastSourceUIDepndExtKt.isDYSeriesVideo(Integer.valueOf(i))) {
            if (hostThemeMode != HostThemeMode.DARK_MODE && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                str = "uisetting_light";
            } else {
                str = "uisetting_dark";
            }
        } else {
            str = "ui_setting";
        }
        dataKey = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        return com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionControlViewInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings = r4;
        parseSettings();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionControlViewInfo;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo getOptionControlViewInfo(java.lang.String r4, com.bytedance.ott.sourceui.api.bean.HostThemeMode r5, int r6, java.lang.Boolean r7) {
        /*
            r3 = this;
            r3.setDataKey(r6, r5, r7)
            java.lang.String r2 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.dataKey
            int r1 = r2.hashCode()
            r0 = 752999577(0x2ce1dc99, float:6.419376E-12)
            if (r1 == r0) goto L3c
            r0 = 1875766355(0x6fcdec53, float:1.2746025E29)
            if (r1 == r0) goto L2b
            r0 = 2022764453(0x7890efa5, float:2.3517229E34)
            if (r1 != r0) goto L57
            java.lang.String r0 = "ui_setting"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
        L20:
            java.lang.String r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L34
            com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionControlViewInfo
            return r0
        L2b:
            java.lang.String r0 = "uisetting_light"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
            goto L20
        L34:
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings = r4
            r3.parseSettings()
            com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionControlViewInfo
            return r0
        L3c:
            java.lang.String r0 = "uisetting_dark"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
            java.lang.String r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L4f
            com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.darkModeOptionControlViewInfo
            return r0
        L4f:
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings = r4
            r3.parseSettings()
            com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.darkModeOptionControlViewInfo
            return r0
        L57:
            com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionControlViewInfo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.getOptionControlViewInfo(java.lang.String, com.bytedance.ott.sourceui.api.bean.HostThemeMode, int, java.lang.Boolean):com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        return com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionResolutionViewInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings = r4;
        parseSettings();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionResolutionViewInfo;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ott.sourceui.api.live.option.OptionResolutionViewInfo getOptionResolutionViewInfo(java.lang.String r4, com.bytedance.ott.sourceui.api.bean.HostThemeMode r5, int r6, java.lang.Boolean r7) {
        /*
            r3 = this;
            r3.setDataKey(r6, r5, r7)
            java.lang.String r2 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.dataKey
            int r1 = r2.hashCode()
            r0 = 752999577(0x2ce1dc99, float:6.419376E-12)
            if (r1 == r0) goto L3c
            r0 = 1875766355(0x6fcdec53, float:1.2746025E29)
            if (r1 == r0) goto L2b
            r0 = 2022764453(0x7890efa5, float:2.3517229E34)
            if (r1 != r0) goto L57
            java.lang.String r0 = "ui_setting"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
        L20:
            java.lang.String r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L34
            com.bytedance.ott.sourceui.api.live.option.OptionResolutionViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionResolutionViewInfo
            return r0
        L2b:
            java.lang.String r0 = "uisetting_light"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
            goto L20
        L34:
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings = r4
            r3.parseSettings()
            com.bytedance.ott.sourceui.api.live.option.OptionResolutionViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionResolutionViewInfo
            return r0
        L3c:
            java.lang.String r0 = "uisetting_dark"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
            java.lang.String r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L4f
            com.bytedance.ott.sourceui.api.live.option.OptionResolutionViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.darkModeOptionResolutionViewInfo
            return r0
        L4f:
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings = r4
            r3.parseSettings()
            com.bytedance.ott.sourceui.api.live.option.OptionResolutionViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.darkModeOptionResolutionViewInfo
            return r0
        L57:
            com.bytedance.ott.sourceui.api.live.option.OptionResolutionViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionResolutionViewInfo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.getOptionResolutionViewInfo(java.lang.String, com.bytedance.ott.sourceui.api.bean.HostThemeMode, int, java.lang.Boolean):com.bytedance.ott.sourceui.api.live.option.OptionResolutionViewInfo");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        return com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSearchViewInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings = r4;
        parseSettings();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSearchViewInfo;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ott.sourceui.api.live.option.OptionSearchViewInfo getOptionSearchViewInfo(java.lang.String r4, com.bytedance.ott.sourceui.api.bean.HostThemeMode r5, int r6, java.lang.Boolean r7) {
        /*
            r3 = this;
            r3.setDataKey(r6, r5, r7)
            java.lang.String r2 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.dataKey
            int r1 = r2.hashCode()
            r0 = 752999577(0x2ce1dc99, float:6.419376E-12)
            if (r1 == r0) goto L3c
            r0 = 1875766355(0x6fcdec53, float:1.2746025E29)
            if (r1 == r0) goto L2b
            r0 = 2022764453(0x7890efa5, float:2.3517229E34)
            if (r1 != r0) goto L57
            java.lang.String r0 = "ui_setting"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
        L20:
            java.lang.String r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L34
            com.bytedance.ott.sourceui.api.live.option.OptionSearchViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSearchViewInfo
            return r0
        L2b:
            java.lang.String r0 = "uisetting_light"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
            goto L20
        L34:
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings = r4
            r3.parseSettings()
            com.bytedance.ott.sourceui.api.live.option.OptionSearchViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSearchViewInfo
            return r0
        L3c:
            java.lang.String r0 = "uisetting_dark"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L57
            java.lang.String r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L4f
            com.bytedance.ott.sourceui.api.live.option.OptionSearchViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.darkModeOptionSearchViewInfo
            return r0
        L4f:
            com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSettings = r4
            r3.parseSettings()
            com.bytedance.ott.sourceui.api.live.option.OptionSearchViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.darkModeOptionSearchViewInfo
            return r0
        L57:
            com.bytedance.ott.sourceui.api.live.option.OptionSearchViewInfo r0 = com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.optionSearchViewInfo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.sourceui.api.live.option.utils.OptionUtils.getOptionSearchViewInfo(java.lang.String, com.bytedance.ott.sourceui.api.bean.HostThemeMode, int, java.lang.Boolean):com.bytedance.ott.sourceui.api.live.option.OptionSearchViewInfo");
    }
}
