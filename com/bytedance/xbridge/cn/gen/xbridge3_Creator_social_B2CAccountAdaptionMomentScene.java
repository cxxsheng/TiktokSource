package com.bytedance.xbridge.cn.gen;

import X.C0KCD;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_social_B2CAccountAdaptionMomentScene {
    public static IDLXBridgeMethod create() {
        return new C0KCD() { // from class: X.0KCG
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0KCE params = (C0KCE) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                boolean uidShow = params.getUidShow();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jsb handle uidShow = ");
                sb.append(uidShow);
                ALog.d("B2CMomentDialogMethod", StringBuilderCache.release(sb));
                C0CZM.LIZ.put(AccountProxyService.userService().getCurUserId(), Boolean.valueOf(uidShow));
                EventBusWrapper.post(new C1121080fAd(uidShow, "type_dynamic_moment_window"));
            }
        };
    }
}
