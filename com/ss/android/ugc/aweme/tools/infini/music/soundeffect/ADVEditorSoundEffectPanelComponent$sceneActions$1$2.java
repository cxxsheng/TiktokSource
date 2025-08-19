package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import X.C722850SGy;
import X.InterfaceC724840SOp;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS16S1100100_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorSoundEffectPanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<MusicBuzModel, Unit> {
    public ADVEditorSoundEffectPanelComponent$sceneActions$1$2(Object obj) {
        super(1, obj, ADVEditorSoundEffectPanelComponent.class, "onSoundEffectUse", "onSoundEffectUse(Lcom/ss/android/ugc/aweme/music/new_model/MusicBuzModel;)V", 0);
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
        CreativeMonitorExperiment.LJII("use_sound_effect", new ALambdaS490S0200000_17(aDVEditorSoundEffectPanelComponent, p0, 358));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (aDVEditorSoundEffectPanelComponent.getState().LIZJ != null) {
            ((InterfaceC724840SOp) aDVEditorSoundEffectPanelComponent.b.getValue(aDVEditorSoundEffectPanelComponent, ADVEditorSoundEffectPanelComponent.l[0])).cX(p0);
            Set<Music> set = C722850SGy.LIZ;
            C722850SGy.LIZ(p0.getMusic());
            CreativeMonitorExperiment.LJII("tools_perf_sound_effect_apply", new ALambdaS16S1100100_17(System.currentTimeMillis() - jCurrentTimeMillis, "replace", p0, 2));
            aDVEditorSoundEffectPanelComponent.hide();
            return;
        }
        ((InterfaceC724840SOp) aDVEditorSoundEffectPanelComponent.b.getValue(aDVEditorSoundEffectPanelComponent, ADVEditorSoundEffectPanelComponent.l[0])).hL0(p0, aDVEditorSoundEffectPanelComponent.g / 1000);
        CreativeMonitorExperiment.LJII("tools_perf_sound_effect_apply", new ALambdaS16S1100100_17(System.currentTimeMillis() - jCurrentTimeMillis, "add", p0, 2));
        aDVEditorSoundEffectPanelComponent.hide();
        aDVEditorSoundEffectPanelComponent.ik().r5().getData().setUseAdvancedEditAudio(Boolean.TRUE);
        Set<Music> set2 = C722850SGy.LIZ;
        C722850SGy.LIZ(p0.getMusic());
    }
}
