package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenBaseFeedResultComponent$initViewModel$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenBaseFeedResultComponent$initViewModel$4(Object obj) {
        super(1, obj, TeenBaseFeedResultComponent.class, "handleLoadMoreResult", "handleLoadMoreResult(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke2(num);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) {
        TeenBaseFeedResultComponent teenBaseFeedResultComponent = (TeenBaseFeedResultComponent) this.receiver;
        teenBaseFeedResultComponent.getClass();
        if (num != null && num.intValue() == 0) {
            teenBaseFeedResultComponent.LLIL();
        }
    }
}
