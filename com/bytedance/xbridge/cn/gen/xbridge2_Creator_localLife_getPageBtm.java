package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493110oqg;
import android.view.View;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_localLife_getPageBtm {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493110oqg() { // from class: X.0oqh
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Map<String, ? extends Object> linkedHashMap;
                View viewObtainView;
                InterfaceC1493130oqi params = (InterfaceC1493130oqi) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null && (viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory)) != null) {
                    linkedHashMap = C1008860cFd.LJIIIZ(viewObtainView, params.getBtmCD());
                } else {
                    linkedHashMap = null;
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1493100oqf.class);
                InterfaceC1493100oqf interfaceC1493100oqf = (InterfaceC1493100oqf) xBaseModelCreateXModel;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                interfaceC1493100oqf.setBtmInfo(linkedHashMap);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
