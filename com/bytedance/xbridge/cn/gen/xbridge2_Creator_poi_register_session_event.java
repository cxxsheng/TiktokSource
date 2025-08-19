package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491050onM;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_poi_register_session_event {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491050onM() { // from class: X.0onN
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                ContextProviderFactory contextProviderFactory;
                ILynxKitViewService iLynxKitViewService;
                InterfaceC1491070onO params = (InterfaceC1491070onO) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (!CubeSettings.LIZIZ().getDisablePoiLynxEventCenter()) {
                    String identifier = params.getIdentifier();
                    String name = params.getName();
                    XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                    if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (iLynxKitViewService = (ILynxKitViewService) contextProviderFactory.provideInstance(ILynxKitViewService.class)) != null) {
                        ICubeService iCubeServiceCreateICubeServicebyMonsterPlugin = CubeServiceImpl.createICubeServicebyMonsterPlugin(false);
                        if (iCubeServiceCreateICubeServicebyMonsterPlugin != null) {
                            iCubeServiceCreateICubeServicebyMonsterPlugin.registerEventToLynxEventCenter(iCubeServiceCreateICubeServicebyMonsterPlugin.mapPoiLynxViewDelegateFromOrigin(iLynxKitViewService), name, identifier);
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1491080onP.class), null, 2, null);
                    }
                }
            }
        };
    }
}
