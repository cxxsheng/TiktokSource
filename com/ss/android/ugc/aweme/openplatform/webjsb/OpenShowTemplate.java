package com.ss.android.ugc.aweme.openplatform.webjsb;

import X.C0LJN;
import X.C2334631GKc;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class OpenShowTemplate extends BaseCommonJavaMethod implements IAuthHalfResponseListener {
    public BaseCommonJavaMethod.IReturn a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenShowTemplate(IESJsBridge jsBridge) {
        super(jsBridge);
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onCancel(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        BaseCommonJavaMethod.IReturn iReturn = this.a;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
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
        BaseCommonJavaMethod.IReturn iReturn = this.a;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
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
        BaseCommonJavaMethod.IReturn iReturn = this.a;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        this.a = iReturn;
        if (jSONObject != null && jSONObject.has("client_key")) {
            jSONObject.optString("client_key");
        }
        Bundle bundle = new Bundle();
        C2334631GKc c2334631GKc = C2334631GKc.LIZ;
        ALambdaS949S0100000_12 aLambdaS949S0100000_12 = new ALambdaS949S0100000_12(this, 39);
        c2334631GKc.getClass();
        if (C2334631GKc.LJI(jSONObject, bundle, aLambdaS949S0100000_12) && getActContext() != null) {
            Context actContext = getActContext();
            Intrinsics.checkNotNull(actContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, this, (FragmentActivity) actContext, AuthJsbType.AUTH_TEMPLATE);
        }
    }
}
