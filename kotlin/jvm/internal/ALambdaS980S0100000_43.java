package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.AbstractC21109717cS;
import X.AbstractC21232717wI;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1474710oN0;
import X.C1485810oeu;
import X.C1485820oev;
import X.C1485830oew;
import X.C1485840oex;
import X.C1579790r6U;
import X.C1637680sbr;
import X.C1641710siM;
import X.C1651970syu;
import X.C1651990syw;
import X.C1652040sz1;
import X.C1652120sz9;
import X.C17OJ;
import X.C17OM;
import X.C17PT;
import X.C17UP;
import X.C17UQ;
import X.C17UR;
import X.C17US;
import X.C17UT;
import X.C17UU;
import X.C17UV;
import X.C21072517Ro;
import X.C21073217Rv;
import X.C21073317Rw;
import X.C21073417Rx;
import X.C21078917Ua;
import X.C21079117Uc;
import X.C21087417Xh;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108717cI;
import X.C21109317cO;
import X.C21109417cP;
import X.C21110017cV;
import X.C21110117cW;
import X.C21113117d0;
import X.C21113217d1;
import X.C21113817d7;
import X.C21116117dU;
import X.C21229817vp;
import X.C21231917wA;
import X.C21232417wF;
import X.C21236917wy;
import X.C2522309nm;
import X.C284160AyB;
import X.C391201Xf;
import X.C658270Pl8;
import X.C944240aZP;
import X.InterfaceC1477370oRI;
import X.InterfaceC1642330sjM;
import X.InterfaceC1642620sjp;
import X.InterfaceC20867216eR;
import X.InterfaceC21048517Ii;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import Y.AActionS418S0200000_43;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS67S0100000_30;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.anya.BaseMVIComposableViewModel;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenLiveLinkWidget;
import com.bytedance.android.live.componentsmarket.api.draggable.DraggableComponentState;
import com.bytedance.android.live.core.arch.mvvm.StateBuffer;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.fansclub.FansClubDataService;
import com.bytedance.android.live.profit.lottery.LotteryAction;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.android.live.profit.redpacket.RedPacket;
import com.bytedance.android.live.profit.redpacket.RedPacketAction;
import com.bytedance.android.live.profit.redpacket.RedPacketDrawStatus;
import com.bytedance.android.live.profit.redpacket.RedPacketHybridService;
import com.bytedance.android.live.profit.redpacket.RedPacketRepository;
import com.bytedance.android.live.profit.redpacket.RedPacketState;
import com.bytedance.android.live.profit.redpacket.trace.RedPacketTraceMonitor;
import com.bytedance.android.live.profit.scoreboard.dto.CounterContributor;
import com.bytedance.android.live.profit.scoreboard.dto.CounterInfo;
import com.bytedance.android.live.profit.scoreboard.dto.CounterPlayer;
import com.bytedance.android.live.profit.scoreboard.dto.CounterRule;
import com.bytedance.android.live.profit.scoreboard.dto.GetCounterInfoResponse;
import com.bytedance.android.live.profit.vote.ui.VoteIconModel;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentState;
import com.bytedance.android.livesdk.gift.model.GiftGroupInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftGroupComboViewNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftCounterPageItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftCounterViewHolderItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftTopicVerticalPageItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftVerticalPageItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftGroupItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopPanelViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGiftGroupComboFinish;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGroupComboFinish;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.StartScrollGiftRecycler;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.GroupWaveAnimationView;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftPoolDialog;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftDialogViewModel;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftPoolViewModel;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ALambdaS980S0100000_43 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(C21078917Ua c21078917Ua, int i) {
        super(2);
        this.$t = i;
        this.l0 = c21078917Ua;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS980S0100000_43(AbstractC21109717cS abstractC21109717cS, AbstractC21109717cS<MVIState<?>> abstractC21109717cS2) {
        super(2);
        this.$t = abstractC21109717cS2;
        this.l0 = abstractC21109717cS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(BaseMVIComposableViewModel baseMVIComposableViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseMVIComposableViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(BaseMVIViewModel baseMVIViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseMVIViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(ScreenLiveLinkWidget screenLiveLinkWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = screenLiveLinkWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(FansClubDataService fansClubDataService, int i) {
        super(2);
        this.$t = i;
        this.l0 = fansClubDataService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(RedPacketHybridService redPacketHybridService, int i) {
        super(2);
        this.$t = i;
        this.l0 = redPacketHybridService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(VoteIconModel voteIconModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = voteIconModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(GiftTopicVerticalPageItem giftTopicVerticalPageItem, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftTopicVerticalPageItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(GiftVerticalPageItem giftVerticalPageItem, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftVerticalPageItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(GiftTopPanelViewState giftTopPanelViewState, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftTopPanelViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(UgcGiftPoolDialog ugcGiftPoolDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = ugcGiftPoolDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(UgcGiftDialogViewModel ugcGiftDialogViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = ugcGiftDialogViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(UgcGiftPoolViewModel ugcGiftPoolViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = ugcGiftPoolViewModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(GiftMVIGroupView giftMVIGroupView, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVIGroupView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(GiftMVIGroupTopView giftMVIGroupTopView, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVIGroupTopView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(GiftCounterPageItem giftCounterPageItem, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftCounterPageItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(DraggableComponentState draggableComponentState, int i) {
        super(2);
        this.$t = i;
        this.l0 = draggableComponentState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(InterfaceC1477370oRI interfaceC1477370oRI, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1477370oRI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS980S0100000_43(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex> stateDefinitionBuilder2) {
        super(2);
        this.$t = stateDefinitionBuilder2;
        this.l0 = stateDefinitionBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS980S0100000_43(GroupComponentState groupComponentState, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupComponentState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS980S0100000_43(Function2 function2, Function2<? super Integer, ? super String, Boolean> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        ((BaseMVIComposableViewModel) aLambdaS980S0100000_43.l0).LJIILL((InterfaceC1642620sjp) obj, (InterfaceC289520BGh) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        ((BaseMVIViewModel) aLambdaS980S0100000_43.l0).LJFF((C21116117dU) obj, (Map) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        if (((Number) obj).longValue() == 10004) {
            ((FansClubDataService) aLambdaS980S0100000_43.l0).LIZ();
        } else {
            ((FansClubDataService) aLambdaS980S0100000_43.l0).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1485840oex on = (C1485840oex) obj;
        C17UV it = (C17UV) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C21073317Rw c21073317Rw = C21073317Rw.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c21073317Rw, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C21073217Rv on = (C21073217Rv) obj;
        C17UT it = (C17UT) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C21073317Rw c21073317Rw = C21073317Rw.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c21073317Rw, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1485830oew on = (C1485830oew) obj;
        C17UV it = (C17UV) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C21073317Rw c21073317Rw = C21073317Rw.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c21073317Rw, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1485820oev on = (C1485820oev) obj;
        C17UV it = (C17UV) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C21073317Rw c21073317Rw = C21073317Rw.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c21073317Rw, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        Throwable th = (Throwable) obj2;
        if (bool != null) {
            ((C21078917Ua) aLambdaS980S0100000_43.l0).LIZ(bool.toString());
        } else {
            C21078917Ua c21078917Ua = (C21078917Ua) aLambdaS980S0100000_43.l0;
            Intrinsics.checkNotNull(th);
            c21078917Ua.LIZJ(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        if (((C21079117Uc) obj) != null) {
            ((C21078917Ua) aLambdaS980S0100000_43.l0).LIZIZ("finish");
        } else {
            C21078917Ua c21078917Ua = (C21078917Ua) aLambdaS980S0100000_43.l0;
            Intrinsics.checkNotNull(th);
            c21078917Ua.LIZJ(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new GiftCounterViewHolderItem(viewGroup, ((GiftCounterPageItem) aLambdaS980S0100000_43.l0).LJIIIIZZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        List<C21232417wF> poolList = (List) obj2;
        Intrinsics.checkNotNullParameter((List) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(poolList, "poolList");
        AbstractC21232717wI<? extends RecyclerView.ViewHolder> giftAdapter = ((UgcGiftPoolDialog) aLambdaS980S0100000_43.l0).getGiftAdapter();
        if (giftAdapter != null) {
            giftAdapter.LLLLJI(poolList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        InterfaceC1642620sjp interfaceC1642620sjp = (InterfaceC1642620sjp) obj;
        InterfaceC289520BGh interfaceC289520BGh = (InterfaceC289520BGh) obj2;
        for (C21108717cI c21108717cI : ((BaseMVIComposableViewModel) aLambdaS980S0100000_43.l0).q.LIZ()) {
            if (c21108717cI.LIZJ.isAssignableFrom(interfaceC289520BGh.getClass())) {
                Object obj3 = c21108717cI.LIZ;
                if (obj3 != null) {
                    ((BaseMVIViewModel) obj3).LJIILL(interfaceC1642620sjp, interfaceC289520BGh);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.BaseMVIViewModel<com.bytedance.android.anya.MVIState<*>, ACTION>");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        DraggableComponentState draggableComponentState = (DraggableComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) draggableComponentState.LIZIZ.getValue(draggableComponentState, DraggableComponentState.LJII[1]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        DraggableComponentState draggableComponentState = (DraggableComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) draggableComponentState.LIZ.getValue(draggableComponentState, DraggableComponentState.LJII[0]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        DraggableComponentState draggableComponentState = (DraggableComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) draggableComponentState.LJI.getValue(draggableComponentState, DraggableComponentState.LJII[6]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1485840oex on = (C1485840oex) obj;
        C17US it = (C17US) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C1485830oew c1485830oew = new C1485830oew(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1485830oew, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1485840oex on = (C1485840oex) obj;
        C17UR it = (C17UR) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C21073417Rx c21073417Rx = new C21073417Rx(it.LIZIZ, it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c21073417Rx, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C21073217Rv on = (C21073217Rv) obj;
        C17UP it = (C17UP) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C21073217Rv c21073217Rv = new C21073217Rv(on.LIZ, it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c21073217Rv, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1485830oew on = (C1485830oew) obj;
        C17UU it = (C17UU) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C1485820oev c1485820oev = new C1485820oev(on.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1485820oev, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1485820oev on = (C1485820oev) obj;
        C17UQ it = (C17UQ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C1485810oeu c1485810oeu = new C1485810oeu(on.LIZ, it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1485810oeu, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1485820oev on = (C1485820oev) obj;
        C17UP it = (C17UP) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        C21073217Rv c21073217Rv = new C21073217Rv(on.LIZ, it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c21073217Rv, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Waiting on = (RedPacketState.Waiting) obj;
        RedPacketAction.Ready it = (RedPacketAction.Ready) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Available available = new RedPacketState.Available(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, available, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Waiting on = (RedPacketState.Waiting) obj;
        RedPacketAction.MarkEmpty it = (RedPacketAction.MarkEmpty) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Empty empty = new RedPacketState.Empty(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, empty, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Waiting on = (RedPacketState.Waiting) obj;
        RedPacketAction.MarkExpired it = (RedPacketAction.MarkExpired) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Expired expired = new RedPacketState.Expired(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, expired, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        Map<Object, ? extends C21109417cP<?>> map = (Map) obj;
        BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) aLambdaS980S0100000_43.l0;
        Set<BaseMVIDataStore<?>> setLJIIIIZZ = baseMVIViewModel.LJIIIIZZ();
        BaseMVIViewModel baseMVIViewModel2 = (BaseMVIViewModel) aLambdaS980S0100000_43.l0;
        baseMVIViewModel.LJJIIJ(new C21109317cO(setLJIIIIZZ, map, baseMVIViewModel2.h), baseMVIViewModel2.LJIIJ());
        ((C21113817d7) obj2).LJIIJJI(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Waiting on = (RedPacketState.Waiting) obj;
        RedPacketAction.Dispose it = (RedPacketAction.Dispose) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Disposed disposed = new RedPacketState.Disposed(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, disposed, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Available on = (RedPacketState.Available) obj;
        RedPacketAction.Rush it = (RedPacketAction.Rush) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Rushing rushing = new RedPacketState.Rushing(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, rushing, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Available on = (RedPacketState.Available) obj;
        RedPacketAction.MarkRushed it = (RedPacketAction.MarkRushed) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Rushed rushed = new RedPacketState.Rushed(on.getInfo(), it.getResult());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, rushed, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Available on = (RedPacketState.Available) obj;
        RedPacketAction.MarkEmpty it = (RedPacketAction.MarkEmpty) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Empty empty = new RedPacketState.Empty(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, empty, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Available on = (RedPacketState.Available) obj;
        RedPacketAction.MarkExpired it = (RedPacketAction.MarkExpired) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Expired expired = new RedPacketState.Expired(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, expired, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Available on = (RedPacketState.Available) obj;
        RedPacketAction.Dispose it = (RedPacketAction.Dispose) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Disposed disposed = new RedPacketState.Disposed(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, disposed, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Rushing on = (RedPacketState.Rushing) obj;
        RedPacketAction.Ready it = (RedPacketAction.Ready) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Available available = new RedPacketState.Available(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, available, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Rushing on = (RedPacketState.Rushing) obj;
        RedPacketAction.MarkRushed it = (RedPacketAction.MarkRushed) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Rushed rushed = new RedPacketState.Rushed(on.getInfo(), it.getResult());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, rushed, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Rushing on = (RedPacketState.Rushing) obj;
        RedPacketAction.MarkEmpty it = (RedPacketAction.MarkEmpty) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Empty empty = new RedPacketState.Empty(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, empty, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Rushing on = (RedPacketState.Rushing) obj;
        RedPacketAction.MarkExpired it = (RedPacketAction.MarkExpired) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Expired expired = new RedPacketState.Expired(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, expired, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        RedPacketState.Rushing on = (RedPacketState.Rushing) obj;
        RedPacketAction.Dispose it = (RedPacketAction.Dispose) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS980S0100000_43.l0;
        RedPacketState.Disposed disposed = new RedPacketState.Disposed(on.getInfo());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, disposed, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) throws Throwable {
        StateBuffer create = (StateBuffer) obj;
        C17OM nextState = (C17OM) obj2;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        Intrinsics.checkNotNullParameter(nextState, "nextState");
        if (nextState instanceof C17OJ) {
            create.LIZJ(new C1637680sbr());
            RxUtilKt.LIZJ(5000L, 5000L).ignoreElements().subscribe(new AActionS418S0200000_43((VoteIconModel) aLambdaS980S0100000_43.l0, create, 10));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP layout = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(layout, "layout");
        GroupComponentState groupComponentState = (GroupComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) groupComponentState.LIZLLL.getValue(groupComponentState, GroupComponentState.LJIIIIZZ[3]);
        Object objLIZ = layout.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        GroupComponentState groupComponentState = (GroupComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) groupComponentState.LJFF.getValue(groupComponentState, GroupComponentState.LJIIIIZZ[5]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        GroupComponentState groupComponentState = (GroupComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) groupComponentState.LJ.getValue(groupComponentState, GroupComponentState.LJIIIIZZ[4]);
        Object objLIZ = it.LIZ();
        if (objLIZ == null) {
            objLIZ = "";
        }
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        GroupComponentState groupComponentState = (GroupComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) groupComponentState.LIZJ.getValue(groupComponentState, GroupComponentState.LJIIIIZZ[2]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        GroupComponentState groupComponentState = (GroupComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) groupComponentState.LIZIZ.getValue(groupComponentState, GroupComponentState.LJIIIIZZ[1]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        GroupComponentState groupComponentState = (GroupComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) groupComponentState.LIZ.getValue(groupComponentState, GroupComponentState.LJIIIIZZ[0]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        GroupComponentState groupComponentState = (GroupComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) groupComponentState.LJII.getValue(groupComponentState, GroupComponentState.LJIIIIZZ[7]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC21118517ds<GiftTopPanelViewState, Integer> componentHeight = ((GiftTopPanelViewState) aLambdaS980S0100000_43.l0).getComponentHeight();
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(componentHeight, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP layout = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(layout, "layout");
        DraggableComponentState draggableComponentState = (DraggableComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) draggableComponentState.LIZLLL.getValue(draggableComponentState, DraggableComponentState.LJII[3]);
        Object objLIZ = layout.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        DraggableComponentState draggableComponentState = (DraggableComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) draggableComponentState.LJ.getValue(draggableComponentState, DraggableComponentState.LJII[4]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        DraggableComponentState draggableComponentState = (DraggableComponentState) aLambdaS980S0100000_43.l0;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) draggableComponentState.LIZJ.getValue(draggableComponentState, DraggableComponentState.LJII[2]);
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C21102717bK c21102717bK = (C21102717bK) obj;
        InterfaceC289520BGh interfaceC289520BGh = (InterfaceC289520BGh) obj2;
        for (C21108717cI c21108717cI : ((BaseMVIComposableViewModel) aLambdaS980S0100000_43.l0).q.LIZ()) {
            if (c21108717cI.LIZJ.isAssignableFrom(interfaceC289520BGh.getClass())) {
                Object obj3 = c21108717cI.LIZ;
                if (obj3 != null) {
                    BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) obj3;
                    Object obj4 = baseMVIViewModel.i;
                    C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
                    MVIState mVIStateLJIIJ = baseMVIViewModel.LJIIJ();
                    c21108117cCLIZ.getClass();
                    baseMVIViewModel.LJJIFFI(obj4, interfaceC289520BGh, new C21108117cC(mVIStateLJIIJ, c21108117cCLIZ));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.BaseMVIViewModel<com.bytedance.android.anya.MVIState<*>, ACTION>");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        Object obj3;
        long j;
        Long lValueOf;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Throwable th = (Throwable) obj2;
        if (abstractC1443570nYm != null) {
            LotteryTraceMonitor.EventName eventName = LotteryTraceMonitor.EventName.lottery_init_api_success;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("success lotteryid = ");
            C21072517Ro c21072517Ro = (C21072517Ro) C1579790r6U.LIZIZ(abstractC1443570nYm);
            if (c21072517Ro != null) {
                j = c21072517Ro.LIZ;
            } else {
                j = 0;
            }
            sb.append(j);
            LotteryTraceMonitor.LIZ(eventName, StringBuilderCache.release(sb));
            C21078917Ua c21078917Ua = (C21078917Ua) aLambdaS980S0100000_43.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lotteryId=");
            C21072517Ro c21072517Ro2 = (C21072517Ro) C1579790r6U.LIZIZ(abstractC1443570nYm);
            if (c21072517Ro2 != null) {
                lValueOf = Long.valueOf(c21072517Ro2.LIZ);
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            c21078917Ua.LIZ(StringBuilderCache.release(sb2));
        } else {
            LotteryTraceMonitor.EventName eventName2 = LotteryTraceMonitor.EventName.lottery_init_api_fail;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fail lotteryid = ");
            if (th != null) {
                obj3 = th;
            } else {
                obj3 = "";
            }
            sb3.append(obj3);
            LotteryTraceMonitor.LIZ(eventName2, StringBuilderCache.release(sb3));
            C21078917Ua c21078917Ua2 = (C21078917Ua) aLambdaS980S0100000_43.l0;
            Intrinsics.checkNotNull(th);
            c21078917Ua2.LIZJ(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        Long l = (Long) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (l != null) {
            RedPacketHybridService redPacketHybridService = (RedPacketHybridService) aLambdaS980S0100000_43.l0;
            long jLongValue = l.longValue();
            RedPacketRepository redPacketRepository = redPacketHybridService.c;
            String redPacketId = String.valueOf(jLongValue);
            redPacketRepository.getClass();
            Intrinsics.checkNotNullParameter(redPacketId, "redPacketId");
            redPacketRepository.e.put(redPacketId, RedPacketDrawStatus.JOINED);
            for (RedPacket redPacket : (Iterable) redPacketRepository.h.d) {
                if (Intrinsics.areEqual(redPacket.getState().getInfo().LIZ, redPacketId)) {
                    redPacket.getState().getInfo().LJIJ = 2;
                    if (zBooleanValue) {
                        redPacket.getState().getInfo().LJIJI = true;
                    }
                }
            }
            redPacketRepository.LJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("error_code", String.valueOf(iIntValue));
        c1148680ft9.LIZ(PushMessageHelper.ERROR_MESSAGE, errMsg);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_redpacket_lynx_fallback", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("error_code", String.valueOf(iIntValue));
            linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, errMsg);
            RedPacketTraceMonitor.LIZ(RedPacketTraceMonitor.EventName.TTLIVE_LYNX_CARD_LOAD_ERROR.getEventName(), RedPacketTraceMonitor.Step.ON_FALL_BACK.getStep(), linkedHashMap);
            return (Boolean) ((Function2) aLambdaS980S0100000_43.l0).invoke(Integer.valueOf(iIntValue), errMsg);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP height = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(height, "height");
        Integer num = (Integer) height.LIZIZ();
        int iIntValue = ((Number) height.LIZ()).intValue();
        if (num == null || num.intValue() != iIntValue) {
            GroupComponentState groupComponentState = (GroupComponentState) aLambdaS980S0100000_43.l0;
            InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) groupComponentState.LJI.getValue(groupComponentState, GroupComponentState.LJIIIIZZ[6]);
            Object objLIZ = height.LIZ();
            select.getClass();
            C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        Object obj3;
        int i;
        int iIntValue;
        String uid = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(uid, "uid");
        ScreenLiveLinkWidget screenLiveLinkWidget = (ScreenLiveLinkWidget) aLambdaS980S0100000_43.l0;
        String str = "have_voice";
        if (zBooleanValue) {
            obj3 = "have_voice";
        } else {
            obj3 = "no_voice";
        }
        screenLiveLinkWidget.vh("livesdk_sound_icon_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("before_voice_status", obj3)));
        ScreenLiveLinkWidget screenLiveLinkWidget2 = (ScreenLiveLinkWidget) aLambdaS980S0100000_43.l0;
        InterfaceC21048517Ii interfaceC21048517Ii = screenLiveLinkWidget2.c;
        if (interfaceC21048517Ii != null) {
            if (zBooleanValue) {
                iIntValue = 0;
            } else {
                iIntValue = ((Number) screenLiveLinkWidget2.x.getValue()).intValue();
            }
            interfaceC21048517Ii.setRemoteAudioPlaybackVolume(uid, iIntValue);
        }
        if (zBooleanValue) {
            i = R.string.__res_0x7f1197a0;
        } else {
            i = R.string.__res_0x7f1197a1;
        }
        ToastUtil.centerToast(i);
        if (zBooleanValue) {
            ((ScreenLiveLinkWidget) aLambdaS980S0100000_43.l0).vh("livesdk_sound_close_toast_show", null);
        }
        ScreenLiveLinkWidget screenLiveLinkWidget3 = (ScreenLiveLinkWidget) aLambdaS980S0100000_43.l0;
        if (zBooleanValue) {
            str = "no_voice";
        }
        screenLiveLinkWidget3.vh("livesdk_sound_icon_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("now_voice_status", str)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        boolean z = true;
        if (Math.abs(fFloatValue2) > Math.abs(fFloatValue) && fFloatValue2 > 0.0f && !((AbstractC21109717cS) aLambdaS980S0100000_43.l0).LJIILIIL.invoke().booleanValue()) {
            ((AbstractC21109717cS) aLambdaS980S0100000_43.l0).LJIILJJIL(new StartScrollGiftRecycler(1));
        }
        if (fFloatValue2 <= 0.0f || !((AbstractC21109717cS) aLambdaS980S0100000_43.l0).LJIJJ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        GiftTopicVerticalPageItem giftTopicVerticalPageItem = (GiftTopicVerticalPageItem) aLambdaS980S0100000_43.l0;
                        return new C1652120sz9(viewGroup, giftTopicVerticalPageItem.LJIIJJI, giftTopicVerticalPageItem.LJIIIIZZ, false, 8);
                    }
                    GiftTopicVerticalPageItem giftTopicVerticalPageItem2 = (GiftTopicVerticalPageItem) aLambdaS980S0100000_43.l0;
                    return new C1651990syw(viewGroup, giftTopicVerticalPageItem2.LJIIJJI, giftTopicVerticalPageItem2.LJIIIIZZ);
                }
                GiftTopicVerticalPageItem giftTopicVerticalPageItem3 = (GiftTopicVerticalPageItem) aLambdaS980S0100000_43.l0;
                return new C1652040sz1(viewGroup, giftTopicVerticalPageItem3.LJIIJJI, giftTopicVerticalPageItem3.LJIIIIZZ);
            }
            return new C21110017cV(viewGroup);
        }
        GiftTopicVerticalPageItem giftTopicVerticalPageItem4 = (GiftTopicVerticalPageItem) aLambdaS980S0100000_43.l0;
        return new C21110117cW(giftTopicVerticalPageItem4.LJIILJJIL, viewGroup, new ALambdaS874S0100000_43(giftTopicVerticalPageItem4, 71));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        final ViewGroup viewGroup = (ViewGroup) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue != 5) {
                            if (iIntValue != 6) {
                                return new C1652120sz9(viewGroup, ((GiftVerticalPageItem) aLambdaS980S0100000_43.l0).LJIIIIZZ, 0, false, 12);
                            }
                            return new C21229817vp(viewGroup, ((GiftVerticalPageItem) aLambdaS980S0100000_43.l0).LJIIIIZZ);
                        }
                        return new BaseMVIListItem<ItemListData, GiftAction>(viewGroup) { // from class: X.17cU
                            public final TextView LJIIJJI;

                            @Override // com.bytedance.android.anya.BaseMVIView
                            public final void LJI() {
                                this.LJIIJJI.setText("去“发现”更多礼物");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIZ, new ACListenerS67S0100000_30(this, 54));
                            }

                            /* JADX WARN: Illegal instructions before constructor call */
                            /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
                            {
                                /*
                                    r3 = this;
                                    java.lang.String r0 = "parent"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                                    X.0sw4 r0 = X.C1650210sw4.LIZ
                                    r0.getClass()
                                    boolean r0 = X.C1650210sw4.LIZ()
                                    r2 = 2131573802(0x7f0d3c2a, float:1.8773354E38)
                                    if (r0 == 0) goto L36
                                    X.0svq r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService.j
                                    android.view.View r1 = X.C1650220sw5.LIZ(r2)
                                    if (r1 == 0) goto L36
                                L1b:
                                    com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData r0 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData
                                    r0.<init>()
                                    r3.<init>(r1, r0)
                                    android.view.View r1 = r3.LJIIIZ
                                    r0 = 2131398470(0x7f0a8f46, float:1.8417738E38)
                                    android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                                    java.lang.String r0 = "findViewById(...)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    android.widget.TextView r1 = (android.widget.TextView) r1
                                    r3.LJIIJJI = r1
                                    return
                                L36:
                                    android.content.Context r0 = r4.getContext()
                                    android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
                                    r0 = 0
                                    android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r2, r4, r0)
                                    java.lang.String r0 = "inflate(...)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    goto L1b
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C21109917cU.<init>(android.view.ViewGroup):void");
                            }

                            @Override // com.bytedance.android.anya.BaseMVIView
                            public final void LIZIZ(C21111217ch c21111217ch, MVIState state) {
                                Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
                                Intrinsics.checkNotNullParameter(state, "state");
                            }
                        };
                    }
                    return new C1651990syw(viewGroup, ((GiftVerticalPageItem) aLambdaS980S0100000_43.l0).LJIIIIZZ, -1);
                }
                return new C1652040sz1(viewGroup, ((GiftVerticalPageItem) aLambdaS980S0100000_43.l0).LJIIIIZZ);
            }
            return new C21110017cV(viewGroup);
        }
        GiftVerticalPageItem giftVerticalPageItem = (GiftVerticalPageItem) aLambdaS980S0100000_43.l0;
        return new C21110117cW(giftVerticalPageItem.LJIILJJIL, viewGroup, new ALambdaS874S0100000_43(giftVerticalPageItem, 72));
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((ViewGroup) obj, "<unused var>");
        if (iIntValue == 3) {
            View viewInflate = LayoutInflater.from(((GiftMVIGroupTopView) aLambdaS980S0100000_43.l0).LJII).inflate(R.layout.__res_0x7f0d3819, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new C21113117d0(viewInflate);
        }
        final View viewInflate2 = LayoutInflater.from(((GiftMVIGroupTopView) aLambdaS980S0100000_43.l0).LJII).inflate(R.layout.__res_0x7f0d381a, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new BaseMVIListItem<GiftGroupItem, GiftAction>(viewInflate2) { // from class: X.17e4
            public final View LJIIJJI;
            public final TextView LJIIL;
            public final TextView LJIILIIL;
            public final LiveGiftGroupComboViewNew LJIILJJIL;
            public boolean LJIILL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewInflate2, new GiftGroupItem());
                Intrinsics.checkNotNullParameter(viewInflate2, "inflateView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.jz7);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.jz__res_0x7f0a43ea);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LJIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j0b);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LJIILIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.jz8);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                this.LJIILJJIL = (LiveGiftGroupComboViewNew) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                new C20605315dI();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIZ, new ACListenerS43S0100000_6(this, 256));
            }

            @Override // com.bytedance.android.anya.BaseMVIView
            public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
                Vibrator vibrator;
                ConstraintLayout.LayoutParams layoutParams;
                int i;
                GiftGroupItem state = (GiftGroupItem) mVIState;
                Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
                Intrinsics.checkNotNullParameter(state, "state");
                InterfaceC21118517ds<GiftGroupItem, GiftGroupInfo> groupInfo = state.getGroupInfo();
                Object objLIZ = c21111217ch.LIZJ.LIZ(groupInfo);
                if (objLIZ != null) {
                    c21111217ch.LIZIZ.LIZ.invoke(groupInfo);
                    GiftGroupInfo giftGroupInfo = (GiftGroupInfo) objLIZ;
                    this.LJIIJJI.setVisibility(0);
                    this.LJIIL.setVisibility(0);
                    this.LJIIIZ.setAlpha(0.4f);
                    this.LJIIL.setText(this.LJIIIZ.getContext().getString(R.string.__res_0x7f11a16f, Integer.valueOf(giftGroupInfo.getGroupCount())));
                    boolean zLIZ = C1639930sfU.LIZ(giftGroupInfo.getGroupText());
                    this.LJIILL = zLIZ;
                    if (zLIZ) {
                        this.LJIILIIL.setVisibility(0);
                        this.LJIILIIL.setText(giftGroupInfo.getGroupText());
                    } else {
                        this.LJIILIIL.setVisibility(8);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.LJIIL.getLayoutParams();
                    if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.topToTop = 0;
                        if (this.LJIILL) {
                            i = -1;
                        } else {
                            i = 0;
                        }
                        layoutParams.bottomToBottom = i;
                    }
                }
                InterfaceC21118517ds<GiftGroupItem, Integer> comboCount = state.getComboCount();
                Object objLIZ2 = c21111217ch.LIZJ.LIZ(comboCount);
                if (objLIZ2 != null) {
                    c21111217ch.LIZIZ.LIZ.invoke(comboCount);
                    if (((Number) objLIZ2).intValue() == 0) {
                        LiveGiftGroupComboViewNew liveGiftGroupComboViewNew = this.LJIILJJIL;
                        liveGiftGroupComboViewNew.LIZ();
                        LottieAnimationView lottieAnimationView = liveGiftGroupComboViewNew.e;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.cancelAnimation();
                        }
                        GroupWaveAnimationView groupWaveAnimationView = liveGiftGroupComboViewNew.f;
                        if (groupWaveAnimationView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(groupWaveAnimationView);
                        }
                        liveGiftGroupComboViewNew.b = 0;
                        this.LJIILJJIL.setVisibility(8);
                        this.LJIIJJI.setVisibility(0);
                        this.LJIIL.setVisibility(0);
                        this.LJIIIZ.setAlpha(1.0f);
                        if (this.LJIILL) {
                            this.LJIILIIL.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    Object systemService = this.LJIIIZ.getContext().getSystemService("vibrator");
                    if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
                        vibrator.vibrate(50L);
                    }
                    this.LJIIJJI.setVisibility(8);
                    this.LJIIL.setVisibility(8);
                    this.LJIILJJIL.setVisibility(0);
                    this.LJIILIIL.setVisibility(8);
                    this.LJIIIZ.setAlpha(1.0f);
                    final int iLJIILL = LJIILL();
                    this.LJIILJJIL.LIZIZ(new Runnable() { // from class: X.17e6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LJIILJJIL(new OnGroupComboFinish(iLJIILL));
                        }
                    });
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((ViewGroup) obj, "<unused var>");
        if (iIntValue == 3) {
            View viewInflate = LayoutInflater.from(((GiftMVIGroupView) aLambdaS980S0100000_43.l0).LJII).inflate(R.layout.__res_0x7f0d3819, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new C21113217d1(viewInflate);
        }
        final View viewInflate2 = LayoutInflater.from(((GiftMVIGroupView) aLambdaS980S0100000_43.l0).LJII).inflate(R.layout.__res_0x7f0d381a, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new BaseMVIListItem<GiftGroupItem, GiftAction>(viewInflate2) { // from class: X.17e5
            public final View LJIIJJI;
            public final TextView LJIIL;
            public final TextView LJIILIIL;
            public final LiveGiftGroupComboViewNew LJIILJJIL;
            public boolean LJIILL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewInflate2, new GiftGroupItem());
                Intrinsics.checkNotNullParameter(viewInflate2, "inflateView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.jz7);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.jz__res_0x7f0a43ea);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LJIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j0b);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LJIILIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.jz8);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                this.LJIILJJIL = (LiveGiftGroupComboViewNew) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                new C20605315dI();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIZ, new ACListenerS43S0100000_6(this, 257));
            }

            @Override // com.bytedance.android.anya.BaseMVIView
            public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
                Vibrator vibrator;
                ConstraintLayout.LayoutParams layoutParams;
                int i;
                GiftGroupItem state = (GiftGroupItem) mVIState;
                Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
                Intrinsics.checkNotNullParameter(state, "state");
                InterfaceC21118517ds<GiftGroupItem, GiftGroupInfo> groupInfo = state.getGroupInfo();
                Object objLIZ = c21111217ch.LIZJ.LIZ(groupInfo);
                if (objLIZ != null) {
                    c21111217ch.LIZIZ.LIZ.invoke(groupInfo);
                    GiftGroupInfo giftGroupInfo = (GiftGroupInfo) objLIZ;
                    this.LJIIJJI.setVisibility(0);
                    this.LJIIL.setVisibility(0);
                    this.LJIIIZ.setAlpha(0.4f);
                    this.LJIIL.setText(this.LJIIIZ.getContext().getString(R.string.__res_0x7f11a16f, Integer.valueOf(giftGroupInfo.getGroupCount())));
                    boolean zLIZ = C1639930sfU.LIZ(giftGroupInfo.getGroupText());
                    this.LJIILL = zLIZ;
                    if (zLIZ) {
                        this.LJIILIIL.setVisibility(0);
                        this.LJIILIIL.setText(giftGroupInfo.getGroupText());
                    } else {
                        this.LJIILIIL.setVisibility(8);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.LJIIL.getLayoutParams();
                    if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.topToTop = 0;
                        if (this.LJIILL) {
                            i = -1;
                        } else {
                            i = 0;
                        }
                        layoutParams.bottomToBottom = i;
                    }
                }
                InterfaceC21118517ds<GiftGroupItem, Integer> comboCount = state.getComboCount();
                Object objLIZ2 = c21111217ch.LIZJ.LIZ(comboCount);
                if (objLIZ2 != null) {
                    c21111217ch.LIZIZ.LIZ.invoke(comboCount);
                    if (((Number) objLIZ2).intValue() == 0) {
                        LiveGiftGroupComboViewNew liveGiftGroupComboViewNew = this.LJIILJJIL;
                        liveGiftGroupComboViewNew.LIZ();
                        LottieAnimationView lottieAnimationView = liveGiftGroupComboViewNew.e;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.cancelAnimation();
                        }
                        GroupWaveAnimationView groupWaveAnimationView = liveGiftGroupComboViewNew.f;
                        if (groupWaveAnimationView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(groupWaveAnimationView);
                        }
                        liveGiftGroupComboViewNew.b = 0;
                        this.LJIILJJIL.setVisibility(8);
                        this.LJIIJJI.setVisibility(0);
                        this.LJIIL.setVisibility(0);
                        this.LJIIIZ.setAlpha(1.0f);
                        if (this.LJIILL) {
                            this.LJIILIIL.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    Object systemService = this.LJIIIZ.getContext().getSystemService("vibrator");
                    if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
                        vibrator.vibrate(50L);
                    }
                    this.LJIIJJI.setVisibility(8);
                    this.LJIIL.setVisibility(8);
                    this.LJIILJJIL.setVisibility(0);
                    this.LJIILIIL.setVisibility(8);
                    this.LJIIIZ.setAlpha(1.0f);
                    final int iLJIILL = LJIILL();
                    this.LJIILJJIL.LIZIZ(new Runnable() { // from class: X.17e7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LJIILJJIL(new OnGiftGroupComboFinish(iLJIILL));
                        }
                    });
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP height = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(height, "height");
        Integer num = (Integer) height.LIZIZ();
        int iIntValue = ((Number) height.LIZ()).intValue();
        if (num == null || num.intValue() != iIntValue) {
            DraggableComponentState draggableComponentState = (DraggableComponentState) aLambdaS980S0100000_43.l0;
            InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) draggableComponentState.LJFF.getValue(draggableComponentState, DraggableComponentState.LJII[5]);
            Object objLIZ = height.LIZ();
            select.getClass();
            C1651970syu.LJIIIZ(interfaceC21118517ds, objLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        C1474710oN0 c1474710oN0;
        C391201Xf c391201Xf;
        GetCounterInfoResponse getCounterInfoResponse = (GetCounterInfoResponse) obj;
        Throwable th = (Throwable) obj2;
        if (th != null) {
            InterfaceC1477370oRI interfaceC1477370oRI = (InterfaceC1477370oRI) aLambdaS980S0100000_43.l0;
            int iLIZ = C21236917wy.LIZ(th);
            String strLIZ = C284160AyB.LIZ(th);
            if (strLIZ == null && (strLIZ = th.getMessage()) == null) {
                strLIZ = "";
            }
            interfaceC1477370oRI.onFailed(iLIZ, strLIZ);
        } else {
            CounterInfo counterInfo = getCounterInfoResponse.getCounterInfo();
            InterfaceC1477370oRI interfaceC1477370oRI2 = (InterfaceC1477370oRI) aLambdaS980S0100000_43.l0;
            if (counterInfo != null) {
                String strValueOf = String.valueOf(counterInfo.getCounterId());
                long updateTime = counterInfo.getUpdateTime();
                long startTime = counterInfo.getStartTime();
                long expectFinishTime = counterInfo.getExpectFinishTime();
                long actualFinishTime = counterInfo.getActualFinishTime();
                CounterRule rule = counterInfo.getRule();
                if (rule != null) {
                    c391201Xf = C21087417Xh.LIZ(rule);
                } else {
                    c391201Xf = new C391201Xf(0, "", "", CollectionsKt__CollectionsKt.emptyList());
                }
                List<CounterContributor> topContributors = counterInfo.getTopContributors();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(topContributors, 10));
                for (CounterContributor counterContributor : topContributors) {
                    arrayList.add(new C2522309nm(counterContributor.getName(), counterContributor.getAvatar(), counterContributor.getPoints()));
                }
                List<CounterPlayer> players = counterInfo.getPlayers();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(players, 10));
                for (CounterPlayer counterPlayer : players) {
                    arrayList2.add(new C944240aZP(0, String.valueOf(counterPlayer.getRoomId()), counterPlayer.getPoints(), false));
                }
                c1474710oN0 = new C1474710oN0(strValueOf, updateTime, startTime, expectFinishTime, actualFinishTime, c391201Xf, arrayList, arrayList2);
            } else {
                c1474710oN0 = null;
            }
            interfaceC1477370oRI2.LIZ(c1474710oN0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        int i;
        Object next;
        Object obj3;
        Object obj4;
        IRoom room;
        IRoom room2;
        List saleList = (List) obj;
        List poolList = (List) obj2;
        Intrinsics.checkNotNullParameter(saleList, "saleList");
        Intrinsics.checkNotNullParameter(poolList, "poolList");
        UgcGiftDialogViewModel ugcGiftDialogViewModel = (UgcGiftDialogViewModel) aLambdaS980S0100000_43.l0;
        Iterator it = saleList.iterator();
        while (true) {
            i = 0;
            if (it.hasNext()) {
                next = it.next();
                long j = ((C21232417wF) next).LIZ;
                Long locationGiftId = ugcGiftDialogViewModel.a.getLocationGiftId();
                if (locationGiftId != null && j == locationGiftId.longValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C21232417wF c21232417wF = (C21232417wF) next;
        if (c21232417wF != null) {
            c21232417wF.LJFF = true;
        }
        UgcGiftDialogViewModel ugcGiftDialogViewModel2 = (UgcGiftDialogViewModel) aLambdaS980S0100000_43.l0;
        ugcGiftDialogViewModel2.b.LIZJ(new C21231917wA(ugcGiftDialogViewModel2.LIZJ().LIZ, ((UgcGiftDialogViewModel) aLambdaS980S0100000_43.l0).LIZJ().LIZIZ, ((UgcGiftDialogViewModel) aLambdaS980S0100000_43.l0).LIZJ().LIZJ, ((UgcGiftDialogViewModel) aLambdaS980S0100000_43.l0).LIZJ().LIZLLL));
        C1641710siM c1641710siM = C1641710siM.LIZ;
        int size = saleList.size();
        int sourceFrom = ((UgcGiftDialogViewModel) aLambdaS980S0100000_43.l0).a.getSourceFrom();
        String request_page = ((UgcGiftDialogViewModel) aLambdaS980S0100000_43.l0).a.getClickFrom();
        c1641710siM.getClass();
        Intrinsics.checkNotNullParameter(request_page, "request_page");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (sourceFrom == 1) {
            obj3 = "live_take_page";
        } else {
            obj3 = "live";
        }
        linkedHashMap.put("event_page", obj3);
        linkedHashMap.put("gift_cnt", String.valueOf(size));
        linkedHashMap.put("request_page", request_page);
        InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
        if (interfaceC1642330sjMLJIIIZ != null && (room2 = interfaceC1642330sjMLJIIIZ.k6()) != null) {
            linkedHashMap.put("anchor_id", room2.getAnchorId());
            linkedHashMap.put("room_id", String.valueOf(room2.getRoomId()));
            C1641710siM.LIZJ("livesdk_interactive_gift_panel_show", linkedHashMap);
        } else {
            linkedHashMap.put("live_type", "video_live");
            linkedHashMap.put("anchor_id", ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
            C1641710siM.LIZLLL("livesdk_interactive_gift_panel_show", linkedHashMap);
        }
        UgcGiftDialogViewModel ugcGiftDialogViewModel3 = (UgcGiftDialogViewModel) aLambdaS980S0100000_43.l0;
        for (Object obj5 : saleList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1641710siM c1641710siM2 = C1641710siM.LIZ;
            int sourceFrom2 = ugcGiftDialogViewModel3.a.getSourceFrom();
            String request_page2 = ugcGiftDialogViewModel3.a.getClickFrom();
            long j2 = ((C21232417wF) obj5).LIZ;
            c1641710siM2.getClass();
            Intrinsics.checkNotNullParameter(request_page2, "request_page");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int i3 = (i / 4) + 1;
            int i4 = (i % 4) + 1;
            if (sourceFrom2 == 1) {
                obj4 = "live_take_page";
            } else {
                obj4 = "live";
            }
            linkedHashMap2.put("event_page", obj4);
            linkedHashMap2.put("request_page", request_page2);
            linkedHashMap2.put("gift_id", String.valueOf(j2));
            linkedHashMap2.put("row_location", String.valueOf(i3));
            linkedHashMap2.put("column_location", String.valueOf(i4));
            InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ2 = GiftUtilsKt.LJIIIZ();
            if (interfaceC1642330sjMLJIIIZ2 != null && (room = interfaceC1642330sjMLJIIIZ2.k6()) != null) {
                linkedHashMap2.put("anchor_id", room.getAnchorId());
                linkedHashMap2.put("room_id", String.valueOf(room.getRoomId()));
                C1641710siM.LIZJ("livesdk_interactive_gift_panel_gift_show", linkedHashMap2);
            } else {
                linkedHashMap2.put("live_type", "video_live");
                linkedHashMap2.put("anchor_id", ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
                C1641710siM.LIZLLL("livesdk_interactive_gift_panel_gift_show", linkedHashMap2);
            }
            i = i2;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS980S0100000_43 aLambdaS980S0100000_43, Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        String str;
        IRoom room;
        IRoom room2;
        List saleList = (List) obj;
        List poolList = (List) obj2;
        Intrinsics.checkNotNullParameter(saleList, "saleList");
        Intrinsics.checkNotNullParameter(poolList, "poolList");
        UgcGiftPoolViewModel ugcGiftPoolViewModel = (UgcGiftPoolViewModel) aLambdaS980S0100000_43.l0;
        ugcGiftPoolViewModel.b.LIZJ(new C21231917wA(ugcGiftPoolViewModel.LIZIZ().LIZ, ((UgcGiftPoolViewModel) aLambdaS980S0100000_43.l0).LIZIZ().LIZIZ, ((UgcGiftPoolViewModel) aLambdaS980S0100000_43.l0).LIZIZ().LIZJ, ((UgcGiftPoolViewModel) aLambdaS980S0100000_43.l0).LIZIZ().LIZLLL));
        C1641710siM c1641710siM = C1641710siM.LIZ;
        int size = poolList.size();
        int sourceFrom = ((UgcGiftPoolViewModel) aLambdaS980S0100000_43.l0).a.getSourceFrom();
        String request_page = ((UgcGiftPoolViewModel) aLambdaS980S0100000_43.l0).a.getClickFrom();
        c1641710siM.getClass();
        Intrinsics.checkNotNullParameter(request_page, "request_page");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (sourceFrom == 1) {
            obj3 = "live_take_page";
        } else {
            obj3 = "live";
        }
        linkedHashMap.put("event_page", obj3);
        linkedHashMap.put("gift_cnt", String.valueOf(size));
        linkedHashMap.put("request_page", request_page);
        InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
        if (interfaceC1642330sjMLJIIIZ != null && (room2 = interfaceC1642330sjMLJIIIZ.k6()) != null) {
            linkedHashMap.put("anchor_id", room2.getAnchorId());
            linkedHashMap.put("room_id", String.valueOf(room2.getRoomId()));
            C1641710siM.LIZJ("livesdk_interactive_gift_panel_gift_library_show", linkedHashMap);
        } else {
            linkedHashMap.put("live_type", "video_live");
            linkedHashMap.put("anchor_id", ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
            C1641710siM.LIZLLL("livesdk_interactive_gift_panel_gift_library_show", linkedHashMap);
        }
        UgcGiftPoolViewModel ugcGiftPoolViewModel2 = (UgcGiftPoolViewModel) aLambdaS980S0100000_43.l0;
        int i = 0;
        for (Object obj5 : poolList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C21232417wF c21232417wF = (C21232417wF) obj5;
            C1641710siM c1641710siM2 = C1641710siM.LIZ;
            int sourceFrom2 = ugcGiftPoolViewModel2.a.getSourceFrom();
            String request_page2 = ugcGiftPoolViewModel2.a.getClickFrom();
            long j = c21232417wF.LIZ;
            boolean z = c21232417wF.LJFF;
            c1641710siM2.getClass();
            Intrinsics.checkNotNullParameter(request_page2, "request_page");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int i3 = (i / 4) + 1;
            int i4 = (i % 4) + 1;
            if (sourceFrom2 == 1) {
                obj4 = "live_take_page";
            } else {
                obj4 = "live";
            }
            linkedHashMap2.put("event_page", obj4);
            linkedHashMap2.put("request_page", request_page2);
            linkedHashMap2.put("gift_id", String.valueOf(j));
            linkedHashMap2.put("row_location", String.valueOf(i3));
            linkedHashMap2.put("column_location", String.valueOf(i4));
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap2.put("is_selected", str);
            InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ2 = GiftUtilsKt.LJIIIZ();
            if (interfaceC1642330sjMLJIIIZ2 != null && (room = interfaceC1642330sjMLJIIIZ2.k6()) != null) {
                linkedHashMap2.put("anchor_id", room.getAnchorId());
                linkedHashMap2.put("room_id", String.valueOf(room.getRoomId()));
                C1641710siM.LIZJ("livesdk_interactive_gift_panel_gift_library_gift_show", linkedHashMap2);
            } else {
                linkedHashMap2.put("live_type", "video_live");
                linkedHashMap2.put("anchor_id", ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
                C1641710siM.LIZLLL("livesdk_interactive_gift_panel_gift_library_gift_show", linkedHashMap2);
            }
            i = i2;
        }
        return Unit.INSTANCE;
    }
}
