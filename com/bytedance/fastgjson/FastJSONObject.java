package com.bytedance.fastgjson;

import X.C1277340jEf;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.internal.Streams;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class FastJSONObject {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static volatile Gson LIZJ;
    public static TransmitHandler LIZLLL;

    public static JSONObject anyToJSONObject(Object obj) {
        Gson gson = LIZJ;
        if (gson == null) {
            synchronized (FastJSONObject.class) {
                gson = LIZJ;
                if (gson == null) {
                    gson = new Gson();
                    LIZJ = gson;
                }
            }
        }
        return anyToJSONObject(gson, obj);
    }

    public static void LIZJ(Throwable th) {
        TransmitHandler transmitHandler = LIZLLL;
        if (transmitHandler == null) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "FastJSONObject_tryThrowFastGJsonErrorException_handler");
            transmitHandler = transmitHandler2;
            LIZLLL = transmitHandler;
        }
        final FastGJsonErrorException fastGJsonErrorException = new FastGJsonErrorException(th);
        transmitHandler.post(new Runnable() { // from class: X.0jEh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                throw fastGJsonErrorException;
            }
        });
    }

    public static JSONObject LIZIZ(JsonElement jsonElement) {
        JSONObject jSONObject;
        if (!LIZ) {
            return new JSONObject(jsonElement.toString());
        }
        try {
            C1277340jEf c1277340jEf = new C1277340jEf();
            Streams.write(jsonElement, c1277340jEf);
            jSONObject = (JSONObject) c1277340jEf.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fastgjson.FastJSONObject", "jsonElementToJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
            if (LIZIZ) {
                LIZJ(th);
                jSONObject = null;
            } else {
                return new JSONObject(jsonElement.toString());
            }
        }
        if (LIZIZ) {
            JSONObject jSONObject2 = new JSONObject(jsonElement.toString());
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
                LIZJ(new RuntimeException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2) + " => " + jSONObject));
            }
        }
        return jSONObject;
    }

    public static JSONObject LIZ(Object obj) {
        Gson gson = LIZJ;
        if (gson == null) {
            synchronized (FastJSONObject.class) {
                gson = LIZJ;
                if (gson == null) {
                    gson = new Gson();
                    LIZJ = gson;
                }
            }
        }
        JSONObject jSONObject = null;
        if (obj instanceof JsonElement) {
            JsonElement jsonElement = (JsonElement) obj;
            try {
                C1277340jEf c1277340jEf = new C1277340jEf();
                Streams.write(jsonElement, c1277340jEf);
                jSONObject = (JSONObject) c1277340jEf.LIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fastgjson.FastJSONObject", "jsonElementToJSONObjectDirectly", "java/lang/Throwable", ProfileManager.VERSION);
                if (LIZIZ) {
                    LIZJ(th);
                } else {
                    return new JSONObject(jsonElement.toString());
                }
            }
            if (LIZIZ) {
                JSONObject jSONObject2 = new JSONObject(jsonElement.toString());
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
                    LIZJ(new RuntimeException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2) + " => " + jSONObject));
                    return jSONObject;
                }
                return jSONObject;
            }
            return jSONObject;
        }
        if (obj != null && !(obj instanceof String)) {
            try {
                C1277340jEf c1277340jEf2 = new C1277340jEf();
                gson.toJson(obj, obj.getClass(), c1277340jEf2);
                jSONObject = (JSONObject) c1277340jEf2.LIZ();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.fastgjson.FastJSONObject", "anyToJSONObjectDirectly", "java/lang/Throwable", ProfileManager.VERSION);
                if (LIZIZ) {
                    LIZJ(th2);
                } else {
                    return new JSONObject(GsonProtectorUtils.toJson(gson, obj));
                }
            }
            if (LIZIZ) {
                JSONObject jSONObject3 = new JSONObject(GsonProtectorUtils.toJson(gson, obj));
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
                    LIZJ(new RuntimeException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3) + " => " + jSONObject));
                    return jSONObject;
                }
                return jSONObject;
            }
            return jSONObject;
        }
        return new JSONObject(GsonProtectorUtils.toJson(gson, obj));
    }

    public static JSONObject anyToJSONObject(Gson gson, Object obj) {
        JSONObject jSONObject;
        if (obj instanceof JsonElement) {
            return LIZIZ((JsonElement) obj);
        }
        if (!LIZ) {
            return new JSONObject(GsonProtectorUtils.toJson(gson, obj));
        }
        if (obj != null && !(obj instanceof String)) {
            try {
                C1277340jEf c1277340jEf = new C1277340jEf();
                gson.toJson(obj, obj.getClass(), c1277340jEf);
                jSONObject = (JSONObject) c1277340jEf.LIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fastgjson.FastJSONObject", "anyToJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
                if (LIZIZ) {
                    LIZJ(th);
                    jSONObject = null;
                } else {
                    return new JSONObject(GsonProtectorUtils.toJson(gson, obj));
                }
            }
            if (LIZIZ) {
                JSONObject jSONObject2 = new JSONObject(GsonProtectorUtils.toJson(gson, obj));
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
                    LIZJ(new RuntimeException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2) + " => " + jSONObject));
                }
            }
            return jSONObject;
        }
        return new JSONObject(GsonProtectorUtils.toJson(gson, obj));
    }
}
