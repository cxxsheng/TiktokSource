package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class gh implements hp<gh, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public List<gi> f599a;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f598a = new ie("ClientUploadData");
    public static final hw a = new hw("", (byte) 15, 1);

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1536a() {
        if (this.f599a != null) {
            return true;
        }
        return false;
    }

    public int a() {
        List<gi> list = this.f599a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(uploadDataItems:");
        List<gi> list = this.f599a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1535a() throws ia {
        if (this.f599a != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'uploadDataItems' was not present! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gh)) {
            return false;
        }
        return m1537a((gh) obj);
    }

    public void a(gi giVar) {
        if (this.f599a == null) {
            this.f599a = new ArrayList();
        }
        this.f599a.add(giVar);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gh ghVar) {
        int iA;
        if (!getClass().equals(ghVar.getClass())) {
            return getClass().getName().compareTo(ghVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1536a()).compareTo(Boolean.valueOf(ghVar.m1536a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1536a() && (iA = hq.a(this.f599a, ghVar.f599a)) != 0) {
            return iA;
        }
        return 0;
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1535a();
        hzVar.a(f598a);
        if (this.f599a != null) {
            hzVar.a(a);
            hzVar.a(new hx((byte) 12, this.f599a.size()));
            Iterator<gi> it = this.f599a.iterator();
            while (it.hasNext()) {
                it.next().b(hzVar);
            }
            hzVar.e();
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1537a(gh ghVar) {
        if (ghVar == null) {
            return false;
        }
        boolean zM1536a = m1536a();
        boolean zM1536a2 = ghVar.m1536a();
        if (!zM1536a) {
            if (!zM1536a2) {
                return true;
            }
        } else {
            if (!zM1536a2 || !this.f599a.equals(ghVar.f599a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.xiaomi.push.hp
    public void a(hz hzVar) throws ia {
        hzVar.mo1682a();
        while (true) {
            hw hwVarMo1678a = hzVar.mo1678a();
            byte b = hwVarMo1678a.a;
            if (b == 0) {
                hzVar.f();
                m1535a();
                return;
            }
            if (hwVarMo1678a.f931a != 1) {
                ic.a(hzVar, b);
            } else if (b == 15) {
                hx hxVarMo1679a = hzVar.mo1679a();
                this.f599a = new ArrayList(hxVarMo1679a.f932a);
                for (int i = 0; i < hxVarMo1679a.f932a; i++) {
                    gi giVar = new gi();
                    giVar.a(hzVar);
                    this.f599a.add(giVar);
                }
                hzVar.i();
            } else {
                ic.a(hzVar, b);
            }
            hzVar.g();
        }
    }
}
