package com.ss.android.ugc.aweme.account.web.jsbridge;

import X.C0VIV;
import X.InterfaceC799770VIu;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.account.web.jsbridge.CarrierMaskPhoneMethod;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class CarrierMaskPhoneMethod extends BaseCommonJavaMethod {
    public final Lazy a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarrierMaskPhoneMethod(WeakReference<Context> context, IESJsBridge jsBridge) {
        super(jsBridge);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(347));
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
        InterfaceC799770VIu interfaceC799770VIu = (InterfaceC799770VIu) this.a.getValue();
        if (interfaceC799770VIu != null) {
            interfaceC799770VIu.LJI(new C0VIV() { // from class: X.0VdW
                @Override // X.C0VIV
                public final void LIZ(Bundle bundle) throws JSONException {
                    String string;
                    JSONObject jSONObject2 = new JSONObject();
                    if (bundle == null || (string = bundle.getString("security_phone")) == null) {
                        string = "";
                    }
                    jSONObject2.put("phone", string);
                    jSONObject2.put("err_code", 0);
                    TerminalMonitor.monitorStatusRate("monitor_carrier_mask_phone", 0, this.LIZ.LJIIIIZZ(0, "success", bundle));
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (iReturn2 != null) {
                        iReturn2.onSuccess(jSONObject2, 0, "success");
                    }
                }

                @Override // X.C0VIV
                public final void LJ(C0V1C c0v1c) throws NumberFormatException {
                    int i;
                    String str;
                    String str2;
                    CarrierMaskPhoneMethod carrierMaskPhoneMethod = this.LIZ;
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
                    TerminalMonitor.monitorStatusRate("monitor_carrier_mask_phone", 1, carrierMaskPhoneMethod.LJIIIIZZ(i, str, null));
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (iReturn2 != null) {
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
                        iReturn2.onFailed(i2, str3);
                    }
                }
            });
        } else {
            if (iReturn == null) {
                return;
            }
            iReturn.onFailed(-1, "One Key Login Service is null");
        }
    }

    public final JSONObject LJIIIIZZ(int i, String str, Bundle bundle) {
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
