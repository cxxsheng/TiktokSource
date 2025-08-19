package com.xiaomi.push;

import android.os.Bundle;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class fl extends fn {
    public a a;

    /* renamed from: a, reason: collision with other field name */
    public final Map<String, String> f557a;

    public String b() {
        return null;
    }

    public static class a {
        public static final a a = new a(FetchV3Method.METHOD_GET);
        public static final a b = new a("set");
        public static final a c = new a("result");
        public static final a d = new a("error");
        public static final a e = new a(MiPushCommandMessage.KEY_COMMAND);

        /* renamed from: a, reason: collision with other field name */
        public String f558a;

        public String toString() {
            return this.f558a;
        }

        public a(String str) {
            this.f558a = str;
        }

        public static a a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            a aVar = a;
            if (aVar.toString().equals(lowerCase)) {
                return aVar;
            }
            a aVar2 = b;
            if (aVar2.toString().equals(lowerCase)) {
                return aVar2;
            }
            a aVar3 = d;
            if (aVar3.toString().equals(lowerCase)) {
                return aVar3;
            }
            a aVar4 = c;
            if (aVar4.toString().equals(lowerCase)) {
                return aVar4;
            }
            a aVar5 = e;
            if (!aVar5.toString().equals(lowerCase)) {
                return null;
            }
            return aVar5;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public a m1504a() {
        return this.a;
    }

    public fl() {
        this.a = a.a;
        this.f557a = new HashMap();
    }

    @Override // com.xiaomi.push.fn
    public Bundle a() {
        Bundle bundleA = super.a();
        a aVar = this.a;
        if (aVar != null) {
            bundleA.putString("ext_iq_type", aVar.toString());
        }
        return bundleA;
    }

    @Override // com.xiaomi.push.fn
    /* renamed from: a, reason: collision with other method in class */
    public String mo1505a() {
        StringBuilder sb = new StringBuilder("<iq ");
        if (j() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("id=\"");
            sb2.append(j());
            sb2.append("\" ");
            sb.append(StringBuilderCache.release(sb2));
        }
        if (l() != null) {
            sb.append("to=\"");
            sb.append(fw.a(l()));
            sb.append("\" ");
        }
        if (m() != null) {
            sb.append("from=\"");
            sb.append(fw.a(m()));
            sb.append("\" ");
        }
        if (k() != null) {
            sb.append("chid=\"");
            sb.append(fw.a(k()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f557a.entrySet()) {
            sb.append(fw.a(entry.getKey()));
            sb.append("=\"");
            sb.append(fw.a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.a == null) {
            sb.append("type=\"get\">");
        } else {
            sb.append("type=\"");
            sb.append(m1504a());
            sb.append("\">");
        }
        String strB = b();
        if (strB != null) {
            sb.append(strB);
        }
        sb.append(o());
        fr frVarM1506a = m1506a();
        if (frVarM1506a != null) {
            sb.append(frVarM1506a.m1509a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    public void a(a aVar) {
        if (aVar == null) {
            this.a = a.a;
        } else {
            this.a = aVar;
        }
    }

    public fl(Bundle bundle) {
        super(bundle);
        this.a = a.a;
        this.f557a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.a = a.a(bundle.getString("ext_iq_type"));
        }
    }

    public synchronized void a(Map<String, String> map) {
        this.f557a.putAll(map);
    }
}
