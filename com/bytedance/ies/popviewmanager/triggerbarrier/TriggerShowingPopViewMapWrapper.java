package com.bytedance.ies.popviewmanager.triggerbarrier;

import X.C19820912a4;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class TriggerShowingPopViewMapWrapper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS317S0000000_19.get$arr$(NitaOptAB.OPEN_ALL));

    public final ConcurrentHashMap<String, C19820912a4> LIZ() {
        return (ConcurrentHashMap) this.LIZ.getValue();
    }
}
