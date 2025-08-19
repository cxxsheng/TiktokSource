package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class hh implements hp<hh, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public gq f843a;

    /* renamed from: a, reason: collision with other field name */
    public gt f844a;

    /* renamed from: a, reason: collision with other field name */
    public String f845a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f847a;

    /* renamed from: b, reason: collision with other field name */
    public String f849b;

    /* renamed from: c, reason: collision with other field name */
    public String f850c;

    /* renamed from: d, reason: collision with other field name */
    public String f851d;

    /* renamed from: e, reason: collision with other field name */
    public String f852e;

    /* renamed from: f, reason: collision with other field name */
    public String f853f;

    /* renamed from: g, reason: collision with other field name */
    public String f854g;

    /* renamed from: h, reason: collision with other field name */
    public String f855h;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f842a = new ie("XmPushActionSendMessage");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 11, 5);
    public static final hw f = new hw("", (byte) 11, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 12, 8);
    public static final hw i = new hw("", (byte) 2, 9);
    public static final hw j = new hw("", (byte) 13, 10);
    public static final hw k = new hw("", (byte) 11, 11);
    public static final hw l = new hw("", (byte) 11, 12);

    /* renamed from: a, reason: collision with other field name */
    public BitSet f846a = new BitSet(1);

    /* renamed from: a, reason: collision with other field name */
    public boolean f848a = true;

    public int hashCode() {
        return 0;
    }

    public gq a() {
        return this.f843a;
    }

    public String b() {
        return this.f850c;
    }

    public String c() {
        return this.f852e;
    }

    public String d() {
        return this.f853f;
    }

    public String e() {
        return this.f854g;
    }

    public String f() {
        return this.f855h;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1643a() {
        return this.f849b;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1647b() {
        if (this.f844a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1648c() {
        if (this.f849b != null) {
            return true;
        }
        return false;
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m1649d() {
        if (this.f850c != null) {
            return true;
        }
        return false;
    }

    /* renamed from: e, reason: collision with other method in class */
    public boolean m1650e() {
        if (this.f851d != null) {
            return true;
        }
        return false;
    }

    /* renamed from: f, reason: collision with other method in class */
    public boolean m1651f() {
        if (this.f852e != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f853f != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f843a != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        return this.f846a.get(0);
    }

    public boolean j() {
        if (this.f847a != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.f854g != null) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.f855h != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1645a() {
        if (this.f845a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1644a() throws ia {
        if (this.f849b != null) {
            if (this.f850c != null) {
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
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hh.toString():java.lang.String");
    }

    public void a(boolean z) {
        this.f846a.set(0, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hh)) {
            return false;
        }
        return m1646a((hh) obj);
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
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e1  */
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
    public boolean m1646a(com.xiaomi.push.hh r4) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hh.m1646a(com.xiaomi.push.hh):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1644a();
        hzVar.a(f842a);
        if (this.f845a != null && m1645a()) {
            hzVar.a(a);
            hzVar.a(this.f845a);
            hzVar.b();
        }
        if (this.f844a != null && m1647b()) {
            hzVar.a(b);
            this.f844a.b(hzVar);
            hzVar.b();
        }
        if (this.f849b != null) {
            hzVar.a(c);
            hzVar.a(this.f849b);
            hzVar.b();
        }
        if (this.f850c != null) {
            hzVar.a(d);
            hzVar.a(this.f850c);
            hzVar.b();
        }
        if (this.f851d != null && m1650e()) {
            hzVar.a(e);
            hzVar.a(this.f851d);
            hzVar.b();
        }
        if (this.f852e != null && m1651f()) {
            hzVar.a(f);
            hzVar.a(this.f852e);
            hzVar.b();
        }
        if (this.f853f != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f853f);
            hzVar.b();
        }
        if (this.f843a != null && h()) {
            hzVar.a(h);
            this.f843a.b(hzVar);
            hzVar.b();
        }
        if (i()) {
            hzVar.a(i);
            hzVar.a(this.f848a);
            hzVar.b();
        }
        if (this.f847a != null && j()) {
            hzVar.a(j);
            hzVar.a(new hy((byte) 11, (byte) 11, this.f847a.size()));
            for (Map.Entry<String, String> entry : this.f847a.entrySet()) {
                hzVar.a(entry.getKey());
                hzVar.a(entry.getValue());
            }
            hzVar.d();
            hzVar.b();
        }
        if (this.f854g != null && k()) {
            hzVar.a(k);
            hzVar.a(this.f854g);
            hzVar.b();
        }
        if (this.f855h != null && l()) {
            hzVar.a(l);
            hzVar.a(this.f855h);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hh hhVar) {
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
        if (!getClass().equals(hhVar.getClass())) {
            return getClass().getName().compareTo(hhVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1645a()).compareTo(Boolean.valueOf(hhVar.m1645a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1645a() && (iA12 = hq.a(this.f845a, hhVar.f845a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(m1647b()).compareTo(Boolean.valueOf(hhVar.m1647b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1647b() && (iA11 = hq.a(this.f844a, hhVar.f844a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(m1648c()).compareTo(Boolean.valueOf(hhVar.m1648c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1648c() && (iA10 = hq.a(this.f849b, hhVar.f849b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(m1649d()).compareTo(Boolean.valueOf(hhVar.m1649d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m1649d() && (iA9 = hq.a(this.f850c, hhVar.f850c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(m1650e()).compareTo(Boolean.valueOf(hhVar.m1650e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m1650e() && (iA8 = hq.a(this.f851d, hhVar.f851d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(m1651f()).compareTo(Boolean.valueOf(hhVar.m1651f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m1651f() && (iA7 = hq.a(this.f852e, hhVar.f852e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hhVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = hq.a(this.f853f, hhVar.f853f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hhVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = hq.a(this.f843a, hhVar.f843a)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hhVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = hq.a(this.f848a, hhVar.f848a)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hhVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = hq.a(this.f847a, hhVar.f847a)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hhVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = hq.a(this.f854g, hhVar.f854g)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hhVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA = hq.a(this.f855h, hhVar.f855h)) != 0) {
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
                m1644a();
                return;
            }
            switch (hwVarMo1678a.f931a) {
                case 1:
                    if (b2 == 11) {
                        this.f845a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f844a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f849b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f850c = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 5:
                    if (b2 == 11) {
                        this.f851d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 6:
                    if (b2 == 11) {
                        this.f852e = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f853f = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                    if (b2 == 12) {
                        gq gqVar = new gq();
                        this.f843a = gqVar;
                        gqVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 9:
                    if (b2 == 2) {
                        this.f848a = hzVar.mo1688a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 10:
                    if (b2 == 13) {
                        hy hyVarMo1680a = hzVar.mo1680a();
                        this.f847a = new HashMap(hyVarMo1680a.f933a * 2);
                        for (int i2 = 0; i2 < hyVarMo1680a.f933a; i2++) {
                            this.f847a.put(hzVar.mo1683a(), hzVar.mo1683a());
                        }
                        hzVar.h();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 11:
                    if (b2 == 11) {
                        this.f854g = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 12:
                    if (b2 == 11) {
                        this.f855h = hzVar.mo1683a();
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
