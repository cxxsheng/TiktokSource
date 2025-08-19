package com.bytedance.ies.security.processor;

import X.C1517610pUC;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes26.dex */
public final class DouyinProvider implements MonitorProcessorProvider {
    public static volatile DouyinProvider LIZ;

    public static DouyinProvider LIZJ() {
        if (LIZ == null) {
            synchronized (DouyinProvider.class) {
                if (LIZ == null) {
                    LIZ = new DouyinProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.security.processor.MonitorProcessorProvider
    public final C1517610pUC LIZ() {
        return C1517610pUC.LIZ;
    }

    public static MonitorProcessorProvider LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(MonitorProcessorProvider.class, false);
        if (serviceFromMap != null) {
            return (MonitorProcessorProvider) serviceFromMap;
        }
        return LIZJ();
    }
}
