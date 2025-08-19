package com.bytedance.xbridge.cn.gen;

import X.AbstractC1125300fHR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_smart_callNativeSmartServiceMethod {
    public static IDLXBridgeMethod create() {
        return new AbstractC1125300fHR() { // from class: X.0fHU
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                final InterfaceC1125310fHS params = (InterfaceC1125310fHS) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    C19948512ue c19948512ue = new C19948512ue();
                    c19948512ue.LJIIJJI(params.getServiceName(), "serviceName");
                    c19948512ue.LJIIJJI(params.getMethod(), "method");
                    c19948512ue.LJIIJJI(params.getParams(), "params");
                    MLCommonService.Companion.getClass();
                    C03W1.LIZ.callNativeSmartServiceMethod(c19948512ue, new InterfaceC1095640eVb() { // from class: X.0fHQ
                        @Override // X.InterfaceC1095640eVb
                        public final void LIZ(Map<String, ? extends Object> map) {
                            Boolean bool;
                            if (map != null) {
                                InterfaceC1125280fHP interfaceC1125280fHP = (InterfaceC1125280fHP) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1125280fHP.class));
                                if (Intrinsics.areEqual(params.getMethod(), "enable")) {
                                    Object obj = map.get("enable");
                                    if (!(obj instanceof Boolean) || (bool = (Boolean) obj) == null) {
                                        bool = Boolean.FALSE;
                                    }
                                    interfaceC1125280fHP.setEnable(bool);
                                } else {
                                    interfaceC1125280fHP.setResult(map);
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1125280fHP, null, 2, null);
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback, -2, "service method is unable", null, 4, null);
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.idl4.sma52", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "SmartCallNativeSmartServiceMethod";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, message, null, 4, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("smart.callNativeSmartServiceMethod fail, error:");
                    sb.append(e.getMessage());
                    ALog.i("SmartCallNativeSmartServiceMethod", StringBuilderCache.release(sb));
                }
            }
        };
    }
}
