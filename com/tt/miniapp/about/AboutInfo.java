package com.tt.miniapp.about;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AboutInfo {
    public String corp_name;
    public ArrayList<String> domains;
    public String icon;
    public String id_name;
    public boolean isShowMerchant;
    public boolean is_corp;
    public String merchantCorpName;
    public String merchantOfficeWebsite;
    public String name;
    public String registrationNumber;
    public String service_category;
    public String summary;
    public long update_time;
    public String version;

    public static AboutInfo parse(TTCode tTCode, String str) {
        try {
            JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(SafetyUtil.AESDecrypt(tTCode.i, tTCode.v, str));
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("AboutInfo", "data = ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj));
            }
            AboutInfo aboutInfo = new AboutInfo();
            aboutInfo.icon = jSONObjectSafeToJsonObj.optString("icon");
            aboutInfo.name = jSONObjectSafeToJsonObj.optString("name");
            aboutInfo.summary = jSONObjectSafeToJsonObj.optString("summary");
            aboutInfo.service_category = jSONObjectSafeToJsonObj.optString("service_category");
            aboutInfo.corp_name = jSONObjectSafeToJsonObj.optString("corp_name");
            aboutInfo.id_name = jSONObjectSafeToJsonObj.optString("id_name");
            aboutInfo.version = jSONObjectSafeToJsonObj.optString("version");
            aboutInfo.update_time = jSONObjectSafeToJsonObj.optLong("update_time");
            aboutInfo.is_corp = jSONObjectSafeToJsonObj.optBoolean("is_corp");
            aboutInfo.isShowMerchant = jSONObjectSafeToJsonObj.optBoolean("is_show_merchant");
            aboutInfo.merchantCorpName = jSONObjectSafeToJsonObj.optString("merchant_corp_name");
            aboutInfo.merchantOfficeWebsite = jSONObjectSafeToJsonObj.optString("merchant_office_website");
            JSONArray jSONArrayOptJSONArray = jSONObjectSafeToJsonObj.optJSONArray("domains");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                int length = jSONArrayOptJSONArray.length();
                aboutInfo.domains = new ArrayList<>();
                for (int i = 0; i < length; i++) {
                    aboutInfo.domains.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
            }
            aboutInfo.registrationNumber = jSONObjectSafeToJsonObj.optString("registration_number");
            return aboutInfo;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.abo.AboutInfo", "pa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
