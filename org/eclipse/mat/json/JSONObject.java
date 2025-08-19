package org.eclipse.mat.json;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.eclipse.mat.json.JSONStringer;

/* loaded from: classes21.dex */
public class JSONObject {
    public static final Double NEGATIVE_ZERO = Double.valueOf(-0.0d);
    public static final Object NULL = new Object() { // from class: org.eclipse.mat.json.JSONObject.1
        public boolean equals(Object obj) {
            return obj == this || obj == null;
        }

        public String toString() {
            return "null";
        }
    };
    public final Map<String, Object> nameValuePairs;

    public int length() {
        return this.nameValuePairs.size();
    }

    public Iterator keys() {
        return this.nameValuePairs.keySet().iterator();
    }

    public String toString() {
        try {
            JSONStringer jSONStringer = new JSONStringer();
            writeTo(jSONStringer);
            return jSONStringer.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public JSONObject() {
        this.nameValuePairs = new HashMap();
    }

    public JSONArray names() {
        if (this.nameValuePairs.isEmpty()) {
            return null;
        }
        return new JSONArray(new ArrayList(this.nameValuePairs.keySet()));
    }

    public boolean has(String str) {
        return this.nameValuePairs.containsKey(str);
    }

    public Object opt(String str) {
        return this.nameValuePairs.get(str);
    }

    public boolean optBoolean(String str) {
        return optBoolean(str, false);
    }

    public double optDouble(String str) {
        return optDouble(str, Double.NaN);
    }

    public int optInt(String str) {
        return optInt(str, 0);
    }

    public long optLong(String str) {
        return optLong(str, 0L);
    }

    public String optString(String str) {
        return optString(str, "");
    }

    public Object remove(String str) {
        return this.nameValuePairs.remove(str);
    }

    public JSONObject(String str) {
        this(new JSONTokener(str));
    }

    public String checkName(String str) throws JSONException {
        if (str != null) {
            return str;
        }
        throw new JSONException("Names must be non-null");
    }

    public boolean isNull(String str) {
        Object obj = this.nameValuePairs.get(str);
        if (obj != null && obj != NULL) {
            return false;
        }
        return true;
    }

    public JSONArray optJSONArray(String str) {
        Object objOpt = opt(str);
        if (objOpt instanceof JSONArray) {
            return (JSONArray) objOpt;
        }
        return null;
    }

    public JSONObject optJSONObject(String str) {
        Object objOpt = opt(str);
        if (objOpt instanceof JSONObject) {
            return (JSONObject) objOpt;
        }
        return null;
    }

    public Object get(String str) throws JSONException {
        Object obj = this.nameValuePairs.get(str);
        if (obj != null) {
            return obj;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No value for ");
        sb.append(str);
        throw new JSONException(StringBuilderCache.release(sb));
    }

    public boolean getBoolean(String str) throws JSONException {
        Object obj = get(str);
        Boolean bool = JSON.toBoolean(obj);
        if (bool != null) {
            return bool.booleanValue();
        }
        throw JSON.typeMismatch(str, obj, "boolean");
    }

    public double getDouble(String str) throws JSONException {
        Object obj = get(str);
        Double d = JSON.toDouble(obj);
        if (d != null) {
            return d.doubleValue();
        }
        throw JSON.typeMismatch(str, obj, "double");
    }

    public int getInt(String str) throws JSONException {
        Object obj = get(str);
        Integer integer = JSON.toInteger(obj);
        if (integer != null) {
            return integer.intValue();
        }
        throw JSON.typeMismatch(str, obj, "int");
    }

    public JSONArray getJSONArray(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        throw JSON.typeMismatch(str, obj, "JSONArray");
    }

    public JSONObject getJSONObject(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        throw JSON.typeMismatch(str, obj, "JSONObject");
    }

    public long getLong(String str) throws JSONException {
        Object obj = get(str);
        Long l = JSON.toLong(obj);
        if (l != null) {
            return l.longValue();
        }
        throw JSON.typeMismatch(str, obj, "long");
    }

    public String getString(String str) throws JSONException {
        Object obj = get(str);
        String string = JSON.toString(obj);
        if (string != null) {
            return string;
        }
        throw JSON.typeMismatch(str, obj, "String");
    }

    public String toString(int i) {
        JSONStringer jSONStringer = new JSONStringer(i);
        writeTo(jSONStringer);
        return jSONStringer.toString();
    }

    public JSONObject(JSONTokener jSONTokener) throws JSONException {
        Object objNextValue = jSONTokener.nextValue();
        if (objNextValue instanceof JSONObject) {
            this.nameValuePairs = ((JSONObject) objNextValue).nameValuePairs;
            return;
        }
        throw JSON.typeMismatch(objNextValue, "JSONObject");
    }

    public static String numberToString(Number number) throws JSONException {
        if (number != null) {
            double dDoubleValue = number.doubleValue();
            JSON.checkDouble(dDoubleValue);
            if (number.equals(NEGATIVE_ZERO)) {
                return "-0";
            }
            long jLongValue = number.longValue();
            if (dDoubleValue == jLongValue) {
                return Long.toString(jLongValue);
            }
            return number.toString();
        }
        throw new JSONException("Number must be non-null");
    }

    public static String quote(String str) {
        if (str == null) {
            return "\"\"";
        }
        try {
            JSONStringer jSONStringer = new JSONStringer();
            JSONStringer.Scope scope = JSONStringer.Scope.NULL;
            jSONStringer.open(scope, "");
            jSONStringer.value(str);
            jSONStringer.close(scope, scope, "");
            return jSONStringer.toString();
        } catch (JSONException unused) {
            throw new AssertionError();
        }
    }

    public JSONArray toJSONArray(JSONArray jSONArray) {
        int length;
        JSONArray jSONArray2 = new JSONArray();
        if (jSONArray == null || (length = jSONArray.length()) == 0) {
            return null;
        }
        for (int i = 0; i < length; i++) {
            jSONArray2.put(opt(JSON.toString(jSONArray.opt(i))));
        }
        return jSONArray2;
    }

    public void writeTo(JSONStringer jSONStringer) {
        jSONStringer.object();
        for (Map.Entry<String, Object> entry : this.nameValuePairs.entrySet()) {
            jSONStringer.key(entry.getKey());
            jSONStringer.value(entry.getValue());
        }
        jSONStringer.endObject();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JSONObject(Map map) {
        this();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key != null) {
                this.nameValuePairs.put(key, entry.getValue());
            } else {
                throw null;
            }
        }
    }

    public boolean optBoolean(String str, boolean z) {
        Boolean bool = JSON.toBoolean(opt(str));
        if (bool != null) {
            return bool.booleanValue();
        }
        return z;
    }

    public double optDouble(String str, double d) {
        Double d2 = JSON.toDouble(opt(str));
        if (d2 != null) {
            return d2.doubleValue();
        }
        return d;
    }

    public int optInt(String str, int i) {
        Integer integer = JSON.toInteger(opt(str));
        if (integer != null) {
            return integer.intValue();
        }
        return i;
    }

    public long optLong(String str, long j) {
        Long l = JSON.toLong(opt(str));
        if (l != null) {
            return l.longValue();
        }
        return j;
    }

    public String optString(String str, String str2) {
        String string = JSON.toString(opt(str));
        if (string != null) {
            return string;
        }
        return str2;
    }

    public JSONObject put(String str, int i) throws JSONException {
        Map<String, Object> map = this.nameValuePairs;
        checkName(str);
        map.put(str, Integer.valueOf(i));
        return this;
    }

    public JSONObject putOpt(String str, Object obj) {
        if (str != null && obj != null) {
            put(str, obj);
            return this;
        }
        return this;
    }

    public JSONObject put(String str, double d) throws JSONException {
        Map<String, Object> map = this.nameValuePairs;
        checkName(str);
        JSON.checkDouble(d);
        map.put(str, Double.valueOf(d));
        return this;
    }

    public JSONObject accumulate(String str, Object obj) throws JSONException {
        Map<String, Object> map = this.nameValuePairs;
        checkName(str);
        Object obj2 = map.get(str);
        if (obj2 == null) {
            put(str, obj);
            return this;
        }
        if (obj instanceof Number) {
            JSON.checkDouble(((Number) obj).doubleValue());
        }
        if (obj2 instanceof JSONArray) {
            ((JSONArray) obj2).put(obj);
            return this;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(obj2);
        jSONArray.put(obj);
        this.nameValuePairs.put(str, jSONArray);
        return this;
    }

    public JSONObject put(String str, long j) throws JSONException {
        Map<String, Object> map = this.nameValuePairs;
        checkName(str);
        map.put(str, Long.valueOf(j));
        return this;
    }

    public JSONObject(JSONObject jSONObject, String[] strArr) {
        this();
        for (String str : strArr) {
            Object objOpt = jSONObject.opt(str);
            if (objOpt != null) {
                this.nameValuePairs.put(str, objOpt);
            }
        }
    }

    public JSONObject put(String str, boolean z) throws JSONException {
        Map<String, Object> map = this.nameValuePairs;
        checkName(str);
        map.put(str, Boolean.valueOf(z));
        return this;
    }

    public JSONObject put(String str, Object obj) {
        if (obj == null) {
            this.nameValuePairs.remove(str);
            return this;
        }
        if (obj instanceof Number) {
            JSON.checkDouble(((Number) obj).doubleValue());
        }
        Map<String, Object> map = this.nameValuePairs;
        checkName(str);
        map.put(str, obj);
        return this;
    }
}
