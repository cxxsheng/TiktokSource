package com.ss.android.ugc.aweme.memory;

import X.C688802fj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class OptJSONStringer {
    public static volatile long LIZJ;
    public static volatile long LIZLLL;
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public final StringBuilder LIZ;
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
        if (this.LIZ.length() == 0) {
            return null;
        }
        return this.LIZ.toString();
    }

    public final Scope LJFF() throws JSONException {
        if (!((ArrayList) this.LIZIZ).isEmpty()) {
            return (Scope) ((ArrayList) this.LIZIZ).get(((ArrayList) r1).size() - 1);
        }
        throw new JSONException("Nesting problem");
    }

    public static boolean LIZLLL() {
        long jLJ;
        long jLJ2;
        if (LJ.compareAndSet(0, 1)) {
            try {
                Field declaredField = JSONObject.class.getDeclaredField("nameValuePairs");
                declaredField.setAccessible(true);
                jLJ = C688802fj.LIZIZ().LJ(declaredField);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.opt7", "in", "java/lang/Throwable", ProfileManager.VERSION);
                jLJ = -1;
            }
            LIZJ = jLJ;
            try {
                Field declaredField2 = JSONArray.class.getDeclaredField("values");
                declaredField2.setAccessible(true);
                jLJ2 = C688802fj.LIZIZ().LJ(declaredField2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mem.opt7", "in", "java/lang/Throwable", ProfileManager.VERSION);
                jLJ2 = -1;
            }
            LIZLLL = jLJ2;
            if (jLJ2 != -1 && jLJ != -1) {
                LJ.set(2);
            }
        }
        if (LJ.get() != 2) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() throws JSONException {
        if (((ArrayList) this.LIZIZ).isEmpty()) {
            return;
        }
        Scope scopeLJFF = LJFF();
        if (scopeLJFF == Scope.EMPTY_ARRAY) {
            LJI(Scope.NONEMPTY_ARRAY);
            return;
        }
        if (scopeLJFF == Scope.NONEMPTY_ARRAY) {
            this.LIZ.append(',');
        } else if (scopeLJFF == Scope.DANGLING_KEY) {
            this.LIZ.append(Constants.COLON_SEPARATOR);
            LJI(Scope.NONEMPTY_OBJECT);
        } else if (scopeLJFF == Scope.NULL) {
        } else {
            throw new JSONException("Nesting problem");
        }
    }

    public OptJSONStringer(StringBuilder sb) {
        this.LIZ = sb;
    }

    public final void LJI(Scope scope) {
        ((ArrayList) this.LIZIZ).set(((ArrayList) r1).size() - 1, scope);
    }

    public final void LJIIIIZZ(Object obj) throws JSONException {
        if (!((ArrayList) this.LIZIZ).isEmpty()) {
            if (obj instanceof JSONArray) {
                LJ(Scope.EMPTY_ARRAY, "[");
                Iterator it = ((List) C688802fj.LIZIZ().LIZLLL(obj, LIZLLL)).iterator();
                while (it.hasNext()) {
                    LJIIIIZZ(it.next());
                }
                LIZJ(Scope.EMPTY_ARRAY, Scope.NONEMPTY_ARRAY, "]");
                return;
            }
            if (obj instanceof JSONObject) {
                LIZ(this, (JSONObject) obj);
                return;
            }
            LIZIZ();
            if (obj != null && !(obj instanceof Boolean) && obj != JSONObject.NULL) {
                if (obj instanceof Number) {
                    this.LIZ.append(JSONObject.numberToString((Number) obj));
                    return;
                } else {
                    LJII(obj.toString());
                    return;
                }
            }
            this.LIZ.append(obj);
            return;
        }
        throw new JSONException("Nesting problem");
    }

    public final void LJII(String str) {
        this.LIZ.append("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\f') {
                if (cCharAt != '\r') {
                    if (cCharAt != '\"' && cCharAt != '/' && cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                this.LIZ.append("\\b");
                                break;
                            case '\t':
                                this.LIZ.append("\\t");
                                break;
                            case '\n':
                                this.LIZ.append("\\n");
                                break;
                            default:
                                if (cCharAt <= 31) {
                                    this.LIZ.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                                    break;
                                } else {
                                    this.LIZ.append(cCharAt);
                                    break;
                                }
                        }
                    } else {
                        StringBuilder sb = this.LIZ;
                        sb.append('\\');
                        sb.append(cCharAt);
                    }
                } else {
                    this.LIZ.append("\\r");
                }
            } else {
                this.LIZ.append("\\f");
            }
        }
        this.LIZ.append("\"");
    }

    public final void LJ(Scope scope, String str) throws JSONException {
        if (((ArrayList) this.LIZIZ).isEmpty() && this.LIZ.length() > 0) {
            throw new JSONException("Nesting problem: multiple top-level roots");
        }
        LIZIZ();
        ((ArrayList) this.LIZIZ).add(scope);
        this.LIZ.append(str);
    }

    public static void LIZ(OptJSONStringer optJSONStringer, JSONObject jSONObject) throws JSONException {
        optJSONStringer.getClass();
        optJSONStringer.LJ(Scope.EMPTY_OBJECT, "{");
        for (Map.Entry entry : ((LinkedHashMap) C688802fj.LIZIZ().LIZLLL(jSONObject, LIZJ)).entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                Scope scopeLJFF = optJSONStringer.LJFF();
                if (scopeLJFF == Scope.NONEMPTY_OBJECT) {
                    optJSONStringer.LIZ.append(',');
                } else if (scopeLJFF != Scope.EMPTY_OBJECT) {
                    throw new JSONException("Nesting problem");
                }
                optJSONStringer.LJI(Scope.DANGLING_KEY);
                optJSONStringer.LJII(str);
                optJSONStringer.LJIIIIZZ(entry.getValue());
            } else {
                throw new JSONException("Names must be non-null");
            }
        }
        optJSONStringer.LIZJ(Scope.EMPTY_OBJECT, Scope.NONEMPTY_OBJECT, "}");
    }

    public final void LIZJ(Scope scope, Scope scope2, String str) throws JSONException {
        Scope scopeLJFF = LJFF();
        if (scopeLJFF != scope2 && scopeLJFF != scope) {
            throw new JSONException("Nesting problem");
        }
        ((ArrayList) this.LIZIZ).remove(r1.size() - 1);
        this.LIZ.append(str);
    }
}
