package kotlin.jvm.internal;

import X.AbstractC1587520rIx;
import X.AbstractC1648540stN;
import X.AbstractC1648580stR;
import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21117617dj;
import X.AnonymousClass0701;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C1608130rqC;
import X.C1608230rqM;
import X.C1611370rvQ;
import X.C1615520s27;
import X.C1617550s5O;
import X.C1617590s5S;
import X.C1620930sAq;
import X.C1620950sAs;
import X.C1621550sBq;
import X.C1641980sin;
import X.C1642500sjd;
import X.C1642580sjl;
import X.C1642590sjm;
import X.C1642610sjo;
import X.C1642640sjr;
import X.C1643760slf;
import X.C1643770slg;
import X.C1644680sn9;
import X.C1645650soi;
import X.C1646000spH;
import X.C1646110spS;
import X.C1646440spz;
import X.C1646760sqV;
import X.C1648290ssy;
import X.C1648300ssz;
import X.C1648350st4;
import X.C1648360st5;
import X.C1648520stL;
import X.C1648550stO;
import X.C1648560stP;
import X.C1648590stS;
import X.C1648630stW;
import X.C1648660stZ;
import X.C1649140suL;
import X.C1649160suN;
import X.C1649170suO;
import X.C1650530swa;
import X.C1651860syj;
import X.C1651970syu;
import X.C1652290szQ;
import X.C1652300szR;
import X.C1652550szq;
import X.C20924216nd;
import X.C20936016pX;
import X.C21109417cP;
import X.C21120317eA;
import X.C21248617yr;
import X.C268590AXu;
import X.C658270Pl8;
import X.C966140b8j;
import X.C968120bBv;
import X.InterfaceC1486810ogW;
import X.InterfaceC1642330sjM;
import X.InterfaceC1645700son;
import X.InterfaceC18484075r;
import X.InterfaceC20867216eR;
import X.InterfaceC21102317bG;
import X.InterfaceC21118117do;
import X.InterfaceC21118417dr;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.arch.data.TbDataFromType;
import com.bytedance.android.livesdk.arch.data.TbRoomDataPsContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.gift.model.BuffLockInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftPanelTopBar;
import com.bytedance.android.livesdk.gift.model.IGiftSceneConfig;
import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftBuffCardHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClearGiftSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDetailViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftMVICarnivalViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftRechargeViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopActivityState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBannerContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBuffContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopCarouselViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopCollectionViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopContractKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopDIYContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopGroupContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopicState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PagerListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowAISceneLabel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIDetailViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITabViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopicViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GIftMVIActivityViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBannerViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBuffCardContainerViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICarnivalTopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICarouselViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICollectionViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIDIYCardContainerViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIGroupCardViewModel;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayDataStore;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.TrayActionType;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.TrayStatus;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.helper.GiftReceiverStateHelperKt;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.waitbuffer.MultiActionAndPriorityMessageBuffer;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.CompositeImagePreviewDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepicker.LikeEggImagePickerDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.LikeEggManager;
import com.bytedance.android.livesdk.message.model.GiftTouchAction;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public class ALambdaS608S0200000_32 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(C268590AXu c268590AXu, LikeEggManager likeEggManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = c268590AXu;
        this.l1 = likeEggManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(C1615520s27 c1615520s27, LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1615520s27;
        this.l1 = liveInteractiveAnnieXHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS608S0200000_32(InterfaceC1642330sjM interfaceC1642330sjM, InterfaceC1642330sjM interfaceC1642330sjM2, StateMachine.GraphBuilder<AbstractC1648540stN, GiftStateMachineConfig.Event, AbstractC1648580stR>.StateDefinitionBuilder<C1648590stS> stateDefinitionBuilder) {
        super(2);
        this.$t = stateDefinitionBuilder;
        this.l0 = interfaceC1642330sjM;
        this.l1 = interfaceC1642330sjM2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(C1651970syu c1651970syu, GiftSearchViewState giftSearchViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1651970syu;
        this.l0 = giftSearchViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS608S0200000_32(TbRoomDataPsContext tbRoomDataPsContext, TbRoomDataPsContext tbRoomDataPsContext2, ObservableEmitter<TbRoomDataPsContext> observableEmitter) {
        super(2);
        this.$t = observableEmitter;
        this.l0 = tbRoomDataPsContext;
        this.l1 = tbRoomDataPsContext2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(BottomToolbarViewModel bottomToolbarViewModel, Room room, int i) {
        super(2);
        this.$t = i;
        this.l1 = bottomToolbarViewModel;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftDetailViewState giftDetailViewState, GiftMVIDetailViewModel giftMVIDetailViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftDetailViewState;
        this.l1 = giftMVIDetailViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVICarnivalViewState giftMVICarnivalViewState, GiftMVICarnivalTopViewModel giftMVICarnivalTopViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVICarnivalViewState;
        this.l1 = giftMVICarnivalTopViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftTopViewState giftTopViewState, GiftMVITopViewModel giftMVITopViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftTopViewState;
        this.l1 = giftMVITopViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftTopicState giftTopicState, GiftMVITopicViewModel giftMVITopicViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftTopicState;
        this.l1 = giftMVITopicViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftVerticalState giftVerticalState, GiftMVIVerticalListViewModel giftMVIVerticalListViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftVerticalState;
        this.l1 = giftMVIVerticalListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVISearchViewModel giftMVISearchViewModel, GiftSearchViewState giftSearchViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVISearchViewModel;
        this.l0 = giftSearchViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVITopViewModel giftMVITopViewModel, GiftTopViewState giftTopViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVITopViewModel;
        this.l0 = giftTopViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVIVerticalListViewModel giftMVIVerticalListViewModel, GiftVerticalState giftVerticalState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVIVerticalListViewModel;
        this.l0 = giftVerticalState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVIBannerViewModel giftMVIBannerViewModel, GiftTopBannerContainerViewState giftTopBannerContainerViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVIBannerViewModel;
        this.l0 = giftTopBannerContainerViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVICarouselViewModel giftMVICarouselViewModel, GiftTopCarouselViewState giftTopCarouselViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVICarouselViewModel;
        this.l0 = giftTopCarouselViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVICollectionViewModel giftMVICollectionViewModel, GiftTopCollectionViewState giftTopCollectionViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVICollectionViewModel;
        this.l0 = giftTopCollectionViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVIDIYCardContainerViewModel giftMVIDIYCardContainerViewModel, GiftTopDIYContainerViewState giftTopDIYContainerViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVIDIYCardContainerViewModel;
        this.l0 = giftTopDIYContainerViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVIGroupCardViewModel giftMVIGroupCardViewModel, GiftTopGroupContainerViewState giftTopGroupContainerViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVIGroupCardViewModel;
        this.l0 = giftTopGroupContainerViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS608S0200000_32(MultiActionAndPriorityMessageBuffer multiActionAndPriorityMessageBuffer, MultiActionAndPriorityMessageBuffer multiActionAndPriorityMessageBuffer2, AbstractC1587520rIx<?> abstractC1587520rIx) {
        super(2);
        this.$t = abstractC1587520rIx;
        this.l1 = multiActionAndPriorityMessageBuffer;
        this.l0 = multiActionAndPriorityMessageBuffer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(RoomAuthStatus roomAuthStatus, DataCenter dataCenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = roomAuthStatus;
        this.l1 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS608S0200000_32(Pair pair, Pair<String, ? extends List<C1643760slf>> pair2, ReceiverType receiverType) {
        super(2);
        this.$t = receiverType;
        this.l0 = pair;
        this.l1 = pair2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(Ref.BooleanRef booleanRef, C1620930sAq c1620930sAq, int i) {
        super(2);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = c1620930sAq;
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
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVIRechargeViewModel giftMVIRechargeViewModel, GiftRechargeViewState giftRechargeViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVIRechargeViewModel;
        this.l0 = giftRechargeViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GIftMVIActivityViewModel gIftMVIActivityViewModel, GiftTopActivityState giftTopActivityState, int i) {
        super(2);
        this.$t = i;
        this.l1 = gIftMVIActivityViewModel;
        this.l0 = giftTopActivityState;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((RoomAuthStatus) aLambdaS608S0200000_32.l0).commonCard = iIntValue;
        DataCenter dataCenter = (DataCenter) aLambdaS608S0200000_32.l1;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("common_card_status_changed", Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1648590stS on = (C1648590stS) obj;
        C1649170suO it = (C1649170suO) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1, on);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1648590stS on = (C1648590stS) obj;
        C1649140suL it = (C1649140suL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1, on);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((RoomAuthStatus) aLambdaS608S0200000_32.l0).highlightAreaContainer = iIntValue;
        DataCenter dataCenter = (DataCenter) aLambdaS608S0200000_32.l1;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_highlight_common_comp_roomauth_change", Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1648360st5 on = (C1648360st5) obj;
        C1649170suO it = (C1649170suO) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1, on);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1648360st5 on = (C1648360st5) obj;
        C1649140suL it = (C1649140suL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1, on);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1617590s5S) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((ViewGroup) obj2, "<unused var>");
        ((C1617550s5O) aLambdaS608S0200000_32.l1).LIZIZ(((C1617590s5S) aLambdaS608S0200000_32.l0).a);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS608S0200000_32(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, StateMachine.GraphBuilder<AbstractC1648540stN, GiftStateMachineConfig.Event, AbstractC1648580stR>.StateDefinitionBuilder<C1648590stS> stateDefinitionBuilder2, InterfaceC1642330sjM interfaceC1642330sjM) {
        super(2);
        this.$t = interfaceC1642330sjM;
        this.l1 = stateDefinitionBuilder;
        this.l0 = stateDefinitionBuilder2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        LivePushInfo.Env env = (LivePushInfo.Env) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(env, "env");
        if (((Ref.BooleanRef) aLambdaS608S0200000_32.l0).element) {
            ToastUtil.centerToast("已取消切换");
        } else {
            ExpOptLog.LIZ.LIZ("push：自动切换到普通流畅看播");
            C1620950sAs.LIZJ(true);
            ((ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class)).handleResult(new C1621550sBq((C1620930sAq) aLambdaS608S0200000_32.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        GiftMVITabViewModel giftMVITabViewModel = (GiftMVITabViewModel) aLambdaS608S0200000_32.l1;
        GiftTabViewState giftTabViewState = (GiftTabViewState) aLambdaS608S0200000_32.l0;
        int iIntValue = ((Number) data.LIZ()).intValue();
        giftMVITabViewModel.getClass();
        InterfaceC21118517ds<GiftTabViewState, Integer> marginEdgeWidth = giftTabViewState.getMarginEdgeWidth();
        Integer numValueOf = Integer.valueOf(iIntValue);
        select.getClass();
        C1651970syu.LJIIIZ(marginEdgeWidth, numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        LivePushInfo.Env env = (LivePushInfo.Env) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(env, "env");
        if (((Ref.BooleanRef) aLambdaS608S0200000_32.l0).element) {
            ToastUtil.centerToast("已取消切换");
        } else {
            C1620950sAs.LIZJ(true);
            C1620950sAs.LIZ(true);
            ExpOptLog.LIZ.LIZ("push：自动切换到极致流畅看播");
            ((ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class)).handleResult(new C1621550sBq((C1620930sAq) aLambdaS608S0200000_32.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu<GiftTopViewState> select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((GiftMVITopViewModel) aLambdaS608S0200000_32.l1).M.LJIIJJI() && it.LIZJ) {
            GiftMVITopViewModel giftMVITopViewModel = (GiftMVITopViewModel) aLambdaS608S0200000_32.l1;
            giftMVITopViewModel.LJJIL(select, giftMVITopViewModel.f6500X, (GiftTopViewState) aLambdaS608S0200000_32.l0, giftMVITopViewModel.f6501Y, false, UpdateTopViewSource.OTHERS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu<GiftVerticalState> select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).LJLJI(select, (GiftVerticalState) aLambdaS608S0200000_32.l0, ((C968120bBv) data.LIZ()).LIZIZ, ((C968120bBv) data.LIZ()).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu<GiftTopActivityState> select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1646760sqV.LIZJ()) {
            ((GIftMVIActivityViewModel) aLambdaS608S0200000_32.l1).z = (Pair) it.LIZ();
            GIftMVIActivityViewModel gIftMVIActivityViewModel = (GIftMVIActivityViewModel) aLambdaS608S0200000_32.l1;
            gIftMVIActivityViewModel.LJJIJIL(select, gIftMVIActivityViewModel.y, (GiftTopActivityState) aLambdaS608S0200000_32.l0, (Pair) it.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        GiftMVIBannerViewModel giftMVIBannerViewModel = (GiftMVIBannerViewModel) aLambdaS608S0200000_32.l1;
        GiftTopBannerContainerViewState giftTopBannerContainerViewState = (GiftTopBannerContainerViewState) aLambdaS608S0200000_32.l0;
        IGift iGiftLJIIJ = giftMVIBannerViewModel.u.LJIIJ();
        ((GiftMVIBannerViewModel) aLambdaS608S0200000_32.l1).u.LJIILIIL();
        giftMVIBannerViewModel.LJJIJIL(select, giftTopBannerContainerViewState, iGiftLJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu<GiftTopBuffContainerViewState> select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        GiftMVIBuffCardContainerViewModel giftMVIBuffCardContainerViewModel = (GiftMVIBuffCardContainerViewModel) aLambdaS608S0200000_32.l1;
        giftMVIBuffCardContainerViewModel.LJJIJIL(select, (GiftTopBuffContainerViewState) aLambdaS608S0200000_32.l0, giftMVIBuffCardContainerViewModel.v.LJIIJ(), ((GiftMVIBuffCardContainerViewModel) aLambdaS608S0200000_32.l1).v.LJIILIIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP giftPanelTopBarMessage = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(giftPanelTopBarMessage, "giftPanelTopBarMessage");
        IGiftPanelTopBar iGiftPanelTopBar = (IGiftPanelTopBar) giftPanelTopBarMessage.LIZ();
        if (iGiftPanelTopBar.getTopBarAction() == GiftTouchAction.Display.getValue()) {
            InterfaceC21118517ds<GiftMVICarnivalViewState, Map<String, Object>> lynxParams = ((GiftMVICarnivalViewState) aLambdaS608S0200000_32.l0).getLynxParams();
            Map<String, Object> mapLJJIJIL = ((GiftMVICarnivalTopViewModel) aLambdaS608S0200000_32.l1).LJJIJIL(iGiftPanelTopBar.getExtra(), null);
            select.getClass();
            C1651970syu.LJIIIZ(lynxParams, mapLJJIJIL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP receiver = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        if (!Intrinsics.areEqual(receiver.LIZIZ(), receiver.LIZ())) {
            InterfaceC21118517ds<GiftMVICarnivalViewState, Map<String, Object>> lynxParams = ((GiftMVICarnivalViewState) aLambdaS608S0200000_32.l0).getLynxParams();
            Map<String, Object> mapLJJIJIL = ((GiftMVICarnivalTopViewModel) aLambdaS608S0200000_32.l1).LJJIJIL(null, "");
            select.getClass();
            C1651970syu.LJIIIZ(lynxParams, mapLJJIJIL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        GiftMVICarouselViewModel giftMVICarouselViewModel = (GiftMVICarouselViewModel) aLambdaS608S0200000_32.l1;
        GiftTopCarouselViewState giftTopCarouselViewState = (GiftTopCarouselViewState) aLambdaS608S0200000_32.l0;
        IGift iGiftLJIIJ = giftMVICarouselViewModel.u.LJIIJ();
        ((GiftMVICarouselViewModel) aLambdaS608S0200000_32.l1).u.LJIILIIL();
        giftMVICarouselViewModel.LJJIJIL(select, giftTopCarouselViewState, iGiftLJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        GiftMVICollectionViewModel giftMVICollectionViewModel = (GiftMVICollectionViewModel) aLambdaS608S0200000_32.l1;
        GiftTopCollectionViewState giftTopCollectionViewState = (GiftTopCollectionViewState) aLambdaS608S0200000_32.l0;
        IGift iGiftLJIIJ = giftMVICollectionViewModel.u.LJIIJ();
        ((GiftMVICollectionViewModel) aLambdaS608S0200000_32.l1).u.LJIILIIL();
        giftMVICollectionViewModel.LJJIJIL(select, giftTopCollectionViewState, iGiftLJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        GiftMVIDIYCardContainerViewModel giftMVIDIYCardContainerViewModel = (GiftMVIDIYCardContainerViewModel) aLambdaS608S0200000_32.l1;
        GiftTopDIYContainerViewState giftTopDIYContainerViewState = (GiftTopDIYContainerViewState) aLambdaS608S0200000_32.l0;
        IGift iGiftLJIIJ = giftMVIDIYCardContainerViewModel.v.LJIIJ();
        ((GiftMVIDIYCardContainerViewModel) aLambdaS608S0200000_32.l1).v.LJIILIIL();
        giftMVIDIYCardContainerViewModel.LJJIJIL(select, giftTopDIYContainerViewState, iGiftLJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        GiftMVIGroupCardViewModel giftMVIGroupCardViewModel = (GiftMVIGroupCardViewModel) aLambdaS608S0200000_32.l1;
        GiftTopGroupContainerViewState giftTopGroupContainerViewState = (GiftTopGroupContainerViewState) aLambdaS608S0200000_32.l0;
        IGift iGiftLJIIJ = giftMVIGroupCardViewModel.u.LJIIJ();
        ((GiftMVIGroupCardViewModel) aLambdaS608S0200000_32.l1).u.LJIILIIL();
        GiftMVIGroupCardViewModel.LJJIJIL(select, giftTopGroupContainerViewState, iGiftLJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IBaseUser owner;
        IRoom iRoomK6;
        C1648590stS on = (C1648590stS) obj;
        C1644680sn9 it = (C1644680sn9) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
        if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
            owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        }
        C1648590stS c1648590stS = new C1648590stS(owner);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648590stS, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1648590stS on = (C1648590stS) obj;
        C1649160suN it = (C1649160suN) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        Intrinsics.checkNotNullParameter(null, "user");
        C1648520stL.LIZ(8);
        if (!GiftUtilsKt.LJIJJLI()) {
            if (C1641980sin.LJIIJJI(null)) {
                C1646110spS c1646110spS = ReceiverType.Companion;
                throw null;
            }
            GiftReceiverStateHelperKt.LIZIZ(4);
            GiftReceiverStateHelperKt.LIZIZ(2);
            GiftReceiverStateHelperKt.LIZIZ(1024);
            C1646110spS c1646110spS2 = ReceiverType.Companion;
            throw null;
        }
        C1646110spS c1646110spS3 = ReceiverType.Companion;
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IRoom iRoomK6;
        C1648550stO on = (C1648550stO) obj;
        C1649160suN it = (C1649160suN) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            Long.valueOf(iRoomK6.getRoomId()).toString();
        }
        it.getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IBaseUser owner;
        IRoom iRoomK6;
        C1648360st5 on = (C1648360st5) obj;
        C1644680sn9 it = (C1644680sn9) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
        if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
            owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        }
        C1648360st5 c1648360st5 = new C1648360st5(owner);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648360st5, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1648360st5 on = (C1648360st5) obj;
        C1649160suN it = (C1649160suN) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        Intrinsics.checkNotNullParameter(null, "user");
        C1648290ssy.LIZ(8);
        if (!GiftUtilsKt.LJIJJLI()) {
            if (C1641980sin.LJIIJJI(null)) {
                C1646110spS c1646110spS = ReceiverType.Companion;
                throw null;
            }
            com.bytedance.android.livesdk.gift.vs.panel.statemachine.helper.GiftReceiverStateHelperKt.LIZIZ(4);
            com.bytedance.android.livesdk.gift.vs.panel.statemachine.helper.GiftReceiverStateHelperKt.LIZIZ(2);
            com.bytedance.android.livesdk.gift.vs.panel.statemachine.helper.GiftReceiverStateHelperKt.LIZIZ(1024);
            C1646110spS c1646110spS2 = ReceiverType.Companion;
            throw null;
        }
        C1646110spS c1646110spS3 = ReceiverType.Companion;
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IRoom iRoomK6;
        C1648350st4 on = (C1648350st4) obj;
        C1649160suN it = (C1649160suN) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            Long.valueOf(iRoomK6.getRoomId()).toString();
        }
        it.getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        AbstractC1587520rIx<?> add = (AbstractC1587520rIx) obj;
        List<AbstractC1587520rIx<?>> list = (List) obj2;
        Intrinsics.checkNotNullParameter(add, "add");
        ((MultiActionAndPriorityMessageBuffer) aLambdaS608S0200000_32.l1).LJIILL(add);
        AbstractC1587520rIx message = (AbstractC1587520rIx) aLambdaS608S0200000_32.l0;
        PSMessageAction queueAction = PSMessageAction.SYSTEM;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(queueAction, "queueAction");
        if (list != null) {
            MultiActionAndPriorityMessageBuffer multiActionAndPriorityMessageBuffer = (MultiActionAndPriorityMessageBuffer) aLambdaS608S0200000_32.l1;
            for (AbstractC1587520rIx<?> message2 : list) {
                Intrinsics.checkNotNullParameter(message2, "message");
                multiActionAndPriorityMessageBuffer.LJIILLIIL(message2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        boolean z;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC21118517ds<GiftDetailViewState, Boolean> needShowTopDetail = ((GiftDetailViewState) aLambdaS608S0200000_32.l0).getNeedShowTopDetail();
        if (((Boolean) it.LIZ()).booleanValue() && ((GiftMVIDetailViewModel) aLambdaS608S0200000_32.l1).u.f) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        select.getClass();
        C1651970syu.LJIIIZ(needShowTopDetail, boolValueOf);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVIBuffCardContainerViewModel giftMVIBuffCardContainerViewModel, GiftTopBuffContainerViewState giftTopBuffContainerViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVIBuffCardContainerViewModel;
        this.l0 = giftTopBuffContainerViewState;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        LivePushInfo.Env env = (LivePushInfo.Env) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(env, "env");
        if (!PlatformExpUtils.LIZLLL) {
            if (((Ref.BooleanRef) aLambdaS608S0200000_32.l0).element) {
                ToastUtil.centerToast("已取消切换");
            } else {
                ExpOptLog.LIZ.LIZ("push：自动切换到极致流畅看播");
                C1620950sAs.LIZJ(true);
                C1620950sAs.LIZ(true);
                ((ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class)).handleResult(new C1621550sBq((C1620930sAq) aLambdaS608S0200000_32.l1));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        ItemListData itemListData = (ItemListData) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(itemListData, "itemListData");
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) ((GiftSearchViewState) aLambdaS608S0200000_32.l0).getSearchItemDataList();
        MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(iIntValue);
        try {
            new C1651970syu(0);
            C1651970syu.LJIIIZ(((ItemListData) mVIState).getItemStatus(), ItemStatus.SELECTED);
            return Unit.INSTANCE;
        } finally {
            if (!mVIState.modifiedProperties.isEmpty()) {
                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(iIntValue);
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        ItemListData itemListData = (ItemListData) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(itemListData, "itemListData");
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) ((GiftSearchViewState) aLambdaS608S0200000_32.l0).getSearchItemDataList();
        MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(iIntValue);
        try {
            new C1651970syu(0);
            C1651970syu.LJIIIZ(((ItemListData) mVIState).getItemStatus(), ItemStatus.IDLE);
            return Unit.INSTANCE;
        } finally {
            if (!mVIState.modifiedProperties.isEmpty()) {
                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(iIntValue);
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        ItemListData itemListData = (ItemListData) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(itemListData, "itemListData");
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) ((GiftSearchViewState) aLambdaS608S0200000_32.l0).getSearchItemDataList();
        MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(iIntValue);
        try {
            new C1651970syu(0);
            C1651970syu.LJIIIZ(((ItemListData) mVIState).getSelectedStatus(), SelectedStatus.IDLE);
            return Unit.INSTANCE;
        } finally {
            if (!mVIState.modifiedProperties.isEmpty()) {
                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(iIntValue);
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu<GiftSearchViewState> select = (C1651970syu) obj;
        C21109417cP currentIsSearch = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(currentIsSearch, "currentIsSearch");
        boolean zBooleanValue = ((Boolean) currentIsSearch.LIZ()).booleanValue();
        GiftDialogStateDataStore giftDialogStateDataStore = ((GiftMVISearchViewModel) aLambdaS608S0200000_32.l1).D;
        if (!Intrinsics.areEqual(giftDialogStateDataStore.C.getValue(), Boolean.valueOf(zBooleanValue))) {
            giftDialogStateDataStore.C.onNext(Boolean.valueOf(zBooleanValue));
        }
        InterfaceC21118517ds<GiftSearchViewState, Boolean> show = ((GiftSearchViewState) aLambdaS608S0200000_32.l0).getShow();
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        select.getClass();
        C1651970syu.LJIIIZ(show, boolValueOf);
        if (zBooleanValue) {
            C1651970syu.LJ(((GiftSearchViewState) aLambdaS608S0200000_32.l0).getSearchItemDataList());
        } else {
            ((GiftMVISearchViewModel) aLambdaS608S0200000_32.l1).LJJIJL(select, (GiftSearchViewState) aLambdaS608S0200000_32.l0);
            ((GiftMVISearchViewModel) aLambdaS608S0200000_32.l1).LJJIJLIJ(select, (GiftSearchViewState) aLambdaS608S0200000_32.l0, ClearGiftSource.SearchUpdate);
            C1651970syu.LJ(((GiftSearchViewState) aLambdaS608S0200000_32.l0).getSearchItemDataList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu<GiftSearchViewState> select = (C1651970syu) obj;
        C21109417cP currentSearchKeyword = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(currentSearchKeyword, "currentSearchKeyword");
        if (TextUtils.isEmpty((CharSequence) currentSearchKeyword.LIZ())) {
            ((GiftMVISearchViewModel) aLambdaS608S0200000_32.l1).L0 = new IntRange(-1, -1);
            ((GiftMVISearchViewModel) aLambdaS608S0200000_32.l1).LJJIJL(select, (GiftSearchViewState) aLambdaS608S0200000_32.l0);
            ((GiftMVISearchViewModel) aLambdaS608S0200000_32.l1).LJJIJLIJ(select, (GiftSearchViewState) aLambdaS608S0200000_32.l0, ClearGiftSource.SearchUpdate);
            C1651970syu.LJ(((GiftSearchViewState) aLambdaS608S0200000_32.l0).getSearchItemDataList());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS608S0200000_32 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            r3 = r7
            X.0syu r3 = (X.C1651970syu) r3
            X.17cP r8 = (X.C21109417cP) r8
            java.lang.String r0 = "$this$select"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState) r0
            X.17ds r0 = r0.getMode()
            r3.getClass()
            java.lang.Object r0 = X.AbstractC1652570szs.LIZIZ(r0)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState$Mode r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState.Mode) r0
            boolean r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopContractKt.isGroupMode(r0)
            if (r0 == 0) goto L42
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel) r0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore r0 = r0.L
            boolean r0 = r0.LJIILIIL()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel) r0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState$GiftSelected r0 = r0.H0
            if (r0 == 0) goto L7c
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus r1 = r0.getSelectedStatus()
        L3e:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.GROUP
            if (r1 == r0) goto L79
        L42:
            java.lang.Object r2 = r6.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel r2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel) r2
            com.bytedance.android.livesdk.gift.model.IGift r4 = r2.Z
            if (r4 == 0) goto L79
            java.lang.Object r6 = r6.l0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState r6 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState) r6
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState r5 = r2.f6500X
            java.lang.Object r0 = r8.LIZ()
            X.0bBv r0 = (X.C968120bBv) r0
            boolean r7 = r0.LIZIZ
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState r0 = r2.f6500X
            if (r0 == 0) goto L6b
            X.17ds r0 = r0.getTabType()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = X.AbstractC1652570szs.LIZIZ(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            r0.intValue()
        L6b:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource r8 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource.EXTRA_UPDATE
            r2.LJJJJLL(r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = "updateGifts"
            java.lang.String r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopContractKt.simpleStateString(r3, r6)
            r2.LJJJJJ(r1, r0)
        L79:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7c:
            r1 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS608S0200000_32.invoke$18(kotlin.jvm.internal.ALambdaS608S0200000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        InterfaceC21118517ds<GiftTabViewState, Integer> tabType;
        C1651970syu<GiftTopViewState> select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1646760sqV.LIZJ()) {
            ((GiftMVITopViewModel) aLambdaS608S0200000_32.l1).f6501Y = (Pair) it.LIZ();
            InterfaceC21118517ds<GiftTopViewState, GiftTopViewState.Mode> mode = ((GiftTopViewState) aLambdaS608S0200000_32.l0).getMode();
            select.getClass();
            if (!GiftTopContractKt.isGroupMode((GiftTopViewState.Mode) AbstractC1652570szs.LIZIZ(mode))) {
                GiftMVITopViewModel giftMVITopViewModel = (GiftMVITopViewModel) aLambdaS608S0200000_32.l1;
                IGift iGift = giftMVITopViewModel.Z;
                if (iGift != null) {
                    GiftTopViewState giftTopViewState = (GiftTopViewState) aLambdaS608S0200000_32.l0;
                    GiftTabViewState giftTabViewState = giftMVITopViewModel.f6500X;
                    if (giftTabViewState != null && (tabType = giftTabViewState.getTabType()) != null) {
                        ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue();
                    }
                    giftMVITopViewModel.LJJJJLL(select, iGift, giftTabViewState, giftTopViewState, false, UpdateTopViewSource.TOPIC_UPDATE);
                } else {
                    giftMVITopViewModel.LJJIL(select, giftMVITopViewModel.f6500X, (GiftTopViewState) aLambdaS608S0200000_32.l0, (Pair) it.LIZ(), false, UpdateTopViewSource.OTHERS);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu<GiftVerticalState> select = (C1651970syu) obj;
        C21109417cP isSearch = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(isSearch, "isSearch");
        if (((Boolean) isSearch.LIZ()).booleanValue()) {
            InterfaceC21102317bG interfaceC21102317bGLJIIJ = select.LJIIJ((GiftVerticalState) aLambdaS608S0200000_32.l0);
            if ((interfaceC21102317bGLJIIJ instanceof GiftListBusinessState.GiftSelected) || (interfaceC21102317bGLJIIJ instanceof GiftListBusinessState.GiftCombo)) {
                ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).LJJIL(select, (GiftVerticalState) aLambdaS608S0200000_32.l0);
                ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).LJJIZ(select, (GiftVerticalState) aLambdaS608S0200000_32.l0, ClearGiftSource.SearchUpdate);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        TbDataFromType tbDataFromType;
        String from = (String) obj;
        ILiveToolbarData iLiveToolbarData = (ILiveToolbarData) obj2;
        Intrinsics.checkNotNullParameter(from, "from");
        TbDataFromType.Companion.getClass();
        TbDataFromType[] tbDataFromTypeArrValues = TbDataFromType.values();
        int length = tbDataFromTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                tbDataFromType = tbDataFromTypeArrValues[i];
                if (Intrinsics.areEqual(tbDataFromType.getDesc(), from)) {
                    break;
                }
                i++;
            } else {
                tbDataFromType = TbDataFromType.Unknown;
                break;
            }
        }
        ((ObservableEmitter) aLambdaS608S0200000_32.l1).onNext(((TbRoomDataPsContext) aLambdaS608S0200000_32.l0).LIZ(new ALambdaS505S0200000_32(tbDataFromType, iLiveToolbarData, 31)));
        ((ObservableEmitter) aLambdaS608S0200000_32.l1).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP trayMargin = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(trayMargin, "trayMargin");
        C1642580sjl c1642580sjl = (C1642580sjl) aLambdaS608S0200000_32.l1;
        C1642640sjr c1642640sjr = (C1642640sjr) aLambdaS608S0200000_32.l0;
        c1642580sjl.getClass();
        Integer num = (Integer) ((Map) trayMargin.LIZ()).get(c1642580sjl.w);
        if (num != null) {
            int iIntValue = num.intValue();
            InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) c1642640sjr.LIZLLL.getValue(c1642640sjr, C1642640sjr.LJ[3]);
            Integer numValueOf = Integer.valueOf(iIntValue);
            select.getClass();
            C1651970syu.LJIIIZ(interfaceC21118517ds, numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IBaseUser owner;
        IRoom iRoomK6;
        C1648590stS on = (C1648590stS) obj;
        C1648560stP it = (C1648560stP) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        List<IBaseUser> list = it.LIZJ;
        if (list != null && !list.isEmpty()) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
            IBaseUser iBaseUser = on.LIZ;
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
            if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
                owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
            }
            C1648550stO c1648550stO = new C1648550stO(iBaseUser, owner, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(4, new C1648300ssz(it.LIZIZ, it.LIZJ))), ReceiverType.GroupLive);
            C1648630stW c1648630stW = new C1648630stW(it.LIZLLL);
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648550stO, c1648630stW);
        }
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1, on);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IBaseUser owner;
        IRoom iRoomK6;
        C1648550stO on = (C1648550stO) obj;
        C1646000spH it = (C1646000spH) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ == null) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
            IBaseUser iBaseUser = on.LIZ;
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
            if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
                owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
            }
            C1648550stO c1648550stO = new C1648550stO(iBaseUser, owner, on.LIZJ, on.LJFF);
            C1648660stZ c1648660stZ = C1648660stZ.LIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648550stO, c1648660stZ);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
        C1648550stO c1648550stO2 = new C1648550stO(on.LIZ, it.LIZIZ, on.LIZJ, on.LJFF);
        C1648660stZ c1648660stZ2 = C1648660stZ.LIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648550stO2, c1648660stZ2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IBaseUser owner;
        IRoom iRoomK6;
        C1648360st5 on = (C1648360st5) obj;
        C1648560stP it = (C1648560stP) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        List<IBaseUser> list = it.LIZJ;
        if (list != null && !list.isEmpty()) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
            IBaseUser iBaseUser = on.LIZ;
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
            if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
                owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
            }
            C1648350st4 c1648350st4 = new C1648350st4(iBaseUser, owner, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(4, new C1648300ssz(it.LIZIZ, it.LIZJ))), ReceiverType.GroupLive);
            C1648630stW c1648630stW = new C1648630stW(it.LIZLLL);
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648350st4, c1648630stW);
        }
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1, on);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IBaseUser owner;
        IRoom iRoomK6;
        C1648350st4 on = (C1648350st4) obj;
        C1646000spH it = (C1646000spH) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ == null) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
            IBaseUser iBaseUser = on.LIZ;
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
            if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
                owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
            }
            C1648350st4 c1648350st4 = new C1648350st4(iBaseUser, owner, on.LIZJ, on.LJFF);
            C1648660stZ c1648660stZ = C1648660stZ.LIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648350st4, c1648660stZ);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
        C1648350st4 c1648350st42 = new C1648350st4(on.LIZ, it.LIZIZ, on.LIZJ, on.LJFF);
        C1648660stZ c1648660stZ2 = C1648660stZ.LIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648350st42, c1648660stZ2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        String str = (String) obj;
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(e, "e");
        ((C1615520s27) aLambdaS608S0200000_32.l0).LIZ(String.valueOf(str));
        View view = ((LiveInteractiveAnnieXHelper) aLambdaS608S0200000_32.l1).l;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJJ(view);
        }
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = (LiveInteractiveAnnieXHelper) aLambdaS608S0200000_32.l1;
        String message = e.getMessage();
        String strValueOf = String.valueOf(str);
        liveInteractiveAnnieXHelper.getClass();
        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
        Pair[] pairArr = new Pair[2];
        if (message == null) {
            message = "";
        }
        pairArr[0] = TuplesKt.to("error_msg", message);
        pairArr[1] = TuplesKt.to("load_url", strValueOf);
        interfaceC18484075rLJIIJJI.LJIILL("livesdk_flexinteract_view_load_error", "live", "other", "live_detail", MapsKt__MapsKt.mutableMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IImageModel imageModel = (IImageModel) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saving template at index ");
        sb.append(iIntValue);
        sb.append(", template photo: ");
        sb.append(imageModel.getUrls());
        ALogger.d("LikeEggManager", StringBuilderCache.release(sb));
        C1608130rqC.LIZ((C268590AXu) aLambdaS608S0200000_32.l0, iIntValue, "template");
        TokenCert tokenCert = LikeEggHelper.LIZ;
        Context context = ((LikeEggManager) aLambdaS608S0200000_32.l1).LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LikeEggHelper.LJ(context, imageModel, ((LikeEggManager) aLambdaS608S0200000_32.l1).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        long id;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        IGift iGiftLJIIJ = ((GiftMVIDetailViewModel) aLambdaS608S0200000_32.l1).v.LJIIJ();
        GiftExtraRepo giftExtraRepo = ((GiftMVIDetailViewModel) aLambdaS608S0200000_32.l1).w;
        if (iGiftLJIIJ != null) {
            id = iGiftLJIIJ.getId();
        } else {
            id = 0;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(id);
        if (giftExtraInfoLJIIJ != null && (((!giftExtraInfoLJIIJ.getGiftBuffInfos().isEmpty()) || giftExtraInfoLJIIJ.getDiyGiftToolbarInfo() != null || giftExtraInfoLJIIJ.getSeriesGift() != null) && !C1646760sqV.LIZLLL())) {
            InterfaceC21118517ds<GiftDetailViewState, Boolean> needShowTopDetail = ((GiftDetailViewState) aLambdaS608S0200000_32.l0).getNeedShowTopDetail();
            Boolean bool = Boolean.FALSE;
            select.getClass();
            C1651970syu.LJIIIZ(needShowTopDetail, bool);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(C1642580sjl c1642580sjl, C1642640sjr c1642640sjr, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1642580sjl;
        this.l0 = c1642640sjr;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.ALambdaS608S0200000_32 r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            X.0syu r13 = (X.C1651970syu) r13
            X.17cP r14 = (X.C21109417cP) r14
            java.lang.String r0 = "$this$select"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "groupCard"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.Object r0 = r12.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel) r0
            java.lang.Object r2 = r12.l0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState r2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState) r2
            java.lang.Object r6 = r14.LIZ()
            X.0sxe r6 = (X.C1651190sxe) r6
            r0.getClass()
            X.17bG r1 = r13.LJIIJ(r2)
            boolean r0 = r1 instanceof com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchBusinessState.GiftSelected
            if (r0 == 0) goto Lf2
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchBusinessState$GiftSelected r1 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchBusinessState.GiftSelected) r1
            int r1 = r1.getSelectedPosition()
            X.17do r0 = r2.getSearchItemDataList()
            int r0 = X.AbstractC1652570szs.LIZ(r0)
            if (r0 <= r1) goto Lf2
            if (r1 < 0) goto Lf2
            X.17do r3 = r2.getSearchItemDataList()
            X.17dj r3 = (X.AbstractC21117617dj) r3
            java.lang.Object r0 = r3.LIZJ()
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r4 = r0.get(r1)
            com.bytedance.android.anya.MVIState r4 = (com.bytedance.android.anya.MVIState) r4
            X.0syu r2 = new X.0syu     // Catch: java.lang.Throwable -> Lca
            r0 = 0
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Lca
            r7 = r4
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData r7 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r7     // Catch: java.lang.Throwable -> Lca
            X.17ds r0 = r7.getItemData()     // Catch: java.lang.Throwable -> Lca
            java.lang.Object r0 = X.AbstractC1652570szs.LIZIZ(r0)     // Catch: java.lang.Throwable -> Lca
            X.0syj r0 = (X.C1651860syj) r0     // Catch: java.lang.Throwable -> Lca
            com.bytedance.android.livesdk.gift.model.IGift r0 = r0.LIZ     // Catch: java.lang.Throwable -> Lca
            java.util.List r0 = r0.getGiftGroupList()     // Catch: java.lang.Throwable -> Lca
            java.util.Iterator r5 = r0.iterator()     // Catch: java.lang.Throwable -> Lca
            r12 = 0
        L69:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> Lca
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r5.next()     // Catch: java.lang.Throwable -> Lca
            com.bytedance.android.livesdk.gift.model.GiftGroupInfo r0 = (com.bytedance.android.livesdk.gift.model.GiftGroupInfo) r0     // Catch: java.lang.Throwable -> Lca
            if (r6 == 0) goto Lc5
            int r2 = r0.getGroupCount()     // Catch: java.lang.Throwable -> Lca
            int r0 = r6.LIZ()     // Catch: java.lang.Throwable -> Lca
            if (r2 != r0) goto Lc5
        L81:
            X.17ds r0 = r7.getItemData()     // Catch: java.lang.Throwable -> Lca
            java.lang.Object r0 = X.AbstractC1652570szs.LIZIZ(r0)     // Catch: java.lang.Throwable -> Lca
            X.0syj r0 = (X.C1651860syj) r0     // Catch: java.lang.Throwable -> Lca
            java.lang.Long r0 = r0.LJII     // Catch: java.lang.Throwable -> Lca
            if (r0 == 0) goto Ldf
            r0.longValue()     // Catch: java.lang.Throwable -> Lca
            X.17ds r5 = r7.getItemData()     // Catch: java.lang.Throwable -> Lca
            X.17ds r0 = r7.getItemData()     // Catch: java.lang.Throwable -> Lca
            java.lang.Object r7 = X.AbstractC1652570szs.LIZIZ(r0)     // Catch: java.lang.Throwable -> Lca
            X.0syj r7 = (X.C1651860syj) r7     // Catch: java.lang.Throwable -> Lca
            if (r6 == 0) goto Lc3
            int r0 = r6.LIZ()     // Catch: java.lang.Throwable -> Lca
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lca
            int r0 = r2.intValue()     // Catch: java.lang.Throwable -> Lca
            if (r0 == 0) goto Lc3
            int r11 = r2.intValue()     // Catch: java.lang.Throwable -> Lca
        Lb4:
            r8 = 0
            r9 = 0
            r14 = 67108095(0x3fffcff, float:1.5045638E-36)
            r13 = r8
            X.0syj r0 = X.C1651860syj.LIZ(r7, r8, r9, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> Lca
            X.C1651970syu.LJIIIZ(r5, r0)     // Catch: java.lang.Throwable -> Lca
            goto Ldf
        Lc3:
            r11 = 1
            goto Lb4
        Lc5:
            int r12 = r12 + 1
            goto L69
        Lc8:
            r12 = -1
            goto L81
        Lca:
            r2 = move-exception
            java.util.Set<X.17dj<?, ?>> r0 = r4.modifiedProperties
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lde
            java.lang.Object r0 = r3.LIZJ()
            X.17eA r0 = (X.C21120317eA) r0
            r0.LJ(r1)
        Lde:
            throw r2
        Ldf:
            java.util.Set<X.17dj<?, ?>> r0 = r4.modifiedProperties
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf2
            java.lang.Object r0 = r3.LIZJ()
            X.17eA r0 = (X.C21120317eA) r0
            r0.LJ(r1)
        Lf2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS608S0200000_32.invoke$15(kotlin.jvm.internal.ALambdaS608S0200000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        long id;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) ((Pair) it.LIZ()).getFirst()).longValue() >= 0 && !((List) ((Pair) it.LIZ()).getSecond()).isEmpty()) {
            InterfaceC21118517ds<GiftTopicState, Map<String, Object>> topicListInfo = ((GiftTopicState) aLambdaS608S0200000_32.l0).getTopicListInfo();
            GiftMVITopicViewModel giftMVITopicViewModel = (GiftMVITopicViewModel) aLambdaS608S0200000_32.l1;
            long jLongValue = ((Number) ((Pair) it.LIZ()).getFirst()).longValue();
            Object second = ((Pair) it.LIZ()).getSecond();
            giftMVITopicViewModel.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Constants.EXTRA_KEY_TOPICS, GsonProtectorUtils.toJsonTree(GsonHelper.get(), second).toString());
            linkedHashMap.put("page_type", Long.valueOf(jLongValue));
            IGiftTopic second2 = giftMVITopicViewModel.u.LJIJ().getSecond();
            if (second2 != null) {
                id = second2.getId();
            } else {
                id = -1;
            }
            linkedHashMap.put("selected_topic_id", Long.valueOf(id));
            select.getClass();
            C1651970syu.LJIIIZ(topicListInfo, linkedHashMap);
        } else {
            InterfaceC21118517ds<GiftTopicState, Map<String, Object>> topicListInfo2 = ((GiftTopicState) aLambdaS608S0200000_32.l0).getTopicListInfo();
            Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
            select.getClass();
            C1651970syu.LJIIIZ(topicListInfo2, mapEmptyMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        List list;
        List<C1643760slf> list2;
        int i;
        List gifts = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        C1486800ogV.LIZ(C1643770slg.class);
        Pair pair = (Pair) aLambdaS608S0200000_32.l0;
        ReceiverType receiverType = (ReceiverType) aLambdaS608S0200000_32.l1;
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        if (iIntValue == 1 && receiverType == ReceiverType.Anchor) {
            List<String> listLJIILJJIL = C1646440spz.LJIILJJIL();
            Object first = null;
            if (pair != null) {
                first = pair.getFirst();
            }
            if (CollectionsKt___CollectionsKt.contains(listLJIILJJIL, first) && pair != null && (list = (List) pair.getSecond()) != null && !list.isEmpty() && pair != null && (list2 = (List) pair.getSecond()) != null) {
                for (C1643760slf c1643760slf : list2) {
                    if (c1643760slf.LIZJ == 1) {
                        Iterator it = gifts.iterator();
                        int i2 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                if (((IGift) it.next()).getId() == c1643760slf.LIZ.getId()) {
                                    break;
                                }
                                i2++;
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        if (c1643760slf.LIZIZ < gifts.size()) {
                            IGift iGift = (IGift) gifts.get(c1643760slf.LIZIZ);
                            c1643760slf.LJ = c1643760slf.LIZ.getDiamondCount() - iGift.getDiamondCount();
                            c1643760slf.LIZLLL = c1643760slf.LIZIZ - i2;
                            c1643760slf.LJFF = iGift.getId();
                        }
                        if (i2 > -1 && i2 != (i = c1643760slf.LIZIZ) && i < gifts.size()) {
                            gifts.add(c1643760slf.LIZIZ, gifts.remove(i2));
                        }
                    } else if (c1643760slf.LIZIZ < gifts.size()) {
                        IGift iGift2 = (IGift) gifts.get(c1643760slf.LIZIZ);
                        if (iGift2 != null) {
                            c1643760slf.LJ = c1643760slf.LIZ.getDiamondCount() - iGift2.getDiamondCount();
                            c1643760slf.LJFF = iGift2.getId();
                        }
                        gifts.add(c1643760slf.LIZIZ, c1643760slf.LIZ);
                    } else {
                        gifts.add(c1643760slf.LIZ);
                    }
                }
            }
        }
        return gifts;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        boolean z;
        IBaseUser owner;
        IRoom iRoomK6;
        C1648550stO on = (C1648550stO) obj;
        C1648560stP event = (C1648560stP) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(event, "event");
        List<IBaseUser> list = event.LIZJ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Map<Integer, C1648300ssz> map = on.LIZJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Integer, C1648300ssz> entry : map.entrySet()) {
                if (entry.getKey().intValue() != 4) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.isEmpty()) {
                StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
                if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
                    owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
                }
                C1648590stS c1648590stS = new C1648590stS(owner);
                C1648660stZ c1648660stZ = C1648660stZ.LIZ;
                stateDefinitionBuilder.getClass();
                return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648590stS, c1648660stZ);
            }
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
            C1648550stO c1648550stO = new C1648550stO(on.LIZ, on.LIZIZ, linkedHashMap, on.LJFF);
            C1648630stW c1648630stW = new C1648630stW(event.LIZLLL);
            stateDefinitionBuilder2.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648550stO, c1648630stW);
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(on.LIZJ);
        mutableMap.put(4, new C1648300ssz(event.LIZIZ, event.LIZJ));
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder3 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
        C1648550stO c1648550stO2 = new C1648550stO(on.LIZ, on.LIZIZ, mutableMap, on.LJFF);
        C1648630stW c1648630stW2 = new C1648630stW(event.LIZLLL);
        stateDefinitionBuilder3.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648550stO2, c1648630stW2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        String idString;
        IBaseUser owner;
        IRoom iRoomK6;
        IRoom iRoomK62;
        IBaseUser owner2;
        C1648550stO on = (C1648550stO) obj;
        C1649140suL event = (C1649140suL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        Map<Integer, C1648300ssz> map = on.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, C1648300ssz> entry : map.entrySet()) {
            if (entry.getKey().intValue() != 6) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            String idString2 = on.LIZ.getIdString();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
            if (interfaceC1642330sjM != null && (iRoomK62 = interfaceC1642330sjM.k6()) != null && (owner2 = iRoomK62.getOwner()) != null) {
                idString = owner2.getIdString();
            } else {
                idString = null;
            }
            if (!idString2.equals(idString) && on.LJFF != ReceiverType.Audience) {
                StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
                InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
                if (interfaceC1642330sjM2 == null || (iRoomK6 = interfaceC1642330sjM2.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
                    owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
                }
                C1648590stS c1648590stS = new C1648590stS(owner);
                C1648660stZ c1648660stZ = C1648660stZ.LIZ;
                stateDefinitionBuilder.getClass();
                return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648590stS, c1648660stZ);
            }
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
        C1648550stO c1648550stO = new C1648550stO(on.LIZ, on.LIZIZ, linkedHashMap, on.LJFF);
        C1648630stW c1648630stW = new C1648630stW(false);
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648550stO, c1648630stW);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        boolean z;
        IBaseUser owner;
        IRoom iRoomK6;
        C1648350st4 on = (C1648350st4) obj;
        C1648560stP event = (C1648560stP) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(event, "event");
        List<IBaseUser> list = event.LIZJ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Map<Integer, C1648300ssz> map = on.LIZJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Integer, C1648300ssz> entry : map.entrySet()) {
                if (entry.getKey().intValue() != 4) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.isEmpty()) {
                StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
                if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
                    owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
                }
                C1648360st5 c1648360st5 = new C1648360st5(owner);
                C1648660stZ c1648660stZ = C1648660stZ.LIZ;
                stateDefinitionBuilder.getClass();
                return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648360st5, c1648660stZ);
            }
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
            C1648350st4 c1648350st4 = new C1648350st4(on.LIZ, on.LIZIZ, linkedHashMap, on.LJFF);
            C1648630stW c1648630stW = new C1648630stW(event.LIZLLL);
            stateDefinitionBuilder2.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648350st4, c1648630stW);
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(on.LIZJ);
        mutableMap.put(4, new C1648300ssz(event.LIZIZ, event.LIZJ));
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder3 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
        C1648350st4 c1648350st42 = new C1648350st4(on.LIZ, on.LIZIZ, mutableMap, on.LJFF);
        C1648630stW c1648630stW2 = new C1648630stW(event.LIZLLL);
        stateDefinitionBuilder3.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648350st42, c1648630stW2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        String idString;
        IBaseUser owner;
        IRoom iRoomK6;
        IRoom iRoomK62;
        IBaseUser owner2;
        C1648350st4 on = (C1648350st4) obj;
        C1649140suL event = (C1649140suL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        Map<Integer, C1648300ssz> map = on.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, C1648300ssz> entry : map.entrySet()) {
            if (entry.getKey().intValue() != 6) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            String idString2 = on.LIZ.getIdString();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
            if (interfaceC1642330sjM != null && (iRoomK62 = interfaceC1642330sjM.k6()) != null && (owner2 = iRoomK62.getOwner()) != null) {
                idString = owner2.getIdString();
            } else {
                idString = null;
            }
            if (!idString2.equals(idString) && on.LJFF != ReceiverType.Audience) {
                StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
                InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
                if (interfaceC1642330sjM2 == null || (iRoomK6 = interfaceC1642330sjM2.k6()) == null || (owner = iRoomK6.getOwner()) == null) {
                    owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
                }
                C1648360st5 c1648360st5 = new C1648360st5(owner);
                C1648660stZ c1648660stZ = C1648660stZ.LIZ;
                stateDefinitionBuilder.getClass();
                return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648360st5, c1648660stZ);
            }
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
        C1648350st4 c1648350st4 = new C1648350st4(on.LIZ, on.LIZIZ, linkedHashMap, on.LJFF);
        C1648630stW c1648630stW = new C1648630stW(false);
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648350st4, c1648630stW);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Function0 dismissAction = (Function0) obj2;
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch photo picker with template ");
        sb.append(iIntValue);
        ALogger.d("LikeEggManager", StringBuilderCache.release(sb));
        C268590AXu msg = (C268590AXu) aLambdaS608S0200000_32.l0;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1608130rqC.LIZIZ("livesdk_vs_photo_defined_click", AnonymousClass0701.LJIIJ().LIZ(msg, iIntValue, ""));
        LikeEggManager likeEggManager = (LikeEggManager) aLambdaS608S0200000_32.l1;
        C268590AXu c268590AXu = (C268590AXu) aLambdaS608S0200000_32.l0;
        likeEggManager.getClass();
        ActivityUtil.LIZ.getClass();
        Context contextLIZLLL = ActivityUtil.LIZLLL();
        if (contextLIZLLL == null) {
            contextLIZLLL = likeEggManager.LIZ.getContext();
        }
        CompositeImagePreviewDialog compositeImagePreviewDialog = likeEggManager.LJI;
        if (compositeImagePreviewDialog != null) {
            compositeImagePreviewDialog.dismissDialog();
        }
        C1608230rqM c1608230rqM = CompositeImagePreviewDialog.Companion;
        Intrinsics.checkNotNull(contextLIZLLL);
        DataCenter dataCenter = likeEggManager.LIZIZ;
        c1608230rqM.getClass();
        likeEggManager.LJI = C1608230rqM.LIZ(contextLIZLLL, c268590AXu, dataCenter);
        LikeEggImagePickerDialog.Companion companion = LikeEggImagePickerDialog.Companion;
        ALambdaS16S0401000_32 aLambdaS16S0401000_32 = new ALambdaS16S0401000_32(likeEggManager, (LikeEggManager) dismissAction, (Function0<Unit>) iIntValue, (int) c268590AXu, (C268590AXu) contextLIZLLL, (Context) 3);
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(likeEggManager, 342);
        DataCenter dataCenter2 = likeEggManager.LIZIZ;
        companion.getClass();
        LikeEggImagePickerDialog.Companion.LIZ(contextLIZLLL, aLambdaS16S0401000_32, aLambdaS863S0100000_32, dataCenter2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS608S0200000_32 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            X.0syu r8 = (X.C1651970syu) r8
            X.17cP r9 = (X.C21109417cP) r9
            java.lang.String r0 = "$this$select"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "gift"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Object r6 = r7.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel r6 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel) r6
            java.lang.Object r0 = r9.LIZ()
            com.bytedance.android.livesdk.gift.model.IGift r0 = (com.bytedance.android.livesdk.gift.model.IGift) r0
            int r0 = r0.getDiamondCount()
            long r3 = (long) r0
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel) r0
            r0.getClass()
            long r1 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel.LJJIJLIJ()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r5 = 0
            r4 = 0
            if (r0 <= 0) goto L8e
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel) r0
            r0.getClass()
            X.0sxo r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel.LJJIL()
            if (r0 == 0) goto L8e
            com.bytedance.android.live.base.model.message.IText r0 = r0.LIZ
            if (r0 == 0) goto L8e
            r0 = 1
        L40:
            r6.y = r0
            java.lang.Object r1 = r7.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel r1 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel) r1
            boolean r0 = r1.y
            if (r0 == 0) goto L62
            X.0sou r3 = r1.w
            long r1 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel.LJJIJLIJ()
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel) r0
            r0.getClass()
            X.0sxo r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel.LJJIL()
            if (r0 == 0) goto L5f
            java.util.Map<java.lang.String, java.lang.String> r5 = r0.LIZJ
        L5f:
            r3.LJJJJLI(r4, r1, r5)
        L62:
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftRechargeViewState r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftRechargeViewState) r0
            X.17ds r1 = r0.getRechargeViewParams()
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel) r0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RechargeViewParams r0 = r0.LJJJ()
            r8.getClass()
            X.C1651970syu.LJIIIZ(r1, r0)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftRechargeViewState r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftRechargeViewState) r0
            X.17ds r1 = r0.getIconViewParams()
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel) r0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RechargeIconParams r0 = r0.LJJIZ()
            X.C1651970syu.LJIIIZ(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8e:
            r0 = 0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS608S0200000_32.invoke$9(kotlin.jvm.internal.ALambdaS608S0200000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVIDetailViewModel giftMVIDetailViewModel, GiftDetailViewState giftDetailViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVIDetailViewModel;
        this.l0 = giftDetailViewState;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[LOOP:0: B:34:0x00ab->B:36:0x00b1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS608S0200000_32 r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS608S0200000_32.invoke$16(kotlin.jvm.internal.ALambdaS608S0200000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IGiftBuffInfo iGiftBuffInfo;
        long id;
        IImageModel iImageModel;
        IImageModel iImageModel2;
        int buffLevel;
        boolean z;
        String cellText;
        int buffDiamondCount;
        Boolean boolValueOf;
        IGiftBuffInfo iGiftBuffInfo2;
        BuffLockInfo lockInfo;
        IGiftBuffInfo iGiftBuffInfo3;
        IGiftBuffInfo iGiftBuffInfo4;
        BuffLockInfo lockInfo2;
        IGiftBuffInfo iGiftBuffInfo5;
        BuffLockInfo lockInfo3;
        IGiftBuffInfo iGiftBuffInfo6;
        List<IGiftBuffInfo> giftBuffInfos;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP buffInfo = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(buffInfo, "buffInfo");
        ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).V1 = GiftBuffCardHelper.Companion.LJII((IGiftBuffInfo) buffInfo.LIZ(), ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).Q.LJIIJ());
        GiftMVIVerticalListViewModel giftMVIVerticalListViewModel = (GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1;
        C1650530swa c1650530swa = giftMVIVerticalListViewModel.K;
        C1652290szQ c1652290szQ = giftMVIVerticalListViewModel.V1;
        IGiftBuffInfo iGiftBuffInfo7 = null;
        if (c1652290szQ != null) {
            iGiftBuffInfo = c1652290szQ.LIZ;
        } else {
            iGiftBuffInfo = null;
        }
        c1650530swa.a = iGiftBuffInfo;
        GiftExtraRepo giftExtraRepo = giftMVIVerticalListViewModel.I;
        IGift iGiftLJIIJ = giftMVIVerticalListViewModel.Q.LJIIJ();
        long id2 = 0;
        if (iGiftLJIIJ != null) {
            id = iGiftLJIIJ.getId();
        } else {
            id = 0;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(id);
        if (giftExtraInfoLJIIJ != null && giftExtraInfoLJIIJ.getGiftBuffInfos() != null) {
            GiftMVIVerticalListViewModel giftMVIVerticalListViewModel2 = (GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1;
            GiftExtraRepo giftExtraRepo2 = giftMVIVerticalListViewModel2.I;
            IGift iGiftLJIIJ2 = giftMVIVerticalListViewModel2.Q.LJIIJ();
            if (iGiftLJIIJ2 != null) {
                id2 = iGiftLJIIJ2.getId();
            }
            GiftExtraInfo giftExtraInfoLJIIJ2 = giftExtraRepo2.LJIIJ(id2);
            if (giftExtraInfoLJIIJ2 == null || (giftBuffInfos = giftExtraInfoLJIIJ2.getGiftBuffInfos()) == null || !giftBuffInfos.isEmpty()) {
                ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).LJJJJL();
                GiftMVIVerticalListViewModel giftMVIVerticalListViewModel3 = (GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1;
                GiftVerticalState giftVerticalState = (GiftVerticalState) aLambdaS608S0200000_32.l0;
                C1652290szQ c1652290szQ2 = giftMVIVerticalListViewModel3.V1;
                if (c1652290szQ2 != null) {
                    iImageModel = c1652290szQ2.LIZIZ;
                    iImageModel2 = c1652290szQ2.LIZJ;
                } else {
                    iImageModel = null;
                    iImageModel2 = null;
                }
                C1652300szR c1652300szRLIZLLL = GiftBuffCardHelper.Companion.LIZLLL(iImageModel, iImageModel2);
                C1652290szQ c1652290szQ3 = ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).V1;
                if (c1652290szQ3 != null && (iGiftBuffInfo6 = c1652290szQ3.LIZ) != null) {
                    buffLevel = iGiftBuffInfo6.getBuffLevel();
                } else {
                    buffLevel = -1;
                }
                C1652290szQ c1652290szQ4 = ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).V1;
                if (c1652290szQ4 != null && (iGiftBuffInfo5 = c1652290szQ4.LIZ) != null && (lockInfo3 = iGiftBuffInfo5.getLockInfo()) != null && lockInfo3.getLocked()) {
                    z = true;
                } else {
                    z = false;
                }
                C1652290szQ c1652290szQ5 = ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).V1;
                if (c1652290szQ5 != null && (iGiftBuffInfo4 = c1652290szQ5.LIZ) != null && (lockInfo2 = iGiftBuffInfo4.getLockInfo()) != null) {
                    cellText = lockInfo2.getCellText();
                } else {
                    cellText = null;
                }
                C1652290szQ c1652290szQ6 = ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).V1;
                if (c1652290szQ6 != null && (iGiftBuffInfo3 = c1652290szQ6.LIZ) != null) {
                    buffDiamondCount = (int) iGiftBuffInfo3.getBuffDiamondCount();
                } else {
                    buffDiamondCount = 0;
                }
                C1652290szQ c1652290szQ7 = ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).V1;
                if (c1652290szQ7 != null && (iGiftBuffInfo2 = c1652290szQ7.LIZ) != null && (lockInfo = iGiftBuffInfo2.getLockInfo()) != null) {
                    boolValueOf = Boolean.valueOf(lockInfo.getUseCustomButtonColor());
                } else {
                    boolValueOf = null;
                }
                C1652290szQ c1652290szQ8 = ((GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1).V1;
                if (c1652290szQ8 != null) {
                    iGiftBuffInfo7 = c1652290szQ8.LIZ;
                }
                GiftMVIVerticalListViewModel.LJJIJL(giftMVIVerticalListViewModel3, select, giftVerticalState, c1652300szRLIZLLL, buffLevel, z, cellText, buffDiamondCount, boolValueOf, iGiftBuffInfo7, null, 256);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        IImageModel icon;
        C966140b8j c966140b8j;
        IImageModel iImageModel;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP sceneConfig = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        GiftMVIVerticalListViewModel giftMVIVerticalListViewModel = (GiftMVIVerticalListViewModel) aLambdaS608S0200000_32.l1;
        GiftVerticalState giftVerticalState = (GiftVerticalState) aLambdaS608S0200000_32.l0;
        giftMVIVerticalListViewModel.getClass();
        AbstractC1652570szs abstractC1652570szs = select.LIZIZ;
        InterfaceC21118517ds<GiftVerticalState, Integer> currentPagePosition = giftVerticalState.getCurrentPagePosition();
        abstractC1652570szs.getClass();
        int iIntValue = ((Number) AbstractC1652570szs.LIZIZ(currentPagePosition)).intValue();
        if (iIntValue < AbstractC1652570szs.LIZ(giftVerticalState.getPanelList())) {
            IntProgression intProgression = (IntProgression) ((LinkedHashMap) giftMVIVerticalListViewModel.v2).get(Integer.valueOf(iIntValue));
            IGiftSceneConfig iGiftSceneConfigLJIIIZ = giftMVIVerticalListViewModel.H0.LJIIIZ();
            InterfaceC21102317bG interfaceC21102317bGLJIIJ = select.LJIIJ(giftVerticalState);
            C1651860syj iconModel = null;
            if (interfaceC21102317bGLJIIJ instanceof GiftListBusinessState.GiftSelected) {
                iconModel = ((GiftListBusinessState.GiftSelected) interfaceC21102317bGLJIIJ).getIconModel();
            }
            C1652550szq c1652550szqLJFF = C1651970syu.LJFF(giftVerticalState.getPanelList(), iIntValue);
            AbstractC1652570szs abstractC1652570szs2 = c1652550szqLJFF.LIZIZ;
            InterfaceC21118517ds<PagerListData, Integer> tabType = ((PagerListData) c1652550szqLJFF.LIZ).getTabType();
            abstractC1652570szs2.getClass();
            int iIntValue2 = ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue();
            if (intProgression != null) {
                Iterator<Integer> it = intProgression.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    AbstractC1652570szs abstractC1652570szs3 = select.LIZIZ;
                    InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
                    abstractC1652570szs3.getClass();
                    if (AbstractC1652570szs.LIZ(panelList) > iIntValue) {
                        InterfaceC21118117do<PagerListData, ItemListData> itemDataList = ((PagerListData) AbstractC1652270szO.LIZLLL(giftVerticalState.getPanelList(), iIntValue)).getItemDataList();
                        if (AbstractC1652570szs.LIZ(itemDataList) > iNextInt && itemDataList != null && iNextInt > -1) {
                            C1651860syj c1651860syj = (C1651860syj) AbstractC1652570szs.LIZIZ(((ItemListData) AbstractC1652270szO.LIZLLL(itemDataList, iNextInt)).getItemData());
                            if ((iconModel == null || c1651860syj.LIZ.getId() != iconModel.LIZIZ) && giftMVIVerticalListViewModel.H0.LJIILIIL(iNextInt, c1651860syj.LIZIZ) && iIntValue2 == 1 && giftMVIVerticalListViewModel.V0.i == ReceiverType.Anchor && iGiftSceneConfigLJIIIZ != null && (icon = iGiftSceneConfigLJIIIZ.getIcon()) != null && ((c966140b8j = c1651860syj.LJIJ) == null || (iImageModel = c966140b8j.LIZ) == null || !iImageModel.isValid())) {
                                giftMVIVerticalListViewModel.LJJIIJZLJL(new ShowAISceneLabel(iIntValue, iNextInt, icon));
                                giftMVIVerticalListViewModel.H0.LJIILJJIL(c1651860syj.LIZIZ);
                            }
                        }
                        AbstractC1652570szs.LIZ(((PagerListData) AbstractC1652270szO.LIZLLL(giftVerticalState.getPanelList(), iIntValue)).getCounterDataList());
                        AbstractC1652570szs.LIZ(((PagerListData) AbstractC1652270szO.LIZLLL(giftVerticalState.getPanelList(), iIntValue)).getTopicPagerListData());
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        Object obj3;
        C1642500sjd c1642500sjd;
        String str;
        IRoom iRoomK6;
        IRoom iRoomK62;
        IBaseUser owner;
        C1642610sjo c1642610sjo;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP message = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(message, "message");
        C1642580sjl c1642580sjl = (C1642580sjl) aLambdaS608S0200000_32.l1;
        C1642640sjr c1642640sjr = (C1642640sjr) aLambdaS608S0200000_32.l0;
        c1642580sjl.getClass();
        Map map = (Map) message.LIZIZ();
        if (map != null) {
            obj3 = map.get(c1642580sjl.w);
        } else {
            obj3 = null;
        }
        if (!Intrinsics.areEqual(obj3, ((Map) message.LIZ()).get(c1642580sjl.w)) && ((Map) message.LIZ()).get(c1642580sjl.w) != null) {
            C1642500sjd c1642500sjd2 = (C1642500sjd) ((Map) message.LIZ()).get(c1642580sjl.w);
            if (c1642500sjd2 != null) {
                ReadOnlyProperty readOnlyProperty = c1642640sjr.LIZ;
                KProperty<?>[] kPropertyArr = C1642640sjr.LJ;
                InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) readOnlyProperty.getValue(c1642640sjr, kPropertyArr[0]);
                String strValueOf = String.valueOf(c1642500sjd2.LIZJ);
                select.getClass();
                C1651970syu.LJIIIZ(interfaceC21118517ds, strValueOf);
                C1651970syu.LJIIIZ((InterfaceC21118517ds) c1642640sjr.LIZIZ.getValue(c1642640sjr, kPropertyArr[1]), c1642500sjd2.LIZIZ);
                InterfaceC21118517ds interfaceC21118517ds2 = (InterfaceC21118517ds) c1642640sjr.LIZJ.getValue(c1642640sjr, kPropertyArr[2]);
                if (c1642500sjd2.LIZJ != 0) {
                    c1642610sjo = new C1642610sjo(TrayActionType.Enter, c1642500sjd2.LJI);
                } else {
                    c1642610sjo = new C1642610sjo(TrayActionType.DEFAULT, 0L);
                }
                C1651970syu.LJIIIZ(interfaceC21118517ds2, c1642610sjo);
            }
            InterfaceC21118417dr interfaceC21118417dr = (InterfaceC21118417dr) c1642640sjr.LIZJ.getValue(c1642640sjr, C1642640sjr.LJ[2]);
            select.getClass();
            int i = C1642590sjm.LIZ[((C1642610sjo) AbstractC1652570szs.LIZIZ(interfaceC21118417dr)).LIZ.ordinal()];
            if (i != 1) {
                if (i == 2 && (c1642500sjd = (C1642500sjd) ((Map) message.LIZ()).get(c1642580sjl.w)) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    InterfaceC1642330sjM interfaceC1642330sjMLJI = C1645650soi.LJI();
                    if (interfaceC1642330sjMLJI != null && (iRoomK62 = interfaceC1642330sjMLJI.k6()) != null && (owner = iRoomK62.getOwner()) != null) {
                        linkedHashMap.put("anchor_id", owner.getIdString());
                    }
                    InterfaceC1642330sjM interfaceC1642330sjMLJI2 = C1645650soi.LJI();
                    if (interfaceC1642330sjMLJI2 != null && (iRoomK6 = interfaceC1642330sjMLJI2.k6()) != null) {
                        linkedHashMap.put("room_id", String.valueOf(iRoomK6.getRoomId()));
                    }
                    linkedHashMap.put("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
                    linkedHashMap.put("show_anchor_id", c1642500sjd.LIZLLL);
                    linkedHashMap.put("show_room_id", c1642500sjd.LJFF);
                    linkedHashMap.put("gift_price", String.valueOf(c1642500sjd.LIZ));
                    linkedHashMap.put("gift_cnt", String.valueOf(c1642500sjd.LIZJ));
                    linkedHashMap.put("gift_id", String.valueOf(c1642500sjd.LJ));
                    InterfaceC1642330sjM interfaceC1642330sjMLJI3 = C1645650soi.LJI();
                    if (interfaceC1642330sjMLJI3 != null && interfaceC1642330sjMLJI3.isAnchor()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    linkedHashMap.put("is_anchor", str);
                    linkedHashMap.put("room_link_status", "2pk");
                    C1148580fsz c1148580fsz = new C1148580fsz();
                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                    C20936016pX c20936016pX = new C20936016pX();
                    c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
                    c20936016pX.LIZIZ(LogCommon.ROOM);
                    C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
                    new C20924216nd(c1611370rvQYP0);
                    ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
                    ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                    if (objLJFF != null) {
                        ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_mini_gift_tray_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    }
                }
            } else {
                TrayStatus status = TrayStatus.Idle;
                CrossRoomTrayDataStore crossRoomTrayDataStore = c1642580sjl.v;
                String key = c1642580sjl.w;
                crossRoomTrayDataStore.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(status, "status");
                crossRoomTrayDataStore.n.put(key, status);
                crossRoomTrayDataStore.LJIIIIZZ(key);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS608S0200000_32 aLambdaS608S0200000_32, Object obj, Object obj2) {
        ?? EmptyList;
        IRoom iRoomK6;
        IBaseUser owner;
        C1648350st4 on = (C1648350st4) obj;
        C1649170suO event = (C1649170suO) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        String idString = null;
        Map<Integer, C1648300ssz> map = on.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, C1648300ssz> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            event.getClass();
            if (iIntValue != 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            String idString2 = on.LIZ.getIdString();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) aLambdaS608S0200000_32.l0;
            if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null && (owner = iRoomK6.getOwner()) != null) {
                idString = owner.getIdString();
            }
            if (!idString2.equals(idString) && on.LJFF != ReceiverType.Audience) {
                StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
                C1648360st5 c1648360st5 = new C1648360st5(on.LIZ);
                C1648660stZ c1648660stZ = C1648660stZ.LIZ;
                stateDefinitionBuilder.getClass();
                return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648360st5, c1648660stZ);
            }
        }
        if (on.LJ) {
            List<IBaseUser> listLJ = C1648290ssy.LJ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
            Iterator it = listLJ.iterator();
            while (it.hasNext()) {
                arrayList.add(((IBaseUserBase) it.next()).getIdString());
            }
            List<IBaseUser> listLJIILJJIL = C1648290ssy.LJIILJJIL();
            if (listLJIILJJIL != null) {
                EmptyList = new ArrayList();
                for (Object obj3 : listLJIILJJIL) {
                    if (arrayList.contains(((IBaseUserBase) obj3).getIdString())) {
                        EmptyList.add(obj3);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
            C1648350st4 c1648350st4 = new C1648350st4(on.LIZ, on.LIZIZ, linkedHashMap, EmptyList, on.LJ, ReceiverType.AllMic);
            event.getClass();
            C1648630stW c1648630stW = new C1648630stW(false);
            stateDefinitionBuilder2.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648350st4, c1648630stW);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder3 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS608S0200000_32.l1;
        C1648350st4 c1648350st42 = new C1648350st4(on.LIZ, on.LIZIZ, linkedHashMap, on.LJFF);
        event.getClass();
        C1648630stW c1648630stW2 = new C1648630stW(false);
        stateDefinitionBuilder3.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648350st42, c1648630stW2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(GiftMVITabViewModel giftMVITabViewModel, GiftTabViewState giftTabViewState, int i) {
        super(2);
        this.$t = i;
        this.l1 = giftMVITabViewModel;
        this.l0 = giftTabViewState;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$23(kotlin.jvm.internal.ALambdaS608S0200000_32 r17, java.lang.Object r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 983
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS608S0200000_32.invoke$23(kotlin.jvm.internal.ALambdaS608S0200000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018a  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$46(kotlin.jvm.internal.ALambdaS608S0200000_32 r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS608S0200000_32.invoke$46(kotlin.jvm.internal.ALambdaS608S0200000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS608S0200000_32(C1617550s5O c1617550s5O, C1617590s5S c1617590s5S, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1617550s5O;
        this.l0 = c1617590s5S;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0518  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS608S0200000_32 r32, java.lang.Object r33, java.lang.Object r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS608S0200000_32.invoke$25(kotlin.jvm.internal.ALambdaS608S0200000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0265  */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS608S0200000_32 r14, java.lang.Object r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 1087
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS608S0200000_32.invoke$6(kotlin.jvm.internal.ALambdaS608S0200000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
