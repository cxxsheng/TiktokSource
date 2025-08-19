package com.bytedance.xbridge.cn.gen;

import X.C0K9D;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_adRewardVideoCommentPopup {
    public static IDLXBridgeMethod create() {
        return new C0K9D() { // from class: X.0K9G
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0K9E params = (C0K9E) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("context = ");
                sb.append(ownerActivity);
                sb.append(", data = ");
                sb.append(params.getIncomeData());
                ALog.i("AdRewardVideoCommentPopupMethod", StringBuilderCache.release(sb));
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
                    return;
                }
                GoldBoosterDowngradeImpl.LIZ().showLynxPopup(bridgeContext.getOwnerActivity(), params.getIncomeData());
                C0K9C c0k9c = (C0K9C) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0K9C.class));
                c0k9c.setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, c0k9c, null, 2, null);
            }
        };
    }
}
