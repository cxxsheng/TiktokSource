package com.bytedance.xbridge.cn.gen;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallScene;
import defpackage.g;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_dsp_startLunaInstall {
    public static IDLXBridgeMethod create() {
        return new g() { // from class: X.0pRb
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1497790oyE params = (InterfaceC1497790oyE) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C19790412Ol c19790412Ol = C19790412Ol.LIZ;
                C1516010pRc c1516010pRcLIZ = C19790412Ol.LIZ.LIZ(LunaAPKInstallScene.USER_CLICK, false, true, false, params.getMonitorScene());
                if (c1516010pRcLIZ.LIZ) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1497800oyF.class), null, 2, null);
                    return;
                }
                int errorCode = c1516010pRcLIZ.LIZIZ.getErrorCode();
                String errorMessage = c1516010pRcLIZ.LIZIZ.getErrorMessage();
                if (errorMessage == null) {
                    errorMessage = "";
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, errorCode, errorMessage, null, 4, null);
            }
        };
    }
}
