package com.bytedance.xbridge.cn.gen;

import X.C1GR5;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.ies.ugc.aweme.hunter.background_js.ErrorType;
import com.bytedance.ies.ugc.aweme.hunter.background_js.cache_pool.HunterBackgroundRuntimeCachePool;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class xbridge3_Creator_hunter_createJSBackgroundRuntime {
    public static IDLXBridgeMethod create() {
        return new C1GR5() { // from class: X.1GRB
            /* JADX WARN: Type inference failed for: r0v8, types: [X.1GRC] */
            /* JADX WARN: Type inference failed for: r0v9, types: [T, X.1GSN] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                Map<String, Object> initialData;
                Map<String, Object> globalProps;
                C1GR6 params = (C1GR6) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                HunterBackgroundRuntimeCachePool hunterBackgroundRuntimeCachePool = C1GSL.LIZ;
                String scriptSchema = params.getScriptSchema();
                C1BZV c1bzv = new C1BZV();
                C1GRA presetData = params.getPresetData();
                String cacheKey = null;
                if (presetData != null) {
                    initialData = presetData.getInitialData();
                } else {
                    initialData = null;
                }
                C1GRA presetData2 = params.getPresetData();
                if (presetData2 != null) {
                    globalProps = presetData2.getGlobalProps();
                } else {
                    globalProps = null;
                }
                if (initialData != null) {
                    c1bzv.LIZIZ = MapsKt__MapsKt.toMap(initialData);
                }
                if (globalProps != null) {
                    c1bzv.LIZ = MapsKt__MapsKt.toMap(globalProps);
                }
                C1GRD c1grd = new C1GRD();
                C1GR9 config = params.getConfig();
                if (config != null) {
                    cacheKey = config.getCacheKey();
                }
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(cacheKey)) {
                    c1grd.LIZ = cacheKey;
                }
                objectRef.element = C1GSL.LIZ(scriptSchema, c1bzv, c1grd, new C1GRE() { // from class: X.1GRC
                    @Override // X.C1GRE
                    public final void onRuntimeReady() throws JSONException {
                        String str;
                        C1GSN c1gsn = objectRef.element;
                        if (c1gsn != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("aaa", "bbb");
                            c1gsn.LIZIZ("test_event", jSONObject);
                        }
                        CompletionBlock<C1GR8> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C1GR8.class));
                        C1GR8 c1gr8 = (C1GR8) xBaseModelCreateXModel;
                        C1GSN c1gsn2 = objectRef.element;
                        if (c1gsn2 != null) {
                            str = c1gsn2.b;
                        } else {
                            str = null;
                        }
                        c1gr8.setContainerID(str);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }

                    @Override // X.C1GRE
                    public final void LIZ(ErrorType errorType, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorType, "errorType");
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        CompletionBlock<C1GR8> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C1GR8.class));
                        C1GR8 c1gr8 = (C1GR8) xBaseModelCreateXModel;
                        c1gr8.setErrorType(errorType.toString());
                        c1gr8.setErrorMessage(errorMessage);
                        completionBlock.onFailure(0, "", (XBaseResultModel) xBaseModelCreateXModel);
                    }
                });
            }
        };
    }
}
