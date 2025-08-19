package kotlin.jvm.internal;

import O.O;
import X.AbstractC1107270eoM;
import X.AbstractC21647719h2;
import X.C036U;
import X.C03B2;
import X.C03B3;
import X.C03B7;
import X.C03DV;
import X.C03O1;
import X.C03RQ;
import X.C03TO;
import X.C03UD;
import X.C03UE;
import X.C03VI;
import X.C03VR;
import X.C03XT;
import X.C03XX;
import X.C044B;
import X.C044C;
import X.C044D;
import X.C04CE;
import X.C04CL;
import X.C04CP;
import X.C04CS;
import X.C04CX;
import X.C06SV;
import X.C085A;
import X.C08D7;
import X.C09CR;
import X.C1025020cfh;
import X.C1025120cfr;
import X.C1028103tM;
import X.C1039703vE;
import X.C1068303zq;
import X.C1068800doJ;
import X.C10702040j;
import X.C10949049w;
import X.C1107600eot;
import X.C1107680ep1;
import X.C1130480fPn;
import X.C114K;
import X.C1173530gXE;
import X.C1201600hGV;
import X.C1229530hzY;
import X.C1230580i1F;
import X.C13K4;
import X.C1621630sBy;
import X.C1693850u4S;
import X.C1B1H;
import X.C1D5G;
import X.C2198208cb;
import X.C2251611Cxo;
import X.C357840Dtj;
import X.C538901we;
import X.C565630M0g;
import X.C796002x1;
import X.C809502zC;
import X.C8400039v;
import X.C846703Ck;
import X.C846803Cl;
import X.C855560XaZ;
import X.C857320XdP;
import X.C877803Oj;
import X.C879003Ov;
import X.C889203St;
import X.C918103bc;
import X.C918203bd;
import X.C927803dB;
import X.C931360aEd;
import X.C949103gc;
import X.C951690alQ;
import X.C951803h3;
import X.C958803iB;
import X.C972803kR;
import X.C975103ko;
import X.C988403mx;
import X.C995103o2;
import X.C996003oB;
import X.InterfaceC1034303uM;
import X.InterfaceC1102104Cq;
import X.InterfaceC1102404Ct;
import X.InterfaceC1103330ei0;
import X.InterfaceC1107500eoj;
import X.InterfaceC1400690mRc;
import X.InterfaceC1658930tA8;
import X.InterfaceC1659530tB6;
import X.InterfaceC20106713f4;
import X.InterfaceC783510Uhe;
import X.InterfaceC860803Hv;
import X.InterfaceC888303Sk;
import X.InterfaceC904803Yt;
import X.InterfaceC918403bf;
import X.InterpolatorC827910WTa;
import X.ViewOnTouchListenerC1079020e4n;
import Y.ACallableS389S0100000_1;
import Y.ACallableS68S0300000_40;
import Y.AObjectS141S0100000_1;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.util.Property;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.widget.ECProductBottomView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.announcement.instruction.ImageDescView;
import com.bytedance.android.livesdk.chatroom.view.VSLinkedAvatarContainer;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BusinessMsgView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonDoubleColorBallAnimationView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonRefreshSloganView;
import com.bytedance.android.shopping.store.home.view.ECBubbleLayout;
import com.bytedance.android.shopping.store.tabkit.container.TabKitDialogFragment;
import com.bytedance.android.shopping.store.tabkit.view.RedDotView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyledBackgroundPresenter;
import com.bytedance.android.window.shop.widget.ECWindowOriginPriceView;
import com.bytedance.android.xr.utils.SwipeBackHelper;
import com.bytedance.applog.AppLog;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.creativex.mediaimport.view.internal.selector.MaterialSelectionItemMovedCallback;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.gkfs.cdc.CDCWindow;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.view.DitoViewPagerView;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.librarian.Librarian;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.google.gson.JsonObject;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.business.onekey.ui.OneKeyLoginBottomView;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.ad.container.api.view.QponAdvancedFrameLayout;
import com.ss.android.ugc.aweme.aggregation.component.FeedAggregatedBizComponent;
import com.ss.android.ugc.aweme.album.widget.TouchWatcherRelativeLayout;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.DetailSlideBackHelper;
import com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2;
import com.ss.android.ugc.aweme.benchmark.ByteBenchConfigurationImpl;
import com.ss.android.ugc.aweme.bigcard.UIParam;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.ContentBgAnimator;
import com.ss.android.ugc.aweme.c2feed.component.FeedPreviewObserveComponent;
import com.ss.android.ugc.aweme.c2page.impl.trait.collector.C2FeedTraitCollector;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PreviewEntrancePerformanceMonitorComponent;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PreviewEntrancePlayerControllerComponent;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.MFC2BottomTabEntranceComponent;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.FloatInteractionPresenter;
import com.ss.android.ugc.aweme.closefriends.CfShareEntranceView;
import com.ss.android.ugc.aweme.closefriends.MACloseFriendsComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentFeedHolder;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectTabsView;
import com.ss.android.ugc.aweme.comment.ui.CommentMusicSearchLayout;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.card.widget.ECMultiProCardPriceContainer;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.widget.FixedHeadView;
import com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.ECVideoViewHolder;
import com.ss.android.ugc.aweme.commerce.sdk.widget.ECLoadMoreStatusView;
import com.ss.android.ugc.aweme.commercialize.feed.ECommerceComponent;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import com.ss.android.ugc.aweme.detail.arch.EzSingletonManager;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIAbility;
import com.ss.android.ugc.aweme.detail.jingxuan.PadCleanModeComponent;
import com.ss.android.ugc.aweme.detail.performance.video.VideoFirstFrameComponent;
import com.ss.android.ugc.aweme.discover.model.global.InflowTopicBottomBarSchemaConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchGridRelatedWordsCard;
import com.ss.android.ugc.aweme.dislike.component.FeedDislikeFilterUnusedComponent;
import com.ss.android.ugc.aweme.dislike.filter.RecommendFeedFilterHelper;
import com.ss.android.ugc.aweme.emoji.xemoji.generate.XmojiGenerateFaceMaskView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FShareVideoView;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.lynx.Story2HunterDetailPresenter;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarEnterComponent;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabAbilityComponent;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabClickComponent;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabLandingComponent;
import com.ss.android.ugc.aweme.familiar.multitab.component.FFPageReportComponent;
import com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarFragment;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.effect.CreationEffectFeedCardComponent;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.flashmob.CreationChallengeFeedCardComponent;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.generalpost.GeneralPostFeedCardComponent;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.music.CreationMusicFeedCardComponent;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.pastmemory.CreationPastMemoryFeedCardComponent;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.template.CreationTemplateFeedCardComponent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoErrorViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.alien_card.FeedAlienCardControlComponent;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent;
import com.ss.android.ugc.aweme.feed.anchor.framework.base.MaxWidthFrameLayout;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.component.FeedSyncFrameOptComponent;
import com.ss.android.ugc.aweme.feed.component.FollowComponent;
import com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalGuidePresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.RelatedRecommendComponent;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DPPResumePlayInterceptAb;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.component.DetailPagePauseFeedComponent;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.guide.LayerMaskGuideToHomepageComponent;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseChapterPresenter;
import com.ss.android.ugc.aweme.feed.double_column.guide.PinchEntranceGuideComponent;
import com.ss.android.ugc.aweme.feed.double_column.guide.PinchEntranceGuideComponent$mGuide$2$1;
import com.ss.android.ugc.aweme.feed.helper.citycard.CityCardVideoMaskHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeComponent;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeModulesManager;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui.FeedPauseModeBottomAvoidPresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui.FeedPauseModeBottomBarAnimationPresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui.FeedPauseModeIntroPresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.presenter.FeedDanmakuPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.FeedDanmakuActivityLayerModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskDescPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskNickNameAndBlankPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskSwitchPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskNestedScrollView;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.PitayaFeatureGetOpt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceProviderBlockList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.customlog.CustomAppLogFrequencyManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.SequenceItemProviderWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonSequenceHandler;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.SequenceStatisticsCenter;
import com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.InteractiveFeatureHelper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceStore;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.TimingConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.factory.KeyValueSequenceFactory;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.factory.NoKeySequenceFactory;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.SceneFilterTiming;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.component.PadAutoNextComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.topsearch.TopSearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.component.FRDetailOpenDialogComponent;
import com.ss.android.ugc.aweme.feed.recommenduser.widget.VideoCoverView;
import com.ss.android.ugc.aweme.feed.search_article.presenter.FeedLongArticleLynxPresenter;
import com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.FlashMobFeedPlayComponent;
import com.ss.android.ugc.aweme.follow.tetris.component.MAFollowFeedComponent;
import com.ss.android.ugc.aweme.following.group.view.AddUserButton;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.antiburn.MPFAntiBurnComponent;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFTabSwitchLoadingComponent;
import com.ss.android.ugc.aweme.homepage.tab.container.MFDarkMaskComponent;
import com.ss.android.ugc.aweme.homepage.tab.container.MFHomeContainerComponent;
import com.ss.android.ugc.aweme.homepage.tab.dotcheck.TabDotCheckFetcherManager;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MABackPressComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAFinishComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAKeyDownComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAKeyLongPressComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAKeyUpComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MASdCardComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAStateManagerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MALiveInnerPushComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFErrorHandlerTriggerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFPageReportComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFViewPagerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MPFTabLandBackComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.HomeSideBarAbilityComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFBottomTabClickFinishComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomeBubbleComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomeRedDotMonitorComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFLiveTakeBubbleComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPageComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFSettingDoneComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAPrivacyDialogMonitorComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MARelaunchComponent;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFFeedFollowAbilityComponent;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotInnerArticleBugFixAb;
import com.ss.android.ugc.aweme.hotspot.component.HotSpotComponent;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.view.HotSearchCommentHeaderCornerView;
import com.ss.android.ugc.aweme.hotspot.jxpad.HotSpotJxPadCleanModeComponent;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingDialogFragment;
import com.ss.android.ugc.aweme.im.component.MPFMessageTabComponent;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.uimodel.IMDetailFeedBottomUIModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationScrollPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.cover.LACommonCoverPresenter;
import com.ss.android.ugc.aweme.listen.widgets.ListenAwemeFollowUserBtn;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeTitleBarPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical.OLandscapeBrightnessTipPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical.OLandscapeVolumeTipPresenter;
import com.ss.android.ugc.aweme.longvideoplus.ad.component.MLVideoMidAdBusinessComponent;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedLVideoHighlightPresenter;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.mate.feedcard.ui.UIParams;
import com.ss.android.ugc.aweme.mate.obd.ui.MateObdTabClickComponent;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder;
import com.ss.android.ugc.aweme.mix.recommend.component.CompilationRecommendPageComponent;
import com.ss.android.ugc.aweme.mix.recommend.fragment.RelatedCompilationPageFragment;
import com.ss.android.ugc.aweme.mix.recommend.quick.fragment.presenter.RecommendFragmentTopPresenter;
import com.ss.android.ugc.aweme.mix.recommend.quick.vh.presenter.CompilationRecommendUIPresenter;
import com.ss.android.ugc.aweme.mix.refactor.detail.CompilationDetailFragmentV2;
import com.ss.android.ugc.aweme.ml.ab.SmartCDNRankExperiment;
import com.ss.android.ugc.aweme.ml.ab.SmartCDNRankMLModel;
import com.ss.android.ugc.aweme.ml.impl.cdn.SmartCDNComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.feature.FeatureProviderComponent;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.openplatform.ui.AuthRiskStyleController;
import com.ss.android.ugc.aweme.payment.adcharge.LVideoADChargeFeedComponent;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.cinema.component.base.IPlayletCinemaComponentFactory;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.property.ToolSingleCreationFixAnr;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardNativePendantCenterPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.LimitedHeightLinearLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.BaseAiPauseMiddlePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.AiRSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSItemPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSRootPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomAnimatePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore.presenter.AiViewMoreActionPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.alter.AiInputAlterAreaPresenter;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.input.SearchAiSideBarInputPresenter;
import com.ss.android.ugc.aweme.search.visualsearch.container.quick.presenter.VisualMaskPresenter;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.pendant.bottom.PendantBottomPresenter;
import com.ss.android.ugc.aweme.share_fission.model.PendantAwardData;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeRecyclerView;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.NotificationTextFollowUserBtn;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendsViewModel;
import com.ss.android.ugc.aweme.story.shootvideo.edit.title.EditAtSearchLayout;
import com.ss.android.ugc.aweme.storytab.ui.StoryListFloatSectionTitleView;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tools.external.ma.MACameraComponent;
import com.ss.android.ugc.aweme.tools.external.ma.MAToolsGroup;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFPublishStickerViewComponent;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFStartRecordComponent;
import com.ss.android.ugc.aweme.tools.external.mr.MRRecordFragmentComponent;
import com.ss.android.ugc.aweme.topic.container.card.factory.TopicHeaderDetailFactory;
import com.ss.android.ugc.aweme.topic.container.card.impl.TopicSingleVideoCardImpl;
import com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel;
import com.ss.android.ugc.aweme.ui.LottieActionButton;
import com.ss.android.ugc.aweme.utils.DetailRenderType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateExtendBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateExtendUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationRemindUICreator;
import com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationRemindUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.common_capsule.CommonCapsuleBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateHandler;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceOwner;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceUICreator;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryUICreator;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceAnimatorHandler;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUICreator;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin.FirstCycleCoinBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin.FirstCycleCoinExtendBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin.FirstCycleCoinUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.guide_capsule.GuideCapsuleBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.guide_capsule.GuideCapsuleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.guide_remind.GuideRemindOnlyExtendOwner;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUICreator;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenUICreator;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUICreator;
import com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUICreator;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantUIBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleUICreator;
import com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeAnimationRemindBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeAnimationRemindUICreator;
import com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeAnimationRemindUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserBackBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserBackUICreator;
import com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserBackUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.not_login_guide.LoginGuideBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.not_login_guide.LoginGuideUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.only_extend.OnlyExtendBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.only_extend.OnlyExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.only_extend.OnlyExtendUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect.PendantSatisfactionCollectBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect.PendantSatisfactionCollectUICreator;
import com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect.PendantSatisfactionCollectUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.picture_center_extend.PictureCenterBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.picture_center_extend.PictureCenterUICreator;
import com.ss.android.ugc.campaign.coin.alienation.picture_center_extend.PictureCenterUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownAnimationHandler;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUICreator;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardExtendBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardStrokeBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardStrokeUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceAnimationHandler;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUICreator;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinAnimatorHelper;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlideEffectForceFilterList;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.EcomVideoBizInfo;
import com.ss.ugc.aweme.visitor.impl.VisitorModeComponent;
import com.tt.miniapp.component.nativeview.textarea.ConfirmBarLayout;
import com.tt.miniapp.page.SinglePageDebugTsView;
import com.tt.miniapp.page.SinglePageDebugView;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class ALambdaS832S0100000_1 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C03B7 c03b7, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C03UD c03ud, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03ud;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C951803h3 c951803h3, int i) {
        super(0);
        this.$t = i;
        this.l0 = c951803h3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C10702040j c10702040j, int i) {
        super(0);
        this.$t = i;
        this.l0 = c10702040j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C1173530gXE c1173530gXE, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1173530gXE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C1230580i1F c1230580i1F, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1230580i1F;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C114K c114k, int i) {
        super(0);
        this.$t = i;
        this.l0 = c114k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C1B1H c1b1h, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1b1h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Rect rect, int i) {
        super(0);
        this.$t = i;
        this.l0 = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MotionEvent motionEvent, int i) {
        super(0);
        this.$t = i;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LottieAnimationView lottieAnimationView, int i) {
        super(0);
        this.$t = i;
        this.l0 = lottieAnimationView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ECProductBottomView eCProductBottomView, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCProductBottomView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ImageDescView imageDescView, int i) {
        super(0);
        this.$t = i;
        this.l0 = imageDescView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(VSLinkedAvatarContainer vSLinkedAvatarContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = vSLinkedAvatarContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(BusinessMsgView businessMsgView, int i) {
        super(0);
        this.$t = i;
        this.l0 = businessMsgView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ECMallFeed eCMallFeed, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCMallFeed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(OrderCommonBusinessMonitor orderCommonBusinessMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = orderCommonBusinessMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(OrderCommonRefreshSloganView orderCommonRefreshSloganView, int i) {
        super(0);
        this.$t = i;
        this.l0 = orderCommonRefreshSloganView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ECBubbleLayout eCBubbleLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCBubbleLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(TabKitDialogFragment tabKitDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = tabKitDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ECWindowDialogStyledBackgroundPresenter eCWindowDialogStyledBackgroundPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCWindowDialogStyledBackgroundPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ECWindowOriginPriceView eCWindowOriginPriceView, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCWindowOriginPriceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SwipeBackHelper swipeBackHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = swipeBackHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(PathConfig pathConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = pathConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MaterialSelectionItemMovedCallback materialSelectionItemMovedCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = materialSelectionItemMovedCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CDCWindow cDCWindow, int i) {
        super(0);
        this.$t = i;
        this.l0 = cDCWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(DitoViewPagerView ditoViewPagerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = ditoViewPagerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(EvilView evilView, int i) {
        super(0);
        this.$t = i;
        this.l0 = evilView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(IDLXBridgeMethod.Callback callback, int i) {
        super(0);
        this.$t = i;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(JsonObject jsonObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = jsonObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(OneKeyLoginBottomView oneKeyLoginBottomView, int i) {
        super(0);
        this.$t = i;
        this.l0 = oneKeyLoginBottomView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(QponAdvancedFrameLayout qponAdvancedFrameLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = qponAdvancedFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedAggregatedBizComponent feedAggregatedBizComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedAggregatedBizComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(TouchWatcherRelativeLayout touchWatcherRelativeLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = touchWatcherRelativeLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(DetailSlideBackHelper detailSlideBackHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = detailSlideBackHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SwipeBackHelperV2 swipeBackHelperV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = swipeBackHelperV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ByteBenchConfigurationImpl byteBenchConfigurationImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = byteBenchConfigurationImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(UIParam uIParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = uIParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ContentBgAnimator contentBgAnimator, int i) {
        super(0);
        this.$t = i;
        this.l0 = contentBgAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedPreviewObserveComponent feedPreviewObserveComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedPreviewObserveComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C2FeedTraitCollector c2FeedTraitCollector, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2FeedTraitCollector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C2PinchEntranceComponent c2PinchEntranceComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2PinchEntranceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C2PreviewEntrancePerformanceMonitorComponent c2PreviewEntrancePerformanceMonitorComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2PreviewEntrancePerformanceMonitorComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C2PreviewEntrancePlayerControllerComponent c2PreviewEntrancePlayerControllerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2PreviewEntrancePlayerControllerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MFC2BottomTabEntranceComponent mFC2BottomTabEntranceComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFC2BottomTabEntranceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FloatInteractionPresenter floatInteractionPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = floatInteractionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CfShareEntranceView cfShareEntranceView, int i) {
        super(0);
        this.$t = i;
        this.l0 = cfShareEntranceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MACloseFriendsComponent mACloseFriendsComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mACloseFriendsComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(BaseMomentFeedHolder baseMomentFeedHolder, BaseMomentFeedHolder<InterfaceC1400690mRc> baseMomentFeedHolder2) {
        super(0);
        this.$t = baseMomentFeedHolder2;
        this.l0 = baseMomentFeedHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(DitoPoiCollectTabsView ditoPoiCollectTabsView, int i) {
        super(0);
        this.$t = i;
        this.l0 = ditoPoiCollectTabsView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CommentMusicSearchLayout commentMusicSearchLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = commentMusicSearchLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ECMultiProCardPriceContainer eCMultiProCardPriceContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCMultiProCardPriceContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FixedHeadView fixedHeadView, int i) {
        super(0);
        this.$t = i;
        this.l0 = fixedHeadView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ECVideoViewHolder eCVideoViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ECommerceComponent eCommerceComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCommerceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(NearbyC2Fragment nearbyC2Fragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = nearbyC2Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(DetailFeedUIAbility detailFeedUIAbility, int i) {
        super(0);
        this.$t = i;
        this.l0 = detailFeedUIAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(PadCleanModeComponent padCleanModeComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = padCleanModeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(VideoFirstFrameComponent videoFirstFrameComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoFirstFrameComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SearchGridRelatedWordsCard searchGridRelatedWordsCard, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchGridRelatedWordsCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedDislikeFilterUnusedComponent feedDislikeFilterUnusedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedDislikeFilterUnusedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(XmojiGenerateFaceMaskView xmojiGenerateFaceMaskView, int i) {
        super(0);
        this.$t = i;
        this.l0 = xmojiGenerateFaceMaskView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(F2FFragmentV2 f2FFragmentV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = f2FFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(F2FShareVideoView f2FShareVideoView, int i) {
        super(0);
        this.$t = i;
        this.l0 = f2FShareVideoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Story2HunterDetailPresenter story2HunterDetailPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = story2HunterDetailPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFFamiliarEnterComponent mPFFamiliarEnterComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFFamiliarEnterComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFFamiliarTabAbilityComponent mPFFamiliarTabAbilityComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFFamiliarTabAbilityComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFFamiliarTabClickComponent mPFFamiliarTabClickComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFFamiliarTabClickComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFFamiliarTabLandingComponent mPFFamiliarTabLandingComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFFamiliarTabLandingComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FFPageReportComponent fFPageReportComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = fFPageReportComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FamiliarFragment familiarFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = familiarFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CreationEffectFeedCardComponent creationEffectFeedCardComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationEffectFeedCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CreationChallengeFeedCardComponent creationChallengeFeedCardComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationChallengeFeedCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(GeneralPostFeedCardComponent generalPostFeedCardComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = generalPostFeedCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CreationMusicFeedCardComponent creationMusicFeedCardComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationMusicFeedCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CreationPastMemoryFeedCardComponent creationPastMemoryFeedCardComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationPastMemoryFeedCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CreationTemplateFeedCardComponent creationTemplateFeedCardComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationTemplateFeedCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(VideoErrorViewHolder videoErrorViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoErrorViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedAlienCardControlComponent feedAlienCardControlComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedAlienCardControlComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(AlienCardTemplateComponent alienCardTemplateComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = alienCardTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MaxWidthFrameLayout maxWidthFrameLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = maxWidthFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(IBottomBarProvider iBottomBarProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = iBottomBarProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedSyncFrameOptComponent feedSyncFrameOptComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedSyncFrameOptComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FollowComponent followComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = followComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MFPreviewObserveComponent mFPreviewObserveComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFPreviewObserveComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(DanVerticalGuidePresenter danVerticalGuidePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = danVerticalGuidePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(RelatedRecommendComponent relatedRecommendComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = relatedRecommendComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(DetailPagePauseFeedComponent detailPagePauseFeedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = detailPagePauseFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LayerMaskGuideToHomepageComponent layerMaskGuideToHomepageComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = layerMaskGuideToHomepageComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(DPPAIParseChapterPresenter dPPAIParseChapterPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = dPPAIParseChapterPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(PinchEntranceGuideComponent pinchEntranceGuideComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = pinchEntranceGuideComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CityCardVideoMaskHelper cityCardVideoMaskHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = cityCardVideoMaskHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedPauseModeComponent feedPauseModeComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedPauseModeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedPauseModeModulesManager feedPauseModeModulesManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedPauseModeModulesManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedPauseModeBottomAvoidPresenter feedPauseModeBottomAvoidPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedPauseModeBottomAvoidPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedPauseModeBottomBarAnimationPresenter feedPauseModeBottomBarAnimationPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedPauseModeBottomBarAnimationPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedPauseModeIntroPresenter feedPauseModeIntroPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedPauseModeIntroPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedDanmakuPresenter feedDanmakuPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedDanmakuPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedDanmakuActivityLayerModule feedDanmakuActivityLayerModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedDanmakuActivityLayerModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ClickDescFeedLayerMaskDescPresenter clickDescFeedLayerMaskDescPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = clickDescFeedLayerMaskDescPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ClickDescFeedLayerMaskNickNameAndBlankPresenter clickDescFeedLayerMaskNickNameAndBlankPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = clickDescFeedLayerMaskNickNameAndBlankPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ClickDescFeedLayerMaskSwitchPresenter clickDescFeedLayerMaskSwitchPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = clickDescFeedLayerMaskSwitchPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LayerMaskNestedScrollView layerMaskNestedScrollView, int i) {
        super(0);
        this.$t = i;
        this.l0 = layerMaskNestedScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedAISearchEntrancePresenter feedAISearchEntrancePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedAISearchEntrancePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(CommonSequenceHandler commonSequenceHandler, CommonSequenceHandler<K> commonSequenceHandler2) {
        super(0);
        this.$t = commonSequenceHandler2;
        this.l0 = commonSequenceHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SequenceStore sequenceStore, int i) {
        super(0);
        this.$t = i;
        this.l0 = sequenceStore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(KeyValueSequenceFactory keyValueSequenceFactory, int i) {
        super(0);
        this.$t = i;
        this.l0 = keyValueSequenceFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(NoKeySequenceFactory noKeySequenceFactory, int i) {
        super(0);
        this.$t = i;
        this.l0 = noKeySequenceFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(PacKTiming pacKTiming, int i) {
        super(0);
        this.$t = i;
        this.l0 = pacKTiming;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SceneFilterTiming sceneFilterTiming, int i) {
        super(0);
        this.$t = i;
        this.l0 = sceneFilterTiming;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(PadAutoNextComponent padAutoNextComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = padAutoNextComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SearchLongBarComponent searchLongBarComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchLongBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(TopSearchLongBarComponent topSearchLongBarComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = topSearchLongBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(AbsFeedComponent absFeedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = absFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FRDetailOpenDialogComponent fRDetailOpenDialogComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = fRDetailOpenDialogComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedLongArticleLynxPresenter feedLongArticleLynxPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedLongArticleLynxPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedFamiliarFragment feedFamiliarFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedFamiliarFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FamiliarAbsComp familiarAbsComp, int i) {
        super(0);
        this.$t = i;
        this.l0 = familiarAbsComp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FlashMobDetailBottomSheet flashMobDetailBottomSheet, int i) {
        super(0);
        this.$t = i;
        this.l0 = flashMobDetailBottomSheet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FlashMobFeedPlayComponent flashMobFeedPlayComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = flashMobFeedPlayComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MAFollowFeedComponent mAFollowFeedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAFollowFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(AddUserButton addUserButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = addUserButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFAntiBurnComponent mPFAntiBurnComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFAntiBurnComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFTabSwitchLoadingComponent mPFTabSwitchLoadingComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFTabSwitchLoadingComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MFDarkMaskComponent mFDarkMaskComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFDarkMaskComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MFHomeContainerComponent mFHomeContainerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFHomeContainerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MABackPressComponent mABackPressComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mABackPressComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MAFinishComponent mAFinishComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAFinishComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MAKeyDownComponent mAKeyDownComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAKeyDownComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MAKeyLongPressComponent mAKeyLongPressComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAKeyLongPressComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MAKeyUpComponent mAKeyUpComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAKeyUpComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MASdCardComponent mASdCardComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mASdCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MAStateManagerComponent mAStateManagerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAStateManagerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MALiveInnerPushComponent mALiveInnerPushComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mALiveInnerPushComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MFErrorHandlerTriggerComponent mFErrorHandlerTriggerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFErrorHandlerTriggerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MFPageReportComponent mFPageReportComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFPageReportComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MFSwipeRefreshComponent mFSwipeRefreshComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFSwipeRefreshComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MFViewPagerComponent mFViewPagerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFViewPagerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFTabLandBackComponent mPFTabLandBackComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFTabLandBackComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(HomeSideBarAbilityComponent homeSideBarAbilityComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = homeSideBarAbilityComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFBottomTabClickFinishComponent mPFBottomTabClickFinishComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFBottomTabClickFinishComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFHomeBubbleComponent mPFHomeBubbleComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFHomeBubbleComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFHomePageControllerComponent mPFHomePageControllerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFHomePageControllerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFHomeRedDotMonitorComponent mPFHomeRedDotMonitorComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFHomeRedDotMonitorComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFLiveTakeBubbleComponent mPFLiveTakeBubbleComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFLiveTakeBubbleComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFPageComponent mPFPageComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFPageComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MAPrivacyDialogMonitorComponent mAPrivacyDialogMonitorComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAPrivacyDialogMonitorComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MARelaunchComponent mARelaunchComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mARelaunchComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFFeedFollowAbilityComponent mPFFeedFollowAbilityComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFFeedFollowAbilityComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(HotSpotDetailActivity hotSpotDetailActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = hotSpotDetailActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(HotSpotComponent hotSpotComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = hotSpotComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(HotSearchCommentHeaderCornerView hotSearchCommentHeaderCornerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = hotSearchCommentHeaderCornerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(HotSpotJxPadCleanModeComponent hotSpotJxPadCleanModeComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = hotSpotJxPadCleanModeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(WallpaperPreviewDialogFragment wallpaperPreviewDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = wallpaperPreviewDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(WallpaperSettingDialogFragment wallpaperSettingDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = wallpaperSettingDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFMessageTabComponent mPFMessageTabComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFMessageTabComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(IMDetailFeedBottomUIModel iMDetailFeedBottomUIModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMDetailFeedBottomUIModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LACompilationScrollPresenter lACompilationScrollPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = lACompilationScrollPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LACommonCoverPresenter lACommonCoverPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = lACommonCoverPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ListenAwemeFollowUserBtn listenAwemeFollowUserBtn, int i) {
        super(0);
        this.$t = i;
        this.l0 = listenAwemeFollowUserBtn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LandscapeTitleBarPresenter landscapeTitleBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = landscapeTitleBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(OLandscapeBrightnessTipPresenter oLandscapeBrightnessTipPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = oLandscapeBrightnessTipPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(OLandscapeVolumeTipPresenter oLandscapeVolumeTipPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = oLandscapeVolumeTipPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MLVideoMidAdBusinessComponent mLVideoMidAdBusinessComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mLVideoMidAdBusinessComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedLVideoHighlightPresenter feedLVideoHighlightPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedLVideoHighlightPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(UIParams uIParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = uIParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MateObdTabClickComponent mateObdTabClickComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mateObdTabClickComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CompilationRecommendPageComponent compilationRecommendPageComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = compilationRecommendPageComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(RelatedCompilationPageFragment relatedCompilationPageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = relatedCompilationPageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(RecommendFragmentTopPresenter recommendFragmentTopPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = recommendFragmentTopPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CompilationRecommendUIPresenter compilationRecommendUIPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = compilationRecommendUIPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SmartCDNComponent smartCDNComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = smartCDNComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeatureProviderComponent featureProviderComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = featureProviderComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(DataFilterManager dataFilterManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = dataFilterManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(AuthRiskStyleController authRiskStyleController, int i) {
        super(0);
        this.$t = i;
        this.l0 = authRiskStyleController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LVideoADChargeFeedComponent lVideoADChargeFeedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = lVideoADChargeFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(IAPEntBillOpenWithDataComponent iAPEntBillOpenWithDataComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = iAPEntBillOpenWithDataComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FeedAdRewardNativePendantCenterPresenter feedAdRewardNativePendantCenterPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedAdRewardNativePendantCenterPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(BaseAiPauseMiddlePresenter baseAiPauseMiddlePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseAiPauseMiddlePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(RSItemPresenter rSItemPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = rSItemPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(RSPresenter rSPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = rSPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(RSRootPresenter rSRootPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = rSRootPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SearchAiBottomAnimatePresenter searchAiBottomAnimatePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchAiBottomAnimatePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(AiInputAlterAreaPresenter aiInputAlterAreaPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = aiInputAlterAreaPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SearchAiSideBarInputPresenter searchAiSideBarInputPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchAiSideBarInputPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(VisualMaskPresenter visualMaskPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = visualMaskPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(AICreationCreatePanelScene aICreationCreatePanelScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = aICreationCreatePanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = aICreationLoraCustomPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(PendantBottomPresenter pendantBottomPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = pendantBottomPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ThemeRecyclerView themeRecyclerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = themeRecyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(NotificationTextFollowUserBtn notificationTextFollowUserBtn, int i) {
        super(0);
        this.$t = i;
        this.l0 = notificationTextFollowUserBtn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(AtFriendsViewModel atFriendsViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = atFriendsViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(EditAtSearchLayout editAtSearchLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = editAtSearchLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(StoryListFloatSectionTitleView storyListFloatSectionTitleView, int i) {
        super(0);
        this.$t = i;
        this.l0 = storyListFloatSectionTitleView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(BaseComponent baseComponent, BaseComponent<VM> baseComponent2) {
        super(0);
        this.$t = baseComponent2;
        this.l0 = baseComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(BaseComponentGroup baseComponentGroup, BaseComponentGroup<VM> baseComponentGroup2) {
        super(0);
        this.$t = baseComponentGroup2;
        this.l0 = baseComponentGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MAToolsGroup mAToolsGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAToolsGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFPublishStickerViewComponent mPFPublishStickerViewComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFPublishStickerViewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFStartRecordComponent mPFStartRecordComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFStartRecordComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MRRecordFragmentComponent mRRecordFragmentComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mRRecordFragmentComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(TopicHeaderDetailFactory.TopicHeaderDetailCard topicHeaderDetailCard, int i) {
        super(0);
        this.$t = i;
        this.l0 = topicHeaderDetailCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(TopicSingleVideoCardImpl topicSingleVideoCardImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = topicSingleVideoCardImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = generalSearchTopicFragmentPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FpsRecyclerView fpsRecyclerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = fpsRecyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ActivateBusinessOwner activateBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = activateBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ActivateExtendBusinessOwner activateExtendBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = activateExtendBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CoinAnimationBusinessOwner coinAnimationBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinAnimationBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CoinAnimationRemindUIHandler coinAnimationRemindUIHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinAnimationRemindUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CommonCapsuleBusinessOwner commonCapsuleBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = commonCapsuleBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CommonPendantUIBusinessOwner commonPendantUIBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = commonPendantUIBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(BusinessStateHandler businessStateHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = businessStateHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CrowdFirstCycleExperienceOwner crowdFirstCycleExperienceOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = crowdFirstCycleExperienceOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CrowdIncentiveLotteryBusinessOwner crowdIncentiveLotteryBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = crowdIncentiveLotteryBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FirstCycleVideoExperienceBusinessOwner firstCycleVideoExperienceBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = firstCycleVideoExperienceBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = firstCycleVideoExperienceUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FirstCycleCoinBusinessOwner firstCycleCoinBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = firstCycleCoinBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(FirstCycleCoinExtendBusinessOwner firstCycleCoinExtendBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = firstCycleCoinExtendBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(GuideCapsuleBusinessOwner guideCapsuleBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = guideCapsuleBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(GuideRemindOnlyExtendOwner guideRemindOnlyExtendOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = guideRemindOnlyExtendOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LargeAmountOpenBusinessOwner largeAmountOpenBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = largeAmountOpenBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LargeAmountOpenNormalBusinessOwner largeAmountOpenNormalBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = largeAmountOpenNormalBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(NetAnimationBusinessOwner netAnimationBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = netAnimationBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(NetAnimationRemindUIHandler netAnimationRemindUIHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = netAnimationRemindUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(NewPendantUIBusinessOwner newPendantUIBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = newPendantUIBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(NewUserLandingBubbleBusinessOwner newUserLandingBubbleBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = newUserLandingBubbleBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(NodeAnimationRemindBusinessOwner nodeAnimationRemindBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = nodeAnimationRemindBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(NodeAnimationRemindUIHandler nodeAnimationRemindUIHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = nodeAnimationRemindUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(OldUserBackBusinessOwner oldUserBackBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = oldUserBackBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LoginGuideBusinessOwner loginGuideBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = loginGuideBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(OnlyExtendBusinessOwner onlyExtendBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = onlyExtendBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(PendantSatisfactionCollectBusinessOwner pendantSatisfactionCollectBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = pendantSatisfactionCollectBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(PictureCenterBusinessOwner pictureCenterBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = pictureCenterBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(UnLoginCountDownUIHandler unLoginCountDownUIHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = unLoginCountDownUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(UpwardExtendBusinessOwner upwardExtendBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = upwardExtendBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(UpwardStrokeBusinessOwner upwardStrokeBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = upwardStrokeBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(WatchVideoExperienceBusinessOwner watchVideoExperienceBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = watchVideoExperienceBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(WatchVideoExperienceUIHandler watchVideoExperienceUIHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = watchVideoExperienceUIHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MutliScenceManager mutliScenceManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = mutliScenceManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CoinAnimatorHelper coinAnimatorHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinAnimatorHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CoinPendantManager coinPendantManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinPendantManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CoinPendantView coinPendantView, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinPendantView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(EffectFilterRegistry effectFilterRegistry, int i) {
        super(0);
        this.$t = i;
        this.l0 = effectFilterRegistry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(VisitorModeComponent visitorModeComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = visitorModeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ConfirmBarLayout confirmBarLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = confirmBarLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SinglePageDebugTsView singlePageDebugTsView, int i) {
        super(0);
        this.$t = i;
        this.l0 = singlePageDebugTsView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(SinglePageDebugView singlePageDebugView, int i) {
        super(0);
        this.$t = i;
        this.l0 = singlePageDebugView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Disposable disposable, int i) {
        super(0);
        this.$t = i;
        this.l0 = disposable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l0 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Integer num, int i) {
        super(0);
        this.$t = i;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Long l, int i) {
        super(0);
        this.$t = i;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(List list, int i) {
        super(0);
        this.$t = i;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Map.Entry entry, int i) {
        super(0);
        this.$t = i;
        this.l0 = entry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(Map map, int i) {
        super(0);
        this.$t = i;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(Callable callable, Callable<JSONObject> callable2) {
        super(0);
        this.$t = callable2;
        this.l0 = callable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap<String, C036U> concurrentHashMap2) {
        super(0);
        this.$t = concurrentHashMap2;
        this.l0 = concurrentHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(Pair pair, Pair<Long, Long> pair2) {
        super(0);
        this.$t = pair2;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(Function0 function0, Function0<String> function02) {
        super(0);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(Function1 function1, Function1<? super Boolean, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(Function2 function2, Function2<? super Integer, ? super String, Unit> function22) {
        super(0);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS832S0100000_1(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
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
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            case 410:
                return invoke$410(this);
            case 411:
                return invoke$411(this);
            case 412:
                return invoke$412(this);
            case 413:
                return invoke$413(this);
            case 414:
                return invoke$414(this);
            case 415:
                return invoke$415(this);
            case 416:
                return invoke$416(this);
            case 417:
                return invoke$417(this);
            case 418:
                return invoke$418(this);
            case 419:
                return invoke$419(this);
            case 420:
                return invoke$420(this);
            case 421:
                return invoke$421(this);
            case 422:
                return invoke$422(this);
            case 423:
                return invoke$423(this);
            case 424:
                return invoke$424(this);
            case 425:
                return invoke$425(this);
            case 426:
                return invoke$426(this);
            case 427:
                return invoke$427(this);
            case 428:
                return invoke$428(this);
            case 429:
                return invoke$429(this);
            case 430:
                return invoke$430(this);
            case 431:
                return invoke$431(this);
            case 432:
                return invoke$432(this);
            case 433:
                return invoke$433(this);
            case 434:
                return invoke$434(this);
            case 435:
                return invoke$435(this);
            case 436:
                return invoke$436(this);
            case 437:
                return invoke$437(this);
            case 438:
                return invoke$438(this);
            case 439:
                return invoke$439(this);
            case 440:
                return invoke$440(this);
            case 441:
                return invoke$441(this);
            case 442:
                return invoke$442(this);
            case 443:
                return invoke$443(this);
            case 444:
                return invoke$444(this);
            case 445:
                return invoke$445(this);
            case 446:
                return invoke$446(this);
            case 447:
                return invoke$447(this);
            case 448:
                return invoke$448(this);
            case 449:
                return invoke$449(this);
            case 450:
                return invoke$450(this);
            case 451:
                return invoke$451(this);
            case 452:
                return invoke$452(this);
            case 453:
                return invoke$453(this);
            case 454:
                return invoke$454(this);
            case 455:
                return invoke$455(this);
            case 456:
                return invoke$456(this);
            case 457:
                return invoke$457(this);
            case 458:
                return invoke$458(this);
            case 459:
                return invoke$459(this);
            case 460:
                return invoke$460(this);
            case 461:
                return invoke$461(this);
            case 462:
                return invoke$462(this);
            case 463:
                return invoke$463(this);
            case 464:
                return invoke$464(this);
            case 465:
                return invoke$465(this);
            case 466:
                return invoke$466(this);
            case 467:
                return invoke$467(this);
            case 468:
                return invoke$468(this);
            case 469:
                return invoke$469(this);
            case 470:
                return invoke$470(this);
            case 471:
                return invoke$471(this);
            case 472:
                return invoke$472(this);
            case 473:
                return invoke$473(this);
            case 474:
                return invoke$474(this);
            case 475:
                return invoke$475(this);
            case 476:
                return invoke$476(this);
            case 477:
                return invoke$477(this);
            case 478:
                return invoke$478(this);
            case 479:
                return invoke$479(this);
            case 480:
                return invoke$480(this);
            case 481:
                return invoke$481(this);
            case 482:
                return invoke$482(this);
            case 483:
                return invoke$483(this);
            case 484:
                return invoke$484(this);
            case 485:
                return invoke$485(this);
            case 486:
                return invoke$486(this);
            case 487:
                return invoke$487(this);
            case 488:
                return invoke$488(this);
            case 489:
                return invoke$489(this);
            case 490:
                return invoke$490(this);
            case 491:
                return invoke$491(this);
            case 492:
                return invoke$492(this);
            case 493:
                return invoke$493(this);
            case 494:
                return invoke$494(this);
            case 495:
                return invoke$495(this);
            case 496:
                return invoke$496(this);
            case 497:
                return invoke$497(this);
            case 498:
                return invoke$498(this);
            case 499:
                return invoke$499(this);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this);
            case 501:
                return invoke$501(this);
            case 502:
                return invoke$502(this);
            case 503:
                return invoke$503(this);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this);
            case 505:
                return invoke$505(this);
            case 506:
                return invoke$506(this);
            case 507:
                return invoke$507(this);
            case 508:
                return invoke$508(this);
            case 509:
                return invoke$509(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this);
            case 512:
                return invoke$512(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this);
            case 515:
                return invoke$515(this);
            case 516:
                return invoke$516(this);
            case 517:
                return invoke$517(this);
            case 518:
                return invoke$518(this);
            case 519:
                return invoke$519(this);
            case 520:
                return invoke$520(this);
            case 521:
                return invoke$521(this);
            case 522:
                return invoke$522(this);
            case 523:
                return invoke$523(this);
            case 524:
                return invoke$524(this);
            case 525:
                return invoke$525(this);
            case 526:
                return invoke$526(this);
            case 527:
                return invoke$527(this);
            case 528:
                return invoke$528(this);
            case 529:
                return invoke$529(this);
            case 530:
                return invoke$530(this);
            case 531:
                return invoke$531(this);
            case 532:
                return invoke$532(this);
            case 533:
                return invoke$533(this);
            case 534:
                return invoke$534(this);
            case 535:
                return invoke$535(this);
            case 536:
                return invoke$536(this);
            case 537:
                return invoke$537(this);
            case 538:
                return invoke$538(this);
            case 539:
                return invoke$539(this);
            case 540:
                return invoke$540(this);
            case 541:
                return invoke$541(this);
            case 542:
                return invoke$542(this);
            case 543:
                return invoke$543(this);
            case 544:
                return invoke$544(this);
            case 545:
                return invoke$545(this);
            case 546:
                return invoke$546(this);
            case 547:
                return invoke$547(this);
            case 548:
                return invoke$548(this);
            case 549:
                return invoke$549(this);
            case 550:
                return invoke$550(this);
            case 551:
                return invoke$551(this);
            case 552:
                return invoke$552(this);
            case 553:
                return invoke$553(this);
            case 554:
                return invoke$554(this);
            case 555:
                return invoke$555(this);
            case 556:
                return invoke$556(this);
            case 557:
                return invoke$557(this);
            case 558:
                return invoke$558(this);
            case 559:
                return invoke$559(this);
            case 560:
                return invoke$560(this);
            case 561:
                return invoke$561(this);
            case 562:
                return invoke$562(this);
            case 563:
                return invoke$563(this);
            case 564:
                return invoke$564(this);
            default:
                return null;
        }
    }

    public static final Object invoke$122(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (Aweme) aLambdaS832S0100000_1.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((BaseMomentFeedHolder) aLambdaS832S0100000_1.l0).n;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (Map) aLambdaS832S0100000_1.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (Map) aLambdaS832S0100000_1.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Function1 function1 = (Function1) aLambdaS832S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        DetailSlideBackHelper detailSlideBackHelper = (DetailSlideBackHelper) aLambdaS832S0100000_1.l0;
        return new C044D(detailSlideBackHelper, detailSlideBackHelper.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new C044C(((SwipeBackHelperV2) aLambdaS832S0100000_1.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final ByteBenchConfigurationImpl byteBenchConfigurationImpl = (ByteBenchConfigurationImpl) aLambdaS832S0100000_1.l0;
        return new InterfaceC783510Uhe() { // from class: X.037Z
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
            @Override // X.InterfaceC783510Uhe
            public final boolean LIZ(List<String> list) {
                Object objCreateFailure;
                byteBenchConfigurationImpl.getClass();
                boolean z = true;
                if (list.isEmpty()) {
                    return true;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    if (!list.isEmpty()) {
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            try {
                                Librarian.LIZLLL((String) it.next());
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ben.byt8", "lonorlib", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl, "Bytebench so load error");
                                z = false;
                            }
                        }
                    }
                    callResult.value = Boolean.valueOf(z);
                }
                return ((Boolean) callScope.getCallResult().value).booleanValue();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Function1 function1 = (Function1) aLambdaS832S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C855560XaZ c855560XaZ = (C855560XaZ) aLambdaS832S0100000_1.l0;
        c855560XaZ.LIZ(c855560XaZ.LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((CfShareEntranceView) aLambdaS832S0100000_1.l0, R.id.mpg);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((CfShareEntranceView) aLambdaS832S0100000_1.l0, R.id._1vj_res_0x7f0ab526);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Task.callInBackground(new ACallableS389S0100000_1((MACloseFriendsComponent) aLambdaS832S0100000_1.l0, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoPoiCollectTabsView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(1, "DitoOnPageScrollStateChanged");
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoPoiCollectTabsView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(1, "DitoOnPageScrolled");
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoPoiCollectTabsView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(1, "DitoOnPageSelected");
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoPoiCollectTabsView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(1, "DitoSetCurrentItem");
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoPoiCollectTabsView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(0, "DitoViewPagerReady");
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewGroup.LayoutParams layoutParams = ((CommentMusicSearchLayout) aLambdaS832S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return (ViewGroup.MarginLayoutParams) layoutParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final ECMultiProCardPriceContainer eCMultiProCardPriceContainer = (ECMultiProCardPriceContainer) aLambdaS832S0100000_1.l0;
        return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.03o5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                int i;
                int i2;
                int width = eCMultiProCardPriceContainer.getWidth();
                int childCount = eCMultiProCardPriceContainer.getChildCount();
                int i3 = 0;
                for (int i4 = 0; i4 < childCount; i4++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(eCMultiProCardPriceContainer, i4);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    if (marginLayoutParams != null) {
                        i = marginLayoutParams.leftMargin;
                    } else {
                        i = 0;
                    }
                    int i5 = measuredWidth + i;
                    if (marginLayoutParams != null) {
                        i2 = marginLayoutParams.rightMargin;
                    } else {
                        i2 = 0;
                    }
                    i3 += i5 + i2;
                    if (i3 > width && i4 > 1) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(0);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((FixedHeadView) aLambdaS832S0100000_1.l0, R.id.f_l);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (ECLoadMoreStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((FixedHeadView) aLambdaS832S0100000_1.l0, R.id.f_m);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).getFeedParamP();
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final ECommerceComponent eCommerceComponent = (ECommerceComponent) aLambdaS832S0100000_1.l0;
        return new InterfaceC860803Hv() { // from class: X.0cxl
            @Override // X.InterfaceC860803Hv
            public final void LJIIJ(Aweme aweme, Map<String, String> map) {
                String string;
                EcomVideoBizInfo ecomVideoBizInfo;
                String productId;
                Intrinsics.checkNotNullParameter(map, "map");
                String str = "";
                if (aweme != null && (ecomVideoBizInfo = aweme.ecomVideoInfo) != null) {
                    int i = ecomVideoBizInfo.ecomVideoType;
                    String str2 = ecomVideoBizInfo.ecomWindowProductIds;
                    if (str2 != null) {
                        ((HashMap) map).put("TPSA_biz_window_promotion_id", str2);
                    }
                    if (i != 1) {
                        if (i == 2) {
                            HashMap map2 = (HashMap) map;
                            map2.put("TPSA_biz_scene", "seed_video");
                            String str3 = ecomVideoBizInfo.ecomVideoProductIds;
                            if (str3 == null) {
                                str3 = "";
                            }
                            map2.put("TPSA_biz_shop_product_id", str3);
                            JSONObject extraInfoJson = aweme.getExtraInfoJson();
                            if (extraInfoJson != null) {
                                long jOptLong = extraInfoJson.optLong("ecom_plant_product_id", 0L);
                                if (jOptLong != 0) {
                                    map2.put("TPSA_biz_product_id", String.valueOf(jOptLong));
                                }
                            }
                        }
                    } else {
                        HashMap map3 = (HashMap) map;
                        map3.put("TPSA_biz_scene", "cart_video");
                        SimplePromotion promotion = aweme.getPromotion();
                        if (promotion == null || (productId = promotion.getProductId()) == null) {
                            productId = "";
                        }
                        map3.put("TPSA_biz_product_id", productId);
                        String str4 = ecomVideoBizInfo.ecomVideoProductIds;
                        if (str4 == null) {
                            str4 = "";
                        }
                        map3.put("TPSA_biz_shop_product_id", str4);
                    }
                }
                eCommerceComponent.getClass();
                HashMap map4 = new HashMap();
                if (aweme != null) {
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    map4.put("TPSA_pre_group_id", aid);
                    String authorUid = aweme.getAuthorUid();
                    if (authorUid == null) {
                        authorUid = "";
                    }
                    map4.put("TPSA_pre_group_user_id", authorUid);
                    String requestId = aweme.getRequestId();
                    if (requestId == null) {
                        requestId = "";
                    }
                    map4.put("TPSA_request_id", requestId);
                    AwemeRawAd awemeRawAd = CommonAdDataBaseUtils.getAwemeRawAd(aweme);
                    if (awemeRawAd != null && aweme.isAd() && !TextUtils.isEmpty(awemeRawAd.getCreativeIdStr())) {
                        map4.put("TPSA_cid", awemeRawAd.getCreativeIdStr());
                    }
                    String str5 = "0";
                    if (awemeRawAd == null || (string = Integer.valueOf(awemeRawAd.getAdType()).toString()) == null) {
                        string = "0";
                    }
                    map4.put("TPSA_ad_type", string);
                    HashMap map5 = new HashMap();
                    String aid2 = aweme.getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    map5.put("group_id", aid2);
                    String requestId2 = aweme.getRequestId();
                    if (requestId2 == null) {
                        requestId2 = "";
                    }
                    map5.put("request_id", requestId2);
                    String authorUid2 = aweme.getAuthorUid();
                    if (authorUid2 != null) {
                        str = authorUid2;
                    }
                    map5.put("author_id", str);
                    if (awemeRawAd != null) {
                        if (aweme.isAd() && !TextUtils.isEmpty(awemeRawAd.getCreativeIdStr())) {
                            map5.put("cid", awemeRawAd.getCreativeIdStr());
                        }
                        String string2 = Integer.valueOf(awemeRawAd.getAdType()).toString();
                        if (string2 != null) {
                            str5 = string2;
                        }
                    }
                    map5.put("ad_type", str5);
                    try {
                        map4.put("TPSA_video_guide_store", GsonProvider.CC.get().getGson().toJson(map5));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.eco41", "gsto1p", "java/lang/Exception", ProfileManager.VERSION);
                        map4.put("TPSA_video_guide_store", "{}");
                    }
                }
                ((HashMap) map).putAll(map4);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new HSImageView(((ImageDescView) aLambdaS832S0100000_1.l0).getContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new AObjectS141S0100000_1((PadCleanModeComponent) aLambdaS832S0100000_1.l0, 19);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final VideoFirstFrameComponent videoFirstFrameComponent = (VideoFirstFrameComponent) aLambdaS832S0100000_1.l0;
        return new FeedPlayListener() { // from class: X.0mMp
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayListener.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                MutableLiveData<C555640Ljz> mutableLiveData;
                Intrinsics.checkNotNullParameter(param, "param");
                VideoFirstFrameComponent videoFirstFrameComponent2 = videoFirstFrameComponent;
                videoFirstFrameComponent2.getClass();
                C843403Bd c843403Bd = C846603Cj.b;
                FragmentActivity nullableActivity = videoFirstFrameComponent2.getNullableActivity();
                c843403Bd.getClass();
                C846603Cj c846603CjLIZ = C843403Bd.LIZ(nullableActivity);
                if (c846603CjLIZ != null && (mutableLiveData = c846603CjLIZ.a) != null) {
                    mutableLiveData.setValue(new C555640Ljz(param.getId(), DetailRenderType.VIDEO_RESUME));
                }
                VideoFirstFrameComponent videoFirstFrameComponent3 = videoFirstFrameComponent;
                videoFirstFrameComponent3.a.feedPlayerContext().removeObserverForever((FeedPlayListener) videoFirstFrameComponent3.j.getValue());
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                MutableLiveData<C555640Ljz> mutableLiveData;
                Intrinsics.checkNotNullParameter(param, "param");
                VideoFirstFrameComponent videoFirstFrameComponent2 = videoFirstFrameComponent;
                videoFirstFrameComponent2.getClass();
                C843403Bd c843403Bd = C846603Cj.b;
                FragmentActivity nullableActivity = videoFirstFrameComponent2.getNullableActivity();
                c843403Bd.getClass();
                C846603Cj c846603CjLIZ = C843403Bd.LIZ(nullableActivity);
                if (c846603CjLIZ != null && (mutableLiveData = c846603CjLIZ.a) != null) {
                    mutableLiveData.setValue(new C555640Ljz(param.getId(), DetailRenderType.VIDEO_FIRST_FRAME));
                }
                VideoFirstFrameComponent videoFirstFrameComponent3 = videoFirstFrameComponent;
                videoFirstFrameComponent3.a.feedPlayerContext().removeObserverForever((FeedPlayListener) videoFirstFrameComponent3.j.getValue());
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam param, String str) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C10702040j) aLambdaS832S0100000_1.l0, R.id.xcv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final FeedDislikeFilterUnusedComponent feedDislikeFilterUnusedComponent = (FeedDislikeFilterUnusedComponent) aLambdaS832S0100000_1.l0;
        return new IAccountUserService.IAccountUserChangeListener() { // from class: X.03hG
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "clear_dislike_block_info";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                feedDislikeFilterUnusedComponent.getClass();
                CommonFeedServiceImpl.LJJJ().LJJIJIL();
                RecommendFeedFilterHelper.LIZ.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                feedDislikeFilterUnusedComponent.getClass();
                CommonFeedServiceImpl.LJJJ().LJJIJIL();
                RecommendFeedFilterHelper.LIZ.LIZIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final Story2HunterDetailPresenter story2HunterDetailPresenter = (Story2HunterDetailPresenter) aLambdaS832S0100000_1.l0;
        return new JsEventSubscriber() { // from class: X.03mf
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XDynamic xDynamic;
                String strAsString;
                String aid;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "storyLiveCardEnterDetail")) {
                    Story2HunterDetailPresenter story2HunterDetailPresenter2 = story2HunterDetailPresenter;
                    XReadableMap params = jsEvent.getParams();
                    String str = null;
                    if (params != null && (xDynamic = params.get("roomId")) != null && (strAsString = xDynamic.asString()) != null) {
                        Aweme aweme = story2HunterDetailPresenter.j;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(strAsString, aid)) {
                            SocialLog socialLog = SocialLog.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" onEnterHunterDetail ");
                            sb.append(strAsString);
                            socialLog.LIZLLL("Story2HunterDetailPtr", StringBuilderCache.release(sb));
                            str = strAsString;
                        }
                    }
                    story2HunterDetailPresenter2.n = str;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Float.valueOf(C06SV.LIZ((Context) aLambdaS832S0100000_1.l0, 2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((FeedAlienCardControlComponent) aLambdaS832S0100000_1.l0).a.feedDataContext().v3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Boolean.valueOf(((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).getActivityP() instanceof IMainActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final FollowComponent followComponent = (FollowComponent) aLambdaS832S0100000_1.l0;
        return new FeedPlayContextObserver() { // from class: X.0mNg
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.Q0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(param, "param");
                if (!C21621719cq.LJJIII(param.LJ())) {
                    return;
                }
                C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
                String eventType = followComponent.getEventType();
                IFeedViewHolder iFeedViewHolderLJ = param.LJ();
                if (iFeedViewHolderLJ != null) {
                    aweme = iFeedViewHolderLJ.getAweme();
                } else {
                    aweme = null;
                }
                c2397141Ilx.LJIILJJIL(aweme, eventType);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final RelatedRecommendComponent relatedRecommendComponent = (RelatedRecommendComponent) aLambdaS832S0100000_1.l0;
        return new InterfaceC20106713f4() { // from class: X.03Hu
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "RelatedRecommendComponent";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                if (((Boolean) DPPResumePlayInterceptAb.LIZ.getValue()).booleanValue() && DetailPagePanelProxy.LIZIZ(relatedRecommendComponent.LJJLIIJ())) {
                    return "12";
                }
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                if (DetailPagePanelProxy.LIZIZ(relatedRecommendComponent.LJJLIIJ())) {
                    return "32";
                }
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new FeedPauseModeModulesManager((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final FeedPauseModeModulesManager feedPauseModeModulesManager = (FeedPauseModeModulesManager) aLambdaS832S0100000_1.l0;
        return new InterfaceC918403bf() { // from class: com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeModulesManager$closeBtnListener$2$1
            @Override // X.InterfaceC918403bf
            public final void LIZ(InterfaceC904803Yt module) throws Resources.NotFoundException {
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(module, "module");
                C03XX c03xxLIZ = module.LIZ();
                if (c03xxLIZ != null) {
                    c03xxLIZ.LIZJ();
                }
                Activity activityP = feedPauseModeModulesManager.LIZ.getActivityP();
                String aid = null;
                if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
                    module.LJI();
                    C918103bc.LIZ(fragmentActivity, feedPauseModeModulesManager.LJ, module, true, "close_btn");
                    FeedPauseModeModulesManager feedPauseModeModulesManager2 = feedPauseModeModulesManager;
                    VideoItemParams videoItemParams = feedPauseModeModulesManager2.LIZLLL;
                    if (videoItemParams != null) {
                        C857320XdP c857320XdP = C857320XdP.LIZ;
                        String value = module.getName().getValue();
                        Aweme aweme = videoItemParams.getAweme();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        }
                        C918203bd c918203bd = new C918203bd(feedPauseModeModulesManager2, videoItemParams, module);
                        c857320XdP.getClass();
                        C857320XdP.LIZ(fragmentActivity, value, aid, c918203bd);
                        FeedPauseModeMobHelper.LIZJ(feedPauseModeModulesManager2.LIZ.getFeedParamP().getEventType(), videoItemParams.getAweme(), module.getName().getValue(), "close_btn", new ALambdaS526S0200000_1(module, videoItemParams, 28));
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return C03XT.LIZ(((FeedPauseModeModulesManager) aLambdaS832S0100000_1.l0).LIZ.getFragmentP());
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FeedPauseModeBottomAvoidPresenter) aLambdaS832S0100000_1.l0).a, R.id.b37);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FeedPauseModeBottomAvoidPresenter) aLambdaS832S0100000_1.l0).a, R.id.elb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return C03XT.LIZ(((FeedPauseModeBottomAvoidPresenter) aLambdaS832S0100000_1.l0).videoItemParams.fragment);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return C03XT.LIZ(((FeedPauseModeBottomBarAnimationPresenter) aLambdaS832S0100000_1.l0).videoItemParams.fragment);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return C03XT.LIZ(((FeedPauseModeIntroPresenter) aLambdaS832S0100000_1.l0).videoItemParams.fragment);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final FeedDanmakuPresenter feedDanmakuPresenter = (FeedDanmakuPresenter) aLambdaS832S0100000_1.l0;
        return new View.OnLayoutChangeListener() { // from class: X.03c3
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                if (i2 != i6) {
                    Object parent = view.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    int height = ((View) parent).getHeight() - i2;
                    ViewGroup.LayoutParams layoutParams = feedDanmakuPresenter.getView().getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        FeedDanmakuPresenter feedDanmakuPresenter2 = feedDanmakuPresenter;
                        if (height != marginLayoutParams.bottomMargin) {
                            marginLayoutParams.bottomMargin = height;
                            feedDanmakuPresenter2.getView().requestLayout();
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new C1068303zq((Context) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new ThreadSafeLinkedHashMap(((KeyValueSequenceFactory) aLambdaS832S0100000_1.l0).LIZLLL.getItemSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new ThreadSafeLinkedHashMap(((NoKeySequenceFactory) aLambdaS832S0100000_1.l0).LIZLLL.getItemSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new AObjectS141S0100000_1((PadAutoNextComponent) aLambdaS832S0100000_1.l0, 36);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final FRDetailOpenDialogComponent fRDetailOpenDialogComponent = (FRDetailOpenDialogComponent) aLambdaS832S0100000_1.l0;
        return new FeedPlayContextObserver() { // from class: X.0mRH
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            /* JADX WARN: Code restructure failed: missing block: B:52:0x0105, code lost:
            
                if (r5 != null) goto L61;
             */
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void j9(com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam r22) {
                /*
                    Method dump skipped, instructions count: 306
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1400480mRH.j9(com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam):void");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new AObjectS141S0100000_1((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0, 37);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS832S0100000_1.l0;
        return new InterfaceC20106713f4() { // from class: X.0mNf
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "FeedShareContinue";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Integer num;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                if ((interfaceC1659530tB6.getFragmentP() instanceof FeedShareFragment) && C10LK.LJII(Integer.valueOf(aweme.getAwemeType()))) {
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    String aid = aweme.getAid();
                    if (aid == null || (num = AnonymousClass1477.G.get(aid)) == null) {
                        return 0;
                    }
                    return num.intValue();
                }
                return -1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final FlashMobFeedPlayComponent flashMobFeedPlayComponent = (FlashMobFeedPlayComponent) aLambdaS832S0100000_1.l0;
        return new InterfaceC20106713f4() { // from class: X.03Hr
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                String simpleName = flashMobFeedPlayComponent.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                return simpleName;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                Boolean boolValueOf;
                C846703Ck c846703Ck = (C846703Ck) flashMobFeedPlayComponent.k.getValue();
                if (c846703Ck != null) {
                    boolValueOf = Boolean.valueOf(c846703Ck.a);
                } else {
                    boolValueOf = null;
                }
                if (!C098S.LIZIZ(boolValueOf)) {
                    return null;
                }
                return "flash_mob_full_sheet_show";
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                Boolean boolValueOf;
                C846703Ck c846703Ck = (C846703Ck) flashMobFeedPlayComponent.k.getValue();
                if (c846703Ck != null) {
                    boolValueOf = Boolean.valueOf(c846703Ck.a);
                } else {
                    boolValueOf = null;
                }
                if (!C098S.LIZIZ(boolValueOf)) {
                    return null;
                }
                return "flash_mob_full_sheet_show";
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new AObjectS141S0100000_1((MFHomeContainerComponent) aLambdaS832S0100000_1.l0, 43);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        EventBusWrapper.register((MALiveInnerPushComponent) aLambdaS832S0100000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new AObjectS141S0100000_1((MFErrorHandlerTriggerComponent) aLambdaS832S0100000_1.l0, 44);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new AObjectS141S0100000_1((MFPageReportComponent) aLambdaS832S0100000_1.l0, 45);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final HotSpotComponent hotSpotComponent = (HotSpotComponent) aLambdaS832S0100000_1.l0;
        return new InterfaceC20106713f4() { // from class: X.03I0
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "HotSpotComponent";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                if ((BulletHolderManager.LIZJ(aweme) && C414001cV.LIZIZ(aweme, str)) || C19PS.LIZ(hotSpotComponent.getFragment(), str)) {
                    return "12";
                }
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                if ((BulletHolderManager.LIZJ(aweme) && C414001cV.LIZIZ(aweme, str)) || C19PS.LIZ(hotSpotComponent.getFragment(), str)) {
                    return "12";
                }
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                if (((Number) HotSpotInnerArticleBugFixAb.LIZ.getValue()).intValue() != 1 || !(hotSpotComponent.getNullableActivity() instanceof HotSpotDetailActivity) || aweme == null || aweme.getAwemeType() != 114) {
                    return false;
                }
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(ScreenUtils.getScreenHeight((Context) aLambdaS832S0100000_1.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(UIUtils.getScreenHeight((Context) aLambdaS832S0100000_1.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke("tools plugin detach failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final View view = (View) aLambdaS832S0100000_1.l0;
        return new Object(view) { // from class: X.03DP
            public final View LIZ;

            {
                Intrinsics.checkNotNullParameter(view, "itemView");
                this.LIZ = view;
                QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "PressStatusHandler_<init>_mainHandler");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final C114K c114k = (C114K) aLambdaS832S0100000_1.l0;
        return new ByteXGenericLifecycleObserver() { // from class: X.03a0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                EventBusWrapper.unregister(c114k);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS832S0100000_1.l0);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new AObjectS141S0100000_1((LACompilationScrollPresenter) aLambdaS832S0100000_1.l0, 54);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new AObjectS141S0100000_1((LACommonCoverPresenter) aLambdaS832S0100000_1.l0, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final Context context = (Context) aLambdaS832S0100000_1.l0;
        FrameLayout frameLayout = new FrameLayout(context) { // from class: X.03vo
            public View a;
            public int b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = R.layout.__res_0x7f0d223e;
                this.a = LayoutInflater.from(getContext()).inflate(this.b, this);
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sol.v.SoloKtvRecordView", "com_ss_android_ugc_aweme_live_soloktv_view_SoloKtvRecordView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        frameLayout.setVisibility(8);
        return frameLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final SmartCDNComponent smartCDNComponent = (SmartCDNComponent) aLambdaS832S0100000_1.l0;
        return new FeedPlayContextObserver() { // from class: X.0mOR
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.T0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(param, "param");
                SmartCDNRankMLModel smartCDNRankMLModelLIZ = SmartCDNRankExperiment.LIZ();
                if (smartCDNRankMLModelLIZ != null && smartCDNRankMLModelLIZ.getEnabled()) {
                    Object obj = param.LIZ().get("cur_aweme");
                    if (obj instanceof Aweme) {
                        aweme = (Aweme) obj;
                    } else {
                        aweme = null;
                    }
                    Task.call(new ACallableS68S0300000_40(aweme, param, smartCDNComponent, 3), MobClickHelper.getExecutorService());
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return BitmapFactory.decodeResource(((Context) aLambdaS832S0100000_1.l0).getResources(), R.drawable.__res_0x7f084c0e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (Long) ((Pair) aLambdaS832S0100000_1.l0).getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (Long) ((Pair) aLambdaS832S0100000_1.l0).getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke("");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(DeviceUtils.getNavigationBarHeight((Context) aLambdaS832S0100000_1.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1068800doJ.LIZJ((C03B7) aLambdaS832S0100000_1.l0, "page_name", "ai_chat_original_page", "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1068800doJ.LIZJ((C03B7) aLambdaS832S0100000_1.l0, "page_name", "ai_chat_original_page", "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (OrderCommonDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((OrderCommonRefreshSloganView) aLambdaS832S0100000_1.l0, R.id.vud);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (AiRSViewModel) C09CR.LIZ(((RSPresenter) aLambdaS832S0100000_1.l0).a, AiRSViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((OrderCommonRefreshSloganView) aLambdaS832S0100000_1.l0, R.id.vue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VisualMaskPresenter) aLambdaS832S0100000_1.l0).getView(), R.id.p25);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewGroup.LayoutParams layoutParams = ((EditAtSearchLayout) aLambdaS832S0100000_1.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return (ViewGroup.MarginLayoutParams) layoutParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((StoryListFloatSectionTitleView) aLambdaS832S0100000_1.l0, R.id._1_p_res_0x7f0ab7fe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function2) aLambdaS832S0100000_1.l0).invoke(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function0) aLambdaS832S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((BaseComponent) aLambdaS832S0100000_1.l0).getClass().getSimpleName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Float.valueOf(com.ss.android.ugc.tools.utils.UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 100.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((LottieActionButton) aLambdaS832S0100000_1.l0, R.id._05_res_0x7f0a0490);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new ActivateUIHandler((ActivateBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new ActivateExtendUIHandler((ActivateExtendBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new ActivateExtendUICreator((ActivateExtendBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new CoinAnimationRemindUIHandler((CoinAnimationBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new CoinAnimationRemindUICreator((CoinAnimationBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function0) aLambdaS832S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final CommonCapsuleBusinessOwner commonCapsuleBusinessOwner = (CommonCapsuleBusinessOwner) aLambdaS832S0100000_1.l0;
        return new C04CL(commonCapsuleBusinessOwner) { // from class: X.03tX
            public final CommonCapsuleBusinessOwner LIZ;

            @Override // X.C04CL
            public final void LIZJ(float f, View view, View view2) {
            }

            @Override // X.C04CL
            public final void LIZLLL(int i, View view, View view2, View view3) {
            }

            @Override // X.C04CL
            public final boolean interceptCloseClick(View view) {
                return false;
            }

            @Override // X.C04CL
            public final boolean interceptPendantClick(View view) {
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(commonCapsuleBusinessOwner, "owner");
                this.LIZ = commonCapsuleBusinessOwner;
            }

            @Override // X.C04CL
            public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(pendantState, "pendantState");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHideBusiness reason:");
                sb.append(reason);
                sb.append(" preCenterUI:");
                sb.append(view2);
                campaignLogger.i("CommonCapsuleUIHandler", StringBuilderCache.release(sb));
                if (reason.LIZ == 1) {
                    UIUtils.setViewVisibility(view2, 8);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00d1  */
            @Override // X.C04CL
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r20, android.view.View r21, android.view.View r22, X.C1030803tn r23, X.C1034103uK r24) {
                /*
                    Method dump skipped, instructions count: 220
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1029203tX.LIZ(android.view.View, android.view.View, android.view.View, X.03tn, X.03uK):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        CommonPendantUIBusinessOwner commonPendantUIBusinessOwner = (CommonPendantUIBusinessOwner) aLambdaS832S0100000_1.l0;
        commonPendantUIBusinessOwner.getClass();
        C1028103tM.LIZIZ(commonPendantUIBusinessOwner);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final CommonPendantUIBusinessOwner commonPendantUIBusinessOwner = (CommonPendantUIBusinessOwner) aLambdaS832S0100000_1.l0;
        return new AbsCommonExtendUICreator(commonPendantUIBusinessOwner) { // from class: X.03sP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(commonPendantUIBusinessOwner);
                Intrinsics.checkNotNullParameter(commonPendantUIBusinessOwner, "owner");
            }

            @Override // com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator, X.InterfaceC1034303uM
            public final View LJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06e3, null, false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new CommonPendantUIHandler((CommonPendantUIBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        LifecycleSDK.registerAppLifecycleCallback((BusinessStateHandler) aLambdaS832S0100000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new CrowdFirstCycleExperienceUICreator((CrowdFirstCycleExperienceOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new CrowdFirstCycleExperienceUIHandler((CrowdFirstCycleExperienceOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new CrowdIncentiveLotteryUICreator((CrowdIncentiveLotteryBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new CrowdIncentiveLotteryUIHandler((CrowdIncentiveLotteryBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new FirstCycleVideoExperienceUICreator((FirstCycleVideoExperienceBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new FirstCycleVideoExperienceUIHandler((FirstCycleVideoExperienceBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new FirstCycleVideoExperienceAnimatorHandler(((FirstCycleVideoExperienceUIHandler) aLambdaS832S0100000_1.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final FirstCycleCoinBusinessOwner firstCycleCoinBusinessOwner = (FirstCycleCoinBusinessOwner) aLambdaS832S0100000_1.l0;
        return new InterfaceC1034303uM(firstCycleCoinBusinessOwner) { // from class: X.03sh
            @Override // X.InterfaceC1034303uM
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC1034303uM
            public final View LJFF(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // X.InterfaceC1034303uM
            public final View LJI(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LJII() {
                return true;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean showCloseBtn() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(firstCycleCoinBusinessOwner, "owner");
            }

            @Override // X.InterfaceC1034303uM
            public final View LJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06ea, null, false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new FirstCycleCoinUIHandler((FirstCycleCoinBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final FirstCycleCoinExtendBusinessOwner firstCycleCoinExtendBusinessOwner = (FirstCycleCoinExtendBusinessOwner) aLambdaS832S0100000_1.l0;
        return new AbsCommonExtendUIHandler(firstCycleCoinExtendBusinessOwner) { // from class: X.03sd
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(firstCycleCoinExtendBusinessOwner);
                Intrinsics.checkNotNullParameter(firstCycleCoinExtendBusinessOwner, "owner");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final FirstCycleCoinExtendBusinessOwner firstCycleCoinExtendBusinessOwner = (FirstCycleCoinExtendBusinessOwner) aLambdaS832S0100000_1.l0;
        return new AbsCommonExtendUICreator(firstCycleCoinExtendBusinessOwner) { // from class: X.03se
            public final FirstCycleCoinExtendBusinessOwner LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(firstCycleCoinExtendBusinessOwner);
                Intrinsics.checkNotNullParameter(firstCycleCoinExtendBusinessOwner, "owner");
                this.LIZIZ = firstCycleCoinExtendBusinessOwner;
            }

            @Override // com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator
            public final void LJIIIIZZ(View view) {
                FirstCycleCoinBusinessOwner firstCycleCoinBusinessOwner;
                CoinPendantConf coinPendantConf = this.LIZIZ.LIZJ;
                super.LJIIIIZZ(view);
                if (coinPendantConf != null && coinPendantConf.getBottomArea() != null) {
                    Object objFindOwnerByPriority = C04CE.LIZIZ.findOwnerByPriority(93000);
                    if ((objFindOwnerByPriority instanceof FirstCycleCoinBusinessOwner) && (firstCycleCoinBusinessOwner = (FirstCycleCoinBusinessOwner) objFindOwnerByPriority) != null) {
                        FirstCycleCoinUIHandler firstCycleCoinUIHandler = (FirstCycleCoinUIHandler) firstCycleCoinBusinessOwner.LIZ.getValue();
                        firstCycleCoinUIHandler.LIZIZ = null;
                        FirstCycleCoinBusinessOwner firstCycleCoinBusinessOwner2 = firstCycleCoinUIHandler.LIZ;
                        firstCycleCoinBusinessOwner2.getClass();
                        C1028103tM.LIZIZ(firstCycleCoinBusinessOwner2);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final GuideCapsuleBusinessOwner guideCapsuleBusinessOwner = (GuideCapsuleBusinessOwner) aLambdaS832S0100000_1.l0;
        return new InterfaceC1034303uM(guideCapsuleBusinessOwner) { // from class: X.03sk
            @Override // X.InterfaceC1034303uM
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC1034303uM
            public final View LJFF(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // X.InterfaceC1034303uM
            public final View LJI(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LJII() {
                return true;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean showCloseBtn() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(guideCapsuleBusinessOwner, "owner");
            }

            @Override // X.InterfaceC1034303uM
            public final View LJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06ec, null, false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new GuideCapsuleUIHandler((GuideCapsuleBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final GuideRemindOnlyExtendOwner guideRemindOnlyExtendOwner = (GuideRemindOnlyExtendOwner) aLambdaS832S0100000_1.l0;
        return new AbsCommonExtendUIHandler(guideRemindOnlyExtendOwner) { // from class: X.03sV
            public final GuideRemindOnlyExtendOwner LJII;

            @Override // com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler
            public final void LJI() {
                C1107940epR.LIZIZ.notifyShowGuideConf(this.LJII.LIZJ);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(guideRemindOnlyExtendOwner);
                Intrinsics.checkNotNullParameter(guideRemindOnlyExtendOwner, "owner");
                this.LJII = guideRemindOnlyExtendOwner;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final GuideRemindOnlyExtendOwner guideRemindOnlyExtendOwner = (GuideRemindOnlyExtendOwner) aLambdaS832S0100000_1.l0;
        return new AbsCommonExtendUICreator(guideRemindOnlyExtendOwner) { // from class: X.03sa
            public final GuideRemindOnlyExtendOwner LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(guideRemindOnlyExtendOwner);
                Intrinsics.checkNotNullParameter(guideRemindOnlyExtendOwner, "owner");
                this.LIZIZ = guideRemindOnlyExtendOwner;
            }

            @Override // com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator
            public final void LJIIIIZZ(View view) {
                GuideCapsuleBusinessOwner guideCapsuleBusinessOwner;
                CoinPendantConf coinPendantConf = this.LIZIZ.LIZJ;
                super.LJIIIIZZ(view);
                String guideType = null;
                if (coinPendantConf != null) {
                    guideType = coinPendantConf.getGuideType();
                }
                if (Intrinsics.areEqual(guideType, "f_plan_watch_video_first_count_reward") && coinPendantConf.getBottomArea() != null) {
                    Object objFindOwnerByPriority = C04CE.LIZIZ.findOwnerByPriority(175000);
                    if ((objFindOwnerByPriority instanceof GuideCapsuleBusinessOwner) && (guideCapsuleBusinessOwner = (GuideCapsuleBusinessOwner) objFindOwnerByPriority) != null) {
                        ((GuideCapsuleUIHandler) guideCapsuleBusinessOwner.LIZ.getValue()).LJ();
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new LargeAmountOpenUICreator((LargeAmountOpenBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new LargeAmountOpenUIHandler((LargeAmountOpenBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new LargeAmountOpenNormalUICreator((LargeAmountOpenNormalBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new LargeAmountOpenNormalUIHandler((LargeAmountOpenNormalBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new NetAnimationRemindUIHandler((NetAnimationBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new NetAnimationRemindUICreator((NetAnimationBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function0) aLambdaS832S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function0) aLambdaS832S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        UIUtils.setViewVisibility((LottieAnimationView) aLambdaS832S0100000_1.l0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function0) aLambdaS832S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new NewPendantStyleUICreator((NewPendantUIBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new NewPendantStyleUIHandler((NewPendantUIBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new NewUserLandingBubbleUICreator((NewUserLandingBubbleBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new NewUserLandingBubbleUIHandler((NewUserLandingBubbleBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new NodeAnimationRemindUIHandler((NodeAnimationRemindBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new NodeAnimationRemindUICreator((NodeAnimationRemindBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ECBubbleLayout) aLambdaS832S0100000_1.l0, R.id.zwe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function0) aLambdaS832S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new OldUserBackUIHandler((OldUserBackBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new OldUserBackUICreator((OldUserBackBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function0) aLambdaS832S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function0) aLambdaS832S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new LoginGuideUIHandler((LoginGuideBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new OnlyExtendUIHandler((OnlyExtendBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ECBubbleLayout) aLambdaS832S0100000_1.l0, R.id.zwd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new OnlyExtendUICreator((OnlyExtendBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new PendantSatisfactionCollectUICreator((PendantSatisfactionCollectBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new PendantSatisfactionCollectUIHandler((PendantSatisfactionCollectBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new PictureCenterUIHandler((PictureCenterBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new PictureCenterUICreator((PictureCenterBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new UnLoginCountDownUICreator((UnLoginCountDownBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new UnLoginCountDownUIHandler((UnLoginCountDownBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new UnLoginCountDownAnimationHandler(((UnLoginCountDownUIHandler) aLambdaS832S0100000_1.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final UpwardExtendBusinessOwner upwardExtendBusinessOwner = (UpwardExtendBusinessOwner) aLambdaS832S0100000_1.l0;
        return new AbsCommonExtendUIHandler(upwardExtendBusinessOwner) { // from class: X.03sX
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(upwardExtendBusinessOwner);
                Intrinsics.checkNotNullParameter(upwardExtendBusinessOwner, "owner");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final UpwardExtendBusinessOwner upwardExtendBusinessOwner = (UpwardExtendBusinessOwner) aLambdaS832S0100000_1.l0;
        return new AbsCommonExtendUICreator(upwardExtendBusinessOwner) { // from class: X.03sY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(upwardExtendBusinessOwner);
                Intrinsics.checkNotNullParameter(upwardExtendBusinessOwner, "owner");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (RedDotView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ECBubbleLayout) aLambdaS832S0100000_1.l0, R.id.zwf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final UpwardStrokeBusinessOwner upwardStrokeBusinessOwner = (UpwardStrokeBusinessOwner) aLambdaS832S0100000_1.l0;
        return new InterfaceC1034303uM(upwardStrokeBusinessOwner) { // from class: X.03tC
            @Override // X.InterfaceC1034303uM
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC1034303uM
            public final View LJFF(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // X.InterfaceC1034303uM
            public final View LJI(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean LJII() {
                return true;
            }

            @Override // X.InterfaceC1034303uM
            public final boolean showCloseBtn() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(upwardStrokeBusinessOwner, "owner");
            }

            @Override // X.InterfaceC1034303uM
            public final View LJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06f6, null, false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new UpwardStrokeUIHandler((UpwardStrokeBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new WatchVideoExperienceUICreator((WatchVideoExperienceBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new WatchVideoExperienceUIHandler((WatchVideoExperienceBusinessOwner) aLambdaS832S0100000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new WatchExperienceAnimationHandler(((WatchVideoExperienceUIHandler) aLambdaS832S0100000_1.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((CoinPendantView) aLambdaS832S0100000_1.l0).LJJIIJZLJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Function1 function1 = (Function1) aLambdaS832S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View expandContainer = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandContainer();
        if (expandContainer != null) {
            expandContainer.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        LinearLayout pendantBusinessContainer$coin_release = ((CoinPendantView) aLambdaS832S0100000_1.l0).getPendantBusinessContainer$coin_release();
        if (pendantBusinessContainer$coin_release != null) {
            pendantBusinessContainer$coin_release.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View expandContainer = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandContainer();
        if (expandContainer != null) {
            expandContainer.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        LinearLayout pendantBusinessContainer$coin_release = ((CoinPendantView) aLambdaS832S0100000_1.l0).getPendantBusinessContainer$coin_release();
        if (pendantBusinessContainer$coin_release != null) {
            pendantBusinessContainer$coin_release.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Function1 function1 = (Function1) aLambdaS832S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((VisitorModeComponent) aLambdaS832S0100000_1.l0).a.feedDataContext().v3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Function1 function1 = (Function1) aLambdaS832S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Function1 function1 = (Function1) aLambdaS832S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new C044B(((SwipeBackHelper) aLambdaS832S0100000_1.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final MaterialSelectionItemMovedCallback materialSelectionItemMovedCallback = (MaterialSelectionItemMovedCallback) aLambdaS832S0100000_1.l0;
        return new ItemTouchHelper.Callback() { // from class: X.14Jc
            public boolean LIZJ;
            public int LIZLLL = -1;
            public int LJ = -1;

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder p0, int i) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(holder, "holder");
                return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
                if (i != 0 && viewHolder != null) {
                    materialSelectionItemMovedCallback.LIZIZ.onNext(new AbstractC1758160vkB(viewHolder.getAdapterPosition()) { // from class: X.0vk9
                        public final int LIZ;

                        public final Object[] LIZ() {
                            return new Object[]{Integer.valueOf(this.LIZ)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C1758140vk9) {
                                return CheckNpe.checkEqual(((C1758140vk9) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("SelectionItemTouchEvent$ItemDrag:%s", LIZ());
                        }

                        {
                            this.LIZ = i;
                        }
                    });
                }
                super.onSelectedChanged(viewHolder, i);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                int i;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                int i2 = this.LIZLLL;
                if (i2 != -1 && (i = this.LJ) != -1) {
                    if (i2 != i) {
                        materialSelectionItemMovedCallback.LIZIZ.onNext(new C1758170vkC(i2, i));
                    }
                    this.LIZLLL = -1;
                    this.LJ = -1;
                }
                super.clearView(recyclerView, viewHolder);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder from, RecyclerView.ViewHolder to) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                int adapterPosition = from.getAdapterPosition();
                int adapterPosition2 = to.getAdapterPosition();
                if (this.LIZLLL == -1) {
                    this.LIZLLL = adapterPosition;
                    this.LJ = adapterPosition2;
                } else if (adapterPosition == this.LJ) {
                    this.LJ = adapterPosition2;
                }
                materialSelectionItemMovedCallback.LIZIZ.onNext(new C1758150vkA(adapterPosition, adapterPosition2));
                return true;
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0078, code lost:
            
                if (r19 == false) goto L16;
             */
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChildDraw(android.graphics.Canvas r13, androidx.recyclerview.widget.RecyclerView r14, androidx.recyclerview.widget.RecyclerView.ViewHolder r15, float r16, float r17, int r18, boolean r19) {
                /*
                    r12 = this;
                    r6 = r17
                    java.lang.String r0 = "c"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "recyclerView"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r0 = "viewHolder"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    android.view.View r8 = r15.itemView
                    java.lang.String r0 = "itemView"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
                    int r0 = r8.getHeight()
                    double r0 = (double) r0
                    r2 = 4598175219545276416(0x3fd0000000000000, double:0.25)
                    double r0 = r0 * r2
                    r7 = 2
                    double r2 = (double) r7
                    double r0 = r0 / r2
                    android.view.View r2 = r15.itemView
                    int r2 = r2.getTop()
                    double r2 = (double) r2
                    double r2 = r2 - r0
                    double r4 = (double) r6
                    double r2 = r2 + r4
                    android.view.View r4 = r15.itemView
                    int r4 = r4.getHeight()
                    float r5 = (float) r4
                    r4 = 1067450368(0x3fa00000, float:1.25)
                    float r5 = r5 * r4
                    double r4 = (double) r5
                    double r4 = r4 + r2
                    r10 = 0
                    int r9 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                    if (r9 >= 0) goto L97
                    android.view.View r2 = r15.itemView
                    int r2 = r2.getTop()
                    double r2 = (double) r2
                    double r2 = r2 - r0
                    float r0 = (float) r2
                    float r6 = -r0
                L49:
                    com.bytedance.creativex.mediaimport.view.internal.selector.MaterialSelectionItemMovedCallback r0 = r2
                    boolean r0 = r0.LIZ
                    r2 = r18
                    r3 = r16
                    if (r0 == 0) goto Lb8
                    r1 = 8
                    if (r2 != r7) goto L76
                    if (r19 == 0) goto L7a
                    boolean r0 = r12.LIZJ
                    if (r0 != 0) goto Lae
                    r0 = 1
                    r12.LIZJ = r0
                    long r2 = r12.getAnimationDuration(r14, r1, r3, r6)
                    com.bytedance.creativex.mediaimport.view.internal.selector.MaterialSelectionItemMovedCallback r0 = r2
                    kotlin.jvm.functions.Function2<androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Long, android.view.ViewPropertyAnimator> r1 = r0.LIZJ
                    java.lang.Long r0 = java.lang.Long.valueOf(r2)
                    java.lang.Object r0 = r1.invoke(r15, r0)
                    android.view.ViewPropertyAnimator r0 = (android.view.ViewPropertyAnimator) r0
                    r0.start()
                L75:
                    return
                L76:
                    if (r2 != r7) goto Lae
                    if (r19 != 0) goto Lae
                L7a:
                    boolean r0 = r12.LIZJ
                    if (r0 == 0) goto L75
                    r0 = 0
                    r12.LIZJ = r0
                    long r2 = r12.getAnimationDuration(r14, r1, r3, r6)
                    com.bytedance.creativex.mediaimport.view.internal.selector.MaterialSelectionItemMovedCallback r0 = r2
                    kotlin.jvm.functions.Function2<androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Long, android.view.ViewPropertyAnimator> r1 = r0.LIZLLL
                    java.lang.Long r0 = java.lang.Long.valueOf(r2)
                    java.lang.Object r0 = r1.invoke(r15, r0)
                    android.view.ViewPropertyAnimator r0 = (android.view.ViewPropertyAnimator) r0
                    r0.start()
                    return
                L97:
                    int r2 = r14.getHeight()
                    double r2 = (double) r2
                    int r9 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                    if (r9 <= 0) goto L49
                    int r2 = r14.getBottom()
                    double r4 = (double) r2
                    int r2 = r8.getBottom()
                    double r2 = (double) r2
                    double r2 = r2 + r0
                    double r4 = r4 - r2
                    float r6 = (float) r4
                    goto L49
                Lae:
                    r16 = r3
                    r17 = r6
                    r18 = r2
                    super.onChildDraw(r13, r14, r15, r16, r17, r18, r19)
                    return
                Lb8:
                    r16 = r3
                    r17 = r6
                    r18 = r2
                    super.onChildDraw(r13, r14, r15, r16, r17, r18, r19)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20286114Jc.onChildDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, float, float, int, boolean):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoViewPagerView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(1, "DitoOnPageScrollStateChanged");
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoViewPagerView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(1, "DitoOnPageScrolled");
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoViewPagerView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(1, "DitoOnPageSelected");
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoViewPagerView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(1, "DitoSetCurrentItem");
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((DitoViewPagerView) aLambdaS832S0100000_1.l0).getDataCenter().LJJJJZ(0, "DitoViewPagerReady");
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS832S0100000_1.l0;
        return new InterfaceC20106713f4() { // from class: X.03IA
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "danmaku_play_offset";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Activity activityP;
                Intent intent;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                if (Intrinsics.areEqual(str, "message") && Intrinsics.areEqual(enterMethod, "textureAvailable") && (activityP = interfaceC1659530tB6.getActivityP()) != null && (intent = activityP.getIntent()) != null && !TextUtils.isEmpty(intent.getStringExtra("danmaku_id"))) {
                    long longExtra = intent.getLongExtra("danmaku_offset", 0L);
                    if (!TextUtils.isEmpty(intent.getStringExtra("parent_danmaku_id"))) {
                        longExtra = intent.getLongExtra("parent_danmaku_offset", 0L);
                    }
                    return (int) longExtra;
                }
                return -1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Function1 function1 = (Function1) aLambdaS832S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reissue btm_page_show showId=");
        sb.append((String) ((Map.Entry) aLambdaS832S0100000_1.l0).getKey());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save pageInfo：");
        sb.append((JSONObject) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(ViewConfiguration.get(((TouchWatcherRelativeLayout) aLambdaS832S0100000_1.l0).getContext()).getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity fragmentActivityLJJLIIJ = ((FeedPreviewObserveComponent) aLambdaS832S0100000_1.l0).LJJLIIJ();
        if (fragmentActivityLJJLIIJ != null) {
            return C03VR.LIZ(fragmentActivityLJJLIIJ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity fragmentActivityLJJLIIJ = ((C2PinchEntranceComponent) aLambdaS832S0100000_1.l0).LJJLIIJ();
        if (fragmentActivityLJJLIIJ != null) {
            return C03VR.LIZ(fragmentActivityLJJLIIJ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity nullableActivity = ((C2PreviewEntrancePerformanceMonitorComponent) aLambdaS832S0100000_1.l0).getNullableActivity();
        if (nullableActivity != null) {
            return C03VR.LIZ(nullableActivity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity nullableActivity = ((C2PreviewEntrancePlayerControllerComponent) aLambdaS832S0100000_1.l0).getNullableActivity();
        if (nullableActivity != null) {
            return C03VR.LIZ(nullableActivity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        String str = ((C855560XaZ) aLambdaS832S0100000_1.l0).LJ;
        if (str != null && str.length() != 0) {
            C855560XaZ c855560XaZ = (C855560XaZ) aLambdaS832S0100000_1.l0;
            c855560XaZ.LIZ(c855560XaZ.LJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity activity = ((MFC2BottomTabEntranceComponent) aLambdaS832S0100000_1.l0).getActivity();
        if (activity != null) {
            return C03VR.LIZ(activity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSkipSequence: ");
        sb.append((JSONObject) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity activity;
        Fragment fragment = ((ECVideoViewHolder) aLambdaS832S0100000_1.l0).LIZJ;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            return C538901we.LIZ(activity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f060040));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f060198));
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f060198));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f0609b0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new Pair(Float.valueOf(0.0f), Float.valueOf(UIUtils.getScreenHeight(((NearbyC2Fragment) aLambdaS832S0100000_1.l0).getContext()) * 0.6637931f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) (UIUtils.getScreenWidth(((NearbyC2Fragment) aLambdaS832S0100000_1.l0).getContext()) * 0.6933333f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        VerticalViewPager verticalViewPagerLJFF = ((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).feedViewPagerContext().LJFF();
        if (!(verticalViewPagerLJFF instanceof VerticalViewPager)) {
            return null;
        }
        return verticalViewPagerLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        VerticalViewPager verticalViewPagerLJFF = ((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).feedViewPagerContext().LJFF();
        if (!(verticalViewPagerLJFF instanceof VerticalViewPager)) {
            return null;
        }
        return verticalViewPagerLJFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return (Boolean) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d2f72, (ViewGroup) aLambdaS832S0100000_1.l0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d2f5e, (ViewGroup) aLambdaS832S0100000_1.l0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d2f6b, (ViewGroup) aLambdaS832S0100000_1.l0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d2f73, (ViewGroup) aLambdaS832S0100000_1.l0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view = ((SearchGridRelatedWordsCard) aLambdaS832S0100000_1.l0).getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jkw);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        TextView textView = new TextView((Context) aLambdaS832S0100000_1.l0);
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-1, -2));
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((View) aLambdaS832S0100000_1.l0).getContext().getResources(), R.color.__res_0x7f060198));
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        String string;
        Bundle arguments = ((F2FFragmentV2) aLambdaS832S0100000_1.l0).getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        F2FFragmentV2 f2FFragmentV2 = (F2FFragmentV2) aLambdaS832S0100000_1.l0;
        return new C988403mx(f2FFragmentV2, (String) f2FFragmentV2.k.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view = ((F2FFragmentV2) aLambdaS832S0100000_1.l0).getView();
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view = ((F2FFragmentV2) aLambdaS832S0100000_1.l0).getView();
        if (view != null) {
            return (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xbs);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view = ((F2FFragmentV2) aLambdaS832S0100000_1.l0).getView();
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xg4);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view = ((F2FFragmentV2) aLambdaS832S0100000_1.l0).getView();
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uwp);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS832S0100000_1.l0), R.layout.__res_0x7f0d1f70, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFFamiliarEnterComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFFamiliarTabAbilityComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFFamiliarTabClickComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFFamiliarTabLandingComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        InterfaceC1658930tA8 interfaceC1658930tA8;
        ActivityResultCaller activityResultCaller = (Fragment) aLambdaS832S0100000_1.l0;
        if ((activityResultCaller instanceof InterfaceC1658930tA8) && (interfaceC1658930tA8 = (InterfaceC1658930tA8) activityResultCaller) != null) {
            interfaceC1658930tA8.rw0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (C972803kR) new ViewModelProvider((FamiliarFragment) aLambdaS832S0100000_1.l0).get(C972803kR.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C8400039v.LIZJ(((CreationEffectFeedCardComponent) aLambdaS832S0100000_1.l0).b.getFeedParamP(), BusinessIdModel.CREATION_EFFECT.getBusinessId());
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C8400039v.LIZJ(((CreationChallengeFeedCardComponent) aLambdaS832S0100000_1.l0).b.getFeedParamP(), BusinessIdModel.CREATION_CHALLENGE.getBusinessId());
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C8400039v.LIZJ(((GeneralPostFeedCardComponent) aLambdaS832S0100000_1.l0).b.getFeedParamP(), ((GeneralPostFeedCardComponent) aLambdaS832S0100000_1.l0).c.getBusinessId());
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C8400039v.LIZJ(((CreationMusicFeedCardComponent) aLambdaS832S0100000_1.l0).b.getFeedParamP(), BusinessIdModel.CREATION_MUSIC.getBusinessId());
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C8400039v.LIZJ(((CreationPastMemoryFeedCardComponent) aLambdaS832S0100000_1.l0).b.getFeedParamP(), BusinessIdModel.CREATION_PAST_MEMORY.getBusinessId());
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C8400039v.LIZJ(((CreationTemplateFeedCardComponent) aLambdaS832S0100000_1.l0).b.getFeedParamP(), BusinessIdModel.CREATION_TEMPLATE.getBusinessId());
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(((AlienCardTemplateComponent) aLambdaS832S0100000_1.l0).getFragment(), null, true);
        if (viewModelProviderLIZ == null) {
            return null;
        }
        return (QPlayVM) viewModelProviderLIZ.get(QPlayVM.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity nullableActivity = ((FeedSyncFrameOptComponent) aLambdaS832S0100000_1.l0).getNullableActivity();
        if (nullableActivity != null) {
            return C03VR.LIZ(nullableActivity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity activity = ((MFPreviewObserveComponent) aLambdaS832S0100000_1.l0).getActivity();
        if (activity != null) {
            return C03VR.LIZ(activity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity nullableActivity = ((DetailPagePauseFeedComponent) aLambdaS832S0100000_1.l0).getNullableActivity();
        if (nullableActivity != null) {
            return C03VR.LIZ(nullableActivity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Bundle extras;
        Intent intent = ((LayerMaskGuideToHomepageComponent) aLambdaS832S0100000_1.l0).LJJLIIJ().getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            return extras.getString("id", "");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new ViewOnTouchListenerC1079020e4n(((PinchEntranceGuideComponent) aLambdaS832S0100000_1.l0).LJJLIIJ(), new PinchEntranceGuideComponent$mGuide$2$1((PinchEntranceGuideComponent) aLambdaS832S0100000_1.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("no crop");
        sb.append(((Aweme) aLambdaS832S0100000_1.l0).getAid());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (CityCardVideoMaskHelper.VideoMaskStatus) ViewModelProviders.of(((CityCardVideoMaskHelper) aLambdaS832S0100000_1.l0).LIZIZ).get(CityCardVideoMaskHelper.VideoMaskStatus.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Fragment fragmentP = ((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).getFragmentP();
        if (fragmentP != null && fragmentP.getActivity() != null) {
            return (QPlayVM) ViewModelProviders.of(fragmentP).get(QPlayVM.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity nullableActivity = ((FeedPauseModeComponent) aLambdaS832S0100000_1.l0).getNullableActivity();
        if (nullableActivity != null) {
            return C03VR.LIZ(nullableActivity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1025120cfr c1025120cfr;
        FeedPauseModeBottomAvoidPresenter feedPauseModeBottomAvoidPresenter = (FeedPauseModeBottomAvoidPresenter) aLambdaS832S0100000_1.l0;
        VideoItemParams videoItemParams = feedPauseModeBottomAvoidPresenter.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return (FeedItemFragmentVM) feedPauseModeBottomAvoidPresenter.getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1025120cfr c1025120cfr;
        FeedPauseModeBottomBarAnimationPresenter feedPauseModeBottomBarAnimationPresenter = (FeedPauseModeBottomBarAnimationPresenter) aLambdaS832S0100000_1.l0;
        VideoItemParams videoItemParams = feedPauseModeBottomBarAnimationPresenter.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return (FeedItemFragmentVM) feedPauseModeBottomBarAnimationPresenter.getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1025120cfr c1025120cfr;
        FeedPauseModeIntroPresenter feedPauseModeIntroPresenter = (FeedPauseModeIntroPresenter) aLambdaS832S0100000_1.l0;
        VideoItemParams videoItemParams = feedPauseModeIntroPresenter.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return (FeedItemFragmentVM) feedPauseModeIntroPresenter.getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Fragment fragmentP = ((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).getFragmentP();
        if (fragmentP != null) {
            return (C949103gc) ViewModelProviders.of(fragmentP).get(Reflection.getOrCreateKotlinClass(C949103gc.class));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(UIUtils.getStatusBarHeight(((FeedDanmakuPresenter) aLambdaS832S0100000_1.l0).getQContext().context()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        QUIModule qUIModuleJ0 = iDanmakuServiceLIZ.j0(((FeedDanmakuActivityLayerModule) aLambdaS832S0100000_1.l0).a);
        if (qUIModuleJ0 != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(qUIModuleJ0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((LayerMaskNestedScrollView) aLambdaS832S0100000_1.l0, R.id.vvs);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RecyclerView) {
            return (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1025120cfr c1025120cfr;
        FeedAISearchEntrancePresenter feedAISearchEntrancePresenter = (FeedAISearchEntrancePresenter) aLambdaS832S0100000_1.l0;
        VideoItemParams videoItemParams = feedAISearchEntrancePresenter.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return (FeedItemFragmentVM) feedAISearchEntrancePresenter.getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Fragment fragment = ((SearchLongBarComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            return (SearchLongBarViewModel) ViewModelProviders.of(fragment).get(SearchLongBarViewModel.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Fragment fragment = ((TopSearchLongBarComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            return (C03O1) ViewModelProviders.of(fragment).get(C03O1.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Activity activityP = ((AbsFeedComponent) aLambdaS832S0100000_1.l0).a.getActivityP();
        if (activityP instanceof FragmentActivity) {
            return (FragmentActivity) activityP;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 12.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Float.valueOf(UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 6.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 108.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 12.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Float.valueOf(UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 6.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 108.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) ((UIUtils.getScreenWidth((Context) aLambdaS832S0100000_1.l0) - UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 44.0f)) / 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1025120cfr c1025120cfr;
        FeedLongArticleLynxPresenter feedLongArticleLynxPresenter = (FeedLongArticleLynxPresenter) aLambdaS832S0100000_1.l0;
        VideoItemParams videoItemParams = feedLongArticleLynxPresenter.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return (FeedItemFragmentVM) feedLongArticleLynxPresenter.getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Fragment fragment = ((FamiliarAbsComp) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            return (C1025020cfh) ViewModelProviders.of(fragment).get(C1025020cfh.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("merge params with pattern success, result=");
        sb.append((JSONObject) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MAFollowFeedComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((AddUserButton) aLambdaS832S0100000_1.l0, R.id.ced);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFAntiBurnComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        Context context = (Context) aLambdaS832S0100000_1.l0;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c565630M0g.getClass();
        return C565630M0g.LIZ((FragmentActivity) context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context;
        Fragment fragment = ((MPFTabSwitchLoadingComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        return ContextCompat.getDrawable(context, R.color.ConstBGInverse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context;
        Fragment fragment = ((MPFTabSwitchLoadingComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0824ae);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context;
        Fragment fragment = ((MPFTabSwitchLoadingComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        return ContextCompat.getDrawable(context, R.color.__res_0x7f060e00);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context;
        Fragment fragment = ((MPFTabSwitchLoadingComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0824af);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MFDarkMaskComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context;
        Fragment fragment = ((MFHomeContainerComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        return ContextCompat.getDrawable(context, R.color.ConstBGInverse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context;
        Fragment fragment = ((MFHomeContainerComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0824ae);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context;
        Fragment fragment = ((MFHomeContainerComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        return ContextCompat.getDrawable(context, R.color.__res_0x7f060e00);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context;
        Fragment fragment = ((MFHomeContainerComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0824af);
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity activity = ((MABackPressComponent) aLambdaS832S0100000_1.l0).getActivity();
        if (!(!activity.isDestroyed())) {
            return null;
        }
        return C03VR.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MAFinishComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MAKeyDownComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MAKeyLongPressComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MAKeyUpComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MAStateManagerComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MFPageReportComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MFSwipeRefreshComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MFViewPagerComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFTabLandBackComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity activity;
        Fragment fragment = ((HomeSideBarAbilityComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            AbstractC21647719h2.w.getClass();
            return C565630M0g.LIZ(activity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Iterator it = ((List) aLambdaS832S0100000_1.l0).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setTranslationX(0.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFBottomTabClickFinishComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFHomeBubbleComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFHomePageControllerComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final TabDotCheckFetcherManager tabDotCheckFetcherManager = (TabDotCheckFetcherManager) ((MPFHomeRedDotMonitorComponent) aLambdaS832S0100000_1.l0).b.getValue();
        final MPFHomeRedDotMonitorComponent mPFHomeRedDotMonitorComponent = (MPFHomeRedDotMonitorComponent) aLambdaS832S0100000_1.l0;
        return new C03VI(tabDotCheckFetcherManager, mPFHomeRedDotMonitorComponent) { // from class: X.03VF
            public final C03VH a;

            @Override // X.C03VI
            public final void kg() {
                this.a.LJZ();
            }

            {
                Intrinsics.checkNotNullParameter(tabDotCheckFetcherManager, "fetcherManager");
                Intrinsics.checkNotNullParameter(mPFHomeRedDotMonitorComponent, "dotCheckDispatcher");
                this.a = mPFHomeRedDotMonitorComponent;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFLiveTakeBubbleComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFPageComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFSettingDoneComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MARelaunchComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAndRemovePatchData 返回数据size=");
        sb.append(((List) aLambdaS832S0100000_1.l0).size());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((IDLXBridgeMethod.Callback) aLambdaS832S0100000_1.l0).invoke(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", "success")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFFeedFollowAbilityComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (HotSpotMainViewModel) ViewModelProviders.of((HotSpotDetailActivity) aLambdaS832S0100000_1.l0).get(HotSpotMainViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS832S0100000_1.l0).getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (HotSpotMainViewModel) ViewModelProviders.of(fragmentActivity).get(HotSpotMainViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity nullableActivity = ((HotSpotJxPadCleanModeComponent) aLambdaS832S0100000_1.l0).getNullableActivity();
        if (nullableActivity != null) {
            return (HotSpotMainViewModel) ViewModelProviders.of(nullableActivity).get(HotSpotMainViewModel.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS832S0100000_1.l0).getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (HotSpotMainViewModel) ViewModelProviders.of(fragmentActivity).get(HotSpotMainViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFMessageTabComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$315(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return (Boolean) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 4.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((Function1) aLambdaS832S0100000_1.l0).invoke(new Pair(Boolean.FALSE, "tools plugin detach failed"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity fragmentActivity;
        Activity activityP = ((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).getActivityP();
        if (!(activityP instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityP) == null) {
            return null;
        }
        return ((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).getScrollSwitchStateManagerP(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfDelay start duration:");
        sb.append((Long) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).getFragmentP(), null, true);
        if (viewModelProviderLIZ == null) {
            return null;
        }
        return (QPlayVM) viewModelProviderLIZ.get(QPlayVM.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ListenAwemeFollowUserBtn) aLambdaS832S0100000_1.l0, R.id.ch_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfDelay end successCallback duration:");
        sb.append((Long) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (LottieAnimationView) ((OLandscapeBrightnessTipPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.cah).view();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (LottieAnimationView) ((OLandscapeVolumeTipPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id._41d_res_0x7f0ac8f8).view();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLVideoMidAdBusinessComponent_");
        sb.append(((MLVideoMidAdBusinessComponent) aLambdaS832S0100000_1.l0).getEventType());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(((Number) ((UIParams) aLambdaS832S0100000_1.l0).LIZLLL.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfScrollToGuessYouLike  page:");
        sb.append((Float) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MateObdTabClickComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 44.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity activity = ((RelatedCompilationPageFragment) aLambdaS832S0100000_1.l0).getActivity();
        if (activity != null) {
            return (C846803Cl) ViewModelProviders.of(activity).get(C846803Cl.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity activity = ((CompilationDetailFragmentV2) aLambdaS832S0100000_1.l0).getActivity();
        if (activity != null) {
            return (C1693850u4S) ViewModelProviders.of(activity).get(C1693850u4S.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfToTab  tabId:");
        sb.append((Integer) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(UIUtils.getScreenHeight(((CompilationDetailFragmentV2) aLambdaS832S0100000_1.l0).getActivity()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final List list = (List) ((FeatureProviderComponent) aLambdaS832S0100000_1.l0).d.getValue();
        return new SceneFilterTiming(list) { // from class: X.03Rc
            public final List<String> LIZJ;

            @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming
            public final int LIZ() {
                return 7;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.SceneFilterTiming
            public final List<String> LJ() {
                return this.LIZJ;
            }

            {
                Intrinsics.checkNotNullParameter(list, "scene");
                this.LIZJ = list;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming
            public final void LIZLLL(String str) {
                if (CollectionsKt___CollectionsKt.contains(LJFF(), str)) {
                    if (str != null) {
                        C03RW.LIZ(str);
                    }
                } else {
                    Iterator<String> it = LJFF().iterator();
                    while (it.hasNext()) {
                        C03RW.LIZ(it.next());
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final List list = (List) ((FeatureProviderComponent) aLambdaS832S0100000_1.l0).d.getValue();
        return new SceneFilterTiming(list) { // from class: X.03Rd
            public final List<String> LIZJ;

            @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming
            public final int LIZ() {
                return 6;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.SceneFilterTiming
            public final List<String> LJ() {
                return this.LIZJ;
            }

            {
                Intrinsics.checkNotNullParameter(list, "scene");
                this.LIZJ = list;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming
            public final void LIZLLL(String str) {
                if (CollectionsKt___CollectionsKt.contains(LJFF(), str)) {
                    if (str != null) {
                        C03RW.LIZ(str);
                    }
                } else {
                    Iterator<String> it = LJFF().iterator();
                    while (it.hasNext()) {
                        C03RW.LIZ(it.next());
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 50.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 80.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - ((OrderCommonBusinessMonitor) aLambdaS832S0100000_1.l0).LIZLLL)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 88.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(ALambdaS832S0100000_1 aLambdaS832S0100000_1) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d04f8, (ViewGroup) aLambdaS832S0100000_1.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(ALambdaS832S0100000_1 aLambdaS832S0100000_1) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d051d, (ViewGroup) aLambdaS832S0100000_1.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(ALambdaS832S0100000_1 aLambdaS832S0100000_1) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d04f0, (ViewGroup) aLambdaS832S0100000_1.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Object value = ((AuthRiskStyleController) aLambdaS832S0100000_1.l0).LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) value, R.id.p0c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS832S0100000_1.l0), R.layout.__res_0x7f0d2730, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Activity activityP = ((LVideoADChargeFeedComponent) aLambdaS832S0100000_1.l0).a.getActivityP();
        Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) activityP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - ((OrderCommonBusinessMonitor) aLambdaS832S0100000_1.l0).LIZIZ)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        TextView textView = (TextView) ((FeedAdRewardNativePendantCenterPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.idi).view();
        textView.getPaint().setFakeBoldText(true);
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        LruCache<Integer, WeakReference<C996003oB>> lruCache = C996003oB.f;
        return C958803iB.LIZ(((FeedAdRewardNativePendantCenterPresenter) aLambdaS832S0100000_1.l0).getQContext().activity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (TextView) ((FeedAdRewardNativePendantCenterPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.idj).view();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((FeedAdRewardNativePendantCenterPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.idk).view();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((FeedAdRewardNativePendantCenterPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.idm).view();
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (ImageView) ((FeedAdRewardNativePendantCenterPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.idn).view();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("定时器上报 count:");
        sb.append((Long) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (LottieAnimationView) ((FeedAdRewardNativePendantCenterPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.ido).view();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (C1201600hGV) ((BaseAiPauseMiddlePresenter) aLambdaS832S0100000_1.l0).getQContext().vmOfManager(C1201600hGV.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (ImageView) ((RSItemPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.w3c).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (TextView) ((RSItemPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.w3d).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (AiRSViewModel) ((RSItemPresenter) aLambdaS832S0100000_1.l0).getQContext().vmOfManager(AiRSViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (LimitedHeightLinearLayout) ((RSPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.wku).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (C1201600hGV) ((RSPresenter) aLambdaS832S0100000_1.l0).getQContext().vmOfManager(C1201600hGV.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (LimitedHeightLinearLayout) ((RSRootPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.wku).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (AiRSViewModel) ((RSRootPresenter) aLambdaS832S0100000_1.l0).getQContext().vmOfManager(AiRSViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((SearchAiBottomAnimatePresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.b3o).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((SearchAiBottomAnimatePresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.xfb).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((SearchAiBottomAnimatePresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.xfc).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (TextView) ((SearchAiBottomAnimatePresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.xfd).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (AppCompatTextView) ((AiViewMoreActionPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id._4pa_res_0x7f0ac711).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy RenderDelegate  key=");
        sb.append((String) ((Map.Entry) aLambdaS832S0100000_1.l0).getKey());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (DuxTextView) ((SearchAiSideBarInputPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.lwp).viewNullable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        PendantBottomPresenter pendantBottomPresenter = (PendantBottomPresenter) aLambdaS832S0100000_1.l0;
        pendantBottomPresenter.l = false;
        PendantAwardData pendantAwardData = pendantBottomPresenter.f12339m;
        if (pendantAwardData != null) {
            pendantBottomPresenter.f12339m = null;
            pendantBottomPresenter.T(pendantAwardData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(UIUtils.getScreenHeight(((ThemeRecyclerView) aLambdaS832S0100000_1.l0).getContext()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshAnimEnd type:");
        sb.append((Integer) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((NotificationTextFollowUserBtn) aLambdaS832S0100000_1.l0, R.id.cpm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNewerCouponPageCount newer_coupon_page_count:");
        sb.append((Float) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 8.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf((int) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 8.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchTouchEvent  ");
        sb.append(((MotionEvent) aLambdaS832S0100000_1.l0).getAction());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        MAToolsGroup mAToolsGroup = (MAToolsGroup) aLambdaS832S0100000_1.l0;
        MACameraComponent mACameraComponent = new MACameraComponent();
        mAToolsGroup.getClass();
        mAToolsGroup.LIZ(mACameraComponent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFPublishStickerViewComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((MPFStartRecordComponent) aLambdaS832S0100000_1.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return (ViewGroup) ((MRRecordFragmentComponent) aLambdaS832S0100000_1.l0).getActivity().findViewById(R.id.qd__res_0x7f0a6d04);
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekInfo: ");
        sb.append(FormatExtensionKtKt.LJFF((Map) aLambdaS832S0100000_1.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((TopicHeaderDetailFactory.TopicHeaderDetailCard) aLambdaS832S0100000_1.l0).e.getContext()), R.layout.__res_0x7f0d31ff, ((TopicHeaderDetailFactory.TopicHeaderDetailCard) aLambdaS832S0100000_1.l0).e, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View itemView = ((RecyclerView.ViewHolder) ((TopicSingleVideoCardImpl) aLambdaS832S0100000_1.l0).h.getValue()).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptTouchEvent  ");
        sb.append(((MotionEvent) aLambdaS832S0100000_1.l0).getAction());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(Math.max(com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenHeight((Context) aLambdaS832S0100000_1.l0), com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenWidth((Context) aLambdaS832S0100000_1.l0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        if (!((Disposable) aLambdaS832S0100000_1.l0).isDisposed()) {
            ((Disposable) aLambdaS832S0100000_1.l0).dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTouchEvent  ");
        sb.append(((MotionEvent) aLambdaS832S0100000_1.l0).getAction());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        CampaignLogger.INSTANCE.i("CoinAnimationRemindUIHandler", "onShowBusinessInner finishOwner");
        ((CoinAnimationRemindUIHandler) aLambdaS832S0100000_1.l0).LIZ.LIZJ(true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open uri:");
        sb.append((Uri) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        CampaignLogger.INSTANCE.e("BusinessStateHandler", "handleBusinessCoinVisibleChange but coinVisibleSubject null");
        ((BusinessStateHandler) aLambdaS832S0100000_1.l0).g = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openDirectly uri:");
        sb.append((Uri) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open url:");
        sb.append((Uri) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openDirectly  url:");
        sb.append((Uri) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new C04CX(((NetAnimationRemindUIHandler) aLambdaS832S0100000_1.l0).LIZ.LJ(), ((NetAnimationRemindUIHandler) aLambdaS832S0100000_1.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        CampaignLogger.INSTANCE.i("NetAnimationRemindUIHandler", "onShowBusinessInner finishOwner");
        ((NetAnimationRemindUIHandler) aLambdaS832S0100000_1.l0).LIZ.LJIIIZ(true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        CampaignLogger.INSTANCE.i("NodeAnimationRemindUIHandler", "onShowBusinessInner finishOwner");
        ((NodeAnimationRemindUIHandler) aLambdaS832S0100000_1.l0).LIZ.LIZIZ(true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C04CS<InterfaceC1107500eoj> c04cs = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZJ;
        if (c04cs != null) {
            return c04cs.LIZJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C04CS<InterfaceC1107500eoj> c04cs = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZJ;
        if (c04cs != null) {
            return c04cs.LIZJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C04CS<InterfaceC1107500eoj> c04cs = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZJ;
        if (c04cs != null) {
            return c04cs.LIZJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        AbstractC1107270eoM abstractC1107270eoM;
        CampaignLogger.INSTANCE.i("MutliScenceManager", "showBonus finish");
        CoinTaskManager coinTaskManager = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZ.h;
        if (coinTaskManager != null && (abstractC1107270eoM = coinTaskManager.b) != null) {
            abstractC1107270eoM.LJIILL(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        TextView deleteText;
        C04CP c04cp = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZ.U;
        if (c04cp != null && (deleteText = c04cp.getDeleteText()) != null) {
            deleteText.setText("松手即可删除");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ImageView expandCloseBtn;
        CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "default onHideBubbleWithAnimation onAnimEnd");
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS832S0100000_1.l0).r;
        if (coinPendantView != null && (expandCloseBtn = coinPendantView.getExpandCloseBtn()) != null) {
            expandCloseBtn.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ImageView expandCloseBtn;
        CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "default onHideBubbleWithAnimation onAnimCancel");
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS832S0100000_1.l0).r;
        if (coinPendantView != null && (expandCloseBtn = coinPendantView.getExpandCloseBtn()) != null) {
            expandCloseBtn.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ImageView expandCloseBtn;
        CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "default onAnimStart");
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS832S0100000_1.l0).r;
        if (coinPendantView != null && (expandCloseBtn = coinPendantView.getExpandCloseBtn()) != null) {
            expandCloseBtn.setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ConstraintLayout expandBubbleLayout;
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS832S0100000_1.l0).r;
        if (coinPendantView != null && (expandBubbleLayout = coinPendantView.getExpandBubbleLayout()) != null) {
            expandBubbleLayout.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view;
        Function0<? extends InterfaceC1107500eoj> function0 = ((CoinPendantManager) aLambdaS832S0100000_1.l0).f13764J;
        Object obj = null;
        if (function0 != null) {
            obj = (InterfaceC1107500eoj) function0.invoke();
        }
        if ((obj instanceof CoinPendantView) && (view = (View) obj) != null) {
            view.setAlpha(1.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        TextView expandTimerTextView$coin_release = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandTimerTextView$coin_release();
        if (expandTimerTextView$coin_release != null) {
            expandTimerTextView$coin_release.setVisibility(0);
        }
        ImageView expandTimerMask$coin_release = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandTimerMask$coin_release();
        if (expandTimerMask$coin_release != null) {
            expandTimerMask$coin_release.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View viewInflate = LayoutInflater.from((Context) aLambdaS832S0100000_1.l0).inflate(R.layout.__res_0x7f0d02df, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(UIUtils.getScreenWidth((Context) aLambdaS832S0100000_1.l0) - (((int) UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 16.0f)) * 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewParent parent = ((ConfirmBarLayout) aLambdaS832S0100000_1.l0).getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, (ConfirmBarLayout) aLambdaS832S0100000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context = ((SinglePageDebugTsView) aLambdaS832S0100000_1.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new SinglePageDebugTsView.StatusTextView(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Context context = ((SinglePageDebugView) aLambdaS832S0100000_1.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new SinglePageDebugView.StatusTextView(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Long.valueOf((long) UIUtils.dip2Px(((View) aLambdaS832S0100000_1.l0).getContext(), 8.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        JSONObject jSONObject;
        Callable callable = (Callable) aLambdaS832S0100000_1.l0;
        if (callable == null || (jSONObject = (JSONObject) callable.call()) == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View viewInflate = LayoutInflater.from((Context) aLambdaS832S0100000_1.l0).inflate(R.layout.__res_0x7f0d4551, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return ((ECWindowDialogStyledBackgroundPresenter) aLambdaS832S0100000_1.l0).getQuery().find(R.id.g6v).view();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(((ECWindowOriginPriceView) aLambdaS832S0100000_1.l0).getCurrentTextColor());
        paint.setStrokeWidth(DimensUtilKt.getDpFloat(1));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCheckServerVersionFail:requestMap:");
        sb.append((Map) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke TTDownloader setCacheLifeTimeMax failed, cause by:");
        sb.append((Throwable) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 10.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) ((Map.Entry) aLambdaS832S0100000_1.l0).getKey());
        sb.append(" has been force dismissed");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get appName failed: ");
        sb.append(Log.getStackTraceString((Exception) aLambdaS832S0100000_1.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin entranceInfo:\n");
        sb.append(String.valueOf((JSONObject) aLambdaS832S0100000_1.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        boolean z;
        if (((String) ((Function0) aLambdaS832S0100000_1.l0).invoke()).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        boolean z;
        if (((String) ((Function0) aLambdaS832S0100000_1.l0).invoke()).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        boolean z;
        if (((String) ((Function0) aLambdaS832S0100000_1.l0).invoke()).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scan Result: ");
        sb.append((JsonObject) aLambdaS832S0100000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        JSONObject jSONObject;
        Callable callable = (Callable) aLambdaS832S0100000_1.l0;
        if (callable == null || (jSONObject = (JSONObject) callable.call()) == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Activity activity;
        WeakReference<Activity> weakReference = ((OneKeyLoginBottomView) aLambdaS832S0100000_1.l0).b;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(activity);
            dmtLoadingDialog.setCanceledOnTouchOutside(false);
            return dmtLoadingDialog;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(ViewConfiguration.get(((QponAdvancedFrameLayout) aLambdaS832S0100000_1.l0).getContext()).getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f06103a));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f060198));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.BGInputReverse));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f0600f2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f0600f2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f06175d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f060198));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.__res_0x7f060040));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((View) aLambdaS832S0100000_1.l0).getContext().getResources(), R.color.__res_0x7f06009d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int iIntValue;
        if (((UIParam) aLambdaS832S0100000_1.l0).LJII()) {
            iIntValue = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 343, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iIntValue = (int) (((Number) ((UIParam) aLambdaS832S0100000_1.l0).LJIIIIZZ.getValue()).intValue() * 0.4d);
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new Pair(Float.valueOf(C085A.LIZIZ(10)), Float.valueOf(UIUtils.getScreenHeight(((InterfaceC1659530tB6) aLambdaS832S0100000_1.l0).getContextP()) * 0.17980295f));
    }

    public static final Object invoke$112(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        String aid;
        Object value = ((C2PinchEntranceComponent) aLambdaS832S0100000_1.l0).w.getValue();
        Bundle bundle = new Bundle();
        Aweme currentAweme = ((C2PinchEntranceComponent) aLambdaS832S0100000_1.l0).getCurrentAweme();
        if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
            aid = "";
        }
        bundle.putString("aid", aid);
        return new Pair(value, bundle);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ((View) aLambdaS832S0100000_1.l0).animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("304特征赋值, key = ");
        sb.append((String) ((Map.Entry) aLambdaS832S0100000_1.l0).getKey());
        sb.append(", value = ");
        sb.append(((Map.Entry) aLambdaS832S0100000_1.l0).getValue());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new Pair(Float.valueOf(UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 125.0f) / 2), Float.valueOf(UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 89.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        float f = 2;
        return new Pair(Float.valueOf(UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 36.0f) / f), Float.valueOf(UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 36.0f) / f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new Pair(Float.valueOf(UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 125.0f) / 2), Float.valueOf(UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 89.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        float f = 2;
        return new Pair(Float.valueOf(UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 48.0f) / f), Float.valueOf(UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 68.0f) / f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int statusBarHeight = UIUtils.getStatusBarHeight((Context) aLambdaS832S0100000_1.l0);
        if (statusBarHeight <= 0) {
            statusBarHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Integer.valueOf(statusBarHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Paint paint = new Paint(1);
        Context context = (Context) aLambdaS832S0100000_1.l0;
        paint.setStyle(Paint.Style.FILL);
        try {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060167);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.TeenRoundRectPasswordEditText$passwordBgPaint$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = -1;
        }
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int width = (((XmojiGenerateFaceMaskView) aLambdaS832S0100000_1.l0).getWidth() - ((XmojiGenerateFaceMaskView) aLambdaS832S0100000_1.l0).getFaceBoxWidth()) / 2;
        return new RectF(width, ((XmojiGenerateFaceMaskView) aLambdaS832S0100000_1.l0).getFaceBoxMarginTop(), ((XmojiGenerateFaceMaskView) aLambdaS832S0100000_1.l0).getFaceBoxWidth() + width, ((XmojiGenerateFaceMaskView) aLambdaS832S0100000_1.l0).getFaceBoxMarginTop() + ((XmojiGenerateFaceMaskView) aLambdaS832S0100000_1.l0).getFaceBoxHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        TextView textView = new TextView((Context) aLambdaS832S0100000_1.l0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, -1));
        textView.setGravity(17);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((F2FShareVideoView) aLambdaS832S0100000_1.l0, R.id.zf4);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.start();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        try {
            Fragment fragment = ((FFPageReportComponent) aLambdaS832S0100000_1.l0).getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
            return (C972803kR) new ViewModelProvider(fragment).get(C972803kR.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.mul.com3.FFPageReportComponent$familiarVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        String aid;
        IFeedDataContext iFeedDataContextFeedDataContext = ((VideoErrorViewHolder) aLambdaS832S0100000_1.l0).a.LIZLLL.feedDataContext();
        Aweme aweme = ((VideoErrorViewHolder) aLambdaS832S0100000_1.l0).c;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        iFeedDataContextFeedDataContext.LJIIJ(aid, "none");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(((MaxWidthFrameLayout) aLambdaS832S0100000_1.l0).getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702f9));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.ba.MaxWidthFrameLayout$defaultEndMargin$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer numValueOf = Integer.valueOf(UtilityKotlinExtentionsKt.getDpInt(88));
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = numValueOf;
        }
        return (Integer) objCreateFailure;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        IBottomBarProvider iBottomBarProvider;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean z = true;
        if (((Boolean) callScope.getCallResult().value).booleanValue() && ((iBottomBarProvider = (IBottomBarProvider) aLambdaS832S0100000_1.l0) == null || !iBottomBarProvider.LJIIIIZZ())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View viewInflate;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((DanVerticalGuidePresenter) aLambdaS832S0100000_1.l0).getView(), R.id.fme);
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        if (!(viewInflate instanceof TextView)) {
            return null;
        }
        return (TextView) viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        RecyclerView recyclerView = ((DPPAIParseChapterPresenter) aLambdaS832S0100000_1.l0).f9863t;
        if (recyclerView != null) {
            IMExtKt.setHeight(recyclerView, (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.3d));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        RecyclerView recyclerView = ((DPPAIParseChapterPresenter) aLambdaS832S0100000_1.l0).f9863t;
        if (recyclerView != null) {
            IMExtKt.setHeight(recyclerView, (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.15d));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((BusinessMsgView) aLambdaS832S0100000_1.l0, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        try {
            return (C1229530hzY) ViewModelProviders.of(((ClickDescFeedLayerMaskDescPresenter) aLambdaS832S0100000_1.l0).q).get(C1229530hzY.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des21.q.pre.ClickDescFeedLayerMaskDescPresenter$feedLayerMaskVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        try {
            return (C1229530hzY) ViewModelProviders.of(((ClickDescFeedLayerMaskNickNameAndBlankPresenter) aLambdaS832S0100000_1.l0).q).get(C1229530hzY.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des21.q.pre.ClickDescFeedLayerMaskNickNameAndBlankPresenter$feedLayerMaskVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        try {
            return (C1229530hzY) ViewModelProviders.of(((ClickDescFeedLayerMaskSwitchPresenter) aLambdaS832S0100000_1.l0).q).get(C1229530hzY.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des21.q.pre.ClickDescFeedLayerMaskSwitchPresenter$feedLayerMaskVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1230580i1F c1230580i1F = (C1230580i1F) aLambdaS832S0100000_1.l0;
        ViewGroup viewGroup = c1230580i1F.z;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = (int) (viewGroup.getLayoutParams().width * c1230580i1F.r.getCurrentFontScale());
            layoutParams.height = (int) (viewGroup.getLayoutParams().height * c1230580i1F.r.getCurrentFontScale());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        TextView textView = (TextView) aLambdaS832S0100000_1.l0;
        textView.setText(textView.getContext().getString(R.string.__res_0x7f112714));
        TextView textView2 = (TextView) aLambdaS832S0100000_1.l0;
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getContext().getResources(), R.color.__res_0x7f060aad));
        ((TextView) aLambdaS832S0100000_1.l0).setBackgroundResource(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sequence_order_");
        sb.append(((C03RQ) ((SequenceStore) aLambdaS832S0100000_1.l0)).LIZLLL.getKey());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sequence_");
        sb.append(((C03RQ) ((SequenceStore) aLambdaS832S0100000_1.l0)).LIZLLL.getKey());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        Fragment fragment = ((PadAutoNextComponent) aLambdaS832S0100000_1.l0).getFragment();
        Intrinsics.checkNotNull(fragment);
        Fragment fragment2 = ((PadAutoNextComponent) aLambdaS832S0100000_1.l0).getFragment();
        Intrinsics.checkNotNull(fragment2);
        return familiarStoryService.LJIIL(fragment, fragment2, ((PadAutoNextComponent) aLambdaS832S0100000_1.l0).getEventType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        TextView textView = new TextView((Context) aLambdaS832S0100000_1.l0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new VideoCoverView[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS832S0100000_1.l0, R.id._4d2_res_0x7f0ac54b), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS832S0100000_1.l0, R.id._4d3_res_0x7f0ac54c), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS832S0100000_1.l0, R.id._4d4_res_0x7f0ac54d)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(((FeedLongArticleLynxPresenter) aLambdaS832S0100000_1.l0).getQContext().context().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        if (((FeedFamiliarFragment) aLambdaS832S0100000_1.l0).getActivity() != null && ((FeedFamiliarFragment) aLambdaS832S0100000_1.l0).isAdded()) {
            return (C1025020cfh) ViewModelProviders.of((FeedFamiliarFragment) aLambdaS832S0100000_1.l0).get(C1025020cfh.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS832S0100000_1 aLambdaS832S0100000_1) throws JSONException {
        ((JSONObject) aLambdaS832S0100000_1.l0).put("is_luna_install", C931360aEd.LJFF(Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getBoolean("is_luna_install_cache", false))));
        return ((JSONObject) aLambdaS832S0100000_1.l0).put("is_luna_download", C931360aEd.LJFF(Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getBoolean("is_luna_download_cache", false))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C846703Ck) ViewModelProviders.of(((FlashMobDetailBottomSheet) aLambdaS832S0100000_1.l0).requireActivity()).get(C846703Ck.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fla1.FlashMobDetailBottomSheet$feedAndSheetBridge$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C846703Ck) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C846703Ck) ViewModelProviders.of(((FlashMobFeedPlayComponent) aLambdaS832S0100000_1.l0).LJJLIIJ()).get(C846703Ck.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fla1.FlashMobFeedPlayComponent$feedAndSheetBridge$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C846703Ck) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - ((ECMallFeed) aLambdaS832S0100000_1.l0).LJIIIZ) / 1000;
        if (jCurrentTimeMillis > 600) {
            jCurrentTimeMillis = 600;
        }
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("time_after_open", String.valueOf(jCurrentTimeMillis)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1D5G mPFHomeTabBubbleAbility;
        C951803h3 c951803h3 = (C951803h3) aLambdaS832S0100000_1.l0;
        if (c951803h3 != null && c951803h3.LIZJ != null && (mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BottomTabCoverView_");
            sb.append(((C951803h3) aLambdaS832S0100000_1.l0).LIZ);
            mPFHomeTabBubbleAbility.ai0(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int i;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.abi.mai5.MASdCardComponent$onCreate$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(((MASdCardComponent) aLambdaS832S0100000_1.l0).getActivity()) == null) {
            i = 0;
        } else {
            i = 1;
        }
        TerminalMonitor.monitorStatusRate("sdcard_visibility", i, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C03DV c03dv = C03DV.LIZ;
        FragmentActivity activity = ((MAPrivacyDialogMonitorComponent) aLambdaS832S0100000_1.l0).getActivity();
        c03dv.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C2251611Cxo.LIZ(activity, null)) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PrivacyDialogMonitor_monitorDialogPopup");
            transmitHandler.postDelayed(new Runnable() { // from class: X.03DU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!C2251571Cxk.k) {
                        TerminalMonitor.monitorStatusRate("privacy_dialog_timeout", 1, new JSONObject());
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS832S0100000_1.l0).getResources(), R.color.BGPrimary));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Path path = new Path();
        HotSearchCommentHeaderCornerView hotSearchCommentHeaderCornerView = (HotSearchCommentHeaderCornerView) aLambdaS832S0100000_1.l0;
        path.moveTo(0.0f, 0.0f);
        float f = hotSearchCommentHeaderCornerView.a;
        path.arcTo(new RectF(0.0f, -f, 2 * f, f), -180.0f, -90.0f);
        path.lineTo(0.0f, hotSearchCommentHeaderCornerView.a);
        path.close();
        return path;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ViewGroup) aLambdaS832S0100000_1.l0, R.id._000_res_0x7f0aafb8);
        if (viewGroup == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d15e8, (ViewGroup) aLambdaS832S0100000_1.l0, true), R.id._000_res_0x7f0aafb8);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return viewGroup;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("视图坐标：");
        sb.append((Rect) aLambdaS832S0100000_1.l0);
        sb.append(" 屏幕高度：");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(UIUtils.getScreenHeight(((WallpaperPreviewDialogFragment) aLambdaS832S0100000_1.l0).getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return Integer.valueOf(UIUtils.getScreenHeight(((WallpaperSettingDialogFragment) aLambdaS832S0100000_1.l0).getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Object objCreateFailure;
        InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS832S0100000_1.l0;
        Object obj = null;
        try {
            objCreateFailure = interfaceC1659530tB6.feedViewPagerContext().LJFF();
            if (!(objCreateFailure instanceof VerticalViewPager)) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.fee9.LiveTouchPullStreamComponent$mViewPager$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (VerticalViewPager) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Object objCreateFailure;
        InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS832S0100000_1.l0;
        Object obj = null;
        try {
            objCreateFailure = interfaceC1659530tB6.feedViewPagerContext().LJFF();
            if (!(objCreateFailure instanceof VerticalViewPager)) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.fee9.LiveUseBehaviorComponent$mViewPager$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (VerticalViewPager) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        LandscapeTitleBarPresenter landscapeTitleBarPresenter = (LandscapeTitleBarPresenter) aLambdaS832S0100000_1.l0;
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(landscapeTitleBarPresenter, 191));
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        C1025120cfr c1025120cfr = ((FeedLVideoHighlightPresenter) aLambdaS832S0100000_1.l0).videoItemParams.feedItemFragment;
        if (c1025120cfr != null && c1025120cfr.getActivity() != null) {
            QContext qContext = ((FeedLVideoHighlightPresenter) aLambdaS832S0100000_1.l0).getQContext();
            C1025120cfr feedItemFragment = ((FeedLVideoHighlightPresenter) aLambdaS832S0100000_1.l0).videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            return (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int iRoundToInt;
        int i = UIParams.LJ;
        if (C927803dB.LIZ(((UIParams) aLambdaS832S0100000_1.l0).LIZ)) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 348, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 475, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return new Pair(Integer.valueOf((int) UIUtils.dip2Px(((MemoriesBaseViewHolder) aLambdaS832S0100000_1.l0).itemView.getContext(), 72.0f)), Integer.valueOf((int) UIUtils.dip2Px(((MemoriesBaseViewHolder) aLambdaS832S0100000_1.l0).itemView.getContext(), 96.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        try {
            return (C846803Cl) ViewModelProviders.of(((CompilationRecommendPageComponent) aLambdaS832S0100000_1.l0).LJJLIIJ()).get(C846803Cl.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.rec2.com3.CompilationRecommendPageComponent$pageVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        try {
            return (C846803Cl) ViewModelProviders.of(QPresenterKt.getActivity((RecommendFragmentTopPresenter) aLambdaS832S0100000_1.l0)).get(C846803Cl.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.rec2.q.fra.pre.RecommendFragmentTopPresenter$pageVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        try {
            return (C846803Cl) ViewModelProviders.of(QPresenterKt.getActivity((CompilationRecommendUIPresenter) aLambdaS832S0100000_1.l0)).get(C846803Cl.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.rec2.q.vh.pre.CompilationRecommendUIPresenter$pageVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_ml_video_channel_repository_filter_IDataFilter = MonsterSingleTon.com_ss_android_ugc_aweme_ml_video_channel_repository_filter_IDataFilter(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_ml_video_channel_repository_filter_IDataFilter, "getServices(...)");
        List list = CollectionsKt___CollectionsKt.toList(setCom_ss_android_ugc_aweme_ml_video_channel_repository_filter_IDataFilter);
        DataFilterManager dataFilterManager = (DataFilterManager) aLambdaS832S0100000_1.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((IDataFilter) obj).LIZIZ().contains(dataFilterManager.LIZ)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAPEntBillOpenWithDataComponent[");
        sb.append(((IAPEntBillOpenWithDataComponent) aLambdaS832S0100000_1.l0).hashCode());
        sb.append("][");
        sb.append(((IAPEntBillOpenWithDataComponent) aLambdaS832S0100000_1.l0).getEventType());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_playlet_cinema_component_base_IPlayletCinemaComponentFactory = MonsterSingleTon.com_ss_android_ugc_aweme_playlet_cinema_component_base_IPlayletCinemaComponentFactory(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_playlet_cinema_component_base_IPlayletCinemaComponentFactory, "getServices(...)");
        C1B1H c1b1h = (C1B1H) aLambdaS832S0100000_1.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_playlet_cinema_component_base_IPlayletCinemaComponentFactory, 10));
        Iterator it = setCom_ss_android_ugc_aweme_playlet_cinema_component_base_IPlayletCinemaComponentFactory.iterator();
        while (it.hasNext()) {
            arrayList.add(((IPlayletCinemaComponentFactory) it.next()).LIZ(c1b1h));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS832S0100000_1.l0, R.color.BGPrimary));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(0.0f);
        return paint;
    }

    public static final Object invoke$405(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        String stringExtra = ((Activity) aLambdaS832S0100000_1.l0).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null) {
            return null;
        }
        EzSingletonManager.INSTANCE.getClass();
        List<Object> list = EzSingletonManager.a.get(stringExtra);
        if (list != null) {
            for (Object obj : list) {
                if (Aweme.class.isAssignableFrom(obj.getClass())) {
                    return obj;
                }
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view = new View(((ImagesChooseCoverFragment) aLambdaS832S0100000_1.l0).getContext());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f061c08));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setVisibility(4);
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view = new View(((ImagesChooseCoverFragment) aLambdaS832S0100000_1.l0).getContext());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f061c08));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388611;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setVisibility(4);
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view = new View(((ImagesChooseCoverFragment) aLambdaS832S0100000_1.l0).getContext());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f061c08));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388613;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setVisibility(4);
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View view = new View(((ImagesChooseCoverFragment) aLambdaS832S0100000_1.l0).getContext());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f061c08));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 48;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setVisibility(4);
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (User user : ((AtFriendsViewModel) aLambdaS832S0100000_1.l0).LIZJ()) {
            if (!TextUtils.isEmpty(user.getUid())) {
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                linkedHashSet.add(uid);
            }
        }
        return linkedHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FragmentActivity fragmentActivity = ((BaseComponentGroup) aLambdaS832S0100000_1.l0).b;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            fragmentActivity = null;
        }
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivity);
        ParameterizedType parameterizedType = (ParameterizedType) ((BaseComponentGroup) aLambdaS832S0100000_1.l0).getClass().getGenericSuperclass();
        Intrinsics.checkNotNull(parameterizedType);
        Type type = parameterizedType.getActualTypeArguments()[0];
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<VM of com.ss.android.ugc.aweme.tetris.BaseComponentGroup>");
        return viewModelProviderOf.get((Class) type);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("don't support custom layout type: ");
        sb.append(((ViewGroup) aLambdaS832S0100000_1.l0).getClass().getName());
        sb.append(", please inject custom controller.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        TextView deleteText;
        ImageView deleteIcon;
        C04CP c04cp = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZ.U;
        if (c04cp != null && (deleteIcon = c04cp.getDeleteIcon()) != null) {
            deleteIcon.setBackgroundResource(R.drawable.__res_0x7f081082);
        }
        C04CP c04cp2 = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZ.U;
        if (c04cp2 != null && (deleteText = c04cp2.getDeleteText()) != null) {
            deleteText.setText("拖到这里删除");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        AnimatorSet animatorSet;
        ConstraintLayout expandBubbleLayout = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandBubbleLayout();
        if (expandBubbleLayout != null && expandBubbleLayout.getVisibility() == 0) {
            ConstraintLayout expandBubbleLayout2 = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandBubbleLayout();
            if (expandBubbleLayout2 != null) {
                expandBubbleLayout2.setVisibility(8);
            }
            CoinAnimatorHelper coinAnimatorHelper = ((CoinPendantView) aLambdaS832S0100000_1.l0).I;
            if (coinAnimatorHelper != null && (animatorSet = coinAnimatorHelper.f13763t) != null) {
                animatorSet.cancel();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Paint paint = new Paint();
        Context context = (Context) aLambdaS832S0100000_1.l0;
        paint.setColor(-16717825);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context, 1.5f));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        if (((View) aLambdaS832S0100000_1.l0).getParent() != null) {
            ViewParent parent = ((View) aLambdaS832S0100000_1.l0).getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, (View) aLambdaS832S0100000_1.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Object objCreateFailure;
        long jLongValue;
        try {
            objCreateFailure = Long.valueOf(((CDCWindow) aLambdaS832S0100000_1.l0).nCreate());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.cdc.CDCWindow$nWindow$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Long l = (Long) objCreateFailure;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return Long.valueOf(jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        if (((EvilView) aLambdaS832S0100000_1.l0).i.size() > 0) {
            boolean z = !C995103o2.LIZ((EvilView) aLambdaS832S0100000_1.l0);
            Iterator<Function1<Boolean, Unit>> it = ((EvilView) aLambdaS832S0100000_1.l0).i.iterator();
            while (it.hasNext()) {
                it.next().invoke(Boolean.valueOf(z));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator duration;
        ((View) aLambdaS832S0100000_1.l0).setVisibility(0);
        ((View) aLambdaS832S0100000_1.l0).setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = ((View) aLambdaS832S0100000_1.l0).animate();
        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAlpha.translationX(0.0f)) != null && (duration = viewPropertyAnimatorTranslationX.setDuration(250L)) != null) {
            duration.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int iDip2Px = (int) UIUtils.dip2Px((Context) aLambdaS832S0100000_1.l0, 40.0f);
        ProgressBar progressBar = new ProgressBar((Context) aLambdaS832S0100000_1.l0);
        progressBar.setIndeterminateDrawable(ContextCompat.getDrawable((Context) aLambdaS832S0100000_1.l0, R.drawable.__res_0x7f0852cb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressBar, new LinearLayout.LayoutParams(iDip2Px, iDip2Px));
        return progressBar;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Fragment fragment = ((FeedAggregatedBizComponent) aLambdaS832S0100000_1.l0).getFragment();
        if (fragment == null || !fragment.isAdded()) {
            return null;
        }
        return FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, ((FeedAggregatedBizComponent) aLambdaS832S0100000_1.l0).getEventType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int iRoundToInt;
        if (((UIParam) aLambdaS832S0100000_1.l0).LJII < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 516, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            iRoundToInt = ((UIParam) aLambdaS832S0100000_1.l0).LJII - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2);
        } else {
            iRoundToInt = (int) (((UIParam) aLambdaS832S0100000_1.l0).LJII * 0.6d);
        }
        UIParam uIParam = (UIParam) aLambdaS832S0100000_1.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardMaxWidth: result=");
        sb.append(iRoundToInt);
        sb.append(", screenWidth=");
        sb.append(((UIParam) aLambdaS832S0100000_1.l0).LJII);
        uIParam.LJIIIIZZ(StringBuilderCache.release(sb));
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final ContentBgAnimator contentBgAnimator = (ContentBgAnimator) aLambdaS832S0100000_1.l0;
        contentBgAnimator.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : contentBgAnimator.LIZ) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(obj, "translationY", 150.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(obj, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(400L);
            objectAnimatorOfFloat2.setDuration(400L);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            arrayList.add(objectAnimatorOfFloat);
            Intrinsics.checkNotNull(objectAnimatorOfFloat2);
            arrayList.add(objectAnimatorOfFloat2);
        }
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(400L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03k2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                for (View view : contentBgAnimator.LIZ) {
                    view.setTranslationY(0.0f);
                    view.setAlpha(1.0f);
                }
            }
        });
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ArrayList arrayList = new ArrayList();
        C2FeedTraitCollector c2FeedTraitCollector = (C2FeedTraitCollector) aLambdaS832S0100000_1.l0;
        Iterator it = CollectionsKt__CollectionsJVMKt.listOf(new ISequenceItemProviderService() { // from class: X.03Oj
            @Override // com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService
            public final Collection<C809502zC> LIZ() {
                return C030H.LIZ(TuplesKt.to("v_t", new C036U() { // from class: X.03On
                    @Override // X.C036U
                    public final Object LIZ(Object obj, Object obj2) {
                        return obj2 != null ? obj2 : obj;
                    }

                    @Override // X.C036U
                    public final Object LIZIZ(Aweme aweme, String tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
                        return Long.valueOf(InteractiveFeatureHelper.LJI(aweme));
                    }
                }), TuplesKt.to("type", new C036U() { // from class: X.02z9
                    @Override // X.C036U
                    public final Object LIZ(Object obj, Object obj2) {
                        return obj2 != null ? obj2 : obj;
                    }

                    @Override // X.C036U
                    public final Object LIZIZ(Aweme aweme, String tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        return Integer.valueOf(aweme.getAwemeType());
                    }
                }), TuplesKt.to("aid", new C036U() { // from class: X.03Om
                    @Override // X.C036U
                    public final Object LIZ(Object obj, Object obj2) {
                        return obj2 != null ? obj2 : obj;
                    }

                    @Override // X.C036U
                    public final Object LIZIZ(Aweme aweme, String tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
                        return InteractiveFeatureHelper.LJII(aweme.authorUserId, aweme.getAuthorUid());
                    }
                }), TuplesKt.to("mid", new C036U() { // from class: X.03Ol
                    @Override // X.C036U
                    public final Object LIZ(Object obj, Object obj2) {
                        return obj2 != null ? obj2 : obj;
                    }

                    @Override // X.C036U
                    public final Object LIZIZ(Aweme aweme, String tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        if (aweme.getMusic() == null) {
                            return "";
                        }
                        InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
                        Music music = aweme.getMusic();
                        Intrinsics.checkNotNull(music);
                        Music music2 = aweme.getMusic();
                        Intrinsics.checkNotNull(music2);
                        return InteractiveFeatureHelper.LJII(music.getMid(), Long.valueOf(music2.getId()));
                    }
                }), TuplesKt.to("biz", new C036U() { // from class: X.03Ok
                    @Override // X.C036U
                    public final Object LIZ(Object obj, Object obj2) {
                        return obj2 != null ? obj2 : obj;
                    }

                    @Override // X.C036U
                    public final Object LIZIZ(Aweme aweme, String tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        return tab;
                    }
                }), TuplesKt.to("search_query_all", new C036U() { // from class: X.032x
                    @Override // X.C036U
                    public final Object LIZ(Object obj, Object obj2) {
                        return obj2 != null ? obj2 : obj;
                    }

                    @Override // X.C036U
                    public final Object LIZIZ(Aweme aweme, String tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        String strOptString = aweme.getExtraInfoJson().optString("search_query_all");
                        Intrinsics.checkNotNull(strOptString);
                        if (!StringsKt__StringsKt.isBlank(strOptString)) {
                            return strOptString;
                        }
                        return null;
                    }
                }));
            }
        }).iterator();
        while (it.hasNext()) {
            for (C809502zC c809502zC : ((C877803Oj) it.next()).LIZ()) {
                arrayList.add(new C879003Ov(c2FeedTraitCollector.LIZ, c809502zC.LIZ, c809502zC.LIZIZ));
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Paint paint = new Paint();
        VSLinkedAvatarContainer vSLinkedAvatarContainer = (VSLinkedAvatarContainer) aLambdaS832S0100000_1.l0;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"), Shader.TileMode.MIRROR));
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.STROKE);
        vSLinkedAvatarContainer.getClass();
        paint.setStrokeWidth((C1621630sBy.LJI().getApplicationContext().getResources().getDisplayMetrics().density * 1) + 0.5f);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS832S0100000_1 aLambdaS832S0100000_1) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ECProductBottomView) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d3460, (ECProductBottomView) aLambdaS832S0100000_1.l0, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "com.bytedance.android.ec.core.widget.ECProductBottomView$anchorPriceView$2.invoke()");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams.setMargins(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(16), com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(Double.valueOf(19.3d)), com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(8), com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(Double.valueOf(17.7d)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        AnimatorSet animatorSet = new AnimatorSet();
        BusinessMsgView businessMsgView = (BusinessMsgView) aLambdaS832S0100000_1.l0;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(businessMsgView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(120L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(businessMsgView, "translationY", businessMsgView.b.getHeight(), 0.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int iLIZ;
        Lazy lazy = C03UE.LIZIZ;
        if (((C03UD) lazy.getValue()).LIZLLL() == 1) {
            iLIZ = 0;
        } else {
            iLIZ = C03TO.LIZ(MathKt__MathJVMKt.roundToInt(CustomAppLogFrequencyManager.b * 100), ((C03UD) aLambdaS832S0100000_1.l0).LIZJ());
        }
        AppLog.setExpectedBatchInterval(((C03UD) lazy.getValue()).LIZIZ(), ((C03UD) lazy.getValue()).LJFF(), iLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CommonSequenceHandler commonSequenceHandler = (CommonSequenceHandler) aLambdaS832S0100000_1.l0;
        List listLJII = commonSequenceHandler.LJII();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJII) {
            C889203St c889203St = (C889203St) obj;
            if (c889203St != null && commonSequenceHandler.LJIIJ(c889203St)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C889203St c889203St2 = (C889203St) it.next();
            if (c889203St2 != null) {
                concurrentHashMap.put(c889203St2.LIZ(), c889203St2);
            }
        }
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        List<Integer> timingType;
        HashSet hashSet = new HashSet();
        PacKTiming pacKTiming = (PacKTiming) aLambdaS832S0100000_1.l0;
        List<SequenceConfig> list = C796002x1.LIZIZ;
        for (SequenceConfig sequenceConfig : C796002x1.LIZIZ) {
            TimingConfig timingConfig = sequenceConfig.getTimingConfig();
            if (timingConfig != null && (timingType = timingConfig.getTimingType()) != null && timingType.contains(Integer.valueOf(pacKTiming.LIZ()))) {
                hashSet.add(sequenceConfig.getKey());
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        TimingConfig timingConfig;
        List<Integer> timingType;
        HashSet hashSet = new HashSet();
        SceneFilterTiming sceneFilterTiming = (SceneFilterTiming) aLambdaS832S0100000_1.l0;
        List<SequenceConfig> list = C796002x1.LIZIZ;
        for (SequenceConfig sequenceConfig : C796002x1.LIZIZ) {
            if (sequenceConfig.getItemConfig().getScenes().contains(sceneFilterTiming.LJ()) && (timingConfig = sequenceConfig.getTimingConfig()) != null && (timingType = timingConfig.getTimingType()) != null && timingType.contains(Integer.valueOf(sceneFilterTiming.LIZ()))) {
                hashSet.add(sequenceConfig.getKey());
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS832S0100000_1.l0;
        StringBuilder sb = new StringBuilder();
        for (String str : StringsKt__StringsKt.split$default((CharSequence) ECMallFeed.LJIIJ(eCMallFeed, true, 4), new String[]{"."}, false, 0, 6, (Object) null)) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "a", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "b", false, 2, null)) {
                sb.append(str);
                sb.append(".");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$295(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Lazy lazy = TabLandGuideStrategy.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS832S0100000_1.l0).element;
        if (str != null && str.length() != 0 && C13K4.LIZIZ(str) && !Intrinsics.areEqual(str, "homepage_hot")) {
            try {
                TabLandGuideStrategy.LJIILLIIL("updateTabLandGuideShowAfterTabEnter for tabid = ".concat(str));
                ((Map) TabLandGuideStrategy.LJII.getValue()).put(str, Long.valueOf(System.currentTimeMillis()));
                TabLandGuideStrategy.LJIJJ(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.tab8", "utablan1gusaftaben", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(O.C("Try exception occur ", e.getMessage()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ViewGroup) aLambdaS832S0100000_1.l0, R.id._001_res_0x7f0aafb9);
        if (viewGroup == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS832S0100000_1.l0).getContext()), R.layout.__res_0x7f0d15ee, (ViewGroup) aLambdaS832S0100000_1.l0, true), R.id._001_res_0x7f0aafb9);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        viewGroup.setBackground(ResourcesCompat.getDrawable(((ViewGroup) aLambdaS832S0100000_1.l0).getContext().getResources(), R.drawable.__res_0x7f0824f5, null));
        return viewGroup;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        boolean z;
        float fDip2Px;
        Context context = ((View) aLambdaS832S0100000_1.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i = C08D7.LIZ;
        if ((C08D7.LIZ & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Map<Float, Float> map = C08D7.LIZIZ;
            Float f = (Float) ((LinkedHashMap) map).get(Float.valueOf(3.0f));
            if (f != null) {
                fDip2Px = f.floatValue();
            } else {
                fDip2Px = UIUtils.dip2Px(context, 3.0f);
                map.put(Float.valueOf(3.0f), Float.valueOf(fDip2Px));
            }
        } else {
            fDip2Px = UIUtils.dip2Px(context, 3.0f);
        }
        return Integer.valueOf((int) fDip2Px);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$325(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Activity currentActivity;
        boolean z;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.isAppBackground() || (currentActivity = appMonitor.getCurrentActivity()) == null) {
            return "null";
        }
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS832S0100000_1.l0;
        if (currentActivity instanceof FragmentActivity) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ((FragmentActivity) currentActivity);
            boolean z2 = true;
            if (abstractC21647719h2LIZ.isCurrentPager("page_feed") && abstractC21647719h2LIZ.gl1() != null && Intrinsics.areEqual(abstractC21647719h2LIZ.j, "USER")) {
                z = true;
            } else {
                z = false;
            }
            if (!abstractC21647719h2LIZ.isCurrentPager("page_profile") || abstractC21647719h2LIZ.gl1() == null) {
                z2 = false;
            }
            if (z || z2) {
                return "personal_tab";
            }
        }
        return (String) objectRef.element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int i;
        int screenWidth = UIUtils.getScreenWidth(((UIParams) aLambdaS832S0100000_1.l0).LIZ);
        if (screenWidth < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 516, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            i = screenWidth - (UIParams.LJ * 2);
        } else {
            i = (int) (screenWidth * 0.6d);
        }
        UIParams uIParams = (UIParams) aLambdaS832S0100000_1.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardMaxWidth: result=");
        sb.append(i);
        sb.append(", screenWidth=");
        sb.append(screenWidth);
        StringBuilderCache.release(sb);
        uIParams.getClass();
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FpsRecyclerView fpsRecyclerView = (FpsRecyclerView) aLambdaS832S0100000_1.l0;
        float f = 16;
        fpsRecyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        FpsRecyclerView fpsRecyclerView = (FpsRecyclerView) aLambdaS832S0100000_1.l0;
        float f = 16;
        fpsRecyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int screenWidth = UIUtils.getScreenWidth((Context) aLambdaS832S0100000_1.l0);
        if (screenWidth <= 0) {
            return 0;
        }
        return Integer.valueOf((screenWidth - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final View view = ((C1173530gXE) aLambdaS832S0100000_1.l0).d;
        Intrinsics.checkNotNullParameter(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) ViewGroup.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) ViewGroup.SCALE_Y, 0.5f, 1.0f));
        animatorSet.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03jW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03jY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                view.setVisibility(0);
            }
        });
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        final View view = ((C1173530gXE) aLambdaS832S0100000_1.l0).d;
        Intrinsics.checkNotNullParameter(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) ViewGroup.SCALE_X, 1.0f, 0.5f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) ViewGroup.SCALE_Y, 1.0f, 0.5f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03jX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03jG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                view.setVisibility(4);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
        });
        return animatorSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationCreatePanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f060318)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationCreatePanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f060319)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationCreatePanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f06031a)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationCreatePanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f06031b)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationCreatePanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f06031c))});
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationLoraCustomPanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f06031d)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationLoraCustomPanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f06031e)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationLoraCustomPanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f06031f)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationLoraCustomPanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f060320)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AICreationLoraCustomPanelScene) aLambdaS832S0100000_1.l0).requireSceneContext(), R.color.__res_0x7f060321))});
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        String strLIZJ;
        JSONObject jSONObjectLJJIIJZLJL;
        Map map;
        InflowTopicBottomBarSchemaConfig inflowTopicBottomBarSchemaConfig = ((GeneralSearchTopicFragmentPanel) aLambdaS832S0100000_1.l0).T2;
        if (inflowTopicBottomBarSchemaConfig != null && (strLIZJ = inflowTopicBottomBarSchemaConfig.LIZJ()) != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(strLIZJ)) != null && (map = MapsKt__MapsKt.toMap(CommonUtilsKt.LJII(jSONObjectLJJIIJZLJL))) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            return linkedHashMap;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        String string;
        JSONObject jSONObjectLJJIIJZLJL;
        Map map;
        Bundle bundle = ((GeneralSearchTopicFragmentPanel) aLambdaS832S0100000_1.l0).C2;
        if (bundle != null && (string = bundle.getString("inner_ugc_extra_track_params")) != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(string)) != null && (map = MapsKt__MapsKt.toMap(CommonUtilsKt.LJII(jSONObjectLJJIIJZLJL))) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            return linkedHashMap;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        DuxTextView duxTextView = new DuxTextView(new ContextThemeWrapper((Context) aLambdaS832S0100000_1.l0, R.style.__res_0x7f120720), null, 0);
        Context context = (Context) aLambdaS832S0100000_1.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new FrameLayout.LayoutParams(-1, context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070aee)));
        duxTextView.setGravity(17);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary));
        duxTextView.setText(R.string.__res_0x7f116229);
        return duxTextView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewGroup viewGroup;
        ((TabKitDialogFragment) aLambdaS832S0100000_1.l0).hasAddDebugTag = true;
        TextView textView = new TextView(((TabKitDialogFragment) aLambdaS832S0100000_1.l0).getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, C357840Dtj.LIZIZ(16));
        marginLayoutParams.topMargin = C357840Dtj.LIZIZ(37);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        textView.setText(textView.getContext().getString(R.string.__res_0x7f11296c));
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-12303292);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        View view = ((TabKitDialogFragment) aLambdaS832S0100000_1.l0).getView();
        if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
            viewGroup.addView(textView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        List listPlus;
        if (((ToolSingleCreationFixAnr.Config) ToolSingleCreationFixAnr.LIZIZ.getValue()).getFixEffectBlackList()) {
            listPlus = CollectionsKt___CollectionsKt.plus((Collection) EditPageSupportSlideEffectForceFilterList.LIZIZ.getValue(), (Iterable) ((EffectFilterRegistry) aLambdaS832S0100000_1.l0).LIZ);
        } else {
            Lazy lazy = EditPageSupportSlideEffectForceFilterList.LIZ;
            String str = "";
            String stringValue = ABManager.getInstance().getStringValue(true, "edit_page_support_slide_effect_force_filter_list", 31744, "");
            if (stringValue != null && stringValue.length() != 0) {
                str = stringValue;
            }
            listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)), (Iterable) ((EffectFilterRegistry) aLambdaS832S0100000_1.l0).LIZ);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Boolean.TRUE);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        if (((SinglePageDebugTsView) aLambdaS832S0100000_1.l0).getMStatusView().getParent() == null) {
            SinglePageDebugTsView singlePageDebugTsView = (SinglePageDebugTsView) aLambdaS832S0100000_1.l0;
            singlePageDebugTsView.addView(singlePageDebugTsView.getMStatusView(), new LinearLayout.LayoutParams(-1, -2));
        }
        ((SinglePageDebugTsView) aLambdaS832S0100000_1.l0).setVisibility(0);
        ((SinglePageDebugTsView) aLambdaS832S0100000_1.l0).getMStatusView().setText(String.valueOf(System.currentTimeMillis()));
        final SinglePageDebugTsView singlePageDebugTsView2 = (SinglePageDebugTsView) aLambdaS832S0100000_1.l0;
        BdpPool.postMain((LifecycleOwner) null, 16L, new Runnable() { // from class: com.tt.miniapp.page.SinglePageDebugTsView$updateTimestamp$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                singlePageDebugTsView2.updateTimestamp();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        if (((HashMap) ((PathConfig) aLambdaS832S0100000_1.l0).LJII.getValue()).isEmpty()) {
            return Boolean.FALSE;
        }
        Iterator it = ((HashMap) ((PathConfig) aLambdaS832S0100000_1.l0).LJII.getValue()).entrySet().iterator();
        while (it.hasNext()) {
            if (((Map.Entry) it.next()).getValue() == null) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        int iLIZIZ = (int) C2198208cb.LIZIZ((Context) aLambdaS832S0100000_1.l0, 40.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLIZIZ, iLIZIZ);
        Context context = (Context) aLambdaS832S0100000_1.l0;
        int iLIZIZ2 = (int) C2198208cb.LIZIZ(context, 44.0f);
        layoutParams.setMargins(0, (int) C2198208cb.LIZIZ(context, 30.0f), iLIZIZ2, 0);
        layoutParams.setMarginStart(0);
        layoutParams.setMarginEnd(iLIZIZ2);
        C10949049w c10949049w = new C10949049w((Context) aLambdaS832S0100000_1.l0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10949049w, layoutParams);
        c10949049w.setGravity(17);
        c10949049w.setTextSize(1, 18.0f);
        c10949049w.setVisibility(8);
        return c10949049w;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ISequenceItemProviderService.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_service_ISequenceItemProviderService = MonsterSingleTon.com_ss_android_ugc_aweme_feed_service_ISequenceItemProviderService(true);
        if (setCom_ss_android_ugc_aweme_feed_service_ISequenceItemProviderService != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS832S0100000_1.l0;
            Iterator it = setCom_ss_android_ugc_aweme_feed_service_ISequenceItemProviderService.iterator();
            while (it.hasNext()) {
                for (C809502zC c809502zC : ((ISequenceItemProviderService) it.next()).LIZ()) {
                    concurrentHashMap.put(c809502zC.LIZ, new SequenceItemProviderWrapper(c809502zC.LIZIZ));
                }
            }
        }
        SequenceStatisticsCenter sequenceStatisticsCenter = SequenceStatisticsCenter.a;
        Collection collectionValues = SequenceStatisticsCenter.LIZJ().values();
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) aLambdaS832S0100000_1.l0;
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            for (C809502zC c809502zC2 : ((InterfaceC888303Sk) it2.next()).LIZ()) {
                concurrentHashMap2.put(c809502zC2.LIZ, new SequenceItemProviderWrapper(c809502zC2.LIZIZ));
            }
        }
        String[] strArr = (String[]) SequenceProviderBlockList.LIZIZ.getValue();
        ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) aLambdaS832S0100000_1.l0;
        for (String str : strArr) {
            concurrentHashMap3.remove(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        JSONObject kVData;
        Pair pair;
        Lazy lazy = PitayaFeatureGetOpt.LIZ;
        IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        if (featureCore == null) {
            pair = new Pair(null, 1);
        } else {
            if (((Boolean) PitayaFeatureGetOpt.LIZ.getValue()).booleanValue()) {
                kVData = featureCore.createInMemoryKVStore("douyin_clientai_cloud_feature").getKVData();
            } else {
                kVData = featureCore.createKVStore("douyin_clientai_cloud_feature").getKVData();
            }
            pair = new Pair(kVData, 0);
        }
        if (pair.getFirst() == null) {
            int iIntValue = ((Number) pair.getSecond()).intValue();
            C03B3 c03b3 = C03B3.LIZ;
            if (C03B3.LIZJ) {
                C03B2 c03b2 = C03B3.LIZIZ;
                c03b2.getClass();
                c03b2.LIZJ("/aweme/v2/feed/").LIZLLL = iIntValue;
            }
        }
        JSONObject jSONObject = (JSONObject) pair.getFirst();
        if (jSONObject == null) {
            return null;
        }
        ExtKt.merge((JSONObject) aLambdaS832S0100000_1.l0, jSONObject, false);
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            hashSet.add(itKeys.next());
        }
        C03B3 c03b32 = C03B3.LIZ;
        if (C03B3.LIZJ) {
            C03B2 c03b22 = C03B3.LIZIZ;
            c03b22.getClass();
            c03b22.LIZJ("/aweme/v2/feed/").LIZIZ.addAll(hashSet);
            C03B2 c03b23 = C03B3.LIZIZ;
            c03b23.getClass();
            c03b23.LIZJ("/aweme/v2/feed/").LIZJ.addAll(hashSet);
        }
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ImageView imageView = new ImageView(QPresenterKt.getActivity((AiInputAlterAreaPresenter) aLambdaS832S0100000_1.l0));
        AiInputAlterAreaPresenter aiInputAlterAreaPresenter = (AiInputAlterAreaPresenter) aLambdaS832S0100000_1.l0;
        float f = 28;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 8388691;
        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.bottomMargin = aiInputAlterAreaPresenter.j;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(QPresenterKt.getActivity(aiInputAlterAreaPresenter), R.color.__res_0x7f060049));
        gradientDrawable.setStroke(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(QPresenterKt.getActivity(aiInputAlterAreaPresenter), R.color.__res_0x7f060291));
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.__res_0x7f08039a);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        imageView.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
        return imageView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        boolean zAreEqual;
        C04CS<InterfaceC1107500eoj> c04cs;
        WeakReference<FragmentActivity> weakReference;
        FragmentActivity fragmentActivity;
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        CoinPendantView coinPendantView;
        Function0<? extends InterfaceC1107500eoj> function0;
        C04CS<InterfaceC1107500eoj> c04cs2 = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZJ;
        if (c04cs2 != null) {
            zAreEqual = Intrinsics.areEqual(c04cs2.LJ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            ViewGroup viewGroup = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZ.g;
            if (viewGroup != null) {
                MutliScenceManager mutliScenceManager = (MutliScenceManager) aLambdaS832S0100000_1.l0;
                C04CP c04cp = mutliScenceManager.LIZ.U;
                if (c04cp != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c04cp);
                    CampaignLogger.INSTANCE.i("MutliScenceManager", "rootView remove mDeleteBgView");
                    mutliScenceManager.LIZ.U = null;
                }
            }
        } else {
            C04CS<InterfaceC1107500eoj> c04cs3 = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZJ;
            if (c04cs3 != null && Intrinsics.areEqual(c04cs3.LJ(), Boolean.FALSE) && (c04cs = ((MutliScenceManager) aLambdaS832S0100000_1.l0).LIZJ) != null && (weakReference = c04cs.LJI) != null && (fragmentActivity = weakReference.get()) != null) {
                MutliScenceManager mutliScenceManager2 = (MutliScenceManager) aLambdaS832S0100000_1.l0;
                if (mutliScenceManager2.LIZ.U != null) {
                    View viewFindViewById = fragmentActivity.findViewById(android.R.id.content);
                    Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) viewFindViewById, mutliScenceManager2.LIZ.U);
                    CampaignLogger.INSTANCE.i("MutliScenceManager", "activity remove mDeleteBgView");
                    mutliScenceManager2.LIZ.U = null;
                }
            }
        }
        MutliScenceManager mutliScenceManager3 = (MutliScenceManager) aLambdaS832S0100000_1.l0;
        mutliScenceManager3.LJIIJ = false;
        CoinPendantManager coinPendantManager = mutliScenceManager3.LIZ;
        if (coinPendantManager != null && (function0 = coinPendantManager.f13764J) != null) {
            interfaceC1107500eojInvoke = function0.invoke();
        } else {
            interfaceC1107500eojInvoke = null;
        }
        if ((interfaceC1107500eojInvoke instanceof CoinPendantView) && (coinPendantView = (CoinPendantView) interfaceC1107500eojInvoke) != null) {
            coinPendantView.setDragListener(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        Integer numValueOf;
        AnimatorSet animatorSet;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissBubble visibility: ");
        ConstraintLayout expandBubbleLayout = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandBubbleLayout();
        if (expandBubbleLayout != null) {
            numValueOf = Integer.valueOf(expandBubbleLayout.getVisibility());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        campaignLogger.i("CoinPendantView", StringBuilderCache.release(sb));
        ConstraintLayout expandBubbleLayout2 = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandBubbleLayout();
        if (expandBubbleLayout2 != null && expandBubbleLayout2.getVisibility() == 0) {
            ConstraintLayout expandBubbleLayout3 = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandBubbleLayout();
            if (expandBubbleLayout3 != null) {
                expandBubbleLayout3.setVisibility(8);
            }
            ((CoinPendantView) aLambdaS832S0100000_1.l0).LJIJJ();
            CoinAnimatorHelper coinAnimatorHelper = ((CoinPendantView) aLambdaS832S0100000_1.l0).I;
            if (coinAnimatorHelper != null && (animatorSet = coinAnimatorHelper.f13763t) != null) {
                animatorSet.cancel();
            }
        }
        C04CE c04ce = C04CE.LIZIZ;
        if (!c04ce.showCenterInExpand() && !c04ce.showNoCloseInPreCenter()) {
            ImageView expandCloseBtn = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandCloseBtn();
            if (expandCloseBtn != null) {
                expandCloseBtn.setVisibility(0);
            }
        } else {
            campaignLogger.i("CoinPendantView", "dismissBubble expandCloseBtn do nothing");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        if (((UIParam) aLambdaS832S0100000_1.l0).LJII()) {
            ((UIParam) aLambdaS832S0100000_1.l0).LJIIIIZZ("calculateCardSize: 高度足够，依赖屏幕宽度来计算卡片宽高");
            double dIntValue = (((((Number) ((UIParam) aLambdaS832S0100000_1.l0).LJIIIZ.getValue()).intValue() - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) / 3.0d) / 0.752d;
            double dIntValue2 = ((Number) ((UIParam) aLambdaS832S0100000_1.l0).LJIIJ.getValue()).intValue() + dIntValue;
            Pair pair = new Pair(Integer.valueOf(((Number) ((UIParam) aLambdaS832S0100000_1.l0).LJIIIZ.getValue()).intValue()), Integer.valueOf((int) dIntValue2));
            UIParam uIParam = (UIParam) aLambdaS832S0100000_1.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculateCardSize: awemeCoverHeight=");
            sb.append(dIntValue);
            sb.append(", cardHeight=");
            sb.append(dIntValue2);
            sb.append(", pair=");
            sb.append(pair);
            uIParam.LJIIIIZZ(StringBuilderCache.release(sb));
            return pair;
        }
        ((UIParam) aLambdaS832S0100000_1.l0).LJIIIIZZ("calculateCardSize: 宽度足够，依赖屏幕高度来计算卡片宽高");
        int iLIZJ = ((((UIParam) aLambdaS832S0100000_1.l0).LIZJ() - UIParam.LJIIZILJ) - UIParam.LJIJ) - ((Number) ((UIParam) aLambdaS832S0100000_1.l0).LJIIJ.getValue()).intValue();
        double dRoundToInt = (iLIZJ * 0.752d * 3) + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2) + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2);
        Pair pair2 = new Pair(Integer.valueOf((int) dRoundToInt), Integer.valueOf(((UIParam) aLambdaS832S0100000_1.l0).LIZJ()));
        UIParam uIParam2 = (UIParam) aLambdaS832S0100000_1.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("calculateCardSize: awemeCoverHeight=");
        sb2.append(iLIZJ);
        sb2.append(", cardAndBtnMaxHeight=");
        sb2.append(uIParam2.LIZJ());
        sb2.append(", cardWidth=");
        sb2.append(dRoundToInt);
        uIParam2.LJIIIIZZ(StringBuilderCache.release(sb2));
        return pair2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        View tabView;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FloatInteractionPresenter floatInteractionPresenter = (FloatInteractionPresenter) aLambdaS832S0100000_1.l0;
        final ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(floatInteractionPresenter, 263);
        View viewRootView = floatInteractionPresenter.getQContext().getUiManager().rootView();
        viewRootView.setPivotX(viewRootView.getWidth() / 2.0f);
        float f = 6;
        viewRootView.setPivotY(viewRootView.getHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (tabView = bottomTabAbility.getTabView("homepage_home")) != null && tabView.getWidth() > 0 && 1 != 0) {
            float right = (tabView.getRight() - tabView.getLeft()) / 2.0f;
            ViewGroup.LayoutParams layoutParams = viewRootView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                i = marginLayoutParams.leftMargin;
            } else {
                i = 0;
            }
            viewRootView.setPivotX(right - i);
            viewRootView.setPivotY(viewRootView.getHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewRootView, "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewRootView, "scaleY", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewRootView, "alpha", 1.0f, 0.0f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        if (RomUtils.isMiuiRom()) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(viewRootView, 102));
        }
        objectAnimatorOfFloat3.setInterpolator(new InterpolatorC827910WTa(0.65f, 0.0f, 0.35f, 1.0f));
        animatorSet.setInterpolator(new InterpolatorC827910WTa(0.33f, 1.0f, 0.68f, 1.0f));
        animatorSet.setDuration(350L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, valueAnimatorOfInt);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03Zf
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                aLambdaS877S0100000_46.invoke();
            }
        });
        animatorSet.start();
        floatInteractionPresenter.f = animatorSet;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        boolean z;
        Integer numLIZJ;
        C1107680ep1 c1107680ep1LIZIZ;
        Object obj;
        int iLIZ;
        int iLJIIIIZZ;
        View view;
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        CoinPendantView coinPendantView;
        InterfaceC1107500eoj interfaceC1107500eojInvoke2;
        CoinPendantView coinPendantView2;
        C1107680ep1 c1107680ep1LIZIZ2;
        Integer numLIZJ2;
        C1107600eot c1107600eot = ((CoinPendantManager) aLambdaS832S0100000_1.l0).e;
        if (c1107600eot != null && (c1107680ep1LIZIZ2 = c1107600eot.LIZIZ()) != null && (numLIZJ2 = c1107680ep1LIZIZ2.LIZJ()) != null && numLIZJ2.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z || C04CE.LIZIZ.eventHelper().LJII()) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reopenPendant not show, delInteractionStyle=");
            C1107600eot c1107600eot2 = ((CoinPendantManager) aLambdaS832S0100000_1.l0).e;
            if (c1107600eot2 != null && (c1107680ep1LIZIZ = c1107600eot2.LIZIZ()) != null) {
                numLIZJ = c1107680ep1LIZIZ.LIZJ();
            } else {
                numLIZJ = null;
            }
            sb.append(numLIZJ);
            sb.append(", showOtherBubble=");
            sb.append(C04CE.LIZIZ.eventHelper().LJII());
            campaignLogger.i("CoinManager", StringBuilderCache.release(sb));
            ((CoinPendantManager) aLambdaS832S0100000_1.l0).W = false;
        }
        CoinPendantManager coinPendantManager = (CoinPendantManager) aLambdaS832S0100000_1.l0;
        if (coinPendantManager.W) {
            coinPendantManager.W = false;
            CampaignLogger.INSTANCE.i("CoinManager", "show reopen bubble");
            Function0<? extends InterfaceC1107500eoj> function0 = ((CoinPendantManager) aLambdaS832S0100000_1.l0).f13764J;
            if (function0 != null) {
                interfaceC1107500eojInvoke2 = function0.invoke();
            } else {
                interfaceC1107500eojInvoke2 = null;
            }
            if ((interfaceC1107500eojInvoke2 instanceof CoinPendantView) && (coinPendantView2 = (CoinPendantView) interfaceC1107500eojInvoke2) != null) {
                coinPendantView2.LJJIIZI();
            }
        }
        if (CoinHideManager.LIZIZ) {
            CoinHideManager.LIZIZ = false;
            CampaignLogger.INSTANCE.i("CoinPendantManager", "changePendantToEdge");
            Function0<? extends InterfaceC1107500eoj> function02 = ((CoinPendantManager) aLambdaS832S0100000_1.l0).f13764J;
            if (function02 != null) {
                interfaceC1107500eojInvoke = function02.invoke();
            } else {
                interfaceC1107500eojInvoke = null;
            }
            if ((interfaceC1107500eojInvoke instanceof CoinPendantView) && (coinPendantView = (CoinPendantView) interfaceC1107500eojInvoke) != null) {
                coinPendantView.changePendantStatus(1, "snackbar");
            }
        }
        C1039703vE.LIZ.getClass();
        Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (!(obj2 instanceof InterfaceC1102404Ct)) {
            obj2 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj2;
        if (interfaceC1103330ei0 != null) {
            interfaceC1103330ei0.setValue(Boolean.TRUE);
        }
        C04CE c04ce = C04CE.LIZIZ;
        c04ce.notifyDYCoinVisible(true);
        Function0<? extends InterfaceC1107500eoj> function03 = ((CoinPendantManager) aLambdaS832S0100000_1.l0).f13764J;
        if (function03 != null && (obj = (InterfaceC1107500eoj) function03.invoke()) != null) {
            CoinPendantManager coinPendantManager2 = (CoinPendantManager) aLambdaS832S0100000_1.l0;
            if ((obj instanceof View) && (view = (View) obj) != null) {
                UIUtils.setViewVisibility(view, 0);
                if (!coinPendantManager2.Z) {
                    coinPendantManager2.Z = true;
                    EventBusWrapper.post(new Object() { // from class: X.04Cu
                    });
                }
            }
            if ((obj instanceof FloatViewLayout) && !c04ce.eventHelper().LJII()) {
                FloatViewLayout floatViewLayout = (FloatViewLayout) obj;
                Pair pairLJ = C1130480fPn.LJ(floatViewLayout, floatViewLayout.getFloatViewConfig(), null);
                float fFloatValue = ((Number) pairLJ.getFirst()).floatValue();
                InterfaceC1102104Cq interfaceC1102104Cq = floatViewLayout.f;
                if (interfaceC1102104Cq != null) {
                    iLIZ = interfaceC1102104Cq.LIZ();
                } else {
                    iLIZ = 0;
                }
                Float fValueOf = Float.valueOf(fFloatValue + iLIZ);
                float fFloatValue2 = ((Number) pairLJ.getSecond()).floatValue();
                InterfaceC1102104Cq interfaceC1102104Cq2 = floatViewLayout.f;
                if (interfaceC1102104Cq2 != null) {
                    iLJIIIIZZ = interfaceC1102104Cq2.LJIIIIZZ(TuplesKt.to(pairLJ.getFirst(), pairLJ.getSecond()));
                } else {
                    iLJIIIIZZ = 0;
                }
                Pair<Float, Float> pair = TuplesKt.to(fValueOf, Float.valueOf(fFloatValue2 + iLJIIIIZZ));
                if (pair.getFirst().floatValue() != floatViewLayout.getX() || pair.getSecond().floatValue() != floatViewLayout.getY()) {
                    floatViewLayout.LJIILL(pair).start();
                }
            }
        }
        CampaignLogger.INSTANCE.d("CoinManager", "showCoin");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(ALambdaS832S0100000_1 aLambdaS832S0100000_1) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ConstraintLayout expandBubbleLayout = ((CoinPendantView) aLambdaS832S0100000_1.l0).getExpandBubbleLayout();
        if (expandBubbleLayout != null) {
            CoinPendantView coinPendantView = (CoinPendantView) aLambdaS832S0100000_1.l0;
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyBubbleForFloatingState: ");
            sb.append(coinPendantView.getCurrentFloatingState());
            campaignLogger.i("CoinPendantView", StringBuilderCache.release(sb));
            TextView expandTitleView = coinPendantView.getExpandTitleView();
            ViewGroup.LayoutParams layoutParams6 = null;
            if (expandTitleView != null) {
                layoutParams = expandTitleView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                TextView expandSubTitleView = coinPendantView.getExpandSubTitleView();
                if (expandSubTitleView != null) {
                    layoutParams2 = expandSubTitleView.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                    ViewGroup.LayoutParams layoutParams7 = expandBubbleLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams7;
                    View expandContainer = coinPendantView.getExpandContainer();
                    if (expandContainer != null) {
                        layoutParams3 = expandContainer.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) layoutParams3;
                    TextView expandTitleView2 = coinPendantView.getExpandTitleView();
                    if (expandTitleView2 != null) {
                        layoutParams4 = expandTitleView2.getLayoutParams();
                    } else {
                        layoutParams4 = null;
                    }
                    ConstraintLayout.LayoutParams layoutParams9 = (ConstraintLayout.LayoutParams) layoutParams4;
                    TextView expandSubTitleView2 = coinPendantView.getExpandSubTitleView();
                    if (expandSubTitleView2 != null) {
                        layoutParams5 = expandSubTitleView2.getLayoutParams();
                    } else {
                        layoutParams5 = null;
                    }
                    ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams5;
                    int currentFloatingState = coinPendantView.getCurrentFloatingState();
                    if (currentFloatingState != 1) {
                        if (currentFloatingState == 2) {
                            marginLayoutParams.setMarginStart(0);
                            Context context = expandBubbleLayout.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            marginLayoutParams.setMarginEnd((int) C975103ko.LIZ(context, 18.0f));
                            if (layoutParams8 != null) {
                                layoutParams8.gravity = 8388613;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandBubbleLayout, marginLayoutParams);
                            View expandContainer2 = coinPendantView.getExpandContainer();
                            if (expandContainer2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandContainer2, layoutParams8);
                            }
                            if (layoutParams9 != null) {
                                layoutParams9.startToStart = -1;
                                layoutParams9.endToEnd = 0;
                            }
                            if (layoutParams10 != null) {
                                layoutParams10.startToStart = -1;
                                layoutParams10.endToEnd = 0;
                            }
                            TextView expandTitleView3 = coinPendantView.getExpandTitleView();
                            if (expandTitleView3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandTitleView3, layoutParams9);
                            }
                            TextView expandSubTitleView3 = coinPendantView.getExpandSubTitleView();
                            if (expandSubTitleView3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandSubTitleView3, layoutParams10);
                            }
                            ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(coinPendantView, 546));
                            LinearLayout pendantBusinessContainer$coin_release = coinPendantView.getPendantBusinessContainer$coin_release();
                            if (pendantBusinessContainer$coin_release != null) {
                                layoutParams6 = pendantBusinessContainer$coin_release.getLayoutParams();
                            }
                            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) layoutParams6;
                            if (layoutParams11 != null) {
                                layoutParams11.gravity = 8388613;
                            }
                            LinearLayout pendantBusinessContainer$coin_release2 = coinPendantView.getPendantBusinessContainer$coin_release();
                            if (pendantBusinessContainer$coin_release2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(pendantBusinessContainer$coin_release2, layoutParams11);
                            }
                            LinearLayout pendantBusinessContainer$coin_release3 = coinPendantView.getPendantBusinessContainer$coin_release();
                            if (pendantBusinessContainer$coin_release3 != null) {
                                pendantBusinessContainer$coin_release3.setGravity(5);
                            }
                            LinearLayout pendantBusinessContainer$coin_release4 = coinPendantView.getPendantBusinessContainer$coin_release();
                            if (pendantBusinessContainer$coin_release4 != null) {
                                pendantBusinessContainer$coin_release4.setTranslationX(0.0f);
                            }
                            ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(coinPendantView, 547));
                        }
                    } else {
                        Context context2 = expandBubbleLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        marginLayoutParams.setMarginStart((int) C975103ko.LIZ(context2, 10.0f));
                        marginLayoutParams.setMarginEnd(0);
                        if (layoutParams8 != null) {
                            layoutParams8.gravity = 8388611;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandBubbleLayout, marginLayoutParams);
                        View expandContainer3 = coinPendantView.getExpandContainer();
                        if (expandContainer3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandContainer3, layoutParams8);
                        }
                        if (layoutParams9 != null) {
                            layoutParams9.startToStart = 0;
                            layoutParams9.endToEnd = -1;
                        }
                        if (layoutParams10 != null) {
                            layoutParams10.startToStart = 0;
                            layoutParams10.endToEnd = -1;
                        }
                        TextView expandTitleView4 = coinPendantView.getExpandTitleView();
                        if (expandTitleView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandTitleView4, layoutParams9);
                        }
                        TextView expandSubTitleView4 = coinPendantView.getExpandSubTitleView();
                        if (expandSubTitleView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandSubTitleView4, layoutParams10);
                        }
                        ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(coinPendantView, 544));
                        LinearLayout pendantBusinessContainer$coin_release5 = coinPendantView.getPendantBusinessContainer$coin_release();
                        if (pendantBusinessContainer$coin_release5 != null) {
                            layoutParams6 = pendantBusinessContainer$coin_release5.getLayoutParams();
                        }
                        FrameLayout.LayoutParams layoutParams12 = (FrameLayout.LayoutParams) layoutParams6;
                        if (layoutParams12 != null) {
                            layoutParams12.gravity = 8388611;
                        }
                        LinearLayout pendantBusinessContainer$coin_release6 = coinPendantView.getPendantBusinessContainer$coin_release();
                        if (pendantBusinessContainer$coin_release6 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(pendantBusinessContainer$coin_release6, layoutParams12);
                        }
                        LinearLayout pendantBusinessContainer$coin_release7 = coinPendantView.getPendantBusinessContainer$coin_release();
                        if (pendantBusinessContainer$coin_release7 != null) {
                            pendantBusinessContainer$coin_release7.setGravity(3);
                        }
                        LinearLayout pendantBusinessContainer$coin_release8 = coinPendantView.getPendantBusinessContainer$coin_release();
                        if (pendantBusinessContainer$coin_release8 != null) {
                            pendantBusinessContainer$coin_release8.setTranslationX(0.0f);
                        }
                        ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(coinPendantView, 545));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MemoriesBaseViewHolder memoriesBaseViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = memoriesBaseViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(LottieActionButton lottieActionButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = lottieActionButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(UnLoginCountDownBusinessOwner unLoginCountDownBusinessOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = unLoginCountDownBusinessOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(AiViewMoreActionPresenter aiViewMoreActionPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = aiViewMoreActionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(ImagesChooseCoverFragment imagesChooseCoverFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = imagesChooseCoverFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(CompilationDetailFragmentV2 compilationDetailFragmentV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = compilationDetailFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(MPFSettingDoneComponent mPFSettingDoneComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mPFSettingDoneComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS832S0100000_1(C855560XaZ c855560XaZ, int i) {
        super(0);
        this.$t = i;
        this.l0 = c855560XaZ;
    }
}
