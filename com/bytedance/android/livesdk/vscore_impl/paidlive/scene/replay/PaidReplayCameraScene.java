package com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay;

import X.C07NN;
import X.C07PG;
import X.C07PL;
import X.C07UR;
import X.C07UW;
import X.C07UX;
import X.C07V3;
import X.C07VL;
import X.C07VM;
import X.C07W4;
import X.C1893607Nb;
import X.C1895007Np;
import X.C1912407Uh;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1913607Ut;
import X.C1913807Uv;
import X.C1914207Uz;
import X.C1916607Vx;
import X.C1IM9;
import X.C909610ZfY;
import X.InterfaceC1530005s7;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1913207Up;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container.PaidReplayRoomWatchEndView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.replay.PaidReplayCameraTempWatchPlayerTipView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidReplayCameraScene extends PaidReplayRoomScene {
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final int LJLJJI() {
        return R.string.__res_0x7f11ad86;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final int LJLJJLL() {
        return R.string.__res_0x7f11ad8b;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_REPLAY_CAMERA;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIJ() {
        super.LJIIJ();
        LJZI();
    }

    public final boolean LJLZ() {
        IMainEpisode iMainEpisodeLJLIL = LJLIL();
        if (iMainEpisodeLJLIL == null || !iMainEpisodeLJLIL.isPaidCameraReplay()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final boolean O00() {
        if (LJLZ() && this.a.getPaidSceneViewEntry().isInRoom()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07VL LJJIJL() {
        Long lValueOf;
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        String str;
        TicketData ticketData;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        C1912407Uh c1912407Uh = new C1912407Uh();
        c1912407Uh.LIZ = "试看中%time%，观看完整版";
        c1912407Uh.LIZJ = new PaidReplayCameraScene$buildTempWatchConfig$playerTipUiInfo$1$1(this);
        C07UR c07ur = this.g;
        TicketData ticketDataLJJJLIIL = LJJJLIIL();
        if (ticketDataLJJJLIIL != null) {
            lValueOf = Long.valueOf(ticketDataLJJJLIIL.ticketId);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        long jLJLJL = LJLJL();
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_REPLAY_CAMERA;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(iPaidScope);
        if (map != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map.get(paidSceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, PaidReplayCameraTempWatchPlayerTipView.class);
        } else {
            interfaceC1893907Ne = null;
        }
        PaidReplayCameraTempWatchPlayerTipView paidReplayCameraTempWatchPlayerTipView = (PaidReplayCameraTempWatchPlayerTipView) interfaceC1893907Ne;
        if (paidReplayCameraTempWatchPlayerTipView != null) {
            paidReplayCameraTempWatchPlayerTipView.h = c1912407Uh;
        } else {
            paidReplayCameraTempWatchPlayerTipView = null;
        }
        Map map2 = (Map) linkedHashMap.get(this.a);
        if (map2 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map2.get(paidSceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C1893607Nb.class);
        } else {
            interfaceC1893907Ne2 = null;
        }
        C1893607Nb c1893607Nb = (C1893607Nb) interfaceC1893907Ne2;
        if (c1893607Nb != null) {
            ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
            if (replayPaidInfoLJLJJL == null || (ticketData = replayPaidInfoLJLJJL.getTicketData()) == null || (str = ticketData.paidConversionJumpUrl) == null) {
                str = "";
            }
            c1893607Nb.c = str;
        } else {
            c1893607Nb = null;
        }
        return new C07VL(c07ur, false, true, false, strValueOf, jLJLJL, 0L, c1893607Nb, true, paidReplayCameraTempWatchPlayerTipView, 8);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJJI() {
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        InterfaceC1530005s7 interfaceC1530005s73;
        InterfaceC1530005s7 interfaceC1530005s74;
        InterfaceC1530005s7 interfaceC1530005s75;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(this.a);
        InterfaceC1893907Ne interfaceC1893907Ne2 = null;
        if (map != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map.get(PaidSceneEnum.PAID_REPLAY_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne3 != null) {
                u20(C07UW.class, interfaceC1893907Ne3);
            }
        }
        Map map2 = (Map) linkedHashMap.get(this.a);
        if (map2 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map2.get(PaidSceneEnum.PAID_REPLAY_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s74, PaidReplayRoomWatchEndView.class);
        } else {
            interfaceC1893907Ne = null;
        }
        PaidReplayRoomWatchEndView paidReplayRoomWatchEndView = (PaidReplayRoomWatchEndView) interfaceC1893907Ne;
        if (paidReplayRoomWatchEndView != null) {
            paidReplayRoomWatchEndView.setUIInfo(LJJIJLIJ(1));
            u20(C07PL.class, paidReplayRoomWatchEndView);
        }
        Map map3 = (Map) linkedHashMap.get(this.a);
        if (map3 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map3.get(PaidSceneEnum.PAID_REPLAY_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, C1916607Vx.class);
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne2;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), this.E);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map4 = (Map) linkedHashMap.get(this.a);
        if (map4 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map4.get(PaidSceneEnum.PAID_REPLAY_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, PaidReplayInteractAbility.class);
            if (interfaceC1893907Ne4 != null) {
                u20(InterfaceC1910607Tp.class, interfaceC1893907Ne4);
            }
        }
        Map map5 = (Map) linkedHashMap.get(this.a);
        if (map5 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map5.get(PaidSceneEnum.PAID_REPLAY_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C1895007Np.class);
            if (interfaceC1893907Ne5 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne5);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.L9(PaidSceneEnum.PAID_REPLAY_CAMERA.name(), this);
        }
    }

    public final void LJZI() {
        Long lValueOf;
        Long lValueOf2;
        if (!LJLZ()) {
            C07UR.LIZJ(this.g, new C1913807Uv());
            return;
        }
        if (pn0().isTempWatchEnd()) {
            LJJ("tempWatch end in same CameraId");
            return;
        }
        C07UR.LIZJ(this.g, new C1913607Ut());
        InterfaceC1910607Tp interfaceC1910607TpLJJJJIZL = LJJJJIZL();
        if (interfaceC1910607TpLJJJJIZL != null) {
            interfaceC1910607TpLJJJJIZL.aP0();
        }
        C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
        if (c07v3 != null) {
            c07v3.T3(PaidSceneEnum.PAID_REPLAY_CAMERA, true);
        }
        C07PL c07pl = (C07PL) getAbility(C07PL.class);
        if (c07pl != null) {
            c07pl.setUIInfo(LJJIJLIJ(1));
        }
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.BN0(LJJIJIL(), this.E);
        }
        if (!LJLJLLL()) {
            C07UR.LIZJ(this.g, new C1914207Uz());
            return;
        }
        if (LJJJLL()) {
            C07UR c07ur = this.g;
            TicketData ticketDataLJJJLIIL = LJJJLIIL();
            if (ticketDataLJJJLIIL != null) {
                lValueOf2 = Long.valueOf(ticketDataLJJJLIIL.ticketId);
            } else {
                lValueOf2 = null;
            }
            C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf2), null));
            return;
        }
        C07UR c07ur2 = this.g;
        TicketData ticketDataLJJJLIIL2 = LJJJLIIL();
        if (ticketDataLJJJLIIL2 != null) {
            lValueOf = Long.valueOf(ticketDataLJJJLIIL2.ticketId);
        } else {
            lValueOf = null;
        }
        C07UR.LIZJ(c07ur2, new C1912607Uj(String.valueOf(lValueOf), null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidReplayCameraScene(IPaidScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIJJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerPlaying, playing:");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        LJZI();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJJIJIIJIL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> validTransition) {
        Intrinsics.checkNotNullParameter(validTransition, "validTransition");
        if (validTransition.LIZLLL instanceof C1IM9) {
            LJJ("receive RefreshPaidLiveType start refreshDataOutSide");
            LJJLIIIJ(validTransition);
        } else {
            super.LJJIJIIJIL(validTransition);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LIZIZ(int i) {
        if (pn0().hasFullRight()) {
            return;
        }
        if (!LJLZ()) {
            C07UR.LIZJ(this.g, new C1913807Uv());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgressUpdate, current: ");
        sb.append(i);
        LJJ(StringBuilderCache.release(sb));
        LJLIIL(i);
        LJLLJ(i);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void LJL(IRoom iRoom) {
        Long lValueOf;
        if (!LJLZ()) {
            C07UR.LIZJ(this.g, new C1913807Uv());
        } else {
            C07UX c07uxLJJJJ = LJJJJ();
            if (c07uxLJJJJ != null) {
                c07uxLJJJJ.BN0(LJJIJIL(), this.E);
            }
            C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
            if (c07v3 != null) {
                c07v3.T3(PaidSceneEnum.PAID_REPLAY_CAMERA, true);
            }
            C07UR.LIZJ(this.g, new C1913607Ut());
            if (LJLJLLL() && LJJJLL()) {
                C07UR c07ur = this.g;
                TicketData ticketDataLJJJLIIL = LJJJLIIL();
                if (ticketDataLJJJLIIL != null) {
                    lValueOf = Long.valueOf(ticketDataLJJJLIIL.ticketId);
                } else {
                    lValueOf = null;
                }
                C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf), null));
            }
        }
        C07PL c07pl = (C07PL) getAbility(C07PL.class);
        if (c07pl != null) {
            c07pl.onEnter();
        }
    }
}
