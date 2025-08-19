package com.bytedance.android.marketing.sdk.impl;

import X.C2339211Gai;
import X.C496101pk;
import X.InterfaceC618620O8b;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.marketing.sdk.api.IMarketingBridgeService;
import com.bytedance.android.marketing.sdk.impl.MarketingBridgeServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MarketingBridgeServiceImpl implements IMarketingBridgeService {
    public static volatile MarketingBridgeServiceImpl LIZ;

    public static MarketingBridgeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MarketingBridgeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MarketingBridgeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingBridgeService
    public final void performECMarketingBridge(JSONObject params, View view, final Function2<? super Integer, ? super JSONObject, Unit> function2) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString("action");
        Gson gson = C496101pk.LIZ;
        Map mapLIZIZ = C496101pk.LIZIZ(params.optJSONObject("params"));
        Intrinsics.checkNotNull(strOptString);
        C2339211Gai.LIZ(strOptString, LIZJ(view, strOptString, mapLIZIZ), new InterfaceC618620O8b() { // from class: X.0Fyg
            @Override // X.InterfaceC618620O8b
            public final void onSuccess() {
                Function2<Integer, JSONObject, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(1, MarketingBridgeServiceImpl.LIZLLL(this, 0, null, null, 7));
                }
            }

            @Override // X.InterfaceC618620O8b
            public final void LIZ(JSONObject jSONObject) {
                Function2<Integer, JSONObject, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(1, MarketingBridgeServiceImpl.LIZLLL(this, 0, null, jSONObject, 3));
                }
            }

            @Override // X.InterfaceC618620O8b
            public final void onFailed(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Function2<Integer, JSONObject, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(1, MarketingBridgeServiceImpl.LIZLLL(this, -1, msg, null, 4));
                }
            }
        });
    }

    public static Map LIZJ(View view, String str, Map map) {
        boolean z;
        Object obj;
        String string;
        BcmParams bcmParamsFromMap;
        IHybridHostABService hostAB;
        if (view != null && map != null) {
            try {
                if (Intrinsics.areEqual(str, "ecom.marketing.open") || Intrinsics.areEqual(str, "ecom.marketing.openSchema")) {
                    IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                    boolean z2 = true;
                    if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && hostAB.LIZIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && (obj = map.get("btm")) != null && (string = obj.toString()) != null) {
                        Object obj2 = map.get("bcm");
                        if (obj2 instanceof JSONObject) {
                            bcmParamsFromMap = BcmParams.Companion.fromJSON((JSONObject) obj2);
                        } else {
                            bcmParamsFromMap = null;
                            Map<String, ? extends Object> map2 = null;
                            if (obj2 instanceof Map) {
                                BcmParams.Companion companion = BcmParams.Companion;
                                if (obj2 instanceof Map) {
                                    map2 = (Map) obj2;
                                }
                                bcmParamsFromMap = companion.fromMap(map2);
                            }
                        }
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via(view);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(string, pageFinderVia, bcmParamsFromMap);
                        if (strCreateJumpSourceBtmToken != null && strCreateJumpSourceBtmToken.length() != 0) {
                            z2 = false;
                        }
                        if (!z2) {
                            Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                            mutableMap.put("btm_token", strCreateJumpSourceBtmToken);
                            return mutableMap;
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return map;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.mar25", "geandabtmtoktp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return map;
            }
        }
        return map;
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingBridgeService
    public final void LIZ(String actionName, Map<String, ? extends Object> map, View view, final Function3<? super Integer, ? super String, ? super JSONObject, Unit> function3) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        C2339211Gai.LIZ(actionName, LIZJ(view, actionName, map), new InterfaceC618620O8b() { // from class: X.0Fye
            @Override // X.InterfaceC618620O8b
            public final void onSuccess() {
                Function3<Integer, String, JSONObject, Unit> function32 = function3;
                if (function32 != null) {
                    function32.invoke(0, null, null);
                }
            }

            @Override // X.InterfaceC618620O8b
            public final void LIZ(JSONObject jSONObject) {
                Function3<Integer, String, JSONObject, Unit> function32 = function3;
                if (function32 != null) {
                    function32.invoke(0, null, jSONObject);
                }
            }

            @Override // X.InterfaceC618620O8b
            public final void onFailed(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Function3<Integer, String, JSONObject, Unit> function32 = function3;
                if (function32 != null) {
                    function32.invoke(-1, msg, null);
                }
            }
        });
    }

    public static JSONObject LIZLLL(MarketingBridgeServiceImpl marketingBridgeServiceImpl, int i, String str, JSONObject jSONObject, int i2) throws JSONException {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            jSONObject = null;
        }
        marketingBridgeServiceImpl.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("state", i);
        jSONObject2.put("err_msg", str);
        jSONObject2.put("data", jSONObject);
        return jSONObject2;
    }
}
