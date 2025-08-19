package kotlin.jvm.internal;

import X.AbstractC327660Cm9;
import X.C047S;
import X.C0BPI;
import X.C0CSQ;
import X.C0CX4;
import X.C0CX9;
import X.C0CZP;
import X.C0D0G;
import X.C0D68;
import X.C0D7D;
import X.C0D7F;
import X.C0DCE;
import X.C0DGB;
import X.C0DHQ;
import X.C0DOI;
import X.C0DR9;
import X.C0DT9;
import X.C0DTD;
import X.C0DTJ;
import X.C0DUH;
import X.C0E0U;
import X.C0E4E;
import X.C0E61;
import X.C1886380z4z;
import X.C20589015af;
import X.C2399551Ipq;
import X.C319180CWj;
import X.C319540CXt;
import X.C319700CYj;
import X.C319800CYt;
import X.C319830CYw;
import X.C319850CYy;
import X.C319890CZc;
import X.C319920CZf;
import X.C320000CZn;
import X.C320900CbF;
import X.C324610ChE;
import X.C325070Chy;
import X.C326420Ck9;
import X.C327850CmS;
import X.C327860CmT;
import X.C328080Cmp;
import X.C328550Cna;
import X.C329140CoX;
import X.C329150CoY;
import X.C329450Cp2;
import X.C330070Cq2;
import X.C331160Crn;
import X.C331390CsA;
import X.C331610CsW;
import X.C331800Csp;
import X.C332290Ctc;
import X.C334600CxL;
import X.C335630Cz0;
import X.C336040Czf;
import X.C336520D1b;
import X.C336530D1c;
import X.C336930D2q;
import X.C337140D3l;
import X.C337150D3m;
import X.C337620D5h;
import X.C337880D6h;
import X.C337980D6r;
import X.C338140D7h;
import X.C338250D7s;
import X.C339720DDj;
import X.C340250DFk;
import X.C342580DOj;
import X.C343460DRt;
import X.C347470Dd0;
import X.C350710DiE;
import X.C351030Dik;
import X.C351050Dim;
import X.C351930DkC;
import X.C357350Dsw;
import X.C489701oi;
import X.C612440NtP;
import X.InterfaceC2290511EeM;
import X.InterfaceC351070Dio;
import X.InterfaceC351080Dip;
import X.InterfaceC356540Drd;
import X.InterfaceC363180E5p;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.collection.RenamedArrayMap;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.common.api.order.IOrderSchemaService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import com.bytedance.android.ec.common.impl.hybrid.bridges.ECOpenSkuMethod;
import com.bytedance.android.ec.common.impl.hybrid.bridges.RequestECMarketingBridgeMethod;
import com.bytedance.android.ec.common.impl.hybrid.bridges.RequestMarketingPinWidgetMethod;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.abtest.ECSettingsConfig;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.buynow.BuyNowPrefetchPitayaJudger;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.imagex.ImageSettings;
import com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformRulesConfigCenter;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.ec.core.monitor.param.ParamReportConfigSetting;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB;
import com.bytedance.android.ec.core.sku.SkuPerformanceOpt;
import com.bytedance.android.ec.core.slice.ectag.ECTagTemplatePreload;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.utils.AuctionCountDownTimer;
import com.bytedance.android.ec.core.utils.ButtonTipCountDownTimer;
import com.bytedance.android.ec.core.utils.CouponCountDownTimer;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.sp.IECSPService;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.service.MallDeepFeedAnimationServiceImpl;
import com.bytedance.android.ec.local.api.ErrorType;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.slice.ISliceDebugService;
import com.bytedance.android.ec.model.BuyButtonParamsKt;
import com.bytedance.android.ec.model.ClickButtonParam;
import com.bytedance.android.ec.model.SingleClickParam;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.event.ICartAnimationListener;
import com.bytedance.android.ec.model.event.PdpAddShopCartEventScene;
import com.bytedance.android.ec.model.event.PdpAddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.ShowAddCartEntranceEvent;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.OrderSchemaVO;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.order.SkuOrderParams;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.response.anchorv3.GroupInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStructKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import com.bytedance.android.ec.monitor.duration.DurationMonitorManager;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.android.ec.opt.session.settings.ECPerfSettings;
import com.bytedance.android.ec.opt.session.settings.ParamsExtractRule;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.window.base.utils.taskmanager.ECWindowTaskManager;
import com.bytedance.android.ec.yata.chain.ability.ChainExprHelper$createExprAbilityInternal$1;
import com.bytedance.android.ec.yata.common.log.IYataLogInterface;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.api.SlcEnvInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoDebug;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.shopping.abscontainer.arch.platform.toast.PlatformToast;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.LubanParam;
import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.SchemaPackRequest;
import com.bytedance.android.shopping.anchorv3.repository.dto.AppointmentResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.android.shopping.anchorv3.utils.purchaseV2.ECVideoPurchaseCallback;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.data.api.AnchorV4ChunkApi;
import com.bytedance.android.shopping.anchorv4.dto.AddCartResponse;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.ShopGuideInfoResponse;
import com.bytedance.android.shopping.anchorv4.helper.JisooManager;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoAutoPlayController;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoAutoPlayController$playProgressMap$2$1;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.buynow.data.remote.BuyNowApi;
import com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataToastImpl;
import com.bytedance.android.shopping.collect.slice.CollectYataTemplateManager;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.android.shopping.commentv3.ab.CommentSlicePreloadInfo;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.feed.SearchWordApi;
import com.bytedance.android.shopping.feed.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.feed.repository.api.FeedbackPanelApi;
import com.bytedance.android.shopping.feed.repository.dto.PromotionAutoApplyCouponRequestParam;
import com.bytedance.android.shopping.feed.repository.dto.SearchSuggestRequestParams;
import com.bytedance.android.shopping.feed.repository.dto.SearchSuggestWordResponse;
import com.bytedance.android.shopping.feed.resourcecard.frequency.MallDivertShowJudge;
import com.bytedance.android.shopping.feed.utils.InflowRedPacketTimer;
import com.bytedance.android.shopping.hybrid.bridges.ECGalleryMethod;
import com.bytedance.android.shopping.hybrid.bridges.ECOpenVideoEditorMethod;
import com.bytedance.android.shopping.hybrid.bridges.ECSaveQRCodeMethod;
import com.bytedance.android.shopping.hybrid.bridges.ShowTaskBannerMethod;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.android.shopping.monitor.MonitorService;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.android.shopping.new_cart.container.CartTemplateMgr;
import com.bytedance.android.shopping.new_cart.monitor.ECCartMonitorReporter;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonTemplateManager;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonToast;
import com.bytedance.android.shopping.slice.PdpSliceRegister;
import com.bytedance.android.shopping.slice.action.CheckLoginParam;
import com.bytedance.android.shopping.slice.action.LawHintParam;
import com.bytedance.android.shopping.slice.action.PDPDrillHandler;
import com.bytedance.android.shopping.slice.action.bottombtn.PdpOpenMiniAppParam;
import com.bytedance.android.shopping.slice.action.bottombtn.SendClosePdpEventParam;
import com.bytedance.android.shopping.slice.preload.SlcCodeWarmUp;
import com.bytedance.android.shopping.slice.preload.SlcWarmUpItem;
import com.bytedance.android.shopping.slice.preload.SlcWarmUpModel;
import com.bytedance.android.shopping.slice.preload.SlcWarmUpTemplateProvider;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.android.shopping.yata.ability.YataNetworkAbility;
import com.bytedance.android.shopping.yata.biz.popup.PopupLayer;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutAndLearningMarkConfig;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutAndLearningMarkConfigData;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.bytedance.jedi.model.util.SerialExecutor;
import com.bytedance.jedi.model.util.SyncLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.applog.GsonTypeAdapter;
import com.ss.android.ugc.aweme.applog.GsonTypeAdapter$booleanAsIntAdapter$1;
import com.ss.android.ugc.aweme.applog.GsonTypeAdapter$intAsBooleanAdapter$1;
import com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2FallChunkImgOpt;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.ABUtils;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.discover.webview.experiment.SearchWebViewPrerenderOpt;
import com.ss.android.ugc.aweme.emoji.experiment.ImInteractiveShowEmojiTypeSetting;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.PopViewClosableAbilityConfig;
import com.ss.android.ugc.aweme.feed.bottombar.ab.FeedBottomBarReverseConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedNitaExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedAnchorRevertExperimentV2;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.settings.ImMessageSupportFilterAppIdSettings;
import com.ss.android.ugc.aweme.im.service.experiment.ConfigData;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImOnlineStatusPanelConfigSetting;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.main.HomePageAppEventTrackerConfig;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationConfigExitExperiment;
import com.ss.android.ugc.aweme.port.in.CameraGson;
import com.ss.android.ugc.aweme.property.FileDeleteInterceptorReportCustomCrash;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchHubbleVideoDetailSearchIconBlacklist;
import com.ss.android.ugc.aweme.search.entrance.detailpage.DetailPageFromCommoditySettings;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.type_adapter.BooleanAsIntTypeAdapter;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS47S0500000_7;
import kotlin.jvm.internal.ALambdaS53S0200100_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class AFLambdaS303S0000000_7 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(759);
    public final int $t;

    public static AFLambdaS303S0000000_7 get$arr$(int i) {
        AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = (AFLambdaS303S0000000_7) arr$.get(i);
        if (aFLambdaS303S0000000_7 != null) {
            return aFLambdaS303S0000000_7;
        }
        arr$.compareAndSet(i, null, new AFLambdaS303S0000000_7(i));
        return (AFLambdaS303S0000000_7) arr$.get(i);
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
            case 565:
                return invoke$565(this);
            case 566:
                return invoke$566(this);
            case 567:
                return invoke$567(this);
            case 568:
                return invoke$568(this);
            case 569:
                return invoke$569(this);
            case 570:
                return com.xiaomi.push.BuildConfig.BUILD_TYPE;
            case 571:
                return invoke$571(this);
            case 572:
                return invoke$572(this);
            case 573:
                return invoke$573(this);
            case 574:
                return invoke$574(this);
            case 575:
                return invoke$575(this);
            case 576:
                return invoke$576(this);
            case 577:
                return invoke$577(this);
            case 578:
                return invoke$578(this);
            case 579:
                return invoke$579(this);
            case 580:
                return invoke$580(this);
            case 581:
                return invoke$581(this);
            case 582:
                return invoke$582(this);
            case 583:
                return invoke$583(this);
            case 584:
                return invoke$584(this);
            case 585:
                return invoke$585(this);
            case 586:
                return invoke$586(this);
            case 587:
                return invoke$587(this);
            case 588:
                return invoke$588(this);
            case 589:
                return invoke$589(this);
            case 590:
                return invoke$590(this);
            case 591:
                return invoke$591(this);
            case 592:
                return invoke$592(this);
            case 593:
                return invoke$593(this);
            case 594:
                return invoke$594(this);
            case 595:
                return invoke$595(this);
            case 596:
                return invoke$596(this);
            case 597:
                return invoke$597(this);
            case 598:
                return invoke$598(this);
            case 599:
                return invoke$599(this);
            case 600:
                return invoke$600(this);
            case 601:
                return invoke$601(this);
            case 602:
                return invoke$602(this);
            case 603:
                return invoke$603(this);
            case 604:
                return invoke$604(this);
            case 605:
                return invoke$605(this);
            case 606:
                return invoke$606(this);
            case 607:
                return invoke$607(this);
            case 608:
                return invoke$608(this);
            case 609:
                return invoke$609(this);
            case 610:
                return invoke$610(this);
            case 611:
                return invoke$611(this);
            case 612:
                return invoke$612(this);
            case 613:
                return invoke$613(this);
            case 614:
                return invoke$614(this);
            case 615:
                return invoke$615(this);
            case 616:
                return invoke$616(this);
            case 617:
                return invoke$617(this);
            case 618:
                return invoke$618(this);
            case 619:
                return invoke$619(this);
            case 620:
                return invoke$620(this);
            case 621:
                return invoke$621(this);
            case 622:
                return invoke$622(this);
            case 623:
                return invoke$623(this);
            case 624:
                return invoke$624(this);
            case 625:
                return invoke$625(this);
            case 626:
                return invoke$626(this);
            case 627:
                return invoke$627(this);
            case 628:
                return invoke$628(this);
            case 629:
                return invoke$629(this);
            case 630:
                return invoke$630(this);
            case 631:
                return invoke$631(this);
            case 632:
                return invoke$632(this);
            case 633:
                return invoke$633(this);
            case 634:
                return invoke$634(this);
            case 635:
                return invoke$635(this);
            case 636:
                return invoke$636(this);
            case 637:
                return invoke$637(this);
            case 638:
                return invoke$638(this);
            case 639:
                return invoke$639(this);
            case 640:
                return invoke$640(this);
            case 641:
                return invoke$641(this);
            case 642:
                return invoke$642(this);
            case 643:
                return com.xiaomi.push.BuildConfig.BUILD_TYPE;
            case 644:
                return invoke$644(this);
            case 645:
                return invoke$645(this);
            case 646:
                return invoke$646(this);
            case 647:
                return invoke$647(this);
            case 648:
                return invoke$648(this);
            case 649:
                return invoke$649(this);
            case 650:
                return invoke$650(this);
            case 651:
                return invoke$651(this);
            case 652:
                return invoke$652(this);
            case 653:
                return invoke$653(this);
            case 654:
                return invoke$654(this);
            case 655:
                return invoke$655(this);
            case 656:
                return invoke$656(this);
            case 657:
                return invoke$657(this);
            case 658:
                return invoke$658(this);
            case 659:
                return invoke$659(this);
            case 660:
                return invoke$660(this);
            case 661:
                return invoke$661(this);
            case 662:
                return invoke$662(this);
            case 663:
                return invoke$663(this);
            case 664:
                return invoke$664(this);
            case 665:
                return invoke$665(this);
            case 666:
                return invoke$666(this);
            case 667:
                return invoke$667(this);
            case 668:
                return invoke$668(this);
            case 669:
                return invoke$669(this);
            case 670:
                return invoke$670(this);
            case 671:
                return invoke$671(this);
            case 672:
                return invoke$672(this);
            case 673:
                return invoke$673(this);
            case 674:
                return invoke$674(this);
            case 675:
                return invoke$675(this);
            case 676:
                return invoke$676(this);
            case 677:
                return invoke$677(this);
            case 678:
                return invoke$678(this);
            case 679:
                return invoke$679(this);
            case 680:
                return invoke$680(this);
            case 681:
                return invoke$681(this);
            case 682:
                return invoke$682(this);
            case 683:
                return invoke$683(this);
            case 684:
                return invoke$684(this);
            case 685:
                return invoke$685(this);
            case 686:
                return invoke$686(this);
            case 687:
                return invoke$687(this);
            case 688:
                return invoke$688(this);
            case 689:
                return invoke$689(this);
            case 690:
                return invoke$690(this);
            case 691:
                return invoke$691(this);
            case 692:
                return invoke$692(this);
            case 693:
                return invoke$693(this);
            case 694:
                return invoke$694(this);
            case 695:
                return invoke$695(this);
            case 696:
                return invoke$696(this);
            case 697:
                return invoke$697(this);
            case 698:
                return invoke$698(this);
            case 699:
                return invoke$699(this);
            case 700:
                return invoke$700(this);
            case 701:
                return invoke$701(this);
            case 702:
                return invoke$702(this);
            case 703:
                return invoke$703(this);
            case 704:
                return invoke$704(this);
            case 705:
                return invoke$705(this);
            case 706:
                return invoke$706(this);
            case 707:
                return invoke$707(this);
            case 708:
                return invoke$708(this);
            case 709:
                return invoke$709(this);
            case 710:
                return invoke$710(this);
            case 711:
                return invoke$711(this);
            case 712:
                return invoke$712(this);
            case 713:
                return invoke$713(this);
            case 714:
                return invoke$714(this);
            case 715:
                return invoke$715(this);
            case 716:
                return invoke$716(this);
            case 717:
                return invoke$717(this);
            case 718:
                return invoke$718(this);
            case 719:
                return invoke$719(this);
            case OpenOptimizeTakePhotoMaxW.OPTION_W /* 720 */:
                return invoke$720(this);
            case 721:
                return invoke$721(this);
            case 722:
                return invoke$722(this);
            case 723:
                return invoke$723(this);
            case 724:
                return invoke$724(this);
            case 725:
                return invoke$725(this);
            case 726:
                return invoke$726(this);
            case 727:
                return invoke$727(this);
            case 728:
                return invoke$728(this);
            case 729:
                return invoke$729(this);
            case 730:
                return invoke$730(this);
            case 731:
                return invoke$731(this);
            case 732:
                return invoke$732(this);
            case 733:
                return invoke$733(this);
            case 734:
                return invoke$734(this);
            case 735:
                return invoke$735(this);
            case 736:
                return invoke$736(this);
            case 737:
                return invoke$737(this);
            case 738:
                return invoke$738(this);
            case 739:
                return invoke$739(this);
            case 740:
                return invoke$740(this);
            case 741:
                return invoke$741(this);
            case 742:
                return invoke$742(this);
            case 743:
                return invoke$743(this);
            case 744:
                return invoke$744(this);
            case 745:
                return invoke$745(this);
            case 746:
                return invoke$746(this);
            case 747:
                return invoke$747(this);
            case 748:
                return invoke$748(this);
            case 749:
                return invoke$749(this);
            case 750:
                return invoke$750(this);
            case 751:
                return invoke$751(this);
            case 752:
                return invoke$752(this);
            case 753:
                return invoke$753(this);
            case 754:
                return invoke$754(this);
            case 755:
                return invoke$755(this);
            case 756:
                return invoke$756(this);
            case 757:
                return invoke$757(this);
            case 758:
                return invoke$758(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "destroy";
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "数据异常  不上报性能埋点";
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "update_list is null or empty 返回true，执行下一个pipe";
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "执行更新update_list异常，整条adjust返回失败";
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "执行update_list成功";
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "adjust finish success";
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "doOpenSchema";
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "handle error, fields empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "handle error, fields.schema empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "handle error, fields empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "handle error, fields of api empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "request error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "handle error, fields empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "handle error, fields of message empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "handle error, fields empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "handle error, fields eventName empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "ExecuteUpLinkRequestStep.process ";
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "refreshRenderState  协议合并的具体处理，并返回处理后的YataState";
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "处理Frontier协议  cacheDataList为空";
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "updateAtomicFacadeTree_key_null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "flushIncremental";
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "协议拦截器处理数据，返回新的YataState";
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "map1   it.structs  转树结构";
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "map3   executeNode  处理叶子节点";
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "getAndRemovePatchData pageYataSession为空 直接返回";
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "getAndRemovePatchData pageProtocolId为空 直接返回";
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData 返回长链消息期间，端上又触发了请求，暂存数据";
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData 长链消息与本地操作一致，但是超时了 废弃";
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData 长链消息与本地操作一致，可以使用，刷新页面";
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData 理论上不存在这种情况 丢弃数据";
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData  返回长连接消息期间，已经有>=1次请求且请求成功了，此时长连接消息里的协议数据已无法保证可用，丢弃消息。";
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData  数据无效 receivedYataSession is null or blank 不处理";
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData Yata实例已经销毁 长链来晚了 不处理";
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData  没有找到匹配的YataInstance 暂存数据";
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData YataInstance已经销毁 但是弱引用还在";
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData receivedProtocolId == null，不需要校验protocol_id，但是超时了 超时废弃";
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData receivedProtocolId == null，不需要校验protocol_id，可以使用，刷新UI";
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData receivedProtocolNumber==null 但是receivedProtocolId不为null protocolId数据格式不对 不消费";
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onReceiveData pageProtocolId转long失败，导致无法处理，暂存数据";
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "currentState 开始赋值";
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "currentState 赋值结束";
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "循环没有在执行，启动循环";
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "循环正在执行";
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "循环结束";
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "RecyclerView还在Layout中，进入下一个循环";
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "RecyclerView不在Layout中，可以执行任务";
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "destroy";
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "不上报埋点，属于连续点击关闭Popup导致的上报";
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "mergeForConfigContext: forConfigValue is Null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "blurView is not SlcBackdropBlurElementView type";
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "XFlowLayout:child is not SlcItemView type";
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "XFlowLayout:child is not SlcItemView type";
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "XFlowLayout:numOfItemPerRow.size is not a multiple of 2";
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "slcPxToDpFloat density is 0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "setSlcHeight: layoutParam is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "setSlcWidth: layoutParam is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "SlcViewHolder rebind: slice is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "blockQuery";
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "can not query";
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "cacheQueryHelper.hasSendQuery";
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "cacheQueryHelper not hasSendQuery";
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "popupkeyboard show";
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "popupkeyboard dismiss";
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfToast";
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "已经上报过，不再上报";
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return CollectYataTemplateManager.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return ECEventService.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "queryFirstPaint";
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "queryFirstPaint end";
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "CartTemplateMgr preload";
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "cachepaint end";
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "queryFirstPaint";
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "openDirectly CartTemplateMgr preload end";
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "openDirectly CartFragment launch begin";
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "openDirectly";
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "openDirectly CartTemplateMgr preload end";
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "openDirectly CartActivity launch begin";
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "openDirectly queryData begin";
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "openDirectly queryData onNext begin";
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "openDirectly queryData  onNext end";
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "init";
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "injectCustomWidget  已经注册过，return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "injectCustomWidget  开始注册自定义组件";
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "preload预先加载  preloadList is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "没有剩余次数或者不符合初次经过条件或者距离不够，不需要执行了";
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "triggerLen < len   safeTag改为true";
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "OrderCommonCloseMaskLayerFunction starts";
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfDelay end errorCallback";
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfHeaderShowMenu";
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "OrderCommonOpenMaskLayerFunction starts";
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfOrderShowMoreMenu";
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfQuitPage ";
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfScrollToTop";
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfSaveNode";
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfTransformLocation starts";
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfTransformLocation finishes";
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfScrollToPosition";
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfCloseBottomBar starts";
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfShowBottomBar starts";
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfUpdateCustomFields end";
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "useBridge preload";
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfControlFrequency starts";
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "selfJudgeFrequency starts";
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "APP退出到后台， 骨架屏正在展示";
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "离开页面， 骨架屏正在展示";
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "骨架屏消失";
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "showBubble";
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "隐藏foot";
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "刷新失败，请重试";
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "刷新Yata的UI";
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "隐藏Foot";
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "展示Foot";
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "展示Foot";
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "GUL正在加载，监听等待加载完成";
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "GUL加载成功，展示GUL，取消Foot加载";
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "开始YataFootRefresh";
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "展示Foot";
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "请求接口";
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "接口请求成功";
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "接口请求失败，取消Foot";
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "dispatchTouchEvent 要求 parent 不吞噬事件";
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "命中异常case，主动滑动到底部";
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "隐藏GUL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "显示GUL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "手指抬起 开始Fling";
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "开始Fling";
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "停止Fling";
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "finish";
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onCreate end";
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "create OrderListFragment";
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initClick";
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "点击toTopBtn";
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "点击Back";
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initFunctionRegister";
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initTracker";
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initView";
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onScrollToTop";
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initYataInstance";
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "新网络模块： 流式请求完成";
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "新网络模块： 流式请求失败";
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onPause";
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onResume";
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onSaveInstanceState1";
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onStart";
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onStop";
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "未命中猜喜延迟优化加载";
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onUpScreenEnd 取消骨架屏监控";
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "缓存已经返回，yataInstance更新数据";
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "allowRefresh";
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "正在请求中！无法执行刷新操作";
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "forbidRefresh";
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "getPageCallbackImpl";
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "downLinkDataResponse is error  return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "[Yata需要加载更多]->[隐藏GUL]";
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "[Yata不需要加载更多 && 来自页面级别刷新]->[直接加载GUL]";
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "[Yata不需要加载更多 && 来自其他事件级别刷新]->[不需要GUL重载]";
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "showUpScreenSuccess";
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "reset";
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "新网络模块， 走Chunk请求";
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "请求完成 onComplete";
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "请求失败 response中 yataData 为null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "执行新网络模块 Normal Query请求";
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "缓存加载失败";
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "命中APP applicationContext BugFIX 实验";
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onOrderListQuerySuccess 移除事件监听";
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "新网络模块： 运行SuccessCallBack";
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "循环没有在执行，启动循环";
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "循环正在执行";
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "循环结束";
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "RecyclerView还在Layout中，进入下一个循环";
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "RecyclerView不在Layout中，可以执行任务";
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "tabItemList is null ";
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "猜喜加载成功，执行回调";
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "猜喜加载成功，执行回调";
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "GUL加载完成，GUL滚动到顶部";
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "开始加载GUL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "恢复原位";
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "倒计时结束，取消Head动画";
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "Head接口请求失败";
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "Head接口请求成功";
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "刷新Yata-UI";
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "Head不可见，不需要触发任何Head逻辑";
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "用户手指抬起，判断是否触发Head刷新";
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "超出阈值，触发Head刷新";
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "未超出阈值，未触发Head刷新，取消刷新";
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "当前正在执行Head刷新，拦截返回";
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "执行Head动画效果";
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "执行Head接口请求";
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "Head接口请求成功";
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "Head接口请求失败";
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "刷新Yata-UI";
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "dispatchTouchEvent 竖向滚动 请求不拦截";
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "dispatchTouchEvent 横向滚动,到达左边界 请求不拦截";
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "move 消费";
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onInterceptTouchEvent:NONE  result:false";
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onInterceptTouchEvent:兜底  result:false";
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "move 消费";
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onInterceptTouchEvent:NONE  result:false";
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onInterceptTouchEvent:兜底  result:false";
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initOrReloadGUL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "getUpdateApi";
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "Delay Gul!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "Server下发展示bubble_tip，然后判断频控逻辑";
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "之前已经展示过了，不需要再展示，所以需要修改数据";
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "之前没有展示过，这是第一次展示，记录下来";
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "服务端下发不展示，无需处理";
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "finish";
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initClick";
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "点击toTopBtn";
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "点击Back";
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "linkedScrollView  error retry";
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initData";
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initFunctionRegister";
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initTracker";
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initView";
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initYataInstance";
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onDestroy";
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onOrderSearchResultQuerySuccess 移除sticky事件";
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onPause";
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onRestart";
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onResume";
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onSaveInstanceState1";
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onSaveInstanceState2";
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onStart";
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onStop";
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "allowRefresh";
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "doRequestWithoutRefresh 请求失败 ";
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "forbidRefresh";
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "getPageCallbackImpl";
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "downLinkDataResponse is error  return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "[Yata需要加载更多]->[隐藏GUL]";
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "[Yata不需要加载更多 && 来自页面级别刷新]->[直接加载GUL]";
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "[Yata不需要加载更多 && 来自其他事件级别刷新]->[不需要GUL重载]";
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "showSuccess";
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "doQuery  mapQueryResponse  start";
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "doQuery  mapQueryResponse  end";
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "doFirstScreenQuery";
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "猜喜加载成功，执行回调";
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "开始加载GUL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "GUL加载完成，GUL滚动到顶部";
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "initOrReloadGUL";
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "-----------等待获取锁资源";
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "数据是更新的且是成功的，更新实例";
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "-----------解锁  非最后一次操作  请求与操作不一致问题  返回无效";
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "当前没有模块正在执行中，非阻塞序列操作，返回有效，正常执行";
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "-----------解锁  是最后一次操作，但是请求失败，返回无效  同时执行回滚";
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "-----------解锁  最后一次操作，数据成功，返回有效";
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "-----------解锁  数据非法  按照默认值返回  返回有效";
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "首屏Query之后更新接口数据";
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "所有的Sku的数据--------------------------------";
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "匹配所有的Sku";
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "init初始化";
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "destroy";
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "destroy";
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onAddCartRequestEndForNew";
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onAddCartRequestEndForOld";
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "init";
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onBuyNowStart";
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onBuyNowSuccess";
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "init";
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "destroy";
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onSkuPageStart";
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onSkuRequestEnd";
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onSkuPageStart";
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onSkuRequestEnd";
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "已经上报过，不再上报";
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onCreate";
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "lastFragment is SkuYataFragment && lastFragment.isVisible";
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "super.showNow";
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "onCloseHalfSkuEvent";
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "serverTime相同  可能是命中Uplink失败回退";
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "使用客户端时间进行校准";
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "使用服务端时间进行校准";
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "自动领券成功";
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "from live room open detail";
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "from playback open detail";
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return "from else open detail";
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS303S0000000_7(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new TypeAdapter<JsonElement>() { // from class: com.bytedance.android.annie.param.UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2$1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final JsonElement com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                TypeAdapter<JsonElement> typeAdapter = TypeAdapters.JSON_ELEMENT;
                if (this == typeAdapter) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                JsonElement jsonElementCom_google_gson_Gson$5__read$___twin___ = typeAdapter.com_google_gson_Gson$5__read$___twin___(jsonReader);
                Intrinsics.checkNotNullExpressionValue(jsonElementCom_google_gson_Gson$5__read$___twin___, "JSON_ELEMENT.read(`in`)");
                return jsonElementCom_google_gson_Gson$5__read$___twin___;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter out, JsonElement jsonElement) {
                Intrinsics.checkNotNullParameter(out, "out");
                if (jsonElement != null && !jsonElement.isJsonNull()) {
                    if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
                        long asLong = jsonElement.getAsLong();
                        if (asLong >= 2147483647L || asLong <= -2147483648L) {
                            out.value(jsonElement.getAsString());
                            return;
                        }
                    }
                    if (jsonElement.isJsonArray()) {
                        out.beginArray();
                        JsonArray asJsonArray = jsonElement.getAsJsonArray();
                        Intrinsics.checkNotNullExpressionValue(asJsonArray, "value.asJsonArray");
                        Iterator<JsonElement> it = asJsonArray.iterator();
                        while (it.hasNext()) {
                            write(out, it.next());
                        }
                        out.endArray();
                        return;
                    }
                    if (jsonElement.isJsonObject()) {
                        out.beginObject();
                        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonElement.getAsJsonObject().entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "value.asJsonObject.entrySet()");
                        Iterator<T> it2 = setEntrySet.iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            Intrinsics.checkNotNullExpressionValue(entry, "(k, v)");
                            String str = (String) entry.getKey();
                            JsonElement jsonElement2 = (JsonElement) entry.getValue();
                            out.name(str);
                            write(out, jsonElement2);
                        }
                        out.endObject();
                        return;
                    }
                    TypeAdapters.JSON_ELEMENT.write(out, jsonElement);
                    return;
                }
                out.nullValue();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getHEAD_VIDEO_OPT_SWITCH();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_CLIENT_CLICK_INTERVAL_TIME();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_PDP_TRY_FIX_HEAD_COVER();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_GOODS_DETAIL_CACHE();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getECOM_PDP_ENABLE_FIX_RESTORE();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_SAAS_AB_KEY_LIST();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIILIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.getIESEC_DETAIL_HEAD_SEARCH_PLAN();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getPDP_ENTER_PERF_OPT_MESSAGE();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ImageSettings.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getIESEC_PDP_PRERENDER_BUY_NOW();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getIESEC_HALF_PDP_HEAD_HAS_COMMENT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getIESEC_HALF_PDP_TITLE_SINGLE_LINE();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getIESEC_PDP_HALF_PANEL_SCENE_CONFIG();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJIII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getPDP_ENTER_PERF_OPT_V1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return ECSettingKeys.getCART_ENTER_PERF_OPT_V1_TEMP();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getPDP_TOP_GUIDE_GAUSS();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getPDP_ENTER_PERF_OPT_V2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getPDP_LARGE_FONT_MODE();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIILLIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return ECSettingKeys.getIESEC_ADDRESS_SDK_OPT_LIGHT_LOCATE();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AuctionCountDownTimer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ButtonTipCountDownTimer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new CouponCountDownTimer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new DurationMonitorManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C347470Dd0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ISlcGeckoDebug() { // from class: X.0D7S
            @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoDebug
            public final String forceGeckoAccessKey() {
                IECLocalService eCLocalService;
                ISliceDebugService iSliceDebugServiceSliceDebugShopping;
                if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest() || (eCLocalService = ECLocalService.INSTANCE.getInstance()) == null || (iSliceDebugServiceSliceDebugShopping = eCLocalService.sliceDebugShopping()) == null) {
                    return null;
                }
                return iSliceDebugServiceSliceDebugShopping.getGeckoAccessKey();
            }

            @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoDebug
            public final List<Pair<String, Boolean>> getSelectedForestFetchers() {
                IECLocalService eCLocalService;
                ISliceDebugService iSliceDebugServiceSliceDebugShopping;
                if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest() || (eCLocalService = ECLocalService.INSTANCE.getInstance()) == null || (iSliceDebugServiceSliceDebugShopping = eCLocalService.sliceDebugShopping()) == null) {
                    return null;
                }
                return iSliceDebugServiceSliceDebugShopping.getSelectedForestFetchers();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ECWindowTaskManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new StaggeredGridLayoutManager(3, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIJJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIJJLI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0Gv0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable, "slice-image-request-thread");
                if (transmitThread.isDaemon()) {
                    transmitThread.setDaemon(false);
                }
                ThreadMethodProxy.setPriority(transmitThread, 10);
                return transmitThread;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new TypeAdapter<JsonElement>() { // from class: com.bytedance.android.live.browser.UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2$1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final JsonElement com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                TypeAdapter<JsonElement> typeAdapter = TypeAdapters.JSON_ELEMENT;
                if (this == typeAdapter) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                JsonElement jsonElementCom_google_gson_Gson$5__read$___twin___ = typeAdapter.com_google_gson_Gson$5__read$___twin___(jsonReader);
                Intrinsics.checkNotNullExpressionValue(jsonElementCom_google_gson_Gson$5__read$___twin___, "read(...)");
                return jsonElementCom_google_gson_Gson$5__read$___twin___;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter out, JsonElement jsonElement) {
                Intrinsics.checkNotNullParameter(out, "out");
                if (jsonElement != null && !jsonElement.isJsonNull()) {
                    if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
                        long asLong = jsonElement.getAsLong();
                        if (asLong >= 2147483647L || asLong <= -2147483648L) {
                            out.value(jsonElement.getAsString());
                            return;
                        }
                    }
                    if (jsonElement.isJsonArray()) {
                        out.beginArray();
                        JsonArray asJsonArray = jsonElement.getAsJsonArray();
                        Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                        Iterator<JsonElement> it = asJsonArray.iterator();
                        while (it.hasNext()) {
                            write(out, it.next());
                        }
                        out.endArray();
                        return;
                    }
                    if (jsonElement.isJsonObject()) {
                        out.beginObject();
                        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonElement.getAsJsonObject().entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                        Iterator<T> it2 = setEntrySet.iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            Intrinsics.checkNotNull(entry);
                            String str = (String) entry.getKey();
                            JsonElement jsonElement2 = (JsonElement) entry.getValue();
                            out.name(str);
                            write(out, jsonElement2);
                        }
                        out.endObject();
                        return;
                    }
                    TypeAdapters.JSON_ELEMENT.write(out, jsonElement);
                    return;
                }
                out.nullValue();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return ECSettingKeys.getECOM_TAB_SORT_CONFIG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new Regex("^data:\\w+/[-+.\\w]+;base64,");
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0E61() { // from class: X.0Dlb
            @Override // X.C0E61
            public final void LIZ(C363660E7l error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Map<String, Object> params = error.LIZLLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(error.LJIILLIIL);
                sb.append(' ');
                sb.append(error.LJIIZILJ);
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(params, "params");
                C351190Dj0.LIZ(null, "yata_error", strRelease, params);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new InterfaceC363180E5p() { // from class: X.0DrL
            @Override // X.InterfaceC363180E5p
            public final void toast(Context context, String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                PlatformToast.LIZ(context, content);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExceptionMonitor.ensureNotReachHere("MatchPurchasePage start failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C329150CoY();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C329140CoX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractFetcher<AnchorV3PromotionRequestParam, PromotionPackResponse, AnchorV3PromotionRequestParam, PromotionPackResponse>() { // from class: X.0D2Q
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return req;
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x00c2  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0171  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0221  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x02b7  */
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final io.reactivex.Observable<com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse> requestActual(com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam r35) {
                /*
                    Method dump skipped, instructions count: 709
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0D2Q.requestActual(java.lang.Object):io.reactivex.Observable");
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object resp) {
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_PDP_ENABLE_OPEN_MONITOR();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new SimpleFetcher<C328550Cna, CommerceBaseResponse>() { // from class: X.0CnZ
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object obj) {
                Observable<CommerceBaseResponse> observableReportTrackParams;
                C328550Cna request = (C328550Cna) obj;
                Intrinsics.checkNotNullParameter(request, "request");
                AnchorV3Api.LIZ.getClass();
                AnchorV3Api anchorV3Api = C335100Cy9.LIZIZ;
                if (anchorV3Api == null || (observableReportTrackParams = anchorV3Api.reportTrackParams(request.LIZ, request.LIZIZ, request.LIZJ)) == null) {
                    Observable observableError = Observable.error(new Throwable());
                    Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                    return observableError;
                }
                return observableReportTrackParams;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C325070Chy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new SimpleFetcher<Unit, ShopGuideInfoResponse>() { // from class: X.0Ckj
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object req) {
                Observable<ShopGuideInfoResponse> shopGuideIdAnchorV3;
                Intrinsics.checkNotNullParameter(req, "req");
                AnchorV3Api.LIZ.getClass();
                AnchorV3Api anchorV3Api = C335100Cy9.LIZIZ;
                if (anchorV3Api == null || (shopGuideIdAnchorV3 = anchorV3Api.getShopGuideIdAnchorV3(1)) == null) {
                    Observable observableError = Observable.error(new Throwable());
                    Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                    return observableError;
                }
                return shopGuideIdAnchorV3;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new IOrderSchemaService() { // from class: X.0D9U
            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final void mergeTwoJson(JSONObject jSONObject, JSONObject jSONObject2) {
                IOrderSchemaService.DefaultImpls.mergeTwoJson(this, jSONObject, jSONObject2);
            }

            public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
                if (str != null && str.length() > 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str);
                        Iterator<String> itKeys = jSONObject2.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject.put(next, jSONObject2.optString(next));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.det25", "puordtra7d", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String comboId(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z) {
                return IOrderSchemaService.DefaultImpls.comboId(this, str, map, orderSchemaVO, z);
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String comboNum(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z) {
                return IOrderSchemaService.DefaultImpls.comboNum(this, str, map, orderSchemaVO, z);
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final Map<String, String> insuranceParam(Map<String, String> map, Map<String, String> map2, OrderSchemaVO orderSchemaVO, boolean z) {
                return IOrderSchemaService.DefaultImpls.insuranceParam(this, map, map2, orderSchemaVO, z);
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String marketingChannel(String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
                String requestAdditions;
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                ProductDetailPageParams productDetailPageParams = orderSchemaVo.getProductDetailPageParams();
                if (productDetailPageParams != null) {
                    requestAdditions = productDetailPageParams.getRequestAdditions();
                } else {
                    requestAdditions = null;
                }
                return C0D9W.LJIIJ(requestAdditions);
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String poiId(String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
                SkuPoiInfo skuPoiInfo;
                ProductSelectPoiInfo selectedPoiInfo;
                String poiId;
                ProductSelectPoiInfo selectPoiInfo;
                String poiId2;
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                if (!z) {
                    return null;
                }
                SkuOrderParams skuOrderParams = orderSchemaVo.getSkuOrderParams();
                if (skuOrderParams == null || (selectPoiInfo = skuOrderParams.getSelectPoiInfo()) == null || (poiId2 = selectPoiInfo.getPoiId()) == null) {
                    SkuOrderParams skuOrderParams2 = orderSchemaVo.getSkuOrderParams();
                    if (skuOrderParams2 == null || (skuPoiInfo = skuOrderParams2.getSkuPoiInfo()) == null || (selectedPoiInfo = skuPoiInfo.getSelectedPoiInfo()) == null || (poiId = selectedPoiInfo.getPoiId()) == null) {
                        return "";
                    }
                    return poiId;
                }
                return poiId2;
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String spellGroupId(String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
                PromotionProductPrivilegesStruct privilegeInfo;
                PromotionProductActivitiesStruct activities;
                GroupInfo groupInfoActivity;
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                PromotionProductStruct mPromotion = orderSchemaVo.getMPromotion();
                if (mPromotion != null && (privilegeInfo = mPromotion.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (groupInfoActivity = activities.getGroupInfoActivity()) != null && orderSchemaVo.isUserJoinActivity()) {
                    return String.valueOf(groupInfoActivity.getGroupId());
                }
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final JSONObject cjInfo(JSONObject jSONObject, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) throws JSONException {
                SkuOrderParams skuOrderParams;
                String selectFxhMethod;
                String strLIZJ;
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                JSONObject jSONObject2 = new JSONObject();
                if (!BuyNowPerformanceOpt.LJII()) {
                    String strLIZ = ProfileManager.VERSION;
                    jSONObject2.put("biometric_params", ProfileManager.VERSION);
                    if (z) {
                        strLIZJ = "2";
                    } else {
                        strLIZJ = C347850Ddc.LIZJ();
                    }
                    jSONObject2.put("is_jailbreak", strLIZJ);
                    if (!z) {
                        strLIZ = C347850Ddc.LIZ();
                    }
                    jSONObject2.put("bio_type", strLIZ);
                    jSONObject2.put("cj_sdk", C347850Ddc.LIZLLL());
                }
                if (z && (skuOrderParams = orderSchemaVo.getSkuOrderParams()) != null && (selectFxhMethod = skuOrderParams.getSelectFxhMethod()) != null && selectFxhMethod.length() > 0) {
                    jSONObject2.put("installment", selectFxhMethod);
                }
                return jSONObject2;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00d1  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x010f  */
            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final org.json.JSONObject entranceInfo(org.json.JSONObject r8, java.util.Map<java.lang.String, java.lang.String> r9, com.bytedance.android.ec.model.order.OrderSchemaVO r10, boolean r11) throws org.json.JSONException {
                /*
                    r7 = this;
                    java.lang.String r0 = "schemaParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "orderSchemaVo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r5 = r10.getMPromotion()
                    r2 = 0
                    if (r5 != 0) goto L12
                    return r2
                L12:
                    com.bytedance.android.ec.model.order.ECOrderTrackerData r6 = r10.getOrderTrackerData()
                    java.lang.String r4 = r10.getPassThroughEventData()
                    if (r6 == 0) goto L80
                    java.lang.String r0 = r6.getEntranceInfo()
                    if (r0 == 0) goto L80
                    org.json.JSONObject r3 = new org.json.JSONObject
                    r3.<init>(r0)
                L27:
                    com.bytedance.android.ec.model.ECAdLogExtra r0 = r6.getAdLogExtra()
                    if (r0 == 0) goto L36
                    java.lang.String r1 = "cid"
                    java.lang.String r0 = r0.getCreativeId()
                    r3.put(r1, r0)
                L36:
                    java.lang.String r1 = "card_status"
                    java.lang.String r0 = r6.getCardStatus()
                    r3.put(r1, r0)
                    java.lang.String r0 = r6.getLabelNameFromLive()
                    java.lang.String r1 = X.C0D9W.LJIIIZ(r5, r0)
                    java.lang.String r0 = "label_name"
                    r3.put(r0, r1)
                    java.lang.String r1 = "label_name_live"
                    java.lang.String r0 = r6.getLabelNameLive()
                    r3.put(r1, r0)
                    java.lang.String r1 = "item_id"
                    java.lang.String r0 = r6.getVideoId()
                    r3.put(r1, r0)
                    boolean r0 = r6.isFromFeedProductGuessULike()
                    if (r0 != 0) goto L6a
                    boolean r0 = X.C0DAK.LJFF(r4)
                    if (r0 == 0) goto L88
                L6a:
                    java.util.ArrayList<java.lang.String> r0 = X.C334590CxK.LIZ
                    java.util.Iterator r1 = r0.iterator()
                L70:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L88
                    java.lang.Object r0 = r1.next()
                    java.lang.String r0 = (java.lang.String) r0
                    r3.remove(r0)
                    goto L70
                L80:
                    org.json.JSONObject r3 = new org.json.JSONObject
                    r3.<init>()
                    if (r6 == 0) goto L88
                    goto L27
                L88:
                    java.lang.String r1 = X.C0D9W.LIZLLL(r5)
                    java.lang.String r0 = "brand_verified"
                    r3.put(r0, r1)
                    java.lang.String r1 = X.C0D9W.LJIILLIIL(r5)
                    java.lang.String r0 = "is_replay"
                    r3.put(r0, r1)
                    java.lang.String r1 = X.C0D9W.LJIJJ(r5)
                    java.lang.String r0 = "is_package_sale"
                    r3.put(r0, r1)
                    com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r5.getBaseInfo()
                    if (r0 == 0) goto L10f
                    java.lang.String r1 = r0.getPromotionId()
                Lad:
                    java.lang.String r0 = "commodity_id"
                    r3.put(r0, r1)
                    com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r5.getBaseInfo()
                    if (r0 == 0) goto Lc4
                    java.lang.Integer r0 = r0.getPromotionSource()
                    if (r0 == 0) goto Lc4
                    java.lang.String r1 = r0.toString()
                    if (r1 != 0) goto Lc6
                Lc4:
                    java.lang.String r1 = ""
                Lc6:
                    java.lang.String r0 = "commodity_type"
                    r3.put(r0, r1)
                    com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r5.getBaseInfo()
                    if (r0 == 0) goto L10d
                    java.lang.String r1 = r0.getProductId()
                Ld5:
                    java.lang.String r0 = "product_id"
                    r3.put(r0, r1)
                    LIZ(r4, r3)
                    X.1Ipq r1 = X.C2399551Ipq.LIZIZ
                    r0 = 1
                    com.bytedance.android.ec.model.ECAdInfo r2 = com.bytedance.android.shopping.api.host.IEShoppingHostService.DefaultImpls.getLatestRecommendFeedAdInfo$default(r1, r2, r0, r2)
                    if (r2 == 0) goto L10c
                    java.lang.String r1 = "creative_id"
                    java.lang.String r0 = r3.optString(r1)
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 == 0) goto Lf9
                    java.lang.Long r0 = r2.getCid()
                    r3.put(r1, r0)
                Lf9:
                    java.lang.String r1 = "log_extra"
                    java.lang.String r0 = r3.optString(r1)
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 == 0) goto L10c
                    java.lang.String r0 = r2.getLogExtra()
                    r3.put(r1, r0)
                L10c:
                    return r3
                L10d:
                    r1 = r2
                    goto Ld5
                L10f:
                    r1 = r2
                    goto Lad
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0D9U.entranceInfo(org.json.JSONObject, java.util.Map, com.bytedance.android.ec.model.order.OrderSchemaVO, boolean):org.json.JSONObject");
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final JSONObject logData(JSONObject jSONObject, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) throws JSONException {
                JSONObject jSONObject2;
                boolean zAreEqual;
                Object obj;
                PromotionProductCouponsStruct coupons;
                JSONObject jSONObjectOrNull;
                PromotionProductPrivilegesStruct privilegeInfo;
                PromotionProductExtraStruct extraInfo;
                PromotionProductExtraStruct extraInfo2;
                String logExtra;
                JSONObject jSONObjectOrNull2;
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                ECOrderTrackerData orderTrackerData = orderSchemaVo.getOrderTrackerData();
                PromotionProductStruct mPromotion = orderSchemaVo.getMPromotion();
                String passThroughEventData = orderSchemaVo.getPassThroughEventData();
                ProductDetailPageParams productDetailPageParams = orderSchemaVo.getProductDetailPageParams();
                String str = schemaParams.get("log_data");
                if (str != null) {
                    jSONObject2 = new JSONObject(str);
                } else {
                    jSONObject2 = new JSONObject();
                }
                String str2 = "0";
                if (orderTrackerData != null) {
                    String applyCouponIds = orderTrackerData.getApplyCouponIds();
                    if (applyCouponIds == null) {
                        applyCouponIds = "";
                    }
                    jSONObject2.put("coupon_id", applyCouponIds);
                    jSONObject2.put("ecom_entrance_form", orderTrackerData.getEComEntranceFrom());
                    jSONObject2.put("author_id", orderTrackerData.getAuthorId());
                    jSONObject2.put("label_name", C0D9W.LJIIIZ(mPromotion, orderTrackerData.getLabelNameFromLive()));
                    jSONObject2.put("label_name_live", orderTrackerData.getLabelNameLive());
                    jSONObject2.put("base_verified_category", orderTrackerData.getBaseVerifiedCategory());
                    jSONObject2.put("source_page", orderTrackerData.getSourcePage());
                    jSONObject2.put("card_status", orderTrackerData.getCardStatus());
                    jSONObject2.put("item_id", orderTrackerData.getVideoId());
                    jSONObject2.put("is_explain_apply", StringExtensionsKt.toJSONObject(orderTrackerData.getEntranceInfo()).optString("is_explain_apply", "0"));
                }
                if (mPromotion != null && (extraInfo2 = mPromotion.getExtraInfo()) != null && (logExtra = extraInfo2.getLogExtra()) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null) {
                    jSONObject2.put("fxh_white_list_flag", jSONObjectOrNull2.optString("fxh_white_list_flag"));
                    jSONObject2.put("user_open_fxh_flag", jSONObjectOrNull2.optString("user_open_fxh_flag"));
                    jSONObject2.put("bind_card_flag", jSONObjectOrNull2.optString("bind_card_flag"));
                    jSONObject2.put("shop_open_fxh_flag", jSONObjectOrNull2.optString("shop_open_fxh_flag"));
                    jSONObject2.put("campaign_type", jSONObjectOrNull2.optString("campaign_type"));
                    jSONObject2.put("avl_discount", jSONObjectOrNull2.optString("avl_discount"));
                }
                if (mPromotion != null && (extraInfo = mPromotion.getExtraInfo()) != null) {
                    zAreEqual = Intrinsics.areEqual(extraInfo.getNeedCheck(), Boolean.FALSE);
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                jSONObject2.put("with_sku", obj);
                jSONObject2.put("is_crossborder_goods", C0D9W.LJI(mPromotion));
                if (C0D9W.LJIJ(mPromotion)) {
                    str2 = ProfileManager.VERSION;
                }
                jSONObject2.put("goods_type", str2);
                jSONObject2.put("brand_verified", C0D9W.LIZLLL(mPromotion));
                jSONObject2.put("is_authentic_insure", C0D9W.LJIJI(mPromotion));
                jSONObject2.put("is_package_sale", C0D9W.LJIJJ(mPromotion));
                String transmissibleJson = null;
                if (mPromotion != null && (privilegeInfo = mPromotion.getPrivilegeInfo()) != null) {
                    coupons = privilegeInfo.getCoupons();
                } else {
                    coupons = null;
                }
                jSONObject2.put("coupon_id", PromotionProductCouponsStructKt.getCouponsId(coupons));
                String strLJFF = C0D9W.LJFF(mPromotion);
                if (strLJFF != null) {
                    jSONObject2.put("campaign_sub_type", strLJFF);
                }
                if (productDetailPageParams != null) {
                    transmissibleJson = productDetailPageParams.getTransmissibleJson();
                }
                LIZ(transmissibleJson, jSONObject2);
                LIZ(passThroughEventData, jSONObject2);
                if (productDetailPageParams != null) {
                    try {
                        String v3EventsAdditions = productDetailPageParams.getV3EventsAdditions();
                        if (v3EventsAdditions != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(v3EventsAdditions)) != null) {
                            IOrderSchemaService.DefaultImpls.mergeTwoJson(this, jSONObject2, jSONObjectOrNull);
                            return jSONObject2;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.det25", "ld", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
                return jSONObject2;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new IECJsEventSubscriber() { // from class: X.0D2z
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Function1<Long, Unit> function1;
                Intrinsics.checkNotNullParameter(params, "params");
                try {
                    String strOptString = params.optString("sku_session_id", "");
                    long jOptLong = params.optLong("price", -1L);
                    if (ECVideoPurchaseCallback.LJ.length() > 0 && TextUtils.equals(ECVideoPurchaseCallback.LJ, strOptString)) {
                        if (jOptLong >= 0 && (function1 = ECVideoPurchaseCallback.LIZIZ.get(ECVideoPurchaseCallback.LJ)) != null) {
                            function1.invoke(Long.valueOf(jOptLong));
                            return;
                        }
                        return;
                    }
                    ECLogService.INSTANCE.tag("ECVideoPurchaseCallback").i("skuSessionId is not equals");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.pur.ECVideoPurchaseCallback$ecomSkuBuyNowJsEvent$2$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                    ECLogService.INSTANCE.tag("ECVideoPurchaseCallback").e("ecomSKUShowJsEvent", e);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new CommonActionHandler<C319540CXt>() { // from class: X.0Cgs
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<C319540CXt> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Object obj;
                List list;
                Object obj2;
                String str;
                Object obj3;
                Intrinsics.checkNotNullParameter(action, "action");
                CheckParamResult.Companion companion = CheckParamResult.Companion;
                Map map2 = null;
                if (map != null) {
                    obj = map.get("global_pro_keys");
                } else {
                    obj = null;
                }
                if (obj instanceof List) {
                    list = (List) obj;
                } else {
                    list = null;
                }
                if (map != null) {
                    obj2 = map.get("event_name");
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                    str = "";
                }
                if (map != null) {
                    obj3 = map.get("params");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof Map) {
                    map2 = (Map) obj3;
                }
                return companion.normalResult(new C319540CXt(list, str, map2));
            }

            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, C319540CXt c319540CXt, ActionUIContext actionUIContext) {
                Object obj;
                SlcContext slcContext;
                C319540CXt c319540CXt2 = c319540CXt;
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
                if (c319540CXt2 != null && c319540CXt2.LIZIZ != null) {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Map<String, Object> map = c319540CXt2.LIZJ;
                        if (map != null) {
                            linkedHashMap.putAll(map);
                        }
                        Map<String, Object> globalData = null;
                        if (actionUIContext != null && (slcContext = ActionExtensionKt.getSlcContext(actionUIContext)) != null) {
                            globalData = slcContext.getGlobalData();
                        }
                        List<String> list = c319540CXt2.LIZ;
                        if (list != null) {
                            for (String str : list) {
                                if (globalData != null && (obj = globalData.get(str)) != null) {
                                    linkedHashMap.put(str, obj);
                                }
                            }
                        }
                        ECLiveHybridUtil.enqueueEvent(c319540CXt2.LIZIZ, ECHybridGsonUtilKt.toJSONObject(linkedHashMap));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.act1.pdp19", "oh", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractC327660Cm9<CheckLoginParam>() { // from class: X.0CmQ
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.shopping.slice.action.CheckLoginParam] */
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<CheckLoginParam> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(action, "action");
                CheckLoginParam.Companion.getClass();
                String checkLoginParam = null;
                if (map != null) {
                    Object obj = map.get("enter_from");
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    Object obj2 = map.get("enter_method");
                    if (obj2 instanceof String) {
                        str2 = (String) obj2;
                    } else {
                        str2 = null;
                    }
                    Object obj3 = map.get("source");
                    if (obj3 instanceof String) {
                        checkLoginParam = (String) obj3;
                    }
                    checkLoginParam = new CheckLoginParam(str, str2, checkLoginParam);
                }
                return CheckParamResult.Companion.normalResult(checkLoginParam);
            }

            @Override // X.AbstractC327660Cm9, com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext) {
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
            }

            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext, ExecuteContext executeContext) {
                long jCurrentTimeMillis;
                LoginUtil loginUtil;
                Activity activity;
                String enterFrom;
                String enterMethod;
                String source;
                CheckLoginParam checkLoginParam = (CheckLoginParam) obj;
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
                try {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    loginUtil = LoginUtil.INSTANCE;
                    activity = actionContext.getActivity();
                    enterFrom = null;
                    if (checkLoginParam != null) {
                        enterFrom = checkLoginParam.getEnterFrom();
                    }
                    if (enterFrom == null) {
                        enterFrom = "";
                    }
                    if (checkLoginParam == null || (enterMethod = checkLoginParam.getEnterMethod()) == null) {
                        enterMethod = "";
                    }
                    if (checkLoginParam == null || (source = checkLoginParam.getSource()) == null) {
                        source = "";
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    ALambdaS53S0200100_7 aLambdaS53S0200100_7 = new ALambdaS53S0200100_7(executeContext, this, jCurrentTimeMillis, 3);
                    ALambdaS47S0500000_7 aLambdaS47S0500000_7 = new ALambdaS47S0500000_7(executeContext, this, actionContext, action, actionUIContext, 3);
                    loginUtil.getClass();
                    LoginUtil.LIZ(activity, enterFrom, enterMethod, source, aLambdaS53S0200100_7, aLambdaS47S0500000_7);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.pdp15", "oh", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractC327660Cm9<LawHintParam>() { // from class: X.0CmK
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.shopping.slice.action.LawHintParam] */
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<LawHintParam> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Double d;
                Intrinsics.checkNotNullParameter(action, "action");
                LawHintParam.Companion.getClass();
                Long lawHintParam = null;
                if (map != null) {
                    Object obj = map.get("promotion_source");
                    if ((obj instanceof Double) && (d = (Double) obj) != null) {
                        lawHintParam = Long.valueOf((long) d.doubleValue());
                    }
                    lawHintParam = new LawHintParam(lawHintParam);
                }
                return CheckParamResult.Companion.normalResult(lawHintParam);
            }

            @Override // X.AbstractC327660Cm9, com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext) {
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
            }

            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(final ActionContext actionContext, final SlcCommonAction action, Object obj, final ActionUIContext actionUIContext, final ExecuteContext executeContext) {
                long jLongValue;
                Long promotionSource;
                LawHintParam lawHintParam = (LawHintParam) obj;
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
                AuthUtils authUtils = AuthUtils.LIZ;
                Activity activity = actionContext.getActivity();
                if (lawHintParam != null && (promotionSource = lawHintParam.getPromotionSource()) != null) {
                    jLongValue = promotionSource.longValue();
                } else {
                    jLongValue = 0;
                }
                Function2<Boolean, Boolean, Unit> function2 = new Function2<Boolean, Boolean, Unit>() { // from class: com.bytedance.android.shopping.slice.action.PDPLawHintActionHandler$onHandle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                        boolean zBooleanValue = bool.booleanValue();
                        bool2.booleanValue();
                        if (zBooleanValue) {
                            ExecuteContext executeContext2 = executeContext;
                            if (executeContext2 != null) {
                                getClass();
                                AbstractC327660Cm9.LIZIZ(executeContext2, null);
                            }
                        } else {
                            ExecuteContext executeContext3 = executeContext;
                            if (executeContext3 != null) {
                                AbstractC327660Cm9.LIZ(this, executeContext3);
                            }
                            CommonActionHandler.reportActionError$default(this, "check law hint failed", actionContext, action, actionUIContext, executeContext, "1004", null, 64, null);
                        }
                        return Unit.INSTANCE;
                    }
                };
                authUtils.getClass();
                AuthUtils.LIZ(activity, jLongValue, null, function2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractC327660Cm9<PdpOpenMiniAppParam>() { // from class: X.0Cmh
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.shopping.slice.action.bottombtn.PdpOpenMiniAppParam] */
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<PdpOpenMiniAppParam> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Object obj;
                String str;
                Intrinsics.checkNotNullParameter(action, "action");
                String pdpOpenMiniAppParam = null;
                if (map != null) {
                    obj = map.get("small_app_url");
                } else {
                    obj = null;
                }
                if ((obj instanceof String) && (str = (String) obj) != null && StringUtilsKt.takeIfNotEmpty(str) != null) {
                    CheckParamResult.Companion companion = CheckParamResult.Companion;
                    PdpOpenMiniAppParam.Companion.getClass();
                    if (map != null) {
                        Object obj2 = map.get("small_app_url");
                        if (obj2 instanceof String) {
                            pdpOpenMiniAppParam = (String) obj2;
                        }
                        pdpOpenMiniAppParam = new PdpOpenMiniAppParam(pdpOpenMiniAppParam);
                    }
                    return companion.normalResult(pdpOpenMiniAppParam);
                }
                return CheckParamResult.Companion.errorResult("small_app_url is nil");
            }

            @Override // X.AbstractC327660Cm9, com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext) {
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
            /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r16, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r17, java.lang.Object r18, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r19, com.bytedance.android.ecom.arch.slice.action.ExecuteContext r20) {
                /*
                    r15 = this;
                    r4 = r18
                    com.bytedance.android.shopping.slice.action.bottombtn.PdpOpenMiniAppParam r4 = (com.bytedance.android.shopping.slice.action.bottombtn.PdpOpenMiniAppParam) r4
                    java.lang.String r0 = "actionContext"
                    r7 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "action"
                    r8 = r17
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    r10 = r20
                    r9 = r19
                    r5 = r15
                    com.bytedance.android.ec.sdk.helper.ECMiniAppService r3 = com.bytedance.android.ec.sdk.helper.ECMiniAppService.INSTANCE     // Catch: java.lang.Throwable -> L4b
                    android.app.Activity r2 = r7.getActivity()     // Catch: java.lang.Throwable -> L4b
                    r1 = 0
                    if (r4 == 0) goto L2b
                    java.lang.String r0 = r4.getSmallAppUrl()     // Catch: java.lang.Throwable -> L4b
                L24:
                    boolean r0 = r3.openMiniApp(r2, r0)     // Catch: java.lang.Throwable -> L4b
                    if (r0 == 0) goto L35
                    goto L2d
                L2b:
                    r0 = r1
                    goto L24
                L2d:
                    if (r10 == 0) goto L47
                    X.AbstractC327660Cm9.LIZIZ(r10, r1)     // Catch: java.lang.Throwable -> L4b
                    kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4b
                    goto L47
                L35:
                    if (r10 == 0) goto L3a
                    X.AbstractC327660Cm9.LIZ(r5, r10)     // Catch: java.lang.Throwable -> L4d
                L3a:
                    java.lang.String r6 = "jump failed"
                    java.lang.String r11 = "1004"
                    r12 = 0
                    r13 = 64
                    r14 = r12
                    com.bytedance.android.ecom.arch.slice.action.CommonActionHandler.reportActionError$default(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L4d
                    kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4d
                L47:
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4d
                    goto L60
                L4b:
                    r4 = move-exception
                    goto L4e
                L4d:
                    r4 = move-exception
                L4e:
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.sh.sl.act1.bot1.pdp27"
                    java.lang.String r0 = "oh"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r1)
                L60:
                    java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r1)
                    if (r2 == 0) goto L83
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "exception: "
                    r1.append(r0)
                    java.lang.String r0 = r2.getMessage()
                    r1.append(r0)
                    java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r11 = "1004"
                    r12 = 0
                    r13 = 64
                    r14 = r12
                    com.bytedance.android.ecom.arch.slice.action.CommonActionHandler.reportActionError$default(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                L83:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C328000Cmh.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.lang.Object, com.bytedance.android.ecom.arch.slice.action.ActionUIContext, com.bytedance.android.ecom.arch.slice.action.ExecuteContext):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractC327660Cm9<C327860CmT>() { // from class: X.0CmS
            public static Map LIZLLL(Map map) {
                if (map == null) {
                    return null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    Object value = entry.getValue();
                    Object value2 = entry.getValue();
                    if (value2 instanceof Number) {
                        Number number = (Number) value2;
                        if (number.intValue() == number.doubleValue()) {
                            value = Integer.valueOf(number.intValue());
                        }
                    }
                    linkedHashMap.put(entry.getKey(), value.toString());
                }
                return linkedHashMap;
            }

            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<C327860CmT> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Map map2;
                Intrinsics.checkNotNullParameter(action, "action");
                if (map != null) {
                    Object obj = map.get("request_params");
                    if (obj instanceof Map) {
                        map2 = (Map) obj;
                    } else {
                        map2 = null;
                    }
                    C327860CmT c327860CmT = new C327860CmT(map2);
                    Map<String, Object> map3 = c327860CmT.LIZ;
                    if (map3 != null && !map3.isEmpty()) {
                        return CheckParamResult.Companion.normalResult(c327860CmT);
                    }
                }
                return CheckParamResult.Companion.errorResult("request params is null");
            }

            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(final ActionContext actionContext, final SlcCommonAction action, Object obj, final ActionUIContext actionUIContext, final ExecuteContext executeContext) {
                Map<String, Object> map;
                Object objCreateFailure;
                C327860CmT c327860CmT = (C327860CmT) obj;
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
                if (c327860CmT == null) {
                    map = null;
                } else {
                    try {
                        map = c327860CmT.LIZ;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.bot1.pdp36", "oh", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                }
                Map mapLIZLLL = LIZLLL(map);
                if (mapLIZLLL != null) {
                    C335100Cy9 c335100Cy9 = AnchorV3Api.LIZ;
                    Function3<Boolean, String, AppointmentResponse, Unit> function3 = new Function3<Boolean, String, AppointmentResponse, Unit>() { // from class: com.bytedance.android.shopping.slice.action.bottombtn.PdpAppointActionHandler$onHandle$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, AppointmentResponse appointmentResponse) {
                            String imprId;
                            String string;
                            String message;
                            PromotionLogPbData logPb;
                            String str2 = str;
                            AppointmentResponse appointmentResponse2 = appointmentResponse;
                            if (bool.booleanValue()) {
                                ExecuteContext executeContext2 = executeContext;
                                if (executeContext2 != null) {
                                    getClass();
                                    AbstractC327660Cm9.LIZIZ(executeContext2, null);
                                }
                            } else {
                                ExecuteContext executeContext3 = executeContext;
                                if (executeContext3 != null) {
                                    AbstractC327660Cm9.LIZ(this, executeContext3);
                                }
                                C327850CmS c327850CmS = this;
                                ActionContext actionContext2 = actionContext;
                                SlcCommonAction slcCommonAction = action;
                                ActionUIContext actionUIContext2 = actionUIContext;
                                ExecuteContext executeContext4 = executeContext;
                                Pair[] pairArr = new Pair[3];
                                if (appointmentResponse2 == null || (logPb = appointmentResponse2.getLogPb()) == null || (imprId = logPb.getImprId()) == null) {
                                    imprId = "";
                                }
                                pairArr[0] = TuplesKt.to("custom_log_id", imprId);
                                if (appointmentResponse2 == null || (string = Integer.valueOf(appointmentResponse2.getStatusCode()).toString()) == null) {
                                    string = "";
                                }
                                pairArr[1] = TuplesKt.to("status_code", string);
                                if (appointmentResponse2 == null || (message = appointmentResponse2.getMessage()) == null) {
                                    message = "";
                                }
                                pairArr[2] = TuplesKt.to("status_message", message);
                                c327850CmS.reportActionError("request failed", actionContext2, slcCommonAction, actionUIContext2, executeContext4, "1004", MapsKt__MapsKt.mapOf(pairArr));
                            }
                            Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                            if (currentActivity != null) {
                                if (str2 == null) {
                                    str2 = "";
                                }
                                UIUtils.displayToast(currentActivity, str2);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    c335100Cy9.getClass();
                    C335100Cy9.LIZLLL(mapLIZLLL, function3);
                } else {
                    if (executeContext != null) {
                        AbstractC327660Cm9.LIZ(this, executeContext);
                    }
                    CommonActionHandler.reportActionError$default(this, "request error", actionContext, action, actionUIContext, executeContext, "1004", null, 64, null);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    if (executeContext != null) {
                        AbstractC327660Cm9.LIZ(this, executeContext);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exception: ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    CommonActionHandler.reportActionError$default(this, StringBuilderCache.release(sb), actionContext, action, actionUIContext, executeContext, "1004", null, 64, null);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractC327660Cm9<SendClosePdpEventParam>() { // from class: X.0Cmj
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.shopping.slice.action.bottombtn.SendClosePdpEventParam] */
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<SendClosePdpEventParam> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Object obj;
                String str;
                Intrinsics.checkNotNullParameter(action, "action");
                String sendClosePdpEventParam = null;
                if (map != null) {
                    obj = map.get("lynx_url");
                } else {
                    obj = null;
                }
                if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                    CheckParamResult.Companion companion = CheckParamResult.Companion;
                    SendClosePdpEventParam.Companion.getClass();
                    if (map != null) {
                        Object obj2 = map.get("lynx_url");
                        if (obj2 instanceof String) {
                            sendClosePdpEventParam = (String) obj2;
                        }
                        sendClosePdpEventParam = new SendClosePdpEventParam(sendClosePdpEventParam);
                    }
                    return companion.normalResult(sendClosePdpEventParam);
                }
                return CheckParamResult.Companion.errorResult("lynx_url is empty");
            }

            @Override // X.AbstractC327660Cm9, com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext) {
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r6, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r7, java.lang.Object r8, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r9, com.bytedance.android.ecom.arch.slice.action.ExecuteContext r10) {
                /*
                    r5 = this;
                    com.bytedance.android.shopping.slice.action.bottombtn.SendClosePdpEventParam r8 = (com.bytedance.android.shopping.slice.action.bottombtn.SendClosePdpEventParam) r8
                    java.lang.String r0 = "actionContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "action"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    r2 = 0
                    if (r8 == 0) goto L34
                    java.lang.String r0 = r8.getLynxUrl()     // Catch: java.lang.Throwable -> L3f
                    if (r0 == 0) goto L34
                    int r0 = r0.length()     // Catch: java.lang.Throwable -> L3f
                    if (r0 == 0) goto L34
                    com.bytedance.android.ec.model.event.CloseAnchorV3PageEvent r1 = new com.bytedance.android.ec.model.event.CloseAnchorV3PageEvent     // Catch: java.lang.Throwable -> L3f
                    if (r8 == 0) goto L2a
                    java.lang.String r0 = r8.getLynxUrl()     // Catch: java.lang.Throwable -> L3f
                L23:
                    r1.<init>(r0)     // Catch: java.lang.Throwable -> L3f
                    com.bytedance.android.ec.core.utils.EventBusWrapper.post(r1)     // Catch: java.lang.Throwable -> L3f
                    goto L2c
                L2a:
                    r0 = r2
                    goto L23
                L2c:
                    if (r10 == 0) goto L3b
                    X.AbstractC327660Cm9.LIZIZ(r10, r2)     // Catch: java.lang.Throwable -> L3f
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3f
                    goto L3b
                L34:
                    if (r10 == 0) goto L3b
                    X.AbstractC327660Cm9.LIZ(r5, r10)     // Catch: java.lang.Throwable -> L3f
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3f
                L3b:
                    kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L3f
                    goto L52
                L3f:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.sh.sl.act1.bot1.sen41"
                    java.lang.String r0 = "oh"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r2)
                L52:
                    java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
                    if (r0 == 0) goto L5d
                    if (r10 == 0) goto L5d
                    X.AbstractC327660Cm9.LIZ(r5, r10)
                L5d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C328020Cmj.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.lang.Object, com.bytedance.android.ecom.arch.slice.action.ActionUIContext, com.bytedance.android.ecom.arch.slice.action.ExecuteContext):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new PDPDrillHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractC327660Cm9<Map<String, ? extends Object>>() { // from class: X.0Czs
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<Map<String, Object>> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Intrinsics.checkNotNullParameter(action, "action");
                return CheckParamResult.Companion.normalResult(map);
            }

            /* JADX WARN: Type inference failed for: r12v0, types: [X.0Czt] */
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext, final ExecuteContext executeContext) {
                Object obj2;
                final AddCartResponse addCartResponse;
                Object obj3;
                Map<String, Object> preResult;
                Map map = (Map) obj;
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
                String str = null;
                if (executeContext != null && (preResult = executeContext.getPreResult()) != null) {
                    obj2 = preResult.get("cart_res");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof AddCartResponse) && (addCartResponse = (AddCartResponse) obj2) != null) {
                    EventBus eventBus = EventBus.getDefault();
                    PdpAddShopCartEventScene pdpAddShopCartEventScene = PdpAddShopCartEventScene.CART_ANIMATION_ACTION;
                    int count = addCartResponse.getCount();
                    if (map != null) {
                        obj3 = map.get("url");
                    } else {
                        obj3 = null;
                    }
                    if (obj3 instanceof String) {
                        str = (String) obj3;
                    }
                    eventBus.post(new PdpAddShopCartSuccessEvent(pdpAddShopCartEventScene, count, str, addCartResponse.getCartNumWithBusinessLine(), true, new ICartAnimationListener() { // from class: X.0Czt
                        @Override // com.bytedance.android.ec.model.event.ICartAnimationListener
                        public final boolean onAnimationEnd() {
                            C336170Czs c336170Czs = this.LIZ;
                            ExecuteContext executeContext2 = executeContext;
                            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cart_res", addCartResponse));
                            c336170Czs.getClass();
                            AbstractC327660Cm9.LIZIZ(executeContext2, mapMapOf);
                            return true;
                        }
                    }, false, false, null, null, 3968));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractC327660Cm9<Map<String, ? extends Object>>() { // from class: X.0Czr
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<Map<String, Object>> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Intrinsics.checkNotNullParameter(action, "action");
                return CheckParamResult.Companion.normalResult(map);
            }

            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext, ExecuteContext executeContext) {
                Object obj2;
                AddCartResponse addCartResponse;
                Object obj3;
                Object obj4;
                Map<String, Object> preResult;
                Map map = (Map) obj;
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
                Object obj5 = null;
                if (executeContext != null && (preResult = executeContext.getPreResult()) != null) {
                    obj2 = preResult.get("cart_res");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof AddCartResponse) {
                    addCartResponse = (AddCartResponse) obj2;
                } else {
                    addCartResponse = null;
                }
                if (map != null) {
                    obj3 = map.get("animation");
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof Boolean)) {
                    obj3 = null;
                }
                if (map != null) {
                    obj4 = map.get("auto_add_cart");
                } else {
                    obj4 = null;
                }
                if (obj4 instanceof Boolean) {
                    obj5 = obj4;
                }
                if (addCartResponse != null) {
                    EventBus eventBus = EventBus.getDefault();
                    PdpAddShopCartEventScene pdpAddShopCartEventScene = PdpAddShopCartEventScene.CART_NUM_UPDATE_ACTION;
                    int count = addCartResponse.getCount();
                    List<CartNumWithBusinessLine> cartNumWithBusinessLine = addCartResponse.getCartNumWithBusinessLine();
                    Boolean bool = Boolean.TRUE;
                    eventBus.post(new PdpAddShopCartSuccessEvent(pdpAddShopCartEventScene, count, null, cartNumWithBusinessLine, false, null, Intrinsics.areEqual(obj3, bool), Intrinsics.areEqual(obj5, bool), addCartResponse.getSchema(), addCartResponse.getCartId(), 332));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractC327660Cm9<Map<String, ? extends Object>>() { // from class: X.0CmC
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<Map<String, Object>> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Intrinsics.checkNotNullParameter(action, "action");
                return CheckParamResult.Companion.normalResult(map);
            }

            /* JADX WARN: Removed duplicated region for block: B:5:0x0010  */
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r7, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r8, java.lang.Object r9, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r10, final com.bytedance.android.ecom.arch.slice.action.ExecuteContext r11) {
                /*
                    r6 = this;
                    java.util.Map r9 = (java.util.Map) r9
                    java.lang.String r0 = "actionContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "action"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    r5 = 0
                    if (r9 == 0) goto L10
                    goto L12
                L10:
                    r1 = r5
                    goto L28
                L12:
                    java.lang.String r0 = "interval"
                    java.lang.Object r0 = r9.get(r0)     // Catch: java.lang.Throwable -> L2c
                    if (r0 == 0) goto L10
                    java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L2c
                    if (r0 == 0) goto L10
                    long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L2c
                    java.lang.Long r1 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L2c
                L28:
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2c
                    goto L3f
                L2c:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.sh.sl.act1.pdp21"
                    java.lang.String r0 = "oh"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r1)
                L3f:
                    boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                    if (r0 != 0) goto L46
                    r5 = r1
                L46:
                    java.lang.Long r5 = (java.lang.Long) r5
                    if (r5 != 0) goto L54
                    if (r11 == 0) goto L53
                    java.util.Map r0 = r11.getPreResult()
                    X.AbstractC327660Cm9.LIZIZ(r11, r0)
                L53:
                    return
                L54:
                    kotlin.Lazy r0 = com.bytedance.android.ec.core.utils.UIUtils.LIZ
                    android.os.Handler r3 = com.bytedance.android.ec.core.utils.UIUtils.LIZIZ()
                    X.0CmD r2 = new X.0CmD
                    r2.<init>()
                    long r0 = r5.longValue()
                    r3.postDelayed(r2, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C327690CmC.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.lang.Object, com.bytedance.android.ecom.arch.slice.action.ActionUIContext, com.bytedance.android.ecom.arch.slice.action.ExecuteContext):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractC327660Cm9<Map<String, ? extends Object>>() { // from class: X.0Cms
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<Map<String, Object>> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Intrinsics.checkNotNullParameter(action, "action");
                return CheckParamResult.Companion.normalResult(map);
            }

            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext, ExecuteContext executeContext) {
                String str;
                Map map = (Map) obj;
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
                Object obj2 = null;
                if (map != null) {
                    obj2 = map.get("url");
                }
                if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                    EventBus.getDefault().post(new ShowAddCartEntranceEvent(str, 0L));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new CommonActionHandler<C328080Cmp>() { // from class: X.0Cmo
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.0Cmp] */
            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final CheckParamResult<C328080Cmp> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
                Object obj;
                String str;
                Intrinsics.checkNotNullParameter(action, "action");
                String c328080Cmp = null;
                if (map != null) {
                    obj = map.get("message");
                } else {
                    obj = null;
                }
                if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                    CheckParamResult.Companion companion = CheckParamResult.Companion;
                    if (map != null) {
                        Object obj2 = map.get("message");
                        if (obj2 instanceof String) {
                            c328080Cmp = (String) obj2;
                        }
                        c328080Cmp = new C328080Cmp(c328080Cmp, ExtensionsKt.asBoolean(map.get("is_long")));
                    }
                    return companion.normalResult(c328080Cmp);
                }
                return CheckParamResult.Companion.errorResult("message is empty");
            }

            @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
            public final void onHandle(ActionContext actionContext, SlcCommonAction action, C328080Cmp c328080Cmp, ActionUIContext actionUIContext) {
                C328080Cmp c328080Cmp2 = c328080Cmp;
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                Intrinsics.checkNotNullParameter(action, "action");
                if (c328080Cmp2 != null) {
                    ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
                    Activity activity = actionContext.getActivity();
                    String strLIZ = c328080Cmp2.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    eCHostUIService.showToast(activity, strLIZ, c328080Cmp2.LIZIZ(), false);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return MallDeepFeedAnimationServiceImpl.LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C331800Csp(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return ECBaseHostService.INSTANCE.getPadSplitService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return ECBaseHostService.INSTANCE.getPadSplitService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return ECBaseHostService.INSTANCE.getPadSplitService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return C2399551Ipq.LIZIZ.getIECTurnaroundService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C331800Csp(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(C324610ChE.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new SlcExprCacheManager(1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractFetcher<PdpPackRequestParam, ChunkDataStream<PackResponseDTO>, PdpPackRequestParam, ChunkDataStream<PackResponseDTO>>() { // from class: X.0D2P
            public final AnchorV4ChunkApi LIZ = (AnchorV4ChunkApi) ECNetworkService.INSTANCE.create(C0D2T.LIZ(), AnchorV4ChunkApi.class);

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return req;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<ChunkDataStream<PackResponseDTO>> requestActual(PdpPackRequestParam pdpPackRequestParam) {
                PdpPackRequestParam req = pdpPackRequestParam;
                Intrinsics.checkNotNullParameter(req, "req");
                IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
                if (iVisitUnit != null) {
                    iVisitUnit.hookToRequest(VisitActions.PDP_REQ_PACK.getKey(), new ALambdaS838S0100000_7(req, 355));
                }
                String str = "/ecom/product/detail/stream/saas/";
                if (req instanceof AnchorV3PromotionRequestParam) {
                    AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = (AnchorV3PromotionRequestParam) req;
                    AnchorV4ChunkApi anchorV4ChunkApi = this.LIZ;
                    if (!ECAppInfoService.INSTANCE.isSaas()) {
                        str = "/ecom/product/detail/stream/";
                    }
                    String userId = anchorV3PromotionRequestParam.getUserId();
                    String secUserId = anchorV3PromotionRequestParam.getSecUserId();
                    String authorId = anchorV3PromotionRequestParam.getAuthorId();
                    String authorId2 = anchorV3PromotionRequestParam.getAuthorId();
                    String secAuthorId = anchorV3PromotionRequestParam.getSecAuthorId();
                    List<String> promotionIds = anchorV3PromotionRequestParam.getPromotionIds();
                    String itemId = anchorV3PromotionRequestParam.getItemId();
                    String enterFrom = anchorV3PromotionRequestParam.getEnterFrom();
                    String metaParam = anchorV3PromotionRequestParam.getMetaParam();
                    Integer width = anchorV3PromotionRequestParam.getWidth();
                    String qianchuanAB = null;
                    if (width == null || width.intValue() <= 0) {
                        width = null;
                    }
                    Integer height = anchorV3PromotionRequestParam.getHeight();
                    if (height == null || height.intValue() <= 0) {
                        height = null;
                    }
                    String rankId = anchorV3PromotionRequestParam.getRankId();
                    Integer internalFeedAB = anchorV3PromotionRequestParam.getInternalFeedAB();
                    LubanParam lubanParam = anchorV3PromotionRequestParam.getLubanParam();
                    if (lubanParam != null) {
                        qianchuanAB = lubanParam.getQianchuanAB();
                    }
                    String cpsTrack = anchorV3PromotionRequestParam.getCpsTrack();
                    String addressId = anchorV3PromotionRequestParam.getAddressId();
                    String marketChannel = anchorV3PromotionRequestParam.getMarketChannel();
                    boolean zLIZ = C0D2S.LIZ();
                    return anchorV4ChunkApi.fetchPackChunk(str, userId, secUserId, authorId, authorId2, secAuthorId, promotionIds, itemId, enterFrom, metaParam, width, height, rankId, internalFeedAB, null, qianchuanAB, 1, cpsTrack, addressId, marketChannel, Integer.valueOf(zLIZ ? 1 : 0), anchorV3PromotionRequestParam.getProductId(), anchorV3PromotionRequestParam.getCreativeId(), anchorV3PromotionRequestParam.getPromotionId(), 1, GsonUtil.toJson(anchorV3PromotionRequestParam.getV4ServerParams()), anchorV3PromotionRequestParam.getPackApiImagesConstraint(), C451301iW.LIZIZ(StringExtensionsKt.toJSONObjectOrNull(anchorV3PromotionRequestParam.m331getRequestAdditions())), anchorV3PromotionRequestParam.getSameProductScene(), anchorV3PromotionRequestParam.isPreload(), "2.24", anchorV3PromotionRequestParam.getChannelId(), anchorV3PromotionRequestParam.getChannelType(), anchorV3PromotionRequestParam.getBizCampaignType(), anchorV3PromotionRequestParam.getFullResp(), anchorV3PromotionRequestParam.getNGroupBuyToken(), String.valueOf(39600));
                }
                if (req instanceof SchemaPackRequest) {
                    AnchorV4ChunkApi anchorV4ChunkApi2 = this.LIZ;
                    if (!ECAppInfoService.INSTANCE.isSaas()) {
                        str = "/ecom/product/detail/stream/";
                    }
                    String json = GsonProtectorUtils.toJson(GsonHelper.get(), req);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    return anchorV4ChunkApi2.fetchPackChunk(str, json);
                }
                throw new NoWhenBranchMatchedException();
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object resp) {
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return ECBaseHostService.INSTANCE.getIECHostLogService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C331390CsA();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJIIJZLJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0D68();
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0D68();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_PDP_LIVE_WINDOW_BOTTOM_MARGIN();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new HeadVideoAutoPlayController$playProgressMap$2$1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new BuyNowYataToastImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new InterfaceC363180E5p() { // from class: X.0DlP
            @Override // X.InterfaceC363180E5p
            public final void toast(Context context, String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                if (context == null || TextUtils.isEmpty(content)) {
                    return;
                }
                SkuCommonToast.LIZIZ(context, content);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new Object() { // from class: X.0DtB
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new Object() { // from class: X.0Dsz
            public static final /* synthetic */ int LIZ = 0;
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C357350Dsw c357350Dsw = CollectYataTemplateManager.LIZ;
        return CollectYataTemplateManager.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0E61() { // from class: X.0Dle
            public final String LIZ = "CollectYataErrorHandler";

            @Override // X.C0E61
            public final void LIZ(C363660E7l error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Lazy lazy = CollectCommonLog.LIZ;
                String str = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError   code:");
                sb.append(error.LJIILLIIL);
                sb.append("  msg:");
                sb.append(error.LJIIZILJ);
                CollectCommonLog.LIZIZ(str, StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return MallDeepFeedAnimationServiceImpl.LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C342580DOj();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0DHQ("a1.b7365.c14762.d160453");
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C336930D2q.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0DGB();
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new PagerSnapHelper() { // from class: X.0DGo
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_BIG_HEADER_WHITE_LIST();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        FeedbackPanelApi.LIZ.getClass();
        return C339720DDj.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new SimpleFetcher<PromotionAutoApplyCouponRequestParam, Object>() { // from class: X.0D8q
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object obj) {
                Observable<Object> observableError;
                PromotionAutoApplyCouponRequestParam req = (PromotionAutoApplyCouponRequestParam) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                com.bytedance.android.shopping.feed.repository.api.AnchorV3Api.LIZ.getClass();
                com.bytedance.android.shopping.feed.repository.api.AnchorV3Api anchorV3Api = AnchorV3Api.Companion.LIZIZ;
                if (anchorV3Api == null || (observableError = anchorV3Api.applyCouponAuto(req.getProductId(), req.getShopId(), req.getPrice(), req.getMarketChannel(), req.getAuthorId(), req.getSecAuthorId())) == null) {
                    observableError = Observable.error(new Throwable());
                    Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                }
                Observable<Object> observableSubscribeOn = observableError.subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractFetcher<AnchorV3PromotionRequestParam, PromotionPackResponse, AnchorV3PromotionRequestParam, PromotionPackResponse>() { // from class: X.0D2R
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return req;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x00d3  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x019a  */
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final io.reactivex.Observable<com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse> requestActual(com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam r36) {
                /*
                    Method dump skipped, instructions count: 430
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0D2R.requestActual(java.lang.Object):io.reactivex.Observable");
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object resp) {
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new SimpleFetcher<C337980D6r, CommerceBaseResponse>() { // from class: X.0D6s
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object obj) {
                Observable<CommerceBaseResponse> observableReportTrackParams;
                C337980D6r request = (C337980D6r) obj;
                Intrinsics.checkNotNullParameter(request, "request");
                com.bytedance.android.shopping.feed.repository.api.AnchorV3Api.LIZ.getClass();
                com.bytedance.android.shopping.feed.repository.api.AnchorV3Api anchorV3Api = AnchorV3Api.Companion.LIZIZ;
                if (anchorV3Api == null || (observableReportTrackParams = anchorV3Api.reportTrackParams(request.LIZ, request.LIZIZ, request.LIZJ)) == null) {
                    Observable observableError = Observable.error(new Throwable());
                    Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                    return observableError;
                }
                return observableReportTrackParams;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AbstractFetcher<SearchSuggestRequestParams, SearchSuggestWordResponse, SearchSuggestRequestParams, SearchSuggestWordResponse>() { // from class: X.0D8r
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return req;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<SearchSuggestWordResponse> requestActual(SearchSuggestRequestParams searchSuggestRequestParams) {
                Observable<SearchSuggestWordResponse> observableError;
                SearchSuggestRequestParams req = searchSuggestRequestParams;
                Intrinsics.checkNotNullParameter(req, "req");
                com.bytedance.android.shopping.feed.repository.api.AnchorV3Api.LIZ.getClass();
                com.bytedance.android.shopping.feed.repository.api.AnchorV3Api anchorV3Api = AnchorV3Api.Companion.LIZIZ;
                if (anchorV3Api == null || (observableError = anchorV3Api.getSearchSuggestWords(req.getBusinessId(), req.getPd(), req.getCategoryName(), req.getWordSource(), req.getPromotionId())) == null) {
                    observableError = Observable.error(new Throwable());
                    Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                }
                Observable<SearchSuggestWordResponse> observableSubscribeOn = observableError.subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object resp) {
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_BIG_HEADER_WHITE_LIST_B();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new MallDivertShowJudge();
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ActivityCountDownTimer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new InflowRedPacketTimer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C336930D2q.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C336930D2q.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0DUH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0BPI(24);
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new Object() { // from class: X.0DQZ
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0BPI(6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0BPI(24);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0BPI(24);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0BPI(6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0BPI(6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0BPI(6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJIJIIJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new MonitorService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new PopupLayer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return CartTemplateMgr.INSTANCE.getPreloadInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJIJIIJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ECCartMonitorReporter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new InterfaceC363180E5p() { // from class: X.0Dub
            @Override // X.InterfaceC363180E5p
            public final void toast(final Context context, final String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                if (context == null || TextUtils.isEmpty(content)) {
                    return;
                }
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                C360400Dxr.LJFF(new Runnable() { // from class: X.0BJG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ECToast.INSTANCE.showToast(context, content, null);
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_PDP_FLOAT_VIDEO_OPT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getECOM_TRAXEX_EVENT_SCHEMA();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJIFFI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJJIIJZLJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getIESEC_PDP_HALF_PANEL_SCENE_CONFIG();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0E61() { // from class: X.0DuD
            @Override // X.C0E61
            public final void LIZ(C363660E7l error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new InterfaceC363180E5p() { // from class: X.0DuE
            @Override // X.InterfaceC363180E5p
            public final void toast(Context context, String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                C358160DuF.LIZ(content, false, false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJJIFFI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIJJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIJJLI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ShoppingAbilitiesAB.getOPEN_PRODUCT_DETAIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0E0U(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getENTRANCE_INFO_CHECK_CONFIG();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getENABLE_ECOM_PDP_SCHEMA_REPORT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECProcessMonitor.LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ImageSettings.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getENTRANCE_INFO_REPORT_TRACK();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getENTRANCE_INFO_WHITE_LIST();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0E0U(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIILIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getPDP_SMALL_DEVICE_RATIO_AB();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getIESEC_PDP_UPDATE_SERVER_TIME();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.getIESEC_APT_SWITCHER();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C351930DkC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new Object() { // from class: X.0DkJ
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_ANCHOR_V3_ADD_ANCHODID();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new Object() { // from class: X.0DjO
            public static final /* synthetic */ int LIZ = 0;
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C0E61() { // from class: X.0Dld
            @Override // X.C0E61
            public final void LIZ(C363660E7l error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Lazy lazy = SkuCommonLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError   code:");
                sb.append(error.LJIILLIIL);
                sb.append("  msg:");
                sb.append(error.LJIIZILJ);
                SkuCommonLog.LIZIZ("SkuYataErrorHandler", StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.getIESEC_SMALL_WINDOW_REPOSITION();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new IECLiveHybridCallback() { // from class: X.0D5J
            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadSuccess(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onFirstScreen(View view) {
                IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onRuntimeReady(View view) {
                IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onInnerFallback(int i, String str) {
                IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageFinished(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageStart(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean onFallback(int i, String str) {
                return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadFailed(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveFloatLynx load failed, ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                if (ECAppInfoService.INSTANCE.isDebug()) {
                    ECLocalError.i$default(ECLocalError.INSTANCE, "EC_STORE_ABS_HEADER_LIVE_PRESENTER", strRelease, null, null, 12, null);
                }
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onReceivedError(View view, String str, String str2) {
                IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z, String str) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new IECLiveHybridCallback() { // from class: X.0D5K
            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadSuccess(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onFirstScreen(View view) {
                IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onRuntimeReady(View view) {
                IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onInnerFallback(int i, String str) {
                IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageFinished(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageStart(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean onFallback(int i, String str) {
                return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadFailed(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveFloatLynx load failed, ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                if (ECAppInfoService.INSTANCE.isDebug()) {
                    ECLocalError.i$default(ECLocalError.INSTANCE, "EC_STORE_ABS_HEADER_LIVE_PRESENTER", strRelease, null, null, 12, null);
                }
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onReceivedError(View view, String str, String str2) {
                IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z, String str) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getPDP_HEAD_VIDEO_AUTO_PLAY();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new RecyclerView.ItemDecoration() { // from class: X.0DYX
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, 0, 0, com.bytedance.android.ec.store.common.uiext.ExtensionsKt.LIZ(8));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C329450Cp2(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new IOrderSchemaService() { // from class: X.0D9Y
            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final void mergeTwoJson(JSONObject jSONObject, JSONObject jSONObject2) {
                IOrderSchemaService.DefaultImpls.mergeTwoJson(this, jSONObject, jSONObject2);
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String comboId(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z) {
                return IOrderSchemaService.DefaultImpls.comboId(this, str, map, orderSchemaVO, z);
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String comboNum(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z) {
                return IOrderSchemaService.DefaultImpls.comboNum(this, str, map, orderSchemaVO, z);
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final Map<String, String> insuranceParam(Map<String, String> map, Map<String, String> map2, OrderSchemaVO orderSchemaVO, boolean z) {
                return IOrderSchemaService.DefaultImpls.insuranceParam(this, map, map2, orderSchemaVO, z);
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String poiId(String str, Map<String, String> map, OrderSchemaVO orderSchemaVO, boolean z) {
                return IOrderSchemaService.DefaultImpls.poiId(this, str, map, orderSchemaVO, z);
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String marketingChannel(String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                ClickButtonParam mClickButtonParam = orderSchemaVo.getMClickButtonParam();
                if (mClickButtonParam == null) {
                    return null;
                }
                String marketingChannel = mClickButtonParam.getMarketingChannel();
                if (marketingChannel == null) {
                    return "";
                }
                return marketingChannel;
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final String spellGroupId(String str, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) {
                String groupId;
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                ClickButtonParam mClickButtonParam = orderSchemaVo.getMClickButtonParam();
                if (mClickButtonParam != null && (groupId = mClickButtonParam.getGroupId()) != null) {
                    return groupId;
                }
                return null;
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final JSONObject cjInfo(JSONObject jSONObject, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) throws JSONException {
                SkuOrderParams skuOrderParams;
                String selectFxhMethod;
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                JSONObject jSONObject2 = new JSONObject();
                if (!BuyNowPerformanceOpt.LJII()) {
                    jSONObject2.put("biometric_params", ProfileManager.VERSION);
                    jSONObject2.put("is_jailbreak", "2");
                    jSONObject2.put("cj_sdk", C347850Ddc.LIZLLL());
                    jSONObject2.put("bio_type", ProfileManager.VERSION);
                }
                if (z && (skuOrderParams = orderSchemaVo.getSkuOrderParams()) != null && (selectFxhMethod = skuOrderParams.getSelectFxhMethod()) != null && selectFxhMethod.length() > 0) {
                    jSONObject2.put("installment", selectFxhMethod);
                }
                return jSONObject2;
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final JSONObject entranceInfo(JSONObject jSONObject, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) throws JSONException {
                JSONObject jSONObject2;
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                ClickButtonParam mClickButtonParam = orderSchemaVo.getMClickButtonParam();
                String enterFrom = null;
                if (mClickButtonParam == null) {
                    return null;
                }
                String entranceInfo = mClickButtonParam.getEntranceInfo();
                if (entranceInfo != null) {
                    jSONObject2 = new JSONObject(entranceInfo);
                } else {
                    jSONObject2 = new JSONObject();
                }
                ClickButtonParam mClickButtonParam2 = orderSchemaVo.getMClickButtonParam();
                if (mClickButtonParam2 != null) {
                    enterFrom = mClickButtonParam2.getEnterFrom();
                }
                jSONObject2.put("source_3d", enterFrom);
                jSONObject2.put("commodity_id", mClickButtonParam.getPromotionId());
                jSONObject2.put("commodity_type", mClickButtonParam.getPromotionSource());
                jSONObject2.put("product_id", mClickButtonParam.getProductId());
                return jSONObject2;
            }

            @Override // com.bytedance.android.ec.common.api.order.IOrderSchemaService
            public final JSONObject logData(JSONObject jSONObject, Map<String, String> schemaParams, OrderSchemaVO orderSchemaVo, boolean z) throws JSONException {
                String applyCouponIds;
                String str;
                String strSubstring;
                String str2;
                JSONObject jSONObject2;
                Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                Intrinsics.checkNotNullParameter(orderSchemaVo, "orderSchemaVo");
                ClickButtonParam mClickButtonParam = orderSchemaVo.getMClickButtonParam();
                String strOptString = null;
                if (mClickButtonParam == null) {
                    return null;
                }
                SingleClickParam singleButtonParam = BuyButtonParamsKt.getSingleButtonParam(mClickButtonParam, orderSchemaVo.getIndex());
                JSONObject jSONObject3 = new JSONObject();
                if (singleButtonParam != null) {
                    applyCouponIds = singleButtonParam.getApplyCouponIds();
                } else {
                    applyCouponIds = null;
                }
                jSONObject3.put("coupon_id", applyCouponIds);
                if (!z) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                jSONObject3.put("with_sku", str);
                String entranceInfo = mClickButtonParam.getEntranceInfo();
                if (entranceInfo != null && (jSONObject2 = StringExtensionsKt.toJSONObject(entranceInfo)) != null) {
                    strOptString = jSONObject2.optString("is_explain_apply", "0");
                }
                jSONObject3.put("is_explain_apply", strOptString);
                jSONObject3.put("author_id", mClickButtonParam.getAuthorId());
                jSONObject3.put("item_id", mClickButtonParam.getItemId());
                List<PromotionDiscountLabel> discountLabels = mClickButtonParam.getDiscountLabels();
                StringBuilder sb = new StringBuilder();
                if (discountLabels != null) {
                    for (PromotionDiscountLabel promotionDiscountLabel : discountLabels) {
                        if (promotionDiscountLabel.getType() == 1 && promotionDiscountLabel.getId() != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(promotionDiscountLabel.getId());
                            sb2.append(',');
                            sb.append(StringBuilderCache.release(sb2));
                        }
                    }
                }
                if (sb.length() == 0) {
                    strSubstring = sb.toString();
                    str2 = "toString(...)";
                } else {
                    strSubstring = sb.substring(0, sb.length() - 1);
                    str2 = "substring(...)";
                }
                Intrinsics.checkNotNullExpressionValue(strSubstring, str2);
                jSONObject3.put("coupon_id", strSubstring);
                return jSONObject3;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new AtomicBoolean(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getECOM_ADDRESS_SDK_ENABLE_LOCATE_OPT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new IYataLogInterface() { // from class: X.0DTk
            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void LIZ(Map<String, ? extends Object> params) {
                IECLocalService eCLocalService;
                IDebugShoppingService iDebugShoppingServiceDebugShopping;
                Intrinsics.checkNotNullParameter(params, "params");
                if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
                    iDebugShoppingServiceDebugShopping.LIZJ();
                }
            }

            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void LIZJ(JSONObject msg) throws JSONException {
                String str;
                IDebugShoppingService iDebugShoppingServiceDebugShopping;
                IDebugShoppingService iDebugShoppingServiceDebugShopping2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                if (eCAppInfoService.isDebugOrLocalTest()) {
                    Object obj = ECSettingKeys.getEC_YATA_LARK_REPORT_CONFIG().get("user_email");
                    Object objLIZLLL = null;
                    if ((obj instanceof String) && (str = (String) obj) != null && !StringsKt__StringsKt.isBlank(str)) {
                        String serverDeviceId = eCAppInfoService.getServerDeviceId();
                        String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
                        String updateVersionCode = eCAppInfoService.getUpdateVersionCode();
                        msg.put("did", serverDeviceId);
                        msg.put("uid", currentUserId);
                        ECLocalService eCLocalService = ECLocalService.INSTANCE;
                        IECLocalService eCLocalService2 = eCLocalService.getInstance();
                        if (eCLocalService2 != null && (iDebugShoppingServiceDebugShopping2 = eCLocalService2.debugShopping()) != null) {
                            objLIZLLL = iDebugShoppingServiceDebugShopping2.LIZLLL();
                        }
                        msg.put("user_email", objLIZLLL);
                        msg.put("version_code", updateVersionCode);
                        IECLocalService eCLocalService3 = eCLocalService.getInstance();
                        if (eCLocalService3 != null && (iDebugShoppingServiceDebugShopping = eCLocalService3.debugShopping()) != null) {
                            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(msg), "toString(...)");
                            iDebugShoppingServiceDebugShopping.LIZ();
                        }
                    }
                }
            }

            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void LIZIZ(String msg, Throwable th) {
                IECLocalService eCLocalService;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null) {
                    eCLocalService.LIZJ("YATA异常", msg, ErrorType.WARING);
                }
            }

            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void d(String tag, String message) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ECLogService.INSTANCE.tag(tag).d(message);
            }

            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void i(String tag, String message) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ECLogService.INSTANCE.tag(tag).i(message);
            }

            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void v(String tag, String message) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ECLogService.INSTANCE.tag(tag).v(message);
            }

            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void w(String tag, String message) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag(tag), message, null, 2, null);
            }

            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void e(String tag, String message) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag(tag), message, null, 2, null);
            }

            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void ensureNotReachHere(Throwable th, String str) {
                Throwable th2;
                if (th != null || str != null) {
                    if (th == null) {
                        try {
                            th2 = new Throwable(str);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.a.sh.y.mon.yat3", "ensnot1rea5her", "java/lang/Throwable", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(th3, "yata_sdk_exception:");
                            return;
                        }
                    } else {
                        th2 = th;
                    }
                    if (str == null) {
                        str = String.valueOf(th);
                    }
                    ECExceptionMonitor.LIZIZ("yata_sdk_monitor", "yata_sdk_exception:".concat(str), th2);
                }
            }

            @Override // com.bytedance.android.ec.yata.common.log.IYataLogInterface
            public final void e(String tag, String message, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                ECLogService.INSTANCE.tag(tag).e(message, th);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new SerialExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new InterfaceC351080Dip() { // from class: X.0Dil
            @Override // X.InterfaceC351080Dip
            public final void log(int i, String str, String str2) {
                throw null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJJIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJJIIZI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new InterfaceC2290511EeM() { // from class: X.0Dc6
            public OrientationHelper LIZ;
            public OrientationHelper LIZIZ;
            public boolean LIZJ;

            @Override // X.InterfaceC2290511EeM
            public final void setMargin(int i) {
            }

            @Override // X.InterfaceC2290511EeM
            public final void setRecyclerView(RecyclerView recyclerView) {
            }

            @Override // X.InterfaceC2290511EeM
            public final void LIZJ(boolean z) {
                this.LIZJ = z;
            }

            @Override // X.InterfaceC2290511EeM
            public final View LIZ(RecyclerView.LayoutManager layoutManager) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                if (layoutManager.canScrollVertically()) {
                    if (this.LIZ == null) {
                        this.LIZ = OrientationHelper.createVerticalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper = this.LIZ;
                    Intrinsics.checkNotNull(orientationHelper);
                    return LJ(layoutManager, orientationHelper);
                }
                if (layoutManager.canScrollHorizontally()) {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = OrientationHelper.createHorizontalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper2 = this.LIZIZ;
                    Intrinsics.checkNotNull(orientationHelper2);
                    return LJ(layoutManager, orientationHelper2);
                }
                return null;
            }

            public static View LJ(RecyclerView.LayoutManager layoutManager, OrientationHelper helper) {
                int end;
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(helper, "helper");
                int childCount = layoutManager.getChildCount();
                View view = null;
                if (childCount != 0) {
                    if (layoutManager.getClipToPadding()) {
                        end = helper.getStartAfterPadding() + (helper.getTotalSpace() / 2);
                    } else {
                        end = helper.getEnd() / 2;
                    }
                    int i = UserPublishActiveness.INVALID_VALUE;
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = layoutManager.getChildAt(i2);
                        int iAbs = Math.abs((helper.getDecoratedStart(childAt) + (helper.getDecoratedMeasurement(childAt) / 2)) - end);
                        if (iAbs < i) {
                            view = childAt;
                            i = iAbs;
                        }
                    }
                }
                return view;
            }

            @Override // X.InterfaceC2290511EeM
            public final int[] LIZIZ(RecyclerView.LayoutManager layoutManager, View targetView) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                int[] iArr = new int[2];
                if (layoutManager.canScrollHorizontally()) {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = OrientationHelper.createHorizontalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper = this.LIZIZ;
                    Intrinsics.checkNotNull(orientationHelper);
                    iArr[0] = LIZLLL(layoutManager, targetView, orientationHelper);
                } else {
                    iArr[0] = 0;
                }
                if (layoutManager.canScrollVertically()) {
                    if (this.LIZ == null) {
                        this.LIZ = OrientationHelper.createVerticalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper2 = this.LIZ;
                    Intrinsics.checkNotNull(orientationHelper2);
                    iArr[1] = LIZLLL(layoutManager, targetView, orientationHelper2);
                    return iArr;
                }
                iArr[1] = 0;
                return iArr;
            }

            public final int LIZLLL(RecyclerView.LayoutManager layoutManager, View view, OrientationHelper orientationHelper) {
                int decoratedMeasurement;
                int end;
                int measuredHeight;
                if (this.LIZJ) {
                    if (orientationHelper.getLayoutManager().canScrollHorizontally()) {
                        measuredHeight = view.getMeasuredWidth();
                    } else {
                        measuredHeight = view.getMeasuredHeight();
                    }
                    decoratedMeasurement = orientationHelper.getDecoratedMeasurement(view) - measuredHeight;
                } else {
                    decoratedMeasurement = 0;
                }
                int decoratedStart = orientationHelper.getDecoratedStart(view) + (orientationHelper.getDecoratedMeasurement(view) / 2) + (decoratedMeasurement / 2);
                if (layoutManager.getClipToPadding()) {
                    end = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2);
                } else {
                    end = orientationHelper.getEnd() / 2;
                }
                return decoratedStart - end;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getBUSINESS_NET_MONITOR_SWITCH();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.getIESEC_NEW_GOODS_DETAIL_VIEW_CACHE();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getECOM_NETWORK_MONITOR_SWITCHER();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getTTNET_MONITOR_PATH_LIST();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new com.bytedance.android.ec.common.impl.sku.utils.ActivityCountDownTimer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getECOM_PDP_PACK_DETAIL_IMG_CONSTRAINTS();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_PDP_ENABLE_AD_LOG();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getECOM_PDP_SLICE_EVENT_FIX_SETTING();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getIS_EC_PERF_OPT_ANCHOR_BLUR_CLOSE();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_NON_BARRIER_OPT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.getAB_OPTIMIZE_ANCHOR_V4_FIRST_FRAME();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJJIIZI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getTRY_FIX_ANCHOR_V4_DIFF_ERROR();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getEC_FIX_COLLAPSE_SWITCH();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIIZILJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getTRY_SKIP_FIRST_CACHE_FRAME();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getLAW_WINDOW_SHOW_DELAY();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExperiments.LJIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getECOM_SHARE_BTN_ANIM_LIMIT();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECSettingKeys.getPDP_OPT_REPLAY_VIDEO();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BusinessSample.LJJIII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ImageUrlTransformRulesConfigCenter.LIZ.getClass();
        ImageUrlTransformRulesConfigCenter.LIZLLL.getValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(ECSettingKeys.getIESEC_ADDRESS_SDK_OPT_REQUEST());
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECLiveHybridUtil.enqueueEvent("closeHalfSku", new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UIUtils$uiHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return ((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostAppInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg", "因为历史版本兼容性问题，不支持整数数字带「.0」");
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new SlcExprContext(new SlcExprCacheManager(1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECSettingKeys.INSTANCE.getECOM_ENABLE_REPLAY_SUBTITLE());
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new YataNetworkAbility("https://ec.ecombdapi.com/", new InterfaceC356540Drd() { // from class: X.0DrE
            @Override // X.InterfaceC356540Drd
            public final void LIZ(SsResponse rawResponse, String apiPath) {
                Intrinsics.checkNotNullParameter(apiPath, "apiPath");
                Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            }
        }, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C1886380z4z("ec_comment", "ec_comment_default");
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C320900CbF(C0CSQ.LIZ, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        boolean z = C331160Crn.LIZ;
        return Boolean.valueOf(C331160Crn.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return CollectionsKt__CollectionsJVMKt.listOf(new ECOpenSkuMethod());
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Float.valueOf(ECSettingKeys.getPRODUCT_DETAIL_PRELOAD_THRESHOLD_V2());
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(Process.myPid());
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C331610CsW.LIZ.getClass();
        return C331610CsW.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        boolean z = C335630Cz0.LIZ;
        if (C335630Cz0.LIZ) {
            return C0DOI.LIZJ("detail_chunk_monitor");
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(C326420Ck9.LIZ(109.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(C326420Ck9.LIZ(34.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Paint paint = new Paint();
        paint.setColor(-657671);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECSettingKeys.getECOM_BUYNOW_ORDER_PARAMS_OPT());
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new YataNetworkAbility("https://ecom.snssdk.com/", ECExperiments.LJIILL(), 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(AccessibilityUtil.INSTANCE.isAccessibilityEnabled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (SearchWordApi) ECNetworkService.INSTANCE.create("https://search.amemv.com", SearchWordApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new C1886380z4z("ec_goods_feed", "ec_goods_feed_default");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return CollectionsKt__CollectionsJVMKt.listOf(new ECOpenSkuMethod());
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.getIHybridHostALogService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        WeakReference<CartSliceCustomWidgetAdapterComponent> weakReference = CartTemplateMgr.adapterComponent;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECSettingKeys.getCART_ENTER_FREQUENCY_OPT());
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(ECSettingKeys.INSTANCE.getCART_ENTER_PERF_OPT_V1().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECSettingKeys.INSTANCE.getCART_ENTER_PERF_OPT_V1().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(ECSettingKeys.INSTANCE.getCART_ENTER_PERF_OPT_V1().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(ECSettingKeys.INSTANCE.getCART_ENTER_PERF_OPT_V1().LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new YataNetworkAbility("https://ec.ecombdapi.com/", ECExperiments.LJIILL(), 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.getIHybridHostALogService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        WeakReference<OrderListFragment> weakReference = OrderCommonTemplateManager.LIZIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (SlcGeckoChannelPreloadInfo) OrderCommonTemplateManager.LIZLLL.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new YataNetworkAbility("https://ecom.snssdk.com/", ECExperiments.LJIILL(), 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECExceptionMonitor.ensureNotReachHere("SkuPanel start failed");
        SkuCommonLog.LIZJ("SkuSchemaHandler", "SkuPanel start failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        SlcDisplayMetrics.Companion.getClass();
        return SlcDisplayMetrics.Companion.LIZ(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0D4E
            public CallbackRunnable _d_p;

            @Override // com.bytedance.android.ec.opt.asynctask.Task
            public final IReady policy() {
                return Policy.Companion.get().background();
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str = "{}";
                try {
                    String str2 = (String) ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getLiveSettingsValue("iesec_slice_pdp_switch", "{}");
                    if (str2 != null) {
                        str = str2;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.PdpSliceRegister$pdpSliceSettingProvider$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
                PdpSliceRegister pdpSliceRegister = PdpSliceRegister.LIZ;
                PdpSliceRegister.LIZJ = StringExtensionsKt.toJSONObject(str);
            }
        });
        return PdpSliceRegister.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        PdpSliceRegister.LIZ.getClass();
        return (SlcGeckoChannelPreloadInfo) PdpSliceRegister.LJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(ECSettingKeys.getPDP_LARGE_FONT_MODE());
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(ECSettingKeys.getEC_FIX_PRICE_VIEW_SWITCH());
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        SlcCodeWarmUp slcCodeWarmUp = SlcCodeWarmUp.INSTANCE;
        slcCodeWarmUp.loadYogaLib();
        slcCodeWarmUp.jitMethods();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
        return ECFontHelper.LIZIZ("DouyinNumberABC", 600, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(ECSettingKeys.getPDP_LARGE_FONT_MODE());
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C0DR9 c0dr9 = new C0DR9();
        c0dr9.LJ = "anchor_v5";
        c0dr9.LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Lazy lazy = ABUtils.LIZ;
        return (List) ABUtils.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new MutableLiveData(Integer.valueOf(ScreenUtil.INSTANCE.getScreenWidth()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_group_proxy_activity_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = Looper.class.getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.BasePdpMessageOptWorker$Companion$field_Looper_mLogging$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = MessageQueue.class.getDeclaredField("mMessages");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.BasePdpMessageOptWorker$Companion$field_MessageQueue_mMessage$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = Message.class.getDeclaredField("next");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.BasePdpMessageOptWorker$Companion$field_Message_next$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = CountingMemoryCache.class.getDeclaredField("mMemoryCacheParams");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.PdpImageOpt$memoryCacheParamsField$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = AbstractDraweeController.class.getDeclaredField("mUiThreadImmediateExecutor");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.PdpMessageOptImageHelper$Companion$fieldUIExecutor$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ECLogService.INSTANCE.tag("BuyNowPrefetchPitayaJudger").d("onMessage pitaya_analyze_interest_on_good.is_ready");
        BuyNowPrefetchPitayaJudger.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        HashMap<String, ActionRateListener> map = ECProcessMonitor.LIZJ;
        ECProcessMonitor.LIZ.getClass();
        map.remove(ECProcessMonitor.LJFF("ec_sku", "enter_page"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = AbstractDraweeController.class.getDeclaredField("mUiThreadImmediateExecutor");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.OptCardUtil$fieldUIExecutor$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new ChainExprHelper$createExprAbilityInternal$1(new SlcExprContext(new SlcExprCacheManager(1000)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        HashMap map = new HashMap();
        map.putAll(SliceRender.INSTANCE.getGlobalProps$slice_render_release());
        map.put("etag_sdk_tech", "SLICE_Android");
        map.put("etag_sdk_version", 1);
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (ArrayList) EComABUtils.getLiveSettingValue("ec_live_promotion_list_block_explain_bar_by_instant_type", CollectionsKt__CollectionsKt.arrayListOf(ProfileManager.VERSION));
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (ArrayList) EComABUtils.getLiveSettingValue("ecom_live_pop_card_slice_template", CollectionsKt__CollectionsKt.arrayListOf("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_live_slice/goods_card/main.json"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        EventBusWrapper.post(new C0DCE());
        EventBusWrapper.post(new C340250DFk("slide"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        if (!BuyNowPerformanceOpt.LJ() && !BuyNowPerformanceOpt.LIZLLL()) {
            return null;
        }
        return new C0D0G(BuyNowPerformanceOpt.LJ(), 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        EventBusWrapper.post(new C0DCE());
        EventBusWrapper.post(new C340250DFk("slide"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        AnchorV4DataManager.LIZ.getClass();
        return new SlcExprContext((SlcExprCacheManager) AnchorV4DataManager.LJI.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Disposable disposable = JisooManager.LIZ;
        C336530D1c c336530D1cLIZ = C336520D1b.LIZ();
        JisooManager.LIZLLL = c336530D1cLIZ;
        if (c336530D1cLIZ.LIZIZ()) {
            JisooManager.LIZJ();
        } else {
            JisooManager.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        try {
            Field declaredField = PackResponseDTO.class.getDeclaredField("parsedDTO");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.h.JisooResponse$Companion$parsedDTOField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        try {
            return ECSettingKeys.getIESEC_PDP_LIVE_SWITCH_SHOW_STRATEGY();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.productlist.ProductListFrequencyController$abValue$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        boolean z = false;
        try {
            if (BusinessSample.LIZIZ()) {
                z = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vm.AnchorV4VM$skuRefreshAB$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (C332290Ctc) GsonProtectorUtils.fromJson(new Gson(), ECSettingKeys.getIESEC_GOODSDETAIL_HYBRID_SETTING(), C332290Ctc.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("data_type", C334600CxL.LIZ("commerce_data"));
        concurrentHashMap.put("EVENT_ORIGIN_FEATURE", C334600CxL.LIZ("TEMAI"));
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        BuyNowApi.LIZ.getClass();
        return new YataNetworkAbility(C350710DiE.LIZIZ, new InterfaceC356540Drd() { // from class: X.0DlO
            @Override // X.InterfaceC356540Drd
            public final void LIZ(SsResponse rawResponse, String apiPath) {
                Intrinsics.checkNotNullParameter(apiPath, "apiPath");
                Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
                C350340Dhd.LIZ(System.currentTimeMillis(), rawResponse, apiPath);
            }
        }, ECSettingKeys.getECOM_BUYNOW_EDIT_USE_TYPED_OUTPUT());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 5;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("collect_gyl_preload_threshold", num)) != 0) {
            num = value;
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_inner_info_view_fix_disable", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        EventBusWrapper.post(new C0DCE());
        EventBusWrapper.post(new C340250DFk("slide"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 3;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_saas_cache_time", num)) != 0) {
            num = value;
        }
        return num;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = AbstractDraweeController.class.getDeclaredField("mUiThreadImmediateExecutor");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.con.CreateSliceRenderInfo$fieldUIExecutor$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        float fFloatValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("system_font_scale: ");
        Float currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale();
        if (currentFontScale != null) {
            fFloatValue = currentFontScale.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        sb.append(fFloatValue);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("缓存已经返回，进行渲染，命中缓存直出实验： ");
        sb.append(BusinessSample.LJIILL());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("是否命中缓存直出实验： ");
        sb.append(BusinessSample.LJIILL());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderWithCache，命中缓存直出实验 ");
        sb.append(BusinessSample.LJIILL());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRequestUseCase", get$arr$(637));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        float fFloatValue;
        Float currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale();
        if (currentFontScale != null) {
            fFloatValue = currentFontScale.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        return Float.valueOf(fFloatValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        HangoutAndLearningMarkConfigData hangoutAndLearningMarkConfigData = HangoutAndLearningMarkConfig.LIZ;
        HangoutAndLearningMarkConfigData hangoutAndLearningMarkConfigData2 = (HangoutAndLearningMarkConfigData) settingsManager.getValueSafely("knowledge_mark_config", HangoutAndLearningMarkConfigData.class, hangoutAndLearningMarkConfigData);
        if (hangoutAndLearningMarkConfigData2 != null) {
            return hangoutAndLearningMarkConfigData2;
        }
        return hangoutAndLearningMarkConfigData;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Din] */
    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C351030Dik c351030Dik = new C351030Dik();
        SyncLog syncLog = SyncLog.LIZ;
        c351030Dik.LIZIZ = "REPO_SYNC";
        if (c351030Dik.LIZ == null) {
            c351030Dik.LIZ = new InterfaceC351070Dio() { // from class: X.0Din
                @Override // X.InterfaceC351070Dio
                public final void LIZ(int i, String str) {
                    str.getClass();
                }
            };
        }
        return new C351050Dim(c351030Dik);
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return Integer.valueOf(View.MeasureSpec.makeMeasureSpec(ScreenUtil.INSTANCE.getScreenWidth() - C047S.LIZ(40), 1073741824));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 5;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("collect_gyl_preload_threshold", num)) != 0) {
            num = value;
        }
        return num;
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("EVENT_ORIGIN_FEATURE", C337880D6h.LIZ("TEMAI"));
        concurrentHashMap.put("is_native_mall", 1);
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (C319180CWj) SettingsManager.getInstance().getValueSafely("popview_closable_ability_config", C319180CWj.class, PopViewClosableAbilityConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ABManager aBManager = ABManager.getInstance();
        C0CX4 c0cx4 = FeedBottomBarReverseConfig.LIZ;
        C0CX4 c0cx42 = (C0CX4) aBManager.getValueSafely(true, "feed_bottom_bar_reverse_config", 31744, C0CX4.class, c0cx4);
        if (c0cx42 != null) {
            return c0cx42;
        }
        return c0cx4;
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return (List) C489701oi.LIZIZ("recommend_page", List.class, "nita_block_tag_list", CollectionsKt__CollectionsKt.emptyList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ABManager aBManager = ABManager.getInstance();
        C319850CYy c319850CYy = FeedAnchorRevertExperimentV2.LIZ;
        C319850CYy c319850CYy2 = (C319850CYy) aBManager.getValueSafely(true, "feed_revert_anchor_v2", 31744, C319850CYy.class, c319850CYy);
        if (c319850CYy2 != null) {
            return c319850CYy2;
        }
        return c319850CYy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        return new TransmitThreadPoolExecutor(iAvailableProcessors + 1, (iAvailableProcessors * 2) + 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ABManager aBManager = ABManager.getInstance();
        C319920CZf c319920CZf = HomePageAppEventTrackerConfig.LIZ;
        C319920CZf c319920CZf2 = (C319920CZf) aBManager.getValueSafely(true, "hp_track_queue_config", 31744, C319920CZf.class, c319920CZf);
        if (c319920CZf2 != null) {
            return c319920CZf2;
        }
        return c319920CZf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.enableComplexMapKeySerialization();
        gsonBuilder.registerTypeAdapter(Integer.TYPE, new CameraGson.BooleanAsIntTypeAdapter());
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ABManager aBManager = ABManager.getInstance();
        FileDeleteInterceptorReportCustomCrash.Config config = FileDeleteInterceptorReportCustomCrash.LIZ;
        FileDeleteInterceptorReportCustomCrash.Config config2 = (FileDeleteInterceptorReportCustomCrash.Config) aBManager.getValueSafely(true, "file_delete_interceptor_report_custom_crash", 31744, FileDeleteInterceptorReportCustomCrash.Config.class, config);
        if (config2 == null) {
            FileDeleteInterceptorReportCustomCrash.Config config3 = FileDeleteInterceptorReportCustomCrash.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchHubbleVideoDetailSearchIconBlacklist.Config config = SearchHubbleVideoDetailSearchIconBlacklist.LIZ;
        SearchHubbleVideoDetailSearchIconBlacklist.Config config2 = (SearchHubbleVideoDetailSearchIconBlacklist.Config) settingsManager.getValueSafely("search_hubble_video_detail_search_icon_config", SearchHubbleVideoDetailSearchIconBlacklist.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0CX9 c0cx9 = DetailPageFromCommoditySettings.LIZIZ;
        C0CX9 c0cx92 = (C0CX9) settingsManager.getValueSafely("detail_page_source_from_commodity_center", C0CX9.class, c0cx9);
        if (c0cx92 != null) {
            c0cx9 = c0cx92;
        }
        return c0cx9.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.enableComplexMapKeySerialization();
        gsonBuilder.registerTypeAdapter(Integer.TYPE, new BooleanAsIntTypeAdapter());
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws NoSuchMethodException, SecurityException {
        try {
            Method method = CountingMemoryCache.class.getMethod("clearByPercentage", Double.class);
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.PdpImageOpt$clearByPercentageMethod$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C337150D3m c337150D3m = C337140D3l.LIZ;
        try {
            C337140D3l.LJIIIIZZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"snapboost_pdp.txt", "snapboost_slice_sdk.txt"}));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.PdpPerfOpt$preloadClasses$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_config_load_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_enable_load_gecko_in_thread", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_api_prefetch_reuse_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_image_behaviors_monitor_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        C330070Cq2.LIZ.getClass();
        renamedArrayMap.put("data_type", C330070Cq2.LIZ("commerce_data"));
        renamedArrayMap.put("EVENT_ORIGIN_FEATURE", C330070Cq2.LIZ("TEMAI"));
        return renamedArrayMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        C330070Cq2.LIZ.getClass();
        renamedArrayMap.put("data_type", C330070Cq2.LIZ("commerce_data"));
        renamedArrayMap.put("EVENT_ORIGIN_FEATURE", C330070Cq2.LIZ("TEMAI"));
        return renamedArrayMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        boolean z;
        JSONObject jSONObjectProvideSliceSwitch;
        SliceRender sliceRender = SliceRender.INSTANCE;
        sliceRender.getClass();
        boolean z2 = true;
        if (SliceRender.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        SlcDebug.LIZ(z, null, null);
        ISliceRenderConfig config = sliceRender.getConfig();
        if (config == null || (jSONObjectProvideSliceSwitch = config.provideSliceSwitch()) == null || !jSONObjectProvideSliceSwitch.optBoolean("enable_custom_a11y_process", false)) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Bundle bundle = new Bundle();
        bundle.putFloat("aspect_ratio", 0.5f);
        bundle.putFloat("edge_size", 0.2f);
        bundle.putFloat("strength", 1.0f);
        bundle.putFloat("scale", 1.0f);
        bundle.putInt("repeat_type", 2);
        return bundle;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws JSONException {
        IECSPService iECSPService = ECBaseHostService.INSTANCE.getIECSPService();
        JSONObject jSONObject = new JSONObject();
        Long l = HeadVideoAutoPlayController.LIZJ;
        if (l != null) {
            jSONObject.put("stop_flag", l.longValue());
        }
        jSONObject.put("records", new JSONArray((Collection) HeadVideoAutoPlayController.LIZLLL));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        iECSPService.putString("ec_pd_head_video_pause_event", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("collect_gyl_straight_out", num)) != 0) {
            num = value;
        }
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("collect_gyl_image_preload", num)) != 0) {
            num = value;
        }
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_gyl_force_straight_out", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ecom_profile_perf_opt_prefetch_image", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("iesec_mall_fall_back_schema_intercept", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_video_card_enter_detail_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        List<Integer> listLJI = ECSettingKeys.getEC_CART_CONFIG().LJI();
        if (listLJI == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{12, 12, 0, 12});
        }
        return listLJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        List<Integer> listLJII = ECSettingKeys.getEC_CART_CONFIG().LJII();
        if (listLJII == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 12, 12, 12});
        }
        return listLJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        List<Integer> listLJIIIIZZ = ECSettingKeys.getEC_CART_CONFIG().LJIIIIZZ();
        if (listLJIIIIZZ == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{12, 12, 12, 12});
        }
        return listLJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        float f;
        if (CartSettingUtils.LIZIZ() && C337620D5h.LJ(ECAppInfoService.INSTANCE.getCurrentFontScale()) > 1.15f) {
            f = 0.88f;
        } else {
            f = 1.0f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("新网络模块： 是否走Chunk？ BusinessSample.IESEC_ORDER_LIST_STREAM_REQUEST=");
        sb.append(BusinessSample.LJIILLIIL());
        sb.append(" BusinessSample.IESEC_ORDER_LIST_STREAM_V2=");
        sb.append(BusinessSample.LJIIZILJ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object value;
        IECABHostService iECHostABService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostABService();
        if (iECHostABService != null) {
            value = iECHostABService.getValue("iesec_sku_buy_opt_height_percent_config");
        } else {
            value = null;
        }
        if (!(value instanceof JSONObject)) {
            return null;
        }
        return (JSONObject) value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IECBuyNowService buyNowService;
        IChainMonitor currentChainMonitor;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null && (currentChainMonitor = buyNowService.getCurrentChainMonitor()) != null) {
            IChainMonitor.DefaultImpls.addPoint$default(currentChainMonitor, ChainPoint.CREATE_SCHEMA_END, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Lazy<ThreadPoolExecutor> lazy = SerialExecutor.c;
        return new TransmitThreadPoolExecutor((Runtime.getRuntime().availableProcessors() * 2) + 1, (Runtime.getRuntime().availableProcessors() * 2) + 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        Class cls = Boolean.TYPE;
        GsonTypeAdapter$booleanAsIntAdapter$1 gsonTypeAdapter$booleanAsIntAdapter$1 = GsonTypeAdapter.LIZ;
        gsonBuilder.registerTypeAdapter(cls, gsonTypeAdapter$booleanAsIntAdapter$1);
        gsonBuilder.registerTypeAdapter(cls, gsonTypeAdapter$booleanAsIntAdapter$1);
        Class cls2 = Integer.TYPE;
        GsonTypeAdapter$intAsBooleanAdapter$1 gsonTypeAdapter$intAsBooleanAdapter$1 = GsonTypeAdapter.LIZIZ;
        gsonBuilder.registerTypeAdapter(cls2, gsonTypeAdapter$intAsBooleanAdapter$1);
        gsonBuilder.registerTypeAdapter(cls2, gsonTypeAdapter$intAsBooleanAdapter$1);
        gsonBuilder.setLenient();
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object objCreateFailure;
        C2FallChunkImgOpt c2FallChunkImgOpt = C2FallChunkImgOpt.LIZ;
        try {
            objCreateFailure = (C319830CYw) ABManager.getInstance().getValueSafely(true, "fall_chunk_image_opt", 31744, C319830CYw.class, C2FallChunkImgOpt.LIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.com.c2_image.ab.C2FallChunkImgOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C319830CYw c319830CYw = (C319830CYw) objCreateFailure;
        if (c319830CYw == null) {
            return C2FallChunkImgOpt.LIZIZ;
        }
        return c319830CYw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object obj = 50;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_guide_bitmap_cache_size", Integer.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.ABUtils$COMMERCE_LLM_SHOPPING_GUIDE_BITMAP_CACHE_SIZE$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (Integer) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object objMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(19);
        try {
            Object obj = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_guide_waiting_card_type_list", List.class, objMutableListOf, Setting.INSTANCE.isSticky());
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            objMutableListOf = obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.ABUtils$COMMERCE_LLM_SHOPPING_GUIDE_WAITING_CARD_TYPE_LIST$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (List) objMutableListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("collect_gyl_straight_out", num)) != 0) {
            num = value;
        }
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("collect_gyl_image_preload", num)) != 0) {
            num = value;
        }
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        try {
            Object valueSafely = SettingsManager.getInstance().getValueSafely("im_support_interactive_emoji_type_config", C319700CYj.class, ImInteractiveShowEmojiTypeSetting.LIZ);
            if (valueSafely instanceof C319700CYj) {
                return (C319700CYj) valueSafely;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.ex.ImInteractiveShowEmojiTypeSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C319700CYj c319700CYj = ImInteractiveShowEmojiTypeSetting.LIZ;
            return ImInteractiveShowEmojiTypeSetting.LIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$742(kotlin.jvm.internal.AFLambdaS303S0000000_7 r2) {
        /*
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedNitaExp.LIZIZ
            java.lang.Object r0 = r2.getValue()
            X.0CZn r0 = (X.C320000CZn) r0
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L32
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L32
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r2.getValue()
            X.0CZn r0 = (X.C320000CZn) r0
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L32
            int r0 = r0.intValue()
            if (r0 != r1) goto L32
        L2d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L32:
            r1 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS303S0000000_7.invoke$742(kotlin.jvm.internal.AFLambdaS303S0000000_7):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object objCreateFailure;
        C320000CZn c320000CZn = DPPC2FeedNitaExp.LIZ;
        try {
            objCreateFailure = (C320000CZn) ABManager.getInstance().getValueSafely(true, "dpp_c2_feed_nita_v2_exp", 31744, C320000CZn.class, DPPC2FeedNitaExp.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.det4.q.double_column.exp1.DPPC2FeedNitaExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C320000CZn c320000CZn2 = (C320000CZn) objCreateFailure;
        if (c320000CZn2 == null) {
            return DPPC2FeedNitaExp.LIZ;
        }
        return c320000CZn2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object objCreateFailure;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            objCreateFailure = ImMessageSupportFilterAppIdSettings.LIZ;
            C319890CZc c319890CZc = (C319890CZc) settingsManager.getValueSafely("im_message_support_filter_appid_settings", C319890CZc.class, objCreateFailure);
            if (c319890CZc != null) {
                objCreateFailure = c319890CZc;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ies.cli.set1.ImMessageSupportFilterAppIdSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C319890CZc c319890CZc2 = (C319890CZc) objCreateFailure;
        if (c319890CZc2 == null) {
            return ImMessageSupportFilterAppIdSettings.LIZ;
        }
        return c319890CZc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ConfigData configData = ImOnlineStatusPanelConfigSetting.LIZ;
            ConfigData configData2 = (ConfigData) settingsManager.getValueSafely("im_online_status_panel_item_setting_order", ConfigData.class, configData);
            if (configData2 == null) {
                ConfigData configData3 = ImOnlineStatusPanelConfigSetting.LIZ;
                return configData;
            }
            return configData2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.ex.ImOnlineStatusPanelConfigSetting$VALUE$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ConfigData configData4 = ImOnlineStatusPanelConfigSetting.LIZ;
            return ImOnlineStatusPanelConfigSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        C319800CYt c319800CYt;
        try {
            c319800CYt = (C319800CYt) ABManager.getInstance().getValueSafely(true, "im_move_notice_exit_config", 31744, C319800CYt.class, GeneralNoticeMigrationConfigExitExperiment.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.ab.GeneralNoticeMigrationConfigExitExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            c319800CYt = GeneralNoticeMigrationConfigExitExperiment.LIZ;
        }
        if (c319800CYt == null) {
            return GeneralNoticeMigrationConfigExitExperiment.LIZ;
        }
        return c319800CYt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_float_live_monitor_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_float_live_monitor_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_float_live_monitor_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.ada.im.ada2.VideoFloatWindowAdapter$monitorEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Boolean) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("buy_now_loading_hide", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("buy_now_loading_hide", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("buy_now_loading_hide", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$BUY_NOW_LOADING_HIDE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Boolean) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("buy_now_starter_holder_memory_leak", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("buy_now_starter_holder_memory_leak", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("buy_now_starter_holder_memory_leak", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$BUY_NOW_STARTER_HOLDER_MEMORY_LEAK$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Boolean) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("buy_now_use_new_style", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("buy_now_use_new_style", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("buy_now_use_new_style", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$BUY_NOW_USE_NEW_STYLE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Boolean) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_image_slc_loader_alternate_domain_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_image_slc_loader_alternate_domain_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_slc_loader_alternate_domain_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageExperiments$ecImageSlcLoaderAlternateDomainEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Boolean) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_image_enable_default_rotation_options", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_image_enable_default_rotation_options", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_enable_default_rotation_options", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$enableDefaultRotationOptions$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Boolean) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = 3;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_image_fetch_to_disk_strategy", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_image_fetch_to_disk_strategy", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_fetch_to_disk_strategy", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$fetchToDiskStrategy$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Integer) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_image_enable_modify_to_https", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_image_enable_modify_to_https", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_enable_modify_to_https", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$modifyHttpToHttps$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Boolean) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        String str;
        String str2;
        int iIntValue;
        Number number;
        Lazy lazy = SkuPerformanceOpt.LIZ;
        List<Map<String, Object>> ec_sku_slice_template = ECSettingKeys.getEC_SKU_SLICE_TEMPLATE();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ec_sku_slice_template, 10));
        Iterator<T> it = ec_sku_slice_template.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get("name");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Object obj2 = map.get("url");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            Object obj3 = map.get("num");
            if ((obj3 instanceof Number) && (number = (Number) obj3) != null) {
                iIntValue = number.intValue();
            } else {
                iIntValue = 0;
            }
            arrayList.add(new SlcTemplatePreloadInfo(str, str2, iIntValue));
        }
        return new SlcGeckoChannelPreloadInfo(arrayList, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        String str;
        boolean z = ECTagTemplatePreload.LIZ;
        List<Map<String, Object>> ectag_preload_template = ECSettingKeys.getECTAG_PRELOAD_TEMPLATE();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ectag_preload_template, 10));
        Iterator<T> it = ectag_preload_template.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get("name");
            String str2 = null;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Object obj2 = map.get("url");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            }
            arrayList.add(new SlcTemplatePreloadInfo(str, str2, 0));
        }
        return new SlcGeckoChannelPreloadInfo(arrayList, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Gson gson = ECPerfSettings.LIZ;
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_perf_session_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_perf_session_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_perf_session_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.set1.ECPerfSettings$enableSession$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Boolean) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_slice_ectag_template", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_slice_ectag_template", obj, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_slice_ectag_template", String.class, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_card_template/ectag/main.json", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.op.ab.set3", "get11ecttem2url1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new SlcEnvInfo((String) shopSetting);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Map<String, Object> mapProvideExtraGlobalProps;
        String appId;
        Integer numValueOf;
        String str;
        HashMap map = new HashMap();
        SliceRender sliceRender = SliceRender.INSTANCE;
        ISliceRenderConfig config = sliceRender.getConfig();
        String appVersionName = null;
        if (config != null) {
            mapProvideExtraGlobalProps = config.provideExtraGlobalProps();
        } else {
            mapProvideExtraGlobalProps = null;
        }
        if (mapProvideExtraGlobalProps != null && !mapProvideExtraGlobalProps.isEmpty()) {
            map.putAll(mapProvideExtraGlobalProps);
        }
        map.put("slice_version", "2.24");
        ISliceRenderConfig config2 = sliceRender.getConfig();
        if (config2 != null) {
            appId = config2.getAppId();
        } else {
            appId = null;
        }
        map.put(Constants.APP_ID, appId);
        map.put("page_technology", "Android");
        ISliceRenderConfig config3 = sliceRender.getConfig();
        if (config3 != null) {
            numValueOf = Integer.valueOf(config3.getAppVersionNumber());
        } else {
            numValueOf = null;
        }
        map.put("app_version_number", numValueOf);
        map.put("os", "Android");
        ISliceRenderConfig config4 = sliceRender.getConfig();
        if (config4 != null) {
            appVersionName = config4.getAppVersionName();
        }
        map.put(Constants.EXTRA_KEY_APP_VERSION, appVersionName);
        ISliceRenderConfig config5 = sliceRender.getConfig();
        if (config5 != null && config5.isNightMode()) {
            str = "dark";
        } else {
            str = "light";
        }
        map.put("app_theme", str);
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = 3;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_detail_gul_prefetch_gap_size", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_detail_gul_prefetch_gap_size", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_detail_gul_prefetch_gap_size", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.com7.ConfigPageAdapterComponent$gulPrefetchGapSize$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (Integer) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        HashMap map = new HashMap();
        map.put("capacity", 10);
        map.put("valid_period", 259200000L);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_detail_gul_api_cache_config", HashMap.class, map, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_detail_gul_api_cache_config", obj, map);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_detail_gul_api_cache_config", HashMap.class, map, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.log.GULShowManager$Companion$apiCacheConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            shopSetting = map;
        }
        return (HashMap) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        HashMap map = new HashMap();
        map.putAll(ECMallFeedService.LIZJ().optServiceForFirstScreen().defaultImagePreloadConfig());
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_detail_gul_image_prefetch_config", HashMap.class, map, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_detail_gul_image_prefetch_config", obj, map);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_detail_gul_image_prefetch_config", HashMap.class, map, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.log.GULShowManager$Companion$imagePrefetchConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            shopSetting = map;
        }
        return (HashMap) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        String str;
        String str2;
        int iIntValue;
        Number number;
        C357350Dsw c357350Dsw = CollectYataTemplateManager.LIZ;
        List<Map<String, Object>> ec_collect_slice_template = ECSettingKeys.getEC_COLLECT_SLICE_TEMPLATE();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ec_collect_slice_template, 10));
        Iterator<T> it = ec_collect_slice_template.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get("name");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Object obj2 = map.get("url");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            Object obj3 = map.get("num");
            if ((obj3 instanceof Number) && (number = (Number) obj3) != null) {
                iIntValue = number.intValue();
            } else {
                iIntValue = 0;
            }
            arrayList.add(new SlcTemplatePreloadInfo(str, str2, iIntValue));
        }
        return new SlcGeckoChannelPreloadInfo(arrayList, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object value;
        Object value2;
        CommentSlicePreloadInfo commentSlicePreloadInfo = C0E4E.LIZ;
        Object hostSettings = C0E4E.LIZ;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_comment_slice_preload_info_v3", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_comment_slice_preload_info_v3", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_comment_slice_preload_info_v3", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        List<SlcTemplatePreloadInfo> preloadTmpList = ((CommentSlicePreloadInfo) hostSettings).getPreloadTmpList();
        if (preloadTmpList == null) {
            preloadTmpList = C0E4E.LIZIZ;
        }
        return new SlcGeckoChannelPreloadInfo(preloadTmpList, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting = 5;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("resource_card_action_time_max_store_count", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("resource_card_action_time_max_store_count", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("resource_card_action_time_max_store_count", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.inf25", "get2res43fre10tim16max1str36cou3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Integer.valueOf(((Number) shopSetting).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ECBaseBridgeMethod[]{new ECGalleryMethod(), new ShowTaskBannerMethod(), new C0D7D(), new C0DTD(), new C0DTJ(), new C338250D7s(), new C338140D7h(), new ECSaveQRCodeMethod(), new C0D7F(), new C0DT9(), new C343460DRt()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ECBaseBridgeMethod[]{new ECGalleryMethod(), new ShowTaskBannerMethod(), new C20589015af(), new C0D7D(), new C0D7F(), new ECOpenVideoEditorMethod(), new C0DTJ(), new C338250D7s(), new C338140D7h(), new ECSaveQRCodeMethod(), new C0DT9(), new C343460DRt()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return new SlcGeckoChannelPreloadInfo(CollectionsKt__CollectionsKt.listOf((Object[]) new SlcTemplatePreloadInfo[]{new SlcTemplatePreloadInfo("cart_header_card", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_cart_card_template/cart_header_card/main.json", 1), new SlcTemplatePreloadInfo("submit", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_cart_card_template/submit/main.json", 1), new SlcTemplatePreloadInfo("pop_cart_entrance", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_cart_card_template/pop_cart_entrance/main.json", 1), new SlcTemplatePreloadInfo("shop_header", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_cart_card_template/shop_header/main.json", 5), new SlcTemplatePreloadInfo("product_card", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_cart_card_template/product_card/main.json", 7), new SlcTemplatePreloadInfo("shop_activity_card", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_cart_card_template/shop_activity_card/main.json", 1)}), null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object value;
        Object value2;
        ECExperiments.LIZ.getClass();
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("cart_large_text_mode_adapt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("cart_large_text_mode_adapt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("cart_large_text_mode_adapt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return Boolean.valueOf(((Boolean) hostSettings).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        String str;
        String str2;
        int iIntValue;
        Number number;
        List<Map<String, Object>> ec_order_slice_template = ECSettingKeys.getEC_ORDER_SLICE_TEMPLATE();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ec_order_slice_template, 10));
        Iterator<T> it = ec_order_slice_template.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get("name");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Object obj2 = map.get("url");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            Object obj3 = map.get("num");
            if ((obj3 instanceof Number) && (number = (Number) obj3) != null) {
                iIntValue = number.intValue();
            } else {
                iIntValue = 0;
            }
            arrayList.add(new SlcTemplatePreloadInfo(str, str2, iIntValue));
        }
        return new SlcGeckoChannelPreloadInfo(arrayList, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ECBaseBridgeMethod[]{new ECOpenSkuMethod(), new ECBaseBridgeMethod() { // from class: X.0D7c
            public final String a = "ecEnterPage";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                List<Fragment> fragments;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("page_id", "");
                boolean zOptBoolean = params.optBoolean("can_show_pendant", false);
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("pendant_edge_insets");
                Context context = getContext();
                if (context != null) {
                    ActivityResultCaller activityResultCaller = null;
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null) {
                        for (ActivityResultCaller activityResultCaller2 : fragments) {
                            if (activityResultCaller2 instanceof DialogFragment) {
                                activityResultCaller = activityResultCaller2;
                            }
                        }
                    }
                    IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                    if (iECUserTrackerService != null) {
                        Intrinsics.checkNotNull(strOptString);
                        iECUserTrackerService.enterPage(new UserTrackerContext(context, strOptString, zOptBoolean, (DialogFragment) activityResultCaller, jSONObjectOptJSONObject));
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                iReturn.onFailed(0, "get context fail");
            }
        }, new ECBaseBridgeMethod() { // from class: X.0D7d
            public final String a = "ecLeavePage";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                List<Fragment> fragments;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("page_id", "");
                boolean zOptBoolean = params.optBoolean("can_show_pendant", false);
                Context context = getContext();
                if (context != null) {
                    ActivityResultCaller activityResultCaller = null;
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null) {
                        for (ActivityResultCaller activityResultCaller2 : fragments) {
                            if (activityResultCaller2 instanceof DialogFragment) {
                                activityResultCaller = activityResultCaller2;
                            }
                        }
                    }
                    IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                    if (iECUserTrackerService != null) {
                        Intrinsics.checkNotNull(strOptString);
                        iECUserTrackerService.leavePage(new UserTrackerContext(context, strOptString, zOptBoolean, (DialogFragment) activityResultCaller, null));
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                iReturn.onFailed(0, "get context fail");
            }
        }, new ECBaseBridgeMethod() { // from class: X.0D7K
            public final String a = "ecPostAction";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                IECUserTrackerMarketingService marketingService;
                IECUserTrackerMarketingService marketingService2;
                IECUserTrackerMarketingService marketingService3;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("action", "");
                int iOptInt = params.optInt("type", 0);
                String strOptString2 = params.optString("page_id", "");
                if (iOptInt != 0) {
                    if (iOptInt != 1) {
                        if (iOptInt != 2) {
                            iReturn.onFailed(0, "error type");
                            return;
                        }
                        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                        if (iECUserTrackerService != null && (marketingService3 = iECUserTrackerService.getMarketingService()) != null) {
                            Intrinsics.checkNotNull(strOptString);
                            PostActionType postActionType = PostActionType.END_DURATION;
                            Intrinsics.checkNotNull(strOptString2);
                            marketingService3.postAction(strOptString, postActionType, strOptString2);
                        }
                        iReturn.onSuccess(new JSONObject());
                        return;
                    }
                    IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                    if (iECUserTrackerService2 != null && (marketingService2 = iECUserTrackerService2.getMarketingService()) != null) {
                        Intrinsics.checkNotNull(strOptString);
                        PostActionType postActionType2 = PostActionType.START_DURATION;
                        Intrinsics.checkNotNull(strOptString2);
                        marketingService2.postAction(strOptString, postActionType2, strOptString2);
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                IECUserTrackerService iECUserTrackerService3 = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                if (iECUserTrackerService3 != null && (marketingService = iECUserTrackerService3.getMarketingService()) != null) {
                    Intrinsics.checkNotNull(strOptString);
                    PostActionType postActionType3 = PostActionType.DO;
                    Intrinsics.checkNotNull(strOptString2);
                    marketingService.postAction(strOptString, postActionType3, strOptString2);
                }
                iReturn.onSuccess(new JSONObject());
            }
        }, new RequestMarketingPinWidgetMethod(), new ECBaseBridgeMethod() { // from class: X.0D7q
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "getSearchHistory";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject searchHistoryData = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getSearchHistoryData(params);
                if (searchHistoryData != null) {
                    iReturn.onRawSuccess(searchHistoryData);
                } else {
                    iReturn.onFailed(0, "data parse failed");
                }
            }
        }, new ECBaseBridgeMethod() { // from class: X.0D7p
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "coverSearchHistory";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObjectCoverSearchHistoryData = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).coverSearchHistoryData(params);
                if (jSONObjectCoverSearchHistoryData != null) {
                    iReturn.onRawSuccess(jSONObjectCoverSearchHistoryData);
                } else {
                    iReturn.onFailed(0, "data parse failed");
                }
            }
        }, new RequestECMarketingBridgeMethod()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        String str;
        String str2;
        int iIntValue;
        Number number;
        List<Map<String, Object>> ec_sku_slice_template = ECSettingKeys.getEC_SKU_SLICE_TEMPLATE();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ec_sku_slice_template, 10));
        Iterator<T> it = ec_sku_slice_template.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get("name");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Object obj2 = map.get("url");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            Object obj3 = map.get("num");
            if ((obj3 instanceof Number) && (number = (Number) obj3) != null) {
                iIntValue = number.intValue();
            } else {
                iIntValue = 0;
            }
            arrayList.add(new SlcTemplatePreloadInfo(str, str2, iIntValue));
        }
        return new SlcGeckoChannelPreloadInfo(arrayList, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Lazy lazy = DataUtil.LIZ;
        Object objListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4});
        try {
            Object obj = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_guide_default_card_margin", List.class, objListOf, Setting.INSTANCE.isSticky());
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            objListOf = obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.dat21", "getCOMMERCE_LLM_SHOPPING_GUIDE_DEFAULT_CARD_MARGIN", "java/lang/Exception", ProfileManager.VERSION);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((List) objListOf).iterator();
        while (it.hasNext()) {
            linkedHashSet.add(Integer.valueOf(((Number) it.next()).intValue()));
        }
        return linkedHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map map = (Map) ABManager.getInstance().getValueSafely(true, "search_webview_prerender", 31744, Map.class, SearchWebViewPrerenderOpt.LIZ);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object obj = ((LinkedTreeMap) entry.getValue()).get("enable");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    linkedHashMap.put(key, new C0CZP((String) ((LinkedTreeMap) entry.getValue()).get("schema"), ((Boolean) obj).booleanValue()));
                }
                return linkedHashMap;
            }
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.we.ex.SearchWebViewPrerenderOpt$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return SearchWebViewPrerenderOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ecom_buynow_edit_use_typed_output", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ecom_buynow_edit_use_typed_output", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ecom_buynow_edit_use_typed_output", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$ECOM_BUYNOW_EDIT_USE_TYPED_OUTPUT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ecom_buynow_edit_use_typed_output");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_buynow_edit_use_typed_output", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ecom_buynow_edit_use_typed_output", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ecom_buynow_edit_use_typed_output", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingKeys$ECOM_BUYNOW_EDIT_USE_TYPED_OUTPUT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ecom_buynow_edit_use_typed_output", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingKeys$ECOM_BUYNOW_EDIT_USE_TYPED_OUTPUT$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Boolean) shopSetting2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("buynow_new_keyboard_monitor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("buynow_new_keyboard_monitor", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("buynow_new_keyboard_monitor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$ECOM_BUYNOW_NEW_KEYBOARD_MONITOR$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("buynow_new_keyboard_monitor");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("buynow_new_keyboard_monitor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("buynow_new_keyboard_monitor", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("buynow_new_keyboard_monitor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingKeys$ECOM_BUYNOW_NEW_KEYBOARD_MONITOR$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("buynow_new_keyboard_monitor", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingKeys$ECOM_BUYNOW_NEW_KEYBOARD_MONITOR$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Boolean) shopSetting2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2;
        Object obj;
        try {
            Object paramReportConfigSetting = new ParamReportConfigSetting(true, true, Float.valueOf(1.0f), null, null, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"track_client", "track_client_entrance_info", "client_native_params_event_additions"}));
            if (!C336040Czf.LIZ()) {
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj2 = ExperimentEntityUtiilKt.setting("param_report_config", ParamReportConfigSetting.class, paramReportConfigSetting, Setting.INSTANCE.isSticky());
                        if (obj2 == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = OptSettingManager.getShopSetting("param_report_config", obj2, paramReportConfigSetting);
                    } else {
                        Object obj3 = ExperimentEntityUtiilKt.setting("param_report_config", ParamReportConfigSetting.class, paramReportConfigSetting, Setting.INSTANCE.isSticky());
                        shopSetting = obj3;
                        if (obj3 == null) {
                            Intrinsics.throwNpe();
                            shopSetting = obj3;
                        }
                    }
                    paramReportConfigSetting = shopSetting;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.par1.ECParamTrackerCenter$configSettings$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                try {
                    Object obj4 = C336040Czf.LIZLLL.get("param_report_config");
                    if (obj4 == null || !(obj4 instanceof ParamReportConfigSetting)) {
                        try {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                Object obj5 = ExperimentEntityUtiilKt.setting("param_report_config", ParamReportConfigSetting.class, paramReportConfigSetting, Setting.INSTANCE.isSticky());
                                if (obj5 == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting2 = OptSettingManager.getShopSetting("param_report_config", obj5, paramReportConfigSetting);
                            } else {
                                Object obj6 = ExperimentEntityUtiilKt.setting("param_report_config", ParamReportConfigSetting.class, paramReportConfigSetting, Setting.INSTANCE.isSticky());
                                shopSetting2 = obj6;
                                if (obj6 == null) {
                                    Intrinsics.throwNpe();
                                    shopSetting2 = obj6;
                                }
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.mon.par1.ECParamTrackerCenter$configSettings$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            shopSetting2 = paramReportConfigSetting;
                        }
                        C336040Czf.LIZLLL.put("param_report_config", shopSetting2);
                        obj = shopSetting2;
                    } else {
                        obj = obj4;
                    }
                    paramReportConfigSetting = obj;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.par1.ECParamTrackerCenter$configSettings$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return (ParamReportConfigSetting) paramReportConfigSetting;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.co.mon.par1.ECParamTrackerCenter$configSettings$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return new ParamReportConfigSetting(true, true, Float.valueOf(1.0f), null, null, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"track_client", "track_client_entrance_info", "client_native_params_event_additions"}));
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("buynow_slice_on_blur", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("buynow_slice_on_blur", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("buynow_slice_on_blur", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$ECOM_BUYNOW_SLICE_ON_BLUR$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("buynow_slice_on_blur");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("buynow_slice_on_blur", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("buynow_slice_on_blur", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("buynow_slice_on_blur", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingKeys$ECOM_BUYNOW_SLICE_ON_BLUR$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("buynow_slice_on_blur", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingKeys$ECOM_BUYNOW_SLICE_ON_BLUR$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Boolean) shopSetting2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("sku_buy_scroll_conflict_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("sku_buy_scroll_conflict_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("sku_buy_scroll_conflict_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_BUY_SCROLL_CONFLICT_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("sku_buy_scroll_conflict_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("sku_buy_scroll_conflict_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("sku_buy_scroll_conflict_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("sku_buy_scroll_conflict_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_BUY_SCROLL_CONFLICT_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("sku_buy_scroll_conflict_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_BUY_SCROLL_CONFLICT_OPT$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Boolean) shopSetting2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object objCreateFailure;
        Gson gson = ECPerfSettings.LIZ;
        Object objEmptyMap = MapsKt__MapsKt.emptyMap();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_perf_session_params_extract_rule", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = OptSettingManager.getShopSetting("ec_perf_session_params_extract_rule", obj, objEmptyMap);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_perf_session_params_extract_rule", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.set1.ECPerfSettings$extractRule$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Map map = (Map) objEmptyMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : (Iterable) entry.getValue()) {
                try {
                    Gson gson2 = ECPerfSettings.LIZ;
                    objCreateFailure = (ParamsExtractRule) gson2.fromJson(gson2.toJson(obj3), ParamsExtractRule.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.e.op.ses.set1.ECPerfSettings$extractRule$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                if (objCreateFailure != null) {
                    arrayList.add(objCreateFailure);
                }
            }
            linkedHashMap.put(key, arrayList);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("sku_js_event_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("sku_js_event_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("sku_js_event_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_JS_EVENT_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("sku_js_event_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("sku_js_event_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("sku_js_event_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("sku_js_event_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_JS_EVENT_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("sku_js_event_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_JS_EVENT_OPT$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Boolean) shopSetting2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("sku_new_keyboard_monitor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("sku_new_keyboard_monitor", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("sku_new_keyboard_monitor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_NEW_KEYBOARD_MONITOR$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("sku_new_keyboard_monitor");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("sku_new_keyboard_monitor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("sku_new_keyboard_monitor", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("sku_new_keyboard_monitor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_NEW_KEYBOARD_MONITOR$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("sku_new_keyboard_monitor", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_NEW_KEYBOARD_MONITOR$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Boolean) shopSetting2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("sku_slice_on_blur", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("sku_slice_on_blur", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("sku_slice_on_blur", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_SLICE_ON_BLUR$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("sku_slice_on_blur");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("sku_slice_on_blur", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("sku_slice_on_blur", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("sku_slice_on_blur", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_SLICE_ON_BLUR$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("sku_slice_on_blur", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingKeys$ECOM_SKU_SLICE_ON_BLUR$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Boolean) shopSetting2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_buy_now_opt_footer_margin", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_buy_now_opt_footer_margin", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_buy_now_opt_footer_margin", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$IESEC_BUY_NOW_OPT_FOOTER_MARGIN$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_buy_now_opt_footer_margin");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_buy_now_opt_footer_margin", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_buy_now_opt_footer_margin", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_buy_now_opt_footer_margin", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingKeys$IESEC_BUY_NOW_OPT_FOOTER_MARGIN$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_buy_now_opt_footer_margin", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingKeys$IESEC_BUY_NOW_OPT_FOOTER_MARGIN$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Boolean) shopSetting2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object obj;
        String string = ECBaseHostService.INSTANCE.getIECSPService().getString("ec_pd_head_video_pause_event", "");
        if (string.length() > 0 && 1 != 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                HeadVideoAutoPlayController headVideoAutoPlayController = HeadVideoAutoPlayController.LIZ;
                Long lValueOf = Long.valueOf(jSONObject.optLong("stop_flag"));
                if (lValueOf.longValue() == 0) {
                    lValueOf = null;
                }
                HeadVideoAutoPlayController.LIZJ = lValueOf;
                HeadVideoAutoPlayController.LIZLLL.clear();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("records");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        HeadVideoAutoPlayController.LIZLLL.add(Long.valueOf(JSONArrayProtectorUtils.getLong(jSONArrayOptJSONArray, i)));
                    }
                }
                Result.m1866constructorimpl(jSONObject);
                obj = jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.hea13.it.HeadVideoAutoPlayController$loadPauseEventRecords$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            Result.m1865boximpl(obj);
        }
        HeadVideoAutoPlayController headVideoAutoPlayController2 = HeadVideoAutoPlayController.LIZ;
        HeadVideoAutoPlayController.LJ = true;
        HeadVideoAutoPlayController.LJFF = false;
        HeadVideoAutoPlayController headVideoAutoPlayController3 = HeadVideoAutoPlayController.LIZ;
        HeadVideoAutoPlayController.LIZLLL("finish load records: stopAutoPlayFlag=" + HeadVideoAutoPlayController.LIZJ + " record size=" + HeadVideoAutoPlayController.LIZLLL.size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_buynow_support_long_links", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_buynow_support_long_links", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_buynow_support_long_links", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingKeys$BUYNOW_SUPPORT_LONG_LINK$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_buynow_support_long_links");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_buynow_support_long_links", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_buynow_support_long_links", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_buynow_support_long_links", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingKeys$BUYNOW_SUPPORT_LONG_LINK$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_buynow_support_long_links", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingKeys$BUYNOW_SUPPORT_LONG_LINK$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Boolean) shopSetting2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        Object shopSetting;
        for (String str : ECSettingKeys.getEC_SAAS_AB_KEY_LIST()) {
            Object obj = "";
            if (!C336040Czf.LIZ()) {
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj2 = ExperimentEntityUtiilKt.setting(str, String.class, "", Setting.INSTANCE.isSticky());
                        if (obj2 == null) {
                            Intrinsics.throwNpe();
                        }
                        OptSettingManager.getShopSetting(str, obj2, "");
                    } else if (ExperimentEntityUtiilKt.setting(str, String.class, "", Setting.INSTANCE.isSticky()) == null) {
                        Intrinsics.throwNpe();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ECSettingsManager$getPreloadSettingsList$62", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                try {
                    Object obj3 = C336040Czf.LIZLLL.get(str);
                    if (obj3 == null || !(obj3 instanceof String)) {
                        try {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                Object obj4 = ExperimentEntityUtiilKt.setting(str, String.class, "", Setting.INSTANCE.isSticky());
                                if (obj4 == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting = OptSettingManager.getShopSetting(str, obj4, "");
                            } else {
                                Object obj5 = ExperimentEntityUtiilKt.setting(str, String.class, "", Setting.INSTANCE.isSticky());
                                shopSetting = obj5;
                                if (obj5 == null) {
                                    Intrinsics.throwNpe();
                                    shopSetting = obj5;
                                }
                            }
                            obj = shopSetting;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ECSettingsManager$getPreloadSettingsList$62", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        C336040Czf.LIZLLL.put(str, obj);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ECSettingsManager$getPreloadSettingsList$62", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) {
        ThreadLocal threadLocal;
        List<SlcWarmUpItem> items;
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("SlcCodeWarmUp").i("begin asyncRender");
        SlcCodeWarmUp slcCodeWarmUp = SlcCodeWarmUp.INSTANCE;
        long currTime = slcCodeWarmUp.getCurrTime();
        Looper looperMyLooper = Looper.myLooper();
        try {
            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            if (obj instanceof ThreadLocal) {
                try {
                    threadLocal = (ThreadLocal) obj;
                } catch (Throwable th) {
                    th = th;
                    threadLocal = null;
                }
            } else {
                threadLocal = null;
            }
        } catch (Throwable th2) {
            th = th2;
            threadLocal = null;
        }
        try {
            if (threadLocal != null) {
                try {
                    threadLocal.set(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                    if (currentActivity != null) {
                        SlcWarmUpModel slcWarmUpModelGenerateMockData = slcCodeWarmUp.generateMockData("slice_warm_data.json", currentActivity);
                        if (slcWarmUpModelGenerateMockData != null && (items = slcWarmUpModelGenerateMockData.getItems()) != null && !items.isEmpty()) {
                            SlcRenderContext slcRenderContext = new SlcRenderContext(currentActivity, "slice_warm_up", new SlcExprContext(new SlcExprCacheManager(1000)));
                            slcRenderContext.setEnabledViewPool(false);
                            slcRenderContext.setTemplateProvider(new SlcWarmUpTemplateProvider(currentActivity, slcWarmUpModelGenerateMockData));
                            SlcCreateViewInfo slcCreateViewInfo = new SlcCreateViewInfo("", "shop_header", ProfileManager.VERSION);
                            SlcCreateViewInfo slcCreateViewInfo2 = new SlcCreateViewInfo("", "product_line", ProfileManager.VERSION);
                            SlcCreateViewInfo slcCreateViewInfo3 = new SlcCreateViewInfo("", "pay_channel_v2", ProfileManager.VERSION);
                            SlcTemplateViewInfo slcTemplateViewInfoCreateView$default = SlcRenderContext.createView$default(slcRenderContext, slcCreateViewInfo, null, 2, null);
                            SlcTemplateViewInfo slcTemplateViewInfoCreateView$default2 = SlcRenderContext.createView$default(slcRenderContext, slcCreateViewInfo2, null, 2, null);
                            SlcTemplateViewInfo slcTemplateViewInfoCreateView$default3 = SlcRenderContext.createView$default(slcRenderContext, slcCreateViewInfo3, null, 2, null);
                            List<HashMap<String, Object>> dataList = slcWarmUpModelGenerateMockData.getDataList(slcCreateViewInfo.getName());
                            if (dataList == null) {
                                dataList = new ArrayList<>();
                            }
                            List<HashMap<String, Object>> dataList2 = slcWarmUpModelGenerateMockData.getDataList(slcCreateViewInfo2.getName());
                            if (dataList2 == null) {
                                dataList2 = new ArrayList<>();
                            }
                            List<HashMap<String, Object>> dataList3 = slcWarmUpModelGenerateMockData.getDataList(slcCreateViewInfo3.getName());
                            if (dataList3 == null) {
                                dataList3 = new ArrayList<>();
                            }
                            C337150D3m c337150D3m = C337140D3l.LIZ;
                            int iLIZ = c337150D3m.LIZ();
                            long jLJIIJ = c337150D3m.LJIIJ();
                            for (int i = 0; i < iLIZ; i++) {
                                SlcCodeWarmUp.INSTANCE.doExecuteOnce(slcTemplateViewInfoCreateView$default, dataList);
                                SlcCodeWarmUp.INSTANCE.doExecuteOnce(slcTemplateViewInfoCreateView$default2, dataList2);
                                Thread.sleep(jLJIIJ);
                                SlcCodeWarmUp.INSTANCE.doExecuteOnce(slcTemplateViewInfoCreateView$default3, dataList3);
                                Thread.sleep(jLJIIJ);
                            }
                            slcRenderContext.destroy();
                        } else {
                            ILogger.DefaultImpls.w$default(eCLogService.tag("SlcCodeWarmUp"), "asyncRender, mockData isNullOrEmpty ", null, 2, null);
                        }
                    } else {
                        ILogger.DefaultImpls.w$default(eCLogService.tag("SlcCodeWarmUp"), "asyncRender, activity is null", null, 2, null);
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                long currTime2 = SlcCodeWarmUp.INSTANCE.getCurrTime() - currTime;
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("SlcCodeWarmUp");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("end asyncRender,duration:");
                sb.append(currTime2);
                eCLoggerTag.i(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
            threadLocal = null;
            try {
                ILogger.DefaultImpls.w$default(eCLogService.tag("SlcCodeWarmUp"), "asyncRender,obj object is not of type ThreadLocal<Looper>", null, 2, null);
            } catch (Throwable th4) {
                th = th4;
            }
            long currTime22 = SlcCodeWarmUp.INSTANCE.getCurrTime() - currTime;
            ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("SlcCodeWarmUp");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("end asyncRender,duration:");
            sb2.append(currTime22);
            eCLoggerTag2.i(StringBuilderCache.release(sb2));
            return Unit.INSTANCE;
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.pre1.SlcCodeWarmUp$asyncRender$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("SlcCodeWarmUp").e("asyncRender happen error", th);
            ECExceptionMonitor.ensureNotReachHere(th);
            long currTime222 = SlcCodeWarmUp.INSTANCE.getCurrTime() - currTime;
            ECLogService.ECLogger eCLoggerTag22 = ECLogService.INSTANCE.tag("SlcCodeWarmUp");
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("end asyncRender,duration:");
            sb22.append(currTime222);
            eCLoggerTag22.i(StringBuilderCache.release(sb22));
            return Unit.INSTANCE;
        } finally {
            if (threadLocal != null) {
                threadLocal.set(looperMyLooper);
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS303S0000000_7 aFLambdaS303S0000000_7) throws InterruptedException {
        int batchSize;
        long sleepTime;
        if (C336040Czf.LIZIZ() && C336040Czf.LIZIZ() && ((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = 0;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Function0[]{get$arr$(47), get$arr$(58), get$arr$(69), get$arr$(80), get$arr$(91), get$arr$(102), get$arr$(113), get$arr$(124), get$arr$(135), get$arr$(32), get$arr$(38), get$arr$(39), get$arr$(40), get$arr$(41), get$arr$(42), get$arr$(43), get$arr$(44), get$arr$(45), get$arr$(46), get$arr$(48), get$arr$(49), get$arr$(50), get$arr$(51), get$arr$(52), get$arr$(53), get$arr$(54), get$arr$(55), get$arr$(56), get$arr$(57), get$arr$(59), get$arr$(60), get$arr$(61), get$arr$(62), get$arr$(63), get$arr$(64), get$arr$(65), get$arr$(66), get$arr$(67), get$arr$(68), get$arr$(70), get$arr$(71), get$arr$(72), get$arr$(73), get$arr$(74), get$arr$(75), get$arr$(76), get$arr$(77), get$arr$(78), get$arr$(79), get$arr$(81), get$arr$(82), get$arr$(83), get$arr$(84), get$arr$(85), get$arr$(86), get$arr$(87), get$arr$(88), get$arr$(89), get$arr$(90), get$arr$(92), get$arr$(93), get$arr$(94), get$arr$(95), get$arr$(96), get$arr$(97), get$arr$(98), get$arr$(99), get$arr$(100), get$arr$(101), get$arr$(103), get$arr$(104), get$arr$(105), get$arr$(106), get$arr$(107), get$arr$(108), get$arr$(109), get$arr$(110), get$arr$(111), get$arr$(112), get$arr$(114), get$arr$(115), get$arr$(116), get$arr$(117), get$arr$(118), get$arr$(119), get$arr$(120), get$arr$(BuildConfig.VERSION_CODE), get$arr$(122), get$arr$(123), get$arr$(125), get$arr$(126), get$arr$(NitaOptAB.OPEN_ALL), get$arr$(128), get$arr$(129), get$arr$(130), get$arr$(131), get$arr$(132), get$arr$(133), get$arr$(134), get$arr$(22), get$arr$(23), get$arr$(24), get$arr$(25), get$arr$(26), get$arr$(27), get$arr$(28), get$arr$(29), get$arr$(30), get$arr$(31), get$arr$(33), get$arr$(34), get$arr$(35), get$arr$(36), get$arr$(37)});
            ECSettingsConfig eCSettingsConfigLIZJ = C336040Czf.LIZJ();
            if (eCSettingsConfigLIZJ != null) {
                batchSize = eCSettingsConfigLIZJ.getBatchSize();
            } else {
                batchSize = 0;
            }
            ECSettingsConfig eCSettingsConfigLIZJ2 = C336040Czf.LIZJ();
            if (eCSettingsConfigLIZJ2 != null) {
                sleepTime = eCSettingsConfigLIZJ2.getSleepTime();
            } else {
                sleepTime = 200;
            }
            for (Object obj : listListOf) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((Function0) obj).invoke();
                if (batchSize > 0 && i > 0 && i % batchSize == 0 && sleepTime > 0) {
                    try {
                        Thread.sleep(sleepTime);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ecs24", "exeinpar20", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                i = i2;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("batchSize ");
            sb.append(batchSize);
            sb.append(", sleepTime:");
            sb.append(sleepTime);
            KtSafeMethodExtensionKt.safePut(jSONObject, "message", StringBuilderCache.release(sb));
            eCProcessMonitor.getClass();
            ECProcessMonitor.LJIIIIZZ("ec_product_detail", "preload_setting", jCurrentTimeMillis2, jSONObject, null);
        }
        return Unit.INSTANCE;
    }

    public static void lambda$semisugar$invoke$lambda$0$0$0(int i, String str, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        System.out.println((Object) message);
    }
}
