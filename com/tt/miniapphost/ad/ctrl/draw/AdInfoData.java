package com.tt.miniapphost.ad.ctrl.draw;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdInfoData {
    public AdData adData;
    public JSONObject componentData1275;
    public JSONObject componentData1439;
    public String errMsg;
    public ArrayList<String> liveDowngradeInfo;
    public String logExtraStr;
    public String playAddr;
    public StyleTemplate styleTemplate;
    public MicroAppDrawAdView.AdType type = MicroAppDrawAdView.AdType.NONE;

    public boolean isVideoAd() {
        if (this.type == MicroAppDrawAdView.AdType.VIDEO) {
            return true;
        }
        return false;
    }

    public void init() {
        try {
            JSONObject jSONObjectOptJSONObject = this.componentData1439.optJSONObject(UGCMonitor.TYPE_VIDEO);
            if (jSONObjectOptJSONObject != null) {
                this.type = MicroAppDrawAdView.AdType.VIDEO;
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("play_addr");
                if (jSONObjectOptJSONObject2 != null) {
                    this.playAddr = jSONObjectOptJSONObject2.optString("uri");
                    return;
                }
                return;
            }
            String strOptString = this.componentData1439.optString("raw_live");
            if (!TextUtils.isEmpty(strOptString)) {
                this.type = MicroAppDrawAdView.AdType.LIVE;
                AdInfoHelper adInfoHelper = AdInfoHelper.INSTANCE;
                this.playAddr = adInfoHelper.getLivePlayAddr(strOptString);
                this.liveDowngradeInfo = adInfoHelper.getLivePlayDowngradeInfo(this.componentData1275);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ct.dra3.AdInfoData", "in", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AdInfoData", e);
        }
    }

    public AdInfoData(String str) {
        this.errMsg = str;
    }

    public AdInfoData(AdData adData, String str, StyleTemplate styleTemplate, JSONObject jSONObject, JSONObject jSONObject2) {
        this.adData = adData;
        this.logExtraStr = str;
        this.styleTemplate = styleTemplate;
        this.componentData1439 = jSONObject;
        this.componentData1275 = jSONObject2;
        init();
    }
}
