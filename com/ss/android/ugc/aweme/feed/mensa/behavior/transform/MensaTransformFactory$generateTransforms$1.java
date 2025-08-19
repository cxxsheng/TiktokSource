package com.ss.android.ugc.aweme.feed.mensa.behavior.transform;

import X.InterfaceC21581719Rk;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public /* synthetic */ class MensaTransformFactory$generateTransforms$1 extends FunctionReferenceImpl implements Function2<InterfaceC21581719Rk, MensaContext, List<? extends MensaTransformParent>> {
    public static final MensaTransformFactory$generateTransforms$1 INSTANCE = new MensaTransformFactory$generateTransforms$1();

    public MensaTransformFactory$generateTransforms$1() {
        super(2, InterfaceC21581719Rk.class, "provideTransforms", "provideTransforms(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final List<MensaTransformParent> invoke(InterfaceC21581719Rk p0, MensaContext p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return p0.provideTransforms(p1);
    }
}
