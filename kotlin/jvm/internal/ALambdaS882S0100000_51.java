package kotlin.jvm.internal;

import X.AbstractC2346201Glz;
import X.AbstractC2347601GoF;
import X.AbstractC753930Tb2;
import X.C083I;
import X.C0DZ4;
import X.C0OJU;
import X.C0OP6;
import X.C0UC9;
import X.C0UCT;
import X.C0YSH;
import X.C1098190eZi;
import X.C1113960ez9;
import X.C1185050gpo;
import X.C1277620jF7;
import X.C1295400jhn;
import X.C1419180mvR;
import X.C1484910odS;
import X.C1511300pK1;
import X.C1553440qPz;
import X.C1561780qdR;
import X.C15FM;
import X.C183Q;
import X.C1901330zT6;
import X.C1907740zdR;
import X.C19921012qD;
import X.C1GLK;
import X.C1GN6;
import X.C1GNB;
import X.C1GXE;
import X.C1GXN;
import X.C1GXR;
import X.C1GXY;
import X.C1GYO;
import X.C1GZM;
import X.C1GZN;
import X.C1HBJ;
import X.C1HHJ;
import X.C1HHK;
import X.C1HLD;
import X.C1HLE;
import X.C1HOU;
import X.C1HPL;
import X.C1HPO;
import X.C1HQS;
import X.C1HR4;
import X.C1HWD;
import X.C207616165z;
import X.C2201991Azy;
import X.C2204708de;
import X.C2219541BnB;
import X.C2234608iT;
import X.C2263741DcH;
import X.C2269781Dm1;
import X.C2274291DtI;
import X.C2330211G3c;
import X.C2335081GLv;
import X.C2335721GOh;
import X.C2336001GPj;
import X.C2337771GWe;
import X.C2337951GWw;
import X.C2338071GXi;
import X.C2338221GXx;
import X.C2340481Gcl;
import X.C2340891GdQ;
import X.C2340901GdR;
import X.C2340921GdT;
import X.C2340931GdU;
import X.C2341011Gdc;
import X.C2341021Gdd;
import X.C2341111Gdm;
import X.C2341281Ge3;
import X.C2341291Ge4;
import X.C2342321Gfj;
import X.C2342331Gfk;
import X.C2342861Ggb;
import X.C2342871Ggc;
import X.C2343021Ggr;
import X.C2343031Ggs;
import X.C2343101Ggz;
import X.C2343291GhI;
import X.C2343301GhJ;
import X.C2343891GiG;
import X.C2344541GjJ;
import X.C2344691GjY;
import X.C2344871Gjq;
import X.C2345381Gkf;
import X.C2346411GmK;
import X.C2347221Gnd;
import X.C2347651GoK;
import X.C2347731GoS;
import X.C2347831Goc;
import X.C2348521Gpj;
import X.C2349741Grh;
import X.C2349801Grn;
import X.C2349941Gs1;
import X.C2349951Gs2;
import X.C2350161GsN;
import X.C2350191GsQ;
import X.C2353951GyU;
import X.C2357821HBh;
import X.C2359311HHa;
import X.C2359791HIw;
import X.C2360451HLk;
import X.C2361201HOh;
import X.C2361211HOi;
import X.C2361221HOj;
import X.C2361231HOk;
import X.C2361241HOl;
import X.C2361251HOm;
import X.C2361261HOn;
import X.C2361271HOo;
import X.C2361471HPi;
import X.C2361571HPs;
import X.C287070B6w;
import X.C332270Cta;
import X.C411330Fxo;
import X.C677150QaU;
import X.C758960Tj9;
import X.C779860Ubl;
import X.C844080Wx9;
import X.C857530Xdk;
import X.C952100am5;
import X.C953050anc;
import X.C953060and;
import X.HandlerC2357891HBo;
import X.InterfaceC1162304Zu;
import X.InterfaceC1511230pJu;
import X.InterfaceC1512505pI;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2321521FnH;
import X.InterfaceC2321571FnM;
import X.InterfaceC2346111Glq;
import X.InterfaceC2347751GoU;
import X.InterfaceC2347761GoV;
import X.InterfaceC2348861GqH;
import X.InterfaceC2350101GsH;
import X.InterfaceC2351151Gty;
import X.InterfaceC2362161HRz;
import X.InterfaceC771620U8n;
import X.ViewOnClickListenerC2360921HNf;
import Y.ACListenerS87S0100000_51;
import Y.ACallableS437S0100000_51;
import Y.AConsumerS138S0100000_51;
import Y.AObserverS277S0100000_51;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.adtracker.AdTrackerSDK;
import com.bytedance.android.ad.adtracker.daemon.C2SRule;
import com.bytedance.android.ad.poketto.util.LogExtra;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.buynow.BuyNowPrefetchPitayaJudger;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.yata.chain.event.EventContext;
import com.bytedance.android.ec.yata.store.core.YataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1$dispatch$dispatchBlock$1;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.view.MaxHeightFrameLayout;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.view.RoundFrameLayout;
import com.bytedance.android.ecom.arch.slice.render.SlcBackground;
import com.bytedance.android.ecom.arch.slice.style.SlcStyle;
import com.bytedance.android.live.browser.jsbridge.base.RevenueRequestStickerEffectStatusResultModel;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameEquipView;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameMoneyView;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameRoleView;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameWinView;
import com.bytedance.android.livesdk.gamesticker.layoutstrategy.LiveGameStickerLayoutStrategy;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameLiveView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameRoleView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameStickerView;
import com.bytedance.android.livesdk.livecommerce.dialog.ECEnterRoomCouponGrowDialog;
import com.bytedance.android.livesdk.livecommerce.dialog.ECExitRoomCouponGrowDialog;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryConfig;
import com.bytedance.android.livesdk.livecommerce.iron.category.enums.NativeCategoryId;
import com.bytedance.android.livesdk.livecommerce.iron.category.enums.NativeCategoryName;
import com.bytedance.android.livesdk.livecommerce.iron.category.enums.NativeCategoryTabIndex;
import com.bytedance.android.livesdk.livecommerce.iron.category.enums.NativeCategoryType;
import com.bytedance.android.livesdk.livecommerce.iron.category.enums.NativeCategoryUniqueIndex;
import com.bytedance.android.livesdk.livecommerce.iron.helper.IronAiClientPreloadPdpController;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.TitleSwitchHelperV2;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionLinearLayoutManager;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionRecyclerView;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.promotioncard.dynamic.dynamicslotcarry.enums.ABType;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListFragment;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams;
import com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListRefreshRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListHintBarPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListListingPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListRootPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.utils.instant.InstantAddOnFloorManager;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.subviewmodel.LivePromotionListAiClientViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$RelatedInfoId;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.android.livesdk.livecommerce.room.coupon.EnterRequestHandler;
import com.bytedance.android.livesdk.livecommerce.room.coupon.LocalEnterRoomInfoState;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ShoppingCart;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.webp.WebpAnimatedWidget;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shortcut.ShortCutWidget;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.widget.schedule.LiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomScene;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.android.marketing.sdk.impl.data.RitDataWrapper;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.HybridSettingManagerImplV2;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.bytedance.android.monitorV2.net.TTNetSettingRequestService;
import com.bytedance.android.monitorV2.util.ActivityUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.NavigationDataManager;
import com.bytedance.android.monitorV2.webview.WebViewDataManager;
import com.bytedance.android.monitorV2.webview.WebViewRootManager;
import com.bytedance.android.shopping.anchorv4.components.ScreenCaptureManager;
import com.bytedance.android.shopping.anchorv4.helper.shot.ECScreenshotWatcher;
import com.bytedance.android.shopping.ligo.container.event.LiveLigoListSlideEventData;
import com.bytedance.android.shopping.mall.LynxMallFragment;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.chain.TimeoutEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.motion.config.MotionGlobalAlgorithmSetting;
import com.bytedance.ies.motion.core.MotionDetector$iMotionSource$1;
import com.bytedance.ies.motion.core.RealSensor;
import com.bytedance.ies.motion.gesture.ShakeGestureReasonHelper;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController;
import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoFullScreenOperator;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.xelement.common.PlayerType;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.SingleSongPlaylist;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.AudioPlayerServiceImpl;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player.AudioPlayerController;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player.AudioPlayerListenerDispatcher;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player.MusicPlayerImpl;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin.PluginManager;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.queue.AudioQueueController;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.queue.AudioQueueListenerDispatcher;
import com.bytedance.ies.xelement.defaultimpl.player.impl.DefaultLynxAudioPlayer;
import com.bytedance.interaction.game.api.init.InteractionGameInitService;
import com.bytedance.interaction.game.api.preload.IGamePreloadService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter;
import com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter;
import com.bytedance.locallife.live.goodsshelves.manager.TopBrandLynxViewManager;
import com.bytedance.locallife.live.goodsshelves.topbar.creator.LynxTopBarCreator;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesListFragment;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeRoomLifecycleOwner;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.webx.monitor.jsb2.MonitorJSBListener;
import com.coremedia.iso.boxes.PerformerBox;
import com.facebook.drawee.view.DraweeView;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.net.EraseResultDagNet;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.ui.AbstractBackViewProxy;
import com.ss.android.ugc.aweme.closefriends.notes.MomentNotesCompatible;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.CommerceChallengeNestedLayout;
import com.ss.android.ugc.aweme.commercialize.track.TrackSDKHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixHotSpotFusionBottomBar;
import com.ss.android.ugc.aweme.discover.ui.NestedScrollingChildFrameLayout;
import com.ss.android.ugc.aweme.discover.ui.SearchNestedLayout;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeTriggerServiceImpl;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.widget.gamesticker.LivePreviewGameStickerWidgetV2;
import com.ss.android.ugc.aweme.feed.widget.gamesticker.layoutstategy.LivePreviewGameStickerLayoutStrategy;
import com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession;
import com.ss.android.ugc.aweme.hybrid.monitor.ReactNativeMonitorSession;
import com.ss.android.ugc.aweme.hybrid.monitor.UnitAbstractSession;
import com.ss.android.ugc.aweme.im.TypingLogRecord;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiListAdapter;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMGapTaskScheduler;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMGapTaskSchedulerSettings;
import com.ss.android.ugc.aweme.im.scheduler.fluency.TaskNode;
import com.ss.android.ugc.aweme.im.sdk.media.process.MediaProcessor;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaProcessDialogHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.BottomSheetNestedLayoutV2;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeAnchorViewWebpDelegate;
import com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeIconButton;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppPluginServiceImpl;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthSilentActivity;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity;
import com.ss.android.ugc.aweme.openplatform.ui.AuthHoldFragment;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthSilentViewModel;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsRecyclerPagerIndicator;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveService;
import com.ss.android.ugc.aweme.poi.virgo.TaskStatus;
import com.ss.android.ugc.aweme.profile.api.EnterpriseSupplementaryApi;
import com.ss.android.ugc.aweme.profile.viewmodel.EnterpriseSupplementaryViewModel;
import com.ss.android.ugc.aweme.qrcode.ecom.view.PermissionGuideView;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.qrcode.presenter.QRCodeScanPresenterV2;
import com.ss.android.ugc.aweme.qrcode.view.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.FloatableFloatGroup;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.StableFloatFloatGroup;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorPermissionChecker;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.widget.NewQuickShootRecordLayout;
import com.ss.android.ugc.aweme.social.edit.EditComposerSilentStickerParser;
import com.ss.android.ugc.aweme.social.gif.GifScene;
import com.ss.android.ugc.aweme.social.gif.QuickGifWidget;
import com.ss.android.ugc.aweme.social.modelparser.ModelSilentStickerParser;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendLayout;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendRelativeLayout;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.InfiniSlideEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceScene;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.CutPageMode;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$sceneActions$1$1;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$sceneActions$1$2;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture;
import com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.views.BottomSheetNestedLayout;
import com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask;
import com.ss.android.ugc.aweme.wechattask.DyliteGoldWechatTaskServiceImpl;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AwemeLiteFeedFissionStruct;
import com.tt.miniapp.cpu.JatoController;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.CompletableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ALambdaS882S0100000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C287070B6w c287070B6w, int i) {
        super(0);
        this.$t = i;
        this.l0 = c287070B6w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C1185050gpo c1185050gpo, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1185050gpo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C1419180mvR c1419180mvR, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1419180mvR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C1GLK c1glk, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1glk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2336001GPj c2336001GPj, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2336001GPj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2338071GXi c2338071GXi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2338071GXi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2342861Ggb c2342861Ggb, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2342861Ggb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2342871Ggc c2342871Ggc, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2342871Ggc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2343021Ggr c2343021Ggr, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2343021Ggr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2343031Ggs c2343031Ggs, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2343031Ggs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2343891GiG c2343891GiG, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2343891GiG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2346411GmK c2346411GmK, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2346411GmK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2347651GoK c2347651GoK, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2347651GoK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2348521Gpj c2348521Gpj, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2348521Gpj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2350191GsQ c2350191GsQ, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2350191GsQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2353951GyU c2353951GyU, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2353951GyU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2357821HBh c2357821HBh, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2357821HBh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C1HHK c1hhk, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1hhk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2359311HHa c2359311HHa, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2359311HHa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C1HLD c1hld, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1hld;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C1HLE c1hle, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1hle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C1HOU c1hou, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1hou;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2361211HOi c2361211HOi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2361211HOi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2361241HOl c2361241HOl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2361241HOl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2361251HOm c2361251HOm, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2361251HOm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2361261HOn c2361261HOn, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2361261HOn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C1HPL c1hpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1hpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2361471HPi c2361471HPi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2361471HPi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2361571HPs c2361571HPs, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2361571HPs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AlertDialog alertDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = alertDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AdTrackerSDK adTrackerSDK, int i) {
        super(0);
        this.$t = i;
        this.l0 = adTrackerSDK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2SRule c2SRule, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2SRule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(YataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1$dispatch$dispatchBlock$1 yataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1$dispatch$dispatchBlock$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = yataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1$dispatch$dispatchBlock$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(SlcStyle slcStyle, int i) {
        super(0);
        this.$t = i;
        this.l0 = slcStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LiveGameStickerLayoutStrategy liveGameStickerLayoutStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveGameStickerLayoutStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(T01GameStickerView t01GameStickerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = t01GameStickerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ECEnterRoomCouponGrowDialog eCEnterRoomCouponGrowDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCEnterRoomCouponGrowDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ECExitRoomCouponGrowDialog eCExitRoomCouponGrowDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCExitRoomCouponGrowDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(CategoryConfig categoryConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = categoryConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ECPromotionListHintBannerView eCPromotionListHintBannerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCPromotionListHintBannerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ECLivePerformanceMonitor eCLivePerformanceMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCLivePerformanceMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListFragment livePromotionListFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListPageAdapter livePromotionListPageAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListPageAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListRefreshRepository livePromotionListRefreshRepository, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListRefreshRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListHintBarPresenter livePromotionListHintBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListHintBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListListingPresenter livePromotionListListingPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListListingPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListRootPresenter livePromotionListRootPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListRootPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListCacheCenter livePromotionListCacheCenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListCacheCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListRepository livePromotionListRepository, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(InstantAddOnFloorManager instantAddOnFloorManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = instantAddOnFloorManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListViewModel livePromotionListViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePromotionListAiClientViewModel livePromotionListAiClientViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListAiClientViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(RealRoomController realRoomController, int i) {
        super(0);
        this.$t = i;
        this.l0 = realRoomController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(EntryController entryController, int i) {
        super(0);
        this.$t = i;
        this.l0 = entryController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(PromotionListController promotionListController, int i) {
        super(0);
        this.$t = i;
        this.l0 = promotionListController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LocalEnterRoomInfoState localEnterRoomInfoState, int i) {
        super(0);
        this.$t = i;
        this.l0 = localEnterRoomInfoState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ShoppingCart shoppingCart, int i) {
        super(0);
        this.$t = i;
        this.l0 = shoppingCart;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(WebpAnimatedWidget webpAnimatedWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = webpAnimatedWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ShortCutWidget shortCutWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortCutWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LiveWidgetLoadTaskScheduler liveWidgetLoadTaskScheduler, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveWidgetLoadTaskScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(IWidgetVisibilityControl iWidgetVisibilityControl, int i) {
        super(0);
        this.$t = i;
        this.l0 = iWidgetVisibilityControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(RitDataWrapper ritDataWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = ritDataWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(HybridEvent hybridEvent, int i) {
        super(0);
        this.$t = i;
        this.l0 = hybridEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(HybridSettingManagerImplV2 hybridSettingManagerImplV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = hybridSettingManagerImplV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LynxViewDataManager lynxViewDataManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxViewDataManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LynxViewNavigationDataManager lynxViewNavigationDataManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxViewNavigationDataManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(NavigationDataManager navigationDataManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = navigationDataManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(WebViewDataManager webViewDataManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = webViewDataManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ScreenCaptureManager screenCaptureManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = screenCaptureManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LynxMallFragment lynxMallFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxMallFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS882S0100000_51(PuppetValue puppetValue, PuppetValue<T> puppetValue2) {
        super(0);
        this.$t = puppetValue2;
        this.l0 = puppetValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(MotionDetector$iMotionSource$1 motionDetector$iMotionSource$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = motionDetector$iMotionSource$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(RealSensor realSensor, int i) {
        super(0);
        this.$t = i;
        this.l0 = realSensor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ShakeGestureReasonHelper shakeGestureReasonHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = shakeGestureReasonHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(EPPlayController ePPlayController, int i) {
        super(0);
        this.$t = i;
        this.l0 = ePPlayController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(VideoFullScreenOperator videoFullScreenOperator, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoFullScreenOperator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(EPVideoStateInquirer ePVideoStateInquirer, int i) {
        super(0);
        this.$t = i;
        this.l0 = ePVideoStateInquirer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(SingleSongPlaylist singleSongPlaylist, int i) {
        super(0);
        this.$t = i;
        this.l0 = singleSongPlaylist;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AudioPlayerServiceImpl audioPlayerServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioPlayerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AudioPlayerController audioPlayerController, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioPlayerController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(MusicPlayerImpl musicPlayerImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = musicPlayerImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AudioQueueController audioQueueController, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioQueueController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(DefaultLynxAudioPlayer defaultLynxAudioPlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = defaultLynxAudioPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifeGoodsAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifePagedGoodsAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(TopBrandLynxViewManager topBrandLynxViewManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = topBrandLynxViewManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LynxTopBarCreator lynxTopBarCreator, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxTopBarCreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(GoodsShelvesContentFragment goodsShelvesContentFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsShelvesContentFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(GoodsShelvesDialogFragment goodsShelvesDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsShelvesDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(GoodsShelvesListFragment goodsShelvesListFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsShelvesListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(GoodsShelvesPagingFragment goodsShelvesPagingFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsShelvesPagingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifeRoomLifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LiveLocalLifeViewModel liveLocalLifeViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifeViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LynxView lynxView, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(EraseResultDagNet eraseResultDagNet, int i) {
        super(0);
        this.$t = i;
        this.l0 = eraseResultDagNet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AbstractBackViewProxy abstractBackViewProxy, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractBackViewProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(CommerceChallengeNestedLayout commerceChallengeNestedLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = commerceChallengeNestedLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(SearchMixHotSpotFusionBottomBar searchMixHotSpotFusionBottomBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchMixHotSpotFusionBottomBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(SearchNestedLayout searchNestedLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchNestedLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePreviewGameStickerWidgetV2 livePreviewGameStickerWidgetV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePreviewGameStickerWidgetV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LivePreviewGameStickerLayoutStrategy livePreviewGameStickerLayoutStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePreviewGameStickerLayoutStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(H5MonitorSession h5MonitorSession, int i) {
        super(0);
        this.$t = i;
        this.l0 = h5MonitorSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ReactNativeMonitorSession reactNativeMonitorSession, int i) {
        super(0);
        this.$t = i;
        this.l0 = reactNativeMonitorSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(TypingLogRecord typingLogRecord, int i) {
        super(0);
        this.$t = i;
        this.l0 = typingLogRecord;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(DanmuEmojiEditDialog danmuEmojiEditDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = danmuEmojiEditDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(IMGapTaskScheduler iMGapTaskScheduler, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMGapTaskScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(TaskNode taskNode, int i) {
        super(0);
        this.$t = i;
        this.l0 = taskNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(TTVideoPlayerManager tTVideoPlayerManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = tTVideoPlayerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = bottomSheetNestedLayoutV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LiveLocalLifeIconButton liveLocalLifeIconButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifeIconButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifeGoodsAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifePagedGoodsAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.ss.android.ugc.aweme.live.goodsshelves.manager.TopBrandLynxViewManager topBrandLynxViewManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = topBrandLynxViewManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.ss.android.ugc.aweme.live.goodsshelves.topbar.creator.LynxTopBarCreator lynxTopBarCreator, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxTopBarCreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment goodsShelvesContentFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsShelvesContentFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment goodsShelvesDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsShelvesDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment goodsShelvesPagingFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = goodsShelvesPagingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwner, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifeRoomLifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifeViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(LazyMiniAppService lazyMiniAppService, int i) {
        super(0);
        this.$t = i;
        this.l0 = lazyMiniAppService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(MiniAppPluginServiceImpl miniAppPluginServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppPluginServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AwemeAuthSilentActivity awemeAuthSilentActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeAuthSilentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AwemeAuthorizedActivity awemeAuthorizedActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeAuthorizedActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AuthHoldFragment authHoldFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = authHoldFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AbsRecyclerPagerIndicator absRecyclerPagerIndicator, int i) {
        super(0);
        this.$t = i;
        this.l0 = absRecyclerPagerIndicator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(EnterpriseSupplementaryViewModel enterpriseSupplementaryViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = enterpriseSupplementaryViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(QRCodeScanPresenterV2 qRCodeScanPresenterV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = qRCodeScanPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ScanFragment scanFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = scanFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(FloatableFloatGroup floatableFloatGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = floatableFloatGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(StableFloatFloatGroup stableFloatFloatGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = stableFloatFloatGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AnchorPermissionChecker anchorPermissionChecker, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorPermissionChecker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(NewQuickShootRecordLayout newQuickShootRecordLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = newQuickShootRecordLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(EditComposerSilentStickerParser editComposerSilentStickerParser, int i) {
        super(0);
        this.$t = i;
        this.l0 = editComposerSilentStickerParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(QuickGifWidget quickGifWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = quickGifWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ModelSilentStickerParser modelSilentStickerParser, int i) {
        super(0);
        this.$t = i;
        this.l0 = modelSilentStickerParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(PullExtendLayout pullExtendLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = pullExtendLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(PullExtendRelativeLayout pullExtendRelativeLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = pullExtendRelativeLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniSlideSlipBottomStickerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(InfiniSlideEntranceComponent infiniSlideEntranceComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniSlideEntranceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(GenericTemplateEntranceComponent genericTemplateEntranceComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplateEntranceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(GenericTemplateCutComponent genericTemplateCutComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplateCutComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(SearchMixChallengeBottomBarNew searchMixChallengeBottomBarNew, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchMixChallengeBottomBarNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(BottomSheetNestedLayout bottomSheetNestedLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = bottomSheetNestedLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AbsSimpleTask absSimpleTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = absSimpleTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(DyliteGoldWechatTaskServiceImpl dyliteGoldWechatTaskServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = dyliteGoldWechatTaskServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(CompletableEmitter completableEmitter, int i) {
        super(0);
        this.$t = i;
        this.l0 = completableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(JSONObject jSONObject, int i) {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (LivePromotionListRepository) aLambdaS882S0100000_51.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LivePromotionListRepository) aLambdaS882S0100000_51.l0).LJIILIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LivePromotionListRepository) aLambdaS882S0100000_51.l0).LJIILL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).I;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (RitDataWrapper) aLambdaS882S0100000_51.l0;
    }

    public static final Object invoke$17(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((Ref.ObjectRef) aLambdaS882S0100000_51.l0).element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (Fragment) aLambdaS882S0100000_51.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((InstantAddOnFloorManager) aLambdaS882S0100000_51.l0).LIZ.jl1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).ql1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LivePromotionListViewModel livePromotionListViewModel = (LivePromotionListViewModel) aLambdaS882S0100000_51.l0;
        if (livePromotionListViewModel.i != null) {
            return livePromotionListViewModel.gl1();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).p.LJIILLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).hl1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Boolean.valueOf(((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((RealRoomController) aLambdaS882S0100000_51.l0).LJJIJL().LJJJLZIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((RealRoomController) aLambdaS882S0100000_51.l0).LJJIJL().LLIIJLIL(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Boolean.valueOf(((PromotionListController) aLambdaS882S0100000_51.l0).LJLJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((AbstractC2347601GoF) aLambdaS882S0100000_51.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((AbstractC2347601GoF) aLambdaS882S0100000_51.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((ShortCutWidget) aLambdaS882S0100000_51.l0).dismissPopup();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((IWidgetVisibilityControl) aLambdaS882S0100000_51.l0).setWidgetVisible();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        HybridEvent hybridEvent = (HybridEvent) aLambdaS882S0100000_51.l0;
        hybridEvent.LJIILJJIL.onEventCreated(hybridEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        HybridEvent hybridEvent = (HybridEvent) aLambdaS882S0100000_51.l0;
        hybridEvent.LJIILJJIL.onEventSampled(hybridEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        HybridEvent hybridEvent = (HybridEvent) aLambdaS882S0100000_51.l0;
        hybridEvent.LJIILJJIL.onEventTerminated(hybridEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((Function0) aLambdaS882S0100000_51.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        HybridEvent hybridEvent = (HybridEvent) aLambdaS882S0100000_51.l0;
        hybridEvent.LJIILJJIL.onEventUploaded(hybridEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return C2337951GWw.LIZ("performance", ((LynxViewNavigationDataManager) aLambdaS882S0100000_51.l0).i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2343891GiG) aLambdaS882S0100000_51.l0).LIZLLL.getValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2347651GoK c2347651GoK = (C2347651GoK) aLambdaS882S0100000_51.l0;
        return new ECScreenshotWatcher(c2347651GoK.LIZ, c2347651GoK.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        if (((YataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1$dispatch$dispatchBlock$1) aLambdaS882S0100000_51.l0).$isMain) {
            return "之前就是主线程，继续在主线程操作";
        }
        return "之前不是主线程，转到主线程操作";
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((View) aLambdaS882S0100000_51.l0).setAlpha(0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((View) aLambdaS882S0100000_51.l0).setAlpha(0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C1HR4 c1hr4 = ((MotionDetector$iMotionSource$1) aLambdaS882S0100000_51.l0).LIZ.LIZJ;
        if (c1hr4 != null) {
            c1hr4.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((RealSensor) aLambdaS882S0100000_51.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((VideoFullScreenOperator) aLambdaS882S0100000_51.l0).a.getContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((VideoFullScreenOperator) aLambdaS882S0100000_51.l0).LJIIL(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((EPVideoStateInquirer) aLambdaS882S0100000_51.l0).LIZ.i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        AudioPlayerServiceImpl audioPlayerServiceImpl = (AudioPlayerServiceImpl) aLambdaS882S0100000_51.l0;
        return new AudioPlayerController(audioPlayerServiceImpl.a, audioPlayerServiceImpl.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new PluginManager((AudioPlayerServiceImpl) aLambdaS882S0100000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new C2349951Gs2((AudioPlayerController) aLambdaS882S0100000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new C2349741Grh((DefaultLynxAudioPlayer) aLambdaS882S0100000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LiveLocalLifeGoodsAdapter) aLambdaS882S0100000_51.l0).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LiveLocalLifePagedGoodsAdapter) aLambdaS882S0100000_51.l0).notifyItemInserted(r1.getItemCount() - 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapter = (LiveLocalLifePagedGoodsAdapter) aLambdaS882S0100000_51.l0;
        liveLocalLifePagedGoodsAdapter.notifyItemRemoved(liveLocalLifePagedGoodsAdapter.getItemCount());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final TopBrandLynxViewManager topBrandLynxViewManager = (TopBrandLynxViewManager) aLambdaS882S0100000_51.l0;
        return new InterfaceC2321571FnM() { // from class: X.1GgM
            @Override // X.InterfaceC2321571FnM
            public final void onSuccess() {
            }

            @Override // X.InterfaceC2321571FnM
            public final void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                topBrandLynxViewManager.getClass();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final LynxTopBarCreator lynxTopBarCreator = (LynxTopBarCreator) aLambdaS882S0100000_51.l0;
        return new InterfaceC2321571FnM() { // from class: X.1Gfl
            @Override // X.InterfaceC2321571FnM
            public final void onSuccess() {
            }

            @Override // X.InterfaceC2321571FnM
            public final void onFail(String msg) {
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(msg, "msg");
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(lynxTopBarCreator.LIZJ);
                if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(C1GT9.LIZ(lynxTopBarCreator.LIZIZ))) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.i) != null) {
                    mutableLiveData.postValue(Boolean.TRUE);
                }
                lynxTopBarCreator.LJI = true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        GoodsShelvesContentFragment goodsShelvesContentFragment = (GoodsShelvesContentFragment) aLambdaS882S0100000_51.l0;
        return new C2234608iT(goodsShelvesContentFragment.x, goodsShelvesContentFragment.c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new TopBrandLynxViewManager(((GoodsShelvesDialogFragment) aLambdaS882S0100000_51.l0).getUniqueKey());
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((GoodsShelvesListFragment) aLambdaS882S0100000_51.l0).EV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((GoodsShelvesPagingFragment) aLambdaS882S0100000_51.l0).EV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        GoodsShelvesPagingFragment goodsShelvesPagingFragment = (GoodsShelvesPagingFragment) aLambdaS882S0100000_51.l0;
        String str = goodsShelvesPagingFragment.f;
        if (str != null) {
            goodsShelvesPagingFragment.CV(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new LifecycleRegistry((LiveLocalLifeRoomLifecycleOwner) aLambdaS882S0100000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new C2341021Gdd(((LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new LiveLocalLifeCardTracker(((LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new C2340891GdQ(((LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Boolean.valueOf(((EraseResultDagNet) aLambdaS882S0100000_51.l0).LJ().LJIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final AbstractBackViewProxy abstractBackViewProxy = (AbstractBackViewProxy) aLambdaS882S0100000_51.l0;
        return new View.OnLayoutChangeListener() { // from class: X.1GT3
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C2336931GSy c2336931GSy = (C2336931GSy) abstractBackViewProxy.LIZLLL.getValue();
                if (c2336931GSy != null) {
                    c2336931GSy.Zk1(new C1GT0(new Rect(i, i2, i3, i4)));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final AbstractBackViewProxy abstractBackViewProxy = (AbstractBackViewProxy) aLambdaS882S0100000_51.l0;
        return new ViewTreeObserver.OnPreDrawListener() { // from class: X.1GT6
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                abstractBackViewProxy.getClass();
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((CommerceChallengeNestedLayout) aLambdaS882S0100000_51.l0, R.id.ehg);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ViewConfiguration.get((Context) aLambdaS882S0100000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((SearchMixHotSpotFusionBottomBar) aLambdaS882S0100000_51.l0).setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((SearchMixHotSpotFusionBottomBar) aLambdaS882S0100000_51.l0).setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((SearchNestedLayout) aLambdaS882S0100000_51.l0, R.id.f1m);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((SearchNestedLayout) aLambdaS882S0100000_51.l0, R.id.ssm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C2348521Gpj) aLambdaS882S0100000_51.l0).LIZLLL(), R.id.eiw);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (NestedScrollingChildFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((SearchNestedLayout) aLambdaS882S0100000_51.l0, R.id.d_f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ViewConfiguration.get((Context) aLambdaS882S0100000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LivePreviewGameStickerLayoutStrategy livePreviewGameStickerLayoutStrategy = (LivePreviewGameStickerLayoutStrategy) aLambdaS882S0100000_51.l0;
        return new C2361211HOi(livePreviewGameStickerLayoutStrategy.LIZ, livePreviewGameStickerLayoutStrategy.LIZIZ, livePreviewGameStickerLayoutStrategy.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LivePreviewGameStickerLayoutStrategy livePreviewGameStickerLayoutStrategy = (LivePreviewGameStickerLayoutStrategy) aLambdaS882S0100000_51.l0;
        return new C2361221HOj(livePreviewGameStickerLayoutStrategy.LIZ, livePreviewGameStickerLayoutStrategy.LIZIZ, livePreviewGameStickerLayoutStrategy.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LivePreviewGameStickerLayoutStrategy livePreviewGameStickerLayoutStrategy = (LivePreviewGameStickerLayoutStrategy) aLambdaS882S0100000_51.l0;
        return new C2361201HOh(livePreviewGameStickerLayoutStrategy.LIZ, livePreviewGameStickerLayoutStrategy.LIZIZ, livePreviewGameStickerLayoutStrategy.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        UnitAbstractSession unitAbstractSession = (UnitAbstractSession) aLambdaS882S0100000_51.l0;
        Uri uri = unitAbstractSession.LIZLLL;
        return new C1GZM(uri, uri, unitAbstractSession.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        UnitAbstractSession unitAbstractSession = (UnitAbstractSession) aLambdaS882S0100000_51.l0;
        return new C1GZN(unitAbstractSession.LIZLLL, null, unitAbstractSession.LJFF, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final IMGapTaskScheduler iMGapTaskScheduler = (IMGapTaskScheduler) aLambdaS882S0100000_51.l0;
        return new Choreographer.FrameCallback() { // from class: X.1GLk
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                if (iMGapTaskScheduler.b || iMGapTaskScheduler.c.isEmpty()) {
                    return;
                }
                long j2 = iMGapTaskScheduler.e;
                if (C1738100vDp.LIZ) {
                    long j3 = j / 1000000;
                    if (j3 > j2) {
                        C1738100vDp.LIZIZ++;
                        IMModuleTag iMModuleTag = IMModuleTag.FLUENCY;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("schedule timeout, frameTime: ");
                        sb.append(j3);
                        sb.append(", nextDeadline: ");
                        sb.append(j2);
                        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                }
                C1738100vDp.LIZ = false;
                if (iMGapTaskScheduler.d.compareAndSet(false, true)) {
                    ((Handler) iMGapTaskScheduler.f.getValue()).postDelayed(iMGapTaskScheduler, ((C2029907qY) IMGapTaskSchedulerSettings.LIZIZ.getValue()).LIZJ());
                    iMGapTaskScheduler.e = (j / 1000000) + 16;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((TaskNode) aLambdaS882S0100000_51.l0).LIZ.doPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((TaskNode) aLambdaS882S0100000_51.l0).LIZ.doResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((TaskNode) aLambdaS882S0100000_51.l0).LIZ.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        MediaProcessDialogHelper.LIZ((AlertDialog) aLambdaS882S0100000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2353951GyU) aLambdaS882S0100000_51.l0).LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2351151Gty interfaceC2351151Gty = ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2351151Gty != null) {
            interfaceC2351151Gty.onPlayComplete();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2351151Gty interfaceC2351151Gty = ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2351151Gty != null) {
            interfaceC2351151Gty.m(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2351151Gty interfaceC2351151Gty = ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2351151Gty != null) {
            interfaceC2351151Gty.m(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2351151Gty interfaceC2351151Gty = ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2351151Gty != null) {
            interfaceC2351151Gty.onPrepare();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2351151Gty interfaceC2351151Gty = ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2351151Gty != null) {
            interfaceC2351151Gty.onPrepared();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2351151Gty interfaceC2351151Gty = ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2351151Gty != null) {
            interfaceC2351151Gty.onRenderStart();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).c.a.pause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).c.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).c.a.stop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ViewConfiguration.get((Context) aLambdaS882S0100000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter) aLambdaS882S0100000_51.l0).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter) aLambdaS882S0100000_51.l0).notifyItemInserted(r1.getItemCount() - 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapter = (com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter) aLambdaS882S0100000_51.l0;
        liveLocalLifePagedGoodsAdapter.notifyItemRemoved(liveLocalLifePagedGoodsAdapter.getItemCount());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final com.ss.android.ugc.aweme.live.goodsshelves.manager.TopBrandLynxViewManager topBrandLynxViewManager = (com.ss.android.ugc.aweme.live.goodsshelves.manager.TopBrandLynxViewManager) aLambdaS882S0100000_51.l0;
        return new InterfaceC2321521FnH() { // from class: X.1GgN
            @Override // X.InterfaceC2321521FnH
            public final void onSuccess() {
            }

            @Override // X.InterfaceC2321521FnH
            public final void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                topBrandLynxViewManager.getClass();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final com.ss.android.ugc.aweme.live.goodsshelves.topbar.creator.LynxTopBarCreator lynxTopBarCreator = (com.ss.android.ugc.aweme.live.goodsshelves.topbar.creator.LynxTopBarCreator) aLambdaS882S0100000_51.l0;
        return new InterfaceC2321521FnH() { // from class: X.1Gfm
            @Override // X.InterfaceC2321521FnH
            public final void onSuccess() {
            }

            @Override // X.InterfaceC2321521FnH
            public final void onFail(String msg) {
                com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(msg, "msg");
                com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(lynxTopBarCreator.LIZJ);
                if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(C1GAC.LIZ(lynxTopBarCreator.LIZIZ))) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.i) != null) {
                    mutableLiveData.postValue(Boolean.TRUE);
                }
                lynxTopBarCreator.LJI = true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment goodsShelvesContentFragment = (com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment) aLambdaS882S0100000_51.l0;
        return new C2204708de(goodsShelvesContentFragment.x, goodsShelvesContentFragment.c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new com.ss.android.ugc.aweme.live.goodsshelves.manager.TopBrandLynxViewManager(((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment) aLambdaS882S0100000_51.l0).getUniqueKey());
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aLambdaS882S0100000_51.l0).CV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment goodsShelvesPagingFragment = (com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aLambdaS882S0100000_51.l0;
        String str = goodsShelvesPagingFragment.f;
        if (str != null) {
            goodsShelvesPagingFragment.BV(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new LifecycleRegistry((com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeRoomLifecycleOwner) aLambdaS882S0100000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new C2341011Gdc(((com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new C2343101Ggz(((com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new C2340901GdR(((com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Runnable runnable = (Runnable) aLambdaS882S0100000_51.l0;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ((LazyMiniAppService) aLambdaS882S0100000_51.l0).getRealService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Runnable runnable = (Runnable) aLambdaS882S0100000_51.l0;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((CompletableEmitter) aLambdaS882S0100000_51.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2350191GsQ) aLambdaS882S0100000_51.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (DuxTextTitleBar) ((AwemeAuthorizedActivity) aLambdaS882S0100000_51.l0).findViewById(R.id.a_e_res_0x7f0a0c9e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (DmtStatusView) ((AwemeAuthorizedActivity) aLambdaS882S0100000_51.l0).findViewById(R.id.uje);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final AbsRecyclerPagerIndicator absRecyclerPagerIndicator = (AbsRecyclerPagerIndicator) aLambdaS882S0100000_51.l0;
        TimonTransmit.android_view_View_post(absRecyclerPagerIndicator, new Runnable() { // from class: X.1HN6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                absRecyclerPagerIndicator.LJ();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final Context context = (Context) aLambdaS882S0100000_51.l0;
        return new LinearSmoothScroller(context) { // from class: X.1HN0
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
                return (i3 + ((i4 - i3) / 2)) - (i + ((i2 - i) / 2));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        FragmentActivity activity = ((C1HLD) aLambdaS882S0100000_51.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C1HLD) aLambdaS882S0100000_51.l0).xV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        FragmentActivity activity = ((C1HLE) aLambdaS882S0100000_51.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C1HLE) aLambdaS882S0100000_51.l0).wV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        IScanView iScanView = ((QRCodeScanPresenterV2) aLambdaS882S0100000_51.l0).LIZIZ;
        if (iScanView != null) {
            iScanView.YU();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        FragmentActivity activity = ((ScanFragment) aLambdaS882S0100000_51.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return BitmapFactory.decodeResource(((NewQuickShootRecordLayout) aLambdaS882S0100000_51.l0).getResources(), R.drawable.__res_0x7f080730);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((EditComposerSilentStickerParser) aLambdaS882S0100000_51.l0).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((EditComposerSilentStickerParser) aLambdaS882S0100000_51.l0).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((ModelSilentStickerParser) aLambdaS882S0100000_51.l0).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((ModelSilentStickerParser) aLambdaS882S0100000_51.l0).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((PullExtendLayout) aLambdaS882S0100000_51.l0).LJIIJJI(0, null, 300L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0).pausePlay();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((GenericTemplateCutScene) aLambdaS882S0100000_51.l0).LLJJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((BottomSheetNestedLayout) aLambdaS882S0100000_51.l0, R.id.rou);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return ViewConfiguration.get((Context) aLambdaS882S0100000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((AbsSimpleTask) aLambdaS882S0100000_51.l0).LIZ.setValue(TaskStatus.READY);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((AbsSimpleTask) aLambdaS882S0100000_51.l0).LIZ.setValue(TaskStatus.COMMITTED);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((AbsSimpleTask) aLambdaS882S0100000_51.l0).LIZ.setValue(TaskStatus.DISPATCHED);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((AbsSimpleTask) aLambdaS882S0100000_51.l0).LIZ.setValue(TaskStatus.FINISHED);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((AbsSimpleTask) aLambdaS882S0100000_51.l0).LIZ.setValue(TaskStatus.PENDING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((AbsSimpleTask) aLambdaS882S0100000_51.l0).LIZ.setValue(TaskStatus.DISCARDED);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((CompletableEmitter) aLambdaS882S0100000_51.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (HokGameEquipView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C2361471HPi) aLambdaS882S0100000_51.l0, R.id.jrl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (HokGameMoneyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C2361471HPi) aLambdaS882S0100000_51.l0, R.id.jst);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (HokGameRoleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C2361471HPi) aLambdaS882S0100000_51.l0, R.id.js8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (HokGameRoleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C2361471HPi) aLambdaS882S0100000_51.l0, R.id.xj__res_0x7f0a9a11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C2361471HPi) aLambdaS882S0100000_51.l0, R.id.jtm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (HokGameWinView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C2361471HPi) aLambdaS882S0100000_51.l0, R.id.jt4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361571HPs) aLambdaS882S0100000_51.l0).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((CompletableEmitter) aLambdaS882S0100000_51.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361571HPs) aLambdaS882S0100000_51.l0).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361571HPs) aLambdaS882S0100000_51.l0).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361571HPs) aLambdaS882S0100000_51.l0).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361571HPs) aLambdaS882S0100000_51.l0).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361571HPs) aLambdaS882S0100000_51.l0).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LiveGameStickerLayoutStrategy liveGameStickerLayoutStrategy = (LiveGameStickerLayoutStrategy) aLambdaS882S0100000_51.l0;
        return new C2361251HOm(liveGameStickerLayoutStrategy.LIZ, liveGameStickerLayoutStrategy.LIZIZ, liveGameStickerLayoutStrategy.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((CompletableEmitter) aLambdaS882S0100000_51.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LiveGameStickerLayoutStrategy liveGameStickerLayoutStrategy = (LiveGameStickerLayoutStrategy) aLambdaS882S0100000_51.l0;
        return new C2361261HOn(liveGameStickerLayoutStrategy.LIZ, liveGameStickerLayoutStrategy.LIZIZ, liveGameStickerLayoutStrategy.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LiveGameStickerLayoutStrategy liveGameStickerLayoutStrategy = (LiveGameStickerLayoutStrategy) aLambdaS882S0100000_51.l0;
        return new C2361271HOo(liveGameStickerLayoutStrategy.LIZ, liveGameStickerLayoutStrategy.LIZIZ, liveGameStickerLayoutStrategy.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((T01GameStickerView) aLambdaS882S0100000_51.l0, R.id.emv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (T01GameLiveView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((T01GameStickerView) aLambdaS882S0100000_51.l0, R.id.irp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (T01GameRoleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((T01GameStickerView) aLambdaS882S0100000_51.l0, R.id.irq);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (T01GameLiveView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((T01GameStickerView) aLambdaS882S0100000_51.l0, R.id.xj__res_0x7f0a9a10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (T01GameRoleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((T01GameStickerView) aLambdaS882S0100000_51.l0, R.id.xj__res_0x7f0a9a11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((CompletableEmitter) aLambdaS882S0100000_51.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((T01GameStickerView) aLambdaS882S0100000_51.l0, R.id.jtm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ECPromotionListHintBannerView eCPromotionListHintBannerView = (ECPromotionListHintBannerView) aLambdaS882S0100000_51.l0;
        eCPromotionListHintBannerView.b = null;
        eCPromotionListHintBannerView.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ECPromotionListHintBannerView eCPromotionListHintBannerView = (ECPromotionListHintBannerView) aLambdaS882S0100000_51.l0;
        eCPromotionListHintBannerView.b = null;
        eCPromotionListHintBannerView.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((ECPromotionListHintBannerView) aLambdaS882S0100000_51.l0).setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((CompletableEmitter) aLambdaS882S0100000_51.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LivePromotionListFragment) aLambdaS882S0100000_51.l0).getClass();
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final C2345381Gkf c2345381Gkf = (C2345381Gkf) aLambdaS882S0100000_51.l0;
        return new IECJsEventSubscriber() { // from class: X.1Gli
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                LivePromotionListViewModel livePromotionListViewModel;
                Intrinsics.checkNotNullParameter(params, "params");
                LivePromotionListViewModel viewModel = c2345381Gkf.LIZ.getViewModel();
                if (viewModel != null) {
                    viewModel.rl1(null, false);
                }
                LivePromotionListViewModel viewModel2 = c2345381Gkf.LIZ.getViewModel();
                if (viewModel2 != null && (livePromotionListViewModel = viewModel2.f6848X) != null) {
                    livePromotionListViewModel.rl1(null, false);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final C2345381Gkf c2345381Gkf = (C2345381Gkf) aLambdaS882S0100000_51.l0;
        return new IECJsEventSubscriber() { // from class: X.1Gl4
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                LivePromotionListViewModel livePromotionListViewModel;
                Intrinsics.checkNotNullParameter(params, "params");
                ECLogService.INSTANCE.tag("LivePromotionListSubscriberDelegate").d("========freshPromotionListJsEventSubscriber========");
                LivePromotionListViewModel viewModel = c2345381Gkf.LIZ.getViewModel();
                if (viewModel != null) {
                    viewModel.rl1(null, false);
                }
                LivePromotionListViewModel viewModel2 = c2345381Gkf.LIZ.getViewModel();
                if (viewModel2 != null && (livePromotionListViewModel = viewModel2.f6848X) != null) {
                    livePromotionListViewModel.rl1(null, false);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LivePromotionListPageAdapter) aLambdaS882S0100000_51.l0).notifyItemInserted(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LivePromotionListPageAdapter) aLambdaS882S0100000_51.l0).notifyItemRemoved(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LivePromotionListRefreshRepository) aLambdaS882S0100000_51.l0).LJIIJ(new AbstractC2346201Glz() { // from class: X.1Gmi
        }, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LivePromotionListHintBarPresenter) aLambdaS882S0100000_51.l0).LLJJL().ql1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((CompletableEmitter) aLambdaS882S0100000_51.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LivePromotionListCacheCenter) aLambdaS882S0100000_51.l0).LJIILL(12, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LivePromotionListCacheCenter) aLambdaS882S0100000_51.l0).LJIILL(12, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((LivePromotionListCacheCenter) aLambdaS882S0100000_51.l0).LJIILL(12, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chainType=");
        sb.append(((C1GLK) aLambdaS882S0100000_51.l0).LIZLLL.LIZ.LIZ);
        sb.append(" 被拦截，直接return不执行");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2346111Glq interfaceC2346111Glq;
        MutableLiveData mutableLiveData = ((LivePromotionListRepository) aLambdaS882S0100000_51.l0).LJII;
        if (mutableLiveData != null && (interfaceC2346111Glq = (InterfaceC2346111Glq) mutableLiveData.getValue()) != null) {
            return interfaceC2346111Glq.LIZLLL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ECPromotionListHintBannerView eCPromotionListHintBannerView = ((C287070B6w) aLambdaS882S0100000_51.l0).LIZIZ;
        if (eCPromotionListHintBannerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
            eCPromotionListHintBannerView = null;
        }
        return eCPromotionListHintBannerView.getCartAddMotionDestination();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTriggerIntercepted  trigger=");
        sb.append(((C1GLK) aLambdaS882S0100000_51.l0).LIZLLL.LIZ.LIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        boolean z;
        if (((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).K == LivePromotionListScene.INSTANT_RETAIL_FUSION) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTriggerStart  trigger=");
        sb.append(((C1GLK) aLambdaS882S0100000_51.l0).LIZLLL.LIZ.LIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new IronAiClientPreloadPdpController(((LivePromotionListAiClientViewModel) aLambdaS882S0100000_51.l0).c.invoke());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Boolean.valueOf(((RealRoomController) aLambdaS882S0100000_51.l0).LJJIJL().LLJJLIIIJLLLLLLLZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Boolean.valueOf(((RealRoomController) aLambdaS882S0100000_51.l0).LJJIJL().LJLLLLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((RealRoomController) aLambdaS882S0100000_51.l0).LJJIJL().LJLJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((RealRoomController) aLambdaS882S0100000_51.l0).LJJIIJZLJL().LJJLIIIIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((EntryController) aLambdaS882S0100000_51.l0).LJIIJJI().el1().getValue().LJIILIIL("ec_live_list");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((EntryController) aLambdaS882S0100000_51.l0).LJIIJJI().el1().getValue().LJIILIIL("ec_live_list");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Object objValueOf;
        C2346411GmK c2346411GmK = (C2346411GmK) aLambdaS882S0100000_51.l0;
        if (c2346411GmK.b) {
            objValueOf = Integer.valueOf(c2346411GmK.hashCode());
        } else {
            objValueOf = C2346411GmK.class;
        }
        C183Q.LIZ(objValueOf, c2346411GmK);
        return c2346411GmK;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        HybridMonitor.getInstance().wrapTouchTraceCallback(C1901330zT6.LIZ(((LynxView) aLambdaS882S0100000_51.l0).getContext()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        HybridEvent hybridEvent = (HybridEvent) aLambdaS882S0100000_51.l0;
        try {
            hybridEvent.LJIILJJIL.onEventUpdated(hybridEvent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ev.HybridEvent$onEventUpdated$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return C2337951GWw.LIZIZ(PerformerBox.TYPE, null, new ALambdaS935S0100000_51((NavigationDataManager) aLambdaS882S0100000_51.l0, 132));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        String str;
        IWebViewMonitorHelper.Config configLIZJ = ((WebViewDataManager) aLambdaS882S0100000_51.l0).LIZJ();
        if (configLIZJ != null) {
            str = configLIZJ.LJI;
        } else {
            str = null;
        }
        return new WebViewRootManager(str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = ((ScreenCaptureManager) aLambdaS882S0100000_51.l0).LIZ;
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (activityLIZ != null) {
            return new C2347651GoK(activityLIZ, ((ScreenCaptureManager) aLambdaS882S0100000_51.l0).LJI);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new C2347831Goc(String.valueOf(((LynxMallFragment) aLambdaS882S0100000_51.l0).g), ((LynxMallFragment) aLambdaS882S0100000_51.l0).e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        final C2357821HBh c2357821HBh = (C2357821HBh) aLambdaS882S0100000_51.l0;
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1HBo
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1HBW<?> c1hbwLJI = c2357821HBh.LJII.LJI();
                if (c1hbwLJI == null) {
                    return;
                }
                BdpTask bdpTask = c1hbwLJI.a;
                Intrinsics.checkNotNullExpressionValue(bdpTask, "task.task");
                if (c2357821HBh.LJIIIIZZ.LIZ(bdpTask)) {
                    return;
                }
                try {
                    Thread.interrupted();
                    c2357821HBh.LIZJ.set(bdpTask);
                    c2357821HBh.getClass();
                    C2357821HBh.LIZIZ(bdpTask);
                    c2357821HBh.LIZLLL = c1hbwLJI.a.mainUrgent;
                    c1hbwLJI.run();
                } finally {
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BdpPoolExecutor$mMainHandler$2_invoke");
        return (HandlerC2357891HBo) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Drawable foreground = ((View) aLambdaS882S0100000_51.l0).getForeground();
        if (foreground != null) {
            foreground.setAlpha(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Drawable foreground = ((View) aLambdaS882S0100000_51.l0).getForeground();
        if (foreground != null) {
            foreground.setAlpha(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(C1HQS.LIZIZ(((RealSensor) aLambdaS882S0100000_51.l0).LJIIIZ, "start_acceleration_threshold", 49));
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Boolean.valueOf(((MotionGlobalAlgorithmSetting) ((ShakeGestureReasonHelper) aLambdaS882S0100000_51.l0).LIZIZ.getValue()).getEnableDetectTooMuch());
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Long.valueOf(((MotionGlobalAlgorithmSetting) ((ShakeGestureReasonHelper) aLambdaS882S0100000_51.l0).LIZIZ.getValue()).getCountSeconds() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((MotionGlobalAlgorithmSetting) ((ShakeGestureReasonHelper) aLambdaS882S0100000_51.l0).LIZIZ.getValue()).getMaxCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2200501AxZ interfaceC2200501AxZ = ((SingleSongPlaylist) aLambdaS882S0100000_51.l0).LIZ;
        if (interfaceC2200501AxZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.arrayListOf(interfaceC2200501AxZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (MaxHeightFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C2348521Gpj) aLambdaS882S0100000_51.l0).LIZLLL(), R.id.bvj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2349941Gs1 c2349941Gs1 = new C2349941Gs1();
        c2349941Gs1.LJIIJJI((C2349951Gs2) ((AudioPlayerController) aLambdaS882S0100000_51.l0).d.getValue());
        return c2349941Gs1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        AudioPlayerListenerDispatcher audioPlayerListenerDispatcher = new AudioPlayerListenerDispatcher();
        audioPlayerListenerDispatcher.LIZ((C2349951Gs2) ((AudioPlayerController) aLambdaS882S0100000_51.l0).d.getValue());
        return audioPlayerListenerDispatcher;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        AudioPlayerController audioPlayerController = (AudioPlayerController) aLambdaS882S0100000_51.l0;
        return new MusicPlayerImpl(audioPlayerController.a, (AudioPlayerListenerDispatcher) audioPlayerController.f.getValue(), ((AudioPlayerController) aLambdaS882S0100000_51.l0).b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Gs0] */
    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final MusicPlayerImpl musicPlayerImpl = (MusicPlayerImpl) aLambdaS882S0100000_51.l0;
        return musicPlayerImpl.LJII.LIZ(musicPlayerImpl.LIZ, new InterfaceC2350101GsH() { // from class: X.1Gs0
            @Override // X.InterfaceC2350101GsH
            public final void LJI(C2350071GsE engine) {
                Intrinsics.checkNotNullParameter(engine, "engine");
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJIIIIZZ(C2350071GsE engine) {
                Intrinsics.checkNotNullParameter(engine, "engine");
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJIILIIL(C2350071GsE engine) {
                Intrinsics.checkNotNullParameter(engine, "engine");
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJII(InterfaceC2349961Gs3 engine) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                musicPlayerImpl.LIZIZ.onCompletion();
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJIIL(InterfaceC2349961Gs3 engine) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                musicPlayerImpl.LIZIZ.onPrepare();
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJIILJJIL(InterfaceC2349961Gs3 engine) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                musicPlayerImpl.LIZIZ.onPrepared();
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJ(ErrorCode errorCode) throws JSONException {
                String string;
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                C2349701Grd c2349701Grd = C2349701Grd.LIZ;
                String str = MusicPlayerImpl.LJIIIIZZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Playable: ");
                sb.append(musicPlayerImpl.LJFF);
                sb.append(", occurred an error ");
                sb.append(errorCode.getMsg());
                c2349701Grd.LIZLLL(str, StringBuilderCache.release(sb));
                musicPlayerImpl.LIZJ(errorCode);
                PlayerType playerType = PlayerType.DEFAULT;
                if (musicPlayerImpl.LIZIZ() instanceof C2350091GsG) {
                    playerType = PlayerType.LIGHT;
                }
                C1GZA c1gza = musicPlayerImpl.LIZJ;
                String desc = playerType.getDesc();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("play error and to switchResources, currentPlayable: ");
                C2349611GrU c2349611GrU = musicPlayerImpl.LJFF;
                String string2 = null;
                if (c2349611GrU != null) {
                    string = c2349611GrU.toString();
                } else {
                    string = null;
                }
                sb2.append(string);
                String strRelease = StringBuilderCache.release(sb2);
                C2349611GrU c2349611GrU2 = musicPlayerImpl.LJFF;
                if (c2349611GrU2 != null) {
                    string2 = c2349611GrU2.toString();
                }
                c1gza.LIZJ(false, -1, desc, strRelease, -1, string2);
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJFF(InterfaceC2349961Gs3 engine, long j) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                musicPlayerImpl.LIZIZ.onPlaybackTimeChangedFast(j);
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJIIJJI(InterfaceC2349961Gs3 engine, long j) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                musicPlayerImpl.LIZIZ.onPlaybackTimeChanged(j);
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJIIIZ(C2350071GsE engine, LoadingState loadingState) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(loadingState, "loadingState");
                musicPlayerImpl.LIZIZ.onLoadStateChanged(loadingState);
            }

            @Override // X.InterfaceC2350101GsH
            public final void LJIIJ(InterfaceC2349961Gs3 engine, PlaybackState playbackState) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(playbackState, "playbackState");
                musicPlayerImpl.LIZIZ.LJIIJJI(playbackState);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new C2349801Grn((AudioQueueListenerDispatcher) ((AudioQueueController) aLambdaS882S0100000_51.l0).a.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context = ((GoodsShelvesContentFragment) aLambdaS882S0100000_51.l0).getContext();
        GoodsShelvesContentFragment goodsShelvesContentFragment = (GoodsShelvesContentFragment) aLambdaS882S0100000_51.l0;
        return new C2342321Gfj(context, goodsShelvesContentFragment.x, goodsShelvesContentFragment.d, goodsShelvesContentFragment.c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C2348521Gpj) aLambdaS882S0100000_51.l0).LIZLLL(), R.id.eyk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new LiveLocalLifeGoodsAdapter(new ALambdaS882S0100000_51((GoodsShelvesListFragment) aLambdaS882S0100000_51.l0, 199), new ALambdaS935S0100000_51((GoodsShelvesListFragment) aLambdaS882S0100000_51.l0, 169));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new LiveLocalLifePagedGoodsAdapter(new ALambdaS882S0100000_51((GoodsShelvesPagingFragment) aLambdaS882S0100000_51.l0, 201), new ALambdaS882S0100000_51((GoodsShelvesPagingFragment) aLambdaS882S0100000_51.l0, 202));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C2348521Gpj) aLambdaS882S0100000_51.l0).LJ(), R.id.pil);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return CollectionsKt__CollectionsKt.arrayListOf(((EraseResultDagNet) aLambdaS882S0100000_51.l0).LJ().LJIILIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        MomentNotesCompatible momentNotesCompatible = ((C2359311HHa) aLambdaS882S0100000_51.l0).LIZLLL;
        boolean z = false;
        if (momentNotesCompatible != null && momentNotesCompatible.LIZJ) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        MomentNotesCompatible momentNotesCompatible = ((C2359311HHa) aLambdaS882S0100000_51.l0).LIZLLL;
        boolean z = false;
        if (momentNotesCompatible != null && momentNotesCompatible.LIZJ) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Float.valueOf(((CommerceChallengeNestedLayout) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledMaximumFlingVelocity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Float.valueOf(((CommerceChallengeNestedLayout) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledMinimumFlingVelocity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C2348521Gpj) aLambdaS882S0100000_51.l0).LJ(), R.id.pjt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((CommerceChallengeNestedLayout) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        if (StringsKt__StringsJVMKt.equals$default(TrackSDKHelper.LIZ, C1295400jhn.LIZIZ.LIZJ(), false, 2, null)) {
            AdTrackerSDK adTrackerSDK = (AdTrackerSDK) aLambdaS882S0100000_51.l0;
            TrackSDKHelper.LIZIZ();
            adTrackerSDK.LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Float.valueOf(((SearchNestedLayout) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledMaximumFlingVelocity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Float.valueOf(((SearchNestedLayout) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledMinimumFlingVelocity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((SearchNestedLayout) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C1HPL) aLambdaS882S0100000_51.l0).getClass();
        C2201991Azy.LIZ().LJIIIZ("sp_key_feed_product_card_dialog_showed", true);
        ((C1HPL) aLambdaS882S0100000_51.l0).a.resume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LivePreviewGameStickerWidgetV2 livePreviewGameStickerWidgetV2 = (LivePreviewGameStickerWidgetV2) aLambdaS882S0100000_51.l0;
        LivePreviewGameStickerLayoutStrategy livePreviewGameStickerLayoutStrategy = livePreviewGameStickerWidgetV2.s;
        if (livePreviewGameStickerLayoutStrategy != null) {
            livePreviewGameStickerLayoutStrategy.LIZIZ(livePreviewGameStickerWidgetV2.isPortrait());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361211HOi) aLambdaS882S0100000_51.l0).LIZJ("fold screen out param change");
        ((C2361211HOi) aLambdaS882S0100000_51.l0).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        View view = (View) ((H5MonitorSession) aLambdaS882S0100000_51.l0).LJ.LIZ(View.class);
        if (view == null || !(view instanceof WebView)) {
            return null;
        }
        return (WebView) view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new DanmuEmojiListAdapter(new ALambdaS935S0100000_51((DanmuEmojiEditDialog) aLambdaS882S0100000_51.l0, 201));
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(UIUtils.getScreenHeight(((DanmuEmojiEditDialog) aLambdaS882S0100000_51.l0).context()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(UIUtils.getScreenWidth(((DanmuEmojiEditDialog) aLambdaS882S0100000_51.l0).context()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Object obj;
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            obj = attrs.get("aspect_ratio");
        } else {
            obj = null;
        }
        return C0DZ4.LJ(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_name", ((TaskNode) aLambdaS882S0100000_51.l0).getKey()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_name", ((TaskNode) aLambdaS882S0100000_51.l0).getKey()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_name", ((TaskNode) aLambdaS882S0100000_51.l0).getKey()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        NoticeSessionUtilsKt.runOnMain(MediaProcessor.LIZ, new ALambdaS882S0100000_51((AlertDialog) ((Ref.ObjectRef) aLambdaS882S0100000_51.l0).element, 256));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        NoticeSessionUtilsKt.runOnMain(MediaProcessor.LIZ, new ALambdaS882S0100000_51((AlertDialog) ((Ref.ObjectRef) aLambdaS882S0100000_51.l0).element, 256));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        NoticeSessionUtilsKt.runOnMain(MediaProcessor.LIZ, new ALambdaS882S0100000_51((AlertDialog) ((Ref.ObjectRef) aLambdaS882S0100000_51.l0).element, 256));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new SlcBackground(((SlcStyle) aLambdaS882S0100000_51.l0).getBgImg(), ((SlcStyle) aLambdaS882S0100000_51.l0).getBgColor());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        NoticeSessionUtilsKt.runOnMain(MediaProcessor.LIZ, new ALambdaS882S0100000_51((AlertDialog) ((Ref.ObjectRef) aLambdaS882S0100000_51.l0).element, 256));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).c;
        c2350161GsN.a.setIntOption(199, 0);
        c2350161GsN.a.setIntOption(100, 1);
        c2350161GsN.a.play();
        c2350161GsN.f = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            return C0DZ4.LJIILL(attrs.get("bg_color"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).b;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
        }
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS882S0100000_51.l0).c;
        if (c2350161GsN.f) {
            c2350161GsN.a.release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Float.valueOf(((BottomSheetNestedLayoutV2) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledMaximumFlingVelocity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Float.valueOf(((BottomSheetNestedLayoutV2) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledMinimumFlingVelocity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((BottomSheetNestedLayoutV2) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            return C0DZ4.LJIILL(attrs.get("bg_img"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context = ((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment) aLambdaS882S0100000_51.l0).getContext();
        com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment goodsShelvesContentFragment = (com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment) aLambdaS882S0100000_51.l0;
        return new C2342331Gfk(context, goodsShelvesContentFragment.x, goodsShelvesContentFragment.d, goodsShelvesContentFragment.c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter(new ALambdaS882S0100000_51((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aLambdaS882S0100000_51.l0, 287), new ALambdaS882S0100000_51((com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment) aLambdaS882S0100000_51.l0, 288));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            return C0DZ4.LJIILL(attrs.get("border_color"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            return C0DZ4.LJIILL(attrs.get("border_style"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        AuthSilentViewModel authSilentViewModel = ((AwemeAuthSilentActivity) aLambdaS882S0100000_51.l0).b;
        if (authSilentViewModel != null) {
            AuthSilentViewModel.tl1(authSilentViewModel, "aweme_auth_send_response", null, 6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        AuthLevelViewModel authLevelViewModel = ((AwemeAuthorizedActivity) aLambdaS882S0100000_51.l0).authLevelViewModel;
        if (authLevelViewModel != null) {
            authLevelViewModel.yl1("aweme_auth_send_response", null, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        AuthHoldFragment authHoldFragment = (AuthHoldFragment) aLambdaS882S0100000_51.l0;
        authHoldFragment.getClass();
        SendAuth$Response sendAuth$Response = new SendAuth$Response();
        sendAuth$Response.errorCode = 2190017;
        sendAuth$Response.errorMsg = authHoldFragment.getString(R.string.__res_0x7f116532);
        authHoldFragment.onAuthFailed(sendAuth$Response);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        AuthHoldFragment authHoldFragment = (AuthHoldFragment) aLambdaS882S0100000_51.l0;
        authHoldFragment.getClass();
        SendAuth$Response sendAuth$Response = new SendAuth$Response();
        sendAuth$Response.errorCode = 2190016;
        sendAuth$Response.errorMsg = authHoldFragment.getString(R.string.__res_0x7f11656a);
        authHoldFragment.onAuthFailed(sendAuth$Response);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Object obj;
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null && (obj = attrs.get("border_width")) != null) {
            return C0DZ4.LJ(obj);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            return C0DZ4.LJIILL(attrs.get("display"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return new Rect(0, 0, ((NewQuickShootRecordLayout) aLambdaS882S0100000_51.l0).getWidth(), ((NewQuickShootRecordLayout) aLambdaS882S0100000_51.l0).getHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Object obj;
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            obj = attrs.get("font_size");
        } else {
            obj = null;
        }
        return C0DZ4.LJ(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf = (ViewOnClickListenerC2360921HNf) aLambdaS882S0100000_51.l0;
        C2263741DcH c2263741DcH = new C2263741DcH(viewOnClickListenerC2360921HNf, GifScene.SEARCH_GIF, viewOnClickListenerC2360921HNf.b, null, viewOnClickListenerC2360921HNf.e, 24);
        final ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf2 = (ViewOnClickListenerC2360921HNf) aLambdaS882S0100000_51.l0;
        c2263741DcH.o = new InterfaceC1512505pI() { // from class: X.1HNj
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                viewOnClickListenerC2360921HNf2.LJIIIZ().e.loadMore();
            }
        };
        return c2263741DcH;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2348861GqH interfaceC2348861GqH = ((PullExtendLayout) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2348861GqH != null) {
            interfaceC2348861GqH.LIZ();
        }
        PullExtendLayout pullExtendLayout = (PullExtendLayout) aLambdaS882S0100000_51.l0;
        pullExtendLayout.l = false;
        pullExtendLayout.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2348861GqH interfaceC2348861GqH = ((PullExtendLayout) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2348861GqH != null) {
            interfaceC2348861GqH.LIZ();
        }
        PullExtendLayout pullExtendLayout = (PullExtendLayout) aLambdaS882S0100000_51.l0;
        pullExtendLayout.l = false;
        pullExtendLayout.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PullExtendLayout pullExtendLayout = (PullExtendLayout) aLambdaS882S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendLayout.d;
        if (interfaceC2348861GqH != null) {
            Context context = pullExtendLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC2348861GqH.LJIIIZ(context, false);
        }
        ((PullExtendLayout) aLambdaS882S0100000_51.l0).l = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PullExtendLayout pullExtendLayout = (PullExtendLayout) aLambdaS882S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendLayout.d;
        if (interfaceC2348861GqH != null) {
            Context context = pullExtendLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC2348861GqH.LJIIIZ(context, false);
        }
        ((PullExtendLayout) aLambdaS882S0100000_51.l0).l = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PullExtendLayout pullExtendLayout = (PullExtendLayout) aLambdaS882S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendLayout.d;
        if (interfaceC2348861GqH != null) {
            Context context = pullExtendLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC2348861GqH.LJIIIZ(context, true);
        }
        ((PullExtendLayout) aLambdaS882S0100000_51.l0).l = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Object obj;
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            obj = attrs.get("font_style");
        } else {
            obj = null;
        }
        return C0DZ4.LJIILL(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2348861GqH interfaceC2348861GqH = ((PullExtendRelativeLayout) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2348861GqH != null) {
            interfaceC2348861GqH.LIZ();
        }
        ((PullExtendRelativeLayout) aLambdaS882S0100000_51.l0).l = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        InterfaceC2348861GqH interfaceC2348861GqH = ((PullExtendRelativeLayout) aLambdaS882S0100000_51.l0).d;
        if (interfaceC2348861GqH != null) {
            interfaceC2348861GqH.LIZ();
        }
        ((PullExtendRelativeLayout) aLambdaS882S0100000_51.l0).l = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PullExtendRelativeLayout pullExtendRelativeLayout = (PullExtendRelativeLayout) aLambdaS882S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendRelativeLayout.d;
        if (interfaceC2348861GqH != null) {
            Context context = pullExtendRelativeLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC2348861GqH.LJIIIZ(context, false);
        }
        ((PullExtendRelativeLayout) aLambdaS882S0100000_51.l0).l = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PullExtendRelativeLayout pullExtendRelativeLayout = (PullExtendRelativeLayout) aLambdaS882S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendRelativeLayout.d;
        if (interfaceC2348861GqH != null) {
            Context context = pullExtendRelativeLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC2348861GqH.LJIIIZ(context, false);
        }
        ((PullExtendRelativeLayout) aLambdaS882S0100000_51.l0).l = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PullExtendRelativeLayout pullExtendRelativeLayout = (PullExtendRelativeLayout) aLambdaS882S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendRelativeLayout.d;
        if (interfaceC2348861GqH != null) {
            Context context = pullExtendRelativeLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC2348861GqH.LJIIIZ(context, true);
        }
        ((PullExtendRelativeLayout) aLambdaS882S0100000_51.l0).l = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PullExtendRelativeLayout.LJIIJJI((PullExtendRelativeLayout) aLambdaS882S0100000_51.l0, 0, 300L, false, null, 12);
        return Unit.INSTANCE;
    }

    public static final Object invoke$35(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            return attrs.get("height");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        GenericTemplateCutComponent genericTemplateCutComponent = (GenericTemplateCutComponent) aLambdaS882S0100000_51.l0;
        if (!genericTemplateCutComponent.u) {
            genericTemplateCutComponent.B0();
        } else {
            genericTemplateCutComponent.pausePlay();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context = ((SearchMixChallengeBottomBarNew) aLambdaS882S0100000_51.l0).getContext();
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.isDestroyed()) {
                return C2359791HIw.LIZJ.LJFF(fragmentActivity);
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context = ((SearchMixChallengeBottomBarNew) aLambdaS882S0100000_51.l0).getContext();
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.isDestroyed()) {
                return C2359791HIw.LIZJ.LJI(fragmentActivity);
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Float.valueOf(((BottomSheetNestedLayout) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledMaximumFlingVelocity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Object obj;
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        Object obj2 = null;
        if (attrs != null) {
            obj = attrs.get("margin");
        } else {
            obj = null;
        }
        if (obj instanceof List) {
            obj2 = obj;
        }
        return (List) obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Float.valueOf(((BottomSheetNestedLayout) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledMinimumFlingVelocity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        return Integer.valueOf(((BottomSheetNestedLayout) aLambdaS882S0100000_51.l0).getMViewConfiguration().getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Object obj;
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            obj = attrs.get("opacity");
        } else {
            obj = null;
        }
        return C0DZ4.LJ(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        JatoController.lightJitBlockStart();
        ((LaunchTaskOptService) ((BdpAppContext) aLambdaS882S0100000_51.l0).getService(LaunchTaskOptService.class)).delayTask("lightJitBlockStop", AFLambdaS349S0000000_51.get$arr$(237));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Object obj;
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        Object obj2 = null;
        if (attrs != null) {
            obj = attrs.get("padding");
        } else {
            obj = null;
        }
        if (obj instanceof List) {
            obj2 = obj;
        }
        return (List) obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            return C0DZ4.LJIILL(attrs.get("visibility"));
        }
        return null;
    }

    public static final Object invoke$40(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Map<String, Object> attrs = ((SlcStyle) aLambdaS882S0100000_51.l0).getAttrs();
        if (attrs != null) {
            return attrs.get("width");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C1HOU) aLambdaS882S0100000_51.l0).LJIILJJIL("on inner visibility changed visible");
        ((C1HOU) aLambdaS882S0100000_51.l0).LJIIIIZZ.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C1HOU) aLambdaS882S0100000_51.l0).LJIILJJIL("on inner visibility changed gone");
        ((C1HOU) aLambdaS882S0100000_51.l0).LJIIIIZZ.LJI = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361251HOm) aLambdaS882S0100000_51.l0).LIZJ("on output param change");
        ((C2361251HOm) aLambdaS882S0100000_51.l0).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361261HOn) aLambdaS882S0100000_51.l0).LIZJ("on output param change");
        ((C2361261HOn) aLambdaS882S0100000_51.l0).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2361241HOl) aLambdaS882S0100000_51.l0).LIZIZ("on output param change");
        ((C2361241HOl) aLambdaS882S0100000_51.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LiveGameStickerLayoutStrategy liveGameStickerLayoutStrategy = (LiveGameStickerLayoutStrategy) aLambdaS882S0100000_51.l0;
        return new C2361241HOl(liveGameStickerLayoutStrategy.LIZ, liveGameStickerLayoutStrategy.LIZIZ, liveGameStickerLayoutStrategy.LIZJ, liveGameStickerLayoutStrategy.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LiveGameStickerLayoutStrategy liveGameStickerLayoutStrategy = (LiveGameStickerLayoutStrategy) aLambdaS882S0100000_51.l0;
        return new C2361231HOk(liveGameStickerLayoutStrategy.LIZ, liveGameStickerLayoutStrategy.LIZIZ, liveGameStickerLayoutStrategy.LIZJ, liveGameStickerLayoutStrategy.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Function1<? super Integer, Unit> function1 = ((T01GameStickerView) aLambdaS882S0100000_51.l0).h;
        if (function1 != null) {
            function1.invoke(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Function1<? super Integer, Unit> function1 = ((T01GameStickerView) aLambdaS882S0100000_51.l0).h;
        if (function1 != null) {
            function1.invoke(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
        TitleSwitchHelperV2 titleSwitchHelperV2 = (TitleSwitchHelperV2) aLambdaS882S0100000_51.l0;
        transmitHandler.postDelayed(titleSwitchHelperV2.LJIIIZ, titleSwitchHelperV2.LJIIIIZZ * 1000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        String str = ((ECLivePerformanceMonitor) aLambdaS882S0100000_51.l0).LJIIL;
        if (str != null) {
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.LIVE_CART_NEXT_FRAME_SHOW_DURATION);
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.LIVE_CART_NEXT_FRAME_RENDER_DURATION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ECPromotionListHintBannerView eCPromotionListHintBannerView = ((LivePromotionListHintBarPresenter) aLambdaS882S0100000_51.l0).e;
        if (eCPromotionListHintBannerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
            eCPromotionListHintBannerView = null;
        }
        return eCPromotionListHintBannerView.getCartAddMotionDestination();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2330211G3c.LIZLLL(((LivePromotionListHintBarPresenter) aLambdaS882S0100000_51.l0).LLJJL(), new C2344541GjJ(false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2219541BnB<?> c2219541BnB = ((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0).LLJJL().x;
        if (c2219541BnB != null) {
            c2219541BnB.sendEvent(new C2344871Gjq(new LiveLigoListSlideEventData(1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2219541BnB<?> c2219541BnB = ((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0).LLJJL().x;
        if (c2219541BnB != null) {
            c2219541BnB.sendEvent(new C2344871Gjq(new LiveLigoListSlideEventData(0)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        int currentItem;
        ViewPager viewPager = ((LivePromotionListRootPresenter) aLambdaS882S0100000_51.l0).e;
        if (viewPager != null) {
            currentItem = viewPager.getCurrentItem();
        } else {
            currentItem = 0;
        }
        return Integer.valueOf(currentItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        int currentItem;
        ViewPager viewPager = ((LivePromotionListRootPresenter) aLambdaS882S0100000_51.l0).e;
        if (viewPager != null) {
            currentItem = viewPager.getCurrentItem();
        } else {
            currentItem = 0;
        }
        return Integer.valueOf(currentItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PagedList<C2344691GjY> value;
        C0OP6 c0op6;
        LiveData<PagedList<C2344691GjY>> liveData = ((LivePromotionListRepository) aLambdaS882S0100000_51.l0).LJI;
        if (liveData != null && (value = liveData.getValue()) != null) {
            PagedList pagedListLJIJI = value.LJIJI();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = pagedListLJIJI.iterator();
            while (it.hasNext()) {
                C2344691GjY c2344691GjY = (C2344691GjY) it.next();
                if (c2344691GjY != null && (c0op6 = c2344691GjY.LIZ) != null) {
                    arrayList.add(c0op6);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C0OP6 c0op6;
        LiveData<PagedList<C2344691GjY>> liveData = ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).u;
        ArrayList arrayList = null;
        if (liveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageListLiveData");
            liveData = null;
        }
        PagedList<C2344691GjY> value = liveData.getValue();
        if (value != null) {
            arrayList = new ArrayList();
            Iterator<C2344691GjY> it = value.iterator();
            while (it.hasNext()) {
                C2344691GjY next = it.next();
                if (next != null && (c0op6 = next.LIZ) != null) {
                    arrayList.add(c0op6);
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C0OP6 c0op6;
        LiveData<PagedList<C2344691GjY>> liveData = ((LivePromotionListViewModel) aLambdaS882S0100000_51.l0).u;
        ArrayList arrayList = null;
        if (liveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageListLiveData");
            liveData = null;
        }
        PagedList<C2344691GjY> value = liveData.getValue();
        if (value != null) {
            arrayList = new ArrayList();
            Iterator<C2344691GjY> it = value.iterator();
            while (it.hasNext()) {
                C2344691GjY next = it.next();
                if (next != null && (c0op6 = next.LIZ) != null) {
                    arrayList.add(c0op6);
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEventFinish  trigger=");
        sb.append(((EventContext) aLambdaS882S0100000_51.l0).LIZ);
        sb.append("  event=");
        sb.append(((EventContext) aLambdaS882S0100000_51.l0).LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Boolean boolValueOf = Boolean.valueOf(((PromotionListController) aLambdaS882S0100000_51.l0).LJZ());
        PromotionListController promotionListController = (PromotionListController) aLambdaS882S0100000_51.l0;
        synchronized (boolValueOf) {
            promotionListController.LJJLL().invoke();
            promotionListController.LLIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        try {
            ECEnterRoomCouponGrowDialog eCEnterRoomCouponGrowDialog = (ECEnterRoomCouponGrowDialog) aLambdaS882S0100000_51.l0;
            if (eCEnterRoomCouponGrowDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCEnterRoomCouponGrowDialog);
            }
            new C0OJU("livesdk_coupon_expansion_task_show").LJII();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.CouponGrowProvider$Companion$showEnterRoomCouponExpandDialog$1$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        try {
            ECExitRoomCouponGrowDialog eCExitRoomCouponGrowDialog = (ECExitRoomCouponGrowDialog) aLambdaS882S0100000_51.l0;
            if (eCExitRoomCouponGrowDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCExitRoomCouponGrowDialog);
            }
            new C0OJU("livesdk_chest_keep_popup_coupon_show").LJII();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.CouponGrowProvider$Companion$showExitRoomCouponExpandDialog$1$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Lazy lazy = EnterRequestHandler.LIZ;
        LocalEnterRoomInfoState localEnterRoomInfoState = (LocalEnterRoomInfoState) aLambdaS882S0100000_51.l0;
        if (localEnterRoomInfoState != null) {
            ECSPService eCSPService = ECSPService.INSTANCE;
            String str = (String) EnterRequestHandler.LIZ.getValue();
            String json = GsonUtil.toJson(localEnterRoomInfoState);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            eCSPService.putString(str, json);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((ImageView) ((WebpAnimatedWidget) aLambdaS882S0100000_51.l0).LJ(R.id.hdh)).setVisibility(4);
        ((DraweeView) ((WebpAnimatedWidget) aLambdaS882S0100000_51.l0).LJ(R.id.hdh)).setController(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((ImageView) ((WebpAnimatedWidget) aLambdaS882S0100000_51.l0).LJ(R.id.hdh)).setVisibility(4);
        ((DraweeView) ((WebpAnimatedWidget) aLambdaS882S0100000_51.l0).LJ(R.id.hdh)).setController(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEventStart  trigger=");
        sb.append(((EventContext) aLambdaS882S0100000_51.l0).LIZ);
        sb.append("  event=");
        sb.append(((EventContext) aLambdaS882S0100000_51.l0).LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(((LiveWidgetLoadTaskScheduler) aLambdaS882S0100000_51.l0).LJ), ((LiveWidgetLoadTaskScheduler) aLambdaS882S0100000_51.l0).LJIIJ);
        GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(((LiveWidgetLoadTaskScheduler) aLambdaS882S0100000_51.l0).LJ), ((LiveWidgetLoadTaskScheduler) aLambdaS882S0100000_51.l0).LJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context;
        C2338221GXx c2338221GXx = new C2338221GXx();
        LynxViewDataManager lynxViewDataManager = (LynxViewDataManager) aLambdaS882S0100000_51.l0;
        c2338221GXx.LIZ = 999;
        LynxView lynxViewLIZJ = lynxViewDataManager.LIZJ();
        if (lynxViewLIZJ != null) {
            context = lynxViewLIZJ.getContext();
        } else {
            context = null;
        }
        Activity activityByContext = ActivityUtil.getActivityByContext(context);
        if (activityByContext != null) {
            c2338221GXx.nativePage = activityByContext.getClass().getName();
        }
        return c2338221GXx;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Iterator<Runnable> it = ((MotionDetector$iMotionSource$1) aLambdaS882S0100000_51.l0).LIZ.LJIIIIZZ.getEventCenter$motionkit_release().LIZ.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        if (!((EPPlayController) aLambdaS882S0100000_51.l0).d.LJIIIIZZ()) {
            EPPlayController ePPlayController = (EPPlayController) aLambdaS882S0100000_51.l0;
            Iterator<InterfaceC2362161HRz> it = ePPlayController.c.iterator();
            while (it.hasNext()) {
                it.next().onVideoRelease(ePPlayController.d, ePPlayController.h);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS882S0100000_51 aLambdaS882S0100000_51) throws PackageManager.NameNotFoundException {
        int i;
        Activity activityLJIJI = ((VideoFullScreenOperator) aLambdaS882S0100000_51.l0).LJIJI();
        if (activityLJIJI != null) {
            try {
                ActivityInfo activityInfo = activityLJIJI.getPackageManager().getActivityInfo(activityLJIJI.getComponentName(), 0);
                Intrinsics.checkNotNullExpressionValue(activityInfo, "getActivityInfo(...)");
                i = activityInfo.screenOrientation;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.ful5.vid124", "inacori2", "java/lang/Exception", ProfileManager.VERSION);
                C844080Wx9.LIZJ("VideoFullScreenOperator", e);
            }
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C2348521Gpj) aLambdaS882S0100000_51.l0).LJ(), R.id.wme);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "this");
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        return recyclerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2342861Ggb c2342861Ggb = (C2342861Ggb) aLambdaS882S0100000_51.l0;
        C2343291GhI c2343291GhI = c2342861Ggb.LJIIJ;
        if (c2343291GhI == null) {
            c2343291GhI = new C2343291GhI(c2342861Ggb);
            c2342861Ggb.LJIIJ = c2343291GhI;
        }
        c2342861Ggb.LJII = c2343291GhI;
        C2342861Ggb c2342861Ggb2 = (C2342861Ggb) aLambdaS882S0100000_51.l0;
        C953050anc c953050anc = c2342861Ggb2.LJ;
        if (c953050anc != null) {
            c2342861Ggb2.LIZLLL(c953050anc, 1);
            c2342861Ggb2.LJ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        if (((C2343031Ggs) aLambdaS882S0100000_51.l0).f4907m.getForeground() != null) {
            ((C2343031Ggs) aLambdaS882S0100000_51.l0).f4907m.setForeground(null);
        }
        ((C2343031Ggs) aLambdaS882S0100000_51.l0).f4907m.setHasBind(true);
        ((C2343031Ggs) aLambdaS882S0100000_51.l0).p = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LiveLocalLifeViewModel liveLocalLifeViewModel = (LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0;
        C2340921GdT c2340921GdT = liveLocalLifeViewModel.K;
        if (c2340921GdT != null) {
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
            InterfaceC1511230pJu interfaceC1511230pJu = (InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class);
            if (interfaceC1511230pJu != null) {
                interfaceC1511230pJu.LIZLLL(c2340921GdT.LIZ, c2340921GdT.LIZIZ, c2340921GdT.LIZJ, c2340921GdT.LIZLLL, liveLocalLifeViewModel.a, "");
            }
        }
        ((LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0).K = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        final C083I c083i = new C083I(new ALambdaS882S0100000_51((EraseResultDagNet) aLambdaS882S0100000_51.l0, 210), new ALambdaS882S0100000_51((EraseResultDagNet) aLambdaS882S0100000_51.l0, 211));
        return new AbstractC753930Tb2(c083i) { // from class: X.0GEn
            public final C083I a;
            public final String b;

            {
                Intrinsics.checkNotNullParameter(c083i, "input");
                this.a = c083i;
                this.b = "InpaintingWaitAllReadyTask";
            }

            @Override // X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                if (!this.a.LIZ.invoke().booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.b);
                    sb.append(" Failed, isSecurityPass: false");
                    ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10005, new Throwable(StringBuilderCache.release(sb)));
                    return;
                }
                List<String> listInvoke = this.a.LIZIZ.invoke();
                if (!listInvoke.isEmpty()) {
                    if (!(listInvoke instanceof Collection) || !listInvoke.isEmpty()) {
                        Iterator<T> it = listInvoke.iterator();
                        while (it.hasNext()) {
                            if (((String) it.next()).length() > 0) {
                            }
                        }
                    }
                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.b);
                sb2.append(" Failed, outputPaths invalid: ");
                sb2.append(listInvoke.size());
                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10016, new Throwable(StringBuilderCache.release(sb2)));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context = ((SearchMixHotSpotFusionBottomBar) aLambdaS882S0100000_51.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (IMExtensionsKt.asFragmentActivity(context) != null) {
            return C0YSH.LIZ(((SearchMixHotSpotFusionBottomBar) aLambdaS882S0100000_51.l0).e.LIZIZ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS882S0100000_51 aLambdaS882S0100000_51) throws Throwable {
        int i;
        C2348521Gpj c2348521Gpj = (C2348521Gpj) aLambdaS882S0100000_51.l0;
        if (c2348521Gpj.LIZIZ) {
            i = R.layout.__res_0x7f0d457d;
        } else {
            i = R.layout.__res_0x7f0d457e;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c2348521Gpj.LJIILIIL.LJI()), i, ((C2348521Gpj) aLambdaS882S0100000_51.l0).LIZIZ(), true);
        return (RoundFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C2348521Gpj) aLambdaS882S0100000_51.l0).LIZLLL(), R.id._5e1_res_0x7f0acbc3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C1GXE c1gxe = C1GXE.LJII;
        final ReactNativeMonitorSession reactNativeMonitorSession = (ReactNativeMonitorSession) aLambdaS882S0100000_51.l0;
        c1gxe.getClass();
        new C1GXN();
        c1gxe.LJFF = reactNativeMonitorSession.LIZIZ;
        C1GXY.LJJIII();
        new C1GXR(new ITTLiveWebViewMonitor() { // from class: X.1GYz
            @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor
            public final void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                Integer numValueOf = Integer.valueOf(i);
                InterfaceC20308614Rt interfaceC20308614Rt = (InterfaceC20308614Rt) reactNativeMonitorSession.LJ.LIZ(InterfaceC20308614Rt.class);
                if (interfaceC20308614Rt != null) {
                    interfaceC20308614Rt.LJIILL(str, numValueOf, jSONObject, jSONObject2);
                }
            }
        });
        C1GYO c1gyoLJJ = reactNativeMonitorSession.LJJ();
        if (c1gyoLJJ != null) {
            c1gyoLJJ.LJII();
            c1gyoLJJ.LIZLLL();
            c1gyoLJJ.LJIIIZ();
        }
        return c1gxe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        TypingLogRecord typingLogRecord = (TypingLogRecord) aLambdaS882S0100000_51.l0;
        DmtEditText dmtEditText = typingLogRecord.LIZ;
        if (dmtEditText != null) {
            dmtEditText.c.remove(typingLogRecord.LJFF);
        }
        TypingLogRecord typingLogRecord2 = (TypingLogRecord) aLambdaS882S0100000_51.l0;
        DmtEditText dmtEditText2 = typingLogRecord2.LIZ;
        if (dmtEditText2 != null) {
            dmtEditText2.removeTextChangedListener(typingLogRecord2.LJ);
        }
        ((TypingLogRecord) aLambdaS882S0100000_51.l0).LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2342871Ggc c2342871Ggc = (C2342871Ggc) aLambdaS882S0100000_51.l0;
        C2343301GhJ c2343301GhJ = c2342871Ggc.LJIIJ;
        if (c2343301GhJ == null) {
            c2343301GhJ = new C2343301GhJ(c2342871Ggc);
            c2342871Ggc.LJIIJ = c2343301GhJ;
        }
        c2342871Ggc.LJII = c2343301GhJ;
        C2342871Ggc c2342871Ggc2 = (C2342871Ggc) aLambdaS882S0100000_51.l0;
        C953060and c953060and = c2342871Ggc2.LJ;
        if (c953060and != null) {
            c2342871Ggc2.LIZLLL(c953060and, 1);
            c2342871Ggc2.LJ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        if (((C2343021Ggr) aLambdaS882S0100000_51.l0).f4906m.getForeground() != null) {
            ((C2343021Ggr) aLambdaS882S0100000_51.l0).f4906m.setForeground(null);
        }
        ((C2343021Ggr) aLambdaS882S0100000_51.l0).f4906m.setHasBind(true);
        ((C2343021Ggr) aLambdaS882S0100000_51.l0).p = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        IPoiLiveService iPoiLiveServiceLJIL;
        com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModel = (com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0;
        C2340931GdU c2340931GdU = liveLocalLifeViewModel.K;
        if (c2340931GdU != null && (iPoiLiveServiceLJIL = PoiLiveServiceDelegate.LJIL()) != null) {
            iPoiLiveServiceLJIL.LIZLLL(c2340931GdU.LIZ, c2340931GdU.LIZIZ, c2340931GdU.LIZJ, c2340931GdU.LIZLLL, liveLocalLifeViewModel.a, "");
        }
        ((com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel) aLambdaS882S0100000_51.l0).K = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C1HLD c1hld = (C1HLD) aLambdaS882S0100000_51.l0;
        c1hld.getClass();
        if (Math.abs(SystemClock.elapsedRealtime() - c1hld.A) >= 1000) {
            ((C1HLD) aLambdaS882S0100000_51.l0).wV();
            C1HLD c1hld2 = (C1HLD) aLambdaS882S0100000_51.l0;
            if (c1hld2.e != null) {
                C207616165z.LIZ(new ALambdaS935S0100000_51(c1hld2, 251));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C1HLE c1hle = (C1HLE) aLambdaS882S0100000_51.l0;
        c1hle.getClass();
        if (Math.abs(SystemClock.elapsedRealtime() - c1hle.A) >= 1000) {
            ((C1HLE) aLambdaS882S0100000_51.l0).vV();
            C1HLE c1hle2 = (C1HLE) aLambdaS882S0100000_51.l0;
            if (c1hle2.e != null) {
                C207616165z.LIZ(new ALambdaS935S0100000_51(c1hle2, 254));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        PermissionGuideView permissionGuideView = ((ScanFragment) aLambdaS882S0100000_51.l0).C;
        if (permissionGuideView != null) {
            ViewExtensionsKt.makeGone(permissionGuideView);
        }
        ScanSurfaceView scanSurfaceView = ((ScanFragment) aLambdaS882S0100000_51.l0).q;
        if (scanSurfaceView != null) {
            scanSurfaceView.LJI();
        }
        ScanSurfaceView scanSurfaceView2 = ((ScanFragment) aLambdaS882S0100000_51.l0).q;
        if (scanSurfaceView2 != null) {
            scanSurfaceView2.LJIIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(ALambdaS882S0100000_51 aLambdaS882S0100000_51) throws JSONException {
        View hybridView;
        IECLiveHybridComponent iECLiveHybridComponent = ((C1185050gpo) aLambdaS882S0100000_51.l0).LJ;
        if (iECLiveHybridComponent != null) {
            hybridView = iECLiveHybridComponent.getHybridView();
        } else {
            hybridView = null;
        }
        if (hybridView instanceof AnnieCard) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slide_status", 1);
            ((HybridCard) hybridView).sendJsEvent("ecom.promotion_list.slide", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(ALambdaS882S0100000_51 aLambdaS882S0100000_51) throws JSONException {
        View hybridView;
        IECLiveHybridComponent iECLiveHybridComponent = ((C1185050gpo) aLambdaS882S0100000_51.l0).LJ;
        if (iECLiveHybridComponent != null) {
            hybridView = iECLiveHybridComponent.getHybridView();
        } else {
            hybridView = null;
        }
        if (hybridView instanceof AnnieCard) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slide_status", 0);
            ((HybridCard) hybridView).sendJsEvent("ecom.promotion_list.slide", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        if (((StableFloatFloatGroup) aLambdaS882S0100000_51.l0).LIZLLL()) {
            StableFloatFloatGroup stableFloatFloatGroup = (StableFloatFloatGroup) aLambdaS882S0100000_51.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(stableFloatFloatGroup.LIZ, stableFloatFloatGroup.LIZIZ);
            InterfaceC2347761GoV interfaceC2347761GoV = ((StableFloatFloatGroup) aLambdaS882S0100000_51.l0).LIZJ;
            if (interfaceC2347761GoV != null) {
                interfaceC2347761GoV.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        AnchorPermissionChecker anchorPermissionChecker = (AnchorPermissionChecker) aLambdaS882S0100000_51.l0;
        C1HPO c1hpo = anchorPermissionChecker.LJ;
        if (c1hpo != null) {
            c1hpo.LIZJ.dispose();
            anchorPermissionChecker.LIZJ(new AnchorChecker.CheckState.Cancel(c1hpo.LIZ), c1hpo.LIZIZ);
        }
        ((AnchorPermissionChecker) aLambdaS882S0100000_51.l0).LJ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        QuickGifWidget quickGifWidget = (QuickGifWidget) aLambdaS882S0100000_51.l0;
        C2263741DcH c2263741DcH = new C2263741DcH(quickGifWidget, GifScene.QUICK_GIF, quickGifWidget.b, quickGifWidget.LJ(), ((QuickGifWidget) aLambdaS882S0100000_51.l0).i, 16);
        final QuickGifWidget quickGifWidget2 = (QuickGifWidget) aLambdaS882S0100000_51.l0;
        c2263741DcH.o = new InterfaceC1512505pI() { // from class: X.1HNh
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                quickGifWidget2.LJ().e.loadMore();
            }
        };
        return c2263741DcH;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        int iLJIILLIIL;
        PullExtendLayout pullExtendLayout = (PullExtendLayout) aLambdaS882S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendLayout.d;
        if (interfaceC2348861GqH != null) {
            iLJIILLIIL = interfaceC2348861GqH.LJIILLIIL();
        } else {
            iLJIILLIIL = 0;
        }
        pullExtendLayout.LJIIJJI(-iLJIILLIIL, new ALambdaS882S0100000_51((PullExtendLayout) aLambdaS882S0100000_51.l0, 338), 2000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        int iLJIILLIIL;
        PullExtendRelativeLayout pullExtendRelativeLayout = (PullExtendRelativeLayout) aLambdaS882S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendRelativeLayout.d;
        if (interfaceC2348861GqH != null) {
            iLJIILLIIL = interfaceC2348861GqH.LJIILLIIL();
        } else {
            iLJIILLIIL = 0;
        }
        PullExtendRelativeLayout.LJIIJJI(pullExtendRelativeLayout, -iLJIILLIIL, 2000L, false, new ALambdaS882S0100000_51((PullExtendRelativeLayout) aLambdaS882S0100000_51.l0, 345), 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context = ((SearchMixChallengeBottomBarNew) aLambdaS882S0100000_51.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (IMExtensionsKt.asFragmentActivity(context) != null) {
            return C2359791HIw.LIZJ.LJII(((SearchMixChallengeBottomBarNew) aLambdaS882S0100000_51.l0).a.getFragment());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        String str;
        AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct;
        AwemeLiteStruct liteInfo = ((Aweme) aLambdaS882S0100000_51.l0).getLiteInfo();
        if (liteInfo != null && (awemeLiteFeedFissionStruct = liteInfo.feedFission) != null) {
            str = awemeLiteFeedFissionStruct.inviteToken;
        } else {
            str = null;
        }
        C19921012qD.LIZIZ(str, ((Aweme) aLambdaS882S0100000_51.l0).getAid(), ((Aweme) aLambdaS882S0100000_51.l0).getAuthorUid(), "feed");
        C779860Ubl.LIZJ("DyliteGoldWechatTaskServiceImpl", "onWechatBottomClick jump success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        String str;
        AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct;
        AwemeLiteStruct liteInfo = ((Aweme) aLambdaS882S0100000_51.l0).getLiteInfo();
        if (liteInfo != null && (awemeLiteFeedFissionStruct = liteInfo.feedFission) != null) {
            str = awemeLiteFeedFissionStruct.inviteToken;
        } else {
            str = null;
        }
        C19921012qD.LIZIZ(str, ((Aweme) aLambdaS882S0100000_51.l0).getAid(), ((Aweme) aLambdaS882S0100000_51.l0).getAuthorUid(), "panel");
        C779860Ubl.LIZJ("DyliteGoldWechatTaskServiceImpl", "onWechatPanelIconClick jump success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        if (((C1HHJ) ((C1HHK) aLambdaS882S0100000_51.l0)).LJI.LJFF() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((C1HHJ) ((C1HHK) aLambdaS882S0100000_51.l0)).LJI.LJFF());
            sb.append("_period_display_times");
            return StringBuilderCache.release(sb);
        }
        return "button_period_display_times";
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        if (((C1HHJ) ((C1HHK) aLambdaS882S0100000_51.l0)).LJI.LJFF() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((C1HHJ) ((C1HHK) aLambdaS882S0100000_51.l0)).LJI.LJFF());
            sb.append("_period_start_time");
            return StringBuilderCache.release(sb);
        }
        return "button_period_start_time";
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((C2336001GPj) aLambdaS882S0100000_51.l0).getClass();
        Request request = ((C2336001GPj) aLambdaS882S0100000_51.l0).LJII.request();
        Intrinsics.checkNotNullExpressionValue(request, "httpCall.request()");
        String path = request.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "httpCall.request().path");
        Request request2 = ((C2336001GPj) aLambdaS882S0100000_51.l0).LJII.request();
        Intrinsics.checkNotNullExpressionValue(request2, "httpCall.request()");
        String url = request2.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "httpCall.request().url");
        String strLIZ = C1277620jF7.LIZ(path, url, null);
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C1419180mvR c1419180mvR = (C1419180mvR) aLambdaS882S0100000_51.l0;
        RevenueRequestStickerEffectStatusResultModel revenueRequestStickerEffectStatusResultModel = new RevenueRequestStickerEffectStatusResultModel();
        C1HWD c1hwd = new C1HWD();
        c1hwd.LIZ(Boolean.FALSE);
        c1hwd.LIZIZ("");
        revenueRequestStickerEffectStatusResultModel.LIZIZ(c1hwd);
        revenueRequestStickerEffectStatusResultModel.LIZ(RevenueRequestStickerEffectStatusResultModel.Code.Failed);
        c1419180mvR.finishWithResult(revenueRequestStickerEffectStatusResultModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LivePromotionListParams livePromotionListParams;
        Bundle arguments = ((LivePromotionListFragment) aLambdaS882S0100000_51.l0).getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("initial_params");
        }
        if (!(serializable instanceof LivePromotionListParams) || (livePromotionListParams = (LivePromotionListParams) serializable) == null) {
            return new LivePromotionListParams("", "", "", "", false, -1, null, "", null, null, null, false, null, true, false, false, null, null, null, 0, null);
        }
        return livePromotionListParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2335721GOh c2335721GOhLJIIJJI = C2335721GOh.LJIIJJI();
        Intrinsics.checkExpressionValueIsNotNull(c2335721GOhLJIIJJI, "AdTrackerSDKImpl.getInstance()");
        Context context = c2335721GOhLJIIJJI.LIZIZ;
        Intrinsics.checkExpressionValueIsNotNull(context, "AdTrackerSDKImpl.getInstance().context");
        C1GNB c1gnb = ((C2SRule) aLambdaS882S0100000_51.l0).LIZJ;
        if (Intrinsics.areEqual(context.getPackageName(), "com.ss.android.article.news")) {
            final Set<Integer> set = C952100am5.LIZ;
            final Map<String, String> map = C952100am5.LIZIZ;
            final Set<String> set2 = C952100am5.LIZJ;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1GN6[]{new C1GN6(set) { // from class: X.1GN5
                public final Set<Integer> LIZIZ;

                {
                    this.LIZIZ = set;
                }

                @Override // X.C1GN6
                public final void LIZ(String str, JSONObject jSONObject) {
                    long jOptLong = jSONObject.optLong("value");
                    String strOptString = jSONObject.optString("log_extra");
                    LogExtra.LIZLLL.getClass();
                    if (this.LIZIZ.contains(Integer.valueOf(LogExtra.LIZIZ(strOptString))) && C2335341GMv.LIZ(jOptLong, strOptString) != null) {
                        super.LIZ(str, jSONObject);
                    }
                }
            }, new C1GN6(map) { // from class: X.1GN8
                public final Map<String, String> LIZIZ;

                {
                    this.LIZIZ = map;
                }

                @Override // X.C1GN6
                public final void LIZ(String str, JSONObject jSONObject) {
                    if (Intrinsics.areEqual(str, "start_track")) {
                        super.LIZ(str, jSONObject);
                        return;
                    }
                    String str2 = this.LIZIZ.get(str);
                    if (str2 != null && str2.length() != 0) {
                        super.LIZ(str2, jSONObject);
                    } else {
                        super.LIZ(str, jSONObject);
                    }
                }
            }, new C1GN6(set2) { // from class: X.1GN7
                public final Set<String> LIZIZ;

                {
                    this.LIZIZ = set2;
                }

                @Override // X.C1GN6
                public final void LIZ(String str, JSONObject jSONObject) {
                    if (Intrinsics.areEqual(str, "start_track")) {
                        if (!this.LIZIZ.contains(jSONObject.optString("track_label"))) {
                            return;
                        }
                    } else if (!this.LIZIZ.contains(str)) {
                        return;
                    }
                    super.LIZ(str, jSONObject);
                }
            }, new C1GN6() { // from class: X.1GNA
                @Override // X.C1GN6
                public final void LIZ(String str, JSONObject jSONObject) {
                    if (Intrinsics.areEqual(str, "show")) {
                        String strOptString = jSONObject.optString(Scene.SCENE_SERVICE);
                        if (Intrinsics.areEqual(strOptString, "return") || Intrinsics.areEqual(strOptString, "change_channel") || Intrinsics.areEqual(jSONObject.optString("tag"), "video_end_ad")) {
                            return;
                        }
                    }
                    super.LIZ(str, jSONObject);
                }
            }});
            if (listListOf.isEmpty()) {
                return new C1GN6() { // from class: X.1GN9
                    @Override // X.C1GN6
                    public final void LIZ(String str, JSONObject jSONObject) {
                    }
                };
            }
            C1GN6 c1gn6 = (C1GN6) listListOf.get(0);
            int size = listListOf.size();
            C1GN6 c1gn62 = c1gn6;
            for (int i = 1; i < size; i++) {
                if (c1gn62 != null) {
                    c1gn62.LIZ = (C1GN6) listListOf.get(i);
                    c1gn62 = c1gn62.LIZ;
                } else {
                    c1gn62 = null;
                }
            }
            if (c1gn62 == null) {
                return c1gn6;
            }
            c1gn62.LIZ = c1gnb;
            return c1gn6;
        }
        return new C1GN6() { // from class: X.1GN9
            @Override // X.C1GN6
            public final void LIZ(String str, JSONObject jSONObject) {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        BuyNowPrefetchPitayaJudger.LIZIZ = true;
        String strOptString = ((JSONObject) aLambdaS882S0100000_51.l0).optString("product_id");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BuyNowPrefetchPitayaJudger");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessage pdp_submit_order_preloading ");
        sb.append(strOptString);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        BuyNowPrefetchPitayaJudger.LIZ("pdp").LIZJ = strOptString;
        if (BuyNowPrefetchPitayaJudger.LIZJ("pdp")) {
            BuyNowPrefetchPitayaJudger.LIZIZ("pdp");
            BuyNowPrefetchPitayaJudger.LIZ.put("pdp", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        String str;
        RoomCartIcons roomCartIcons;
        ShoppingCart shoppingCart = (ShoppingCart) aLambdaS882S0100000_51.l0;
        boolean z = shoppingCart.ecContext.il1().getValue().getBoolean("EXTRA_IS_D_ROOM", false);
        C2347221Gnd value = ((ShoppingCart) aLambdaS882S0100000_51.l0).ecContext.bl1().getValue();
        if (value == null || (roomCartIcons = value.LIZJ) == null || (str = roomCartIcons.animatedIconUrl) == null) {
            str = "";
        }
        C2346411GmK c2346411GmK = ((ShoppingCart) aLambdaS882S0100000_51.l0).ecContext;
        return new C15FM(shoppingCart.createImageModel(z, str, (Integer) ((InterfaceC1162304Zu) c2346411GmK.i.LIZ(c2346411GmK, C2346411GmK.G[6])).getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        HybridSettingManagerImplV2 hybridSettingManagerImplV2 = (HybridSettingManagerImplV2) aLambdaS882S0100000_51.l0;
        HybridSettingInitConfig hybridSettingInitConfig = hybridSettingManagerImplV2.LIZ;
        hybridSettingManagerImplV2.getClass();
        try {
            Field declaredField = TTNetInit.class.getDeclaredField("sNotifiedColdStartFinsish");
            declaredField.setAccessible(true);
            if (declaredField.getBoolean(null)) {
                MonitorLog.i("HybridSettingRequestServiceV2_init", "setting request use ttnet");
                return new TTNetSettingRequestService(hybridSettingInitConfig);
            }
            MonitorLog.i("HybridSettingRequestServiceV2_init", "setting request use default cause by ttnet not init");
            return new C2337771GWe(hybridSettingInitConfig);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.hyb12", "det8reser", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            MonitorLog.e("HybridSettingRequestServiceV2_init", "setting request use default cause by Throwable");
            return new C2337771GWe(hybridSettingInitConfig);
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Class<?> cls;
        WebViewDataManager webViewDataManager = (WebViewDataManager) aLambdaS882S0100000_51.l0;
        C2269781Dm1 c2269781Dm1LIZLLL = webViewDataManager.LIZIZ.LIZLLL(webViewDataManager.LIZLLL());
        String str = webViewDataManager.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use config ");
        sb.append(c2269781Dm1LIZLLL);
        MonitorLog.i(str, StringBuilderCache.release(sb));
        IWebViewMonitorHelper.Config config = c2269781Dm1LIZLLL.LIZIZ;
        if (config != null && config.LIZJ != null && webViewDataManager.LIZLLL() != null) {
            HashMap map = new HashMap();
            WebView webViewLIZLLL = webViewDataManager.LIZLLL();
            if (webViewLIZLLL != null) {
                cls = webViewLIZLLL.getClass();
            } else {
                cls = null;
            }
            map.put("config_from_class", String.valueOf(cls));
            InternalWatcher.LIZ(null, "interface_monitor", map, null);
        }
        return c2269781Dm1LIZLLL.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        String strRelease;
        PuppetValue puppetValue = (PuppetValue) aLambdaS882S0100000_51.l0;
        synchronized (puppetValue.LJI) {
            if (puppetValue.LIZLLL == null && puppetValue.LJII == null) {
                if (BdpTrace.ENABLE) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FL.");
                    sb.append(puppetValue.LIZ.LIZ);
                    sb.append('_');
                    sb.append(puppetValue.LIZJ);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("TIMEOUT ");
                sb2.append(puppetValue.LJIIJJI);
                puppetValue.LJII = new C1HBJ(new TimeoutEvent(StringBuilderCache.release(sb2)), "");
                PuppetValue puppetValue2 = (PuppetValue) aLambdaS882S0100000_51.l0;
                puppetValue2.LIZIZ(puppetValue2.LJII, null, "TIMEOUT", puppetValue2.LJIIJJI);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        BuyNowPrefetchPitayaJudger.LIZIZ = true;
        String strOptString = ((JSONObject) aLambdaS882S0100000_51.l0).optString("product_id");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BuyNowPrefetchPitayaJudger");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessage live_preload_use_pitaya ");
        sb.append(strOptString);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        BuyNowPrefetchPitayaJudger.LIZ("live").LIZJ = strOptString;
        if (BuyNowPrefetchPitayaJudger.LIZJ("live")) {
            BuyNowPrefetchPitayaJudger.LIZIZ("live");
            BuyNowPrefetchPitayaJudger.LIZ.put("live", null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$239(kotlin.jvm.internal.ALambdaS882S0100000_51 r5) {
        /*
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession r0 = (com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession) r0
            X.1GYO r0 = r0.LJJ()
            if (r0 == 0) goto L46
            boolean r1 = r0.LJII()
            r0 = 1
            if (r1 != r0) goto L46
        L11:
            r4 = 0
            if (r0 == 0) goto L48
            X.1GZE r3 = new X.1GZE
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession r0 = (com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession) r0
            android.webkit.WebView r2 = r0.LJJIIJ()
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession r0 = (com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession) r0
            X.1GYO r0 = r0.LJJ()
            if (r0 == 0) goto L2c
            java.util.List r4 = r0.LJ()
        L2c:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession r0 = (com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession) r0
            X.0qEZ r1 = r0.LJ
            java.lang.Class<X.14Rt> r0 = X.InterfaceC20308614Rt.class
            java.lang.Object r1 = r1.LIZ(r0)
            X.14Rt r1 = (X.InterfaceC20308614Rt) r1
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession r0 = (com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession) r0
            X.1GYO r0 = r0.LJJ()
            r3.<init>(r2, r4, r1, r0)
            return r3
        L46:
            r0 = 0
            goto L11
        L48:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS882S0100000_51.invoke$239(kotlin.jvm.internal.ALambdaS882S0100000_51):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ((MiniAppPluginServiceImpl) aLambdaS882S0100000_51.l0).getClass();
        try {
            InteractionGameInitService interactionGameInitService = (InteractionGameInitService) InteractionServiceManager.INSTANCE.getService(InteractionGameInitService.class);
            if (interactionGameInitService != null) {
                interactionGameInitService.initMiniGame();
            } else {
                Reflect.on("com.byted.mgl.minigame.merge.interaction.init.InteractionInitService").create().call("initMiniGame");
            }
        } catch (ReflectException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.min66", "trinmigaser", "com/bytedance/common/utility/reflect/ReflectException", ProfileManager.VERSION);
            BdpLogger.w("MiniAppPluginServiceImpl", "Mini Game SDK init failed", e);
        } catch (ClassNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.min66", "trinmigaser", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            BdpLogger.w("MiniAppPluginServiceImpl", "Mini Game SDK init failed", e2);
        }
        IGamePreloadService iGamePreloadService = (IGamePreloadService) InteractionServiceManager.INSTANCE.getService(IGamePreloadService.class);
        if (iGamePreloadService != null) {
            iGamePreloadService.preloadSocialGameMetas();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        EnterpriseSupplementaryViewModel enterpriseSupplementaryViewModel = (EnterpriseSupplementaryViewModel) aLambdaS882S0100000_51.l0;
        enterpriseSupplementaryViewModel.getClass();
        EnterpriseSupplementaryApi.LIZ.getClass();
        Disposable disposableSubscribe = C411330Fxo.LIZ().getAuditExtraInfo(enterpriseSupplementaryViewModel.a).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(enterpriseSupplementaryViewModel, 246), 49), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(enterpriseSupplementaryViewModel, 247), 49));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        enterpriseSupplementaryViewModel.c.add(disposableSubscribe);
        return mutableLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        ScanFragment scanFragment = (ScanFragment) aLambdaS882S0100000_51.l0;
        scanFragment.getClass();
        if (Math.abs(SystemClock.elapsedRealtime() - scanFragment.B) >= 1000) {
            C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scan_album, click entry, mCameraOnly=");
            sb.append(((ScanFragment) aLambdaS882S0100000_51.l0).e);
            c2360451HLk.LIZ(StringBuilderCache.release(sb));
            ScanFragment scanFragment2 = (ScanFragment) aLambdaS882S0100000_51.l0;
            if (!scanFragment2.e) {
                scanFragment2.xV();
                ScanFragment scanFragment3 = (ScanFragment) aLambdaS882S0100000_51.l0;
                if (scanFragment3.c != null) {
                    C207616165z.LIZ(new ALambdaS935S0100000_51(scanFragment3, 255));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context = C2274291DtI.LJFF((InfiniSlideSlipBottomStickerComponent) aLambdaS882S0100000_51.l0);
        final InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aLambdaS882S0100000_51.l0;
        InfiniGeneralGesture.Listener listener = new InfiniGeneralGesture.Listener() { // from class: X.0U8M
            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final boolean LJIJ() {
                MutableLiveData mutableLiveDataRR0;
                InterfaceC771620U8n interfaceC771620U8nM1 = infiniSlideSlipBottomStickerComponent.m1();
                if (interfaceC771620U8nM1 != null && (mutableLiveDataRR0 = interfaceC771620U8nM1.rR0()) != null && Intrinsics.areEqual(mutableLiveDataRR0.getValue(), Boolean.TRUE)) {
                    InterfaceC771620U8n interfaceC771620U8nM12 = infiniSlideSlipBottomStickerComponent.m1();
                    if (interfaceC771620U8nM12 != null) {
                        interfaceC771620U8nM12.AN0();
                    }
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LIZLLL(InfiniGeneralGesture.Listener.Direction direction) {
                Intrinsics.checkNotNullParameter(direction, "direction");
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LJ(InfiniGeneralGesture.Listener.Direction direction) {
                Intrinsics.checkNotNullParameter(direction, "direction");
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0133  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0133 A[EDGE_INSN: B:77:0x0133->B:72:0x0133 BREAK  A[LOOP:0: B:66:0x011d->B:78:0x011d]] */
            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJFF(com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener.Direction r12) {
                /*
                    Method dump skipped, instructions count: 315
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0U8M.LJFF(com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture$Listener$Direction):void");
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final boolean LIZJ(float f, float f2) {
                MutableLiveData mutableLiveDataZm;
                InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = infiniSlideSlipBottomStickerComponent;
                View view = infiniSlideSlipBottomStickerComponent2.b1;
                if (view != null && view.getVisibility() == 0) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    int i = iArr[0];
                    int i2 = iArr[1];
                    float f3 = 2;
                    float fAbs = i - (Math.abs(((Number) infiniSlideSlipBottomStickerComponent2.J4.getValue()).floatValue() - view.getWidth()) / f3);
                    float fFloatValue = ((Number) infiniSlideSlipBottomStickerComponent2.J4.getValue()).floatValue() + fAbs;
                    float fAbs2 = i2 - (Math.abs(((Number) infiniSlideSlipBottomStickerComponent2.K4.getValue()).floatValue() - view.getHeight()) / f3);
                    float fFloatValue2 = ((Number) infiniSlideSlipBottomStickerComponent2.K4.getValue()).floatValue() + fAbs2;
                    if (fAbs <= f && f <= fFloatValue && fAbs2 <= f2 && f2 <= fFloatValue2 && !infiniSlideSlipBottomStickerComponent.LJIILJJIL()) {
                        NoteMobUtils.LJII(infiniSlideSlipBottomStickerComponent.getCreationData());
                        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent3 = infiniSlideSlipBottomStickerComponent;
                        if (infiniSlideSlipBottomStickerComponent3.u1) {
                            infiniSlideSlipBottomStickerComponent3.LLLLLLLZIL("click_highlight_entrance", true, false, true, 1);
                        } else if (MixMaterialEditOneClickFilm.LIZ(infiniSlideSlipBottomStickerComponent3.getCreationData())) {
                            Object value = null;
                            C0UC9 c0uc9 = (C0UC9) infiniSlideSlipBottomStickerComponent3.b.LJIILIIL(null, C0UC9.class);
                            if (c0uc9 != null && (mutableLiveDataZm = c0uc9.Zm()) != null) {
                                value = mutableLiveDataZm.getValue();
                            }
                            if (value instanceof C0UCT) {
                                String string = C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent3).getString(R.string.__res_0x7f11b4d3, C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent3).getString(R.string.__res_0x7f116484), C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent3).getString(R.string.__res_0x7f112a5d));
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent3), string);
                                return true;
                            }
                        }
                        return true;
                    }
                }
                if (infiniSlideSlipBottomStickerComponent.LJIILJJIL()) {
                    infiniSlideSlipBottomStickerComponent.LLLLLLLZIL("single_tap", false, false, true, 1);
                    return true;
                }
                return false;
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        InfiniGeneralGesture infiniGeneralGesture = new InfiniGeneralGesture(context, listener);
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = (InfiniSlideSlipBottomStickerComponent) aLambdaS882S0100000_51.l0;
        infiniGeneralGesture.LJFF = true;
        infiniGeneralGesture.LJI = true;
        infiniGeneralGesture.LJII = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(infiniGeneralGesture.LIZJ);
        infiniGeneralGesture.LJIIIIZZ = viewConfiguration.getScaledPagingTouchSlop() * 2;
        infiniGeneralGesture.LJIIL = viewConfiguration.getScaledMinimumFlingVelocity();
        infiniGeneralGesture.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(C2274291DtI.LJ(infiniSlideSlipBottomStickerComponent2).getWindow());
        return infiniGeneralGesture;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context = C2274291DtI.LJFF((InfiniSlideEntranceComponent) aLambdaS882S0100000_51.l0);
        final InfiniSlideEntranceComponent infiniSlideEntranceComponent = (InfiniSlideEntranceComponent) aLambdaS882S0100000_51.l0;
        InfiniGeneralGesture.Listener listener = new InfiniGeneralGesture.Listener() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.InfiniSlideEntranceComponent$gesutre$2$1
            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final boolean LJIJ() {
                MutableLiveData mutableLiveDataRR0;
                InterfaceC771620U8n interfaceC771620U8nU0 = infiniSlideEntranceComponent.u0();
                if (interfaceC771620U8nU0 != null && (mutableLiveDataRR0 = interfaceC771620U8nU0.rR0()) != null && Intrinsics.areEqual(mutableLiveDataRR0.getValue(), Boolean.TRUE)) {
                    InterfaceC771620U8n interfaceC771620U8nU02 = infiniSlideEntranceComponent.u0();
                    if (interfaceC771620U8nU02 != null) {
                        interfaceC771620U8nU02.AN0();
                    }
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LIZLLL(InfiniGeneralGesture.Listener.Direction direction) {
                Intrinsics.checkNotNullParameter(direction, "direction");
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LJ(InfiniGeneralGesture.Listener.Direction direction) {
                Intrinsics.checkNotNullParameter(direction, "direction");
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00bd A[EDGE_INSN: B:83:0x00bd->B:45:0x00bd BREAK  A[LOOP:0: B:71:0x013d->B:84:0x013d]] */
            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJFF(com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener.Direction r11) {
                /*
                    Method dump skipped, instructions count: 350
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.InfiniSlideEntranceComponent$gesutre$2$1.LJFF(com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture$Listener$Direction):void");
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final boolean LIZJ(float f, float f2) {
                String str;
                MutableLiveData mutableLiveDataZm;
                InfiniSlideEntranceScene infiniSlideEntranceSceneT0 = infiniSlideEntranceComponent.t0();
                View view = infiniSlideEntranceSceneT0.g;
                if (view != null && view.getVisibility() == 0) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    int i = iArr[0];
                    int i2 = iArr[1];
                    float f3 = 2;
                    float fAbs = i - (Math.abs(((Number) infiniSlideEntranceSceneT0.h.getValue()).floatValue() - view.getWidth()) / f3);
                    float fFloatValue = ((Number) infiniSlideEntranceSceneT0.h.getValue()).floatValue() + fAbs;
                    float fAbs2 = i2 - (Math.abs(((Number) infiniSlideEntranceSceneT0.i.getValue()).floatValue() - view.getHeight()) / f3);
                    float fFloatValue2 = ((Number) infiniSlideEntranceSceneT0.i.getValue()).floatValue() + fAbs2;
                    if (fAbs <= f && f <= fFloatValue && fAbs2 <= f2 && f2 <= fFloatValue2 && !infiniSlideEntranceComponent.z0().LJIILJJIL()) {
                        NoteMobUtils.LJII(infiniSlideEntranceComponent.getCreationData());
                        InfiniSlideEntranceScene infiniSlideEntranceSceneT02 = infiniSlideEntranceComponent.t0();
                        if (Intrinsics.areEqual(infiniSlideEntranceSceneT02.g, infiniSlideEntranceSceneT02.b)) {
                            str = "click_highlight_entrance";
                        } else {
                            str = "click_more";
                        }
                        InfiniSlideEntranceComponent infiniSlideEntranceComponent2 = infiniSlideEntranceComponent;
                        if (!infiniSlideEntranceComponent2.s) {
                            if (MixMaterialEditOneClickFilm.LIZ(infiniSlideEntranceComponent2.getCreationData())) {
                                Object value = null;
                                C0UC9 c0uc9 = (C0UC9) infiniSlideEntranceComponent2.b.LJIILIIL(null, C0UC9.class);
                                if (c0uc9 != null && (mutableLiveDataZm = c0uc9.Zm()) != null) {
                                    value = mutableLiveDataZm.getValue();
                                }
                                if (value instanceof C0UCT) {
                                    String string = C2274291DtI.LJ(infiniSlideEntranceComponent2).getString(R.string.__res_0x7f11b4d3, C2274291DtI.LJ(infiniSlideEntranceComponent2).getString(R.string.__res_0x7f116484), C2274291DtI.LJ(infiniSlideEntranceComponent2).getString(R.string.__res_0x7f112a5d));
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(infiniSlideEntranceComponent2), string);
                                }
                            }
                            return true;
                        }
                        InfiniSlideEntranceScene infiniSlideEntranceSceneT03 = infiniSlideEntranceComponent2.t0();
                        if (Intrinsics.areEqual(infiniSlideEntranceSceneT03.g, infiniSlideEntranceSceneT03.d) && infiniSlideEntranceSceneT03.LLJJIJIIJIL().LIZ()) {
                            infiniSlideEntranceComponent.setState(AFLambdaS375S0000000_18.get$arr$(222));
                        }
                        infiniSlideEntranceComponent.z0().LLLLLLLZIL(str, true, false, true, 1);
                        return true;
                    }
                }
                if (infiniSlideEntranceComponent.z0().LJIILJJIL()) {
                    infiniSlideEntranceComponent.z0().LLLLLLLZIL("single_tap", false, false, true, 1);
                    return true;
                }
                return false;
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        InfiniGeneralGesture infiniGeneralGesture = new InfiniGeneralGesture(context, listener);
        InfiniSlideEntranceComponent infiniSlideEntranceComponent2 = (InfiniSlideEntranceComponent) aLambdaS882S0100000_51.l0;
        infiniGeneralGesture.LJFF = true;
        infiniGeneralGesture.LJI = true;
        infiniGeneralGesture.LJII = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(infiniGeneralGesture.LIZJ);
        infiniGeneralGesture.LJIIIIZZ = viewConfiguration.getScaledPagingTouchSlop() * 2;
        infiniGeneralGesture.LJIIL = viewConfiguration.getScaledMinimumFlingVelocity();
        infiniGeneralGesture.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(C2274291DtI.LJ(infiniSlideEntranceComponent2).getWindow());
        return infiniGeneralGesture;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        Context context = C2274291DtI.LJFF((GenericTemplateEntranceComponent) aLambdaS882S0100000_51.l0);
        final GenericTemplateEntranceComponent genericTemplateEntranceComponent = (GenericTemplateEntranceComponent) aLambdaS882S0100000_51.l0;
        InfiniGeneralGesture.Listener listener = new InfiniGeneralGesture.Listener() { // from class: X.0UCI
            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final boolean LJIJ() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LIZLLL(InfiniGeneralGesture.Listener.Direction direction) {
                Intrinsics.checkNotNullParameter(direction, "direction");
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final void LJ(InfiniGeneralGesture.Listener.Direction direction) {
                Intrinsics.checkNotNullParameter(direction, "direction");
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJFF(com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener.Direction r6) {
                /*
                    Method dump skipped, instructions count: 271
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0UCI.LJFF(com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture$Listener$Direction):void");
            }

            @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.Listener
            public final boolean LIZJ(float f, float f2) {
                C0UD0 c0ud0X0;
                GenericTemplateEntranceScene genericTemplateEntranceScene = (GenericTemplateEntranceScene) genericTemplateEntranceComponent.u.getValue();
                View view = genericTemplateEntranceScene.b;
                if (view != null && view.getVisibility() == 0) {
                    int[] iArr = new int[2];
                    View view2 = genericTemplateEntranceScene.b;
                    View view3 = null;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                        view2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                    float f3 = iArr[0];
                    float f4 = iArr[1];
                    View view4 = genericTemplateEntranceScene.b;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                        view4 = null;
                    }
                    float width = view4.getWidth() + f3;
                    View view5 = genericTemplateEntranceScene.b;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("entranceContainer");
                    } else {
                        view3 = view5;
                    }
                    float height = view3.getHeight() + f4;
                    if (f3 <= f && f <= width && f4 <= f2 && f2 <= height && (c0ud0X0 = genericTemplateEntranceComponent.x0()) != null && !c0ud0X0.LJJII()) {
                        return false;
                    }
                }
                C0UD0 c0ud0X02 = genericTemplateEntranceComponent.x0();
                if (c0ud0X02 == null || !c0ud0X02.LJJII()) {
                    return false;
                }
                C0UD0 c0ud0X03 = genericTemplateEntranceComponent.x0();
                if (c0ud0X03 != null) {
                    c0ud0X03.bC("click_tap", false, true);
                }
                return true;
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        InfiniGeneralGesture infiniGeneralGesture = new InfiniGeneralGesture(context, listener);
        GenericTemplateEntranceComponent genericTemplateEntranceComponent2 = (GenericTemplateEntranceComponent) aLambdaS882S0100000_51.l0;
        infiniGeneralGesture.LJFF = true;
        infiniGeneralGesture.LJI = true;
        infiniGeneralGesture.LJII = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(infiniGeneralGesture.LIZJ);
        infiniGeneralGesture.LJIIIIZZ = viewConfiguration.getScaledPagingTouchSlop() * 2;
        infiniGeneralGesture.LJIIL = viewConfiguration.getScaledMinimumFlingVelocity();
        infiniGeneralGesture.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(C2274291DtI.LJ(genericTemplateEntranceComponent2).getWindow());
        return infiniGeneralGesture;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C1113960ez9 c1113960ez9 = new C1113960ez9();
        final GenericTemplateCutScene genericTemplateCutScene = (GenericTemplateCutScene) aLambdaS882S0100000_51.l0;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = genericTemplateCutScene.getUiStates().getState().LJ.peekContent().booleanValue();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        c1113960ez9.LIZIZ = new ALambdaS324S0300000_51(genericTemplateCutScene, booleanRef, booleanRef2, 37);
        c1113960ez9.LIZ = new Function4<Boolean, Float, Float, Float, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene$areaClipHelper$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Float f, Float f2, Float f3) {
                boolean z;
                boolean zBooleanValue = bool.booleanValue();
                float fFloatValue = f.floatValue();
                float fFloatValue2 = f2.floatValue();
                float fFloatValue3 = f3.floatValue();
                Ref.BooleanRef booleanRef3 = booleanRef2;
                if (!zBooleanValue && !booleanRef3.element) {
                    z = false;
                } else {
                    z = true;
                }
                booleanRef3.element = z;
                genericTemplateCutScene.getUiActions().LIZJ.invoke(Boolean.valueOf(zBooleanValue), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue3));
                return Unit.INSTANCE;
            }
        };
        c1113960ez9.LIZJ = new ALambdaS324S0300000_51(genericTemplateCutScene, booleanRef, booleanRef2, 38);
        return c1113960ez9;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        DyliteGoldWechatTaskServiceImpl dyliteGoldWechatTaskServiceImpl = (DyliteGoldWechatTaskServiceImpl) aLambdaS882S0100000_51.l0;
        dyliteGoldWechatTaskServiceImpl.taskLive.observeForever(new AObserverS277S0100000_51(dyliteGoldWechatTaskServiceImpl, 21));
        C779860Ubl.LIZJ("DyliteGoldWechatTaskServiceImpl", "ColdLaunchOb: initObserve");
        Task.callInBackground(new ACallableS437S0100000_51((DyliteGoldWechatTaskServiceImpl) aLambdaS882S0100000_51.l0, 15));
        DowngradeTriggerServiceImpl.LJI().LIZ().subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51((DyliteGoldWechatTaskServiceImpl) aLambdaS882S0100000_51.l0, 280), 50), new AConsumerS138S0100000_51((Function1) AFLambdaS356S0000000_4.get$arr$(618), 50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        long j;
        long j2;
        ((C2361571HPs) aLambdaS882S0100000_51.l0).getClass();
        ((C2361571HPs) aLambdaS882S0100000_51.l0).LIZLLL();
        C2361571HPs c2361571HPs = (C2361571HPs) aLambdaS882S0100000_51.l0;
        int i = c2361571HPs.LJFF;
        if (i <= 0) {
            j = 10;
        } else {
            j = i;
        }
        int i2 = c2361571HPs.LJI;
        if (i2 <= 0) {
            j2 = 5;
        } else {
            j2 = i2;
        }
        Disposable disposableLJFF = c2361571HPs.LJFF(j, j2, new ALambdaS882S0100000_51(c2361571HPs, 51), new ALambdaS882S0100000_51((C2361571HPs) aLambdaS882S0100000_51.l0, 52));
        if (disposableLJFF != null) {
            ((C2361571HPs) aLambdaS882S0100000_51.l0).LIZJ = disposableLJFF;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C2344691GjY c2344691GjY;
        C0OP6 c0op6;
        PromotionLinearLayoutManager promotionLinearLayoutManager = ((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0).g;
        if (promotionLinearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            promotionLinearLayoutManager = null;
        }
        int iFindFirstVisibleItemPosition = promotionLinearLayoutManager.findFirstVisibleItemPosition();
        LivePromotionListPageAdapter livePromotionListPageAdapter = ((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0).h;
        if (livePromotionListPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            livePromotionListPageAdapter = null;
        }
        int i = iFindFirstVisibleItemPosition - (livePromotionListPageAdapter.d ? 1 : 0);
        LiveData<PagedList<C2344691GjY>> liveData = ((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0).LLJJL().u;
        if (liveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageListLiveData");
            liveData = null;
        }
        PagedList<C2344691GjY> value = liveData.getValue();
        int realIndex = 0;
        if (value != null && i >= 0 && i < value.size() && (c2344691GjY = value.get(i)) != null && (c0op6 = c2344691GjY.LIZ) != null && (!c0op6.isOnTopExplaining())) {
            realIndex = c0op6.getRealIndex();
        }
        return Integer.valueOf(realIndex);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LivePromotionListViewModel livePromotionListViewModelLLJJL = ((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0).LLJJL();
        PromotionRecyclerView promotionRecyclerView = ((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0).f;
        LivePromotionListPageAdapter livePromotionListPageAdapter = null;
        if (promotionRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            promotionRecyclerView = null;
        }
        PromotionLinearLayoutManager promotionLinearLayoutManager = ((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0).g;
        if (promotionLinearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            promotionLinearLayoutManager = null;
        }
        LivePromotionListPageAdapter livePromotionListPageAdapter2 = ((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0).h;
        if (livePromotionListPageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            livePromotionListPageAdapter = livePromotionListPageAdapter2;
        }
        return new InstantAddOnFloorManager(livePromotionListViewModelLLJJL, promotionRecyclerView, promotionLinearLayoutManager, livePromotionListPageAdapter, new ALambdaS984S0100000_48((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0, 0), new ALambdaS932S0100000_48((LivePromotionListListingPresenter) aLambdaS882S0100000_51.l0, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        int i;
        C2338071GXi c2338071GXi = (C2338071GXi) aLambdaS882S0100000_51.l0;
        c2338071GXi.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlankDetectData{template='");
        sb.append(c2338071GXi.LIZ);
        sb.append('\'');
        sb.append(", percentage=");
        sb.append(c2338071GXi.LIZIZ);
        sb.append(", width=");
        sb.append(c2338071GXi.LIZJ);
        sb.append(", height=");
        sb.append(c2338071GXi.LIZLLL);
        sb.append(", alpha=");
        sb.append(c2338071GXi.LJ);
        sb.append(", elementCount=");
        sb.append(0);
        sb.append('}');
        String data = StringBuilderCache.release(sb);
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        C1561780qdR.LIZ("LynxBlankData_Template", data);
        C1553440qPz.LIZ("LynxBlankData_Template");
        if (((C2338071GXi) aLambdaS882S0100000_51.l0).LJFF != null) {
            StringBuilder sb2 = new StringBuilder();
            List<C1907740zdR> dataList = ((C2338071GXi) aLambdaS882S0100000_51.l0).LJFF;
            Intrinsics.checkExpressionValueIsNotNull(dataList, "dataList");
            Iterator it = ((ArrayList) dataList).iterator();
            loop0: while (true) {
                i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(next);
                    sb3.append(' ');
                    sb2.append(StringBuilderCache.release(sb3));
                    i++;
                    if (i >= 6) {
                        break;
                    }
                }
                String string = sb2.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
                C1561780qdR.LIZ("LynxBlankData_Element", string);
                C1553440qPz.LIZ("LynxBlankData_Element");
                StringsKt.clear(sb2);
            }
            if (i != 0) {
                String string2 = sb2.toString();
                Intrinsics.checkExpressionValueIsNotNull(string2, "builder.toString()");
                C1561780qdR.LIZ("LynxBlankData_Element", string2);
                C1553440qPz.LIZ("LynxBlankData_Element");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS882S0100000_51 aLambdaS882S0100000_51) throws JSONException {
        boolean z;
        MutableLiveData<C2341281Ge3> mutableLiveDataEl1;
        C2341281Ge3 value;
        C1484910odS c1484910odSLIZJ;
        List<String> listLIZIZ;
        ILiveEnterRoomScene scene;
        ILivePreviewBusinessSession session;
        Context context = ((com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton) aLambdaS882S0100000_51.l0).a;
        Bundle bundle = new Bundle();
        com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton liveLocalLifeIconButton = (com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton) aLambdaS882S0100000_51.l0;
        ToolbarMatchInterface toolbarMatchInterface = liveLocalLifeIconButton.f;
        if (toolbarMatchInterface != null && toolbarMatchInterface.getSource() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && liveLocalLifeIconButton.e != null) {
            bundle.putStringArrayList("url_list", new ArrayList<>(liveLocalLifeIconButton.e));
        } else {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(liveLocalLifeIconButton.c);
            if (liveLocalLifeViewModelLIZ != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ.el1()) != null && (value = mutableLiveDataEl1.getValue()) != null && (c1484910odSLIZJ = value.LIZJ()) != null && (listLIZIZ = c1484910odSLIZJ.LIZIZ()) != null) {
                bundle.putStringArrayList("url_list", new ArrayList<>(listLIZIZ));
            }
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(liveLocalLifeIconButton.c);
        bundle.putString("log_extra", liveLocalLifeRoomInfoLIZLLL.getLogExtra());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from_merge", liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge());
        jSONObject.put("enter_method", liveLocalLifeRoomInfoLIZLLL.getEnterMethod());
        jSONObject.put("action_type", liveLocalLifeRoomInfoLIZLLL.getActionType());
        bundle.putString("mob_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        bundle.putBoolean("is_portrait", liveLocalLifeRoomInfoLIZLLL.isPortrait());
        bundle.putBoolean("is_landscape_room", !liveLocalLifeRoomInfoLIZLLL.isPortrait());
        bundle.putBoolean("icon_shown", false);
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge = liveLocalLifeIconButton.j;
        if (iLivePreviewBusinessBridge != null && (session = iLivePreviewBusinessBridge.getSession()) != null) {
            scene = session.getScene();
        } else {
            scene = null;
        }
        bundle.putBoolean("is_preview", Intrinsics.areEqual(scene, ILiveEnterRoomScene.PreviewToolbar.INSTANCE));
        com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton liveLocalLifeIconButton2 = (com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton) aLambdaS882S0100000_51.l0;
        C2341111Gdm c2341111Gdm = new C2341111Gdm(context, bundle, liveLocalLifeIconButton2.c, liveLocalLifeIconButton2.j);
        c2341111Gdm.LIZ(new ACListenerS87S0100000_51((com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton) aLambdaS882S0100000_51.l0, 3));
        return c2341111Gdm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        C1GXE c1gxe = C1GXE.LJII;
        final H5MonitorSession h5MonitorSession = (H5MonitorSession) aLambdaS882S0100000_51.l0;
        c1gxe.getClass();
        C1GXN c1gxn = new C1GXN();
        c1gxn.LJFF = "HybridMonitor";
        c1gxn.LJIJJLI = "douyin";
        c1gxn.LIZIZ = C1GXY.LJJIII();
        c1gxn.LJ = new String[]{c1gxe.LJIIIZ(h5MonitorSession.LJJIIJ())};
        ITTLiveWebViewMonitor iTTLiveWebViewMonitor = new ITTLiveWebViewMonitor(h5MonitorSession) { // from class: X.1GYG
            public final SoftReference<H5MonitorSession> LIZ;

            {
                this.LIZ = new SoftReference<>(h5MonitorSession);
            }

            @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor
            public final void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                H5MonitorSession h5MonitorSession2;
                SoftReference<H5MonitorSession> softReference = this.LIZ;
                if (softReference != null && (h5MonitorSession2 = softReference.get()) != null) {
                    h5MonitorSession2.LJIILL(str, Integer.valueOf(i), jSONObject, jSONObject2);
                }
            }
        };
        c1gxn.LJII = iTTLiveWebViewMonitor;
        c1gxn.LJI = new C1GXR(iTTLiveWebViewMonitor);
        if (h5MonitorSession.LIZIZ) {
            c1gxn.LJIILL = true;
            C1GYO c1gyoLJJ = h5MonitorSession.LJJ();
            if (c1gyoLJJ != null) {
                c1gxn.LJIIIIZZ = c1gyoLJJ.LIZJ();
                c1gxn.LJIIIZ = c1gyoLJJ.LJII();
                c1gxn.LJIIJJI = c1gyoLJJ.LJIIIZ();
                c1gxn.LJIIL = c1gyoLJJ.LIZLLL();
                c1gxn.LJIIJ = c1gyoLJJ.LJI();
                c1gxn.LJIILIIL = c1gyoLJJ.LJIIIIZZ();
            }
            if (h5MonitorSession.LJJIIJ() != null) {
                h5MonitorSession.LJIILJJIL = new MonitorJSBListener(h5MonitorSession.LJJIIJ());
            }
        }
        if (h5MonitorSession.LJJIIJ() != null) {
            c1gxe.LJFF(c1gxn);
        }
        return c1gxe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS882S0100000_51 aLambdaS882S0100000_51) throws JSONException {
        boolean z;
        MutableLiveData<C2341291Ge4> mutableLiveDataEl1;
        C2341291Ge4 value;
        C1484910odS c1484910odSLIZJ;
        List<String> listLIZIZ;
        ILiveEnterRoomScene scene;
        ILivePreviewBusinessSession session;
        Context context = ((LiveLocalLifeIconButton) aLambdaS882S0100000_51.l0).a;
        Bundle bundle = new Bundle();
        LiveLocalLifeIconButton liveLocalLifeIconButton = (LiveLocalLifeIconButton) aLambdaS882S0100000_51.l0;
        ToolbarMatchInterface toolbarMatchInterface = liveLocalLifeIconButton.f;
        if (toolbarMatchInterface != null && toolbarMatchInterface.getSource() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && liveLocalLifeIconButton.e != null) {
            bundle.putStringArrayList("url_list", new ArrayList<>(liveLocalLifeIconButton.e));
        } else {
            com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(liveLocalLifeIconButton.c);
            if (liveLocalLifeViewModelLIZ != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ.el1()) != null && (value = mutableLiveDataEl1.getValue()) != null && (c1484910odSLIZJ = value.LIZJ()) != null && (listLIZIZ = c1484910odSLIZJ.LIZIZ()) != null) {
                bundle.putStringArrayList("url_list", new ArrayList<>(listLIZIZ));
            }
        }
        com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(liveLocalLifeIconButton.c);
        bundle.putString("log_extra", liveLocalLifeRoomInfoLJFF.getLogExtra());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from_merge", liveLocalLifeRoomInfoLJFF.getEnterFromMerge());
        jSONObject.put("enter_method", liveLocalLifeRoomInfoLJFF.getEnterMethod());
        jSONObject.put("action_type", liveLocalLifeRoomInfoLJFF.getActionType());
        bundle.putString("mob_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        bundle.putBoolean("is_portrait", liveLocalLifeRoomInfoLJFF.isPortrait());
        bundle.putBoolean("is_landscape_room", !liveLocalLifeRoomInfoLJFF.isPortrait());
        bundle.putBoolean("icon_shown", false);
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge = liveLocalLifeIconButton.j;
        if (iLivePreviewBusinessBridge != null && (session = iLivePreviewBusinessBridge.getSession()) != null) {
            scene = session.getScene();
        } else {
            scene = null;
        }
        bundle.putBoolean("is_preview", Intrinsics.areEqual(scene, ILiveEnterRoomScene.PreviewToolbar.INSTANCE));
        LiveLocalLifeIconButton liveLocalLifeIconButton2 = (LiveLocalLifeIconButton) aLambdaS882S0100000_51.l0;
        LiveLocalLifeAnchorViewWebpDelegate liveLocalLifeAnchorViewWebpDelegate = new LiveLocalLifeAnchorViewWebpDelegate(context, bundle, liveLocalLifeIconButton2.c, liveLocalLifeIconButton2.j);
        liveLocalLifeAnchorViewWebpDelegate.LIZ(new ACListenerS87S0100000_51((LiveLocalLifeIconButton) aLambdaS882S0100000_51.l0, 8));
        return liveLocalLifeAnchorViewWebpDelegate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        int i;
        int i2;
        FloatableFloatGroup floatableFloatGroup = (FloatableFloatGroup) aLambdaS882S0100000_51.l0;
        if (floatableFloatGroup.LJ != null) {
            InterfaceC2347751GoU interfaceC2347751GoU = floatableFloatGroup.LIZLLL;
            if (interfaceC2347751GoU != null) {
                interfaceC2347751GoU.LIZLLL();
            }
            View view = ((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LJ;
            if (view != null) {
                View viewLIZIZ = C758960Tj9.LIZIZ(view);
                FloatableFloatGroup floatableFloatGroup2 = (FloatableFloatGroup) aLambdaS882S0100000_51.l0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(floatableFloatGroup2.LIZ, floatableFloatGroup2.LJFF);
                FloatableFloatGroup floatableFloatGroup3 = (FloatableFloatGroup) aLambdaS882S0100000_51.l0;
                int[] iArr = floatableFloatGroup3.LJFF;
                int i3 = iArr[0];
                int i4 = iArr[1];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(floatableFloatGroup3.LIZIZ, iArr);
                FloatableFloatGroup floatableFloatGroup4 = (FloatableFloatGroup) aLambdaS882S0100000_51.l0;
                int[] iArr2 = floatableFloatGroup4.LJFF;
                int i5 = iArr2[0];
                int i6 = iArr2[1];
                FloatableFloatGroup.LJ(floatableFloatGroup4.LIZIZ, iArr2);
                if (((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LIZIZ.getLayoutParams().width > 0) {
                    i = ((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LIZIZ.getLayoutParams().width;
                } else {
                    i = ((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LJFF[0];
                }
                if (((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LIZIZ.getLayoutParams().height > 0) {
                    i2 = ((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LIZIZ.getLayoutParams().height;
                } else {
                    i2 = ((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LJFF[1];
                }
                FloatableFloatGroup floatableFloatGroup5 = (FloatableFloatGroup) aLambdaS882S0100000_51.l0;
                C2335081GLv c2335081GLv = new C2335081GLv((i5 - i3) - ((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LIZ.getPaddingLeft(), (i6 - i4) - ((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LIZ.getPaddingTop(), i, i2);
                FloatableFloatGroup floatableFloatGroup6 = (FloatableFloatGroup) aLambdaS882S0100000_51.l0;
                C2347731GoS c2347731GoS = floatableFloatGroup6.LIZJ;
                floatableFloatGroup5.LIZJ(view, c2335081GLv, c2347731GoS.LIZJ, c2347731GoS.LJFF, new ALambdaS324S0300000_51(view, floatableFloatGroup6, viewLIZIZ, 36));
                ((FloatableFloatGroup) aLambdaS882S0100000_51.l0).LJ = null;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$349(kotlin.jvm.internal.ALambdaS882S0100000_51 r11) {
        /*
            java.lang.Object r2 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r2
            X.0QfL r1 = r2.d
            kotlin.reflect.KProperty<java.lang.Object>[] r6 = com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer.h
            r4 = 1
            r0 = r6[r4]
            java.lang.Object r0 = r1.getValue(r2, r0)
            if (r0 == 0) goto Lcf
            java.lang.Object r2 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r2
            X.0QfL r1 = r2.e
            r5 = 2
            r0 = r6[r5]
            java.lang.Object r0 = r1.getValue(r2, r0)
            if (r0 == 0) goto Lcf
            java.lang.Object r2 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r2
            X.0QfL r1 = r2.g
            r3 = 4
            r0 = r6[r3]
            java.lang.Object r0 = r1.getValue(r2, r0)
            if (r0 == 0) goto Lcf
            java.lang.Object r2 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r2
            X.0QfL r1 = r2.d
            r0 = r6[r4]
            java.lang.Object r4 = r1.getValue(r2, r0)
            android.content.Context r4 = (android.content.Context) r4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.Object r2 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r2
            X.0QfL r1 = r2.e
            r0 = r6[r5]
            java.lang.Object r5 = r1.getValue(r2, r0)
            X.0Tfu r5 = (X.InterfaceC756950Tfu) r5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.Object r2 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r2
            X.0QfL r1 = r2.g
            r0 = r6[r3]
            java.lang.Object r7 = r1.getValue(r2, r0)
            X.0SG4 r7 = (X.C0SG4) r7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.Object r2 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r2
            X.0QfL r1 = r2.f
            r0 = 3
            r0 = r6[r0]
            java.lang.Object r6 = r1.getValue(r2, r0)
            X.0Seg r6 = (X.InterfaceC730710Seg) r6
            r8 = 0
            r9 = 0
            r10 = 24
            boolean r0 = com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt.LIZ(r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto Lc1
            X.1DRD r5 = new X.1DRD
            r5.<init>()
            r0 = 2131850895(0x7f11768f, float:1.9335365E38)
            java.lang.String r1 = r4.getString(r0)
            X.1DSc r0 = r5.LIZ
            r0.LIZIZ = r1
            r0 = 2131850894(0x7f11768e, float:1.9335363E38)
            java.lang.String r1 = r4.getString(r0)
            X.1DSc r0 = r5.LIZ
            r0.LIZ = r1
            r0 = 2131823818(0x7f110cca, float:1.9280446E38)
            java.lang.String r0 = r4.getString(r0)
            r5.LIZ(r0, r9)
            r0 = 2131828497(0x7f111f11, float:1.9289937E38)
            java.lang.String r3 = r4.getString(r0)
            Y.ACListenerS569S0100000_51 r2 = new Y.ACListenerS569S0100000_51
            java.lang.Object r1 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r1 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r1
            r0 = 18
            r2.<init>(r1, r0)
            r5.LIZIZ(r3, r2)
            r0 = 1218(0x4c2, float:1.707E-42)
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r4, r0, r5)
            r0.show()
        Lbe:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc1:
            java.lang.Object r0 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r0
            X.1In7 r0 = r0.b
            X.1In3 r0 = r0.LIZJ()
            r0.LJ()
            goto Lbe
        Lcf:
            java.lang.Object r0 = r11.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer) r0
            X.1In7 r0 = r0.b
            X.1In3 r0 = r0.LIZJ()
            r0.LJ()
            goto Lbe
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS882S0100000_51.invoke$349(kotlin.jvm.internal.ALambdaS882S0100000_51):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        GenericTemplateCutComponent$sceneActions$1$1 genericTemplateCutComponent$sceneActions$1$1 = new GenericTemplateCutComponent$sceneActions$1$1((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0);
        CutPageMode cutPageMode = ((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0).b;
        GenericTemplateCutComponent$sceneActions$1$2 genericTemplateCutComponent$sceneActions$1$2 = new GenericTemplateCutComponent$sceneActions$1$2((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0);
        final GenericTemplateCutComponent genericTemplateCutComponent = (GenericTemplateCutComponent) aLambdaS882S0100000_51.l0;
        return new C677150QaU(genericTemplateCutComponent$sceneActions$1$1, cutPageMode, new Function4<Boolean, Float, Float, Float, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$sceneActions$1$3
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Float f, Float f2, Float f3) {
                INLEPlayer iNLEPlayerLJIIIIZZ;
                bool.booleanValue();
                float fFloatValue = f.floatValue();
                float fFloatValue2 = f2.floatValue();
                float fFloatValue3 = f3.floatValue();
                GenericTemplateCutComponent genericTemplateCutComponent2 = genericTemplateCutComponent;
                genericTemplateCutComponent2.getClass();
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("moveVideo: ");
                sb.append(fFloatValue);
                sb.append(' ');
                sb.append(fFloatValue2);
                sb.append(", ");
                sb.append(fFloatValue3);
                ToolsLogUtil.d(c1098190eZi, "GenericTemplateCutComponent", StringBuilderCache.release(sb));
                NLETrack nLETrackLJJJLL = genericTemplateCutComponent2.s0().LJIIIZ().LJJJLL();
                if (nLETrackLJJJLL != null) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJLL.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ);
                    if (nLETimeSpaceNode != null) {
                        nLETimeSpaceNode.LJJIL(fFloatValue2);
                        nLETimeSpaceNode.LJJIZ(fFloatValue3);
                        nLETimeSpaceNode.LJJIJL(fFloatValue);
                    }
                }
                genericTemplateCutComponent2.s0().LIZJ();
                NLEMediaSessionPublic nLEMediaSessionPublic = genericTemplateCutComponent2.f13375m;
                if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                    ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).LLIL();
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS882S0100000_51((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0, 352), new ALambdaS987S0100000_51((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0, 52), new ALambdaS987S0100000_51((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0, 53), new ALambdaS935S0100000_51((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0, 275), new ALambdaS909S0100000_25((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0, 220), new ALambdaS953S0100000_16((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0, 80), new ALambdaS882S0100000_51((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0, 351), genericTemplateCutComponent$sceneActions$1$2, new ALambdaS847S0100000_16((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0, 1034), new ALambdaS847S0100000_16((GenericTemplateCutComponent) aLambdaS882S0100000_51.l0, 1035));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        LivePromotionListRefreshRepository livePromotionListRefreshRepository = (LivePromotionListRefreshRepository) aLambdaS882S0100000_51.l0;
        Disposable disposableSubscribe = livePromotionListRefreshRepository.LJFF.LIZIZ(livePromotionListRefreshRepository.LIZJ.LIZIZ().invoke().LJJJJJL(), ((LivePromotionListRefreshRepository) aLambdaS882S0100000_51.l0).LIZJ.LIZIZ().invoke().LJJIIZI(), ((LivePromotionListRefreshRepository) aLambdaS882S0100000_51.l0).LIZJ.LIZIZ().invoke().LJJJJI(), ((LivePromotionListRefreshRepository) aLambdaS882S0100000_51.l0).LIZJ.LIZIZ().invoke().LJJJJIZL()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51((LivePromotionListRefreshRepository) aLambdaS882S0100000_51.l0, 67), 16), new AConsumerS138S0100000_51((Function1) AFLambdaS377S0000000_19.get$arr$(88), 16));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, ((LivePromotionListRefreshRepository) aLambdaS882S0100000_51.l0).LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS882S0100000_51 aLambdaS882S0100000_51) {
        String strLJIIIIZZ;
        Object objCreateFailure;
        ((CategoryConfig) aLambdaS882S0100000_51.l0).getClass();
        boolean z = EntryController.T1;
        PromotionCategory promotionCategory = null;
        RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ = ControllerCenter.LJ(null, null).LJJLIIIJLLLLLLLZ();
        IRelatedInfoManager$RelatedInfoId iRelatedInfoManager$RelatedInfoId = IRelatedInfoManager$RelatedInfoId.SEARCH_PRODUCT_ID_LIST;
        String id = iRelatedInfoManager$RelatedInfoId.getIdStr();
        IRelatedInfoManager$Scene scene = IRelatedInfoManager$Scene.GOODS_LIST_TAB;
        relatedInfoManagerLJJLIIIJLLLLLLLZ.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == IRelatedInfoManager$Scene.PROMOTION_LIST && relatedInfoManagerLJJLIIIJLLLLLLLZ.LIZLLL != null) {
            strLJIIIIZZ = RelatedInfoManager.LJIIIIZZ(id, scene, relatedInfoManagerLJJLIIIJLLLLLLLZ.LIZLLL);
        } else {
            strLJIIIIZZ = RelatedInfoManager.LJIIIIZZ(id, scene, relatedInfoManagerLJJLIIIJLLLLLLLZ.LIZIZ);
        }
        if (Intrinsics.areEqual(strLJIIIIZZ, ABType.GOODS_LIST_RELATED_TAB_DEFAULT.getType()) || Intrinsics.areEqual(strLJIIIIZZ, ABType.GOODS_LIST_RELATED_TAB_HIGHLIGHT.getType())) {
            PromotionCategory promotionCategory2 = new PromotionCategory();
            promotionCategory2.setId(NativeCategoryId.JUST_SEARCH_TAB_ID.getId());
            promotionCategory2.setName(NativeCategoryName.JUST_SEARCH_TAB_NAME.getNameStr());
            promotionCategory2.setCategoryType(NativeCategoryType.JUST_SEARCH_TAB_TYPE.getType());
            promotionCategory2.setUniqueIndex(NativeCategoryUniqueIndex.JUST_SEARCH_TAB_UNIQUE_INDEX.getUniqueIndex());
            promotionCategory2.setNativeIndex(NativeCategoryTabIndex.JUST_SEARCH_TAB_INDEX.getIndex());
            ArrayList arrayList = new ArrayList();
            try {
                objCreateFailure = new JSONArray(ControllerCenter.LJ(null, null).LJJLIIIJLLLLLLLZ().LIZLLL(iRelatedInfoManager$RelatedInfoId.getIdStr(), scene));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ir.cat.cat2", "seatabcon", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONArray jSONArray = (JSONArray) objCreateFailure;
            if (jSONArray != null) {
                ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(arrayList, 49);
                try {
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArray.optString(i);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        aLambdaS934S0100000_50.invoke(strOptString);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.cat.cat2", "foea", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (!arrayList.isEmpty()) {
                promotionCategory2.setPromotionIds(arrayList);
                if (Intrinsics.areEqual(strLJIIIIZZ, ABType.GOODS_LIST_RELATED_TAB_HIGHLIGHT.getType())) {
                    promotionCategory2.setEnhanceType(1);
                }
                promotionCategory = promotionCategory2;
            }
        }
        return CollectionsKt__CollectionsJVMKt.listOf(promotionCategory);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(GenericTemplateCutScene genericTemplateCutScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplateCutScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(TitleSwitchHelperV2 titleSwitchHelperV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = titleSwitchHelperV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(UnitAbstractSession unitAbstractSession, int i) {
        super(0);
        this.$t = i;
        this.l0 = unitAbstractSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(CommerceActionDescriptorProducer commerceActionDescriptorProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = commerceActionDescriptorProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(EventContext eventContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = eventContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(AbstractC2347601GoF abstractC2347601GoF, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC2347601GoF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(C2345381Gkf c2345381Gkf, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2345381Gkf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewOnClickListenerC2360921HNf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS882S0100000_51(com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton liveLocalLifeIconButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLocalLifeIconButton;
    }
}
