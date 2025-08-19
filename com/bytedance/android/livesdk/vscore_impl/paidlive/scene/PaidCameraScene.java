package com.bytedance.android.livesdk.vscore_impl.paidlive.scene;

import X.C07NN;
import X.C07O3;
import X.C07O8;
import X.C07OB;
import X.C07OE;
import X.C07P2;
import X.C07PG;
import X.C07PL;
import X.C07UI;
import X.C07UP;
import X.C07UR;
import X.C07UV;
import X.C07UW;
import X.C07UX;
import X.C07UY;
import X.C07UZ;
import X.C07V1;
import X.C07V3;
import X.C07V4;
import X.C07VL;
import X.C07VM;
import X.C07W4;
import X.C0A1Y;
import X.C0ZP4;
import X.C1621630sBy;
import X.C1704906fE;
import X.C1750406mZ;
import X.C1756906nc;
import X.C1884107Jk;
import X.C1912007Ud;
import X.C1912407Uh;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1912907Um;
import X.C1913007Un;
import X.C1913607Ut;
import X.C1913807Uv;
import X.C1914207Uz;
import X.C1915807Vp;
import X.C1IM9;
import X.C903530ZPw;
import X.C909610ZfY;
import X.C929640aBr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1530005s7;
import X.InterfaceC1876707Go;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1910807Tr;
import X.InterfaceC1913207Up;
import android.os.Bundle;
import android.view.MotionEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_TEMP_WATCH_CONFIG;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.common.PaidPreloadDataType;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.PaidCameraTempWatchPlayerTipView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.PaidCameraPreviewMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.PaidLiveCamBaseInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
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
public final class PaidCameraScene extends PaidRoomScene implements InterfaceC1910807Tr {
    public long B;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJIL() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_CAMERA;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void onInit() {
        super.onInit();
    }

    public final CameraPaidInfo LJLJI() {
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI = LJLJJI();
        if (iMainVSCameraInfoLJLJJI != null) {
            return iMainVSCameraInfoLJLJJI.getCameraPaidInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final boolean O00() {
        return C1884107Jk.LIZJ(LJJJJLI());
    }

    public final IMainVSCameraInfo LJLJJI() {
        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter());
        if (vSCameraInfoLJIILLIIL != null) {
            return (IMainVSCameraInfo) vSCameraInfoLJIILLIIL.castToOrNull(IMainVSCameraInfo.class);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void onDestroy() {
        C07UV c07uv = (C07UV) getAbility(C07UV.class);
        if (c07uv != null) {
            c07uv.release();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJJI() {
        C07UY c07uy;
        Long lValueOf;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        if (VSSettingKeys.LIVE_ENT_BILL_PAGE_PRE_CACHE_CONFIG.getValue().LIZ() && (c07uy = (C07UY) C07NN.LIZIZ(this.a).Kg(C07UY.class)) != null) {
            CameraPaidInfo cameraPaidInfoLJLJI = LJLJI();
            if (cameraPaidInfoLJLJI != null && (paidLiveCamBaseInfo = cameraPaidInfoLJLJI.e) != null) {
                lValueOf = Long.valueOf(paidLiveCamBaseInfo.c);
            } else {
                lValueOf = null;
            }
            c07uy.Ac(String.valueOf(lValueOf), PaidSceneEnum.PAID_CAMERA, PaidPreloadDataType.BUY_PANEL, 0);
        }
    }

    public final boolean LJLIIL() {
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI;
        CameraPaidInfo cameraPaidInfo;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI2 = LJLJJI();
        if (iMainVSCameraInfoLJLJJI2 != null && iMainVSCameraInfoLJLJJI2.isPaidCamera() && ((iMainVSCameraInfoLJLJJI = LJLJJI()) == null || (cameraPaidInfo = iMainVSCameraInfoLJLJJI.getCameraPaidInfo()) == null || (paidLiveCamBaseInfo = cameraPaidInfo.e) == null || paidLiveCamBaseInfo.f != 0)) {
            return true;
        }
        return false;
    }

    public final boolean LJLIL() {
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI;
        CameraPaidInfo cameraPaidInfo;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI2 = LJLJJI();
        if (iMainVSCameraInfoLJLJJI2 != null && iMainVSCameraInfoLJLJJI2.isPaidCamera() && ((iMainVSCameraInfoLJLJJI = LJLJJI()) == null || (cameraPaidInfo = iMainVSCameraInfoLJLJJI.getCameraPaidInfo()) == null || (paidLiveCamBaseInfo = cameraPaidInfo.e) == null || paidLiveCamBaseInfo.e != 0)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07UZ LJJIJIL() {
        long j;
        C07V1 c07v1F7;
        CameraPaidInfo cameraPaidInfo;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        C07UZ c07uz = new C07UZ();
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI = LJLJJI();
        if (iMainVSCameraInfoLJLJJI != null && (cameraPaidInfo = iMainVSCameraInfoLJLJJI.getCameraPaidInfo()) != null && (paidLiveCamBaseInfo = cameraPaidInfo.e) != null) {
            j = paidLiveCamBaseInfo.c;
        } else {
            j = 0;
        }
        String strValueOf = String.valueOf(j);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c07uz.LIZIZ = strValueOf;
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

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final long LJJJJJ() {
        CameraPaidInfo cameraPaidInfo;
        CameraPaidInfo cameraPaidInfo2;
        if (C1913007Un.LIZ.getValue().booleanValue()) {
            return LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZIZ();
        }
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI = LJLJJI();
        if (iMainVSCameraInfoLJLJJI != null && (cameraPaidInfo = iMainVSCameraInfoLJLJJI.getCameraPaidInfo()) != null && cameraPaidInfo.b > 0) {
            IMainVSCameraInfo iMainVSCameraInfoLJLJJI2 = LJLJJI();
            if (iMainVSCameraInfoLJLJJI2 != null && (cameraPaidInfo2 = iMainVSCameraInfoLJLJJI2.getCameraPaidInfo()) != null) {
                return cameraPaidInfo2.b;
            }
            return -1L;
        }
        return LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07VL LJJIJL() {
        String cameraIdStr;
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        C0A1Y c0a1y;
        String str;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        C1912407Uh c1912407Uh = new C1912407Uh();
        c1912407Uh.LIZJ = new PaidCameraScene$buildTempWatchConfig$playerTipUiInfo$1$1(this);
        C07UR c07ur = this.g;
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI = LJLJJI();
        String str2 = "";
        if (iMainVSCameraInfoLJLJJI == null || (cameraIdStr = iMainVSCameraInfoLJLJJI.getCameraIdStr()) == null) {
            cameraIdStr = "";
        }
        long jLJJJJJ = LJJJJJ();
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_CAMERA;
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
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C07OE.class);
        } else {
            interfaceC1893907Ne2 = null;
        }
        PaidRoomTempWatchCard paidRoomTempWatchCard = (PaidRoomTempWatchCard) interfaceC1893907Ne2;
        if (paidRoomTempWatchCard != null) {
            CameraPaidInfo cameraPaidInfoLJLJI = LJLJI();
            if (cameraPaidInfoLJLJI != null && (c0a1y = cameraPaidInfoLJLJI.f) != null && (str = c0a1y.c) != null) {
                str2 = str;
            }
            paidRoomTempWatchCard.d = str2;
        } else {
            paidRoomTempWatchCard = null;
        }
        return new C07VL(c07ur, true, true, false, cameraIdStr, jLJJJJJ, 0L, paidRoomTempWatchCard, true, paidCameraTempWatchPlayerTipView, 8);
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
        InterfaceC1530005s7 interfaceC1530005s75;
        InterfaceC1893907Ne interfaceC1893907Ne3;
        InterfaceC1530005s7 interfaceC1530005s76;
        InterfaceC1530005s7 interfaceC1530005s77;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(this.a);
        if (map != null && (interfaceC1530005s77 = (InterfaceC1530005s7) map.get(PaidSceneEnum.PAID_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s77, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne4 != null) {
                u20(C07UW.class, interfaceC1893907Ne4);
            }
        }
        if (this.b.isPreview()) {
            Map map2 = (Map) linkedHashMap.get(this.a);
            if (map2 != null && (interfaceC1530005s76 = (InterfaceC1530005s7) map2.get(PaidSceneEnum.PAID_CAMERA)) != null) {
                ScopeManager.LIZ.getClass();
                interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s76, PaidCameraPreviewMaskView.class);
            } else {
                interfaceC1893907Ne3 = null;
            }
            c07pl = (C07PL) interfaceC1893907Ne3;
        } else {
            Map map3 = (Map) linkedHashMap.get(this.a);
            if (map3 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map3.get(PaidSceneEnum.PAID_CAMERA)) != null) {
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
        if (map4 != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map4.get(PaidSceneEnum.PAID_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, PaidRoomAuthenticationAbility.class);
        } else {
            interfaceC1893907Ne2 = null;
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne2;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), null);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map5 = (Map) linkedHashMap.get(this.a);
        if (map5 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map5.get(PaidSceneEnum.PAID_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s74, C07O3.class);
            if (interfaceC1893907Ne5 != null) {
                u20(InterfaceC1910607Tp.class, interfaceC1893907Ne5);
            }
        }
        Map map6 = (Map) linkedHashMap.get(this.a);
        if (map6 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map6.get(PaidSceneEnum.PAID_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne6 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, C07O8.class);
            if (interfaceC1893907Ne6 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne6);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.L9(PaidSceneEnum.PAID_CAMERA.name(), this);
        }
        Map map7 = (Map) linkedHashMap.get(this.a);
        if (map7 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map7.get(PaidSceneEnum.PAID_CAMERA)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne7 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, C07UI.class);
            if (interfaceC1893907Ne7 != null) {
                u20(C07UV.class, interfaceC1893907Ne7);
            }
        }
    }

    public final void LJLJJL() {
        long jLongValue;
        InterfaceC1162204Zt<Long> cameraId;
        Long lValueOf;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        Long lValueOf2;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo2;
        C07OB roomContext;
        InterfaceC1162204Zt<Long> cameraId2;
        if (!C1884107Jk.LIZJ(LJJJJLI())) {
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
            C07UR.LIZJ(this.g, new C1913607Ut());
            LJJLIIIJILLIZJL();
            LJJIZ();
            C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
            if (c07v3 != null) {
                c07v3.T3(PaidSceneEnum.PAID_CAMERA, true);
            }
            LJJJZ();
            C07PL c07pl = (C07PL) getAbility(C07PL.class);
            if (c07pl != null) {
                c07pl.setUIInfo(LJJIJLIJ(1));
            }
            C07UX c07uxLJJJJ = LJJJJ();
            if (c07uxLJJJJ != null) {
                c07uxLJJJJ.BN0(LJJIJIL(), null);
            }
            if (RoomKt.LIZ(LJJJJLI()) && C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) {
                if (!LJLIL()) {
                    C07UR.LIZJ(this.g, new C1914207Uz());
                } else if (LJLIIL()) {
                    C07UR c07ur = this.g;
                    CameraPaidInfo cameraPaidInfoLJLJI = LJLJI();
                    if (cameraPaidInfoLJLJI != null && (paidLiveCamBaseInfo2 = cameraPaidInfoLJLJI.e) != null) {
                        lValueOf2 = Long.valueOf(paidLiveCamBaseInfo2.c);
                    } else {
                        lValueOf2 = null;
                    }
                    C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf2), null));
                } else {
                    C07UR c07ur2 = this.g;
                    CameraPaidInfo cameraPaidInfoLJLJI2 = LJLJI();
                    if (cameraPaidInfoLJLJI2 != null && (paidLiveCamBaseInfo = cameraPaidInfoLJLJI2.e) != null) {
                        lValueOf = Long.valueOf(paidLiveCamBaseInfo.c);
                    } else {
                        lValueOf = null;
                    }
                    C07UR.LIZJ(c07ur2, new C1912607Uj(String.valueOf(lValueOf), null));
                }
            }
            C07OB roomContext2 = this.a.getPaidScopeDataProvider().getRoomContext();
            if (roomContext2 != null && (cameraId = roomContext2.getCameraId()) != null) {
                jLongValue = cameraId.getValue().longValue();
            } else {
                jLongValue = -1;
            }
            this.B = jLongValue;
            return;
        }
        LJJ("currentCamera is not singlePaidCamera, skip");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidCameraScene(IPaidScope scope) {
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

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void ZI(C1912007Ud listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C07UV c07uv = (C07UV) getAbility(C07UV.class);
        if (c07uv != null) {
            c07uv.iP0(listener);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void Ze(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSwitchCamera, target id :");
        sb.append(j);
        LJJ(StringBuilderCache.release(sb));
        if (j > 0) {
            LJLJJL();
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

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIJJI(boolean z) {
        C0ZP4 c0zp4;
        C903530ZPw c903530ZPwContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerPlaying, playing:");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        if (this.b == PaidSceneViewEntry.FEED_PREVIEW) {
            ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
            if (iLivePlayerClientLJJJJI != null && (c903530ZPwContext = iLivePlayerClientLJJJJI.context()) != null) {
                c0zp4 = c903530ZPwContext.LIZJ;
            } else {
                c0zp4 = null;
            }
            LivePlayerScene.LIZ.getClass();
            if (!Intrinsics.areEqual(c0zp4, LivePlayerScene.LJIIIZ)) {
                return;
            }
        }
        LJLJJL();
    }

    @Override // X.InterfaceC1910807Tr
    public final boolean jU0(long j) {
        PaidLiveCamBaseInfo paidLiveCamBaseInfoLIZ;
        VSCameraInfo vSCameraInfoLIZLLL = C1704906fE.LJI().LIZLLL(j, this.a.getPaidScopeDataProvider().getDataCenter());
        boolean z = false;
        if (vSCameraInfoLIZLLL != null) {
            if (!vSCameraInfoLIZLLL.isPaidCamera()) {
                return true;
            }
            C07P2 cameraPaidInfo = vSCameraInfoLIZLLL.getCameraPaidInfo();
            if (cameraPaidInfo != null && (paidLiveCamBaseInfoLIZ = cameraPaidInfo.LIZ()) != null && paidLiveCamBaseInfoLIZ.e == 0) {
                z = true;
            }
        }
        return !z;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJII(boolean z) {
        CameraPaidInfo cameraPaidInfo;
        AsyncAuthData asyncAuthData;
        AsyncAuthData asyncAuthData2;
        IMainVSCameraInfo iMainVSCameraInfo;
        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(getDataCenter());
        String string = null;
        if (vSCameraInfoLJIILLIIL != null && (iMainVSCameraInfo = (IMainVSCameraInfo) vSCameraInfoLJIILLIIL.castTo(IMainVSCameraInfo.class)) != null) {
            cameraPaidInfo = iMainVSCameraInfo.getCameraPaidInfo();
        } else {
            cameraPaidInfo = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerStopped stopped: ");
        sb.append(z);
        sb.append(", asyncAuthData=");
        if (cameraPaidInfo != null && (asyncAuthData2 = cameraPaidInfo.g) != null) {
            string = asyncAuthData2.toString();
        }
        sb.append(string);
        LJJ(StringBuilderCache.release(sb));
        if (z) {
            if ((cameraPaidInfo != null && (asyncAuthData = cameraPaidInfo.g) != null && asyncAuthData.needRefreshStream == 1) || C1912907Um.LIZ.getValue().booleanValue()) {
                return;
            }
            C07UR.LIZJ(this.g, new C1913807Uv());
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIILLIIL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Room value;
        C07UV c07uv;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (!C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) {
            LJJ("skip do delivery cuz not in camera");
            return;
        }
        super.LJIILLIIL(transition);
        InterfaceC1876707Go interfaceC1876707GoLJI = C1704906fE.LJI();
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
            value = interfaceC1162204ZtLIZIZ.getValue();
        } else {
            value = null;
        }
        if (interfaceC1876707GoLJI.LJIIZILJ(value) == null && (c07uv = (C07UV) getAbility(C07UV.class)) != null) {
            c07uv.kC0(PaidSceneEnum.PAID_CAMERA);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJJIFFI(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI;
        CameraPaidInfo cameraPaidInfo;
        AsyncAuthData asyncAuthData;
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (this.d.fl1().getValue().booleanValue() && (iMainVSCameraInfoLJLJJI = LJLJJI()) != null && (cameraPaidInfo = iMainVSCameraInfoLJLJJI.getCameraPaidInfo()) != null && (asyncAuthData = cameraPaidInfo.g) != null && asyncAuthData.needRefreshStream == 1) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI != null) {
                interfaceC1876707GoLJIIJJI.LJIILIIL(getDataCenter());
                return;
            }
            return;
        }
        super.LJJIFFI(transition);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJLIIIIJ(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C1750406mZ value = this.d.gl1().getValue();
        if (value != null && !value.LIZ) {
            return false;
        }
        if (this.d.fl1().getValue().booleanValue()) {
            LJJLL(Boolean.TRUE);
        }
        if (pn0().isTempWatchEnd()) {
            InterfaceC1910607Tp interfaceC1910607TpLJJJJIZL = LJJJJIZL();
            if (interfaceC1910607TpLJJJJIZL != null) {
                interfaceC1910607TpLJJJJIZL.rk0(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ticket_entrance", "live_machine_tryend_card")), "live_machine_tryend_card", true, null);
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
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_DELIVERY_BUTTON_CLICK, null, null, this.b.name(), PaidSceneEnum.PAID_CAMERA.name(), 6, null);
        return true;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLL(Boolean bool) {
        CameraPaidInfo cameraPaidInfo;
        String string;
        AsyncAuthData asyncAuthData;
        C07UV c07uv;
        IMainVSCameraInfo iMainVSCameraInfo;
        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(getDataCenter());
        Long lValueOf = null;
        if (vSCameraInfoLJIILLIIL != null && (iMainVSCameraInfo = (IMainVSCameraInfo) vSCameraInfoLJIILLIIL.castTo(IMainVSCameraInfo.class)) != null) {
            cameraPaidInfo = iMainVSCameraInfo.getCameraPaidInfo();
        } else {
            cameraPaidInfo = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRefreshStream: camera scene, currentPaidInfo=");
        if (cameraPaidInfo != null) {
            string = cameraPaidInfo.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb));
        if (cameraPaidInfo != null && (asyncAuthData = cameraPaidInfo.g) != null && asyncAuthData.needRefreshStream == 1 && (c07uv = (C07UV) getAbility(C07UV.class)) != null) {
            PaidLiveCamBaseInfo paidLiveCamBaseInfo = cameraPaidInfo.e;
            if (paidLiveCamBaseInfo != null) {
                lValueOf = Long.valueOf(paidLiveCamBaseInfo.c);
            }
            c07uv.Kz0(bool, lValueOf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void nE0(com.bytedance.android.livesdkapi.depend.model.live.Room r12) {
        /*
            r11 = this;
            X.07Go r0 = X.C1704906fE.LJI()
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r1 = r0.LJIIZILJ(r12)
            r10 = 0
            if (r1 == 0) goto L6a
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo> r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo.class
            X.17yn r3 = r1.castTo(r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo r3 = (com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo) r3
            if (r3 == 0) goto L6a
            com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo r0 = r3.getCameraPaidInfo()
            if (r0 == 0) goto L6a
            com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData r0 = r0.g
            if (r0 == 0) goto L6a
            long r1 = r0.needRefreshStream
            r4 = 1
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 != 0) goto L6a
            java.lang.Class<X.07UV> r0 = X.C07UV.class
            X.07Ne r4 = r11.getAbility(r0)
            X.07UV r4 = (X.C07UV) r4
            if (r4 == 0) goto L64
            r8 = 0
            if (r12 == 0) goto L65
            com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo r0 = r12.getEpisodeExtra()
            if (r0 == 0) goto L65
            java.lang.Long r0 = r0.getId()
            if (r0 == 0) goto L65
            long r6 = r0.longValue()
        L45:
            long r8 = r12.getId()
        L49:
            java.lang.String r5 = r3.getCameraIdStr()
            if (r5 != 0) goto L51
            java.lang.String r5 = "0"
        L51:
            com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo r0 = r3.getCameraPaidInfo()
            if (r0 == 0) goto L61
            com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData r0 = r0.g
            if (r0 == 0) goto L61
            long r0 = r0.tempWatchBuffer
            java.lang.Long r10 = java.lang.Long.valueOf(r0)
        L61:
            r4.vk0(r5, r6, r8, r10)
        L64:
            return
        L65:
            r6 = 0
            if (r12 == 0) goto L49
            goto L45
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidCameraScene.nE0(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07UP LJJIJLIJ(int i) {
        boolean zX0;
        String strLJJIII;
        String strLJJIII2;
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI;
        CameraPaidInfo cameraPaidInfo;
        C0A1Y c0a1y;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        boolean z = false;
        if (roomContext != null) {
            zX0 = roomContext.x0();
        } else {
            zX0 = false;
        }
        IMainVSCameraInfo iMainVSCameraInfoLJLJJI2 = LJLJJI();
        if (iMainVSCameraInfoLJLJJI2 != null && iMainVSCameraInfoLJLJJI2.isPaidCamera() && (iMainVSCameraInfoLJLJJI = LJLJJI()) != null && (cameraPaidInfo = iMainVSCameraInfoLJLJJI.getCameraPaidInfo()) != null && (c0a1y = cameraPaidInfo.f) != null && c0a1y.e) {
            z = true;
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
                if (z) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a32a);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a32c);
                }
            } else if (z) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a339);
            } else if (zX0 || !z) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a33b);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a33b);
            }
            c07up.LJFF = strLJJIII;
            c07up.LJII = C1621630sBy.LJJIII(R.string.__res_0x7f11a33f);
        }
        if (this.b.isPreview()) {
            c07up.LJIIIZ = new ALambdaS887S0100000_3(this, 932);
            Bundle bundle = new Bundle();
            bundle.putString("enter_method", "paidlive_window_tryend");
            c07up.LJIIJJI = new ALambdaS476S0200000_3(bundle, this, 132);
        }
        return c07up;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void LJL(IRoom iRoom) {
        Long lValueOf;
        PaidLiveCamBaseInfo paidLiveCamBaseInfo;
        if (!C1884107Jk.LIZJ(LJJJJLI())) {
            C07UR.LIZJ(this.g, new C1913807Uv());
        } else {
            C07UX c07uxLJJJJ = LJJJJ();
            if (c07uxLJJJJ != null) {
                c07uxLJJJJ.BN0(LJJIJIL(), null);
            }
            C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
            if (c07v3 != null) {
                c07v3.T3(PaidSceneEnum.PAID_CAMERA, true);
            }
            IMainVSCameraInfo iMainVSCameraInfoLJLJJI = LJLJJI();
            if (iMainVSCameraInfoLJLJJI != null && iMainVSCameraInfoLJLJJI.isPaidCamera()) {
                C07UR.LIZJ(this.g, new C1913607Ut());
                LJJLIIIJILLIZJL();
                LJLJJL();
                LJJJZ();
                if (LJLIL() && LJLIIL()) {
                    C07UR c07ur = this.g;
                    CameraPaidInfo cameraPaidInfoLJLJI = LJLJI();
                    if (cameraPaidInfoLJLJI != null && (paidLiveCamBaseInfo = cameraPaidInfoLJLJI.e) != null) {
                        lValueOf = Long.valueOf(paidLiveCamBaseInfo.c);
                    } else {
                        lValueOf = null;
                    }
                    C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf), null));
                }
            }
        }
        C07PL c07pl = (C07PL) getAbility(C07PL.class);
        if (c07pl != null) {
            c07pl.onEnter();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0171  */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJ(X.C909610ZfY<? extends com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState, ? extends X.C07VM, ? extends X.C07W4> r15) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidCameraScene.LJJLIIIJ(X.0ZfY):void");
    }
}
