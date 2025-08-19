package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.C0T61;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniMusicEntranceComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<AVMusic, Unit> {
    public InfiniMusicEntranceComponent$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniMusicEntranceComponent.class, "onApplyMusic", "onApplyMusic(Lcom/ss/android/ugc/aweme/shortvideo/AVMusic;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AVMusic aVMusic) {
        invoke2(aVMusic);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AVMusic aVMusic) {
        InfiniMusicEntranceComponent infiniMusicEntranceComponent = (InfiniMusicEntranceComponent) this.receiver;
        infiniMusicEntranceComponent.u = true;
        infiniMusicEntranceComponent.setState(AFLambdaS371S0000000_16.get$arr$(461));
        InfiniMusicPreloadApi infiniMusicPreloadApiX0 = infiniMusicEntranceComponent.x0();
        if (infiniMusicPreloadApiX0 != null) {
            infiniMusicPreloadApiX0.eC0(aVMusic);
        }
        CreativeMonitorExperiment.LJFF("livesdk_cg_click_music_bubble", C0T61.LIZJ(infiniMusicEntranceComponent.getCreationData()), new ALambdaS900S0100000_16(infiniMusicEntranceComponent, 1077));
    }
}
