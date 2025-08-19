package com.bytedance.minigame.merge.appbase.service.protocol.ad.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class GameAdModel {
    public int adIntervals;
    public String adUnitId;
    public String apiInvokeParam;
    public int height;
    public int left;
    public OnAdStateChangeListener mListener;
    public boolean multiMode;
    public String multiRewardMsg;
    public ArrayList<String> multiRewardMsgArray;
    public boolean progressTip;
    public int rewardAgainTimes;
    public boolean shareInspire;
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
        sb.append("GameAdModel{adUnitId='");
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
        sb.append(", multitonRewardedMsg=");
        sb.append(this.multiRewardMsg);
        sb.append(", rewardAgainTimes=");
        sb.append(this.rewardAgainTimes);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setOnAdStateChangeListener(OnAdStateChangeListener onAdStateChangeListener) {
        this.mListener = onAdStateChangeListener;
    }

    public GameAdModel(GameAdModel gameAdModel) {
        this.shareInspire = true;
        this.multiRewardMsgArray = new ArrayList<>();
        this.rewardAgainTimes = 0;
        this.progressTip = false;
        this.apiInvokeParam = gameAdModel.apiInvokeParam;
        this.adUnitId = gameAdModel.adUnitId;
        this.type = gameAdModel.type;
        this.left = gameAdModel.left;
        this.top = gameAdModel.top;
        this.width = gameAdModel.width;
        this.height = gameAdModel.height;
        this.adIntervals = gameAdModel.adIntervals;
        this.mListener = gameAdModel.mListener;
        this.multiRewardMsg = gameAdModel.multiRewardMsg;
        this.multiMode = gameAdModel.multiMode;
        this.rewardAgainTimes = gameAdModel.rewardAgainTimes;
        this.multiRewardMsgArray = gameAdModel.multiRewardMsgArray;
        this.progressTip = gameAdModel.progressTip;
    }

    public GameAdModel(String str) {
        this.shareInspire = true;
        this.multiRewardMsgArray = new ArrayList<>();
        this.rewardAgainTimes = 0;
        this.progressTip = false;
        this.apiInvokeParam = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.adUnitId = jSONObject.optString("adUnitId");
            this.type = jSONObject.optString("type");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
            this.multiMode = jSONObject.optBoolean("multiton", false);
            this.multiRewardMsg = jSONObject.optString("multitonRewardedMsg", "");
            int iOptInt = jSONObject.optInt("rewardAgainTimes");
            this.rewardAgainTimes = iOptInt;
            if (iOptInt == 0) {
                this.rewardAgainTimes = jSONObject.optInt("multitonRewardTimes");
            }
            this.shareInspire = jSONObject.optBoolean("shareInspire", true);
            this.progressTip = jSONObject.optBoolean("progressTip", false);
            if (jSONObjectOptJSONObject != null) {
                this.left = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left", 0));
                this.top = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("top", 0));
                this.width = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("width", 0));
            }
            this.adIntervals = jSONObject.optInt("adIntervals");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("multitonRewardMsg");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.multiRewardMsgArray.add(jSONArrayOptJSONArray.optString(i));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.pro12.ad.mo.gam86", "<i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GameAdModel", e);
        }
    }

    public void onAdStateChanged(String str, JSONObject jSONObject) {
        OnAdStateChangeListener onAdStateChangeListener = this.mListener;
        if (onAdStateChangeListener != null) {
            onAdStateChangeListener.onAdStateChange(this.adUnitId, str, jSONObject);
        }
    }

    public void onAdError(int i, int i2, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errCode", i);
            jSONObject.put("errorCode", i2);
            jSONObject.put("errorType", str);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.pro12.ad.mo.gam86", "oader", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onAdStateChanged("error", jSONObject);
    }
}
