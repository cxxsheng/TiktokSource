package com.bytedance.ies.bullet.service.base.bridge;

import X.C1224880hs3;
import com.bytedance.ies.bullet.service.base.IReleasable;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public interface IBridgeMethod extends IReleasable, IGenericBridgeMethod {
    public static final C1224880hs3 Companion = new Object() { // from class: X.0hs3
    };

    /* loaded from: classes26.dex */
    public enum Access {
        PUBLIC,
        PRIVATE,
        PROTECT,
        SECURE
    }

    /* loaded from: classes26.dex */
    public interface ICallback extends IGenericBridgeMethod.ICallback {
        void onComplete(JSONObject jSONObject);

        void onError(int i, String str);

        void onError(int i, String str, JSONObject jSONObject);
    }

    void handle(JSONObject jSONObject, ICallback iCallback);
}
