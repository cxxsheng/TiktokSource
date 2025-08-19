package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class bullet_Creator_anniex_preInit {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new BridgeMethod(contextProviderFactory) { // from class: X.0hms
            public IBridgeMethod.Access a;
            public final String b;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.a = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "providerFactory");
                this.a = IBridgeMethod.Access.PUBLIC;
                this.b = "anniex.preInit";
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                callback.onComplete(new JSONObject());
            }
        };
    }
}
