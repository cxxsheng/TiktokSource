package com.bytedance.android.livesdk.vscore_impl.paidlive.scene;

import X.C04V0;
import X.C07NN;
import X.C07O6;
import X.C07OB;
import X.C07OD;
import X.C07PG;
import X.C07PL;
import X.C07UP;
import X.C07UR;
import X.C07UW;
import X.C07UX;
import X.C07UZ;
import X.C07V1;
import X.C07V3;
import X.C07V4;
import X.C07VL;
import X.C07VM;
import X.C07W4;
import X.C07W5;
import X.C1621630sBy;
import X.C1704906fE;
import X.C1750406mZ;
import X.C1895307Ns;
import X.C1912407Uh;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1913607Ut;
import X.C1913807Uv;
import X.C1914207Uz;
import X.C2452309cU;
import X.C2513809mP;
import X.C2556109tE;
import X.C909610ZfY;
import X.C929640aBr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1530005s7;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1913207Up;
import android.os.Bundle;
import android.view.MotionEvent;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PrivilegeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.PaidCameraTempWatchPlayerTipView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.PrivilegeCameraPreviewMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PrivilegeMultiCameraScene extends PaidRoomScene {
    public long B;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJIL() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_PRIVILEGE_CAMERA;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void onInit() {
        super.onInit();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final boolean O00() {
        if (LJLIIL() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJJLL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJLIIL = LJLIIL();
        boolean z = false;
        if (c2556109tELJLIIL != null && (c2513809mP = c2556109tELJLIIL.d) != null && c2513809mP.c == 0) {
            z = true;
        }
        return !z;
    }

    public final boolean LJLIL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJLIIL = LJLIIL();
        boolean z = false;
        if (c2556109tELJLIIL != null && (c2513809mP = c2556109tELJLIIL.d) != null && c2513809mP.b == 0) {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07UZ LJJIJIL() {
        String string;
        C07V1 c07v1F7;
        C07UZ c07uz = new C07UZ();
        C2556109tE c2556109tELJLIIL = LJLIIL();
        if (c2556109tELJLIIL == null || (string = Long.valueOf(c2556109tELJLIIL.a).toString()) == null) {
            string = "0";
        }
        c07uz.LIZIZ = string;
        c07uz.LIZ = this.g;
        C07V4 c07v4 = (C07V4) C07NN.LIZIZ(this.a).Kg(C07V4.class);
        if (c07v4 != null) {
            c07v1F7 = c07v4.F7();
        } else {
            c07v1F7 = null;
        }
        c07uz.LJFF = c07v1F7;
        return c07uz;
    }

    public final C2556109tE LJLIIL() {
        EpisodeExtraInfo episodeExtraInfo;
        Map<String, C2556109tE> privilegeInfo;
        Room roomLJJJJLI = LJJJJLI();
        if (roomLJJJJLI != null && (episodeExtraInfo = roomLJJJJLI.episodeExtra) != null && (privilegeInfo = episodeExtraInfo.getPrivilegeInfo()) != null) {
            return privilegeInfo.get(String.valueOf(PaidSceneEnum.PAID_PRIVILEGE_CAMERA.getPaidLiveTypeInt()));
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07VL LJJIJL() {
        String str;
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        C2452309cU c2452309cU;
        String str2;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        C1912407Uh c1912407Uh = new C1912407Uh();
        c1912407Uh.LIZJ = new PrivilegeMultiCameraScene$buildTempWatchConfig$playerTipUiInfo$1$1(this);
        C07UR c07ur = this.g;
        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter());
        String str3 = "";
        if (vSCameraInfoLJIILLIIL == null || (str = vSCameraInfoLJIILLIIL.cameraIdStr) == null) {
            str = "";
        }
        long jLJJJJJ = LJJJJJ();
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_PRIVILEGE_CAMERA;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(iPaidScope);
        if (map != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map.get(paidSceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, PaidCameraTempWatchPlayerTipView.class);
        } else {
            interfaceC1893907Ne = null;
        }
        PaidCameraTempWatchPlayerTipView paidCameraTempWatchPlayerTipView = (PaidCameraTempWatchPlayerTipView) interfaceC1893907Ne;
        if (paidCameraTempWatchPlayerTipView != null) {
            paidCameraTempWatchPlayerTipView.g = c1912407Uh;
        } else {
            paidCameraTempWatchPlayerTipView = null;
        }
        Map map2 = (Map) linkedHashMap.get(this.a);
        if (map2 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map2.get(paidSceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C07OD.class);
        } else {
            interfaceC1893907Ne2 = null;
        }
        PaidRoomTempWatchCard paidRoomTempWatchCard = (PaidRoomTempWatchCard) interfaceC1893907Ne2;
        if (paidRoomTempWatchCard != null) {
            C2556109tE c2556109tELJLIIL = LJLIIL();
            if (c2556109tELJLIIL != null && (c2452309cU = c2556109tELJLIIL.e) != null && (str2 = c2452309cU.b) != null) {
                str3 = str2;
            }
            paidRoomTempWatchCard.d = str3;
        } else {
            paidRoomTempWatchCard = null;
        }
        return new C07VL(c07ur, true, true, false, str, jLJJJJJ, 0L, paidRoomTempWatchCard, true, paidCameraTempWatchPlayerTipView, 8);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJJI() {
        InterfaceC1893907Ne interfaceC1893907Ne;
        C07PL c07pl;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        InterfaceC1530005s7 interfaceC1530005s72;
        InterfaceC1530005s7 interfaceC1530005s73;
        InterfaceC1530005s7 interfaceC1530005s74;
        InterfaceC1893907Ne interfaceC1893907Ne3;
        InterfaceC1530005s7 interfaceC1530005s75;
        InterfaceC1530005s7 interfaceC1530005s76;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(this.a);
        InterfaceC1893907Ne interfaceC1893907Ne4 = null;
        if (map != null && (interfaceC1530005s76 = (InterfaceC1530005s7) map.get(PaidSceneEnum.PAID_PRIVILEGE_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s76, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne5 != null) {
                u20(C07UW.class, interfaceC1893907Ne5);
            }
        }
        if (this.b.isPreview()) {
            Map map2 = (Map) linkedHashMap.get(this.a);
            if (map2 != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map2.get(PaidSceneEnum.PAID_PRIVILEGE_CAMERA)) != null) {
                ScopeManager.LIZ.getClass();
                interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, PrivilegeCameraPreviewMaskView.class);
            } else {
                interfaceC1893907Ne3 = null;
            }
            c07pl = (C07PL) interfaceC1893907Ne3;
        } else {
            Map map3 = (Map) linkedHashMap.get(this.a);
            if (map3 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map3.get(PaidSceneEnum.PAID_PRIVILEGE_CAMERA)) != null) {
                ScopeManager.LIZ.getClass();
                interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, PaidRoomTempWatchEndView.class);
            } else {
                interfaceC1893907Ne = null;
            }
            c07pl = (C07PL) interfaceC1893907Ne;
        }
        if (c07pl != null) {
            c07pl.setUIInfo(LJJIJLIJ(1));
            u20(C07PL.class, c07pl);
        }
        Map map4 = (Map) linkedHashMap.get(this.a);
        if (map4 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map4.get(PaidSceneEnum.PAID_PRIVILEGE_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s74, PrivilegeAuthenticationAbility.class);
        } else {
            interfaceC1893907Ne2 = null;
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne2;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), null);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map5 = (Map) linkedHashMap.get(this.a);
        if (map5 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map5.get(PaidSceneEnum.PAID_PRIVILEGE_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, C1895307Ns.class);
        }
        C1895307Ns c1895307Ns = (C1895307Ns) interfaceC1893907Ne4;
        if (c1895307Ns != null) {
            c1895307Ns.e = PaidSceneEnum.PAID_PRIVILEGE_CAMERA.getPaidLiveTypeInt();
            u20(InterfaceC1910607Tp.class, c1895307Ns);
        }
        Map map6 = (Map) linkedHashMap.get(this.a);
        if (map6 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map6.get(PaidSceneEnum.PAID_PRIVILEGE_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne6 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, C07O6.class);
            if (interfaceC1893907Ne6 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne6);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.L9(PaidSceneEnum.PAID_PRIVILEGE_CAMERA.name(), this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivilegeMultiCameraScene(IPaidScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.B = -1L;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIIIZZ(boolean z) {
        if (!C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) {
            LJJ("skip do onPlayerBackgroundHandlerRunning cuz not in camera");
        } else {
            super.LJIIIIZZ(z);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIIZ(boolean z) {
        if (!C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) {
            LJJ("skip do onPlayerPlayingHandlerRunning cuz not in camera");
        } else {
            super.LJIIIZ(z);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIILJJIL(boolean z) {
        if (!C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) {
            LJJ("skip do onPlayerMute cuz not in camera");
        } else {
            super.LJIILJJIL(z);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LIZLLL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerReleased release: ");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        C07UR.LIZJ(this.g, new C1913807Uv());
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIILLIIL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (!C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) {
            LJJ("skip do delivery cuz not in camera");
        } else {
            super.LJIILLIIL(transition);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIIZILJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        C07W5 c07w5;
        int i;
        Intrinsics.checkNotNullParameter(transition, "transition");
        SIDE_EFFECT side_effect = transition.LIZLLL;
        if (side_effect instanceof C07W5) {
            c07w5 = (C07W5) side_effect;
            if (c07w5 == null) {
            }
            if (C04V0.LIZ == 0 && c07w5 != null && (i = c07w5.LIZJ) > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update reportInterval from ");
                sb.append(this.i);
                sb.append(" to ");
                sb.append(i);
                LJJ(StringBuilderCache.release(sb));
                this.i = i;
                return;
            }
            return;
        }
        c07w5 = null;
        LJJ("doServerTimeCountDownUpdate null event, return");
        if (C04V0.LIZ == 0) {
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJLIIIIJ(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C1750406mZ value = this.d.gl1().getValue();
        if (value != null && !value.LIZ) {
            return false;
        }
        if (pn0().isTempWatchEnd()) {
            InterfaceC1910607Tp interfaceC1910607TpLJJJJIZL = LJJJJIZL();
            if (interfaceC1910607TpLJJJJIZL != null) {
                interfaceC1910607TpLJJJJIZL.rk0(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ticket_entrance", "live_machine_tryend_card")), "live_machine_try_buyticket_bar", true, null);
            }
            return true;
        }
        if (!pn0().isDeliveryTipShow()) {
            return false;
        }
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.uO0();
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_DELIVERY_BUTTON_CLICK, null, null, this.b.name(), PaidSceneEnum.PAID_PRIVILEGE_CAMERA.name(), 6, null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        PaidLivePingV2Response paidLivePingV2Response;
        C2556109tE c2556109tELJLIIL;
        Intrinsics.checkNotNullParameter(transition, "transition");
        int i = 1;
        if (((PaidSceneState) transition.LIZ).hasFullRight()) {
            C2556109tE c2556109tELJLIIL2 = LJLIIL();
            if (c2556109tELJLIIL2 != null) {
                C2513809mP c2513809mP = c2556109tELJLIIL2.d;
                if (c2513809mP != null) {
                    c2513809mP.b = 1;
                    c2513809mP.c = 1;
                }
                LJJ("refreshDataToOutSide already full watch right !");
            }
            LJJZ();
            return;
        }
        C07VM c07vm = (C07VM) transition.LIZIZ;
        if (c07vm instanceof C1912607Uj) {
            paidLivePingV2Response = ((C1912607Uj) c07vm).LIZIZ;
        } else if (c07vm instanceof C1912507Ui) {
            paidLivePingV2Response = ((C1912507Ui) c07vm).LIZIZ;
        } else {
            return;
        }
        if (paidLivePingV2Response != null && (c2556109tELJLIIL = LJLIIL()) != null) {
            if (paidLivePingV2Response.c != 2) {
                i = 0;
            }
            C2513809mP c2513809mP2 = c2556109tELJLIIL.d;
            if (c2513809mP2 != null) {
                c2513809mP2.b = i;
                c2513809mP2.c = paidLivePingV2Response.f;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshDataToOutSide! delivery : ");
            sb.append(paidLivePingV2Response.f);
            sb.append(" , viewRight: ");
            sb.append(i);
            LJJ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07UP LJJIJLIJ(int i) {
        boolean zX0;
        String strLJJIII;
        String strLJJIII2;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null) {
            zX0 = roomContext.x0();
        } else {
            zX0 = false;
        }
        C07UP c07up = new C07UP();
        c07up.LIZ = i;
        if (i != 1) {
            if (i == 2) {
                if (zX0) {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a32d);
                } else {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33d);
                }
                c07up.LJ = strLJJIII2;
                c07up.LJFF = "";
                c07up.LJII = C1621630sBy.LJJIII(R.string.__res_0x7f11a345);
            }
        } else {
            c07up.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a343);
            if (zX0) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a3af);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a3b1);
            }
            c07up.LJFF = strLJJIII;
            c07up.LJII = C1621630sBy.LJJIII(R.string.__res_0x7f11a3b2);
        }
        if (this.b.isPreview()) {
            c07up.LJIIIZ = new ALambdaS887S0100000_3(this, 939);
            Bundle bundle = new Bundle();
            bundle.putString("enter_method", "paidlive_window_tryend");
            c07up.LJIIJJI = new ALambdaS476S0200000_3(bundle, this, 134);
        }
        return c07up;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void LJL(IRoom iRoom) {
        Long lValueOf;
        if (LJLIIL() == null) {
            C07UR.LIZJ(this.g, new C1913807Uv());
        } else {
            C07UX c07uxLJJJJ = LJJJJ();
            Long lValueOf2 = null;
            if (c07uxLJJJJ != null) {
                c07uxLJJJJ.BN0(LJJIJIL(), null);
            }
            C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
            if (c07v3 != null) {
                c07v3.T3(PaidSceneEnum.PAID_PRIVILEGE_CAMERA, true);
            }
            if (LJLIL() && LJJJLL()) {
                C07UR.LIZJ(this.g, new C1913607Ut());
                LJJLIIIJILLIZJL();
                C07UR c07ur = this.g;
                C2556109tE c2556109tELJLIIL = LJLIIL();
                if (c2556109tELJLIIL != null) {
                    lValueOf = Long.valueOf(c2556109tELJLIIL.a);
                } else {
                    lValueOf = null;
                }
                C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf), null));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomEnter: send AuthCheckPaidDelivery entityid:");
                C2556109tE c2556109tELJLIIL2 = LJLIIL();
                if (c2556109tELJLIIL2 != null) {
                    lValueOf2 = Long.valueOf(c2556109tELJLIIL2.a);
                }
                sb.append(lValueOf2);
                LJJ(StringBuilderCache.release(sb));
            }
            if (!LJLIL() && pn0().hasBuyTicket()) {
                LJJ("enter fallback error data, force onPlayerPlaying");
                LJIIJJI(true);
            }
        }
        C07PL c07pl = (C07PL) getAbility(C07PL.class);
        if (c07pl != null) {
            c07pl.onEnter();
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIJJI(boolean z) {
        Long lValueOf;
        long jLongValue;
        InterfaceC1162204Zt<Long> cameraId;
        Long lValueOf2;
        Long lValueOf3;
        C07OB roomContext;
        InterfaceC1162204Zt<Long> cameraId2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerPlaying, playing:");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        if (LJLIIL() == null) {
            C07UR.LIZJ(this.g, new C1913807Uv());
            return;
        }
        if (pn0().isTempWatchEnd() && (roomContext = this.a.getPaidScopeDataProvider().getRoomContext()) != null && (cameraId2 = roomContext.getCameraId()) != null && cameraId2.getValue().longValue() == this.B) {
            LJJ("tempWatch end in same CameraId");
            return;
        }
        C07UR.LIZJ(this.g, new C1913807Uv());
        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter());
        if (vSCameraInfoLJIILLIIL != null && vSCameraInfoLJIILLIIL.isPaidCamera()) {
            LJJ("currentCamera is singlePaidCamera, skip");
            return;
        }
        C07UR.LIZJ(this.g, new C1913607Ut());
        LJJLIIIJILLIZJL();
        C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
        if (c07v3 != null) {
            c07v3.T3(PaidSceneEnum.PAID_PRIVILEGE_CAMERA, true);
        }
        if (RoomKt.LIZ(LJJJJLI()) && C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) {
            if (!LJLIL()) {
                C07UR.LIZJ(this.g, new C1914207Uz());
            } else if (LJJJLL()) {
                C07UR c07ur = this.g;
                C2556109tE c2556109tELJLIIL = LJLIIL();
                if (c2556109tELJLIIL != null) {
                    lValueOf3 = Long.valueOf(c2556109tELJLIIL.a);
                } else {
                    lValueOf3 = null;
                }
                C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf3), null));
                LJJ("onPlayerPlaying: send AuthCheckPaidDelivery cuz change to subCamera");
            } else {
                C07UR c07ur2 = this.g;
                C2556109tE c2556109tELJLIIL2 = LJLIIL();
                if (c2556109tELJLIIL2 != null) {
                    lValueOf2 = Long.valueOf(c2556109tELJLIIL2.a);
                } else {
                    lValueOf2 = null;
                }
                C07UR.LIZJ(c07ur2, new C1912607Uj(String.valueOf(lValueOf2), null));
            }
        } else if (LJJJLL()) {
            C07UR c07ur3 = this.g;
            C2556109tE c2556109tELJLIIL3 = LJLIIL();
            if (c2556109tELJLIIL3 != null) {
                lValueOf = Long.valueOf(c2556109tELJLIIL3.a);
            } else {
                lValueOf = null;
            }
            C07UR.LIZJ(c07ur3, new C1912507Ui(String.valueOf(lValueOf), null));
            LJJ("onPlayerPlaying: send AuthCheckPaidDelivery when not in subCamera");
        }
        C07OB roomContext2 = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext2 != null && (cameraId = roomContext2.getCameraId()) != null) {
            jLongValue = cameraId.getValue().longValue();
        } else {
            jLongValue = -1;
        }
        this.B = jLongValue;
    }
}
