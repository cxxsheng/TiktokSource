package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1656390t62;
import X.C1690690tzM;
import X.C1694630u5i;
import X.C1698550uC2;
import X.C20055213Sh;
import X.C20073313Zg;
import X.InterfaceC1659530tB6;
import X.InterfaceC1701300uGT;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.experiment.PrerenderWithoutSurfaceOptExperiment;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RTSPlayerManagerImpl implements InterfaceC1701300uGT {
    public final InterfaceC1659530tB6 LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1701300uGT
    public final Float LIZJ() {
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            return Float.valueOf(videoInfoProvider.getSpeed());
        }
        return null;
    }

    public RTSPlayerManagerImpl(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 927));
    }

    @Override // X.InterfaceC1701300uGT
    public final void LIZLLL(Aweme model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (C1694630u5i.LIZ(model)) {
            return;
        }
        C20073313Zg c20073313Zg = new C20073313Zg();
        c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIIZ(model.getVideo());
        c20073313Zg.LJFF("playlet");
        c20073313Zg.LIZ.LJJIJIIJIL = PrerenderWithoutSurfaceOptExperiment.LIZ();
        c20073313Zg.LJ("auto_play_next");
        PlayRequest playRequestLIZ = c20073313Zg.LIZ();
        SimPlayOption simPlayOption = playRequestLIZ.LJJLIIIJLJLI;
        if (simPlayOption != null) {
            simPlayOption.LJIIJJI = C1698550uC2.LIZ(model);
        }
        C1690690tzM.LIZJ().getClass();
        DPlayerFeedUtilsKt.LJI().prepareNext(playRequestLIZ);
    }

    @Override // X.InterfaceC1701300uGT
    public final void LIZ(String aid, float f, String eventType) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ((C1656390t62) ViewModelProviders.of((FragmentActivity) this.LIZIZ.getValue()).get(C1656390t62.class)).a.postValue(new Triple<>(aid, eventType, Float.valueOf(f)));
    }

    @Override // X.InterfaceC1701300uGT
    public final void LIZIZ(Aweme aweme, boolean z, boolean z2) {
        ISimPlayer iSimPlayerLLIIJLIL;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL();
            if (iSimPlayerLLIIJLIL != null) {
                iSimPlayerLLIIJLIL.setLoop(z);
            }
        } else {
            iSimPlayerLLIIJLIL = null;
        }
        if (aweme != null && z && z2) {
            this.LIZ.feedMobContext().LJIJJ(aweme);
            if (iSimPlayerLLIIJLIL != null) {
                iSimPlayerLLIIJLIL.seek(0.0f);
                iSimPlayerLLIIJLIL.resume();
            }
        }
    }
}
