package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class gz implements hp<gz, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f738a;

    /* renamed from: a, reason: collision with other field name */
    public gt f739a;

    /* renamed from: a, reason: collision with other field name */
    public String f740a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f742a;

    /* renamed from: b, reason: collision with other field name */
    public String f744b;

    /* renamed from: c, reason: collision with other field name */
    public String f745c;

    /* renamed from: d, reason: collision with other field name */
    public String f746d;

    /* renamed from: e, reason: collision with other field name */
    public String f747e;

    /* renamed from: f, reason: collision with other field name */
    public String f748f;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f737a = new ie("XmPushActionCommandResult");
    public static final hw a = new hw("", (byte) 12, 2);
    public static final hw b = new hw("", (byte) 11, 3);
    public static final hw c = new hw("", (byte) 11, 4);
    public static final hw d = new hw("", (byte) 11, 5);
    public static final hw e = new hw("", (byte) 10, 7);
    public static final hw f = new hw("", (byte) 11, 8);
    public static final hw g = new hw("", (byte) 11, 9);
    public static final hw h = new hw("", (byte) 15, 10);
    public static final hw i = new hw("", (byte) 11, 12);
    public static final hw j = new hw("", (byte) 2, 13);

    /* renamed from: a, reason: collision with other field name */
    public BitSet f741a = new BitSet(2);

    /* renamed from: a, reason: collision with other field name */
    public boolean f743a = true;

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public List<String> m1598a() {
        return this.f742a;
    }

    public String b() {
        return this.f745c;
    }

    public String c() {
        return this.f748f;
    }

    public String a() {
        return this.f740a;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1603c() {
        if (this.f744b != null) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f745c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        return this.f741a.get(0);
    }

    public boolean f() {
        if (this.f746d != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f747e != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f742a != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f748f != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        return this.f741a.get(1);
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1602b() {
        if (this.f740a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1600a() {
        if (this.f739a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1599a() throws ia {
        if (this.f740a != null) {
            if (this.f744b != null) {
                if (this.f745c != null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Required field 'cmdName' was not present! Struct: ");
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
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m1600a()) {
            sb.append("target:");
            gt gtVar = this.f739a;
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
        String str = this.f740a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f744b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f745c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f738a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f746d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f747e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f742a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f748f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f743a);
        }
        sb.append(")");
        return sb.toString();
    }

    public void b(boolean z) {
        this.f741a.set(1, z);
    }

    public void a(boolean z) {
        this.f741a.set(0, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gz)) {
            return false;
        }
        return m1601a((gz) obj);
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
    public boolean m1601a(com.xiaomi.push.gz r7) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gz.m1601a(com.xiaomi.push.gz):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1599a();
        hzVar.a(f737a);
        if (this.f739a != null && m1600a()) {
            hzVar.a(a);
            this.f739a.b(hzVar);
            hzVar.b();
        }
        if (this.f740a != null) {
            hzVar.a(b);
            hzVar.a(this.f740a);
            hzVar.b();
        }
        if (this.f744b != null) {
            hzVar.a(c);
            hzVar.a(this.f744b);
            hzVar.b();
        }
        if (this.f745c != null) {
            hzVar.a(d);
            hzVar.a(this.f745c);
            hzVar.b();
        }
        hzVar.a(e);
        hzVar.a(this.f738a);
        hzVar.b();
        if (this.f746d != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f746d);
            hzVar.b();
        }
        if (this.f747e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f747e);
            hzVar.b();
        }
        if (this.f742a != null && h()) {
            hzVar.a(h);
            hzVar.a(new hx((byte) 11, this.f742a.size()));
            Iterator<String> it = this.f742a.iterator();
            while (it.hasNext()) {
                hzVar.a(it.next());
            }
            hzVar.e();
            hzVar.b();
        }
        if (this.f748f != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f748f);
            hzVar.b();
        }
        if (j()) {
            hzVar.a(j);
            hzVar.a(this.f743a);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gz gzVar) {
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
        if (!getClass().equals(gzVar.getClass())) {
            return getClass().getName().compareTo(gzVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1600a()).compareTo(Boolean.valueOf(gzVar.m1600a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1600a() && (iA10 = hq.a(this.f739a, gzVar.f739a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(m1602b()).compareTo(Boolean.valueOf(gzVar.m1602b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1602b() && (iA9 = hq.a(this.f740a, gzVar.f740a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(m1603c()).compareTo(Boolean.valueOf(gzVar.m1603c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1603c() && (iA8 = hq.a(this.f744b, gzVar.f744b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gzVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = hq.a(this.f745c, gzVar.f745c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gzVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = hq.a(this.f738a, gzVar.f738a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gzVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = hq.a(this.f746d, gzVar.f746d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gzVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = hq.a(this.f747e, gzVar.f747e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gzVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = hq.a(this.f742a, gzVar.f742a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gzVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = hq.a(this.f748f, gzVar.f748f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gzVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA = hq.a(this.f743a, gzVar.f743a)) != 0) {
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
                    m1599a();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Required field 'errorCode' was not found in serialized data! Struct: ");
                sb.append(toString());
                throw new ia(StringBuilderCache.release(sb));
            }
            switch (hwVarMo1678a.f931a) {
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f739a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f740a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f744b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 5:
                    if (b2 == 11) {
                        this.f745c = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 6:
                case 11:
                default:
                    ic.a(hzVar, b2);
                    break;
                case 7:
                    if (b2 == 10) {
                        this.f738a = hzVar.mo1677a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 11) {
                        this.f746d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 9:
                    if (b2 == 11) {
                        this.f747e = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 10:
                    if (b2 == 15) {
                        hx hxVarMo1679a = hzVar.mo1679a();
                        this.f742a = new ArrayList(hxVarMo1679a.f932a);
                        for (int i2 = 0; i2 < hxVarMo1679a.f932a; i2++) {
                            this.f742a.add(hzVar.mo1683a());
                        }
                        hzVar.i();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 12:
                    if (b2 == 11) {
                        this.f748f = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 13:
                    if (b2 == 2) {
                        this.f743a = hzVar.mo1688a();
                        b(true);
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
