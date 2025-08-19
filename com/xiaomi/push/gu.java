package com.xiaomi.push;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class gu implements hp<gu, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f686a;

    /* renamed from: a, reason: collision with other field name */
    public long f687a;

    /* renamed from: a, reason: collision with other field name */
    public gt f688a;

    /* renamed from: a, reason: collision with other field name */
    public hh f689a;

    /* renamed from: a, reason: collision with other field name */
    public String f690a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f692a;

    /* renamed from: a, reason: collision with other field name */
    public short f693a;

    /* renamed from: b, reason: collision with other field name */
    public String f695b;

    /* renamed from: b, reason: collision with other field name */
    public short f696b;

    /* renamed from: c, reason: collision with other field name */
    public String f697c;

    /* renamed from: d, reason: collision with other field name */
    public String f698d;

    /* renamed from: e, reason: collision with other field name */
    public String f699e;

    /* renamed from: f, reason: collision with other field name */
    public String f700f;

    /* renamed from: g, reason: collision with other field name */
    public String f701g;

    /* renamed from: h, reason: collision with other field name */
    public String f702h;

    /* renamed from: i, reason: collision with other field name */
    public String f703i;

    /* renamed from: j, reason: collision with other field name */
    public String f704j;

    /* renamed from: k, reason: collision with other field name */
    public String f705k;

    /* renamed from: l, reason: collision with other field name */
    public String f706l;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f685a = new ie("XmPushActionAckMessage");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 10, 5);
    public static final hw f = new hw("", (byte) 11, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 12, 8);
    public static final hw i = new hw("", (byte) 11, 9);
    public static final hw j = new hw("", (byte) 11, 10);
    public static final hw k = new hw("", (byte) 2, 11);
    public static final hw l = new hw("", (byte) 11, 12);

    /* renamed from: m, reason: collision with root package name */
    public static final hw f14243m = new hw("", (byte) 11, 13);
    public static final hw n = new hw("", (byte) 11, 14);
    public static final hw o = new hw("", (byte) 6, 15);
    public static final hw p = new hw("", (byte) 6, 16);
    public static final hw q = new hw("", (byte) 11, 20);
    public static final hw r = new hw("", (byte) 11, 21);
    public static final hw s = new hw("", (byte) 8, 22);

    /* renamed from: t, reason: collision with root package name */
    public static final hw f14244t = new hw("", (byte) 13, 23);

    /* renamed from: a, reason: collision with other field name */
    public BitSet f691a = new BitSet(5);

    /* renamed from: a, reason: collision with other field name */
    public boolean f694a = false;

    public int hashCode() {
        return 0;
    }

    public boolean f() {
        if (this.f698d != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f699e != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f689a != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f700f != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (this.f701g != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        return this.f691a.get(1);
    }

    public boolean l() {
        if (this.f702h != null) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.f703i != null) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if (this.f704j != null) {
            return true;
        }
        return false;
    }

    public boolean o() {
        return this.f691a.get(2);
    }

    public boolean p() {
        return this.f691a.get(3);
    }

    public boolean q() {
        if (this.f705k != null) {
            return true;
        }
        return false;
    }

    public boolean r() {
        if (this.f706l != null) {
            return true;
        }
        return false;
    }

    public boolean s() {
        return this.f691a.get(4);
    }

    public boolean t() {
        if (this.f692a != null) {
            return true;
        }
        return false;
    }

    public boolean b() {
        if (this.f688a != null) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.f695b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f697c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        return this.f691a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1583a() {
        if (this.f690a != null) {
            return true;
        }
        return false;
    }

    public void a() throws ia {
        if (this.f695b != null) {
            if (this.f697c != null) {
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gu.toString():java.lang.String");
    }

    public gu a(String str) {
        this.f695b = str;
        return this;
    }

    public gu b(String str) {
        this.f697c = str;
        return this;
    }

    public gu c(String str) {
        this.f698d = str;
        return this;
    }

    public gu d(String str) {
        this.f699e = str;
        return this;
    }

    public gu a(long j2) {
        this.f687a = j2;
        a(true);
        return this;
    }

    public void b(boolean z) {
        this.f691a.set(1, z);
    }

    public void c(boolean z) {
        this.f691a.set(2, z);
    }

    public void d(boolean z) {
        this.f691a.set(3, z);
    }

    public void e(boolean z) {
        this.f691a.set(4, z);
    }

    public gu a(short s2) {
        this.f693a = s2;
        c(true);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gu)) {
            return false;
        }
        return m1584a((gu) obj);
    }

    public void a(boolean z) {
        this.f691a.set(0, z);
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
    public boolean m1584a(com.xiaomi.push.gu r7) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gu.m1584a(com.xiaomi.push.gu):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        a();
        hzVar.a(f685a);
        if (this.f690a != null && m1583a()) {
            hzVar.a(a);
            hzVar.a(this.f690a);
            hzVar.b();
        }
        if (this.f688a != null && b()) {
            hzVar.a(b);
            this.f688a.b(hzVar);
            hzVar.b();
        }
        if (this.f695b != null) {
            hzVar.a(c);
            hzVar.a(this.f695b);
            hzVar.b();
        }
        if (this.f697c != null) {
            hzVar.a(d);
            hzVar.a(this.f697c);
            hzVar.b();
        }
        hzVar.a(e);
        hzVar.a(this.f687a);
        hzVar.b();
        if (this.f698d != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f698d);
            hzVar.b();
        }
        if (this.f699e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f699e);
            hzVar.b();
        }
        if (this.f689a != null && h()) {
            hzVar.a(h);
            this.f689a.b(hzVar);
            hzVar.b();
        }
        if (this.f700f != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f700f);
            hzVar.b();
        }
        if (this.f701g != null && j()) {
            hzVar.a(j);
            hzVar.a(this.f701g);
            hzVar.b();
        }
        if (k()) {
            hzVar.a(k);
            hzVar.a(this.f694a);
            hzVar.b();
        }
        if (this.f702h != null && l()) {
            hzVar.a(l);
            hzVar.a(this.f702h);
            hzVar.b();
        }
        if (this.f703i != null && m()) {
            hzVar.a(f14243m);
            hzVar.a(this.f703i);
            hzVar.b();
        }
        if (this.f704j != null && n()) {
            hzVar.a(n);
            hzVar.a(this.f704j);
            hzVar.b();
        }
        if (o()) {
            hzVar.a(o);
            hzVar.a(this.f693a);
            hzVar.b();
        }
        if (p()) {
            hzVar.a(p);
            hzVar.a(this.f696b);
            hzVar.b();
        }
        if (this.f705k != null && q()) {
            hzVar.a(q);
            hzVar.a(this.f705k);
            hzVar.b();
        }
        if (this.f706l != null && r()) {
            hzVar.a(r);
            hzVar.a(this.f706l);
            hzVar.b();
        }
        if (s()) {
            hzVar.a(s);
            hzVar.mo1687a(this.f686a);
            hzVar.b();
        }
        if (this.f692a != null && t()) {
            hzVar.a(f14244t);
            hzVar.a(new hy((byte) 11, (byte) 11, this.f692a.size()));
            for (Map.Entry<String, String> entry : this.f692a.entrySet()) {
                hzVar.a(entry.getKey());
                hzVar.a(entry.getValue());
            }
            hzVar.d();
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gu guVar) {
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
        if (!getClass().equals(guVar.getClass())) {
            return getClass().getName().compareTo(guVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1583a()).compareTo(Boolean.valueOf(guVar.m1583a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1583a() && (iA20 = hq.a(this.f690a, guVar.f690a)) != 0) {
            return iA20;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(guVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA19 = hq.a(this.f688a, guVar.f688a)) != 0) {
            return iA19;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(guVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA18 = hq.a(this.f695b, guVar.f695b)) != 0) {
            return iA18;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(guVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA17 = hq.a(this.f697c, guVar.f697c)) != 0) {
            return iA17;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(guVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA16 = hq.a(this.f687a, guVar.f687a)) != 0) {
            return iA16;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(guVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA15 = hq.a(this.f698d, guVar.f698d)) != 0) {
            return iA15;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(guVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA14 = hq.a(this.f699e, guVar.f699e)) != 0) {
            return iA14;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(guVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA13 = hq.a(this.f689a, guVar.f689a)) != 0) {
            return iA13;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(guVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA12 = hq.a(this.f700f, guVar.f700f)) != 0) {
            return iA12;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(guVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA11 = hq.a(this.f701g, guVar.f701g)) != 0) {
            return iA11;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(guVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA10 = hq.a(this.f694a, guVar.f694a)) != 0) {
            return iA10;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(guVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA9 = hq.a(this.f702h, guVar.f702h)) != 0) {
            return iA9;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(guVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA8 = hq.a(this.f703i, guVar.f703i)) != 0) {
            return iA8;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(guVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA7 = hq.a(this.f704j, guVar.f704j)) != 0) {
            return iA7;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(guVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA6 = hq.a(this.f693a, guVar.f693a)) != 0) {
            return iA6;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(guVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA5 = hq.a(this.f696b, guVar.f696b)) != 0) {
            return iA5;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(guVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA4 = hq.a(this.f705k, guVar.f705k)) != 0) {
            return iA4;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(guVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA3 = hq.a(this.f706l, guVar.f706l)) != 0) {
            return iA3;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(guVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA2 = hq.a(this.f686a, guVar.f686a)) != 0) {
            return iA2;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(guVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (t() && (iA = hq.a(this.f692a, guVar.f692a)) != 0) {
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
                    a();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Required field 'messageTs' was not found in serialized data! Struct: ");
                sb.append(toString());
                throw new ia(StringBuilderCache.release(sb));
            }
            switch (hwVarMo1678a.f931a) {
                case 1:
                    if (b2 == 11) {
                        this.f690a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f688a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f695b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f697c = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 5:
                    if (b2 == 10) {
                        this.f687a = hzVar.mo1677a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 6:
                    if (b2 == 11) {
                        this.f698d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f699e = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 12) {
                        hh hhVar = new hh();
                        this.f689a = hhVar;
                        hhVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 9:
                    if (b2 == 11) {
                        this.f700f = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 10:
                    if (b2 == 11) {
                        this.f701g = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 11:
                    if (b2 == 2) {
                        this.f694a = hzVar.mo1688a();
                        b(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 12:
                    if (b2 == 11) {
                        this.f702h = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 13:
                    if (b2 == 11) {
                        this.f703i = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 14:
                    if (b2 == 11) {
                        this.f704j = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 15:
                    if (b2 == 6) {
                        this.f693a = hzVar.mo1685a();
                        c(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 16:
                    if (b2 == 6) {
                        this.f696b = hzVar.mo1685a();
                        d(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                case 18:
                case 19:
                default:
                    ic.a(hzVar, b2);
                    break;
                case 20:
                    if (b2 == 11) {
                        this.f705k = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 21:
                    if (b2 == 11) {
                        this.f706l = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    if (b2 == 8) {
                        this.f686a = hzVar.mo1676a();
                        e(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                    if (b2 == 13) {
                        hy hyVarMo1680a = hzVar.mo1680a();
                        this.f692a = new HashMap(hyVarMo1680a.f933a * 2);
                        for (int i2 = 0; i2 < hyVarMo1680a.f933a; i2++) {
                            this.f692a.put(hzVar.mo1683a(), hzVar.mo1683a());
                        }
                        hzVar.h();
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
