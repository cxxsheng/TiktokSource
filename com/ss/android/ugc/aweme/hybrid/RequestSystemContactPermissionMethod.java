package com.ss.android.ugc.aweme.hybrid;

import X.C0W3K;
import X.C1149240fu3;
import X.C19343610fH;
import android.app.Activity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RequestSystemContactPermissionMethod extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "social_request_system_contact_permission";

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return XBridgeMethod.Access.SECURE;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    public final void LIZ(XBridgeMethod.Callback callback, boolean z, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("granted", Integer.valueOf(z ? 1 : 0));
        linkedHashMap.put("requestNotAsk", Integer.valueOf(z2 ? 1 : 0));
        C1149240fu3.LIZLLL(this.a, null, linkedHashMap);
        XCoreBridgeMethod.onSuccess$default(this, callback, linkedHashMap, null, 4, null);
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        FragmentActivity fragmentActivity;
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        C1149240fu3.LIZIZ(params, this.a);
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) topActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            if (!AccountProxyService.userService().isLogin()) {
                str = "failed, not login";
            } else {
                str = "";
            }
        } else {
            str = "failed, no valid activity";
        }
        if (str.length() > 0) {
            C1149240fu3.LIZJ(this.a, str);
            XCoreBridgeMethod.onFailure$default(this, callback, 0, str, null, 8, null);
            return;
        }
        if (fragmentActivity == null) {
            return;
        }
        if (ContextCompat.checkSelfPermission(fragmentActivity, "android.permission.READ_CONTACTS") == 0) {
            C1149240fu3.LIZJ(this.a, "permission already grant");
            LIZ(callback, true, false);
            return;
        }
        if (params.getInt("allowGrantUidPermission") == 1) {
            z = true;
        } else {
            z = false;
        }
        C0W3K c0w3kLIZIZ = C19343610fH.LIZIZ.LIZIZ();
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-familiar_jsb_request_system_contact_permission");
        tokenCertWith.auth("utxr");
        c0w3kLIZIZ.LJII(fragmentActivity, tokenCertWith, z, params.getString("explainTitle"), params.getString("explainContent"), new ALambdaS90S0400000_12(fragmentActivity, this, params, callback, 3));
    }
}
