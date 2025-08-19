package org.eclipse.mat.json;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.eclipse.mat.json.JSONStringer;

/* loaded from: classes21.dex */
public class JSONArray {
    public final List<Object> values;

    public JSONArray put(int i, Object obj) throws JSONException {
        if (obj instanceof Number) {
            JSON.checkDouble(((Number) obj).doubleValue());
        }
        while (this.values.size() <= i) {
            this.values.add(null);
        }
        this.values.set(i, obj);
        return this;
    }

    public int hashCode() {
        return this.values.hashCode();
    }

    public int length() {
        return this.values.size();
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

    public JSONArray() {
        this.values = new ArrayList();
    }

    public boolean optBoolean(int i) {
        return optBoolean(i, false);
    }

    public double optDouble(int i) {
        return optDouble(i, Double.NaN);
    }

    public int optInt(int i) {
        return optInt(i, 0);
    }

    public long optLong(int i) {
        return optLong(i, 0L);
    }

    public String optString(int i) {
        return optString(i, "");
    }

    public JSONArray put(Object obj) {
        this.values.add(obj);
        return this;
    }

    public JSONArray(Collection collection) {
        this();
        this.values.addAll(collection);
    }

    public boolean isNull(int i) {
        Object objOpt = opt(i);
        if (objOpt != null && objOpt != JSONObject.NULL) {
            return false;
        }
        return true;
    }

    public JSONArray optJSONArray(int i) {
        Object objOpt = opt(i);
        if (objOpt instanceof JSONArray) {
            return (JSONArray) objOpt;
        }
        return null;
    }

    public JSONObject optJSONObject(int i) {
        Object objOpt = opt(i);
        if (objOpt instanceof JSONObject) {
            return (JSONObject) objOpt;
        }
        return null;
    }

    public JSONArray put(int i) {
        this.values.add(Integer.valueOf(i));
        return this;
    }

    public JSONArray(String str) {
        this(new JSONTokener(str));
    }

    public boolean equals(Object obj) {
        if ((obj instanceof JSONArray) && ((JSONArray) obj).values.equals(this.values)) {
            return true;
        }
        return false;
    }

    public boolean getBoolean(int i) throws JSONException {
        Object obj = get(i);
        Boolean bool = JSON.toBoolean(obj);
        if (bool != null) {
            return bool.booleanValue();
        }
        throw JSON.typeMismatch(Integer.valueOf(i), obj, "boolean");
    }

    public double getDouble(int i) throws JSONException {
        Object obj = get(i);
        Double d = JSON.toDouble(obj);
        if (d != null) {
            return d.doubleValue();
        }
        throw JSON.typeMismatch(Integer.valueOf(i), obj, "double");
    }

    public int getInt(int i) throws JSONException {
        Object obj = get(i);
        Integer integer = JSON.toInteger(obj);
        if (integer != null) {
            return integer.intValue();
        }
        throw JSON.typeMismatch(Integer.valueOf(i), obj, "int");
    }

    public JSONArray getJSONArray(int i) throws JSONException {
        Object obj = get(i);
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        throw JSON.typeMismatch(Integer.valueOf(i), obj, "JSONArray");
    }

    public JSONObject getJSONObject(int i) throws JSONException {
        Object obj = get(i);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        throw JSON.typeMismatch(Integer.valueOf(i), obj, "JSONObject");
    }

    public long getLong(int i) throws JSONException {
        Object obj = get(i);
        Long l = JSON.toLong(obj);
        if (l != null) {
            return l.longValue();
        }
        throw JSON.typeMismatch(Integer.valueOf(i), obj, "long");
    }

    public String getString(int i) throws JSONException {
        Object obj = get(i);
        String string = JSON.toString(obj);
        if (string != null) {
            return string;
        }
        throw JSON.typeMismatch(Integer.valueOf(i), obj, "String");
    }

    public Object opt(int i) {
        if (i >= 0 && i < this.values.size()) {
            return this.values.get(i);
        }
        return null;
    }

    public JSONArray put(boolean z) {
        this.values.add(Boolean.valueOf(z));
        return this;
    }

    public String toString(int i) {
        JSONStringer jSONStringer = new JSONStringer(i);
        writeTo(jSONStringer);
        return jSONStringer.toString();
    }

    public void writeTo(JSONStringer jSONStringer) {
        jSONStringer.array();
        Iterator<Object> it = this.values.iterator();
        while (it.hasNext()) {
            jSONStringer.value(it.next());
        }
        jSONStringer.endArray();
    }

    public String join(String str) {
        JSONStringer jSONStringer = new JSONStringer();
        jSONStringer.open(JSONStringer.Scope.NULL, "");
        int size = this.values.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                jSONStringer.out.append(str);
            }
            jSONStringer.value(this.values.get(i));
        }
        JSONStringer.Scope scope = JSONStringer.Scope.NULL;
        jSONStringer.close(scope, scope, "");
        return jSONStringer.out.toString();
    }

    public JSONObject toJSONObject(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        int iMin = Math.min(jSONArray.length(), this.values.size());
        if (iMin == 0) {
            return null;
        }
        for (int i = 0; i < iMin; i++) {
            jSONObject.put(JSON.toString(jSONArray.opt(i)), opt(i));
        }
        return jSONObject;
    }

    public JSONArray(JSONTokener jSONTokener) throws JSONException {
        Object objNextValue = jSONTokener.nextValue();
        if (objNextValue instanceof JSONArray) {
            this.values = ((JSONArray) objNextValue).values;
            return;
        }
        throw JSON.typeMismatch(objNextValue, "JSONArray");
    }

    public Object get(int i) throws JSONException {
        try {
            Object obj = this.values.get(i);
            if (obj != null) {
                return obj;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Value at ");
            sb.append(i);
            sb.append(" is null.");
            throw new JSONException(StringBuilderCache.release(sb));
        } catch (IndexOutOfBoundsException unused) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Index ");
            sb2.append(i);
            sb2.append(" out of range [0..");
            sb2.append(this.values.size());
            sb2.append(")");
            throw new JSONException(StringBuilderCache.release(sb2));
        }
    }

    public JSONArray put(long j) {
        this.values.add(Long.valueOf(j));
        return this;
    }

    public JSONArray put(double d) throws JSONException {
        List<Object> list = this.values;
        JSON.checkDouble(d);
        list.add(Double.valueOf(d));
        return this;
    }

    public boolean optBoolean(int i, boolean z) {
        Boolean bool = JSON.toBoolean(opt(i));
        if (bool != null) {
            return bool.booleanValue();
        }
        return z;
    }

    public double optDouble(int i, double d) {
        Double d2 = JSON.toDouble(opt(i));
        if (d2 != null) {
            return d2.doubleValue();
        }
        return d;
    }

    public int optInt(int i, int i2) {
        Integer integer = JSON.toInteger(opt(i));
        if (integer != null) {
            return integer.intValue();
        }
        return i2;
    }

    public long optLong(int i, long j) {
        Long l = JSON.toLong(opt(i));
        if (l != null) {
            return l.longValue();
        }
        return j;
    }

    public String optString(int i, String str) {
        String string = JSON.toString(opt(i));
        if (string != null) {
            return string;
        }
        return str;
    }

    public JSONArray put(int i, int i2) throws JSONException {
        put(i, Integer.valueOf(i2));
        return this;
    }

    public JSONArray put(int i, boolean z) throws JSONException {
        put(i, Boolean.valueOf(z));
        return this;
    }

    public JSONArray put(int i, double d) throws JSONException {
        put(i, Double.valueOf(d));
        return this;
    }

    public JSONArray put(int i, long j) throws JSONException {
        put(i, Long.valueOf(j));
        return this;
    }
}
