package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C1517480pTz;
import X.C1GCU;
import X.C2332321GBf;
import X.C2332391GBm;
import X.InterfaceC1508420pFN;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BridgeDowngradePlugin extends AbstractC2332661GCn {
    public final C1GCU<C1517480pTz> LIZJ;

    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "bridgeDowngrade";
    }

    public static JavaOnlyArray LJI(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof JSONObject) {
                javaOnlyArray.add(LJII((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                javaOnlyArray.add(LJI((JSONArray) objOpt));
            } else {
                javaOnlyArray.add(objOpt);
            }
        }
        return javaOnlyArray;
    }

    public static JavaOnlyMap LJII(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof JSONObject) {
                javaOnlyMap.put(next, LJII((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                javaOnlyMap.put(next, LJI((JSONArray) objOpt));
            } else if (objOpt == JSONObject.NULL) {
                javaOnlyMap.put(next, null);
            } else {
                javaOnlyMap.put(next, objOpt);
            }
        }
        return javaOnlyMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BridgeDowngradePlugin(C2332391GBm runtime, C2332321GBf manifest) {
        super(runtime);
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        this.LIZJ = new C1GCU<>();
    }

    @Override // X.AbstractC2332661GCn
    public final void onEvent(String event, final Object... args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        if (!Intrinsics.areEqual("event-on-bind-bridge-handle", event)) {
            return;
        }
        this.LIZJ.LIZJ(new InterfaceC1508420pFN() { // from class: X.0pTy
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) throws JSONException {
                InterfaceC1517400pTr interfaceC1517400pTr;
                JavaOnlyMap javaOnlyMap;
                C1517480pTz c1517480pTz = (C1517480pTz) obj;
                Object obj2 = args[0];
                JSONObject jSONObject = null;
                if ((obj2 instanceof InterfaceC1517400pTr) && (interfaceC1517400pTr = (InterfaceC1517400pTr) obj2) != null) {
                    this.LIZIZ.LJI.toString();
                    String str = c1517480pTz.LIZ;
                    ReadableMap readableMap = c1517480pTz.LIZIZ;
                    if ((readableMap instanceof JavaOnlyMap) && (javaOnlyMap = (JavaOnlyMap) readableMap) != null) {
                        jSONObject = javaOnlyMap.toJSONObject();
                    }
                    interfaceC1517400pTr.LIZJ(str, jSONObject, new C1517460pTx(c1517480pTz, this));
                    return;
                }
                Callback callback = c1517480pTz.LIZJ;
                if (callback == null) {
                    return;
                }
                JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                javaOnlyMap2.put("code", -2);
                callback.invoke(javaOnlyMap2);
            }
        });
    }
}
