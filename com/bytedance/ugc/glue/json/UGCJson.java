package com.bytedance.ugc.glue.json;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class UGCJson {
    public static UGCJson instance = new UGCJson();

    public <T> T fromJsonImpl(Object obj, Type type) {
        return null;
    }

    public String toJsonImpl(Object obj) {
        return "";
    }

    public static UGCJson getInstance() {
        return instance;
    }

    public final void register() {
        instance = this;
    }

    public static Type buildGenericArrayType(final Type type) {
        return new GenericArrayType(type) { // from class: X.0IIh
            public final Type a;

            @Override // java.lang.reflect.GenericArrayType
            public final Type getGenericComponentType() {
                return this.a;
            }

            {
                this.a = type;
            }
        };
    }

    public static String toJson(Object obj) {
        return getInstance().toJsonImpl(obj);
    }

    public static JSONObject jsonObject(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.u.glue.jso.UGCJson", "job", "java/lang/Throwable", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static JSONObject mergeJSONObject(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectArr != null) {
            for (JSONObject jSONObject2 : jSONObjectArr) {
                if (jSONObject2 != null) {
                    try {
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject.putOpt(next, jSONObject2.get(next));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.u.glue.jso.UGCJson", "merjsonob", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        return jSONObject;
    }

    public static JSONObject jsonObject(Throwable th) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("class", th.getClass().getName());
            jSONObject.put("message", th.getMessage());
            StackTraceElement[] stackTrace = th.getStackTrace();
            for (int i = 0; i < 10; i++) {
                if (i >= stackTrace.length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i];
                jSONObject.put("trace" + i, stackTraceElement.getClassName() + "#" + stackTraceElement.getMethodName() + "@" + stackTraceElement.getLineNumber());
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.u.glue.jso.UGCJson", "job", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public static Type buildParameterizedType(final Type type, final Type... typeArr) {
        return new ParameterizedType(type, typeArr) { // from class: X.0IIg
            public final Type a;
            public final Type[] b;

            @Override // java.lang.reflect.ParameterizedType
            public final Type getOwnerType() {
                return null;
            }

            @Override // java.lang.reflect.ParameterizedType
            public final Type[] getActualTypeArguments() {
                return this.b;
            }

            @Override // java.lang.reflect.ParameterizedType
            public final Type getRawType() {
                return this.a;
            }

            public static void LIZIZ(Type type2) {
                if (type2 instanceof Class) {
                    Class cls = (Class) type2;
                    if (cls.isPrimitive()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ParameterizedType doesn't support primitive Type: ");
                        sb.append(cls);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
            }

            {
                this.a = type;
                this.b = typeArr;
                LIZIZ(type);
                for (Type type2 : typeArr) {
                    LIZIZ(type2);
                }
            }
        };
    }

    public static <T> T convert(Object obj, Type type) {
        return (T) getInstance().convertImpl(obj, type);
    }

    public static <T> T fromJson(String str, Type type) {
        return (T) getInstance().fromJsonImpl(str, type);
    }

    public <T> T convertImpl(Object obj, Type type) {
        return (T) fromJsonImpl(toJsonImpl(obj), type);
    }

    public static <T> T fromJson(Reader reader, Type type) {
        return (T) getInstance().fromJsonImpl(reader, type);
    }

    public static <T> T fromJson(InputStream inputStream, Type type) {
        return (T) getInstance().fromJsonImpl(new InputStreamReader(inputStream), type);
    }

    public static JSONObject put(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (str != null && obj != null) {
            try {
                jSONObject.put(str, obj);
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.u.glue.jso.UGCJson", "pu", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }
}
