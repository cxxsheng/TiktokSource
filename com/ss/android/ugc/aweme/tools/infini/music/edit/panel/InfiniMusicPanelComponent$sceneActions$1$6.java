package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C723090SHw;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function2<Boolean, Integer, Unit> {
    public InfiniMusicPanelComponent$sceneActions$1$6(Object obj) {
        super(2, obj, InfiniMusicPanelComponent.class, "applyWholeMusic", "applyWholeMusic(ZI)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num) {
        invoke(bool.booleanValue(), num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, int i) {
        AVMusic aVMusic;
        InfiniMusicPanelComponent infiniMusicPanelComponent = (InfiniMusicPanelComponent) this.receiver;
        infiniMusicPanelComponent.getClass();
        Ref.IntRef intRef = new Ref.IntRef();
        C723090SHw musicInfo = infiniMusicPanelComponent.vd0().getMusicInfo();
        if (musicInfo != null && (aVMusic = musicInfo.LIZ) != null) {
            InfiniMusicPlayInfo infiniMusicPlayInfoQ0 = infiniMusicPanelComponent.Q0(aVMusic, z, i);
            intRef.element = infiniMusicPanelComponent.Z0(infiniMusicPlayInfoQ0);
            infiniMusicPanelComponent.N0().LJJLIIIJJI(infiniMusicPlayInfoQ0);
        }
        infiniMusicPanelComponent.setState(new ALambdaS87S0110000_17(intRef, z, 17));
    }
}
