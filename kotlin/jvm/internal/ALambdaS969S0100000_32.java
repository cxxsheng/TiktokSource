package kotlin.jvm.internal;

import X.AbstractC1587520rIx;
import X.AbstractC1607590rpK;
import X.AbstractC1609490rsO;
import X.AbstractC1622330sD6;
import X.AbstractC1639140seD;
import X.AbstractC1642150sj4;
import X.AbstractC1648580stR;
import X.AbstractC1652020syz;
import X.AbstractC1652650t00;
import X.C0AHN;
import X.C0AYD;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C1583930rDA;
import X.C1583940rDB;
import X.C1584050rDM;
import X.C1588120rJv;
import X.C1591250rOy;
import X.C1591270rP0;
import X.C1594080rTX;
import X.C15979067i;
import X.C1606390rnO;
import X.C1606400rnP;
import X.C1609110rrm;
import X.C1611370rvQ;
import X.C1616080s31;
import X.C1616090s32;
import X.C1618960s7f;
import X.C1621250sBM;
import X.C1638300scr;
import X.C1638350scw;
import X.C1638360scx;
import X.C1638370scy;
import X.C1638380scz;
import X.C1638390sd0;
import X.C1638460sd7;
import X.C1638480sd9;
import X.C1638490sdA;
import X.C1638500sdB;
import X.C1639160seF;
import X.C1639170seG;
import X.C1639180seH;
import X.C1639190seI;
import X.C1639200seJ;
import X.C1639210seK;
import X.C1639220seL;
import X.C1639230seM;
import X.C1639930sfU;
import X.C1641230sha;
import X.C1641250shc;
import X.C1643770slg;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1646480sq3;
import X.C1646760sqV;
import X.C1647780ss9;
import X.C1647950ssQ;
import X.C1647990ssU;
import X.C1648030ssY;
import X.C1648070ssc;
import X.C1648090sse;
import X.C1648110ssg;
import X.C1648290ssy;
import X.C1648300ssz;
import X.C1648350st4;
import X.C1648510stK;
import X.C1648520stL;
import X.C1648550stO;
import X.C1648570stQ;
import X.C1648600stT;
import X.C1648610stU;
import X.C1648640stX;
import X.C1648660stZ;
import X.C1648670sta;
import X.C1649150suM;
import X.C1649190suQ;
import X.C1650630swk;
import X.C1651900syn;
import X.C1651920syp;
import X.C1651930syq;
import X.C1651970syu;
import X.C1652050sz2;
import X.C1652640szz;
import X.C20924216nd;
import X.C20936016pX;
import X.C21078917Ua;
import X.C21109417cP;
import X.C21201417rF;
import X.C2398101InV;
import X.C2582509xU;
import X.C658270Pl8;
import X.C968120bBv;
import X.InterfaceC1162204Zt;
import X.InterfaceC1486810ogW;
import X.InterfaceC1581650r9U;
import X.InterfaceC1584040rDL;
import X.InterfaceC1588040rJn;
import X.InterfaceC1590980rOX;
import X.InterfaceC15980067j;
import X.InterfaceC1616790s4A;
import X.InterfaceC1642120sj1;
import X.InterfaceC1642330sjM;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC21118517ds;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.ec.adapter.impl.adapters.views.IconModelAdapter;
import com.bytedance.android.live.TopSpeedPushHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IItemShareMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.MutableProperty;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.player.EnterEffectProfilePreviewView;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.room.api.experience.service.ILiveTopSpeedExpService;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeManager;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.live.room.api.playopt.topspeed.log.TopSpeedTrace;
import com.bytedance.android.live.room.navi.userinfo_p.presenter.UserInfoTabPresenter;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.announcement.viewholder.AnnouncementFanGroupAdapter;
import com.bytedance.android.livesdk.announcement.viewholder.AnnouncementFanGroupViewHolder;
import com.bytedance.android.livesdk.arch.record.TbRecordManager;
import com.bytedance.android.livesdk.dynamicstrategy.impl.AbsDynamicStrategyContext;
import com.bytedance.android.livesdk.gift.blindbox.BlindBoxGiftPlugin;
import com.bytedance.android.livesdk.gift.lynxbanner.LynxBannerGiftPlugin;
import com.bytedance.android.livesdk.gift.model.CardLockInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftOnlineReceiverMVIView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftCounterViewHolderItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIBuffCardTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIDIYTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.DIYCardSelectType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYCardItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftUserInfoViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowTopicView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIDynamicPanelViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopicViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICarnivalTopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVISeriesViewModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.delete.GiftRoomCleanCacheService;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager;
import com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentSearchFragment;
import com.bytedance.android.livesdk.interactivity.comment.view.CommentWidgetAnimator;
import com.bytedance.android.livesdk.interactivity.imagerecognition.ImageRecognitionTask;
import com.bytedance.android.livesdk.interactivity.like.view.DiggTabCountView;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.InteractivitySharePublicScreenPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy.SelectedMsgBuffer;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.waitbuffer.MultiQueueWaitMessageBufferV2;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepicker.LikeEggImagePickerDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepreview.LikeEggTemplatePreviewDialog;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoomAuthStatus;
import com.bytedance.android.livesdk.model.ExpressionSection;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.room.iconmodel.ExternalIconModelWrapper;
import com.bytedance.android.livesdk.toolbarservice.utils.ToolbarRuleUtil;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class ALambdaS969S0100000_32 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(C1583930rDA c1583930rDA, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1583930rDA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(C1583940rDB c1583940rDB, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1583940rDB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(AbstractC1607590rpK abstractC1607590rpK, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC1607590rpK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(C1609110rrm c1609110rrm, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1609110rrm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(C21078917Ua c21078917Ua, int i) {
        super(2);
        this.$t = i;
        this.l0 = c21078917Ua;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(RecyclerView recyclerView, int i) {
        super(2);
        this.$t = i;
        this.l0 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS969S0100000_32(IconModelAdapter iconModelAdapter, IconModelAdapter<STATE> iconModelAdapter2) {
        super(2);
        this.$t = iconModelAdapter2;
        this.l0 = iconModelAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(LivePushInfo.Callback callback, int i) {
        super(2);
        this.$t = i;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS969S0100000_32(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, StateMachine.GraphBuilder<AbstractC1652650t00, GiftStateMachineConfig.Event, AbstractC1648580stR>.StateDefinitionBuilder<C2398101InV> stateDefinitionBuilder2) {
        super(2);
        this.$t = stateDefinitionBuilder2;
        this.l0 = stateDefinitionBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(EnterEffectProfilePreviewView enterEffectProfilePreviewView, int i) {
        super(2);
        this.$t = i;
        this.l0 = enterEffectProfilePreviewView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(TopSpeedModeManager topSpeedModeManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = topSpeedModeManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(UserInfoTabPresenter userInfoTabPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = userInfoTabPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(AbsDynamicStrategyContext absDynamicStrategyContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = absDynamicStrategyContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(BlindBoxGiftPlugin blindBoxGiftPlugin, int i) {
        super(2);
        this.$t = i;
        this.l0 = blindBoxGiftPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(LynxBannerGiftPlugin lynxBannerGiftPlugin, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxBannerGiftPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(AbsBannerGiftPlugin absBannerGiftPlugin, int i) {
        super(2);
        this.$t = i;
        this.l0 = absBannerGiftPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftMVITabView giftMVITabView, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVITabView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftOnlineReceiverMVIView giftOnlineReceiverMVIView, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftOnlineReceiverMVIView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftCounterViewHolderItem giftCounterViewHolderItem, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftCounterViewHolderItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftMVIBuffCardTopView giftMVIBuffCardTopView, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVIBuffCardTopView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftMVIDIYTopView giftMVIDIYTopView, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVIDIYTopView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftUserInfoViewState giftUserInfoViewState, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftUserInfoViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftMVIDynamicPanelViewModel giftMVIDynamicPanelViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVIDynamicPanelViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftMVITopViewModel giftMVITopViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVITopViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftMVITopicViewModel giftMVITopicViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVITopicViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftMVISeriesViewModel giftMVISeriesViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVISeriesViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftRoomCleanCacheService giftRoomCleanCacheService, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftRoomCleanCacheService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftListPanelRepository giftListPanelRepository, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftListPanelRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftListRepository giftListRepository, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftListRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(CommentWidgetAnimator commentWidgetAnimator, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentWidgetAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(ImageRecognitionTask imageRecognitionTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageRecognitionTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(InteractivitySharePublicScreenPlugin interactivitySharePublicScreenPlugin, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactivitySharePublicScreenPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(SelectedMsgBuffer selectedMsgBuffer, int i) {
        super(2);
        this.$t = i;
        this.l0 = selectedMsgBuffer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(MultiQueueWaitMessageBufferV2 multiQueueWaitMessageBufferV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = multiQueueWaitMessageBufferV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(LikeEggImagePickerDialog likeEggImagePickerDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = likeEggImagePickerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(LikeEggTemplatePreviewDialog likeEggTemplatePreviewDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = likeEggTemplatePreviewDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = booleanRef;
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
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(AnnouncementFanGroupAdapter announcementFanGroupAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = announcementFanGroupAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(RoomAuthStatus roomAuthStatus, int i) {
        super(2);
        this.$t = i;
        this.l0 = roomAuthStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS969S0100000_32(ExternalIconModelWrapper externalIconModelWrapper, ExternalIconModelWrapper<STATE> externalIconModelWrapper2) {
        super(2);
        this.$t = externalIconModelWrapper2;
        this.l0 = externalIconModelWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(TbRecordManager tbRecordManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = tbRecordManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(C1588120rJv c1588120rJv, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1588120rJv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(GiftMVICarnivalTopViewModel giftMVICarnivalTopViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = giftMVICarnivalTopViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(VideoCommentSearchFragment videoCommentSearchFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoCommentSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS969S0100000_32(DiggTabCountView diggTabCountView, int i) {
        super(2);
        this.$t = i;
        this.l0 = diggTabCountView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ImageRecognitionTask.LJI((ImageRecognitionTask) aLambdaS969S0100000_32.l0, (Bitmap) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        AbstractC1607590rpK abstractC1607590rpK = (AbstractC1607590rpK) aLambdaS969S0100000_32.l0;
        abstractC1607590rpK.LIZIZ((BaseEmoji) obj, (String) obj2, abstractC1607590rpK.LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        return Integer.valueOf(((IconModelAdapter) aLambdaS969S0100000_32.l0).registerShowTempState(((Number) obj).intValue(), ((Number) obj2).longValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        RoomAuthStatus roomAuthStatus = (RoomAuthStatus) aLambdaS969S0100000_32.l0;
        boolean z = true;
        if (iIntValue != 1) {
            z = false;
        }
        roomAuthStatus.enableGift = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ICommunityRoomAuthStatus iCommunityRoomAuthStatus = (ICommunityRoomAuthStatus) ((RoomAuthStatus) aLambdaS969S0100000_32.l0).castToOrNull(ICommunityRoomAuthStatus.class);
        if (iCommunityRoomAuthStatus != null) {
            iCommunityRoomAuthStatus.setAudioChatToText(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        GiftCounterViewHolderItem giftCounterViewHolderItem = (GiftCounterViewHolderItem) aLambdaS969S0100000_32.l0;
        return new C1652050sz2(giftCounterViewHolderItem.LJIIJJI, viewGroup, new ALambdaS837S0100000_6(giftCounterViewHolderItem, 202));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((LivePushInfo.Env) obj, "<unused var>");
        ((GiftRoomCleanCacheService) aLambdaS969S0100000_32.l0).e = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1638390sd0 on = (C1638390sd0) obj;
        C1638300scr it = (C1638300scr) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1638380scz c1638380scz = C1638380scz.LIZ;
        C1638360scx c1638360scx = C1638360scx.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1638380scz, c1638360scx);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1638380scz on = (C1638380scz) obj;
        C1638350scw it = (C1638350scw) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1638390sd0 c1638390sd0 = C1638390sd0.LIZ;
        C1638370scy c1638370scy = C1638370scy.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1638390sd0, c1638370scy);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        return ((GiftListPanelRepository) aLambdaS969S0100000_32.l0).d.h1(((Number) obj).longValue(), Integer.valueOf(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        return ((GiftListPanelRepository) aLambdaS969S0100000_32.l0).d.h1(((Number) obj).longValue(), Integer.valueOf(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        return ((GiftListPanelRepository) aLambdaS969S0100000_32.l0).d.h1(((Number) obj).longValue(), Integer.valueOf(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        return ((GiftListRepository) aLambdaS969S0100000_32.l0).h1(((Number) obj).longValue(), Integer.valueOf(((Number) obj2).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1639220seL on = (C1639220seL) obj;
        C1638460sd7 it = (C1638460sd7) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1639200seJ c1639200seJ = C1639200seJ.LIZ;
        C1639160seF c1639160seF = C1639160seF.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1639200seJ, c1639160seF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1639200seJ on = (C1639200seJ) obj;
        C1638500sdB it = (C1638500sdB) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1639230seM c1639230seM = C1639230seM.LIZ;
        C1639190seI c1639190seI = new AbstractC1639140seD() { // from class: X.0seI
        };
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1639230seM, c1639190seI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1639200seJ on = (C1639200seJ) obj;
        C1638480sd9 it = (C1638480sd9) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1639210seK c1639210seK = C1639210seK.LIZ;
        C1639170seG c1639170seG = C1639170seG.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1639210seK, c1639170seG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1639200seJ on = (C1639200seJ) obj;
        C1638490sdA it = (C1638490sdA) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1639220seL c1639220seL = C1639220seL.LIZ;
        C1639180seH c1639180seH = C1639180seH.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1639220seL, c1639180seH);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1639230seM on = (C1639230seM) obj;
        C1638480sd9 it = (C1638480sd9) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1639210seK c1639210seK = C1639210seK.LIZ;
        C1639170seG c1639170seG = C1639170seG.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1639210seK, c1639170seG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1639230seM on = (C1639230seM) obj;
        C1638490sdA it = (C1638490sdA) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1639220seL c1639220seL = C1639220seL.LIZ;
        C1639180seH c1639180seH = C1639180seH.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1639220seL, c1639180seH);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1639230seM on = (C1639230seM) obj;
        C1638460sd7 it = (C1638460sd7) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1639200seJ c1639200seJ = C1639200seJ.LIZ;
        C1639160seF c1639160seF = C1639160seF.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1639200seJ, c1639160seF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1639210seK on = (C1639210seK) obj;
        C1638490sdA it = (C1638490sdA) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1639220seL c1639220seL = C1639220seL.LIZ;
        C1639180seH c1639180seH = C1639180seH.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1639220seL, c1639180seH);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1639210seK on = (C1639210seK) obj;
        C1638460sd7 it = (C1638460sd7) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1639200seJ c1639200seJ = C1639200seJ.LIZ;
        C1639160seF c1639160seF = C1639160seF.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1639200seJ, c1639160seF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1616090s32 on = (C1616090s32) obj;
        C1591250rOy it = (C1591250rOy) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1616080s31 c1616080s31 = C1616080s31.LIZ;
        C1606390rnO c1606390rnO = C1606390rnO.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1616080s31, c1606390rnO);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1616080s31 on = (C1616080s31) obj;
        C1591270rP0 it = (C1591270rP0) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1616090s32 c1616090s32 = C1616090s32.LIZ;
        C1606400rnP c1606400rnP = C1606400rnP.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1616090s32, c1606400rnP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.Idle on = (DanmakuCarnivalManager.State.Idle) obj;
        DanmakuCarnivalManager.Event.Stop it = (DanmakuCarnivalManager.Event.Stop) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0, on);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.Start on = (DanmakuCarnivalManager.State.Start) obj;
        DanmakuCarnivalManager.Event.WarmUp it = (DanmakuCarnivalManager.Event.WarmUp) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.WarmUp warmUp = DanmakuCarnivalManager.State.WarmUp.INSTANCE;
        DanmakuCarnivalManager.SideEffect.WarmingUp warmingUp = DanmakuCarnivalManager.SideEffect.WarmingUp.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, warmUp, warmingUp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.Start on = (DanmakuCarnivalManager.State.Start) obj;
        DanmakuCarnivalManager.Event.Carnival it = (DanmakuCarnivalManager.Event.Carnival) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.InCarnival inCarnival = DanmakuCarnivalManager.State.InCarnival.INSTANCE;
        DanmakuCarnivalManager.SideEffect.InCarnival inCarnival2 = DanmakuCarnivalManager.SideEffect.InCarnival.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, inCarnival, inCarnival2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.Start on = (DanmakuCarnivalManager.State.Start) obj;
        DanmakuCarnivalManager.Event.Stop it = (DanmakuCarnivalManager.Event.Stop) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Idle idle = DanmakuCarnivalManager.State.Idle.INSTANCE;
        DanmakuCarnivalManager.SideEffect.StopCarnival stopCarnival = DanmakuCarnivalManager.SideEffect.StopCarnival.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, stopCarnival);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.WarmUp on = (DanmakuCarnivalManager.State.WarmUp) obj;
        DanmakuCarnivalManager.Event.Carnival it = (DanmakuCarnivalManager.Event.Carnival) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.InCarnival inCarnival = DanmakuCarnivalManager.State.InCarnival.INSTANCE;
        DanmakuCarnivalManager.SideEffect.InCarnival inCarnival2 = DanmakuCarnivalManager.SideEffect.InCarnival.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, inCarnival, inCarnival2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.WarmUp on = (DanmakuCarnivalManager.State.WarmUp) obj;
        DanmakuCarnivalManager.Event.Stop it = (DanmakuCarnivalManager.Event.Stop) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Idle idle = DanmakuCarnivalManager.State.Idle.INSTANCE;
        DanmakuCarnivalManager.SideEffect.StopCarnival stopCarnival = DanmakuCarnivalManager.SideEffect.StopCarnival.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, stopCarnival);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.InCarnival on = (DanmakuCarnivalManager.State.InCarnival) obj;
        DanmakuCarnivalManager.Event.StartEnd it = (DanmakuCarnivalManager.Event.StartEnd) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Ending ending = DanmakuCarnivalManager.State.Ending.INSTANCE;
        DanmakuCarnivalManager.SideEffect.EndingCarnival endingCarnival = DanmakuCarnivalManager.SideEffect.EndingCarnival.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, ending, endingCarnival);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.InCarnival on = (DanmakuCarnivalManager.State.InCarnival) obj;
        DanmakuCarnivalManager.Event.Stop it = (DanmakuCarnivalManager.Event.Stop) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Idle idle = DanmakuCarnivalManager.State.Idle.INSTANCE;
        DanmakuCarnivalManager.SideEffect.StopCarnival stopCarnival = DanmakuCarnivalManager.SideEffect.StopCarnival.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, stopCarnival);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.Countdown on = (DanmakuCarnivalManager.State.Countdown) obj;
        DanmakuCarnivalManager.Event.StartEnd it = (DanmakuCarnivalManager.Event.StartEnd) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Ending ending = DanmakuCarnivalManager.State.Ending.INSTANCE;
        DanmakuCarnivalManager.SideEffect.EndingCarnival endingCarnival = DanmakuCarnivalManager.SideEffect.EndingCarnival.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, ending, endingCarnival);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.Countdown on = (DanmakuCarnivalManager.State.Countdown) obj;
        DanmakuCarnivalManager.Event.Stop it = (DanmakuCarnivalManager.Event.Stop) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Idle idle = DanmakuCarnivalManager.State.Idle.INSTANCE;
        DanmakuCarnivalManager.SideEffect.StopCarnival stopCarnival = DanmakuCarnivalManager.SideEffect.StopCarnival.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, stopCarnival);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.Ending on = (DanmakuCarnivalManager.State.Ending) obj;
        DanmakuCarnivalManager.Event.End it = (DanmakuCarnivalManager.Event.End) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Idle idle = DanmakuCarnivalManager.State.Idle.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.Ending on = (DanmakuCarnivalManager.State.Ending) obj;
        DanmakuCarnivalManager.Event.Stop it = (DanmakuCarnivalManager.Event.Stop) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Idle idle = DanmakuCarnivalManager.State.Idle.INSTANCE;
        DanmakuCarnivalManager.SideEffect.StopCarnival stopCarnival = DanmakuCarnivalManager.SideEffect.StopCarnival.INSTANCE;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, stopCarnival);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ((VideoCommentSearchFragment) aLambdaS969S0100000_32.l0).checkRecyclerViewItemVisibleWhileVisibleRangeChange(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ((CommentWidgetAnimator) aLambdaS969S0100000_32.l0).LJII.LIZIZ(((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ((CommentWidgetAnimator) aLambdaS969S0100000_32.l0).LJII.LIZIZ(((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        IItemShareMessage message = (IItemShareMessage) obj;
        Context context = (Context) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(context, "context");
        ((InteractivitySharePublicScreenPlugin) aLambdaS969S0100000_32.l0).LJIJ(message, context);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        return Integer.valueOf(((ExternalIconModelWrapper) aLambdaS969S0100000_32.l0).LJIILL(((Number) obj).intValue(), ((Number) obj2).longValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C0AHN c0ahn = (C0AHN) obj;
        Throwable th = (Throwable) obj2;
        if (c0ahn == null) {
            C21078917Ua c21078917Ua = (C21078917Ua) aLambdaS969S0100000_32.l0;
            Intrinsics.checkNotNull(th);
            c21078917Ua.LIZJ(th);
        } else {
            C21078917Ua c21078917Ua2 = (C21078917Ua) aLambdaS969S0100000_32.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gold coin url: ");
            sb.append(c0ahn.LIZ);
            c21078917Ua2.LIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        RoomAuthStatus.Style style = (RoomAuthStatus.Style) obj2;
        RoomAuthStatus roomAuthStatus = (RoomAuthStatus) aLambdaS969S0100000_32.l0;
        if (iIntValue != 2) {
            z = true;
        } else {
            z = false;
        }
        roomAuthStatus.enableDigg = z;
        if (roomAuthStatus.roomAuthSpecialStyle == null) {
            roomAuthStatus.roomAuthSpecialStyle = new RoomAuthStatus.RoomAuthSpecialStyle();
        }
        ((RoomAuthStatus) aLambdaS969S0100000_32.l0).roomAuthSpecialStyle.likeStyle = style;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        String strategyName = (String) obj;
        C1594080rTX strategyResult = (C1594080rTX) obj2;
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        Intrinsics.checkNotNullParameter(strategyResult, "strategyResult");
        MutableProperty mutableProperty = (MutableProperty) ((LinkedHashMap) ((AbsDynamicStrategyContext) aLambdaS969S0100000_32.l0).d).get(strategyName);
        if (mutableProperty != null) {
            mutableProperty.LIZJ(strategyResult);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        InterfaceC1642120sj1 service = (InterfaceC1642120sj1) obj2;
        Intrinsics.checkNotNullParameter(service, "service");
        if (((Boolean) obj).booleanValue()) {
            AbstractC1642150sj4 abstractC1642150sj4LJJI = ((LynxBannerGiftPlugin) aLambdaS969S0100000_32.l0).LJJI();
            if (!service.isAdded() && abstractC1642150sj4LJJI != null) {
                service.LIZ(abstractC1642150sj4LJJI.LIZLLL);
            }
        } else {
            service.remove();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ILiveCellularService iLiveCellularService;
        LivePushInfo.Env env = (LivePushInfo.Env) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(env, "env");
        if (!((Ref.BooleanRef) aLambdaS969S0100000_32.l0).element && (iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class)) != null) {
            iLiveCellularService.LJIILJJIL(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648110ssg on = (C1648110ssg) obj;
        C1647990ssU it = (C1647990ssU) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1648610stU c1648610stU = new C1648610stU(it.LJFF, false);
        C1648670sta c1648670sta = C1648670sta.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648610stU, c1648670sta);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648610stU on = (C1648610stU) obj;
        C1647990ssU it = (C1647990ssU) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1648610stU c1648610stU = new C1648610stU(it.LJFF, false);
        C1648670sta c1648670sta = C1648670sta.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648610stU, c1648670sta);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648610stU on = (C1648610stU) obj;
        C1648070ssc it = (C1648070ssc) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1648600stT c1648600stT = new C1648600stT(it.LIZIZ, true);
        C1648660stZ c1648660stZ = C1648660stZ.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648600stT, c1648660stZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648610stU on = (C1648610stU) obj;
        C1648090sse it = (C1648090sse) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1648600stT c1648600stT = new C1648600stT(on.LIZ, false);
        C1648660stZ c1648660stZ = C1648660stZ.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648600stT, c1648660stZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648610stU on = (C1648610stU) obj;
        C1648030ssY it = (C1648030ssY) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C1647950ssQ c1647950ssQ = on.LIZ;
        C1647950ssQ c1647950ssQLIZ = null;
        if (c1647950ssQ != null) {
            c1647950ssQLIZ = C1647950ssQ.LIZ(c1647950ssQ, null, it.LIZIZ, it.LIZJ, 27);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1648610stU c1648610stU = new C1648610stU(c1647950ssQLIZ, false);
        C1648640stX c1648640stX = new C1648640stX(it.LIZLLL);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648610stU, c1648640stX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648600stT on = (C1648600stT) obj;
        C1647990ssU it = (C1647990ssU) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = it.LJ;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1648610stU c1648610stU = new C1648610stU(it.LJFF, z);
        C1648670sta c1648670sta = C1648670sta.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648610stU, c1648670sta);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648600stT on = (C1648600stT) obj;
        C1648070ssc it = (C1648070ssc) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1648600stT c1648600stT = new C1648600stT(it.LIZIZ, true);
        C1648660stZ c1648660stZ = C1648660stZ.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648600stT, c1648660stZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648570stQ on = (C1648570stQ) obj;
        C1647780ss9 it = (C1647780ss9) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1648570stQ c1648570stQ = new C1648570stQ(0, MapsKt__MapsKt.emptyMap(), true);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648570stQ, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        LivePushInfo.Env env = (LivePushInfo.Env) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(env, "env");
        if (((Ref.BooleanRef) aLambdaS969S0100000_32.l0).element) {
            ToastUtil.centerToast("已取消切换");
        } else {
            C1621250sBM.LIZIZ(true);
            TopSpeedModeManager.LJIIIZ.LJFF.LIZJ(Boolean.TRUE);
            C1618960s7f.LIZIZ("topspeed_mode_on_off", "auto", true);
            TopSpeedPushHelper.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((ViewGroup) obj, "<unused var>");
        View viewInflate = LayoutInflater.from(((GiftOnlineReceiverMVIView) aLambdaS969S0100000_32.l0).LJII).inflate(R.layout.__res_0x7f0d381d, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C1651900syn(viewInflate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(((GiftMVIBuffCardTopView) aLambdaS969S0100000_32.l0).LJII).inflate(R.layout.__res_0x7f0d380b, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C1651920syp(viewInflate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((ViewGroup) obj, "<unused var>");
        final View viewInflate = LayoutInflater.from(((GiftMVIDIYTopView) aLambdaS969S0100000_32.l0).LJII).inflate(R.layout.__res_0x7f0d3807, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new BaseMVIListItem<GiftDIYCardItem, GiftAction>(viewInflate) { // from class: X.0syl
            public IImageModel LJIIJJI;
            public final TextView LJIIL;
            public final TextView LJIILIIL;
            public final HSImageView LJIILJJIL;
            public final HSImageView LJIILL;
            public final HSImageView LJIILLIIL;
            public final View LJIIZILJ;
            public final TextView LJIJ;

            @Override // com.bytedance.android.anya.BaseMVIView
            public final void LJIIIIZZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewInflate, new GiftDIYCardItem());
                Intrinsics.checkNotNullParameter(viewInflate, "inflateView");
                this.LJIIJJI = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.qfh);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.zc8);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LJIILIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.f_m_res_0x7f0a2cf1);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LJIILJJIL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.xqg);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                this.LJIILL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.f_n_res_0x7f0a2cf2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                this.LJIILLIIL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.vy0);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                this.LJIIZILJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.c51);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                this.LJIJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            }

            @Override // com.bytedance.android.anya.BaseMVIView
            public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
                Float fLIZJ;
                int iFloatValue;
                Float fLIZLLL;
                int iFloatValue2;
                int iFloatValue3;
                int iFloatValue4;
                int iFloatValue5;
                int iFloatValue6;
                CardLockInfo lockInfo;
                CardLockInfo lockInfo2;
                GiftDIYCardItem state = (GiftDIYCardItem) mVIState;
                Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
                Intrinsics.checkNotNullParameter(state, "state");
                InterfaceC21118517ds<GiftDIYCardItem, IImageModel> giftIcon = state.getGiftIcon();
                Object objLIZ = c21111217ch.LIZJ.LIZ(giftIcon);
                if (objLIZ != null) {
                    c21111217ch.LIZIZ.LIZ.invoke(giftIcon);
                    this.LJIIJJI = (IImageModel) objLIZ;
                }
                InterfaceC21118517ds<GiftDIYCardItem, DIYGiftCardInfo> diyCardInfo = state.getDiyCardInfo();
                Object objLIZ2 = c21111217ch.LIZJ.LIZ(diyCardInfo);
                if (objLIZ2 != null) {
                    c21111217ch.LIZIZ.LIZ.invoke(diyCardInfo);
                    DIYGiftCardInfo dIYGiftCardInfo = (DIYGiftCardInfo) objLIZ2;
                    String mainText = dIYGiftCardInfo.getMainText();
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                    if (mainText != null && (!TextUtils.isEmpty(mainText))) {
                        this.LJIIL.setText(mainText);
                    }
                    String subText = dIYGiftCardInfo.getSubText();
                    if (subText != null && (!TextUtils.isEmpty(subText))) {
                        this.LJIILIIL.setText(subText);
                    }
                    CardLockInfo lockInfo3 = dIYGiftCardInfo.getLockInfo();
                    if (lockInfo3 == null || Integer.valueOf(lockInfo3.getLockStatus()) == null || (((lockInfo = dIYGiftCardInfo.getLockInfo()) != null && lockInfo.getLockStatus() == CardLockInfo.Companion.LockStatus.UNKNOWN.getV()) || ((lockInfo2 = dIYGiftCardInfo.getLockInfo()) != null && lockInfo2.getLockStatus() == CardLockInfo.Companion.LockStatus.UNLOCKED.getV()))) {
                        this.LJIILJJIL.setAlpha(1.0f);
                        C1638160scd.LIZLLL(this.LJIILLIIL);
                    } else {
                        this.LJIILJJIL.setAlpha(0.3f);
                        C1638160scd.LJ(this.LJIILLIIL);
                    }
                    if ((dIYGiftCardInfo instanceof DIYGiftCardLocalInfo) && !TextUtils.isEmpty(((DIYGiftCardLocalInfo) dIYGiftCardInfo).getLocalIconBitmap())) {
                        try {
                            byte[] bArrDecode = Base64.decode(((DIYGiftCardLocalInfo) dIYGiftCardInfo).getLocalIconBitmap(), 0);
                            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
                            C1652470szi giftToolbarFrame = ((DIYGiftCardLocalInfo) dIYGiftCardInfo).getGiftToolbarFrame();
                            if (giftToolbarFrame != null) {
                                Float fLIZJ2 = giftToolbarFrame.LIZJ();
                                if ((fLIZJ2 == null || ((int) fLIZJ2.floatValue()) >= 0) && (fLIZJ = giftToolbarFrame.LIZJ()) != null) {
                                    iFloatValue = (int) fLIZJ.floatValue();
                                } else {
                                    iFloatValue = 0;
                                }
                                Float fLIZLLL2 = giftToolbarFrame.LIZLLL();
                                if ((fLIZLLL2 == null || ((int) fLIZLLL2.floatValue()) >= 0) && (fLIZLLL = giftToolbarFrame.LIZLLL()) != null) {
                                    iFloatValue2 = (int) fLIZLLL.floatValue();
                                } else {
                                    iFloatValue2 = 0;
                                }
                                Float fLIZIZ = giftToolbarFrame.LIZIZ();
                                if (fLIZIZ != null) {
                                    iFloatValue3 = (int) fLIZIZ.floatValue();
                                } else {
                                    iFloatValue3 = 0;
                                }
                                if (iFloatValue3 + iFloatValue <= bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getWidth()) {
                                    Float fLIZ = giftToolbarFrame.LIZ();
                                    if (fLIZ != null) {
                                        iFloatValue4 = (int) fLIZ.floatValue();
                                    } else {
                                        iFloatValue4 = 0;
                                    }
                                    if (iFloatValue4 + iFloatValue2 <= bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight()) {
                                        Float fLIZIZ2 = giftToolbarFrame.LIZIZ();
                                        if (fLIZIZ2 != null) {
                                            iFloatValue5 = (int) fLIZIZ2.floatValue();
                                        } else {
                                            iFloatValue5 = 0;
                                        }
                                        Float fLIZ2 = giftToolbarFrame.LIZ();
                                        if (fLIZ2 != null) {
                                            iFloatValue6 = (int) fLIZ2.floatValue();
                                        } else {
                                            iFloatValue6 = 0;
                                        }
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, iFloatValue, iFloatValue2, iFloatValue5, iFloatValue6, null, false);
                                    }
                                }
                            }
                            HSImageView hSImageView = this.LJIILJJIL;
                            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                            }
                            hSImageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.diy3", "app1diycari", "java/lang/Exception", ProfileManager.VERSION);
                            ImageLoader.LJFF(this.LJIILJJIL, this.LJIIJJI);
                        }
                    } else if (dIYGiftCardInfo.getIconImg() != null) {
                        ImageLoader.LJFF(this.LJIILJJIL, dIYGiftCardInfo.getIconImg());
                    } else {
                        ImageLoader.LJFF(this.LJIILJJIL, this.LJIIJJI);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIZ, new ACListenerS43S0100000_6(this, 253));
                }
                InterfaceC21118517ds<GiftDIYCardItem, Boolean> selected = state.getSelected();
                Object objLIZ3 = c21111217ch.LIZJ.LIZ(selected);
                if (objLIZ3 != null) {
                    c21111217ch.LIZIZ.LIZ.invoke(selected);
                    if (((Boolean) objLIZ3).booleanValue()) {
                        C1638160scd.LJ(this.LJIILL);
                    } else {
                        C1638160scd.LIZLLL(this.LJIILL);
                    }
                }
                InterfaceC21118517ds<GiftDIYCardItem, Boolean> showRemindDot = state.getShowRemindDot();
                Object objLIZ4 = c21111217ch.LIZJ.LIZ(showRemindDot);
                if (objLIZ4 != null) {
                    c21111217ch.LIZIZ.LIZ.invoke(showRemindDot);
                    if (((Boolean) objLIZ4).booleanValue()) {
                        C1638160scd.LJ(this.LJIIZILJ);
                    } else {
                        C1638160scd.LIZLLL(this.LJIIZILJ);
                    }
                }
                InterfaceC21118517ds<GiftDIYCardItem, String> expireTime = state.getExpireTime();
                Object objLIZ5 = c21111217ch.LIZJ.LIZ(expireTime);
                if (objLIZ5 != null) {
                    c21111217ch.LIZIZ.LIZ.invoke(expireTime);
                    String str = (String) objLIZ5;
                    if (str.length() > 0) {
                        C1638160scd.LJ(this.LJIJ);
                        this.LJIJ.setText(str);
                    } else {
                        C1638160scd.LIZLLL(this.LJIJ);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP currentSearchKeyword = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(currentSearchKeyword, "currentSearchKeyword");
        if (TextUtils.isEmpty((CharSequence) currentSearchKeyword.LIZ())) {
            GiftMVITopViewModel giftMVITopViewModel = (GiftMVITopViewModel) aLambdaS969S0100000_32.l0;
            giftMVITopViewModel.Z = null;
            giftMVITopViewModel.H0 = null;
            giftMVITopViewModel.LJJJJJL(false, UpdateTopViewSource.SELECT_GIFT, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.LIZ(), it.LIZIZ()) && !C1646760sqV.LIZ()) {
            ((GiftMVITopicViewModel) aLambdaS969S0100000_32.l0).LJJIIJZLJL(new ShowTopicView(((Boolean) it.LIZ()).booleanValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.LIZ()).intValue() != -1) {
            ((GiftMVITopicViewModel) aLambdaS969S0100000_32.l0).u.LJJI(((Number) it.LIZ()).intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        LivePushInfo.Env env = (LivePushInfo.Env) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(env, "env");
        if (((Ref.BooleanRef) aLambdaS969S0100000_32.l0).element) {
            ToastUtil.centerToast("已取消切换");
        } else {
            C1621250sBM.LIZIZ(true);
            TopSpeedModeManager.LJIIIZ.LJFF.LIZJ(Boolean.TRUE);
            C1618960s7f.LIZIZ("topspeed_mode_on_off", "auto", true);
            TopSpeedPushHelper.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC21118517ds<GiftUserInfoViewState, PayGrade> payGrade = ((GiftUserInfoViewState) aLambdaS969S0100000_32.l0).getPayGrade();
        Object objLIZ = it.LIZ();
        select.getClass();
        C1651970syu.LJIIIZ(payGrade, objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        C21201417rF.LIZ.getClass();
        if (!C21201417rF.LJJIII.getRefreshSelectExtraOpt()) {
            ((GiftMVICarnivalTopViewModel) aLambdaS969S0100000_32.l0).v.LJIILL(((C968120bBv) data.LIZ()).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP data = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(data, "data");
        ((GiftMVISeriesViewModel) aLambdaS969S0100000_32.l0).x.LJIILL(((C968120bBv) data.LIZ()).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        Function2<LivePushInfo.Env, Boolean, Unit> function2LIZJ;
        LivePushInfo.Env env = (LivePushInfo.Env) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(env, "env");
        LivePushInfo.Callback callback = (LivePushInfo.Callback) aLambdaS969S0100000_32.l0;
        if (callback != null && (function2LIZJ = callback.LIZJ()) != null) {
            function2LIZJ.invoke(env, Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648550stO on = (C1648550stO) obj;
        C1649150suM it = (C1649150suM) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        IBaseUser iBaseUser = on.LIZ;
        IBaseUser iBaseUser2 = on.LIZIZ;
        Map<Integer, C1648300ssz> map = on.LIZJ;
        it.getClass();
        C1648550stO c1648550stO = new C1648550stO(iBaseUser, iBaseUser2, map, null, false, ReceiverType.AllMic);
        C1648660stZ c1648660stZ = C1648660stZ.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648550stO, c1648660stZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1648350st4 on = (C1648350st4) obj;
        C1649150suM it = (C1649150suM) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        IBaseUser iBaseUser = on.LIZ;
        IBaseUser iBaseUser2 = on.LIZIZ;
        Map<Integer, C1648300ssz> map = on.LIZJ;
        it.getClass();
        C1648350st4 c1648350st4 = new C1648350st4(iBaseUser, iBaseUser2, map, null, false, ReceiverType.AllMic);
        C1648660stZ c1648660stZ = C1648660stZ.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648350st4, c1648660stZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.Idle on = (DanmakuCarnivalManager.State.Idle) obj;
        DanmakuCarnivalManager.Event.Start event = (DanmakuCarnivalManager.Event.Start) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(event, "event");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Start start = DanmakuCarnivalManager.State.Start.INSTANCE;
        DanmakuCarnivalManager.SideEffect.Started started = new DanmakuCarnivalManager.SideEffect.Started(event.getMsg());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, start, started);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        DanmakuCarnivalManager.State.InCarnival on = (DanmakuCarnivalManager.State.InCarnival) obj;
        DanmakuCarnivalManager.Event.Countdown event = (DanmakuCarnivalManager.Event.Countdown) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(event, "event");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        DanmakuCarnivalManager.State.Countdown countdown = DanmakuCarnivalManager.State.Countdown.INSTANCE;
        DanmakuCarnivalManager.SideEffect.StartCountdown startCountdown = new DanmakuCarnivalManager.SideEffect.StartCountdown(event.getDirectIn());
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, countdown, startCountdown);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        TextView show = (TextView) obj;
        View hide = (View) obj2;
        Intrinsics.checkNotNullParameter(show, "show");
        Intrinsics.checkNotNullParameter(hide, "hide");
        show.setText("");
        show.setAlpha(0.0f);
        hide.setAlpha(1.0f);
        AbstractC1609490rsO abstractC1609490rsO = ((UserInfoTabPresenter) aLambdaS969S0100000_32.l0).o;
        if (abstractC1609490rsO != null) {
            abstractC1609490rsO.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        float f;
        int iIntValue = ((Number) obj2).intValue();
        CommentWidgetAnimator commentWidgetAnimator = (CommentWidgetAnimator) aLambdaS969S0100000_32.l0;
        if (commentWidgetAnimator.LJIIIIZZ == 0) {
            f = 0.3f;
        } else {
            f = 1.0f;
        }
        float f2 = iIntValue;
        commentWidgetAnimator.LJII.setAlpha((int) (f * f2));
        View view = ((CommentWidgetAnimator) aLambdaS969S0100000_32.l0).LIZJ;
        if (view != null) {
            view.setAlpha(f2 / 255);
        }
        View view2 = ((CommentWidgetAnimator) aLambdaS969S0100000_32.l0).LIZIZ;
        if (view2 != null) {
            view2.setAlpha(f2 / 255);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        float f;
        int iIntValue = ((Number) obj2).intValue();
        CommentWidgetAnimator commentWidgetAnimator = (CommentWidgetAnimator) aLambdaS969S0100000_32.l0;
        if (commentWidgetAnimator.LJIIIIZZ == 0) {
            f = 0.3f;
        } else {
            f = 1.0f;
        }
        float f2 = iIntValue;
        commentWidgetAnimator.LJII.setAlpha((int) (f * f2));
        View view = ((CommentWidgetAnimator) aLambdaS969S0100000_32.l0).LIZJ;
        if (view != null) {
            view.setAlpha(f2 / 255);
        }
        View view2 = ((CommentWidgetAnimator) aLambdaS969S0100000_32.l0).LIZIZ;
        if (view2 != null) {
            view2.setAlpha(f2 / 255);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        PointF pointF;
        View view = (View) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        if (view != null && (pointF = ((C1609110rrm) aLambdaS969S0100000_32.l0).e) != null) {
            float height = pointF.y - (view.getHeight() / 2);
            C1609110rrm c1609110rrm = (C1609110rrm) aLambdaS969S0100000_32.l0;
            view.setY(((height - (c1609110rrm.f / 2)) - c1609110rrm.g) - fFloatValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        PointF pointF;
        View view = (View) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        if (view != null && (pointF = ((DiggTabCountView) aLambdaS969S0100000_32.l0).e) != null) {
            float height = pointF.y - (view.getHeight() / 2);
            DiggTabCountView diggTabCountView = (DiggTabCountView) aLambdaS969S0100000_32.l0;
            view.setY(((height - (diggTabCountView.g / 2)) - diggTabCountView.f) - fFloatValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        InterfaceC1588040rJn interfaceC1588040rJn;
        AbstractC1587520rIx absTextMessage = (AbstractC1587520rIx) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(absTextMessage, "absTextMessage");
        T t2 = absTextMessage.LIZIZ;
        if ((t2 instanceof InterfaceC1588040rJn) && (interfaceC1588040rJn = (InterfaceC1588040rJn) t2) != null) {
            interfaceC1588040rJn.setStatusInfo((C2582509xU) ((C1588120rJv) aLambdaS969S0100000_32.l0).f.get((Object) Long.valueOf(absTextMessage.LJIILLIIL())));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        AbstractC1587520rIx<?> added = (AbstractC1587520rIx) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(added, "added");
        ((MultiQueueWaitMessageBufferV2) aLambdaS969S0100000_32.l0).LJIILL(added);
        if (list != null) {
            MultiQueueWaitMessageBufferV2 multiQueueWaitMessageBufferV2 = (MultiQueueWaitMessageBufferV2) aLambdaS969S0100000_32.l0;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                multiQueueWaitMessageBufferV2.LJIILLIIL((AbstractC1587520rIx) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        AbstractC1587520rIx<?> added = (AbstractC1587520rIx) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(added, "added");
        ((MultiQueueWaitMessageBufferV2) aLambdaS969S0100000_32.l0).LJIILL(added);
        if (list != null) {
            MultiQueueWaitMessageBufferV2 multiQueueWaitMessageBufferV2 = (MultiQueueWaitMessageBufferV2) aLambdaS969S0100000_32.l0;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                multiQueueWaitMessageBufferV2.LJIILLIIL((AbstractC1587520rIx) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        AbstractC1587520rIx<?> added = (AbstractC1587520rIx) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(added, "added");
        ((MultiQueueWaitMessageBufferV2) aLambdaS969S0100000_32.l0).LJIILL(added);
        if (list != null) {
            MultiQueueWaitMessageBufferV2 multiQueueWaitMessageBufferV2 = (MultiQueueWaitMessageBufferV2) aLambdaS969S0100000_32.l0;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                multiQueueWaitMessageBufferV2.LJIILLIIL((AbstractC1587520rIx) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        AbstractC1587520rIx<?> added = (AbstractC1587520rIx) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(added, "added");
        ((MultiQueueWaitMessageBufferV2) aLambdaS969S0100000_32.l0).LJIILL(added);
        if (list != null) {
            MultiQueueWaitMessageBufferV2 multiQueueWaitMessageBufferV2 = (MultiQueueWaitMessageBufferV2) aLambdaS969S0100000_32.l0;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                multiQueueWaitMessageBufferV2.LJIILLIIL((AbstractC1587520rIx) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String path = (String) obj2;
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("image");
        sb.append(iIntValue);
        sb.append(" selected, path: ");
        sb.append(path);
        ALogger.d("LikeEggImagePickerDialog", StringBuilderCache.release(sb));
        ((LikeEggImagePickerDialog) aLambdaS969S0100000_32.l0).dismiss();
        Function1<? super String, Unit> function1 = ((LikeEggImagePickerDialog) aLambdaS969S0100000_32.l0).mClickAction;
        if (function1 != null) {
            function1.invoke(path);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        IImageModel imageModel = (IImageModel) obj2;
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        ((LikeEggTemplatePreviewDialog) aLambdaS969S0100000_32.l0).getMLayoutManager().smoothScrollToPosition(((LikeEggTemplatePreviewDialog) aLambdaS969S0100000_32.l0).mRecyclerView, new RecyclerView.State(), iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        Integer numValueOf;
        AbstractC1622330sD6 abstractC1622330sD6 = (AbstractC1622330sD6) obj;
        DataCenter dataCenter = ((TbRecordManager) aLambdaS969S0100000_32.l0).LIZIZ;
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) obj2).LIZLLL();
        Integer numValueOf2 = null;
        if (toolbarMatchInterfaceLIZLLL != null) {
            numValueOf = Integer.valueOf(toolbarMatchInterfaceLIZLLL.getComponentGroupId());
        } else {
            numValueOf = null;
        }
        int iLIZ = new ToolbarRuleUtil.Rule(dataCenter).LIZ(numValueOf);
        DataCenter dataCenter2 = ((TbRecordManager) aLambdaS969S0100000_32.l0).LIZIZ;
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL2 = abstractC1622330sD6.LIZLLL();
        if (toolbarMatchInterfaceLIZLLL2 != null) {
            numValueOf2 = Integer.valueOf(toolbarMatchInterfaceLIZLLL2.getComponentGroupId());
        }
        return Integer.valueOf(new ToolbarRuleUtil.Rule(dataCenter2).LIZ(numValueOf2) - iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C0AYD c0ayd;
        Pair pair = (Pair) obj;
        InterfaceC1642120sj1 service = (InterfaceC1642120sj1) obj2;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        Intrinsics.checkNotNullParameter(service, "service");
        Object first = pair.getFirst();
        Boolean bool = (Boolean) pair.getSecond();
        Long l = null;
        if (bool.booleanValue()) {
            C1641250shc c1641250shcLJJ = ((BlindBoxGiftPlugin) aLambdaS969S0100000_32.l0).LJJ();
            if (!service.isAdded()) {
                if (c1641250shcLJJ != null) {
                    service.LIZ(c1641250shcLJJ.LIZLLL);
                    c0ayd = c1641250shcLJJ.LJFF;
                    l = c1641250shcLJJ.LJIIJ;
                }
                c0ayd = null;
            } else if (c1641250shcLJJ != null) {
                c0ayd = c1641250shcLJJ.LJFF;
                l = c1641250shcLJJ.LJIIJ;
            } else {
                c0ayd = null;
            }
            Intrinsics.checkNotNull(bool);
            C1641230sha.LIZJ(c0ayd, l, bool.booleanValue());
        } else {
            if (!Intrinsics.areEqual(first, Boolean.FALSE) && !bool.booleanValue()) {
                Intrinsics.checkNotNull(bool);
                C1641230sha.LIZJ(null, null, bool.booleanValue());
            }
            service.remove();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C2398101InV on = (C2398101InV) obj;
        C1649190suQ it = (C1649190suQ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        long jLIZJ = on.LIZ.LIZJ();
        it.getClass();
        if (jLIZJ != 0) {
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0, on);
        }
        AbsPanel<?> absPanel = on.LIZ;
        absPanel.LIZIZ = null;
        absPanel.LIZJ = null;
        absPanel.LJFF = AbsPanel.GiftPanelIconSource.GIFT_LIST;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1652640szz c1652640szz = new C1652640szz(absPanel, 0);
        C1648660stZ c1648660stZ = C1648660stZ.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1652640szz, c1648660stZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        boolean z;
        List<IGiftPage> list;
        C1648600stT on = (C1648600stT) obj;
        C1648030ssY it = (C1648030ssY) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C1647950ssQ c1647950ssQ = on.LIZ;
        C1647950ssQ c1647950ssQLIZ = null;
        if (c1647950ssQ != null) {
            c1647950ssQLIZ = C1647950ssQ.LIZ(c1647950ssQ, null, it.LIZIZ, it.LIZJ, 27);
        }
        C1647950ssQ c1647950ssQ2 = on.LIZ;
        boolean z2 = true;
        if (c1647950ssQ2 != null && (list = c1647950ssQ2.LIZ) != null && (!list.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1648600stT c1648600stT = new C1648600stT(c1647950ssQLIZ, true);
        if (!z) {
            z2 = it.LIZLLL;
        }
        C1648640stX c1648640stX = new C1648640stX(z2);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648600stT, c1648640stX);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS969S0100000_32 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            java.lang.Number r7 = (java.lang.Number) r7
            r7.intValue()
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftTabViewHolder r4 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftTabViewHolder
            java.lang.Object r3 = r5.l0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView r3 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView) r3
            r3.getClass()
            X.0svq r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService.j
            r2 = 2131573795(0x7f0d3c23, float:1.877334E38)
            android.view.View r1 = X.C1650220sw5.LIZ(r2)
            if (r1 == 0) goto L35
            X.0sw4 r0 = X.C1650210sw4.LIZ
            r0.getClass()
            boolean r0 = X.C1650210sw4.LIZ()
            if (r0 == 0) goto L35
        L2b:
            java.lang.Object r0 = r5.l0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView) r0
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.LJIILIIL
            r4.<init>(r1, r0)
            return r4
        L35:
            android.content.Context r0 = r3.LJII
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 0
            android.view.View r1 = r1.inflate(r2, r0)
            java.lang.String r0 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS969S0100000_32.invoke$30(kotlin.jvm.internal.ALambdaS969S0100000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        long id;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AKl1;
        String bannerScheme;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AKl12;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        IGift iGiftLJIIJ = ((GiftMVIDynamicPanelViewModel) aLambdaS969S0100000_32.l0).w.LJIIJ();
        GiftExtraRepo giftExtraRepo = ((GiftMVIDynamicPanelViewModel) aLambdaS969S0100000_32.l0).x;
        if (iGiftLJIIJ != null) {
            id = iGiftLJIIJ.getId();
        } else {
            id = 0;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(id);
        if (giftExtraInfoLJIIJ != null && C1639930sfU.LIZ(giftExtraInfoLJIIJ.getBannerGiftInfo()) && iGiftLJIIJ != null && (bannerScheme = iGiftLJIIJ.getBannerScheme()) != null && C1639930sfU.LIZ(bannerScheme)) {
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1616790s4AKl12 = giftContextLIZIZ.kl1()) != null) {
                interfaceC1616790s4AKl12.LIZ(Boolean.FALSE);
            }
        } else {
            GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ2 != null && (interfaceC1616790s4AKl1 = giftContextLIZIZ2.kl1()) != null) {
                interfaceC1616790s4AKl1.LIZ(Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((GiftMVIDynamicPanelViewModel) aLambdaS969S0100000_32.l0).N.LJIIJJI() && ((GiftMVIDynamicPanelViewModel) aLambdaS969S0100000_32.l0).w.LJIILIIL() == 17 && ((Boolean) it.LIZ()).booleanValue()) {
            ((GiftMVIDynamicPanelViewModel) aLambdaS969S0100000_32.l0).LJJIL(false, UpdateTopViewSource.OTHERS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) throws NumberFormatException {
        AbstractC1652020syz abstractC1652020syz;
        boolean zM2;
        int iIntValue = ((Number) obj).intValue();
        AbsPanel panel = (AbsPanel) obj2;
        Intrinsics.checkNotNullParameter(panel, "panel");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((RecyclerView) aLambdaS969S0100000_32.l0).findViewHolderForAdapterPosition(iIntValue);
        if (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC1652020syz) {
            abstractC1652020syz = (AbstractC1652020syz) viewHolderFindViewHolderForAdapterPosition;
        } else {
            abstractC1652020syz = null;
        }
        boolean z = false;
        if (abstractC1652020syz != null) {
            zM2 = abstractC1652020syz.m2();
        } else {
            zM2 = false;
        }
        T t2 = panel.LJII;
        if (t2 instanceof IGift) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            if (((IGift) t2).getBizType() == 2) {
                z = true;
            }
        }
        long jLIZJ = panel.LIZJ();
        boolean z2 = panel.LJII instanceof IGift;
        AbsPanel.GiftPanelIconSource giftPanelIconSource = panel.LJFF;
        Intrinsics.checkNotNullExpressionValue(giftPanelIconSource, "getGiftPanelIconSource(...)");
        C1645650soi.LJJIIZ(jLIZJ, z2, iIntValue, zM2, giftPanelIconSource, panel.LIZJ, panel.LIZIZ, false, C1648520stL.LJIIL(), z);
        C1645650soi.LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) throws NumberFormatException {
        AbstractC1652020syz abstractC1652020syz;
        boolean zM2;
        boolean z;
        IGift iGift;
        GiftPreviewInfo giftPreviewInfo;
        int iIntValue = ((Number) obj).intValue();
        AbsPanel panel = (AbsPanel) obj2;
        Intrinsics.checkNotNullParameter(panel, "panel");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((RecyclerView) aLambdaS969S0100000_32.l0).findViewHolderForAdapterPosition(iIntValue);
        if (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC1652020syz) {
            abstractC1652020syz = (AbstractC1652020syz) viewHolderFindViewHolderForAdapterPosition;
        } else {
            abstractC1652020syz = null;
        }
        boolean z2 = false;
        if (abstractC1652020syz != null) {
            zM2 = abstractC1652020syz.m2();
        } else {
            zM2 = false;
        }
        T t2 = panel.LJII;
        if ((t2 instanceof IGift) && (iGift = (IGift) t2) != null && (giftPreviewInfo = iGift.getGiftPreviewInfo()) != null && giftPreviewInfo.getLockStatus() == GiftPreviewInfo.UNLOCKED) {
            z = true;
        } else {
            z = false;
        }
        T t3 = panel.LJII;
        if (t3 instanceof IGift) {
            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            if (((IGift) t3).getBizType() == 2) {
                z2 = true;
            }
        }
        long jLIZJ = panel.LIZJ();
        boolean z3 = panel.LJII instanceof IGift;
        AbsPanel.GiftPanelIconSource giftPanelIconSource = panel.LJFF;
        Intrinsics.checkNotNullExpressionValue(giftPanelIconSource, "getGiftPanelIconSource(...)");
        C1645650soi.LJJIIZ(jLIZJ, z3, iIntValue, zM2, giftPanelIconSource, panel.LIZJ, panel.LIZIZ, z, C1648290ssy.LJIIZILJ(), z2);
        C1645650soi.LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        AnnouncementFanGroupViewHolder view = (AnnouncementFanGroupViewHolder) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            ((AnnouncementFanGroupAdapter) aLambdaS969S0100000_32.l0).d.invoke(((ArrayList) ((AnnouncementFanGroupAdapter) aLambdaS969S0100000_32.l0).c).get(iIntValue));
            view.h2();
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.vie.AnnouncementFanGroupAdapter$onCreateViewHolder$2", "inv1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            ALogger.e(((AnnouncementFanGroupAdapter) aLambdaS969S0100000_32.l0).b, "clickActionListener: can't find item for index:" + iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        AbstractC1587520rIx<?> abstractC1587520rIx = (AbstractC1587520rIx) obj;
        List<AbstractC1587520rIx<?>> list = (List) obj2;
        SelectedMsgBuffer selectedMsgBuffer = (SelectedMsgBuffer) aLambdaS969S0100000_32.l0;
        for (InterfaceC1590980rOX interfaceC1590980rOX : selectedMsgBuffer.LIZIZ) {
            Intrinsics.checkNotNull(abstractC1587520rIx);
            interfaceC1590980rOX.LIZ(abstractC1587520rIx, ((ArrayDeque) selectedMsgBuffer.LIZJ).size());
            if (list != null) {
                for (AbstractC1587520rIx<?> abstractC1587520rIx2 : list) {
                    Intrinsics.checkNotNull(abstractC1587520rIx2);
                    interfaceC1590980rOX.LIZIZ(abstractC1587520rIx2, SelectedMsgBuffer.DropReason.BUFFER_SIZE_LIMIT);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) throws Resources.NotFoundException {
        String string;
        InterfaceC1581650r9U value;
        int iIntValue = ((Number) obj).intValue();
        ExpressionSection section = (ExpressionSection) obj2;
        Intrinsics.checkNotNullParameter(section, "section");
        Object tag = ((C1583940rDB) aLambdaS969S0100000_32.l0).getTag();
        String string2 = null;
        if (tag != null) {
            string = tag.toString();
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string) && (value = ((C1583940rDB) aLambdaS969S0100000_32.l0).k.Zk1().getValue()) != null) {
            String pageName = ((InterfaceC1584040rDL) ((ArrayList) ((C1583940rDB) aLambdaS969S0100000_32.l0).d.j).get(iIntValue)).getPageName();
            Object tag2 = ((C1583940rDB) aLambdaS969S0100000_32.l0).getTag();
            if (tag2 != null) {
                string2 = tag2.toString();
            }
            value.LIZJ(pageName, string2);
        }
        C1584050rDM c1584050rDM = ((C1583940rDB) aLambdaS969S0100000_32.l0).d;
        ViewPager viewPager = c1584050rDM.b;
        Integer num = c1584050rDM.g.get(iIntValue);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        viewPager.setCurrentItem(num.intValue(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        InterfaceC1642120sj1 service = (InterfaceC1642120sj1) obj2;
        Intrinsics.checkNotNullParameter(service, "service");
        if (((Boolean) obj).booleanValue()) {
            AbstractC1642150sj4 abstractC1642150sj4LJJI = ((AbsBannerGiftPlugin) aLambdaS969S0100000_32.l0).LJJI();
            if (!service.isAdded() && abstractC1642150sj4LJJI != null) {
                service.LIZ(abstractC1642150sj4LJJI.LIZLLL);
            }
            AbsBannerGiftPlugin absBannerGiftPlugin = (AbsBannerGiftPlugin) aLambdaS969S0100000_32.l0;
            String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
            Pair[] pairArr = new Pair[2];
            Object obj3 = absBannerGiftPlugin.f;
            if (obj3 == null) {
                obj3 = "";
            }
            pairArr[0] = TuplesKt.to("gift_id", obj3.toString());
            if (idString == null) {
                idString = "";
            }
            pairArr[1] = TuplesKt.to("user_id", idString);
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMapOf);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_bubble_banner_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        } else {
            service.remove();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS969S0100000_32 r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            kotlin.Result r13 = (kotlin.Result) r13
            java.lang.Object r2 = r13.m1875unboximpl()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            r14.booleanValue()
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto Le6
            r6 = 0
        L12:
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r4 = "EnterEffectProfilePreview"
            if (r6 != 0) goto L32
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "failed to get asset: error="
            r1.append(r0)
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.e(r4, r0)
        L2f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L32:
            java.lang.Object r2 = r12.l0
            com.bytedance.android.live.profit.player.EnterEffectProfilePreviewView r2 = (com.bytedance.android.live.profit.player.EnterEffectProfilePreviewView) r2
            X.0rmC r1 = r2.c
            if (r1 == 0) goto L2f
            X.0rmB r3 = new X.0rmB
            r3.<init>()
            r0 = r1
            X.1Gz6 r0 = (X.C2354331Gz6) r0
            r0.LIZJ = r3
            X.0rku r0 = r2.getPreviewData()
            X.0rkS r0 = r0.LIZJ
            com.bytedance.android.live.base.model.message.IText r7 = r0.LJIIL
            if (r7 != 0) goto L54
            java.lang.String r0 = "text template is null"
            com.bytedance.android.live.core.log.ALogger.w(r4, r0)
            goto L2f
        L54:
            java.util.List r0 = r7.getPieces()
            if (r0 == 0) goto L7a
            java.util.Iterator r4 = r0.iterator()
            r12 = 0
        L5f:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r4.next()
            com.bytedance.android.live.base.model.message.ITextPiece r0 = (com.bytedance.android.live.base.model.message.ITextPiece) r0
            java.lang.String r3 = r0.getRefKey()
            java.lang.String r0 = "mainUser"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L7b
            int r12 = r12 + 1
            goto L5f
        L7a:
            r12 = -1
        L7b:
            X.0rkZ r0 = X.C1635900sYz.LJII()
            if (r0 == 0) goto L2f
            X.0rmE r4 = r0.x21()
            android.content.Context r5 = r2.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            X.0rku r0 = r2.getPreviewData()
            java.util.Map<java.lang.String, com.bytedance.android.live.base.model.message.ITextPiece> r8 = r0.LIZLLL
            X.0rku r0 = r2.getPreviewData()
            com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig r3 = r0.LIZ
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r3 = r3.getProfileTextAlignTypeInt()
            if (r3 == 0) goto Le3
            r0 = 1
            if (r3 == r0) goto Le0
            r0 = 2
            if (r3 == r0) goto Ldd
            com.bytedance.android.live.profit.dress.config.TextAlignType r9 = com.bytedance.android.live.profit.dress.config.TextAlignType.Left
        Lad:
            X.0rku r0 = r2.getPreviewData()
            java.lang.String r10 = r0.LJ
            if (r10 != 0) goto Lb7
            java.lang.String r10 = ""
        Lb7:
            X.0rku r0 = r2.getPreviewData()
            X.0rkS r0 = r0.LIZJ
            java.lang.String r11 = r0.LJIILJJIL
            r14 = 0
            r13 = 1
            io.reactivex.Single r4 = r4.LIZ(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            kotlin.jvm.internal.ALambdaS114S1200000_32 r3 = new kotlin.jvm.internal.ALambdaS114S1200000_32
            r0 = 4
            r3.<init>(r2, r1, r6, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 47
            r1.<init>(r3, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r1)
            io.reactivex.disposables.CompositeDisposable r0 = r2.b
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
            goto L2f
        Ldd:
            com.bytedance.android.live.profit.dress.config.TextAlignType r9 = com.bytedance.android.live.profit.dress.config.TextAlignType.Middle
            goto Lad
        Le0:
            com.bytedance.android.live.profit.dress.config.TextAlignType r9 = com.bytedance.android.live.profit.dress.config.TextAlignType.Right
            goto Lad
        Le3:
            com.bytedance.android.live.profit.dress.config.TextAlignType r9 = com.bytedance.android.live.profit.dress.config.TextAlignType.Left
            goto Lad
        Le6:
            r6 = r2
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS969S0100000_32.invoke$6(kotlin.jvm.internal.ALambdaS969S0100000_32, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        ILiveTopSpeedExpService iLiveTopSpeedExpService;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (((TopSpeedModeManager) aLambdaS969S0100000_32.l0).LIZLLL.c.intValue() != iIntValue || ((TopSpeedModeManager) aLambdaS969S0100000_32.l0).LIZLLL.c.intValue() != iIntValue2) {
            ((TopSpeedModeManager) aLambdaS969S0100000_32.l0).LIZLLL.LIZJ(Integer.valueOf(iIntValue));
            ((TopSpeedModeManager) aLambdaS969S0100000_32.l0).LJ.LIZJ(Integer.valueOf(iIntValue2));
            TopSpeedModeManager topSpeedModeManager = (TopSpeedModeManager) aLambdaS969S0100000_32.l0;
            topSpeedModeManager.getClass();
            if (!((Boolean) C1621250sBM.LIZJ.c).booleanValue() && TopSpeedModeUtils.LIZ() && (iLiveTopSpeedExpService = (ILiveTopSpeedExpService) ServiceManager.getService(ILiveTopSpeedExpService.class)) != null) {
                iLiveTopSpeedExpService.showTopSpeedPush(topSpeedModeManager.LIZLLL.c.intValue(), topSpeedModeManager.LJ.c.intValue());
            }
            TopSpeedTrace topSpeedTrace = TopSpeedTrace.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the pref was changed:::   perfCode :  ");
            sb.append(iIntValue);
            sb.append("    riskCode : ");
            sb.append(iIntValue2);
            sb.append(' ');
            topSpeedTrace.LIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) throws Resources.NotFoundException {
        String string;
        int iIntValue = ((Number) obj).intValue();
        ExpressionSection section = (ExpressionSection) obj2;
        Intrinsics.checkNotNullParameter(section, "section");
        Object tag = ((C1583930rDA) aLambdaS969S0100000_32.l0).getTag();
        String string2 = null;
        if (tag != null) {
            string = tag.toString();
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            InterfaceC1581650r9U value = ((C1583930rDA) aLambdaS969S0100000_32.l0).j.Zk1().getValue();
            if (value != null) {
                String pageName = ((InterfaceC1584040rDL) ((ArrayList) ((C1583930rDA) aLambdaS969S0100000_32.l0).g.j).get(iIntValue)).getPageName();
                Object tag2 = ((C1583930rDA) aLambdaS969S0100000_32.l0).getTag();
                if (tag2 != null) {
                    string2 = tag2.toString();
                }
                value.LIZJ(pageName, string2);
            }
            InterfaceC1581650r9U value2 = ((C1583930rDA) aLambdaS969S0100000_32.l0).j.Zk1().getValue();
            if (value2 != null) {
                value2.LJI(((InterfaceC1584040rDL) ((ArrayList) ((C1583930rDA) aLambdaS969S0100000_32.l0).g.j).get(iIntValue)).getPageName());
            }
        }
        C1584050rDM c1584050rDM = ((C1583930rDA) aLambdaS969S0100000_32.l0).g;
        ViewPager viewPager = c1584050rDM.b;
        Integer num = c1584050rDM.g.get(iIntValue);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        viewPager.setCurrentItem(num.intValue(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        Boolean boolValueOf;
        Object objValueOf;
        String str;
        Object objLJFF;
        GiftExtraInfo giftExtraInfoLJIIJ;
        List<DIYGiftCardInfo> cards;
        List<DIYGiftCardInfo> forceIndexCards;
        String cardName;
        C1652640szz on = (C1652640szz) obj;
        C1649190suQ it = (C1649190suQ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        long jLIZJ = on.LIZ.LIZJ();
        it.getClass();
        if (jLIZJ != 0) {
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0, on);
        }
        int i = on.LIZIZ;
        if (i == 0) {
            AbsPanel<?> absPanel = on.LIZ;
            absPanel.LIZIZ = null;
            absPanel.LIZJ = null;
            absPanel.LJI = 0L;
            absPanel.LJFF = AbsPanel.GiftPanelIconSource.GIFT_LIST;
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
            C1652640szz c1652640szz = new C1652640szz(absPanel, -1);
            C1648660stZ c1648660stZ = C1648660stZ.LIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1652640szz, c1648660stZ);
        }
        DIYGiftCardInfo dIYGiftCardInfo = on.LJ;
        if (dIYGiftCardInfo != null && i != -1 && (!C1651930syq.LJFF(dIYGiftCardInfo).isEmpty() || ((cardName = on.LJ.getCardName()) != null && cardName.length() != 0))) {
            T t2 = on.LIZ.LJII;
            DIYGiftCardInfo dIYGiftCardInfo2 = on.LJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null) {
                boolValueOf = Boolean.valueOf(interfaceC1642330sjM.isAnchor());
            } else {
                boolValueOf = null;
            }
            CardLockInfo lockInfo = dIYGiftCardInfo2.getLockInfo();
            if (lockInfo != null) {
                linkedHashMap.put("card_lock_status", String.valueOf(lockInfo.getLockStatus()));
            }
            CardLockInfo lockInfo2 = dIYGiftCardInfo2.getLockInfo();
            if (lockInfo2 != null) {
                objValueOf = Integer.valueOf(lockInfo2.getLockStatus());
            } else {
                objValueOf = CardLockInfo.Companion.LockStatus.UNKNOWN;
            }
            linkedHashMap.put("card_lock_status", objValueOf.toString());
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_anchor", str);
            if (t2 instanceof IGift) {
                IGift iGift = (IGift) t2;
                iGift.getId();
                iGift.getDiamondCount();
                long id = iGift.getId();
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
                } else {
                    objLJFF = null;
                }
                GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
                if (giftExtraRepo != null && (giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(id)) != null) {
                    ArrayList arrayList = new ArrayList();
                    DIYGiftToolbarInfo diyGiftToolbarInfo = giftExtraInfoLJIIJ.getDiyGiftToolbarInfo();
                    if (diyGiftToolbarInfo != null && diyGiftToolbarInfo.getForceIndexCards() != null) {
                        DIYGiftToolbarInfo diyGiftToolbarInfo2 = giftExtraInfoLJIIJ.getDiyGiftToolbarInfo();
                        if (diyGiftToolbarInfo2 != null) {
                            forceIndexCards = diyGiftToolbarInfo2.getForceIndexCards();
                        } else {
                            forceIndexCards = null;
                        }
                        Intrinsics.checkNotNull(forceIndexCards);
                        arrayList.addAll(forceIndexCards);
                    }
                    DIYGiftToolbarInfo diyGiftToolbarInfo3 = giftExtraInfoLJIIJ.getDiyGiftToolbarInfo();
                    if (diyGiftToolbarInfo3 != null && diyGiftToolbarInfo3.getCards() != null) {
                        DIYGiftToolbarInfo diyGiftToolbarInfo4 = giftExtraInfoLJIIJ.getDiyGiftToolbarInfo();
                        if (diyGiftToolbarInfo4 != null) {
                            cards = diyGiftToolbarInfo4.getCards();
                        } else {
                            cards = null;
                        }
                        Intrinsics.checkNotNull(cards);
                        arrayList.addAll(cards);
                    }
                    if (GiftManagerKt.LJIIIIZZ(id, null) != null) {
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size && !C1651930syq.LJI(C1651930syq.LJFF((DIYGiftCardInfo) arrayList.get(i2)), null) && (TextUtils.isEmpty(null) || TextUtils.isEmpty(((DIYGiftCardInfo) arrayList.get(i2)).getCardName()) || !TextUtils.equals(null, ((DIYGiftCardInfo) arrayList.get(i2)).getCardName())); i2++) {
                        }
                    }
                }
                on.LJ.getTotalDiamonds();
                C1651930syq.LJFF(on.LJ);
                DIYCardSelectType chosenType = on.LIZLLL;
                Intrinsics.checkNotNullParameter(chosenType, "chosenType");
            }
        }
        AbsPanel<?> absPanel2 = on.LIZ;
        absPanel2.LIZIZ = null;
        absPanel2.LIZJ = null;
        absPanel2.LJFF = AbsPanel.GiftPanelIconSource.GIFT_LIST;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
        C1652640szz c1652640szz2 = new C1652640szz(absPanel2, 0);
        C1648660stZ c1648660stZ2 = C1648660stZ.LIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1652640szz2, c1648660stZ2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS969S0100000_32 aLambdaS969S0100000_32, Object obj, Object obj2) {
        int iIntValue;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        C1648570stQ on = (C1648570stQ) obj;
        C1648510stK it = (C1648510stK) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!on.LIZIZ && it.LIZJ) {
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0, on);
        }
        int i = it.LIZIZ;
        int i2 = on.LIZ;
        if (i != i2 && i != 0) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
            C1648570stQ c1648570stQ = new C1648570stQ(i, on.LIZJ, it.LIZJ);
            C1648660stZ c1648660stZ = C1648660stZ.LIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648570stQ, c1648660stZ);
        }
        if (i == i2 && it.LJ && C1646480sq3.LIZLLL(i)) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(on.LIZJ);
            Integer num = (Integer) mutableMap.get(Integer.valueOf(on.LIZ));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            mutableMap.put(Integer.valueOf(on.LIZ), Integer.valueOf(C1646480sq3.LIZJ(iIntValue)));
            String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
            Pair[] pairArr = new Pair[3];
            idString.toString();
            pairArr[0] = TuplesKt.to("user_id", idString);
            pairArr[1] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(C1648290ssy.LJFF()));
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
                value = "";
            }
            pairArr[2] = TuplesKt.to("gift_dialog_request_id", value);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
            if (C1646480sq3.LIZLLL(C1648290ssy.LJFF())) {
                linkedHashMap.put("order_type", C1646480sq3.LIZIZ());
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
            new C20924216nd(c1611370rvQYP0);
            ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_order_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0;
                C1648570stQ c1648570stQ2 = new C1648570stQ(on.LIZ, mutableMap, it.LIZJ);
                C1648660stZ c1648660stZ2 = C1648660stZ.LIZ;
                stateDefinitionBuilder2.getClass();
                return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1648570stQ2, c1648660stZ2);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZ((StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS969S0100000_32.l0, on);
    }
}
