package org.eclipse.mat.collect;

/* loaded from: classes49.dex */
public class PrimeFinder {
    public static int findNextPrime(int i) {
        boolean z;
        do {
            i++;
            int iSqrt = (int) Math.sqrt(i);
            z = true;
            for (int i2 = 2; i2 <= iSqrt; i2++) {
                if ((i / i2) * i2 == i) {
                    z = false;
                }
            }
        } while (!z);
        return i;
    }

    public static int findPrevPrime(int i) {
        boolean z;
        do {
            i--;
            int iSqrt = (int) Math.sqrt(i);
            z = true;
            for (int i2 = 2; i2 <= iSqrt; i2++) {
                if ((i / i2) * i2 == i) {
                    z = false;
                }
            }
        } while (!z);
        return i;
    }
}
