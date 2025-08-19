package com.bytedance.common.jato.gc;

import com.bytedance.common.jato.gc.LightLeakObject;

/* loaded from: classes49.dex */
public class EmptyLeakChecker implements LightLeakObject.LeakChecker {
    public static final EmptyLeakChecker INSTANCE = new EmptyLeakChecker();

    @Override // com.bytedance.common.jato.gc.LightLeakObject.LeakChecker
    public int sampleRate() {
        return 1;
    }

    @Override // com.bytedance.common.jato.gc.LightLeakObject.LeakChecker
    public LightLeakObject.LeakResult isLeaked(Object obj, LightLeakObject.LeakInfo leakInfo) {
        if (obj != null) {
            return LightLeakObject.LeakResult.LEAK;
        }
        return LightLeakObject.LeakResult.REMOVE_CHECK;
    }
}
