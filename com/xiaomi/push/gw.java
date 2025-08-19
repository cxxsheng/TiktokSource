package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class gw implements hp<gw, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public int f720a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f721a = new BitSet(2);

    /* renamed from: b, reason: collision with other field name */
    public int f722b;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f719a = new ie("XmPushActionCheckClientInfo");
    public static final hw a = new hw("", (byte) 8, 1);
    public static final hw b = new hw("", (byte) 8, 2);

    public void a() {
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1590a() {
        return this.f721a.get(0);
    }

    public boolean b() {
        return this.f721a.get(1);
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f720a + ", pluginConfigVersion:" + this.f722b + ")";
    }

    public gw a(int i) {
        this.f720a = i;
        a(true);
        return this;
    }

    public gw b(int i) {
        this.f722b = i;
        b(true);
        return this;
    }

    public void a(boolean z) {
        this.f721a.set(0, z);
    }

    public void b(boolean z) {
        this.f721a.set(1, z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gw)) {
            return false;
        }
        return m1591a((gw) obj);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1591a(gw gwVar) {
        if (gwVar == null || this.f720a != gwVar.f720a || this.f722b != gwVar.f722b) {
            return false;
        }
        return true;
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) {
        a();
        hzVar.a(f719a);
        hzVar.a(a);
        hzVar.mo1687a(this.f720a);
        hzVar.b();
        hzVar.a(b);
        hzVar.mo1687a(this.f722b);
        hzVar.b();
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gw gwVar) {
        int iA;
        int iA2;
        if (!getClass().equals(gwVar.getClass())) {
            return getClass().getName().compareTo(gwVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1590a()).compareTo(Boolean.valueOf(gwVar.m1590a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1590a() && (iA2 = hq.a(this.f720a, gwVar.f720a)) != 0) {
            return iA2;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gwVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA = hq.a(this.f722b, gwVar.f722b)) != 0) {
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
                    ic.a(hzVar, b2);
                } else if (b2 == 8) {
                    this.f722b = hzVar.mo1676a();
                    b(true);
                } else {
                    ic.a(hzVar, b2);
                }
            } else if (b2 == 8) {
                this.f720a = hzVar.mo1676a();
                a(true);
            } else {
                ic.a(hzVar, b2);
            }
            hzVar.g();
        }
        hzVar.f();
        if (m1590a()) {
            if (b()) {
                a();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Required field 'pluginConfigVersion' was not found in serialized data! Struct: ");
            sb.append(toString());
            throw new ia(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Required field 'miscConfigVersion' was not found in serialized data! Struct: ");
        sb2.append(toString());
        throw new ia(StringBuilderCache.release(sb2));
    }
}
