package com.taobao.accs.client;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.taobao.accs.utl.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b {
    public Context a;
    public ConcurrentMap<String, Integer> b = new ConcurrentHashMap();
    public long c;
    public String d;
    public String e;

    private void a() {
        try {
            String string = KevaSpAopHook.getSharedPreferences(this.a, this.e, 0).getString("bind_status", null);
            if (TextUtils.isEmpty(string)) {
                ALog.w(this.d, "restoreClients break as packages null", new Object[0]);
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            this.c = JSONArrayProtectorUtils.getLong(jSONArray, 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.c;
            if (jCurrentTimeMillis < 86400000 + j) {
                for (int i = 1; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    this.b.put(JSONObjectProtectorUtils.getString(jSONObject, "p"), Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "s")));
                }
                ALog.i(this.d, "restoreClients success", "mBindStatus", this.b);
                return;
            }
            ALog.i(this.d, "restoreClients expired", "lastFlushTime", Long.valueOf(j));
            this.c = 0L;
        } catch (Exception e) {
            ALog.w(this.d, "restoreClients", e, new Object[0]);
        }
    }

    public boolean d(String str) {
        Integer num = this.b.get(str);
        if (num != null && num.intValue() == 4) {
            return true;
        }
        return false;
    }

    public void a(String str) throws JSONException {
        Integer num = this.b.get(str);
        if (num == null || num.intValue() != 2) {
            this.b.put(str, 2);
            a(this.a, this.e, this.c, this.b);
        }
    }

    public void b(String str) throws JSONException {
        Integer num = this.b.get(str);
        if (num == null || num.intValue() != 4) {
            this.b.put(str, 4);
            a(this.a, this.e, this.c, this.b);
        }
    }

    public boolean c(String str) {
        if (this.b.isEmpty()) {
            a();
        }
        Integer num = this.b.get(str);
        ALog.i(this.d, "isAppBinded", "appStatus", num, "mBindStatus", this.b);
        if (num == null || num.intValue() != 2) {
            return false;
        }
        return true;
    }

    public b(Context context, String str) {
        this.d = "ClientManager_";
        if (context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.d);
            sb.append(str);
            this.d = StringBuilderCache.release(sb);
            this.a = context.getApplicationContext();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ACCS_BIND");
            sb2.append(str);
            this.e = StringBuilderCache.release(sb2);
            a();
            return;
        }
        throw new RuntimeException("Context is null!!");
    }

    public static void a(Context context, String str, long j, Map<String, Integer> map) throws JSONException {
        try {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            JSONArray jSONArray = new JSONArray();
            if (j <= 0 || j >= System.currentTimeMillis()) {
                jSONArray.put(System.currentTimeMillis() - (Math.random() * 8.64E7d));
            } else {
                jSONArray.put(j);
            }
            for (String str2 : strArr) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("p", str2);
                jSONObject.put("s", map.get(str2).intValue());
                jSONArray.put(jSONObject);
            }
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
            editorEdit.putString("bind_status", jSONArray.toString());
            editorEdit.apply();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
