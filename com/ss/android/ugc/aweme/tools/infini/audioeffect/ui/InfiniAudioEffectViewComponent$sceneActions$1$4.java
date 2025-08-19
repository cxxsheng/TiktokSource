package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0SJ8;
import X.C2274291DtI;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEApiComponentProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function5<Effect, Function1<? super Effect, ? extends Unit>, Function1<? super Effect, ? extends Unit>, Function2<? super Effect, ? super C0SJ8, ? extends Unit>, Function1<? super Effect, ? extends Unit>, Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$4(Object obj) {
        super(5, obj, InfiniAudioEffectViewComponent.class, "checkAndApplyAudioEffect", "checkAndApplyAudioEffect(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(Effect effect, Function1<? super Effect, ? extends Unit> function1, Function1<? super Effect, ? extends Unit> function12, Function2<? super Effect, ? super C0SJ8, ? extends Unit> function2, Function1<? super Effect, ? extends Unit> function13) {
        invoke2(effect, (Function1<? super Effect, Unit>) function1, (Function1<? super Effect, Unit>) function12, (Function2<? super Effect, ? super C0SJ8, Unit>) function2, (Function1<? super Effect, Unit>) function13);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Effect p0, Function1<? super Effect, Unit> function1, Function1<? super Effect, Unit> function12, Function2<? super Effect, ? super C0SJ8, Unit> p3, Function1<? super Effect, Unit> p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        InfiniAudioEffectViewComponent infiniAudioEffectViewComponent = (InfiniAudioEffectViewComponent) this.receiver;
        InfiniVEApiComponentProxy infiniVEApiComponentProxyU0 = infiniAudioEffectViewComponent.u0();
        Activity activityLJ = C2274291DtI.LJ(infiniAudioEffectViewComponent);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        infiniVEApiComponentProxyU0.Mb((FragmentActivity) activityLJ, p0, function1, function12, p3, p4);
    }
}
