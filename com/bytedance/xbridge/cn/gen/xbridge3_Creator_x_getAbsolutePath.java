package com.bytedance.xbridge.cn.gen;

import X.AbstractC1496610owK;
import android.app.Activity;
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
public class xbridge3_Creator_x_getAbsolutePath {
    public static IDLXBridgeMethod create() {
        return new AbstractC1496610owK() { // from class: X.0owM
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1496640owN params = (InterfaceC1496640owN) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (bridgeContext.getOwnerActivity() == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "invalid bridgeContext， owner activity is null", null, 4, null);
                    return;
                }
                String relativePath = params.getRelativePath();
                C0KWB c0kwb = C0KWB.LIZ;
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                Intrinsics.checkNotNull(ownerActivity);
                c0kwb.getClass();
                String strLIZIZ = C0KWB.LIZIZ(ownerActivity, relativePath);
                boolean zLJI = false;
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    Activity ownerActivity2 = bridgeContext.getOwnerActivity();
                    Intrinsics.checkNotNull(ownerActivity2);
                    zLJI = C0KWB.LJI(ownerActivity2, strLIZIZ);
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1496620owL.class));
                InterfaceC1496620owL interfaceC1496620owL = (InterfaceC1496620owL) xBaseModelCreateXModel;
                interfaceC1496620owL.setFileExist(Boolean.valueOf(zLJI));
                interfaceC1496620owL.setAbsolutePath(strLIZIZ);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
