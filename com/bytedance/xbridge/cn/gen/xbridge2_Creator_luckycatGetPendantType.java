package com.bytedance.xbridge.cn.gen;

import X.AbstractC1139210fds;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService;
import com.ss.android.ugc.pendant_base.impl.PendantTypeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatGetPendantType {
    public static IDLXBridgeMethod create() {
        return new AbstractC1139210fds() { // from class: X.0fdr
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                IPendantTypeService iPendantTypeServiceLJIIJ = PendantTypeService.LJIIJ();
                int i = 1;
                if (iPendantTypeServiceLJIIJ != null && iPendantTypeServiceLJIIJ.LIZJ()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i = 2;
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1139220fdt.class));
                ((InterfaceC1139220fdt) xBaseModelCreateXModel).setPendantType(Integer.valueOf(i));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
