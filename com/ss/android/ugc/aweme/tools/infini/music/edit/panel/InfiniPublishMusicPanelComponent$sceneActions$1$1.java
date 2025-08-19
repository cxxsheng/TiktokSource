package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C0U93;
import X.C1373420ljd;
import X.C1DWL;
import X.C723090SHw;
import X.C768780Tyz;
import X.InterfaceC429620GmD;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC767530Twy;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniPublishMusicPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public InfiniPublishMusicPanelComponent$sceneActions$1$1(Object obj) {
        super(1, obj, InfiniPublishMusicPanelComponent.class, "onPanelHide", "onPanelHide(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        C0U93 c0u93LIZLLL;
        InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent = (InfiniPublishMusicPanelComponent) this.receiver;
        if (i != 1) {
            if (i != 2) {
                infiniPublishMusicPanelComponent.getClass();
                return;
            }
            C723090SHw musicInfo = infiniPublishMusicPanelComponent.s0().getMusicInfo();
            if (musicInfo != null) {
                MusicServiceV2Impl.LIZJ().LJIJJ().LIZLLL(infiniPublishMusicPanelComponent.s0().getMusicModel().getMusicSelectedFrom(), C1DWL.LIZIZ(musicInfo.LIZ));
            }
            InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) infiniPublishMusicPanelComponent.c.getValue(infiniPublishMusicPanelComponent, InfiniPublishMusicPanelComponent.z[1]);
            if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
                c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.MusicPanel);
            }
            InfiniWindowsPreviewApi infiniWindowsPreviewApiF0 = infiniPublishMusicPanelComponent.F0();
            if (infiniWindowsPreviewApiF0 != null) {
                infiniWindowsPreviewApiF0.rV("MusicPanel", false);
            }
            InterfaceC429780GmT interfaceC429780GmTZ0 = infiniPublishMusicPanelComponent.z0();
            if (interfaceC429780GmTZ0 == null || (interfaceC429620GmDZo0 = interfaceC429780GmTZ0.zo0()) == null) {
                return;
            }
            interfaceC429620GmDZo0.LIZJ((InfiniPublishMusicPanelComponent$onKeyDownListener$2$1) infiniPublishMusicPanelComponent.k.getValue());
            return;
        }
        infiniPublishMusicPanelComponent.hide();
    }
}
