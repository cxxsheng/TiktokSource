package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatALogHelper;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckydogShowActivityRewardVideoAd {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0gBz
            public final String a = "luckydogShowActivityRewardVideoAd";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                long currentTimeStamp;
                C1160390gC2.LIZ.set(false);
                C1160390gC2.LIZIZ.set(false);
                C1160390gC2.LIZJ = 1;
                C1160390gC2.LIZLLL = 0;
                JSONObject jSONObjectXReadableMapToJSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap);
                String strOptString = jSONObjectXReadableMapToJSONObject.optString("group");
                String strOptString2 = jSONObjectXReadableMapToJSONObject.optString("task_id");
                String strOptString3 = jSONObjectXReadableMapToJSONObject.optString("task_key");
                String strOptString4 = jSONObjectXReadableMapToJSONObject.optString("ad_rit");
                String strOptString5 = jSONObjectXReadableMapToJSONObject.optString("ad_alias_position");
                int iOptInt = jSONObjectXReadableMapToJSONObject.optInt("amount");
                ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
                if (iLuckyDogService != null) {
                    currentTimeStamp = iLuckyDogService.getCurrentTimeStamp();
                } else {
                    currentTimeStamp = 0;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("task_key", strOptString3);
                    jSONObject.put("ad_rit", strOptString4);
                    jSONObject.put("ad_alias_position", strOptString5);
                    jSONObject.put("current_time_millis", currentTimeStamp);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "enterExcitingVideoAd", "org/json/JSONException", ProfileManager.VERSION);
                    e.getMessage();
                }
                C1156380g5Z.onAppLogEvent("ug_sdk_luckydog_reward_video_start", jSONObject);
                if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5)) {
                    String strOptString6 = jSONObjectXReadableMapToJSONObject.optString("amount_type", "");
                    String strOptString7 = jSONObjectXReadableMapToJSONObject.optString("token", "");
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(strOptString7);
                    Activity curActivity = getCurActivity();
                    C1160370gC0 c1160370gC0 = new C1160370gC0(strOptString7, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, c1151110fx4);
                    if (!TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5)) {
                        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                        InterfaceC1160030gBS checkAndInitConfig = luckyCatConfigManager.getCheckAndInitConfig();
                        C1160400gC3 c1160400gC3 = new C1160400gC3(curActivity, strOptString4, strOptString5, strOptString, strOptString2, strOptString3, iOptInt, strOptString6, jSONObjectXReadableMapToJSONObject, copyOnWriteArrayList, c1160370gC0);
                        LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                        luckyCatConfigManager2.getLuckyCatShowActivityAdConfig();
                        if (checkAndInitConfig != null) {
                            checkAndInitConfig.LIZ(c1160400gC3);
                            return;
                        } else {
                            C18PR.LIZ(curActivity, strOptString4, strOptString5, strOptString, strOptString2, strOptString3, iOptInt, strOptString6, jSONObjectXReadableMapToJSONObject, copyOnWriteArrayList, c1160370gC0);
                            return;
                        }
                    }
                    c1160370gC0.LIZ(3, 0, "ad_rit、ad_alias_position参数有空值");
                    return;
                }
                C1156380g5Z.LJIIIIZZ(0, 3, strOptString3, strOptString4, strOptString5, "task_key、ad_rit、ad_alias_position参数有空值");
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("error_code", 3);
                    jSONObject2.put("error_msg", "input_params_empty");
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.ad.luc59", "h", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyCatALogHelper luckyCatALogHelper = LuckyCatALogHelper.LJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LuckyDogShowActivityAdXBridge, e: ");
                    sb.append(e2.getMessage());
                    String strRelease = StringBuilderCache.release(sb);
                    luckyCatALogHelper.getClass();
                    LuckyCatALogHelper.LIZ(4, "LuckyDogShowActivityAdXBridge", strRelease);
                }
                c1151110fx4.LIZ(1, jSONObject2, "failed");
            }
        };
    }
}
