package com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay;

import X.AbstractC1711206gF;
import X.C075J;
import X.C07NL;
import X.C07NM;
import X.C07NN;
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
import X.C07W4;
import X.C1756906nc;
import X.C18404072p;
import X.C1893607Nb;
import X.C1894307Ni;
import X.C1894707Nm;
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
import X.InterfaceC1530005s7;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1913207Up;
import X.InterfaceC1913507Us;
import Y.AObserverS237S0100000_3;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PrivilegeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.replay.PaidReplayPrivilegeClarityPlayerTipView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity.PaidReplayCountDownTimerAbility;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS109S0101000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS85S1200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidReplayPrivilegeClarityScene extends PaidReplayRoomScene {
    public static final /* synthetic */ int L = 0;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6935J;
    public boolean K;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final void LJLLILLLL() {
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY;
    }

    public final C075J LL() {
        return (C075J) this.H.getValue();
    }

    public final C07U1 LLF() {
        return (C07U1) getAbility(C07U1.class);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJJLL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELLD = LLD();
        boolean z = false;
        if (c2556109tELLD != null && (c2513809mP = c2556109tELLD.d) != null && c2513809mP.c == 0) {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final long LJLJL() {
        Integer numLJFF;
        ReplayConfigSettingKeys.REPLAY_PAID_CONFIG.getValue().LIZ();
        C075J c075jLL = LL();
        if (c075jLL != null && (numLJFF = c075jLL.LJFF()) != null) {
            return numLJFF.intValue();
        }
        return 15L;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final boolean LJLJLLL() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELLD = LLD();
        if (c2556109tELLD == null || (c2513809mP = c2556109tELLD.d) == null || c2513809mP.b == 0) {
            return false;
        }
        return true;
    }

    public final C2556109tE LLD() {
        Map<Integer, C2556109tE> privilegeInfo;
        IMainEpisode iMainEpisodeLJLIL = LJLIL();
        if (iMainEpisodeLJLIL != null && (privilegeInfo = iMainEpisodeLJLIL.getPrivilegeInfo()) != null) {
            return privilegeInfo.get(4);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07UZ LJJIJIL() {
        String string;
        C07V1 c07v1F7;
        C07UZ c07uzLJJIJIL = super.LJJIJIL();
        C2556109tE c2556109tELLD = LLD();
        if (c2556109tELLD == null || (string = Long.valueOf(c2556109tELLD.a).toString()) == null) {
            string = "";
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

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void onInit() {
        super.onInit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInit, enablePrivilegeTrial: ");
        sb.append(((Boolean) this.G.getValue()).booleanValue());
        LJJ(StringBuilderCache.release(sb));
        this.I = true;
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
            C07U1 c07u1LLF = LLF();
            if (c07u1LLF != null) {
                strAX0 = c07u1LLF.AX0();
            } else {
                strAX0 = null;
            }
            sb.append(strAX0);
            sb.append("试看结束，切换中");
            c1912407Uh.LIZ(StringBuilderCache.release(sb));
            c1912407Uh.LIZIZ = "去购买";
            c1912407Uh.LIZJ = new ALambdaS834S0100000_3(this, 441);
            interfaceC1913507Us.hA0(c1912407Uh, true);
        }
        C07U1 c07u1LLF2 = LLF();
        if (c07u1LLF2 != null) {
            c07u1LLF2.N90(new C07NM() { // from class: com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayPrivilegeClarityScene$returnToOriginClarity$2
                @Override // X.C07NM
                public final void LIZ() {
                    this.LIZ.LJJ("return to origin clarity fail retry.");
                    C07U1 c07u1LLF3 = this.LIZ.LLF();
                    if (c07u1LLF3 != null) {
                        c07u1LLF3.E90(true, this);
                    }
                }

                @Override // X.C07NM
                public final void LIZIZ() {
                    int iIntValue;
                    Integer numLJ;
                    String strAX02;
                    this.LIZ.LJJ("return to origin clarity success.");
                    this.LIZ.a.getPaidScopeDataProvider().LIZJ().invoke();
                    PaidReplayPrivilegeClarityScene paidReplayPrivilegeClarityScene = this.LIZ;
                    paidReplayPrivilegeClarityScene.getClass();
                    InterfaceC1913507Us interfaceC1913507Us2 = (InterfaceC1913507Us) paidReplayPrivilegeClarityScene.getAbility(InterfaceC1913507Us.class);
                    if (interfaceC1913507Us2 != null) {
                        C1912407Uh c1912407Uh2 = new C1912407Uh();
                        PaidReplayPrivilegeClarityScene paidReplayPrivilegeClarityScene2 = this.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        C07U1 c07u1LLF3 = paidReplayPrivilegeClarityScene2.LLF();
                        if (c07u1LLF3 != null) {
                            strAX02 = c07u1LLF3.AX0();
                        } else {
                            strAX02 = null;
                        }
                        sb2.append(strAX02);
                        sb2.append("试看结束");
                        c1912407Uh2.LIZ(StringBuilderCache.release(sb2));
                        c1912407Uh2.LIZIZ = "去购买";
                        c1912407Uh2.LIZJ = new ALambdaS834S0100000_3(paidReplayPrivilegeClarityScene2, 442);
                        interfaceC1913507Us2.hA0(c1912407Uh2, false);
                    }
                    PaidReplayPrivilegeClarityScene paidReplayPrivilegeClarityScene3 = this.LIZ;
                    paidReplayPrivilegeClarityScene3.getClass();
                    C07U3 c07u3 = (C07U3) paidReplayPrivilegeClarityScene3.getAbility(C07U3.class);
                    if (c07u3 != null) {
                        C075J c075jLL = this.LIZ.LL();
                        if (c075jLL != null && (numLJ = c075jLL.LJ()) != null) {
                            iIntValue = numLJ.intValue();
                        } else {
                            iIntValue = 10;
                        }
                        c07u3.Bf0(iIntValue, new PaidReplayPrivilegeClarityScene$returnToOriginClarity$2$onResolutionChangeSuccess$2(this.LIZ));
                    }
                }
            });
        }
    }

    public final boolean LJZI() {
        IMainEpisode iMainEpisodeLJLIL;
        ReplayPaidInfo replayPaidInfo;
        Episode episode;
        String string;
        IMainEpisode iMainEpisodeLJLIL2 = LJLIL();
        if (((iMainEpisodeLJLIL2 == null || iMainEpisodeLJLIL2.isPaidReplay()) && ((iMainEpisodeLJLIL = LJLIL()) == null || (replayPaidInfo = iMainEpisodeLJLIL.getReplayPaidInfo()) == null || !replayPaidInfo.isDelivery())) || (episode = getEpisode()) == null) {
            return false;
        }
        String strValueOf = String.valueOf(episode.getId());
        C2556109tE c2556109tELLD = LLD();
        if (c2556109tELLD == null || (string = Long.valueOf(c2556109tELLD.a).toString()) == null) {
            return false;
        }
        HashMap map = (HashMap) ((C289860BHp) this.F.getValue()).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strValueOf);
        sb.append(string);
        if (map.get(StringBuilderCache.release(sb)) == null) {
            LJJ("frequency check pass");
            if (LJLJLLL()) {
                return false;
            }
            return true;
        }
        LJJ("clarity tips has already showed for cur room, skip");
        return false;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final C07VL LJJIJL() {
        String strAX0;
        String string;
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        String str;
        C2452309cU c2452309cU;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        C1912407Uh c1912407Uh = new C1912407Uh();
        StringBuilder sb = StringBuilderCache.get();
        C07U1 c07u1LLF = LLF();
        if (c07u1LLF != null) {
            strAX0 = c07u1LLF.AX0();
        } else {
            strAX0 = null;
        }
        sb.append(strAX0);
        sb.append("试看中 %time%");
        c1912407Uh.LIZ(StringBuilderCache.release(sb));
        c1912407Uh.LIZJ = new ALambdaS834S0100000_3(this, 437);
        C07UR c07ur = this.g;
        C2556109tE c2556109tELLD = LLD();
        if (c2556109tELLD == null || (string = Long.valueOf(c2556109tELLD.a).toString()) == null) {
            string = "privilege_clarity";
        }
        long jLJLJL = LJLJL();
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(iPaidScope);
        if (map != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map.get(paidSceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, PaidReplayPrivilegeClarityPlayerTipView.class);
        } else {
            interfaceC1893907Ne = null;
        }
        PaidReplayPrivilegeClarityPlayerTipView paidReplayPrivilegeClarityPlayerTipView = (PaidReplayPrivilegeClarityPlayerTipView) interfaceC1893907Ne;
        if (paidReplayPrivilegeClarityPlayerTipView != null) {
            paidReplayPrivilegeClarityPlayerTipView.h = c1912407Uh;
        } else {
            paidReplayPrivilegeClarityPlayerTipView = null;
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
            C2556109tE c2556109tELLD2 = LLD();
            if (c2556109tELLD2 == null || (c2452309cU = c2556109tELLD2.e) == null || (str = c2452309cU.b) == null) {
                str = "";
            }
            c1893607Nb.c = str;
        } else {
            c1893607Nb = null;
        }
        return new C07VL(c07ur, true, false, false, string, jLJLJL, 0L, c1893607Nb, true, paidReplayPrivilegeClarityPlayerTipView, 8);
    }

    public final void LLFZ() {
        String strLIZ;
        C07U1 c07u1LLF;
        int iIntValue;
        Integer numLIZIZ;
        Long lValueOf;
        String strLIZ2;
        if (this.K) {
            C075J c075jLL = LL();
            if (c075jLL != null && c075jLL.LIZ() != null && LLD() != null) {
                C07UR.LIZJ(this.g, new C1913607Ut());
                LJJ("room enter, init");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("definition = ");
                C075J c075jLL2 = LL();
                if (c075jLL2 != null) {
                    strLIZ = c075jLL2.LIZ();
                } else {
                    strLIZ = null;
                }
                sb.append(strLIZ);
                LJJ(StringBuilderCache.release(sb));
                C07U1 c07u1LLF2 = LLF();
                if (c07u1LLF2 != null) {
                    C075J c075jLL3 = LL();
                    if (c075jLL3 == null || (strLIZ2 = c075jLL3.LIZ()) == null) {
                        strLIZ2 = "4k";
                    }
                    c07u1LLF2.init(strLIZ2);
                }
                C07UX c07uxLJJJJ = LJJJJ();
                if (c07uxLJJJJ != null) {
                    c07uxLJJJJ.BN0(LJJIJIL(), this.E);
                }
                if (LJLJLLL() && LJJJLL()) {
                    C07UR c07ur = this.g;
                    C2556109tE c2556109tELLD = LLD();
                    if (c2556109tELLD != null) {
                        lValueOf = Long.valueOf(c2556109tELLD.a);
                    } else {
                        lValueOf = null;
                    }
                    C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf), null));
                }
                if (this.f6935J && this.I) {
                    LJJ("first time playing, init");
                    this.I = false;
                    if (LJZI() && (c07u1LLF = LLF()) != null && c07u1LLF.ed1()) {
                        C075J c075jLL4 = LL();
                        if (c075jLL4 != null && (numLIZIZ = c075jLL4.LIZIZ()) != null) {
                            iIntValue = numLIZIZ.intValue();
                        } else {
                            iIntValue = 10;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start prior time count, priorTime: ");
                        sb2.append(iIntValue);
                        LJJ(StringBuilderCache.release(sb2));
                        C07U3 c07u3 = (C07U3) getAbility(C07U3.class);
                        if (c07u3 != null) {
                            c07u3.Bf0(iIntValue, new PaidReplayPrivilegeClarityScene$tryStart$1(this));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            C07UR.LIZJ(this.g, new C1913807Uv());
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJJI() {
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        InterfaceC1530005s7 interfaceC1530005s73;
        InterfaceC1530005s7 interfaceC1530005s74;
        InterfaceC1530005s7 interfaceC1530005s75;
        InterfaceC1530005s7 interfaceC1530005s76;
        InterfaceC1530005s7 interfaceC1530005s77;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(this.a);
        InterfaceC1893907Ne interfaceC1893907Ne = null;
        if (map != null && (interfaceC1530005s77 = (InterfaceC1530005s7) map.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s77, PaidReplayCountDownTimerAbility.class);
            if (interfaceC1893907Ne2 != null) {
                u20(C07U3.class, interfaceC1893907Ne2);
            }
        }
        Map map2 = (Map) linkedHashMap.get(this.a);
        if (map2 != null && (interfaceC1530005s76 = (InterfaceC1530005s7) map2.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s76, C1911607Tz.class);
            if (interfaceC1893907Ne3 != null) {
                u20(InterfaceC1913507Us.class, interfaceC1893907Ne3);
            }
        }
        Map map3 = (Map) linkedHashMap.get(this.a);
        if (map3 != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map3.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne4 != null) {
                u20(C07UW.class, interfaceC1893907Ne4);
            }
        }
        Map map4 = (Map) linkedHashMap.get(this.a);
        if (map4 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map4.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s74, PrivilegeAuthenticationAbility.class);
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), this.E);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map5 = (Map) linkedHashMap.get(this.a);
        if (map5 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map5.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, C1894307Ni.class);
            if (interfaceC1893907Ne5 != null) {
                u20(InterfaceC1910607Tp.class, interfaceC1893907Ne5);
            }
        }
        Map map6 = (Map) linkedHashMap.get(this.a);
        if (map6 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map6.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne6 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, C1894707Nm.class);
            if (interfaceC1893907Ne6 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne6);
            }
        }
        Map map7 = (Map) linkedHashMap.get(this.a);
        if (map7 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map7.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY)) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne7 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C07NL.class);
            if (interfaceC1893907Ne7 != null) {
                u20(C07U1.class, interfaceC1893907Ne7);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.L9(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY.name(), this);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIIJJI(boolean z) {
        LJJ("player playing");
        this.f6935J = true;
        LLFZ();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void LJL(IRoom iRoom) {
        LJJ("onRoomEnter");
        this.K = true;
        LLFZ();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        super.LJIJ(transition);
        this.a.getPaidScopeDataProvider().getDataCenter().observe("replay_switch_resolution_success", new AObserverS237S0100000_3(this, 18));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidReplayPrivilegeClarityScene(IPaidScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(390));
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(389));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 440));
        this.I = true;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LIZIZ(int i) {
        C075J c075jLL;
        if (!pn0().hasFullRight() && (c075jLL = LL()) != null && c075jLL.LIZ() != null && LLD() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProgressUpdate, current: ");
            sb.append(i);
            LJJ(StringBuilderCache.release(sb));
        }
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

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJJIIZI(boolean z) {
        super.LJJIIZI(z);
        this.I = true;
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
        if (LJLJLLL()) {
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
                LJLZ("", new ALambdaS834S0100000_3(this, 438));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene
    public final void LJLLI(PaidLivePingV2Response response) {
        int i;
        Observable<List<EpisodeGroup>> playList;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.c == 2) {
            i = 1;
        } else {
            i = 0;
        }
        C2556109tE c2556109tELLD = LLD();
        if (c2556109tELLD != null) {
            C2513809mP c2513809mP = c2556109tELLD.d;
            if (c2513809mP != null) {
                c2513809mP.b = i;
                c2513809mP.c = response.f;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshDataToOutSide: delivery: ");
            sb.append(response.f);
            sb.append(", viewRight: ");
            sb.append(i);
            LJJ(StringBuilderCache.release(sb));
        }
        IReplayExternalVideoService iReplayExternalVideoServiceLJIIIZ = C1756906nc.LJIIIZ();
        if (iReplayExternalVideoServiceLJIIIZ != null && (playList = iReplayExternalVideoServiceLJIIIZ.getPlayList(getDataCenter())) != null) {
            RxUtilKt.LJII(playList, new ALambdaS109S0101000_3(i, response, 11));
        }
    }

    public final void LLFF(String str) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_entrance", "live_machine_try_buyticket_bar"), TuplesKt.to("from_content_type", "live_replay"), TuplesKt.to("buyticket_module_form", "live_machine_try_buyticket_bar"), TuplesKt.to("paid_live_type", "4"));
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (!((C18404072p) ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class)).LJIILLIIL()) {
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
            FragmentActivity activityContext = this.a.getPaidScopeDataProvider().getActivityContext();
            Boolean bool = Boolean.FALSE;
            DataCenter dataCenter = getDataCenter();
            ALambdaS85S1200000_3 aLambdaS85S1200000_3 = new ALambdaS85S1200000_3(this, (PaidReplayPrivilegeClarityScene) str, (String) mapMutableMapOf, (Map<String, String>) 5);
            abstractC1711206gFLIZ.getClass();
            ReplayOrientationControlUIState.LJIILLIIL(activityContext, bool, dataCenter, aLambdaS85S1200000_3);
            return;
        }
        LLFFF(str, mapMutableMapOf, true);
    }

    public final void LJLZ(String entrance, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (LJLJLLL()) {
            if (LJJJLL()) {
                onSuccess.invoke();
                return;
            } else {
                C07UR.LIZJ(this.g, new C1914107Uy());
                return;
            }
        }
        C07PA c07paLIZIZ = C07NN.LIZIZ(this.a);
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_REPLAY_ROOM;
        if (c07paLIZIZ.Gg(paidSceneEnum) && !C07NN.LIZIZ(this.a).Hg(PaidSceneEnum.ALL)) {
            C07NN.LIZIZ(this.a).yg(paidSceneEnum, new LinkedHashMap(), true, null);
            return;
        }
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("ticket_entrance", entrance), TuplesKt.to("buyticket_module_form", entrance));
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (!((C18404072p) ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class)).LJIILLIIL()) {
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
            FragmentActivity activityContext = this.a.getPaidScopeDataProvider().getActivityContext();
            Boolean bool = Boolean.FALSE;
            DataCenter dataCenter = getDataCenter();
            ALambdaS85S1200000_3 aLambdaS85S1200000_3 = new ALambdaS85S1200000_3(this, (PaidReplayPrivilegeClarityScene) entrance, (String) mapMapOf, (Map<String, String>) 4);
            abstractC1711206gFLIZ.getClass();
            ReplayOrientationControlUIState.LJIILLIIL(activityContext, bool, dataCenter, aLambdaS85S1200000_3);
            return;
        }
        LLFFF(entrance, mapMapOf, false);
    }

    public final void LLFFF(String str, Map<String, String> map, boolean z) {
        Map<String, String> linkedHashMap;
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put("ticket_entrance", str);
        InterfaceC1910607Tp interfaceC1910607TpLJJJJIZL = LJJJJIZL();
        if (interfaceC1910607TpLJJJJIZL != null) {
            interfaceC1910607TpLJJJJIZL.rk0(linkedHashMap, str, z, null);
        }
    }
}
