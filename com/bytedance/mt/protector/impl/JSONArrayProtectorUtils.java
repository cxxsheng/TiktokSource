package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1259140ilJ;
import X.C1277540jEz;
import com.bytedance.mt.protector.ProtectorType;
import com.bytedance.mt.protector.SelfDataManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes21.dex */
public class JSONArrayProtectorUtils {
    public static JSONArray createJSONArray(JSONTokener jSONTokener) {
        String string;
        if (C1259090ilE.LIZIZ()) {
            try {
                return new JSONArray(jSONTokener);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ == null) {
                    if (jSONTokener != null) {
                        string = jSONTokener.toString();
                    } else {
                        string = "null JSONTokener";
                    }
                    addSelfData("createJSONArray", th, string);
                    throw th;
                }
                Object obj = c1259140ilJLIZ.LIZ;
                if (obj instanceof JsonElement) {
                    return new JSONArray(obj.toString());
                }
                return null;
            }
        }
        return new JSONArray(jSONTokener);
    }

    public static JSONArray createJSONArray(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return new JSONArray(str);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return new JSONArray(obj.toString());
                    }
                    return null;
                }
                addSelfData("createJSONArray", th, str);
                throw th;
            }
        }
        return new JSONArray(str);
    }

    public static String getString(JSONArray jSONArray, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONArray.getString(i);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return (String) c1259140ilJLIZ.LIZ;
                }
                throw th;
            }
        }
        return jSONArray.getString(i);
    }

    public static boolean getBoolean(JSONArray jSONArray, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONArray.getBoolean(i);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return ((Boolean) c1259140ilJLIZ.LIZ).booleanValue();
                }
                throw th;
            }
        }
        return jSONArray.getBoolean(i);
    }

    public static double getDouble(JSONArray jSONArray, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONArray.getDouble(i);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return ((Double) c1259140ilJLIZ.LIZ).doubleValue();
                }
                throw th;
            }
        }
        return jSONArray.getDouble(i);
    }

    public static int getInt(JSONArray jSONArray, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONArray.getInt(i);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return ((Integer) c1259140ilJLIZ.LIZ).intValue();
                }
                throw th;
            }
        }
        return jSONArray.getInt(i);
    }

    public static JSONArray getJSONArray(JSONArray jSONArray, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONArray.getJSONArray(i);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return new JSONArray(obj.toString());
                    }
                    return null;
                }
                throw th;
            }
        }
        return jSONArray.getJSONArray(i);
    }

    public static JSONObject getJSONObject(JSONArray jSONArray, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONArray.getJSONObject(i);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return new JSONObject(obj.toString());
                    }
                    return null;
                }
                throw th;
            }
        }
        return jSONArray.getJSONObject(i);
    }

    public static long getLong(JSONArray jSONArray, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONArray.getLong(i);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return ((Long) c1259140ilJLIZ.LIZ).longValue();
                }
                throw th;
            }
        }
        return jSONArray.getLong(i);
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
}
