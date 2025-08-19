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
public class JSONObjectProtectorUtils {
    public static JSONObject createJSONObject(JSONTokener jSONTokener) {
        String string;
        if (C1259090ilE.LIZIZ()) {
            try {
                return new JSONObject(jSONTokener);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ == null) {
                    if (jSONTokener != null) {
                        string = jSONTokener.toString();
                    } else {
                        string = "null JSONTokener";
                    }
                    addSelfData("createJSONObject", th, string);
                    throw th;
                }
                Object obj = c1259140ilJLIZ.LIZ;
                if (obj instanceof JsonElement) {
                    return new JSONObject(obj.toString());
                }
                return null;
            }
        }
        return new JSONObject(jSONTokener);
    }

    public static JSONObject createJSONObject(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return new JSONObject(str);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    Object obj = c1259140ilJLIZ.LIZ;
                    if (obj instanceof JsonElement) {
                        return new JSONObject(obj.toString());
                    }
                    return null;
                }
                addSelfData("createJSONObject", th, str);
                throw th;
            }
        }
        return new JSONObject(str);
    }

    public static String getString(JSONObject jSONObject, String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONObject.getString(str);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return (String) c1259140ilJLIZ.LIZ;
                }
                throw th;
            }
        }
        return jSONObject.getString(str);
    }

    public static boolean getBoolean(JSONObject jSONObject, String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONObject.getBoolean(str);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return ((Boolean) c1259140ilJLIZ.LIZ).booleanValue();
                }
                throw th;
            }
        }
        return jSONObject.getBoolean(str);
    }

    public static double getDouble(JSONObject jSONObject, String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONObject.getDouble(str);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return ((Double) c1259140ilJLIZ.LIZ).doubleValue();
                }
                throw th;
            }
        }
        return jSONObject.getDouble(str);
    }

    public static int getInt(JSONObject jSONObject, String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONObject.getInt(str);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return ((Integer) c1259140ilJLIZ.LIZ).intValue();
                }
                throw th;
            }
        }
        return jSONObject.getInt(str);
    }

    public static JSONArray getJSONArray(JSONObject jSONObject, String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONObject.getJSONArray(str);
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
        return jSONObject.getJSONArray(str);
    }

    public static JSONObject getJSONObject(JSONObject jSONObject, String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONObject.getJSONObject(str);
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
        return jSONObject.getJSONObject(str);
    }

    public static long getLong(JSONObject jSONObject, String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return jSONObject.getLong(str);
            } catch (Throwable th) {
                C1259140ilJ c1259140ilJLIZ = C1259090ilE.LIZ(ProtectorType.JSON, th);
                if (c1259140ilJLIZ != null) {
                    return ((Long) c1259140ilJLIZ.LIZ).longValue();
                }
                throw th;
            }
        }
        return jSONObject.getLong(str);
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
