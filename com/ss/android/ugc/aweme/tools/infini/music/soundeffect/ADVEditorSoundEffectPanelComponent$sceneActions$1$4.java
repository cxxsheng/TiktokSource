package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorSoundEffectPanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public ADVEditorSoundEffectPanelComponent$sceneActions$1$4(Object obj) {
        super(1, obj, ADVEditorSoundEffectPanelComponent.class, "onPanelTabClick", "onPanelTabClick(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorSoundEffectPanelComponent aDVEditorSoundEffectPanelComponent = (ADVEditorSoundEffectPanelComponent) this.receiver;
        aDVEditorSoundEffectPanelComponent.getClass();
        CreativeMonitorExperiment.LJII("click_sound_effect_tab", new ALambdaS142S1100000_17(aDVEditorSoundEffectPanelComponent, p0, 46));
    }
}
