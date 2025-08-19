package com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay;

import X.C07NN;
import X.C07PG;
import X.C07PL;
import X.C07TS;
import X.C07U5;
import X.C07UP;
import X.C07UR;
import X.C07UW;
import X.C07UX;
import X.C07UZ;
import X.C07V0;
import X.C07V3;
import X.C07VL;
import X.C07VM;
import X.C07W4;
import X.C1621630sBy;
import X.C1893607Nb;
import X.C1894807Nn;
import X.C1912307Ug;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1913607Ut;
import X.C1913807Uv;
import X.C1914207Uz;
import X.C1915807Vp;
import X.C1916607Vx;
import X.C2513509mM;
import X.C909610ZfY;
import X.InterfaceC1162304Zu;
import X.InterfaceC1530005s7;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1912107Ue;
import X.InterfaceC1913207Up;
import X.InterfaceC1916807Vz;
import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container.PaidReplayRoomWatchEndView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.replay.PaidReplayLVideoTheaterMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.replay.PaidReplayMLVideoMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.replay.PaidReplayRoomSearchMaskView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.SubscribeMemberMark;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.replay.paid.ReplayUpdatePaidData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes34.dex */
public class PaidReplayRoomScene extends PaidRoomScene {
    public boolean B;
    public int C;
    public Disposable D;
    public final C1912307Ug E;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIIZILJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLI() {
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJLI() {
    }

    public int LJLJJI() {
        return R.string.__res_0x7f11ad85;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final int LJJJIL() {
        return this.C;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_REPLAY_ROOM;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final long LJJJJJ() {
        return LJLJL();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public void LJIIJ() {
        LJJ("onReplaySwitch");
        LJJIIZI(false);
        this.B = false;
        LJL(null);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJIILIIL() {
        LJJ("onVideoCompleted");
        LIZIZ(UserPublishActiveness.INVALID_VALUE);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public C07UZ LJJIJIL() {
        C07UZ c07uzLJJIJIL = super.LJJIJIL();
        c07uzLJJIJIL.LIZLLL = 4;
        c07uzLJJIJIL.LJ = 5;
        return c07uzLJJIJIL;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final TicketData LJJJLIIL() {
        ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
        if (replayPaidInfoLJLJJL != null) {
            return replayPaidInfoLJLJJL.getTicketData();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public boolean LJJJLL() {
        ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
        if (replayPaidInfoLJLJJL == null || !replayPaidInfoLJLJJL.isDelivery()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final boolean LJJJLZIJ() {
        ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
        if (replayPaidInfoLJLJJL == null || !replayPaidInfoLJLJJL.hasViewRight()) {
            return false;
        }
        return true;
    }

    public boolean LJLJLLL() {
        ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
        if (replayPaidInfoLJLJJL == null || !replayPaidInfoLJLJJL.hasViewRight()) {
            return false;
        }
        return true;
    }

    public final void LJLLLL() {
        InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
        if (interfaceC1910507ToLJII != null) {
            interfaceC1910507ToLJII.wH0();
        }
    }

    public final IMainEpisode LJLIL() {
        Episode episode = getEpisode();
        if (episode != null) {
            return (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        }
        return null;
    }

    public String LJLJI() {
        TicketData ticketData;
        String string;
        ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
        if (replayPaidInfoLJLJJL == null || (ticketData = replayPaidInfoLJLJJL.getTicketData()) == null || (string = Long.valueOf(ticketData.ticketId).toString()) == null) {
            return "";
        }
        return string;
    }

    public final ReplayPaidInfo LJLJJL() {
        ReplayPaidInfo replayPaidInfo;
        IMainEpisode iMainEpisodeLJLIL = LJLIL();
        if (iMainEpisodeLJLIL == null || (replayPaidInfo = iMainEpisodeLJLIL.getReplayPaidInfo()) == null) {
            return this.a.getPaidScopeDataProvider().getReplayPaidInfo();
        }
        return replayPaidInfo;
    }

    public long LJLJL() {
        ReplayConfigSettingKeys.REPLAY_PAID_CONFIG.getValue().LIZ();
        ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
        if (replayPaidInfoLJLJJL != null) {
            return replayPaidInfoLJLJJL.getFreeDuration();
        }
        return 60L;
    }

    public final Long LJLJLJ() {
        TicketData ticketData;
        ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
        if (replayPaidInfoLJLJJL != null && (ticketData = replayPaidInfoLJLJJL.getTicketData()) != null) {
            return Long.valueOf(ticketData.ticketId);
        }
        return null;
    }

    public final Episode getEpisode() {
        return this.a.getPaidScopeDataProvider().getEpisode().invoke();
    }

    public int LJLJJLL() {
        ReplayPaidInfo replayPaidInfoLJLJJL;
        TicketData ticketData;
        SubscribeMemberMark subscribeMemberMark;
        if (this.b.isInRoom() && (replayPaidInfoLJLJJL = LJLJJL()) != null && (ticketData = replayPaidInfoLJLJJL.getTicketData()) != null && (subscribeMemberMark = ticketData.subscribeMemberMark) != null && subscribeMemberMark.subscribeMemberFree) {
            return R.string.__res_0x7f11ad89;
        }
        return R.string.__res_0x7f11ad8a;
    }

    public boolean LJLL() {
        IMainEpisode iMainEpisodeLJLIL;
        IMainEpisode iMainEpisodeLJLIL2;
        IMainEpisode iMainEpisodeLJLIL3 = LJLIL();
        if ((iMainEpisodeLJLIL3 != null && iMainEpisodeLJLIL3.isPaidReplay() && (iMainEpisodeLJLIL = LJLIL()) != null && !iMainEpisodeLJLIL.isPaidCameraReplay() && (iMainEpisodeLJLIL2 = LJLIL()) != null && !iMainEpisodeLJLIL2.isPrivilegeCameraReplay()) || this.b.isPreview()) {
            IMainEpisode iMainEpisodeLJLIL4 = LJLIL();
            if (iMainEpisodeLJLIL4 == null || iMainEpisodeLJLIL4.subscribeReplayInfo() == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public C07VL LJJIJL() {
        Long lValueOf;
        InterfaceC1893907Ne interfaceC1893907Ne;
        String str;
        TicketData ticketData;
        InterfaceC1530005s7 interfaceC1530005s7;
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
        PaidSceneEnum sceneEnum = getSceneEnum();
        Map map = (Map) ((LinkedHashMap) C07PG.LIZ).get(iPaidScope);
        if (map != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map.get(sceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C1893607Nb.class);
        } else {
            interfaceC1893907Ne = null;
        }
        C1893607Nb c1893607Nb = (C1893607Nb) interfaceC1893907Ne;
        if (c1893607Nb != null) {
            ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
            if (replayPaidInfoLJLJJL == null || (ticketData = replayPaidInfoLJLJJL.getTicketData()) == null || (str = ticketData.paidConversionJumpUrl) == null) {
                str = "";
            }
            c1893607Nb.c = str;
        } else {
            c1893607Nb = null;
        }
        return new C07VL(c07ur, false, true, false, strValueOf, jLJLJL, 0L, c1893607Nb, false, null, 1032);
    }

    public void LJLLILLLL() {
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.mo();
        }
        Disposable disposable = this.D;
        if (disposable != null) {
            disposable.dispose();
        }
        this.D = null;
        this.D = Observable.interval(this.C, TimeUnit.SECONDS).repeat(Long.MAX_VALUE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 943), 616), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 944), 616), new Action() { // from class: X.07VG
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    private final void LJJLIL() {
        ReplayPaidInfo replayPaidInfoLJLJJL;
        if (getSceneEnum() == PaidSceneEnum.PAID_REPLAY_ROOM && this.b.isInRoom() && !this.B && (replayPaidInfoLJLJJL = LJLJJL()) != null && replayPaidInfoLJLJJL.getViewRight() == 9) {
            ToastUtil.centerToast(R.string.__res_0x7f11adac);
            this.B = true;
        }
        if (!LJLL()) {
            C07UR.LIZJ(this.g, new C1913807Uv());
            return;
        }
        C07UR.LIZJ(this.g, new C1913607Ut());
        InterfaceC1910607Tp interfaceC1910607TpLJJJJIZL = LJJJJIZL();
        if (interfaceC1910607TpLJJJJIZL != null) {
            interfaceC1910607TpLJJJJIZL.aP0();
        }
        C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
        if (c07v3 != null) {
            c07v3.T3(getSceneEnum(), true);
        }
        if (!LJLJLLL()) {
            if (!pn0().isTempWatchEnd()) {
                C07UR.LIZJ(this.g, new C1914207Uz());
                return;
            } else {
                LJJ("startCheckPaidRoomInfo skip start tempWatch cuz is isTempWatchEnd");
                return;
            }
        }
        String strLJLJI = LJLJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCheckPaidRoomInfo has paid for ");
        sb.append(strLJLJI);
        sb.append(", ready to change stateMachine");
        LJJ(StringBuilderCache.release(sb));
        if (LJJJLL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startCheckPaidRoomInfo change to AuthCheckPaidDelivery for ");
            sb2.append(strLJLJI);
            LJJ(StringBuilderCache.release(sb2));
            C07UR.LIZJ(this.g, new C1912507Ui("", null));
            return;
        }
        if (TextUtils.isEmpty(strLJLJI)) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startCheckPaidRoomInfo change to AuthCheckPaidNoDelivery for ");
        sb3.append(strLJLJI);
        LJJ(StringBuilderCache.release(sb3));
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.BN0(LJJIJIL(), this.E);
        }
        C07UR.LIZJ(this.g, new C1912607Uj(strLJLJI, null));
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public void LJJLIIIJJI() {
        InterfaceC1893907Ne interfaceC1893907Ne;
        C07PL c07pl;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        InterfaceC1530005s7 interfaceC1530005s73;
        InterfaceC1530005s7 interfaceC1530005s74;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        InterfaceC1530005s7 interfaceC1530005s75;
        InterfaceC1893907Ne interfaceC1893907Ne3;
        InterfaceC1530005s7 interfaceC1530005s76;
        InterfaceC1893907Ne interfaceC1893907Ne4;
        InterfaceC1530005s7 interfaceC1530005s77;
        InterfaceC1893907Ne interfaceC1893907Ne5;
        InterfaceC1530005s7 interfaceC1530005s78;
        InterfaceC1530005s7 interfaceC1530005s79;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map = (Map) linkedHashMap.get(this.a);
        InterfaceC1893907Ne interfaceC1893907Ne6 = null;
        if (map != null && (interfaceC1530005s79 = (InterfaceC1530005s7) map.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne7 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s79, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne7 != null) {
                u20(C07UW.class, interfaceC1893907Ne7);
            }
        }
        int i = C07TS.LIZ[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Map map2 = (Map) linkedHashMap.get(this.a);
                        if (map2 != null && (interfaceC1530005s78 = (InterfaceC1530005s7) map2.get(getSceneEnum())) != null) {
                            ScopeManager.LIZ.getClass();
                            interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s78, PaidReplayRoomWatchEndView.class);
                        } else {
                            interfaceC1893907Ne5 = null;
                        }
                        c07pl = (C07PL) interfaceC1893907Ne5;
                    } else {
                        Map map3 = (Map) linkedHashMap.get(this.a);
                        if (map3 != null && (interfaceC1530005s77 = (InterfaceC1530005s7) map3.get(getSceneEnum())) != null) {
                            ScopeManager.LIZ.getClass();
                            interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s77, PaidReplayLVideoTheaterMaskView.class);
                        } else {
                            interfaceC1893907Ne4 = null;
                        }
                        c07pl = (C07PL) interfaceC1893907Ne4;
                    }
                } else {
                    Map map4 = (Map) linkedHashMap.get(this.a);
                    if (map4 != null && (interfaceC1530005s76 = (InterfaceC1530005s7) map4.get(getSceneEnum())) != null) {
                        ScopeManager.LIZ.getClass();
                        interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s76, PaidReplayLVideoTheaterMaskView.class);
                    } else {
                        interfaceC1893907Ne3 = null;
                    }
                    c07pl = (C07PL) interfaceC1893907Ne3;
                }
            } else {
                Map map5 = (Map) linkedHashMap.get(this.a);
                if (map5 != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map5.get(getSceneEnum())) != null) {
                    ScopeManager.LIZ.getClass();
                    interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, PaidReplayMLVideoMaskView.class);
                } else {
                    interfaceC1893907Ne2 = null;
                }
                c07pl = (C07PL) interfaceC1893907Ne2;
            }
        } else {
            Map map6 = (Map) linkedHashMap.get(this.a);
            if (map6 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map6.get(getSceneEnum())) != null) {
                ScopeManager.LIZ.getClass();
                interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, PaidReplayRoomSearchMaskView.class);
            } else {
                interfaceC1893907Ne = null;
            }
            c07pl = (C07PL) interfaceC1893907Ne;
        }
        if (c07pl != null) {
            c07pl.setUIInfo(LJJIJLIJ(1));
            u20(C07PL.class, c07pl);
        }
        Map map7 = (Map) linkedHashMap.get(this.a);
        if (map7 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map7.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne6 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s74, C1916607Vx.class);
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne6;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), this.E);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map8 = (Map) linkedHashMap.get(this.a);
        if (map8 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map8.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne8 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, PaidReplayInteractAbility.class);
            if (interfaceC1893907Ne8 != null) {
                u20(InterfaceC1910607Tp.class, interfaceC1893907Ne8);
            }
        }
        Map map9 = (Map) linkedHashMap.get(this.a);
        if (map9 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map9.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne9 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, C1894807Nn.class);
            if (interfaceC1893907Ne9 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne9);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.L9(getSceneEnum().name(), this);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJL(int i) {
        this.C = i;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public void LJJIIZI(boolean z) {
        super.LJJIIZI(z);
        Disposable disposable = this.D;
        if (disposable != null) {
            disposable.dispose();
        }
        this.D = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.07Ug] */
    public PaidReplayRoomScene(IPaidScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.C = (int) ReplayConfigSettingKeys.REPLAY_PAID_CONFIG.getValue().LIZIZ();
        this.E = new InterfaceC1916807Vz() { // from class: X.07Ug
            @Override // X.InterfaceC1916807Vz
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC1916807Vz
            public final void LIZ(PaidLivePingV2Response res) {
                Intrinsics.checkNotNullParameter(res, "res");
                this.LIZ.LJLLI(res);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerStopped stopped: ");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public void LJIIJJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerPlaying, playing:");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        LJJLIL();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public void LIZIZ(int i) {
        if (pn0().hasFullRight()) {
            return;
        }
        if (!LJLL()) {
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

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, X.InterfaceC1927007Zx
    public final void LIZLLL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerReleased release: ");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        C07UW c07uwLJJJJZ = LJJJJZ();
        if (c07uwLJJJJZ != null) {
            c07uwLJJJJZ.mx0();
        }
        C07UR.LIZJ(this.g, new C1913807Uv());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public final void LJJLIIIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        PaidLivePingV2Response paidLivePingV2Response;
        Intrinsics.checkNotNullParameter(transition, "transition");
        C07VM c07vm = (C07VM) transition.LIZIZ;
        if (c07vm instanceof C1912607Uj) {
            paidLivePingV2Response = ((C1912607Uj) c07vm).LIZIZ;
        } else if (c07vm instanceof C1912507Ui) {
            paidLivePingV2Response = ((C1912507Ui) c07vm).LIZIZ;
        } else {
            return;
        }
        if (paidLivePingV2Response != null) {
            LJLLI(paidLivePingV2Response);
        }
    }

    public final void LJLLJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateComponentProgress, current: ");
        sb.append(i);
        LJJ(StringBuilderCache.release(sb));
        C07UW c07uwLJJJJZ = LJJJJZ();
        if (c07uwLJJJJZ != null) {
            c07uwLJJJJZ.l71(Long.valueOf(LJLJL() - i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public void LJIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (((PaidSceneState) transition.LIZ).isTempWatchEnd()) {
            LJJIFFI(transition);
        }
        C07U5 c07u5 = this.d;
        ((InterfaceC1162304Zu) c07u5.f.LIZ(c07u5, C07U5.y[4])).setValue(Long.valueOf(System.currentTimeMillis()));
        C07UW c07uwLJJJJZ = LJJJJZ();
        if (c07uwLJJJJZ != null) {
            c07uwLJJJJZ.RB(LJJIJL());
        }
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.BN0(LJJIJIL(), this.E);
        }
        LJLLILLLL();
        C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
        if (c07v3 != null) {
            c07v3.T3(getSceneEnum(), true);
        }
        InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
        if (interfaceC1910507ToLJII != null) {
            interfaceC1910507ToLJII.wH0();
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIJJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doTimeCountDownUpdate with context:");
        sb.append(this.d);
        LJJ(StringBuilderCache.release(sb));
        if (LJJJJZ() == null) {
            return;
        }
        Triple<Long, Long, Long> value = this.d.hl1().getValue();
        value.getFirst().longValue();
        value.getSecond().longValue();
        if (value.getThird().longValue() <= 0) {
            C07UR.LIZJ(this.g, new C07V0());
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene
    public C07UP LJJIJLIJ(int i) {
        C07UP c07up = new C07UP();
        c07up.LIZ = i;
        if (i != 1) {
            if (i == 2) {
                c07up.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11adab);
                c07up.LJI = false;
                c07up.LJIIIIZZ = false;
            }
        } else {
            c07up.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11ad8d);
            c07up.LJFF = C1621630sBy.LJJIII(LJLJJLL());
            c07up.LJI = true;
            c07up.LJII = C1621630sBy.LJJIII(LJLJJI());
            c07up.LJIIIIZZ = true;
        }
        c07up.LJIIIZ = new ALambdaS887S0100000_3(this, 941);
        c07up.LJIIJ = new ALambdaS834S0100000_3(this, 443);
        if (this.b.isPreview()) {
            c07up.LJIIIZ = new ALambdaS887S0100000_3(this, 942);
        }
        return c07up;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public void LJL(IRoom iRoom) {
        Boolean value;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playing;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomEnter, entry = ");
        sb.append(this.b);
        sb.append(", playing:");
        ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
        Integer numValueOf = null;
        if (iLivePlayerClientLJJJJI != null && (eventHub = iLivePlayerClientLJJJJI.getEventHub()) != null && (playing = eventHub.getPlaying()) != null) {
            value = playing.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        LJJ(StringBuilderCache.release(sb));
        this.d.dl1().setValue(Boolean.TRUE);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onRoomEnter: hasShowVipToast=");
        sb2.append(this.B);
        sb2.append(", viewRight=");
        ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
        if (replayPaidInfoLJLJJL != null) {
            numValueOf = Integer.valueOf(replayPaidInfoLJLJJL.getViewRight());
        }
        sb2.append(numValueOf);
        LJJ(StringBuilderCache.release(sb2));
        LJJLIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene, com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJIJI(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        InterfaceC1912107Ue interfaceC1912107UeLJJJJJL;
        ReplayPaidInfo replayPaidInfoLJLJJL;
        Intrinsics.checkNotNullParameter(transition, "transition");
        C07UW c07uwLJJJJZ = LJJJJZ();
        if (c07uwLJJJJZ != null) {
            c07uwLJJJJZ.mx0();
        }
        Disposable disposable = this.D;
        if (disposable != null) {
            disposable.dispose();
        }
        Integer numValueOf = null;
        this.D = null;
        if (((PaidSceneState) transition.LIZJ).hasBuyTicket()) {
            LJJLIIIJ(transition);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doStopTempWatch: hasShowVipToast=");
            sb.append(this.B);
            sb.append(", viewRight=");
            ReplayPaidInfo replayPaidInfoLJLJJL2 = LJLJJL();
            if (replayPaidInfoLJLJJL2 != null) {
                numValueOf = Integer.valueOf(replayPaidInfoLJLJJL2.getViewRight());
            }
            sb.append(numValueOf);
            LJJ(StringBuilderCache.release(sb));
            if (this.b.isInRoom() && !this.B && (replayPaidInfoLJLJJL = LJLJJL()) != null && replayPaidInfoLJLJJL.getViewRight() == 9) {
                ToastUtil.centerToast(R.string.__res_0x7f11ad8e);
                this.B = true;
            }
        }
        if (this.a.getPaidSceneViewEntry().isPreview() && ((PaidSceneState) transition.LIZJ).hasFullRight() && (interfaceC1912107UeLJJJJJL = LJJJJJL()) != null && interfaceC1912107UeLJJJJJL.La(getSceneEnum())) {
            LJJ("preview fallback hide HideTempWatchEndView");
            LJJIFFI(transition);
        }
    }

    public final void LJLIIL(int i) {
        if (LJLJL() >= 0 && this.d.al1().getValue().isTempWatching() && i >= LJLJL()) {
            InterfaceC1912107Ue interfaceC1912107UeLJJJJJL = LJJJJJL();
            if (interfaceC1912107UeLJJJJJL == null || !interfaceC1912107UeLJJJJJL.La(getSceneEnum())) {
                C07UR.LIZJ(this.g, new C07V0());
                LJLLLL();
            }
        } else {
            InterfaceC1912107Ue interfaceC1912107UeLJJJJJL2 = LJJJJJL();
            if (interfaceC1912107UeLJJJJJL2 != null && interfaceC1912107UeLJJJJJL2.La(getSceneEnum())) {
                LJLLLL();
            }
        }
        InterfaceC1912107Ue interfaceC1912107UeLJJJJJL3 = LJJJJJL();
        if (interfaceC1912107UeLJJJJJL3 != null && interfaceC1912107UeLJJJJJL3.La(getSceneEnum()) && !pn0().hasFullRight()) {
            VideoContext videoContext = this.a.getPaidScopeDataProvider().getVideoContext();
            if (videoContext != null && !videoContext.isPlaying()) {
                return;
            }
            VideoContext videoContext2 = this.a.getPaidScopeDataProvider().getVideoContext();
            if (videoContext2 != null) {
                videoContext2.pause();
            }
            LJLLLL();
        }
    }

    public void LJLLI(PaidLivePingV2Response response) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(response, "response");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(response.a);
        if (longOrNull == null || longOrNull.longValue() == 0) {
            longOrNull = LJLJLJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshDataToOutside: ticket_id: ");
        sb.append(longOrNull);
        sb.append(", ret_type: ");
        sb.append(response.c);
        sb.append(", delivery: ");
        sb.append(response.f);
        sb.append(", duration: ");
        sb.append(response.e);
        sb.append(", needDeliveryNotice: ");
        C2513509mM c2513509mM = response.g;
        if (c2513509mM != null) {
            boolValueOf = Boolean.valueOf(c2513509mM.a);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        LJJ(StringBuilderCache.release(sb));
        int i = response.c;
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                LJLLL(i, 0, 0, longOrNull, Long.valueOf(response.getParentTicketId()));
            } else {
                LJJ("refreshDataToOutside: has buy ticket, stop timing");
                int i3 = response.f;
                int i4 = 9;
                if (i3 == 0) {
                    int i5 = response.c;
                    if (response.d == 9) {
                        i2 = 9;
                    }
                    LJLLL(i5, Integer.valueOf(i2), 0, longOrNull, Long.valueOf(response.getParentTicketId()));
                } else if (i3 == 1) {
                    int i6 = response.c;
                    if (response.d != 9) {
                        i4 = 1;
                    }
                    LJLLL(i6, Integer.valueOf(i4), 1, longOrNull, Long.valueOf(response.getParentTicketId()));
                    LJJZ();
                }
            }
        } else {
            LJLLL(i, 0, Integer.valueOf(response.f), longOrNull, Long.valueOf(response.getParentTicketId()));
        }
        getDataCenter().lambda$put$1("data_vs_episode_data", getEpisode());
    }

    public void LJLLL(int i, Integer num, Integer num2, Long l, Long l2) {
        long jLongValue;
        int iIntValue;
        int i2;
        int iIntValue2;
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
        int iIntValue3 = 0;
        if (Intrinsics.areEqual(l, LJLJLJ())) {
            if (i == 2) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            ReplayPaidInfo replayPaidInfoLJLJJL = LJLJJL();
            if (replayPaidInfoLJLJJL != null) {
                replayPaidInfoLJLJJL.setViewRight(i2);
            }
            ReplayPaidInfo replayPaidInfoLJLJJL2 = LJLJJL();
            if (replayPaidInfoLJLJJL2 != null) {
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                replayPaidInfoLJLJJL2.setDelivery(iIntValue2);
            }
            LJLLLL();
        }
        MutableLiveData<ReplayUpdatePaidData> mutableLiveData = this.h.b;
        ReplayUpdatePaidData replayUpdatePaidData = new ReplayUpdatePaidData();
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        replayUpdatePaidData.LIZIZ = jLongValue;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        replayUpdatePaidData.setParentTicketId(jLongValue2);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        replayUpdatePaidData.LJ = iIntValue;
        if (num2 != null) {
            iIntValue3 = num2.intValue();
        }
        replayUpdatePaidData.LIZLLL = iIntValue3;
        mutableLiveData.setValue(replayUpdatePaidData);
    }
}
