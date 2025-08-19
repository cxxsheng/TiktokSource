package com.bytedance.xbridge.cn.gen;

import X.AbstractC519410KIm;
import Y.ACallableS7S0001000_1;
import bolts.Task;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantUIBusinessOwner;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_updateCountDownPendant {
    public static IDLXBridgeMethod create() {
        return new AbstractC519410KIm() { // from class: X.0KIn
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                NewPendantUIBusinessOwner newPendantUIBusinessOwner;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ALog.i("ug.updateCountDownPendant", "UgUpdateCountDownPendantDataMethod: 12handle");
                Object objFindOwnerByPriority = C04CE.LIZIZ.findOwnerByPriority(180000);
                if ((objFindOwnerByPriority instanceof NewPendantUIBusinessOwner) && (newPendantUIBusinessOwner = (NewPendantUIBusinessOwner) objFindOwnerByPriority) != null) {
                    ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(newPendantUIBusinessOwner, 330);
                    Task.callInBackground(new ACallableS7S0001000_1(1));
                    if (newPendantUIBusinessOwner.LJI()) {
                        NewPendantStyleUIHandler newPendantStyleUIHandler = (NewPendantStyleUIHandler) newPendantUIBusinessOwner.LIZIZ.getValue();
                        newPendantStyleUIHandler.LJI(newPendantStyleUIHandler.LJIIJJI, aLambdaS885S0100000_1, true);
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC519440KIp.class)), null, 2, null);
            }
        };
    }
}
