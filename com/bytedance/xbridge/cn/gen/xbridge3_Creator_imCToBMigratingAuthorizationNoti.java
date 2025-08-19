package com.bytedance.xbridge.cn.gen;

import X.AbstractC518650KFo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_imCToBMigratingAuthorizationNoti {
    public static final xbridge3_Creator_imCToBMigratingAuthorizationNoti INSTANCE = new xbridge3_Creator_imCToBMigratingAuthorizationNoti();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC518650KFo() { // from class: X.0KFn
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC518660KFp params = (InterfaceC518660KFp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    String convShortId = params.getConvShortId();
                    Number responseResult = params.getResponseResult();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    EventBusWrapper.post(new C405870Fp0(convShortId, responseResult));
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC518630KFm.class);
                    ((InterfaceC518630KFm) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    C553401yz.LIZ(0, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.pla.bul.xb.idl.imc28", "h", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }
}
