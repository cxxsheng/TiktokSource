package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123700fEr;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public final class xbridge2_Creator_closeImBulletContainer {
    public static final xbridge2_Creator_closeImBulletContainer INSTANCE = new xbridge2_Creator_closeImBulletContainer();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1123700fEr() { // from class: X.0fEt
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1123710fEs params = (InterfaceC1123710fEs) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                EventBusWrapper.post(new C1123730fEu(params.getContainerId()));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1123690fEq.class));
                ((InterfaceC1123690fEq) xBaseModelCreateXModel).setCode(1);
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "事件已触达");
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - 0, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
