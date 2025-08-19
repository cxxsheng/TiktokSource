package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class hk implements hp<hk, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f877a;

    /* renamed from: a, reason: collision with other field name */
    public gt f878a;

    /* renamed from: a, reason: collision with other field name */
    public String f879a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f880a = new BitSet(2);

    /* renamed from: a, reason: collision with other field name */
    public boolean f881a = true;

    /* renamed from: b, reason: collision with other field name */
    public String f882b;

    /* renamed from: c, reason: collision with other field name */
    public String f883c;

    /* renamed from: d, reason: collision with other field name */
    public String f884d;

    /* renamed from: e, reason: collision with other field name */
    public String f885e;

    /* renamed from: f, reason: collision with other field name */
    public String f886f;

    /* renamed from: g, reason: collision with other field name */
    public String f887g;

    /* renamed from: h, reason: collision with other field name */
    public String f888h;

    /* renamed from: i, reason: collision with other field name */
    public String f889i;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f876a = new ie("XmPushActionUnRegistration");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 11, 5);
    public static final hw f = new hw("", (byte) 11, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 11, 8);
    public static final hw i = new hw("", (byte) 11, 9);
    public static final hw j = new hw("", (byte) 11, 10);
    public static final hw k = new hw("", (byte) 2, 11);
    public static final hw l = new hw("", (byte) 10, 12);

    public int hashCode() {
        return 0;
    }

    public boolean c() {
        if (this.f882b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f883c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.f884d != null) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (this.f885e != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f886f != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f887g != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f888h != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (this.f889i != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        return this.f880a.get(0);
    }

    public boolean l() {
        return this.f880a.get(1);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1659a() {
        if (this.f879a != null) {
            return true;
        }
        return false;
    }

    public boolean b() {
        if (this.f878a != null) {
            return true;
        }
        return false;
    }

    public void a() throws ia {
        if (this.f882b != null) {
            if (this.f883c != null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Required field 'appId' was not present! Struct: ");
            sb.append(toString());
            throw new ia(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Required field 'id' was not present! Struct: ");
        sb2.append(toString());
        throw new ia(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hk.toString():java.lang.String");
    }

    public hk a(String str) {
        this.f882b = str;
        return this;
    }

    public hk b(String str) {
        this.f883c = str;
        return this;
    }

    public hk c(String str) {
        this.f884d = str;
        return this;
    }

    public hk d(String str) {
        this.f886f = str;
        return this;
    }

    public hk e(String str) {
        this.f887g = str;
        return this;
    }

    public void a(boolean z) {
        this.f880a.set(0, z);
    }

    public void b(boolean z) {
        this.f880a.set(1, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hk)) {
            return false;
        }
        return m1660a((hk) obj);
    }

    @Override // com.xiaomi.push.hp
    public void a(hz hzVar) throws ia {
        hzVar.mo1682a();
        while (true) {
            hw hwVarMo1678a = hzVar.mo1678a();
            byte b2 = hwVarMo1678a.a;
            if (b2 == 0) {
                hzVar.f();
                a();
                return;
            }
            switch (hwVarMo1678a.f931a) {
                case 1:
                    if (b2 == 11) {
                        this.f879a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f878a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f882b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f883c = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 5:
                    if (b2 == 11) {
                        this.f884d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 6:
                    if (b2 == 11) {
                        this.f885e = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f886f = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 11) {
                        this.f887g = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 9:
                    if (b2 == 11) {
                        this.f888h = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 10:
                    if (b2 == 11) {
                        this.f889i = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 11:
                    if (b2 == 2) {
                        this.f881a = hzVar.mo1688a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 12:
                    if (b2 == 10) {
                        this.f877a = hzVar.mo1677a();
                        b(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                default:
                    ic.a(hzVar, b2);
                    break;
            }
            hzVar.g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012b  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1660a(com.xiaomi.push.hk r7) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hk.m1660a(com.xiaomi.push.hk):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        a();
        hzVar.a(f876a);
        if (this.f879a != null && m1659a()) {
            hzVar.a(a);
            hzVar.a(this.f879a);
            hzVar.b();
        }
        if (this.f878a != null && b()) {
            hzVar.a(b);
            this.f878a.b(hzVar);
            hzVar.b();
        }
        if (this.f882b != null) {
            hzVar.a(c);
            hzVar.a(this.f882b);
            hzVar.b();
        }
        if (this.f883c != null) {
            hzVar.a(d);
            hzVar.a(this.f883c);
            hzVar.b();
        }
        if (this.f884d != null && e()) {
            hzVar.a(e);
            hzVar.a(this.f884d);
            hzVar.b();
        }
        if (this.f885e != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f885e);
            hzVar.b();
        }
        if (this.f886f != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f886f);
            hzVar.b();
        }
        if (this.f887g != null && h()) {
            hzVar.a(h);
            hzVar.a(this.f887g);
            hzVar.b();
        }
        if (this.f888h != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f888h);
            hzVar.b();
        }
        if (this.f889i != null && j()) {
            hzVar.a(j);
            hzVar.a(this.f889i);
            hzVar.b();
        }
        if (k()) {
            hzVar.a(k);
            hzVar.a(this.f881a);
            hzVar.b();
        }
        if (l()) {
            hzVar.a(l);
            hzVar.a(this.f877a);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hk hkVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iA12;
        if (!getClass().equals(hkVar.getClass())) {
            return getClass().getName().compareTo(hkVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1659a()).compareTo(Boolean.valueOf(hkVar.m1659a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1659a() && (iA12 = hq.a(this.f879a, hkVar.f879a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hkVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA11 = hq.a(this.f878a, hkVar.f878a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hkVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA10 = hq.a(this.f882b, hkVar.f882b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hkVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA9 = hq.a(this.f883c, hkVar.f883c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hkVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA8 = hq.a(this.f884d, hkVar.f884d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hkVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA7 = hq.a(this.f885e, hkVar.f885e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hkVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = hq.a(this.f886f, hkVar.f886f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hkVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = hq.a(this.f887g, hkVar.f887g)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hkVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = hq.a(this.f888h, hkVar.f888h)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hkVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = hq.a(this.f889i, hkVar.f889i)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hkVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = hq.a(this.f881a, hkVar.f881a)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hkVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA = hq.a(this.f877a, hkVar.f877a)) != 0) {
            return iA;
        }
        return 0;
    }
}
