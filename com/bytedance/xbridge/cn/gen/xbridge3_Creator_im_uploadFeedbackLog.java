package com.bytedance.xbridge.cn.gen;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.common.applog.TeaAgent;
import defpackage.c0;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_im_uploadFeedbackLog {
    public static IDLXBridgeMethod create() {
        return new c0() { // from class: X.02be
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                long jCurrentTimeMillis;
                int i;
                String logDirPath;
                InterfaceC663302bc params = (InterfaceC663302bc) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.getHalfHourLog()) {
                    jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    i = 1800;
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    i = 86400;
                }
                long j = jCurrentTimeMillis - i;
                long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
                C663602bf c663602bf = new IALogActiveUploadObserver() { // from class: X.02bf
                    @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
                    public final void flushAlogDataToFile() {
                        try {
                            ALog.asyncFlush();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee2.mon.ImUploadFeedbackLog$handle$uploadObserver$1", "flushAlogDataToFile", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                };
                InterfaceC1286490jTQ interfaceC1286490jTQ = new InterfaceC1286490jTQ() { // from class: X.02bb
                    @Override // X.InterfaceC1286490jTQ
                    public final void LIZ(JSONObject jSONObject, boolean z) {
                        if (z) {
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC663102ba() { // from class: X.02bZ
                                @Override // X.InterfaceC663102ba
                                public final void setDeviceId(String str) {
                                }

                                @Override // X.InterfaceC663102ba
                                public final String getDeviceId() {
                                    return TeaAgent.getServerDeviceId();
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final JSONObject toJSON() throws JSONException {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("device_id", TeaAgent.getServerDeviceId());
                                    return jSONObject2;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final Map<String, Object> convert() {
                                    String serverDeviceId = TeaAgent.getServerDeviceId();
                                    if (serverDeviceId == null) {
                                        serverDeviceId = "";
                                    }
                                    return MapsKt__MapsJVMKt.mapOf(new Pair("device_id", serverDeviceId));
                                }
                            }, null, 2, null);
                        } else {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "fail", null, 4, null);
                        }
                    }
                };
                ALogConfig aLogConfig = ALog.sConfig;
                if (aLogConfig != null) {
                    logDirPath = aLogConfig.getLogDirPath();
                } else {
                    logDirPath = null;
                }
                ApmAgent.activeUploadAlog(logDirPath, j, jCurrentTimeMillis2, "feedback", c663602bf, interfaceC1286490jTQ);
            }
        };
    }
}
