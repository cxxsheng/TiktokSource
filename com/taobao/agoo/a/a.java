package com.taobao.agoo.a;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {
    public ConcurrentMap<String, Integer> a = new ConcurrentHashMap();
    public long b;
    public Context c;

    private void a() {
        try {
            String string = KevaSpAopHook.getSharedPreferences(this.c, "AGOO_BIND", 0).getString("bind_status", null);
            if (TextUtils.isEmpty(string)) {
                ALog.w("AgooBindCache", "restoreAgooClients packs null return", new Object[0]);
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            this.b = JSONArrayProtectorUtils.getLong(jSONArray, 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.b;
            if (jCurrentTimeMillis < 86400000 + j) {
                for (int i = 1; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    this.a.put(JSONObjectProtectorUtils.getString(jSONObject, "p"), Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "s")));
                }
                ALog.i("AgooBindCache", "restoreAgooClients", "mAgooBindStatus", this.a);
                return;
            }
            ALog.i("AgooBindCache", "restoreAgooClients expired", "agooLastFlushTime", Long.valueOf(j));
            this.b = 0L;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public a(Context context) {
        if (context != null) {
            this.c = context.getApplicationContext();
            return;
        }
        throw new RuntimeException("Context is null!!");
    }

    public void a(String str) throws JSONException {
        Integer num = this.a.get(str);
        if (num == null || num.intValue() != 2) {
            this.a.put(str, 2);
            com.taobao.accs.client.b.a(this.c, "AGOO_BIND", this.b, this.a);
        }
    }

    public boolean b(String str) {
        if (this.a.isEmpty()) {
            a();
        }
        Integer num = this.a.get(str);
        ALog.i("AgooBindCache", "isAgooRegistered", "packageName", str, "appStatus", num, "agooBindStatus", this.a);
        if (UtilityImpl.a("Agoo_AppStore", this.c) || num == null || num.intValue() != 2) {
            return false;
        }
        return true;
    }
}
