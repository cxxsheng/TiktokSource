package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class gr implements hp<gr, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f661a;

    /* renamed from: a, reason: collision with other field name */
    public long f662a;

    /* renamed from: a, reason: collision with other field name */
    public String f663a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f664a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f665a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f666a;

    /* renamed from: b, reason: collision with other field name */
    public int f667b;

    /* renamed from: b, reason: collision with other field name */
    public String f668b;

    /* renamed from: b, reason: collision with other field name */
    public Map<String, String> f669b;

    /* renamed from: c, reason: collision with other field name */
    public int f670c;

    /* renamed from: c, reason: collision with other field name */
    public String f671c;

    /* renamed from: c, reason: collision with other field name */
    public Map<String, String> f672c;

    /* renamed from: d, reason: collision with other field name */
    public String f673d;

    /* renamed from: e, reason: collision with other field name */
    public String f674e;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f660a = new ie("PushMetaInfo");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 10, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 11, 5);
    public static final hw f = new hw("", (byte) 8, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 8, 8);
    public static final hw i = new hw("", (byte) 8, 9);
    public static final hw j = new hw("", (byte) 13, 10);
    public static final hw k = new hw("", (byte) 13, 11);
    public static final hw l = new hw("", (byte) 2, 12);

    /* renamed from: m, reason: collision with root package name */
    public static final hw f14242m = new hw("", (byte) 13, 13);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1570a() {
        return this.f663a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public Map<String, String> m1576b() {
        return this.f669b;
    }

    /* renamed from: c, reason: collision with other method in class */
    public String m1578c() {
        return this.f671c;
    }

    public String d() {
        return this.f673d;
    }

    public boolean l() {
        return this.f666a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1573a() {
        return this.f663a != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1574a(com.xiaomi.push.gr r7) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gr.m1574a(com.xiaomi.push.gr):boolean");
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gr grVar) {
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
        int iA13;
        if (!getClass().equals(grVar.getClass())) {
            return getClass().getName().compareTo(grVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1573a()).compareTo(Boolean.valueOf(grVar.m1573a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1573a() && (iA13 = hq.a(this.f663a, grVar.f663a)) != 0) {
            return iA13;
        }
        int iCompareTo2 = Boolean.valueOf(m1577b()).compareTo(Boolean.valueOf(grVar.m1577b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1577b() && (iA12 = hq.a(this.f662a, grVar.f662a)) != 0) {
            return iA12;
        }
        int iCompareTo3 = Boolean.valueOf(m1579c()).compareTo(Boolean.valueOf(grVar.m1579c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1579c() && (iA11 = hq.a(this.f668b, grVar.f668b)) != 0) {
            return iA11;
        }
        int iCompareTo4 = Boolean.valueOf(m1580d()).compareTo(Boolean.valueOf(grVar.m1580d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m1580d() && (iA10 = hq.a(this.f671c, grVar.f671c)) != 0) {
            return iA10;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(grVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA9 = hq.a(this.f673d, grVar.f673d)) != 0) {
            return iA9;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(grVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA8 = hq.a(this.f661a, grVar.f661a)) != 0) {
            return iA8;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(grVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA7 = hq.a(this.f674e, grVar.f674e)) != 0) {
            return iA7;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(grVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA6 = hq.a(this.f667b, grVar.f667b)) != 0) {
            return iA6;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(grVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA5 = hq.a(this.f670c, grVar.f670c)) != 0) {
            return iA5;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(grVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA4 = hq.a(this.f665a, grVar.f665a)) != 0) {
            return iA4;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(grVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA3 = hq.a(this.f669b, grVar.f669b)) != 0) {
            return iA3;
        }
        int iCompareTo12 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(grVar.m()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m() && (iA2 = hq.a(this.f666a, grVar.f666a)) != 0) {
            return iA2;
        }
        int iCompareTo13 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(grVar.n()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (!n() || (iA = hq.a(this.f672c, grVar.f672c)) == 0) {
            return 0;
        }
        return iA;
    }

    @Override // com.xiaomi.push.hp
    public void a(hz hzVar) throws ia {
        hzVar.mo1682a();
        while (true) {
            hw hwVarMo1678a = hzVar.mo1678a();
            byte b2 = hwVarMo1678a.a;
            if (b2 != 0) {
                int i2 = 0;
                switch (hwVarMo1678a.f931a) {
                    case 1:
                        if (b2 == 11) {
                            this.f663a = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 2:
                        if (b2 == 10) {
                            this.f662a = hzVar.mo1677a();
                            a(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 3:
                        if (b2 == 11) {
                            this.f668b = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 4:
                        if (b2 == 11) {
                            this.f671c = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 5:
                        if (b2 == 11) {
                            this.f673d = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 6:
                        if (b2 == 8) {
                            this.f661a = hzVar.mo1676a();
                            b(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 7:
                        if (b2 == 11) {
                            this.f674e = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 8:
                        if (b2 == 8) {
                            this.f667b = hzVar.mo1676a();
                            c(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 9:
                        if (b2 == 8) {
                            this.f670c = hzVar.mo1676a();
                            d(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 10:
                        if (b2 == 13) {
                            hy hyVarMo1680a = hzVar.mo1680a();
                            this.f665a = new HashMap(hyVarMo1680a.f933a * 2);
                            while (i2 < hyVarMo1680a.f933a) {
                                this.f665a.put(hzVar.mo1683a(), hzVar.mo1683a());
                                i2++;
                            }
                            hzVar.h();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 11:
                        if (b2 == 13) {
                            hy hyVarMo1680a2 = hzVar.mo1680a();
                            this.f669b = new HashMap(hyVarMo1680a2.f933a * 2);
                            while (i2 < hyVarMo1680a2.f933a) {
                                this.f669b.put(hzVar.mo1683a(), hzVar.mo1683a());
                                i2++;
                            }
                            hzVar.h();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 12:
                        if (b2 == 2) {
                            this.f666a = hzVar.mo1688a();
                            e(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 13:
                        if (b2 == 13) {
                            hy hyVarMo1680a3 = hzVar.mo1680a();
                            this.f672c = new HashMap(hyVarMo1680a3.f933a * 2);
                            while (i2 < hyVarMo1680a3.f933a) {
                                this.f672c.put(hzVar.mo1683a(), hzVar.mo1683a());
                                i2++;
                            }
                            hzVar.h();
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
            } else {
                hzVar.f();
                if (!m1577b()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Required field 'messageTs' was not found in serialized data! Struct: ");
                    sb.append(toString());
                    throw new ia(StringBuilderCache.release(sb));
                }
                m1572a();
                return;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1572a() throws ia {
        if (this.f663a != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'id' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    public int a() {
        return this.f661a;
    }

    public int b() {
        return this.f667b;
    }

    public int c() {
        return this.f670c;
    }

    public boolean f() {
        return this.f664a.get(1);
    }

    public boolean g() {
        if (this.f674e != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        return this.f664a.get(2);
    }

    public boolean i() {
        return this.f664a.get(3);
    }

    public boolean j() {
        if (this.f665a != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.f669b != null) {
            return true;
        }
        return false;
    }

    public boolean m() {
        return this.f664a.get(4);
    }

    public boolean n() {
        if (this.f672c != null) {
            return true;
        }
        return false;
    }

    public gr() {
        this.f664a = new BitSet(5);
        this.f666a = false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, String> m1571a() {
        return this.f665a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public String m1575b() {
        return this.f668b;
    }

    public boolean e() {
        if (this.f673d != null) {
            return true;
        }
        return false;
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m1580d() {
        if (this.f671c != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1568a() {
        return this.f662a;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1579c() {
        if (this.f668b != null) {
            return true;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1577b() {
        return this.f664a.get(0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(id:");
        String str = this.f663a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(com.xiaomi.push.service.aj.a(str));
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f662a);
        if (m1579c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f668b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (m1580d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f671c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f673d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f661a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f674e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f667b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f670c);
        }
        if (j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f665a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f669b;
            if (map2 == null) {
                sb.append("null");
            } else {
                sb.append(map2);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f666a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f672c;
            if (map3 == null) {
                sb.append("null");
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a, reason: collision with other method in class */
    public gr m1569a() {
        return new gr(this);
    }

    public gr d(String str) {
        this.f673d = str;
        return this;
    }

    public void e(boolean z) {
        this.f664a.set(4, z);
    }

    public gr c(String str) {
        this.f671c = str;
        return this;
    }

    public void d(boolean z) {
        this.f664a.set(3, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gr)) {
            return false;
        }
        return m1574a((gr) obj);
    }

    public gr a(Map<String, String> map) {
        this.f665a = map;
        return this;
    }

    public gr b(String str) {
        this.f668b = str;
        return this;
    }

    public gr c(int i2) {
        this.f670c = i2;
        d(true);
        return this;
    }

    public gr a(String str) {
        this.f663a = str;
        return this;
    }

    public gr b(int i2) {
        this.f667b = i2;
        c(true);
        return this;
    }

    public void c(boolean z) {
        this.f664a.set(2, z);
    }

    public void b(boolean z) {
        this.f664a.set(1, z);
    }

    public gr(gr grVar) {
        BitSet bitSet = new BitSet(5);
        this.f664a = bitSet;
        bitSet.clear();
        this.f664a.or(grVar.f664a);
        if (grVar.m1573a()) {
            this.f663a = grVar.f663a;
        }
        this.f662a = grVar.f662a;
        if (grVar.m1579c()) {
            this.f668b = grVar.f668b;
        }
        if (grVar.m1580d()) {
            this.f671c = grVar.f671c;
        }
        if (grVar.e()) {
            this.f673d = grVar.f673d;
        }
        this.f661a = grVar.f661a;
        if (grVar.g()) {
            this.f674e = grVar.f674e;
        }
        this.f667b = grVar.f667b;
        this.f670c = grVar.f670c;
        if (grVar.j()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : grVar.f665a.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            this.f665a = map;
        }
        if (grVar.k()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry2 : grVar.f669b.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue());
            }
            this.f669b = map2;
        }
        this.f666a = grVar.f666a;
        if (grVar.n()) {
            HashMap map3 = new HashMap();
            for (Map.Entry<String, String> entry3 : grVar.f672c.entrySet()) {
                map3.put(entry3.getKey(), entry3.getValue());
            }
            this.f672c = map3;
        }
    }

    public gr a(int i2) {
        this.f661a = i2;
        b(true);
        return this;
    }

    public void a(boolean z) {
        this.f664a.set(0, z);
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1572a();
        hzVar.a(f660a);
        if (this.f663a != null) {
            hzVar.a(a);
            hzVar.a(this.f663a);
            hzVar.b();
        }
        hzVar.a(b);
        hzVar.a(this.f662a);
        hzVar.b();
        if (this.f668b != null && m1579c()) {
            hzVar.a(c);
            hzVar.a(this.f668b);
            hzVar.b();
        }
        if (this.f671c != null && m1580d()) {
            hzVar.a(d);
            hzVar.a(this.f671c);
            hzVar.b();
        }
        if (this.f673d != null && e()) {
            hzVar.a(e);
            hzVar.a(this.f673d);
            hzVar.b();
        }
        if (f()) {
            hzVar.a(f);
            hzVar.mo1687a(this.f661a);
            hzVar.b();
        }
        if (this.f674e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f674e);
            hzVar.b();
        }
        if (h()) {
            hzVar.a(h);
            hzVar.mo1687a(this.f667b);
            hzVar.b();
        }
        if (i()) {
            hzVar.a(i);
            hzVar.mo1687a(this.f670c);
            hzVar.b();
        }
        if (this.f665a != null && j()) {
            hzVar.a(j);
            hzVar.a(new hy((byte) 11, (byte) 11, this.f665a.size()));
            for (Map.Entry<String, String> entry : this.f665a.entrySet()) {
                hzVar.a(entry.getKey());
                hzVar.a(entry.getValue());
            }
            hzVar.d();
            hzVar.b();
        }
        if (this.f669b != null && k()) {
            hzVar.a(k);
            hzVar.a(new hy((byte) 11, (byte) 11, this.f669b.size()));
            for (Map.Entry<String, String> entry2 : this.f669b.entrySet()) {
                hzVar.a(entry2.getKey());
                hzVar.a(entry2.getValue());
            }
            hzVar.d();
            hzVar.b();
        }
        if (m()) {
            hzVar.a(l);
            hzVar.a(this.f666a);
            hzVar.b();
        }
        if (this.f672c != null && n()) {
            hzVar.a(f14242m);
            hzVar.a(new hy((byte) 11, (byte) 11, this.f672c.size()));
            for (Map.Entry<String, String> entry3 : this.f672c.entrySet()) {
                hzVar.a(entry3.getKey());
                hzVar.a(entry3.getValue());
            }
            hzVar.d();
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    public void b(String str, String str2) {
        if (this.f669b == null) {
            this.f669b = new HashMap();
        }
        this.f669b.put(str, str2);
    }

    public void a(String str, String str2) {
        if (this.f665a == null) {
            this.f665a = new HashMap();
        }
        this.f665a.put(str, str2);
    }
}
