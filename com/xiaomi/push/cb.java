package com.xiaomi.push;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class cb {

    /* renamed from: a, reason: collision with other field name */
    public long f281a;

    /* renamed from: a, reason: collision with other field name */
    public String f282a;

    /* renamed from: b, reason: collision with other field name */
    public String f284b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;

    /* renamed from: a, reason: collision with other field name */
    public ArrayList<ci> f283a = new ArrayList<>();
    public double a = 0.1d;
    public String j = "s.mi1.cc";
    public long b = 86400000;

    public void a(long j) {
        if (j <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the duration is invalid ");
            sb.append(j);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        this.b = j;
    }

    public ArrayList<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty.");
        }
        URL url = new URL(str);
        if (TextUtils.equals(url.getHost(), this.f284b)) {
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<String> it = a(true).iterator();
            while (it.hasNext()) {
                cd cdVarA = cd.a(it.next(), url.getPort());
                arrayList.add(new URL(url.getProtocol(), cdVarA.m1300a(), cdVarA.a(), url.getFile()).toString());
            }
            return arrayList;
        }
        throw new IllegalArgumentException("the url is not supported by the fallback");
    }

    public void a(String str, long j, long j2) {
        try {
            b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    public void a(String str, long j, long j2, Exception exc) {
        try {
            b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    public synchronized void a(String[] strArr) {
        int i;
        int size = this.f283a.size() - 1;
        while (true) {
            i = 0;
            if (size < 0) {
                break;
            }
            int length = strArr.length;
            while (true) {
                if (i < length) {
                    if (TextUtils.equals(this.f283a.get(size).f300a, strArr[i])) {
                        this.f283a.remove(size);
                        break;
                    }
                    i++;
                }
            }
            size--;
        }
        Iterator<ci> it = this.f283a.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = it.next().a;
            if (i3 > i2) {
                i2 = i3;
            }
        }
        while (i < strArr.length) {
            a(new ci(strArr[i], (strArr.length + i2) - i));
            i++;
        }
    }

    public synchronized String a() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        if (TextUtils.isEmpty(this.e)) {
            return "hardcode_isp";
        }
        String strA = ba.a(new String[]{this.e, this.c, this.d, this.g, this.f}, "_");
        this.i = strA;
        return strA;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m1293a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("net", this.f282a);
        jSONObject.put("ttl", this.b);
        jSONObject.put("pct", this.a);
        jSONObject.put("ts", this.f281a);
        jSONObject.put("city", this.d);
        jSONObject.put("prv", this.c);
        jSONObject.put("cty", this.g);
        jSONObject.put("isp", this.e);
        jSONObject.put("ip", this.f);
        jSONObject.put("host", this.f284b);
        jSONObject.put("xf", this.h);
        JSONArray jSONArray = new JSONArray();
        Iterator<ci> it = this.f283a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public synchronized cb a(JSONObject jSONObject) {
        this.f282a = jSONObject.optString("net");
        this.b = JSONObjectProtectorUtils.getLong(jSONObject, "ttl");
        this.a = JSONObjectProtectorUtils.getDouble(jSONObject, "pct");
        this.f281a = JSONObjectProtectorUtils.getLong(jSONObject, "ts");
        this.d = jSONObject.optString("city");
        this.c = jSONObject.optString("prv");
        this.g = jSONObject.optString("cty");
        this.e = jSONObject.optString("isp");
        this.f = jSONObject.optString("ip");
        this.f284b = jSONObject.optString("host");
        this.h = jSONObject.optString("xf");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            ci ciVar = new ci();
            ciVar.a(JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
            a(ciVar);
        }
        return this;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1295a() {
        return TextUtils.equals(this.f282a, cf.m1301a());
    }

    public boolean b() {
        if (System.currentTimeMillis() - this.f281a < this.b) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f282a);
        sb.append("\n");
        sb.append(a());
        Iterator<ci> it = this.f283a.iterator();
        while (it.hasNext()) {
            ci next = it.next();
            sb.append("\n");
            sb.append(next.toString());
        }
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<String> m1292a() {
        return a(false);
    }

    public boolean c() {
        long j = this.b;
        if (864000000 >= j) {
            j = 864000000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f281a;
        if (jCurrentTimeMillis - j2 <= j) {
            if (jCurrentTimeMillis - j2 > this.b && this.f282a.startsWith("WIFI-")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void a(double d) {
        this.a = d;
    }

    public void b(String str) {
        this.j = str;
    }

    public boolean a(cb cbVar) {
        return TextUtils.equals(this.f282a, cbVar.f282a);
    }

    private synchronized void c(String str) {
        Iterator<ci> it = this.f283a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f300a, str)) {
                it.remove();
            }
        }
    }

    public cb(String str) {
        this.f282a = "";
        if (!TextUtils.isEmpty(str)) {
            this.f281a = System.currentTimeMillis();
            this.f283a.add(new ci(str, -1));
            this.f282a = cf.m1301a();
            this.f284b = str;
            return;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    public synchronized void a(ci ciVar) {
        c(ciVar.f300a);
        this.f283a.add(ciVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1294a(String str) {
        a(new ci(str));
    }

    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        int size = this.f283a.size();
        ci[] ciVarArr = new ci[size];
        this.f283a.toArray(ciVarArr);
        Arrays.sort(ciVarArr);
        arrayList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            ci ciVar = ciVarArr[i];
            if (z) {
                arrayList.add(ciVar.f300a);
            } else {
                int iIndexOf = ciVar.f300a.indexOf(Constants.COLON_SEPARATOR);
                if (iIndexOf != -1) {
                    arrayList.add(ciVar.f300a.substring(0, iIndexOf));
                } else {
                    arrayList.add(ciVar.f300a);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r1.a(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(java.lang.String r4, com.xiaomi.push.ca r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.ArrayList<com.xiaomi.push.ci> r0 = r3.f283a     // Catch: java.lang.Throwable -> L20
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L20
        L7:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L1e
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L20
            com.xiaomi.push.ci r1 = (com.xiaomi.push.ci) r1     // Catch: java.lang.Throwable -> L20
            java.lang.String r0 = r1.f300a     // Catch: java.lang.Throwable -> L20
            boolean r0 = android.text.TextUtils.equals(r4, r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L7
            r1.a(r5)     // Catch: java.lang.Throwable -> L20
        L1e:
            monitor-exit(r3)
            return
        L20:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.cb.a(java.lang.String, com.xiaomi.push.ca):void");
    }

    public void b(String str, long j, long j2) {
        a(str, 0, j, j2, null);
    }

    public void b(String str, long j, long j2, Exception exc) {
        a(str, -1, j, j2, exc);
    }

    public void a(String str, int i, long j, long j2, Exception exc) {
        a(str, new ca(i, j, j2, exc));
    }
}
