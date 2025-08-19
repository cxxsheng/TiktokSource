package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$7 extends FunctionReferenceImpl implements Function2<GenericEffectCategoryModel, Integer, Unit> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$7(Object obj) {
        super(2, obj, C1826230xVy.class, "categoryChanged", "categoryChanged(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectCategoryModel;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(GenericEffectCategoryModel genericEffectCategoryModel, Integer num) {
        invoke(genericEffectCategoryModel, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(GenericEffectCategoryModel p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        c1826230xVy.U = p0;
        String strValueOf = String.valueOf(p0.getId());
        if (strValueOf.length() > 0) {
            c1826230xVy.M31().getCategoryClickTime().put(strValueOf, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
