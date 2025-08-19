package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.C0T61;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniMusicEntranceComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniMusicEntranceComponent$sceneActions$1$4(Object obj) {
        super(1, obj, InfiniMusicEntranceComponent.class, "onApplyBubbleShowChange", "onApplyBubbleShowChange(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniMusicPreloadApi infiniMusicPreloadApiX0;
        InfiniMusicEntranceComponent infiniMusicEntranceComponent = (InfiniMusicEntranceComponent) this.receiver;
        if (z) {
            CreativeMonitorExperiment.LJFF("livesdk_cg_show_music_bubble", C0T61.LIZJ(infiniMusicEntranceComponent.getCreationData()), new ALambdaS900S0100000_16(infiniMusicEntranceComponent, 1076));
            return;
        }
        infiniMusicEntranceComponent.getClass();
        infiniMusicEntranceComponent.setState(AFLambdaS371S0000000_16.get$arr$(460));
        if (infiniMusicEntranceComponent.u || (infiniMusicPreloadApiX0 = infiniMusicEntranceComponent.x0()) == null) {
            return;
        }
        infiniMusicPreloadApiX0.m0();
    }
}
