package com.bytedance.xbridge.cn.gen;

import X.AbstractC1494600ot5;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_getLunaStatus {
    public static IDLXBridgeMethod create() {
        return new AbstractC1494600ot5() { // from class: X.0ot9
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1494610ot6.class);
                InterfaceC1494610ot6 interfaceC1494610ot6 = (InterfaceC1494610ot6) xBaseModelCreateModel;
                int i = 0;
                if (GuideUseLunaUtils.LJIL(false)) {
                    i = 1;
                }
                interfaceC1494610ot6.setLunaIsInstall(Integer.valueOf(i));
                interfaceC1494610ot6.setActivePopStatus(C2197561Asp.LIZIZ());
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            }
        };
    }
}
