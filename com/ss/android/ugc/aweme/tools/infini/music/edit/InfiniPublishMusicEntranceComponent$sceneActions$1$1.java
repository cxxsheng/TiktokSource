package com.ss.android.ugc.aweme.tools.infini.music.edit;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniPublishMusicEntranceComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPublishMusicEntranceComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniPublishMusicEntranceComponent.class, "onEntranceClick", "onEntranceClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniPublishMusicEntranceComponent infiniPublishMusicEntranceComponent = (InfiniPublishMusicEntranceComponent) this.receiver;
        boolean z = false;
        ((InfiniMusicPanelComponentApi) infiniPublishMusicEntranceComponent.b.getValue(infiniPublishMusicEntranceComponent, InfiniPublishMusicEntranceComponent.i[0])).show();
        String uploadPath = infiniPublishMusicEntranceComponent.d.getEditorData().getAudioData().getMusicModel().getUploadPath();
        if (uploadPath == null || uploadPath.length() == 0) {
            z = true;
        }
        CreativeMonitorExperiment.LJII("click_music_entrance", new ALambdaS86S0110000_16(infiniPublishMusicEntranceComponent, !z, 42));
        CreativeMonitorExperiment.LJII("change_music", new ALambdaS900S0100000_16(infiniPublishMusicEntranceComponent, 1098));
    }
}
