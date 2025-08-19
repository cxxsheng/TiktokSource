package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class gn implements hp<gn, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f625a;

    /* renamed from: a, reason: collision with other field name */
    public gk f626a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f627a = new BitSet(1);

    /* renamed from: a, reason: collision with other field name */
    public List<gp> f628a;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f624a = new ie("NormalConfig");
    public static final hw a = new hw("", (byte) 8, 1);
    public static final hw b = new hw("", (byte) 15, 2);
    public static final hw c = new hw("", (byte) 8, 3);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public gk m1551a() {
        return this.f626a;
    }

    public int a() {
        return this.f625a;
    }

    public boolean b() {
        if (this.f628a != null) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.f626a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1553a() {
        return this.f627a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1552a() throws ia {
        if (this.f628a != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'configItems' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(version:");
        sb.append(this.f625a);
        sb.append(", ");
        sb.append("configItems:");
        List<gp> list = this.f628a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        if (c()) {
            sb.append(", ");
            sb.append("type:");
            gk gkVar = this.f626a;
            if (gkVar == null) {
                sb.append("null");
            } else {
                sb.append(gkVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void a(boolean z) {
        this.f627a.set(0, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gn)) {
            return false;
        }
        return m1554a((gn) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1554a(com.xiaomi.push.gn r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 != 0) goto L4
            return r2
        L4:
            int r1 = r3.f625a
            int r0 = r4.f625a
            if (r1 == r0) goto Lb
            return r2
        Lb:
            boolean r1 = r3.b()
            boolean r0 = r4.b()
            if (r1 != 0) goto L18
            if (r0 == 0) goto L25
        L17:
            return r2
        L18:
            if (r0 == 0) goto L17
            java.util.List<com.xiaomi.push.gp> r1 = r3.f628a
            java.util.List<com.xiaomi.push.gp> r0 = r4.f628a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L25
            return r2
        L25:
            boolean r1 = r3.c()
            boolean r0 = r4.c()
            if (r1 != 0) goto L32
            if (r0 == 0) goto L3f
            return r2
        L32:
            if (r0 == 0) goto L17
            com.xiaomi.push.gk r1 = r3.f626a
            com.xiaomi.push.gk r0 = r4.f626a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3f
            return r2
        L3f:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gn.m1554a(com.xiaomi.push.gn):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1552a();
        hzVar.a(f624a);
        hzVar.a(a);
        hzVar.mo1687a(this.f625a);
        hzVar.b();
        if (this.f628a != null) {
            hzVar.a(b);
            hzVar.a(new hx((byte) 12, this.f628a.size()));
            Iterator<gp> it = this.f628a.iterator();
            while (it.hasNext()) {
                it.next().b(hzVar);
            }
            hzVar.e();
            hzVar.b();
        }
        if (this.f626a != null && c()) {
            hzVar.a(c);
            hzVar.mo1687a(this.f626a.a());
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gn gnVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(gnVar.getClass())) {
            return getClass().getName().compareTo(gnVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1553a()).compareTo(Boolean.valueOf(gnVar.m1553a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1553a() && (iA3 = hq.a(this.f625a, gnVar.f625a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gnVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = hq.a(this.f628a, gnVar.f628a)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gnVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA = hq.a(this.f626a, gnVar.f626a)) != 0) {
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
                break;
            }
            short s = hwVarMo1678a.f931a;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        ic.a(hzVar, b2);
                    } else if (b2 == 8) {
                        this.f626a = gk.a(hzVar.mo1676a());
                    } else {
                        ic.a(hzVar, b2);
                    }
                } else if (b2 == 15) {
                    hx hxVarMo1679a = hzVar.mo1679a();
                    this.f628a = new ArrayList(hxVarMo1679a.f932a);
                    for (int i = 0; i < hxVarMo1679a.f932a; i++) {
                        gp gpVar = new gp();
                        gpVar.a(hzVar);
                        this.f628a.add(gpVar);
                    }
                    hzVar.i();
                } else {
                    ic.a(hzVar, b2);
                }
            } else if (b2 == 8) {
                this.f625a = hzVar.mo1676a();
                a(true);
            } else {
                ic.a(hzVar, b2);
            }
            hzVar.g();
        }
        hzVar.f();
        if (m1553a()) {
            m1552a();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'version' was not found in serialized data! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }
}
