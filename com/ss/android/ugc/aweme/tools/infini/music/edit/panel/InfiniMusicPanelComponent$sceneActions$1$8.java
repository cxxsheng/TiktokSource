package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C723090SHw;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniMusicPanelComponent$sceneActions$1$8(Object obj) {
        super(1, obj, InfiniMusicPanelComponent.class, "onLoopChanged", "onLoopChanged(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniMusicPanelComponent infiniMusicPanelComponent = (InfiniMusicPanelComponent) this.receiver;
        infiniMusicPanelComponent.vd0().getData().getAudioData().getMusicModel().setEnableMusicLoop(z);
        C723090SHw musicInfo = infiniMusicPanelComponent.vd0().getMusicInfo();
        if (musicInfo != null) {
            InfiniMusicPlayInfo infiniMusicPlayInfoCopy$default = InfiniMusicPlayInfo.copy$default(musicInfo.LIZJ, 0L, 0L, z, false, 0, 27, null);
            infiniMusicPanelComponent.N0().LJJLIIIJJI(infiniMusicPlayInfoCopy$default);
            infiniMusicPanelComponent.setState(new ALambdaS490S0200000_17(infiniMusicPanelComponent, infiniMusicPlayInfoCopy$default, 352));
        }
    }
}
