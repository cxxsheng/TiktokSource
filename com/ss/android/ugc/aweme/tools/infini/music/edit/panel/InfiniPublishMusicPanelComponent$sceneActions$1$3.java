package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C723090SHw;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniPublishMusicPanelComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function4<Integer, Integer, Boolean, Boolean, Unit> {
    public InfiniPublishMusicPanelComponent$sceneActions$1$3(Object obj) {
        super(4, obj, InfiniPublishMusicPanelComponent.class, "onPlayFromPosition", "onPlayFromPosition(IIZZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Boolean bool, Boolean bool2) {
        invoke(num.intValue(), num2.intValue(), bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, boolean z, boolean z2) {
        InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent = (InfiniPublishMusicPanelComponent) this.receiver;
        C723090SHw musicInfo = infiniPublishMusicPanelComponent.s0().getMusicInfo();
        if (musicInfo != null) {
            infiniPublishMusicPanelComponent.A0().LJJLIIIJJI(InfiniMusicPlayInfo.copy$default(musicInfo.LIZJ, i, i2, false, false, 0, 28, null));
        }
    }
}
