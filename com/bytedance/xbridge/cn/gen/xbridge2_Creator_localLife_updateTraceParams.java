package com.bytedance.xbridge.cn.gen;

import X.AbstractC1015920cR1;
import android.view.View;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge2_Creator_localLife_updateTraceParams {
    public static IDLXBridgeMethod create() {
        return new AbstractC1015920cR1() { // from class: X.0cR0
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                View viewObtainView;
                Map linkedHashMap;
                Map linkedHashMap2;
                Map linkedHashMap3;
                Map linkedHashMap4;
                InterfaceC1015940cR3 params = (InterfaceC1015940cR3) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null && (viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory)) != null) {
                    if (Intrinsics.areEqual((Object) params.getScope(), (Object) 0)) {
                        Map<String, Object> sourceParams = params.getParams().getSourceParams();
                        if (sourceParams == null || (linkedHashMap3 = MapsKt__MapsKt.toMutableMap(sourceParams)) == null) {
                            linkedHashMap3 = new LinkedHashMap();
                        }
                        Map<String, Object> normalParams = params.getParams().getNormalParams();
                        if (normalParams == null || (linkedHashMap4 = MapsKt__MapsKt.toMutableMap(normalParams)) == null) {
                            linkedHashMap4 = new LinkedHashMap();
                        }
                        SimpleTrace.LJFF(viewObtainView, new C970520bFn(linkedHashMap3, linkedHashMap4), 0);
                    } else if (Intrinsics.areEqual((Object) params.getScope(), (Object) 1)) {
                        Map<String, Object> sourceParams2 = params.getParams().getSourceParams();
                        if (sourceParams2 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(sourceParams2)) == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        Map<String, Object> normalParams2 = params.getParams().getNormalParams();
                        if (normalParams2 == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(normalParams2)) == null) {
                            linkedHashMap2 = new LinkedHashMap();
                        }
                        SimpleTrace.LJFF(viewObtainView, new C970520bFn(linkedHashMap, linkedHashMap2), 1);
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1015950cR4.class), null, 2, null);
            }
        };
    }
}
