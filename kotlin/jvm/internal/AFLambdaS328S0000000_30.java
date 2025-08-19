package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C06QV;
import X.C0A70;
import X.C0BEL;
import X.C0E5W;
import X.C0QEX;
import X.C0ZZ6;
import X.C12M5;
import X.C1408280mdr;
import X.C1408350mdy;
import X.C1423570n2W;
import X.C1423600n2Z;
import X.C1423630n2c;
import X.C1423640n2d;
import X.C1423650n2e;
import X.C1429170nBY;
import X.C1430760nE7;
import X.C1430970nES;
import X.C1431860nFt;
import X.C1433300nID;
import X.C1435400nLb;
import X.C1435470nLi;
import X.C1440380nTd;
import X.C1442310nWk;
import X.C1442340nWn;
import X.C1442740nXR;
import X.C1446510ndW;
import X.C1450940nkf;
import X.C1451700nlt;
import X.C1451710nlu;
import X.C1452940nnt;
import X.C1456000nsp;
import X.C1456640ntr;
import X.C1456980nuP;
import X.C1457080nuZ;
import X.C1457280nut;
import X.C1457290nuu;
import X.C1461850o2G;
import X.C1462200o2p;
import X.C1462320o31;
import X.C1462970o44;
import X.C1463490o4u;
import X.C1463540o4z;
import X.C1463550o50;
import X.C1463560o51;
import X.C1463580o53;
import X.C1463590o54;
import X.C1464370o6K;
import X.C1465310o7q;
import X.C1465690o8S;
import X.C1466420o9d;
import X.C1469120oDz;
import X.C1469760oF1;
import X.C1470570oGK;
import X.C1476650oQ8;
import X.C1478160oSZ;
import X.C1479670oV0;
import X.C1480740oWj;
import X.C1480860oWv;
import X.C1482060oYr;
import X.C1482800oa3;
import X.C1486130ofQ;
import X.C1486800ogV;
import X.C1587190rIQ;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C183P;
import X.C1859907Ac;
import X.C1860307Ag;
import X.C18CT;
import X.C1929407aL;
import X.C1GJ7;
import X.C2580609xB;
import X.C268930AZc;
import X.C288390BBy;
import X.C288400BBz;
import X.C289910BHu;
import X.C302980BnR;
import X.C303170Bnk;
import X.C624702Pa;
import X.C902440ZLr;
import X.C919110Zus;
import X.C941030aUE;
import X.C959320axj;
import X.InterfaceC1162704Zy;
import X.InterfaceC1418210mts;
import X.InterfaceC1447000neJ;
import X.InterfaceC1456630ntq;
import X.InterfaceC1463180o4P;
import X.InterfaceC1465670o8Q;
import X.InterfaceC1480150oVm;
import X.InterfaceC1486810ogW;
import X.InterfaceC1642340sjN;
import X.InterfaceC1644660sn7;
import X.InterfaceC638660Oub;
import X.InterfaceC956600atL;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.service.network.AnnieCall;
import com.bytedance.android.annie.service.network.AnnieResponse;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.websocket.SocketManager;
import com.bytedance.android.annie.xbridge.mix.FixedSizeDeque;
import com.bytedance.android.annie.xbridge.mix.IExternalMethodInjector;
import com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.base.abtest.LiveClientABKeys;
import com.bytedance.android.live.broadcast.BroadcastCastManager;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.InteractCastManager;
import com.bytedance.android.live.broadcast.api.InteractToolsRetrofitApi;
import com.bytedance.android.live.broadcast.api.model.AnchorApplyDetail;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.BroadcastConfig_BroadcastGuideConfig__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.BroadcastConfig__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.LiveDurationMissionInfoMessage__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.ObsAuditStatusInfo__ProtoDecoder;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.model.RoomStatusData;
import com.bytedance.android.live.broadcast.api.model.component.AudienceLimitSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.BottomToolBarComponent;
import com.bytedance.android.live.broadcast.api.model.component.CategoryComponent;
import com.bytedance.android.live.broadcast.api.model.component.CoverSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.CreateButtonComponent;
import com.bytedance.android.live.broadcast.api.model.component.CreateModeComponent;
import com.bytedance.android.live.broadcast.api.model.component.CustomerServiceComponent;
import com.bytedance.android.live.broadcast.api.model.component.LiveTopicComponent;
import com.bytedance.android.live.broadcast.api.model.component.LocationSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.TitleSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.TopAreaComponent;
import com.bytedance.android.live.broadcast.api.model.component.VisibilitySubComponent;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.broadcast.api.stable.TaskLevel;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewGameCategoryWidget;
import com.bytedance.android.live.broadcast.commerce.LiveCommerceEffectService;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatWindowManager;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatWindowWidget$floatContextRef$2$1;
import com.bytedance.android.live.broadcast.floatview.BroadcastVideoFloatWindowManager;
import com.bytedance.android.live.broadcast.floatview.MessagePriority;
import com.bytedance.android.live.broadcast.link.effect.LinkEffectHelper;
import com.bytedance.android.live.broadcast.presenter.ForenoticeSettingPresenter;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext;
import com.bytedance.android.live.broadcast.viewmodel.PreviewGamePromoteViewModel;
import com.bytedance.android.live.broadcast.widget.PreviewAddPoiWidget;
import com.bytedance.android.live.broadcast.widget.PreviewStickerWidget;
import com.bytedance.android.live.broadcastgame.InteractGameMonitorService;
import com.bytedance.android.live.broadcastgame.InteractGameService;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.channel.InteractSourceManager;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudNetworkExecutor;
import com.bytedance.android.live.broadcastgame.opengame.network.BootConfigResponse_Ability__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.BootConfigResponse_Crypt__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.BootConfigResponse_Domain__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.FollowStatusResponse_FollowInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetCryptResponse_Crypt__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetReportReasonListResponse_ReasonInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameCommonRetrofitInterceptor;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenRoomInfoResponse_RoomInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoResponse_UserInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoV2Response_UserInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.opengame.performance.OpenPlatformPerfDog;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeModuleService;
import com.bytedance.android.live.browser.jsbridge.base.IResultCode;
import com.bytedance.android.live.browser.jsbridge.base.ResultCodeEnumSerializer;
import com.bytedance.android.live.browser.utils.LiveBrowserDomainUtils;
import com.bytedance.android.live.browser.webview.config.LiveHybridSettingKeys;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.LiveEffectSQLHelper;
import com.bytedance.android.live.effect.api.IMiddlewareEffectServiceDelegate;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.presenter.LiveCommonInteractStickerManager;
import com.bytedance.android.live.effect.utils.LiveEffectBaseProxy;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.gson.BooleanTypeAdapter;
import com.bytedance.android.live.gson.ILiveGsonService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.gson.BaseListResponseTypeAdapter;
import com.bytedance.android.live.network.gson.BaseResponseTypeAdapter;
import com.bytedance.android.live.network.gson.EmptyResponseInstanceCreator;
import com.bytedance.android.live.network.gson.ExtraResponseInstanceCreator;
import com.bytedance.android.live.network.gson.LazyDataJsonAdapter;
import com.bytedance.android.live.network.gson.LazyExtraJsonAdapter;
import com.bytedance.android.live.network.gson.ListResponseTypeAdapter;
import com.bytedance.android.live.network.gson.ResponseTypeAdapter;
import com.bytedance.android.live.network.gson.SimpleResponseInstanceCreator;
import com.bytedance.android.live.network.impl.NetWorkService;
import com.bytedance.android.live.network.impl.utils.RetrofitProvider;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.shelf.AuditInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.MicroAppLabel;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAudienceServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAudienceServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformOuterServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformMgClient;
import com.bytedance.android.live.openplatform.impl.base.utils.OpenPlatformCommonRetrofitInterceptor;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.PresetCard;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.PresetCardList;
import com.bytedance.android.live.profit.redpacket.rush.RedPacketLynxDialog;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.share.LiveShareService;
import com.bytedance.android.live.service.LiveProfileProxyService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.announcement.AnnouncementServiceImpl;
import com.bytedance.android.livesdk.announcement.viewholder.AnnouncementFanGroupAdapter;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.BroadcastSDKServiceImpl;
import com.bytedance.android.livesdk.chatroom.end.vip.repos.VipStateRepository;
import com.bytedance.android.livesdk.chatroom.helper.LiveUserInterfaceTracer;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_VIDEO_MOCK_PREVIEW_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_VIDEO_MOCK_SIZE_CONFIG;
import com.bytedance.android.livesdk.config.MULTI_LINK_REQ_COMMON_PARAM_CONFIG;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.customize.DouyinAccountFollowTool;
import com.bytedance.android.livesdk.feed.LiveFeedOuterService;
import com.bytedance.android.livesdk.feed.services.AppointmentService;
import com.bytedance.android.livesdk.feed.tab.FeedUrlService;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowOuterService;
import com.bytedance.android.livesdk.floatview.inner.InnerLiveFloatWindowOuterService;
import com.bytedance.android.livesdk.gamecp.GamecpDependService;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.InitThread;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.interactivity.api.settings.config.LiveAnchorTopicConfig;
import com.bytedance.android.livesdk.linkvideo.DialogLifecycleOwner;
import com.bytedance.android.livesdk.livead.LiveAdServiceImpl;
import com.bytedance.android.livesdk.livead.LiveMiniAppService;
import com.bytedance.android.livesdk.liveinit.base.LiveBaseInitUnit;
import com.bytedance.android.livesdk.liveinit.base.LivePlayerInitUnit;
import com.bytedance.android.livesdk.liveinit.community.LiveBroadcastInitUnit;
import com.bytedance.android.livesdk.liveinit.community.LiveCommunityBaseUnit;
import com.bytedance.android.livesdk.liveinit.community.LiveInteractInitUnit;
import com.bytedance.android.livesdk.liveinit.community.LivePreinitUnit;
import com.bytedance.android.livesdk.liveinit.community.LivesdkInitUnit;
import com.bytedance.android.livesdk.liveinit.multilink.LiveMultiLinkInitUnit;
import com.bytedance.android.livesdk.liveinit.openplat.LiveOpenPlatformInitUnit;
import com.bytedance.android.livesdk.liveinit.other.LiveCompleteAfterInitUnit;
import com.bytedance.android.livesdk.liveinit.other.LiveInitLazyTaskUnit;
import com.bytedance.android.livesdk.liveinit.other.LiveInitLazyTaskUnitV2;
import com.bytedance.android.livesdk.liveinit.other.LiveInitLiveIOTask;
import com.bytedance.android.livesdk.liveinit.other.LiveOtherInitUnit;
import com.bytedance.android.livesdk.liveinit.other.LiveOtherLazyInitUnit;
import com.bytedance.android.livesdk.liveinit.revenue.LiveRevenueInitUnit;
import com.bytedance.android.livesdk.liveinit.revenue.LiveRevenueLazyInitUnit;
import com.bytedance.android.livesdk.locallife.LiveLocalLifeServiceImpl;
import com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig;
import com.bytedance.android.livesdk.log.ILoggerLifeManagerService;
import com.bytedance.android.livesdk.lottie.LottieService;
import com.bytedance.android.livesdk.microom.MicRoomService;
import com.bytedance.android.livesdk.module.I18nServices;
import com.bytedance.android.livesdk.module.LiveSDKService;
import com.bytedance.android.livesdk.network.predict.LiveNetworkPredict;
import com.bytedance.android.livesdk.notification.multilink.MultiLinkCaptureNotificationManager;
import com.bytedance.android.livesdk.performance.LiveFloatWindowDegradeManager;
import com.bytedance.android.livesdk.revenue.service.room.RevRoomServiceImpl$Companion$DISPOSED_ROOM_CONTEXT$2$1;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.LiveActionHandlerImpl;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.test.network.TestHttpClient;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethodRepository;
import com.bytedance.sdk.xbridge.cn.protocol.XBridge3MethodFinder;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public class AFLambdaS328S0000000_30 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(475);
    public final int $t;

    public static AFLambdaS328S0000000_30 get$arr$(int i) {
        AFLambdaS328S0000000_30 aFLambdaS328S0000000_30 = (AFLambdaS328S0000000_30) arr$.get(i);
        if (aFLambdaS328S0000000_30 != null) {
            return aFLambdaS328S0000000_30;
        }
        arr$.compareAndSet(i, null, new AFLambdaS328S0000000_30(i));
        return (AFLambdaS328S0000000_30) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$21(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return AnchorApplyDetail.c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return OpenPlatformPerfDog.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.TRUE;
    }

    public static final Object invoke$28(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ItemBubbleInfo.e;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.TRUE;
    }

    public static final Object invoke$30(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.BlockDetail.o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return "023009";
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return "023010";
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return "025001";
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return "023010";
    }

    public static final Object invoke$307(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ShelfInfo.w;
    }

    public static final Object invoke$308(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ProductIntroductionInfo.f;
    }

    public static final Object invoke$309(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ProductJumpSetting.f;
    }

    public static final Object invoke$31(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C0A70.d;
    }

    public static final Object invoke$310(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ProductLabelInfo.j;
    }

    public static final Object invoke$311(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ProductPriceInfo.f;
    }

    public static final Object invoke$312(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return AuditInfo.e;
    }

    public static final Object invoke$313(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ProductInfo.k;
    }

    public static final Object invoke$314(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ShelfMicroAppInfo.h;
    }

    public static final Object invoke$315(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ShelfCardInfo.L;
    }

    public static final Object invoke$316(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return MicroAppLabel.h;
    }

    public static final Object invoke$325(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ShelfCardInfo.L;
    }

    public static final Object invoke$326(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return PresetCardList.f;
    }

    public static final Object invoke$327(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ProductInfo.k;
    }

    public static final Object invoke$328(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ShelfInfo.w;
    }

    public static final Object invoke$329(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ProductInfo.k;
    }

    public static final Object invoke$330(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return PresetCard.h;
    }

    public static final Object invoke$331(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ShelfInfo.w;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$35(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return CreateModeComponent.e;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$356(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ShelfInfo.w;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$39(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1463550o50.i;
    }

    public static final Object invoke$40(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.BannerList.c;
    }

    public static final Object invoke$41(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1463550o50.i;
    }

    public static final Object invoke$42(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.ActivityBanner.g;
    }

    public static final Object invoke$43(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C0A70.d;
    }

    public static final Object invoke$44(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.BlockDetail.o;
    }

    public static final Object invoke$46(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ItemBubbleInfo.e;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$49(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1463580o53.h;
    }

    public static final Object invoke$51(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return CreateModeComponent.e;
    }

    public static final Object invoke$52(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.CreatePageConfig.e;
    }

    public static final Object invoke$57(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1463540o4z.k;
    }

    public static final Object invoke$58(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1463560o51.f3380m;
    }

    public static final Object invoke$59(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1463590o54.h;
    }

    public static final Object invoke$61(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ItemBubbleInfo.e;
    }

    public static final Object invoke$62(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ItemDotInfo.e;
    }

    public static final Object invoke$63(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.GroupConfig.d;
    }

    public static final Object invoke$64(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.TabConfig.d;
    }

    public static final Object invoke$65(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.TabConfig.d;
    }

    public static final Object invoke$66(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.ConfigItem.v;
    }

    public static final Object invoke$67(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.GroupConfig.d;
    }

    public static final Object invoke$68(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return RoomCreateInfo.ConfigItem.v;
    }

    public static final Object invoke$77(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C2580609xB.d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS328S0000000_30(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return PublishSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1452940nnt.LIZIZ(MessageSource.PAUSE_LIVE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1452940nnt.LIZIZ(MessageSource.INSTALL_GAME_GUIDE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1452940nnt.LIZIZ(MessageSource.PERFORMANCE_TEMP);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1452940nnt.LIZIZ(MessageSource.HEAD_SET);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1452940nnt.LIZIZ(MessageSource.HEAD_SET);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1452940nnt.LIZIZ(MessageSource.LOW_VOLUME);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new AnnouncementFanGroupAdapter(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new ForenoticeSettingPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new BroadcastFloatWindowManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C183P.LIZ(BroadcastFloatWindowWidget$floatContextRef$2$1.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new BroadcastVideoFloatWindowManager();
    }

    public static final Object invoke$135(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new Object();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LinkEffectHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new BroadcastService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new PreviewStickerWidget();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new PreInitFragmentContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new BroadcastCastManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new PreviewAddPoiWidget() { // from class: X.0my7
            @Override // com.bytedance.android.live.broadcast.widget.PreviewAddPoiWidget, com.bytedance.ies.sdk.widgets.Widget
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d3892;
            }

            @Override // com.bytedance.android.live.broadcast.widget.PreviewAddPoiWidget, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.live.broadcast.widget.PreviewAddPoiWidget, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onCreate() {
                super.onCreate();
                if (cc() != 0) {
                    xh();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new PreviewGameCategoryWidget() { // from class: X.0nXY
            @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewGameCategoryWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
            public final String LLIZ() {
                return "PreviewLiveInfoGameCategoryWidget";
            }

            @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget, com.bytedance.ies.sdk.widgets.Widget
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d388f;
            }

            @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewGameCategoryWidget, com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewGameCategoryWidget, com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onCreate() {
                super.onCreate();
                if (cc() != 0) {
                    xh();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1621630sBy.LJJIII(R.string.__res_0x7f1196a0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1621630sBy.LJJIII(R.string.__res_0x7f1196a1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new InteractCastManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CloudNetworkExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1466420o9d();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new HashMap();
    }

    public static final Object invoke$208(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BootConfigResponse_Ability__ProtoDecoder.Companion.getClass();
        return BootConfigResponse_Ability__ProtoDecoder.META;
    }

    public static final Object invoke$209(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BootConfigResponse_Domain__ProtoDecoder.Companion.getClass();
        return BootConfigResponse_Domain__ProtoDecoder.META;
    }

    public static final Object invoke$210(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BootConfigResponse_Crypt__ProtoDecoder.Companion.getClass();
        return BootConfigResponse_Crypt__ProtoDecoder.META;
    }

    public static final Object invoke$211(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        FollowStatusResponse_FollowInfo__ProtoDecoder.Companion.getClass();
        return FollowStatusResponse_FollowInfo__ProtoDecoder.META;
    }

    public static final Object invoke$212(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        GetCryptResponse_Crypt__ProtoDecoder.Companion.getClass();
        return GetCryptResponse_Crypt__ProtoDecoder.META;
    }

    public static final Object invoke$213(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        GetReportReasonListResponse_ReasonInfo__ProtoDecoder.Companion.getClass();
        return GetReportReasonListResponse_ReasonInfo__ProtoDecoder.META;
    }

    public static final Object invoke$214(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder.Companion.getClass();
        return GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new ConcurrentHashSet();
    }

    public static final Object invoke$218(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        OpenRoomInfoResponse_RoomInfo__ProtoDecoder.Companion.getClass();
        return OpenRoomInfoResponse_RoomInfo__ProtoDecoder.META;
    }

    public static final Object invoke$219(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        OpenUserInfoResponse_UserInfo__ProtoDecoder.Companion.getClass();
        return OpenUserInfoResponse_UserInfo__ProtoDecoder.META;
    }

    public static final Object invoke$220(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        OpenUserInfoV2Response_UserInfo__ProtoDecoder.Companion.getClass();
        return OpenUserInfoV2Response_UserInfo__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1606010rmm.LIZIZ.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ToastUtil.centerToast("已开启性能测试！");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ToastUtil.centerToast("性能测试时间已达标，自动结束性能测试");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ToastUtil.centerToast("性能测试已结束");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new InterfaceC1463180o4P() { // from class: X.0o43
            public final List<String> LIZ = new ArrayList();

            @Override // X.InterfaceC1463180o4P
            public final List<String> LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1463180o4P
            public final void clear() {
                ((ArrayList) this.LIZ).clear();
            }

            @Override // X.InterfaceC1463180o4P
            public final void LIZIZ(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (id.length() == 0) {
                    return;
                }
                if (((ArrayList) this.LIZ).contains(id)) {
                    ((ArrayList) this.LIZ).remove(id);
                }
                ((ArrayList) this.LIZ).add(id);
            }

            @Override // X.InterfaceC1463180o4P
            public final void LIZJ(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (id.length() == 0) {
                    return;
                }
                if (((ArrayList) this.LIZ).contains(id)) {
                    ((ArrayList) this.LIZ).remove(id);
                }
                ((ArrayList) this.LIZ).add(0, id);
            }

            @Override // X.InterfaceC1463180o4P
            public final void LIZLLL(List<InteractEntranceCell> iconList) {
                Intrinsics.checkNotNullParameter(iconList, "iconList");
                if (((ArrayList) this.LIZ).isEmpty()) {
                    for (InteractEntranceCell interactEntranceCell : iconList) {
                        ((ArrayList) this.LIZ).add(interactEntranceCell.LJI());
                    }
                    return;
                }
                if (C1424180n3V.LIZ.getValue().LJ()) {
                    ((ArrayList) this.LIZ).clear();
                    for (InteractEntranceCell interactEntranceCell2 : iconList) {
                        ((ArrayList) this.LIZ).add(interactEntranceCell2.LJI());
                    }
                    return;
                }
                Iterator<T> it = iconList.iterator();
                while (it.hasNext()) {
                    String strLJI = ((InteractEntranceCell) it.next()).LJI();
                    if (!((ArrayList) this.LIZ).contains(strLJI)) {
                        ((ArrayList) this.LIZ).add(strLJI);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1440380nTd();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1463490o4u();
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1462320o31();
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1860307Ag();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1466420o9d();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1GJ7.LIZ("__jsb_permission");
    }

    public static final Object invoke$26(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BroadcastConfig_BroadcastGuideConfig__ProtoDecoder.Companion.getClass();
        return BroadcastConfig_BroadcastGuideConfig__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1457290nuu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return PublishSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1457280nut();
    }

    public static final Object invoke$27(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CategoryNode__ProtoDecoder.Companion.getClass();
        return CategoryNode__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1435470nLi();
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveCommonInteractStickerManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C0ZZ6() { // from class: X.0nNM
            @Override // X.C0ZZ6
            public final void LIZ(final Function1 effectHandler, String effectId, final Function0 failHandler) {
                Intrinsics.checkNotNullParameter(effectId, "effectId");
                Intrinsics.checkNotNullParameter(effectHandler, "effectHandler");
                Intrinsics.checkNotNullParameter(failHandler, "failHandler");
                C1435430nLe.LIZ(LiveEffectContextFactoryDelegate$Type.VR).getEffectManager().fetchEffect(effectId, new IFetchEffectListener() { // from class: X.0G0m
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        effectHandler.invoke(effect);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        failHandler.invoke();
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new InterfaceC1480150oVm() { // from class: X.0nrk
            @Override // X.InterfaceC1480150oVm
            public final String getEffectSDKVersion() {
                String effectSDKVersion = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getEffectSDKVersion();
                Intrinsics.checkNotNullExpressionValue(effectSDKVersion, "getEffectSDKVersion(...)");
                return effectSDKVersion;
            }

            @Override // X.InterfaceC1480150oVm
            public final DownloadableModelSupport LIZIZ() {
                initDownloadableModelSupport();
                if (!DownloadableModelSupport.isInitialized()) {
                    List<String> list = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.GIFT).LJII().LIZLLL();
                }
                if (DownloadableModelSupport.isInitialized()) {
                    return DownloadableModelSupport.getInstance();
                }
                return null;
            }

            @Override // X.InterfaceC1480150oVm
            public final void initDownloadableModelSupport() {
                if (!DownloadableModelSupport.isInitialized()) {
                    if (Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: X.04Xl
                        {
                            Boolean bool = Boolean.FALSE;
                            Boolean bool2 = Boolean.TRUE;
                        }
                    }.getValue(), Boolean.TRUE)) {
                        ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).initDownloadableModelSupportSafely();
                    } else {
                        ((IMiddleWareHostContext) ServiceManager.LJIIJ(IHostContext.class)).initDownloadableModelSupport();
                    }
                }
            }

            @Override // X.InterfaceC1480150oVm
            public final boolean LIZJ(AssetsModel model) {
                List<String> arrayList;
                String modelNames;
                Intrinsics.checkNotNullParameter(model, "model");
                if (C442650HHg.LIZIZ()) {
                    return true;
                }
                Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                C0AKR lokiExtraModel = model.getLokiExtraModel();
                if (lokiExtraModel == null || (arrayList = lokiExtraModel.getRequirements()) == null) {
                    arrayList = new ArrayList<>();
                }
                effect.setRequirements(arrayList);
                C0AKR lokiExtraModel2 = model.getLokiExtraModel();
                if (lokiExtraModel2 != null) {
                    modelNames = lokiExtraModel2.getModelNames();
                } else {
                    modelNames = null;
                }
                effect.setModelNames(modelNames);
                DownloadableModelSupport downloadableModelSupportLIZIZ = LIZIZ();
                if (downloadableModelSupportLIZIZ == null) {
                    return false;
                }
                List<String> list = LiveEffectContext.LJII;
                EffectManager effectManagerLIZLLL = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.GIFT).LIZLLL();
                effectManagerLIZLLL.markEffectUsed(effect);
                return downloadableModelSupportLIZIZ.areRequirementsReady(effectManagerLIZLLL, effect);
            }

            @Override // X.InterfaceC1480150oVm
            public final void LIZ(List list, Map map, final C1455370nro c1455370nro) {
                if (list == null) {
                    if (map == null) {
                        return;
                    } else {
                        list = CollectionsKt__CollectionsKt.emptyList();
                    }
                }
                DownloadableModelSupport downloadableModelSupportLIZIZ = LIZIZ();
                if (downloadableModelSupportLIZIZ != null) {
                    if (map != null) {
                        downloadableModelSupportLIZIZ.fetchResourcesByRequirementsAndModelNames((String[]) list.toArray(new String[0]), map, new IFetchResourceListener() { // from class: X.0nrm
                            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                            public final void onSuccess(long j) {
                                InterfaceC1455360nrn interfaceC1455360nrn = c1455370nro;
                                if (interfaceC1455360nrn != null) {
                                    interfaceC1455360nrn.onSuccess();
                                }
                            }

                            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                            public final void onFailure(Exception exception) {
                                Intrinsics.checkNotNullParameter(exception, "exception");
                                InterfaceC1455360nrn interfaceC1455360nrn = c1455370nro;
                                if (interfaceC1455360nrn != null) {
                                    interfaceC1455360nrn.onFailure(exception);
                                }
                            }
                        });
                        return;
                    } else {
                        downloadableModelSupportLIZIZ.fetchResourcesNeededByRequirements((String[]) list.toArray(new String[0]), new IFetchModelListener() { // from class: X.0nrl
                            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
                            public final void onFailed(Exception exc) {
                                InterfaceC1455360nrn interfaceC1455360nrn = c1455370nro;
                                if (interfaceC1455360nrn != null) {
                                    interfaceC1455360nrn.onFailure(exc);
                                }
                            }

                            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
                            public final void onSuccess(String[] strArr) {
                                InterfaceC1455360nrn interfaceC1455360nrn = c1455370nro;
                                if (interfaceC1455360nrn != null) {
                                    interfaceC1455360nrn.onSuccess();
                                }
                            }
                        });
                        return;
                    }
                }
                c1455370nro.onFailure(new Exception("downloadable model support not ready."));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1621630sBy.LJJIII(R.string.__res_0x7f1195b8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1621630sBy.LJJIII(R.string.__res_0x7f1195b9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1621630sBy.LJJIII(R.string.__res_0x7f1195bf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1621630sBy.LJJIII(R.string.__res_0x7f1195c0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveEffectBaseProxy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static final Object invoke$29(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        LiveDurationMissionInfoMessage__ProtoDecoder.Companion.getClass();
        return LiveDurationMissionInfoMessage__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new CopyOnWriteArrayList();
    }

    public static final Object invoke$317(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Ability__ProtoDecoder.Companion.getClass();
        return com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Ability__ProtoDecoder.META;
    }

    public static final Object invoke$318(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Domain__ProtoDecoder.Companion.getClass();
        return com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Domain__ProtoDecoder.META;
    }

    public static final Object invoke$319(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Crypt__ProtoDecoder.Companion.getClass();
        return com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Crypt__ProtoDecoder.META;
    }

    public static final Object invoke$32(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BottomToolBarComponent.Companion.getClass();
        return BottomToolBarComponent.META;
    }

    public static final Object invoke$33(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CategoryComponent.Companion.getClass();
        return CategoryComponent.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C0BEL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C0BEL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C0BEL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C0BEL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C0BEL();
    }

    public static final Object invoke$34(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CreateButtonComponent.Companion.getClass();
        return CreateButtonComponent.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C0BEL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C0BEL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1462200o2p();
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1469760oF1();
    }

    public static final Object invoke$36(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CustomerServiceComponent.Companion.getClass();
        return CustomerServiceComponent.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1461850o2G();
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1469120oDz();
    }

    public static final Object invoke$364(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        com.bytedance.android.live.openplatform.impl.openapi.api.response.FollowStatusResponse_FollowInfo__ProtoDecoder.Companion.getClass();
        return com.bytedance.android.live.openplatform.impl.openapi.api.response.FollowStatusResponse_FollowInfo__ProtoDecoder.META;
    }

    public static final Object invoke$365(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenRoomInfoResponse_RoomInfo__ProtoDecoder.Companion.getClass();
        return com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenRoomInfoResponse_RoomInfo__ProtoDecoder.META;
    }

    public static final Object invoke$366(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenUserInfoResponse_UserInfo__ProtoDecoder.Companion.getClass();
        return com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenUserInfoResponse_UserInfo__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new RedPacketLynxDialog();
    }

    public static final Object invoke$37(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        LiveTopicComponent.Companion.getClass();
        return LiveTopicComponent.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new DialogLifecycleOwner();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1451710nlu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1451700nlt();
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1423600n2Z();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.valueOf(LiveFlavorUtils.isDouyin);
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new VipStateRepository();
    }

    public static final Object invoke$38(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        TopAreaComponent.Companion.getClass();
        return TopAreaComponent.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1423570n2W();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1470570oGK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return AnnieHelper.createLynxSchemeByUrl("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/community_live_history_lynx_douyin/pages/live_history_lynx/template.js?entrance=drawer_hot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1423650n2e();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1423640n2d();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1423630n2c();
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new DialogLifecycleOwner();
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LottieService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new BroadcastSDKServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveActionHandlerImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveSDKService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new FeedUrlService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new DouyinAccountFollowTool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveShareService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveShareService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveProfileProxyService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveFeedOuterService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new AppointmentService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new FeedUrlService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveSDKService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new I18nServices();
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LottieService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveFloatWindowDegradeManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new GamecpDependService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveNetworkPredict();
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new ExternalFunctionInjectorService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C18CT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new MicRoomService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveActionHandlerImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveUserInterfaceTracer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new VideoFloatWindowOuterService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new InnerLiveFloatWindowOuterService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new AnnouncementServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveAdServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveLocalLifeServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveMiniAppService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new OpenPlatformAnchorServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new OpenPlatformAudienceServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new OpenPlatformOuterServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new OpenPlatformMgAnchorServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new OpenPlatformMgAudienceServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new InteractGameService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new InteractGameMonitorService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new InteractSourceManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new MultiLinkCaptureNotificationManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new JsonObject();
    }

    public static final Object invoke$45(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BottomToolBarComponent.Companion.getClass();
        return BottomToolBarComponent.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new InterfaceC1642340sjN() { // from class: X.0ohH
            @Override // X.InterfaceC1642340sjN
            public final void LIZ() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new InterfaceC1644660sn7() { // from class: X.0ohI
            @Override // X.InterfaceC1644660sn7
            public final void LIZ() {
            }

            @Override // X.InterfaceC1644660sn7
            public final boolean LIZIZ(int i, int i2) {
                return (i & i2) == i2;
            }

            @Override // X.InterfaceC1644660sn7
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1644660sn7
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1644660sn7
            public final void LJ() {
            }

            @Override // X.InterfaceC1644660sn7
            public final void LJFF() {
            }

            @Override // X.InterfaceC1644660sn7
            public final void LJI() {
            }

            @Override // X.InterfaceC1644660sn7
            public final void LJII() {
            }

            @Override // X.InterfaceC1644660sn7
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1644660sn7
            public final int LJIIIZ(int i) {
                if (i == 0) {
                    return 0;
                }
                if (i == 2) {
                    return 4;
                }
                if (i == 8) {
                    return 5;
                }
                if (i == 16) {
                    return 3;
                }
                if (i == 4) {
                    return 1;
                }
                if (i == 64) {
                    return 7;
                }
                if (i == 128) {
                    return 14;
                }
                if (i == 256) {
                    return 17;
                }
                return i == 32 ? 12 : 0;
            }

            @Override // X.InterfaceC1644660sn7
            public final void LJIIJ() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new IExternalFunctionInjector() { // from class: X.0o1K
            public Set<? extends InterfaceC1461290o1M> a = SetsKt__SetsKt.emptySet();
            public Set<? extends InterfaceC1461290o1M> b = SetsKt__SetsKt.emptySet();
            public final Set<String> c = SetsKt__SetsKt.emptySet();

            @Override // com.bytedance.android.live.room.IExternalFunctionInjector
            public final void clearLiveRoomController(String roomId, int i) {
                Intrinsics.checkNotNullParameter(roomId, "roomId");
            }

            @Override // com.bytedance.android.live.room.IExternalFunctionInjector
            public final void clearLiveRoomController(String roomId, int i, ILiveRoomControllerProvider.ProviderSource source) {
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // com.bytedance.android.live.room.IExternalFunctionInjector
            public final InterfaceC1447630nfK getStartLivePreviewController() {
                InterfaceC1447630nfK c1461260o1J;
                Set<? extends InterfaceC1461290o1M> set = this.b;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    try {
                        c1461260o1J = ((InterfaceC1461290o1M) it.next()).getStartLivePreviewController();
                    } catch (Error e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.r.se.ExternalFunctionInjectorSecureImplForSaas", "getStartLivePreviewController", "java/lang/Error", ProfileManager.VERSION);
                        c1461260o1J = new C1461260o1J();
                    }
                    arrayList.add(c1461260o1J);
                }
                return new C1447660nfN(arrayList);
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [X.0o1L] */
            @Override // com.bytedance.android.live.room.IExternalFunctionInjector
            public final <T extends ILiveRoomControllerProvider> void injectRoomControllerProvider(final T provider) throws NoSuchAlgorithmException {
                Intrinsics.checkNotNullParameter(provider, "provider");
                if (provider instanceof InterfaceC1461290o1M) {
                    InterfaceC1461290o1M interfaceC1461290o1M = (InterfaceC1461290o1M) provider;
                    String strLJ = interfaceC1461290o1M.LJ();
                    ?? r4 = new Object() { // from class: X.0o1L
                        public final void LIZ() {
                            try {
                                ((InterfaceC1461290o1M) provider).LIZIZ();
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.r.se.ExternalFunctionInjectorSecureImplForSaas$injectRoomControllerProvider$callback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    };
                    if (strLJ != null && strLJ.length() > 0) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJ, new String[]{"::"}, false, 0, 6, (Object) null);
                        String str = (String) listSplit$default.get(0);
                        String str2 = (String) listSplit$default.get(1);
                        Object obj = listSplit$default.get(2);
                        if (Math.abs(System.currentTimeMillis() - Long.parseLong(str)) <= 5000 && !this.c.contains(str2)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("::");
                            sb.append(str2);
                            sb.append("::");
                            sb.append(Long.parseLong(str) % 256);
                            String strRelease = StringBuilderCache.release(sb);
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
                            byte[] bytes = strRelease.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            byte[] bArrDigest = messageDigest.digest(bytes);
                            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                            if (Intrinsics.areEqual(Base64.encodeToString(bArrDigest, 0), obj)) {
                                this.b = SetsKt___SetsKt.plus(this.b, provider);
                                r4.LIZ();
                                ExternalMessageInject externalMessageInjectLIZIZ = ExternalMessageInject.LIZIZ();
                                Intrinsics.checkNotNullExpressionValue(externalMessageInjectLIZIZ, "getInstance(...)");
                                interfaceC1461290o1M.LIZLLL(externalMessageInjectLIZIZ);
                                return;
                            }
                        }
                        interfaceC1461290o1M.LIZIZ();
                        return;
                    }
                    this.a = SetsKt___SetsKt.plus(this.a, provider);
                    r4.LIZ();
                }
            }

            @Override // com.bytedance.android.live.room.IExternalFunctionInjector
            public final ILiveRoomController getLiveRoomController(long j, int i) {
                return new C2344121Gid(String.valueOf(j), this.a, this.b, C1130704Nq.LIZ(i, String.valueOf(j)));
            }

            @Override // com.bytedance.android.live.room.IExternalFunctionInjector
            public final ILiveRoomController getLiveRoomController(String roomId, int i) {
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                return new C2344121Gid(roomId, this.a, this.b, C1130704Nq.LIZ(i, roomId));
            }

            @Override // com.bytedance.android.live.room.IExternalFunctionInjector
            public final ILiveRoomController getLiveRoomController(String roomId, int i, ILiveRoomControllerProvider.ProviderSource source) {
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(source, "source");
                roomId.toString();
                return new C2344121Gid(roomId, this.a, this.b, C1130704Nq.LIZ(i, roomId));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new RoomContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1479670oV0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new XBridge3MethodFinder();
    }

    public static final Object invoke$47(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CategoryComponent.Companion.getClass();
        return CategoryComponent.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new StatefulMethodRepository();
    }

    public static final Object invoke$48(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CategoryNode__ProtoDecoder.Companion.getClass();
        return CategoryNode__ProtoDecoder.META;
    }

    public static final Object invoke$50(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CreateButtonComponent.Companion.getClass();
        return CreateButtonComponent.META;
    }

    public static final Object invoke$53(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CustomerServiceComponent.Companion.getClass();
        return CustomerServiceComponent.META;
    }

    public static final Object invoke$54(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BroadcastConfig__ProtoDecoder.Companion.getClass();
        return BroadcastConfig__ProtoDecoder.META;
    }

    public static final Object invoke$55(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        LiveTopicComponent.Companion.getClass();
        return LiveTopicComponent.META;
    }

    public static final Object invoke$56(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ObsAuditStatusInfo__ProtoDecoder.Companion.getClass();
        return ObsAuditStatusInfo__ProtoDecoder.META;
    }

    public static final Object invoke$60(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        TopAreaComponent.Companion.getClass();
        return TopAreaComponent.META;
    }

    public static final Object invoke$69(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        RoomStatusData.Companion.getClass();
        return RoomStatusData.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new AnnieCall<AnnieResponse>() { // from class: X.0nDM
            @Override // com.bytedance.android.annie.service.network.AnnieCall
            public final void cancel() {
            }

            @Override // com.bytedance.android.annie.service.network.AnnieCall
            public final AnnieResponse execute() {
                return new AnnieResponse();
            }
        };
    }

    public static final Object invoke$70(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$71(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$72(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$73(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CategoryNode__ProtoDecoder.Companion.getClass();
        return CategoryNode__ProtoDecoder.META;
    }

    public static final Object invoke$74(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$75(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$76(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$78(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$79(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new SocketManager();
    }

    public static final Object invoke$80(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$81(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$82(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        AudienceLimitSubComponent.Companion.getClass();
        return AudienceLimitSubComponent.META;
    }

    public static final Object invoke$83(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static final Object invoke$84(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        CoverSubComponent.Companion.getClass();
        return CoverSubComponent.META;
    }

    public static final Object invoke$85(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        LocationSubComponent.Companion.getClass();
        return LocationSubComponent.META;
    }

    public static final Object invoke$86(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        TitleSubComponent.Companion.getClass();
        return TitleSubComponent.META;
    }

    public static final Object invoke$87(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        VisibilitySubComponent.Companion.getClass();
        return VisibilitySubComponent.META;
    }

    public static final Object invoke$88(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BaseComponentModel.Companion.getClass();
        return BaseComponentModel.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1457080nuZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1452940nnt.LIZIZ(MessageSource.PERFORMANCE_TEMP);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return AnnieConfigSettingKeys.ENABLE_ASYNC_JSB_REGISTER.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        XBridgeMixRevealManager.INSTANCE.getClass();
        return new C1429170nBY(XBridgeMixRevealManager.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new SettingKey<C1456980nuP>() { // from class: X.0nuQ
            {
                new C1456980nuP(false, false, new ArrayList(), new ArrayList(), new C1457000nuR(3, 0, 0L, new ArrayList(), new C1457010nuS(50, 30, 80), new C959320axj(228, BalanceExecutionNormalLow.ID)), false, false, false);
                new C1456980nuP(false, false, new ArrayList(), new ArrayList(), new C1457000nuR(3, 0, 0L, new ArrayList(), new C1457010nuS(50, 30, 80), new C959320axj(228, BalanceExecutionNormalLow.ID)), false, false, false);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Integer.valueOf(FloatWindowSetting.LIZLLL().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Integer.valueOf(FloatWindowSetting.LIZLLL().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Integer.valueOf(FloatWindowSetting.LIZLLL().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewWidgetContext.H.getClass();
        return C303170Bnk.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewWidgetContext.H.getClass();
        return C303170Bnk.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        NextLiveData nextLiveData = new NextLiveData();
        nextLiveData.setValue(new HashMap());
        return nextLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        NextLiveData nextLiveData = new NextLiveData();
        nextLiveData.setValue(new CategoryNode());
        return nextLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Collections.synchronizedList(new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        NextLiveData nextLiveData = new NextLiveData();
        nextLiveData.setValue(new CategoryNode());
        return nextLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        NextLiveData nextLiveData = new NextLiveData();
        nextLiveData.setValue(new CategoryNode());
        return nextLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        NextLiveData nextLiveData = new NextLiveData();
        nextLiveData.setValue(new CategoryNode());
        return nextLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (InteractToolsRetrofitApi) LiveBroadcastBaseClient.LIZ(InteractToolsRetrofitApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveUxTracer.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (ILiveUxTracer) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreInitFragmentContext.r.getClass();
        return PreInitFragmentContext.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return LIVE_ANCHOR_VIDEO_MOCK_PREVIEW_CONFIG.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return LIVE_ANCHOR_VIDEO_MOCK_SIZE_CONFIG.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        InterfaceC1447000neJ interfaceC1447000neJ = new C1446510ndW().LIZLLL;
        if (interfaceC1447000neJ != null) {
            return interfaceC1447000neJ.LJFF();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        RxBus.LIZJ().LIZ(C1587190rIQ.LIZ(false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (PreviewGamePromoteViewModel) C302980BnR.LIZ(PreviewGamePromoteViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (PreviewGamePromoteViewModel) C302980BnR.LIZ(PreviewGamePromoteViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveEventViewModel) C302980BnR.LIZ(StartLiveEventViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return TokenCert.Companion.with("bpea-bgbroadcastfragment_get_network_type");
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewDataContext.c.getClass();
        return (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PreviewWidgetContext.H.getClass();
        return C303170Bnk.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        InteractGameContext.o.getClass();
        return Boolean.valueOf(InteractGameContext.Companion.LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return AnnieConfigSettingKeys.ENABLE_JSB_METHOD_CALLBACK.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ToastUtil.centerToast(R.string.__res_0x7f11a846);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveOpenGameClient(new RetrofitProvider() { // from class: X.0oTx
            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider
            public final List<Interceptor> getCustomInterceptors() {
                return CollectionsKt__CollectionsKt.mutableListOf(new OpenGameCommonRetrofitInterceptor());
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveOpenGameClient(new RetrofitProvider() { // from class: X.0oU0
            public static final /* synthetic */ int LIZ = 0;

            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider
            public final List<Interceptor> getCustomInterceptors() {
                return new ArrayList();
            }

            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider, com.bytedance.android.live.IRetrofitProvider
            public final Retrofit getRetrofitInstance() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(C1479060oU1.LIZ());
                Retrofit retrofitInstance = getRetrofitInstance(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(retrofitInstance, "getRetrofitInstance(...)");
                return retrofitInstance;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        AnchorVideoResolutionManager.LIZ.getClass();
        return AnchorVideoResolutionManager.LJIILLIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IJsBridgeModuleService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IJsBridgeModuleService) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (List) LiveBrowserDomainUtils.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IJsBridgeAssistService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IJsBridgeAssistService) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveGsonService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (ILiveGsonService) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ((IMiddlewareEffectServiceDelegate) ServiceManager.LJIIJ(IMiddlewareEffectServiceDelegate.class)).baseEffectProxy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1433300nID(LiveEffectContextFactoryDelegate$Type.DEFAULT, "live_take_detail");
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new C1433300nID(LiveEffectContextFactoryDelegate$Type.DEFAULT, "live_take_page");
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        return new LiveEffectSQLHelper(contextLJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return AnnieConfigSettingKeys.LIVE_HYBRID_SECLINK_V2_MODE.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return MULTI_LINK_REQ_COMMON_PARAM_CONFIG.INSTANCE.getValue().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveOpenPlatformClient(new RetrofitProvider() { // from class: X.0oTy
            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider
            public final List<Interceptor> getCustomInterceptors() {
                return CollectionsKt__CollectionsKt.mutableListOf(new OpenPlatformCommonRetrofitInterceptor());
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveOpenPlatformClient(new RetrofitProvider() { // from class: X.0oTz
            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider
            public final List<Interceptor> getCustomInterceptors() {
                return CollectionsKt__CollectionsKt.mutableListOf(new OpenPlatformCommonRetrofitInterceptor());
            }

            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider, com.bytedance.android.live.IRetrofitProvider
            public final Retrofit getRetrofitInstance() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                String strRelease = "webcast-open.amemv.com";
                if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IHostContext.class)).isBoe()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("webcast-open.amemv.com");
                    sb2.append(".boe-gateway.byted.org");
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                Retrofit retrofitInstance = getRetrofitInstance(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(retrofitInstance, "getRetrofitInstance(...)");
                return retrofitInstance;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveOpenPlatformMgClient(new RetrofitProvider() { // from class: X.0oU2
            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider, com.bytedance.android.live.IRetrofitProvider
            public final Retrofit getRetrofitInstance() {
                Retrofit retrofitInstance = getRetrofitInstance("https://game-distribution.zijieapi.com");
                Intrinsics.checkNotNullExpressionValue(retrofitInstance, "getRetrofitInstance(...)");
                return retrofitInstance;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveOpenPlatformMgClient(new RetrofitProvider() { // from class: X.0oU3
            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider, com.bytedance.android.live.IRetrofitProvider
            public final Retrofit getRetrofitInstance() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                String strRelease = "minigame.zijieapi.com";
                if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IHostContext.class)).isBoe()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("minigame.zijieapi.com");
                    sb2.append(".boe-gateway.byted.org");
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                Retrofit retrofitInstance = getRetrofitInstance(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(retrofitInstance, "getRetrofitInstance(...)");
                return retrofitInstance;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new LiveOpenPlatformMgClient(new RetrofitProvider() { // from class: X.0oU4
            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider, com.bytedance.android.live.IRetrofitProvider
            public final Retrofit getRetrofitInstance() {
                Retrofit retrofitInstance = getRetrofitInstance("https://xingtu.cn");
                Intrinsics.checkNotNullExpressionValue(retrofitInstance, "getRetrofitInstance(...)");
                return retrofitInstance;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C268930AZc.LIZJ("MiniAppEntranceClickHandler", "toolbar mutex, user cancel replace");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C268930AZc.LIZJ("AnchorExplainCardContextService", "on explain card show");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C268930AZc.LIZJ("AnchorExplainCardContextService", "on explain card hide");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ToastUtil.centerToast(R.string.__res_0x7f11ae7b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C268930AZc.LIZJ("LiveAnchorShelfContextService", "start explain success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ToastUtil.centerToast(R.string.__res_0x7f11ae7b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ToastUtil.centerToast(R.string.__res_0x7f11a680);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ToastUtil.centerToast(R.string.__res_0x7f11a680);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C268930AZc.LIZIZ("ShelfManagementViewModelV2", "save selling point fail", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C268930AZc.LIZJ("SnowToolbarContextService", "on spread flowers anim end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C268930AZc.LIZIZ("CommonLaunchContextService", "openMiniApp fail: request bootConfig fail", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (InterfaceC1418210mts) C1486800ogV.LIZ(InterfaceC1418210mts.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (IHostShare) ServiceManager.LJIIJ(IHostShare.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).unmount();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new SSettingKey<Boolean>() { // from class: X.0mfE
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostNetwork.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IHostNetwork) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IMiddlewareHostNetwork.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IMiddlewareHostNetwork) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new SettingKey<C1480740oWj>() { // from class: X.0oWk
            {
                new C1480740oWj();
                new C1480740oWj();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new SettingKey<LiveAnchorTopicConfig>() { // from class: X.0nXr
            {
                new LiveAnchorTopicConfig();
                new LiveAnchorTopicConfig();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1442340nWn.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return new SettingKey<C1442310nWk>() { // from class: X.0nWm
            {
                new C1442310nWk();
                new C1442310nWk();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1408280mdr.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IFeatureService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IFeatureService) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IInteractService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IInteractService) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostContext.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IHostContext) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IMicRoomService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IMicRoomService) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (IPerformanceStrategyManager) ServiceManager.LJIIJ(IPerformanceStrategyManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (IHostLiveAd) ServiceManager.getService(IHostLiveAd.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1408350mdy.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C1408350mdy.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return C183P.LIZ(get$arr$(465));
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return SetsKt__SetsKt.mutableSetOf("meizu");
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return SetsKt__SetsKt.mutableSetOf("");
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return SetsKt__SetsKt.mutableSetOf("");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return (IAnnieNetworkService) Annie.LJIIIZ(IAnnieNetworkService.class, "host");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IExternalMethodInjector externalMethodInjector = XBridgeMixRevealManager.INSTANCE.getExternalMethodInjector();
        if (externalMethodInjector != null) {
            return externalMethodInjector.getExternalMethodMap();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1456000nsp c1456000nsp = TaskLevel.Companion;
        int level = TaskLevel.P1.getLevel();
        c1456000nsp.getClass();
        return C1456000nsp.LIZIZ(level);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1456000nsp c1456000nsp = TaskLevel.Companion;
        int level = TaskLevel.P2.getLevel();
        c1456000nsp.getClass();
        return C1456000nsp.LIZIZ(level);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1456000nsp c1456000nsp = TaskLevel.Companion;
        int level = TaskLevel.P3.getLevel();
        c1456000nsp.getClass();
        return C1456000nsp.LIZIZ(level);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        InterfaceC1456630ntq.f2.getClass();
        InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
        if (interfaceC1456630ntqLIZ != null) {
            interfaceC1456630ntqLIZ.LLFF(14, null, "closeRoom", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        PluginProperty<Map<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_GAME_GUIDE_MESSAGE_HISTORY;
        Map<String, Boolean> mapLIZ = pluginProperty.LIZ();
        mapLIZ.put("FULL", Boolean.TRUE);
        C289910BHu.LJ(pluginProperty, mapLIZ);
        C1452940nnt.LIZIZ(MessageSource.GUIDE_GESTURE_FULL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1452940nnt.LIZIZ(MessageSource.GUIDE_GESTURE_FULL);
        PluginProperty<Map<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_GAME_GUIDE_MESSAGE_HISTORY;
        Map<String, Boolean> mapLIZ = pluginProperty.LIZ();
        mapLIZ.put("FULL", Boolean.TRUE);
        C289910BHu.LJ(pluginProperty, mapLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (MessagePriority messagePriority : MessagePriority.values()) {
            linkedHashMap.put(messagePriority, new LinkedList());
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJII().LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.valueOf(C06QV.LIZ.getValue().getAnchorPreviewAddPoiDialogWhite());
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        InterfaceC638660Oub interfaceC638660Oub = (InterfaceC638660Oub) ScopeManager.LJFF(companion, InterfaceC638660Oub.class);
        if (interfaceC638660Oub == null) {
            ALogger.e("BroadcastGlobalScope", "get commonService error.");
            return new LiveCommerceEffectService();
        }
        return interfaceC638660Oub;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        InterfaceC1465670o8Q xplayGlobalService = ((IMiddlewareInteractGameService) ServiceManager.LJIIJ(IMiddlewareInteractGameService.class)).getXplayGlobalService();
        if (xplayGlobalService == null) {
            C1465690o8S c1465690o8S = new InterfaceC1465670o8Q() { // from class: X.0o8S
                @Override // X.InterfaceC1465670o8Q
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LJ(String stopReason) {
                    Intrinsics.checkNotNullParameter(stopReason, "stopReason");
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LJFF(C1464610o6i newEnv) {
                    Intrinsics.checkNotNullParameter(newEnv, "newEnv");
                }

                @Override // X.InterfaceC1465670o8Q
                public final boolean LJI() {
                    return false;
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LJII(C0PB3 extension) {
                    Intrinsics.checkNotNullParameter(extension, "extension");
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LJIIIIZZ() {
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LJIIIZ(C0PB3 extension) {
                    Intrinsics.checkNotNullParameter(extension, "extension");
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LJIIJ(Context context, String appId) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(appId, "appId");
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LJIIJJI(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.InterfaceC1465670o8Q
                public final void LJIIL(XplayScene newScene) {
                    Intrinsics.checkNotNullParameter(newScene, "newScene");
                }

                @Override // X.InterfaceC1465670o8Q
                public final boolean LJIILIIL(XplayScene scenes) {
                    Intrinsics.checkNotNullParameter(scenes, "scenes");
                    return false;
                }

                @Override // X.InterfaceC1465670o8Q
                public final InterfaceC651700PaX LJIILJJIL() {
                    return null;
                }

                @Override // X.InterfaceC1465670o8Q
                public final void updateEnableAudioFrame(boolean z) {
                }
            };
            ALogger.w("Xplay", "Xplay global service is not present; using dummy");
            return c1465690o8S;
        }
        return xplayGlobalService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        RxBus.LIZJ().LIZ(new C1859907Ac("game_promote"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ALogger.i("CloudSPHelper_initialize", "create sp helper");
        return SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "open_game_cloud_sid");
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Integer.valueOf(C1476650oQ8.LIZ.getValue().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Integer.valueOf(C1476650oQ8.LIZ.getValue().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Float.valueOf(C1476650oQ8.LIZ.getValue().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY.LIZ().get("SCREEN_RECORD");
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY.LIZ().get("VIDEO");
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        GsonBuilder gsonBuilder = C0E5W.LIZ;
        gsonBuilder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ArrayList arrayList = new ArrayList();
        List<String> DOUYIN_CHANNEL_LIST = C1482060oYr.LIZ;
        Intrinsics.checkNotNullExpressionValue(DOUYIN_CHANNEL_LIST, "DOUYIN_CHANNEL_LIST");
        arrayList.addAll(DOUYIN_CHANNEL_LIST);
        List<? extends String> value = C919110Zus.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        arrayList.addAll(value);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().L4(C1431860nFt.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().L4(C1431860nFt.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.valueOf(MULTI_LINK_REQ_COMMON_PARAM_CONFIG.INSTANCE.getValue().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1480860oWv.LJFF(C1621630sBy.LJI(), false).getPath());
        sb.append("/TTF/");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.getService(IInteractGameService.class);
        if (iInteractGameService != null) {
            iInteractGameService.stopRunningPlugin("user switch");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ArrayList arrayList = new ArrayList();
        List<String> DOUYIN_CHANNEL_LIST = C1482060oYr.LIZ;
        Intrinsics.checkNotNullExpressionValue(DOUYIN_CHANNEL_LIST, "DOUYIN_CHANNEL_LIST");
        arrayList.addAll(DOUYIN_CHANNEL_LIST);
        List<? extends String> value = C919110Zus.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        arrayList.addAll(value);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.valueOf(C06QV.LIZ.getValue().getPublicScreenRoomIntroLocalLifePoiEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.valueOf(C1442740nXR.LIZ.getValue().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return Boolean.valueOf(!C1442740nXR.LIZ.getValue().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        Intrinsics.checkNotNull(c1486130ofQ, "null cannot be cast to non-null type com.bytedance.android.livehostapi.IHostService");
        return new NetWorkService(c1486130ofQ.network());
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        Intrinsics.checkNotNull(c1486130ofQ, "null cannot be cast to non-null type com.bytedance.android.livehostapi.IHostService");
        return new NetWorkService(c1486130ofQ.network());
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        Pair pairLIZ = C183P.LIZ(RevRoomServiceImpl$Companion$DISPOSED_ROOM_CONTEXT$2$1.INSTANCE);
        RoomContext roomContext = (RoomContext) pairLIZ.getFirst();
        ((Disposable) pairLIZ.getSecond()).dispose();
        return roomContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        IGameCpLiveService gameCpLiveService = ((IMiddlewareHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).getGameCpLiveService();
        if (gameCpLiveService != null) {
            gameCpLiveService.onAnchorClickToolbarIcon();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List hostRejectControllerBusinessTypes;
        IHostBusiness iHostBusinessLJIJI = C1606010rmm.LIZIZ.LJIIL();
        if (iHostBusinessLJIJI == null || (hostRejectControllerBusinessTypes = iHostBusinessLJIJI.getHostRejectControllerBusinessTypes()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return hostRejectControllerBusinessTypes;
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        boolean z;
        ClientABTestKey<Integer> LIVE_SEARCH_ENTER_LIVE_OPT = LiveClientABKeys.LIZJ;
        Intrinsics.checkNotNullExpressionValue(LIVE_SEARCH_ENTER_LIVE_OPT, "LIVE_SEARCH_ENTER_LIVE_OPT");
        Integer num = (Integer) C0QEX.LIZ(LIVE_SEARCH_ENTER_LIVE_OPT);
        if (num != null && num.intValue() == 0) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new TaskLevel[]{TaskLevel.P0, TaskLevel.P1, TaskLevel.P2, TaskLevel.P3});
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1452940nnt.LIZIZ(MessageSource.GUIDE_GESTURE_SNAP);
        PluginProperty<Map<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_GAME_GUIDE_MESSAGE_HISTORY;
        Map<String, Boolean> mapLIZ = pluginProperty.LIZ();
        mapLIZ.put("SNAPPED", Boolean.TRUE);
        C289910BHu.LJ(pluginProperty, mapLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        C1450940nkf c1450940nkf = new C1450940nkf();
        c1450940nkf.LIZ = 1;
        RxBus.LIZJ().LIZ(c1450940nkf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        int iAnnieXLiveJSB2InstanceLimit = IConditionCallKt.annieXLiveJSB2InstanceLimit();
        if (iAnnieXLiveJSB2InstanceLimit >= 100) {
            return Collections.synchronizedList(new FixedSizeDeque(iAnnieXLiveJSB2InstanceLimit, AFLambdaS388S0000000_30.get$arr$(6)));
        }
        return Collections.synchronizedList(new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interactive play start introduction dialog show failed, schema: ");
        sb.append(C1464370o6K.LIZ.getValue());
        C1465310o7q.LJ("LiveBasePluginManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        InterfaceC1162704Zy<String> interfaceC1162704ZySl1;
        C1465310o7q.LJFF("InteractGameStartupWidget", "user cancel switch game");
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162704ZySl1 = c1462970o44LIZ.sl1()) != null) {
            interfaceC1162704ZySl1.setValue(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        if (!new SSettingKey<Boolean>() { // from class: X.0n7e
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return CollectionsKt__CollectionsKt.arrayListOf("config", "appInfo", "login", "logout", "close", "gallery", "toggleGalleryBars", "slideShow", "relatedShow", "toast", "slideDownload", "requestChangeOrientation", "adInfo");
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().J4(C1431860nFt.LIZJ, "hot", LiveEffectSettings.LIVE_ANCHOR_STICKER_DIALOG_CONFIG.getValue().LIZ(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("default", new ConcurrentHashMap());
        concurrentHashMap.put("webcast", new ConcurrentHashMap());
        concurrentHashMap.put("host", new ConcurrentHashMap());
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{CollectionsKt__CollectionsJVMKt.listOf(TaskLevel.P0), CollectionsKt__CollectionsJVMKt.listOf(TaskLevel.P1), CollectionsKt__CollectionsJVMKt.listOf(TaskLevel.P2), CollectionsKt__CollectionsJVMKt.listOf(TaskLevel.P3)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        if (FloatWindowSetting.LJI()) {
            C959320axj c959320axjLIZJ = FloatWindowSetting.LJ().LJII().LIZJ();
            if (c959320axjLIZJ != null) {
                Pair pair = new Pair(Integer.valueOf(c959320axjLIZJ.LIZJ()), Integer.valueOf(c959320axjLIZJ.LIZ()));
                return new ViewSize(ViewSize.LJIIL + ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), false, false);
            }
            return ViewSize.LJIIIZ;
        }
        if (FloatWindowSetting.LJFF()) {
            return ViewSize.LJIIIIZZ;
        }
        return ViewSize.LJIIIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        String ownerUserIdString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IRoom iRoomLIZ = C902440ZLr.LIZ();
        String currentUserIdStr = null;
        if (iRoomLIZ != null) {
            ownerUserIdString = iRoomLIZ.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        }
        boolean zEquals = TextUtils.equals(ownerUserIdString, currentUserIdStr);
        boolean z = true;
        if (!(!zEquals) || !C1482800oa3.LJI || C1482800oa3.LIZIZ().LIZIZ.LIZJ || !LiveHybridSettingKeys.ENABLE_AUTO_SHOW_FLOAT_LIVE.getValue().booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        String ownerUserIdString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IRoom iRoomLIZ = C902440ZLr.LIZ();
        String currentUserIdStr = null;
        if (iRoomLIZ != null) {
            ownerUserIdString = iRoomLIZ.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        }
        boolean zEquals = TextUtils.equals(ownerUserIdString, currentUserIdStr);
        boolean z = true;
        if (!(!zEquals) || !C1482800oa3.LJI || C1482800oa3.LIZIZ().LIZIZ.LIZJ || !LiveHybridSettingKeys.ENABLE_AUTO_SHOW_FLOAT_LIVE.getValue().booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        String ownerUserIdString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IRoom iRoomLIZ = C902440ZLr.LIZ();
        String currentUserIdStr = null;
        if (iRoomLIZ != null) {
            ownerUserIdString = iRoomLIZ.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        }
        boolean zEquals = TextUtils.equals(ownerUserIdString, currentUserIdStr);
        boolean z = true;
        if (!(!zEquals) || !C1482800oa3.LJI || C1482800oa3.LIZIZ().LIZIZ.LIZJ || !LiveHybridSettingKeys.ENABLE_AUTO_SHOW_FLOAT_LIVE.getValue().booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        if (LiveEffectSettings.LIVE_ANCHOR_ENABLE_EFFECT_SECONDARY_CLASSIFICATION_FOR_ANCHOR.getValue().booleanValue()) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ().LJ(LiveEffectSettings.LIVE_ANCHOR_STICKER_DIALOG_CONFIG.getValue().LIZLLL(), 0, null, C1431860nFt.LIZJ, "", false, false, true);
        } else {
            List<String> list2 = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().z4(C1431860nFt.LIZJ, LiveEffectSettings.LIVE_ANCHOR_STICKER_DIALOG_CONFIG.getValue().LIZLLL(), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        Throwable targetException;
        Object objLJIIIIZZ;
        try {
            objLJIIIIZZ = C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.proxy.SaasAdapterProxy"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.uti.ref2", "safneempins1", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof InvocationTargetException) {
                targetException = ((InvocationTargetException) e).getTargetException();
            } else {
                targetException = e;
            }
            ALogger.e("TTLiveSDKContext", "safeNewEmptyInstance com.bytedance.android.live.proxy.SaasAdapterProxy", targetException);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[room-impl]-");
            sb.append("safeNewEmptyInstance com.bytedance.android.live.proxy.SaasAdapterProxy");
            SafetyGuard.ensureNotReachHere(e, StringBuilderCache.release(sb));
            objLJIIIIZZ = null;
        }
        return (InterfaceC956600atL) objLJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LivePreinitUnit.INSTANCE);
        arrayList.add(LiveBaseInitUnit.INSTANCE);
        arrayList.add(LivePlayerInitUnit.INSTANCE);
        arrayList.add(LivesdkInitUnit.INSTANCE);
        arrayList.add(LiveCommunityBaseUnit.INSTANCE);
        arrayList.add(LiveInteractInitUnit.INSTANCE);
        arrayList.add(LiveBroadcastInitUnit.INSTANCE);
        arrayList.add(LiveMultiLinkInitUnit.INSTANCE);
        arrayList.add(LiveOtherInitUnit.INSTANCE);
        arrayList.add(LiveOpenPlatformInitUnit.INSTANCE);
        arrayList.add(LiveRevenueInitUnit.INSTANCE);
        arrayList.add(LiveCompleteAfterInitUnit.INSTANCE);
        arrayList.add(LiveRevenueLazyInitUnit.INSTANCE);
        arrayList.add(LiveInitLiveIOTask.INSTANCE);
        arrayList.add(LiveInitLazyTaskUnit.INSTANCE);
        arrayList.add(LiveInitLazyTaskUnitV2.INSTANCE);
        arrayList.add(LiveOtherLazyInitUnit.INSTANCE);
        arrayList.add(new AbsLiveInitUnit() { // from class: X.17zl
            @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
            public final LiveInitUnitKey getUnitKey() {
                return LiveInitUnitKey.LiveEnsureLazyUnit;
            }

            @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
            public final LiveInitPoint initPoint() {
                return LiveInitPoint.ENTER_ROOM;
            }

            @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
            public final void initialize() {
                ILiveLoggerFilterConfig iLiveLoggerFilterConfig = (ILiveLoggerFilterConfig) ServiceManager.getService(ILoggerLifeManagerService.class);
                if (iLiveLoggerFilterConfig != null) {
                    iLiveLoggerFilterConfig.initConfig();
                }
            }

            @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
            public final long postDelayTime() {
                LiveInitAssistant.INSTANCE.getClass();
                return LiveInitAssistant.LJII.LIZLLL.LIZIZ();
            }

            @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
            public final InitThread lazyInitThread() {
                LiveInitAssistant.INSTANCE.getClass();
                return getInitThreadWithConfig(LiveInitAssistant.LJII.LIZJ.LIZ());
            }
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.network.impl.utils.RetrofitProvider");
            Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(...)");
            Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            Method declaredMethod = objNewInstance.getClass().getDeclaredMethod("getRetrofitInstance", String.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{TestHttpClient.LIZIZ, Boolean.FALSE});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Retrofit) {
                return (Retrofit) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.tes.n.TestHttpClient$retrofit$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("HttpClient", "create retrofit error", th);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS328S0000000_30 aFLambdaS328S0000000_30) {
        if (new SettingKey<Boolean>() { // from class: X.0815
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            Gson gson = C0E5W.LIZJ;
            GsonBuilder gsonBuilderNewBuilder = gson.newBuilder();
            FieldNamingPolicy fieldNamingPolicy = FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES;
            gsonBuilderNewBuilder.setFieldNamingPolicy(fieldNamingPolicy);
            Class cls = Boolean.TYPE;
            gsonBuilderNewBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
            gsonBuilderNewBuilder.registerTypeAdapter(Boolean.class, new BooleanTypeAdapter());
            gsonBuilderNewBuilder.registerTypeAdapter(new TypeToken<List<C1478160oSZ>>() { // from class: X.0nDZ
            }.getType(), new LazyDataJsonAdapter());
            gsonBuilderNewBuilder.registerTypeAdapter(C1430970nES.class, new LazyExtraJsonAdapter());
            Gson gsonCreate = gsonBuilderNewBuilder.create();
            GsonBuilder gsonBuilderNewBuilder2 = gson.newBuilder();
            gsonBuilderNewBuilder2.setFieldNamingPolicy(fieldNamingPolicy);
            gsonBuilderNewBuilder2.registerTypeAdapter(cls, new BooleanTypeAdapter());
            gsonBuilderNewBuilder2.registerTypeAdapter(Boolean.class, new BooleanTypeAdapter());
            gsonBuilderNewBuilder2.registerTypeAdapter(C1430760nE7.class, new BaseResponseTypeAdapter(gsonCreate));
            gsonBuilderNewBuilder2.registerTypeAdapter(C941030aUE.class, new ResponseTypeAdapter(gsonCreate));
            gsonBuilderNewBuilder2.registerTypeAdapter(C288390BBy.class, new BaseListResponseTypeAdapter(gsonCreate));
            gsonBuilderNewBuilder2.registerTypeAdapter(C288400BBz.class, new ListResponseTypeAdapter(gsonCreate));
            Intrinsics.checkNotNull(gsonCreate);
            gsonBuilderNewBuilder2.registerTypeAdapter(C12M5.class, new SimpleResponseInstanceCreator(gsonCreate));
            gsonBuilderNewBuilder2.registerTypeAdapter(ExtraResponse.class, new ExtraResponseInstanceCreator(gsonCreate));
            gsonBuilderNewBuilder2.registerTypeAdapter(AbstractC19783912Ly.class, new EmptyResponseInstanceCreator(gsonCreate));
            gsonBuilderNewBuilder2.registerTypeAdapter(new TypeToken<List<C1478160oSZ>>() { // from class: X.0nDY
            }.getType(), new LazyDataJsonAdapter());
            gsonBuilderNewBuilder2.registerTypeAdapter(C1430970nES.class, new LazyExtraJsonAdapter());
            return gsonBuilderNewBuilder2.create();
        }
        GsonBuilder gsonBuilder = C0E5W.LIZ;
        gsonBuilder.registerTypeAdapter(new TypeToken<List<C1478160oSZ>>() { // from class: X.0nDa
        }.getType(), new LazyDataJsonAdapter());
        gsonBuilder.registerTypeAdapter(C1430970nES.class, new LazyExtraJsonAdapter());
        Gson gsonCreate2 = gsonBuilder.create();
        gsonBuilder.registerTypeAdapter(C1430760nE7.class, new BaseResponseTypeAdapter(gsonCreate2));
        gsonBuilder.registerTypeAdapter(C941030aUE.class, new ResponseTypeAdapter(gsonCreate2));
        gsonBuilder.registerTypeAdapter(C288390BBy.class, new BaseListResponseTypeAdapter(gsonCreate2));
        gsonBuilder.registerTypeAdapter(C288400BBz.class, new ListResponseTypeAdapter(gsonCreate2));
        Intrinsics.checkNotNull(gsonCreate2);
        gsonBuilder.registerTypeAdapter(C12M5.class, new SimpleResponseInstanceCreator(gsonCreate2));
        gsonBuilder.registerTypeAdapter(ExtraResponse.class, new ExtraResponseInstanceCreator(gsonCreate2));
        gsonBuilder.registerTypeAdapter(AbstractC19783912Ly.class, new EmptyResponseInstanceCreator(gsonCreate2));
        return gsonBuilder.create();
    }
}
