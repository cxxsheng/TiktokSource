package com.bytedance.xbridge.cn.gen;

import X.AbstractC517690KBw;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_changePendantStatus {
    public static IDLXBridgeMethod create() {
        return new AbstractC517690KBw() { // from class: X.0KC0
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC517720KBz params = (InterfaceC517720KBz) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Number status = params.getStatus();
                String enterFrom = params.getEnterFrom();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle, status=");
                sb.append(status);
                sb.append(", enterFrom=");
                sb.append(enterFrom);
                ALog.i("UgChangePendantStatusMethod", StringBuilderCache.release(sb));
                ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
                if (iCoinGlobalManagerLIZ != null) {
                    iCoinGlobalManagerLIZ.changePendantStatus(status.intValue(), enterFrom);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC517700KBx.class)), null, 2, null);
            }
        };
    }
}
