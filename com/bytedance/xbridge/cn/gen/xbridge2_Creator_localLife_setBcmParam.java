package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493160oql;
import android.view.View;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_localLife_setBcmParam {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493160oql() { // from class: X.0oqk
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                View viewObtainView;
                boolean zBooleanValue;
                InterfaceC1493170oqm params = (InterfaceC1493170oqm) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null) {
                    viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
                } else {
                    viewObtainView = null;
                }
                Map<String, Object> bcm = params.getBcm();
                Boolean clearOldValue = params.getClearOldValue();
                if (clearOldValue != null) {
                    zBooleanValue = clearOldValue.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (viewObtainView != null) {
                    C1008860cFd.LJIIZILJ(viewObtainView, bcm, null, zBooleanValue);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1493180oqn.class), null, 2, null);
            }
        };
    }
}
