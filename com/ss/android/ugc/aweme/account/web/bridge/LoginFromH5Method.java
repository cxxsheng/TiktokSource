package com.ss.android.ugc.aweme.account.web.bridge;

import X.C799690VIm;
import android.content.Context;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class LoginFromH5Method implements IJavaMethod {
    public static final /* synthetic */ int b = 0;
    public final Lazy a;

    public LoginFromH5Method(IESJsBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(341));
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Context context = (Context) this.a.getValue();
        if (context != null) {
            if (jsMsg != null) {
                jSONObject2 = jsMsg.params;
            } else {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                C799690VIm.LIZ(context, null, jSONObject2, false);
            }
        }
    }
}
