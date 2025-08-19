package com.bytedance.android.livesdk.revenue.service.sti;

import X.InterfaceC1627400sLH;
import X.InterfaceC1627850sM0;
import com.bytedance.android.livesdk.revenue.sti.IRevIconModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RevStiFrameworkImpl implements InterfaceC1627850sM0 {
    public final InterfaceC1627400sLH LIZ;

    public RevStiFrameworkImpl(InterfaceC1627400sLH original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }

    @Override // X.InterfaceC1627850sM0
    public final <M extends IRevIconModel<?>> void Ka(Object uniqueKey, Function0<? extends M> factory) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ.Ka(uniqueKey, new ALambdaS863S0100000_32(factory, (Function0<Unit>) 359));
    }
}
