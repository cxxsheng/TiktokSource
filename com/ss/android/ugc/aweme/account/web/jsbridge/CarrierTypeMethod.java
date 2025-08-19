package com.ss.android.ugc.aweme.account.web.jsbridge;

import X.InterfaceC799770VIu;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class CarrierTypeMethod extends BaseCommonJavaMethod {
    public final Lazy a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarrierTypeMethod(WeakReference<Context> context, IESJsBridge jsBridge) {
        super(jsBridge);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(348));
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        String carrier;
        InterfaceC799770VIu interfaceC799770VIu = (InterfaceC799770VIu) this.a.getValue();
        if (interfaceC799770VIu != null) {
            carrier = interfaceC799770VIu.getCarrier();
        } else {
            carrier = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (carrier == null) {
            carrier = "";
        }
        jSONObject2.put("carrier", carrier);
        jSONObject2.put("err_code", 0);
        if (iReturn != null) {
            iReturn.onSuccess(jSONObject2);
        }
    }
}
