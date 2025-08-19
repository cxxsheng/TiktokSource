package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.C1881740yxV;
import X.C1881770yxY;
import X.C1G59;
import X.C432510Gqs;
import X.InterfaceC1881720yxT;
import X.InterfaceC1881760yxX;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS75S0001000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public final class InfiniMusicBeatManager implements InterfaceC1881720yxT {
    public final MutableLiveData<Integer> LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public C1881740yxV LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public C1881770yxY LJIJ;
    public InterfaceC1881760yxX LJIJI;
    public int LJI = -1;
    public final ArrayList<Integer> LJII = new ArrayList<>();
    public List<Integer> LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
    public int LJIIIZ = -1;
    public int LJIIJ = -1;
    public int LJIIJJI = -1;
    public int LJIIL = -1;
    public boolean LJIIZILJ = true;

    @Override // X.InterfaceC1881720yxT
    public final void LIZJ() {
        this.LJI = -1;
        this.LJIIJJI = -1;
        this.LJIIL = -1;
    }

    @Override // X.InterfaceC1881720yxT
    public final boolean LIZ() {
        int i = this.LJIIJ;
        int i2 = this.LJIIIZ;
        if (i2 >= 0 && i2 < i && (!this.LJIIIIZZ.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1881720yxT
    public final void LJ(InterfaceC1881760yxX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIJI = listener;
    }

    @Override // X.InterfaceC1881720yxT
    public final void LJI(boolean z) {
        if (z) {
            LIZJ();
        }
        this.LJIILL = z;
    }

    public InfiniMusicBeatManager(MutableLiveData<Integer> mutableLiveData) {
        this.LIZ = mutableLiveData;
    }

    @Override // X.InterfaceC1881720yxT
    public final void LJII(List<Integer> list) {
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[IMBM:updateBeatPointList] points: ");
        sb.append(list);
        C1G59.LJI(c432510Gqs, StringBuilderCache.release(sb));
        this.LJII.clear();
        if (list != null && !list.isEmpty()) {
            this.LJII.addAll(list);
            this.LJIILLIIL = true;
        }
    }

    public final void LJIIJ(boolean z) {
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[IMBM:onMusicProgress] exit loop info -> point:");
        sb.append(this.LJIILIIL);
        sb.append(" newPointTime:");
        sb.append(this.LJIIL);
        sb.append(" lastPointTime:");
        sb.append(this.LJIIJJI);
        sb.append(" loopCount:");
        sb.append(this.LJFF);
        sb.append(" final:");
        sb.append(z);
        sb.append(" loopChecked:");
        sb.append(this.LJ);
        sb.append(" musicloop:");
        sb.append(this.LIZJ);
        sb.append(" stickloop:");
        sb.append(this.LIZIZ);
        sb.append(" stop:");
        sb.append(this.LIZLLL);
        C1G59.LJI(c432510Gqs, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1881720yxT
    public final void LJFF(int i, C1881740yxV beat) {
        Intrinsics.checkNotNullParameter(beat, "beat");
        this.LJIILJJIL = true;
        this.LJ = false;
        this.LJFF = 0;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJIIJJI = i;
        this.LJI = i;
        this.LJIIL = beat.LIZ;
        this.LJIILIIL = beat;
        InterfaceC1881760yxX interfaceC1881760yxX = this.LJIJI;
        if (interfaceC1881760yxX != null) {
            interfaceC1881760yxX.LIZIZ(beat.LIZIZ);
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[IMBM:manualUpdateNext] manual Update -> beatPoint:");
        sb.append(this.LJIILIIL);
        C1G59.LJI(c432510Gqs, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1881720yxT
    public final void LIZLLL(int i, int i2) {
        boolean z;
        if (i == this.LJIIIZ && i2 == this.LJIIJ) {
            z = true;
        } else {
            z = false;
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[IMBM:updateBeatInfo] start:");
        sb.append(i);
        sb.append(", end:");
        sb.append(i2);
        sb.append(" change:");
        sb.append(!z);
        sb.append(" beat:");
        sb.append(this.LJIILLIIL);
        C1G59.LJI(c432510Gqs, StringBuilderCache.release(sb));
        if (z) {
            if (this.LJIILLIIL) {
                ArrayList<Integer> arrayList = this.LJII;
                ArrayList arrayList2 = new ArrayList();
                Iterator<Integer> it = arrayList.iterator();
                while (it.hasNext()) {
                    Integer next = it.next();
                    int iIntValue = next.intValue();
                    int i3 = this.LJIIIZ;
                    if (iIntValue <= this.LJIIJ && i3 <= iIntValue) {
                        arrayList2.add(next);
                    }
                }
                this.LJIIIIZZ = arrayList2;
                this.LJIILLIIL = false;
                this.LJIIZILJ = true;
                return;
            }
            return;
        }
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        ArrayList<Integer> arrayList3 = this.LJII;
        ArrayList arrayList4 = new ArrayList();
        Iterator<Integer> it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Integer next2 = it2.next();
            int iIntValue2 = next2.intValue();
            int i4 = this.LJIIIZ;
            if (iIntValue2 <= this.LJIIJ && i4 <= iIntValue2) {
                arrayList4.add(next2);
            }
        }
        this.LJIIIIZZ = arrayList4;
        LIZJ();
        this.LJIIZILJ = true;
    }

    public final void LJIIIZ(int i, int i2, String str) {
        this.LJIILIIL = LIZIZ(this.LJIIJJI, i2, i);
        this.LJIJ = new C1881770yxY(str, i, i2, this.LJIIJJI);
        C1881740yxV c1881740yxV = this.LJIILIIL;
        Intrinsics.checkNotNull(c1881740yxV);
        int i3 = c1881740yxV.LIZ;
        this.LJIIL = i3;
        this.LJIIZILJ = false;
        MutableLiveData<Integer> mutableLiveData = this.LIZ;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Integer.valueOf(i3));
        }
    }

    @Override // X.InterfaceC1881720yxT
    public final C1881740yxV LIZIZ(int i, int i2, int i3) {
        int i4;
        int i5;
        int iIntValue;
        boolean z = false;
        if (i3 <= i2 && LIZ()) {
            int i6 = this.LJIIJ;
            int i7 = this.LJIIIZ;
            int i8 = i6 - i7;
            int iCoerceIn = RangesKt___RangesKt.coerceIn(i, i7, i6);
            int i9 = this.LJIIIZ;
            int i10 = (((iCoerceIn - i9) + i2) % i8) + i9;
            int i11 = this.LJIIJ - iCoerceIn;
            if (i3 <= i11) {
                i9 = iCoerceIn;
                i4 = 0;
                i5 = 0;
            } else {
                i4 = ((i3 - i11) / i8) + 1;
                i5 = (i4 * i8) + i11;
            }
            while (i5 <= i2) {
                List<Integer> list = this.LJIIIIZZ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Number) obj).intValue() > i9) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    int iIntValue2 = ((Number) it.next()).intValue();
                    int i12 = iIntValue2 - i9;
                    ALambdaS75S0001000_37 aLambdaS75S0001000_37 = new ALambdaS75S0001000_37(i12, 0);
                    ALambdaS75S0001000_37 aLambdaS75S0001000_372 = new ALambdaS75S0001000_37(i11 + i12 + ((i4 - 1) * i8), 1);
                    if (i4 == 0) {
                        iIntValue = ((Number) aLambdaS75S0001000_37.invoke()).intValue();
                    } else {
                        iIntValue = ((Number) aLambdaS75S0001000_372.invoke()).intValue();
                    }
                    if (iIntValue > i2) {
                        if (i4 > 0) {
                            z = true;
                        }
                        return new C1881740yxV(i10, i2, z, i4);
                    }
                    if (i3 <= iIntValue && iIntValue <= i2) {
                        if (i4 > 0) {
                            z = true;
                        }
                        return new C1881740yxV(iIntValue2, iIntValue, z, i4);
                    }
                }
                i9 = this.LJIIIZ;
                i5 = (i4 * i8) + i11;
                i4++;
            }
            if (i4 > 0) {
                z = true;
            }
            return new C1881740yxV(i10, i2, z, i4 - 1);
        }
        return new C1881740yxV(i + i2, i2, false, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    @Override // X.InterfaceC1881720yxT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r7, X.C1881770yxY r8, X.C1881770yxY r9) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniMusicBeatManager.LJIIIIZZ(int, X.0yxY, X.0yxY):void");
    }
}
