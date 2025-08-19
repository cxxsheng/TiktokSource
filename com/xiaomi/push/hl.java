package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class hl implements hp<hl, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f891a;

    /* renamed from: a, reason: collision with other field name */
    public gt f892a;

    /* renamed from: a, reason: collision with other field name */
    public String f893a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f894a = new BitSet(3);

    /* renamed from: b, reason: collision with other field name */
    public long f895b;

    /* renamed from: b, reason: collision with other field name */
    public String f896b;

    /* renamed from: c, reason: collision with other field name */
    public long f897c;

    /* renamed from: c, reason: collision with other field name */
    public String f898c;

    /* renamed from: d, reason: collision with other field name */
    public String f899d;

    /* renamed from: e, reason: collision with other field name */
    public String f900e;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f890a = new ie("XmPushActionUnRegistrationResult");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 10, 6);
    public static final hw f = new hw("", (byte) 11, 7);
    public static final hw g = new hw("", (byte) 11, 8);
    public static final hw h = new hw("", (byte) 10, 9);
    public static final hw i = new hw("", (byte) 10, 10);

    public int hashCode() {
        return 0;
    }

    public String a() {
        return this.f900e;
    }

    public boolean d() {
        if (this.f898c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        return this.f894a.get(0);
    }

    public boolean f() {
        if (this.f899d != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f900e != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        return this.f894a.get(1);
    }

    public boolean i() {
        return this.f894a.get(2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1662a() {
        if (this.f893a != null) {
            return true;
        }
        return false;
    }

    public boolean b() {
        if (this.f892a != null) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.f896b != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1661a() throws ia {
        if (this.f896b != null) {
            if (this.f898c != null) {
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
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r5 = this;
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "XmPushActionUnRegistrationResult("
            r2.<init>(r0)
            boolean r0 = r5.m1662a()
            java.lang.String r4 = "null"
            if (r0 == 0) goto Ld9
            java.lang.String r0 = "debug:"
            r2.append(r0)
            java.lang.String r0 = r5.f893a
            if (r0 != 0) goto Ld4
            r2.append(r4)
        L1b:
            r1 = 0
        L1c:
            boolean r0 = r5.b()
            java.lang.String r3 = ", "
            if (r0 == 0) goto Ld0
            if (r1 != 0) goto L29
            r2.append(r3)
        L29:
            java.lang.String r0 = "target:"
            r2.append(r0)
            com.xiaomi.push.gt r0 = r5.f892a
            if (r0 != 0) goto Lcb
            r2.append(r4)
        L35:
            r2.append(r3)
        L38:
            java.lang.String r0 = "id:"
            r2.append(r0)
            java.lang.String r0 = r5.f896b
            if (r0 != 0) goto Lc6
            r2.append(r4)
        L44:
            r2.append(r3)
            java.lang.String r0 = "appId:"
            r2.append(r0)
            java.lang.String r0 = r5.f898c
            if (r0 != 0) goto Lc2
            r2.append(r4)
        L53:
            r2.append(r3)
            java.lang.String r0 = "errorCode:"
            r2.append(r0)
            long r0 = r5.f891a
            r2.append(r0)
            boolean r0 = r5.f()
            if (r0 == 0) goto L75
            r2.append(r3)
            java.lang.String r0 = "reason:"
            r2.append(r0)
            java.lang.String r0 = r5.f899d
            if (r0 != 0) goto Lbe
            r2.append(r4)
        L75:
            boolean r0 = r5.g()
            if (r0 == 0) goto L8a
            r2.append(r3)
            java.lang.String r0 = "packageName:"
            r2.append(r0)
            java.lang.String r0 = r5.f900e
            if (r0 != 0) goto Lba
            r2.append(r4)
        L8a:
            boolean r0 = r5.h()
            if (r0 == 0) goto L9d
            r2.append(r3)
            java.lang.String r0 = "unRegisteredAt:"
            r2.append(r0)
            long r0 = r5.f895b
            r2.append(r0)
        L9d:
            boolean r0 = r5.i()
            if (r0 == 0) goto Lb0
            r2.append(r3)
            java.lang.String r0 = "costTime:"
            r2.append(r0)
            long r0 = r5.f897c
            r2.append(r0)
        Lb0:
            java.lang.String r0 = ")"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
        Lba:
            r2.append(r0)
            goto L8a
        Lbe:
            r2.append(r0)
            goto L75
        Lc2:
            r2.append(r0)
            goto L53
        Lc6:
            r2.append(r0)
            goto L44
        Lcb:
            r2.append(r0)
            goto L35
        Ld0:
            if (r1 != 0) goto L38
            goto L35
        Ld4:
            r2.append(r0)
            goto L1b
        Ld9:
            r1 = 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hl.toString():java.lang.String");
    }

    public void a(boolean z) {
        this.f894a.set(0, z);
    }

    public void b(boolean z) {
        this.f894a.set(1, z);
    }

    public void c(boolean z) {
        this.f894a.set(2, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hl)) {
            return false;
        }
        return m1663a((hl) obj);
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
    public boolean m1663a(com.xiaomi.push.hl r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            boolean r1 = r6.m1662a()
            boolean r0 = r7.m1662a()
            if (r1 != 0) goto L11
            if (r0 == 0) goto L1e
        L10:
            return r5
        L11:
            if (r0 == 0) goto L10
            java.lang.String r1 = r6.f893a
            java.lang.String r0 = r7.f893a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1e
            return r5
        L1e:
            boolean r1 = r6.b()
            boolean r0 = r7.b()
            if (r1 != 0) goto L2b
            if (r0 == 0) goto L38
            return r5
        L2b:
            if (r0 == 0) goto L10
            com.xiaomi.push.gt r1 = r6.f892a
            com.xiaomi.push.gt r0 = r7.f892a
            boolean r0 = r1.m1582a(r0)
            if (r0 != 0) goto L38
            return r5
        L38:
            boolean r1 = r6.c()
            boolean r0 = r7.c()
            if (r1 != 0) goto L45
            if (r0 == 0) goto L52
            return r5
        L45:
            if (r0 == 0) goto L10
            java.lang.String r1 = r6.f896b
            java.lang.String r0 = r7.f896b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L52
            return r5
        L52:
            boolean r1 = r6.d()
            boolean r0 = r7.d()
            if (r1 != 0) goto L5f
            if (r0 == 0) goto L6c
            return r5
        L5f:
            if (r0 == 0) goto L10
            java.lang.String r1 = r6.f898c
            java.lang.String r0 = r7.f898c
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6c
            return r5
        L6c:
            long r3 = r6.f891a
            long r1 = r7.f891a
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L75
            return r5
        L75:
            boolean r1 = r6.f()
            boolean r0 = r7.f()
            if (r1 != 0) goto L82
            if (r0 == 0) goto L8f
            return r5
        L82:
            if (r0 == 0) goto L10
            java.lang.String r1 = r6.f899d
            java.lang.String r0 = r7.f899d
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8f
            return r5
        L8f:
            boolean r1 = r6.g()
            boolean r0 = r7.g()
            if (r1 != 0) goto L9c
            if (r0 == 0) goto La9
            return r5
        L9c:
            if (r0 == 0) goto L10
            java.lang.String r1 = r6.f900e
            java.lang.String r0 = r7.f900e
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La9
            return r5
        La9:
            boolean r1 = r6.h()
            boolean r0 = r7.h()
            if (r1 != 0) goto Lb6
            if (r0 == 0) goto Lc1
            return r5
        Lb6:
            if (r0 == 0) goto L10
            long r3 = r6.f895b
            long r1 = r7.f895b
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Lc1
            return r5
        Lc1:
            boolean r1 = r6.i()
            boolean r0 = r7.i()
            if (r1 != 0) goto Lce
            if (r0 == 0) goto Ld9
            return r5
        Lce:
            if (r0 == 0) goto L10
            long r3 = r6.f897c
            long r1 = r7.f897c
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Ld9
            return r5
        Ld9:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hl.m1663a(com.xiaomi.push.hl):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1661a();
        hzVar.a(f890a);
        if (this.f893a != null && m1662a()) {
            hzVar.a(a);
            hzVar.a(this.f893a);
            hzVar.b();
        }
        if (this.f892a != null && b()) {
            hzVar.a(b);
            this.f892a.b(hzVar);
            hzVar.b();
        }
        if (this.f896b != null) {
            hzVar.a(c);
            hzVar.a(this.f896b);
            hzVar.b();
        }
        if (this.f898c != null) {
            hzVar.a(d);
            hzVar.a(this.f898c);
            hzVar.b();
        }
        hzVar.a(e);
        hzVar.a(this.f891a);
        hzVar.b();
        if (this.f899d != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f899d);
            hzVar.b();
        }
        if (this.f900e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f900e);
            hzVar.b();
        }
        if (h()) {
            hzVar.a(h);
            hzVar.a(this.f895b);
            hzVar.b();
        }
        if (i()) {
            hzVar.a(i);
            hzVar.a(this.f897c);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hl hlVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(hlVar.getClass())) {
            return getClass().getName().compareTo(hlVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1662a()).compareTo(Boolean.valueOf(hlVar.m1662a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1662a() && (iA9 = hq.a(this.f893a, hlVar.f893a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hlVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA8 = hq.a(this.f892a, hlVar.f892a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hlVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA7 = hq.a(this.f896b, hlVar.f896b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hlVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = hq.a(this.f898c, hlVar.f898c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hlVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = hq.a(this.f891a, hlVar.f891a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hlVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = hq.a(this.f899d, hlVar.f899d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hlVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = hq.a(this.f900e, hlVar.f900e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hlVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = hq.a(this.f895b, hlVar.f895b)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hlVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA = hq.a(this.f897c, hlVar.f897c)) != 0) {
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
                    m1661a();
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
                        this.f893a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f892a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f896b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f898c = hzVar.mo1683a();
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
                        this.f891a = hzVar.mo1677a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f899d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 11) {
                        this.f900e = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 9:
                    if (b2 == 10) {
                        this.f895b = hzVar.mo1677a();
                        b(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 10:
                    if (b2 == 10) {
                        this.f897c = hzVar.mo1677a();
                        c(true);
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
