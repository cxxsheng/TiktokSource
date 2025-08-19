package com.bytedance.sdk.bridge.js.delegate;

import X.C1517690pUK;
import android.text.TextUtils;
import com.bytedance.sdk.bridge.js.delegate.JsCallHandler;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IteratorsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class JsCallInterceptor {
    public final ConcurrentHashMap<String, JsCallHandler> LIZ = new ConcurrentHashMap<>();

    public void LIZIZ() {
        Enumeration<JsCallHandler> enumerationElements = this.LIZ.elements();
        Intrinsics.checkExpressionValueIsNotNull(enumerationElements, "jsInfo.elements()");
        Iterator it = CollectionsKt__IteratorsJVMKt.iterator(enumerationElements);
        while (it.hasNext()) {
            ((JsCallHandler) it.next()).onTerminate();
        }
        this.LIZ.clear();
    }

    public boolean LIZ(final String str, final JSONObject jSONObject, final JsBridgeContext jsBridgeContext) {
        if (!TextUtils.isEmpty(str) && this.LIZ.get(str) != null) {
            C1517690pUK.LJI.post(new Runnable() { // from class: X.0pHn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JsCallHandler jsCallHandler = this.a.LIZ.get(str);
                    if (jsCallHandler != null) {
                        jsCallHandler.invoke(jSONObject, jsBridgeContext);
                    }
                }
            });
            return true;
        }
        return false;
    }
}
