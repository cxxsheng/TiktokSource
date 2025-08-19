package kotlin.jvm.internal;

import X.AbstractC21080217Un;
import X.AnonymousClass1890;
import X.AnonymousClass1896;
import X.C04YG;
import X.C0MCW;
import X.C0PBC;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1430760nE7;
import X.C1461240o1H;
import X.C1484260ocP;
import X.C1484700od7;
import X.C1621630sBy;
import X.C1647210srE;
import X.C1651970syu;
import X.C17NE;
import X.C17OH;
import X.C17OI;
import X.C17OK;
import X.C17OO;
import X.C17SR;
import X.C17SY;
import X.C17UR;
import X.C17US;
import X.C17UV;
import X.C17UX;
import X.C17ZC;
import X.C17ZD;
import X.C17ZE;
import X.C1838850xqK;
import X.C189C;
import X.C189G;
import X.C20878916gK;
import X.C20936016pX;
import X.C21068617Qb;
import X.C21071617Rf;
import X.C21072517Ro;
import X.C21074117Se;
import X.C21074617Sj;
import X.C21074717Sk;
import X.C21075917Sw;
import X.C21076017Sx;
import X.C21076117Sy;
import X.C21078917Ua;
import X.C21079017Ub;
import X.C21079517Ug;
import X.C21080917Uu;
import X.C21084717Wg;
import X.C21198317qk;
import X.C21230517vw;
import X.C212787188w;
import X.C212805189o;
import X.C2479009gn;
import X.C2518909nE;
import X.C289320BFn;
import X.C289790BHi;
import X.C658270Pl8;
import X.C936910aNa;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1641950sik;
import X.InterfaceC20867216eR;
import X.InterfaceC21085217Wl;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.dialog.AnnounceChooseDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceSettingDialog;
import com.bytedance.android.live.broadcast.viewmodel.AcbAnnounceVM;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.commonui.LIVE_FOLLOW_ANCHORSELF_ENABLE;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.facade.EntranceMVIFacade;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mvistate.EntranceAnimState;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.DoubleEntranceMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.FollowMVIViewModel;
import com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartButton;
import com.bytedance.android.live.profit.lottery.Lottery;
import com.bytedance.android.live.profit.lottery.LotteryIMDataSource;
import com.bytedance.android.live.profit.lottery.LotteryRepository;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.android.live.profit.redpacket.RedPacket;
import com.bytedance.android.live.profit.redpacket.RedPacketAction;
import com.bytedance.android.live.profit.redpacket.RedPacketRepository;
import com.bytedance.android.live.profit.redpacket.RedPacketRushResult;
import com.bytedance.android.live.profit.redpacket.RedPacketState;
import com.bytedance.android.live.profit.redpacket.RushResultStatus;
import com.bytedance.android.live.profit.taskcenter.panel.model.PanelInfo;
import com.bytedance.android.live.profit.taskcenter.panel.trace.LiveTaskPanelTraceMonitor;
import com.bytedance.android.live.profit.vote.ui.VoteViewModel;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.ILotteryEventMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class ALambdaS266S0300000_43 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS266S0300000_43(C289320BFn c289320BFn, C289320BFn c289320BFn2, ArrayList<C1838850xqK> arrayList, AnnounceChooseViewModel announceChooseViewModel) {
        super(1);
        this.$t = announceChooseViewModel;
        this.l0 = c289320BFn;
        this.l1 = c289320BFn2;
        this.l2 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS266S0300000_43(C1430760nE7 c1430760nE7, C1430760nE7<IBaseUser, UserExtra> c1430760nE72, EntranceDataSource entranceDataSource, FollowMVIViewModel followMVIViewModel) {
        super(1);
        this.$t = followMVIViewModel;
        this.l1 = c1430760nE7;
        this.l0 = c1430760nE72;
        this.l2 = entranceDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(C17OH c17oh, VoteViewModel voteViewModel, C17OO c17oo, int i) {
        super(1);
        this.$t = i;
        this.l0 = c17oh;
        this.l2 = voteViewModel;
        this.l1 = c17oo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS266S0300000_43(C17ZC c17zc, C17ZC c17zc2, C1651970syu<C17ZC> c1651970syu, FollowMVIViewModel followMVIViewModel) {
        super(1);
        this.$t = followMVIViewModel;
        this.l0 = c17zc;
        this.l1 = c17zc2;
        this.l2 = c1651970syu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS266S0300000_43(C17ZD c17zd, C17ZD c17zd2, C1651970syu<C17ZD> c1651970syu, DoubleEntranceMVIViewModel doubleEntranceMVIViewModel) {
        super(1);
        this.$t = doubleEntranceMVIViewModel;
        this.l0 = c17zd;
        this.l1 = c17zd2;
        this.l2 = c1651970syu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(Toast toast, Toast toast2, AcbAnnounceVM acbAnnounceVM, int i) {
        super(1);
        this.$t = i;
        this.l0 = toast;
        this.l1 = toast2;
        this.l2 = acbAnnounceVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(AnnounceChooseViewModel announceChooseViewModel, AnnounceChooseDialog announceChooseDialog, AnnounceChooseViewModel announceChooseViewModel2, int i) {
        super(1);
        this.$t = i;
        this.l0 = announceChooseViewModel;
        this.l2 = announceChooseDialog;
        this.l1 = announceChooseViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(AnnounceSettingViewModel announceSettingViewModel, AnnounceSettingDialog announceSettingDialog, AnnounceSettingViewModel announceSettingViewModel2, int i) {
        super(1);
        this.$t = i;
        this.l0 = announceSettingViewModel;
        this.l2 = announceSettingDialog;
        this.l1 = announceSettingViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS266S0300000_43(EntranceDataSource entranceDataSource, EntranceDataSource entranceDataSource2, C17ZE c17ze, C1651970syu<C17ZE> c1651970syu) {
        super(1);
        this.$t = c1651970syu;
        this.l0 = entranceDataSource;
        this.l1 = entranceDataSource2;
        this.l2 = c17ze;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(Lottery lottery, C21078917Ua c21078917Ua, LotteryRepository lotteryRepository, int i) {
        super(1);
        this.$t = i;
        this.l1 = lottery;
        this.l0 = c21078917Ua;
        this.l2 = lotteryRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(RedPacket redPacket, RedPacketState redPacketState, RedPacketRepository redPacketRepository, int i) {
        super(1);
        this.$t = i;
        this.l1 = redPacket;
        this.l0 = redPacketState;
        this.l2 = redPacketRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(RedPacketRepository redPacketRepository, RedPacketState redPacketState, RedPacket redPacket, int i) {
        super(1);
        this.$t = i;
        this.l2 = redPacketRepository;
        this.l0 = redPacketState;
        this.l1 = redPacket;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(Ref.LongRef longRef, JSONObject jSONObject, InterfaceC1641950sik interfaceC1641950sik, int i) {
        super(1);
        this.$t = i;
        this.l0 = longRef;
        this.l1 = jSONObject;
        this.l2 = interfaceC1641950sik;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(JSONObject jSONObject, Ref.IntRef intRef, InterfaceC1641950sik interfaceC1641950sik, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = intRef;
        this.l2 = interfaceC1641950sik;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((FormatVoiceChatFragment) aLambdaS266S0300000_43.l2).AV((IVoiceChatBootConfig) aLambdaS266S0300000_43.l0, (IVoiceChatStartButton) aLambdaS266S0300000_43.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time 2 = ");
        sb.append(System.currentTimeMillis());
        ALogger.i("HOT_LOTTERY", StringBuilderCache.release(sb));
        ((LotteryIMDataSource) aLambdaS266S0300000_43.l2).LIZ((ILotteryEventMessage) aLambdaS266S0300000_43.l0, ((Ref.LongRef) aLambdaS266S0300000_43.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) throws JSONException {
        ((JSONObject) aLambdaS266S0300000_43.l0).put("heart_beat", ((Ref.IntRef) aLambdaS266S0300000_43.l1).element);
        ((Ref.IntRef) aLambdaS266S0300000_43.l1).element++;
        C17NE<?> c17neM8 = ((InterfaceC1641950sik) aLambdaS266S0300000_43.l2).m8();
        if (c17neM8 != null) {
            c17neM8.sendJsEvent("H5_webcastNotification", (JSONObject) aLambdaS266S0300000_43.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        ((C21230517vw) aLambdaS266S0300000_43.l2).getClass();
        C21230517vw.LIZ("observePanelState subscribe State.READY 超时关闭");
        ((Map) aLambdaS266S0300000_43.l0).put("fail_reason", "time_out");
        C21230517vw c21230517vw = (C21230517vw) aLambdaS266S0300000_43.l2;
        String step = LiveTaskPanelTraceMonitor.Step.PANEL_SHOW_HYBRID_FAIL.getStep();
        Map map = (Map) aLambdaS266S0300000_43.l0;
        c21230517vw.getClass();
        C21230517vw.LIZLLL(step, map);
        ((PanelInfo) aLambdaS266S0300000_43.l1).LIZIZ(PanelInfo.State.DISMISSED, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        ((Toast) aLambdaS266S0300000_43.l0).cancel();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show((Toast) aLambdaS266S0300000_43.l1);
        AcbAnnounceVM acbAnnounceVM = (AcbAnnounceVM) aLambdaS266S0300000_43.l2;
        ((InterfaceC1616790s4A) acbAnnounceVM.d.LIZ(acbAnnounceVM, AcbAnnounceVM.j[1])).LIZ(Unit.INSTANCE);
        ((AcbAnnounceVM) aLambdaS266S0300000_43.l2).h.set(false);
        C1484260ocP.LIZLLL("AnnounceAcbVM", "REQUEST ALL SUCCESS", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        C1430760nE7 it = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS161S0400000_43(it, (C1430760nE7<C1484700od7, Extra>) aLambdaS266S0300000_43.l0, (C289320BFn) aLambdaS266S0300000_43.l1, (ArrayList<C1838850xqK>) aLambdaS266S0300000_43.l2, (AnnounceChooseViewModel) 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS266S0300000_43 r4, java.lang.Object r5) {
        /*
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r3 = r5.booleanValue()
            java.lang.Object r1 = r4.l0
            X.17ZD r1 = (X.C17ZD) r1
            java.lang.Object r2 = r4.l1
            X.0syu r2 = (X.C1651970syu) r2
            java.lang.Object r0 = r4.l2
            com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.DoubleEntranceMVIViewModel r0 = (com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.DoubleEntranceMVIViewModel) r0
            X.17ds r1 = r1.getShow()
            if (r3 == 0) goto L2f
            r0.getClass()
            boolean r0 = com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.DoubleEntranceMVIViewModel.LJJIL()
            if (r0 == 0) goto L2f
            r0 = 1
        L22:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.getClass()
            X.C1651970syu.LJIIIZ(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2f:
            r0 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS266S0300000_43.invoke$6(kotlin.jvm.internal.ALambdaS266S0300000_43, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, androidx.lifecycle.LiveData, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        ?? r4 = (LiveData) ((Function1) aLambdaS266S0300000_43.l2).invoke(obj);
        T t2 = ((Ref.ObjectRef) aLambdaS266S0300000_43.l0).element;
        if (t2 != r4) {
            if (t2 != 0) {
                MediatorLiveData mediatorLiveData = (MediatorLiveData) aLambdaS266S0300000_43.l1;
                Intrinsics.checkNotNull(t2);
                mediatorLiveData.removeSource((LiveData) t2);
            }
            ((Ref.ObjectRef) aLambdaS266S0300000_43.l0).element = r4;
            if (r4 != 0) {
                MediatorLiveData mediatorLiveData2 = (MediatorLiveData) aLambdaS266S0300000_43.l1;
                Intrinsics.checkNotNull(r4);
                mediatorLiveData2.addSource(r4, new C0MCW(new ALambdaS927S0100000_43((MediatorLiveData) aLambdaS266S0300000_43.l1, 2)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        AbstractC21080217Un abstractC21080217Un = (AbstractC21080217Un) obj;
        C21078917Ua c21078917Ua = (C21078917Ua) aLambdaS266S0300000_43.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply review result: ");
        sb.append(abstractC21080217Un);
        c21078917Ua.LIZ(StringBuilderCache.release(sb));
        Object objLIZIZ = C0PBC.LIZIZ(((LotteryRepository) aLambdaS266S0300000_43.l2).g);
        Lottery lottery = (Lottery) aLambdaS266S0300000_43.l0;
        if (objLIZIZ == lottery) {
            if (abstractC21080217Un instanceof C21079517Ug) {
                lottery.LIZIZ(new C17US(((C21079517Ug) abstractC21080217Un).LIZ));
            } else if (abstractC21080217Un instanceof C21079017Ub) {
                C21079017Ub c21079017Ub = (C21079017Ub) abstractC21080217Un;
                lottery.LIZIZ(new C17UR(c21079017Ub.LIZIZ, c21079017Ub.LIZ));
            } else if (abstractC21080217Un instanceof C21080917Uu) {
                lottery.LIZIZ(C17UV.LIZ);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        Long lValueOf;
        LotteryState state;
        C21072517Ro c21072517RoLIZ;
        Throwable throwable = (Throwable) obj;
        LotteryTraceMonitor.EventName eventName = LotteryTraceMonitor.EventName.lottery_old_draw_interaction_error;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lotteryid = ");
        Lottery lottery = (Lottery) aLambdaS266S0300000_43.l1;
        if (lottery != null && (state = lottery.getState()) != null && (c21072517RoLIZ = C21071617Rf.LIZ(state)) != null) {
            lValueOf = Long.valueOf(c21072517RoLIZ.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LotteryTraceMonitor.LIZ(eventName, StringBuilderCache.release(sb));
        ((Lottery) aLambdaS266S0300000_43.l1).LIZIZ(C17UV.LIZ);
        C21078917Ua c21078917Ua = (C21078917Ua) aLambdaS266S0300000_43.l0;
        Intrinsics.checkNotNull(throwable);
        c21078917Ua.LIZJ(throwable);
        LotteryRepository lotteryRepository = (LotteryRepository) aLambdaS266S0300000_43.l2;
        Intrinsics.checkNotNullParameter(lotteryRepository, "<this>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        C17UX.LIZ(lotteryRepository, jSONObject);
        C17UX.LIZJ("ttlive_lottery_participate_status", jSONObject, throwable);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r7.longValue() == 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS266S0300000_43 r6, java.lang.Object r7) throws org.json.JSONException {
        /*
            java.lang.Long r7 = (java.lang.Long) r7
            java.lang.Object r0 = r6.l0
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            long r3 = r0.element
            if (r7 == 0) goto L7a
            long r1 = r7.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L7a
            r5 = 0
        L13:
            java.lang.Object r2 = r6.l0
            kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref.LongRef) r2
            r3 = 0
            if (r7 == 0) goto L77
            long r0 = r7.longValue()
        L1f:
            r2.element = r0
            if (r5 != 0) goto L74
            if (r7 == 0) goto L71
            long r1 = r7.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L71
        L2d:
            long r1 = r7.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L4e
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "interval native is ready, ts: "
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "ttlive_red_packet"
            X.C20878916gK.LIZ(r0, r1)
        L4e:
            java.lang.Object r3 = r6.l1
            org.json.JSONObject r3 = (org.json.JSONObject) r3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            long r1 = r7.longValue()
            java.lang.String r0 = "count_down"
            r3.put(r0, r1)
            java.lang.Object r0 = r6.l2
            X.0sik r0 = (X.InterfaceC1641950sik) r0
            X.17NE r2 = r0.m8()
            if (r2 == 0) goto L71
            java.lang.String r1 = "H5_webcastNotification"
            java.lang.Object r0 = r6.l1
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r2.sendJsEvent(r1, r0)
        L71:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L74:
            if (r7 != 0) goto L2d
            goto L4e
        L77:
            r0 = 0
            goto L1f
        L7a:
            r5 = 1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS266S0300000_43.invoke$14(kotlin.jvm.internal.ALambdaS266S0300000_43, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C20878916gK.LIZIZ("RedPacketRepository", "rush failed", t2);
        RedPacketRepository redPacketRepository = (RedPacketRepository) aLambdaS266S0300000_43.l2;
        C17SY redPacketInfo = ((RedPacketState) aLambdaS266S0300000_43.l0).getInfo();
        Intrinsics.checkNotNullParameter(redPacketRepository, "<this>");
        Intrinsics.checkNotNullParameter(redPacketInfo, "redPacketInfo");
        JSONObject jSONObject = new JSONObject();
        C21074117Se.LIZ(redPacketRepository, jSONObject);
        C21074117Se.LIZIZ(jSONObject, redPacketInfo);
        C21074117Se.LJ("ttlive_redpacket_rushed_status", jSONObject, t2);
        if (t2 instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) t2;
            switch (apiServerException.getErrorCode()) {
                case 4007022:
                    C21198317qk.LIZ(R.string.__res_0x7f11ad68, 0);
                    break;
                case 4007023:
                    C21198317qk.LIZ(R.string.__res_0x7f11ad69, 0);
                    break;
                case 4007024:
                case 4007025:
                default:
                    C21198317qk.LIZIZ(apiServerException.getPrompt(), 0);
                    break;
                case 4007026:
                    C21198317qk.LIZ(R.string.__res_0x7f11ad6a, 0);
                    break;
            }
        }
        ((RedPacket) aLambdaS266S0300000_43.l1).LIZIZ(RedPacketAction.Ready.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        Long l = (Long) obj;
        ((C17OH) aLambdaS266S0300000_43.l0).LIZIZ.onNext(l);
        if (l != null && l.longValue() == 9) {
            ((VoteViewModel) aLambdaS266S0300000_43.l2).f.LIZJ(new C17OI((C17OO) aLambdaS266S0300000_43.l1));
        } else if (l.longValue() <= 0) {
            ((VoteViewModel) aLambdaS266S0300000_43.l2).f.LIZJ(new C17OK((C17OO) aLambdaS266S0300000_43.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        IRoom room;
        IBaseUser owner;
        if (((Boolean) obj).booleanValue()) {
            EntranceMVIFacade entranceMVIFacadeLIZIZ = C21068617Qb.LIZIZ();
            if (entranceMVIFacadeLIZIZ != null) {
                entranceMVIFacadeLIZIZ.LIZ(new C21084717Wg());
            }
            InterfaceC21085217Wl interfaceC21085217Wl = (InterfaceC21085217Wl) C658270Pl8.LIZ(InterfaceC21085217Wl.class);
            if (interfaceC21085217Wl.s61(((EntranceDataSource) aLambdaS266S0300000_43.l0).getRoom()) && (room = ((EntranceDataSource) aLambdaS266S0300000_43.l0).getRoom()) != null && (owner = room.getOwner()) != null) {
                owner.setFollowInfoExt(((IBaseUser) ((C1430760nE7) aLambdaS266S0300000_43.l1).data).getFollowInfo());
            }
        }
        ((FollowMVIViewModel) aLambdaS266S0300000_43.l2).w = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        boolean z;
        boolean z2 = true;
        if (((Boolean) obj).booleanValue() && ((!((EntranceDataSource) aLambdaS266S0300000_43.l0).LJIILLIIL() && C1647210srE.LIZ(((EntranceDataSource) aLambdaS266S0300000_43.l0).getRoom())) || ((EntranceDataSource) aLambdaS266S0300000_43.l0).LJJI())) {
            z = true;
        } else {
            z = false;
        }
        C17ZE c17ze = (C17ZE) aLambdaS266S0300000_43.l1;
        C1651970syu c1651970syu = (C1651970syu) aLambdaS266S0300000_43.l2;
        EntranceDataSource entranceDataSource = (EntranceDataSource) aLambdaS266S0300000_43.l0;
        InterfaceC21118517ds<C17ZE, Boolean> show = c17ze.getShow();
        if (!LIVE_FOLLOW_ANCHORSELF_ENABLE.INSTANCE.getValue().booleanValue()) {
            z2 = z;
        } else if (entranceDataSource.LJIJ() || !z) {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(show, boolValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        C189C c189c;
        IAnnouncementService.CloseAction closeAction;
        AnonymousClass1890 anonymousClass1890;
        if (C189G.LIZJ(Integer.valueOf(((AnnounceChooseViewModel) aLambdaS266S0300000_43.l0).i))) {
            AnonymousClass1890 anonymousClass18902 = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).dialogCallback;
            if (anonymousClass18902 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AnnounceChooseViewModel announceChooseViewModel = (AnnounceChooseViewModel) aLambdaS266S0300000_43.l1;
                IAnnouncementService.Companion.getClass();
                linkedHashMap.put("announcement_id", String.valueOf(announceChooseViewModel.x));
                anonymousClass18902.LIZLLL(linkedHashMap);
            }
            ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).dismiss();
        } else if (C189G.LJ(Integer.valueOf(((AnnounceChooseViewModel) aLambdaS266S0300000_43.l0).i))) {
            AnnounceChooseViewModel announceChooseViewModel2 = (AnnounceChooseViewModel) aLambdaS266S0300000_43.l1;
            if (announceChooseViewModel2.y) {
                AnonymousClass1890 anonymousClass18903 = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).dialogCallback;
                if (anonymousClass18903 != null) {
                    anonymousClass18903.LJFF(IAnnouncementService.CloseAction.ANNOUNCE_CHANGED);
                }
            } else if (announceChooseViewModel2.z && (anonymousClass1890 = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).dialogCallback) != null) {
                anonymousClass1890.LJI(IAnnouncementService.CloseAction.ANNOUNCE_CHANGED);
            }
            ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).dismiss();
        } else if (C189G.LIZIZ(Integer.valueOf(((AnnounceChooseViewModel) aLambdaS266S0300000_43.l0).i))) {
            AnonymousClass1890 anonymousClass18904 = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).dialogCallback;
            if (anonymousClass18904 != null) {
                if (!((AnnounceChooseViewModel) aLambdaS266S0300000_43.l1).ml1().getValue().LJI.isEmpty()) {
                    closeAction = IAnnouncementService.CloseAction.CREATE_SUCCESS;
                } else {
                    closeAction = IAnnouncementService.CloseAction.ONLY_DISMISS;
                }
                anonymousClass18904.LJ(closeAction);
            }
            OpenAnnounceChooseConfig openAnnounceChooseConfig = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).chooseConfig;
            if (openAnnounceChooseConfig != null && (c189c = openAnnounceChooseConfig.LJIJI) != null) {
                c189c.LIZ(C1461240o1H.LIZ);
            }
            ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).dismiss();
        } else {
            AnonymousClass1890 anonymousClass18905 = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).dialogCallback;
            if (anonymousClass18905 != null) {
                anonymousClass18905.LIZ();
            }
            ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        int i;
        C212787188w c212787188w = (C212787188w) obj;
        RecyclerView recyclerView = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).recyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(c212787188w.LIZ);
        }
        View view = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).emptyDataPrompt;
        if (view != null) {
            view.setVisibility(c212787188w.LIZIZ);
        }
        View view2 = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).linkTypeLayout;
        if (view2 != null) {
            if (c212787188w.LJ == 1) {
                i = 0;
            } else {
                i = 8;
            }
            view2.setVisibility(i);
        }
        Button button = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).linkBtn;
        if (button != null) {
            button.setText(c212787188w.LJFF);
        }
        View view3 = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).createAnnounce;
        if (view3 != null) {
            view3.setVisibility(c212787188w.LIZJ);
        }
        if (c212787188w.LIZLLL) {
            View view4 = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).createAnnounce;
            if (view4 != null) {
                view4.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086096));
            }
            AnnounceChooseDialog announceChooseDialog = (AnnounceChooseDialog) aLambdaS266S0300000_43.l2;
            Button button2 = announceChooseDialog.linkCreateBtn;
            if (button2 != null) {
                button2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(announceChooseDialog.getResources(), R.color.__res_0x7f061c72));
            }
        } else {
            View view5 = ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).createAnnounce;
            if (view5 != null) {
                view5.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086094));
            }
            AnnounceChooseDialog announceChooseDialog2 = (AnnounceChooseDialog) aLambdaS266S0300000_43.l2;
            Button button3 = announceChooseDialog2.linkCreateBtn;
            if (button3 != null) {
                button3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(announceChooseDialog2.getResources(), R.color.__res_0x7f061c75));
            }
        }
        if (c212787188w.LIZ == 0) {
            ((AnnounceChooseDialog) aLambdaS266S0300000_43.l2).adapter = new C289790BHi(c212787188w.LJI, (AnnounceChooseViewModel) aLambdaS266S0300000_43.l1, ((AnnounceChooseViewModel) aLambdaS266S0300000_43.l0).k);
            AnnounceChooseDialog announceChooseDialog3 = (AnnounceChooseDialog) aLambdaS266S0300000_43.l2;
            RecyclerView recyclerView2 = announceChooseDialog3.recyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(announceChooseDialog3.adapter);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C2479009gn c2479009gn = (C2479009gn) aLambdaS266S0300000_43.l1;
        long j = c2479009gn.LIZJ;
        long j2 = ((WGameInviteControlWidget) aLambdaS266S0300000_43.l2).h;
        long j3 = c2479009gn.LIZ;
        Intrinsics.checkNotNullExpressionValue(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr(), "getCurrentUserIdStr(...)");
        long j4 = ((C2479009gn) aLambdaS266S0300000_43.l1).LIZLLL;
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILIIL(jSONObject, "game_id", j);
        BaseMonitor.LJIILIIL(jSONObject, "room_id", j2);
        BaseMonitor.LJIILIIL(jSONObject, "play_kind", j4);
        BaseMonitor.LJIILIIL(jSONObject, "switch_id", j3);
        if (th instanceof ApiException) {
            BaseMonitor.LJIILIIL(jSONObject, "error_code", ((ApiException) th).getErrorCode());
        } else if (th instanceof HttpResponseException) {
            BaseMonitor.LJIILIIL(jSONObject, "http_status_code", ((HttpResponseException) th).getStatusCode());
        } else {
            BaseMonitor.LJIIL(jSONObject, "error_code", 0);
        }
        if (th != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "error_msg", th.getMessage());
        }
        C936910aNa.LJIIIIZZ("ttlive_wgamex_invite_fetch_config_error", 1, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        AnnouncementDataSource announcementDataSource;
        AnnouncementAnchorGetResponseV2 announcementAnchorGetResponseV2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUn1;
        Long lValueOf;
        Long l = (Long) obj;
        if (((AnnounceSettingViewModel) aLambdaS266S0300000_43.l0).k.LIZ()) {
            ((AnnounceSettingDialog) aLambdaS266S0300000_43.l2).dismiss();
        } else if (l != null && l.longValue() == 0) {
            ALogger.e("ttlivesdk_AnnounceSettingOpt", "ERROR");
        } else {
            IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
            Boolean value = null;
            if (iAnnouncementService != null) {
                Context context = ((AnnounceSettingViewModel) aLambdaS266S0300000_43.l0).b;
                Intrinsics.checkNotNull(l);
                long jLongValue = l.longValue();
                AnnouncementDataSource announcementDataSource2 = ((AnnounceSettingViewModel) aLambdaS266S0300000_43.l0).h;
                if (announcementDataSource2 != null) {
                    lValueOf = Long.valueOf(announcementDataSource2.d);
                } else {
                    lValueOf = null;
                }
                iAnnouncementService.openAnnouncementCreateSuccessDialog(new AnonymousClass1896(context, jLongValue, ((AnnounceSettingDialog) aLambdaS266S0300000_43.l2).getDialogCallback(), ((AnnounceSettingViewModel) aLambdaS266S0300000_43.l0).i, ((AnnounceSettingDialog) aLambdaS266S0300000_43.l2).isChosenDialogOpend, lValueOf));
            }
            if (C189G.LIZLLL(Integer.valueOf(((AnnounceSettingViewModel) aLambdaS266S0300000_43.l0).i)) && (announcementDataSource = ((AnnounceSettingViewModel) aLambdaS266S0300000_43.l1).h) != null && (announcementAnchorGetResponseV2 = announcementDataSource.g) != null && announcementAnchorGetResponseV2.LJIIJJI) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtUn1 = roomContextLIZLLL.Un1()) != null) {
                    value = interfaceC1162204ZtUn1.getValue();
                }
                if (Intrinsics.areEqual(value, Boolean.FALSE)) {
                    AnnounceSettingViewModel announceSettingViewModel = (AnnounceSettingViewModel) aLambdaS266S0300000_43.l1;
                    Intrinsics.checkNotNull(l);
                    announceSettingViewModel.el1(new C212805189o(l.longValue()));
                }
            }
            ((AnnounceSettingDialog) aLambdaS266S0300000_43.l2).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C17ZC c17zc = (C17ZC) aLambdaS266S0300000_43.l0;
        C1651970syu c1651970syu = (C1651970syu) aLambdaS266S0300000_43.l1;
        FollowMVIViewModel followMVIViewModel = (FollowMVIViewModel) aLambdaS266S0300000_43.l2;
        InterfaceC21118517ds<C17ZC, Boolean> show = c17zc.getShow();
        Boolean boolValueOf = Boolean.valueOf(!zBooleanValue);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(show, boolValueOf);
        ReadOnlyProperty readOnlyProperty = c17zc.LIZIZ;
        KProperty<?>[] kPropertyArr = C17ZC.LJII;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) readOnlyProperty.getValue(c17zc, kPropertyArr[1]);
        Boolean bool = Boolean.FALSE;
        C1651970syu.LJIIIZ(interfaceC21118517ds, bool);
        C1651970syu.LJIIIZ((InterfaceC21118517ds) c17zc.LIZJ.getValue(c17zc, kPropertyArr[2]), Integer.valueOf(followMVIViewModel.LJJIJL()));
        InterfaceC21118517ds interfaceC21118517ds2 = (InterfaceC21118517ds) c17zc.LIZLLL.getValue(c17zc, kPropertyArr[3]);
        if (followMVIViewModel.y == 2) {
            i = R.color.__res_0x7f062121;
        } else {
            i = R.color.__res_0x7f062120;
        }
        C1651970syu.LJIIIZ(interfaceC21118517ds2, Integer.valueOf(i));
        C1651970syu.LJIIIZ(c17zc.LIZJ(), Boolean.TRUE);
        C1651970syu.LJIIIZ(c17zc.LIZIZ(), bool);
        C1651970syu.LJIIIZ(c17zc.LIZ(), EntranceAnimState.NONE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS266S0300000_43 aLambdaS266S0300000_43, Object obj) {
        long j;
        boolean z;
        String str;
        C21074717Sk c21074717Sk;
        RedPacketRushResult result = (RedPacketRushResult) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((RedPacket) aLambdaS266S0300000_43.l1).LIZIZ(new RedPacketAction.MarkRushed(result));
        C17SY currentPacket = ((RedPacketState) aLambdaS266S0300000_43.l0).getInfo();
        boolean zIsAnchor = ((RedPacketRepository) aLambdaS266S0300000_43.l2).b.isAnchor();
        Intrinsics.checkNotNullParameter(currentPacket, "currentPacket");
        boolean z2 = result instanceof C21074717Sk;
        if (z2 && (c21074717Sk = (C21074717Sk) result) != null) {
            j = c21074717Sk.LIZJ;
        } else {
            j = 0;
        }
        int i = currentPacket.LJIIIZ;
        if (!z2 && !(result instanceof C21074617Sj)) {
            z = false;
        } else {
            z = true;
        }
        Pair[] pairArr = new Pair[3];
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_success", str);
        pairArr[1] = TuplesKt.to("gift_id", String.valueOf(j));
        pairArr[2] = TuplesKt.to("money", String.valueOf(i));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C17SR.LIZ(mapMutableMapOf, currentPacket, zIsAnchor);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_redpackage_grab", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            RedPacketRepository redPacketRepository = (RedPacketRepository) aLambdaS266S0300000_43.l2;
            C17SY redPacketInfo = ((RedPacketState) aLambdaS266S0300000_43.l0).getInfo();
            Intrinsics.checkNotNullParameter(redPacketRepository, "<this>");
            Intrinsics.checkNotNullParameter(redPacketInfo, "redPacketInfo");
            JSONObject jSONObject = new JSONObject();
            C21074117Se.LIZ(redPacketRepository, jSONObject);
            C21074117Se.LIZIZ(jSONObject, redPacketInfo);
            if (z2) {
                RushResultStatus rushResultStatus = RushResultStatus.RUSH_RESULT_SUCCESSED;
                C21074117Se.LIZJ(jSONObject, result, rushResultStatus.getStatusMsg());
                C21074117Se.LIZLLL("ttlive_redpacket_rushed_status", "red_packet_rush_result_status", rushResultStatus.getStatusMsg(), jSONObject);
            } else if (result instanceof C21076017Sx) {
                RushResultStatus rushResultStatus2 = RushResultStatus.RUSH_RESULT_FAILED;
                C21074117Se.LIZJ(jSONObject, result, rushResultStatus2.getStatusMsg());
                C21074117Se.LIZLLL("ttlive_redpacket_rushed_status", "red_packet_rush_result_status", rushResultStatus2.getStatusMsg(), jSONObject);
            } else if (result instanceof C21076117Sy) {
                RushResultStatus rushResultStatus3 = RushResultStatus.RUSH_RESULT_EXPIRED;
                C21074117Se.LIZJ(jSONObject, result, rushResultStatus3.getStatusMsg());
                C21074117Se.LIZLLL("ttlive_redpacket_rushed_status", "red_packet_rush_result_status", rushResultStatus3.getStatusMsg(), jSONObject);
            } else if (result instanceof C21075917Sw) {
                RushResultStatus rushResultStatus4 = RushResultStatus.RUSH_RESULT_LYNX;
                C21074117Se.LIZJ(jSONObject, result, rushResultStatus4.getStatusMsg());
                C21074117Se.LIZLLL("ttlive_redpacket_rushed_status", "red_packet_rush_result_status", rushResultStatus4.getStatusMsg(), jSONObject);
            }
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS266S0300000_43 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS266S0300000_43.invoke$19(kotlin.jvm.internal.ALambdaS266S0300000_43, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(C2479009gn c2479009gn, WGameInviteControlWidget wGameInviteControlWidget, C2518909nE c2518909nE, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2479009gn;
        this.l2 = wGameInviteControlWidget;
        this.l0 = c2518909nE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(C21078917Ua c21078917Ua, LotteryRepository lotteryRepository, Lottery lottery, int i) {
        super(1);
        this.$t = i;
        this.l1 = c21078917Ua;
        this.l2 = lotteryRepository;
        this.l0 = lottery;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS266S0300000_43(C21230517vw c21230517vw, C21230517vw c21230517vw2, PanelInfo panelInfo, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l2 = c21230517vw;
        this.l1 = c21230517vw2;
        this.l0 = panelInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(AnnounceChooseDialog announceChooseDialog, AnnounceChooseViewModel announceChooseViewModel, AnnounceChooseViewModel announceChooseViewModel2, int i) {
        super(1);
        this.$t = i;
        this.l2 = announceChooseDialog;
        this.l1 = announceChooseViewModel;
        this.l0 = announceChooseViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS266S0300000_43(Function1 function1, Function1<X, LiveData<Y>> function12, Ref.ObjectRef<LiveData<Y>> objectRef, MediatorLiveData<Y> mediatorLiveData) {
        super(1);
        this.$t = mediatorLiveData;
        this.l2 = function1;
        this.l0 = function12;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS266S0300000_43(C21230517vw c21230517vw, C21230517vw c21230517vw2, Map<String, ? extends Object> map, PanelInfo panelInfo) {
        super(1);
        this.$t = panelInfo;
        this.l2 = c21230517vw;
        this.l0 = c21230517vw2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(FormatVoiceChatFragment formatVoiceChatFragment, IVoiceChatBootConfig iVoiceChatBootConfig, IVoiceChatStartButton iVoiceChatStartButton, int i) {
        super(1);
        this.$t = i;
        this.l2 = formatVoiceChatFragment;
        this.l0 = iVoiceChatBootConfig;
        this.l1 = iVoiceChatStartButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS266S0300000_43(LotteryIMDataSource lotteryIMDataSource, ILotteryEventMessage iLotteryEventMessage, Ref.LongRef longRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = lotteryIMDataSource;
        this.l0 = iLotteryEventMessage;
        this.l1 = longRef;
    }
}
