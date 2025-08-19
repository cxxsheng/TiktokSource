package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497320oxT;
import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowInsetsController;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_getStatusStyleMode {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497320oxT() { // from class: X.0oxX
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Window window;
                boolean z;
                String str;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null && (window = ownerActivity.getWindow()) != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        WindowInsetsController insetsController = window.getInsetsController();
                        if (insetsController != null) {
                            if ((insetsController.getSystemBarsAppearance() & 8) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1497330oxU.class));
                            InterfaceC1497330oxU interfaceC1497330oxU = (InterfaceC1497330oxU) xBaseModelCreateXModel;
                            if (z) {
                                str = "dark";
                            } else {
                                str = "light";
                            }
                            interfaceC1497330oxU.setStatusFontMode(str);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            return;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "wic is null", null, 4, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Build.VERSION.SDK_INT < Build.VERSION_CODES.R", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "window is null", null, 4, null);
            }
        };
    }
}
