package com.ss.android.ugc.aweme.feed.mensa.core;

import X.C19TB;
import X.InterfaceC21581719Rk;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public /* synthetic */ class MensaObserverForwarder$observers$1$1 extends FunctionReferenceImpl implements Function1<InterfaceC21581719Rk, List<? extends C19TB>> {
    public static final MensaObserverForwarder$observers$1$1 INSTANCE = new MensaObserverForwarder$observers$1$1();

    public MensaObserverForwarder$observers$1$1() {
        super(1, InterfaceC21581719Rk.class, "provideObserver", "provideObserver()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<C19TB> invoke(InterfaceC21581719Rk p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0.provideObserver();
    }
}
