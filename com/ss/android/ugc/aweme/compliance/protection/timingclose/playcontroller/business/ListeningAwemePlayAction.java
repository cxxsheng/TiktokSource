package com.ss.android.ugc.aweme.compliance.protection.timingclose.playcontroller.business;

import X.C1318880kJf;
import X.InterfaceC1319060kJx;
import com.ss.android.ugc.aweme.listen.IListenAwemeService;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes28.dex */
public final class ListeningAwemePlayAction implements InterfaceC1319060kJx {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(115));

    public final IListenAwemeService LIZJ() {
        return (IListenAwemeService) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1319060kJx
    public final boolean LIZ() {
        IPlayerManager iPlayerManagerLJFF;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IPlayState playState;
        if (!LIZJ().LIZ() || (iPlayerManagerLJFF = LIZJ().LJFF()) == null || (iSimPlayerLLIIJLIL = iPlayerManagerLJFF.LLIIJLIL()) == null || (playState = iSimPlayerLLIIJLIL.getPlayState()) == null || !playState.isPlaying()) {
            return false;
        }
        C1318880kJf.LIZ("听抖音在后台播放");
        return true;
    }

    @Override // X.InterfaceC1319060kJx
    public final void LIZIZ() {
        ISimPlayer iSimPlayerLLIIJLIL;
        if (LIZJ().LIZ()) {
            IPlayerManager iPlayerManagerLJFF = LIZJ().LJFF();
            if (iPlayerManagerLJFF != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJFF.LLIIJLIL()) != null) {
                iSimPlayerLLIIJLIL.resume();
            }
            C1318880kJf.LIZ("恢复听抖音");
        }
    }

    @Override // X.InterfaceC1319060kJx
    public final boolean tryPause() {
        IPlayerManager iPlayerManagerLJFF;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IPlayState playState;
        if (!LIZJ().LIZ() || (iPlayerManagerLJFF = LIZJ().LJFF()) == null || (iSimPlayerLLIIJLIL = iPlayerManagerLJFF.LLIIJLIL()) == null || (playState = iSimPlayerLLIIJLIL.getPlayState()) == null || !playState.isPlaying()) {
            return false;
        }
        iSimPlayerLLIIJLIL.pause();
        C1318880kJf.LIZ("暂停听抖音");
        return true;
    }
}
