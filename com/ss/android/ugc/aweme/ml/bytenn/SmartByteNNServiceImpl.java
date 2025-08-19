package com.ss.android.ugc.aweme.ml.bytenn;

import X.C13AN;
import com.ss.android.ugc.aweme.ml.api.SmartByteNNService;

/* loaded from: classes36.dex */
public class SmartByteNNServiceImpl implements SmartByteNNService {
    public static volatile SmartByteNNServiceImpl LIZ;

    public static SmartByteNNServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SmartByteNNServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SmartByteNNServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartByteNNService
    public final boolean bytennReady() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartByteNNService
    public final Object createByteNNEngineHolder() {
        return new C13AN();
    }
}
