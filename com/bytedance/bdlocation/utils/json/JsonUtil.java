package com.bytedance.bdlocation.utils.json;

import O.O;
import android.location.Location;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.model.BaseStation;
import com.bytedance.bdlocation.network.model.WifiInfo;
import com.bytedance.bdlocation.utils.json.deserializer.BDLocationDeserializer;
import com.bytedance.bdlocation.utils.json.deserializer.LocationDeserializer;
import com.bytedance.bdlocation.utils.json.serializer.BDLocationSerializer;
import com.bytedance.bdlocation.utils.json.serializer.LocationSerializer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class JsonUtil {
    public static Gson sGson;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.addDeserializationExclusionStrategy(new SuperclassExclusionStrategy());
        gsonBuilder.addSerializationExclusionStrategy(new SuperclassExclusionStrategy());
        gsonBuilder.registerTypeHierarchyAdapter(Location.class, new LocationSerializer());
        gsonBuilder.registerTypeHierarchyAdapter(Location.class, new LocationDeserializer());
        gsonBuilder.registerTypeHierarchyAdapter(BDLocation.class, new BDLocationSerializer());
        gsonBuilder.registerTypeHierarchyAdapter(BDLocation.class, new BDLocationDeserializer());
        sGson = gsonBuilder.create();
    }

    public static JsonElement safeToJsonTree(Object obj) {
        Logger.d("BDLocation", "Util#safeToJsonTree begin executing");
        try {
            return sGson.toJsonTree(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.ut.jso.JsonUtil", "safeToJsonTree", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.d("BDLocation", O.C("Util#safeToJsonTree occurs exception that ", th.getMessage()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static JsonElement toJsonTreeSafely(Object obj) {
        try {
            return new Gson().toJsonTree(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.ut.jso.JsonUtil", "toJsonTreeSafely", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static JsonElement toJsonTreeSafely(Object obj, Type type) {
        try {
            return new Gson().toJsonTree(obj, type);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.ut.jso.JsonUtil", "toJsonTreeSafely", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static void convertWifiInfoToJSON(JSONObject jSONObject, List<WifiInfo> list) throws JSONException {
        if (list == null) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (WifiInfo wifiInfo : list) {
                if (wifiInfo != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("frequency", wifiInfo.frequency);
                    jSONObject2.put("is_current", wifiInfo.isCurrent);
                    jSONObject2.put("rssi", wifiInfo.rssi);
                    jSONObject2.put("Timestamp", wifiInfo.timeStamp);
                    jSONObject2.put("wifi_mac", wifiInfo.wifiMac);
                    jSONObject2.put("wifi_name", wifiInfo.wifiName);
                    jSONArray.put(jSONObject2);
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("wifi_info_list", jSONArray);
            jSONObject.put("location", jSONObject3);
            jSONObject.put("upload_source", "cold_boot_get_wifi_cache_list");
            jSONObject.put("timestamp", System.currentTimeMillis() / 1000);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.JsonUtil", "convertWifiInfoToJSON", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void convertBssInfoToJSON(JSONObject jSONObject, BaseStation baseStation) throws JSONException {
        if (baseStation != null && baseStation.current != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("bid", baseStation.current.bid);
                jSONObject2.put("bsss", baseStation.current.bsss);
                jSONObject2.put("bw", baseStation.current.bw);
                jSONObject2.put("ci", baseStation.current.ci);
                jSONObject2.put("cid", baseStation.current.cid);
                jSONObject2.put("cpid", baseStation.current.cpid);
                jSONObject2.put("earfcn", baseStation.current.earfcn);
                jSONObject2.put("is_registered", baseStation.current.isRegistered);
                jSONObject2.put("lac", baseStation.current.lac);
                jSONObject2.put("lat", baseStation.current.lat);
                jSONObject2.put("longi", baseStation.current.longi);
                jSONObject2.put("mcc", baseStation.current.mcc);
                jSONObject2.put("mnc", baseStation.current.mnc);
                jSONObject2.put("nci", baseStation.current.nci);
                jSONObject2.put("nid", baseStation.current.nid);
                jSONObject2.put("pci", baseStation.current.pci);
                jSONObject2.put("psc", baseStation.current.psc);
                jSONObject2.put("rssi", baseStation.current.rssi);
                jSONObject2.put("sid", baseStation.current.sid);
                jSONObject2.put("tac", baseStation.current.tac);
                jSONObject2.put("timestamp", baseStation.current.timestamp);
                jSONObject2.put("radio_type", baseStation.current.radioType);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("current", jSONObject2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("base_station", jSONObject3);
                jSONObject.put("location", jSONObject4);
                jSONObject.put("upload_source", "cold_boot_get_base_station");
                jSONObject.put("timestamp", System.currentTimeMillis() / 1000);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.JsonUtil", "convertBssInfoToJSON", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static int safeOptInt(JSONObject jSONObject, String str, int i) {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                i = jSONObject.optInt(str);
                return i;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.ut.jso.JsonUtil", "safeOptInt", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return i;
    }

    public static long safeOptLong(JSONObject jSONObject, String str, long j) {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                j = jSONObject.optLong(str, j);
                return j;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.ut.jso.JsonUtil", "safeOptLong", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return j;
    }

    public static String safeOptString(JSONObject jSONObject, String str, String str2) {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                str2 = jSONObject.optString(str);
                return str2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.ut.jso.JsonUtil", "safeOptString", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return str2;
    }

    public static void safePutBoolean(JSONObject jSONObject, String str, boolean z) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.JsonUtil", "safePutBoolean", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void safePutDouble(JSONObject jSONObject, String str, double d) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, d);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.JsonUtil", "safePutDouble", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void safePutInt(JSONObject jSONObject, String str, int i) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.JsonUtil", "safpuint3", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void safePutLong(JSONObject jSONObject, String str, long j) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.JsonUtil", "safpulon", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void safePutObject(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.JsonUtil", "safePutObject", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void safePutString(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.JsonUtil", "safpustr", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
