package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class ej implements hp<ej, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public String f474a;

    /* renamed from: a, reason: collision with other field name */
    public List<ei> f475a;

    /* renamed from: b, reason: collision with other field name */
    public String f476b;

    /* renamed from: a, reason: collision with other field name */
    public static final ie f473a = new ie("StatsEvents");
    public static final hw a = new hw("", (byte) 11, 1);
    public static final hw b = new hw("", (byte) 11, 2);
    public static final hw c = new hw("", (byte) 15, 3);

    public int hashCode() {
        return 0;
    }

    public ej() {
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1451a() {
        if (this.f474a != null) {
            return true;
        }
        return false;
    }

    public boolean b() {
        if (this.f476b != null) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.f475a != null) {
            return true;
        }
        return false;
    }

    public void a() throws ia {
        if (this.f474a != null) {
            if (this.f475a != null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Required field 'events' was not present! Struct: ");
            sb.append(toString());
            throw new ia(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Required field 'uuid' was not present! Struct: ");
        sb2.append(toString());
        throw new ia(StringBuilderCache.release(sb2));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(uuid:");
        String str = this.f474a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f476b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("events:");
        List<ei> list = this.f475a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }

    public ej a(String str) {
        this.f476b = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ej)) {
            return false;
        }
        return m1452a((ej) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1452a(com.xiaomi.push.ej r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 != 0) goto L4
            return r2
        L4:
            boolean r1 = r3.m1451a()
            boolean r0 = r4.m1451a()
            if (r1 != 0) goto L11
            if (r0 == 0) goto L1e
        L10:
            return r2
        L11:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f474a
            java.lang.String r0 = r4.f474a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1e
            return r2
        L1e:
            boolean r1 = r3.b()
            boolean r0 = r4.b()
            if (r1 != 0) goto L2b
            if (r0 == 0) goto L38
            return r2
        L2b:
            if (r0 == 0) goto L10
            java.lang.String r1 = r3.f476b
            java.lang.String r0 = r4.f476b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L38
            return r2
        L38:
            boolean r1 = r3.c()
            boolean r0 = r4.c()
            if (r1 != 0) goto L45
            if (r0 == 0) goto L52
            return r2
        L45:
            if (r0 == 0) goto L10
            java.util.List<com.xiaomi.push.ei> r1 = r3.f475a
            java.util.List<com.xiaomi.push.ei> r0 = r4.f475a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L52
            return r2
        L52:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ej.m1452a(com.xiaomi.push.ej):boolean");
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        a();
        hzVar.a(f473a);
        if (this.f474a != null) {
            hzVar.a(a);
            hzVar.a(this.f474a);
            hzVar.b();
        }
        if (this.f476b != null && b()) {
            hzVar.a(b);
            hzVar.a(this.f476b);
            hzVar.b();
        }
        if (this.f475a != null) {
            hzVar.a(c);
            hzVar.a(new hx((byte) 12, this.f475a.size()));
            Iterator<ei> it = this.f475a.iterator();
            while (it.hasNext()) {
                it.next().b(hzVar);
            }
            hzVar.e();
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ej ejVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(ejVar.getClass())) {
            return getClass().getName().compareTo(ejVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1451a()).compareTo(Boolean.valueOf(ejVar.m1451a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1451a() && (iA3 = hq.a(this.f474a, ejVar.f474a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ejVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = hq.a(this.f476b, ejVar.f476b)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ejVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA = hq.a(this.f475a, ejVar.f475a)) != 0) {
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
                a();
                return;
            }
            short s = hwVarMo1678a.f931a;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        ic.a(hzVar, b2);
                    } else if (b2 == 15) {
                        hx hxVarMo1679a = hzVar.mo1679a();
                        this.f475a = new ArrayList(hxVarMo1679a.f932a);
                        for (int i = 0; i < hxVarMo1679a.f932a; i++) {
                            ei eiVar = new ei();
                            eiVar.a(hzVar);
                            this.f475a.add(eiVar);
                        }
                        hzVar.i();
                    } else {
                        ic.a(hzVar, b2);
                    }
                } else if (b2 == 11) {
                    this.f476b = hzVar.mo1683a();
                } else {
                    ic.a(hzVar, b2);
                }
            } else if (b2 == 11) {
                this.f474a = hzVar.mo1683a();
            } else {
                ic.a(hzVar, b2);
            }
            hzVar.g();
        }
    }

    public ej(String str, List<ei> list) {
        this();
        this.f474a = str;
        this.f475a = list;
    }
}
