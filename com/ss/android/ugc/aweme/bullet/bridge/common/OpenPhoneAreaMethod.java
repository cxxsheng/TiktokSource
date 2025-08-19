package com.ss.android.ugc.aweme.bullet.bridge.common;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.callback.OnCountryCodeChangeListener;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class OpenPhoneAreaMethod extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;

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
    public OpenPhoneAreaMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "choosePhoneArea";
        this.b = IBridgeMethod.Access.PRIVATE;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        OnCountryCodeChangeListener onCountryCodeChangeListener = new OnCountryCodeChangeListener() { // from class: com.ss.android.ugc.aweme.bullet.bridge.common.OpenPhoneAreaMethod$handle$listener$1
            @Override // com.ss.android.ugc.aweme.account.callback.OnCountryCodeChangeListener
            public void onChanged(String phoneCode, String shortCountryName) throws JSONException {
                Intrinsics.checkNotNullParameter(phoneCode, "phoneCode");
                Intrinsics.checkNotNullParameter(shortCountryName, "shortCountryName");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("phoneCode", phoneCode);
                jSONObject.put("shortCountryName", shortCountryName);
                jSONObject.put("code", 1);
                InterfaceC537170KvI interfaceC537170KvI = iReturn;
                if (interfaceC537170KvI != null) {
                    interfaceC537170KvI.onRawSuccess(jSONObject);
                }
            }
        };
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("top_mobile_regions");
        Activity activity = null;
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String upperCase = strOptString.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                arrayList.add(upperCase);
            }
        } else {
            arrayList = null;
        }
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        iLoginServiceLoginService.LJI(activity, arrayList, onCountryCodeChangeListener);
    }
}
