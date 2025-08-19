package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorSoundEffectPanelComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<MusicBuzModel, Unit> {
    public ADVEditorSoundEffectPanelComponent$sceneActions$1$5(Object obj) {
        super(1, obj, ADVEditorSoundEffectPanelComponent.class, "onSoundEffectListen", "onSoundEffectListen(Lcom/ss/android/ugc/aweme/music/new_model/MusicBuzModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MusicBuzModel musicBuzModel) {
        invoke2(musicBuzModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MusicBuzModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorSoundEffectPanelComponent aDVEditorSoundEffectPanelComponent = (ADVEditorSoundEffectPanelComponent) this.receiver;
        aDVEditorSoundEffectPanelComponent.getClass();
        CreativeMonitorExperiment.LJII("click_sound_effect", new ALambdaS490S0200000_17(aDVEditorSoundEffectPanelComponent, p0, 357));
    }
}
