package com.bytedance.ies.bullet.service.monitor.tracert;

import X.C1546750qFC;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BulletSetTracertBridge extends BridgeMethod implements StatefulMethod {
    public final ContextProviderFactory a;
    public final String b;
    public IBridgeMethod.Access c;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.c = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletSetTracertBridge(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = providerFactory;
        this.b = "bullet.setTracert";
        this.c = IBridgeMethod.Access.PRIVATE;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) throws JSONException {
        BulletContext bulletContext;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        boolean zLIZIZ;
        BulletContext bulletContext2;
        C1546750qFC monitorContext;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IBulletContainer iBulletContainer = (IBulletContainer) this.a.provideInstance(IBulletContainer.class);
        if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null && bulletContext.getSessionId() != null) {
            Object objOpt = params.opt("categoryDict");
            if (objOpt instanceof JSONObject) {
                jSONObject = (JSONObject) objOpt;
            } else {
                jSONObject = null;
            }
            Object objOpt2 = params.opt("timelineDict");
            if (objOpt2 instanceof JSONObject) {
                jSONObject2 = (JSONObject) objOpt2;
            } else {
                jSONObject2 = null;
            }
            IBulletContainer iBulletContainer2 = (IBulletContainer) this.a.provideInstance(IBulletContainer.class);
            if (iBulletContainer2 != null && (bulletContext2 = iBulletContainer2.getBulletContext()) != null && (monitorContext = bulletContext2.getMonitorContext()) != null) {
                zLIZIZ = monitorContext.LIZIZ(jSONObject, jSONObject2);
            } else {
                zLIZIZ = false;
            }
            if (zLIZIZ) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                callback.onComplete(jSONObject3);
                return;
            } else {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("code", 2);
                callback.onComplete(jSONObject4);
                return;
            }
        }
        callback.onError(-1, "no sessionId");
    }
}
