package com.ss.android.ugc.aweme.account.web.bullet;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import X.InterfaceC799770VIu;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class GetCarrierTypeMethodV3 extends AbstractC1506330pC0 {
    public final String a;
    public final Lazy b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCarrierTypeMethodV3(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getCarrierType";
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(344));
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC799770VIu interfaceC799770VIu = (InterfaceC799770VIu) this.b.getValue();
        if (interfaceC799770VIu != null) {
            JSONObject jSONObject = new JSONObject();
            String carrier = interfaceC799770VIu.getCarrier();
            if (carrier == null) {
                carrier = "";
            }
            jSONObject.put("carrier", carrier);
            jSONObject.put("err_code", 0);
            iReturn.onSuccess(jSONObject);
            return;
        }
        iReturn.onFailed(0, "service is null");
    }
}
