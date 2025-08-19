package com.bytedance.android.livesdk.log.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class LiveAdLog implements ILiveAdLog {
    public static LiveAdLog LJII;
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public boolean LJFF;
    public String LJI;

    public void setAdEnterMethod(String str) {
    }

    public String getAdExtraData() {
        return this.LIZIZ;
    }

    public String getIesKey() {
        return this.LIZ;
    }

    public String getIsEnterFromAdType() {
        return this.LIZLLL;
    }

    public String getIsOtherChannel() {
        return this.LIZJ;
    }

    public boolean isAdxCoinLiveRoom() {
        return this.LJFF;
    }

    public String getAdId() {
        String str = this.LJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static LiveAdLog inst() {
        if (LJII == null) {
            LJII = new LiveAdLog();
        }
        return LJII;
    }

    public void clear() {
        this.LIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJI = "";
        this.LJFF = false;
        this.LIZIZ = "";
    }

    public String getCreativeId() {
        if (!TextUtils.isEmpty(getIesKey())) {
            return LIZ(getIesKey(), "creativeID");
        }
        return "";
    }

    public String getLogExtra() {
        if (!TextUtils.isEmpty(getIesKey())) {
            return LIZ(getIesKey(), "logExtra");
        }
        return "";
    }

    public boolean isDouplusAd() {
        if (!TextUtils.isEmpty(getIsOtherChannel()) && TextUtils.equals("dou_plus", getIsOtherChannel())) {
            return true;
        }
        return false;
    }

    public boolean isEffectiveAd() {
        if (!TextUtils.isEmpty(getIsOtherChannel()) && TextUtils.equals("effective_ad", getIsOtherChannel())) {
            return true;
        }
        return false;
    }

    public String getAdxCoinTaskKey() {
        if (!TextUtils.isEmpty(this.LJI)) {
            try {
                return new JSONObject(this.LJI).optString("task_key");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.log.mo.liv197", "gadxcoitak", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return "";
    }

    public void setAdExtraData(String str) {
        this.LIZIZ = str;
    }

    public void setAdId(String str) {
        this.LJ = str;
    }

    public void setAdxCoinLiveRoom(boolean z) {
        this.LJFF = z;
    }

    public void setAdxCoinTaskInfo(String str) {
        this.LJI = str;
    }

    public void setIesKey(String str) {
        this.LIZ = str;
    }

    public void setIsEnterFromAdType(String str) {
        this.LIZLLL = str;
    }

    public void setIsOtherChannel(String str) {
        this.LIZJ = str;
    }

    public static String LIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new JSONObject(str).optString(str2, "");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.log.mo.liv197", "gvafieadk", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return "";
    }
}
