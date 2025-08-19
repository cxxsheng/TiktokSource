package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview;

import X.AbstractC1230690i1Q;
import X.C1230400i0x;
import X.C1230710i1S;
import X.C1230730i1U;
import X.C1311590k7u;
import X.C1680020ti9;
import X.C1690690tzM;
import X.C514090JzA;
import X.InterfaceC20176913qO;
import androidx.fragment.app.DialogFragment;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FloatViewVideoPlayer {
    public final FeedPlayerContext LIZ;
    public final IPlayerManager LIZIZ;
    public final C1230400i0x LIZJ;
    public final C1230730i1U LIZLLL;
    public InterfaceC20176913qO LJ;
    public final ISimPlayer LJFF;
    public VideoSurfaceHolder LJI;
    public AbstractC1230690i1Q LJII;
    public final C1311590k7u LJIIIIZZ;

    public final boolean LIZ() {
        C1230400i0x c1230400i0x = this.LIZJ;
        if (c1230400i0x == null) {
            return false;
        }
        Boolean value = c1230400i0x.a.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) || !Intrinsics.areEqual(c1230400i0x.e.getValue(), bool)) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(Aweme aweme) {
        AbstractC1230690i1Q abstractC1230690i1Q = this.LJII;
        C1230710i1S c1230710i1S = C1230710i1S.LIZ;
        if (!Intrinsics.areEqual(abstractC1230690i1Q, c1230710i1S)) {
            this.LJII = c1230710i1S;
            FeedPlayerContext feedPlayerContext = this.LIZ;
            if (feedPlayerContext != null) {
                feedPlayerContext.LJJIL(aweme);
                return;
            }
            return;
        }
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
    }

    public FloatViewVideoPlayer(DialogFragment context, FeedPlayerContext feedPlayerContext, IPlayerManager iPlayerManager, QPlayVM qPlayVM, C1230400i0x c1230400i0x) {
        ISimPlayer iSimPlayerLLIIJLIL;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = feedPlayerContext;
        this.LIZIZ = iPlayerManager;
        this.LIZJ = c1230400i0x;
        this.LIZLLL = new C1230730i1U();
        if (iPlayerManager != null) {
            iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL();
        } else {
            iSimPlayerLLIIJLIL = null;
        }
        this.LJFF = iSimPlayerLLIIJLIL;
        this.LJII = C1230710i1S.LIZ;
        this.LJIIIIZZ = new C1311590k7u(this);
        if (qPlayVM != null) {
            C1680020ti9 c1680020ti9 = qPlayVM.c;
            if (c1680020ti9 != null) {
                c1680020ti9.observe(context, new C514090JzA(new ALambdaS910S0100000_26(this, 171)));
            }
            C1680020ti9 c1680020ti92 = qPlayVM.e;
            if (c1680020ti92 != null) {
                c1680020ti92.observe(context, new C514090JzA(new ALambdaS910S0100000_26(this, 172)));
            }
            C1680020ti9 c1680020ti93 = qPlayVM.j;
            if (c1680020ti93 != null) {
                c1680020ti93.observe(context, new C514090JzA(new ALambdaS910S0100000_26(this, 173)));
            }
        }
    }
}
