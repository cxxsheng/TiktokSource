package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class gy implements hp<gy, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f726a;

    /* renamed from: a, reason: collision with other field name */
    public gt f727a;

    /* renamed from: a, reason: collision with other field name */
    public String f728a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f730a;

    /* renamed from: b, reason: collision with other field name */
    public String f732b;

    /* renamed from: c, reason: collision with other field name */
    public String f734c;

    /* renamed from: d, reason: collision with other field name */
    public String f735d;

    /* renamed from: e, reason: collision with other field name */
    public String f736e;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f725a = new ie("XmPushActionCommand");
    public static final hw a = new hw("", (byte) 12, 2);
    public static final hw b = new hw("", (byte) 11, 3);
    public static final hw c = new hw("", (byte) 11, 4);
    public static final hw d = new hw("", (byte) 11, 5);
    public static final hw e = new hw("", (byte) 15, 6);
    public static final hw f = new hw("", (byte) 11, 7);
    public static final hw g = new hw("", (byte) 11, 9);
    public static final hw h = new hw("", (byte) 2, 10);
    public static final hw i = new hw("", (byte) 2, 11);
    public static final hw j = new hw("", (byte) 10, 12);

    /* renamed from: a, reason: collision with other field name */
    public BitSet f729a = new BitSet(3);

    /* renamed from: a, reason: collision with other field name */
    public boolean f731a = false;

    /* renamed from: b, reason: collision with other field name */
    public boolean f733b = true;

    public int hashCode() {
        return 0;
    }

    public String a() {
        return this.f734c;
    }

    public boolean d() {
        if (this.f734c != null) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.f730a != null) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (this.f735d != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f736e != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        return this.f729a.get(0);
    }

    public boolean i() {
        return this.f729a.get(1);
    }

    public boolean j() {
        return this.f729a.get(2);
    }

    public boolean b() {
        if (this.f728a != null) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.f732b != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1596a() {
        if (this.f727a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1594a() throws ia {
        if (this.f728a != null) {
            if (this.f732b != null) {
                if (this.f734c != null) {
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
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m1596a()) {
            sb.append("target:");
            gt gtVar = this.f727a;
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
        String str = this.f728a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f732b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f734c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f730a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f735d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f736e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f731a);
        }
        if (i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f733b);
        }
        if (j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f726a);
        }
        sb.append(")");
        return sb.toString();
    }

    public gy b(String str) {
        this.f732b = str;
        return this;
    }

    public gy c(String str) {
        this.f734c = str;
        return this;
    }

    public gy d(String str) {
        this.f735d = str;
        return this;
    }

    public gy e(String str) {
        this.f736e = str;
        return this;
    }

    public gy a(String str) {
        this.f728a = str;
        return this;
    }

    public void b(boolean z) {
        this.f729a.set(1, z);
    }

    public void c(boolean z) {
        this.f729a.set(2, z);
    }

    public void a(boolean z) {
        this.f729a.set(0, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gy)) {
            return false;
        }
        return m1597a((gy) obj);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1595a(String str) {
        if (this.f730a == null) {
            this.f730a = new ArrayList();
        }
        this.f730a.add(str);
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
    /* JADX WARN: Removed duplicated region for block: B:71:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1597a(com.xiaomi.push.gy r7) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gy.m1597a(com.xiaomi.push.gy):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1594a();
        hzVar.a(f725a);
        if (this.f727a != null && m1596a()) {
            hzVar.a(a);
            this.f727a.b(hzVar);
            hzVar.b();
        }
        if (this.f728a != null) {
            hzVar.a(b);
            hzVar.a(this.f728a);
            hzVar.b();
        }
        if (this.f732b != null) {
            hzVar.a(c);
            hzVar.a(this.f732b);
            hzVar.b();
        }
        if (this.f734c != null) {
            hzVar.a(d);
            hzVar.a(this.f734c);
            hzVar.b();
        }
        if (this.f730a != null && e()) {
            hzVar.a(e);
            hzVar.a(new hx((byte) 11, this.f730a.size()));
            Iterator<String> it = this.f730a.iterator();
            while (it.hasNext()) {
                hzVar.a(it.next());
            }
            hzVar.e();
            hzVar.b();
        }
        if (this.f735d != null && f()) {
            hzVar.a(f);
            hzVar.a(this.f735d);
            hzVar.b();
        }
        if (this.f736e != null && g()) {
            hzVar.a(g);
            hzVar.a(this.f736e);
            hzVar.b();
        }
        if (h()) {
            hzVar.a(h);
            hzVar.a(this.f731a);
            hzVar.b();
        }
        if (i()) {
            hzVar.a(i);
            hzVar.a(this.f733b);
            hzVar.b();
        }
        if (j()) {
            hzVar.a(j);
            hzVar.a(this.f726a);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gy gyVar) {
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
        if (!getClass().equals(gyVar.getClass())) {
            return getClass().getName().compareTo(gyVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1596a()).compareTo(Boolean.valueOf(gyVar.m1596a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1596a() && (iA10 = hq.a(this.f727a, gyVar.f727a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gyVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = hq.a(this.f728a, gyVar.f728a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gyVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = hq.a(this.f732b, gyVar.f732b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(gyVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = hq.a(this.f734c, gyVar.f734c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(gyVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = hq.a(this.f730a, gyVar.f730a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(gyVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = hq.a(this.f735d, gyVar.f735d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(gyVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = hq.a(this.f736e, gyVar.f736e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(gyVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = hq.a(this.f731a, gyVar.f731a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(gyVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = hq.a(this.f733b, gyVar.f733b)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(gyVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA = hq.a(this.f726a, gyVar.f726a)) != 0) {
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
                m1594a();
                return;
            }
            switch (hwVarMo1678a.f931a) {
                case 2:
                    if (b2 == 12) {
                        gt gtVar = new gt();
                        this.f727a = gtVar;
                        gtVar.a(hzVar);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 3:
                    if (b2 == 11) {
                        this.f728a = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 4:
                    if (b2 == 11) {
                        this.f732b = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 5:
                    if (b2 == 11) {
                        this.f734c = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 6:
                    if (b2 == 15) {
                        hx hxVarMo1679a = hzVar.mo1679a();
                        this.f730a = new ArrayList(hxVarMo1679a.f932a);
                        for (int i2 = 0; i2 < hxVarMo1679a.f932a; i2++) {
                            this.f730a.add(hzVar.mo1683a());
                        }
                        hzVar.i();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 7:
                    if (b2 == 11) {
                        this.f735d = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 8:
                default:
                    ic.a(hzVar, b2);
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f736e = hzVar.mo1683a();
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 10:
                    if (b2 == 2) {
                        this.f731a = hzVar.mo1688a();
                        a(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 11:
                    if (b2 == 2) {
                        this.f733b = hzVar.mo1688a();
                        b(true);
                        break;
                    } else {
                        ic.a(hzVar, b2);
                        break;
                    }
                case 12:
                    if (b2 == 10) {
                        this.f726a = hzVar.mo1677a();
                        c(true);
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
