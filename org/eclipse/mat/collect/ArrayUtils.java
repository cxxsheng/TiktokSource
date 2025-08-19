package org.eclipse.mat.collect;

/* loaded from: classes49.dex */
public class ArrayUtils {
    public static void sort(int[] iArr, int[] iArr2) {
        hybridsort(iArr, iArr2, 0, iArr.length - 1);
    }

    public static void sortDesc(long[] jArr, int[] iArr) {
        hybridsortDesc(jArr, iArr, null, null, 0, jArr.length - 1);
    }

    public static void sort(int[] iArr, int[] iArr2, int i, int i2) {
        hybridsort(iArr, iArr2, i, (i2 + i) - 1);
    }

    public static void sortDesc(long[] jArr, int[] iArr, long[] jArr2, int[] iArr2) {
        hybridsortDesc(jArr, iArr, jArr2, iArr2, 0, jArr.length - 1);
    }

    public static int median(int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[i];
        int i5 = iArr[i2];
        int i6 = iArr[i3];
        if (i4 < i5) {
            if (i5 <= i6) {
                return i2;
            }
            if (i4 < i6) {
                return i3;
            }
            return i;
        }
        if (i4 <= i6) {
            return i;
        }
        if (i5 < i6) {
            return i3;
        }
        return i2;
    }

    public static void swap(int[] iArr, int[] iArr2, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = iArr2[i];
        iArr2[i] = iArr2[i2];
        iArr2[i2] = i4;
    }

    public static void hybridsort(int[] iArr, int[] iArr2, int i, int i2) {
        while (true) {
            int i3 = i2 - i;
            if (i3 >= 1) {
                if (i3 < 5000000) {
                    radixsort(iArr, iArr2, i, i3 + 1);
                    return;
                }
                int[] iArrSplit = split(iArr, iArr2, i, i2);
                int i4 = iArrSplit[0];
                int i5 = i4 - i;
                int i6 = iArrSplit[1];
                if (i5 <= i2 - i6) {
                    hybridsort(iArr, iArr2, i, i4 - 1);
                    i = iArrSplit[1] + 1;
                } else {
                    hybridsort(iArr, iArr2, i6 + 1, i2);
                    i2 = iArrSplit[0] - 1;
                }
            } else {
                return;
            }
        }
    }

    public static int median(long[] jArr, int i, int i2, int i3) {
        long j = jArr[i];
        long j2 = jArr[i2];
        long j3 = jArr[i3];
        if (j < j2) {
            if (j2 <= j3) {
                return i2;
            }
            if (j < j3) {
                return i3;
            }
            return i;
        }
        if (j <= j3) {
            return i;
        }
        if (j2 < j3) {
            return i3;
        }
        return i2;
    }

    public static void radixsort(int[] iArr, int[] iArr2, int i, int i2) {
        int[] iArr3 = new int[i2];
        int[] iArr4 = new int[i2];
        countsort(iArr, iArr3, iArr2, iArr4, i, 0, i2, 0);
        countsort(iArr3, iArr, iArr4, iArr2, 0, i, i2, 1);
        countsort(iArr, iArr3, iArr2, iArr4, i, 0, i2, 2);
        countsort(iArr3, iArr, iArr4, iArr2, 0, i, i2, 3);
    }

    public static int[] split(int[] iArr, int[] iArr2, int i, int i2) {
        int iMedian = median(iArr, i, i2, ((i2 - i) >> 1) + i);
        int i3 = iArr[iMedian];
        swap(iArr, iArr2, i, iMedian);
        int i4 = i;
        int i5 = 0;
        for (int i6 = i + 1; i6 <= i2; i6++) {
            int i7 = iArr[i6];
            if (i7 < i3) {
                i4++;
                swap(iArr, iArr2, i4, i6);
                if (i5 > 0) {
                    swap(iArr, iArr2, i4 + i5, i6);
                }
            } else if (i7 == i3) {
                i5++;
                swap(iArr, iArr2, i4 + i5, i6);
            }
        }
        swap(iArr, iArr2, i, i4);
        return new int[]{i4, i4 + i5};
    }

    public static void swap(long[] jArr, int[] iArr, int i, int i2) {
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }

    public static int[] splitDesc(long[] jArr, int[] iArr, int i, int i2) {
        int iMedian = median(jArr, i, i2, ((i2 - i) >> 1) + i);
        long j = jArr[iMedian];
        swap(jArr, iArr, i, iMedian);
        int i3 = i;
        int i4 = 0;
        for (int i5 = i + 1; i5 <= i2; i5++) {
            long j2 = jArr[i5];
            if (j2 > j) {
                i3++;
                swap(jArr, iArr, i3, i5);
                if (i4 > 0) {
                    swap(jArr, iArr, i3 + i4, i5);
                }
            } else if (j2 == j) {
                i4++;
                swap(jArr, iArr, i3 + i4, i5);
            }
        }
        swap(jArr, iArr, i, i3);
        return new int[]{i3, i3 + i4};
    }

    public static void hybridsortDesc(long[] jArr, int[] iArr, long[] jArr2, int[] iArr2, int i, int i2) {
        int i3 = i2;
        int i4 = i;
        while (true) {
            int i5 = i3 - i4;
            if (i5 >= 1) {
                if (i5 < 5000000) {
                    if (i5 < 12) {
                        for (int i6 = i4; i6 <= i3; i6++) {
                            for (int i7 = i6; i7 > i4; i7--) {
                                int i8 = i7 - 1;
                                if (jArr[i8] < jArr[i7]) {
                                    swap(jArr, iArr, i7, i8);
                                }
                            }
                        }
                        return;
                    }
                    radixsortDesc(jArr, iArr, jArr2, iArr2, i4, i5 + 1);
                    return;
                }
                int[] iArrSplitDesc = splitDesc(jArr, iArr, i4, i3);
                int i9 = iArrSplitDesc[0];
                int i10 = i9 - i4;
                int i11 = iArrSplitDesc[1];
                if (i10 <= i3 - i11) {
                    hybridsortDesc(jArr, iArr, jArr2, iArr2, i4, i9 - 1);
                    i4 = iArrSplitDesc[1] + 1;
                } else {
                    hybridsortDesc(jArr, iArr, jArr2, iArr2, i11 + 1, i3);
                    i3 = iArrSplitDesc[0] - 1;
                }
            } else {
                return;
            }
        }
    }

    public static void radixsortDesc(long[] jArr, int[] iArr, long[] jArr2, int[] iArr2, int i, int i2) {
        int[] iArr3 = iArr2;
        long[] jArr3 = jArr2;
        if (jArr3 == null) {
            jArr3 = new long[i2];
        }
        if (iArr3 == null) {
            iArr3 = new int[i2];
        }
        countsortDesc(jArr, jArr3, iArr, iArr3, i, 0, i2, 0);
        countsortDesc(jArr3, jArr, iArr3, iArr, 0, i, i2, 1);
        countsortDesc(jArr, jArr3, iArr, iArr3, i, 0, i2, 2);
        countsortDesc(jArr3, jArr, iArr3, iArr, 0, i, i2, 3);
        countsortDesc(jArr, jArr3, iArr, iArr3, i, 0, i2, 4);
        countsortDesc(jArr3, jArr, iArr3, iArr, 0, i, i2, 5);
        countsortDesc(jArr, jArr3, iArr, iArr3, i, 0, i2, 6);
        countsortDesc(jArr3, jArr, iArr3, iArr, 0, i, i2, 7);
    }

    public static void countsort(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i, int i2, int i3, int i4) {
        int i5;
        int[] iArr5 = new int[256];
        int[] iArr6 = new int[256];
        int i6 = i4 * 8;
        int i7 = i3 + i;
        int i8 = i;
        while (true) {
            i5 = 1;
            if (i8 >= i7) {
                break;
            }
            int i9 = 255 & (iArr[i8] >> i6);
            iArr5[i9] = iArr5[i9] + 1;
            i8++;
        }
        if (i4 == 3) {
            int i10 = 129;
            do {
                int i11 = i10 - 1;
                iArr6[i10] = iArr6[i11] + iArr5[i11];
                i10++;
            } while (i10 < 256);
            iArr6[0] = iArr6[255] + iArr5[255];
            do {
                int i12 = i5 - 1;
                iArr6[i5] = iArr6[i12] + iArr5[i12];
                i5++;
            } while (i5 < 128);
        } else {
            do {
                int i13 = i5 - 1;
                iArr6[i5] = iArr6[i13] + iArr5[i13];
                i5++;
            } while (i5 < 256);
        }
        while (i < i7) {
            int i14 = (iArr[i] >> i6) & 255;
            iArr4[iArr6[i14] + i2] = iArr3[i];
            int i15 = iArr6[i14];
            iArr6[i14] = i15 + 1;
            iArr2[i15 + i2] = iArr[i];
            i++;
        }
    }

    public static void countsortDesc(long[] jArr, long[] jArr2, int[] iArr, int[] iArr2, int i, int i2, int i3, int i4) {
        int[] iArr3 = new int[256];
        int[] iArr4 = new int[256];
        int i5 = i4 * 8;
        int i6 = i + i3;
        for (int i7 = i; i7 < i6; i7++) {
            int i8 = (int) (255 & (jArr[i7] >> i5));
            iArr3[i8] = iArr3[i8] + 1;
        }
        int i9 = 254;
        if (i4 == 7) {
            int i10 = 126;
            do {
                int i11 = i10 + 1;
                iArr4[i10] = iArr4[i11] + iArr3[i11];
                i10--;
            } while (i10 >= 0);
            iArr4[255] = iArr4[0] + iArr3[0];
            do {
                int i12 = i9 + 1;
                iArr4[i9] = iArr4[i12] + iArr3[i12];
                i9--;
            } while (i9 >= 128);
        } else {
            do {
                int i13 = i9 + 1;
                iArr4[i9] = iArr4[i13] + iArr3[i13];
                i9--;
            } while (i9 >= 0);
        }
        while (i < i6) {
            long j = jArr[i];
            int i14 = (int) ((j >> i5) & 255);
            iArr2[i2 + iArr4[i14]] = iArr[i];
            int i15 = iArr4[i14];
            iArr4[i14] = i15 + 1;
            jArr2[i2 + i15] = j;
            i++;
        }
    }
}
