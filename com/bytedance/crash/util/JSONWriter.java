package com.bytedance.crash.util;

import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class JSONWriter {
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

    public JSONWriter(Writer writer) {
        this.LIZ = writer;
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
