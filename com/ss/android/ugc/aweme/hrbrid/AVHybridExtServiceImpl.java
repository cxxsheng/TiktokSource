package com.ss.android.ugc.aweme.hrbrid;

import X.C1492410opY;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.services.hybrid.IAVHybridExtService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes12.dex */
public final class AVHybridExtServiceImpl implements IAVHybridExtService {
    public static volatile AVHybridExtServiceImpl LIZ;

    public static AVHybridExtServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (AVHybridExtServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AVHybridExtServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.hybrid.IAVHybridExtService
    public final List<Class<? extends IDLXBridgeMethod>> registerToolsXBridge() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1492410opY.class);
    }
}
