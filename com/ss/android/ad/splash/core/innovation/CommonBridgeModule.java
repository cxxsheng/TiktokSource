package com.ss.android.ad.splash.core.innovation;

import X.C1516600pSZ;
import X.C1516670pSg;
import X.InterfaceC1516660pSf;
import X.InterfaceC21385618fr;
import android.content.Context;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CommonBridgeModule extends LynxModule {
    public static final C1516670pSg Companion = new Object() { // from class: X.0pSg
    };
    public final InterfaceC21385618fr mAdManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBridgeModule(Context context, Object param) {
        InterfaceC21385618fr interfaceC21385618fr;
        super(context, param);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param instanceof InterfaceC21385618fr) {
            interfaceC21385618fr = (InterfaceC21385618fr) param;
        } else {
            interfaceC21385618fr = null;
        }
        this.mAdManager = interfaceC21385618fr;
    }

    private final void handleBridgeMethod(String str, JSONObject jSONObject, InterfaceC1516660pSf interfaceC1516660pSf) {
        JSONObject jSONObject2;
        InterfaceC21385618fr interfaceC21385618fr = this.mAdManager;
        if (interfaceC21385618fr == null || (jSONObject2 = interfaceC21385618fr.invoke(str, jSONObject)) == null) {
            jSONObject2 = new JSONObject();
        }
        interfaceC1516660pSf.onComplete(jSONObject2);
    }

    private final void handleCallEvent(String str, JSONObject jSONObject, InterfaceC1516660pSf interfaceC1516660pSf) {
        Set<String> setLJI;
        InterfaceC21385618fr interfaceC21385618fr = this.mAdManager;
        Object obj = null;
        if (interfaceC21385618fr != null && (setLJI = interfaceC21385618fr.LJI()) != null && !setLJI.isEmpty()) {
            Iterator<T> it = setLJI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(next, str)) {
                    obj = next;
                    break;
                }
            }
            String str2 = (String) obj;
            if (str2 != null && str2.length() != 0) {
                handleBridgeMethod(str2, jSONObject, interfaceC1516660pSf);
                return;
            } else {
                interfaceC1516660pSf.onError("bridge method not found");
                return;
            }
        }
        interfaceC1516660pSf.onError("bridge method not found, bridge list is null");
    }

    @LynxMethod
    public final void call(String func, ReadableMap params, final Callback callback) throws JSONException {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        boolean z = false;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/ss/android/ad/splash/core/innovation/CommonBridgeModule", "call", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, func, params, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (func.length() == 0) {
            z = true;
        }
        if (z) {
            lynxBridgeHook.hookReturn(null);
            return;
        }
        C1516600pSZ.LIZ.getClass();
        JSONObject jSONObjectLIZLLL = C1516600pSZ.LIZLLL(params);
        JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectLIZLLL = jSONObjectOptJSONObject;
        }
        handleCallEvent(func, jSONObjectLIZLLL, new InterfaceC1516660pSf() { // from class: X.0pSe
            @Override // X.InterfaceC1516660pSf
            public final void onComplete(JSONObject data) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                C1516600pSZ c1516600pSZ = C1516600pSZ.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put("data", data);
                c1516600pSZ.getClass();
                callback.invoke(C1516600pSZ.LIZIZ(jSONObject));
            }

            @Override // X.InterfaceC1516660pSf
            public final void onError(String message) throws JSONException {
                Intrinsics.checkNotNullParameter(message, "message");
                C1516600pSZ c1516600pSZ = C1516600pSZ.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 0);
                jSONObject.put("msg", message);
                c1516600pSZ.getClass();
                callback.invoke(C1516600pSZ.LIZIZ(jSONObject));
            }
        });
        lynxBridgeHook.hookReturn(null);
    }
}
