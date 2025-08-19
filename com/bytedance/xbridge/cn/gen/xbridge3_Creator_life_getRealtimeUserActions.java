package com.bytedance.xbridge.cn.gen;

import X.AbstractC515990K5i;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.common.ai.NearbyClientAiManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class xbridge3_Creator_life_getRealtimeUserActions {
    public static IDLXBridgeMethod create() {
        return new AbstractC515990K5i() { // from class: X.0cCF
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC516010K5k params = (InterfaceC516010K5k) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC515990K5i() { // from class: X.0cCG
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        public final void handle(IBDXBridgeContext bridgeContext2, XBaseParamModel params2, CompletionBlock callback2) {
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            C1014810cPE.LIZ().getGrouponClientAiService().getClass();
                        }
                    };
                    C1014810cPE.LIZ().getGrouponClientAiService().getClass();
                    return;
                }
                NearbyClientAiManager nearbyClientAiManager = NearbyClientAiManager.LIZ;
                C13DW c13dw = (C13DW) NearbyClientAiManager.LJI.getValue();
                C13DY c13dy = new C13DY() { // from class: X.0Jlm
                    @Override // X.C13DY
                    public final void onResult(JSONObject jSONObject) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        Log log = Log.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onResult...result = ");
                        sb.append(jSONObject);
                        log.d("life.getRealtimeUserActions", StringBuilderCache.release(sb));
                        CompletionBlock<InterfaceC515980K5h> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC515980K5h.class));
                        InterfaceC515980K5h interfaceC515980K5h = (InterfaceC515980K5h) xBaseModelCreateXModel;
                        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        }
                        interfaceC515980K5h.setRealtimeUserActions(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                };
                String featureCollection = params.getFeatureCollection();
                String scene = params.getScene();
                if (scene == null) {
                    scene = "";
                }
                c13dw.LIZ(c13dy, featureCollection, scene, params.getStrategy(), null);
            }
        };
    }
}
