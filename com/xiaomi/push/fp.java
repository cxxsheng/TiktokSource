package com.xiaomi.push;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class fp extends fn {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public a f566a;

    /* renamed from: a, reason: collision with other field name */
    public b f567a;
    public String b;

    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    @Override // com.xiaomi.push.fn
    public Bundle a() {
        Bundle bundleA = super.a();
        b bVar = this.f567a;
        if (bVar != null) {
            bundleA.putString("ext_pres_type", bVar.toString());
        }
        String str = this.b;
        if (str != null) {
            bundleA.putString("ext_pres_status", str);
        }
        int i = this.a;
        if (i != Integer.MIN_VALUE) {
            bundleA.putInt("ext_pres_prio", i);
        }
        a aVar = this.f566a;
        if (aVar != null && aVar != a.available) {
            bundleA.putString("ext_pres_mode", aVar.toString());
        }
        return bundleA;
    }

    @Override // com.xiaomi.push.fn
    /* renamed from: a */
    public String mo1505a() {
        StringBuilder sb = new StringBuilder("<presence");
        if (p() != null) {
            sb.append(" xmlns=\"");
            sb.append(p());
            sb.append("\"");
        }
        if (j() != null) {
            sb.append(" id=\"");
            sb.append(j());
            sb.append("\"");
        }
        if (l() != null) {
            sb.append(" to=\"");
            sb.append(fw.a(l()));
            sb.append("\"");
        }
        if (m() != null) {
            sb.append(" from=\"");
            sb.append(fw.a(m()));
            sb.append("\"");
        }
        if (k() != null) {
            sb.append(" chid=\"");
            sb.append(fw.a(k()));
            sb.append("\"");
        }
        if (this.f567a != null) {
            sb.append(" type=\"");
            sb.append(this.f567a);
            sb.append("\"");
        }
        sb.append(">");
        if (this.b != null) {
            sb.append("<status>");
            sb.append(fw.a(this.b));
            sb.append("</status>");
        }
        if (this.a != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.a);
            sb.append("</priority>");
        }
        a aVar = this.f566a;
        if (aVar != null && aVar != a.available) {
            sb.append("<show>");
            sb.append(this.f566a);
            sb.append("</show>");
        }
        sb.append(o());
        fr frVarM1506a = m1506a();
        if (frVarM1506a != null) {
            sb.append(frVarM1506a.m1509a());
        }
        sb.append("</presence>");
        return sb.toString();
    }

    public void a(a aVar) {
        this.f566a = aVar;
    }

    public void a(String str) {
        this.b = str;
    }

    public fp(b bVar) {
        this.f567a = b.available;
        this.a = Integer.MIN_VALUE;
        a(bVar);
    }

    public void a(b bVar) {
        if (bVar != null) {
            this.f567a = bVar;
            return;
        }
        throw new NullPointerException("Type cannot be null");
    }

    public fp(Bundle bundle) {
        super(bundle);
        this.f567a = b.available;
        this.a = Integer.MIN_VALUE;
        if (bundle.containsKey("ext_pres_type")) {
            this.f567a = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f566a = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    public void a(int i) {
        if (i >= -128 && i <= 128) {
            this.a = i;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Priority value ");
        sb.append(i);
        sb.append(" is not valid. Valid range is -128 through 128.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
