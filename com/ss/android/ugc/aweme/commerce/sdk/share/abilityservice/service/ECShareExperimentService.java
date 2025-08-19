package com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.service;

import X.C1027650cjw;
import X.InterfaceC1846640y2t;
import com.bytedance.ies.abmock.ABManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class ECShareExperimentService implements InterfaceC1846640y2t {
    public static final Lazy<ECShareExperimentService> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(273));

    @Override // X.InterfaceC1846640y2t
    public final boolean LIZ() {
        return C1027650cjw.LIZ();
    }

    @Override // X.InterfaceC1846640y2t
    public final boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_community_share_reflow_optimize", 31744, 0) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1846640y2t
    public final boolean LIZJ() {
        if (ABManager.getInstance().getIntValue(true, "ec_community_share_reflow_optimize", 31744, 0) == 3) {
            return true;
        }
        return false;
    }
}
