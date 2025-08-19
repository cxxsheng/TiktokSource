package com.ss.android.ugc.aweme;

import X.C0Z83;
import X.C1276770jDk;
import X.InterfaceC1170510gSM;
import com.ss.android.ugc.aweme.dpf.scenario.ISearchBridge;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchBridgeImpl implements ISearchBridge {
    public static volatile SearchBridgeImpl LIZ;

    public static SearchBridgeImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchBridgeImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchBridgeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dpf.scenario.ISearchBridge
    public final void LIZ(C1276770jDk listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashSet<InterfaceC1170510gSM> concurrentHashSet = C0Z83.LIZ;
        C0Z83.LIZ.add(listener);
    }
}
