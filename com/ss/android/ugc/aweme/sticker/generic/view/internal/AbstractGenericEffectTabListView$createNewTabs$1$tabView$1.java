package com.ss.android.ugc.aweme.sticker.generic.view.internal;

import X.AbstractC1826390xWE;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class AbstractGenericEffectTabListView$createNewTabs$1$tabView$1 extends FunctionReferenceImpl implements Function2<GenericEffectCategoryModel, Integer, Unit> {
    public AbstractGenericEffectTabListView$createNewTabs$1$tabView$1(Object obj) {
        super(2, obj, AbstractC1826390xWE.class, "onTabClicked", "onTabClicked(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectCategoryModel;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(GenericEffectCategoryModel genericEffectCategoryModel, Integer num) {
        invoke(genericEffectCategoryModel, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(GenericEffectCategoryModel p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AbstractC1826390xWE abstractC1826390xWE = (AbstractC1826390xWE) this.receiver;
        abstractC1826390xWE.getClass();
        abstractC1826390xWE.i.onNext(TuplesKt.to(p0, Integer.valueOf(i)));
        abstractC1826390xWE.Q0(i, true);
    }
}
