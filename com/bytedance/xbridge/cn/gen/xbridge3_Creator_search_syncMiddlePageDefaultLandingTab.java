package com.bytedance.xbridge.cn.gen;

import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import defpackage.l1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class xbridge3_Creator_search_syncMiddlePageDefaultLandingTab {
    public static IDLXBridgeMethod create() {
        return new l1() { // from class: X.023U
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC5610020n params = (InterfaceC5610020n) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("接收到前端修改landing tab配置的事件，是否landing到【猜你想看】:");
                sb.append(params.getLandingGuess());
                log.d("SearchMiddleSetting", StringBuilderCache.release(sb));
                C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
                if (c855730Xaq.LIZ(0, "show_search_feed") > 0) {
                    if (Intrinsics.areEqual((Object) params.getLandingGuess(), (Object) 1)) {
                        c855730Xaq.LIZLLL(1, "show_search_feed");
                    } else {
                        if (!Intrinsics.areEqual((Object) params.getLandingGuess(), (Object) 0)) {
                            return;
                        }
                        c855730Xaq.LIZLLL(2, "show_search_feed");
                    }
                }
            }
        };
    }
}
