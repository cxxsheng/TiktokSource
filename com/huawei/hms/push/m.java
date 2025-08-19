package com.huawei.hms.push;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hms.support.log.HMSLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class m {
    public int B;
    public String D;
    public int b;
    public String c;
    public String d;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f8199m;
    public String n;
    public String o;
    public String p;
    public String r;
    public String s;
    public String z;
    public String a = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public String q = "";

    /* renamed from: t, reason: collision with root package name */
    public int f8200t = i.STYLE_DEFAULT.ordinal();
    public String u = "";
    public String v = "";
    public String w = "";
    public int x = 0;
    public int y = 0;
    public String A = "";
    public String C = "";
    public String E = "";
    public String F = "";

    public String a() {
        return this.f8199m;
    }

    public String b() {
        return this.F;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.l;
    }

    public int e() {
        return this.x;
    }

    public int f() {
        return this.b;
    }

    public String g() {
        return this.v;
    }

    public String h() {
        return this.u;
    }

    public String i() {
        return this.g;
    }

    public String j() {
        return this.h;
    }

    public String k() {
        return this.f;
    }

    public String l() {
        return this.a;
    }

    public String m() {
        return this.E;
    }

    public String n() {
        return this.c;
    }

    public String q() {
        return this.A;
    }

    public int s() {
        return this.B;
    }

    public String t() {
        return this.k;
    }

    public String u() {
        return this.j;
    }

    public int w() {
        return this.f8200t;
    }

    public String x() {
        return this.D;
    }

    public byte[] y() {
        return this.s.getBytes(k.a);
    }

    public String p() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgId =");
        sb.append(this.e);
        HMSLog.d("PushSelfShowLog", StringBuilderCache.release(sb));
        return this.e;
    }

    private JSONObject r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style", this.f8200t);
        jSONObject.put("bigTitle", this.u);
        jSONObject.put("bigContent", this.v);
        jSONObject.put("bigPic", this.w);
        return jSONObject;
    }

    public byte[] o() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(a(a(b(v()), r()))).getBytes(k.a);
        } catch (JSONException e) {
            HMSLog.e("PushSelfShowLog", "getMsgData failed JSONException:", e);
            return new byte[0];
        }
    }

    private JSONObject v() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoClear", this.b);
        jSONObject.put("url", this.n);
        jSONObject.put("rpl", this.o);
        jSONObject.put("rpt", this.p);
        jSONObject.put("rpct", this.q);
        jSONObject.put("appPackageName", this.l);
        jSONObject.put("acn", this.f8199m);
        jSONObject.put("intentUri", this.c);
        return jSONObject;
    }

    public boolean z() {
        try {
            if (TextUtils.isEmpty(this.r)) {
                HMSLog.d("PushSelfShowLog", "msg is null");
                return false;
            }
            JSONObject jSONObject = new JSONObject(this.r);
            g(jSONObject);
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "msgContent");
            if (!e(jSONObject2)) {
                return false;
            }
            this.f = jSONObject2.optString("dispPkgName");
            c(jSONObject2);
            this.B = jSONObject2.optInt(MiPushMessage.KEY_NOTIFY_ID, -1);
            this.C = jSONObject2.optString("data");
            this.F = jSONObject2.optString("analyticInfo");
            return i(jSONObject2);
        } catch (JSONException unused) {
            HMSLog.d("PushSelfShowLog", "parse message exception.");
            return false;
        } catch (Exception e) {
            HMSLog.d("PushSelfShowLog", e.toString());
            return false;
        }
    }

    public void a(int i) {
        this.B = i;
    }

    private JSONObject a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("msgContent", jSONObject);
        jSONObject2.put("group", this.a);
        jSONObject2.put("tag", this.A);
        jSONObject2.put("autoCancel", this.x);
        jSONObject2.put("visibility", this.y);
        jSONObject2.put("when", this.z);
        return jSONObject2;
    }

    private JSONObject b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cmd", this.g);
        jSONObject2.put(MiPushMessage.KEY_CONTENT, this.h);
        jSONObject2.put("notifyIcon", this.i);
        jSONObject2.put("notifyTitle", this.j);
        jSONObject2.put("notifySummary", this.k);
        jSONObject2.put("param", jSONObject);
        return jSONObject2;
    }

    private void c(JSONObject jSONObject) {
        if (jSONObject.has("ap")) {
            String string = JSONObjectProtectorUtils.getString(jSONObject, "ap");
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(string) && string.length() < 48) {
                int length = 48 - string.length();
                for (int i = 0; i < length; i++) {
                    sb.append("0");
                }
                sb.append(string);
                this.d = sb.toString();
                return;
            }
            this.d = string.substring(0, 48);
        }
    }

    private boolean d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has("acn")) {
            this.f8199m = JSONObjectProtectorUtils.getString(jSONObject, "acn");
        }
        if (jSONObject.has("intentUri")) {
            this.c = JSONObjectProtectorUtils.getString(jSONObject, "intentUri");
        }
        if (jSONObject.has("appPackageName")) {
            this.l = JSONObjectProtectorUtils.getString(jSONObject, "appPackageName");
            return true;
        }
        HMSLog.d("PushSelfShowLog", "appPackageName is null");
        return false;
    }

    private boolean e(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("msgId")) {
            Object obj = jSONObject.get("msgId");
            if (obj instanceof String) {
                this.e = (String) obj;
                return true;
            }
            if (!(obj instanceof Integer)) {
                return true;
            }
            this.e = String.valueOf(((Integer) obj).intValue());
            return true;
        }
        HMSLog.i("PushSelfShowLog", "msgId == null");
        return false;
    }

    private boolean f(JSONObject jSONObject) {
        HMSLog.d("PushSelfShowLog", "enter parseNotifyParam");
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "notifyDetail");
            if (jSONObject2.has("style")) {
                this.f8200t = JSONObjectProtectorUtils.getInt(jSONObject2, "style");
            }
            this.u = jSONObject2.optString("bigTitle");
            this.v = jSONObject2.optString("bigContent");
            this.E = jSONObject2.optString("icon");
            return true;
        } catch (JSONException e) {
            HMSLog.i("PushSelfShowLog", e.toString());
            return false;
        }
    }

    private void g(JSONObject jSONObject) {
        this.a = jSONObject.optString("group");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NOTIFY_GROUP:");
        sb.append(this.a);
        HMSLog.d("PushSelfShowLog", StringBuilderCache.release(sb));
        this.x = jSONObject.optInt("autoCancel", 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("autoCancel: ");
        sb2.append(this.x);
        HMSLog.d("PushSelfShowLog", StringBuilderCache.release(sb2));
        this.y = jSONObject.optInt("visibility", 0);
        this.z = jSONObject.optString("when");
        this.A = jSONObject.optString("tag");
    }

    private boolean h(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "param");
            if (jSONObject2.has("autoClear")) {
                this.b = JSONObjectProtectorUtils.getInt(jSONObject2, "autoClear");
            } else {
                this.b = 0;
            }
            if (!"app".equals(this.g) && !"cosa".equals(this.g)) {
                if ("url".equals(this.g)) {
                    k(jSONObject2);
                    return true;
                }
                if ("rp".equals(this.g)) {
                    j(jSONObject2);
                    return true;
                }
                return true;
            }
            d(jSONObject2);
            return true;
        } catch (Exception e) {
            HMSLog.e("PushSelfShowLog", "ParseParam error ", e);
            return false;
        }
    }

    private boolean i(JSONObject jSONObject) {
        if (jSONObject.has("psContent")) {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "psContent");
            this.g = JSONObjectProtectorUtils.getString(jSONObject2, "cmd");
            this.h = jSONObject2.optString(MiPushMessage.KEY_CONTENT);
            this.i = jSONObject2.optString("notifyIcon");
            this.j = jSONObject2.optString("notifyTitle");
            this.k = jSONObject2.optString("notifySummary");
            this.D = jSONObject2.optString("ticker");
            if ((!jSONObject2.has("notifyDetail") || f(jSONObject2)) && jSONObject2.has("param")) {
                return h(jSONObject2);
            }
        }
        return false;
    }

    private boolean j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has("appPackageName")) {
            this.l = JSONObjectProtectorUtils.getString(jSONObject, "appPackageName");
        }
        if (jSONObject.has("rpt") && jSONObject.has("rpl")) {
            this.o = JSONObjectProtectorUtils.getString(jSONObject, "rpl");
            this.p = JSONObjectProtectorUtils.getString(jSONObject, "rpt");
            if (jSONObject.has("rpct")) {
                this.q = JSONObjectProtectorUtils.getString(jSONObject, "rpct");
                return true;
            }
            return true;
        }
        HMSLog.d("PushSelfShowLog", "rpl or rpt is null");
        return false;
    }

    private boolean k(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has("url")) {
            this.n = JSONObjectProtectorUtils.getString(jSONObject, "url");
            if (jSONObject.has("appPackageName")) {
                this.l = JSONObjectProtectorUtils.getString(jSONObject, "appPackageName");
            }
            if (jSONObject.has("rpt") && jSONObject.has("rpl")) {
                this.o = JSONObjectProtectorUtils.getString(jSONObject, "rpl");
                this.p = JSONObjectProtectorUtils.getString(jSONObject, "rpt");
                if (jSONObject.has("rpct")) {
                    this.q = JSONObjectProtectorUtils.getString(jSONObject, "rpct");
                    return true;
                }
                return true;
            }
            return true;
        }
        HMSLog.d("PushSelfShowLog", "url is null");
        return false;
    }

    public m(byte[] bArr, byte[] bArr2) {
        Charset charset = k.a;
        this.r = new String(bArr, charset);
        this.s = new String(bArr2, charset);
    }

    private JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("dispPkgName", this.f);
        jSONObject3.put("msgId", this.e);
        jSONObject3.put("ap", this.d);
        jSONObject3.put(MiPushMessage.KEY_NOTIFY_ID, this.B);
        jSONObject3.put("psContent", jSONObject);
        jSONObject3.put("notifyDetail", jSONObject2);
        jSONObject3.put("ticker", this.D);
        jSONObject3.put("data", this.C);
        return jSONObject3;
    }
}
