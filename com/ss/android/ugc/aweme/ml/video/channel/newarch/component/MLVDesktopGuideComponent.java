package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1110350etK;
import X.C1121500fBJ;
import X.C1B8J;
import X.InterfaceC1110430etS;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MLVDesktopGuideComponent extends C1B8J {
    public boolean e;
    public final String b = "mv_channel_scene";
    public final String c = "list_idle";
    public final String d = "back_tab";
    public final C1121500fBJ f = new InterfaceC1110430etS() { // from class: X.0fBJ
        @Override // X.InterfaceC1110430etS
        public final void LJIILIIL(C1110350etK sceneInfo) {
            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        }

        @Override // X.InterfaceC1110430etS
        public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
            Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
        }

        @Override // X.InterfaceC1110430etS
        public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
            C1105450elQ.LJ(c1110350etK, c1110230et8);
        }

        @Override // X.InterfaceC1110430etS
        public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
            C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
        }

        @Override // X.InterfaceC1110430etS
        public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
            C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
        }

        @Override // X.InterfaceC1110430etS
        public final void LIZIZ(C1110350etK sceneInfo, String failType) {
            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            Intrinsics.checkNotNullParameter(failType, "failType");
            C1105450elQ.LJFF(sceneInfo, failType);
        }

        @Override // X.InterfaceC1110430etS
        public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
            C1105450elQ.LIZJ(sceneInfo, desktopAppStrategyInfo);
            boolean zLJJIIJZLJL = this.a.LJJIIJZLJL(sceneInfo);
            if (zLJJIIJZLJL) {
                this.a.e = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDesktopAppGuideShow,meetCondition:");
            sb.append(zLJJIIJZLJL);
            sb.append(",playingOnDeskTopShow:");
            sb.append(this.a.e);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC1110430etS
        public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
            C1105450elQ.LIZ(sceneInfo, desktopAppGuideClickInfo);
            if (Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, "close") || Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, "cancel")) {
                boolean zLJJIIJZLJL = this.a.LJJIIJZLJL(sceneInfo);
                if (zLJJIIJZLJL && this.a.e) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                    this.a.e = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDesktopAppGuideClick,meetCondition:");
                sb.append(zLJJIIJZLJL);
                sb.append(",playingOnDeskTopShow:");
                sb.append(this.a.e);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            }
            C21331418Td.LIZIZ("onDesktopAppGuideClick, clickTarget:" + desktopAppGuideClickInfo.LIZJ);
        }
    };

    @Override // X.C1B8J
    public final void LJIL() {
        C1121500fBJ c1121500fBJ = this.f;
        IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
        iDesktopAppServiceLJIIZILJ.LJIILL(this.b, this.c, c1121500fBJ);
        iDesktopAppServiceLJIIZILJ.LJIILL(this.b, this.d, c1121500fBJ);
    }

    public final boolean LJJIIJZLJL(C1110350etK c1110350etK) {
        if (Intrinsics.areEqual(c1110350etK.LIZLLL.LIZ, this.b) && Intrinsics.areEqual(c1110350etK.LIZLLL.LIZJ, "media_half_screen")) {
            if (Intrinsics.areEqual(c1110350etK.LIZLLL.getEnterFrom(), this.c) || Intrinsics.areEqual(c1110350etK.LIZLLL.getEnterFrom(), this.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1121500fBJ c1121500fBJ = this.f;
        IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
        iDesktopAppServiceLJIIZILJ.LJIILIIL(this.b, this.c, c1121500fBJ);
        iDesktopAppServiceLJIIZILJ.LJIILIIL(this.b, this.d, c1121500fBJ);
    }
}
