package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes49.dex */
public class gm implements hp<gm, Object>, Serializable, Cloneable {

    /* renamed from: a, reason: collision with other field name */
    public long f620a;

    /* renamed from: a, reason: collision with other field name */
    public gg f621a;

    /* renamed from: a, reason: collision with other field name */
    public String f622a;

    /* renamed from: a, reason: collision with other field name */
    public BitSet f623a = new BitSet(1);

    /* renamed from: a, reason: collision with other field name */
    public static final ie f619a = new ie("DataCollectionItem");
    public static final hw a = new hw("", (byte) 10, 1);
    public static final hw b = new hw("", (byte) 8, 2);
    public static final hw c = new hw("", (byte) 11, 3);

    public int hashCode() {
        return 0;
    }

    public String a() {
        return this.f622a;
    }

    public boolean b() {
        if (this.f621a != null) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.f622a != null) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(collectedAt:");
        sb.append(this.f620a);
        sb.append(", ");
        sb.append("collectionType:");
        gg ggVar = this.f621a;
        if (ggVar == null) {
            sb.append("null");
        } else {
            sb.append(ggVar);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f622a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1549a() {
        return this.f623a.get(0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1548a() throws ia {
        if (this.f621a != null) {
            if (this.f622a != null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Required field 'content' was not present! Struct: ");
            sb.append(toString());
            throw new ia(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Required field 'collectionType' was not present! Struct: ");
        sb2.append(toString());
        throw new ia(StringBuilderCache.release(sb2));
    }

    public gm a(gg ggVar) {
        this.f621a = ggVar;
        return this;
    }

    public gm a(String str) {
        this.f622a = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gm)) {
            return false;
        }
        return m1550a((gm) obj);
    }

    public gm a(long j) {
        this.f620a = j;
        a(true);
        return this;
    }

    public void a(boolean z) {
        this.f623a.set(0, z);
    }

    @Override // com.xiaomi.push.hp
    public void b(hz hzVar) throws ia {
        m1548a();
        hzVar.a(f619a);
        hzVar.a(a);
        hzVar.a(this.f620a);
        hzVar.b();
        if (this.f621a != null) {
            hzVar.a(b);
            hzVar.mo1687a(this.f621a.a());
            hzVar.b();
        }
        if (this.f622a != null) {
            hzVar.a(c);
            hzVar.a(this.f622a);
            hzVar.b();
        }
        hzVar.c();
        hzVar.mo1686a();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gm gmVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(gmVar.getClass())) {
            return getClass().getName().compareTo(gmVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1549a()).compareTo(Boolean.valueOf(gmVar.m1549a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1549a() && (iA3 = hq.a(this.f620a, gmVar.f620a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(gmVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = hq.a(this.f621a, gmVar.f621a)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(gmVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA = hq.a(this.f622a, gmVar.f622a)) != 0) {
            return iA;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1550a(com.xiaomi.push.gm r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            long r3 = r6.f620a
            long r1 = r7.f620a
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Ld
            return r5
        Ld:
            boolean r1 = r6.b()
            boolean r0 = r7.b()
            if (r1 != 0) goto L1a
            if (r0 == 0) goto L27
        L19:
            return r5
        L1a:
            if (r0 == 0) goto L19
            com.xiaomi.push.gg r1 = r6.f621a
            com.xiaomi.push.gg r0 = r7.f621a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L27
            return r5
        L27:
            boolean r1 = r6.c()
            boolean r0 = r7.c()
            if (r1 != 0) goto L34
            if (r0 == 0) goto L41
            return r5
        L34:
            if (r0 == 0) goto L19
            java.lang.String r1 = r6.f622a
            java.lang.String r0 = r7.f622a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L41
            return r5
        L41:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gm.m1550a(com.xiaomi.push.gm):boolean");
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
                    } else if (b2 == 11) {
                        this.f622a = hzVar.mo1683a();
                    } else {
                        ic.a(hzVar, b2);
                    }
                } else if (b2 == 8) {
                    this.f621a = gg.a(hzVar.mo1676a());
                } else {
                    ic.a(hzVar, b2);
                }
            } else if (b2 == 10) {
                this.f620a = hzVar.mo1677a();
                a(true);
            } else {
                ic.a(hzVar, b2);
            }
            hzVar.g();
        }
        hzVar.f();
        if (m1549a()) {
            m1548a();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required field 'collectedAt' was not found in serialized data! Struct: ");
        sb.append(toString());
        throw new ia(StringBuilderCache.release(sb));
    }
}
