package com.bytedance.xbridge.cn.gen;

import X.C0KJ6;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_switchServerEnv {
    public static IDLXBridgeMethod create() {
        return new C0KJ6() { // from class: X.0KJ8
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0KJ7 params = (C0KJ7) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String name = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{envType=");
                sb.append(params.getEnvType());
                sb.append(", swimlane=");
                sb.append(params.getSwimlane());
                sb.append('}');
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("call -> name=");
                sb2.append(name);
                sb2.append(", ");
                sb2.append(msg);
                C1149240fu3.LIZ(StringBuilderCache.release(sb2));
                C1149240fu3.LJ(this.a, "only be used in local_test");
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "only be used in local_test", null, 4, null);
            }
        };
    }
}
