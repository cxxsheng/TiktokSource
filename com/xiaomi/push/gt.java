package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class gt implements hp<gt, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public String f679a;

    /* renamed from: d, reason: collision with other field name */
    public String f684d;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f677a = new ie("Target");
    public static final hw a = new hw("", (byte) 10, 1);
    public static final hw b = new hw("", (byte) 11, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 2, 5);
    public static final hw f = new hw("", (byte) 11, 7);

    /* renamed from: a, reason: collision with other field name */
    public BitSet f680a = new BitSet(2);

    /* renamed from: a, reason: collision with other field name */
    public long f678a = 5;

    /* renamed from: b, reason: collision with other field name */
    public String f682b = "xiaomi.com";

    /* renamed from: c, reason: collision with other field name */
    public String f683c = "";

    /* renamed from: a, reason: collision with other field name */
    public boolean f681a = false;

    public int hashCode() {
        return 0;
    }

    public boolean c() {
        if (this.f682b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f683c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        return this.f680a.get(1);
    }

    public boolean f() {
        if (this.f684d != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1581a() {
        return this.f680a.get(0);
    }

    public boolean b() {
        if (this.f679a != null) {
            return true;
        }
        return false;
    }

    public void a() throws ia {
        if (this.f679a != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'userId' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(channelId:");
        sb.append(this.f678a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f679a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f682b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f683c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f681a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f684d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void a(boolean z) {
        this.f680a.set(0, z);
    }

    public void b(boolean z) {
        this.f680a.set(1, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gt)) {
            return false;
        }
        return m1582a((gt) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1582a(com.xiaomi.push.gt r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            long r3 = r6.f678a
            long r1 = r7.f678a
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Ld
            return r5
        Ld:
            boolean r1 = r6.b()
            boolean r0 = r7.b()
            if (r1 != 0) goto L1a
            if (r0 == 0) goto L27
        L19:
            return r5
        L1a:
            if (r0 == 0) goto L19
            java.lang.String r1 = r6.f679a
            java.lang.String r0 = r7.f679a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L27
            return r5
        L27:
            boolean r1 = r6.c()
            boolean r0 = r7.c()
            if (r1 != 0) goto L34
            if (r0 == 0) goto L41
            return r5
        L34:
            if (r0 == 0) goto L19
            java.lang.String r1 = r6.f682b
            java.lang.String r0 = r7.f682b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L41
            return r5
        L41:
            boolean r1 = r6.d()
            boolean r0 = r7.d()
            if (r1 != 0) goto L4e
            if (r0 == 0) goto L5b
            return r5
        L4e:
            if (r0 == 0) goto L19
            java.lang.String r1 = r6.f683c
            java.lang.String r0 = r7.f683c
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L5b
            return r5
        L5b:
            boolean r1 = r6.e()
            boolean r0 = r7.e()
            if (r1 != 0) goto L68
            if (r0 == 0) goto L71
            return r5
        L68:
            if (r0 == 0) goto L19
            boolean r1 = r6.f681a
            boolean r0 = r7.f681a
            if (r1 == r0) goto L71
            return r5
        L71:
            boolean r1 = r6.f()
            boolean r0 = r7.f()
            if (r1 != 0) goto L7e
            if (r0 == 0) goto L8b
            return r5
        L7e:
            if (r0 == 0) goto L19
            java.lang.String r1 = r6.f684d
            java.lang.String r0 = r7.f684d
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            return r5
        L8b:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gt.m1582a(com.xiaomi.push.gt):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) {
        a();
        hzVar.a(f677a);
        hzVar.a(a);
        hzVar.a(this.f678a);
        hzVar.b();
        if (this.f679a != null) {
            hzVar.a(b);
            hzVar.a(this.f679a);
            hzVar.b();
        }
        if (this.f682b != null && c()) {
            hzVar.a(c);
            hzVar.a(this.f682b);
            hzVar.b();
        }
        if (this.f683c != null && d()) {
            hzVar.a(d);
            hzVar.a(this.f683c);
            hzVar.b();
        }
        if (e()) {
            hzVar.a(e);
            hzVar.a(this.f681a);
            hzVar.b();
        }
        if (this.f684d != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f684d);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gt gtVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        if (!getClass().equals(gtVar.getClass())) {
            return getClass().getName().compareTo(gtVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1581a()).compareTo(Boolean.valueOf(gtVar.m1581a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1581a() && (iA6 = hq.a(this.f678a, gtVar.f678a)) != 0) {
            return iA6;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gtVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA5 = hq.a(this.f679a, gtVar.f679a)) != 0) {
            return iA5;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gtVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA4 = hq.a(this.f682b, gtVar.f682b)) != 0) {
            return iA4;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gtVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA3 = hq.a(this.f683c, gtVar.f683c)) != 0) {
            return iA3;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gtVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA2 = hq.a(this.f681a, gtVar.f681a)) != 0) {
            return iA2;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gtVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA = hq.a(this.f684d, gtVar.f684d)) != 0) {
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
                break;
            }
            short s = hwVarMo1678a.f931a;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s != 5) {
                                if (s != 7) {
                                    ic.a(hzVar, b2);
                                } else if (b2 == 11) {
                                    this.f684d = hzVar.mo1683a();
                                } else {
                                    ic.a(hzVar, b2);
                                }
                            } else if (b2 == 2) {
                                this.f681a = hzVar.mo1688a();
                                b(true);
                            } else {
                                ic.a(hzVar, b2);
                            }
                        } else if (b2 == 11) {
                            this.f683c = hzVar.mo1683a();
                        } else {
                            ic.a(hzVar, b2);
                        }
                    } else if (b2 == 11) {
                        this.f682b = hzVar.mo1683a();
                    } else {
                        ic.a(hzVar, b2);
                    }
                } else if (b2 == 11) {
                    this.f679a = hzVar.mo1683a();
                } else {
                    ic.a(hzVar, b2);
                }
            } else if (b2 == 10) {
                this.f678a = hzVar.mo1677a();
                a(true);
            } else {
                ic.a(hzVar, b2);
            }
            hzVar.g();
        }
        hzVar.f();
        if (m1581a()) {
            a();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'channelId' was not found in serialized data! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }
}
