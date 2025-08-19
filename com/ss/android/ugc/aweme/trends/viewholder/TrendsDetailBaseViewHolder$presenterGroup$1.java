package com.ss.android.ugc.aweme.trends.viewholder;

import X.AbstractC1077990e38;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T] */
/* loaded from: classes18.dex */
public /* synthetic */ class TrendsDetailBaseViewHolder$presenterGroup$1<T> extends FunctionReferenceImpl implements Function1<List<AbstractC1077990e38<T>>, Unit> {
    public TrendsDetailBaseViewHolder$presenterGroup$1(Object obj) {
        super(1, obj, TrendsDetailBaseViewHolder.class, "initPresenters", "initPresenters(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
        invoke((List) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(List<AbstractC1077990e38<T>> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((TrendsDetailBaseViewHolder) this.receiver).k2(p0);
    }
}
