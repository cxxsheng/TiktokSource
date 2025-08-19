package com.bytedance.ies.xbridge.model.collections.defaultimpl;

import X.C1507450pDo;
import X.C1507460pDp;
import X.C600402Fr;
import X.C600502Fs;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DefaultXReadableMapImpl implements XReadableMap {
    public final JSONObject origin;

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public Map<String, Object> toMap() {
        return C600402Fr.LIZIZ(this.origin);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XKeyIterator keyIterator() {
        final Iterator<String> itKeys = this.origin.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "origin.keys()");
        return new XKeyIterator(itKeys) { // from class: X.0cOJ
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

    public DefaultXReadableMapImpl(JSONObject origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public boolean getBoolean(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.origin.optBoolean(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public double getDouble(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.origin.optDouble(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public int getInt(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.origin.optInt(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public boolean hasKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.origin.has(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public boolean isNull(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.origin.isNull(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XDynamic get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C1507450pDo(this.origin.opt(name));
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public String getString(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strOptString = this.origin.optString(name);
        Intrinsics.checkNotNullExpressionValue(strOptString, "origin.optString(name)");
        return strOptString;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XReadableArray getArray(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object objOptJSONArray = this.origin.optJSONArray(name);
        if (objOptJSONArray == null) {
            objOptJSONArray = this.origin.opt(name);
        }
        if (objOptJSONArray == null) {
            return null;
        }
        if (objOptJSONArray instanceof JSONArray) {
            return new C1507460pDp((JSONArray) objOptJSONArray);
        }
        if (!(objOptJSONArray instanceof List)) {
            return null;
        }
        return new C1507460pDp(C600502Fs.LIZJ((List) objOptJSONArray));
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XReadableMap getMap(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object objOptJSONObject = this.origin.optJSONObject(name);
        if (objOptJSONObject == null) {
            objOptJSONObject = this.origin.opt(name);
        }
        if (objOptJSONObject == null) {
            return null;
        }
        if (objOptJSONObject instanceof JSONObject) {
            return new DefaultXReadableMapImpl((JSONObject) objOptJSONObject);
        }
        if (!(objOptJSONObject instanceof Map)) {
            return null;
        }
        return new DefaultXReadableMapImpl(C600502Fs.LIZLLL((Map) objOptJSONObject));
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XReadableType getType(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object objOpt = this.origin.opt(name);
        if (!(objOpt instanceof JSONArray) && !(objOpt instanceof List)) {
            if (objOpt instanceof Boolean) {
                return XReadableType.Boolean;
            }
            if (!(objOpt instanceof JSONObject) && !(objOpt instanceof Map)) {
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
            return XReadableType.Map;
        }
        return XReadableType.Array;
    }
}
