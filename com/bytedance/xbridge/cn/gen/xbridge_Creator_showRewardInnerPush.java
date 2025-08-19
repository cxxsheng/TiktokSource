package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.awemepushapi.IRewardInnerPushService;
import com.ss.android.ugc.push.permission_dialog.pushnotification.RewardInnerPushServiceImpl;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_showRewardInnerPush {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0ekt
            public final String a = "showRewardInnerPush";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException, NumberFormatException {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    String string = params.getString("popup");
                    String string2 = params.getString("task_id");
                    String string3 = params.getString("award_info");
                    if (string != null && string.length() != 0 && string2 != null && string2.length() != 0 && string3 != null && string3.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the taskId is ");
                        sb.append(string2);
                        sb.append(" the popup is ");
                        sb.append(string);
                        sb.append(" rewards is ");
                        sb.append(string3);
                        ALog.i("ShowRewardInnerPushMethod", StringBuilderCache.release(sb));
                        C970070bF4 c970070bF4 = (C970070bF4) new Gson().fromJson(string, C970070bF4.class);
                        JSONObject jSONObject = new JSONObject(string3);
                        String strOptString = jSONObject.optString("award_count", "0");
                        int iOptInt = jSONObject.optInt("award_type", 0);
                        if (iOptInt == 2) {
                            i = 10000;
                        } else {
                            i = 100;
                        }
                        Intrinsics.checkNotNull(strOptString);
                        float f = Float.parseFloat(strOptString);
                        int i2 = (int) (i * f);
                        String strOptString2 = jSONObject.optString("id", "");
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new C1105140ekv(strOptString2, Integer.valueOf(i2), Integer.valueOf(iOptInt)));
                        C1105170eky c1105170eky = new C1105170eky(null, c970070bF4, arrayList, null, null, null);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("originAmount", strOptString);
                        jSONObject2.put("floatAmount", Float.valueOf(f));
                        jSONObject2.put("awardAmount", i2);
                        jSONObject2.put("awardType", iOptInt);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_reward_inner_push_jsb_result", jSONObject2, "com.ss.android.ugc.aweme.campaign_impl.bridges.ShowRewardInnerPushMethod", "com.ss.android.ugc.aweme.campaign_impl.bridges.ShowRewardInnerPushMethod", "handle", "(Lcom/bytedance/ies/xbridge/XReadableMap;Lcom/bytedance/ies/xbridge/XBridgeMethod$Callback;Lcom/bytedance/ies/xbridge/XBridgePlatformType;)V", "0");
                        IRewardInnerPushService iRewardInnerPushServiceLIZ = RewardInnerPushServiceImpl.LIZ();
                        if (iRewardInnerPushServiceLIZ != null) {
                            iRewardInnerPushServiceLIZ.showPushNotification(c1105170eky, string2, null);
                        }
                        ALog.i("ShowRewardInnerPushMethod", "show reward inner push success");
                        callback.invoke(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "show inner push success")));
                        return;
                    }
                    callback.invoke(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", -3), TuplesKt.to("msg", "invalid params")));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.sho105", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Exception when handle ");
                    sb2.append(e);
                    ALog.e("ShowRewardInnerPushMethod", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Exception when handle ");
                    sb3.append(e);
                    callback.invoke(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", -3), TuplesKt.to("msg", StringBuilderCache.release(sb3))));
                }
            }
        };
    }
}
