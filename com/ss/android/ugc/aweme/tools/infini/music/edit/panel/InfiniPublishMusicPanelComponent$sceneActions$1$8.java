package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C723090SHw;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniPublishMusicPanelComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniPublishMusicPanelComponent$sceneActions$1$8(Object obj) {
        super(1, obj, InfiniPublishMusicPanelComponent.class, "onLoopChanged", "onLoopChanged(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent = (InfiniPublishMusicPanelComponent) this.receiver;
        infiniPublishMusicPanelComponent.s0().getMusicModel().setEnableMusicLoop(z);
        C723090SHw musicInfo = infiniPublishMusicPanelComponent.s0().getMusicInfo();
        if (musicInfo != null) {
            InfiniMusicPlayInfo infiniMusicPlayInfoCopy$default = InfiniMusicPlayInfo.copy$default(musicInfo.LIZJ, 0L, 0L, z, false, 0, 27, null);
            infiniPublishMusicPanelComponent.A0().LJJLIIIJJI(infiniMusicPlayInfoCopy$default);
            infiniPublishMusicPanelComponent.setState(new ALambdaS490S0200000_17(infiniPublishMusicPanelComponent, infiniMusicPlayInfoCopy$default, 355));
        }
    }
}
