package com.ss.android.ugc.aweme.web.jsbridge;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.callback.OnCountryCodeChangeListener;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class OpenPhoneAreaMethod extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public OpenPhoneAreaMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
        ArrayList arrayList;
        JSONArray jSONArrayOptJSONArray;
        OnCountryCodeChangeListener onCountryCodeChangeListener = new OnCountryCodeChangeListener() { // from class: com.ss.android.ugc.aweme.web.jsbridge.OpenPhoneAreaMethod$handle$listener$1
            @Override // com.ss.android.ugc.aweme.account.callback.OnCountryCodeChangeListener
            public void onChanged(String phoneCode, String shortCountryName) throws JSONException {
                Intrinsics.checkNotNullParameter(phoneCode, "phoneCode");
                Intrinsics.checkNotNullParameter(shortCountryName, "shortCountryName");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("phoneCode", phoneCode);
                jSONObject2.put("shortCountryName", shortCountryName);
                jSONObject2.put("code", 1);
                BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                if (iReturn2 != null) {
                    iReturn2.onRawSuccess(jSONObject2);
                }
            }
        };
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("top_mobile_regions")) != null) {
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
        if (this.mContextRef.get() != null) {
            AccountProxyService.loginService().LJI((Activity) this.mContextRef.get(), arrayList, onCountryCodeChangeListener);
        }
    }
}
