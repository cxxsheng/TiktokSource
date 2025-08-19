package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class hc implements hp<hc, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public List<gn> f762a;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f761a = new ie("XmPushActionNormalConfig");
    public static final hw a = new hw("", (byte) 15, 1);

    public int hashCode() {
        return 0;
    }

    public List<gn> a() {
        return this.f762a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1617a() {
        if (this.f762a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1616a() throws ia {
        if (this.f762a != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'normalConfigs' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(normalConfigs:");
        List<gn> list = this.f762a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hc)) {
            return false;
        }
        return m1618a((hc) obj);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1618a(hc hcVar) {
        if (hcVar == null) {
            return false;
        }
        boolean zM1617a = m1617a();
        boolean zM1617a2 = hcVar.m1617a();
        if (!zM1617a) {
            if (!zM1617a2) {
                return true;
            }
        } else {
            if (!zM1617a2 || !this.f762a.equals(hcVar.f762a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hc hcVar) {
        int iA;
        if (!getClass().equals(hcVar.getClass())) {
            return getClass().getName().compareTo(hcVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1617a()).compareTo(Boolean.valueOf(hcVar.m1617a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1617a() && (iA = hq.a(this.f762a, hcVar.f762a)) != 0) {
            return iA;
        }
        return 0;
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1616a();
        hzVar.a(f761a);
        if (this.f762a != null) {
            hzVar.a(a);
            hzVar.a(new hx((byte) 12, this.f762a.size()));
            Iterator<gn> it = this.f762a.iterator();
            while (it.hasNext()) {
                it.next().b(hzVar);
            }
            hzVar.e();
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // com.xiaomi.push.hp
    public void a(hz hzVar) throws ia {
        hzVar.mo1682a();
        while (true) {
            hw hwVarMo1678a = hzVar.mo1678a();
            byte b = hwVarMo1678a.a;
            if (b == 0) {
                hzVar.f();
                m1616a();
                return;
            }
            if (hwVarMo1678a.f931a != 1) {
                ic.a(hzVar, b);
            } else if (b == 15) {
                hx hxVarMo1679a = hzVar.mo1679a();
                this.f762a = new ArrayList(hxVarMo1679a.f932a);
                for (int i = 0; i < hxVarMo1679a.f932a; i++) {
                    gn gnVar = new gn();
                    gnVar.a(hzVar);
                    this.f762a.add(gnVar);
                }
                hzVar.i();
            } else {
                ic.a(hzVar, b);
            }
            hzVar.g();
        }
    }
}
