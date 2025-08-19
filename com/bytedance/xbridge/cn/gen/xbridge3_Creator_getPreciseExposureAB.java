package com.bytedance.xbridge.cn.gen;

import X.AbstractC535001w1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes.dex */
public class xbridge3_Creator_getPreciseExposureAB {
    public static IDLXBridgeMethod create() {
        return new AbstractC535001w1() { // from class: X.01w3
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
                JsonElement jsonElement;
                InterfaceC535101w2 params = (InterfaceC535101w2) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.getKeys().isEmpty()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "keys is empty", null, 4, null);
                    return;
                }
                HashMap map = new HashMap();
                try {
                    for (InterfaceC535301w4 interfaceC535301w4 : params.getKeys()) {
                        JsonObject jsonObjectLIZJ = C02EM.LJ.LIZJ();
                        if (jsonObjectLIZJ != null && (jsonElement = jsonObjectLIZJ.get(interfaceC535301w4.getKey())) != null) {
                            String key = interfaceC535301w4.getKey();
                            Object obj = FormatExtensionKtKt.toJSONObject(jsonElement).get("val");
                            if (obj == null) {
                                obj = "null";
                            }
                            map.put(key, obj);
                        }
                        if (interfaceC535301w4.getExposure()) {
                            C02EF c02ef = C02EF.LJIIIIZZ;
                            String key2 = interfaceC535301w4.getKey();
                            c02ef.getClass();
                            C02EF.LJIIIZ(key2);
                        }
                    }
                    if (map.isEmpty()) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "get value fail, value is null", null, 4, null);
                        return;
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC534901w0.class));
                    ((InterfaceC534901w0) xBaseModelCreateXModel).setResults(map);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.get110", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get value fail : ");
                    sb.append(e.getMessage());
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
                }
            }
        };
    }
}
