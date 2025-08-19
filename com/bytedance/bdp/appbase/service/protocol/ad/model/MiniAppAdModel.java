package com.bytedance.bdp.appbase.service.protocol.ad.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MiniAppAdModel {
    public int adIntervals;
    public String adUnitId;
    public String apiInvokeParam;
    public String csjadUnitId;
    public int csjadUnitIdFrom;
    public JSONObject extra;
    public int height;
    public int left;
    public OnAdStateChangeListener mListener;
    public int minDuration;
    public boolean multiMode;
    public List<String> multitonRewardMsg;
    public int multitonRewardTimes;
    public boolean progressTip;
    public int top;
    public String type;
    public int width;

    public String getApiInvokeParam() {
        return this.apiInvokeParam;
    }

    public boolean isValid() {
        return !TextUtils.isEmpty(this.adUnitId);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppAdModel{adUnitId='");
        sb.append(this.adUnitId);
        sb.append('\'');
        sb.append(", type='");
        sb.append(this.type);
        sb.append('\'');
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", adIntervals=");
        sb.append(this.adIntervals);
        sb.append(", multiton=");
        sb.append(this.multiMode);
        sb.append(", multitonRewardMsg=");
        sb.append(this.multitonRewardMsg);
        sb.append(", multitonRewardTimes=");
        sb.append(this.multitonRewardTimes);
        sb.append(", progressTip=");
        sb.append(this.progressTip);
        sb.append(", minDuration=");
        sb.append(this.minDuration);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setOnAdStateChangeListener(OnAdStateChangeListener onAdStateChangeListener) {
        this.mListener = onAdStateChangeListener;
    }

    public MiniAppAdModel(MiniAppAdModel miniAppAdModel) {
        this.csjadUnitIdFrom = -1;
        this.multitonRewardMsg = new ArrayList();
        this.multitonRewardTimes = 0;
        this.progressTip = false;
        this.minDuration = 0;
        this.extra = null;
        this.apiInvokeParam = miniAppAdModel.apiInvokeParam;
        this.adUnitId = miniAppAdModel.adUnitId;
        this.csjadUnitId = miniAppAdModel.csjadUnitId;
        this.csjadUnitIdFrom = miniAppAdModel.csjadUnitIdFrom;
        this.type = miniAppAdModel.type;
        this.left = miniAppAdModel.left;
        this.top = miniAppAdModel.top;
        this.width = miniAppAdModel.width;
        this.height = miniAppAdModel.height;
        this.adIntervals = miniAppAdModel.adIntervals;
        this.mListener = miniAppAdModel.mListener;
        this.multiMode = miniAppAdModel.multiMode;
        this.multitonRewardMsg = miniAppAdModel.multitonRewardMsg;
        this.multitonRewardTimes = miniAppAdModel.multitonRewardTimes;
        this.progressTip = miniAppAdModel.progressTip;
        this.minDuration = miniAppAdModel.minDuration;
        this.extra = miniAppAdModel.extra;
    }

    public MiniAppAdModel(String str) {
        this.csjadUnitIdFrom = -1;
        this.multitonRewardMsg = new ArrayList();
        this.multitonRewardTimes = 0;
        this.progressTip = false;
        this.minDuration = 0;
        this.extra = null;
        this.apiInvokeParam = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.adUnitId = jSONObject.optString("adUnitId");
            this.type = jSONObject.optString("type");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
            this.multiMode = jSONObject.optBoolean("multiton", false);
            if (jSONObjectOptJSONObject != null) {
                this.left = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left", 0));
                this.top = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("top", 0));
                this.width = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("width", 0));
            }
            this.adIntervals = jSONObject.optInt("adIntervals");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("multitonRewardMsg");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        arrayList.add(strOptString);
                    }
                }
                this.multitonRewardMsg = arrayList;
            }
            this.multitonRewardTimes = jSONObject.optInt("multitonRewardTimes", 0);
            this.progressTip = jSONObject.optBoolean("progressTip", false);
            this.minDuration = jSONObject.optInt("minDuration", 0);
            this.extra = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.ad.mo.min68", "<i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppAdModel", e);
        }
    }

    public void onAdStateChanged(String str, JSONObject jSONObject) {
        OnAdStateChangeListener onAdStateChangeListener = this.mListener;
        if (onAdStateChangeListener != null) {
            onAdStateChangeListener.onAdStateChange(this.adUnitId, str, jSONObject);
        }
    }

    public void onAdError(int i, String str, int i2, String str2) throws JSONException {
        onAdError(i, str, i2, str2, "ad");
    }

    public void onAdError(int i, String str, int i2, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errCode", i);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
            jSONObject.put("errorCode", i2);
            jSONObject.put("errorType", str2);
            jSONObject.put("mode", str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.ad.mo.min68", "oader", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAdStateChanged("error", jSONObject);
    }
}
