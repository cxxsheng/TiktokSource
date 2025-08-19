package com.bytedance.keva;

import com.bytedance.keva.KevaImpl;

/* loaded from: classes21.dex */
public class KevaImplAccessHelper {
    public static int getValueType(Keva keva, String str) {
        if (keva == null || str == null || !(keva instanceof KevaImpl)) {
            return -1;
        }
        synchronized (keva) {
            KevaImpl.KevaValueWrapper kevaValueWrapper = ((KevaImpl) keva).mValueMap.get(str);
            if (kevaValueWrapper == null) {
                return -1;
            }
            return kevaValueWrapper.type;
        }
    }
}
