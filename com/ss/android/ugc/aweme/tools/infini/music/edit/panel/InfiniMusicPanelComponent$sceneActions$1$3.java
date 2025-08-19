package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C723090SHw;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function4<Integer, Integer, Boolean, Boolean, Unit> {
    public InfiniMusicPanelComponent$sceneActions$1$3(Object obj) {
        super(4, obj, InfiniMusicPanelComponent.class, "onPlayFromPosition", "onPlayFromPosition(IIZZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Boolean bool, Boolean bool2) {
        invoke(num.intValue(), num2.intValue(), bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, boolean z, boolean z2) {
        InfiniMusicPanelComponent infiniMusicPanelComponent = (InfiniMusicPanelComponent) this.receiver;
        C723090SHw musicInfo = infiniMusicPanelComponent.vd0().getMusicInfo();
        if (musicInfo != null) {
            infiniMusicPanelComponent.N0().LJJLIIIJJI(InfiniMusicPlayInfo.copy$default(musicInfo.LIZJ, i, i2, false, false, 0, 28, null));
        }
    }
}
