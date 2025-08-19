package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1259140ilJ;
import X.C1277540jEz;
import com.bytedance.mt.protector.ProtectorType;
import com.bytedance.mt.protector.SelfDataManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.Reader;
import java.lang.reflect.Type;

/* loaded from: classes21.dex */
public class GsonProtectorUtils {
    public static <T> T fromJson(Gson gson, JsonReader jsonReader, Type type) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return (T) gson.fromJson(jsonReader, type);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ == null) {
                    addSelfData("fromJson", th, "unsupport JsonReader");
                    throw th;
                }
                Object obj = c1259140ilJLIZ.LIZ;
                if (obj instanceof JsonElement) {
                    return (T) gson.fromJson((JsonElement) obj, type);
                }
                return null;
            }
        }
        return (T) gson.fromJson(jsonReader, type);
    }

    public static String toJson(Gson gson, JsonElement jsonElement) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return gson.toJson(jsonElement);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return (String) c1259140ilJLIZ.LIZ;
                }
                throw th;
            }
        }
        return gson.toJson(jsonElement);
    }

    public static JsonElement toJsonTree(Gson gson, Object obj) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return gson.toJsonTree(obj);
            } catch (Throwable th) {
                if (C1259090ilE.LIZ(ProtectorType.JSON, th) != null) {
                    return null;
                }
                throw th;
            }
        }
        return gson.toJsonTree(obj);
    }

    public static JsonElement parse(JsonParser jsonParser, String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jsonParser.parse(str);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof String) {
                        return jsonParser.parse((String) obj);
                    }
                    return null;
                }
                addSelfData("parse", th, str);
                throw th;
            }
        }
        return jsonParser.parse(str);
    }

    public static String toJson(Gson gson, Object obj) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return gson.toJson(obj);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return (String) c1259140ilJLIZ.LIZ;
                }
                throw th;
            }
        }
        return gson.toJson(obj);
    }

    public static void addSelfData(String str, Throwable th, JsonElement jsonElement) {
        String string;
        if (jsonElement != null) {
            string = jsonElement.toString();
        } else {
            string = "null-param";
        }
        addSelfData(str, th, string);
    }

    public static void addSelfData(String str, Throwable th, String str2) {
        try {
            String strLIZ = C1277540jEz.LIZ(th);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("stackTrace", strLIZ);
            jsonObject.addProperty("inputData", str2);
            SelfDataManager.LJ.LIZ(str, th, jsonObject);
        } catch (Throwable unused) {
            C1259090ilE.LJ.LIZ();
        }
    }

    public static <T> T fromJson(Gson gson, String str, Type type) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return (T) gson.fromJson(str, type);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return (T) gson.fromJson((JsonElement) obj, type);
                    }
                    return null;
                }
                addSelfData("fromJson", th, str);
                throw th;
            }
        }
        return (T) gson.fromJson(str, type);
    }

    public static JsonElement toJsonTree(Gson gson, Object obj, Type type) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return gson.toJsonTree(obj, type);
            } catch (Throwable th) {
                if (C1259090ilE.LIZ(ProtectorType.JSON, th) != null) {
                    return null;
                }
                throw th;
            }
        }
        return gson.toJsonTree(obj, type);
    }

    public static <T> T fromJson(Gson gson, JsonElement jsonElement, Class<T> cls) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return (T) gson.fromJson(jsonElement, (Class) cls);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return (T) gson.fromJson((JsonElement) obj, (Class) cls);
                    }
                    return null;
                }
                addSelfData("fromJson", th, jsonElement);
                throw th;
            }
        }
        return (T) gson.fromJson(jsonElement, (Class) cls);
    }

    public static String toJson(Gson gson, Object obj, Type type) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return gson.toJson(obj, type);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return (String) c1259140ilJLIZ.LIZ;
                }
                throw th;
            }
        }
        return gson.toJson(obj, type);
    }

    public static <T> T fromJson(Gson gson, JsonElement jsonElement, Type type) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return (T) gson.fromJson(jsonElement, type);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return (T) gson.fromJson((JsonElement) obj, type);
                    }
                    return null;
                }
                addSelfData("fromJson", th, jsonElement);
                throw th;
            }
        }
        return (T) gson.fromJson(jsonElement, type);
    }

    public static void toJson(Gson gson, JsonElement jsonElement, Appendable appendable) {
        if (C1259090ilE.LIZIZ()) {
            try {
                gson.toJson(jsonElement, appendable);
            } catch (Throwable th) {
                if (C1259090ilE.LIZ(ProtectorType.JSON, th) != null) {
                    return;
                } else {
                    throw th;
                }
            }
        }
        gson.toJson(jsonElement, appendable);
    }

    public static <T> T fromJson(Gson gson, String str, Class<T> cls) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return (T) gson.fromJson(str, (Class) cls);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return (T) gson.fromJson((JsonElement) obj, (Class) cls);
                    }
                    return null;
                }
                addSelfData("fromJson", th, str);
                throw th;
            }
        }
        return (T) gson.fromJson(str, (Class) cls);
    }

    public static void toJson(Gson gson, Object obj, Appendable appendable) {
        if (C1259090ilE.LIZIZ()) {
            try {
                gson.toJson(obj, appendable);
            } catch (Throwable th) {
                if (C1259090ilE.LIZ(ProtectorType.JSON, th) != null) {
                    return;
                } else {
                    throw th;
                }
            }
        }
        gson.toJson(obj, appendable);
    }

    public static <T> T fromJson(Gson gson, Reader reader, Type type) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return (T) gson.fromJson(reader, type);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return (T) gson.fromJson((JsonElement) obj, type);
                    }
                    return null;
                }
                addSelfData("fromJson", th, "unsupport Reader");
                throw th;
            }
        }
        return (T) gson.fromJson(reader, type);
    }

    public static <T> T fromJson(Gson gson, Reader reader, Class<T> cls) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return (T) gson.fromJson(reader, (Class) cls);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return (T) gson.fromJson((JsonElement) obj, (Class) cls);
                    }
                    return null;
                }
                addSelfData("fromJson", th, "unsupport Reader");
                throw th;
            }
        }
        return (T) gson.fromJson(reader, (Class) cls);
    }

    public static void toJson(Gson gson, Object obj, Type type, Appendable appendable) {
        if (C1259090ilE.LIZIZ()) {
            try {
                gson.toJson(obj, type, appendable);
            } catch (Throwable th) {
                if (C1259090ilE.LIZ(ProtectorType.JSON, th) != null) {
                    return;
                } else {
                    throw th;
                }
            }
        }
        gson.toJson(obj, type, appendable);
    }

    public static void toJson(Gson gson, Object obj, Type type, JsonWriter jsonWriter) {
        if (C1259090ilE.LIZIZ()) {
            try {
                gson.toJson(obj, type, jsonWriter);
            } catch (Throwable th) {
                if (C1259090ilE.LIZ(ProtectorType.JSON, th) != null) {
                    return;
                } else {
                    throw th;
                }
            }
        }
        gson.toJson(obj, type, jsonWriter);
    }
}
