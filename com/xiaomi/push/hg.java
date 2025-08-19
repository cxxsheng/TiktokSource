package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class hg implements hp<hg, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f834a;

    /* renamed from: a, reason: collision with other field name */
    public gt f835a;

    /* renamed from: a, reason: collision with other field name */
    public String f836a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f837a = new BitSet(1);

    /* renamed from: b, reason: collision with other field name */
    public String f838b;

    /* renamed from: c, reason: collision with other field name */
    public String f839c;

    /* renamed from: d, reason: collision with other field name */
    public String f840d;

    /* renamed from: e, reason: collision with other field name */
    public String f841e;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f833a = new ie("XmPushActionSendFeedbackResult");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 10, 6);
    public static final hw f = new hw("", (byte) 11, 7);
    public static final hw g = new hw("", (byte) 11, 8);

    public int hashCode() {
        return 0;
    }

    public boolean b() {
        if (this.f835a != null) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.f838b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f839c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        return this.f837a.get(0);
    }

    public boolean f() {
        if (this.f840d != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f841e != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1641a() {
        if (this.f836a != null) {
            return true;
        }
        return false;
    }

    public void a() throws ia {
        if (this.f838b != null) {
            if (this.f839c != null) {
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
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r5 = this;
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "XmPushActionSendFeedbackResult("
            r2.<init>(r0)
            boolean r0 = r5.m1641a()
            java.lang.String r3 = "null"
            if (r0 == 0) goto Lb0
            java.lang.String r0 = "debug:"
            r2.append(r0)
            java.lang.String r0 = r5.f836a
            if (r0 != 0) goto Lab
            r2.append(r3)
        L1b:
            r1 = 0
        L1c:
            boolean r0 = r5.b()
            java.lang.String r4 = ", "
            if (r0 == 0) goto La8
            if (r1 != 0) goto L29
            r2.append(r4)
        L29:
            java.lang.String r0 = "target:"
            r2.append(r0)
            com.xiaomi.push.gt r0 = r5.f835a
            if (r0 != 0) goto La4
            r2.append(r3)
        L35:
            r2.append(r4)
        L38:
            java.lang.String r0 = "id:"
            r2.append(r0)
            java.lang.String r0 = r5.f838b
            if (r0 != 0) goto La0
            r2.append(r3)
        L44:
            r2.append(r4)
            java.lang.String r0 = "appId:"
            r2.append(r0)
            java.lang.String r0 = r5.f839c
            if (r0 != 0) goto L9c
            r2.append(r3)
        L53:
            r2.append(r4)
            java.lang.String r0 = "errorCode:"
            r2.append(r0)
            long r0 = r5.f834a
            r2.append(r0)
            boolean r0 = r5.f()
            if (r0 == 0) goto L75
            r2.append(r4)
            java.lang.String r0 = "reason:"
            r2.append(r0)
            java.lang.String r0 = r5.f840d
            if (r0 != 0) goto L98
            r2.append(r3)
        L75:
            boolean r0 = r5.g()
            if (r0 == 0) goto L8a
            r2.append(r4)
            java.lang.String r0 = "category:"
            r2.append(r0)
            java.lang.String r0 = r5.f841e
            if (r0 != 0) goto L94
            r2.append(r3)
        L8a:
            java.lang.String r0 = ")"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
        L94:
            r2.append(r0)
            goto L8a
        L98:
            r2.append(r0)
            goto L75
        L9c:
            r2.append(r0)
            goto L53
        La0:
            r2.append(r0)
            goto L44
        La4:
            r2.append(r0)
            goto L35
        La8:
            if (r1 != 0) goto L38
            goto L35
        Lab:
            r2.append(r0)
            goto L1b
        Lb0:
            r1 = 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hg.toString():java.lang.String");
    }

    public void a(boolean z) {
        this.f837a.set(0, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hg)) {
            return false;
        }
        return m1642a((hg) obj);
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
    public boolean m1642a(com.xiaomi.push.hg r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            boolean r1 = r6.m1641a()
            boolean r0 = r7.m1641a()
            if (r1 != 0) goto L11
            if (r0 == 0) goto L1e
        L10:
            return r5
        L11:
            if (r0 == 0) goto L10
            java.lang.String r1 = r6.f836a
            java.lang.String r0 = r7.f836a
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
            com.xiaomi.push.gt r1 = r6.f835a
            com.xiaomi.push.gt r0 = r7.f835a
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
            java.lang.String r1 = r6.f838b
            java.lang.String r0 = r7.f838b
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
            java.lang.String r1 = r6.f839c
            java.lang.String r0 = r7.f839c
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6c
            return r5
        L6c:
            long r3 = r6.f834a
            long r1 = r7.f834a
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
            java.lang.String r1 = r6.f840d
            java.lang.String r0 = r7.f840d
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
            java.lang.String r1 = r6.f841e
            java.lang.String r0 = r7.f841e
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La9
            return r5
        La9:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hg.m1642a(com.xiaomi.push.hg):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        a();
        hzVar.a(f833a);
        if (this.f836a != null && m1641a()) {
            hzVar.a(a);
            hzVar.a(this.f836a);
            hzVar.b();
        }
        if (this.f835a != null && b()) {
            hzVar.a(b);
            this.f835a.b(hzVar);
            hzVar.b();
        }
        if (this.f838b != null) {
            hzVar.a(c);
            hzVar.a(this.f838b);
            hzVar.b();
        }
        if (this.f839c != null) {
            hzVar.a(d);
            hzVar.a(this.f839c);
            hzVar.b();
        }
        hzVar.a(e);
        hzVar.a(this.f834a);
        hzVar.b();
        if (this.f840d != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f840d);
            hzVar.b();
        }
        if (this.f841e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f841e);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hg hgVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!getClass().equals(hgVar.getClass())) {
            return getClass().getName().compareTo(hgVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1641a()).compareTo(Boolean.valueOf(hgVar.m1641a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1641a() && (iA7 = hq.a(this.f836a, hgVar.f836a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hgVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA6 = hq.a(this.f835a, hgVar.f835a)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hgVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA5 = hq.a(this.f838b, hgVar.f838b)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hgVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = hq.a(this.f839c, hgVar.f839c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hgVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = hq.a(this.f834a, hgVar.f834a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hgVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = hq.a(this.f840d, hgVar.f840d)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hgVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA = hq.a(this.f841e, hgVar.f841e)) != 0) {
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
                sb.append("Required field 'errorCode' was not found in serialized data! Struct: ");
                sb.append(toString());
                throw new ia(StringBuilderCache.release(sb));
            }
            switch (hwVarMo1678a.f931a) {
                case 1:
                    if (b2 == 11) {
                        this.f836a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f835a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f838b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f839c = hzVar.mo1683a();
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
                        this.f834a = hzVar.mo1677a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f840d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 11) {
                        this.f841e = hzVar.mo1683a();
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
