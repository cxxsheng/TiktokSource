package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$18 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$18(Object obj) {
        super(1, obj, InfiniAudioEffectViewComponent.class, "updateInfiniPackSelectTabName", "updateInfiniPackSelectTabName(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniAudioEffectData infiniAudioEffectData = ((InfiniAudioEffectViewComponent) this.receiver).t0().d;
        if (infiniAudioEffectData != null) {
            infiniAudioEffectData.setSelectVoiceTab(p0);
        }
    }
}
