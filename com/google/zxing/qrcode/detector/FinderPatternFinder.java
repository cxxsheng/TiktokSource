package com.google.zxing.qrcode.detector;

import X.C1779230wIA;
import X.InterfaceC1779110wHy;
import com.google.zxing.common.BitMatrix;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes30.dex */
public class FinderPatternFinder {
    public static final EstimatedModuleComparator LJFF = new EstimatedModuleComparator();
    public final BitMatrix LIZ;
    public boolean LIZJ;
    public final InterfaceC1779110wHy LJ;
    public final List<C1779230wIA> LIZIZ = new ArrayList();
    public final int[] LIZLLL = new int[5];

    public static final class EstimatedModuleComparator implements Serializable, Comparator<C1779230wIA> {
        public EstimatedModuleComparator() {
        }

        @Override // java.util.Comparator
        public int compare(C1779230wIA c1779230wIA, C1779230wIA c1779230wIA2) {
            return Float.compare(c1779230wIA.LIZJ, c1779230wIA2.LIZJ);
        }
    }

    public final boolean LJ() {
        int size = ((ArrayList) this.LIZIZ).size();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        float fAbs = 0.0f;
        int i = 0;
        float f = 0.0f;
        while (it.hasNext()) {
            C1779230wIA c1779230wIA = (C1779230wIA) it.next();
            if (c1779230wIA.LIZLLL >= 2) {
                i++;
                f += c1779230wIA.LIZJ;
            }
        }
        if (i < 3) {
            return false;
        }
        float f2 = f / size;
        Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
        while (it2.hasNext()) {
            fAbs += Math.abs(((C1779230wIA) it2.next()).LIZJ - f2);
        }
        if (fAbs > f * 0.05f) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    public static boolean LIZJ(int[] iArr) {
        int i = 0;
        int i2 = 0;
        do {
            int i3 = iArr[i];
            if (i3 == 0) {
                return false;
            }
            i2 += i3;
            i++;
        } while (i < 5);
        if (i2 < 7) {
            return false;
        }
        float f = i2 / 7.0f;
        float f2 = f / 2.0f;
        if (Math.abs(f - iArr[0]) >= f2 || Math.abs(f - iArr[1]) >= f2 || Math.abs((f * 3.0f) - iArr[2]) >= 3.0f * f2 || Math.abs(f - iArr[3]) >= f2 || Math.abs(f - iArr[4]) >= f2) {
            return false;
        }
        return true;
    }

    public FinderPatternFinder(BitMatrix bitMatrix, InterfaceC1779110wHy interfaceC1779110wHy) {
        this.LIZ = bitMatrix;
        this.LJ = interfaceC1779110wHy;
    }

    public static float LIZ(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static double LJFF(C1779230wIA c1779230wIA, C1779230wIA c1779230wIA2) {
        double x = c1779230wIA.getX() - c1779230wIA2.getX();
        double y = c1779230wIA.getY() - c1779230wIA2.getY();
        return (x * x) + (y * y);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        r11 = Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0117, code lost:
    
        r2 = Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(int[] r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.LIZLLL(int[], int, int):boolean");
    }
}
