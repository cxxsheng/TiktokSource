package com.bytedance.xbridge.cn.gen;

import X.AbstractC516100K5t;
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
public class xbridge3_Creator_removeMultiProcessStorageItem {
    public static IDLXBridgeMethod create() {
        return new AbstractC516100K5t() { // from class: X.0K6Y
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Context applicationContext;
                InterfaceC516130K5w params = (InterfaceC516130K5w) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null && (applicationContext = ownerActivity.getApplicationContext()) != null) {
                    ExecutorService executorService = C516170K6a.LIZ;
                    C516170K6a.LIZ(new ALambdaS537S0200000_12(applicationContext, params, 9), new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 49));
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "failed, activity is null", null, 4, null);
            }
        };
    }
}
