package com.bytedance.xbridge.cn.gen;

import X.AbstractC537201wN;
import X.InterfaceC537401wP;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes.dex */
public class xbridge3_Creator_ug_hideCoin {
    public static IDLXBridgeMethod create() {
        return new AbstractC537201wN() { // from class: X.01wR
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, final CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C537801wT.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.jsb.UgHideCoinMethod$handle$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final CompletionBlock<InterfaceC537401wP> completionBlock = callback;
                        CoinHideManager.LIZ(-1, "task_page", new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.campaign.coin.jsb.UgHideCoinMethod$handle$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                if (bool.booleanValue()) {
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC537401wP.class)), null, 2, null);
                                } else {
                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, null, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC537401wP.class)), 2, null);
                                }
                                return Unit.INSTANCE;
                            }
                        }, true);
                    }
                });
            }
        };
    }
}
