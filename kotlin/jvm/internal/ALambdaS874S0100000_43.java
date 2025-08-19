package kotlin.jvm.internal;

import X.AbstractC1651980syv;
import X.AbstractC21109717cS;
import X.AbstractC21113017cz;
import X.AbstractC21117617dj;
import X.C09B5;
import X.C0PBC;
import X.C1148580fsz;
import X.C1486650ogG;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1641740siP;
import X.C1646440spz;
import X.C1646760sqV;
import X.C1650070svq;
import X.C1650090svs;
import X.C1650100svt;
import X.C1650210sw4;
import X.C1650220sw5;
import X.C1650630swk;
import X.C1652000syx;
import X.C17I7;
import X.C17OZ;
import X.C17PB;
import X.C17PJ;
import X.C17RW;
import X.C182W;
import X.C188V;
import X.C189N;
import X.C18AG;
import X.C18AU;
import X.C2005707me;
import X.C21074317Sg;
import X.C21105317bk;
import X.C21107917cA;
import X.C21108017cB;
import X.C21108917cK;
import X.C21109117cM;
import X.C21109217cN;
import X.C21111617cl;
import X.C21112517cu;
import X.C21112617cv;
import X.C21112817cx;
import X.C21113817d7;
import X.C21114517dE;
import X.C21115117dK;
import X.C21115817dR;
import X.C21116417dX;
import X.C21116517dY;
import X.C21117517di;
import X.C21118917dw;
import X.C21232517wG;
import X.C21244817yF;
import X.C212770188f;
import X.C212775188k;
import X.C212795189e;
import X.C21282418Ah;
import X.C2235891CWi;
import X.C289810BHk;
import X.InterfaceC1408910mes;
import X.InterfaceC20867216eR;
import X.InterfaceC21071517Re;
import X.InterfaceC21107417c5;
import X.InterfaceC21117017dd;
import X.InterfaceC21118117do;
import X.InterfaceC289520BGh;
import X.InterfaceC824070WEg;
import Y.AActionS585S0100000_22;
import Y.AFunctionS475S0100000_43;
import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.param.ReadonlyJSONObjectMap;
import com.bytedance.android.anya.BaseMVIComposableView;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.MVIViewPagerAdapter;
import com.bytedance.android.anya.internal.DelegatingMVIBindingImpl;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidget;
import com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidgetNew;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.dialog.AnnounceChooseDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceCreateSuccessDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceExpireDateSettingDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceGlobalSettingDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceGroupChooseDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceRepeatWeekChooseDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceTimeSettingDialog;
import com.bytedance.android.live.broadcast.viewmodel.AcbAnnounceVM;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceGlobalSettingViewModel;
import com.bytedance.android.live.broadcast.viewmodel.GroupChooseVM;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.NitaInflateUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.TipMVIView;
import com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment;
import com.bytedance.android.live.profit.format.voicechat.model.CloseReason;
import com.bytedance.android.live.profit.format.voicechat.model.VoiceChatState;
import com.bytedance.android.live.profit.lottery.LotteryIconModel;
import com.bytedance.android.live.profit.lottery.LotteryRepository;
import com.bytedance.android.live.profit.redpacket.RedPacketIconModel;
import com.bytedance.android.live.profit.redpacket.RedPacketIconModelLoadService;
import com.bytedance.android.live.profit.redpacket.RedPacketRepository;
import com.bytedance.android.live.profit.redpacket.RedpacketClientIconModel;
import com.bytedance.android.live.profit.scoreboard.ScoreboardApi;
import com.bytedance.android.live.profit.scoreboard.ScoreboardApiClient;
import com.bytedance.android.live.profit.scoreboard.ScoreboardExternalServiceFacade;
import com.bytedance.android.live.profit.vote.ui.VoteIconModel;
import com.bytedance.android.live.revenue.RevenueInitializer;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementEntryDialog;
import com.bytedance.android.livesdk.announcement.AnnouncementEntryWidget;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingVideoDialog;
import com.bytedance.android.livesdk.announcement.instruction.AnnouncementInstructionDialog;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.model.AssetsListResult;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.GiftTabTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.GroupAnchorsLynxWrapper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIDetailView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIPanelView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftTabViewHolder;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftTopicVerticalPageItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftVerticalPageItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoDraggableView;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GiftEffectInfoFullScreenView;
import com.bytedance.android.livesdk.gift.platform.business.effect.widget.GiftEffectInfoLynxWidget;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftPoolAdapter;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftSaleAdapter;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.ClickType;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.GiftEffectConfigurationDialog;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.viewmodel.GiftEffectConfigurationViewModelForAnchor;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftPanelNitaViewInfo;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiLinkAnchorMicDialog;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.vm.MediaMultiAnchorStartViewModel;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentDataContext;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentWidget;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.MediaMultiLinkAnchorWindowManager;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.MediaMultiLinkAudienceWindowManager;
import com.bytedance.android.livesdk.linkvideo.ui.LinkVideoDialog;
import com.bytedance.android.livesdk.pannel.SheetBaseDialog;
import com.bytedance.android.livesdk.wgamex.gameinvite.AudienceInviteDialogFragment;
import com.bytedance.android.livesdk.wgamex.gameinvite.AudienceInviteViewModel;
import com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.live.layout.AdjustBase;
import com.bytedance.live.layout.LayoutContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Function3;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Function;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes39.dex */
public class ALambdaS874S0100000_43 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(C17PB c17pb, int i) {
        super(0);
        this.$t = i;
        this.l0 = c17pb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(C17PJ c17pj, int i) {
        super(0);
        this.$t = i;
        this.l0 = c17pj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(InterfaceC21071517Re interfaceC21071517Re, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC21071517Re;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(C21074317Sg c21074317Sg, int i) {
        super(0);
        this.$t = i;
        this.l0 = c21074317Sg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS874S0100000_43(AbstractC21109717cS abstractC21109717cS, AbstractC21109717cS<MVIState<?>> abstractC21109717cS2) {
        super(0);
        this.$t = abstractC21109717cS2;
        this.l0 = abstractC21109717cS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(InterfaceC21117017dd interfaceC21117017dd, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC21117017dd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(Dialog dialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = dialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(ReadonlyJSONObjectMap readonlyJSONObjectMap, int i) {
        super(0);
        this.$t = i;
        this.l0 = readonlyJSONObjectMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(BaseMVIComposableView baseMVIComposableView, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseMVIComposableView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(BaseMVIView baseMVIView, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseMVIView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(BaseMVIViewModel baseMVIViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseMVIViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(MVIState mVIState, int i) {
        super(0);
        this.$t = i;
        this.l0 = mVIState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(SubStatePropertyImpl subStatePropertyImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = subStatePropertyImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GoldCoinEntranceWidget goldCoinEntranceWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = goldCoinEntranceWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GoldCoinEntranceWidgetNew goldCoinEntranceWidgetNew, int i) {
        super(0);
        this.$t = i;
        this.l0 = goldCoinEntranceWidgetNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnounceChooseDialog announceChooseDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announceChooseDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnounceCreateSuccessDialog announceCreateSuccessDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announceCreateSuccessDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnounceExpireDateSettingDialog announceExpireDateSettingDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announceExpireDateSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnounceGlobalSettingDialog announceGlobalSettingDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announceGlobalSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnounceGroupChooseDialog announceGroupChooseDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announceGroupChooseDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnounceTimeSettingDialog announceTimeSettingDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announceTimeSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(com.bytedance.android.live.browser.ReadonlyJSONObjectMap readonlyJSONObjectMap, int i) {
        super(0);
        this.$t = i;
        this.l0 = readonlyJSONObjectMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS874S0100000_43(ExtraResponse extraResponse, ExtraResponse<AssetsListResult, Extra> extraResponse2) {
        super(0);
        this.$t = extraResponse2;
        this.l0 = extraResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(TipMVIView tipMVIView, int i) {
        super(0);
        this.$t = i;
        this.l0 = tipMVIView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(FormatVoiceChatFragment formatVoiceChatFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatVoiceChatFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(LotteryIconModel lotteryIconModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = lotteryIconModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(LotteryRepository lotteryRepository, int i) {
        super(0);
        this.$t = i;
        this.l0 = lotteryRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(RedPacketIconModelLoadService redPacketIconModelLoadService, int i) {
        super(0);
        this.$t = i;
        this.l0 = redPacketIconModelLoadService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(RedPacketRepository redPacketRepository, int i) {
        super(0);
        this.$t = i;
        this.l0 = redPacketRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(ScoreboardApiClient scoreboardApiClient, int i) {
        super(0);
        this.$t = i;
        this.l0 = scoreboardApiClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(ScoreboardExternalServiceFacade.ScoreboardExternalServiceImpl scoreboardExternalServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = scoreboardExternalServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(VoteIconModel voteIconModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = voteIconModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnouncementEntryDialog announcementEntryDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announcementEntryDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnouncementInstructionDialog announcementInstructionDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announcementInstructionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftPreviewInfo giftPreviewInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftPreviewInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GroupAnchorsLynxWrapper groupAnchorsLynxWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = groupAnchorsLynxWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftMVIDetailView giftMVIDetailView, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftMVIDetailView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftMVIPanelView giftMVIPanelView, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftMVIPanelView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftMVITabView giftMVITabView, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftMVITabView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftMVITopView giftMVITopView, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftMVITopView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftTabViewHolder giftTabViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftTabViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftTopicVerticalPageItem giftTopicVerticalPageItem, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftTopicVerticalPageItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftVerticalPageItem giftVerticalPageItem, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftVerticalPageItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftEffectInfoLynxWidget giftEffectInfoLynxWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftEffectInfoLynxWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(UgcGiftPoolAdapter.InteractGiftViewHolder interactGiftViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactGiftViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(UgcGiftSaleAdapter.InteractGiftViewHolder interactGiftViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactGiftViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(GiftEffectConfigurationDialog giftEffectConfigurationDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftEffectConfigurationDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(MediaMultiLinkAnchorMicDialog mediaMultiLinkAnchorMicDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaMultiLinkAnchorMicDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(MediaMultiAnchorStartViewModel mediaMultiAnchorStartViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaMultiAnchorStartViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(MediaInteractCommentWidget mediaInteractCommentWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaInteractCommentWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaMultiLinkAnchorWindowManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaMultiLinkAudienceWindowManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(LinkVideoDialog linkVideoDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = linkVideoDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(SheetBaseDialog sheetBaseDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = sheetBaseDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AudienceInviteDialogFragment audienceInviteDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = audienceInviteDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(WGameInviteControlWidget wGameInviteControlWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = wGameInviteControlWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS874S0100000_43(Function0 function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(ALambdaS568S0200000_43 aLambdaS568S0200000_43, int i) {
        super(0);
        this.$t = i;
        this.l0 = aLambdaS568S0200000_43;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (InterfaceC21117017dd) aLambdaS874S0100000_43.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (Fragment) aLambdaS874S0100000_43.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (LotteryIconModel) aLambdaS874S0100000_43.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (VoteIconModel) aLambdaS874S0100000_43.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        MVIState mVIState = (MVIState) aLambdaS874S0100000_43.l0;
        if (mVIState != null) {
            return mVIState;
        }
        throw new TypeCastException("null cannot be cast to non-null type E");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Function0 function0 = (Function0) aLambdaS874S0100000_43.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((GoldCoinEntranceWidget) aLambdaS874S0100000_43.l0).th();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((GoldCoinEntranceWidgetNew) aLambdaS874S0100000_43.l0).th();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new AcbAnnounceVM((C188V) aLambdaS874S0100000_43.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        View view = ((AnnounceGlobalSettingDialog) aLambdaS874S0100000_43.l0).layoutPersonPageSetting;
        if (view != null) {
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Context context = (Context) aLambdaS874S0100000_43.l0;
        if (context != null) {
            return new C18AU(context);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C21282418Ah((Context) aLambdaS874S0100000_43.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((TipMVIView) aLambdaS874S0100000_43.l0).LJIIIIZZ, R.id.d0e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((TipMVIView) aLambdaS874S0100000_43.l0).LJIIIIZZ, R.id._0b9_res_0x7f0aabbc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((TipMVIView) aLambdaS874S0100000_43.l0).LJIIIIZZ, R.id._0b__res_0x7f0aabbd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Function0 function0 = (Function0) aLambdaS874S0100000_43.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((C17RW) ((InterfaceC21071517Re) aLambdaS874S0100000_43.l0)).setBackgroundEnabled(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((LotteryRepository) aLambdaS874S0100000_43.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Dialog dialog = (Dialog) aLambdaS874S0100000_43.l0;
        if (dialog != null) {
            dialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        RedPacketIconModelLoadService redPacketIconModelLoadService = (RedPacketIconModelLoadService) aLambdaS874S0100000_43.l0;
        return new RedpacketClientIconModel(redPacketIconModelLoadService.h, redPacketIconModelLoadService.e, redPacketIconModelLoadService.i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((RedPacketIconModelLoadService) aLambdaS874S0100000_43.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((RedPacketRepository) aLambdaS874S0100000_43.l0).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        RevenueInitializer.INSTANCE.ensureInitialized();
        return C1486650ogG.LIZJ((Class) aLambdaS874S0100000_43.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        AnnouncementEntryDialog announcementEntryDialog = (AnnouncementEntryDialog) aLambdaS874S0100000_43.l0;
        return WidgetManager.of(announcementEntryDialog, announcementEntryDialog.getView());
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((GroupAnchorsLynxWrapper) aLambdaS874S0100000_43.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJIIJJI, R.id.e_y_res_0x7f0a26af);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJIIJJI, R.id.gqx);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJIIJJI, R.id._0zz_res_0x7f0aaf8f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (GiftTabTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftTabViewHolder) aLambdaS874S0100000_43.l0).LJIIIZ, R.id.j19);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return Long.valueOf(((GiftTopicVerticalPageItem) aLambdaS874S0100000_43.l0).LJJIIZI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return Long.valueOf(((GiftVerticalPageItem) aLambdaS874S0100000_43.l0).LJJIIZI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (GiftEffectInfoDraggableView) ((GiftEffectInfoLynxWidget) aLambdaS874S0100000_43.l0).findViewById(R.id.bu3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (GiftEffectInfoFullScreenView) ((GiftEffectInfoLynxWidget) aLambdaS874S0100000_43.l0).findViewById(R.id.ltu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((UgcGiftPoolAdapter.InteractGiftViewHolder) aLambdaS874S0100000_43.l0).j2().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((UgcGiftSaleAdapter.InteractGiftViewHolder) aLambdaS874S0100000_43.l0).j2().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return LayoutInflater.from(((GiftEffectConfigurationDialog) aLambdaS874S0100000_43.l0).hostContext.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        final MediaMultiAnchorStartViewModel mediaMultiAnchorStartViewModel = (MediaMultiAnchorStartViewModel) aLambdaS874S0100000_43.l0;
        return new C17I7() { // from class: X.17Jt
            @Override // X.C17I7, X.InterfaceC2400371IrA
            public final void LJJIL(String str, long j) {
                mediaMultiAnchorStartViewModel.d.postValue(Boolean.TRUE);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new MediaInteractCommentDataContext(((MediaInteractCommentWidget) aLambdaS874S0100000_43.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((LinkVideoDialog) aLambdaS874S0100000_43.l0).handleLoadMore();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        super/*android.app.Dialog*/.cancel();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        super/*android.app.Dialog*/.cancel();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((AudienceInviteDialogFragment) aLambdaS874S0100000_43.l0).logShowTime("outtime");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        LayoutContext layoutContext = (LayoutContext) aLambdaS874S0100000_43.l0;
        return Float.valueOf((layoutContext.LJFF * layoutContext.LJI.width()) / ((LayoutContext) aLambdaS874S0100000_43.l0).LJI.height());
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        LayoutContext layoutContext = (LayoutContext) aLambdaS874S0100000_43.l0;
        int i = layoutContext.LIZLLL;
        RectF rectF = layoutContext.LJIIIIZZ;
        float f = i * rectF.left;
        int i2 = layoutContext.LJ;
        return new RectF(f, i2 * rectF.top, i * rectF.right, i2 * rectF.bottom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        SubStatePropertyImpl subStatePropertyImpl = (SubStatePropertyImpl) aLambdaS874S0100000_43.l0;
        subStatePropertyImpl.d.invoke(subStatePropertyImpl);
        subStatePropertyImpl.c++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Context context = ((AnnounceChooseDialog) aLambdaS874S0100000_43.l0).getContext();
        AnnounceChooseDialog announceChooseDialog = (AnnounceChooseDialog) aLambdaS874S0100000_43.l0;
        return new AnnounceChooseViewModel(context, announceChooseDialog, announceChooseDialog.chooseConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C189N(((AnnounceCreateSuccessDialog) aLambdaS874S0100000_43.l0).getContext(), (AnnounceCreateSuccessDialog) aLambdaS874S0100000_43.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C212795189e(((AnnounceExpireDateSettingDialog) aLambdaS874S0100000_43.l0).getContext(), (AnnounceExpireDateSettingDialog) aLambdaS874S0100000_43.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new AnnounceGlobalSettingViewModel(((AnnounceGlobalSettingDialog) aLambdaS874S0100000_43.l0).getContext(), (AnnounceGlobalSettingDialog) aLambdaS874S0100000_43.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C212770188f(((AnnounceRepeatWeekChooseDialog) aLambdaS874S0100000_43.l0).getContext(), (AnnounceRepeatWeekChooseDialog) aLambdaS874S0100000_43.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C212775188k(((AnnounceTimeSettingDialog) aLambdaS874S0100000_43.l0).getContext(), (AnnounceTimeSettingDialog) aLambdaS874S0100000_43.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((AnnounceChooseViewModel) aLambdaS874S0100000_43.l0).pl1().setValue(Boolean.FALSE);
        Disposable disposable = ((AnnounceChooseViewModel) aLambdaS874S0100000_43.l0).E;
        if (disposable != null) {
            disposable.isDisposed();
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ((FormatVoiceChatFragment) aLambdaS874S0100000_43.l0).uV(VoiceChatState.TIME_UP);
        ((FormatVoiceChatFragment) aLambdaS874S0100000_43.l0).vV().Yk1(false, CloseReason.COUNT_DOWN, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C21074317Sg c21074317Sg = (C21074317Sg) aLambdaS874S0100000_43.l0;
        c21074317Sg.LIZLLL = true;
        Function0<Unit> function0 = c21074317Sg.LJ;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        RedPacketIconModelLoadService redPacketIconModelLoadService = (RedPacketIconModelLoadService) aLambdaS874S0100000_43.l0;
        return new RedPacketIconModel(redPacketIconModelLoadService.a, redPacketIconModelLoadService.b, redPacketIconModelLoadService.c, redPacketIconModelLoadService.d, redPacketIconModelLoadService.e, redPacketIconModelLoadService.f, redPacketIconModelLoadService.g);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        InterfaceC1408910mes openGameClient = ((ScoreboardApiClient) aLambdaS874S0100000_43.l0).b.getOpenGameClient();
        if (openGameClient != null) {
            return (ScoreboardApi) openGameClient.getService(ScoreboardApi.class);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new AnnouncementEntryWidget(((AnnouncementEntryDialog) aLambdaS874S0100000_43.l0).getWhiteTheme(), ((AnnouncementEntryDialog) aLambdaS874S0100000_43.l0).getRequestPage(), null, "", false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ALambdaS568S0200000_43 aLambdaS568S0200000_43 = (ALambdaS568S0200000_43) aLambdaS874S0100000_43.l0;
        ((BaseMVIViewModel) aLambdaS568S0200000_43.l1).LJJIIZI((C21113817d7) aLambdaS568S0200000_43.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIDetailView) aLambdaS874S0100000_43.l0).LJIIZILJ(), R.id._0x0_res_0x7f0aaf3e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        boolean zIsRunning;
        Animator animator = ((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJJIIZ;
        if (animator != null) {
            zIsRunning = animator.isRunning();
        } else {
            zIsRunning = false;
        }
        return Boolean.valueOf(zIsRunning);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        boolean zIsRunning;
        Animator animator = ((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJJIIZ;
        if (animator != null) {
            zIsRunning = animator.isRunning();
        } else {
            zIsRunning = false;
        }
        return Boolean.valueOf(zIsRunning);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        boolean zIsRunning;
        Animator animator = ((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJJIIZ;
        if (animator != null) {
            zIsRunning = animator.isRunning();
        } else {
            zIsRunning = false;
        }
        return Boolean.valueOf(zIsRunning);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        boolean zIsRunning;
        Animator animator = ((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJJIIZ;
        if (animator != null) {
            zIsRunning = animator.isRunning();
        } else {
            zIsRunning = false;
        }
        return Boolean.valueOf(zIsRunning);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        boolean zIsRunning;
        Animator animator = ((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJJIIZ;
        if (animator != null) {
            zIsRunning = animator.isRunning();
        } else {
            zIsRunning = false;
        }
        return Boolean.valueOf(zIsRunning);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return Boolean.valueOf(GiftUtilsKt.LJIILIIL(((GiftMVITabView) aLambdaS874S0100000_43.l0).LJIJJLI(), null));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$68(kotlin.jvm.internal.ALambdaS874S0100000_43 r1) {
        /*
            java.lang.Object r1 = r1.l0
            X.17cS r1 = (X.AbstractC21109717cS) r1
            boolean r0 = r1.LJIILL
            if (r0 != 0) goto L18
            int r0 = r1.LJIILJJIL
            r1 = 1
            if (r0 != r1) goto L13
            boolean r0 = X.C1646760sqV.LIZIZ()
            if (r0 != 0) goto L18
        L13:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L18:
            r1 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS874S0100000_43.invoke$68(kotlin.jvm.internal.ALambdaS874S0100000_43):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C2005707me.LIZ(0L, false, new ALambdaS874S0100000_43((UgcGiftPoolAdapter.InteractGiftViewHolder) aLambdaS874S0100000_43.l0, 75), 7);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C21232517wG((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS874S0100000_43.l0, R.id.xsc));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C2005707me.LIZ(0L, false, new ALambdaS874S0100000_43((UgcGiftSaleAdapter.InteractGiftViewHolder) aLambdaS874S0100000_43.l0, 78), 7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [STATE extends com.bytedance.android.anya.MVIState<?>, com.bytedance.android.anya.MVIState, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) aLambdaS874S0100000_43.l0;
        ?? LJII = baseMVIViewModel.LJII(baseMVIViewModel.h);
        ((BaseMVIViewModel) aLambdaS874S0100000_43.l0).h.LIZ = LJII;
        return LJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C21232517wG((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS874S0100000_43.l0, R.id.xsc));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        interfaceC824070WEg.S(contextLJI, ((GiftPreviewInfo) aLambdaS874S0100000_43.l0).getBlockSchemeUrl());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C1652000syx((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS874S0100000_43.l0, R.id.xsc), -1, -1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C1652000syx((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS874S0100000_43.l0, R.id.xsc), -1, -1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C21116517dY c21116517dY = new C21116517dY();
        ((BaseMVIViewModel) aLambdaS874S0100000_43.l0).LIZLLL(c21116517dY);
        return new C21116417dX(c21116517dY.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Context context = ((WGameInviteControlWidget) aLambdaS874S0100000_43.l0).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (AudienceInviteViewModel) ViewModelProviders.of((FragmentActivity) context).get(AudienceInviteViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        float fFloatValue;
        LayoutContext layoutContext = (LayoutContext) aLambdaS874S0100000_43.l0;
        if (layoutContext.LIZ == AdjustBase.CANVAS) {
            fFloatValue = layoutContext.LJFF;
        } else {
            fFloatValue = ((Number) layoutContext.LJIILL.getValue()).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    public static final Object invoke$99(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        int i;
        LayoutContext layoutContext = (LayoutContext) aLambdaS874S0100000_43.l0;
        int i2 = layoutContext.LJ;
        if (i2 != 0 && (i = layoutContext.LIZLLL) != 0) {
            return Integer.valueOf(i / i2);
        }
        return Float.valueOf(0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Iterator<String> itKeys = ((ReadonlyJSONObjectMap) aLambdaS874S0100000_43.l0).a.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "delegate.keys()");
        return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(SequencesKt__SequencesKt.asSequence(itKeys), new ALambdaS927S0100000_43((ReadonlyJSONObjectMap) aLambdaS874S0100000_43.l0, 4)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C21108917cK c21108917cK = new C21108917cK();
        for (InterfaceC21107417c5 interfaceC21107417c5 : ((BaseMVIComposableView) aLambdaS874S0100000_43.l0).LJIILL()) {
            if (interfaceC21107417c5 != null) {
                interfaceC21107417c5.LIZ(c21108917cK);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.MVIViewChildNode<STATE, *, ACTION>");
            }
        }
        return c21108917cK;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Context contextRequireContext = ((AnnounceGroupChooseDialog) aLambdaS874S0100000_43.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C289810BHk c289810BHk = ((AnnounceGroupChooseDialog) aLambdaS874S0100000_43.l0).announceInfoItem;
        Intrinsics.checkNotNull(c289810BHk);
        return new GroupChooseVM(contextRequireContext, c289810BHk, ((AnnounceGroupChooseDialog) aLambdaS874S0100000_43.l0).convertGroupInfos);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C182W c182w;
        C09B5<AnnouncementInfo> c09b5;
        AnnouncementInfo value;
        AnnouncementDataSource announcementDataSourceLIZJ = AnnouncementDataSource.Companion.LIZJ(((AnnounceTimeSettingDialog) aLambdaS874S0100000_43.l0).getContext());
        if (announcementDataSourceLIZJ != null && (c09b5 = announcementDataSourceLIZJ.b) != null && (value = c09b5.getValue()) != null) {
            c182w = value.dateInfo;
        } else {
            c182w = null;
        }
        return new C2235891CWi(c182w, !((AnnounceTimeSettingDialog) aLambdaS874S0100000_43.l0).ignorePeriod);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Iterator<String> itKeys = ((com.bytedance.android.live.browser.ReadonlyJSONObjectMap) aLambdaS874S0100000_43.l0).a.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(SequencesKt__SequencesKt.asSequence(itKeys), new ALambdaS927S0100000_43((com.bytedance.android.live.browser.ReadonlyJSONObjectMap) aLambdaS874S0100000_43.l0, 85)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C21112517cu c21112517cu = new C21112517cu();
        ((BaseMVIView) aLambdaS874S0100000_43.l0).getClass();
        List<C21112617cv<SUPER_STATE, ?>> list = c21112517cu.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return linkedHashMap;
        }
        it.next().getClass();
        ((BaseMVIView) aLambdaS874S0100000_43.l0).LJIILIIL();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        if (((AnnouncementEntryDialog) aLambdaS874S0100000_43.l0).getWhiteTheme()) {
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862cf);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
            return new C18AG(drawableLJIIJJI, C1621630sBy.LJ(R.color.__res_0x7f061ebd), C1621630sBy.LJ(R.color.__res_0x7f061ebb));
        }
        return new C18AG(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        TextView textView = (TextView) ((AnnouncementSettingVideoDialog) aLambdaS874S0100000_43.l0)._$_findCachedViewById(R.id.xp6);
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118fb5, Integer.valueOf(((AnnouncementSettingVideoDialog) aLambdaS874S0100000_43.l0).dialogSelectedVideoItemIds.size())));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        if (((AnnouncementInstructionDialog) aLambdaS874S0100000_43.l0).whiteTheme) {
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862cf);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
            int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061ebd);
            int iLJ2 = C1621630sBy.LJ(R.color.__res_0x7f061ebb);
            Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086926);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI2, "getDrawable(...)");
            return new C21244817yF(iLJ, iLJ2, drawableLJIIJJI, drawableLJIIJJI2);
        }
        return new C21244817yF(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) aLambdaS874S0100000_43.l0;
        baseMVIViewModel.getClass();
        C21113817d7 c21113817d7LJIIIZ = baseMVIViewModel.LJIILIIL().LJIIIZ(new C21115817dR(new C21115117dK(new InterfaceC289520BGh() { // from class: X.17dV
        })));
        C21118917dw c21118917dwLJIIIZ = baseMVIViewModel.LJIIIZ();
        ALambdaS568S0200000_43 aLambdaS568S0200000_43 = new ALambdaS568S0200000_43(baseMVIViewModel, c21113817d7LJIIIZ, 2);
        boolean z = c21118917dwLJIIIZ.i;
        c21118917dwLJIIIZ.LJIIJJI(aLambdaS568S0200000_43, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        if (C1646760sqV.LIZLLL()) {
            return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJIIJJI, R.id.j0v);
        }
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIPanelView) aLambdaS874S0100000_43.l0).LJIIJJI, R.id.j0u);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        return new C1652000syx((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AbstractC1651980syv) aLambdaS874S0100000_43.l0).LJIIIZ, R.id.xsc), ((AbstractC1651980syv) aLambdaS874S0100000_43.l0).LJIILL(), ((AbstractC1651980syv) aLambdaS874S0100000_43.l0).LJIIJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(final ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        ReentrantLock reentrantLock = ((BaseMVIViewModel) aLambdaS874S0100000_43.l0).LJIIIZ().b;
        reentrantLock.lock();
        try {
            C21114517dE c21114517dE = new C21114517dE();
            ((BaseMVIViewModel) aLambdaS874S0100000_43.l0).getClass();
            return MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.flatMap(CollectionsKt___CollectionsKt.asSequence(c21114517dE.LIZ), new Function1<C21112817cx<STATE, ?>, Sequence<? extends Pair<? extends C21117517di<?, ?>, ? extends AbstractC21113017cz<?>>>>() { // from class: com.bytedance.android.anya.BaseMVIViewModel$reflexComponents$2$$special$$inlined$runBlocking$runtime_release$lambda$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Sequence<? extends Pair<? extends C21117517di<?, ?>, ? extends AbstractC21113017cz<?>>> invoke(Object obj) {
                    C21112817cx c21112817cx = (C21112817cx) obj;
                    BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) this.this$0.l0;
                    Collection<AbstractC21117617dj<?, ?>> collectionValues = baseMVIViewModel.LJIIJ().properties.values();
                    Intrinsics.checkExpressionValueIsNotNull(collectionValues, "state.properties.values");
                    Sequence sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(collectionValues), AFLambdaS402S0000000_43.get$arr$(2));
                    if (sequenceFilter != null) {
                        return SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(sequenceFilter, new ALambdaS516S0200000_43(baseMVIViewModel, c21112817cx, 3)), new ALambdaS516S0200000_43(baseMVIViewModel, c21112817cx, 4));
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.sequences.Sequence<R>");
                }
            }));
        } finally {
            reentrantLock.unlock();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1641740siP.class);
        } else {
            objLJFF = null;
        }
        C1641740siP c1641740siP = (C1641740siP) objLJFF;
        if (c1641740siP != null) {
            c1641740siP.LIZLLL(((AssetsListResult) ((ExtraResponse) aLambdaS874S0100000_43.l0).LIZJ).getAssets());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        UserProfileEvent userProfileEvent = new UserProfileEvent(((MediaMultiLinkAnchorMicDialog) aLambdaS874S0100000_43.l0).getUid());
        userProfileEvent.setClickUserPosition("connection_manage_setting");
        userProfileEvent.interactLogLabel = "right_anchor";
        userProfileEvent.setReportSource("anchor_linkmic");
        userProfileEvent.setReportType("data_card_linked_anchor");
        ((MediaMultiLinkAnchorMicDialog) aLambdaS874S0100000_43.l0).getDataCenter().lambda$put$1("cmd_show_user_profile", userProfileEvent);
        ((MediaMultiLinkAnchorMicDialog) aLambdaS874S0100000_43.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        MediaMultiAnchorWindowV2 next;
        Iterator<MediaMultiAnchorWindowV2> it = ((MediaMultiLinkAnchorWindowManager) aLambdaS874S0100000_43.l0).h.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!next.LJFF()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
        if (mediaMultiAnchorWindowV2 == null) {
            return null;
        }
        return mediaMultiAnchorWindowV2.getInterCommentContainer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        MediaMultiAnchorWindowV2 next;
        Iterator<MediaMultiAnchorWindowV2> it = ((MediaMultiLinkAudienceWindowManager) aLambdaS874S0100000_43.l0).i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!next.LJFF()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
        if (mediaMultiAnchorWindowV2 == null) {
            return null;
        }
        return mediaMultiAnchorWindowV2.getInterCommentContainer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [io.reactivex.Observable] */
    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS585S0100000_22(behaviorSubjectCreate, 2)), ((ScoreboardExternalServiceFacade.ScoreboardExternalServiceImpl) aLambdaS874S0100000_43.l0).g);
        Observable observableDistinctUntilChanged = C0PBC.LIZJ(((ScoreboardExternalServiceFacade.ScoreboardExternalServiceImpl) aLambdaS874S0100000_43.l0).f.LJIIIIZZ()).distinctUntilChanged();
        Observable observableDistinctUntilChanged2 = C0PBC.LIZJ(((ScoreboardExternalServiceFacade.ScoreboardExternalServiceImpl) aLambdaS874S0100000_43.l0).f.LJIIJ()).map(new AFunctionS475S0100000_43((Function1) AFLambdaS398S0000000_40.get$arr$(2), 35)).distinctUntilChanged();
        PropertyOwner propertyOwnerLJII = ((ScoreboardExternalServiceFacade.ScoreboardExternalServiceImpl) aLambdaS874S0100000_43.l0).f.LJII();
        int iIntValue = ((Number) propertyOwnerLJII.c).intValue();
        PropertyOwner propertyOwnerLIZJ = propertyOwnerLJII;
        if (iIntValue != 0) {
            propertyOwnerLIZJ = C0PBC.LIZJ(propertyOwnerLJII);
        }
        Observable.combineLatest(observableDistinctUntilChanged, observableDistinctUntilChanged2, propertyOwnerLIZJ.distinctUntilChanged(), new Function3() { // from class: X.0rml
            @Override // io.reactivex.functions.Function3
            public final Object apply(Object obj, Object obj2, Object obj3) {
                Boolean isVisible = (Boolean) obj;
                Boolean isInRegionB = (Boolean) obj2;
                Integer width = (Integer) obj3;
                Intrinsics.checkNotNullParameter(isVisible, "isVisible");
                Intrinsics.checkNotNullParameter(isInRegionB, "isInRegionB");
                Intrinsics.checkNotNullParameter(width, "width");
                return new C0ZPF(isVisible.booleanValue(), isInRegionB.booleanValue(), width.intValue());
            }
        }).subscribe(behaviorSubjectCreate);
        return behaviorSubjectCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS874S0100000_43 aLambdaS874S0100000_43) throws Throwable {
        C1650210sw4.LIZ.getClass();
        if (C1650210sw4.LIZ()) {
            C1650070svq c1650070svq = GiftPanelViewPreloadService.j;
            ((GiftMVITopView) aLambdaS874S0100000_43.l0).getClass();
            View viewLIZ = C1650220sw5.LIZ(R.layout.__res_0x7f0d3826);
            if (viewLIZ != null) {
                ((GiftMVITopView) aLambdaS874S0100000_43.l0).LJIIJJI.addView(viewLIZ);
                return viewLIZ;
            }
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(((GiftMVITopView) aLambdaS874S0100000_43.l0).LJIIJ);
        ((GiftMVITopView) aLambdaS874S0100000_43.l0).getClass();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3826, ((GiftMVITopView) aLambdaS874S0100000_43.l0).LJIIJJI, false);
        ((GiftMVITopView) aLambdaS874S0100000_43.l0).LJIIJJI.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C17PJ c17pj = (C17PJ) aLambdaS874S0100000_43.l0;
        LiveDialog.Builder builder = new LiveDialog.Builder(c17pj.LIZ, 0);
        builder.LIZ.LIZ = 4;
        ReadOnlyProperty readOnlyProperty = C1650090svs.LIZIZ;
        KProperty<?>[] kPropertyArr = C1650090svs.LIZ;
        builder.LIZ.LIZJ = ((C1650100svt) readOnlyProperty.getValue(null, kPropertyArr[0])).LIZIZ();
        builder.LIZ.LIZLLL = ((C1650100svt) readOnlyProperty.getValue(null, kPropertyArr[0])).LIZ();
        builder.LIZJ(0, "我知道了", new DialogInterface.OnClickListener() { // from class: X.17PK
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LJII();
        GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor = c17pj.LIZIZ;
        if (giftEffectConfigurationViewModelForAnchor != null) {
            giftEffectConfigurationViewModelForAnchor.cl1(ClickType.StickerInfoDialog, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C17PB c17pb = (C17PB) aLambdaS874S0100000_43.l0;
        C1148580fsz c1148580fsz = new C1148580fsz();
        C17OZ.LIZ(c1148580fsz);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_voice_setting_close_popup_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            C17OZ.LIZJ(null, "gift_voice_introduce");
            LiveDialog.Builder builder = new LiveDialog.Builder(c17pb.LIZ, 0);
            builder.LIZ.LIZ = 4;
            String strLJ = C1646440spz.LJIIIZ().LJ();
            if (strLJ == null) {
                strLJ = "礼物声音/震动说明";
            }
            builder.LIZ.LIZJ = strLJ;
            String strLIZLLL = C1646440spz.LJIIIZ().LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "部分礼物特效会有声音/震动效果，关闭后，所有礼物均会静音并关闭震动";
            }
            builder.LIZ.LIZLLL = strLIZLLL;
            builder.LIZJ(0, "我知道了", new DialogInterface.OnClickListener() { // from class: X.17PD
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LJII();
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS874S0100000_43 aLambdaS874S0100000_43) {
        C21109117cM c21109117cM = new C21109117cM();
        ((BaseMVIView) aLambdaS874S0100000_43.l0).LJIIJ(c21109117cM);
        List<C21109217cN<STATE, ?, ?>> list = c21109117cM.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C21109217cN c21109217cN = (C21109217cN) it.next();
            Function2<C21105317bk<SUPER_STATE>, SUPER_STATE, InterfaceC21118117do<SUPER_STATE, ITEM_STATE>> function2 = c21109217cN.LIZ;
            BaseMVIView baseMVIView = (BaseMVIView) aLambdaS874S0100000_43.l0;
            Object objInvoke = function2.invoke(baseMVIView.LIZLLL, baseMVIView.LJIILIIL());
            if (objInvoke != null) {
                AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) objInvoke;
                Function1 function1 = c21109217cN.LIZLLL;
                if (function1 != null) {
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1);
                    Function1 function12 = function1;
                    Function function = c21109217cN.LIZIZ;
                    if (function != null) {
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(function, 2);
                        C21111617cl c21111617cl = (C21111617cl) function12.invoke(function);
                        RecyclerView recyclerView = c21109217cN.LIZJ;
                        c21111617cl.b = recyclerView;
                        recyclerView.setAdapter(c21111617cl);
                        Pair pair = TuplesKt.to(abstractC21117617dj.a, c21111617cl);
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type (android.view.ViewGroup, kotlin.Int) -> com.bytedance.android.anya.BaseMVIListItem<com.bytedance.android.anya.MVIState<*>, com.bytedance.android.anya.MVIAction>");
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type ((android.view.ViewGroup, kotlin.Int) -> com.bytedance.android.anya.BaseMVIListItem<com.bytedance.android.anya.MVIState<*>, com.bytedance.android.anya.MVIAction>) -> com.bytedance.android.anya.MVIRecyclerViewAdapter<com.bytedance.android.anya.MVIState<*>>");
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.StateListPropertyImpl<*, *>");
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS874S0100000_43 aLambdaS874S0100000_43) throws Resources.NotFoundException {
        C21108017cB c21108017cB = new C21108017cB();
        ((BaseMVIView) aLambdaS874S0100000_43.l0).LJIIJJI(c21108017cB);
        List<C21107917cA<STATE, ?, ?>> list = c21108017cB.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C21107917cA c21107917cA = (C21107917cA) it.next();
            Function2<C21105317bk<SUPER_STATE>, SUPER_STATE, InterfaceC21118117do<SUPER_STATE, PAGE_STATE>> function2 = c21107917cA.LIZ;
            BaseMVIView baseMVIView = (BaseMVIView) aLambdaS874S0100000_43.l0;
            Object objInvoke = function2.invoke(baseMVIView.LIZLLL, baseMVIView.LJIILIIL());
            if (objInvoke != null) {
                Function1 function1 = c21107917cA.LIZLLL;
                if (function1 != null) {
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1);
                    Function1 function12 = function1;
                    Function function = c21107917cA.LIZIZ;
                    if (function != null) {
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(function, 3);
                        final MVIViewPagerAdapter mVIViewPagerAdapter = (MVIViewPagerAdapter) function12.invoke(function);
                        c21107917cA.LIZJ.setAdapter(mVIViewPagerAdapter);
                        c21107917cA.LIZJ.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.17ce
                            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                            public final void onPageSelected(int i) {
                                MVIViewPagerAdapter mVIViewPagerAdapter2 = mVIViewPagerAdapter;
                                if (i == 0) {
                                    mVIViewPagerAdapter2.getClass();
                                    return;
                                }
                                for (DelegatingMVIBindingImpl delegatingMVIBindingImpl : ((LinkedHashMap) mVIViewPagerAdapter2.b).values()) {
                                    if (((AbstractC21111417cj) delegatingMVIBindingImpl.LIZLLL).LJIIZILJ()) {
                                        ((AbstractC21111417cj) delegatingMVIBindingImpl.LIZLLL).LJIILL();
                                    }
                                }
                            }

                            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                            public final void onPageScrolled(int i, float f, int i2) {
                                MVIViewPagerAdapter mVIViewPagerAdapter2 = mVIViewPagerAdapter;
                                mVIViewPagerAdapter2.getClass();
                                if (i == 0 && f < 0.02f) {
                                    return;
                                }
                                for (DelegatingMVIBindingImpl delegatingMVIBindingImpl : ((LinkedHashMap) mVIViewPagerAdapter2.b).values()) {
                                    if (((AbstractC21111417cj) delegatingMVIBindingImpl.LIZLLL).LJIIZILJ()) {
                                        ((AbstractC21111417cj) delegatingMVIBindingImpl.LIZLLL).LJIILL();
                                    }
                                }
                            }
                        });
                        if (mVIViewPagerAdapter != null) {
                            Pair pair = TuplesKt.to(objInvoke, mVIViewPagerAdapter);
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.MVIViewPagerAdapter<*, *>");
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type (android.view.ViewGroup, kotlin.Int, kotlin.Int) -> com.bytedance.android.anya.BaseMVIPagerItem<com.bytedance.android.anya.MVIState<*>, com.bytedance.android.anya.MVIAction>");
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type ((android.view.ViewGroup, kotlin.Int, kotlin.Int) -> com.bytedance.android.anya.BaseMVIPagerItem<com.bytedance.android.anya.MVIState<*>, com.bytedance.android.anya.MVIAction>) -> com.bytedance.android.anya.MVIViewPagerAdapter<com.bytedance.android.anya.MVIState<*>, com.bytedance.android.anya.MVIAction>");
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.StateListPropertyImpl<STATE, *>");
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS874S0100000_43 aLambdaS874S0100000_43) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1650210sw4.LIZ.getClass();
        if (C1650210sw4.LIZ()) {
            C1650070svq c1650070svq = GiftPanelViewPreloadService.j;
            View viewLIZ = C1650220sw5.LIZ(((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIJ());
            if (viewLIZ != null) {
                ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIIIIZZ.addView(viewLIZ);
                return viewLIZ;
            }
        }
        if (((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIIJ.getXmlPreloadOpt()) {
            try {
                String resourceEntryName = ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJII.getResources().getResourceEntryName(((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIJ());
                Intrinsics.checkNotNullExpressionValue(resourceEntryName, "getResourceEntryName(...)");
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String upperCase = resourceEntryName.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                GiftPanelNitaViewInfo giftPanelNitaViewInfoValueOf = GiftPanelNitaViewInfo.valueOf(upperCase);
                int resId = giftPanelNitaViewInfoValueOf.getResId();
                String tag = giftPanelNitaViewInfoValueOf.getTag();
                Context context = ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJII;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = NitaInflateUtil.LIZ(tag, (Activity) context, resId, ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIIIIZZ);
                ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIIIIZZ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.fra1.ba.BaseGiftMVIViewChildNode$contentView$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJII), ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIJ(), ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIIIIZZ, false);
                ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIIIIZZ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJII), ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIJ(), ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIIIIZZ, false);
            ((BaseGiftMVIViewChildNode) aLambdaS874S0100000_43.l0).LJIIIIZZ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnouncementSettingVideoDialog announcementSettingVideoDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announcementSettingVideoDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS874S0100000_43(BaseGiftMVIViewChildNode baseGiftMVIViewChildNode, BaseGiftMVIViewChildNode<SUPER_STATE, STATE, ACTION> baseGiftMVIViewChildNode2) {
        super(0);
        this.$t = baseGiftMVIViewChildNode2;
        this.l0 = baseGiftMVIViewChildNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(LayoutContext layoutContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = layoutContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(C188V c188v, int i) {
        super(0);
        this.$t = i;
        this.l0 = c188v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnounceRepeatWeekChooseDialog announceRepeatWeekChooseDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = announceRepeatWeekChooseDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AnnounceChooseViewModel announceChooseViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = announceChooseViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS874S0100000_43(Class cls, Class<T> cls2) {
        super(0);
        this.$t = cls2;
        this.l0 = cls;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS874S0100000_43(AbstractC1651980syv abstractC1651980syv, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1651980syv;
    }
}
