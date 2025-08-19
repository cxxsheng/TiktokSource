package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class gv implements hp<gv, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public gt f709a;

    /* renamed from: a, reason: collision with other field name */
    public String f710a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f712a;

    /* renamed from: b, reason: collision with other field name */
    public String f713b;

    /* renamed from: c, reason: collision with other field name */
    public String f714c;

    /* renamed from: d, reason: collision with other field name */
    public String f715d;

    /* renamed from: e, reason: collision with other field name */
    public String f716e;

    /* renamed from: f, reason: collision with other field name */
    public String f717f;

    /* renamed from: g, reason: collision with other field name */
    public String f718g;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f707a = new ie("XmPushActionAckNotification");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 11, 5);
    public static final hw f = new hw("", (byte) 10, 7);
    public static final hw g = new hw("", (byte) 11, 8);
    public static final hw h = new hw("", (byte) 13, 9);
    public static final hw i = new hw("", (byte) 11, 10);
    public static final hw j = new hw("", (byte) 11, 11);

    /* renamed from: a, reason: collision with other field name */
    public BitSet f711a = new BitSet(1);

    /* renamed from: a, reason: collision with other field name */
    public long f708a = 0;

    public int hashCode() {
        return 0;
    }

    public String a() {
        return this.f713b;
    }

    public String b() {
        return this.f715d;
    }

    @Override // com.xiaomi.push.hp
    public void a(hz hzVar) throws ia {
        hzVar.mo1682a();
        while (true) {
            hw hwVarMo1678a = hzVar.mo1678a();
            byte b2 = hwVarMo1678a.a;
            if (b2 != 0) {
                switch (hwVarMo1678a.f931a) {
                    case 1:
                        if (b2 == 11) {
                            this.f710a = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 2:
                        if (b2 == 12) {
                            gt gtVar = new gt();
                            this.f709a = gtVar;
                            gtVar.a(hzVar);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 3:
                        if (b2 == 11) {
                            this.f713b = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 4:
                        if (b2 == 11) {
                            this.f714c = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 5:
                        if (b2 == 11) {
                            this.f715d = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 6:
                    default:
                        ic.a(hzVar, b2);
                        break;
                    case 7:
                        if (b2 == 10) {
                            this.f708a = hzVar.mo1677a();
                            a(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 8:
                        if (b2 == 11) {
                            this.f716e = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 9:
                        if (b2 == 13) {
                            hy hyVarMo1680a = hzVar.mo1680a();
                            this.f712a = new HashMap(hyVarMo1680a.f933a * 2);
                            for (int i2 = 0; i2 < hyVarMo1680a.f933a; i2++) {
                                this.f712a.put(hzVar.mo1683a(), hzVar.mo1683a());
                            }
                            hzVar.h();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 10:
                        if (b2 == 11) {
                            this.f717f = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 11:
                        if (b2 == 11) {
                            this.f718g = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                }
                hzVar.g();
            } else {
                hzVar.f();
                m1586a();
                return;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, String> m1585a() {
        return this.f712a;
    }

    public boolean c() {
        if (this.f713b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f714c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.f715d != null) {
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.f711a.get(0);
    }

    public boolean g() {
        if (this.f716e != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f712a != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f717f != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (this.f718g != null) {
            return true;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1589b() {
        if (this.f709a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1587a() {
        if (this.f710a != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gv.toString():java.lang.String");
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1586a() throws ia {
        if (this.f713b != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'id' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    public gv c(String str) {
        this.f715d = str;
        return this;
    }

    public gv d(String str) {
        this.f716e = str;
        return this;
    }

    public gv e(String str) {
        this.f717f = str;
        return this;
    }

    public gv b(String str) {
        this.f714c = str;
        return this;
    }

    public gv a(gt gtVar) {
        this.f709a = gtVar;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gv)) {
            return false;
        }
        return m1588a((gv) obj);
    }

    public gv a(String str) {
        this.f713b = str;
        return this;
    }

    public gv a(long j2) {
        this.f708a = j2;
        a(true);
        return this;
    }

    public void a(boolean z) {
        this.f711a.set(0, z);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gv gvVar) {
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
        if (!getClass().equals(gvVar.getClass())) {
            return getClass().getName().compareTo(gvVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1587a()).compareTo(Boolean.valueOf(gvVar.m1587a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1587a() && (iA10 = hq.a(this.f710a, gvVar.f710a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(m1589b()).compareTo(Boolean.valueOf(gvVar.m1589b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1589b() && (iA9 = hq.a(this.f709a, gvVar.f709a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gvVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = hq.a(this.f713b, gvVar.f713b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gvVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = hq.a(this.f714c, gvVar.f714c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gvVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = hq.a(this.f715d, gvVar.f715d)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gvVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = hq.a(this.f708a, gvVar.f708a)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gvVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = hq.a(this.f716e, gvVar.f716e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gvVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = hq.a(this.f712a, gvVar.f712a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gvVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = hq.a(this.f717f, gvVar.f717f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gvVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA = hq.a(this.f718g, gvVar.f718g)) != 0) {
            return iA;
        }
        return 0;
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1586a();
        hzVar.a(f707a);
        if (this.f710a != null && m1587a()) {
            hzVar.a(a);
            hzVar.a(this.f710a);
            hzVar.b();
        }
        if (this.f709a != null && m1589b()) {
            hzVar.a(b);
            this.f709a.b(hzVar);
            hzVar.b();
        }
        if (this.f713b != null) {
            hzVar.a(c);
            hzVar.a(this.f713b);
            hzVar.b();
        }
        if (this.f714c != null && d()) {
            hzVar.a(d);
            hzVar.a(this.f714c);
            hzVar.b();
        }
        if (this.f715d != null && e()) {
            hzVar.a(e);
            hzVar.a(this.f715d);
            hzVar.b();
        }
        if (f()) {
            hzVar.a(f);
            hzVar.a(this.f708a);
            hzVar.b();
        }
        if (this.f716e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f716e);
            hzVar.b();
        }
        if (this.f712a != null && h()) {
            hzVar.a(h);
            hzVar.a(new hy((byte) 11, (byte) 11, this.f712a.size()));
            for (Map.Entry<String, String> entry : this.f712a.entrySet()) {
                hzVar.a(entry.getKey());
                hzVar.a(entry.getValue());
            }
            hzVar.d();
            hzVar.b();
        }
        if (this.f717f != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f717f);
            hzVar.b();
        }
        if (this.f718g != null && j()) {
            hzVar.a(j);
            hzVar.a(this.f718g);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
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
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f9  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1588a(com.xiaomi.push.gv r7) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gv.m1588a(com.xiaomi.push.gv):boolean");
    }
}
