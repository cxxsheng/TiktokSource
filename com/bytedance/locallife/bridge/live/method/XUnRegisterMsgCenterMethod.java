package com.bytedance.locallife.bridge.live.method;

import X.AbstractC1502000p51;
import X.C1018900cVp;
import X.InterfaceC1502010p52;
import X.InterfaceC1502020p53;
import X.InterfaceC1511230pJu;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XUnRegisterMsgCenterMethod extends AbstractC1502000p51 {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void handle(InterfaceC1502010p52 params, CompletionBlock<InterfaceC1502020p53> callback, XBridgePlatformType type) {
        String strProvideContainerID;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class);
        if (iContainerIDProvider == null || (strProvideContainerID = iContainerIDProvider.provideContainerID()) == null) {
            strProvideContainerID = "";
        }
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) provideContext(IDLXBridgeMethod.JSEventDelegate.class);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        if (((InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class)).unRegisterLiveLifeMsgCenter(params.getEventName(), C1018900cVp.LIZ(params.getExtra(), new ALambdaS82S1000000_31(strProvideContainerID, 6)), new ALambdaS999S0100000_12(jSEventDelegate, 3)) == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
        } else {
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1502020p53.class), null, 2, null);
        }
    }
}
