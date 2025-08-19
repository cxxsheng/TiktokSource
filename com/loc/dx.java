package com.loc;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public final class dx {

    public static class a implements dv {
        public int a;
        public int b;
        public int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        @Override // com.loc.dv
        public final long a() {
            return dx.a(this.a, this.b);
        }

        @Override // com.loc.dv
        public final int b() {
            return this.c;
        }
    }

    public static class b implements dv {
        public long a;
        public int b;

        public b(long j, int i) {
            this.a = j;
            this.b = i;
        }

        @Override // com.loc.dv
        public final long a() {
            return this.a;
        }

        @Override // com.loc.dv
        public final int b() {
            return this.b;
        }
    }

    public static long a(int i, int i2) {
        return (i2 & 4294967295L) | ((i & 4294967295L) << 32);
    }

    public static synchronized short a(long j) {
        return dw.a().a(j);
    }

    public static synchronized void a(List<eb> list) {
        a aVar;
        if (list != null) {
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList(list.size());
                for (eb ebVar : list) {
                    if (ebVar instanceof ed) {
                        ed edVar = (ed) ebVar;
                        aVar = new a(edVar.j, edVar.k, edVar.c);
                    } else if (ebVar instanceof ee) {
                        ee eeVar = (ee) ebVar;
                        aVar = new a(eeVar.j, eeVar.k, eeVar.c);
                    } else if (ebVar instanceof ef) {
                        ef efVar = (ef) ebVar;
                        aVar = new a(efVar.j, efVar.k, efVar.c);
                    } else if (ebVar instanceof ec) {
                        ec ecVar = (ec) ebVar;
                        aVar = new a(ecVar.k, ecVar.l, ecVar.c);
                    }
                    arrayList.add(aVar);
                }
                dw.a().a(arrayList);
            }
        }
    }

    public static synchronized short b(long j) {
        return dw.a().b(j);
    }

    public static synchronized void b(List<ei> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList(list.size());
                for (ei eiVar : list) {
                    arrayList.add(new b(eiVar.a, eiVar.c));
                }
                dw.a().b(arrayList);
            }
        }
    }
}
