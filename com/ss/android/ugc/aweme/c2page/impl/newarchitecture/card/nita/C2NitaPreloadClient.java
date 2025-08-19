package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.nita;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2NitaPreloadClient {
    public final String LIZ;
    public volatile boolean LIZIZ;
    public final Lazy LIZJ;

    public C2NitaPreloadClient(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 218));
    }
}
