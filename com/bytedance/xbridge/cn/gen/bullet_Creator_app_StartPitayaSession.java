package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class bullet_Creator_app_StartPitayaSession {
    public static final bullet_Creator_app_StartPitayaSession INSTANCE = new bullet_Creator_app_StartPitayaSession();

    @JvmStatic
    public static final BridgeMethod create(final ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new AbstractC1506330pC0(factory) { // from class: X.0hZo
            public IBridgeMethod.Access a;
            public final String b;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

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
                super(factory);
                Intrinsics.checkNotNullParameter(factory, "contextProviderFactory");
                this.a = IBridgeMethod.Access.PUBLIC;
                this.b = "app.StartPitayaSession";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("ws_url");
                if (strOptString != null) {
                    String strDecode = Uri.decode(strOptString);
                    if (strDecode != null) {
                        SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
                        int debugWebSocketUrl = smartClientManager.setDebugWebSocketUrl(strDecode);
                        if (debugWebSocketUrl == 0) {
                            iReturn.onSuccess(null);
                            return;
                        } else {
                            iReturn.onFailed(debugWebSocketUrl, smartClientManager.getSmartClientErrorMsgByCode(debugWebSocketUrl));
                            return;
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid url=");
                    sb.append(strOptString);
                    sb.append(" that delivered by js-bridge");
                    iReturn.onFailed(11, StringBuilderCache.release(sb));
                    return;
                }
                iReturn.onFailed(11, "Unrecognized url that delivered by js-bridge");
            }
        };
    }
}
