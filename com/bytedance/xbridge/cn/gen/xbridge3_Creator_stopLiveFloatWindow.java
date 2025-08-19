package com.bytedance.xbridge.cn.gen;

import X.C0KI3;
import android.app.Activity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_stopLiveFloatWindow {
    public static IDLXBridgeMethod create() {
        return new C0KI3() { // from class: X.0KI7
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zIsFloatWindowShowing;
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
                C0KI4 params = (C0KI4) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C01KH.LIZ()) {
                    new C0KI3() { // from class: X.0KI6
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, C0KI4 params2, CompletionBlock<C0KI2> callback2) {
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                            ((InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class)).hideLiveFloatWindow();
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KI2.class);
                            ((C0KI2) xBaseModelCreateXModel).setCode(1);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService2 != null) {
                    zIsFloatWindowShowing = iLiveVideoFloatWindowService2.isFloatWindowShowing();
                } else {
                    zIsFloatWindowShowing = false;
                }
                if (currentActivity != null && zIsFloatWindowShowing && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
                    iLiveVideoFloatWindowService.stopShowFloat();
                }
                C934570aJo.LIZ();
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KI2.class);
                ((C0KI2) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
