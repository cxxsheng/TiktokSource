package com.ss.android.ugc.aweme.pad_impl.business.hybrid;

import X.C0IIG;
import com.ss.android.ugc.aweme.pad_api.business.hybrid.IPadBusinessHybridService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadBusinessHybridServiceImpl implements IPadBusinessHybridService {
    public static volatile PadBusinessHybridServiceImpl LIZ;

    public static PadBusinessHybridServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (PadBusinessHybridServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessHybridServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.hybrid.IPadBusinessHybridService
    public final void setHybridPadConfig(Function1<? super Double, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C0IIG.LIZ()) {
            callback.invoke(Double.valueOf(0.4736842215061188d));
        }
    }
}
