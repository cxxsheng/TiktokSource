package com.ss.android.ugc.aweme.miniapp_api;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroShareInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class MiniAppManager {
    public static volatile MiniAppManager miniAppManager;
    public JSONObject adJson;
    public MicroShareInfo mMicroShareInfo;
    public MpCommonEvent payResult;
    public GamePayResultListener payResultListener;
    public Map<String, Boolean> shareMaps = new HashMap();
    public String targetClass;
    public String token;

    public interface GamePayResultListener {
        void onGamePayResult();
    }

    public JSONObject getAdJson() {
        return this.adJson;
    }

    public MicroShareInfo getMicroShareInfo() {
        return this.mMicroShareInfo;
    }

    public MpCommonEvent getPayResult() {
        return this.payResult;
    }

    public GamePayResultListener getPayResultListener() {
        return this.payResultListener;
    }

    public Map<String, Boolean> getShareMaps() {
        return this.shareMaps;
    }

    public String getTargetClass() {
        return this.targetClass;
    }

    public String getToken() {
        return this.token;
    }

    public static MiniAppManager inst() {
        if (miniAppManager == null) {
            synchronized (MiniAppManager.class) {
                if (miniAppManager == null) {
                    miniAppManager = new MiniAppManager();
                }
            }
        }
        return miniAppManager;
    }

    public void setAdJson(JSONObject jSONObject) {
        this.adJson = jSONObject;
    }

    public void setMicroShareInfo(MicroShareInfo microShareInfo) {
        this.mMicroShareInfo = microShareInfo;
    }

    public void setPayResult(MpCommonEvent mpCommonEvent) {
        this.payResult = mpCommonEvent;
    }

    public void setPayResultListener(GamePayResultListener gamePayResultListener) {
        this.payResultListener = gamePayResultListener;
    }

    public void setTargetClass(String str) {
        this.targetClass = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setGamePayActivityResult(Activity activity) {
        if (this.payResult != null) {
            Intent intent = new Intent();
            intent.putExtra("pay_key_result_params", this.payResult);
            activity.setResult(-1, intent);
        }
    }
}
