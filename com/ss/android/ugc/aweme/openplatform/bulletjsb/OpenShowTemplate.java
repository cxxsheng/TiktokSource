package com.ss.android.ugc.aweme.openplatform.bulletjsb;

import X.AbstractC1506330pC0;
import X.C0LJN;
import X.C2334631GKc;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class OpenShowTemplate extends AbstractC1506330pC0 implements IAuthHalfResponseListener {
    public final String a;
    public InterfaceC537170KvI b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenShowTemplate(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showTemplateScope";
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onCancel(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        InterfaceC537170KvI interfaceC537170KvI = this.b;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onError(SendAuth$Response response, String isAutoAuth) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        InterfaceC537170KvI interfaceC537170KvI = this.b;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onSuccess(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ticket", response.authCode);
        jSONObject2.put("grant_permissions", response.grantedPermissions);
        if (response instanceof C0LJN) {
            jSONObject2.put("grant_templateIds", ((C0LJN) response).LIZIZ);
        }
        jSONObject.put("code", 1);
        jSONObject.put("response", jSONObject2);
        InterfaceC537170KvI interfaceC537170KvI = this.b;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        this.b = iReturn;
        if (params.has("client_key")) {
            params.optString("client_key");
        }
        if (params.has("scope")) {
            params.optString("scope");
        }
        Bundle bundle = new Bundle();
        C2334631GKc c2334631GKc = C2334631GKc.LIZ;
        ALambdaS949S0100000_12 aLambdaS949S0100000_12 = new ALambdaS949S0100000_12(this, 35);
        c2334631GKc.getClass();
        if (C2334631GKc.LJI(params, bundle, aLambdaS949S0100000_12) && getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, this, (FragmentActivity) context, AuthJsbType.AUTH_TEMPLATE);
        }
    }
}
