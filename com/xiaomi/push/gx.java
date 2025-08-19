package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class gx implements hp<gx, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public List<gm> f724a;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f723a = new ie("XmPushActionCollectData");
    public static final hw a = new hw("", (byte) 15, 1);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1592a() {
        if (this.f724a != null) {
            return true;
        }
        return false;
    }

    public void a() throws ia {
        if (this.f724a != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'dataCollectionItems' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(dataCollectionItems:");
        List<gm> list = this.f724a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public gx a(List<gm> list) {
        this.f724a = list;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gx)) {
            return false;
        }
        return m1593a((gx) obj);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1593a(gx gxVar) {
        if (gxVar == null) {
            return false;
        }
        boolean zM1592a = m1592a();
        boolean zM1592a2 = gxVar.m1592a();
        if (!zM1592a) {
            if (!zM1592a2) {
                return true;
            }
        } else {
            if (!zM1592a2 || !this.f724a.equals(gxVar.f724a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gx gxVar) {
        int iA;
        if (!getClass().equals(gxVar.getClass())) {
            return getClass().getName().compareTo(gxVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1592a()).compareTo(Boolean.valueOf(gxVar.m1592a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1592a() && (iA = hq.a(this.f724a, gxVar.f724a)) != 0) {
            return iA;
        }
        return 0;
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        a();
        hzVar.a(f723a);
        if (this.f724a != null) {
            hzVar.a(a);
            hzVar.a(new hx((byte) 12, this.f724a.size()));
            Iterator<gm> it = this.f724a.iterator();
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
                a();
                return;
            }
            if (hwVarMo1678a.f931a != 1) {
                ic.a(hzVar, b);
            } else if (b == 15) {
                hx hxVarMo1679a = hzVar.mo1679a();
                this.f724a = new ArrayList(hxVarMo1679a.f932a);
                for (int i = 0; i < hxVarMo1679a.f932a; i++) {
                    gm gmVar = new gm();
                    gmVar.a(hzVar);
                    this.f724a.add(gmVar);
                }
                hzVar.i();
            } else {
                ic.a(hzVar, b);
            }
            hzVar.g();
        }
    }
}
