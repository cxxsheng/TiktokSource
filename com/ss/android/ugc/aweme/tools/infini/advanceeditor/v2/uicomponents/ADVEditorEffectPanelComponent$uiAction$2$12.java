package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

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
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$12 extends FunctionReferenceImpl implements Function2<GenericEffectPanelModel, Boolean, Pair<? extends CommonDataState, ? extends Integer>> {
    public ADVEditorEffectPanelComponent$uiAction$2$12(Object obj) {
        super(2, obj, ADVEditorEffectPanelComponent.class, "getStateOrUnknown", "getStateOrUnknown(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectPanelModel;Z)Lkotlin/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Pair<? extends CommonDataState, ? extends Integer> invoke(GenericEffectPanelModel genericEffectPanelModel, Boolean bool) {
        return invoke(genericEffectPanelModel, bool.booleanValue());
    }

    public final Pair<CommonDataState, Integer> invoke(GenericEffectPanelModel p0, boolean z) {
        Pair<CommonDataState, Integer> pairLIZJ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent = (ADVEditorEffectPanelComponent) this.receiver;
        aDVEditorEffectPanelComponent.getClass();
        Effect effect = GenericEffectPanelModelKt.getEffect(p0);
        if (effect == null || (pairLIZJ = aDVEditorEffectPanelComponent.x0().wd0().LIZJ(effect, z)) == null) {
            return TuplesKt.to(CommonDataState.NOT_DOWNLOAD, 0);
        }
        return pairLIZJ;
    }
}
