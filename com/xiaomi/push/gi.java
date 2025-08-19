package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class gi implements hp<gi, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f601a;

    /* renamed from: a, reason: collision with other field name */
    public String f602a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f603a = new BitSet(3);

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f604a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f605a;

    /* renamed from: b, reason: collision with other field name */
    public long f606b;

    /* renamed from: b, reason: collision with other field name */
    public String f607b;

    /* renamed from: c, reason: collision with other field name */
    public String f608c;

    /* renamed from: d, reason: collision with other field name */
    public String f609d;

    /* renamed from: e, reason: collision with other field name */
    public String f610e;

    /* renamed from: f, reason: collision with other field name */
    public String f611f;

    /* renamed from: g, reason: collision with other field name */
    public String f612g;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f600a = new ie("ClientUploadDataItem");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 11, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 10, 4);
    public static final hw e = new hw("", (byte) 10, 5);
    public static final hw f = new hw("", (byte) 2, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 11, 8);
    public static final hw i = new hw("", (byte) 11, 9);
    public static final hw j = new hw("", (byte) 13, 10);
    public static final hw k = new hw("", (byte) 11, 11);

    /* renamed from: a, reason: collision with other method in class */
    public void m1540a() {
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, String> m1539a() {
        return this.f604a;
    }

    public String b() {
        return this.f608c;
    }

    public String c() {
        return this.f610e;
    }

    public String d() {
        return this.f611f;
    }

    public String e() {
        return this.f612g;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1542a() {
        return this.f602a != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010d  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1543a(com.xiaomi.push.gi r7) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gi.m1543a(com.xiaomi.push.gi):boolean");
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gi giVar) {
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
        if (!getClass().equals(giVar.getClass())) {
            return getClass().getName().compareTo(giVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1542a()).compareTo(Boolean.valueOf(giVar.m1542a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1542a() && (iA11 = hq.a(this.f602a, giVar.f602a)) != 0) {
            return iA11;
        }
        int iCompareTo2 = Boolean.valueOf(m1544b()).compareTo(Boolean.valueOf(giVar.m1544b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1544b() && (iA10 = hq.a(this.f607b, giVar.f607b)) != 0) {
            return iA10;
        }
        int iCompareTo3 = Boolean.valueOf(m1545c()).compareTo(Boolean.valueOf(giVar.m1545c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1545c() && (iA9 = hq.a(this.f608c, giVar.f608c)) != 0) {
            return iA9;
        }
        int iCompareTo4 = Boolean.valueOf(m1546d()).compareTo(Boolean.valueOf(giVar.m1546d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m1546d() && (iA8 = hq.a(this.f601a, giVar.f601a)) != 0) {
            return iA8;
        }
        int iCompareTo5 = Boolean.valueOf(m1547e()).compareTo(Boolean.valueOf(giVar.m1547e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m1547e() && (iA7 = hq.a(this.f606b, giVar.f606b)) != 0) {
            return iA7;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(giVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA6 = hq.a(this.f605a, giVar.f605a)) != 0) {
            return iA6;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(giVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA5 = hq.a(this.f609d, giVar.f609d)) != 0) {
            return iA5;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(giVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA4 = hq.a(this.f610e, giVar.f610e)) != 0) {
            return iA4;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(giVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA3 = hq.a(this.f611f, giVar.f611f)) != 0) {
            return iA3;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(giVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA2 = hq.a(this.f604a, giVar.f604a)) != 0) {
            return iA2;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(giVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (!k() || (iA = hq.a(this.f612g, giVar.f612g)) == 0) {
            return 0;
        }
        return iA;
    }

    @Override // com.xiaomi.push.hp
    public void a(hz hzVar) {
        hzVar.mo1682a();
        while (true) {
            hw hwVarMo1678a = hzVar.mo1678a();
            byte b2 = hwVarMo1678a.a;
            if (b2 != 0) {
                switch (hwVarMo1678a.f931a) {
                    case 1:
                        if (b2 == 11) {
                            this.f602a = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 2:
                        if (b2 == 11) {
                            this.f607b = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 3:
                        if (b2 == 11) {
                            this.f608c = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 4:
                        if (b2 == 10) {
                            this.f601a = hzVar.mo1677a();
                            m1541a(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 5:
                        if (b2 == 10) {
                            this.f606b = hzVar.mo1677a();
                            b(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 6:
                        if (b2 == 2) {
                            this.f605a = hzVar.mo1688a();
                            c(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 7:
                        if (b2 == 11) {
                            this.f609d = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 8:
                        if (b2 == 11) {
                            this.f610e = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 9:
                        if (b2 == 11) {
                            this.f611f = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 10:
                        if (b2 == 13) {
                            hy hyVarMo1680a = hzVar.mo1680a();
                            this.f604a = new HashMap(hyVarMo1680a.f933a * 2);
                            for (int i2 = 0; i2 < hyVarMo1680a.f933a; i2++) {
                                this.f604a.put(hzVar.mo1683a(), hzVar.mo1683a());
                            }
                            hzVar.h();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 11:
                        if (b2 == 11) {
                            this.f612g = hzVar.mo1683a();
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
                m1540a();
                return;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1538a() {
        return this.f602a;
    }

    public boolean f() {
        return this.f603a.get(2);
    }

    public boolean g() {
        if (this.f609d != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f610e != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f611f != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (this.f604a != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.f612g != null) {
            return true;
        }
        return false;
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m1546d() {
        return this.f603a.get(0);
    }

    /* renamed from: e, reason: collision with other method in class */
    public boolean m1547e() {
        return this.f603a.get(1);
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1545c() {
        if (this.f608c != null) {
            return true;
        }
        return false;
    }

    public long a() {
        return this.f606b;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1544b() {
        if (this.f607b != null) {
            return true;
        }
        return false;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        boolean z2 = false;
        if (m1542a()) {
            sb.append("channel:");
            String str = this.f602a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m1544b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f607b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        }
        if (m1545c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f608c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        }
        if (m1546d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f601a);
            z = false;
        }
        if (m1547e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f606b);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f605a);
            z = false;
        }
        if (g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f609d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
            z = false;
        }
        if (h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f610e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
            z = false;
        }
        if (i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f611f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
            z = false;
        }
        if (j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f604a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        } else {
            z2 = z;
        }
        if (k()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f612g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public gi f(String str) {
        this.f611f = str;
        return this;
    }

    public gi g(String str) {
        this.f612g = str;
        return this;
    }

    public gi b(String str) {
        this.f607b = str;
        return this;
    }

    public gi c(String str) {
        this.f608c = str;
        return this;
    }

    public gi d(String str) {
        this.f609d = str;
        return this;
    }

    public gi e(String str) {
        this.f610e = str;
        return this;
    }

    public gi a(String str) {
        this.f602a = str;
        return this;
    }

    public gi b(long j2) {
        this.f606b = j2;
        b(true);
        return this;
    }

    public void c(boolean z) {
        this.f603a.set(2, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gi)) {
            return false;
        }
        return m1543a((gi) obj);
    }

    public gi a(Map<String, String> map) {
        this.f604a = map;
        return this;
    }

    public void b(boolean z) {
        this.f603a.set(1, z);
    }

    public gi a(long j2) {
        this.f601a = j2;
        m1541a(true);
        return this;
    }

    public gi a(boolean z) {
        this.f605a = z;
        c(true);
        return this;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1541a(boolean z) {
        this.f603a.set(0, z);
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) {
        m1540a();
        hzVar.a(f600a);
        if (this.f602a != null && m1542a()) {
            hzVar.a(a);
            hzVar.a(this.f602a);
            hzVar.b();
        }
        if (this.f607b != null && m1544b()) {
            hzVar.a(b);
            hzVar.a(this.f607b);
            hzVar.b();
        }
        if (this.f608c != null && m1545c()) {
            hzVar.a(c);
            hzVar.a(this.f608c);
            hzVar.b();
        }
        if (m1546d()) {
            hzVar.a(d);
            hzVar.a(this.f601a);
            hzVar.b();
        }
        if (m1547e()) {
            hzVar.a(e);
            hzVar.a(this.f606b);
            hzVar.b();
        }
        if (f()) {
            hzVar.a(f);
            hzVar.a(this.f605a);
            hzVar.b();
        }
        if (this.f609d != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f609d);
            hzVar.b();
        }
        if (this.f610e != null && h()) {
            hzVar.a(h);
            hzVar.a(this.f610e);
            hzVar.b();
        }
        if (this.f611f != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f611f);
            hzVar.b();
        }
        if (this.f604a != null && j()) {
            hzVar.a(j);
            hzVar.a(new hy((byte) 11, (byte) 11, this.f604a.size()));
            for (Map.Entry<String, String> entry : this.f604a.entrySet()) {
                hzVar.a(entry.getKey());
                hzVar.a(entry.getValue());
            }
            hzVar.d();
            hzVar.b();
        }
        if (this.f612g != null && k()) {
            hzVar.a(k);
            hzVar.a(this.f612g);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    public void a(String str, String str2) {
        if (this.f604a == null) {
            this.f604a = new HashMap();
        }
        this.f604a.put(str, str2);
    }
}
