package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class hm implements hp<hm, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public gt f902a;

    /* renamed from: a, reason: collision with other field name */
    public String f903a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f904a;

    /* renamed from: b, reason: collision with other field name */
    public String f905b;

    /* renamed from: c, reason: collision with other field name */
    public String f906c;

    /* renamed from: d, reason: collision with other field name */
    public String f907d;

    /* renamed from: e, reason: collision with other field name */
    public String f908e;

    /* renamed from: f, reason: collision with other field name */
    public String f909f;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f901a = new ie("XmPushActionUnSubscription");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 11, 5);
    public static final hw f = new hw("", (byte) 11, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 15, 8);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1664a() {
        if (this.f903a != null) {
            return true;
        }
        return false;
    }

    public boolean b() {
        if (this.f902a != null) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.f905b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f906c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.f907d != null) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (this.f908e != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f909f != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f904a != null) {
            return true;
        }
        return false;
    }

    public void a() throws ia {
        if (this.f905b != null) {
            if (this.f906c != null) {
                if (this.f907d != null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Required field 'topic' was not present! Struct: ");
                sb.append(toString());
                throw new ia(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Required field 'appId' was not present! Struct: ");
            sb2.append(toString());
            throw new ia(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Required field 'id' was not present! Struct: ");
        sb3.append(toString());
        throw new ia(StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r5 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "XmPushActionUnSubscription("
            r1.<init>(r0)
            boolean r0 = r5.m1664a()
            java.lang.String r2 = "null"
            if (r0 == 0) goto Ld1
            java.lang.String r0 = "debug:"
            r1.append(r0)
            java.lang.String r0 = r5.f903a
            if (r0 != 0) goto Lcc
            r1.append(r2)
        L1b:
            r4 = 0
        L1c:
            boolean r0 = r5.b()
            java.lang.String r3 = ", "
            if (r0 == 0) goto Lc8
            if (r4 != 0) goto L29
            r1.append(r3)
        L29:
            java.lang.String r0 = "target:"
            r1.append(r0)
            com.xiaomi.push.gt r0 = r5.f902a
            if (r0 != 0) goto Lc3
            r1.append(r2)
        L35:
            r1.append(r3)
        L38:
            java.lang.String r0 = "id:"
            r1.append(r0)
            java.lang.String r0 = r5.f905b
            if (r0 != 0) goto Lbf
            r1.append(r2)
        L44:
            r1.append(r3)
            java.lang.String r0 = "appId:"
            r1.append(r0)
            java.lang.String r0 = r5.f906c
            if (r0 != 0) goto Lbb
            r1.append(r2)
        L53:
            r1.append(r3)
            java.lang.String r0 = "topic:"
            r1.append(r0)
            java.lang.String r0 = r5.f907d
            if (r0 != 0) goto Lb7
            r1.append(r2)
        L62:
            boolean r0 = r5.f()
            if (r0 == 0) goto L77
            r1.append(r3)
            java.lang.String r0 = "packageName:"
            r1.append(r0)
            java.lang.String r0 = r5.f908e
            if (r0 != 0) goto Lb3
            r1.append(r2)
        L77:
            boolean r0 = r5.g()
            if (r0 == 0) goto L8c
            r1.append(r3)
            java.lang.String r0 = "category:"
            r1.append(r0)
            java.lang.String r0 = r5.f909f
            if (r0 != 0) goto Laf
            r1.append(r2)
        L8c:
            boolean r0 = r5.h()
            if (r0 == 0) goto La1
            r1.append(r3)
            java.lang.String r0 = "aliases:"
            r1.append(r0)
            java.util.List<java.lang.String> r0 = r5.f904a
            if (r0 != 0) goto Lab
            r1.append(r2)
        La1:
            java.lang.String r0 = ")"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        Lab:
            r1.append(r0)
            goto La1
        Laf:
            r1.append(r0)
            goto L8c
        Lb3:
            r1.append(r0)
            goto L77
        Lb7:
            r1.append(r0)
            goto L62
        Lbb:
            r1.append(r0)
            goto L53
        Lbf:
            r1.append(r0)
            goto L44
        Lc3:
            r1.append(r0)
            goto L35
        Lc8:
            if (r4 != 0) goto L38
            goto L35
        Lcc:
            r1.append(r0)
            goto L1b
        Ld1:
            r4 = 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hm.toString():java.lang.String");
    }

    public hm a(String str) {
        this.f905b = str;
        return this;
    }

    public hm b(String str) {
        this.f906c = str;
        return this;
    }

    public hm c(String str) {
        this.f907d = str;
        return this;
    }

    public hm d(String str) {
        this.f908e = str;
        return this;
    }

    public hm e(String str) {
        this.f909f = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hm)) {
            return false;
        }
        return m1665a((hm) obj);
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
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1665a(com.xiaomi.push.hm r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 != 0) goto L4
            return r2
        L4:
            boolean r1 = r3.m1664a()
            boolean r0 = r4.m1664a()
            if (r1 != 0) goto L11
            if (r0 == 0) goto L1e
        L10:
            return r2
        L11:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f903a
            java.lang.String r0 = r4.f903a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1e
            return r2
        L1e:
            boolean r1 = r3.b()
            boolean r0 = r4.b()
            if (r1 != 0) goto L2b
            if (r0 == 0) goto L38
            return r2
        L2b:
            if (r0 == 0) goto L10
            com.xiaomi.push.gt r1 = r3.f902a
            com.xiaomi.push.gt r0 = r4.f902a
            boolean r0 = r1.m1582a(r0)
            if (r0 != 0) goto L38
            return r2
        L38:
            boolean r1 = r3.c()
            boolean r0 = r4.c()
            if (r1 != 0) goto L45
            if (r0 == 0) goto L52
            return r2
        L45:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f905b
            java.lang.String r0 = r4.f905b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L52
            return r2
        L52:
            boolean r1 = r3.d()
            boolean r0 = r4.d()
            if (r1 != 0) goto L5f
            if (r0 == 0) goto L6c
            return r2
        L5f:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f906c
            java.lang.String r0 = r4.f906c
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6c
            return r2
        L6c:
            boolean r1 = r3.e()
            boolean r0 = r4.e()
            if (r1 != 0) goto L79
            if (r0 == 0) goto L86
            return r2
        L79:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f907d
            java.lang.String r0 = r4.f907d
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L86
            return r2
        L86:
            boolean r1 = r3.f()
            boolean r0 = r4.f()
            if (r1 != 0) goto L93
            if (r0 == 0) goto La0
            return r2
        L93:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f908e
            java.lang.String r0 = r4.f908e
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La0
            return r2
        La0:
            boolean r1 = r3.g()
            boolean r0 = r4.g()
            if (r1 != 0) goto Lad
            if (r0 == 0) goto Lba
            return r2
        Lad:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f909f
            java.lang.String r0 = r4.f909f
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lba
            return r2
        Lba:
            boolean r1 = r3.h()
            boolean r0 = r4.h()
            if (r1 != 0) goto Lc7
            if (r0 == 0) goto Ld4
            return r2
        Lc7:
            if (r0 == 0) goto L10
            java.util.List<java.lang.String> r1 = r3.f904a
            java.util.List<java.lang.String> r0 = r4.f904a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Ld4
            return r2
        Ld4:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hm.m1665a(com.xiaomi.push.hm):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        a();
        hzVar.a(f901a);
        if (this.f903a != null && m1664a()) {
            hzVar.a(a);
            hzVar.a(this.f903a);
            hzVar.b();
        }
        if (this.f902a != null && b()) {
            hzVar.a(b);
            this.f902a.b(hzVar);
            hzVar.b();
        }
        if (this.f905b != null) {
            hzVar.a(c);
            hzVar.a(this.f905b);
            hzVar.b();
        }
        if (this.f906c != null) {
            hzVar.a(d);
            hzVar.a(this.f906c);
            hzVar.b();
        }
        if (this.f907d != null) {
            hzVar.a(e);
            hzVar.a(this.f907d);
            hzVar.b();
        }
        if (this.f908e != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f908e);
            hzVar.b();
        }
        if (this.f909f != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f909f);
            hzVar.b();
        }
        if (this.f904a != null && h()) {
            hzVar.a(h);
            hzVar.a(new hx((byte) 11, this.f904a.size()));
            Iterator<String> it = this.f904a.iterator();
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
    public int compareTo(hm hmVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(hmVar.getClass())) {
            return getClass().getName().compareTo(hmVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1664a()).compareTo(Boolean.valueOf(hmVar.m1664a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1664a() && (iA8 = hq.a(this.f903a, hmVar.f903a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hmVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA7 = hq.a(this.f902a, hmVar.f902a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hmVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA6 = hq.a(this.f905b, hmVar.f905b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hmVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA5 = hq.a(this.f906c, hmVar.f906c)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hmVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA4 = hq.a(this.f907d, hmVar.f907d)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hmVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA3 = hq.a(this.f908e, hmVar.f908e)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hmVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA2 = hq.a(this.f909f, hmVar.f909f)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hmVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA = hq.a(this.f904a, hmVar.f904a)) != 0) {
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
                a();
                return;
            }
            switch (hwVarMo1678a.f931a) {
                case 1:
                    if (b2 == 11) {
                        this.f903a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f902a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f905b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f906c = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 5:
                    if (b2 == 11) {
                        this.f907d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 6:
                    if (b2 == 11) {
                        this.f908e = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f909f = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 15) {
                        hx hxVarMo1679a = hzVar.mo1679a();
                        this.f904a = new ArrayList(hxVarMo1679a.f932a);
                        for (int i = 0; i < hxVarMo1679a.f932a; i++) {
                            this.f904a.add(hzVar.mo1683a());
                        }
                        hzVar.i();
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
