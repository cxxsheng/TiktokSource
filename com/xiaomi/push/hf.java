package com.xiaomi.push;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class hf implements hp<hf, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f812a;

    /* renamed from: a, reason: collision with other field name */
    public long f813a;

    /* renamed from: a, reason: collision with other field name */
    public gt f814a;

    /* renamed from: a, reason: collision with other field name */
    public String f815a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f817a;

    /* renamed from: b, reason: collision with other field name */
    public int f819b;

    /* renamed from: b, reason: collision with other field name */
    public long f820b;

    /* renamed from: b, reason: collision with other field name */
    public String f821b;

    /* renamed from: c, reason: collision with other field name */
    public long f822c;

    /* renamed from: c, reason: collision with other field name */
    public String f823c;

    /* renamed from: d, reason: collision with other field name */
    public String f824d;

    /* renamed from: e, reason: collision with other field name */
    public String f825e;

    /* renamed from: f, reason: collision with other field name */
    public String f826f;

    /* renamed from: g, reason: collision with other field name */
    public String f827g;

    /* renamed from: h, reason: collision with other field name */
    public String f828h;

    /* renamed from: i, reason: collision with other field name */
    public String f829i;

    /* renamed from: j, reason: collision with other field name */
    public String f830j;

    /* renamed from: k, reason: collision with other field name */
    public String f831k;

    /* renamed from: l, reason: collision with other field name */
    public String f832l;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f811a = new ie("XmPushActionRegistrationResult");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 10, 6);
    public static final hw f = new hw("", (byte) 11, 7);
    public static final hw g = new hw("", (byte) 11, 8);
    public static final hw h = new hw("", (byte) 11, 9);
    public static final hw i = new hw("", (byte) 11, 10);
    public static final hw j = new hw("", (byte) 10, 11);
    public static final hw k = new hw("", (byte) 11, 12);
    public static final hw l = new hw("", (byte) 11, 13);

    /* renamed from: m, reason: collision with root package name */
    public static final hw f14248m = new hw("", (byte) 10, 14);
    public static final hw n = new hw("", (byte) 11, 15);
    public static final hw o = new hw("", (byte) 8, 16);
    public static final hw p = new hw("", (byte) 11, 17);
    public static final hw q = new hw("", (byte) 8, 18);
    public static final hw r = new hw("", (byte) 11, 19);
    public static final hw s = new hw("", (byte) 2, 20);

    /* renamed from: t, reason: collision with root package name */
    public static final hw f14249t = new hw("", (byte) 15, 21);

    /* renamed from: a, reason: collision with other field name */
    public BitSet f816a = new BitSet(6);

    /* renamed from: a, reason: collision with other field name */
    public boolean f818a = false;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1634a() {
        return this.f821b;
    }

    public String b() {
        return this.f826f;
    }

    public String c() {
        return this.f827g;
    }

    /* renamed from: a, reason: collision with other method in class */
    public List<String> m1635a() {
        return this.f817a;
    }

    public boolean g() {
        if (this.f825e != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f826f != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f827g != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        return this.f816a.get(1);
    }

    public boolean k() {
        if (this.f828h != null) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.f829i != null) {
            return true;
        }
        return false;
    }

    public boolean m() {
        return this.f816a.get(2);
    }

    public boolean n() {
        if (this.f830j != null) {
            return true;
        }
        return false;
    }

    public boolean o() {
        return this.f816a.get(3);
    }

    public boolean p() {
        if (this.f831k != null) {
            return true;
        }
        return false;
    }

    public boolean q() {
        return this.f816a.get(4);
    }

    public boolean r() {
        if (this.f832l != null) {
            return true;
        }
        return false;
    }

    public boolean s() {
        return this.f816a.get(5);
    }

    public boolean t() {
        if (this.f817a != null) {
            return true;
        }
        return false;
    }

    public long a() {
        return this.f813a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1639b() {
        if (this.f814a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1640c() {
        if (this.f821b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f823c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        return this.f816a.get(0);
    }

    public boolean f() {
        if (this.f824d != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1637a() {
        if (this.f815a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1636a() throws ia {
        if (this.f821b != null) {
            if (this.f823c != null) {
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
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hf.toString():java.lang.String");
    }

    public void b(boolean z) {
        this.f816a.set(1, z);
    }

    public void c(boolean z) {
        this.f816a.set(2, z);
    }

    public void d(boolean z) {
        this.f816a.set(3, z);
    }

    public void e(boolean z) {
        this.f816a.set(4, z);
    }

    public void f(boolean z) {
        this.f816a.set(5, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hf)) {
            return false;
        }
        return m1638a((hf) obj);
    }

    public void a(boolean z) {
        this.f816a.set(0, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1638a(com.xiaomi.push.hf r7) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hf.m1638a(com.xiaomi.push.hf):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1636a();
        hzVar.a(f811a);
        if (this.f815a != null && m1637a()) {
            hzVar.a(a);
            hzVar.a(this.f815a);
            hzVar.b();
        }
        if (this.f814a != null && m1639b()) {
            hzVar.a(b);
            this.f814a.b(hzVar);
            hzVar.b();
        }
        if (this.f821b != null) {
            hzVar.a(c);
            hzVar.a(this.f821b);
            hzVar.b();
        }
        if (this.f823c != null) {
            hzVar.a(d);
            hzVar.a(this.f823c);
            hzVar.b();
        }
        hzVar.a(e);
        hzVar.a(this.f813a);
        hzVar.b();
        if (this.f824d != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f824d);
            hzVar.b();
        }
        if (this.f825e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f825e);
            hzVar.b();
        }
        if (this.f826f != null && h()) {
            hzVar.a(h);
            hzVar.a(this.f826f);
            hzVar.b();
        }
        if (this.f827g != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f827g);
            hzVar.b();
        }
        if (j()) {
            hzVar.a(j);
            hzVar.a(this.f820b);
            hzVar.b();
        }
        if (this.f828h != null && k()) {
            hzVar.a(k);
            hzVar.a(this.f828h);
            hzVar.b();
        }
        if (this.f829i != null && l()) {
            hzVar.a(l);
            hzVar.a(this.f829i);
            hzVar.b();
        }
        if (m()) {
            hzVar.a(f14248m);
            hzVar.a(this.f822c);
            hzVar.b();
        }
        if (this.f830j != null && n()) {
            hzVar.a(n);
            hzVar.a(this.f830j);
            hzVar.b();
        }
        if (o()) {
            hzVar.a(o);
            hzVar.mo1687a(this.f812a);
            hzVar.b();
        }
        if (this.f831k != null && p()) {
            hzVar.a(p);
            hzVar.a(this.f831k);
            hzVar.b();
        }
        if (q()) {
            hzVar.a(q);
            hzVar.mo1687a(this.f819b);
            hzVar.b();
        }
        if (this.f832l != null && r()) {
            hzVar.a(r);
            hzVar.a(this.f832l);
            hzVar.b();
        }
        if (s()) {
            hzVar.a(s);
            hzVar.a(this.f818a);
            hzVar.b();
        }
        if (this.f817a != null && t()) {
            hzVar.a(f14249t);
            hzVar.a(new hx((byte) 11, this.f817a.size()));
            Iterator<String> it = this.f817a.iterator();
            while (it.hasNext()) {
                hzVar.a(it.next());
            }
            hzVar.e();
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hf hfVar) {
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
        int iA14;
        int iA15;
        int iA16;
        int iA17;
        int iA18;
        int iA19;
        int iA20;
        if (!getClass().equals(hfVar.getClass())) {
            return getClass().getName().compareTo(hfVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1637a()).compareTo(Boolean.valueOf(hfVar.m1637a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1637a() && (iA20 = hq.a(this.f815a, hfVar.f815a)) != 0) {
            return iA20;
        }
        int iCompareTo2 = Boolean.valueOf(m1639b()).compareTo(Boolean.valueOf(hfVar.m1639b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1639b() && (iA19 = hq.a(this.f814a, hfVar.f814a)) != 0) {
            return iA19;
        }
        int iCompareTo3 = Boolean.valueOf(m1640c()).compareTo(Boolean.valueOf(hfVar.m1640c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1640c() && (iA18 = hq.a(this.f821b, hfVar.f821b)) != 0) {
            return iA18;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hfVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA17 = hq.a(this.f823c, hfVar.f823c)) != 0) {
            return iA17;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hfVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA16 = hq.a(this.f813a, hfVar.f813a)) != 0) {
            return iA16;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hfVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA15 = hq.a(this.f824d, hfVar.f824d)) != 0) {
            return iA15;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hfVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA14 = hq.a(this.f825e, hfVar.f825e)) != 0) {
            return iA14;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hfVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA13 = hq.a(this.f826f, hfVar.f826f)) != 0) {
            return iA13;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hfVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA12 = hq.a(this.f827g, hfVar.f827g)) != 0) {
            return iA12;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hfVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA11 = hq.a(this.f820b, hfVar.f820b)) != 0) {
            return iA11;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hfVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA10 = hq.a(this.f828h, hfVar.f828h)) != 0) {
            return iA10;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hfVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA9 = hq.a(this.f829i, hfVar.f829i)) != 0) {
            return iA9;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hfVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA8 = hq.a(this.f822c, hfVar.f822c)) != 0) {
            return iA8;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hfVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA7 = hq.a(this.f830j, hfVar.f830j)) != 0) {
            return iA7;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hfVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA6 = hq.a(this.f812a, hfVar.f812a)) != 0) {
            return iA6;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(hfVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA5 = hq.a(this.f831k, hfVar.f831k)) != 0) {
            return iA5;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(hfVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA4 = hq.a(this.f819b, hfVar.f819b)) != 0) {
            return iA4;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(hfVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA3 = hq.a(this.f832l, hfVar.f832l)) != 0) {
            return iA3;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(hfVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA2 = hq.a(this.f818a, hfVar.f818a)) != 0) {
            return iA2;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(hfVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (t() && (iA = hq.a(this.f817a, hfVar.f817a)) != 0) {
            return iA;
        }
        return 0;
    }

    @Override // com.xiaomi.push.hp
    public void a(hz hzVar) throws ia {
        hzVar.mo1682a();
        while (true) {
            hw hwVarMo1678a = hzVar.mo1678a();
            byte b2 = hwVarMo1678a.a;
            if (b2 == 0) {
                hzVar.f();
                if (e()) {
                    m1636a();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Required field 'errorCode' was not found in serialized data! Struct: ");
                sb.append(toString());
                throw new ia(StringBuilderCache.release(sb));
            }
            switch (hwVarMo1678a.f931a) {
                case 1:
                    if (b2 == 11) {
                        this.f815a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f814a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f821b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f823c = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 5:
                default:
                    ic.a(hzVar, b2);
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f813a = hzVar.mo1677a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f824d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 11) {
                        this.f825e = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 9:
                    if (b2 == 11) {
                        this.f826f = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 10:
                    if (b2 == 11) {
                        this.f827g = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 11:
                    if (b2 == 10) {
                        this.f820b = hzVar.mo1677a();
                        b(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 12:
                    if (b2 == 11) {
                        this.f828h = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 13:
                    if (b2 == 11) {
                        this.f829i = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 14:
                    if (b2 == 10) {
                        this.f822c = hzVar.mo1677a();
                        c(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 15:
                    if (b2 == 11) {
                        this.f830j = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 16:
                    if (b2 == 8) {
                        this.f812a = hzVar.mo1676a();
                        d(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    if (b2 == 11) {
                        this.f831k = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 18:
                    if (b2 == 8) {
                        this.f819b = hzVar.mo1676a();
                        e(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 19:
                    if (b2 == 11) {
                        this.f832l = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 20:
                    if (b2 == 2) {
                        this.f818a = hzVar.mo1688a();
                        f(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 21:
                    if (b2 == 15) {
                        hx hxVarMo1679a = hzVar.mo1679a();
                        this.f817a = new ArrayList(hxVarMo1679a.f932a);
                        for (int i2 = 0; i2 < hxVarMo1679a.f932a; i2++) {
                            this.f817a.add(hzVar.mo1683a());
                        }
                        hzVar.i();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
            }
            hzVar.g();
        }
    }
}
