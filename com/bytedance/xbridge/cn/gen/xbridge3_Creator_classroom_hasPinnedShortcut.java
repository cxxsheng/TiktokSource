package com.bytedance.xbridge.cn.gen;

import X.C0K7N;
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

/* loaded from: classes5.dex */
public class xbridge3_Creator_classroom_hasPinnedShortcut {
    public static IDLXBridgeMethod create() {
        return new C0K7N() { // from class: X.0K7P
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0K7O params = (C0K7O) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                Integer numValueOf = null;
                if (ownerActivity != null && Build.VERSION.SDK_INT >= 26) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K7Q.class);
                    ((C0K7Q) xBaseModelCreateXModel).setExist(Boolean.valueOf(C441310HCc.LIZ(ownerActivity, params.getId())));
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
