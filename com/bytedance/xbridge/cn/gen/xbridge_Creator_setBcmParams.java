package com.bytedance.xbridge.cn.gen;

import android.view.View;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.btm.bridge.method.MethodCallback;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge_Creator_setBcmParams {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0pPS
            public final String a = "setBcmParams";
            public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final XBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
                View viewObtainView;
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null) {
                    viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
                } else {
                    viewObtainView = null;
                }
                BcmSDK bcmSDK = BcmSDK.LIZIZ;
                PageFinder pageFinderVia = PageFinder.via(viewObtainView);
                Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(view)");
                Map<String, ? extends Object> map = xReadableMap.toMap();
                bcmSDK.getClass();
                if (BcmSDK.LIZ.setBcmParams(pageFinderVia, map)) {
                    MethodCallback.INSTANCE.onSuccess(this, callback, new LinkedHashMap());
                } else {
                    MethodCallback.INSTANCE.onFailure(this, callback, "failed");
                }
            }
        };
    }
}
