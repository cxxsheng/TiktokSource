package com.ss.android.ugc.aweme.account.web.jsbridge;

import X.C0VIV;
import X.InterfaceC799770VIu;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class CarrierAuthTokenMethod extends BaseCommonJavaMethod {
    public final Lazy a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarrierAuthTokenMethod(WeakReference<Context> context, IESJsBridge jsBridge) {
        super(jsBridge);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(346));
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
        InterfaceC799770VIu interfaceC799770VIu = (InterfaceC799770VIu) this.a.getValue();
        if (interfaceC799770VIu != null) {
            interfaceC799770VIu.LJ(new C0VIV() { // from class: X.0VdY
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
                        JSONObject jSONObject2 = new JSONObject();
                        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                            for (String str : setKeySet) {
                                Object obj = bundle.get(str);
                                if (obj == null) {
                                    obj = "";
                                }
                                jSONObject2.put(str, obj);
                            }
                        }
                        jSONObject2.put("err_code", 0);
                        TerminalMonitor.monitorStatusRate("monitor_carrier_token", 0, this.LIZ.LJIIIIZZ(0, "get token sucess", bundle));
                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                        if (iReturn2 != null) {
                            iReturn2.onSuccess(jSONObject2, 0, "success");
                            return;
                        }
                        return;
                    }
                    TerminalMonitor.monitorStatusRate("monitor_carrier_token", 1, this.LIZ.LJIIIIZZ(1, "bundle do not contain access_token", bundle));
                    BaseCommonJavaMethod.IReturn iReturn3 = iReturn;
                    if (iReturn3 != null) {
                        iReturn3.onFailed(1, "bundle do not contain access token");
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
                /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[PHI: r1
                  0x0011: PHI (r1v4 int) = (r1v0 int), (r1v5 int) binds: [B:26:0x0053, B:8:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C0VIV
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJ(X.C0V1C r6) throws java.lang.NumberFormatException {
                    /*
                        r5 = this;
                        com.ss.android.ugc.aweme.account.web.jsbridge.CarrierAuthTokenMethod r2 = r5.LIZ
                        r4 = 2
                        if (r6 == 0) goto L52
                        java.lang.String r0 = r6.LIZJ
                        if (r0 == 0) goto L52
                        int r1 = java.lang.Integer.parseInt(r0)
                    Ld:
                        java.lang.String r0 = r6.LIZLLL
                        if (r0 != 0) goto L13
                    L11:
                        java.lang.String r0 = "on Error"
                    L13:
                        r3 = 0
                        org.json.JSONObject r2 = r2.LJIIIIZZ(r1, r0, r3)
                        java.lang.String r1 = "monitor_carrier_token"
                        r0 = 1
                        com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r1, r0, r2)
                        com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn r2 = r2
                        if (r2 == 0) goto L4f
                        if (r6 == 0) goto L2c
                        java.lang.String r0 = r6.LIZJ
                        if (r0 == 0) goto L2c
                        int r4 = java.lang.Integer.parseInt(r0)
                    L2c:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "get carrier auth token failed: errorcode = "
                        r1.append(r0)
                        if (r6 == 0) goto L50
                        java.lang.String r0 = r6.LIZJ
                    L39:
                        r1.append(r0)
                        java.lang.String r0 = ", message = "
                        r1.append(r0)
                        if (r6 == 0) goto L45
                        java.lang.String r3 = r6.LJ
                    L45:
                        r1.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.onFailed(r4, r0)
                    L4f:
                        return
                    L50:
                        r0 = r3
                        goto L39
                    L52:
                        r1 = 2
                        if (r6 == 0) goto L11
                        goto Ld
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C806450VdY.LJ(X.0V1C):void");
                }
            });
        } else {
            if (iReturn == null) {
                return;
            }
            iReturn.onFailed(1, "one key login service is null");
        }
    }

    public final JSONObject LJIIIIZZ(int i, String str, Bundle bundle) {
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
