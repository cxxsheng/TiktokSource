package com.bytedance.xbridge.cn.gen;

import X.AbstractC558301zm;
import android.app.Activity;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class xbridge3_Creator_classroom_hasShortcutPermission {
    public static IDLXBridgeMethod create() {
        return new AbstractC558301zm() { // from class: X.01zq
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                Integer numValueOf = null;
                if (ownerActivity != null && Build.VERSION.SDK_INT >= 26) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC558401zn.class);
                    InterfaceC558401zn interfaceC558401zn = (InterfaceC558401zn) xBaseModelCreateXModel;
                    C439810H6i.LIZ.getClass();
                    int i = C558801zr.LIZ[C439810H6i.LIZ().LIZIZ(ownerActivity).ordinal()];
                    int i2 = 1;
                    if (i != 1) {
                        if (i != 2) {
                            i2 = 0;
                        } else {
                            i2 = -1;
                        }
                    }
                    interfaceC558401zn.setStatus(Integer.valueOf(i2));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("version : ");
                sb.append(Build.VERSION.SDK_INT);
                sb.append(" , activity : ");
                if (ownerActivity != null) {
                    numValueOf = Integer.valueOf(ownerActivity.hashCode());
                }
                sb.append(numValueOf);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
            }
        };
    }
}
