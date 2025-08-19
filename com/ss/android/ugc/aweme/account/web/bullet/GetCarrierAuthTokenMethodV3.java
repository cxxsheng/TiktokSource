package com.ss.android.ugc.aweme.account.web.bullet;

import X.AbstractC1506330pC0;
import X.C0VIV;
import X.InterfaceC537170KvI;
import X.InterfaceC799770VIu;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class GetCarrierAuthTokenMethodV3 extends AbstractC1506330pC0 {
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
    public GetCarrierAuthTokenMethodV3(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getCarrierAuthToken";
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(342));
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC799770VIu interfaceC799770VIu = (InterfaceC799770VIu) this.b.getValue();
        if (interfaceC799770VIu != null) {
            interfaceC799770VIu.LJ(new C0VIV() { // from class: X.0VdZ
                @Override // X.C0VIV
                public final void LIZ(Bundle bundle) throws JSONException {
                    String string;
                    Set<String> setKeySet;
                    if (bundle != null) {
                        string = bundle.getString("access_token", "");
                    } else {
                        string = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(string)) {
                        JSONObject jSONObject = new JSONObject();
                        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                            for (String str : setKeySet) {
                                Object obj = bundle.get(str);
                                if (obj == null) {
                                    obj = "";
                                }
                                jSONObject.put(str, obj);
                            }
                        }
                        jSONObject.put("err_code", 0);
                        TerminalMonitor.monitorStatusRate("monitor_carrier_token", 0, this.LIZ.LIZIZ(0, "get token success", bundle));
                        iReturn.onSuccess(jSONObject, 0, "success");
                        return;
                    }
                    TerminalMonitor.monitorStatusRate("monitor_carrier_token", 1, this.LIZ.LIZIZ(1, "bundle do not contain access_token", bundle));
                    iReturn.onFailed(1, "bundle do not contain access token");
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[PHI: r1
                  0x0011: PHI (r1v4 int) = (r1v0 int), (r1v5 int) binds: [B:25:0x0051, B:8:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C0VIV
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJ(X.C0V1C r6) throws java.lang.NumberFormatException {
                    /*
                        r5 = this;
                        com.ss.android.ugc.aweme.account.web.bullet.GetCarrierAuthTokenMethodV3 r2 = r5.LIZ
                        r4 = 2
                        if (r6 == 0) goto L50
                        java.lang.String r0 = r6.LIZJ
                        if (r0 == 0) goto L50
                        int r1 = java.lang.Integer.parseInt(r0)
                    Ld:
                        java.lang.String r0 = r6.LIZLLL
                        if (r0 != 0) goto L13
                    L11:
                        java.lang.String r0 = "on Error"
                    L13:
                        r3 = 0
                        org.json.JSONObject r2 = r2.LIZIZ(r1, r0, r3)
                        java.lang.String r1 = "monitor_carrier_token"
                        r0 = 1
                        com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r1, r0, r2)
                        X.0KvI r2 = r2
                        if (r6 == 0) goto L2a
                        java.lang.String r0 = r6.LIZJ
                        if (r0 == 0) goto L2a
                        int r4 = java.lang.Integer.parseInt(r0)
                    L2a:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "get carrier auth token failed: error_code = "
                        r1.append(r0)
                        if (r6 == 0) goto L4e
                        java.lang.String r0 = r6.LIZJ
                    L37:
                        r1.append(r0)
                        java.lang.String r0 = ", message = "
                        r1.append(r0)
                        if (r6 == 0) goto L43
                        java.lang.String r3 = r6.LJ
                    L43:
                        r1.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.onFailed(r4, r0)
                        return
                    L4e:
                        r0 = r3
                        goto L37
                    L50:
                        r1 = 2
                        if (r6 == 0) goto L11
                        goto Ld
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C806460VdZ.LJ(X.0V1C):void");
                }
            });
        } else {
            iReturn.onFailed(1, "one key login service is null");
        }
    }

    public final JSONObject LIZIZ(int i, String str, Bundle bundle) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", str);
        if (bundle != null) {
            eventJsonBuilderNewBuilder.addValuePair("authType", bundle.getString("authType", ""));
            eventJsonBuilderNewBuilder.addValuePair("raw_result", bundle.getString("raw_result", ""));
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }
}
