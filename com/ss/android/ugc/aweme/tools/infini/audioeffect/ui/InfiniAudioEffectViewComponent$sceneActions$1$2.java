package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEApiComponentProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function3<Effect, String, String, Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$2(Object obj) {
        super(3, obj, InfiniVEApiComponentProxy.class, "mobClickEvent", "mobClickEvent(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Effect effect, String str, String str2) {
        invoke2(effect, str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Effect p0, String p1, String p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((InfiniVEApiComponentProxy) this.receiver).Zb(p0, p1, p2);
    }
}
