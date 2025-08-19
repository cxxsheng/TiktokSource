package com.tt.miniapp.component.nativeview;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class ParamsProvider {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final JsonParamsProvider from(JSONObject jSONObject) {
        return Companion.from(jSONObject);
    }

    public abstract JSONObject asJsonObj();

    public abstract boolean has(String str);

    public abstract Iterator<String> keySet();

    public abstract Object opt(String str);

    public abstract void put(String str, Object obj);

    public static final class JsonParamsProvider extends ParamsProvider {
        public JSONObject jsonObject;

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public JSONObject asJsonObj() {
            return this.jsonObject;
        }

        public final JSONObject getJsonObject() {
            return this.jsonObject;
        }

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public Iterator<String> keySet() {
            return this.jsonObject.keys();
        }

        public JsonParamsProvider() {
            this(new JSONObject());
        }

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public boolean has(String str) {
            return this.jsonObject.has(str);
        }

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public Object opt(String str) {
            return this.jsonObject.opt(str);
        }

        public final void setJsonObject(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
            this.jsonObject = jSONObject;
        }

        public JsonParamsProvider(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            this.jsonObject = jsonObject;
        }

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public void put(String str, Object obj) throws JSONException {
            try {
                this.jsonObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.par34", "pu", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static final class Empty extends ParamsProvider {
        public static final Empty INSTANCE = new Empty();

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public boolean has(String str) {
            return false;
        }

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public Iterator<String> keySet() {
            return null;
        }

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public Object opt(String str) {
            return null;
        }

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public void put(String str, Object obj) {
        }

        @Override // com.tt.miniapp.component.nativeview.ParamsProvider
        public JSONObject asJsonObj() {
            return new JSONObject();
        }
    }

    public static final class Companion {
        @JvmStatic
        public final JsonParamsProvider from(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            return new JsonParamsProvider(jsonObject);
        }
    }

    private final String toString(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final Double optDouble(String str) {
        return toDouble(opt(str));
    }

    public final void putAll(ParamsProvider paramsProvider) {
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        Iterator<String> itKeySet = paramsProvider.keySet();
        if (itKeySet != null) {
            while (itKeySet.hasNext()) {
                String next = itKeySet.next();
                put(next, paramsProvider.opt(next));
            }
        }
    }

    private final Double toDouble(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.par36", "toDouble", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    private final Integer toInteger(Object obj) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            try {
                return Integer.valueOf((int) Double.parseDouble((String) obj));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.par36", "tint20", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public int optInt(String str, int i) {
        Integer integer = toInteger(opt(str));
        if (integer != null) {
            return integer.intValue();
        }
        return i;
    }

    public String optString(String str, String str2) {
        String string = toString(opt(str));
        if (string != null) {
            return string;
        }
        return str2;
    }
}
