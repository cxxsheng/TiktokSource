package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497550oxq;
import android.app.Activity;
import android.content.ClipData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCacheDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostSystemActionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_copy {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497550oxq() { // from class: X.0oxu
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1497560oxr params = (InterfaceC1497560oxr) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.getContent().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The content parameter should not be empty.", null, 4, null);
                    return;
                }
                String content = params.getContent();
                try {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if (ownerActivity == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
                        return;
                    }
                    XBaseRuntime xBaseRuntime = XBaseRuntime.INSTANCE;
                    xBaseRuntime.getClass();
                    IHostSystemActionDepend iHostSystemActionDepend = XBaseRuntime.LJIILLIIL;
                    if (iHostSystemActionDepend != null) {
                        String str = this.a;
                        ClipData clipDataNewPlainText = ClipData.newPlainText(content, content);
                        Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(content, content)");
                        iHostSystemActionDepend.LJ(ownerActivity, bridgeContext, str, clipDataNewPlainText);
                        if (iHostSystemActionDepend.LIZ(ownerActivity, bridgeContext, this.a)) {
                            callback.onSuccess((XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1497570oxs.class), "success");
                            Boolean boolIsCached = params.isCached();
                            if (!Intrinsics.areEqual(boolIsCached, Boolean.TRUE)) {
                                return;
                            }
                            xBaseRuntime.getClass();
                            IHostCacheDepend iHostCacheDepend = XBaseRuntime.LJIJJ;
                            if (iHostCacheDepend == null) {
                                XBridge.log("x.copy", "cacheDepend is null", "BridgeProcessing", bridgeContext.getContainerID());
                                return;
                            }
                            iHostCacheDepend.onSaveText(ownerActivity, boolIsCached.booleanValue(), content);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("trigger cacheDepend.onSaveText with isCached=");
                            sb.append(boolIsCached);
                            sb.append(", content=");
                            sb.append(content);
                            XBridge.log("x.copy", StringBuilderCache.release(sb), "BridgeProcessing", bridgeContext.getContainerID());
                            return;
                        }
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no permission to copy", null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pas4.idl2.xco3", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, String.valueOf(e.getMessage()), null, 4, null);
                }
            }
        };
    }
}
