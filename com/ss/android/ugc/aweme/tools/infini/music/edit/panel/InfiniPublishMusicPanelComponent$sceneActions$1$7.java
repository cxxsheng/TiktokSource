package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS19S2200000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniPublishMusicPanelComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function3<String, Boolean, String, Unit> {
    public InfiniPublishMusicPanelComponent$sceneActions$1$7(Object obj) {
        super(3, obj, InfiniPublishMusicPanelComponent.class, "onMusicUnselect", "onMusicUnselect(Ljava/lang/String;ZLjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool, String str2) {
        invoke(str, bool.booleanValue(), str2);
        return Unit.INSTANCE;
    }

    public final void invoke(String p0, boolean z, String p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p2, "p2");
        InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent = (InfiniPublishMusicPanelComponent) this.receiver;
        CreativeMonitorExperiment.LJII("unselect_music", new ALambdaS19S2200000_16(p0, infiniPublishMusicPanelComponent, infiniPublishMusicPanelComponent.getCreationData().getEditorData().getAudioData().getMusicModel(), p2, 6));
    }
}
