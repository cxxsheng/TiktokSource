package com.bytedance.tools.kcp.modelx.runtime.internal;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class ModelXTypeConverting {
    public static int[] toIntArray(ArrayList<Integer> arrayList) {
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = arrayList.get(i).intValue();
        }
        return iArr;
    }
}
