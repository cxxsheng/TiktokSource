package com.ss.android.ugc.aweme.rank.impl.common;

import X.C13EK;
import X.C13EO;
import X.C13EP;
import X.C13EQ;
import X.C13G5;
import X.C13G8;
import X.C13GF;
import X.InterfaceC938120aPX;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PitayaTaskDepend implements C13EO {
    public static final PitayaTaskDepend LIZ = new PitayaTaskDepend();

    @Override // X.C13EO
    public final void LIZJ(C13G5 taskParams, C13G8 callback) {
        Intrinsics.checkNotNullParameter(taskParams, "taskParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.C13EO
    public final void LIZ(String appId, String business, final C13EP messageHandler) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register message handler: business ");
        sb.append(business);
        Log.d("dolphin_feature", StringBuilderCache.release(sb));
        PitayaCoreFactory.getCore(appId).registerMessageHandler(business, new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.rank.impl.common.PitayaTaskDepend$registerMessageHandler$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return messageHandler.onMessage(message);
            }
        });
    }

    @Override // X.C13EO
    public final void LIZIZ(C13EQ runTaskModel, JSONObject param, final C13GF callback) {
        Intrinsics.checkNotNullParameter(runTaskModel, "runTaskModel");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        String str = runTaskModel.LIZ;
        if (str == null) {
            str = "";
        }
        core.runTask(str, new PTYTaskData(param), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.rank.impl.common.PitayaTaskDepend$runTask$2
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                JSONObject params;
                Object objCreateFailure;
                if (pTYError != null && pTYError.getCode() != 0) {
                    InterfaceC938120aPX interfaceC938120aPX = callback;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PTY error ");
                    sb.append(pTYError);
                    interfaceC938120aPX.onFailed(new Exception(StringBuilderCache.release(sb)));
                    return;
                }
                InterfaceC938120aPX interfaceC938120aPX2 = callback;
                JsonObject jsonObject = new JsonObject();
                if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                    try {
                        jsonObject.add("rst", new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params)));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.com.pit8", "glerst", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                if (pTYError != null) {
                    jsonObject.addProperty("err_info", pTYError.toString());
                }
                interfaceC938120aPX2.LIZ(jsonObject);
            }
        });
    }

    @Override // X.C13EO
    public final void LIZLLL(String appId, String business, final C13EK c13ek) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(business, "business");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register bridge: business ");
        sb.append(business);
        Log.d("dolphin_bridge", StringBuilderCache.release(sb));
        PitayaCoreFactory.getCore(appId).registerApplogRunEventCallback(business, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.rank.impl.common.PitayaTaskDepend$registerAppLogCallback$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                JSONObject params;
                C13EK c13ek2 = c13ek;
                if (c13ek2 != null) {
                    if (pTYError != null) {
                        pTYError.getCode();
                    }
                    if (pTYTaskData != null) {
                        params = pTYTaskData.getParams();
                    } else {
                        params = null;
                    }
                    if (pTYPackageInfo != null) {
                        pTYPackageInfo.getName();
                    }
                    c13ek2.onResult(z, params);
                }
            }
        });
    }
}
