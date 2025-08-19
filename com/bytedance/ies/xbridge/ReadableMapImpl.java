package com.bytedance.ies.xbridge;

import X.C1507470pDq;
import X.C1507480pDr;
import X.C600502Fs;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ReadableMapImpl implements XReadableMap {
    public final JSONObject LIZ;

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final Map<String, Object> toMap() {
        return C600502Fs.LIZIZ(this.LIZ);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XKeyIterator keyIterator() {
        final Iterator<String> itKeys = this.LIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "origin.keys()");
        return new XKeyIterator(itKeys) { // from class: X.0cOK
            public final Iterator<String> LIZ;

            @Override // com.bytedance.ies.xbridge.XKeyIterator
            public final boolean hasNextKey() {
                return this.LIZ.hasNext();
            }

            @Override // com.bytedance.ies.xbridge.XKeyIterator
            public final String nextKey() {
                return this.LIZ.next();
            }

            {
                Intrinsics.checkNotNullParameter(itKeys, "origin");
                this.LIZ = itKeys;
            }
        };
    }

    public ReadableMapImpl(JSONObject origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final boolean getBoolean(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.optBoolean(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final double getDouble(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.optDouble(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final int getInt(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.optInt(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final boolean hasKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.has(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final boolean isNull(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.isNull(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XDynamic get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C1507470pDq(this.LIZ.opt(name));
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XReadableArray getArray(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        JSONArray jSONArrayOptJSONArray = this.LIZ.optJSONArray(name);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        return new C1507480pDr(jSONArrayOptJSONArray);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XReadableMap getMap(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        JSONObject jSONObjectOptJSONObject = this.LIZ.optJSONObject(name);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return new ReadableMapImpl(jSONObjectOptJSONObject);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final String getString(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strOptString = this.LIZ.optString(name);
        Intrinsics.checkNotNullExpressionValue(strOptString, "origin.optString(name)");
        return strOptString;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XReadableType getType(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object objOpt = this.LIZ.opt(name);
        if (objOpt instanceof JSONArray) {
            return XReadableType.Array;
        }
        if (objOpt instanceof Boolean) {
            return XReadableType.Boolean;
        }
        if (objOpt instanceof JSONObject) {
            return XReadableType.Map;
        }
        if (objOpt instanceof Integer) {
            return XReadableType.Int;
        }
        if (objOpt instanceof Number) {
            return XReadableType.Number;
        }
        if (objOpt instanceof String) {
            return XReadableType.String;
        }
        return XReadableType.Null;
    }
}
