package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C20013413Cf;
import X.InterfaceC20013313Ce;
import X.InterfaceC20013713Ci;
import Y.AObjectS131S0000000_40;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.rank.FeedAdVideoStrategyConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS24S1101000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AdModelServiceImpl implements InterfaceC20013713Ci {
    public static final AdModelServiceImpl LIZ = new AdModelServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(207));

    public static void LIZJ(final String str, final Function1 function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("run task: itemId: ");
        sb.append(str);
        Log.d("dolphin_feature", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("item_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.se.adm3", "ruquisliipre7ta", "org/json/JSONException", ProfileManager.VERSION);
            }
            core.runTask("douyin_ad_video_playtime_predict", new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.service.AdModelServiceImpl$runQuickSlideIIPredictTask$2
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                    Integer numValueOf;
                    JSONObject params;
                    JSONObject params2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("quick slide result: success: ");
                    sb2.append(z);
                    sb2.append(", error: ");
                    JSONObject params3 = null;
                    if (pTYError != null) {
                        numValueOf = Integer.valueOf(pTYError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(", output: ");
                    if (pTYTaskData != null) {
                        params = pTYTaskData.getParams();
                    } else {
                        params = null;
                    }
                    sb2.append(params);
                    Log.d("dolphin_feature", StringBuilderCache.release(sb2));
                    AdModelServiceImpl adModelServiceImpl = AdModelServiceImpl.LIZ;
                    InterfaceC20013313Ce interfaceC20013313Ce = (InterfaceC20013313Ce) AdModelServiceImpl.LIZIZ.getValue();
                    String str2 = str;
                    if (pTYTaskData != null) {
                        params2 = pTYTaskData.getParams();
                    } else {
                        params2 = null;
                    }
                    interfaceC20013313Ce.LIZ(str2, params2);
                    Function1<JSONObject, Unit> function12 = function1;
                    if (function12 != null) {
                        if (pTYTaskData != null) {
                            params3 = pTYTaskData.getParams();
                        }
                        function12.invoke(params3);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC20013713Ci
    public final void LIZ(int i, String itemId, AObjectS131S0000000_40 aObjectS131S0000000_40) throws JSONException {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        JSONObject jSONObjectLIZIZ = ((InterfaceC20013313Ce) LIZIZ.getValue()).LIZIZ(itemId);
        if (jSONObjectLIZIZ != null) {
            LIZIZ(jSONObjectLIZIZ, i, itemId, aObjectS131S0000000_40);
        } else {
            LIZJ(itemId, new ALambdaS24S1101000_33(i, (int) itemId, (String) aObjectS131S0000000_40, (Function1<? super String, Unit>) 1));
        }
    }

    public static void LIZIZ(JSONObject jSONObject, int i, String str, Function1 function1) throws JSONException {
        String strLIZLLL;
        if (jSONObject == null) {
            return;
        }
        C20013413Cf c20013413Cf = (C20013413Cf) FeedAdVideoStrategyConfig.LIZIZ.getValue();
        int iOptInt = jSONObject.optInt("predict_time");
        if (iOptInt < c20013413Cf.LIZIZ()) {
            if (i == 1) {
                strLIZLLL = c20013413Cf.LJ();
            } else {
                strLIZLLL = c20013413Cf.LIZJ();
            }
        } else if (iOptInt > c20013413Cf.LJI()) {
            if (i == 1) {
                strLIZLLL = c20013413Cf.LJFF();
            } else {
                strLIZLLL = c20013413Cf.LIZLLL();
            }
        } else {
            return;
        }
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("itemId", str);
            jSONObject2.put("predictLabel", strLIZLLL);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            function1.invoke(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}
