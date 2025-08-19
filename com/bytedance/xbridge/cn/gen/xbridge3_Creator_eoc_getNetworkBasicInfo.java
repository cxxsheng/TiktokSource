package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ttnet.TTNetInit;
import defpackage.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class xbridge3_Creator_eoc_getNetworkBasicInfo {
    public static IDLXBridgeMethod create() {
        return new o() { // from class: X.12XY
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context provided in host is valid", null, 4, null);
                    return;
                }
                try {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C12XZ.class);
                    C12XZ c12xz = (C12XZ) xBaseModelCreateXModel;
                    c12xz.setNetworkQuality(Integer.valueOf(TTNetInit.getEffectiveConnectionType()));
                    c12xz.setNetworkType(Integer.valueOf(NetworkUtils.getNetworkType(ownerActivity).getValue()));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.lot3.br.eo", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error msg: ");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "unknown runtime error";
                    }
                    sb.append(message);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
                }
            }
        };
    }
}
