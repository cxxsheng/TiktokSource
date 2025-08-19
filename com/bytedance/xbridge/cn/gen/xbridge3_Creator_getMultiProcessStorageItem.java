package com.bytedance.xbridge.cn.gen;

import X.AbstractC515940K5d;
import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_getMultiProcessStorageItem {
    public static IDLXBridgeMethod create() {
        return new AbstractC515940K5d() { // from class: X.0K6X
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Context applicationContext;
                InterfaceC515960K5f params = (InterfaceC515960K5f) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null && (applicationContext = ownerActivity.getApplicationContext()) != null) {
                    ExecutorService executorService = C516170K6a.LIZ;
                    C516170K6a.LIZ(new ALambdaS537S0200000_12(applicationContext, params, 8), new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 48));
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "failed, activity is null", null, 4, null);
            }
        };
    }
}
