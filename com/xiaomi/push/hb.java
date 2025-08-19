package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class hb implements hp<hb, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public List<gp> f760a;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f759a = new ie("XmPushActionCustomConfig");
    public static final hw a = new hw("", (byte) 15, 1);

    public int hashCode() {
        return 0;
    }

    public List<gp> a() {
        return this.f760a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1614a() {
        if (this.f760a != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1613a() throws ia {
        if (this.f760a != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'customConfigs' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(customConfigs:");
        List<gp> list = this.f760a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hb)) {
            return false;
        }
        return m1615a((hb) obj);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1615a(hb hbVar) {
        if (hbVar == null) {
            return false;
        }
        boolean zM1614a = m1614a();
        boolean zM1614a2 = hbVar.m1614a();
        if (!zM1614a) {
            if (!zM1614a2) {
                return true;
            }
        } else {
            if (!zM1614a2 || !this.f760a.equals(hbVar.f760a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hb hbVar) {
        int iA;
        if (!getClass().equals(hbVar.getClass())) {
            return getClass().getName().compareTo(hbVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1614a()).compareTo(Boolean.valueOf(hbVar.m1614a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1614a() && (iA = hq.a(this.f760a, hbVar.f760a)) != 0) {
            return iA;
        }
        return 0;
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1613a();
        hzVar.a(f759a);
        if (this.f760a != null) {
            hzVar.a(a);
            hzVar.a(new hx((byte) 12, this.f760a.size()));
            Iterator<gp> it = this.f760a.iterator();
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
                m1613a();
                return;
            }
            if (hwVarMo1678a.f931a != 1) {
                ic.a(hzVar, b);
            } else if (b == 15) {
                hx hxVarMo1679a = hzVar.mo1679a();
                this.f760a = new ArrayList(hxVarMo1679a.f932a);
                for (int i = 0; i < hxVarMo1679a.f932a; i++) {
                    gp gpVar = new gp();
                    gpVar.a(hzVar);
                    this.f760a.add(gpVar);
                }
                hzVar.i();
            } else {
                ic.a(hzVar, b);
            }
            hzVar.g();
        }
    }
}
