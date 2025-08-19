package com.ss.android.ugc.aweme.feed.mensa.core;

import X.C19TB;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public /* synthetic */ class MensaAsyncPresenter$asyncPageSelected$1 extends FunctionReferenceImpl implements Function1<MensaContext, Unit> {
    public MensaAsyncPresenter$asyncPageSelected$1(Object obj) {
        super(1, obj, MensaObserverForwarder.class, "onAsyncPageSelect", "onAsyncPageSelect(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MensaContext mensaContext) {
        invoke2(mensaContext);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MensaContext p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        MensaObserverForwarder mensaObserverForwarder = (MensaObserverForwarder) this.receiver;
        mensaObserverForwarder.getClass();
        Iterator<C19TB> it = mensaObserverForwarder.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(p0);
        }
    }
}
