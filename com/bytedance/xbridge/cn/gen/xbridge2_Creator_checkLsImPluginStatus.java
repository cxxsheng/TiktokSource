package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492140op7;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.life_service.im.ILifeServiceImService;
import com.ss.android.ugc.aweme.life_service.im.LifeServiceImProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_checkLsImPluginStatus {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492140op7() { // from class: X.0op9
            public long d;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                this.d = System.currentTimeMillis();
                ILifeServiceImService realServiceSync = LifeServiceImProxy.INSTANCE.getRealServiceSync(false);
                XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1492120op5.class);
                InterfaceC1492120op5 interfaceC1492120op5 = (InterfaceC1492120op5) xBaseModelCreateModel;
                if (realServiceSync == null) {
                    i = 0;
                } else {
                    i = 1;
                }
                interfaceC1492120op5.setStatus(i);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, null, null, null);
            }
        };
    }
}
