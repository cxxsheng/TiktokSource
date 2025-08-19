package com.loc;

import android.os.SystemClock;
import com.loc.db;
import java.nio.charset.CharacterCodingException;
import java.util.List;

/* loaded from: classes41.dex */
public final class cy extends cx {
    public cy() {
        super(2048);
    }

    private int a(long j, List<ei> list) throws CharacterCodingException {
        b(list);
        int size = list.size();
        if (size <= 0) {
            return -1;
        }
        int[] iArr = new int[size];
        int i = 0;
        do {
            ei eiVar = list.get(i);
            int iA = this.a.a(eiVar.b);
            long j2 = eiVar.a;
            iArr[i] = du.a(this.a, j2 == j && j2 != -1, j2, (short) eiVar.c, iA, eiVar.g, (short) eiVar.d);
            i++;
        } while (i < size);
        return dt.a(this.a, dt.a(this.a, iArr));
    }

    private int a(db.a aVar) throws CharacterCodingException {
        int iA;
        int i;
        cz czVar;
        int i2;
        int i3;
        int iA2;
        byte b;
        int i4;
        a(aVar.f);
        int size = aVar.f.size();
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            eb ebVar = aVar.f.get(i5);
            if (ebVar instanceof ed) {
                ed edVar = (ed) ebVar;
                iA2 = !edVar.i ? Cdo.a(this.a, edVar.j, edVar.k, edVar.c, edVar.l) : Cdo.a(this.a, edVar.b(), edVar.c(), edVar.j, edVar.k, edVar.c, edVar.f8235m, edVar.n, edVar.d, edVar.l);
                i4 = -1;
                b = 1;
            } else {
                if (ebVar instanceof ee) {
                    ee eeVar = (ee) ebVar;
                    iA2 = dp.a(this.a, eeVar.b(), eeVar.c(), eeVar.j, eeVar.k, eeVar.l, eeVar.c, eeVar.f8236m, eeVar.d);
                    b = 3;
                } else if (ebVar instanceof ec) {
                    ec ecVar = (ec) ebVar;
                    boolean z = ecVar.i;
                    cz czVar2 = this.a;
                    int i6 = ecVar.j;
                    int i7 = ecVar.k;
                    int i8 = ecVar.l;
                    int i9 = ecVar.f8234m;
                    int i10 = ecVar.n;
                    int i11 = ecVar.c;
                    iA2 = !z ? di.a(czVar2, i6, i7, i8, i9, i10, i11) : di.a(czVar2, i6, i7, i8, i9, i10, i11, ecVar.d);
                    b = 2;
                } else {
                    if (!(ebVar instanceof ef)) {
                        return -1;
                    }
                    ef efVar = (ef) ebVar;
                    iA2 = ds.a(this.a, efVar.b(), efVar.c(), efVar.j, efVar.k, efVar.l, efVar.c, efVar.f8237m, efVar.d);
                    b = 4;
                }
                i4 = -1;
            }
            if (iA2 == i4) {
                return i4;
            }
            iArr[i5] = dl.a(this.a, ebVar.h ? (byte) 1 : (byte) 0, ebVar.i ? (byte) 1 : (byte) 0, (short) ebVar.g, b, iA2);
        }
        int iA3 = this.a.a(aVar.b);
        int iA4 = dj.a(this.a, iArr);
        int size2 = aVar.g.size();
        int[] iArr2 = new int[size2];
        for (int i12 = 0; i12 < size2; i12++) {
            eb ebVar2 = aVar.g.get(i12);
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - ebVar2.e) / 1000;
            if (jElapsedRealtime > 32767 || jElapsedRealtime < 0) {
                jElapsedRealtime = 32767;
            }
            if (ebVar2 instanceof ed) {
                ed edVar2 = (ed) ebVar2;
                czVar = this.a;
                i2 = edVar2.j;
                i3 = edVar2.k;
            } else if (ebVar2 instanceof ee) {
                ee eeVar2 = (ee) ebVar2;
                czVar = this.a;
                i2 = eeVar2.j;
                i3 = eeVar2.k;
            } else {
                if (ebVar2 instanceof ec) {
                    ec ecVar2 = (ec) ebVar2;
                    iA = dq.a(this.a, ecVar2.j, ecVar2.k, ecVar2.l, (short) jElapsedRealtime);
                    i = 2;
                } else if (ebVar2 instanceof ef) {
                    ef efVar2 = (ef) ebVar2;
                    czVar = this.a;
                    i2 = efVar2.j;
                    i3 = efVar2.k;
                } else {
                    iA = 0;
                    i = 0;
                }
                iArr2[i12] = dk.a(this.a, (byte) i, iA);
            }
            iA = dr.a(czVar, i2, i3, (short) jElapsedRealtime);
            i = 1;
            iArr2[i12] = dk.a(this.a, (byte) i, iA);
        }
        return dj.a(this.a, iA3, aVar.a, iA4, dj.b(this.a, iArr2));
    }

    private int a(eh ehVar) {
        return dn.a(this.a, ehVar.c, ehVar.k, (int) (ehVar.e * 1000000.0d), (int) (ehVar.d * 1000000.0d), (int) ehVar.f, (int) ehVar.i, (int) ehVar.g, (short) ehVar.h, ehVar.l);
    }

    public static void a(List<eb> list) {
        int i;
        int i2;
        if (list == null || list.size() == 0) {
            return;
        }
        for (eb ebVar : list) {
            if (ebVar instanceof ed) {
                ed edVar = (ed) ebVar;
                i = edVar.j;
                i2 = edVar.k;
            } else if (ebVar instanceof ee) {
                ee eeVar = (ee) ebVar;
                i = eeVar.j;
                i2 = eeVar.k;
            } else if (ebVar instanceof ef) {
                ef efVar = (ef) ebVar;
                i = efVar.j;
                i2 = efVar.k;
            } else if (ebVar instanceof ec) {
                ec ecVar = (ec) ebVar;
                i = ecVar.k;
                i2 = ecVar.l;
            }
            ebVar.g = dx.a(dx.a(i, i2));
        }
    }

    public static void b(List<ei> list) {
        for (ei eiVar : list) {
            eiVar.g = dx.b(eiVar.a);
        }
    }

    public final byte[] a(eh ehVar, db.a aVar, long j, List<ei> list) {
        List<eb> list2;
        a();
        try {
            int iA = a(ehVar);
            int iA2 = -1;
            int iA3 = (aVar == null || (list2 = aVar.f) == null || list2.size() <= 0) ? -1 : a(aVar);
            if (list != null && list.size() > 0) {
                iA2 = a(j, list);
            }
            dg.a(this.a);
            dg.a(this.a, iA);
            if (iA3 > 0) {
                dg.c(this.a, iA3);
            }
            if (iA2 > 0) {
                dg.b(this.a, iA2);
            }
            this.a.c(dg.b(this.a));
            return this.a.c();
        } catch (Throwable th) {
            el.a(th);
            return null;
        }
    }
}
