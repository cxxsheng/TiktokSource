package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.JatoXL;

/* loaded from: classes49.dex */
public class WaitingForGCBoost {
    public static native boolean nBoost(int i);

    public static native boolean nUnboost();

    public static boolean unboost() {
        if (JatoXL.isInited() && JatoNativeLoader.isLoaded()) {
            return nUnboost();
        }
        return false;
    }

    public static boolean boost(int i) {
        if (JatoXL.isInited() && JatoNativeLoader.isLoaded()) {
            return nBoost(i);
        }
        return false;
    }
}
