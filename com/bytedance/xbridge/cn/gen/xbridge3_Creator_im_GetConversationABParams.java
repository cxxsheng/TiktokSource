package com.bytedance.xbridge.cn.gen;

import X.C0K87;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.ss.android.ugc.aweme.im.service.experiment.MessageTabPerfKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_im_GetConversationABParams {
    public static IDLXBridgeMethod create() {
        return new C0K87() { // from class: X.0K8A
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0K88 params = (C0K88) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
                Map<String, String> mapLIZ = C531960Kmt.LIZ.LIZ(params.getConversationID());
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                    if (params.getAbKeys().contains(entry.getKey())) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                linkedHashMap.putAll(linkedHashMap2);
                IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET_SPACE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ImGetConversationABParamsMethod request: ");
                sb.append(params.getAbKeys());
                sb.append(", result: ");
                sb.append(linkedHashMap);
                sb.append(", thread: ");
                sb.append(MessageTabPerfKt.isMainThread());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new XBaseResultModel() { // from class: X.01pi
                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return linkedHashMap;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(linkedHashMap);
                    }
                }, null, 2, null);
            }
        };
    }
}
