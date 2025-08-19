package com.huawei.hms.kit.awareness.barrier.internal.f;

import android.util.SparseArray;

/* loaded from: classes43.dex */
public final class e {
    public static final SparseArray<String> b;

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        b = sparseArray;
        sparseArray.put(11, "SCREEN");
        sparseArray.put(0, "HEADSET");
        sparseArray.put(1, "LOCATION");
        sparseArray.put(3, "BEHAVIOR");
        sparseArray.put(4, "TIME");
        sparseArray.put(5, "AMBIENT");
        sparseArray.put(7, "BEACON");
        sparseArray.put(9, "BLUETOOTH");
        sparseArray.put(10, "ZEN");
        sparseArray.put(12, "WIFI");
        sparseArray.put(14, "APPLICATION");
        sparseArray.put(50, "COMPLEX");
        sparseArray.put(-1, "unknown");
    }

    public static String a(int i) {
        return b.get(i, "unknown");
    }
}
