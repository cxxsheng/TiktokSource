package com.bytedance.android.livesdk.vscore_impl.paidlive.scene;

import X.C075J;
import X.C07NM;
import X.C07NN;
import X.C07O6;
import X.C07OB;
import X.C07OD;
import X.C07PA;
import X.C07PG;
import X.C07U1;
import X.C07U3;
import X.C07UR;
import X.C07UW;
import X.C07UX;
import X.C07UZ;
import X.C07V1;
import X.C07V4;
import X.C07VL;
import X.C07VM;
import X.C07VQ;
import X.C07W4;
import X.C1704906fE;
import X.C1895307Ns;
import X.C1911607Tz;
import X.C1912407Uh;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1913607Ut;
import X.C1913807Uv;
import X.C1914107Uy;
import X.C2452309cU;
import X.C2513809mP;
import X.C2556109tE;
import X.C289860BHp;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1530005s7;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1913207Up;
import X.InterfaceC1913507Us;
import Y.AConsumerS91S0100000_3;
import Y.AObserverS237S0100000_3;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PrivilegeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.PrivilegeClarityPlayerTipView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity.PaidCountDownTimerAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PrivilegeClarityScene extends PaidRoomScene {
    public final Lazy B;
    public final Lazy C;
    public Disposable D;
    public final Lazy E;
    public boolean F;
    public boolean G;
    public boolean H;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIIIZZ(boolean z) {
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIIZ(boolean z) {
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIILJJIL(boolean z) {
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_PRIVILEGE_CLARITY;
    }

    public final C075J LJLIL() {
        return (C075J) this.E.getValue();
    }

    public final C07U1 LJLJJI() {
        return (C07U1) getAbility(C07U1.class);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJJLL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJLJI = LJLJI();
        boolean z = false;
        if (c2556109tELJLJI != null && (c2513809mP = c2556109tELJLJI.d) != null && c2513809mP.c == 0) {
            z = true;
        }
        return !z;
    }

    public final C2556109tE LJLJI() {
        EpisodeExtraInfo episodeExtraInfo;
        Map<String, C2556109tE> privilegeInfo;
        Room roomLJJJJLI = LJJJJLI();
        if (roomLJJJJLI != null && (episodeExtraInfo = roomLJJJJLI.episodeExtra) != null && (privilegeInfo = episodeExtraInfo.getPrivilegeInfo()) != null) {
            return privilegeInfo.get("4");
        }
        return null;
    }

    public final boolean LJLJJL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJLJI = LJLJI();
        if (c2556109tELJLJI == null || (c2513809mP = c2556109tELJLJI.d) == null || c2513809mP.b == 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07UZ LJJIJIL() {
        String string;
        C07V1 c07v1F7;
        C07UZ c07uz = new C07UZ();
        C2556109tE c2556109tELJLJI = LJLJI();
        if (c2556109tELJLJI == null || (string = Long.valueOf(c2556109tELJLJI.a).toString()) == null) {
            string = "";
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

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void onInit() {
        super.onInit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInit, enablePrivilegeTrial: ");
        sb.append(((Boolean) this.C.getValue()).booleanValue());
        LJJ(StringBuilderCache.release(sb));
        this.F = true;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJJIJIIJI() {
        String strAX0;
        LJJ("return to origin clarity.");
        C07UW c07uwLJJJJZ = LJJJJZ();
        if (c07uwLJJJJZ != null) {
            c07uwLJJJJZ.mx0();
        }
        InterfaceC1913507Us interfaceC1913507Us = (InterfaceC1913507Us) getAbility(InterfaceC1913507Us.class);
        if (interfaceC1913507Us != null) {
            C1912407Uh c1912407Uh = new C1912407Uh();
            StringBuilder sb = StringBuilderCache.get();
            C07U1 c07u1LJLJJI = LJLJJI();
            if (c07u1LJLJJI != null) {
                strAX0 = c07u1LJLJJI.AX0();
            } else {
                strAX0 = null;
            }
            sb.append(strAX0);
            sb.append("试看结束，切换中");
            c1912407Uh.LIZ(StringBuilderCache.release(sb));
            c1912407Uh.LIZIZ = "去购买";
            c1912407Uh.LIZJ = new ALambdaS834S0100000_3(this, 435);
            interfaceC1913507Us.hA0(c1912407Uh, true);
        }
        C07U1 c07u1LJLJJI2 = LJLJJI();
        if (c07u1LJLJJI2 != null) {
            c07u1LJLJJI2.N90(new C07NM() { // from class: com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PrivilegeClarityScene$returnToOriginClarity$2
                @Override // X.C07NM
                public final void LIZ() {
                    this.LIZ.LJJ("return to origin clarity fail retry.");
                    C07U1 c07u1LJLJJI3 = this.LIZ.LJLJJI();
                    if (c07u1LJLJJI3 != null) {
                        c07u1LJLJJI3.E90(true, this);
                    }
                }

                @Override // X.C07NM
                public final void LIZIZ() {
                    int iIntValue;
                    Integer numLJ;
                    String strAX02;
                    this.LIZ.LJJ("return to origin clarity success.");
                    PrivilegeClarityScene privilegeClarityScene = this.LIZ;
                    privilegeClarityScene.getClass();
                    InterfaceC1913507Us interfaceC1913507Us2 = (InterfaceC1913507Us) privilegeClarityScene.getAbility(InterfaceC1913507Us.class);
                    if (interfaceC1913507Us2 != null) {
                        C1912407Uh c1912407Uh2 = new C1912407Uh();
                        PrivilegeClarityScene privilegeClarityScene2 = this.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        C07U1 c07u1LJLJJI3 = privilegeClarityScene2.LJLJJI();
                        if (c07u1LJLJJI3 != null) {
                            strAX02 = c07u1LJLJJI3.AX0();
                        } else {
                            strAX02 = null;
                        }
                        sb2.append(strAX02);
                        sb2.append("试看结束");
                        c1912407Uh2.LIZ(StringBuilderCache.release(sb2));
                        c1912407Uh2.LIZIZ = "去购买";
                        c1912407Uh2.LIZJ = new ALambdaS834S0100000_3(privilegeClarityScene2, 436);
                        interfaceC1913507Us2.hA0(c1912407Uh2, true);
                    }
                    PrivilegeClarityScene privilegeClarityScene3 = this.LIZ;
                    privilegeClarityScene3.getClass();
                    C07U3 c07u3 = (C07U3) privilegeClarityScene3.getAbility(C07U3.class);
                    if (c07u3 != null) {
                        C075J c075jLJLIL = this.LIZ.LJLIL();
                        if (c075jLJLIL != null && (numLJ = c075jLJLIL.LJ()) != null) {
                            iIntValue = numLJ.intValue();
                        } else {
                            iIntValue = 10;
                        }
                        c07u3.Bf0(iIntValue, new PrivilegeClarityScene$returnToOriginClarity$2$onResolutionChangeSuccess$2(this.LIZ));
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07VL LJJIJL() {
        String strAX0;
        String string;
        long jIntValue;
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        String str;
        C2452309cU c2452309cU;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        Integer numLJFF;
        C1912407Uh c1912407Uh = new C1912407Uh();
        StringBuilder sb = StringBuilderCache.get();
        C07U1 c07u1LJLJJI = LJLJJI();
        if (c07u1LJLJJI != null) {
            strAX0 = c07u1LJLJJI.AX0();
        } else {
            strAX0 = null;
        }
        sb.append(strAX0);
        sb.append("试看中 %time%");
        c1912407Uh.LIZ(StringBuilderCache.release(sb));
        c1912407Uh.LIZJ = new ALambdaS834S0100000_3(this, 431);
        c1912407Uh.LIZIZ = "去购买";
        C07UR c07ur = this.g;
        C2556109tE c2556109tELJLJI = LJLJI();
        if (c2556109tELJLJI == null || (string = Long.valueOf(c2556109tELJLJI.a).toString()) == null) {
            string = "privilege_clarity";
        }
        C075J c075jLJLIL = LJLIL();
        if (c075jLJLIL != null && (numLJFF = c075jLJLIL.LJFF()) != null) {
            jIntValue = numLJFF.intValue();
        } else {
            jIntValue = 15;
        }
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_PRIVILEGE_CLARITY;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(iPaidScope);
        if (map != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map.get(paidSceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, PrivilegeClarityPlayerTipView.class);
        } else {
            interfaceC1893907Ne = null;
        }
        PrivilegeClarityPlayerTipView privilegeClarityPlayerTipView = (PrivilegeClarityPlayerTipView) interfaceC1893907Ne;
        if (privilegeClarityPlayerTipView != null) {
            privilegeClarityPlayerTipView.g = c1912407Uh;
        } else {
            privilegeClarityPlayerTipView = null;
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
            C2556109tE c2556109tELJLJI2 = LJLJI();
            if (c2556109tELJLJI2 == null || (c2452309cU = c2556109tELJLJI2.e) == null || (str = c2452309cU.b) == null) {
                str = "";
            }
            paidRoomTempWatchCard.d = str;
        } else {
            paidRoomTempWatchCard = null;
        }
        return new C07VL(c07ur, true, true, false, string, jIntValue, 0L, paidRoomTempWatchCard, true, privilegeClarityPlayerTipView, 8);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJJI() {
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        InterfaceC1530005s7 interfaceC1530005s73;
        InterfaceC1530005s7 interfaceC1530005s74;
        InterfaceC1530005s7 interfaceC1530005s75;
        InterfaceC1530005s7 interfaceC1530005s76;
        InterfaceC1530005s7 interfaceC1530005s77;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(this.a);
        if (map != null && (interfaceC1530005s77 = (InterfaceC1530005s7) map.get(PaidSceneEnum.PAID_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s77, PaidCountDownTimerAbility.class);
            if (interfaceC1893907Ne3 != null) {
                u20(C07U3.class, interfaceC1893907Ne3);
            }
        }
        Map map2 = (Map) linkedHashMap.get(this.a);
        if (map2 != null && (interfaceC1530005s76 = (InterfaceC1530005s7) map2.get(PaidSceneEnum.PAID_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s76, C1911607Tz.class);
            if (interfaceC1893907Ne4 != null) {
                u20(InterfaceC1913507Us.class, interfaceC1893907Ne4);
            }
        }
        Map map3 = (Map) linkedHashMap.get(this.a);
        if (map3 != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map3.get(PaidSceneEnum.PAID_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, C1895307Ns.class);
        } else {
            interfaceC1893907Ne = null;
        }
        C1895307Ns c1895307Ns = (C1895307Ns) interfaceC1893907Ne;
        if (c1895307Ns != null) {
            c1895307Ns.e = 4;
            u20(InterfaceC1910607Tp.class, c1895307Ns);
        }
        Map map4 = (Map) linkedHashMap.get(this.a);
        if (map4 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map4.get(PaidSceneEnum.PAID_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s74, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne5 != null) {
                u20(C07UW.class, interfaceC1893907Ne5);
            }
        }
        Map map5 = (Map) linkedHashMap.get(this.a);
        if (map5 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map5.get(PaidSceneEnum.PAID_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, PrivilegeAuthenticationAbility.class);
        } else {
            interfaceC1893907Ne2 = null;
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne2;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), null);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map6 = (Map) linkedHashMap.get(this.a);
        if (map6 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map6.get(PaidSceneEnum.PAID_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne6 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, C07VQ.class);
            if (interfaceC1893907Ne6 != null) {
                u20(C07U1.class, interfaceC1893907Ne6);
            }
        }
        Map map7 = (Map) linkedHashMap.get(this.a);
        if (map7 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map7.get(PaidSceneEnum.PAID_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne7 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C07O6.class);
            if (interfaceC1893907Ne7 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne7);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.L9(PaidSceneEnum.PAID_PRIVILEGE_CLARITY.name(), this);
        }
    }

    public final void LJLJL() {
        InterfaceC1162204Zt<Long> cameraId;
        Observable<Long> observableOnValueChanged;
        String strLIZJ;
        Room roomLJJJJLI;
        Room roomLJJJJLI2;
        PaidLiveData paidLiveData;
        Long lValueOf;
        String string;
        int iIntValue;
        Integer numLIZIZ;
        String strLIZJ2;
        Long lValueOf2;
        if (this.G && this.H) {
            boolean zLIZ = C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter());
            C075J c075jLJLIL = LJLIL();
            Disposable disposableSubscribe = null;
            if (c075jLJLIL != null && c075jLJLIL.LIZJ() != null && LJLJI() != null) {
                C07UR.LIZJ(this.g, new C1913607Ut());
                if (LJLJJL() && LJJJLL()) {
                    C07UR c07ur = this.g;
                    C2556109tE c2556109tELJLJI = LJLJI();
                    if (c2556109tELJLJI != null) {
                        lValueOf2 = Long.valueOf(c2556109tELJLJI.a);
                    } else {
                        lValueOf2 = null;
                    }
                    C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf2), null));
                }
                if (zLIZ) {
                    LJJ("in sub camera return try start");
                    return;
                }
                if (this.F) {
                    LJJ("first time playing , init");
                    this.F = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sdk key = ");
                    C075J c075jLJLIL2 = LJLIL();
                    if (c075jLJLIL2 != null) {
                        strLIZJ = c075jLJLIL2.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    sb.append(strLIZJ);
                    LJJ(StringBuilderCache.release(sb));
                    C07U1 c07u1LJLJJI = LJLJJI();
                    if (c07u1LJLJJI != null) {
                        C075J c075jLJLIL3 = LJLIL();
                        if (c075jLJLIL3 == null || (strLIZJ2 = c075jLJLIL3.LIZJ()) == null) {
                            strLIZJ2 = "";
                        }
                        c07u1LJLJJI.init(strLIZJ2);
                    }
                    VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter());
                    if (vSCameraInfoLJIILLIIL == null ? (roomLJJJJLI = LJJJJLI()) == null || !roomLJJJJLI.isPaidRoom() || ((roomLJJJJLI2 = LJJJJLI()) != null && (paidLiveData = roomLJJJJLI2.paidLiveData) != null && paidLiveData.viewRight != 0) : vSCameraInfoLJIILLIIL.viewRight()) {
                        Room roomLJJJJLI3 = LJJJJLI();
                        if (roomLJJJJLI3 != null) {
                            lValueOf = Long.valueOf(roomLJJJJLI3.getRoomId());
                        } else {
                            lValueOf = null;
                        }
                        String strValueOf = String.valueOf(lValueOf);
                        C2556109tE c2556109tELJLJI2 = LJLJI();
                        if (c2556109tELJLJI2 != null && (string = Long.valueOf(c2556109tELJLJI2.a).toString()) != null) {
                            HashMap map = (HashMap) ((C289860BHp) this.B.getValue()).LIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strValueOf);
                            sb2.append(string);
                            if (map.get(StringBuilderCache.release(sb2)) == null) {
                                LJJ("frequency check pass");
                                if (!LJLJJL()) {
                                    C075J c075jLJLIL4 = LJLIL();
                                    if (c075jLJLIL4 != null && (numLIZIZ = c075jLJLIL4.LIZIZ()) != null) {
                                        iIntValue = numLIZIZ.intValue();
                                    } else {
                                        iIntValue = 10;
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("start prior time count, priorTime: ");
                                    sb3.append(iIntValue);
                                    LJJ(StringBuilderCache.release(sb3));
                                    C07U3 c07u3 = (C07U3) getAbility(C07U3.class);
                                    if (c07u3 != null) {
                                        c07u3.Bf0(iIntValue, new PrivilegeClarityScene$tryStart$1(this));
                                    }
                                }
                            } else {
                                LJJ("clarity tips has already showed for cur room, skip");
                            }
                        }
                    }
                }
                C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
                if (roomContext != null && (cameraId = roomContext.getCameraId()) != null && (observableOnValueChanged = cameraId.onValueChanged()) != null) {
                    disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 938), 615));
                }
                this.D = disposableSubscribe;
                return;
            }
            C07UR.LIZJ(this.g, new C1913807Uv());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("no privilege clarity, is subCamera:");
            sb4.append(zLIZ);
            LJJ(StringBuilderCache.release(sb4));
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIJJI(boolean z) {
        LJJ("player playing");
        this.G = true;
        LJLJL();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        super.LJIJ(transition);
        this.a.getPaidScopeDataProvider().getDataCenter().observe("data_switch_resolution_by_resolution", new AObserverS237S0100000_3(this, 17));
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void LJL(IRoom iRoom) {
        this.H = true;
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.BN0(LJJIJIL(), null);
        }
        LJLJL();
    }

    public final void LJLJJLL(String str) {
        InterfaceC1910607Tp interfaceC1910607TpLJJJJIZL = LJJJJIZL();
        if (interfaceC1910607TpLJJJJIZL != null) {
            interfaceC1910607TpLJJJJIZL.rk0(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ticket_entrance", str)), str, true, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivilegeClarityScene(IPaidScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(388));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(387));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 434));
        this.F = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIILLIIL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        PaidLivePingV2Response paidLivePingV2Response;
        C07UX c07uxLJJJJ;
        Intrinsics.checkNotNullParameter(transition, "transition");
        LJIJI(transition);
        EVENT event = transition.LIZIZ;
        if (event instanceof C1914107Uy) {
            C07UX c07uxLJJJJ2 = LJJJJ();
            if (c07uxLJJJJ2 != null) {
                c07uxLJJJJ2.uO0();
                return;
            }
            return;
        }
        C07VM c07vm = (C07VM) event;
        if (c07vm instanceof C1912607Uj) {
            paidLivePingV2Response = ((C1912607Uj) c07vm).LIZIZ;
        } else if (c07vm instanceof C1912507Ui) {
            paidLivePingV2Response = ((C1912507Ui) c07vm).LIZIZ;
        } else {
            return;
        }
        if (paidLivePingV2Response != null && paidLivePingV2Response.i == 4 && (c07uxLJJJJ = LJJJJ()) != null) {
            c07uxLJJJJ.uO0();
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJJIIZI(boolean z) {
        super.LJJIIZI(z);
        this.F = true;
        InterfaceC1913507Us interfaceC1913507Us = (InterfaceC1913507Us) getAbility(InterfaceC1913507Us.class);
        if (interfaceC1913507Us != null) {
            interfaceC1913507Us.Z61();
        }
        C07U3 c07u3 = (C07U3) getAbility(C07U3.class);
        if (c07u3 != null) {
            c07u3.reset();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIILL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        PaidLivePingV2Response paidLivePingV2Response;
        Intrinsics.checkNotNullParameter(transition, "transition");
        LJJLIIIJ(transition);
        if (LJLJJL()) {
            LJJ("on has view right hide tips stop temp watch change to paid res");
            LJJ("hide tip");
            InterfaceC1913507Us interfaceC1913507Us = (InterfaceC1913507Us) getAbility(InterfaceC1913507Us.class);
            if (interfaceC1913507Us != null) {
                interfaceC1913507Us.Z61();
            }
            C07UW c07uwLJJJJZ = LJJJJZ();
            if (c07uwLJJJJZ != null) {
                c07uwLJJJJZ.mx0();
            }
            C07VM c07vm = (C07VM) transition.LIZIZ;
            if (c07vm instanceof C1912607Uj) {
                paidLivePingV2Response = ((C1912607Uj) c07vm).LIZIZ;
            } else if (c07vm instanceof C1912507Ui) {
                paidLivePingV2Response = ((C1912507Ui) c07vm).LIZIZ;
            } else {
                return;
            }
            if (paidLivePingV2Response != null && paidLivePingV2Response.i == 4) {
                LJLIIL("", new ALambdaS834S0100000_3(this, 432));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        PaidLivePingV2Response paidLivePingV2Response;
        C2556109tE c2556109tELJLJI;
        int i;
        Intrinsics.checkNotNullParameter(transition, "transition");
        C07VM c07vm = (C07VM) transition.LIZIZ;
        if (c07vm instanceof C1912607Uj) {
            paidLivePingV2Response = ((C1912607Uj) c07vm).LIZIZ;
        } else if (c07vm instanceof C1912507Ui) {
            paidLivePingV2Response = ((C1912507Ui) c07vm).LIZIZ;
        } else {
            return;
        }
        if (paidLivePingV2Response != null && (c2556109tELJLJI = LJLJI()) != null) {
            if (paidLivePingV2Response.c == 2) {
                i = 1;
            } else {
                i = 0;
            }
            C2513809mP c2513809mP = c2556109tELJLJI.d;
            if (c2513809mP != null) {
                c2513809mP.b = i;
                c2513809mP.c = paidLivePingV2Response.f;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshDataToOutSide! delivery : ");
            sb.append(paidLivePingV2Response.f);
            sb.append(" , viewRight: ");
            sb.append(i);
            sb.append(", paidLiveType = ");
            sb.append(paidLivePingV2Response.i);
            LJJ(StringBuilderCache.release(sb));
        }
    }

    public final void LJLIIL(String entrance, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (LJLJJL()) {
            if (LJJJLL()) {
                onSuccess.invoke();
                return;
            } else {
                C07UR.LIZJ(this.g, new C1914107Uy());
                return;
            }
        }
        if (C07NN.LIZIZ(this.a).ch()) {
            C07PA c07paLIZIZ = C07NN.LIZIZ(this.a);
            PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_ROOM;
            if (!c07paLIZIZ.Hg(paidSceneEnum)) {
                C07NN.LIZIZ(this.a).yg(paidSceneEnum, new LinkedHashMap(), true, null);
                return;
            }
        }
        LJLJJLL(entrance);
    }
}
