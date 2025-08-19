package com.bytedance.pia.core.worker.bridge;

import X.AbstractC2332661GCn;
import X.C1517480pTz;
import X.C1GCT;
import X.C2332391GBm;
import X.InterfaceC1508420pFN;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.plugins.BridgeDowngradePlugin;
import com.bytedance.pia.core.utils.WorkerUtils;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.google.gson.JsonObject;

/* loaded from: classes26.dex */
public class BridgeModule extends JSModule {
    public final C1GCT bridge;

    public static JavaOnlyMap invalidParams() {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("code", -3);
        return javaOnlyMap;
    }

    public BridgeModule(Context context, Object obj) {
        super(context, obj);
        this.bridge = (C1GCT) obj;
    }

    private void returnResult(Callback callback, JavaOnlyMap javaOnlyMap) {
        if (callback != null) {
            callback.invoke(javaOnlyMap);
        }
    }

    @JSMethod
    public void call(final String str, final ReadableMap readableMap, final Callback callback) {
        JsonObject jsonObjectLIZLLL;
        if (TextUtils.isEmpty(str)) {
            returnResult(callback, invalidParams());
        }
        ReadableMap map = readableMap.getMap("data");
        if (map != null) {
            jsonObjectLIZLLL = WorkerUtils.LIZLLL(map);
        } else {
            jsonObjectLIZLLL = null;
        }
        this.bridge.LIZIZ(new InterfaceC1508420pFN<JsonObject>() { // from class: X.0pId
            @Override // X.InterfaceC1508420pFN
            public final void accept(JsonObject jsonObject) {
                JsonObject jsonObject2 = jsonObject;
                if (callback != null) {
                    JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                    javaOnlyMap.put("code", 1);
                    if (jsonObject2 != null) {
                        javaOnlyMap.put("data", WorkerUtils.LIZIZ(jsonObject2));
                    }
                    callback.invoke(javaOnlyMap);
                }
            }
        }, new InterfaceC1508420pFN() { // from class: X.0pU0
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                this.LIZ.lambda$call$0(str, readableMap, callback, (PiaMethod.Error) obj);
            }
        }, jsonObjectLIZLLL, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$call$0(String str, ReadableMap readableMap, Callback callback, PiaMethod.Error error) {
        if (error instanceof PiaMethod.UnregisteredError) {
            AbstractC2332661GCn abstractC2332661GCnLJFF = ((C2332391GBm) this.bridge.LIZIZ).LJFF("bridgeDowngrade");
            if (abstractC2332661GCnLJFF instanceof BridgeDowngradePlugin) {
                ((BridgeDowngradePlugin) abstractC2332661GCnLJFF).LIZJ.LIZ(new C1517480pTz(str, readableMap.getMap("rawData"), callback));
                return;
            }
        }
        if (callback == null) {
            return;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (error != null) {
            javaOnlyMap.put("code", Integer.valueOf(error.getCode()));
            javaOnlyMap.put("msg", error.getMessage());
        } else {
            javaOnlyMap.put("code", 0);
        }
        callback.invoke(javaOnlyMap);
    }
}
