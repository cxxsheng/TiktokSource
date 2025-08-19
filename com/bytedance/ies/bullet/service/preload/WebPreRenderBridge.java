package com.bytedance.ies.bullet.service.preload;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WebPreRenderBridge extends BridgeMethod implements StatefulMethod {
    public final ContextProviderFactory a;
    public IBridgeMethod.Access b;
    public final String c;
    public boolean d;
    public final Lazy e;
    public final long f;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final boolean getNeedCallback() {
        return this.d;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setNeedCallback(boolean z) {
        this.d = z;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebPreRenderBridge(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = providerFactory;
        this.b = IBridgeMethod.Access.PRIVATE;
        this.c = "__prerender";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 202));
        this.f = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, final IBridgeMethod.ICallback callback) {
        BulletContext bulletContext;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.optString("schema");
        IBulletContainer iBulletContainer = (IBulletContainer) this.a.provideInstance(IBulletContainer.class);
        Context context = null;
        if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null) {
            context = bulletContext.getContext();
        }
        if (context == null) {
            callback.onComplete(LIZIZ(-1, "context is null", false));
            return;
        }
        Uri originUri = Uri.parse(strOptString);
        IPreRenderService iPreRenderService = (IPreRenderService) this.e.getValue();
        if (iPreRenderService != null) {
            Intrinsics.checkNotNullExpressionValue(originUri, "originUri");
            iPreRenderService.preRender(originUri, context, this.f, new IPreRenderCallback() { // from class: X.0pHd
                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onSuccess(String sessionId) throws JSONException {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    callback.onComplete(this.LIZ.LIZIZ(0, "succeed", true));
                }

                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onFailed(PoolResult result, String str) throws JSONException {
                    Intrinsics.checkNotNullParameter(result, "result");
                    callback.onComplete(this.LIZ.LIZIZ(-2, "load failed", false));
                }
            });
        }
        if (this.e.getValue() == null) {
            callback.onComplete(LIZIZ(-3, "poolService is null", false));
        }
    }

    public final JSONObject LIZIZ(int i, String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("__status_message__", str);
        jSONObject2.put("container", "BulletX");
        jSONObject2.put("result", z);
        jSONObject.put("data", jSONObject2);
        return jSONObject;
    }
}
