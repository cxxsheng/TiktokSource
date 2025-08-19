package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class hj implements hp<hj, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f866a;

    /* renamed from: a, reason: collision with other field name */
    public gt f867a;

    /* renamed from: a, reason: collision with other field name */
    public String f868a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f869a = new BitSet(1);

    /* renamed from: b, reason: collision with other field name */
    public String f870b;

    /* renamed from: c, reason: collision with other field name */
    public String f871c;

    /* renamed from: d, reason: collision with other field name */
    public String f872d;

    /* renamed from: e, reason: collision with other field name */
    public String f873e;

    /* renamed from: f, reason: collision with other field name */
    public String f874f;

    /* renamed from: g, reason: collision with other field name */
    public String f875g;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f865a = new ie("XmPushActionSubscriptionResult");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 10, 6);
    public static final hw f = new hw("", (byte) 11, 7);
    public static final hw g = new hw("", (byte) 11, 8);
    public static final hw h = new hw("", (byte) 11, 9);
    public static final hw i = new hw("", (byte) 11, 10);

    public int hashCode() {
        return 0;
    }

    public String a() {
        return this.f870b;
    }

    public String b() {
        return this.f873e;
    }

    public String c() {
        return this.f875g;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1657b() {
        if (this.f867a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1658c() {
        if (this.f870b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f871c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        return this.f869a.get(0);
    }

    public boolean f() {
        if (this.f872d != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f873e != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f874f != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f875g != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1655a() {
        if (this.f868a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1654a() throws ia {
        if (this.f870b != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'id' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "XmPushActionSubscriptionResult("
            r2.<init>(r0)
            boolean r0 = r6.m1655a()
            java.lang.String r1 = "null"
            if (r0 == 0) goto Lf2
            java.lang.String r0 = "debug:"
            r2.append(r0)
            java.lang.String r0 = r6.f868a
            if (r0 != 0) goto Led
            r2.append(r1)
        L1b:
            r3 = 0
        L1c:
            boolean r0 = r6.m1657b()
            java.lang.String r5 = ", "
            if (r0 == 0) goto Le9
            if (r3 != 0) goto L29
            r2.append(r5)
        L29:
            java.lang.String r0 = "target:"
            r2.append(r0)
            com.xiaomi.push.gt r0 = r6.f867a
            if (r0 != 0) goto Le4
            r2.append(r1)
        L35:
            r2.append(r5)
        L38:
            java.lang.String r0 = "id:"
            r2.append(r0)
            java.lang.String r0 = r6.f870b
            if (r0 != 0) goto Ldf
            r2.append(r1)
        L44:
            boolean r0 = r6.d()
            if (r0 == 0) goto L59
            r2.append(r5)
            java.lang.String r0 = "appId:"
            r2.append(r0)
            java.lang.String r0 = r6.f871c
            if (r0 != 0) goto Lda
            r2.append(r1)
        L59:
            boolean r0 = r6.e()
            if (r0 == 0) goto L6c
            r2.append(r5)
            java.lang.String r0 = "errorCode:"
            r2.append(r0)
            long r3 = r6.f866a
            r2.append(r3)
        L6c:
            boolean r0 = r6.f()
            if (r0 == 0) goto L81
            r2.append(r5)
            java.lang.String r0 = "reason:"
            r2.append(r0)
            java.lang.String r0 = r6.f872d
            if (r0 != 0) goto Ld6
            r2.append(r1)
        L81:
            boolean r0 = r6.g()
            if (r0 == 0) goto L96
            r2.append(r5)
            java.lang.String r0 = "topic:"
            r2.append(r0)
            java.lang.String r0 = r6.f873e
            if (r0 != 0) goto Ld2
            r2.append(r1)
        L96:
            boolean r0 = r6.h()
            if (r0 == 0) goto Lab
            r2.append(r5)
            java.lang.String r0 = "packageName:"
            r2.append(r0)
            java.lang.String r0 = r6.f874f
            if (r0 != 0) goto Lce
            r2.append(r1)
        Lab:
            boolean r0 = r6.i()
            if (r0 == 0) goto Lc0
            r2.append(r5)
            java.lang.String r0 = "category:"
            r2.append(r0)
            java.lang.String r0 = r6.f875g
            if (r0 != 0) goto Lca
            r2.append(r1)
        Lc0:
            java.lang.String r0 = ")"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
        Lca:
            r2.append(r0)
            goto Lc0
        Lce:
            r2.append(r0)
            goto Lab
        Ld2:
            r2.append(r0)
            goto L96
        Ld6:
            r2.append(r0)
            goto L81
        Lda:
            r2.append(r0)
            goto L59
        Ldf:
            r2.append(r0)
            goto L44
        Le4:
            r2.append(r0)
            goto L35
        Le9:
            if (r3 != 0) goto L38
            goto L35
        Led:
            r2.append(r0)
            goto L1b
        Lf2:
            r3 = 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hj.toString():java.lang.String");
    }

    public void a(boolean z) {
        this.f869a.set(0, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hj)) {
            return false;
        }
        return m1656a((hj) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00df  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1656a(com.xiaomi.push.hj r7) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hj.m1656a(com.xiaomi.push.hj):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1654a();
        hzVar.a(f865a);
        if (this.f868a != null && m1655a()) {
            hzVar.a(a);
            hzVar.a(this.f868a);
            hzVar.b();
        }
        if (this.f867a != null && m1657b()) {
            hzVar.a(b);
            this.f867a.b(hzVar);
            hzVar.b();
        }
        if (this.f870b != null) {
            hzVar.a(c);
            hzVar.a(this.f870b);
            hzVar.b();
        }
        if (this.f871c != null && d()) {
            hzVar.a(d);
            hzVar.a(this.f871c);
            hzVar.b();
        }
        if (e()) {
            hzVar.a(e);
            hzVar.a(this.f866a);
            hzVar.b();
        }
        if (this.f872d != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f872d);
            hzVar.b();
        }
        if (this.f873e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f873e);
            hzVar.b();
        }
        if (this.f874f != null && h()) {
            hzVar.a(h);
            hzVar.a(this.f874f);
            hzVar.b();
        }
        if (this.f875g != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f875g);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hj hjVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(hjVar.getClass())) {
            return getClass().getName().compareTo(hjVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1655a()).compareTo(Boolean.valueOf(hjVar.m1655a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1655a() && (iA9 = hq.a(this.f868a, hjVar.f868a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(m1657b()).compareTo(Boolean.valueOf(hjVar.m1657b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1657b() && (iA8 = hq.a(this.f867a, hjVar.f867a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(m1658c()).compareTo(Boolean.valueOf(hjVar.m1658c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1658c() && (iA7 = hq.a(this.f870b, hjVar.f870b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hjVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = hq.a(this.f871c, hjVar.f871c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hjVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = hq.a(this.f866a, hjVar.f866a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hjVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = hq.a(this.f872d, hjVar.f872d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hjVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = hq.a(this.f873e, hjVar.f873e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hjVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = hq.a(this.f874f, hjVar.f874f)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hjVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA = hq.a(this.f875g, hjVar.f875g)) != 0) {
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
                m1654a();
                return;
            }
            switch (hwVarMo1678a.f931a) {
                case 1:
                    if (b2 == 11) {
                        this.f868a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f867a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f870b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f871c = hzVar.mo1683a();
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
                        this.f866a = hzVar.mo1677a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f872d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 11) {
                        this.f873e = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 9:
                    if (b2 == 11) {
                        this.f874f = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 10:
                    if (b2 == 11) {
                        this.f875g = hzVar.mo1683a();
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
