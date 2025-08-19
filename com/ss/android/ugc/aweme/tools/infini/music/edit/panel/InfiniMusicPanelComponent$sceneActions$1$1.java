package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C0U93;
import X.C1373420ljd;
import X.C1DWL;
import X.C723090SHw;
import X.C768780Tyz;
import X.InterfaceC767530Twy;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public InfiniMusicPanelComponent$sceneActions$1$1(Object obj) {
        super(1, obj, InfiniMusicPanelComponent.class, "onPanelHide", "onPanelHide(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        C0U93 c0u93LIZLLL;
        InfiniMusicPanelComponent infiniMusicPanelComponent = (InfiniMusicPanelComponent) this.receiver;
        if (i != 1) {
            if (i != 2) {
                infiniMusicPanelComponent.getClass();
                return;
            }
            C723090SHw musicInfo = infiniMusicPanelComponent.vd0().getMusicInfo();
            if (musicInfo != null) {
                MusicServiceV2Impl.LIZJ().LJIJJ().LIZLLL(infiniMusicPanelComponent.vd0().getData().getAudioData().getMusicModel().getMusicSelectedFrom(), C1DWL.LIZIZ(musicInfo.LIZ));
            }
            InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) infiniMusicPanelComponent.d.getValue(infiniMusicPanelComponent, InfiniMusicPanelComponent.V[2]);
            if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
                c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.MusicPanel);
            }
            infiniMusicPanelComponent.A0().zo0().LIZJ((InfiniMusicPanelComponent$onKeyDownListener$2$1) infiniMusicPanelComponent.z.getValue());
            return;
        }
        infiniMusicPanelComponent.hide();
    }
}
