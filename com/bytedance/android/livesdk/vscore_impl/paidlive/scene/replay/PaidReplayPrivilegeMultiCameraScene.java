package com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay;

import X.C07NN;
import X.C07PG;
import X.C07PL;
import X.C07UR;
import X.C07UW;
import X.C07UX;
import X.C07UZ;
import X.C07V1;
import X.C07V3;
import X.C07V4;
import X.C07VL;
import X.C1893607Nb;
import X.C1895007Np;
import X.C1912407Uh;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1913607Ut;
import X.C1913807Uv;
import X.C1914207Uz;
import X.C2452309cU;
import X.C2513809mP;
import X.C2556109tE;
import X.InterfaceC1530005s7;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1913207Up;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PrivilegeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container.PaidReplayRoomWatchEndView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.replay.PaidReplayCameraTempWatchPlayerTipView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.replay.paid.ReplayUpdatePaidData;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidReplayPrivilegeMultiCameraScene extends PaidReplayRoomScene {
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final int LJLJJI() {
        return R.string.__res_0x7f11ad87;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final int LJLJJLL() {
        return R.string.__res_0x7f11ad8c;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIJ() {
        super.LJIIJ();
        LJZI();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJJLL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJLZ = LJLZ();
        boolean z = false;
        if (c2556109tELJLZ != null && (c2513809mP = c2556109tELJLZ.d) != null && c2513809mP.c == 0) {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final boolean LJLJLLL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJLZ = LJLZ();
        boolean z = false;
        if (c2556109tELJLZ != null && (c2513809mP = c2556109tELJLZ.d) != null && c2513809mP.b == 0) {
            z = true;
        }
        return !z;
    }

    public final C2556109tE LJLZ() {
        Map<Integer, C2556109tE> privilegeInfo;
        IMainEpisode iMainEpisodeLJLIL = LJLIL();
        if (iMainEpisodeLJLIL != null && (privilegeInfo = iMainEpisodeLJLIL.getPrivilegeInfo()) != null) {
            return privilegeInfo.get(Integer.valueOf(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA.getPaidLiveTypeInt()));
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07UZ LJJIJIL() {
        String string;
        C07V1 c07v1F7;
        C07UZ c07uzLJJIJIL = super.LJJIJIL();
        C2556109tE c2556109tELJLZ = LJLZ();
        if (c2556109tELJLZ == null || (string = Long.valueOf(c2556109tELJLZ.a).toString()) == null) {
            string = "0";
        }
        c07uzLJJIJIL.LIZIZ = string;
        c07uzLJJIJIL.LIZ = this.g;
        C07V4 c07v4 = (C07V4) C07NN.LIZIZ(this.a).Kg(C07V4.class);
        if (c07v4 != null) {
            c07v1F7 = c07v4.F7();
        } else {
            c07v1F7 = null;
        }
        c07uzLJJIJIL.LJFF = c07v1F7;
        return c07uzLJJIJIL;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07VL LJJIJL() {
        Long lValueOf;
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        String str;
        C2452309cU c2452309cU;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        C1912407Uh c1912407Uh = new C1912407Uh();
        c1912407Uh.LIZ = "试看中%time%，观看完整版";
        c1912407Uh.LIZJ = new PaidReplayPrivilegeMultiCameraScene$buildTempWatchConfig$playerTipUiInfo$1$1(this);
        C07UR c07ur = this.g;
        C2556109tE c2556109tELJLZ = LJLZ();
        if (c2556109tELJLZ != null) {
            lValueOf = Long.valueOf(c2556109tELJLZ.a);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        long jLJLJL = LJLJL();
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA;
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
            C2556109tE c2556109tELJLZ2 = LJLZ();
            if (c2556109tELJLZ2 == null || (c2452309cU = c2556109tELJLZ2.e) == null || (str = c2452309cU.b) == null) {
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
        if (map != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne3 != null) {
                u20(C07UW.class, interfaceC1893907Ne3);
            }
        }
        Map map2 = (Map) linkedHashMap.get(this.a);
        if (map2 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map2.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA)) != null) {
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
        if (map3 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map3.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, PrivilegeAuthenticationAbility.class);
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne2;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), this.E);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map4 = (Map) linkedHashMap.get(this.a);
        if (map4 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map4.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, PaidReplayInteractAbility.class);
            if (interfaceC1893907Ne4 != null) {
                u20(InterfaceC1910607Tp.class, interfaceC1893907Ne4);
            }
        }
        Map map5 = (Map) linkedHashMap.get(this.a);
        if (map5 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map5.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C1895007Np.class);
            if (interfaceC1893907Ne5 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne5);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.L9(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA.name(), this);
        }
    }

    public final void LJZI() {
        Long lValueOf;
        Long lValueOf2;
        IMainEpisode iMainEpisodeLJLIL = LJLIL();
        if (iMainEpisodeLJLIL != null && iMainEpisodeLJLIL.isPrivilegeCameraReplay()) {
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
                c07v3.T3(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA, true);
            }
            if (!LJLJLLL()) {
                C07UR.LIZJ(this.g, new C1914207Uz());
                return;
            }
            if (LJJJLL()) {
                C07UR c07ur = this.g;
                C2556109tE c2556109tELJLZ = LJLZ();
                if (c2556109tELJLZ != null) {
                    lValueOf2 = Long.valueOf(c2556109tELJLZ.a);
                } else {
                    lValueOf2 = null;
                }
                C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf2), null));
                LJJ("onPlayerPlaying: send AuthCheckPaidDelivery cuz change to subCamera");
                return;
            }
            C07UR c07ur2 = this.g;
            C2556109tE c2556109tELJLZ2 = LJLZ();
            if (c2556109tELJLZ2 != null) {
                lValueOf = Long.valueOf(c2556109tELJLZ2.a);
            } else {
                lValueOf = null;
            }
            C07UR.LIZJ(c07ur2, new C1912607Uj(String.valueOf(lValueOf), null));
            return;
        }
        C07UR.LIZJ(this.g, new C1913807Uv());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidReplayPrivilegeMultiCameraScene(IPaidScope scope) {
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

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LIZIZ(int i) {
        if (pn0().hasFullRight()) {
            return;
        }
        IMainEpisode iMainEpisodeLJLIL = LJLIL();
        if (iMainEpisodeLJLIL != null && iMainEpisodeLJLIL.isPrivilegeCameraReplay()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProgressUpdate, current: ");
            sb.append(i);
            LJJ(StringBuilderCache.release(sb));
            LJLIIL(i);
            LJLLJ(i);
            return;
        }
        C07UR.LIZJ(this.g, new C1913807Uv());
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void LJL(IRoom iRoom) {
        Long lValueOf;
        IMainEpisode iMainEpisodeLJLIL = LJLIL();
        if (iMainEpisodeLJLIL != null && iMainEpisodeLJLIL.isPrivilegeCameraReplay()) {
            C07UX c07uxLJJJJ = LJJJJ();
            if (c07uxLJJJJ != null) {
                c07uxLJJJJ.BN0(LJJIJIL(), this.E);
            }
            C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
            if (c07v3 != null) {
                c07v3.T3(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA, true);
            }
            if (LJLJLLL() && LJJJLL()) {
                C07UR.LIZJ(this.g, new C1913607Ut());
                C07UR c07ur = this.g;
                C2556109tE c2556109tELJLZ = LJLZ();
                Long lValueOf2 = null;
                if (c2556109tELJLZ != null) {
                    lValueOf = Long.valueOf(c2556109tELJLZ.a);
                } else {
                    lValueOf = null;
                }
                C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf), null));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomEnter: send AuthCheckPaidDelivery entityid:");
                C2556109tE c2556109tELJLZ2 = LJLZ();
                if (c2556109tELJLZ2 != null) {
                    lValueOf2 = Long.valueOf(c2556109tELJLZ2.a);
                }
                sb.append(lValueOf2);
                LJJ(StringBuilderCache.release(sb));
            }
            if (!LJLJLLL() && pn0().hasBuyTicket()) {
                LJJ("enter fallback error data, force onPlayerPlaying");
                LJIIJJI(true);
            }
        } else {
            C07UR.LIZJ(this.g, new C1913807Uv());
        }
        C07PL c07pl = (C07PL) getAbility(C07PL.class);
        if (c07pl != null) {
            c07pl.onEnter();
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final void LJLLL(int i, Integer num, Integer num2, Long l, Long l2) {
        long jLongValue;
        int iIntValue;
        C2556109tE c2556109tEPrivilegeCameraReplayInfo;
        C2513809mP c2513809mP;
        C2556109tE c2556109tEPrivilegeCameraReplayInfo2;
        C2513809mP c2513809mP2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePaidData: retType: ");
        sb.append(i);
        sb.append(", viewRight: ");
        sb.append(num);
        sb.append(", delivery: ");
        sb.append(num2);
        sb.append(", ticketId: ");
        sb.append(l);
        sb.append(", parentTicketId: ");
        sb.append(l2);
        LJJ(StringBuilderCache.release(sb));
        if (num != null) {
            int iIntValue2 = num.intValue();
            IMainEpisode iMainEpisodeLJLIL = LJLIL();
            if (iMainEpisodeLJLIL != null && (c2556109tEPrivilegeCameraReplayInfo2 = iMainEpisodeLJLIL.privilegeCameraReplayInfo()) != null && (c2513809mP2 = c2556109tEPrivilegeCameraReplayInfo2.d) != null) {
                c2513809mP2.b = iIntValue2;
            }
        }
        if (num2 != null) {
            int iIntValue3 = num2.intValue();
            IMainEpisode iMainEpisodeLJLIL2 = LJLIL();
            if (iMainEpisodeLJLIL2 != null && (c2556109tEPrivilegeCameraReplayInfo = iMainEpisodeLJLIL2.privilegeCameraReplayInfo()) != null && (c2513809mP = c2556109tEPrivilegeCameraReplayInfo.d) != null) {
                c2513809mP.c = iIntValue3;
            }
        }
        getDataCenter().lambda$put$1("data_vs_episode_data", getEpisode());
        LJLLLL();
        MutableLiveData<ReplayUpdatePaidData> mutableLiveData = this.h.b;
        ReplayUpdatePaidData replayUpdatePaidData = new ReplayUpdatePaidData();
        replayUpdatePaidData.LIZ = 2;
        Long lLJLJLJ = LJLJLJ();
        if (lLJLJLJ != null) {
            jLongValue = lLJLJLJ.longValue();
        } else {
            jLongValue = 0;
        }
        replayUpdatePaidData.LIZIZ = jLongValue;
        int iIntValue4 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        replayUpdatePaidData.LJ = iIntValue;
        if (num2 != null) {
            iIntValue4 = num2.intValue();
        }
        replayUpdatePaidData.LIZLLL = iIntValue4;
        mutableLiveData.setValue(replayUpdatePaidData);
    }
}
