package com.bytedance.ug.sdk.luckycat.impl.storage;

import X.C1151770fy8;
import X.RunnableC436420GxB;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.storage.ContainerLocalStorage;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ContainerLocalStorage {
    public static ContainerLocalStorage LIZIZ;
    public final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(LuckyCatConfigManager.getInstance().getAppContext(), "luckycat_container_local_storage", 0);

    public enum XReadableType {
        TYPE_BOOLEAN,
        TYPE_INT,
        TYPE_DOUBLE,
        TYPE_ARRAY,
        TYPE_MAP,
        TYPE_STRING
    }

    public static ContainerLocalStorage LIZ() {
        if (LIZIZ == null) {
            synchronized (ContainerLocalStorage.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ContainerLocalStorage();
                }
            }
        }
        return LIZIZ;
    }

    public final boolean LIZJ(final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0fy3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZ.edit().remove(str).apply();
                }
            });
            return true;
        }
        this.LIZ.edit().remove(str).apply();
        return true;
    }

    public final Object LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && this.LIZ.contains(str)) {
            String str2 = "";
            String string = this.LIZ.getString(str, "");
            try {
                JSONObject jSONObject = new JSONObject(string);
                long jOptLong = jSONObject.optLong("expired_time", -1L);
                long jOptLong2 = jSONObject.optLong("storage_time");
                if (jOptLong != -1 && System.currentTimeMillis() - jOptLong2 > TimeUnit.SECONDS.toMillis(jOptLong)) {
                    LIZJ(str);
                    return null;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.sto1.ContainerLocalStorage", "getStorageItem", "org/json/JSONException", ProfileManager.VERSION);
                e.getMessage();
            }
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                if (jSONObject2.names() != null) {
                    JSONArray jSONArrayNames = jSONObject2.names();
                    int i = 0;
                    while (true) {
                        if (i >= jSONArrayNames.length()) {
                            break;
                        }
                        String string2 = JSONArrayProtectorUtils.getString(jSONArrayNames, i);
                        if (TextUtils.isEmpty(string2) || !string2.startsWith("TYPE")) {
                            i++;
                        } else {
                            str2 = string2;
                            break;
                        }
                    }
                    String string3 = JSONObjectProtectorUtils.getString(jSONObject2, str2);
                    switch (C1151770fy8.LIZ[XReadableType.valueOf(str2).ordinal()]) {
                    }
                    return null;
                }
            } catch (IllegalArgumentException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.sto1.ContainerLocalStorage", "unwva", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ug.sd.lu.im.sto1.ContainerLocalStorage", "unwva", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        return null;
    }

    public static String LJ(long j, Object obj) {
        HashMap map = new HashMap();
        if (obj instanceof Boolean) {
            map.put(XReadableType.TYPE_BOOLEAN.name(), obj.toString());
        } else if (obj instanceof Integer) {
            map.put(XReadableType.TYPE_INT.name(), obj.toString());
        } else if (obj instanceof String) {
            map.put(XReadableType.TYPE_STRING.name(), obj);
        } else if (obj instanceof Double) {
            map.put(XReadableType.TYPE_DOUBLE.name(), obj.toString());
        } else if (obj instanceof XReadableArray) {
            map.put(XReadableType.TYPE_ARRAY.name(), XReadableJSONUtils.INSTANCE.xReadableArrayToJSONArray((XReadableArray) obj));
        } else if (obj instanceof XReadableMap) {
            map.put(XReadableType.TYPE_MAP.name(), XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject((XReadableMap) obj));
        } else {
            return "";
        }
        map.put("expired_time", Long.valueOf(j));
        map.put("storage_time", Long.valueOf(System.currentTimeMillis()));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
    }

    public final void LIZLLL(final long j, final Object obj, final String str) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0fy9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SharedPreferences.Editor editorEdit = this.d.LIZ.edit();
                        String str2 = str;
                        ContainerLocalStorage containerLocalStorage = this.d;
                        Object obj2 = obj;
                        long j2 = j;
                        containerLocalStorage.getClass();
                        editorEdit.putString(str2, ContainerLocalStorage.LJ(j2, obj2)).apply();
                    }
                });
            } else {
                this.LIZ.edit().putString(str, LJ(j, obj)).apply();
            }
        }
    }
}
