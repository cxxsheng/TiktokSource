package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class ha implements hp<ha, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public ge f750a;

    /* renamed from: a, reason: collision with other field name */
    public gr f751a;

    /* renamed from: a, reason: collision with other field name */
    public gt f752a;

    /* renamed from: a, reason: collision with other field name */
    public String f753a;

    /* renamed from: a, reason: collision with other field name */
    public ByteBuffer f754a;

    /* renamed from: b, reason: collision with other field name */
    public String f757b;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f749a = new ie("XmPushActionContainer");
    public static final hw a = new hw("", (byte) 8, 1);
    public static final hw b = new hw("", (byte) 2, 2);
    public static final hw c = new hw("", (byte) 2, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 11, 5);
    public static final hw f = new hw("", (byte) 11, 6);
    public static final hw g = new hw("", (byte) 12, 7);
    public static final hw h = new hw("", (byte) 12, 8);

    /* renamed from: a, reason: collision with other field name */
    public BitSet f755a = new BitSet(2);

    /* renamed from: a, reason: collision with other field name */
    public boolean f756a = true;

    /* renamed from: b, reason: collision with other field name */
    public boolean f758b = true;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public gr m1604a() {
        return this.f751a;
    }

    public String b() {
        return this.f757b;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1608a() {
        return this.f750a != null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1607a(boolean z) {
        this.f755a.set(0, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1609a(com.xiaomi.push.ha r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 != 0) goto L4
            return r2
        L4:
            boolean r1 = r3.m1608a()
            boolean r0 = r4.m1608a()
            if (r1 != 0) goto L11
            if (r0 == 0) goto L1e
        L10:
            return r2
        L11:
            if (r0 == 0) goto L10
            com.xiaomi.push.ge r1 = r3.f750a
            com.xiaomi.push.ge r0 = r4.f750a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1e
            return r2
        L1e:
            boolean r1 = r3.f756a
            boolean r0 = r4.f756a
            if (r1 == r0) goto L25
            return r2
        L25:
            boolean r1 = r3.f758b
            boolean r0 = r4.f758b
            if (r1 == r0) goto L2c
            return r2
        L2c:
            boolean r1 = r3.e()
            boolean r0 = r4.e()
            if (r1 != 0) goto L39
            if (r0 == 0) goto L46
            return r2
        L39:
            if (r0 == 0) goto L10
            java.nio.ByteBuffer r1 = r3.f754a
            java.nio.ByteBuffer r0 = r4.f754a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L46
            return r2
        L46:
            boolean r1 = r3.f()
            boolean r0 = r4.f()
            if (r1 != 0) goto L53
            if (r0 == 0) goto L60
            return r2
        L53:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f753a
            java.lang.String r0 = r4.f753a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L60
            return r2
        L60:
            boolean r1 = r3.g()
            boolean r0 = r4.g()
            if (r1 != 0) goto L6d
            if (r0 == 0) goto L7a
            return r2
        L6d:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f757b
            java.lang.String r0 = r4.f757b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7a
            return r2
        L7a:
            boolean r1 = r3.h()
            boolean r0 = r4.h()
            if (r1 != 0) goto L87
            if (r0 == 0) goto L94
            return r2
        L87:
            if (r0 == 0) goto L10
            com.xiaomi.push.gt r1 = r3.f752a
            com.xiaomi.push.gt r0 = r4.f752a
            boolean r0 = r1.m1582a(r0)
            if (r0 != 0) goto L94
            return r2
        L94:
            boolean r1 = r3.i()
            boolean r0 = r4.i()
            if (r1 != 0) goto La1
            if (r0 == 0) goto Lae
            return r2
        La1:
            if (r0 == 0) goto L10
            com.xiaomi.push.gr r1 = r3.f751a
            com.xiaomi.push.gr r0 = r4.f751a
            boolean r0 = r1.m1574a(r0)
            if (r0 != 0) goto Lae
            return r2
        Lae:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ha.m1609a(com.xiaomi.push.ha):boolean");
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ha haVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(haVar.getClass())) {
            return getClass().getName().compareTo(haVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1608a()).compareTo(Boolean.valueOf(haVar.m1608a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1608a() && (iA8 = hq.a(this.f750a, haVar.f750a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(haVar.c()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (c() && (iA7 = hq.a(this.f756a, haVar.f756a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(haVar.d()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (d() && (iA6 = hq.a(this.f758b, haVar.f758b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(haVar.e()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (e() && (iA5 = hq.a(this.f754a, haVar.f754a)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(haVar.f()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (f() && (iA4 = hq.a(this.f753a, haVar.f753a)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(haVar.g()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (g() && (iA3 = hq.a(this.f757b, haVar.f757b)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(haVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (h() && (iA2 = hq.a(this.f752a, haVar.f752a)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(haVar.i()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!i() || (iA = hq.a(this.f751a, haVar.f751a)) == 0) {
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
                switch (hwVarMo1678a.f931a) {
                    case 1:
                        if (b2 == 8) {
                            this.f750a = ge.a(hzVar.mo1676a());
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 2:
                        if (b2 == 2) {
                            this.f756a = hzVar.mo1688a();
                            m1607a(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 3:
                        if (b2 == 2) {
                            this.f758b = hzVar.mo1688a();
                            m1611b(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 4:
                        if (b2 == 11) {
                            this.f754a = hzVar.mo1684a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 5:
                        if (b2 == 11) {
                            this.f753a = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 6:
                        if (b2 == 11) {
                            this.f757b = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 7:
                        if (b2 == 12) {
                            gt gtVar = new gt();
                            this.f752a = gtVar;
                            gtVar.a(hzVar);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 8:
                        if (b2 == 12) {
                            gr grVar = new gr();
                            this.f751a = grVar;
                            grVar.a(hzVar);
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
                if (!c()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Required field 'encryptAction' was not found in serialized data! Struct: ");
                    sb.append(toString());
                    throw new ia(StringBuilderCache.release(sb));
                }
                if (!d()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Required field 'isRequest' was not found in serialized data! Struct: ");
                    sb2.append(toString());
                    throw new ia(StringBuilderCache.release(sb2));
                }
                m1606a();
                return;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1606a() throws ia {
        if (this.f750a == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Required field 'action' was not present! Struct: ");
            sb.append(toString());
            throw new ia(StringBuilderCache.release(sb));
        }
        if (this.f754a == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Required field 'pushAction' was not present! Struct: ");
            sb2.append(toString());
            throw new ia(StringBuilderCache.release(sb2));
        }
        if (this.f752a != null) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Required field 'target' was not present! Struct: ");
        sb3.append(toString());
        throw new ia(StringBuilderCache.release(sb3));
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1605a() {
        return this.f753a;
    }

    public boolean c() {
        return this.f755a.get(0);
    }

    public boolean d() {
        return this.f755a.get(1);
    }

    public boolean e() {
        if (this.f754a != null) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (this.f753a != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f757b != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f752a != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f751a != null) {
            return true;
        }
        return false;
    }

    public ge a() {
        return this.f750a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1612b() {
        return this.f756a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(action:");
        ge geVar = this.f750a;
        if (geVar == null) {
            sb.append("null");
        } else {
            sb.append(geVar);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f756a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f758b);
        if (f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f753a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f757b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("target:");
        gt gtVar = this.f752a;
        if (gtVar == null) {
            sb.append("null");
        } else {
            sb.append(gtVar);
        }
        if (i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            gr grVar = this.f751a;
            if (grVar == null) {
                sb.append("null");
            } else {
                sb.append(grVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m1610a() {
        a(hq.a(this.f754a));
        return this.f754a.array();
    }

    public ha b(String str) {
        this.f757b = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ha)) {
            return false;
        }
        return m1609a((ha) obj);
    }

    public ha a(ByteBuffer byteBuffer) {
        this.f754a = byteBuffer;
        return this;
    }

    public ha b(boolean z) {
        this.f758b = z;
        m1611b(true);
        return this;
    }

    public ha a(gt gtVar) {
        this.f752a = gtVar;
        return this;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1611b(boolean z) {
        this.f755a.set(1, z);
    }

    public ha a(String str) {
        this.f753a = str;
        return this;
    }

    public ha a(ge geVar) {
        this.f750a = geVar;
        return this;
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1606a();
        hzVar.a(f749a);
        if (this.f750a != null) {
            hzVar.a(a);
            hzVar.mo1687a(this.f750a.a());
            hzVar.b();
        }
        hzVar.a(b);
        hzVar.a(this.f756a);
        hzVar.b();
        hzVar.a(c);
        hzVar.a(this.f758b);
        hzVar.b();
        if (this.f754a != null) {
            hzVar.a(d);
            hzVar.a(this.f754a);
            hzVar.b();
        }
        if (this.f753a != null && f()) {
            hzVar.a(e);
            hzVar.a(this.f753a);
            hzVar.b();
        }
        if (this.f757b != null && g()) {
            hzVar.a(f);
            hzVar.a(this.f757b);
            hzVar.b();
        }
        if (this.f752a != null) {
            hzVar.a(g);
            this.f752a.b(hzVar);
            hzVar.b();
        }
        if (this.f751a != null && i()) {
            hzVar.a(h);
            this.f751a.b(hzVar);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    public ha a(gr grVar) {
        this.f751a = grVar;
        return this;
    }

    public ha a(boolean z) {
        this.f756a = z;
        m1607a(true);
        return this;
    }
}
