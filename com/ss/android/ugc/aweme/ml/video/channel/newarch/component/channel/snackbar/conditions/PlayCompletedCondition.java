package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.conditions;

import X.C0ME3;
import X.C1B5I;
import X.C1FRN;
import X.C1FRO;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes47.dex */
public final class PlayCompletedCondition extends C1FRO {
    public final int b;
    public int c;

    @Override // X.C1FRO
    public final void LIZIZ() {
        this.c = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayCompletedCondition(C1FRN container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        this.b = 2;
    }

    @Override // X.C1FRO
    public final void LJ(C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        archContext.WE0(Reflection.getOrCreateKotlinClass(C1B5I.class), archContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS934S0100000_50(this, 177));
    }
}
