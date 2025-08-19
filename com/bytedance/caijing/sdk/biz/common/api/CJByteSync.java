package com.bytedance.caijing.sdk.biz.common.api;

import android.util.Log;
import com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CJByteSync {
    public static final CJByteSync LIZ = new CJByteSync();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(212));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(213));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(211));

    public final void onReceiveGeneralByteSyncEvent(final String bizLine, final String action, final long j, final long j2, final long j3, final JSONObject jSONObject) {
        CJHostService cJHostService;
        IHostEnvController envController;
        Intrinsics.checkNotNullParameter(bizLine, "bizLine");
        Intrinsics.checkNotNullParameter(action, "action");
        ALogService aLogService = (ALogService) LIZJ.getValue();
        if (aLogService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receiveSyncEvent: bizLine = ");
            sb.append(bizLine);
            sb.append(", action = ");
            sb.append(action);
            sb.append(", createTime = ");
            sb.append(j);
            sb.append(", activeInterval = ");
            sb.append(j2);
            sb.append(", configId = ");
            sb.append(j3);
            aLogService.i("CJByteSync", StringBuilderCache.release(sb));
        }
        if (Intrinsics.areEqual("newcjpaysdk", bizLine) && (cJHostService = (CJHostService) LIZIZ.getValue()) != null && (envController = cJHostService.getEnvController()) != null) {
            envController.ensureCJPluginEnvReady("CJByteSync", new CJCallback<PluginState>() { // from class: com.bytedance.caijing.sdk.biz.common.api.CJByteSync$onReceiveSettingsPushEvent$1
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) throws JSONException {
                    CJHostService cJHostService2;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.isSuccess()) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            String str = bizLine;
                            String str2 = action;
                            long j4 = j;
                            long j5 = j2;
                            long j6 = j3;
                            JSONObject jSONObject3 = jSONObject;
                            jSONObject2.put("biz_line", str);
                            jSONObject2.put("action", str2);
                            jSONObject2.put("create_time", j4);
                            jSONObject2.put("active_interval", j5);
                            jSONObject2.put("config_id", j6);
                            jSONObject2.put("payload", jSONObject3);
                            CJByteSync.LIZ.getClass();
                            CJCommonApiService cJCommonApiService = (CJCommonApiService) CJByteSync.LIZLLL.getValue();
                            if (cJCommonApiService != null) {
                                cJCommonApiService.onReceiveSettingsPushEvent(jSONObject2);
                                return;
                            }
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.cai.sd.biz.com.api.CJByteSync$onReceiveSettingsPushEvent$1", "ores", "org/json/JSONException", ProfileManager.VERSION);
                            CJByteSync.LIZ.getClass();
                            ALogService aLogService2 = (ALogService) CJByteSync.LIZJ.getValue();
                            if (aLogService2 != null) {
                                aLogService2.e("CJByteSync", Log.getStackTraceString(e));
                                return;
                            }
                            return;
                        }
                    }
                    CJByteSync.LIZ.getClass();
                    ALogService aLogService3 = (ALogService) CJByteSync.LIZJ.getValue();
                    if (aLogService3 != null) {
                        aLogService3.i("CJByteSync", "onReceiveSettingsPushEvent, plugin not ready");
                    }
                    if ((Intrinsics.areEqual(action, "fetch_settings") || Intrinsics.areEqual(action, "update_settings")) && (cJHostService2 = (CJHostService) CJByteSync.LIZIZ.getValue()) != null) {
                        cJHostService2.storeStringInHostRepo("push_msg_fetch_settings_lose", "true");
                    }
                }
            });
        }
    }
}
