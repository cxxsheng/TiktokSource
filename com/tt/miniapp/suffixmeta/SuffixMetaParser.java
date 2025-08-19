package com.tt.miniapp.suffixmeta;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SuffixMetaParser {
    public static List<String> jsonArray2StringList(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.suf.suf3", "jarr2strli", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SuffixMetaParser", e);
        }
        return arrayList;
    }

    public static SuffixMetaEntity parse(String str) {
        try {
            return parse(new JSONObject(str));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.suf.suf3", "pa", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("SuffixMetaParser", e);
            return null;
        }
    }

    public static SuffixMetaEntity parse(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("shield_page");
        List<String> listJsonArray2StringList = jsonArray2StringList(jSONObject.optJSONArray("shareChannelBlackList"));
        SuffixMetaEntity suffixMetaEntity = new SuffixMetaEntity();
        suffixMetaEntity.shieldPage = strOptString;
        suffixMetaEntity.ignoreQueryKey = jsonArray2StringList(jSONObject.optJSONArray("ignore_query_key"));
        suffixMetaEntity.pageHash = jsonArray2StringList(jSONObject.optJSONArray("page_hash"));
        suffixMetaEntity.shareChannelBlockList = listJsonArray2StringList;
        suffixMetaEntity.mNativeOrH5 = jSONObject.optInt("nativeOrH5", Integer.MIN_VALUE);
        suffixMetaEntity.mAppSwitch = jSONObject.optInt("app_switch", 0);
        suffixMetaEntity.mLivePlayNativeOrH5 = jSONObject.optInt("liveNativeOrH5", Integer.MIN_VALUE);
        suffixMetaEntity.awemeUserId = jSONObject.optString("aweme_user_id");
        suffixMetaEntity.awemeSecUserId = jSONObject.optString("aweme_sec_user_id");
        suffixMetaEntity.awemeAllowFollowCallback = jSONObject.optBoolean("aweme_allow_follow_callback");
        suffixMetaEntity.useWebVideoWhenRenderInBrowser = jSONObject.optInt("use_web_video_when_render_in_browser", Integer.MIN_VALUE);
        suffixMetaEntity.privacyConfigured = jSONObject.optBoolean("privacy_configured", false);
        suffixMetaEntity.allowSecondPageShowBottomBar = jSONObject.optBoolean("allow_second_page_show_bottom_bar", false);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("launch_app_scene_config");
        if (jSONObjectOptJSONObject != null) {
            SuffixMetaEntity.LaunchSceneConfig launchSceneConfig = new SuffixMetaEntity.LaunchSceneConfig();
            launchSceneConfig.allowList = jsonArray2StringList(jSONObjectOptJSONObject.optJSONArray("launch_allow_list"));
            launchSceneConfig.grayList = jsonArray2StringList(jSONObjectOptJSONObject.optJSONArray("launch_gray_list"));
            launchSceneConfig.downloadAllowList = jsonArray2StringList(jSONObjectOptJSONObject.optJSONArray("download_allow_list"));
            launchSceneConfig.downloadGrayList = jsonArray2StringList(jSONObjectOptJSONObject.optJSONArray("download_gray_list"));
            suffixMetaEntity.launchSceneConfig = launchSceneConfig;
        }
        suffixMetaEntity.corpName = jSONObject.optString("corp_name");
        suffixMetaEntity.employeeListJson = jSONObject.optString("account_list");
        suffixMetaEntity.needPrivacyPhoneConfirm = jSONObject.optBoolean("need_privacy_phone_confirm", false);
        return suffixMetaEntity;
    }
}
