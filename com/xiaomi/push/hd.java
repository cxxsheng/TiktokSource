package com.xiaomi.push;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class hd implements hp<hd, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f764a;

    /* renamed from: a, reason: collision with other field name */
    public gt f765a;

    /* renamed from: a, reason: collision with other field name */
    public String f766a;

    /* renamed from: a, reason: collision with other field name */
    public ByteBuffer f767a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f768a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f769a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f770a;

    /* renamed from: b, reason: collision with other field name */
    public String f771b;

    /* renamed from: b, reason: collision with other field name */
    public boolean f772b;

    /* renamed from: c, reason: collision with other field name */
    public String f773c;

    /* renamed from: d, reason: collision with other field name */
    public String f774d;

    /* renamed from: e, reason: collision with other field name */
    public String f775e;

    /* renamed from: f, reason: collision with other field name */
    public String f776f;

    /* renamed from: g, reason: collision with other field name */
    public String f777g;

    /* renamed from: h, reason: collision with other field name */
    public String f778h;

    /* renamed from: i, reason: collision with other field name */
    public String f779i;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f763a = new ie("XmPushActionNotification");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 12, 2);
    public static final hw c = new hw("", (byte) 11, 3);
    public static final hw d = new hw("", (byte) 11, 4);
    public static final hw e = new hw("", (byte) 11, 5);
    public static final hw f = new hw("", (byte) 2, 6);
    public static final hw g = new hw("", (byte) 11, 7);
    public static final hw h = new hw("", (byte) 13, 8);
    public static final hw i = new hw("", (byte) 11, 9);
    public static final hw j = new hw("", (byte) 11, 10);
    public static final hw k = new hw("", (byte) 11, 12);
    public static final hw l = new hw("", (byte) 11, 13);

    /* renamed from: m, reason: collision with root package name */
    public static final hw f14245m = new hw("", (byte) 11, 14);
    public static final hw n = new hw("", (byte) 10, 15);
    public static final hw o = new hw("", (byte) 2, 20);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1619a() {
        return this.f771b;
    }

    public String b() {
        return this.f773c;
    }

    public String c() {
        return this.f774d;
    }

    public String d() {
        return this.f776f;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1623a() {
        return this.f766a != null;
    }

    public void a(String str, String str2) {
        if (this.f769a == null) {
            this.f769a = new HashMap();
        }
        this.f769a.put(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1624a(com.xiaomi.push.hd r7) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hd.m1624a(com.xiaomi.push.hd):boolean");
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hd hdVar) {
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
        if (!getClass().equals(hdVar.getClass())) {
            return getClass().getName().compareTo(hdVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1623a()).compareTo(Boolean.valueOf(hdVar.m1623a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1623a() && (iA15 = hq.a(this.f766a, hdVar.f766a)) != 0) {
            return iA15;
        }
        int iCompareTo2 = Boolean.valueOf(m1626b()).compareTo(Boolean.valueOf(hdVar.m1626b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1626b() && (iA14 = hq.a(this.f765a, hdVar.f765a)) != 0) {
            return iA14;
        }
        int iCompareTo3 = Boolean.valueOf(m1627c()).compareTo(Boolean.valueOf(hdVar.m1627c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1627c() && (iA13 = hq.a(this.f771b, hdVar.f771b)) != 0) {
            return iA13;
        }
        int iCompareTo4 = Boolean.valueOf(m1628d()).compareTo(Boolean.valueOf(hdVar.m1628d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m1628d() && (iA12 = hq.a(this.f773c, hdVar.f773c)) != 0) {
            return iA12;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hdVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA11 = hq.a(this.f774d, hdVar.f774d)) != 0) {
            return iA11;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hdVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA10 = hq.a(this.f770a, hdVar.f770a)) != 0) {
            return iA10;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hdVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA9 = hq.a(this.f775e, hdVar.f775e)) != 0) {
            return iA9;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hdVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA8 = hq.a(this.f769a, hdVar.f769a)) != 0) {
            return iA8;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hdVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA7 = hq.a(this.f776f, hdVar.f776f)) != 0) {
            return iA7;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hdVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA6 = hq.a(this.f777g, hdVar.f777g)) != 0) {
            return iA6;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hdVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA5 = hq.a(this.f778h, hdVar.f778h)) != 0) {
            return iA5;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hdVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA4 = hq.a(this.f779i, hdVar.f779i)) != 0) {
            return iA4;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hdVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA3 = hq.a(this.f767a, hdVar.f767a)) != 0) {
            return iA3;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hdVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA2 = hq.a(this.f764a, hdVar.f764a)) != 0) {
            return iA2;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hdVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (!o() || (iA = hq.a(this.f772b, hdVar.f772b)) == 0) {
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
                        if (b2 == 11) {
                            this.f766a = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 2:
                        if (b2 == 12) {
                            gt gtVar = new gt();
                            this.f765a = gtVar;
                            gtVar.a(hzVar);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 3:
                        if (b2 == 11) {
                            this.f771b = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 4:
                        if (b2 == 11) {
                            this.f773c = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 5:
                        if (b2 == 11) {
                            this.f774d = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 6:
                        if (b2 == 2) {
                            this.f770a = hzVar.mo1688a();
                            m1622a(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 7:
                        if (b2 == 11) {
                            this.f775e = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 8:
                        if (b2 == 13) {
                            hy hyVarMo1680a = hzVar.mo1680a();
                            this.f769a = new HashMap(hyVarMo1680a.f933a * 2);
                            for (int i2 = 0; i2 < hyVarMo1680a.f933a; i2++) {
                                this.f769a.put(hzVar.mo1683a(), hzVar.mo1683a());
                            }
                            hzVar.h();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 9:
                        if (b2 == 11) {
                            this.f776f = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 10:
                        if (b2 == 11) {
                            this.f777g = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 11:
                    case 16:
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    case 18:
                    case 19:
                    default:
                        ic.a(hzVar, b2);
                        break;
                    case 12:
                        if (b2 == 11) {
                            this.f778h = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 13:
                        if (b2 == 11) {
                            this.f779i = hzVar.mo1683a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 14:
                        if (b2 == 11) {
                            this.f767a = hzVar.mo1684a();
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 15:
                        if (b2 == 10) {
                            this.f764a = hzVar.mo1677a();
                            b(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                    case 20:
                        if (b2 == 2) {
                            this.f772b = hzVar.mo1688a();
                            c(true);
                            break;
                        } else {
                            ic.a(hzVar, b2);
                            break;
                        }
                }
                hzVar.g();
            } else {
                hzVar.f();
                if (!f()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Required field 'requireAck' was not found in serialized data! Struct: ");
                    sb.append(toString());
                    throw new ia(StringBuilderCache.release(sb));
                }
                m1621a();
                return;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1621a() throws ia {
        if (this.f771b != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'id' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<String, String> m1620a() {
        return this.f769a;
    }

    public boolean e() {
        if (this.f774d != null) {
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.f768a.get(0);
    }

    public boolean g() {
        if (this.f775e != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f769a != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f776f != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (this.f777g != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.f778h != null) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.f779i != null) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.f767a != null) {
            return true;
        }
        return false;
    }

    public boolean n() {
        return this.f768a.get(1);
    }

    public boolean o() {
        return this.f768a.get(2);
    }

    public gt a() {
        return this.f765a;
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m1628d() {
        if (this.f773c != null) {
            return true;
        }
        return false;
    }

    public hd() {
        this.f768a = new BitSet(3);
        this.f770a = true;
        this.f772b = false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1626b() {
        if (this.f765a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1627c() {
        if (this.f771b != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m1625a() {
        a(hq.a(this.f767a));
        return this.f767a.array();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hd.toString():java.lang.String");
    }

    public hd b(String str) {
        this.f773c = str;
        return this;
    }

    public hd c(String str) {
        this.f774d = str;
        return this;
    }

    public hd d(String str) {
        this.f776f = str;
        return this;
    }

    public void b(boolean z) {
        this.f768a.set(1, z);
    }

    public void c(boolean z) {
        this.f768a.set(2, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hd)) {
            return false;
        }
        return m1624a((hd) obj);
    }

    public hd a(Map<String, String> map) {
        this.f769a = map;
        return this;
    }

    public hd a(String str) {
        this.f771b = str;
        return this;
    }

    public hd a(ByteBuffer byteBuffer) {
        this.f767a = byteBuffer;
        return this;
    }

    public hd a(boolean z) {
        this.f770a = z;
        m1622a(true);
        return this;
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1621a();
        hzVar.a(f763a);
        if (this.f766a != null && m1623a()) {
            hzVar.a(a);
            hzVar.a(this.f766a);
            hzVar.b();
        }
        if (this.f765a != null && m1626b()) {
            hzVar.a(b);
            this.f765a.b(hzVar);
            hzVar.b();
        }
        if (this.f771b != null) {
            hzVar.a(c);
            hzVar.a(this.f771b);
            hzVar.b();
        }
        if (this.f773c != null && m1628d()) {
            hzVar.a(d);
            hzVar.a(this.f773c);
            hzVar.b();
        }
        if (this.f774d != null && e()) {
            hzVar.a(e);
            hzVar.a(this.f774d);
            hzVar.b();
        }
        hzVar.a(f);
        hzVar.a(this.f770a);
        hzVar.b();
        if (this.f775e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f775e);
            hzVar.b();
        }
        if (this.f769a != null && h()) {
            hzVar.a(h);
            hzVar.a(new hy((byte) 11, (byte) 11, this.f769a.size()));
            for (Map.Entry<String, String> entry : this.f769a.entrySet()) {
                hzVar.a(entry.getKey());
                hzVar.a(entry.getValue());
            }
            hzVar.d();
            hzVar.b();
        }
        if (this.f776f != null && i()) {
            hzVar.a(i);
            hzVar.a(this.f776f);
            hzVar.b();
        }
        if (this.f777g != null && j()) {
            hzVar.a(j);
            hzVar.a(this.f777g);
            hzVar.b();
        }
        if (this.f778h != null && k()) {
            hzVar.a(k);
            hzVar.a(this.f778h);
            hzVar.b();
        }
        if (this.f779i != null && l()) {
            hzVar.a(l);
            hzVar.a(this.f779i);
            hzVar.b();
        }
        if (this.f767a != null && m()) {
            hzVar.a(f14245m);
            hzVar.a(this.f767a);
            hzVar.b();
        }
        if (n()) {
            hzVar.a(n);
            hzVar.a(this.f764a);
            hzVar.b();
        }
        if (o()) {
            hzVar.a(o);
            hzVar.a(this.f772b);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1622a(boolean z) {
        this.f768a.set(0, z);
    }

    public hd a(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
        return this;
    }

    public hd(String str, boolean z) {
        this();
        this.f771b = str;
        this.f770a = z;
        m1622a(true);
    }
}
