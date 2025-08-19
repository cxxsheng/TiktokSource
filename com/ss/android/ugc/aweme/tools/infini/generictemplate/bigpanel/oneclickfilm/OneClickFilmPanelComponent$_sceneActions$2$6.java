package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$6 extends FunctionReferenceImpl implements Function2<GenericEffectCategoryModel, Integer, Unit> {
    public OneClickFilmPanelComponent$_sceneActions$2$6(Object obj) {
        super(2, obj, OneClickFilmPanelComponent.class, "clickCategory", "clickCategory(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectCategoryModel;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(GenericEffectCategoryModel genericEffectCategoryModel, Integer num) {
        invoke(genericEffectCategoryModel, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(GenericEffectCategoryModel p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) this.receiver;
        if (oneClickFilmPanelComponent.z0().LJIILL() == -1) {
            oneClickFilmPanelComponent.z0().setEffectTabClickTime(System.currentTimeMillis());
        }
    }
}
