package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class gq implements hp<gq, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f641a;

    /* renamed from: a, reason: collision with other field name */
    public gr f642a;

    /* renamed from: a, reason: collision with other field name */
    public gt f643a;

    /* renamed from: a, reason: collision with other field name */
    public String f644a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f645a = new BitSet(4);

    /* renamed from: a, reason: collision with other field name */
    public boolean f646a = false;

    /* renamed from: b, reason: collision with other field name */
    public long f647b;

    /* renamed from: b, reason: collision with other field name */
    public String f648b;

    /* renamed from: c, reason: collision with other field name */
    public long f649c;

    /* renamed from: c, reason: collision with other field name */
    public String f650c;

    /* renamed from: d, reason: collision with other field name */
    public String f651d;

    /* renamed from: e, reason: collision with other field name */
    public String f652e;

    /* renamed from: f, reason: collision with other field name */
    public String f653f;

    /* renamed from: g, reason: collision with other field name */
    public String f654g;

    /* renamed from: h, reason: collision with other field name */
    public String f655h;

    /* renamed from: i, reason: collision with other field name */
    public String f656i;

    /* renamed from: j, reason: collision with other field name */
    public String f657j;

    /* renamed from: k, reason: collision with other field name */
    public String f658k;

    /* renamed from: l, reason: collision with other field name */
    public String f659l;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f640a = new ie("PushMessage");
    public static final hw a = new hw("", (byte) 12, 1);
    public static final hw b = new hw("", (byte) 11, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 10, 5);
    public static final hw f = new hw("", (byte) 10, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 11, 8);
    public static final hw i = new hw("", (byte) 11, 9);
    public static final hw j = new hw("", (byte) 11, 10);
    public static final hw k = new hw("", (byte) 11, 11);
    public static final hw l = new hw("", (byte) 12, 12);

    /* renamed from: m, reason: collision with root package name */
    public static final hw f14241m = new hw("", (byte) 11, 13);
    public static final hw n = new hw("", (byte) 2, 14);
    public static final hw o = new hw("", (byte) 11, 15);
    public static final hw p = new hw("", (byte) 10, 16);
    public static final hw q = new hw("", (byte) 11, 20);
    public static final hw r = new hw("", (byte) 11, 21);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1562a() {
        return this.f644a;
    }

    public String b() {
        return this.f648b;
    }

    public String c() {
        return this.f650c;
    }

    public long a() {
        return this.f641a;
    }

    public boolean e() {
        return this.f645a.get(0);
    }

    public boolean f() {
        return this.f645a.get(1);
    }

    public boolean g() {
        if (this.f651d != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f652e != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f653f != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (this.f654g != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.f655h != null) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.f642a != null) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.f656i != null) {
            return true;
        }
        return false;
    }

    public boolean n() {
        return this.f645a.get(2);
    }

    public boolean o() {
        if (this.f657j != null) {
            return true;
        }
        return false;
    }

    public boolean p() {
        return this.f645a.get(3);
    }

    public boolean q() {
        if (this.f658k != null) {
            return true;
        }
        return false;
    }

    public boolean r() {
        if (this.f659l != null) {
            return true;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1566b() {
        if (this.f644a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1567c() {
        if (this.f648b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f650c != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1564a() {
        if (this.f643a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1563a() throws ia {
        if (this.f644a != null) {
            if (this.f648b != null) {
                if (this.f650c != null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Required field 'payload' was not present! Struct: ");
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

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m1564a()) {
            sb.append("to:");
            gt gtVar = this.f643a;
            if (gtVar == null) {
                sb.append("null");
            } else {
                sb.append(gtVar);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f644a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f648b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f650c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f641a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f647b);
        }
        if (g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f651d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f652e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f653f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f654g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f655h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            gr grVar = this.f642a;
            if (grVar == null) {
                sb.append("null");
            } else {
                sb.append(grVar);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f656i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f646a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f657j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f649c);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f658k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f659l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void b(boolean z) {
        this.f645a.set(1, z);
    }

    public void c(boolean z) {
        this.f645a.set(2, z);
    }

    public void d(boolean z) {
        this.f645a.set(3, z);
    }

    public void a(boolean z) {
        this.f645a.set(0, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gq)) {
            return false;
        }
        return m1565a((gq) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c1  */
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
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012b  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1565a(com.xiaomi.push.gq r7) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gq.m1565a(com.xiaomi.push.gq):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1563a();
        hzVar.a(f640a);
        if (this.f643a != null && m1564a()) {
            hzVar.a(a);
            this.f643a.b(hzVar);
            hzVar.b();
        }
        if (this.f644a != null) {
            hzVar.a(b);
            hzVar.a(this.f644a);
            hzVar.b();
        }
        if (this.f648b != null) {
            hzVar.a(c);
            hzVar.a(this.f648b);
            hzVar.b();
        }
        if (this.f650c != null) {
            hzVar.a(d);
            hzVar.a(this.f650c);
            hzVar.b();
        }
        if (e()) {
            hzVar.a(e);
            hzVar.a(this.f641a);
            hzVar.b();
        }
        if (f()) {
            hzVar.a(f);
            hzVar.a(this.f647b);
            hzVar.b();
        }
        if (this.f651d != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f651d);
            hzVar.b();
        }
        if (this.f652e != null && h()) {
            hzVar.a(h);
            hzVar.a(this.f652e);
            hzVar.b();
        }
        if (this.f653f != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f653f);
            hzVar.b();
        }
        if (this.f654g != null && j()) {
            hzVar.a(j);
            hzVar.a(this.f654g);
            hzVar.b();
        }
        if (this.f655h != null && k()) {
            hzVar.a(k);
            hzVar.a(this.f655h);
            hzVar.b();
        }
        if (this.f642a != null && l()) {
            hzVar.a(l);
            this.f642a.b(hzVar);
            hzVar.b();
        }
        if (this.f656i != null && m()) {
            hzVar.a(f14241m);
            hzVar.a(this.f656i);
            hzVar.b();
        }
        if (n()) {
            hzVar.a(n);
            hzVar.a(this.f646a);
            hzVar.b();
        }
        if (this.f657j != null && o()) {
            hzVar.a(o);
            hzVar.a(this.f657j);
            hzVar.b();
        }
        if (p()) {
            hzVar.a(p);
            hzVar.a(this.f649c);
            hzVar.b();
        }
        if (this.f658k != null && q()) {
            hzVar.a(q);
            hzVar.a(this.f658k);
            hzVar.b();
        }
        if (this.f659l != null && r()) {
            hzVar.a(r);
            hzVar.a(this.f659l);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gq gqVar) {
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
        if (!getClass().equals(gqVar.getClass())) {
            return getClass().getName().compareTo(gqVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1564a()).compareTo(Boolean.valueOf(gqVar.m1564a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1564a() && (iA18 = hq.a(this.f643a, gqVar.f643a)) != 0) {
            return iA18;
        }
        int iCompareTo2 = Boolean.valueOf(m1566b()).compareTo(Boolean.valueOf(gqVar.m1566b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1566b() && (iA17 = hq.a(this.f644a, gqVar.f644a)) != 0) {
            return iA17;
        }
        int iCompareTo3 = Boolean.valueOf(m1567c()).compareTo(Boolean.valueOf(gqVar.m1567c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1567c() && (iA16 = hq.a(this.f648b, gqVar.f648b)) != 0) {
            return iA16;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gqVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA15 = hq.a(this.f650c, gqVar.f650c)) != 0) {
            return iA15;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gqVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA14 = hq.a(this.f641a, gqVar.f641a)) != 0) {
            return iA14;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gqVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA13 = hq.a(this.f647b, gqVar.f647b)) != 0) {
            return iA13;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gqVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA12 = hq.a(this.f651d, gqVar.f651d)) != 0) {
            return iA12;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gqVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA11 = hq.a(this.f652e, gqVar.f652e)) != 0) {
            return iA11;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gqVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA10 = hq.a(this.f653f, gqVar.f653f)) != 0) {
            return iA10;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gqVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA9 = hq.a(this.f654g, gqVar.f654g)) != 0) {
            return iA9;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(gqVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA8 = hq.a(this.f655h, gqVar.f655h)) != 0) {
            return iA8;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(gqVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA7 = hq.a(this.f642a, gqVar.f642a)) != 0) {
            return iA7;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(gqVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA6 = hq.a(this.f656i, gqVar.f656i)) != 0) {
            return iA6;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(gqVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA5 = hq.a(this.f646a, gqVar.f646a)) != 0) {
            return iA5;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(gqVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA4 = hq.a(this.f657j, gqVar.f657j)) != 0) {
            return iA4;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(gqVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA3 = hq.a(this.f649c, gqVar.f649c)) != 0) {
            return iA3;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(gqVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA2 = hq.a(this.f658k, gqVar.f658k)) != 0) {
            return iA2;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(gqVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA = hq.a(this.f659l, gqVar.f659l)) != 0) {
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
                m1563a();
                return;
            }
            short s = hwVarMo1678a.f931a;
            if (s != 20) {
                if (s != 21) {
                    switch (s) {
                        case 1:
                            if (b2 == 12) {
                                gt gtVar = new gt();
                                this.f643a = gtVar;
                                gtVar.a(hzVar);
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 2:
                            if (b2 == 11) {
                                this.f644a = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 3:
                            if (b2 == 11) {
                                this.f648b = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 4:
                            if (b2 == 11) {
                                this.f650c = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 5:
                            if (b2 == 10) {
                                this.f641a = hzVar.mo1677a();
                                a(true);
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 6:
                            if (b2 == 10) {
                                this.f647b = hzVar.mo1677a();
                                b(true);
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 7:
                            if (b2 == 11) {
                                this.f651d = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 8:
                            if (b2 == 11) {
                                this.f652e = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 9:
                            if (b2 == 11) {
                                this.f653f = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 10:
                            if (b2 == 11) {
                                this.f654g = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 11:
                            if (b2 == 11) {
                                this.f655h = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 12:
                            if (b2 == 12) {
                                gr grVar = new gr();
                                this.f642a = grVar;
                                grVar.a(hzVar);
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 13:
                            if (b2 == 11) {
                                this.f656i = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 14:
                            if (b2 == 2) {
                                this.f646a = hzVar.mo1688a();
                                c(true);
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 15:
                            if (b2 == 11) {
                                this.f657j = hzVar.mo1683a();
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        case 16:
                            if (b2 == 10) {
                                this.f649c = hzVar.mo1677a();
                                d(true);
                                break;
                            } else {
                                ic.a(hzVar, b2);
                                break;
                            }
                        default:
                            ic.a(hzVar, b2);
                            break;
                    }
                } else if (b2 == 11) {
                    this.f659l = hzVar.mo1683a();
                } else {
                    ic.a(hzVar, b2);
                }
            } else if (b2 == 11) {
                this.f658k = hzVar.mo1683a();
            } else {
                ic.a(hzVar, b2);
            }
            hzVar.g();
        }
    }
}
