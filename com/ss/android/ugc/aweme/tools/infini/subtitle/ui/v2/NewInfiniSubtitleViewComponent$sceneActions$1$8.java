package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$8 extends AdaptedFunctionReference implements Function2<Effect, Function0<? extends Unit>, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$8(Object obj) {
        super(2, obj, NewInfiniSubtitleViewComponent.class, "applySubtitlesTemplate", "applySubtitlesTemplate(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Effect effect, Function0<? extends Unit> function0) {
        invoke2(effect, (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Effect effect, Function0<Unit> function0) {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        KProperty<Object>[] kPropertyArr = NewInfiniSubtitleViewComponent.f13517O;
        newInfiniSubtitleViewComponent.s0(effect, function0, null);
    }
}
