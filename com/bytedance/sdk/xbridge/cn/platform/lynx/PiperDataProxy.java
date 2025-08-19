package com.bytedance.sdk.xbridge.cn.platform.lynx;

import com.lynx.react.bridge.PiperData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PiperDataProxy {
    public PiperData LIZ;
    public final Map<String, ? extends Object> LIZIZ;
    public final JSONObject LIZJ;

    public PiperDataProxy() {
    }

    public final JSONObject toJsonObject() {
        if (this.LIZIZ != null) {
            return new JSONObject(this.LIZIZ);
        }
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject != null) {
            Intrinsics.checkNotNull(jSONObject);
            return jSONObject;
        }
        return new JSONObject();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PiperDataProxy(Map<String, ? extends Object> map) {
        this();
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = new PiperData(map, true);
        this.LIZIZ = map;
    }

    public final Object getValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, ? extends Object> map = this.LIZIZ;
        if (map != null) {
            return map.get(key);
        }
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.opt(key);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PiperDataProxy(JSONObject obj) {
        this();
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.LIZ = new PiperData(obj, true);
        this.LIZJ = obj;
    }
}
