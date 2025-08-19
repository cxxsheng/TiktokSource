package com.ss.android.ugc.aweme.base.jsb.xbridge;

import X.AbstractC1497020owz;
import X.InterfaceC1497030ox0;
import X.InterfaceC1497050ox2;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.api.redpacket.IRedPacketService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS59S1300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class OpenPromoteRedPacketPopupWindowXBridge extends AbstractC1497020owz {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(250));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC1497050ox2 params = (InterfaceC1497050ox2) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            ALog.i("OpenPromoteRedPacketPopupWindowXBridge", "context is null");
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
            return;
        }
        String token = params.getToken();
        Number enterFrom = params.getEnterFrom();
        if (Intrinsics.areEqual((Object) params.getCardStatus(), (Object) 2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("go to red packet received detail page, token = ");
            sb.append(token);
            ALog.i("OpenPromoteRedPacketPopupWindowXBridge", StringBuilderCache.release(sb));
            IRedPacketService iRedPacketService = (IRedPacketService) this.d.getValue();
            if (iRedPacketService != null) {
                iRedPacketService.LIZ(2, enterFrom.intValue(), ownerActivity, token, null);
            }
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1497030ox0.class);
            ((InterfaceC1497030ox0) xBaseModelCreateXModel).setOpenSuccess(Boolean.TRUE);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        IRedPacketService iRedPacketService2 = (IRedPacketService) this.d.getValue();
        if (iRedPacketService2 == null) {
            return;
        }
        iRedPacketService2.LIZ(1, enterFrom.intValue(), ownerActivity, token, new ALambdaS59S1300000_31(this, (OpenPromoteRedPacketPopupWindowXBridge) callback, (CompletionBlock<InterfaceC1497030ox0>) enterFrom, (Number) token, (String) 5));
    }
}
