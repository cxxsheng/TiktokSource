package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class ei implements hp<ei, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public byte f462a;

    /* renamed from: a, reason: collision with other field name */
    public int f463a;

    /* renamed from: a, reason: collision with other field name */
    public String f464a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f465a = new BitSet(6);

    /* renamed from: b, reason: collision with other field name */
    public int f466b;

    /* renamed from: b, reason: collision with other field name */
    public String f467b;

    /* renamed from: c, reason: collision with other field name */
    public int f468c;

    /* renamed from: c, reason: collision with other field name */
    public String f469c;

    /* renamed from: d, reason: collision with other field name */
    public int f470d;

    /* renamed from: d, reason: collision with other field name */
    public String f471d;

    /* renamed from: e, reason: collision with other field name */
    public int f472e;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f461a = new ie("StatsEvent");
    public static final hw a = new hw("", (byte) 3, 1);
    public static final hw b = new hw("", (byte) 8, 2);
    public static final hw c = new hw("", (byte) 8, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 11, 5);
    public static final hw f = new hw("", (byte) 8, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 11, 8);
    public static final hw i = new hw("", (byte) 8, 9);
    public static final hw j = new hw("", (byte) 8, 10);

    public int hashCode() {
        return 0;
    }

    public boolean g() {
        if (this.f469c != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f471d != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        return this.f465a.get(4);
    }

    public boolean j() {
        return this.f465a.get(5);
    }

    public boolean e() {
        if (this.f467b != null) {
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.f465a.get(3);
    }

    public boolean b() {
        return this.f465a.get(1);
    }

    public boolean c() {
        return this.f465a.get(2);
    }

    public boolean d() {
        if (this.f464a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1449a() {
        return this.f465a.get(0);
    }

    public void a() throws ia {
        if (this.f464a != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'connpt' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(chid:");
        sb.append((int) this.f462a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f463a);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f466b);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f464a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f467b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f468c);
        }
        if (g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f469c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f471d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f470d);
        }
        if (j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f472e);
        }
        sb.append(")");
        return sb.toString();
    }

    public ei a(String str) {
        this.f464a = str;
        return this;
    }

    public ei b(String str) {
        this.f467b = str;
        return this;
    }

    public ei c(String str) {
        this.f469c = str;
        return this;
    }

    public ei d(String str) {
        this.f471d = str;
        return this;
    }

    public ei a(byte b2) {
        this.f462a = b2;
        a(true);
        return this;
    }

    public ei b(int i2) {
        this.f466b = i2;
        c(true);
        return this;
    }

    public ei c(int i2) {
        this.f468c = i2;
        d(true);
        return this;
    }

    public ei d(int i2) {
        this.f470d = i2;
        e(true);
        return this;
    }

    public void e(boolean z) {
        this.f465a.set(4, z);
    }

    public void f(boolean z) {
        this.f465a.set(5, z);
    }

    public ei a(int i2) {
        this.f463a = i2;
        b(true);
        return this;
    }

    public void b(boolean z) {
        this.f465a.set(1, z);
    }

    public void c(boolean z) {
        this.f465a.set(2, z);
    }

    public void d(boolean z) {
        this.f465a.set(3, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ei)) {
            return false;
        }
        return m1450a((ei) obj);
    }

    public void a(boolean z) {
        this.f465a.set(0, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1450a(com.xiaomi.push.ei r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 != 0) goto L4
            return r2
        L4:
            byte r1 = r3.f462a
            byte r0 = r4.f462a
            if (r1 == r0) goto Lb
            return r2
        Lb:
            int r1 = r3.f463a
            int r0 = r4.f463a
            if (r1 == r0) goto L12
            return r2
        L12:
            int r1 = r3.f466b
            int r0 = r4.f466b
            if (r1 == r0) goto L19
            return r2
        L19:
            boolean r1 = r3.d()
            boolean r0 = r4.d()
            if (r1 != 0) goto L26
            if (r0 == 0) goto L33
        L25:
            return r2
        L26:
            if (r0 == 0) goto L25
            java.lang.String r1 = r3.f464a
            java.lang.String r0 = r4.f464a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L33
            return r2
        L33:
            boolean r1 = r3.e()
            boolean r0 = r4.e()
            if (r1 != 0) goto L40
            if (r0 == 0) goto L4d
            return r2
        L40:
            if (r0 == 0) goto L25
            java.lang.String r1 = r3.f467b
            java.lang.String r0 = r4.f467b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4d
            return r2
        L4d:
            boolean r1 = r3.f()
            boolean r0 = r4.f()
            if (r1 != 0) goto L5a
            if (r0 == 0) goto L63
            return r2
        L5a:
            if (r0 == 0) goto L25
            int r1 = r3.f468c
            int r0 = r4.f468c
            if (r1 == r0) goto L63
            return r2
        L63:
            boolean r1 = r3.g()
            boolean r0 = r4.g()
            if (r1 != 0) goto L70
            if (r0 == 0) goto L7d
            return r2
        L70:
            if (r0 == 0) goto L25
            java.lang.String r1 = r3.f469c
            java.lang.String r0 = r4.f469c
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7d
            return r2
        L7d:
            boolean r1 = r3.h()
            boolean r0 = r4.h()
            if (r1 != 0) goto L8a
            if (r0 == 0) goto L97
            return r2
        L8a:
            if (r0 == 0) goto L25
            java.lang.String r1 = r3.f471d
            java.lang.String r0 = r4.f471d
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L97
            return r2
        L97:
            boolean r1 = r3.i()
            boolean r0 = r4.i()
            if (r1 != 0) goto La4
            if (r0 == 0) goto Lad
            return r2
        La4:
            if (r0 == 0) goto L25
            int r1 = r3.f470d
            int r0 = r4.f470d
            if (r1 == r0) goto Lad
            return r2
        Lad:
            boolean r1 = r3.j()
            boolean r0 = r4.j()
            if (r1 != 0) goto Lba
            if (r0 == 0) goto Lc3
            return r2
        Lba:
            if (r0 == 0) goto L25
            int r1 = r3.f472e
            int r0 = r4.f472e
            if (r1 == r0) goto Lc3
            return r2
        Lc3:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ei.m1450a(com.xiaomi.push.ei):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        a();
        hzVar.a(f461a);
        hzVar.a(a);
        hzVar.a(this.f462a);
        hzVar.b();
        hzVar.a(b);
        hzVar.mo1687a(this.f463a);
        hzVar.b();
        hzVar.a(c);
        hzVar.mo1687a(this.f466b);
        hzVar.b();
        if (this.f464a != null) {
            hzVar.a(d);
            hzVar.a(this.f464a);
            hzVar.b();
        }
        if (this.f467b != null && e()) {
            hzVar.a(e);
            hzVar.a(this.f467b);
            hzVar.b();
        }
        if (f()) {
            hzVar.a(f);
            hzVar.mo1687a(this.f468c);
            hzVar.b();
        }
        if (this.f469c != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f469c);
            hzVar.b();
        }
        if (this.f471d != null && h()) {
            hzVar.a(h);
            hzVar.a(this.f471d);
            hzVar.b();
        }
        if (i()) {
            hzVar.a(i);
            hzVar.mo1687a(this.f470d);
            hzVar.b();
        }
        if (j()) {
            hzVar.a(j);
            hzVar.mo1687a(this.f472e);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ei eiVar) {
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
        if (!getClass().equals(eiVar.getClass())) {
            return getClass().getName().compareTo(eiVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1449a()).compareTo(Boolean.valueOf(eiVar.m1449a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1449a() && (iA10 = hq.a(this.f462a, eiVar.f462a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(eiVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = hq.a(this.f463a, eiVar.f463a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(eiVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = hq.a(this.f466b, eiVar.f466b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(eiVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = hq.a(this.f464a, eiVar.f464a)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(eiVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = hq.a(this.f467b, eiVar.f467b)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(eiVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = hq.a(this.f468c, eiVar.f468c)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(eiVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = hq.a(this.f469c, eiVar.f469c)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(eiVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = hq.a(this.f471d, eiVar.f471d)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(eiVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = hq.a(this.f470d, eiVar.f470d)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(eiVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA = hq.a(this.f472e, eiVar.f472e)) != 0) {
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
                if (m1449a()) {
                    if (b()) {
                        if (c()) {
                            a();
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Required field 'value' was not found in serialized data! Struct: ");
                        sb.append(toString());
                        throw new ia(StringBuilderCache.release(sb));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Required field 'type' was not found in serialized data! Struct: ");
                    sb2.append(toString());
                    throw new ia(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Required field 'chid' was not found in serialized data! Struct: ");
                sb3.append(toString());
                throw new ia(StringBuilderCache.release(sb3));
            }
            switch (hwVarMo1678a.f931a) {
                case 1:
                    if (b2 == 3) {
                        this.f462a = hzVar.a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 8) {
                        this.f463a = hzVar.mo1676a();
                        b(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 8) {
                        this.f466b = hzVar.mo1676a();
                        c(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f464a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 5:
                    if (b2 == 11) {
                        this.f467b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 6:
                    if (b2 == 8) {
                        this.f468c = hzVar.mo1676a();
                        d(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f469c = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 11) {
                        this.f471d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 9:
                    if (b2 == 8) {
                        this.f470d = hzVar.mo1676a();
                        e(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 10:
                    if (b2 == 8) {
                        this.f472e = hzVar.mo1676a();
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
