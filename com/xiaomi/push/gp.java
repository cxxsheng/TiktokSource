package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class gp implements hp<gp, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f632a;

    /* renamed from: a, reason: collision with other field name */
    public long f633a;

    /* renamed from: a, reason: collision with other field name */
    public String f634a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f635a = new BitSet(6);

    /* renamed from: a, reason: collision with other field name */
    public boolean f636a;

    /* renamed from: b, reason: collision with other field name */
    public int f637b;

    /* renamed from: b, reason: collision with other field name */
    public boolean f638b;

    /* renamed from: c, reason: collision with other field name */
    public int f639c;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f631a = new ie("OnlineConfigItem");
    public static final hw a = new hw("", (byte) 8, 1);
    public static final hw b = new hw("", (byte) 8, 2);
    public static final hw c = new hw("", (byte) 2, 3);
    public static final hw d = new hw("", (byte) 8, 4);
    public static final hw e = new hw("", (byte) 10, 5);
    public static final hw f = new hw("", (byte) 11, 6);
    public static final hw g = new hw("", (byte) 2, 7);

    /* renamed from: a, reason: collision with other method in class */
    public void m1557a() {
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1556a() {
        return this.f634a;
    }

    public int b() {
        return this.f637b;
    }

    public int c() {
        return this.f639c;
    }

    public boolean g() {
        return this.f638b;
    }

    public int a() {
        return this.f632a;
    }

    public boolean h() {
        return this.f635a.get(5);
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1555a() {
        return this.f633a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1560b() {
        return this.f635a.get(1);
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1561c() {
        return this.f635a.get(2);
    }

    public boolean d() {
        return this.f635a.get(3);
    }

    public boolean e() {
        return this.f635a.get(4);
    }

    public boolean f() {
        if (this.f634a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1558a() {
        return this.f635a.get(0);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        boolean z2 = false;
        if (m1558a()) {
            sb.append("key:");
            sb.append(this.f632a);
            z = false;
        } else {
            z = true;
        }
        if (m1560b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f637b);
            z = false;
        }
        if (m1561c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f636a);
            z = false;
        }
        if (d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f639c);
            z = false;
        }
        if (e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f633a);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f634a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        } else {
            z2 = z;
        }
        if (h()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f638b);
        }
        sb.append(")");
        return sb.toString();
    }

    public void b(boolean z) {
        this.f635a.set(1, z);
    }

    public void c(boolean z) {
        this.f635a.set(2, z);
    }

    public void d(boolean z) {
        this.f635a.set(3, z);
    }

    public void e(boolean z) {
        this.f635a.set(4, z);
    }

    public void f(boolean z) {
        this.f635a.set(5, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gp)) {
            return false;
        }
        return m1559a((gp) obj);
    }

    public void a(boolean z) {
        this.f635a.set(0, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1559a(com.xiaomi.push.gp r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            boolean r1 = r6.m1558a()
            boolean r0 = r7.m1558a()
            if (r1 != 0) goto L11
            if (r0 == 0) goto L1a
        L10:
            return r5
        L11:
            if (r0 == 0) goto L10
            int r1 = r6.f632a
            int r0 = r7.f632a
            if (r1 == r0) goto L1a
            return r5
        L1a:
            boolean r1 = r6.m1560b()
            boolean r0 = r7.m1560b()
            if (r1 != 0) goto L27
            if (r0 == 0) goto L30
            return r5
        L27:
            if (r0 == 0) goto L10
            int r1 = r6.f637b
            int r0 = r7.f637b
            if (r1 == r0) goto L30
            return r5
        L30:
            boolean r1 = r6.m1561c()
            boolean r0 = r7.m1561c()
            if (r1 != 0) goto L3d
            if (r0 == 0) goto L46
            return r5
        L3d:
            if (r0 == 0) goto L10
            boolean r1 = r6.f636a
            boolean r0 = r7.f636a
            if (r1 == r0) goto L46
            return r5
        L46:
            boolean r1 = r6.d()
            boolean r0 = r7.d()
            if (r1 != 0) goto L53
            if (r0 == 0) goto L5c
            return r5
        L53:
            if (r0 == 0) goto L10
            int r1 = r6.f639c
            int r0 = r7.f639c
            if (r1 == r0) goto L5c
            return r5
        L5c:
            boolean r1 = r6.e()
            boolean r0 = r7.e()
            if (r1 != 0) goto L69
            if (r0 == 0) goto L74
            return r5
        L69:
            if (r0 == 0) goto L10
            long r3 = r6.f633a
            long r1 = r7.f633a
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L74
            return r5
        L74:
            boolean r1 = r6.f()
            boolean r0 = r7.f()
            if (r1 != 0) goto L81
            if (r0 == 0) goto L8e
            return r5
        L81:
            if (r0 == 0) goto L10
            java.lang.String r1 = r6.f634a
            java.lang.String r0 = r7.f634a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8e
            return r5
        L8e:
            boolean r1 = r6.h()
            boolean r0 = r7.h()
            if (r1 != 0) goto L9b
            if (r0 == 0) goto La4
            return r5
        L9b:
            if (r0 == 0) goto L10
            boolean r1 = r6.f638b
            boolean r0 = r7.f638b
            if (r1 == r0) goto La4
            return r5
        La4:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gp.m1559a(com.xiaomi.push.gp):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) {
        m1557a();
        hzVar.a(f631a);
        if (m1558a()) {
            hzVar.a(a);
            hzVar.mo1687a(this.f632a);
            hzVar.b();
        }
        if (m1560b()) {
            hzVar.a(b);
            hzVar.mo1687a(this.f637b);
            hzVar.b();
        }
        if (m1561c()) {
            hzVar.a(c);
            hzVar.a(this.f636a);
            hzVar.b();
        }
        if (d()) {
            hzVar.a(d);
            hzVar.mo1687a(this.f639c);
            hzVar.b();
        }
        if (e()) {
            hzVar.a(e);
            hzVar.a(this.f633a);
            hzVar.b();
        }
        if (this.f634a != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f634a);
            hzVar.b();
        }
        if (h()) {
            hzVar.a(g);
            hzVar.a(this.f638b);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gp gpVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!getClass().equals(gpVar.getClass())) {
            return getClass().getName().compareTo(gpVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1558a()).compareTo(Boolean.valueOf(gpVar.m1558a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1558a() && (iA7 = hq.a(this.f632a, gpVar.f632a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(m1560b()).compareTo(Boolean.valueOf(gpVar.m1560b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1560b() && (iA6 = hq.a(this.f637b, gpVar.f637b)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(m1561c()).compareTo(Boolean.valueOf(gpVar.m1561c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1561c() && (iA5 = hq.a(this.f636a, gpVar.f636a)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gpVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = hq.a(this.f639c, gpVar.f639c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gpVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = hq.a(this.f633a, gpVar.f633a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gpVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = hq.a(this.f634a, gpVar.f634a)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gpVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (h() && (iA = hq.a(this.f638b, gpVar.f638b)) != 0) {
            return iA;
        }
        return 0;
    }

    @Override // com.xiaomi.push.hp
    public void a(hz hzVar) {
        hzVar.mo1682a();
        while (true) {
            hw hwVarMo1678a = hzVar.mo1678a();
            byte b2 = hwVarMo1678a.a;
            if (b2 == 0) {
                hzVar.f();
                m1557a();
                return;
            }
            switch (hwVarMo1678a.f931a) {
                case 1:
                    if (b2 == 8) {
                        this.f632a = hzVar.mo1676a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 8) {
                        this.f637b = hzVar.mo1676a();
                        b(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 2) {
                        this.f636a = hzVar.mo1688a();
                        c(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 8) {
                        this.f639c = hzVar.mo1676a();
                        d(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 5:
                    if (b2 == 10) {
                        this.f633a = hzVar.mo1677a();
                        e(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 6:
                    if (b2 == 11) {
                        this.f634a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 2) {
                        this.f638b = hzVar.mo1688a();
                        f(true);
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
}
