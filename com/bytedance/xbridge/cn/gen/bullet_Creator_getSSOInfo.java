package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class bullet_Creator_getSSOInfo {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0Vq9
            public final String a;
            public IBridgeMethod.Access b;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
            }

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.b = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "getSSOInfo";
                this.b = IBridgeMethod.Access.PUBLIC;
            }
        };
    }
}
