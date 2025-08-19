package com.bytedance.apm.util;

import X.C1267380iyb;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class JsonUtils {

    public static class JsonWriter {
        public final Writer LIZ;
        public final List<Scope> LIZIZ = new ArrayList();

        public enum Scope {
            EMPTY_ARRAY,
            NONEMPTY_ARRAY,
            EMPTY_OBJECT,
            DANGLING_KEY,
            NONEMPTY_OBJECT,
            NULL
        }

        public final String toString() {
            return "";
        }

        public final Scope LIZLLL() {
            return (Scope) ((ArrayList) this.LIZIZ).get(((ArrayList) r1).size() - 1);
        }

        public final void LIZIZ() throws JSONException, IOException {
            if (((ArrayList) this.LIZIZ).isEmpty()) {
                return;
            }
            Scope scopeLIZLLL = LIZLLL();
            if (scopeLIZLLL == Scope.EMPTY_ARRAY) {
                LJ(Scope.NONEMPTY_ARRAY);
                return;
            }
            if (scopeLIZLLL == Scope.NONEMPTY_ARRAY) {
                this.LIZ.write(44);
            } else if (scopeLIZLLL == Scope.DANGLING_KEY) {
                this.LIZ.write(Constants.COLON_SEPARATOR);
                LJ(Scope.NONEMPTY_OBJECT);
            } else if (scopeLIZLLL == Scope.NULL) {
            } else {
                throw new JSONException("Nesting problem");
            }
        }

        public JsonWriter(C1267380iyb c1267380iyb) {
            this.LIZ = c1267380iyb;
        }

        public final void LJ(Scope scope) {
            ((ArrayList) this.LIZIZ).set(((ArrayList) r1).size() - 1, scope);
        }

        public final void LIZ(JSONArray jSONArray) throws JSONException, IOException {
            Scope scope = Scope.EMPTY_ARRAY;
            LIZIZ();
            ((ArrayList) this.LIZIZ).add(scope);
            this.LIZ.write("[");
            for (int i = 0; i < jSONArray.length(); i++) {
                LJI(jSONArray.get(i));
            }
            LIZLLL();
            ((ArrayList) this.LIZIZ).remove(r1.size() - 1);
            this.LIZ.write("]");
        }

        public final void LIZJ(JSONObject jSONObject) throws JSONException, IOException {
            Scope scope = Scope.EMPTY_OBJECT;
            LIZIZ();
            ((ArrayList) this.LIZIZ).add(scope);
            this.LIZ.write("{");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                Scope scopeLIZLLL = LIZLLL();
                if (scopeLIZLLL == Scope.NONEMPTY_OBJECT) {
                    this.LIZ.write(44);
                } else if (scopeLIZLLL != Scope.EMPTY_OBJECT) {
                    throw new JSONException("Nesting problem");
                }
                LJ(Scope.DANGLING_KEY);
                LJFF(next);
                LJI(obj);
            }
            LIZLLL();
            ((ArrayList) this.LIZIZ).remove(r1.size() - 1);
            this.LIZ.write("}");
        }

        public final void LJI(Object obj) throws JSONException, IOException {
            if (obj instanceof JSONArray) {
                LIZ((JSONArray) obj);
                return;
            }
            if (obj instanceof JSONObject) {
                LIZJ((JSONObject) obj);
                return;
            }
            LIZIZ();
            if (obj != null && obj != JSONObject.NULL) {
                if (obj instanceof Boolean) {
                    this.LIZ.write(String.valueOf(obj));
                    return;
                } else if (obj instanceof Number) {
                    this.LIZ.write(JSONObject.numberToString((Number) obj));
                    return;
                } else {
                    LJFF(obj.toString());
                    return;
                }
            }
            this.LIZ.write("null");
        }

        public final void LJFF(String str) throws IOException {
            this.LIZ.write("\"");
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\f') {
                    if (cCharAt != '\r') {
                        if (cCharAt != '\"' && cCharAt != '/' && cCharAt != '\\') {
                            switch (cCharAt) {
                                case '\b':
                                    this.LIZ.write("\\b");
                                    break;
                                case '\t':
                                    this.LIZ.write("\\t");
                                    break;
                                case '\n':
                                    this.LIZ.write("\\n");
                                    break;
                                default:
                                    if (cCharAt <= 31) {
                                        this.LIZ.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                                        break;
                                    } else {
                                        this.LIZ.write(cCharAt);
                                        break;
                                    }
                            }
                        } else {
                            this.LIZ.write(92);
                            this.LIZ.write(cCharAt);
                        }
                    } else {
                        this.LIZ.write("\\r");
                    }
                } else {
                    this.LIZ.write("\\f");
                }
            }
            this.LIZ.write("\"");
        }
    }

    public static boolean hasData(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            return true;
        }
        return false;
    }

    public static boolean isEmpty(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            return false;
        }
        return true;
    }

    public static int calc(JSONObject jSONObject) {
        try {
            C1267380iyb c1267380iyb = new C1267380iyb();
            new JsonWriter(c1267380iyb).LIZJ(jSONObject);
            return c1267380iyb.a;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.JsonUtils", "calc", "java/lang/Throwable", ProfileManager.VERSION);
            return 0;
        }
    }

    public static JSONObject deepCopy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.JsonUtils", "deecop", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static boolean hasData(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            return true;
        }
        return false;
    }

    public static boolean isEmpty(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            return false;
        }
        return true;
    }

    public static int calc(JSONArray jSONArray) {
        if (jSONArray == null) {
            return 0;
        }
        try {
            C1267380iyb c1267380iyb = new C1267380iyb();
            new JsonWriter(c1267380iyb).LIZ(jSONArray);
            return c1267380iyb.a;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.JsonUtils", "calc", "java/lang/Throwable", ProfileManager.VERSION);
            return 0;
        }
    }

    public static JSONObject copyJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys == null) {
            return null;
        }
        while (itKeys.hasNext()) {
            linkedList.add(itKeys.next());
        }
        try {
            return new JSONObject(jSONObject, (String[]) linkedList.toArray(new String[0]));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.JsonUtils", "copyJson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static JSONObject copyJson2(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys;
        if (jSONObject == null || (itKeys = jSONObject.keys()) == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject2.put(next, jSONObject.opt(next));
        }
        return jSONObject2;
    }

    public static JSONObject safeCopyJson2(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys;
        if (jSONObject == null || (itKeys = jSONObject.keys()) == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.opt(next));
            }
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.JsonUtils", "safeCopyJson2", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static JSONArray safeJsonArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        if (length == 0) {
            return jSONArray;
        }
        try {
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    jSONArray2.put(safeJsonObject((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    jSONArray2.put(safeJsonArray((JSONArray) obj));
                } else {
                    jSONArray2.put(obj);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.JsonUtils", "safeJsonArray", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jSONArray;
    }

    public static JSONObject safeJsonObject(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys == null) {
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt instanceof JSONObject) {
                    jSONObject2.put(next, safeJsonObject((JSONObject) objOpt));
                } else if (objOpt instanceof JSONArray) {
                    jSONObject2.put(next, safeJsonArray((JSONArray) objOpt));
                } else {
                    jSONObject2.put(next, objOpt);
                }
            }
            return jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.JsonUtils", "safeJsonObject", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static void combineJson(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null && jSONObject2.length() > 0) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.JsonUtils", "combineJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static JSONObject copyJson2(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys;
        if (jSONObject == null || jSONObject2 == null || (itKeys = jSONObject2.keys()) == null) {
            return null;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject2.isNull(next)) {
                jSONObject.put(next, jSONObject2.opt(next));
            }
        }
        return jSONObject;
    }

    public static JSONObject optJSONObject(JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject(str2);
    }

    public static boolean optBoolean(JSONObject jSONObject, String str, String str2, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            return z;
        }
        return jSONObjectOptJSONObject.optBoolean(str2, z);
    }

    public static JSONObject optJSONObject(JSONObject jSONObject, String str, String str2, String str3) {
        JSONObject jSONObjectOptJSONObject = optJSONObject(jSONObject, str, str2);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject(str3);
    }

    public static int optInt(JSONObject jSONObject, String str, String str2, String str3) {
        JSONObject jSONObjectOptJSONObject = optJSONObject(jSONObject, str, str2);
        if (jSONObjectOptJSONObject == null) {
            return 0;
        }
        return jSONObjectOptJSONObject.optInt(str3, 0);
    }

    public static int optInt(JSONObject jSONObject, String str, String str2, String str3, int i) {
        JSONObject jSONObjectOptJSONObject = optJSONObject(jSONObject, str, str2);
        if (jSONObjectOptJSONObject == null) {
            return i;
        }
        return jSONObjectOptJSONObject.optInt(str3, i);
    }
}
