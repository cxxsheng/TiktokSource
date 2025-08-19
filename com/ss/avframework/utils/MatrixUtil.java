package com.ss.avframework.utils;

import android.graphics.Matrix;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class MatrixUtil {
    public static final ThreadLocal<HashMap<Integer, Matrix>> threadLocalMap = new ThreadLocal<>();
    public static boolean enableMatrixOpt = false;

    public static boolean getEnableMatrixOpt() {
        return enableMatrixOpt;
    }

    public static void setEnableMatrixOpt(boolean z) {
        enableMatrixOpt = z;
    }

    public static Matrix obtainMatrix(Matrix matrix) {
        return obtainMatrix(0, false, matrix);
    }

    public static Matrix obtainMatrix(boolean z) {
        return obtainMatrix(0, z);
    }

    public static Matrix obtainMatrix(int i, boolean z) {
        return obtainMatrix(i, z, null);
    }

    public static Matrix obtainMatrix(int i, boolean z, Matrix matrix) {
        if (getEnableMatrixOpt()) {
            ThreadLocal<HashMap<Integer, Matrix>> threadLocal = threadLocalMap;
            HashMap<Integer, Matrix> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Matrix matrix2 = map.get(Integer.valueOf(i));
            if (matrix2 == null) {
                if (matrix != null) {
                    matrix2 = new Matrix(matrix);
                } else {
                    matrix2 = new Matrix();
                }
                map.put(Integer.valueOf(i), matrix2);
            } else {
                if (matrix != null) {
                    matrix2.set(matrix);
                    return matrix2;
                }
                if (z) {
                    matrix2.reset();
                    return matrix2;
                }
            }
            return matrix2;
        }
        return new Matrix();
    }
}
