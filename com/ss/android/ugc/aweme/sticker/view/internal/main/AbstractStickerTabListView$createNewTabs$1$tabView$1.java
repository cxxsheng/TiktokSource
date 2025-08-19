package com.ss.android.ugc.aweme.sticker.view.internal.main;

import X.AbstractC1826380xWD;
import X.InterfaceC700130RRo;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final /* synthetic */ class AbstractStickerTabListView$createNewTabs$1$tabView$1 extends FunctionReferenceImpl implements Function2<EffectCategoryModel, Integer, Unit> {
    public AbstractStickerTabListView$createNewTabs$1$tabView$1(Object obj) {
        super(2, obj, AbstractC1826380xWD.class, "onTabClicked", "onTabClicked(Lcom/ss/android/ugc/effectmanager/effect/model/EffectCategoryModel;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(EffectCategoryModel effectCategoryModel, Integer num) {
        invoke(effectCategoryModel, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(EffectCategoryModel p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AbstractC1826380xWD abstractC1826380xWD = (AbstractC1826380xWD) this.receiver;
        abstractC1826380xWD.getClass();
        InterfaceC700130RRo interfaceC700130RRo = abstractC1826380xWD.f.LIZ;
        System.currentTimeMillis();
        interfaceC700130RRo.LJJIJIIJI();
        abstractC1826380xWD.i.onNext(TuplesKt.to(p0, Integer.valueOf(i)));
        abstractC1826380xWD.Q0(i, true);
    }
}
