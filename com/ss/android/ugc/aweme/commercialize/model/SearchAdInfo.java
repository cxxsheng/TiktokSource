package com.ss.android.ugc.aweme.commercialize.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchAdInfo implements Serializable {

    @SerializedName("ad_data")
    public String adData;

    @SerializedName("easter_egg")
    public EasterEggInfo mEasterEggInfo;

    @SerializedName("log_data")
    public String mLogData;

    @SerializedName("ad_egg")
    public SearchAdEggData searchAdEggData;

    @SerializedName("feed_extra")
    public String searchAdFeedExtra;

    public EasterEggInfo getEasterEggInfo() {
        return this.mEasterEggInfo;
    }

    public SearchAdEggData getSearchAdEggData() {
        return this.searchAdEggData;
    }

    public String getSearchAdFeedExtra() {
        return this.searchAdFeedExtra;
    }

    public String getAdInfoList() {
        String string = "";
        if (!TextUtils.isEmpty(this.mLogData)) {
            try {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(this.mLogData), "link_list");
                if (jSONArray.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        sb.append(JSONArrayProtectorUtils.getString(jSONArray, i));
                        if (i < jSONArray.length() - 1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    string = sb.toString();
                    return string;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.mo.sea281", "gadili", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return string;
    }

    public void setEasterEggInfo(EasterEggInfo easterEggInfo) {
        this.mEasterEggInfo = easterEggInfo;
    }
}
