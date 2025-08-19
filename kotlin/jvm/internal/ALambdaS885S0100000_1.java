package kotlin.jvm.internal;

import X.AbstractC1979207iN;
import X.AnonymousClass0404;
import X.C03AB;
import X.C03XX;
import X.C03Y7;
import X.C04C6;
import X.C04CE;
import X.C04CH;
import X.C0LZ6;
import X.C1018403rn;
import X.C1028103tM;
import X.C1030803tn;
import X.C1035603uZ;
import X.C1035703ua;
import X.C1065903zS;
import X.C1066003zT;
import X.C1137170faa;
import X.C119Z;
import X.C1201600hGV;
import X.C1202100hHJ;
import X.C1402540mUb;
import X.C1402880mV9;
import X.C1668510tPa;
import X.C1677760teV;
import X.C1697090u9g;
import X.C1748690vUu;
import X.C19353610gt;
import X.C19389610mh;
import X.C19452010wl;
import X.C19VI;
import X.C1B1F;
import X.C1BN0;
import X.C2002107m4;
import X.C2227308hI;
import X.C2250681CwJ;
import X.C2266291DgO;
import X.C788130Up6;
import X.C816130VtA;
import X.C8244033v;
import X.C842403At;
import X.C843603Bf;
import X.C901703Xo;
import X.C901903Xq;
import X.C938603ev;
import X.C950080aip;
import X.C953803hN;
import X.C979603lX;
import X.C981270bX8;
import X.C985403mT;
import X.C985703mW;
import X.C992003nX;
import X.InterfaceC1028803tT;
import X.InterfaceC1033303uC;
import X.InterfaceC1039503vC;
import X.InterfaceC1234520i7b;
import X.InterfaceC1400690mRc;
import X.InterfaceC1404590mXu;
import X.InterfaceC1659530tB6;
import X.InterfaceC847303Cq;
import X.InterfaceC904803Yt;
import X.InterfaceC957903i2;
import X.InterfaceC972203kL;
import X.InterfaceC973003kT;
import X.InterfaceC986203mb;
import X.InterfaceC986403md;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.model.response.PromotionBargainFlipPrice;
import com.bytedance.android.livesdk.ceremony.view.StaticBorderView;
import com.bytedance.android.livesdk.gift.platform.business.normal.anim.compat.ObjectAnimatorCompat;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyledBackgroundPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.dito.view.DitoDefaultLoadMore;
import com.bytedance.ies.ugc.aweme.photos.feed.entrance.slidesphotos.FeedPhotosOptComponent;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2BackFromSecondPageComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment;
import com.ss.android.ugc.aweme.account.credential.component.MPFAccountCredentialProfileDotComponent;
import com.ss.android.ugc.aweme.album.flow.common.CommentFlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.album.flow.common.ImFlowControlUIAlbumTop;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.challenge.ui.title.TitleBarWithBoxWidget;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentPublishPermissionPanelItemV2;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentFeedBridgeComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentFeedSwitchHandleComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentFeedSyncBridgeComponent;
import com.ss.android.ugc.aweme.collect.component.DitoCollectTopBgView;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectFilterView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedBottomPreviewNextPresenter;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootPresenter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentResizePresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2FocusPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2StatsReportPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.lynx.Story2FeedHunterPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.lynx.Story2HunterBottomDividerPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides.Story2SlidesTagPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.sticker.Story2FeedStickerPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2VideoCoverPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.widget.Story2VideoPlayBtnPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.logic.NewFriendNoticeLogic;
import com.ss.android.ugc.aweme.familiar.friends_story.logic.StoryFlowLiveLogic;
import com.ss.android.ugc.aweme.familiar.multitab.component.FFPageReportComponent;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.feature.provider.LiveFeatureProvider;
import com.ss.android.ugc.aweme.feed.helper.citycard.CityCardPresenter;
import com.ss.android.ugc.aweme.feed.helper.citycard.CityCardVideoMaskHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeModulesManager;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui.FeedPauseModeBottomBarAnimationPresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui.FeedPauseModeIntroPresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeAnimateHelper;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.dislike.FilterLocalDislikeHandler;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedFrameLabelReportPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.feed.subtitle.FeedSubtitlePresenter;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.flashmob.FlashMobFeedPlayComponent;
import com.ss.android.ugc.aweme.follow.guide.LowFollowGuideDataComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment.MPFLogMessageNoticeComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.longclick.LongTouchEventType;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedCommentListPresenter;
import com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedDiggListPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedLVideoEndingPointPresenter;
import com.ss.android.ugc.aweme.longvideoplus.highlights.OSeekBarHighlightSeekBarDrawer;
import com.ss.android.ugc.aweme.mate.obd.ui.MateObdBottomTabComponent;
import com.ss.android.ugc.aweme.mate.obd.ui.MateObdStoryFlowLogic;
import com.ss.android.ugc.aweme.mate.obd.ui.MateObdTopTabComponent;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule;
import com.ss.android.ugc.aweme.memories.player.PlayerExtKt;
import com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder;
import com.ss.android.ugc.aweme.message.redPoint.MessageTabDotIMBizManager;
import com.ss.android.ugc.aweme.mix.component.FeedCompilationComponent;
import com.ss.android.ugc.aweme.mix.recommend.quick.fragment.presenter.RecommendFragmentTopPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.PlayableCardSmallWindowPendantPresenter;
import com.ss.android.ugc.aweme.newdetail.component.PoiBottomSpaceView;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailStatusView;
import com.ss.android.ugc.aweme.payment.ability.PaymentAwardTimingAbility;
import com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts.FeedNewSeriesRTSBarProvider;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletAdMaskPresenter;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletInnerStickyBottomPresenter;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.StickyBottomViewState;
import com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v1.presenter.DrawPendantProgressPresenter;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v1.presenter.DrawPendantTextPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.gaokao.AiGaokaoPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input.HandleSearchAiInputPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input.HandleSendBtnPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.HandleRSInvisiblePresenter;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.edit.sticker.hit.ScrollColorTextView;
import com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2;
import com.ss.android.ugc.aweme.tools.infini.brush.view.BrushColorBottomItemView;
import com.ss.android.ugc.aweme.tools.infini.brush.view.BrushColorView;
import com.ss.android.ugc.aweme.utils.FrameLabelBuildHelper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterPicture;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.Questionnaire;
import com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationRemindUICreator;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateHandler;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceUICreator;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryUICreator;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUICreator;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUICreator;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenUICreator;
import com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUICreator;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUICreator;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantUIBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeAnimationRemindUICreator;
import com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserBackBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserBackUICreator;
import com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserBackUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.only_extend.OnlyExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect.PendantSatisfactionCollectBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect.PendantSatisfactionCollectUICreator;
import com.ss.android.ugc.campaign.coin.alienation.picture_center_extend.PictureCenterBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.picture_center_extend.PictureCenterUICreator;
import com.ss.android.ugc.campaign.coin.alienation.picture_center_extend.PictureCenterUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUICreator;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUICreator;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantBottomTextPresenter;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantProgressPresenter;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.tt.miniapp.video.plugin.feature.debug.DebugItem;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class ALambdaS885S0100000_1 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C953803hN c953803hN, int i) {
        super(1);
        this.$t = i;
        this.l0 = c953803hN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C985703mW c985703mW, int i) {
        super(1);
        this.$t = i;
        this.l0 = c985703mW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C992003nX c992003nX, int i) {
        super(1);
        this.$t = i;
        this.l0 = c992003nX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C1018403rn c1018403rn, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1018403rn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C1065903zS c1065903zS, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1065903zS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(AnonymousClass0404 anonymousClass0404, int i) {
        super(1);
        this.$t = i;
        this.l0 = anonymousClass0404;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C04CH c04ch, int i) {
        super(1);
        this.$t = i;
        this.l0 = c04ch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C816130VtA c816130VtA, int i) {
        super(1);
        this.$t = i;
        this.l0 = c816130VtA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C1202100hHJ c1202100hHJ, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1202100hHJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C19VI c19vi, int i) {
        super(1);
        this.$t = i;
        this.l0 = c19vi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C1B1F c1b1f, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1b1f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(C2250681CwJ c2250681CwJ, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2250681CwJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Context context, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(ViewGroup viewGroup, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(EditText editText, int i) {
        super(1);
        this.$t = i;
        this.l0 = editText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PromotionBargainFlipPrice promotionBargainFlipPrice, int i) {
        super(1);
        this.$t = i;
        this.l0 = promotionBargainFlipPrice;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(StaticBorderView staticBorderView, int i) {
        super(1);
        this.$t = i;
        this.l0 = staticBorderView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(ObjectAnimatorCompat objectAnimatorCompat, int i) {
        super(1);
        this.$t = i;
        this.l0 = objectAnimatorCompat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(ECWindowDialogStyledBackgroundPresenter eCWindowDialogStyledBackgroundPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCWindowDialogStyledBackgroundPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(DitoDefaultLoadMore ditoDefaultLoadMore, int i) {
        super(1);
        this.$t = i;
        this.l0 = ditoDefaultLoadMore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedPhotosOptComponent feedPhotosOptComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedPhotosOptComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(NearbyC2BackFromSecondPageComponent nearbyC2BackFromSecondPageComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = nearbyC2BackFromSecondPageComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(IDLXBridgeMethod.Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(SimpleDraweeView simpleDraweeView, int i) {
        super(1);
        this.$t = i;
        this.l0 = simpleDraweeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(IntegratedLoginFragment integratedLoginFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = integratedLoginFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(OneKeyLoginFragmentV2 oneKeyLoginFragmentV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = oneKeyLoginFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(TrustedEnvLoginFragment trustedEnvLoginFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = trustedEnvLoginFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MPFAccountCredentialProfileDotComponent mPFAccountCredentialProfileDotComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mPFAccountCredentialProfileDotComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(CommentFlowControlUIAlbumPreviewBottom commentFlowControlUIAlbumPreviewBottom, int i) {
        super(1);
        this.$t = i;
        this.l0 = commentFlowControlUIAlbumPreviewBottom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(ImFlowControlUIAlbumTop imFlowControlUIAlbumTop, int i) {
        super(1);
        this.$t = i;
        this.l0 = imFlowControlUIAlbumTop;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(UrlModel urlModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = urlModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MomentPublishPermissionPanelItemV2 momentPublishPermissionPanelItemV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = momentPublishPermissionPanelItemV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MomentFeedBridgeComponent momentFeedBridgeComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = momentFeedBridgeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MomentFeedSwitchHandleComponent momentFeedSwitchHandleComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = momentFeedSwitchHandleComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MomentFeedSyncBridgeComponent momentFeedSyncBridgeComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = momentFeedSyncBridgeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(DitoCollectTopBgView ditoCollectTopBgView, int i) {
        super(1);
        this.$t = i;
        this.l0 = ditoCollectTopBgView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(DitoPoiCollectFilterView ditoPoiCollectFilterView, int i) {
        super(1);
        this.$t = i;
        this.l0 = ditoPoiCollectFilterView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(CommentFeedBottomPreviewNextPresenter commentFeedBottomPreviewNextPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = commentFeedBottomPreviewNextPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS885S0100000_1(Observer observer, Observer<String> observer2) {
        super(1);
        this.$t = observer2;
        this.l0 = observer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(NearbyC2Fragment nearbyC2Fragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = nearbyC2Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(BaseDetailRootPresenter baseDetailRootPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseDetailRootPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(F2FFragmentV2 f2FFragmentV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = f2FFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2ContentResizePresenter story2ContentResizePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2ContentResizePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2StatsReportPresenter story2StatsReportPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2StatsReportPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2FeedHunterPresenter story2FeedHunterPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2FeedHunterPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2HunterBottomDividerPresenter story2HunterBottomDividerPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2HunterBottomDividerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2SlidesTagPresenter story2SlidesTagPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2SlidesTagPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2FeedStickerPresenter story2FeedStickerPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2FeedStickerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2VideoCoverPresenter story2VideoCoverPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2VideoCoverPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2VideoPlayBtnPresenter story2VideoPlayBtnPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2VideoPlayBtnPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(NewFriendNoticeLogic newFriendNoticeLogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = newFriendNoticeLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(StoryFlowLiveLogic storyFlowLiveLogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = storyFlowLiveLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FFPageReportComponent fFPageReportComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = fFPageReportComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedTypeConfig feedTypeConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedTypeConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(DetailPagePanelParams detailPagePanelParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = detailPagePanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(CityCardPresenter cityCardPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = cityCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedPauseModeModulesManager feedPauseModeModulesManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedPauseModeModulesManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedPauseModeBottomBarAnimationPresenter feedPauseModeBottomBarAnimationPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedPauseModeBottomBarAnimationPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedPauseModeIntroPresenter feedPauseModeIntroPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedPauseModeIntroPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FilterLocalDislikeHandler filterLocalDislikeHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = filterLocalDislikeHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedFrameLabelReportPresenter feedFrameLabelReportPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedFrameLabelReportPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedConfigExt feedConfigExt, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedConfigExt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedSubtitlePresenter feedSubtitlePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedSubtitlePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FlashMobFeedPlayComponent flashMobFeedPlayComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = flashMobFeedPlayComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(LowFollowGuideDataComponent lowFollowGuideDataComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = lowFollowGuideDataComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MPFLogMessageNoticeComponent mPFLogMessageNoticeComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mPFLogMessageNoticeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2FeedCommentListPresenter story2FeedCommentListPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2FeedCommentListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2FeedDiggListPresenter story2FeedDiggListPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2FeedDiggListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(QModel qModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS885S0100000_1(QArchLiveData qArchLiveData, QArchLiveData<Boolean> qArchLiveData2) {
        super(1);
        this.$t = qArchLiveData2;
        this.l0 = qArchLiveData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedLVideoEndingPointPresenter feedLVideoEndingPointPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedLVideoEndingPointPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(OSeekBarHighlightSeekBarDrawer oSeekBarHighlightSeekBarDrawer, int i) {
        super(1);
        this.$t = i;
        this.l0 = oSeekBarHighlightSeekBarDrawer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MateObdBottomTabComponent mateObdBottomTabComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mateObdBottomTabComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MateObdStoryFlowLogic mateObdStoryFlowLogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = mateObdStoryFlowLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MateObdTopTabComponent mateObdTopTabComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mateObdTopTabComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter newVideoCutDetailInfoPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = newVideoCutDetailInfoPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(MemoriesThemeVideoViewHolder memoriesThemeVideoViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = memoriesThemeVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedCompilationComponent feedCompilationComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedCompilationComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(RecommendFragmentTopPresenter recommendFragmentTopPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = recommendFragmentTopPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PlayableCardSmallWindowPendantPresenter playableCardSmallWindowPendantPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = playableCardSmallWindowPendantPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PoiBottomSpaceView poiBottomSpaceView, int i) {
        super(1);
        this.$t = i;
        this.l0 = poiBottomSpaceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PoiDetailStatusView poiDetailStatusView, int i) {
        super(1);
        this.$t = i;
        this.l0 = poiDetailStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PaymentAwardTimingAbility paymentAwardTimingAbility, int i) {
        super(1);
        this.$t = i;
        this.l0 = paymentAwardTimingAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FeedNewSeriesRTSBarProvider feedNewSeriesRTSBarProvider, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedNewSeriesRTSBarProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PlayletAdMaskPresenter playletAdMaskPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = playletAdMaskPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = playletInnerStickyBottomPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(StoryFriendsPermissionDialog storyFriendsPermissionDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = storyFriendsPermissionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(DrawPendantProgressPresenter drawPendantProgressPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = drawPendantProgressPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(DrawPendantTextPresenter drawPendantTextPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = drawPendantTextPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(AiGaokaoPresenter aiGaokaoPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = aiGaokaoPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(HandleSearchAiInputPresenter handleSearchAiInputPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = handleSearchAiInputPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(HandleSendBtnPresenter handleSendBtnPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = handleSendBtnPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(HandleRSInvisiblePresenter handleRSInvisiblePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = handleRSInvisiblePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(ECAISearchEditView eCAISearchEditView, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCAISearchEditView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(ScrollColorTextView scrollColorTextView, int i) {
        super(1);
        this.$t = i;
        this.l0 = scrollColorTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(InfiniBrushSceneV2 infiniBrushSceneV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniBrushSceneV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(CoinAnimationRemindUICreator coinAnimationRemindUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = coinAnimationRemindUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(AbsCommonExtendUICreator absCommonExtendUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = absCommonExtendUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(BusinessStateHandler businessStateHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = businessStateHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(CrowdFirstCycleExperienceUICreator crowdFirstCycleExperienceUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = crowdFirstCycleExperienceUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(CrowdIncentiveLotteryUICreator crowdIncentiveLotteryUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = crowdIncentiveLotteryUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(LargeAmountOpenNormalUICreator largeAmountOpenNormalUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = largeAmountOpenNormalUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(LargeAmountOpenUICreator largeAmountOpenUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = largeAmountOpenUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(NetAnimationRemindUICreator netAnimationRemindUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = netAnimationRemindUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(NewPendantStyleUICreator newPendantStyleUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = newPendantStyleUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(NewPendantStyleUIHandler newPendantStyleUIHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = newPendantStyleUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(NewPendantUIBusinessOwner newPendantUIBusinessOwner, int i) {
        super(1);
        this.$t = i;
        this.l0 = newPendantUIBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(NodeAnimationRemindUICreator nodeAnimationRemindUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = nodeAnimationRemindUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(OldUserBackUICreator oldUserBackUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = oldUserBackUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(OldUserBackUIHandler oldUserBackUIHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = oldUserBackUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PendantSatisfactionCollectUICreator pendantSatisfactionCollectUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = pendantSatisfactionCollectUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PictureCenterUICreator pictureCenterUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = pictureCenterUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(PictureCenterUIHandler pictureCenterUIHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = pictureCenterUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(UnLoginCountDownUICreator unLoginCountDownUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = unLoginCountDownUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(WatchVideoExperienceUICreator watchVideoExperienceUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = watchVideoExperienceUICreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(CoinPendantView coinPendantView, int i) {
        super(1);
        this.$t = i;
        this.l0 = coinPendantView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FloatViewLayout floatViewLayout, int i) {
        super(1);
        this.$t = i;
        this.l0 = floatViewLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(EcomPendantBottomTextPresenter ecomPendantBottomTextPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = ecomPendantBottomTextPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(EcomPendantProgressPresenter ecomPendantProgressPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = ecomPendantProgressPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Object obj, int i) {
        super(1);
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS885S0100000_1(ArrayList arrayList, ArrayList<String> arrayList2) {
        super(1);
        this.$t = arrayList2;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS885S0100000_1(List list, List<Long> list2) {
        super(1);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Set set, int i) {
        super(1);
        this.$t = i;
        this.l0 = set;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS885S0100000_1(Function0 function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS885S0100000_1(Function1 function1, Function1<? super Boolean, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS885S0100000_1(Function2 function2, Function2<? super Integer, ? super Aweme, Boolean> function22) {
        super(1);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(OnlyExtendUICreator onlyExtendUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = onlyExtendUICreator;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(bool);
        function1.invoke(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Story2FocusPresenter) aLambdaS885S0100000_1.l0).X();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Story2FocusPresenter) aLambdaS885S0100000_1.l0).X();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((C816130VtA) aLambdaS885S0100000_1.l0).createViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Number) obj).intValue();
        View view = (View) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(view);
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Number) obj).intValue();
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(bool);
        function1.invoke(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Number) obj).intValue();
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        MessageTabDotIMBizManager messageTabDotIMBizManager = MessageTabDotIMBizManager.LIZ;
        function1.invoke(MessageTabDotIMBizManager.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Boolean) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        FeedCompilationComponent feedCompilationComponent = (FeedCompilationComponent) aLambdaS885S0100000_1.l0;
        feedCompilationComponent.onPageSelected(feedCompilationComponent.LJJLIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str = (String) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(str);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(bool);
        function1.invoke(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((QArchLiveData) aLambdaS885S0100000_1.l0).setValue((Boolean) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        HandleSendBtnPresenter handleSendBtnPresenter = (HandleSendBtnPresenter) aLambdaS885S0100000_1.l0;
        handleSendBtnPresenter.V(handleSendBtnPresenter.U());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.ss.android.ugc.effectmanager.effect.model.Effect] */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Ref.ObjectRef) aLambdaS885S0100000_1.l0).element = (Effect) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(bool);
        function1.invoke(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str = (String) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(str);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View view = (View) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.ss.android.ugc.effectmanager.effect.model.Effect] */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Ref.ObjectRef) aLambdaS885S0100000_1.l0).element = (Effect) obj;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ?? it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.ObjectRef) aLambdaS885S0100000_1.l0).element = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Number) obj).intValue();
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Number) obj).intValue();
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        ((NewPendantUIBusinessOwner) aLambdaS885S0100000_1.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((List) aLambdaS885S0100000_1.l0).get(((Number) obj).intValue());
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((List) aLambdaS885S0100000_1.l0).get(((Number) obj).intValue());
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((List) aLambdaS885S0100000_1.l0).get(((Number) obj).intValue());
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((List) aLambdaS885S0100000_1.l0).get(((Number) obj).intValue());
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((List) aLambdaS885S0100000_1.l0).get(((Number) obj).intValue());
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, aLambdaS885S0100000_1.l0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String title = (String) obj;
        Intrinsics.checkNotNullParameter(title, "title");
        return (String) ((Ref.ObjectRef) aLambdaS885S0100000_1.l0).element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Number) obj).intValue();
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Disposable disposable = (Disposable) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(disposable);
        function1.invoke(disposable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Boolean) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        List list = (List) obj;
        if (list != null) {
            ((List) aLambdaS885S0100000_1.l0).addAll(list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        List list = (List) obj;
        if (list != null) {
            ((List) aLambdaS885S0100000_1.l0).addAll(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(TitleBarWithBoxWidget titleBarWithBoxWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = titleBarWithBoxWidget;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getFirst(), aLambdaS885S0100000_1.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((List) aLambdaS885S0100000_1.l0).contains(it.getFirst()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentActivity activity = ((F2FFragmentV2) aLambdaS885S0100000_1.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Story2ContentResizePresenter) aLambdaS885S0100000_1.l0).hasBind()) {
            ((Story2ContentResizePresenter) aLambdaS885S0100000_1.l0).Y();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((StaticBorderView) aLambdaS885S0100000_1.l0).setShow(false);
        ((StaticBorderView) aLambdaS885S0100000_1.l0).setAlpha(0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        InterfaceC986403md interfaceC986403mdLJLLLL;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE) && (interfaceC986403mdLJLLLL = ((C985703mW) aLambdaS885S0100000_1.l0).b.LJLLLL()) != null) {
            interfaceC986403mdLJLLLL.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        it.LJIIJJI.LIZIZ = true;
        return (IFeedViewHolder) function1.invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ((ViewGroup) aLambdaS885S0100000_1.l0).setBackground(new BitmapDrawable(bitmap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIIJJI.LIZ = true;
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((FeedTypeConfig) aLambdaS885S0100000_1.l0).LIZLLL.invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C816130VtA) aLambdaS885S0100000_1.l0).getClass();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((FeedTypeConfig) aLambdaS885S0100000_1.l0).LIZLLL.invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        it.LJIIJJI.LIZIZ = true;
        return (IFeedViewHolder) function1.invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IFeedViewHolder) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Boolean) ((Function2) aLambdaS885S0100000_1.l0).invoke(Integer.valueOf(it.getFeedType()), it.getAweme());
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Function1) aLambdaS885S0100000_1.l0).invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View view;
        Rect it = (Rect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Fragment fragment = ((DetailPagePanelParams) aLambdaS885S0100000_1.l0).fragment;
        if (fragment != null && (view = fragment.getView()) != null) {
            view.getGlobalVisibleRect(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View view;
        Rect it = (Rect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Fragment fragment = ((DetailPagePanelParams) aLambdaS885S0100000_1.l0).fragment;
        if (fragment != null && (view = fragment.getView()) != null) {
            view.getGlobalVisibleRect(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        return Boolean.valueOf(((IFeedPauseModeBizModuleFactory) obj).LJJII(((FeedPauseModeModulesManager) aLambdaS885S0100000_1.l0).LIZ.getFeedParamP()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        C1BN0 mPFTabChangeAbility;
        InterfaceC1234520i7b interfaceC1234520i7b = (InterfaceC1234520i7b) ((Ref.ObjectRef) aLambdaS885S0100000_1.l0).element;
        if (interfaceC1234520i7b != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.zM0(interfaceC1234520i7b, "homepage_hot_container");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((FeedConfigExt) aLambdaS885S0100000_1.l0).LJII(it, it.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedConfigExt feedConfigExt = (FeedConfigExt) aLambdaS885S0100000_1.l0;
        it.getClass();
        Intrinsics.checkNotNullParameter(feedConfigExt, "<set-?>");
        it.LJIIL = feedConfigExt;
        return ((FeedConfigExt) aLambdaS885S0100000_1.l0).createViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        AnonymousClass0404 anonymousClass0404 = (AnonymousClass0404) aLambdaS885S0100000_1.l0;
        anonymousClass0404.c = false;
        ViewGroup.LayoutParams layoutParams = anonymousClass0404.getLayoutParams();
        AnonymousClass0404 anonymousClass04042 = (AnonymousClass0404) aLambdaS885S0100000_1.l0;
        layoutParams.height = anonymousClass04042.e;
        anonymousClass04042.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View view = (View) obj;
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = ((Ref.IntRef) aLambdaS885S0100000_1.l0).element;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View view = (View) obj;
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = ((Ref.IntRef) aLambdaS885S0100000_1.l0).element;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, ((Throwable) obj).toString());
        ((Function1) aLambdaS885S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(path);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        List list = (List) obj;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS885S0100000_1.l0, R.id.send);
        int i = 0;
        if (list == null || list.isEmpty()) {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LongTouchEventType longTouchEventType = LongTouchEventType.EVENT_VALUE_INTERVAL;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS885S0100000_1.l0;
        int i = intRef.element;
        intRef.element = i + 1;
        return new C842403At(longTouchEventType, i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        MotionEvent it = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C842403At(LongTouchEventType.EVENT_VALUE_UP, ((Ref.IntRef) aLambdaS885S0100000_1.l0).element);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id._2g3_res_0x7f0ab924).text((String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(((PromotionBargainFlipPrice) aLambdaS885S0100000_1.l0).getPrice());
        it.setSuffixText(((PromotionBargainFlipPrice) aLambdaS885S0100000_1.l0).getSuffix());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Function1 it = (Function1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MemoriesThemeVideoViewHolder) aLambdaS885S0100000_1.l0).n4.remove(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Activity) aLambdaS885S0100000_1.l0).isFinishing()) {
            ((Activity) aLambdaS885S0100000_1.l0).finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Activity) aLambdaS885S0100000_1.l0).isFinishing()) {
            ((Activity) aLambdaS885S0100000_1.l0).finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Activity) aLambdaS885S0100000_1.l0).isFinishing()) {
            ((Activity) aLambdaS885S0100000_1.l0).finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Activity) aLambdaS885S0100000_1.l0).isFinishing()) {
            ((Activity) aLambdaS885S0100000_1.l0).finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Activity) aLambdaS885S0100000_1.l0).isFinishing()) {
            ((Activity) aLambdaS885S0100000_1.l0).finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        PoiBottomSpaceView poiBottomSpaceView = (PoiBottomSpaceView) aLambdaS885S0100000_1.l0;
        poiBottomSpaceView.getClass();
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("height");
            ViewGroup.LayoutParams layoutParams = poiBottomSpaceView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iOptInt;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiBottomSpaceView, layoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ALog.i(((PaymentAwardTimingAbility) aLambdaS885S0100000_1.l0).LJIJJLI(), "report watch time success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ecd);
        imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f060198));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Function1) aLambdaS885S0100000_1.l0).invoke(Float.valueOf(((Number) obj).floatValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(new ALambdaS52S1000000_1((String) params, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(new ALambdaS52S1000000_1((String) params, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(new ALambdaS52S1000000_1((String) params, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Map<String, ? extends Object> it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((IDLXBridgeMethod.Callback) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(new ALambdaS18S0001000_1(C950080aip.LIZ((String) params), 52));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(new ALambdaS18S0001000_1(C950080aip.LIZ((String) params), 53));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object param) {
        Intrinsics.checkNotNullParameter(param, "param");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(new ALambdaS52S1000000_1((String) param, 15));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object param) {
        Intrinsics.checkNotNullParameter(param, "param");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(new ALambdaS52S1000000_1((String) param, 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((PlayletAdMaskPresenter) aLambdaS885S0100000_1.l0).getView().setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        User user = (User) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNullParameter(function1, "<this>");
        if (user != null) {
            function1.invoke(user);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((List) aLambdaS885S0100000_1.l0).add(Integer.valueOf(((Number) obj).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((TextView) ((DrawPendantTextPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.gjd).view()).setText((String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, ((ECWindowDialogStyledBackgroundPresenter) aLambdaS885S0100000_1.l0).q0()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        TextView textView = ((ECAISearchEditView) aLambdaS885S0100000_1.l0).G;
        if (textView != null) {
            textView.setVisibility(8);
        }
        SmartImageView smartImageView = ((ECAISearchEditView) aLambdaS885S0100000_1.l0).H;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) throws JSONException {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        ((JSONObject) aLambdaS885S0100000_1.l0).put((String) entry.getKey(), entry.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View doIfNotNull = (View) obj;
        Intrinsics.checkNotNullParameter(doIfNotNull, "$this$doIfNotNull");
        ((ViewGroup) aLambdaS885S0100000_1.l0).addView(doIfNotNull);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1065903zS) aLambdaS885S0100000_1.l0).getClass();
        C1066003zT.LIZ.onNext(Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Canvas commit = (Canvas) obj;
        Intrinsics.checkNotNullParameter(commit, "$this$commit");
        super/*android.widget.TextView*/.onDraw(commit);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Object[] it = (Object[]) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Object[] it = (Object[]) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view).addView(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        AbsCommonExtendUIHandler absCommonExtendUIHandler = (AbsCommonExtendUIHandler) aLambdaS885S0100000_1.l0;
        absCommonExtendUIHandler.LJ = false;
        absCommonExtendUIHandler.LIZ.LJIIJJI(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((CrowdFirstCycleExperienceUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((CrowdFirstCycleExperienceUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((CrowdIncentiveLotteryUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((CrowdIncentiveLotteryUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((LargeAmountOpenNormalUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((LargeAmountOpenNormalUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((LargeAmountOpenUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((LargeAmountOpenUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((NewPendantStyleUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((NewPendantStyleUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        PictureCenterBusinessOwner pictureCenterBusinessOwner = ((PictureCenterUIHandler) aLambdaS885S0100000_1.l0).LIZ;
        if (pictureCenterBusinessOwner.LIZJ != null) {
            pictureCenterBusinessOwner.LIZJ = null;
            C1028103tM.LIZIZ(pictureCenterBusinessOwner);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        Function1<View, Unit> containerClickListener = ((CoinPendantView) aLambdaS885S0100000_1.l0).getContainerClickListener();
        if (containerClickListener != null) {
            containerClickListener.invoke(throttleClick);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((FloatViewLayout) aLambdaS885S0100000_1.l0).getMState().setValue(Integer.valueOf(((Number) obj).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRouter.buildRoute((Activity) aLambdaS885S0100000_1.l0, it).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (!((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
            ((View) aLambdaS885S0100000_1.l0).clearAnimation();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ArrayList) aLambdaS885S0100000_1.l0).add(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ArrayList) aLambdaS885S0100000_1.l0).add(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        return Boolean.valueOf(!((Set) aLambdaS885S0100000_1.l0).contains(((Map.Entry) obj).getKey()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS885S0100000_1.l0, R.id.yhg);
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            TextView textView = (TextView) aLambdaS885S0100000_1.l0;
            if (textView != null) {
                ViewExtensionsKt.LJIIIIZZ(textView);
            }
        } else {
            TextView textView2 = (TextView) aLambdaS885S0100000_1.l0;
            if (textView2 != null) {
                ViewExtensionsKt.makeGone(textView2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        MPFAccountCredentialProfileDotComponent mPFAccountCredentialProfileDotComponent = (MPFAccountCredentialProfileDotComponent) aLambdaS885S0100000_1.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("隐藏红点结果：");
        sb.append(iIntValue);
        StringBuilderCache.release(sb);
        mPFAccountCredentialProfileDotComponent.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        MPFAccountCredentialProfileDotComponent mPFAccountCredentialProfileDotComponent = (MPFAccountCredentialProfileDotComponent) aLambdaS885S0100000_1.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("展示红点结果：");
        sb.append(iIntValue);
        StringBuilderCache.release(sb);
        mPFAccountCredentialProfileDotComponent.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Integer pos = (Integer) obj;
        Intrinsics.checkNotNullParameter(pos, "pos");
        return new Pair(pos, (Aweme) aLambdaS885S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int i;
        CommentFlowControlUIAlbumPreviewBottom commentFlowControlUIAlbumPreviewBottom = (CommentFlowControlUIAlbumPreviewBottom) aLambdaS885S0100000_1.l0;
        if (((Integer) obj).intValue() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        commentFlowControlUIAlbumPreviewBottom.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int i;
        ImFlowControlUIAlbumTop imFlowControlUIAlbumTop = (ImFlowControlUIAlbumTop) aLambdaS885S0100000_1.l0;
        if (((Integer) obj).intValue() > 0) {
            i = 8;
        } else {
            i = 0;
        }
        imFlowControlUIAlbumTop.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) throws JSONException {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        ((JSONObject) aLambdaS885S0100000_1.l0).put((String) entry.getKey(), entry.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtTextView dmtTextView = ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).s;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("namedTitleText");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtTextView dmtTextView = ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).f8884t;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultTitleText");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtTextView dmtTextView = ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).f8884t;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultTitleText");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtTextView dmtTextView = ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).s;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("namedTitleText");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS885S0100000_1.l0).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Object objLIZ = ((C979603lX) obj).LIZ();
        if (objLIZ != null) {
            ((Observer) aLambdaS885S0100000_1.l0).onChanged(objLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str = (String) obj;
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            Intrinsics.checkNotNull(str);
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Boolean) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Boolean) ((Function1) aLambdaS885S0100000_1.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String type = (String) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(type);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(LiveFeatureProvider liveFeatureProvider, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveFeatureProvider;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return TuplesKt.to(Integer.valueOf(((ViewGroup) aLambdaS885S0100000_1.l0).getWidth()), Integer.valueOf(((ViewGroup) aLambdaS885S0100000_1.l0).getHeight()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String aid;
        Boolean bool = (Boolean) obj;
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = ((Story2FeedHunterPresenter) aLambdaS885S0100000_1.l0).j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" holderViewRecycled: ");
        sb.append(bool);
        socialLog.LIZLLL("Story2HunterPtr", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Pair pair = (Pair) obj;
        Story2FeedStickerPresenter story2FeedStickerPresenter = (Story2FeedStickerPresenter) aLambdaS885S0100000_1.l0;
        story2FeedStickerPresenter.X(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), 0, 0, story2FeedStickerPresenter.j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && (num.intValue() == 17 || num.intValue() == 2)) {
            ((ConcurrentHashMap) ((StoryFlowLiveLogic) aLambdaS885S0100000_1.l0).d).clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082a00);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS885S0100000_1.l0, R.color.__res_0x7f06103a));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str = (String) obj;
        if (str != null) {
            ((FFPageReportComponent) aLambdaS885S0100000_1.l0).getClass();
            if (Intrinsics.areEqual(str, "friend_moment") || Intrinsics.areEqual(str, "friend_list")) {
                ((FFPageReportComponent) aLambdaS885S0100000_1.l0).a.put(str, Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (CommercializeGlueService.LJJIFFI().LJIJ(it.LIZ) && ((FeedTypeConfig) aLambdaS885S0100000_1.l0).LIZIZ.invoke(it).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS885S0100000_1.l0, R.id.icon);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new BitmapDrawable(((View) aLambdaS885S0100000_1.l0).getResources(), bitmap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (CommercializeGlueService.LJJIFFI().LJIILL(it.LIZ) && ((FeedTypeConfig) aLambdaS885S0100000_1.l0).LIZIZ.invoke(it).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        for (View view : (List) aLambdaS885S0100000_1.l0) {
            view.setVisibility(8);
            view.setAlpha(0.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082a00);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f0622e2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b93);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082aea);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f0601f4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((LiveFeatureProvider) aLambdaS885S0100000_1.l0).LIZIZ = System.currentTimeMillis();
            ((LiveFeatureProvider) aLambdaS885S0100000_1.l0).LIZJ = System.currentTimeMillis() - AppMonitor.INSTANCE.getLastTimeEnterBackground();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            CityCardVideoMaskHelper cityCardVideoMaskHelper = ((CityCardPresenter) aLambdaS885S0100000_1.l0).a;
            View view = cityCardVideoMaskHelper.LIZJ;
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, cityCardVideoMaskHelper.LJI);
                cityCardVideoMaskHelper.LIZ(view);
            }
            Animator animator = cityCardVideoMaskHelper.LJII;
            if (animator != null) {
                animator.cancel();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        for (View view : (List) aLambdaS885S0100000_1.l0) {
            view.setVisibility(0);
            view.setAlpha(1.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView;
        Bitmap bitmap = (Bitmap) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bitmap = ");
        sb.append(bitmap);
        C901903Xq.LIZ(StringBuilderCache.release(sb));
        View view = (View) aLambdaS885S0100000_1.l0;
        if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
            imageView.setImageBitmap(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String aid;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = (Aweme) aLambdaS885S0100000_1.l0;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        return Boolean.valueOf(Intrinsics.areEqual(aid, aid2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Aweme aweme = (Aweme) obj;
        Iterator<T> it = ((FilterLocalDislikeHandler) aLambdaS885S0100000_1.l0).removeConditions.iterator();
        while (it.hasNext()) {
            Function1 function1 = (Function1) it.next();
            Intrinsics.checkNotNull(aweme);
            if (((Boolean) function1.invoke(aweme)).booleanValue()) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        FeedFrameLabelReportPresenter feedFrameLabelReportPresenter = (FeedFrameLabelReportPresenter) aLambdaS885S0100000_1.l0;
        feedFrameLabelReportPresenter.a = true;
        if (feedFrameLabelReportPresenter.b && FrameLabelBuildHelper.LIZ) {
            FrameLabelBuildHelper.LJ = false;
            BlockCheckServiceImpl.LJI().LIZJ(FrameLabelBuildHelper.LJFF);
            ScheduledFuture<?> scheduledFuture = FrameLabelBuildHelper.LJIIJ;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            FrameLabelBuildHelper.LJIIJ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Context context = ((EditText) aLambdaS885S0100000_1.l0).getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(R.string.__res_0x7f112e70), null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View setBackgroundAttrs = (View) obj;
        Intrinsics.checkNotNullParameter(setBackgroundAttrs, "$this$setBackgroundAttrs");
        ViewGroup.LayoutParams layoutParams = setBackgroundAttrs.getLayoutParams();
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            Activity activity = (Activity) aLambdaS885S0100000_1.l0;
            marginLayoutParams.setMarginStart((int) UIUtils.dip2Px(activity, 8.0f));
            marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(activity, 8.0f));
        }
        setBackgroundAttrs.setElevation(UIUtils.dip2Px((Activity) aLambdaS885S0100000_1.l0, 16.0f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Fragment fragmentP = ((LowFollowGuideDataComponent) aLambdaS885S0100000_1.l0).a.getFragmentP();
        if (fragmentP != null && fragmentP.isResumed() && zBooleanValue) {
            CrashlyticsWrapper.log("LowFollowGuideDataComponent", "clearData");
            Set<String> set = C843603Bf.LIZ;
            C843603Bf.LIZ.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("底tab 可见性回调");
        sb.append(bool);
        ALog.i("MPFTaskPageComponent", StringBuilderCache.release(sb));
        FrameLayout frameLayout = (FrameLayout) aLambdaS885S0100000_1.l0;
        if (bool.booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = ((MPFLogMessageNoticeComponent) aLambdaS885S0100000_1.l0).getActivity();
            c788130Up6.getClass();
            InterfaceC847303Cq interfaceC847303Cq = (InterfaceC847303Cq) C788130Up6.LJFF(InterfaceC847303Cq.class, activity);
            if (interfaceC847303Cq != null) {
                interfaceC847303Cq.nS0();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String eventType;
        Aweme aweme;
        HashMap<String, String> mobParams;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS885S0100000_1.l0;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "homepage_square") && (aweme = ((VideoItemParams) aLambdaS885S0100000_1.l0).getAweme()) != null && (mobParams = aweme.getMobParams()) != null) {
            String str = mobParams.get("current_position");
            if (StringExtKt.isNotNullOrEmpty(str)) {
                it.appendParam("current_position", str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS885S0100000_1.l0, R.id.kf2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Comment cmt = (Comment) obj;
        Intrinsics.checkNotNullParameter(cmt, "cmt");
        List list = (List) aLambdaS885S0100000_1.l0;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((Comment) it.next()).getCid(), cmt.getCid())) {
                    z = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((Story2FeedCommentListPresenter) aLambdaS885S0100000_1.l0).g.LIZ());
        sb.append(", ");
        sb.append(it);
        ALog.d("Story2FeedCommentListPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((Story2FeedDiggListPresenter) aLambdaS885S0100000_1.l0).g.LIZ());
        sb.append(", ");
        sb.append(it);
        ALog.d("Story2FeedDiggListPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        if (((Boolean) obj).booleanValue() && (interfaceC1659530tB6 = ((FeedLVideoEndingPointPresenter) aLambdaS885S0100000_1.l0).LJJIZ().mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever((FeedLVideoEndingPointPresenter) aLambdaS885S0100000_1.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String aid;
        Pair pair = (Pair) obj;
        String str = (String) pair.getFirst();
        long jLongValue = ((Number) pair.getSecond()).longValue();
        if (str.length() > 0) {
            Aweme aweme = ((OSeekBarHighlightSeekBarDrawer) aLambdaS885S0100000_1.l0).mAweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                ((OSeekBarHighlightSeekBarDrawer) aLambdaS885S0100000_1.l0).videoDurationChange(jLongValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C19389610mh.LIZ("MateObdBottomTabComponent - try pause play when show");
            if (((MateObdBottomTabComponent) aLambdaS885S0100000_1.l0).a.feedPlayerContext().LJIJJLI(((MateObdBottomTabComponent) aLambdaS885S0100000_1.l0).getCurrentAweme())) {
                ((MateObdBottomTabComponent) aLambdaS885S0100000_1.l0).a.feedPlayerContext().LJJIJIL(((MateObdBottomTabComponent) aLambdaS885S0100000_1.l0).getCurrentAweme(), true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ((NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id._2g7_res_0x7f0ab928).text((String) obj);
        ((ImageView) ((NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.m64).view()).setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            Query queryFind = ((NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id._2g2_res_0x7f0ab923);
            queryFind.visible();
            queryFind.text(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            Query queryFind = ((NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id._2ut_res_0x7f0abb52);
            queryFind.visible();
            queryFind.text(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int i;
        View view = ((NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id._2g4_res_0x7f0ab925).view();
        if (((Boolean) obj).booleanValue()) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null && ((Number) pair.getFirst()).intValue() == 0) {
            if (!((Boolean) pair.getSecond()).booleanValue()) {
                ((View) aLambdaS885S0100000_1.l0).setAlpha(0.0f);
            } else {
                PlayerExtKt.LIZ((View) aLambdaS885S0100000_1.l0, ((Boolean) pair.getSecond()).booleanValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null && ((Number) pair.getFirst()).intValue() != 0) {
            PlayerExtKt.LIZ((View) aLambdaS885S0100000_1.l0, ((Boolean) pair.getSecond()).booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b96);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Function1<Float, Unit> it = (Function1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Float f = ((MemoriesThemeVideoViewHolder) aLambdaS885S0100000_1.l0).r4;
        if (f != null) {
            it.invoke(Float.valueOf(f.floatValue()));
        }
        ((MemoriesThemeVideoViewHolder) aLambdaS885S0100000_1.l0).n4.add(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f081445);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Map<String, String> mapLJII;
        EventMapBuilder builder = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Aweme aweme = (Aweme) aLambdaS885S0100000_1.l0;
        if (aweme != null && C1697090u9g.LJIIJJI(aweme) && (mapLJII = C1697090u9g.LJII("homepage_mediumvideo", "click_landscape", null, (Aweme) aLambdaS885S0100000_1.l0, null, Boolean.FALSE)) != null) {
            builder.appendParam(mapLJII);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((PlayableCardSmallWindowPendantPresenter) aLambdaS885S0100000_1.l0).getView().setVisibility(8);
        } else {
            ((PlayableCardSmallWindowPendantPresenter) aLambdaS885S0100000_1.l0).getView().setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PoiDetailStatusView) aLambdaS885S0100000_1.l0).LJJJLIIL(((Number) it.getSecond()).intValue(), (String) it.getFirst());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String strLJIJJLI = ((PaymentAwardTimingAbility) aLambdaS885S0100000_1.l0).LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report watch time fail, msg=");
        sb.append(((Throwable) obj).getMessage());
        ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f060280));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Pair pair = (Pair) obj;
        if (((Boolean) pair.getFirst()).booleanValue() && !((Boolean) pair.getSecond()).booleanValue()) {
            ((C1B1F) aLambdaS885S0100000_1.l0).LJIIIIZZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        List<Function0<Unit>> listLJJIJL = ((FeedNewSeriesRTSBarProvider) aLambdaS885S0100000_1.l0).LJJIJL();
        if (listLJJIJL != null) {
            Iterator<T> it = listLJJIJL.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str = (String) obj;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = ((StoryFriendsPermissionDialog) aLambdaS885S0100000_1.l0).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Intrinsics.checkNotNull(str);
            duxToastV2.LJFF(fragmentActivityRequireActivity, new DuxToastContent.DuxToastTextContent(str), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (ComparisonsKt__ComparisonsKt.compareValues((Long) obj, 100L) > 0 && ((SimpleDraweeView) aLambdaS885S0100000_1.l0).getVisibility() == 0) {
            ((SimpleDraweeView) aLambdaS885S0100000_1.l0).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Float f = (Float) obj;
        SimpleRoundProgress simpleRoundProgress = (SimpleRoundProgress) ((DrawPendantProgressPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.gi__res_0x7f0a2e74).view();
        Intrinsics.checkNotNull(f);
        simpleRoundProgress.setProgress(f.floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Float f = (Float) obj;
        TextView textView = (TextView) ((DrawPendantTextPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.gjd).view();
        Intrinsics.checkNotNull(f);
        textView.setTextSize(1, f.floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch campus card guide dialog shown status failed: ");
        sb.append((Throwable) obj);
        CrashlyticsWrapper.log(6, "CampusGuideDialogHelper", StringBuilderCache.release(sb));
        ((Function0) aLambdaS885S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f0601f4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((HandleRSInvisiblePresenter) aLambdaS885S0100000_1.l0).getView(), R.id.wkt);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (bool.booleanValue()) {
                i = 4;
            } else {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRetainPopup, success=");
        sb.append(zBooleanValue);
        ALog.i("BackPresenter", StringBuilderCache.release(sb));
        if (!zBooleanValue) {
            ((Function0) aLambdaS885S0100000_1.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report arrived notices ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS885S0100000_1.l0, null, null, null, 0, null, null, 63, null));
        sb.append(", ");
        sb.append((BaseResponse) obj);
        socialLog.LIZLLL("Notice_Latency", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report arrived notices error ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS885S0100000_1.l0, null, null, null, 0, null, null, 63, null));
        sb.append(", ");
        sb.append(((Throwable) obj).getMessage());
        socialLog.LIZLLL("Notice_Latency", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Canvas commit = (Canvas) obj;
        Intrinsics.checkNotNullParameter(commit, "$this$commit");
        ((ScrollColorTextView) aLambdaS885S0100000_1.l0).getClass();
        commit.translate(0.0f, 0.0f);
        commit.drawPaint(((ScrollColorTextView) aLambdaS885S0100000_1.l0).a);
        ((ScrollColorTextView) aLambdaS885S0100000_1.l0).getClass();
        commit.translate(-0.0f, 0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Canvas commit = (Canvas) obj;
        Intrinsics.checkNotNullParameter(commit, "$this$commit");
        ((ScrollColorTextView) aLambdaS885S0100000_1.l0).getClass();
        Intrinsics.checkNotNull(null);
        commit.drawBitmap((Bitmap) null, 0.0f, 0.0f, (Paint) null);
        ((ScrollColorTextView) aLambdaS885S0100000_1.l0).getClass();
        Intrinsics.checkNotNull(null);
        commit.drawBitmap((Bitmap) null, 0.0f, 0.0f, ((ScrollColorTextView) aLambdaS885S0100000_1.l0).b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        BrushColorView brushColorView;
        int iIntValue = ((Number) obj).intValue();
        BrushColorBottomItemView brushColorBottomItemView = ((InfiniBrushSceneV2) aLambdaS885S0100000_1.l0).g;
        if (brushColorBottomItemView != null && (brushColorView = brushColorBottomItemView.b) != null) {
            brushColorView.e = iIntValue;
            Paint paint = brushColorView.a;
            Intrinsics.checkNotNull(paint);
            paint.setColor(brushColorView.e);
            brushColorView.invalidate();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b89);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ValueAnimator anim = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(anim, "anim");
        View view = (View) aLambdaS885S0100000_1.l0;
        if (view != null) {
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setScaleX(((Float) animatedValue).floatValue());
        }
        View view2 = (View) aLambdaS885S0100000_1.l0;
        if (view2 != null) {
            Object animatedValue2 = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view2.setScaleY(((Float) animatedValue2).floatValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f08178e);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082a00);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((CoinAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((CoinAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(5, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((CoinAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((CoinAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(5, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((AbsCommonExtendUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick);
        C04CE.LIZIZ.eventHelper().LJFF(((AbsCommonExtendUICreator) aLambdaS885S0100000_1.l0).LIZ.LJ(), true, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS885S0100000_1 r3, java.lang.Object r4) {
        /*
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r3 = r3.l0
            com.bytedance.ies.ugc.aweme.dito.view.DitoDefaultLoadMore r3 = (com.bytedance.ies.ugc.aweme.dito.view.DitoDefaultLoadMore) r3
            java.lang.Object r2 = r4.getFirst()
            java.lang.Object r0 = r4.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            if (r2 == 0) goto L32
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r3.getModel()
            if (r0 == 0) goto L30
            X.0zhb r0 = r0.LIZIZ
            if (r0 == 0) goto L30
            java.lang.String r0 = r0.LIZIZ
        L27:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L32
        L2d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            r0 = 0
            goto L27
        L32:
            r0 = 1
            if (r1 != r0) goto L38
            r3.B = r0
            goto L2d
        L38:
            r3.getClass()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS885S0100000_1.invoke$30(kotlin.jvm.internal.ALambdaS885S0100000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((FirstCycleVideoExperienceUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((FirstCycleVideoExperienceUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(99991, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((FirstCycleVideoExperienceUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((FirstCycleVideoExperienceUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(99991, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((NetAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        C04CE.LIZIZ.eventHelper().LJFF(((NetAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LIZ.LJ(), true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((NetAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        C04CE.LIZIZ.eventHelper().LJFF(((NetAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LIZ.LJ(), true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((NodeAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((NodeAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(2, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((NodeAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((NodeAnimationRemindUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(2, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((OldUserBackUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((OldUserBackUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(1, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((OldUserBackUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((OldUserBackUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(1, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("edgeExtend ");
        sb.append(zBooleanValue);
        campaignLogger.i("OldUserBackUIHandler", StringBuilderCache.release(sb));
        OldUserBackBusinessOwner oldUserBackBusinessOwner = ((OldUserBackUIHandler) aLambdaS885S0100000_1.l0).LIZ;
        if (oldUserBackBusinessOwner.LIZJ != null) {
            oldUserBackBusinessOwner.LIZJ = null;
            C1028103tM.LIZIZ(oldUserBackBusinessOwner);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((PictureCenterUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((PictureCenterUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(4, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((PictureCenterUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((PictureCenterUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(4, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((UnLoginCountDownUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((UnLoginCountDownUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(99992, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((UnLoginCountDownUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((UnLoginCountDownUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(99992, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((WatchVideoExperienceUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "center");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((WatchVideoExperienceUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(99993, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((WatchVideoExperienceUICreator) aLambdaS885S0100000_1.l0).LJIIIIZZ(throttleClick, "extend");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((WatchVideoExperienceUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(99993, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("active pendant failed ");
        sb.append(((Throwable) obj).getMessage());
        C1137170faa.LIZ(4, "FusionCoinAdapterImpl", StringBuilderCache.release(sb));
        ((Function1) aLambdaS885S0100000_1.l0).invoke(Boolean.FALSE);
        ToastUtil.showToast(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestHideService, t=");
        sb.append((Throwable) obj);
        campaignLogger.e("CoinHideManager", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String strLIZ;
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        C04C6 c04c6LIZLLL = ((C04CH) aLambdaS885S0100000_1.l0).LIZLLL();
        if (c04c6LIZLLL == null || (strLIZ = c04c6LIZLLL.LIZ()) == null) {
            strLIZ = "去修改";
        }
        duxButton.setText(strLIZ);
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton.getContext(), R.color.__res_0x7f0601f4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str = (String) obj;
        Query queryFind = ((EcomPendantBottomTextPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.b_o_res_0x7f0a1307);
        if (!TextUtils.isEmpty(str)) {
            queryFind.visibility(0);
            queryFind.text(str);
        } else {
            queryFind.visibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        View view = (View) aLambdaS885S0100000_1.l0;
        if (view.getPaddingLeft() != iIntValue) {
            ((View) aLambdaS885S0100000_1.l0).setPadding(iIntValue, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Float f = (Float) obj;
        SimpleRoundProgress simpleRoundProgress = (SimpleRoundProgress) ((EcomPendantProgressPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.progress).view();
        Intrinsics.checkNotNull(f);
        simpleRoundProgress.setProgress(f.floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Drawable drawable;
        View view = ((EcomPendantProgressPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.k23).view();
        if (((Boolean) obj).booleanValue()) {
            drawable = null;
        } else {
            drawable = ContextCompat.getDrawable(((EcomPendantProgressPresenter) aLambdaS885S0100000_1.l0).getQContext().context(), R.drawable.__res_0x7f080c9a);
        }
        view.setBackground(drawable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3711, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        textView.setGravity(17);
        if (function1 != null) {
            function1.invoke(textView);
        }
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3712, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        textView.setText(R.string.load_status_click_retry);
        textView.setGravity(17);
        if (function1 != null) {
            function1.invoke(textView);
        }
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f0611af));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Object next;
        DebugItem it = (DebugItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator it2 = ((List) aLambdaS885S0100000_1.l0).iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (Intrinsics.areEqual(((DebugItem) next).getLabel(), it.getLabel())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        DebugItem debugItem = (DebugItem) next;
        boolean z = false;
        if (debugItem != null && debugItem.getOverride()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String source = (String) obj;
        if (!TextUtils.isEmpty(source)) {
            NearbyC2BackFromSecondPageComponent nearbyC2BackFromSecondPageComponent = (NearbyC2BackFromSecondPageComponent) aLambdaS885S0100000_1.l0;
            Intrinsics.checkNotNull(source);
            nearbyC2BackFromSecondPageComponent.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click:");
            sb.append(source);
            log.d("NearbyC2Recognition", StringBuilderCache.release(sb));
            nearbyC2BackFromSecondPageComponent.i = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int visibility;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS885S0100000_1.l0, R.id.vz6);
        if (zBooleanValue && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                visibility = 4;
            } else {
                visibility = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(visibility);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int visibility;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS885S0100000_1.l0, R.id.vz6);
        if (zBooleanValue && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                visibility = 4;
            } else {
                visibility = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(visibility);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object value) {
        Integer num;
        Intrinsics.checkNotNullParameter(value, "value");
        if ((value instanceof Integer) && (num = (Integer) value) != null) {
            ((View) aLambdaS885S0100000_1.l0).getLayoutParams().height = num.intValue();
        }
        ((View) aLambdaS885S0100000_1.l0).requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            View view = (View) aLambdaS885S0100000_1.l0;
            Intrinsics.checkNotNull(view);
            ViewExtensionsKt.LJIIIIZZ(view);
        } else {
            View view2 = (View) aLambdaS885S0100000_1.l0;
            Intrinsics.checkNotNull(view2);
            ViewExtensionsKt.makeGone(view2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        float fFloatValue;
        Float f;
        ValueAnimator it = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        function1.invoke(Float.valueOf(fFloatValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int iIntValue;
        Integer num;
        ValueAnimator it = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        function1.invoke(Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object value) {
        Integer num;
        Intrinsics.checkNotNullParameter(value, "value");
        if ((value instanceof Integer) && (num = (Integer) value) != null) {
            ((View) aLambdaS885S0100000_1.l0).getLayoutParams().width = num.intValue();
        }
        ((View) aLambdaS885S0100000_1.l0).requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082a00);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060be7));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2((Function0) aLambdaS885S0100000_1.l0, 1515));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        for (View view : ((Map) ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).I.getValue()).keySet()) {
            if (view != null) {
                view.setAlpha(1 - fFloatValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        for (View view : ((Map) ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).I.getValue()).keySet()) {
            if (view != null) {
                view.setAlpha(fFloatValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        DmtTextView dmtTextView = ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).s;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("namedTitleText");
            dmtTextView = null;
        }
        dmtTextView.setAlpha(fFloatValue);
        DmtTextView dmtTextView3 = ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).f8884t;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultTitleText");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setAlpha(1 - fFloatValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        C03Y7 doAnimate = (C03Y7) obj;
        Intrinsics.checkNotNullParameter(doAnimate, "$this$doAnimate");
        ALambdaS885S0100000_1 aLambdaS885S0100000_12 = new ALambdaS885S0100000_1((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0, 65);
        doAnimate.getClass();
        doAnimate.c = aLambdaS885S0100000_12;
        doAnimate.a = new ALambdaS885S0100000_1((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0, 66);
        doAnimate.b = new ALambdaS885S0100000_1((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0, 67);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        DmtTextView dmtTextView = ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).s;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("namedTitleText");
            dmtTextView = null;
        }
        dmtTextView.setAlpha(1 - fFloatValue);
        DmtTextView dmtTextView3 = ((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0).f8884t;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultTitleText");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setAlpha(fFloatValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((View) aLambdaS885S0100000_1.l0).getWidth(), ((View) aLambdaS885S0100000_1.l0).getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.setDensity(480);
        ((View) aLambdaS885S0100000_1.l0).draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        C03Y7 doAnimate = (C03Y7) obj;
        Intrinsics.checkNotNullParameter(doAnimate, "$this$doAnimate");
        ALambdaS885S0100000_1 aLambdaS885S0100000_12 = new ALambdaS885S0100000_1((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0, 69);
        doAnimate.getClass();
        doAnimate.c = aLambdaS885S0100000_12;
        doAnimate.a = new ALambdaS885S0100000_1((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0, 70);
        doAnimate.b = new ALambdaS885S0100000_1((TitleBarWithBoxWidget) aLambdaS885S0100000_1.l0, 71);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        boolean z;
        Integer num = (Integer) obj;
        DuxCheckBox duxCheckBox = (DuxCheckBox) ((MomentPublishPermissionPanelItemV2) aLambdaS885S0100000_1.l0).LIZ(R.id.b8a);
        int i = ((MomentPublishPermissionPanelItemV2) aLambdaS885S0100000_1.l0).b;
        if (num != null && num.intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        duxCheckBox.setChecked(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Boolean value;
        C1402880mV9 c1402880mV9LJJLI;
        QArchLiveData<Boolean> qArchLiveData;
        Boolean bool = (Boolean) obj;
        C1402880mV9 c1402880mV9LJJLI2 = ((MomentFeedBridgeComponent) aLambdaS885S0100000_1.l0).LJJLI();
        if (c1402880mV9LJJLI2 != null && (qArchLiveData = c1402880mV9LJJLI2.b) != null) {
            value = qArchLiveData.getValue();
        } else {
            value = null;
        }
        if (!Intrinsics.areEqual(bool, value) && (c1402880mV9LJJLI = ((MomentFeedBridgeComponent) aLambdaS885S0100000_1.l0).LJJLI()) != null) {
            Intrinsics.checkNotNull(bool);
            c1402880mV9LJJLI.b.setValue(Boolean.valueOf(bool.booleanValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        InterfaceC1400690mRc it = (InterfaceC1400690mRc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(((MomentFeedSwitchHandleComponent) aLambdaS885S0100000_1.l0).LJIILIIL().u81().getValue(), Boolean.TRUE)) {
            MomentUtilsInnerKt.LJIILIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        C979603lX pos = (C979603lX) obj;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Integer num = (Integer) pos.LIZ();
        if (num != null) {
            final int iIntValue = num.intValue();
            VerticalViewPager verticalViewPagerLJFF = ((MomentFeedSyncBridgeComponent) aLambdaS885S0100000_1.l0).a.feedViewPagerContext().LJFF();
            if (verticalViewPagerLJFF != null) {
                final MomentFeedSyncBridgeComponent momentFeedSyncBridgeComponent = (MomentFeedSyncBridgeComponent) aLambdaS885S0100000_1.l0;
                TimonTransmit.android_view_View_post(verticalViewPagerLJFF, new Runnable() { // from class: X.0mXp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        momentFeedSyncBridgeComponent.LJIILJJIL().LIZJ().LIZIZ(momentFeedSyncBridgeComponent, iIntValue);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        VerticalViewPager verticalViewPagerLJFF;
        C979603lX it = (C979603lX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final String str = (String) it.LIZ();
        if (str != null && (verticalViewPagerLJFF = ((MomentFeedSyncBridgeComponent) aLambdaS885S0100000_1.l0).a.feedViewPagerContext().LJFF()) != null) {
            final MomentFeedSyncBridgeComponent momentFeedSyncBridgeComponent = (MomentFeedSyncBridgeComponent) aLambdaS885S0100000_1.l0;
            TimonTransmit.android_view_View_post(verticalViewPagerLJFF, new Runnable() { // from class: X.0mXo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    momentFeedSyncBridgeComponent.LJIILJJIL().LIZJ().LIZ(momentFeedSyncBridgeComponent.n, str);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        C1402880mV9 c1402880mV9LJJLI;
        InterfaceC1400690mRc interfaceC1400690mRcYk1;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (it.LJI == 35000) {
            InterfaceC1404590mXu interfaceC1404590mXu = (InterfaceC1404590mXu) ((Function0) aLambdaS885S0100000_1.l0).invoke();
            Aweme aweme = it.LIZ;
            Intrinsics.checkNotNullParameter(interfaceC1404590mXu, "<this>");
            if (aweme != null && (c1402880mV9LJJLI = interfaceC1404590mXu.LJJLI()) != null && (interfaceC1400690mRcYk1 = c1402880mV9LJJLI.Yk1(aweme)) != null && C1402540mUb.LIZJ(interfaceC1400690mRcYk1)) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$81(kotlin.jvm.internal.ALambdaS885S0100000_1 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r4 = (com.ss.android.ugc.aweme.feed.adapter.TypeParams) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r1 = r4.LJI
            r0 = 35000(0x88b8, float:4.9045E-41)
            if (r1 != r0) goto L36
            java.lang.Object r0 = r3.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r3 = r0.invoke()
            X.0mXu r3 = (X.InterfaceC1404590mXu) r3
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.LIZ
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1 = 0
            if (r2 == 0) goto L2c
            X.0mV9 r0 = r3.LJJLI()
            if (r0 == 0) goto L2c
            X.0mRc r1 = r0.Yk1(r2)
        L2c:
            boolean r0 = r1 instanceof X.C1400670mRa
            if (r0 == 0) goto L36
            r0 = 1
        L31:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L36:
            r0 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS885S0100000_1.invoke$81(kotlin.jvm.internal.ALambdaS885S0100000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(((Activity) aLambdaS885S0100000_1.l0).getString(R.string.__res_0x7f112d72));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082a00);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f060280));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getSecond()).intValue() == 0) {
            ((DitoPoiCollectFilterView) aLambdaS885S0100000_1.l0).LJJL(false);
        } else {
            ((DitoPoiCollectFilterView) aLambdaS885S0100000_1.l0).LJJL(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b89);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS885S0100000_1.l0, R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS885S0100000_1.l0, R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String source = (String) obj;
        if (!TextUtils.isEmpty(source)) {
            C981270bX8 c981270bX8 = ((NearbyC2Fragment) aLambdaS885S0100000_1.l0).L;
            Intrinsics.checkNotNull(source);
            c981270bX8.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click:");
            sb.append(source);
            log.d("NearbyC2Recognition", StringBuilderCache.release(sb));
            c981270bX8.LIZ = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num = (Integer) obj;
        View view = ((BaseDetailRootPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.cmp).view();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            Intrinsics.checkNotNull(num);
            marginLayoutParams.topMargin = num.intValue();
            marginLayoutParams2 = marginLayoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue = ((Number) obj).intValue();
        View view = (View) aLambdaS885S0100000_1.l0;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
            return null;
        }
        View view2 = (View) aLambdaS885S0100000_1.l0;
        marginLayoutParams.setMarginStart(iIntValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(FirstCycleVideoExperienceUICreator firstCycleVideoExperienceUICreator, int i) {
        super(1);
        this.$t = i;
        this.l0 = firstCycleVideoExperienceUICreator;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Story2StatsReportPresenter story2StatsReportPresenter;
        Aweme aweme;
        String aid;
        Integer pageType;
        String eventType;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE) && (aweme = (story2StatsReportPresenter = (Story2StatsReportPresenter) aLambdaS885S0100000_1.l0).j) != null && (aid = aweme.getAid()) != null) {
            int awemeType = aweme.getAwemeType();
            InterfaceC972203kL interfaceC972203kL = story2StatsReportPresenter.g.i;
            if (interfaceC972203kL != null && (pageType = interfaceC972203kL.getPageType()) != null) {
                int iIntValue = pageType.intValue();
                InterfaceC972203kL interfaceC972203kL2 = story2StatsReportPresenter.g.i;
                if (interfaceC972203kL2 != null && (eventType = interfaceC972203kL2.getEventType()) != null && !Intrinsics.areEqual(aid, Story2StatsReportPresenter.o)) {
                    Story2StatsReportPresenter.o = aid;
                    C2266291DgO.LIZ(iIntValue, aid, awemeType, aweme, null, (IBDNetworkTagContextProvider) story2StatsReportPresenter.n.getValue());
                    C2266291DgO.LIZLLL(aweme, eventType);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int itemCount;
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        if (((Boolean) obj).booleanValue()) {
            Story2HunterBottomDividerPresenter story2HunterBottomDividerPresenter = (Story2HunterBottomDividerPresenter) aLambdaS885S0100000_1.l0;
            int iLIZ = story2HunterBottomDividerPresenter.g.LIZ();
            InterfaceC972203kL interfaceC972203kL = story2HunterBottomDividerPresenter.g.i;
            if (interfaceC972203kL != null && (interfaceC986203mbLIZIZ = interfaceC972203kL.LIZIZ()) != null) {
                itemCount = interfaceC986203mbLIZIZ.getItemCount();
            } else {
                itemCount = 0;
            }
            if (iLIZ >= itemCount - 1) {
                View view = story2HunterBottomDividerPresenter.n;
                if (view != null) {
                    view.setVisibility(4);
                }
            } else {
                View view2 = story2HunterBottomDividerPresenter.n;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        } else {
            View view3 = ((Story2HunterBottomDividerPresenter) aLambdaS885S0100000_1.l0).n;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        List<ImageUrlStruct> list;
        DuxTextView duxTextView;
        Integer num = (Integer) obj;
        Story2SlidesTagPresenter story2SlidesTagPresenter = (Story2SlidesTagPresenter) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Aweme aweme = story2SlidesTagPresenter.j;
        if (aweme != null && (list = aweme.images) != null && (duxTextView = story2SlidesTagPresenter.o) != null) {
            duxTextView.setText(story2SlidesTagPresenter.getQContext().context().getString(R.string.__res_0x7f118689, String.valueOf(iIntValue + 1), String.valueOf(list.size())));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String aid;
        String str = (String) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Story2_cover_pre: showVideoCover aid = ");
        Aweme aweme = ((Story2VideoCoverPresenter) aLambdaS885S0100000_1.l0).j;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", isFromCache = ");
        Aweme aweme2 = ((Story2VideoCoverPresenter) aLambdaS885S0100000_1.l0).j;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.isFromFamiliarCache());
        }
        sb.append(numValueOf);
        sb.append(", reason = ");
        sb.append(str);
        C1677760teV.LIZ(StringBuilderCache.release(sb));
        ((Story2VideoCoverPresenter) aLambdaS885S0100000_1.l0).showCover();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String aid;
        SmartImageView smartImageView;
        String str = (String) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Story2_cover_pre: hideVideoCover aid = ");
        Aweme aweme = ((Story2VideoCoverPresenter) aLambdaS885S0100000_1.l0).j;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", isFromCache = ");
        Aweme aweme2 = ((Story2VideoCoverPresenter) aLambdaS885S0100000_1.l0).j;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.isFromFamiliarCache());
        }
        sb.append(numValueOf);
        sb.append(", reason = ");
        sb.append(str);
        C1677760teV.LIZ(StringBuilderCache.release(sb));
        Story2VideoCoverPresenter story2VideoCoverPresenter = (Story2VideoCoverPresenter) aLambdaS885S0100000_1.l0;
        SmartImageView smartImageView2 = story2VideoCoverPresenter.n;
        if (smartImageView2 != null && smartImageView2.getVisibility() == 0 && (smartImageView = story2VideoCoverPresenter.n) != null) {
            smartImageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        C1668510tPa c1668510tPa;
        C1668510tPa c1668510tPa2;
        C1668510tPa c1668510tPa3;
        MutableLiveData mutableLiveData;
        Integer num;
        MutableLiveData mutableLiveData2;
        Integer num2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Story2VideoPlayBtnPresenter story2VideoPlayBtnPresenter = (Story2VideoPlayBtnPresenter) aLambdaS885S0100000_1.l0;
        if (!NetworkUtils.isNetworkAvailable(story2VideoPlayBtnPresenter.d)) {
            DmtToast.makeNegativeToast(story2VideoPlayBtnPresenter.d, R.string.network_unavailable).show();
        } else {
            Aweme aweme = story2VideoPlayBtnPresenter.j;
            if (aweme != null && aweme.getVideo() != null && (((c1668510tPa = story2VideoPlayBtnPresenter.s) == null || (mutableLiveData2 = c1668510tPa.w) == null || (num2 = (Integer) mutableLiveData2.getValue()) == null || num2.intValue() != 3) && (((c1668510tPa2 = story2VideoPlayBtnPresenter.s) == null || (mutableLiveData = c1668510tPa2.w) == null || (num = (Integer) mutableLiveData.getValue()) == null || num.intValue() != 4) && (c1668510tPa3 = story2VideoPlayBtnPresenter.s) != null))) {
                c1668510tPa3.c.setValue(Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Boolean boolValueOf;
        if (FamiliarTabService.INSTANCE.baseService().LLILZIL()) {
            ((NewFriendNoticeLogic) aLambdaS885S0100000_1.l0).LJIIIIZZ("更新底 tab 胶囊");
            C119Z c119z = C119Z.LIZ;
            if (C119Z.LJII() > 0) {
                ((NewFriendNoticeLogic) aLambdaS885S0100000_1.l0).LJIIIZ();
            } else {
                NewFriendNoticeLogic newFriendNoticeLogic = (NewFriendNoticeLogic) aLambdaS885S0100000_1.l0;
                InterfaceC986203mb interfaceC986203mbLIZIZ = newFriendNoticeLogic.b.LIZIZ();
                if (interfaceC986203mbLIZIZ != null) {
                    boolValueOf = Boolean.valueOf(interfaceC986203mbLIZIZ.iD("STORY_FLOW_NEW_FRIENDS_VIEW_HOLDER"));
                } else {
                    boolValueOf = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryHideNewFriendNotice, result = ");
                sb.append(boolValueOf);
                newFriendNoticeLogic.LJIIIIZZ(StringBuilderCache.release(sb));
            }
        } else {
            ((NewFriendNoticeLogic) aLambdaS885S0100000_1.l0).LJIIIIZZ("更新顶 tab 胶囊:顶 tab 常驻,统一在数据接口返回后插入,此处兜底插入下");
            ((NewFriendNoticeLogic) aLambdaS885S0100000_1.l0).LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str;
        String str2 = (String) obj;
        FFPageReportComponent fFPageReportComponent = (FFPageReportComponent) aLambdaS885S0100000_1.l0;
        fFPageReportComponent.getClass();
        if (str2 != null) {
            if (Intrinsics.areEqual(str2, "friend_moment")) {
                str = "homepage_familiar";
            } else if (Intrinsics.areEqual(str2, "friend_list")) {
                str = str2;
            }
            Boolean bool = fFPageReportComponent.a.get(str2);
            if (bool == null || bool.booleanValue()) {
                C19353610gt.LIZLLL(C985403mT.LIZ(str), str);
                if (!Intrinsics.areEqual("homepage_familiar", str)) {
                    C19353610gt.LIZIZ("homepage_familiar");
                }
            }
            fFPageReportComponent.a.put(str2, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        FrameLayout.LayoutParams layoutParams;
        View setBackgroundAttrs = (View) obj;
        Intrinsics.checkNotNullParameter(setBackgroundAttrs, "$this$setBackgroundAttrs");
        ViewGroup.LayoutParams layoutParams2 = setBackgroundAttrs.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            C2250681CwJ c2250681CwJ = (C2250681CwJ) aLambdaS885S0100000_1.l0;
            double d = 8;
            layoutParams.setMarginStart(UnitUtils.dp2px(d));
            layoutParams.setMarginEnd(UnitUtils.dp2px(d));
            c2250681CwJ.getClass();
            double d2 = 15;
            layoutParams.bottomMargin = UnitUtils.dp2px(d2);
            layoutParams.topMargin = UnitUtils.dp2px(d2);
        }
        setBackgroundAttrs.setElevation(16.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS885S0100000_1.l0;
        if (C19452010wl.LIZIZ.LIZLLL().LJII(Integer.valueOf(it.LJ), it.getEventType(), it.LIZ, Integer.valueOf(it.LJI)) && !C8244033v.LIZ() && ((Boolean) function1.invoke(it)).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String aid;
        Boolean bool = (Boolean) obj;
        Aweme aweme = ((FeedSubtitlePresenter) aLambdaS885S0100000_1.l0).videoItemParams.getAweme();
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme awemeAl1 = C2002107m4.al1(((FeedSubtitlePresenter) aLambdaS885S0100000_1.l0).getQContext().activity());
        if (awemeAl1 != null) {
            aid2 = awemeAl1.getAid();
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            if (bool.booleanValue()) {
                FeedSubtitlePresenter feedSubtitlePresenter = (FeedSubtitlePresenter) aLambdaS885S0100000_1.l0;
                if (feedSubtitlePresenter.T(feedSubtitlePresenter.videoItemParams.getAweme())) {
                    ((FeedSubtitlePresenter) aLambdaS885S0100000_1.l0).V(true);
                }
            } else {
                ((FeedSubtitlePresenter) aLambdaS885S0100000_1.l0).V(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String aid;
        Integer num = (Integer) obj;
        Aweme aweme = ((FeedSubtitlePresenter) aLambdaS885S0100000_1.l0).videoItemParams.getAweme();
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme awemeAl1 = C2002107m4.al1(((FeedSubtitlePresenter) aLambdaS885S0100000_1.l0).getQContext().activity());
        if (awemeAl1 != null) {
            aid2 = awemeAl1.getAid();
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            FeedSubtitlePresenter feedSubtitlePresenter = (FeedSubtitlePresenter) aLambdaS885S0100000_1.l0;
            Intrinsics.checkNotNull(num);
            feedSubtitlePresenter.U(num.intValue(), true, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String authorUid;
        Map track = (Map) obj;
        Intrinsics.checkNotNullParameter(track, "$this$track");
        String eventType = ((C19VI) aLambdaS885S0100000_1.l0).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        track.put("enter_from", eventType);
        track.put("enter_method", ((C19VI) aLambdaS885S0100000_1.l0).e);
        Aweme aweme = ((C19VI) aLambdaS885S0100000_1.l0).getAweme();
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        String str = "";
        if (aid == null) {
            aid = "";
        }
        track.put("group_id", aid);
        Aweme aweme2 = ((C19VI) aLambdaS885S0100000_1.l0).getAweme();
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str = authorUid;
        }
        track.put("author_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        AbstractC1979207iN abstractC1979207iN;
        AbstractC1979207iN abstractC1979207iN2;
        Pair pair = (Pair) obj;
        if (TextUtils.equals((CharSequence) pair.getFirst(), ((FlashMobFeedPlayComponent) aLambdaS885S0100000_1.l0).getEventType())) {
            if (((Boolean) pair.getSecond()).booleanValue()) {
                FlashMobFeedPlayComponent flashMobFeedPlayComponent = (FlashMobFeedPlayComponent) aLambdaS885S0100000_1.l0;
                Object obj2 = flashMobFeedPlayComponent.a;
                if ((obj2 instanceof BaseListFragmentPanel) && (abstractC1979207iN2 = (AbstractC1979207iN) obj2) != null) {
                    flashMobFeedPlayComponent.j = abstractC1979207iN2.getUserVisibleHint();
                    abstractC1979207iN2.setUserVisibleHint(false);
                }
            } else {
                FlashMobFeedPlayComponent flashMobFeedPlayComponent2 = (FlashMobFeedPlayComponent) aLambdaS885S0100000_1.l0;
                if (flashMobFeedPlayComponent2.j) {
                    Object obj3 = flashMobFeedPlayComponent2.a;
                    if ((obj3 instanceof BaseListFragmentPanel) && (abstractC1979207iN = (AbstractC1979207iN) obj3) != null) {
                        abstractC1979207iN.setUserVisibleHint(true);
                    }
                    ((FlashMobFeedPlayComponent) aLambdaS885S0100000_1.l0).j = false;
                }
                ((FlashMobFeedPlayComponent) aLambdaS885S0100000_1.l0).a.feedPlayerContext().LJJIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((View) aLambdaS885S0100000_1.l0).animate().translationY(TypedValue.applyDimension(1, -87, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())).setDuration(300L).start();
        } else {
            ((View) aLambdaS885S0100000_1.l0).animate().translationY(0.0f).setDuration(300L).start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C19389610mh.LIZ("MateObdStoryFlowLogic - try pause play");
            InterfaceC973003kT interfaceC973003kTLIZ = ((MateObdStoryFlowLogic) aLambdaS885S0100000_1.l0).b.LIZ();
            if (interfaceC973003kTLIZ != null) {
                interfaceC973003kTLIZ.Mx0(false);
            }
            InterfaceC986403md interfaceC986403mdLJLLLL = ((MateObdStoryFlowLogic) aLambdaS885S0100000_1.l0).b.LJLLLL();
            if (interfaceC986403mdLJLLLL != null) {
                interfaceC986403mdLJLLLL.stopPlay();
            }
        } else {
            C19389610mh.LIZ("MateObdStoryFlowLogic - try resume play");
            InterfaceC973003kT interfaceC973003kTLIZ2 = ((MateObdStoryFlowLogic) aLambdaS885S0100000_1.l0).b.LIZ();
            if (interfaceC973003kTLIZ2 != null) {
                interfaceC973003kTLIZ2.Mx0(true);
            }
            InterfaceC986403md interfaceC986403mdLJLLLL2 = ((MateObdStoryFlowLogic) aLambdaS885S0100000_1.l0).b.LJLLLL();
            if (interfaceC986403mdLJLLLL2 != null) {
                interfaceC986403mdLJLLLL2.LIZLLL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C19389610mh.LIZ("MateObdTopTabComponent - try pause play when show");
            Aweme currentItem = ((MateObdTopTabComponent) aLambdaS885S0100000_1.l0).a.feedDataContext().getCurrentItem();
            if (((MateObdTopTabComponent) aLambdaS885S0100000_1.l0).a.feedPlayerContext().LJIJJLI(currentItem)) {
                ((MateObdTopTabComponent) aLambdaS885S0100000_1.l0).a.feedPlayerContext().LJJIJIL(currentItem, true);
                ((MateObdTopTabComponent) aLambdaS885S0100000_1.l0).j = true;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MateObdTopTabComponent - try resume play when done: needResume=");
            sb.append(((MateObdTopTabComponent) aLambdaS885S0100000_1.l0).j);
            C19389610mh.LIZ(StringBuilderCache.release(sb));
            MateObdTopTabComponent mateObdTopTabComponent = (MateObdTopTabComponent) aLambdaS885S0100000_1.l0;
            if (mateObdTopTabComponent.j) {
                mateObdTopTabComponent.j = false;
                mateObdTopTabComponent.a.feedPlayerContext().LJJIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Uri data;
        Intent intent;
        String str = (String) obj;
        NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter newVideoCutDetailInfoPresenter = (NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter) aLambdaS885S0100000_1.l0;
        FragmentActivity fragmentActivityActivity = newVideoCutDetailInfoPresenter.getQContext().activity();
        String queryParameter = null;
        if (fragmentActivityActivity != null && (intent = fragmentActivityActivity.getIntent()) != null) {
            data = intent.getData();
        } else {
            data = null;
        }
        String strValueOf = String.valueOf(data);
        if (!TextUtils.isEmpty(strValueOf)) {
            Uri uri = Uri.parse(strValueOf);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("anchor_name");
            }
            if (!TextUtils.isEmpty(queryParameter)) {
                Query queryFind = newVideoCutDetailInfoPresenter.getQuery().find(R.id._2g9_res_0x7f0ab92a);
                if (queryFind != null) {
                    queryFind.text(queryParameter);
                }
            } else {
                Query queryFind2 = newVideoCutDetailInfoPresenter.getQuery().find(R.id._2g9_res_0x7f0ab92a);
                if (queryFind2 != null) {
                    queryFind2.text(str);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) obj));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.vid42.com3.NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initObserver$6", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter newVideoCutDetailInfoPresenter = (NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter) aLambdaS885S0100000_1.l0;
            newVideoCutDetailInfoPresenter.getQuery().find(R.id._2ut_res_0x7f0abb52).textColor(num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
            View viewViewNullable = ((RecommendFragmentTopPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.vh_).viewNullable();
            if (viewViewNullable != null && viewViewNullable.getAlpha() != 0.0f) {
                viewViewNullable.animate().alpha(0.0f).setDuration(150L).start();
            }
        } else {
            View viewViewNullable2 = ((RecommendFragmentTopPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.vh_).viewNullable();
            if (viewViewNullable2 != null && viewViewNullable2.getAlpha() != 1.0f) {
                viewViewNullable2.animate().alpha(1.0f).setDuration(150L).start();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        UrlModel urlModel = (UrlModel) aLambdaS885S0100000_1.l0;
        if (urlModel != null && C1748690vUu.LIZIZ(urlModel.getUrlList())) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ((UrlModel) aLambdaS885S0100000_1.l0));
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f082be6;
            lightenImageRequestBuilderLoad.display();
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f082be6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((AiGaokaoPresenter) aLambdaS885S0100000_1.l0).getView().getLayoutParams();
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            if (layoutParams != null) {
                layoutParams.bottomMargin = (int) C938603ev.LIZ(57);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((AiGaokaoPresenter) aLambdaS885S0100000_1.l0).getView(), layoutParams);
            ((AiGaokaoPresenter) aLambdaS885S0100000_1.l0).getView().requestLayout();
        } else {
            if (layoutParams != null) {
                layoutParams.bottomMargin = (int) C938603ev.LIZ(12);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((AiGaokaoPresenter) aLambdaS885S0100000_1.l0).getView(), layoutParams);
            ((AiGaokaoPresenter) aLambdaS885S0100000_1.l0).getView().requestLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        boolean z;
        InputMode value;
        InterfaceC957903i2 interfaceC957903i2;
        NextLiveData<InputMode> nextLiveData;
        Boolean bool = (Boolean) obj;
        C1201600hGV c1201600hGVT = ((HandleSearchAiInputPresenter) aLambdaS885S0100000_1.l0).T();
        if (c1201600hGVT != null) {
            z = c1201600hGVT.j;
        } else {
            z = false;
        }
        if (!bool.booleanValue()) {
            if (z) {
                C1201600hGV c1201600hGVT2 = ((HandleSearchAiInputPresenter) aLambdaS885S0100000_1.l0).T();
                if (c1201600hGVT2 != null) {
                    c1201600hGVT2.j = false;
                }
            } else {
                C1201600hGV c1201600hGVT3 = ((HandleSearchAiInputPresenter) aLambdaS885S0100000_1.l0).T();
                if (c1201600hGVT3 != null && (nextLiveData = c1201600hGVT3.i) != null) {
                    value = nextLiveData.getValue();
                } else {
                    value = null;
                }
                if (value != InputMode.VOICE) {
                    C1201600hGV c1201600hGVT4 = ((HandleSearchAiInputPresenter) aLambdaS885S0100000_1.l0).T();
                    if (c1201600hGVT4 != null) {
                        c1201600hGVT4.j = false;
                    }
                    C1201600hGV c1201600hGVT5 = ((HandleSearchAiInputPresenter) aLambdaS885S0100000_1.l0).T();
                    if (c1201600hGVT5 != null && (interfaceC957903i2 = c1201600hGVT5.c) != null) {
                        interfaceC957903i2.handleDismiss();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$263(kotlin.jvm.internal.ALambdaS885S0100000_1 r3, java.lang.Object r4) {
        /*
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r0 = r3.l0
            X.0hHJ r0 = (X.C1202100hHJ) r0
            X.0hGV r1 = r0.T()
            r0 = 0
            if (r1 == 0) goto L52
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode> r1 = r1.i
            if (r1 == 0) goto L52
            java.lang.Object r2 = r1.getValue()
        L15:
            com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode r1 = com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode.VOICE
            if (r2 == r1) goto L44
            java.lang.Object r1 = r3.l0
            X.0hHJ r1 = (X.C1202100hHJ) r1
            X.0hGV r1 = r1.T()
            if (r1 == 0) goto L2d
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.String> r1 = r1.f
            if (r1 == 0) goto L2d
            java.lang.Object r0 = r1.getValue()
            java.lang.String r0 = (java.lang.String) r0
        L2d:
            r1 = 0
            if (r0 == 0) goto L36
            int r0 = r0.length()
            if (r0 != 0) goto L44
        L36:
            java.lang.Object r0 = r3.l0
            X.0hHJ r0 = (X.C1202100hHJ) r0
            com.bytedance.dux.image.DuxImageView r0 = r0.b
            if (r0 == 0) goto L41
            r0.setVisibility(r1)
        L41:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L44:
            java.lang.Object r0 = r3.l0
            X.0hHJ r0 = (X.C1202100hHJ) r0
            com.bytedance.dux.image.DuxImageView r1 = r0.b
            if (r1 == 0) goto L41
            r0 = 8
            r1.setVisibility(r0)
            goto L41
        L52:
            r2 = r0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS885S0100000_1.invoke$263(kotlin.jvm.internal.ALambdaS885S0100000_1, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$264(kotlin.jvm.internal.ALambdaS885S0100000_1 r3, java.lang.Object r4) {
        /*
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            r2 = 2131413118(0x7f0ac87e, float:1.8447448E38)
            if (r0 != 0) goto L36
            java.lang.Object r0 = r3.l0
            X.03hN r0 = (X.C953803hN) r0
            X.0hGV r0 = r0.T()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode> r0 = r0.i
            if (r0 == 0) goto L34
            java.lang.Object r1 = r0.getValue()
        L1d:
            com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode r0 = com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode.VOICE
            if (r1 != r0) goto L36
            java.lang.Object r0 = r3.l0
            X.03hN r0 = (X.C953803hN) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.find(r2)
            r0 = 0
            r1.visibility(r0)
        L31:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L34:
            r1 = 0
            goto L1d
        L36:
            java.lang.Object r0 = r3.l0
            X.03hN r0 = (X.C953803hN) r0
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.find(r2)
            r0 = 8
            r1.visibility(r0)
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS885S0100000_1.invoke$264(kotlin.jvm.internal.ALambdaS885S0100000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String str;
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        ShareFissionFeedVM shareFissionFeedVMLIZ2;
        QLiveData<String> qLiveData;
        ALog.i("BackPresenter", "back click");
        C992003nX c992003nX = (C992003nX) aLambdaS885S0100000_1.l0;
        if (c992003nX != null && (shareFissionFeedVMLIZ2 = c992003nX.LIZ()) != null && (qLiveData = shareFissionFeedVMLIZ2.j) != null) {
            qLiveData.setValue("back_click");
        }
        C992003nX c992003nX2 = (C992003nX) aLambdaS885S0100000_1.l0;
        if (c992003nX2 == null || (shareFissionFeedVMLIZ = c992003nX2.LIZ()) == null || (str = shareFissionFeedVMLIZ.r) == null) {
            str = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
        eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("button_name", "back");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sdk_activity_landing_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobBackClick", "(Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Integer num = (Integer) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coin drag:");
        sb.append(num);
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread());
        sb.append('}');
        campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
        BusinessStateHandler businessStateHandler = (BusinessStateHandler) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        InterfaceC1033303uC interfaceC1033303uC = businessStateHandler.f;
        if (interfaceC1033303uC != null) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS97S0201000_1(businessStateHandler, interfaceC1033303uC, iIntValue, 8));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coin expand:");
        sb.append(bool);
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread());
        sb.append('}');
        campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
        BusinessStateHandler businessStateHandler = (BusinessStateHandler) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC1033303uC interfaceC1033303uC = businessStateHandler.f;
        if (interfaceC1033303uC != null) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS72S0210000_1(businessStateHandler, interfaceC1033303uC, zBooleanValue, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coin visible show:");
        sb.append(bool);
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread());
        sb.append('}');
        campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
        BusinessStateHandler businessStateHandler = (BusinessStateHandler) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        C1030803tn c1030803tn = new C1030803tn(2);
        InterfaceC1033303uC interfaceC1033303uC = businessStateHandler.f;
        if (interfaceC1033303uC != null) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS37S0310000_1(businessStateHandler, interfaceC1033303uC, zBooleanValue, c1030803tn, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String bubbleUrl;
        CoinPendantConfBubble bubble;
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        OnlyExtendUICreator onlyExtendUICreator = (OnlyExtendUICreator) aLambdaS885S0100000_1.l0;
        onlyExtendUICreator.getClass();
        Context context = throttleClick.getContext();
        if (context != null) {
            CoinPendantConf coinPendantConf = onlyExtendUICreator.LIZ.LIZJ;
            if (coinPendantConf != null && (bubble = coinPendantConf.getBubble()) != null) {
                bubbleUrl = bubble.getBubbleUrl();
            } else {
                bubbleUrl = null;
            }
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ExtendUI click schema:");
            sb.append(bubbleUrl);
            campaignLogger.i("OnlyExtendUICreator", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(bubbleUrl)) {
                InterfaceC1039503vC interfaceC1039503vCRouter = C04CE.LIZIZ.router();
                if (interfaceC1039503vCRouter == null) {
                    campaignLogger.e("OnlyExtendUICreator", "router is null");
                } else {
                    Intrinsics.checkNotNull(bubbleUrl);
                    interfaceC1039503vCRouter.LIZ(context, bubbleUrl, "coin_pendant_view", null, null);
                }
            }
        }
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((OnlyExtendUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(3, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String strLIZ;
        C1035603uZ c1035603uZ = (C1035603uZ) obj;
        if (c1035603uZ.LIZJ()) {
            LuckyBirdServiceImpl.LIZ().LJIILL();
            ((Function1) aLambdaS885S0100000_1.l0).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS885S0100000_1.l0).invoke(Boolean.FALSE);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C1035703ua c1035703uaLIZ = c1035603uZ.LIZ();
            if (c1035703uaLIZ == null || (strLIZ = c1035703uaLIZ.LIZ()) == null) {
                strLIZ = "网络异常，请稍后重试";
            }
            ToastUtil.showToast(applicationContext, strLIZ);
            C1137170faa.LIZ(4, "FusionCoinAdapterImpl", "active pendant failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Integer numValueOf;
        Aweme currentAweme = ((FeedPhotosOptComponent) aLambdaS885S0100000_1.l0).getCurrentAweme();
        if (currentAweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", currentAweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", currentAweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("aweme_type", String.valueOf(currentAweme.getAwemeType()));
            eventMapBuilderNewBuilder.appendParam("media_type", String.valueOf(currentAweme.mediaType));
            List<ImageUrlStruct> list = currentAweme.images;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("pic_cnt", numValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("slides_play_ready", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.feed.entrance.slidesphotos.FeedPhotosOptComponent", "com.bytedance.ies.ugc.aweme.photos.feed.entrance.slidesphotos.FeedPhotosOptComponent$initObservers$1", "invoke", "(Lcom/ss/android/ugc/aweme/feed/model/FeedPlayReadyParam;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int visibility;
        ConstraintLayout constraintLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View view = (View) aLambdaS885S0100000_1.l0;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (zBooleanValue && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                visibility = 4;
            } else {
                visibility = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(visibility);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS885S0100000_1.l0, R.id.d0e);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                View view2 = (View) aLambdaS885S0100000_1.l0;
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.rpj, 3);
                constraintSet.connect(R.id.rpj, 3, R.id.yf__res_0x7f0a9fc7, 4);
                constraintSet.applyTo(constraintLayout);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rpj);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = UnitUtils.dp2px(32.0d);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, marginLayoutParams);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int visibility;
        int iDp2px;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((OneKeyLoginFragmentV2) aLambdaS885S0100000_1.l0).requireView(), R.id.one_key_login_guide_title);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((OneKeyLoginFragmentV2) aLambdaS885S0100000_1.l0).requireView(), R.id._0f5_res_0x7f0aac5a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((OneKeyLoginFragmentV2) aLambdaS885S0100000_1.l0).requireView(), R.id.yf__res_0x7f0a9fc7);
        if (zBooleanValue && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                visibility = 4;
            } else {
                visibility = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(visibility);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0) {
                iDp2px = UnitUtils.dp2px(219.0d);
            } else {
                iDp2px = UnitUtils.dp2px(184.0d);
            }
            ViewGroup.LayoutParams layoutParams = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = iDp2px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, marginLayoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        TextView textView;
        ConstraintLayout constraintLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (((Boolean) obj).booleanValue() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS885S0100000_1.l0, R.id.title)) != null) {
            View view = (View) aLambdaS885S0100000_1.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("登录");
            LegouBizServiceDefault.LJJIJLIJ().LJJIFFI();
            sb.append("");
            textView.setText(StringBuilderCache.release(sb));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(0);
                marginLayoutParams.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d0e);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.title, 7);
                constraintSet.clear(R.id.title, 2);
                constraintSet.applyTo(constraintLayout);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageDrawable(ContextCompat.getDrawable(((C1018403rn) aLambdaS885S0100000_1.l0).LIZ, R.drawable.__res_0x7f082ad1));
        float f = 20;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int i;
        JSONObject jSONObject = (JSONObject) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen((DitoCollectTopBgView) aLambdaS885S0100000_1.l0, new int[2]);
        View viewLJJJJZI = ((DitoCollectTopBgView) aLambdaS885S0100000_1.l0).LJJJJZI(R.id.d63);
        ViewGroup.LayoutParams layoutParams = ((DitoCollectTopBgView) aLambdaS885S0100000_1.l0).LJJJJZI(R.id.d63).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        DitoCollectTopBgView ditoCollectTopBgView = (DitoCollectTopBgView) aLambdaS885S0100000_1.l0;
        if (ditoCollectTopBgView.getMaxMargin() < JSONObjectProtectorUtils.getInt(jSONObject, "margin")) {
            if (ditoCollectTopBgView.LJJJLIIL()) {
                i = 0;
            } else {
                i = JSONObjectProtectorUtils.getInt(jSONObject, "margin");
            }
            ditoCollectTopBgView.setMaxMargin(i);
            marginLayoutParams.topMargin = ditoCollectTopBgView.getMaxMargin();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJJJZI, marginLayoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Integer numValueOf;
        View view = ((CommentFeedBottomPreviewNextPresenter) aLambdaS885S0100000_1.l0).getQuery().find(R.id.r_y_res_0x7f0a7871).view();
        CommentFeedBottomPreviewNextPresenter commentFeedBottomPreviewNextPresenter = (CommentFeedBottomPreviewNextPresenter) aLambdaS885S0100000_1.l0;
        TextView textView = (TextView) view;
        if (commentFeedBottomPreviewNextPresenter.f != null) {
            numValueOf = Integer.valueOf(r0.intValue() - 1);
        } else {
            numValueOf = null;
        }
        commentFeedBottomPreviewNextPresenter.f = numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("下一步（");
        sb.append(commentFeedBottomPreviewNextPresenter.f);
        sb.append((char) 65289);
        textView.setText(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(VideoItemParams videoItemParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoItemParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String aid;
        Integer num = (Integer) obj;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerState observe state : ");
        sb.append(num);
        sb.append(", aid = ");
        Aweme aweme = ((Story2VideoPlayBtnPresenter) aLambdaS885S0100000_1.l0).j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("， position = ");
        sb.append(((Story2VideoPlayBtnPresenter) aLambdaS885S0100000_1.l0).g.LIZ());
        log.d("story2_play_btn_pre", StringBuilderCache.release(sb));
        Story2VideoPlayBtnPresenter story2VideoPlayBtnPresenter = (Story2VideoPlayBtnPresenter) aLambdaS885S0100000_1.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        story2VideoPlayBtnPresenter.getClass();
                    } else {
                        ImageView imageView = story2VideoPlayBtnPresenter.o;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        story2VideoPlayBtnPresenter.X(false);
                        ImageView imageView2 = story2VideoPlayBtnPresenter.p;
                        if (imageView2 != null) {
                            imageView2.setVisibility(8);
                        }
                    }
                } else {
                    story2VideoPlayBtnPresenter.X(true);
                    ImageView imageView3 = story2VideoPlayBtnPresenter.p;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                    ImageView imageView4 = story2VideoPlayBtnPresenter.o;
                    if (imageView4 != null) {
                        imageView4.setVisibility(8);
                    }
                }
            } else {
                story2VideoPlayBtnPresenter.X(false);
                ImageView imageView5 = story2VideoPlayBtnPresenter.o;
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
                }
                ImageView imageView6 = story2VideoPlayBtnPresenter.p;
                if (imageView6 != null) {
                    imageView6.setVisibility(8);
                }
            }
        } else {
            story2VideoPlayBtnPresenter.X(false);
            ImageView imageView7 = story2VideoPlayBtnPresenter.o;
            if (imageView7 != null) {
                imageView7.setVisibility(8);
            }
            ImageView imageView8 = story2VideoPlayBtnPresenter.p;
            if (imageView8 != null) {
                imageView8.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        String aid;
        Aweme aweme;
        C901703Xo c901703Xo = (C901703Xo) obj;
        VideoItemParams videoItemParams = ((FeedPauseModeBottomBarAnimationPresenter) aLambdaS885S0100000_1.l0).videoItemParams;
        ValueAnimator valueAnimatorOfInt = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (c901703Xo.LIZ(aid)) {
            if (c901703Xo.LIZ) {
                FeedPauseModeBottomBarAnimationPresenter feedPauseModeBottomBarAnimationPresenter = (FeedPauseModeBottomBarAnimationPresenter) aLambdaS885S0100000_1.l0;
                InterfaceC904803Yt interfaceC904803Yt = c901703Xo.LIZIZ;
                boolean z = c901703Xo.LIZLLL;
                feedPauseModeBottomBarAnimationPresenter.getClass();
                View view = interfaceC904803Yt.getView();
                if (view != null) {
                    Animator animator = feedPauseModeBottomBarAnimationPresenter.c;
                    if (animator != null) {
                        animator.cancel();
                    }
                    int height = view.getHeight();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showBottomBarAnimation: module: ");
                    sb.append(interfaceC904803Yt.getName().getValue());
                    sb.append(", targetHeight: ");
                    sb.append(height);
                    C901903Xq.LIZ(StringBuilderCache.release(sb));
                    if (height <= 0) {
                        height = ((Number) FeedPauseModeAnimateHelper.LIZ.getValue()).intValue();
                    }
                    Lazy lazy = FeedPauseModeAnimateHelper.LIZ;
                    View view2 = feedPauseModeBottomBarAnimationPresenter.getView();
                    Intrinsics.checkNotNullParameter(view2, "view");
                    if (height > 0) {
                        view2.setVisibility(0);
                        view2.setAlpha(1.0f);
                        if (!z) {
                            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                            layoutParams.height = height;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                        } else {
                            valueAnimatorOfInt = ValueAnimator.ofInt(0, height);
                            if (valueAnimatorOfInt != null) {
                                valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view2, 131));
                                valueAnimatorOfInt.setDuration(200L);
                                valueAnimatorOfInt.start();
                            }
                        }
                    }
                    feedPauseModeBottomBarAnimationPresenter.c = valueAnimatorOfInt;
                }
            } else {
                FeedPauseModeBottomBarAnimationPresenter feedPauseModeBottomBarAnimationPresenter2 = (FeedPauseModeBottomBarAnimationPresenter) aLambdaS885S0100000_1.l0;
                InterfaceC904803Yt interfaceC904803Yt2 = c901703Xo.LIZIZ;
                boolean z2 = c901703Xo.LIZLLL;
                feedPauseModeBottomBarAnimationPresenter2.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hideBottomBarAnimation: module: ");
                sb2.append(interfaceC904803Yt2.getName().getValue());
                sb2.append(", withAnimation: ");
                sb2.append(z2);
                C901903Xq.LIZ(StringBuilderCache.release(sb2));
                Animator animator2 = feedPauseModeBottomBarAnimationPresenter2.c;
                if (animator2 != null) {
                    animator2.cancel();
                }
                Lazy lazy2 = FeedPauseModeAnimateHelper.LIZ;
                feedPauseModeBottomBarAnimationPresenter2.c = FeedPauseModeAnimateHelper.LIZIZ(feedPauseModeBottomBarAnimationPresenter2.getView(), z2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        C03XX c03xxLIZ;
        ViewGroup viewGroup;
        C03XX c03xxLIZ2;
        Aweme aweme;
        C901703Xo c901703Xo = (C901703Xo) obj;
        VideoItemParams videoItemParams = ((FeedPauseModeIntroPresenter) aLambdaS885S0100000_1.l0).videoItemParams;
        String aid = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        }
        if (c901703Xo.LIZ(aid)) {
            if (c901703Xo.LIZ) {
                VideoItemParams videoItemParams2 = c901703Xo.LIZJ;
                if (videoItemParams2 != null) {
                    FeedPauseModeIntroPresenter feedPauseModeIntroPresenter = (FeedPauseModeIntroPresenter) aLambdaS885S0100000_1.l0;
                    InterfaceC904803Yt interfaceC904803Yt = c901703Xo.LIZIZ;
                    feedPauseModeIntroPresenter.getClass();
                    View view = interfaceC904803Yt.getView();
                    if (view != null) {
                        ViewParent parent = view.getParent();
                        if (parent == null) {
                            FrameLayout frameLayout = feedPauseModeIntroPresenter.c;
                            if (frameLayout != null) {
                                frameLayout.addView(interfaceC904803Yt.getView());
                            }
                            C03XX c03xxLIZ3 = interfaceC904803Yt.LIZ();
                            if (c03xxLIZ3 != null) {
                                c03xxLIZ3.LIZLLL(view, videoItemParams2);
                            }
                        } else if (!Intrinsics.areEqual(parent, feedPauseModeIntroPresenter.c)) {
                            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                            }
                            C03XX c03xxLIZ4 = interfaceC904803Yt.LIZ();
                            if (c03xxLIZ4 != null) {
                                c03xxLIZ4.onUnBind();
                            }
                            FrameLayout frameLayout2 = feedPauseModeIntroPresenter.c;
                            if (frameLayout2 != null) {
                                frameLayout2.addView(view);
                            }
                            C03XX c03xxLIZ5 = interfaceC904803Yt.LIZ();
                            if (c03xxLIZ5 != null) {
                                c03xxLIZ5.LIZLLL(view, videoItemParams2);
                            }
                        }
                        Lazy lazy = FeedPauseModeAnimateHelper.LIZ;
                        FeedPauseModeAnimateHelper.LIZJ(feedPauseModeIntroPresenter.c, true);
                        if (!interfaceC904803Yt.LJFF() && (c03xxLIZ2 = interfaceC904803Yt.LIZ()) != null) {
                            c03xxLIZ2.onShow();
                        }
                    }
                }
            } else {
                FeedPauseModeIntroPresenter feedPauseModeIntroPresenter2 = (FeedPauseModeIntroPresenter) aLambdaS885S0100000_1.l0;
                InterfaceC904803Yt interfaceC904803Yt2 = c901703Xo.LIZIZ;
                String str = c901703Xo.LJ;
                feedPauseModeIntroPresenter2.getClass();
                Lazy lazy2 = FeedPauseModeAnimateHelper.LIZ;
                FeedPauseModeAnimateHelper.LIZ(feedPauseModeIntroPresenter2.c, true, false);
                if (!interfaceC904803Yt2.LJFF() && (c03xxLIZ = interfaceC904803Yt2.LIZ()) != null) {
                    c03xxLIZ.LIZIZ(str);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        View view;
        float fFloatValue = ((Number) obj).floatValue();
        WeakReference<View> weakReference = ((ObjectAnimatorCompat) aLambdaS885S0100000_1.l0).a;
        if (weakReference != null && (view = weakReference.get()) != null) {
            Iterator it = ((ArrayList) ((ObjectAnimatorCompat) aLambdaS885S0100000_1.l0).b).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = (String) next;
                switch (str.hashCode()) {
                    case -1225497657:
                        if (!str.equals("translationX")) {
                            break;
                        } else {
                            view.setTranslationX(fFloatValue);
                            break;
                        }
                    case -1225497656:
                        if (!str.equals("translationY")) {
                            break;
                        } else {
                            view.setTranslationY(fFloatValue);
                            break;
                        }
                    case -908189618:
                        if (!str.equals("scaleX")) {
                            break;
                        } else {
                            view.setScaleX(fFloatValue);
                            break;
                        }
                    case -908189617:
                        if (!str.equals("scaleY")) {
                            break;
                        } else {
                            view.setScaleY(fFloatValue);
                            break;
                        }
                    case 92909918:
                        if (!str.equals("alpha")) {
                            break;
                        } else {
                            view.setAlpha(fFloatValue);
                            break;
                        }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        FrameLayout frameLayout;
        final PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter;
        final Aweme aweme;
        Integer num = (Integer) obj;
        if (num != null && ((num.intValue() == 2 || num.intValue() == 1) && (frameLayout = ((PlayletInnerStickyBottomPresenter) aLambdaS885S0100000_1.l0).e) != null && frameLayout.getVisibility() == 0 && (aweme = (playletInnerStickyBottomPresenter = (PlayletInnerStickyBottomPresenter) aLambdaS885S0100000_1.l0).i) != null)) {
            playletInnerStickyBottomPresenter.i = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doAnnieContainerHideAnimation, aweme: ");
            sb.append(C03AB.LIZ(aweme));
            ALog.i("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playletInnerStickyBottomPresenter.getView(), R.id.tm3), "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03jq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ALog.i("PlayletInnerStickyBottomPresenter", "doAnnieContainerHideAnimation, onAnimationEnd");
                    PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter2 = playletInnerStickyBottomPresenter;
                    StickyBottomViewState stickyBottomViewState = StickyBottomViewState.CLOSE;
                    HashMap map = new HashMap();
                    PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter3 = playletInnerStickyBottomPresenter;
                    Aweme aweme2 = aweme;
                    map.put("hasCoupon", Boolean.valueOf(playletInnerStickyBottomPresenter3.j.contains(C03AB.LIZ(aweme2))));
                    map.put("series_id", aweme2.getSeriesId());
                    playletInnerStickyBottomPresenter2.V(stickyBottomViewState, map);
                }
            });
            playletInnerStickyBottomPresenter.f11654m.cancel();
            playletInnerStickyBottomPresenter.f11654m = animatorSet;
            animatorSet.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$271(kotlin.jvm.internal.ALambdaS885S0100000_1 r9, java.lang.Object r10) {
        /*
            kotlin.Unit r10 = (kotlin.Unit) r10
            java.lang.Object r2 = r9.l0
            com.ss.android.ugc.aweme.kiwi.model.QModel r2 = (com.ss.android.ugc.aweme.kiwi.model.QModel) r2
            boolean r1 = r2 instanceof X.C992003nX
            r0 = 0
            if (r1 == 0) goto L88
            X.03nX r2 = (X.C992003nX) r2
            if (r2 == 0) goto L31
            com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM r0 = r2.LIZ()
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.0fhO> r0 = r0.f
            if (r0 == 0) goto L78
            java.lang.Object r0 = r0.getValue()
            X.0fhO r0 = (X.C1141390fhO) r0
            if (r0 == 0) goto L76
            boolean r1 = r0.LJIILJJIL()
            r0 = 1
            if (r1 != r0) goto L76
            com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM r0 = r2.LIZ()
            if (r0 == 0) goto L31
            r0.Yk1()
        L31:
            if (r2 == 0) goto L3d
            com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM r0 = r2.LIZ()
            if (r0 == 0) goto L3d
            java.lang.String r3 = r0.r
            if (r3 != 0) goto L3f
        L3d:
            java.lang.String r3 = ""
        L3f:
            java.lang.String r4 = "sdk_activity_landing_page_click"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "params_for_activity"
            java.lang.String r0 = "ug_activity"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "activity_name"
            java.lang.String r0 = "fission_video_share"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r3)
            java.lang.String r1 = "button_name"
            java.lang.String r0 = "main_button"
            r2.appendParam(r1, r0)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog"
            java.lang.String r7 = "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog"
            java.lang.String r8 = "mobBottomButtonClick"
            java.lang.String r9 = "(Ljava/lang/String;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            X.C1141540fhd.LIZ()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L76:
            if (r2 == 0) goto L31
        L78:
            com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM r0 = r2.LIZ()
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r0.g
            if (r1 == 0) goto L31
            java.lang.String r0 = "button"
            r1.setValue(r0)
            goto L31
        L88:
            r2 = r0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS885S0100000_1.invoke$271(kotlin.jvm.internal.ALambdaS885S0100000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        Integer animationType;
        String str;
        Pair pair;
        Pair pair2;
        ((Boolean) obj).booleanValue();
        CoinPendantConf coinPendantConf = ((NewPendantStyleUIHandler) aLambdaS885S0100000_1.l0).LIZ.LIZ;
        if (coinPendantConf != null) {
            animationType = coinPendantConf.getAnimationType();
        } else {
            animationType = null;
        }
        if (animationType != null && animationType.intValue() == 20) {
            str = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/ugflow-resource/433551/static/online/630/style_a.33d256c282a9bee6ec7734279d88ad51.png";
        } else {
            str = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/ugflow-resource/433551/static/online/630/style_b.e2b996179465bf12e7cef581cc4096f0.png";
        }
        if (animationType != null && animationType.intValue() == 20) {
            pair = new Pair(32, 32);
        } else {
            pair = new Pair(46, 40);
        }
        if (animationType != null && animationType.intValue() == 20) {
            pair2 = new Pair(10, 9);
        } else {
            pair2 = new Pair(10, 10);
        }
        NewPendantStyleUIHandler newPendantStyleUIHandler = (NewPendantStyleUIHandler) aLambdaS885S0100000_1.l0;
        newPendantStyleUIHandler.LJIILJJIL(newPendantStyleUIHandler.LJIIJ, new CoinPendantCenterText(new CoinPendantConfCenterText("打款", Integer.valueOf(((Number) pair2.getFirst()).intValue()), "#FE2C55", Boolean.FALSE), new CoinPendantConfCenterText("发放中", Integer.valueOf(((Number) pair2.getSecond()).intValue()), "#FFFFFF", Boolean.FALSE), null, null, 0));
        NewPendantStyleUIHandler.LJIILIIL(((NewPendantStyleUIHandler) aLambdaS885S0100000_1.l0).LJIIJ, new CoinPendantConfCenterPicture(str, (Integer) pair.getFirst(), (Integer) pair.getSecond(), 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) throws UnsupportedEncodingException {
        String schema;
        Questionnaire questionnaire;
        Questionnaire questionnaire2;
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        PendantSatisfactionCollectUICreator pendantSatisfactionCollectUICreator = (PendantSatisfactionCollectUICreator) aLambdaS885S0100000_1.l0;
        CoinPendantConf coinPendantConf = pendantSatisfactionCollectUICreator.LIZ.LIZJ;
        String feData = null;
        if (coinPendantConf != null && (questionnaire2 = coinPendantConf.getQuestionnaire()) != null) {
            schema = questionnaire2.getSchema();
        } else {
            schema = null;
        }
        CoinPendantConf coinPendantConf2 = pendantSatisfactionCollectUICreator.LIZ.LIZJ;
        if (coinPendantConf2 != null && (questionnaire = coinPendantConf2.getQuestionnaire()) != null) {
            feData = questionnaire.getFeData();
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealClick, schema=");
        sb.append(schema);
        sb.append(", feData=");
        sb.append(feData);
        campaignLogger.i("PendantSatisfactionCollectUICreator", StringBuilderCache.release(sb));
        if (schema != null && schema.length() != 0 && feData != null && feData.length() != 0) {
            PendantSatisfactionCollectBusinessOwner pendantSatisfactionCollectBusinessOwner = pendantSatisfactionCollectUICreator.LIZ;
            pendantSatisfactionCollectBusinessOwner.getClass();
            C1028103tM.LIZIZ(pendantSatisfactionCollectBusinessOwner);
            String strEncode = URLEncoder.encode(feData, "UTF-8");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(schema);
            sb2.append("&fe_data=");
            sb2.append(strEncode);
            C0LZ6.LIZ(StringBuilderCache.release(sb2));
        }
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((PendantSatisfactionCollectUICreator) aLambdaS885S0100000_1.l0).LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(22, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int visibility;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iDp2px;
        ViewGroup.LayoutParams layoutParams2;
        ConstraintLayout constraintLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((IntegratedLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id.title);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((IntegratedLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id.avatar);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((IntegratedLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id._0f5_res_0x7f0aac5a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((IntegratedLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id.yf__res_0x7f0a9fc7);
        if (zBooleanValue && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                visibility = 4;
            } else {
                visibility = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(visibility);
            ViewGroup.LayoutParams layoutParams3 = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin += UnitUtils.dp2px(44.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() == 0) {
                iDp2px = UnitUtils.dp2px(219.0d);
            } else {
                iDp2px = UnitUtils.dp2px(184.0d);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams3.topMargin = iDp2px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, marginLayoutParams3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((IntegratedLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id.d0e);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5) != null) {
                IntegratedLoginFragment integratedLoginFragment = (IntegratedLoginFragment) aLambdaS885S0100000_1.l0;
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.rpj, 3);
                constraintSet.connect(R.id.rpj, 3, R.id.yf__res_0x7f0a9fc7, 4);
                constraintSet.applyTo(constraintLayout);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(integratedLoginFragment.requireView(), R.id.rpj);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                    layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams();
                }
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams2.topMargin = UnitUtils.dp2px(44.0d);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, marginLayoutParams2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS885S0100000_1 aLambdaS885S0100000_1, Object obj) {
        int visibility;
        ViewGroup.LayoutParams layoutParams;
        int iDp2px;
        ViewGroup.LayoutParams layoutParams2;
        ConstraintLayout constraintLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((TrustedEnvLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id._08d_res_0x7f0ab0e1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((TrustedEnvLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id.avatar);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((TrustedEnvLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id._0f5_res_0x7f0aac5a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((TrustedEnvLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id.yf__res_0x7f0a9fc7);
        if (zBooleanValue && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                visibility = 4;
            } else {
                visibility = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(visibility);
            ViewGroup.LayoutParams layoutParams3 = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams3.topMargin = UnitUtils.dp2px(164.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams3);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() == 0) {
                iDp2px = UnitUtils.dp2px(219.0d);
            } else {
                iDp2px = UnitUtils.dp2px(184.0d);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.topMargin = iDp2px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, marginLayoutParams2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((TrustedEnvLoginFragment) aLambdaS885S0100000_1.l0).requireView(), R.id._08f_res_0x7f0ab0e3);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5) != null) {
                TrustedEnvLoginFragment trustedEnvLoginFragment = (TrustedEnvLoginFragment) aLambdaS885S0100000_1.l0;
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.rpd, 3);
                constraintSet.connect(R.id.rpd, 3, R.id.yf__res_0x7f0a9fc7, 4);
                constraintSet.applyTo(constraintLayout);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(trustedEnvLoginFragment.requireView(), R.id.rpd);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                    layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams();
                }
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.topMargin = UnitUtils.dp2px(44.0d);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, marginLayoutParams);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(AbsCommonExtendUIHandler absCommonExtendUIHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = absCommonExtendUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS885S0100000_1(Story2FocusPresenter story2FocusPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = story2FocusPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS885S0100000_1(Ref.ObjectRef objectRef, Ref.ObjectRef<Effect> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }
}
