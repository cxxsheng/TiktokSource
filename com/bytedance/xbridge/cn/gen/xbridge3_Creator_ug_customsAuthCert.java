package com.bytedance.xbridge.cn.gen;

import X.AbstractC21296118Fo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class xbridge3_Creator_ug_customsAuthCert {
    public static IDLXBridgeMethod create() {
        return new AbstractC21296118Fo() { // from class: X.18Fq
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                int iIntValue;
                long j;
                InterfaceC21296218Fp params = (InterfaceC21296218Fp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    Number certOperator = params.getCertOperator();
                    if (Intrinsics.areEqual((Object) certOperator, (Object) 0)) {
                        Number expireTime = params.getExpireTime();
                        if (expireTime != null) {
                            iIntValue = expireTime.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
                        String certID = params.getCertID();
                        if (iIntValue > 0) {
                            j = iIntValue * 1000;
                        } else {
                            j = -1;
                        }
                        routeOutCertDataHelper.notifyRouteOutCertId(ActivityStack.getTopActivity(), new C1254150idG(certID, false, j), params.getMonitorParams(), params.getBizData());
                    } else if (Intrinsics.areEqual((Object) certOperator, (Object) 1)) {
                        RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId(params.getCertID());
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC21295918Fm.class);
                    ((InterfaceC21295918Fm) xBaseModelCreateXModel).setStatus(Boolean.TRUE);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.js.RouteOutCertIdInjectMethodIDL", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC21295918Fm.class);
                    ((InterfaceC21295918Fm) xBaseModelCreateXModel2).setStatus(Boolean.FALSE);
                    callback.onFailure(0, message, (XBaseResultModel) xBaseModelCreateXModel2);
                }
            }
        };
    }
}
