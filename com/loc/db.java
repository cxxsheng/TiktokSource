package com.loc;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public final class db {
    public eb a;
    public eb b;
    public eh c;
    public a d = new a();
    public final List<eb> e = new ArrayList(3);

    public static class a {
        public byte a;
        public String b;
        public eb c;
        public eb d;
        public eb e;
        public List<eb> f = new ArrayList();
        public List<eb> g = new ArrayList();

        public static boolean a(eb ebVar, eb ebVar2) {
            if (ebVar == null) {
                if (true == (ebVar2 == null)) {
                    return true;
                }
            } else if (ebVar2 != null) {
                if ((ebVar instanceof ed) && (ebVar2 instanceof ed)) {
                    ed edVar = (ed) ebVar;
                    ed edVar2 = (ed) ebVar2;
                    return edVar.j == edVar2.j && edVar.k == edVar2.k;
                }
                if ((ebVar instanceof ec) && (ebVar2 instanceof ec)) {
                    ec ecVar = (ec) ebVar;
                    ec ecVar2 = (ec) ebVar2;
                    return ecVar.l == ecVar2.l && ecVar.k == ecVar2.k && ecVar.j == ecVar2.j;
                }
                if ((ebVar instanceof ee) && (ebVar2 instanceof ee)) {
                    ee eeVar = (ee) ebVar;
                    ee eeVar2 = (ee) ebVar2;
                    return eeVar.j == eeVar2.j && eeVar.k == eeVar2.k;
                }
                if ((ebVar instanceof ef) && (ebVar2 instanceof ef)) {
                    ef efVar = (ef) ebVar;
                    ef efVar2 = (ef) ebVar2;
                    if (efVar.j == efVar2.j && efVar.k == efVar2.k) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }

        public final void a() {
            this.a = (byte) 0;
            this.b = "";
            this.c = null;
            this.d = null;
            this.e = null;
            this.f.clear();
            this.g.clear();
        }

        public final void a(byte b, String str, List<eb> list) {
            a();
            this.a = b;
            this.b = str;
            if (list != null) {
                this.f.addAll(list);
                for (eb ebVar : this.f) {
                    if (ebVar.i) {
                        if (ebVar.h) {
                            this.e = ebVar;
                        }
                    } else if (ebVar.h) {
                        this.d = ebVar;
                    }
                }
            }
            eb ebVar2 = this.d;
            if (ebVar2 == null) {
                ebVar2 = this.e;
            }
            this.c = ebVar2;
        }

        public final String toString() {
            return "CellInfo{radio=" + ((int) this.a) + ", operator='" + this.b + "', mainCell=" + this.c + ", mainOldInterCell=" + this.d + ", mainNewInterCell=" + this.e + ", cells=" + this.f + ", historyMainCellList=" + this.g + '}';
        }
    }

    private void a(a aVar) {
        synchronized (this.e) {
            for (eb ebVar : aVar.f) {
                if (ebVar != null && ebVar.h) {
                    eb ebVarClone = ebVar.clone();
                    ebVarClone.e = SystemClock.elapsedRealtime();
                    a(ebVarClone);
                }
            }
            this.d.g.clear();
            this.d.g.addAll(this.e);
        }
    }

    private void a(eb ebVar) {
        if (ebVar == null) {
            return;
        }
        int size = this.e.size();
        if (size != 0) {
            long jMin = Long.MAX_VALUE;
            int i = -1;
            for (int i2 = 0; i2 < size; i2++) {
                eb ebVar2 = this.e.get(i2);
                if (ebVar.equals(ebVar2)) {
                    int i3 = ebVar.c;
                    if (i3 != ebVar2.c) {
                        ebVar2.e = i3;
                        ebVar2.c = i3;
                        return;
                    }
                    return;
                }
                jMin = Math.min(jMin, ebVar2.e);
                if (jMin == ebVar2.e) {
                    i = i2;
                }
            }
            if (i < 0) {
                return;
            }
            if (size >= 3) {
                if (ebVar.e <= jMin || i >= size) {
                    return;
                }
                this.e.remove(i);
                this.e.add(ebVar);
                return;
            }
        }
        this.e.add(ebVar);
    }

    private boolean a(eh ehVar) {
        float f = ehVar.g;
        return ehVar.a(this.c) > ((double) ((f > 10.0f ? 1 : (f == 10.0f ? 0 : -1)) > 0 ? 2000.0f : (f > 2.0f ? 1 : (f == 2.0f ? 0 : -1)) > 0 ? 500.0f : 100.0f));
    }

    public final a a(eh ehVar, boolean z, byte b, String str, List<eb> list) {
        if (z) {
            this.d.a();
            return null;
        }
        this.d.a(b, str, list);
        if (this.d.c == null) {
            return null;
        }
        if (this.c != null && !a(ehVar) && a.a(this.d.d, this.a) && a.a(this.d.e, this.b)) {
            return null;
        }
        a aVar = this.d;
        this.a = aVar.d;
        this.b = aVar.e;
        this.c = ehVar;
        dx.a(aVar.f);
        a(this.d);
        return this.d;
    }
}
