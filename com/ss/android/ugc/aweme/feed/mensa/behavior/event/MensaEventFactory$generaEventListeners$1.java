package com.ss.android.ugc.aweme.feed.mensa.behavior.event;

import X.C19S5;
import X.InterfaceC21581719Rk;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public /* synthetic */ class MensaEventFactory$generaEventListeners$1 extends FunctionReferenceImpl implements Function2<InterfaceC21581719Rk, MensaContext, List<? extends C19S5>> {
    public static final MensaEventFactory$generaEventListeners$1 INSTANCE = new MensaEventFactory$generaEventListeners$1();

    public MensaEventFactory$generaEventListeners$1() {
        super(2, InterfaceC21581719Rk.class, "provideEventListener", "provideEventListener(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final List<C19S5> invoke(InterfaceC21581719Rk p0, MensaContext p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return p0.provideEventListener(p1);
    }
}
