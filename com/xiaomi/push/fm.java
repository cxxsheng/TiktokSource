package com.xiaomi.push;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class fm extends fn {
    public boolean a;
    public String b;

    /* renamed from: b, reason: collision with other field name */
    public boolean f559b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    public String b() {
        return this.b;
    }

    public String c() {
        return this.h;
    }

    public String d() {
        return this.i;
    }

    public String e() {
        return this.j;
    }

    public String f() {
        return this.k;
    }

    public String g() {
        return this.l;
    }

    public String h() {
        return this.d;
    }

    public fm() {
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
    }

    @Override // com.xiaomi.push.fn
    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String str = this.b;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.f;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.c;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.d;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str5 = this.e;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        }
        return i4 + iHashCode5;
    }

    @Override // com.xiaomi.push.fn
    public Bundle a() {
        Bundle bundleA = super.a();
        if (!TextUtils.isEmpty(this.b)) {
            bundleA.putString("ext_msg_type", this.b);
        }
        String str = this.d;
        if (str != null) {
            bundleA.putString("ext_msg_lang", str);
        }
        String str2 = this.e;
        if (str2 != null) {
            bundleA.putString("ext_msg_sub", str2);
        }
        String str3 = this.f;
        if (str3 != null) {
            bundleA.putString("ext_msg_body", str3);
        }
        if (!TextUtils.isEmpty(this.g)) {
            bundleA.putString("ext_body_encode", this.g);
        }
        String str4 = this.c;
        if (str4 != null) {
            bundleA.putString("ext_msg_thread", str4);
        }
        String str5 = this.h;
        if (str5 != null) {
            bundleA.putString("ext_msg_appid", str5);
        }
        if (this.a) {
            bundleA.putBoolean("ext_msg_trans", true);
        }
        if (!TextUtils.isEmpty(this.i)) {
            bundleA.putString("ext_msg_seq", this.i);
        }
        if (!TextUtils.isEmpty(this.j)) {
            bundleA.putString("ext_msg_mseq", this.j);
        }
        if (!TextUtils.isEmpty(this.k)) {
            bundleA.putString("ext_msg_fseq", this.k);
        }
        if (this.f559b) {
            bundleA.putBoolean("ext_msg_encrypt", true);
        }
        if (!TextUtils.isEmpty(this.l)) {
            bundleA.putString("ext_msg_status", this.l);
        }
        return bundleA;
    }

    @Override // com.xiaomi.push.fn
    /* renamed from: a */
    public String mo1505a() {
        fr frVarM1506a;
        StringBuilder sb = new StringBuilder("<message");
        if (p() != null) {
            sb.append(" xmlns=\"");
            sb.append(p());
            sb.append("\"");
        }
        if (this.d != null) {
            sb.append(" xml:lang=\"");
            sb.append(h());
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
        if (!TextUtils.isEmpty(d())) {
            sb.append(" seq=\"");
            sb.append(d());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(e())) {
            sb.append(" mseq=\"");
            sb.append(e());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(f())) {
            sb.append(" fseq=\"");
            sb.append(f());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(g())) {
            sb.append(" status=\"");
            sb.append(g());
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
        if (this.a) {
            sb.append(" transient=\"true\"");
        }
        if (!TextUtils.isEmpty(this.h)) {
            sb.append(" appid=\"");
            sb.append(c());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(this.b)) {
            sb.append(" type=\"");
            sb.append(this.b);
            sb.append("\"");
        }
        if (this.f559b) {
            sb.append(" s=\"1\"");
        }
        sb.append(">");
        if (this.e != null) {
            sb.append("<subject>");
            sb.append(fw.a(this.e));
            sb.append("</subject>");
        }
        if (this.f != null) {
            sb.append("<body");
            if (!TextUtils.isEmpty(this.g)) {
                sb.append(" encode=\"");
                sb.append(this.g);
                sb.append("\"");
            }
            sb.append(">");
            sb.append(fw.a(this.f));
            sb.append("</body>");
        }
        if (this.c != null) {
            sb.append("<thread>");
            sb.append(this.c);
            sb.append("</thread>");
        }
        if ("error".equalsIgnoreCase(this.b) && (frVarM1506a = m1506a()) != null) {
            sb.append(frVarM1506a.m1509a());
        }
        sb.append(o());
        sb.append("</message>");
        return sb.toString();
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void i(String str) {
        this.c = str;
    }

    public void j(String str) {
        this.d = str;
    }

    public void a(String str) {
        this.h = str;
    }

    public void b(boolean z) {
        this.f559b = z;
    }

    public void c(String str) {
        this.j = str;
    }

    public void d(String str) {
        this.k = str;
    }

    public void e(String str) {
        this.l = str;
    }

    public void f(String str) {
        this.b = str;
    }

    public void g(String str) {
        this.e = str;
    }

    public void h(String str) {
        this.f = str;
    }

    public void b(String str) {
        this.i = str;
    }

    public fm(Bundle bundle) {
        super(bundle);
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.b = bundle.getString("ext_msg_type");
        this.d = bundle.getString("ext_msg_lang");
        this.c = bundle.getString("ext_msg_thread");
        this.e = bundle.getString("ext_msg_sub");
        this.f = bundle.getString("ext_msg_body");
        this.g = bundle.getString("ext_body_encode");
        this.h = bundle.getString("ext_msg_appid");
        this.a = bundle.getBoolean("ext_msg_trans", false);
        this.f559b = bundle.getBoolean("ext_msg_encrypt", false);
        this.i = bundle.getString("ext_msg_seq");
        this.j = bundle.getString("ext_msg_mseq");
        this.k = bundle.getString("ext_msg_fseq");
        this.l = bundle.getString("ext_msg_status");
    }

    @Override // com.xiaomi.push.fn
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        fm fmVar = (fm) obj;
        if (!super.equals(fmVar)) {
            return false;
        }
        String str = this.f;
        if (str != null) {
            if (!str.equals(fmVar.f)) {
                return false;
            }
        } else if (fmVar.f != null) {
            return false;
        }
        String str2 = this.d;
        if (str2 != null) {
            if (!str2.equals(fmVar.d)) {
                return false;
            }
        } else if (fmVar.d != null) {
            return false;
        }
        String str3 = this.e;
        if (str3 != null) {
            if (!str3.equals(fmVar.e)) {
                return false;
            }
        } else if (fmVar.e != null) {
            return false;
        }
        String str4 = this.c;
        if (str4 != null) {
            if (!str4.equals(fmVar.c)) {
                return false;
            }
        } else if (fmVar.c != null) {
            return false;
        }
        if (this.b == fmVar.b) {
            return true;
        }
        return false;
    }

    public void a(String str, String str2) {
        this.f = str;
        this.g = str2;
    }
}
