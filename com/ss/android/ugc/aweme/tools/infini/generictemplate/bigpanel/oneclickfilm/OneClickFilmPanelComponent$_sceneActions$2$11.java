package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$11 extends FunctionReferenceImpl implements Function2<GenericEffectPanelModel, Boolean, Pair<? extends CommonDataState, ? extends Integer>> {
    public OneClickFilmPanelComponent$_sceneActions$2$11(Object obj) {
        super(2, obj, OneClickFilmPanelComponent.class, "getStateOrUnknown", "getStateOrUnknown(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectPanelModel;Z)Lkotlin/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Pair<? extends CommonDataState, ? extends Integer> invoke(GenericEffectPanelModel genericEffectPanelModel, Boolean bool) {
        return invoke(genericEffectPanelModel, bool.booleanValue());
    }

    public final Pair<CommonDataState, Integer> invoke(GenericEffectPanelModel p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) this.receiver;
        oneClickFilmPanelComponent.getClass();
        Effect effect = GenericEffectPanelModelKt.getEffect(p0);
        if (effect == null) {
            return TuplesKt.to(CommonDataState.NOT_DOWNLOAD, 0);
        }
        return oneClickFilmPanelComponent.N0().LIZJ(effect, z);
    }
}
