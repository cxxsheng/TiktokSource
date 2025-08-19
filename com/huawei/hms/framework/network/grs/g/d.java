package com.huawei.hms.framework.network.grs.g;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d {
    public Map<String, List<String>> a;
    public byte[] b;
    public int c;
    public long d;
    public long e;
    public long f;
    public String g;
    public int h;
    public int i;
    public String j;
    public long k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Exception f8183m;
    public String n;

    public d(int i, Map<String, List<String>> map, byte[] bArr, long j) throws NumberFormatException {
        this.h = 2;
        this.i = 9001;
        this.j = "";
        this.k = 0L;
        this.l = "";
        this.c = i;
        this.a = map;
        this.b = ByteBuffer.wrap(bArr).array();
        this.d = j;
        s();
    }

    public d(Exception exc, long j) {
        this.c = 0;
        this.h = 2;
        this.i = 9001;
        this.j = "";
        this.k = 0L;
        this.l = "";
        this.f8183m = exc;
        this.d = j;
    }

    private void a(Map<String, String> map) {
        String str;
        if (map.containsKey("ETag")) {
            String str2 = map.get("ETag");
            if (!TextUtils.isEmpty(str2)) {
                Logger.i("d", "success get Etag from server");
                a(str2);
                return;
            }
            str = "The Response Heads Etag is Empty";
        } else {
            str = "Response Heads has not Etag";
        }
        Logger.i("d", str);
    }

    private void b(int i) {
        this.i = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(java.util.Map<java.lang.String, java.lang.String> r13) throws java.lang.NumberFormatException {
        /*
            r12 = this;
            java.lang.String r1 = "Cache-Control"
            boolean r0 = r13.containsKey(r1)
            r10 = 1000(0x3e8, double:4.94E-321)
            r9 = 0
            r6 = 1
            java.lang.String r3 = "d"
            r7 = 0
            if (r0 == 0) goto L44
            java.lang.Object r2 = r13.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Lb2
            java.lang.String r1 = "max-age="
            boolean r0 = r2.contains(r1)
            if (r0 == 0) goto Lb2
            int r0 = r2.indexOf(r1)     // Catch: java.lang.NumberFormatException -> L40
            int r0 = r0 + 8
            java.lang.String r0 = r2.substring(r0)     // Catch: java.lang.NumberFormatException -> L40
            long r4 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L40
            java.lang.String r2 = "Cache-Control value{%s}"
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.NumberFormatException -> La1
            java.lang.Long r0 = java.lang.Long.valueOf(r4)     // Catch: java.lang.NumberFormatException -> La1
            r1[r9] = r0     // Catch: java.lang.NumberFormatException -> La1
            com.huawei.hms.framework.common.Logger.v(r3, r2, r1)     // Catch: java.lang.NumberFormatException -> La1
            goto La7
        L40:
            r1 = move-exception
            r4 = 0
            goto La2
        L44:
            java.lang.String r1 = "Expires"
            boolean r0 = r13.containsKey(r1)
            if (r0 == 0) goto L9a
            java.lang.Object r5 = r13.get(r1)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r1[r9] = r5
            java.lang.String r0 = "expires is{%s}"
            com.huawei.hms.framework.common.Logger.v(r3, r0, r1)
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "EEE, d MMM yyyy HH:mm:ss 'GMT'"
            r4.<init>(r0, r1)
            java.lang.String r1 = "Date"
            boolean r0 = r13.containsKey(r1)
            if (r0 == 0) goto L73
            java.lang.Object r2 = r13.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            goto L74
        L73:
            r2 = 0
        L74:
            java.util.Date r1 = r4.parse(r5)     // Catch: java.text.ParseException -> L93
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.text.ParseException -> L93
            if (r0 == 0) goto L8e
            java.util.Date r0 = new java.util.Date     // Catch: java.text.ParseException -> L93
            r0.<init>()     // Catch: java.text.ParseException -> L93
        L83:
            long r4 = r1.getTime()     // Catch: java.text.ParseException -> L93
            long r0 = r0.getTime()     // Catch: java.text.ParseException -> L93
            long r4 = r4 - r0
            long r4 = r4 / r10
            goto La7
        L8e:
            java.util.Date r0 = r4.parse(r2)     // Catch: java.text.ParseException -> L93
            goto L83
        L93:
            r1 = move-exception
            java.lang.String r0 = "getExpireTime ParseException."
            com.huawei.hms.framework.common.Logger.w(r3, r0, r1)
            goto Lb2
        L9a:
            java.lang.String r0 = "response headers neither contains Cache-Control nor Expires."
            com.huawei.hms.framework.common.Logger.i(r3, r0)
            goto Lb2
        La1:
            r1 = move-exception
        La2:
            java.lang.String r0 = "getExpireTime addHeadersToResult NumberFormatException"
            com.huawei.hms.framework.common.Logger.w(r3, r0, r1)
        La7:
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 <= 0) goto Lb2
            r1 = 2592000(0x278d00, double:1.280618E-317)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb5
        Lb2:
            r4 = 86400(0x15180, double:4.26873E-319)
        Lb5:
            long r4 = r4 * r10
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            r1[r9] = r0
            java.lang.String r0 = "convert expireTime{%s}"
            com.huawei.hms.framework.common.Logger.i(r3, r0, r1)
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r4 + r0
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r12.c(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.g.d.b(java.util.Map):void");
    }

    private void c(int i) {
        this.h = i;
    }

    private void c(long j) {
        this.k = j;
    }

    private void c(String str) {
        this.j = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(java.util.Map<java.lang.String, java.lang.String> r7) throws java.lang.NumberFormatException {
        /*
            r6 = this;
            java.lang.String r1 = "Retry-After"
            boolean r0 = r7.containsKey(r1)
            java.lang.String r5 = "d"
            if (r0 == 0) goto L21
            java.lang.Object r1 = r7.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L21
            long r2 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L1b
            goto L23
        L1b:
            r1 = move-exception
            java.lang.String r0 = "getRetryAfter addHeadersToResult NumberFormatException"
            com.huawei.hms.framework.common.Logger.w(r5, r0, r1)
        L21:
            r2 = 0
        L23:
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            r0 = 1
            java.lang.Object[] r4 = new java.lang.Object[r0]
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r0 = 0
            r4[r0] = r1
            java.lang.String r0 = "convert retry-afterTime{%s}"
            com.huawei.hms.framework.common.Logger.v(r5, r0, r4)
            r6.c(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.g.d.c(java.util.Map):void");
    }

    private void d(String str) {
    }

    private void e(String str) {
    }

    private void f(String str) {
        this.g = str;
    }

    private void p() {
        int i;
        if (m()) {
            Logger.i("d", "GRSSDK get httpcode{304} not any changed.");
            c(1);
            return;
        }
        if (!o()) {
            Logger.i("d", "GRSSDK parse server body all failed.");
            c(2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(StringUtils.byte2Str(this.b));
            if (jSONObject.has("isSuccess")) {
                if (JSONObjectProtectorUtils.getInt(jSONObject, "isSuccess") == 1) {
                    i = 1;
                }
                i = 2;
            } else if (jSONObject.has(MiPushCommandMessage.KEY_RESULT_CODE)) {
                if (JSONObjectProtectorUtils.getInt(jSONObject, MiPushCommandMessage.KEY_RESULT_CODE) == 0) {
                    i = 1;
                }
                i = 2;
            } else {
                Logger.e("d", "sth. wrong because server errorcode's key.");
                i = -1;
            }
            if (i != 1 && jSONObject.has("services")) {
                i = 0;
            }
            c(i);
            if (i == 1 || i == 0) {
                f(jSONObject.has("services") ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "services")) : "");
                e(jSONObject.has("errorList") ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "errorList")) : "");
            } else {
                b(jSONObject.has("errorCode") ? JSONObjectProtectorUtils.getInt(jSONObject, "errorCode") : 9001);
                d(jSONObject.has("errorDesc") ? JSONObjectProtectorUtils.getString(jSONObject, "errorDesc") : "");
            }
        } catch (JSONException e) {
            Logger.w("d", "GrsResponse GrsResponse(String result) JSONException: %s", StringUtils.anonymizeMessage(e.getMessage()));
            c(2);
        }
    }

    private void q() throws NumberFormatException {
        if (o() || n() || m()) {
            Map<String, String> mapR = r();
            if (mapR.size() <= 0) {
                Logger.w("d", "parseHeader {headers.size() <= 0}");
                return;
            }
            try {
                if (o() || m()) {
                    b(mapR);
                    a(mapR);
                }
                if (n()) {
                    c(mapR);
                }
            } catch (JSONException e) {
                Logger.w("d", "parseHeader catch JSONException: %s", StringUtils.anonymizeMessage(e.getMessage()));
            }
        }
    }

    private Map<String, String> r() {
        HashMap map = new HashMap(16);
        Map<String, List<String>> map2 = this.a;
        if (map2 == null || map2.size() <= 0) {
            Logger.v("d", "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
            return map;
        }
        for (Map.Entry<String, List<String>> entry : this.a.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                map.put(key, it.next());
            }
        }
        return map;
    }

    private void s() throws NumberFormatException {
        q();
        p();
    }

    public String a() {
        return this.j;
    }

    public void a(int i) {
    }

    public void a(long j) {
        this.f = j;
    }

    public void a(String str) {
        this.l = str;
    }

    public int b() {
        return this.c;
    }

    public void b(long j) {
        this.e = j;
    }

    public void b(String str) {
        this.n = str;
    }

    public int c() {
        return this.i;
    }

    public Exception d() {
        return this.f8183m;
    }

    public String e() {
        return this.l;
    }

    public int f() {
        return this.h;
    }

    public long g() {
        return this.f;
    }

    public long h() {
        return this.e;
    }

    public long i() {
        return this.d;
    }

    public String j() {
        return this.g;
    }

    public long k() {
        return this.k;
    }

    public String l() {
        return this.n;
    }

    public boolean m() {
        return this.c == 304;
    }

    public boolean n() {
        return this.c == 503;
    }

    public boolean o() {
        return this.c == 200;
    }
}
