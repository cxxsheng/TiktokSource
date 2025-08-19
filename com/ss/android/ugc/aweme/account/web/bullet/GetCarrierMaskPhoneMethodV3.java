package com.ss.android.ugc.aweme.account.web.bullet;

import X.AbstractC1506330pC0;
import X.C0VIV;
import X.InterfaceC537170KvI;
import X.InterfaceC799770VIu;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.account.web.bullet.GetCarrierMaskPhoneMethodV3;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class GetCarrierMaskPhoneMethodV3 extends AbstractC1506330pC0 {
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
    public GetCarrierMaskPhoneMethodV3(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getCarrierMaskPhone";
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(343));
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC799770VIu interfaceC799770VIu = (InterfaceC799770VIu) this.b.getValue();
        if (interfaceC799770VIu != null) {
            interfaceC799770VIu.LJI(new C0VIV() { // from class: X.0Vdc
                @Override // X.C0VIV
                public final void LIZ(Bundle bundle) throws JSONException {
                    String string;
                    JSONObject jSONObject = new JSONObject();
                    if (bundle == null || (string = bundle.getString("security_phone")) == null) {
                        string = "";
                    }
                    jSONObject.put("phone", string);
                    jSONObject.put("err_code", 0);
                    TerminalMonitor.monitorStatusRate("monitor_carrier_mask_phone", 0, this.LIZ.LIZIZ(0, "success", bundle));
                    iReturn.onSuccess(jSONObject, 0, "success");
                }

                @Override // X.C0VIV
                public final void LJ(C0V1C c0v1c) throws NumberFormatException {
                    int i;
                    String str;
                    String str2;
                    GetCarrierMaskPhoneMethodV3 getCarrierMaskPhoneMethodV3 = this.LIZ;
                    int i2 = 2;
                    if (c0v1c != null && (str2 = c0v1c.LIZJ) != null) {
                        i = Integer.parseInt(str2);
                    } else {
                        i = 2;
                    }
                    String str3 = "onError";
                    if (c0v1c == null || (str = c0v1c.LIZLLL) == null) {
                        str = "onError";
                    }
                    TerminalMonitor.monitorStatusRate("monitor_carrier_mask_phone", 1, getCarrierMaskPhoneMethodV3.LIZIZ(i, str, null));
                    InterfaceC537170KvI interfaceC537170KvI = iReturn;
                    if (c0v1c != null) {
                        String str4 = c0v1c.LIZJ;
                        if (str4 != null) {
                            i2 = Integer.parseInt(str4);
                        }
                        String str5 = c0v1c.LIZLLL;
                        if (str5 != null) {
                            str3 = str5;
                        }
                    }
                    interfaceC537170KvI.onFailed(i2, str3);
                }
            });
        } else {
            iReturn.onFailed(2, "One Key Login Service is null");
        }
    }

    public final JSONObject LIZIZ(int i, String str, Bundle bundle) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", str);
        if (bundle != null) {
            eventJsonBuilderNewBuilder.addValuePair("raw_result", bundle.getString("raw_result", ""));
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }
}
