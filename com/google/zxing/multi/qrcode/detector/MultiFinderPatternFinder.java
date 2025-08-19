package com.google.zxing.multi.qrcode.detector;

import X.C1779230wIA;
import X.C1779240wIB;
import X.InterfaceC1779110wHy;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes30.dex */
public final class MultiFinderPatternFinder extends FinderPatternFinder {
    public static final C1779240wIB[] LJI = new C1779240wIB[0];
    public static final C1779230wIA[] LJII = new C1779230wIA[0];
    public static final C1779230wIA[][] LJIIIIZZ = new C1779230wIA[0][];

    public static final class ModuleSizeComparator implements Serializable, Comparator<C1779230wIA> {
        public ModuleSizeComparator() {
        }

        @Override // java.util.Comparator
        public int compare(C1779230wIA c1779230wIA, C1779230wIA c1779230wIA2) {
            double d = c1779230wIA2.LIZJ - c1779230wIA.LIZJ;
            if (d < 0.0d) {
                return -1;
            }
            if (d > 0.0d) {
                return 1;
            }
            return 0;
        }
    }

    public MultiFinderPatternFinder(BitMatrix bitMatrix, InterfaceC1779110wHy interfaceC1779110wHy) {
        super(bitMatrix, interfaceC1779110wHy);
    }
}
