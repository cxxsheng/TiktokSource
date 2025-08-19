package com.ss.android.ugc.aweme.pitaya;

import X.C0TIT;
import X.C3154014b;
import X.InterfaceC744940T3x;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class PublishPitayaHelper {
    public static final String LIZ = String.valueOf(AppContextManager.INSTANCE.getAppId());

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0TIT c0tit = C0TIT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishPitayaHelper ==> ");
        sb.append(msg);
        ToolsLogUtil.i(c0tit, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZIZ(final InterfaceC744940T3x data, final String scene, final Function1<? super Boolean, Unit> callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prePublishInference scene: ");
        sb.append(scene);
        LIZ(StringBuilderCache.release(sb));
        if (!C3154014b.LIZ()) {
            LIZ("pitaya enable false");
            callback.invoke(Boolean.FALSE);
            return;
        }
        Lazy lazy = ToolsPitayaPrePublishMock.LIZ;
        if (((Number) lazy.getValue()).intValue() == 0) {
            PTYTaskData pTYTaskData = new PTYTaskData(new JSONObject());
            final long jCurrentTimeMillis = System.currentTimeMillis();
            PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, "publish_predict", 1.0f);
            IPitayaCore core = PitayaCoreFactory.getCore(LIZ);
            if (core.isReady()) {
                core.runTask("tools_publish_predict", pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.pitaya.PublishPitayaHelper$prePublishInference$1
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z2, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                        String strOptString;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        boolean zOptBoolean;
                        int code;
                        JSONObject params;
                        JSONObject params2;
                        String version;
                        JSONObject params3;
                        JSONObject params4;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("prePublishInference onResult===>  success:");
                        sb2.append(z2);
                        sb2.append(" error: ");
                        sb2.append(pTYError);
                        sb2.append(" outputDataPTY:");
                        sb2.append(pTYTaskData2);
                        sb2.append(" packageInfo: ");
                        sb2.append(pTYPackageInfo);
                        PublishPitayaHelper.LIZ(StringBuilderCache.release(sb2));
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        PublishPitayaResult publishPitayaResult = new PublishPitayaResult(false, null, null, null, null, null, 0L, false, 0);
                        String str = scene;
                        publishPitayaResult.setSuccess(z2);
                        publishPitayaResult.setDuration(jCurrentTimeMillis2);
                        publishPitayaResult.setScene(str);
                        publishPitayaResult.setBusinessName("tools_publish_predict");
                        String str2 = "";
                        if (pTYTaskData2 == null || (params4 = pTYTaskData2.getParams()) == null || (strOptString = params4.optString("input")) == null) {
                            strOptString = "";
                        }
                        publishPitayaResult.setModelInput(strOptString);
                        if (pTYTaskData2 == null || (params3 = pTYTaskData2.getParams()) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params3)) == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        }
                        publishPitayaResult.setModelOutPut(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        if (pTYPackageInfo != null && (version = pTYPackageInfo.getVersion()) != null) {
                            str2 = version;
                        }
                        publishPitayaResult.setModelVersion(str2);
                        boolean zOptBoolean2 = false;
                        if (pTYTaskData2 != null && (params2 = pTYTaskData2.getParams()) != null) {
                            zOptBoolean = params2.optBoolean("publish_predict");
                        } else {
                            zOptBoolean = false;
                        }
                        publishPitayaResult.setPublishResult(zOptBoolean);
                        if (pTYError != null) {
                            code = pTYError.getCode();
                        } else {
                            code = 0;
                        }
                        publishPitayaResult.setErrorCode(code);
                        data.Pk(publishPitayaResult);
                        String str3 = PublishPitayaHelper.LIZ;
                        InterfaceC744940T3x data2 = data;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        CreativeMonitorExperiment.LJII("tools_client_ai_result", new ALambdaS491S0200000_18(data2, publishPitayaResult, 19));
                        if (z2) {
                            if (pTYTaskData2 != null && (params = pTYTaskData2.getParams()) != null) {
                                zOptBoolean2 = params.optBoolean("publish_predict");
                            }
                            callback.invoke(Boolean.valueOf(zOptBoolean2));
                            return;
                        }
                        callback.invoke(Boolean.FALSE);
                    }
                });
                return;
            } else {
                LIZ("pitaya is not ready return false");
                callback.invoke(Boolean.FALSE);
                return;
            }
        }
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        data.Pk(new PublishPitayaResult(z, scene, "tools_publish_predict", "", "", "", 0L, true, 0));
        callback.invoke(Boolean.valueOf(z));
    }
}
