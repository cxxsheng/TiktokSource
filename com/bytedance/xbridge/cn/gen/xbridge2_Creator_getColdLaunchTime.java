package com.bytedance.xbridge.cn.gen;

import X.C18I5;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_getColdLaunchTime {
    public static IDLXBridgeMethod create() {
        return new C18I5() { // from class: X.18IU
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                C18I7 params = (C18I7) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    C18I5 c18i5 = new C18I5() { // from class: X.18IT
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(C18I7 params2, CompletionBlock<C18I6> callback2, XBridgePlatformType type2) {
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C18I6.class);
                            ((C18I6) xBaseModelCreateXModel).setColdLaunchTime(HostServiceUtilsKt.LJJII().getColdLaunchTime());
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    };
                    c18i5.setProviderFactory(getContextProviderFactory());
                    c18i5.handle(params, callback, type);
                } else {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C18I6.class);
                    ((C18I6) xBaseModelCreateXModel).setColdLaunchTime(String.valueOf(C997103oM.LIZ.LJIIIIZZ));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                }
            }
        };
    }
}
