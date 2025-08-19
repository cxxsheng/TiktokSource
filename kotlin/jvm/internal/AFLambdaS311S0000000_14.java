package kotlin.jvm.internal;

import X.AbstractC616910O1m;
import X.AbstractC616920O1n;
import X.AbstractViewOnClickListenerC324150CgU;
import X.AnonymousClass0000;
import X.C01P4;
import X.C01ZB;
import X.C025E;
import X.C025G;
import X.C02EJ;
import X.C02EM;
import X.C02YO;
import X.C038I;
import X.C08EO;
import X.C0GCN;
import X.C0N68;
import X.C0NAA;
import X.C0NB5;
import X.C0NBR;
import X.C0NFR;
import X.C0NFS;
import X.C0NFU;
import X.C0NIW;
import X.C0NJ8;
import X.C0NOD;
import X.C0NOG;
import X.C0NPL;
import X.C0NWG;
import X.C0NXE;
import X.C0O0W;
import X.C0O1G;
import X.C0O1Z;
import X.C0O3Z;
import X.C0OC6;
import X.C0OIG;
import X.C0OKJ;
import X.C0OMT;
import X.C0OPD;
import X.C0OS0;
import X.C0OS1;
import X.C0OVM;
import X.C1013170cMa;
import X.C13J7;
import X.C1521810pay;
import X.C1561900qdd;
import X.C1740710vI2;
import X.C1886380z4z;
import X.C19871112iA;
import X.C2061407vd;
import X.C20632215hd;
import X.C357840Dtj;
import X.C357850Dtk;
import X.C371601Pr;
import X.C404170FmG;
import X.C404400Fmd;
import X.C442650HHg;
import X.C582720MmZ;
import X.C583750MoE;
import X.C583990Moc;
import X.C584080Mol;
import X.C584210Moy;
import X.C584280Mp5;
import X.C584290Mp6;
import X.C584320Mp9;
import X.C584360MpD;
import X.C584490MpQ;
import X.C584560MpX;
import X.C584690Mpk;
import X.C585360Mqp;
import X.C585890Mrg;
import X.C586130Ms4;
import X.C586440MsZ;
import X.C586610Msq;
import X.C586870MtG;
import X.C587030MtW;
import X.C587240Mtr;
import X.C588060MvB;
import X.C588210MvQ;
import X.C589570Mxc;
import X.C589720Mxr;
import X.C589730Mxs;
import X.C590230Myg;
import X.C590240Myh;
import X.C591740N2r;
import X.C591760N2t;
import X.C592360N5b;
import X.C592460N5l;
import X.C593590N9u;
import X.C593810NAq;
import X.C594770NEi;
import X.C596860NMj;
import X.C597450NOq;
import X.C597930NQm;
import X.C599220NVl;
import X.C599530NWq;
import X.C600330NZs;
import X.C600340NZt;
import X.C602190Ncs;
import X.C603520Nf1;
import X.C605410Ni4;
import X.C609890NpI;
import X.C611810NsO;
import X.C612440NtP;
import X.C612600Ntf;
import X.C612880Nu7;
import X.C612890Nu8;
import X.C613910Nvm;
import X.C616680O0p;
import X.C623130OPk;
import X.C624810OVw;
import X.C974080bLX;
import X.InterfaceC1013930cNo;
import X.InterfaceC584580MpZ;
import X.InterfaceC589740Mxt;
import X.InterfaceC591770N2u;
import X.InterfaceC591810N2y;
import X.InterfaceC616940O1p;
import X.InterfaceC620130ODw;
import X.InterfaceC624230OTq;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.IBottomRightCardManager;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.events.ECOpenShopEvent;
import com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchMethod;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXExperiment;
import com.bytedance.android.ec.hybrid.card.cache.view.KitViewCreatorImpl;
import com.bytedance.android.ec.hybrid.card.data.MallLynxGroupLevel;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenterSerivceDefaultImpl;
import com.bytedance.android.ec.hybrid.card.service.ECHybridServiceCenter;
import com.bytedance.android.ec.hybrid.card.service.IECHybridService;
import com.bytedance.android.ec.hybrid.card.service.IKitViewCacheService;
import com.bytedance.android.ec.hybrid.card.service.KitViewCacheService;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.gecko.DefaultGeckoDataLoader;
import com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader;
import com.bytedance.android.ec.hybrid.hostapi.IECHybridKevaService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkConfig;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper$Companion$deleteInvalidRepoIfNeedOnce$1$1$1;
import com.bytedance.android.ec.hybrid.log.mall.DefaultECMallLogger;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.service.IECEventCenterService;
import com.bytedance.android.ec.hybrid.ui.ECImageCustomDiskCacheHelper;
import com.bytedance.android.ec.live.api.commerce.event.ECShoppingCartTaskEvent;
import com.bytedance.android.ec.live.api.commerce.event.ModifiedPromotionEvent;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.IconItem;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.ec.sdk.plugin.PluginLoader;
import com.bytedance.android.ec.store.common.param.ECShareParam;
import com.bytedance.android.ec.store.common.param.ProductBasicRequestParam;
import com.bytedance.android.ec.store.common.param.StoreAccountParam;
import com.bytedance.android.ec.store.common.param.StoreNaviParam;
import com.bytedance.android.ec.store.preload.ShopImagePreloadConfig;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.ec.store.setting.SettingKeys;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.window.ShopWindowConstDef;
import com.bytedance.android.ec.window.base.common.param.ECWindowShareParam;
import com.bytedance.android.ec.window.base.common.param.WindowAccountParam;
import com.bytedance.android.ec.window.base.dynamicview.common.ViewHandler;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowViewFactory;
import com.bytedance.android.ec.window.base.dynamicview.provider.CommonViewFactory;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintGroupViewElement;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.FrameGroupViewElement;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.LinearGroupViewElement;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.RatioModifiableFrameGroupViewElement;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup;
import com.bytedance.android.ec.window.base.setting.WindowSettingKeys;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.hybrid.bridges.ECAnchorFlashScreenShot;
import com.bytedance.android.livesdk.livecommerce.hybrid.bridges.ECAnchorFlashUploadImage;
import com.bytedance.android.livesdk.livecommerce.hybrid.bridges.ECLiveOperateCommodityNoFilterMethod;
import com.bytedance.android.livesdk.livecommerce.hybrid.bridges.ECOpenRecommendMall;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.dynamic.DynamicLayoutDTO;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.dynamic.ECLiveDynamicLayoutHelper;
import com.bytedance.android.livesdk.livecommerce.largemode.ECLiveLargeModeConfigHelper;
import com.bytedance.android.livesdk.livecommerce.largemode.model.ComponentLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.largemode.model.LargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.DefaultPromotionSimpleSku;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.livesdk.livecommerce.room.coupon.EnterRequestHandler;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.ECLiveSliceHelper;
import com.bytedance.android.livesdk.livecommerce.router.ECLiveSchemaBuilder;
import com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeConfig;
import com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.LiveSettingKeys;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.marketing.sdk.api.ECMarketingSDK;
import com.bytedance.android.marketing.sdk.api.IMarketingService;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.host.IECGeckoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.mall.IECMallHostService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedDataReuseConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedSplitRenderConfig;
import com.bytedance.android.shopping.api.mall.model.TabUIConfig;
import com.bytedance.android.shopping.api.mall.opt.ECMallPopupRenderOptConfig;
import com.bytedance.android.shopping.mall.feed.ECMallFeedLocalStorageConfig;
import com.bytedance.android.shopping.mall.homepage.card.ECMallLoginGuideCard;
import com.bytedance.android.shopping.mall.homepage.impl.MallOpenWitchSevenSplit;
import com.bytedance.android.shopping.mall.homepage.pagecard.dynamicparams.DynamicParamsController;
import com.bytedance.android.shopping.mall.homepage.pagecard.dynamicparams.WhiteBoardDynamicParamsController;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig;
import com.bytedance.android.shopping.mall.homepage.tools.MallSchemaSetting;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.impl.ECMallHomepageService;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.android.shopping.mall.model.ECMallGeckoPreloadConfig;
import com.bytedance.android.shopping.mall.settings.MallStorageClearSettingKt;
import com.bytedance.android.shopping.mall.utils.ECMallVideoPreLoader;
import com.bytedance.android.shopping.store.home.api.StoreUIParam;
import com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreTabKitAPIDataCacheManager;
import com.bytedance.android.shopping.store.home.preload.net.ECStoreNetPreloadManager;
import com.bytedance.android.shopping.store.home.preload.resource.ECStoreResourcePreloadManager;
import com.bytedance.android.shopping.store.home.presenter.SlideHintConfig;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopProductCardGroupPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopSlcProductCardGroupPresenter;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.slicecard.ShopSlcTemplateManager;
import com.bytedance.android.shopping.store.slicecard.dto.ShopSliceItemConfig;
import com.bytedance.android.shopping.store.slicecard.dto.SliceTemplate;
import com.bytedance.android.shopping.verse.api.IVerseService;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.prefetch.ECWindowNetPreLoadManager;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.PTYCepCallback;
import com.bytedance.pitaya.api.PTYCepFunction;
import com.bytedance.pitaya.api.PitayaCep;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYCepCallbackMode;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ecomcs.service.EcomcsIMServiceImpl;
import com.ss.android.ecomcs.service.api.IEcomcsIMServiceApi;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECLiveBoxOptimize;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECLiveWindWaneAB;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.SliceHelper;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ECHybridKevaServiceImpl;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.util.ECHybridCookieStoreConfig;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.GiftListSnapAlignHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallHostService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.ECMallBackRefreshConfig;
import com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl.LegouMallServiceDefaultImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardClick;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardShow;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.jsb.ECBackViewMethod;
import com.ss.android.ugc.aweme.commerce.sdk.opt.OptSetting;
import com.ss.android.ugc.aweme.commerce.sdk.opt.OptSettingKeva;
import com.ss.android.ugc.aweme.commerce.sdk.service.MallHomepageService;
import com.ss.android.ugc.aweme.commerce.sdk.setting.MallGraySetting;
import com.ss.android.ugc.aweme.commerce.sdk.videodetail.impl.ECVideoDetailServiceImpl;
import com.ss.android.ugc.aweme.commerce.service.models.MallSkinInfoConfig;
import com.ss.android.ugc.aweme.commerce.service.models.MallTabIconConfig;
import com.ss.android.ugc.aweme.commerce.service.videodetail.IECVideoDetailService;
import com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopTriggerType;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.marketing.impl.delivery.DeliveryEventServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.legou.shopping.api.IMallHomepageService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS427S0000000_14;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS53S2200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class AFLambdaS311S0000000_14 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(618);
    public final int $t;

    public static AFLambdaS311S0000000_14 get$arr$(int i) {
        AFLambdaS311S0000000_14 aFLambdaS311S0000000_14 = (AFLambdaS311S0000000_14) arr$.get(i);
        if (aFLambdaS311S0000000_14 != null) {
            return aFLambdaS311S0000000_14;
        }
        arr$.compareAndSet(i, null, new AFLambdaS311S0000000_14(i));
        return (AFLambdaS311S0000000_14) arr$.get(i);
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
                return invoke$570(this);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return ECLiveSliceHelper.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "open_url";
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "open_url";
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "open_url";
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C597450NOq.j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "EntranceLynxEnvHelper#ensureLynxAvailable(), enableLynxServiceInit by anniex is true, return init lynx";
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return "EntranceLynxEnvHelper#ensureLynxAvailable(), init LynxKitService start";
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS311S0000000_14(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new PluginLoader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECTaskManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return WindowSettingKeys.getLYNX_WINDOW_PRELOAD_CARD_URL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new KitViewCreatorImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C613910Nvm.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new LiveDynamicContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ad_.*$");
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C624810OVw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C613910Nvm.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C624810OVw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new IECJsEventSubscriber() { // from class: com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper$openOrder$2$1
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("btm");
                String strOptString2 = params.optString("container_id");
                Context contextLJJIJL = ControllerCenter.LIZLLL(null, null).LJJIJL();
                if (contextLJJIJL == null) {
                    contextLJJIJL = ECBaseHostService.INSTANCE.getIECHostAppInfo().getApplicationContext();
                }
                UtilityKotlinExtentionsKt.LIZLLL(contextLJJIJL, ControllerCenter.LIZLLL(null, null).LJIILLIIL(), new ALambdaS53S2200000_14(strOptString2, strOptString, this, params, 0));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C624810OVw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return EComABUtils.getPassThroughLogDataDenyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C0OPD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return LiveSettingKeys.getEC_LIVE_LAYOUT_CONFIG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return LiveSettingKeys.getEC_LIVE_SKIN_CONFIG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return EComABUtils.getListTabEnhanceConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECMallVideoPreLoader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new KitViewCreatorImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new MallOpenWitchSevenSplit();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new DynamicParamsController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new WhiteBoardDynamicParamsController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new KitViewCreatorImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new KitViewCreatorImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C587240Mtr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new MallDeliveryMonitor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C593810NAq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ProductBasicRequestParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECShareParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new StoreAccountParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new StoreNaviParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new StoreUIParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return ApplicationUtil.INSTANCE.getApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECStoreDataFutureManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECStoreDataManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Lazy<ECStoreDataFutureManager> lazy = ECStoreDataFutureManager.LJIIIIZZ;
        return C599530NWq.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECStoreTabKitAPIDataCacheManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECStoreNetPreloadManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECStoreResourcePreloadManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return ECUserService.INSTANCE.getCurrentSecUserId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECStoreDataSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new StoreAccountParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C0NXE();
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C0NOD() { // from class: X.0NWr
            public SlcRenderContext LIZ;
            public ISlcTemplateLoader LIZIZ;
            public C597890NQi LIZJ;
            public final Map<String, Object> LIZLLL = new LinkedHashMap();

            @Override // X.C0NOD
            public final SlcRenderContext getContext() {
                return this.LIZ;
            }

            @Override // X.C0NOD
            public final Map<String, Object> LIZ() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(this.LIZLLL);
                return linkedHashMap;
            }

            @Override // X.C0NOD
            public final void LJFF() {
                SlcRenderContext slcRenderContext;
                C597890NQi c597890NQi = this.LIZJ;
                if (c597890NQi != null && (slcRenderContext = this.LIZ) != null) {
                    slcRenderContext.removeBindDataListener(c597890NQi);
                }
                this.LIZJ = null;
            }

            @Override // X.C0NOD
            public final void LIZLLL() {
                SlcRenderContext slcRenderContext = this.LIZ;
                if (slcRenderContext != null) {
                    slcRenderContext.destroy();
                }
                ISlcTemplateLoader iSlcTemplateLoader = this.LIZIZ;
                if (iSlcTemplateLoader != null) {
                    iSlcTemplateLoader.release();
                }
                this.LIZIZ = null;
                this.LIZ = null;
                ConcurrentHashMap<String, ImageRequest> concurrentHashMap = C0DVG.LIZ;
                C0DVG.LIZ.clear();
                ECLogService.INSTANCE.tag("ShopSliceService").i("destroyContext");
            }

            @Override // X.C0NOD
            public final void LIZIZ(Map<String, ? extends Object> map) {
                if (map != null) {
                    this.LIZLLL.putAll(map);
                }
            }

            @Override // X.C0NOD
            public final void LJ(C597890NQi listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZJ = listener;
                SlcRenderContext slcRenderContext = this.LIZ;
                if (slcRenderContext != null) {
                    slcRenderContext.addBindDataListener(listener);
                }
            }

            @Override // X.C0NOD
            public final void LIZJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C599460NWj.LIZ.LIZ(context);
                ECLogService.INSTANCE.tag("ShopSliceService").i("initRenderContext");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Shop_");
                sb.append(context.hashCode());
                this.LIZIZ = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(StringBuilderCache.release(sb), "ec_shop");
                ISlcTemplateLoader iSlcTemplateLoader = this.LIZIZ;
                Intrinsics.checkNotNull(iSlcTemplateLoader);
                SlcExprCacheManager exprCache = iSlcTemplateLoader.getExprCache();
                if (exprCache == null) {
                    exprCache = new SlcExprCacheManager(1000);
                }
                SlcRenderContext slcRenderContext = new SlcRenderContext(context, "ec_shop", new SlcExprContext(exprCache));
                ISlcTemplateLoader iSlcTemplateLoader2 = this.LIZIZ;
                Intrinsics.checkNotNull(iSlcTemplateLoader2);
                slcRenderContext.setTemplateProvider(new SlcDefaultTemplateProvider(iSlcTemplateLoader2));
                if (ECShopABSettings.LJI() == 1) {
                    SlcDisplayMetrics.Companion companion = SlcDisplayMetrics.Companion;
                    float f = C0NV7.LIZ;
                    slcRenderContext.setDisplayMetrics(companion.getSlcDisplayMetricsOnWidthAndScale(375.0f, f, f));
                }
                slcRenderContext.setImageLoaderHook(new C337400D4l());
                slcRenderContext.setImageBizTag("ec_shop");
                this.LIZ = slcRenderContext;
                ISlcTemplateLoader iSlcTemplateLoader3 = this.LIZIZ;
                if (iSlcTemplateLoader3 != null) {
                    iSlcTemplateLoader3.preCreateTemplateView(slcRenderContext);
                }
            }

            @Override // X.C0NOD
            public final void LJI(Map<String, ShopSliceItemConfig> newConfigs) {
                Object next;
                Intrinsics.checkNotNullParameter(newConfigs, "newConfigs");
                C597930NQm c597930NQm = ShopSlcTemplateManager.LIZ;
                for (Map.Entry<String, ShopSliceItemConfig> entry : newConfigs.entrySet()) {
                    ConcurrentHashMap<String, ShopSliceItemConfig> concurrentHashMap = ShopSlcTemplateManager.LJI;
                    ShopSliceItemConfig shopSliceItemConfig = concurrentHashMap.get(entry.getKey());
                    if (shopSliceItemConfig == null) {
                        concurrentHashMap.put(entry.getKey(), entry.getValue());
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(shopSliceItemConfig.getTemplates());
                        for (SliceTemplate sliceTemplate : entry.getValue().getTemplates()) {
                            Iterator it = arrayList.iterator();
                            do {
                                next = null;
                                if (!it.hasNext()) {
                                    break;
                                } else {
                                    next = it.next();
                                }
                            } while (!Intrinsics.areEqual(((SliceTemplate) next).getName(), sliceTemplate.getName()));
                            SliceTemplate sliceTemplate2 = (SliceTemplate) next;
                            if (sliceTemplate2 == null) {
                                arrayList.add(sliceTemplate);
                            } else {
                                String url = sliceTemplate.getUrl();
                                if (url != null) {
                                    sliceTemplate2.setUrl(url);
                                }
                                String content = sliceTemplate.getContent();
                                if (content != null && content.length() > 0) {
                                    sliceTemplate2.setContent(content);
                                }
                                String version = sliceTemplate.getVersion();
                                if (version != null) {
                                    sliceTemplate2.setVersion(version);
                                }
                                sliceTemplate2.setType(sliceTemplate.getType());
                                Integer spanSize = sliceTemplate.getSpanSize();
                                if (spanSize != null) {
                                    sliceTemplate2.setSpanSize(Integer.valueOf(spanSize.intValue()));
                                }
                                sliceTemplate2.setPredictHeight(sliceTemplate.getPredictHeight());
                            }
                        }
                        shopSliceItemConfig.setTemplates(arrayList);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return ECUserService.INSTANCE.getCurrentSecUserId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECWindowShareParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C593810NAq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C609890NpI.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C609890NpI.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECWindowNetPreLoadManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return WindowSettingKeys.getLYNX_WINDOW_PRELOAD_CARD_URL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C612600Ntf<ECDraweeView>() { // from class: X.0Nvh
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C612600Ntf<TextView>() { // from class: X.0Nvi
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C612600Ntf<TextView>() { // from class: X.0Nvj
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new WindowAccountParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1561900qdd.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Keva.getRepo("ecom_mall_guide_bubble_frequency_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C13J7.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new InterfaceC620130ODw() { // from class: X.0OK0
            public OrientationHelper LIZ;
            public OrientationHelper LIZIZ;
            public int LIZJ;

            @Override // X.InterfaceC620130ODw
            public final void LIZJ() {
            }

            @Override // X.InterfaceC620130ODw
            public final void setMargin(int i) {
                this.LIZJ = i;
            }

            @Override // X.InterfaceC620130ODw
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

            /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static android.view.View LJ(androidx.recyclerview.widget.RecyclerView.LayoutManager r7, androidx.recyclerview.widget.OrientationHelper r8) {
                /*
                    java.lang.String r0 = "layoutManager"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "helper"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    int r6 = r7.getChildCount()
                    r5 = 0
                    if (r6 == 0) goto L24
                    boolean r0 = r7 instanceof androidx.recyclerview.widget.LinearLayoutManager
                    if (r0 == 0) goto L25
                    r0 = r7
                    androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
                    int r1 = r0.findLastCompletelyVisibleItemPosition()
                    int r0 = r0.getItemCount()
                    int r0 = r0 + (-1)
                    if (r1 != r0) goto L25
                L24:
                    return r5
                L25:
                    boolean r0 = r7.getClipToPadding()
                    r4 = 0
                    if (r0 == 0) goto L49
                    int r3 = r8.getStartAfterPadding()
                L30:
                    r2 = 2147483647(0x7fffffff, float:NaN)
                L33:
                    if (r4 >= r6) goto L24
                    android.view.View r1 = r7.getChildAt(r4)
                    int r0 = r8.getDecoratedStart(r1)
                    int r0 = r0 - r3
                    int r0 = java.lang.Math.abs(r0)
                    if (r0 >= r2) goto L46
                    r5 = r1
                    r2 = r0
                L46:
                    int r4 = r4 + 1
                    goto L33
                L49:
                    r3 = 0
                    goto L30
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0OK0.LJ(androidx.recyclerview.widget.RecyclerView$LayoutManager, androidx.recyclerview.widget.OrientationHelper):android.view.View");
            }

            @Override // X.InterfaceC620130ODw
            public final int[] LIZIZ(RecyclerView.LayoutManager layoutManager, View targetView) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                int[] iArr = new int[2];
                int i = 0;
                do {
                    iArr[i] = 0;
                    i++;
                } while (i < 2);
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
                float decoratedStart;
                float fLIZIZ;
                if (layoutManager.getClipToPadding()) {
                    decoratedStart = orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding();
                    fLIZIZ = C085A.LIZIZ(this.LIZJ);
                } else {
                    decoratedStart = orientationHelper.getDecoratedStart(view);
                    fLIZIZ = C085A.LIZIZ(this.LIZJ);
                }
                return (int) (decoratedStart - fLIZIZ);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C20632215hd("multi_tab_mall_monitor");
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return AccountService.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new InterfaceC1013930cNo() { // from class: X.0cGe
            @Override // X.InterfaceC1013930cNo
            public final String LIZ() {
                return "homepage_mall";
            }

            @Override // X.InterfaceC1013930cNo
            public final void LIZJ(String componentId) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LIZLLL(String componentId) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LJII(String componentId) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LJ(String componentId, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LIZIZ(String componentId, PinTopDismissReason dismissReason, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LJI(String str, AbstractC2210941BYj abstractC2210941BYj, Map<String, ? extends Object> map, Function3<? super Boolean, ? super AbstractC2210941BYj, ? super Function1<? super Boolean, Unit>, Unit> function3) {
                C1009510cGg.LIZ(str, abstractC2210941BYj, function3);
            }

            @Override // X.InterfaceC1013930cNo
            public final void LJFF(String componentId, AbstractC2210941BYj style, PinTopTriggerType triggerType, Function1 isIntercept) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                Intrinsics.checkNotNullParameter(style, "style");
                Intrinsics.checkNotNullParameter(triggerType, "triggerType");
                Intrinsics.checkNotNullParameter(isIntercept, "isIntercept");
                if (ABManager.getInstance().getBooleanValue(true, "enable_mall_pin_top_complex_snackbar", 31744, false) && triggerType == PinTopTriggerType.COMMON) {
                    isIntercept.invoke(Boolean.TRUE);
                } else {
                    isIntercept.invoke(Boolean.FALSE);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C594770NEi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECFeedProductCardClick();
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ECFeedProductCardShow();
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return ECMallHomepageService.LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C591740N2r();
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C612890Nu8.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Keva.getRepo("mall_back_refresh_recorder");
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C612890Nu8.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ecom_opt_settings_keva", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return VelocityTracker.obtain();
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("red_point_timed_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1521810pay.LIZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return DeliveryEventServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C0OKJ() { // from class: X.0OKH
            public OrientationHelper LIZ;
            public OrientationHelper LIZIZ;
            public int LIZJ;

            @Override // X.C0OKJ
            public final void LIZJ() {
            }

            @Override // X.C0OKJ
            public final void setMargin(int i) {
                this.LIZJ = i;
            }

            @Override // X.C0OKJ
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

            /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static android.view.View LJ(androidx.recyclerview.widget.RecyclerView.LayoutManager r7, androidx.recyclerview.widget.OrientationHelper r8) {
                /*
                    java.lang.String r0 = "layoutManager"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "helper"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    int r6 = r7.getChildCount()
                    r5 = 0
                    if (r6 == 0) goto L24
                    boolean r0 = r7 instanceof androidx.recyclerview.widget.LinearLayoutManager
                    if (r0 == 0) goto L25
                    r0 = r7
                    androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
                    int r1 = r0.findLastCompletelyVisibleItemPosition()
                    int r0 = r0.getItemCount()
                    int r0 = r0 + (-1)
                    if (r1 != r0) goto L25
                L24:
                    return r5
                L25:
                    boolean r0 = r7.getClipToPadding()
                    r4 = 0
                    if (r0 == 0) goto L49
                    int r3 = r8.getStartAfterPadding()
                L30:
                    r2 = 2147483647(0x7fffffff, float:NaN)
                L33:
                    if (r4 >= r6) goto L24
                    android.view.View r1 = r7.getChildAt(r4)
                    int r0 = r8.getDecoratedStart(r1)
                    int r0 = r0 - r3
                    int r0 = java.lang.Math.abs(r0)
                    if (r0 >= r2) goto L46
                    r5 = r1
                    r2 = r0
                L46:
                    int r4 = r4 + 1
                    goto L33
                L49:
                    r3 = 0
                    goto L30
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0OKH.LJ(androidx.recyclerview.widget.RecyclerView$LayoutManager, androidx.recyclerview.widget.OrientationHelper):android.view.View");
            }

            @Override // X.C0OKJ
            public final int[] LIZIZ(RecyclerView.LayoutManager layoutManager, View targetView) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                int[] iArr = new int[2];
                int i = 0;
                do {
                    iArr[i] = 0;
                    i++;
                } while (i < 2);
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
                int decoratedStart;
                int iDp2px;
                if (layoutManager.getClipToPadding()) {
                    decoratedStart = orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding();
                    iDp2px = UnitUtils.dp2px(this.LIZJ);
                } else {
                    decoratedStart = orientationHelper.getDecoratedStart(view);
                    iDp2px = UnitUtils.dp2px(this.LIZJ);
                }
                return decoratedStart - iDp2px;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new DefaultGeckoDataLoader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return TypeToken.get(String.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ScreenUtils.INSTANCE.getClass();
        return Integer.valueOf(ScreenUtils.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new C0GCN[]{C974080bLX.LJ};
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZLLL("ec_shop_home");
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
        return ECFontHelper.LIZIZ("DouyinNumberABC", 600, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
        return ECFontHelper.LIZIZ("DouyinNumberABC", 600, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECFontHelper.LIZ.getClass();
        return ECFontHelper.LIZIZ("DouyinNumberABC", 400, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECFontHelper.LIZ.getClass();
        return ECFontHelper.LIZIZ("DouyinNumberABC", 400, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return CollectionsKt__CollectionsJVMKt.listOf(new C0OMT());
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getTabKitDeeplinkPrefetchConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECFontHelper.LIZ.getClass();
        return ECFontHelper.LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return ControllerCenter.LIZLLL(null, null).LJJJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        final float fLIZ = C623130OPk.LIZ();
        return new InterfaceC624230OTq(fLIZ) { // from class: X.0OPQ
            public static final /* synthetic */ int LIZJ = 0;
            public final float LIZ;
            public boolean LIZIZ = true;

            @Override // X.InterfaceC624230OTq
            public final void LIZ(boolean z) {
                this.LIZIZ = z;
            }

            {
                this.LIZ = fLIZ;
            }

            @Override // X.InterfaceC624230OTq
            public final ComponentLargeModeConfig LIZIZ(String module, String component) {
                List<ComponentLargeModeConfig> data;
                Intrinsics.checkNotNullParameter(module, "module");
                Intrinsics.checkNotNullParameter(component, "component");
                if (!this.LIZIZ) {
                    return null;
                }
                Lazy lazy = ECLiveLargeModeConfigHelper.LIZ;
                float f = this.LIZ;
                Map<String, Map<String, ComponentLargeModeConfig>> map = ECLiveLargeModeConfigHelper.LIZLLL.get(String.valueOf(f));
                Map<String, Map<String, ComponentLargeModeConfig>> map2 = map;
                if (map == null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, LargeModeConfig> map3 = ECLiveLargeModeConfigHelper.LIZJ.get(String.valueOf(f));
                    if (map3 != null) {
                        for (Map.Entry<String, LargeModeConfig> entry : map3.entrySet()) {
                            if (entry.getValue().getData() != null && (!r0.isEmpty())) {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                List<ComponentLargeModeConfig> data2 = entry.getValue().getData();
                                if (data2 != null) {
                                    for (ComponentLargeModeConfig componentLargeModeConfig : data2) {
                                        String componentName = componentLargeModeConfig.getComponentName();
                                        if (componentName != null && componentName.length() > 0) {
                                            linkedHashMap2.put(componentName, componentLargeModeConfig);
                                        }
                                    }
                                }
                                String componentName2 = entry.getValue().getComponentName();
                                if (componentName2 != null && componentName2.length() > 0) {
                                    linkedHashMap.put(componentName2, linkedHashMap2);
                                }
                            }
                        }
                    }
                    List list = (List) ECLiveLargeModeConfigHelper.LIZIZ.getValue();
                    if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (Intrinsics.areEqual(((LargeModeConfig) obj).getBigFontScale(), String.valueOf(f))) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            LargeModeConfig largeModeConfig = (LargeModeConfig) it.next();
                            if (linkedHashMap.containsKey(largeModeConfig.getComponentName())) {
                                Map map4 = (Map) linkedHashMap.get(largeModeConfig.getComponentName());
                                if (map4 != null && (data = largeModeConfig.getData()) != null) {
                                    for (ComponentLargeModeConfig componentLargeModeConfig2 : data) {
                                        String componentName3 = componentLargeModeConfig2.getComponentName();
                                        if (componentName3 != null && componentName3.length() > 0) {
                                            map4.put(componentName3, componentLargeModeConfig2);
                                        }
                                    }
                                }
                            } else {
                                String componentName4 = largeModeConfig.getComponentName();
                                if (componentName4 != null && componentName4.length() > 0) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    List<ComponentLargeModeConfig> data3 = largeModeConfig.getData();
                                    if (data3 != null) {
                                        for (ComponentLargeModeConfig componentLargeModeConfig3 : data3) {
                                            String componentName5 = componentLargeModeConfig3.getComponentName();
                                            if (componentName5 != null && componentName5.length() > 0) {
                                                linkedHashMap3.put(componentName5, componentLargeModeConfig3);
                                            }
                                        }
                                    }
                                    linkedHashMap.put(componentName4, linkedHashMap3);
                                }
                            }
                        }
                    }
                    if (!(!linkedHashMap.isEmpty())) {
                        return null;
                    }
                    ECLiveLargeModeConfigHelper.LIZLLL.put(String.valueOf(f), linkedHashMap);
                    map2 = linkedHashMap;
                }
                Map<String, ComponentLargeModeConfig> map5 = map2.get(module);
                if (map5 == null) {
                    return null;
                }
                return map5.get(component);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return StringExtensionsKt.toJSONObjectOrNull(EComABUtils.getECOMLiveParamsInfo());
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(EComABUtils.enableLiveDynamicDegrade());
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECMarketingSDK.LIZ.getClass();
        return (IMarketingService) ECMarketingSDK.LIZ("com.bytedance.android.marketing.sdk.impl.MarketingServiceImpl");
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECMarketingSDK.LIZ.getClass();
        return (IMarketingServiceV2) ECMarketingSDK.LIZ("com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2");
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C584490MpQ.LIZ.getClass();
        return Integer.valueOf(C584490MpQ.LIZ("mall_gyl_exposure_time"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        HybridAppInfoService.INSTANCE.getClass();
        return Boolean.valueOf(HybridAppInfoService.LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.getHybridLynxHostService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(LegouMallServiceDefaultImpl.LIZ().LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return (C582720MmZ) MallStorageClearSettingKt.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            return iECNativeHomeServiceLJIILJJIL.LJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.geIlynxKitService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.geIlynxKitService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        InterfaceC591770N2u iECVideoPreloadManager = C591760N2t.LIZIZ.getIECVideoPreloadManager();
        if (iECVideoPreloadManager != null) {
            return iECVideoPreloadManager.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.geIlynxKitService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(242));
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(40));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(28));
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(24));
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(54));
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(226));
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357840Dtj.LIZIZ(375));
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Lazy<ECStoreTabKitAPIDataCacheManager> lazy = ECStoreTabKitAPIDataCacheManager.LJ;
        return ECStoreTabKitAPIDataCacheManager.LJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(LiveUtil.INSTANCE.isLivePluginInstalled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z = true;
        if (ECShopABSettings.LJIIIIZZ() < 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Lazy<ShopImagePreloadConfig> lazy = ECShopProductCardGroupPresenter.q;
        return ECShopProductCardGroupPresenter.q.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Lazy<ShopImagePreloadConfig> lazy = ECShopSlcProductCardGroupPresenter.v;
        return ECShopSlcProductCardGroupPresenter.v.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        if (iHybridHostABServiceAbService != null) {
            return iHybridHostABServiceAbService.LJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(SettingKeys.getEC_TAB_KIT_BTM_ADD());
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(SettingKeys.getEC_TABKIT_DISABLE_PAGEVIEW_SINGLE());
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZLLL("ec_shop_home");
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return SharedPrefHelper.LIZJ(ECAppInfoService.INSTANCE.getApplicationContext(), "ec_store_back_intercept");
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return SharedPrefHelper.LIZJ(ECAppInfoService.INSTANCE.getApplicationContext(), "ec_store_back_intercept");
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z;
        if (ECShopABSettings.LIZIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZLLL("ec_shop_home");
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C357850Dtk.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(ViewCompat.generateViewId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.geIlynxKitService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LJ("ec_window_video_card");
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LJ("ec_window_home");
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LJ("ec_window_inner_flow");
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C0O0W.LIZJ("window_visit_product", PostActionType.DO);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        PoiServiceImpl.LLJJJJLIIL().LJLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECHybridCookieStoreConfig eCHybridCookieStoreConfig = C0O3Z.LIZ;
        ECHybridCookieStoreConfig eCHybridCookieStoreConfig2 = C0O3Z.LIZ;
        if (eCHybridCookieStoreConfig2 == null) {
            ECHybridCookieStoreConfig.Companion.getClass();
            return ECHybridCookieStoreConfig.DEFAULT;
        }
        return eCHybridCookieStoreConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mallPrefetch", new BaseStatefulMethod.Provider() { // from class: X.0NGi
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0NHF] */
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                final ?? r0 = new C0NH8() { // from class: X.0NHF
                    @Override // X.C0NH8
                    public final void LIZ(JSONObject params, C0NHA callback) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        String strOptString = params.optString("requestId");
                        C0NHH c0nhh = C0NHH.LIZ;
                        if (strOptString == null) {
                            C0NHH.LIZIZ("", 3, callback, "requestid is null");
                            return;
                        }
                        C0NHK c0nhk = (C0NHK) ((LinkedHashMap) C0NHH.LJ).get(strOptString);
                        if (c0nhk != null) {
                            c0nhk.LIZLLL(Long.valueOf(System.currentTimeMillis()));
                        }
                        Map<String, C0NHI> map = C0NHH.LIZJ;
                        if (map.containsKey(strOptString)) {
                            C0NHI c0nhiRemove = map.remove(strOptString);
                            if (c0nhiRemove == null) {
                                C0NHH.LIZLLL.put(strOptString, callback);
                                return;
                            }
                            int i = c0nhiRemove.LIZIZ;
                            if (i == 1) {
                                c0nhh.LJII(strOptString, c0nhiRemove, callback);
                                return;
                            } else {
                                C0NHH.LIZIZ(strOptString, i, callback, "");
                                return;
                            }
                        }
                        C0NHH.LIZIZ(strOptString, 3, callback, "not find this request id");
                    }
                };
                return new BaseStatefulMethod<JSONObject, Object>(r0) { // from class: X.0NH7
                    public final C0NH8 a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onTerminate() {
                    }

                    {
                        Intrinsics.checkNotNullParameter(r0, "handler");
                        this.a = r0;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0NHA] */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(JSONObject jSONObject, CallContext context) {
                        final JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a.LIZ(params, new C0NH9() { // from class: X.0NHA
                            @Override // X.C0NH9
                            public final void LIZ(JSONObject result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                C0NH7 c0nh7 = this.LIZ;
                                JSONObject jSONObject2 = params;
                                c0nh7.getClass();
                                if (jSONObject2 != null) {
                                    try {
                                        Integer numValueOf = Integer.valueOf(jSONObject2.optInt("jsb_invoke_back_mode", 0));
                                        if (numValueOf != null && numValueOf.intValue() > 0) {
                                            result.putOpt("__jsb_invoke_back_mode", 1);
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.hy.js.mal60", "afla", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                                finishWithRawResult(result);
                            }
                        });
                    }
                };
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            return iECNativeHomeServiceLJIILJJIL.LJIIIIZZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            return iECNativeHomeServiceLJIILJJIL.LJIIIIZZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return AccountService.LIZLLL().userService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            return iECNativeHomeServiceLJIILJJIL.LJIIIIZZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return AccountService.LIZLLL().userService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return C583750MoE.LIZ(AppContextManager.INSTANCE.getApplicationContext(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ec.mallBack", new BaseStatefulMethod.Provider() { // from class: X.0NGj
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new ECBackViewMethod();
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            return iECNativeHomeServiceLJIILJJIL.LJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return SharedPrefHelper.LIZJ(C442650HHg.LIZ(), "theaterCommonDialog");
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.getIHybridHostALogService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        return new DefaultECMallLogger();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.getIHybridHostAppInfo();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        if (iHybridHostABServiceAbService != null) {
            return (Integer) iHybridHostABServiceAbService.getValue("mall_popup_dialog_close_title", 0);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_feed_card_cover_flash_opt", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_image_custom_disk_cache_check_enable", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C589720Mxr c589720Mxr = new C589720Mxr();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_image_custom_disk_cache_config", c589720Mxr)) != 0) {
            c589720Mxr = value;
        }
        return c589720Mxr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_overall_image_custom_disk_cache_enable", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_go_product_detail_animation_opt", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null) {
            return iECHostService.getIECHostLogService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        if (!WindowConstDef.LIZ()) {
            return null;
        }
        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
        return ECFontHelper.LIZIZ("DouyinNumberABC", 600, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        if (!WindowConstDef.LIZ()) {
            return null;
        }
        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
        return ECFontHelper.LIZIZ("DouyinNumberABC", 600, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        KitViewCacheService kitViewCacheService;
        ECHybridServiceCenter eCHybridServiceCenter = ECHybridServiceCenter.INSTANCE;
        IECHybridService service = eCHybridServiceCenter.getService(IKitViewCacheService.class);
        if (!(service instanceof KitViewCacheService) || (kitViewCacheService = (KitViewCacheService) service) == null) {
            KitViewCacheService kitViewCacheService2 = new KitViewCacheService();
            eCHybridServiceCenter.registerService(IKitViewCacheService.class, kitViewCacheService2);
            return kitViewCacheService2;
        }
        return kitViewCacheService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        float fLIZ = C623130OPk.LIZ();
        if (fLIZ == 1.0f) {
            return ProfileManager.VERSION;
        }
        if (fLIZ == 1.15f) {
            return "1.15";
        }
        return String.valueOf(fLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        String strTakeIfNotEmpty;
        String listExplainMsgOptConfig = EComABUtils.getListExplainMsgOptConfig();
        if (listExplainMsgOptConfig != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(listExplainMsgOptConfig)) != null) {
            return (C0OVM) JsonUtil.INSTANCE.fromJson(strTakeIfNotEmpty, C0OVM.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new LivePromotionCardArgument.BtmInfo("a1.b3390.c8362.d30754", "", "", "a1.b3390.c8362.d60823", "", "", "", "", "", "", null, false, 3072, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IPromotionUIConfig.Companion.getClass();
        C0OIG c0oigLIZIZ = IPromotionUIConfig.Companion.LIZIZ("{\"bottom_module\":{\"layout\":{\"height\":54,\"left_to_left\":\"image_area_module\",\"right_to_right\":\"title\",\"top_margin\":8,\"top_to_bottom\":\"image_area_module\"},\"visibility\":0},\"close_module\":{\"layout\":{\"height\":12,\"right_to_right\":\"title\",\"top_to_top\":\"title\",\"width\":12},\"visibility\":1},\"image_area_bottom_tip\":{\"layout\":{\"bottom_margin\":8,\"bottom_to_bottom\":\"image_area_module\",\"height\":24,\"left_to_left\":\"image_area_module\",\"right_to_right\":\"image_area_module\"},\"visibility\":0},\"image_area_module\":{\"layout\":{\"height\":104,\"left_margin\":8,\"left_to_left\":\"parent\",\"top_margin\":12,\"top_to_bottom\":\"top_module\",\"width\":104},\"visibility\":0},\"info_area_module\":{\"layout\":{\"height\":-2,\"left_to_left\":\"title\",\"right_to_right\":\"title\",\"top_margin\":2,\"top_to_bottom\":\"title\"},\"visibility\":0},\"parent\":{\"layout\":{\"bottom_padding\":12,\"height\":-2,\"left_margin\":8,\"right_margin\":8,\"width\":-1},\"visibility\":0},\"button_area_module\":{\"layout\":{\"height\":30},\"design\":{\"radius\":[15,15,15,15]}},\"buy_module\":{\"design\":{\"font_size\":13}},\"price_area_module\":{\"layout\":{\"bottom_to_bottom\":\"image_area_module\",\"height\":-2,\"left_to_left\":\"title\",\"right_margin\":12,\"right_to_left\":\"button_area_module\"},\"visibility\":0},\"title\":{\"design\":{\"font_color\":\"#FF161823\",\"font_size\":14,\"font_weight\":500},\"layout\":{\"height\":-2,\"left_margin\":12,\"left_to_right\":\"image_area_module\",\"right_margin\":8,\"right_to_right\":\"parent\",\"top_to_top\":\"image_area_module\"},\"visibility\":0},\"top_module\":{\"layout\":{\"height\":-2,\"left_to_left\":\"parent\",\"right_to_right\":\"parent\",\"top_to_top\":\"parent\"},\"visibility\":0},\"image_area_explaining_bar_tip\":{\"design\":{\"font_weight\":500,\"font_color\":\"#FFFFFFFF\",\"font_size\":12}},\"image_area_explaining_bar\":{\"design\":{\"bg_color\":\"#D9FF3344\"}},\"price_area_integer_module\":{\"design\":{\"font_size\":17,\"font_color\":\"#FFFF3344\"}},\"price_area_decimal_module\":{\"design\":{\"font_size\":12}},\"price_area_yuan_module\":{\"design\":{\"font_size\":14}},\"price_area_prefix_module\":{\"design\":{\"font_size\":10}},\"price_area_suffix_module\":{\"design\":{\"font_size\":10}},\"origin_price_area_integer_module\":{\"design\":{\"font_size\":10,\"font_color\":\"#57161823\"}},\"origin_price_area_decimal_module\":{\"design\":{\"font_size\":10}},\"origin_price_area_yuan_module\":{\"design\":{\"font_size\":10}},\"origin_price_area_prefix_module\":{\"design\":{\"font_size\":10}},\"origin_price_area_suffix_module\":{\"design\":{\"font_size\":10}},\"desc_price_area_module\":{\"design\":{\"font_size\":10,\"font_color\":\"#73161823\"}}}");
        if (c0oigLIZIZ == null) {
            return new C0OIG(MapsKt__MapsKt.emptyMap());
        }
        return c0oigLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IPromotionUIConfig.Companion.getClass();
        C0OIG c0oigLIZIZ = IPromotionUIConfig.Companion.LIZIZ("{\"bottom_module\":{\"layout\":{\"height\":-2,\"left_to_left\":\"card_module\",\"right_to_right\":\"card_module\",\"top_margin\":8,\"top_to_bottom\":\"image_area_module\"},\"visibility\":0},\"close_module\":{\"layout\":{\"height\":12,\"right_to_right\":\"title\",\"top_to_top\":\"title\",\"width\":12},\"visibility\":1},\"image_area_bottom_tip\":{\"layout\":{\"bottom_margin\":8,\"bottom_to_bottom\":\"image_area_module\",\"height\":24,\"left_to_left\":\"image_area_module\",\"right_to_right\":\"image_area_module\"},\"visibility\":0},\"image_area_module\":{\"layout\":{\"height\":104,\"left_margin\":8,\"left_to_left\":\"parent\",\"top_to_top\":\"parent\",\"top_margin\":12,\"width\":104},\"visibility\":0},\"info_area_module\":{\"layout\":{\"height\":-2,\"left_to_left\":\"title\",\"right_to_right\":\"title\",\"top_margin\":2,\"top_to_bottom\":\"title\"},\"visibility\":0},\"parent\":{\"layout\":{\"bottom_padding\":12,\"height\":-2,\"left_margin\":8,\"right_margin\":8,\"width\":-1},\"visibility\":0},\"button_area_module\":{\"layout\":{\"height\":30},\"design\":{\"radius\":[15,15,15,15]}},\"buy_module\":{\"design\":{\"font_size\":13}},\"price_area_module\":{\"layout\":{\"bottom_to_bottom\":\"image_area_module\",\"height\":-2,\"left_to_left\":\"title\",\"right_margin\":12,\"right_to_left\":\"button_area_module\"},\"visibility\":0},\"title\":{\"design\":{\"font_color\":\"#FF161823\",\"font_size\":14,\"font_weight\":500},\"layout\":{\"height\":-2,\"left_margin\":8,\"left_to_right\":\"image_area_module\",\"right_margin\":8,\"right_to_right\":\"parent\",\"top_to_top\":\"image_area_module\"},\"visibility\":0},\"image_area_explaining_bar_tip\":{\"design\":{\"font_weight\":500,\"font_color\":\"#FFFFFFFF\",\"font_size\":12}},\"image_area_explaining_bar\":{\"layout\":{\"width\":-1,\"height\":21,\"bottom_to_bottom\":\"parent\"},\"design\":{\"bg_color\":\"#D9FF3344\"}},\"image_area_index\":{\"design\":{\"bg_color\":\"#73161823\"}},\"price_area_integer_module\":{\"design\":{\"font_size\":17,\"font_color\":\"#FFFF3344\"}},\"price_area_decimal_module\":{\"design\":{\"font_size\":12}},\"price_area_yuan_module\":{\"design\":{\"font_size\":14}},\"price_area_prefix_module\":{\"design\":{\"font_size\":10}},\"price_area_suffix_module\":{\"design\":{\"font_size\":10}},\"origin_price_area_integer_module\":{\"design\":{\"font_size\":10,\"font_color\":\"#57161823\"}},\"origin_price_area_decimal_module\":{\"design\":{\"font_size\":10}},\"origin_price_area_yuan_module\":{\"design\":{\"font_size\":10}},\"origin_price_area_prefix_module\":{\"design\":{\"font_size\":10}},\"origin_price_area_suffix_module\":{\"design\":{\"font_size\":10}},\"desc_price_area_module\":{\"design\":{\"font_size\":10,\"font_color\":\"#73161823\"}}}");
        if (c0oigLIZIZ == null) {
            return new C0OIG(MapsKt__MapsKt.emptyMap());
        }
        return c0oigLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z;
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_LARGE_MODE() && C623130OPk.LIZ() > 1.0f) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        String ec_live_card_style_config = LiveSettingKeys.getEC_LIVE_CARD_STYLE_CONFIG();
        if (ec_live_card_style_config.length() <= 0 && 0 == 0) {
            return null;
        }
        return StringExtensionsKt.toJSONObjectOrNull(ec_live_card_style_config);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null) {
            return iECHostService.getECHostDeviceInfoService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C0OS1 c0os1 = C0OS0.LIZ;
        ECLiveEventHelper eCLiveEventHelper = ECLiveEventHelper.LIZ;
        return C0OS0.LIZ((C624810OVw) ECLiveEventHelper.LJIIIZ.getValue(), null, DefaultPromotionSimpleSku.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECLiveDegradeHelper.LIZ.getClass();
        return Integer.valueOf(ECLiveDegradeHelper.LIZ(ECLiveDegradeHelper.LIZIZ().getEnableHotAtmosphereDegrade(), "hot_atmosphere_degrade"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECLiveDegradeHelper.LIZ.getClass();
        return Integer.valueOf(ECLiveDegradeHelper.LIZ(ECLiveDegradeHelper.LIZIZ().getEnableHotAtmosphereDegrade(), "hot_atmosphere_degrade"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z;
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_LARGE_MODE() && C623130OPk.LIZ() > 1.0f) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ECMallPopupRenderOptConfig eCMallPopupRenderOptConfig = new ECMallPopupRenderOptConfig();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_popup_render_opt_config", eCMallPopupRenderOptConfig)) != 0) {
            eCMallPopupRenderOptConfig = value;
        }
        return eCMallPopupRenderOptConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_gyl_memory_leak_fix", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_request_params_pass_through", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("inner_feed_to_fullscreen_scroll_count", num)) != 0) {
            num = value;
        }
        return num;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C584490MpQ.LIZ.getClass();
        boolean z = true;
        if (C584490MpQ.LIZ("fix_ec_mall_load_more_disappear") != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null) {
            return (IVerseService) serviceManager.getService(IVerseService.class);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ECMallFeedDataReuseConfig eCMallFeedDataReuseConfig = new ECMallFeedDataReuseConfig();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_data_reuse_config", eCMallFeedDataReuseConfig)) != 0) {
            eCMallFeedDataReuseConfig = value;
        }
        return eCMallFeedDataReuseConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        KitViewCacheService kitViewCacheService;
        ECHybridServiceCenter eCHybridServiceCenter = ECHybridServiceCenter.INSTANCE;
        IECHybridService service = eCHybridServiceCenter.getService(IKitViewCacheService.class);
        if (!(service instanceof KitViewCacheService) || (kitViewCacheService = (KitViewCacheService) service) == null) {
            KitViewCacheService kitViewCacheService2 = new KitViewCacheService();
            eCHybridServiceCenter.registerService(IKitViewCacheService.class, kitViewCacheService2);
            return kitViewCacheService2;
        }
        return kitViewCacheService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ECMallFeedSplitRenderConfig eCMallFeedSplitRenderConfig = new ECMallFeedSplitRenderConfig();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_split_render_config", eCMallFeedSplitRenderConfig)) != 0) {
            eCMallFeedSplitRenderConfig = value;
        }
        return eCMallFeedSplitRenderConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_gyl_memory_leak_fix", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_gyl_remove_animation_fix", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C584490MpQ.LIZ.getClass();
        boolean z = true;
        if (C584490MpQ.LIZ("mall_na_product_expend_touch") != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_product_card_animation_high_pixel", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        Object obj = "";
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_card_animation_page_name", "")) != null) {
            obj = value;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_enable_fold_config", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_equity_visible", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        Object obj = "";
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_live_ad_color", "")) != null) {
            obj = value;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_live_animation_opt", num)) != 0) {
            num = value;
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_gyl_memory_leak_fix", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        Object obj = "";
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_card_animation_page_name", "")) != null) {
            obj = value;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_enable_fold_config", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        Object obj = "";
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_video_card_enter_detail_opt_black_page", "")) != null) {
            obj = value;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_gyl_memory_leak_fix", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_video_card_mute_need_replay", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_video_animation_opt", num)) != 0) {
            num = value;
        }
        return num;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null) {
            return (IVerseService) serviceManager.getService(IVerseService.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        String strLIZIZ = NativeMallGeckoHelper.LIZ.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hybrid://lynxview?biz_tag=ec_shop&enable_code_cache=1&enable_js_runtime=true&enable_memory_cache=1&scene_tag=ec_shop_follow_tab_follow_tab_boundary&surl=https%3A%2F%2Flf-ecom-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fecom%2Flynx%2F");
        sb.append(strLIZIZ);
        sb.append("%2Fcards%2Ftest_card%2Ffollow_tab_boundary%2Ftemplate.js&use_ecom_image=1");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        String strLIZIZ = NativeMallGeckoHelper.LIZ.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hybrid://lynxview?biz_tag=ec_shop&enable_code_cache=1&enable_js_runtime=true&enable_memory_cache=1&scene_tag=ec_shop_follow_tab_follow_tab_boundary&surl=https%3A%2F%2Flf-ecom-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fecom%2Flynx%2F");
        sb.append(strLIZIZ);
        sb.append("%2Fcards%2Ftest_card%2Ffollow_tab_boundary%2Ftemplate.js&use_ecom_image=1");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_image_prefetch_opt", num)) != 0) {
            num = value;
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_data_engine_release_on_user_changed", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null) {
            return (IVerseService) serviceManager.getService(IVerseService.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C584490MpQ.LIZ.getClass();
        boolean z = true;
        if (C584490MpQ.LIZ("mall_gyl_repeat_monitor") != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        if (iHybridHostABServiceAbService != null) {
            return (C584210Moy) iHybridHostABServiceAbService.getValue("mall_list_engine_opt", new C584210Moy(null, null, null, null, null, null, null, null));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        Object obj = "xtab_homepage";
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_homepage_service_page_name", "xtab_homepage")) != null) {
            obj = value;
        }
        return (String) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$352(kotlin.jvm.internal.AFLambdaS311S0000000_14 r1) {
        /*
            X.0Fmd r0 = com.bytedance.android.shopping.mall.opt.MallOptUtil.LJ()
            java.lang.Integer r0 = r0.LIZJ()
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L16:
            r1 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$352(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$353(kotlin.jvm.internal.AFLambdaS311S0000000_14 r1) {
        /*
            X.0Fmd r0 = com.bytedance.android.shopping.mall.opt.MallOptUtil.LJ()
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L16:
            r1 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$353(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        GeckoGlobalConfig.ENVType env;
        boolean z;
        GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
        if (globalConfig != null) {
            env = globalConfig.getEnv();
        } else {
            env = null;
        }
        if (env == GeckoGlobalConfig.ENVType.PROD) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECEventCenterService.class, false);
        if (serviceFromMap != null) {
            return (IECEventCenterService) serviceFromMap;
        }
        return ECEventCenterSerivceDefaultImpl.LJIIIIZZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_clear_event_interval", num)) != 0) {
            num = value;
        }
        return num;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C602190Ncs c602190NcsLJFF = ECStoreSettings.LJFF();
        if (c602190NcsLJFF == null) {
            return new C602190Ncs(5000L, PageSessionHandleDelay.DEFAULT, 500L);
        }
        return c602190NcsLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IECGeckoHostService iECHostGeckoService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostGeckoService();
        if (iECHostGeckoService != null) {
            iECHostGeckoService.downDefaultStoreChannels();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        EventBusWrapper.post(new ECOpenShopEvent(TabEnum.PRODUCT_TAB.getType(), null, null, true, null, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).isPad());
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        try {
            return C0NWG.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.fac.WindowDynamicHolderFactory$currentEnabledDynamicTypes$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IEcomcsIMServiceApi iEcomcsIMServiceApiLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEcomcsIMServiceApi.class, false);
        if (serviceFromMap != null) {
            iEcomcsIMServiceApiLIZLLL = (IEcomcsIMServiceApi) serviceFromMap;
        } else {
            iEcomcsIMServiceApiLIZLLL = EcomcsIMServiceImpl.LIZLLL();
        }
        return iEcomcsIMServiceApiLIZLLL.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ABManager aBManager = ABManager.getInstance();
        C08EO c08eo = ECLiveWindWaneAB.LIZ;
        C08EO c08eo2 = (C08EO) aBManager.getValueSafely(true, "show_live_windwane_expteriment", 31744, C08EO.class, c08eo);
        if (c08eo2 == null) {
            C08EO c08eo3 = ECLiveWindWaneAB.LIZ;
            return c08eo;
        }
        return c08eo2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_mall_preload_executor_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ies_pdp_optimize_q3_batch_2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECVideoDetailService.class, false);
        if (serviceFromMap != null) {
            return (IECVideoDetailService) serviceFromMap;
        }
        return ECVideoDetailServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ec_hybrid_cookie_store_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        GiftListSnapAlignHelper giftListSnapAlignHelper = new GiftListSnapAlignHelper();
        giftListSnapAlignHelper.LIZ(new ALambdaS29S0001000_14(11, 21));
        return giftListSnapAlignHelper;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C592460N5l.LIZ.getClass();
        return Boolean.valueOf(C592460N5l.LIZ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z;
        ECLiveBoxOptimize.LIZ.getClass();
        if (((Number) ECLiveBoxOptimize.LIZIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECLiveBoxOptimize.LIZ.getClass();
        boolean z = true;
        if (((Number) ECLiveBoxOptimize.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z;
        ECLiveBoxOptimize.LIZ.getClass();
        if (((Number) ECLiveBoxOptimize.LIZIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ECLiveBoxOptimize.LIZ.getClass();
        boolean z = true;
        if (((Number) ECLiveBoxOptimize.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        if (iHybridHostABServiceAbService == null) {
            return null;
        }
        return (C592360N5b) iHybridHostABServiceAbService.getValue("mall_share_js_context", new C592360N5b(null, MallLynxGroupLevel.SHARE_DATA.getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_lynx_init_report", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mall_layout_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C588210MvQ c588210MvQLIZ;
        C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
        C588060MvB c588060MvBIx = null;
        if (c0n68LIZJ != null) {
            c588060MvBIx = c0n68LIZJ.ix();
        }
        if ((c588060MvBIx instanceof C588060MvB) && c588060MvBIx != null && (c588210MvQLIZ = c588060MvBIx.LIZ()) != null) {
            c588210MvQLIZ.onRefresh();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z = C01ZB.LIZ;
        if (C01ZB.LIZJ) {
            return new TabUIConfig(16);
        }
        return new TabUIConfig(14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C592460N5l.LIZ.getClass();
        return Boolean.valueOf(C592460N5l.LIZ().LJIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z;
        if (ECHybridDataEngine.LJIJJ.getValue().intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        MallSkinInfoConfig mallDefaultDarkDataConfig;
        String backgroundUrl;
        MallTabIconConfig mallTabIconConfig = C616680O0p.LIZ;
        MallTabIconConfig mallTabIconConfig2 = C616680O0p.LIZ;
        if (mallTabIconConfig2 == null || (mallDefaultDarkDataConfig = mallTabIconConfig2.getMallDefaultDarkDataConfig()) == null || (backgroundUrl = mallDefaultDarkDataConfig.getBackgroundUrl()) == null) {
            return "https://p6-piu.byteimg.com/tos-cn-i-8jisjyls3a/d7ee36382e584ceea24b6f79d64dc8d0~tplv-8jisjyls3a-3:0:0:q75.png";
        }
        return backgroundUrl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C0NFU.LIZ.getClass();
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mall_remove_verify_class", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_mall_preload_reentrant_opt", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_gecko_lock_opt", num)) != 0) {
            num = value;
        }
        return num;
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        if (C612880Nu7.LIZIZ == null) {
            C612880Nu7.LIZIZ = (ECMallBackRefreshConfig) ABManager.getInstance().getValueSafely(true, "ecom_order_homepage_mall_back_refresh_config", 31744, ECMallBackRefreshConfig.class, C612880Nu7.LIZ);
        }
        ECMallBackRefreshConfig eCMallBackRefreshConfig = C612880Nu7.LIZIZ;
        if (eCMallBackRefreshConfig == null) {
            return C612880Nu7.LIZ;
        }
        return eCMallBackRefreshConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMallHomepageService.class, false);
        if (serviceFromMap != null) {
            return (IMallHomepageService) serviceFromMap;
        }
        return new MallHomepageService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MallGraySetting mallGraySetting = MallGraySetting.LIZ;
        return (C2061407vd) settingsManager.getValueSafely("mall_gray_filter", C2061407vd.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECVideoDetailService.class, false);
        if (serviceFromMap != null) {
            return (IECVideoDetailService) serviceFromMap;
        }
        return ECVideoDetailServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Long.valueOf(SettingsManager.getInstance().getIntValue("follow_red_point_timed_settings", -1) * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pdp_perf_preload_task_scatter_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ShoppingMallOptExperiment", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setColor(0);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setColor(0);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Integer.valueOf(C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0706de));
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "drag_exit_card_loc_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_edit_creation_new_custom_tag", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        C0OC6 c0oc6 = new C0OC6();
        c0oc6.a = 0.0f;
        c0oc6.b = 0.0f;
        c0oc6.c.setColor(0);
        return c0oc6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"play", "pause", "ended", "error", "loading", "timeupdate", "recallvideo"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        InterfaceC591810N2y iHybridHostNetService;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostNetService = iHybridHostServiceObtainECHostService.getIHybridHostNetService()) != null) {
            return iHybridHostNetService.getChunkThreadPriority();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_use_fusion_api", num)) != 0) {
            num = value;
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_network_task_max_waiting_times", numValueOf)) != 0) {
            numValueOf = value;
        }
        return numValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Long l = 30L;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_network_task_waiting_interval", l)) != 0) {
            l = value;
        }
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_chunked_api_callback_order_opt", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_legou_prefetch_callback_in_main_experiment", num)) != 0) {
            num = value;
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ecom_api_fetch_count_opt", num)) != 0) {
            num = value;
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_api_prefetch_opt", num)) != 0) {
            num = value;
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_first_screen_api_opt", num)) != 0) {
            num = value;
        }
        return num;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        if (!ECHybridItemDataShrinkHelper.LJII) {
            Single.fromCallable(new Callable() { // from class: X.0MxU
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C5643021u.LIZIZ((ECHybridItemDataShrinkHelper$Companion$deleteInvalidRepoIfNeedOnce$1$1$1) new Function0<Unit>() { // from class: com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper$Companion$deleteInvalidRepoIfNeedOnce$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            IECHybridKevaService iECHybridKevaServiceLIZIZ;
                            long jLongValue;
                            Long l;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECHybridKevaService.class, false);
                            if (serviceFromMap != null) {
                                iECHybridKevaServiceLIZIZ = (IECHybridKevaService) serviceFromMap;
                            } else {
                                iECHybridKevaServiceLIZIZ = ECHybridKevaServiceImpl.LIZIZ();
                            }
                            if (iECHybridKevaServiceLIZIZ != null) {
                                Keva keva = ECHybridItemDataShrinkHelper.LJI;
                                Intrinsics.checkNotNullExpressionValue(keva, "access$getGenerateTimestampRepo$cp(...)");
                                iECHybridKevaServiceLIZIZ.LIZ(keva, linkedHashMap);
                            }
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                if (StringsKt__StringsJVMKt.startsWith$default((String) entry.getKey(), "ec_hybrid_item_data_repo_of_", false, 2, null) && (entry.getValue() instanceof Long)) {
                                    Object value = entry.getValue();
                                    if ((value instanceof Long) && (l = (Long) value) != null) {
                                        jLongValue = l.longValue();
                                    } else {
                                        jLongValue = Long.MAX_VALUE;
                                    }
                                    if (jLongValue < ECHybridItemDataShrinkHelper.LJFF) {
                                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                            Iterator it = linkedHashMap2.entrySet().iterator();
                            while (it.hasNext()) {
                                linkedHashSet.add(((Map.Entry) it.next()).getKey());
                            }
                            ECHybridItemDataShrinkHelper.Companion companion = ECHybridItemDataShrinkHelper.LIZLLL;
                            AFLambdaS427S0000000_14 aFLambdaS427S0000000_14 = AFLambdaS427S0000000_14.get$arr$(0);
                            companion.getClass();
                            ECHybridItemDataShrinkHelper.Companion.LIZIZ(linkedHashSet, aFLambdaS427S0000000_14);
                            ECHybridItemDataShrinkHelper.LJII = true;
                            return Unit.INSTANCE;
                        }
                    });
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ECHybridItemDataShrinkConfig eCHybridItemDataShrinkConfig = new ECHybridItemDataShrinkConfig();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_item_data_shrink_config", eCHybridItemDataShrinkConfig)) != 0) {
            eCHybridItemDataShrinkConfig = value;
        }
        return eCHybridItemDataShrinkConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_list_skip_cached_callback_enable", bool)) != 0) {
            bool = value;
        }
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("autoplay_avoid_activity_card", num)) != 0) {
            num = value;
        }
        return num;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(Intrinsics.areEqual(HybridAppInfoService.INSTANCE.getAppId(), "8662"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return Boolean.valueOf(Intrinsics.areEqual(HybridAppInfoService.INSTANCE.getAppId(), "35"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        ((Boolean) ShopWindowConstDef.LIZ.getValue()).booleanValue();
        ECStoreSettings.LIZJ.getValue();
        ECStoreSettings.LIZLLL.getValue();
        ECStoreSettings.LIZ.getValue();
        ECStoreSettings.LIZIZ.getValue();
        new AbstractViewOnClickListenerC324150CgU() { // from class: X.0NVj
            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object shopSetting = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting = OptSettingManager.getShopSetting("ec_shop_action_events", ExperimentEntityUtiilKt.setting("ec_shop_action_events", C025G.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_action_events", C025G.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ECStoreSettings$EC_SHOP_ACTION_EVENTS_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C025G) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object shopSetting = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting = OptSettingManager.getShopSetting("ec_shop_product_list_pitaya_config", ExperimentEntityUtiilKt.setting("ec_shop_product_list_pitaya_config", C600330NZs.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_product_list_pitaya_config", C600330NZs.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ECStoreSettings$PRODUCT_LIST_PITAYA_CONFIG_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C600330NZs) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        WindowViewFactory.WindowViewHandler.LIZ.getClass();
        for (final String str : WindowViewFactory.WindowViewHandler.LIZIZ) {
            WindowViewFactory.WindowViewHandler.LIZ.getClass();
            linkedHashMap.put(str, new Function6<String, String, C0O1Z, JsonObject, List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>>, AbstractC616910O1m, UIViewGroup<? extends ViewGroup, ? extends ViewGroup.LayoutParams, ? extends ViewGroup.LayoutParams, ?>>() { // from class: com.bytedance.android.ec.window.base.dynamicview.common.WindowViewFactory$WindowViewHandler$makeDynamicGroupMaker$elementCreator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(6);
                }

                @Override // kotlin.jvm.functions.Function6
                public /* bridge */ /* synthetic */ UIViewGroup<? extends ViewGroup, ? extends ViewGroup.LayoutParams, ? extends ViewGroup.LayoutParams, ?> invoke(String str2, String str3, C0O1Z c0o1z, JsonObject jsonObject, List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>> list, AbstractC616910O1m abstractC616910O1m) {
                    String uniqueId = str2;
                    String scene = str3;
                    C0O1Z uiParam = c0o1z;
                    JsonObject jsonObject2 = jsonObject;
                    List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>> children = list;
                    AbstractC616910O1m abstractC616910O1m2 = abstractC616910O1m;
                    Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(uiParam, "uiParam");
                    Intrinsics.checkNotNullParameter(children, "children");
                    if (Intrinsics.areEqual(str, "ratio_modifiable_frame_group")) {
                        int iLIZ = C611810NsO.LIZ(scene, uniqueId);
                        WindowViewFactory.WindowViewHandler.LIZ.getClass();
                        InterfaceC616940O1p interfaceC616940O1pLIZIZ = ViewHandler.LIZIZ(abstractC616910O1m2);
                        Intrinsics.checkNotNull(interfaceC616940O1pLIZIZ, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.dynamicview.virtualview.LayoutParamFiller<android.view.ViewGroup.LayoutParams, kotlin.Any>");
                        return new RatioModifiableFrameGroupViewElement(uniqueId, uiParam, jsonObject2, iLIZ, interfaceC616940O1pLIZIZ, children);
                    }
                    int iLIZ2 = C611810NsO.LIZ(scene, uniqueId);
                    WindowViewFactory.WindowViewHandler.LIZ.getClass();
                    InterfaceC616940O1p interfaceC616940O1pLIZIZ2 = ViewHandler.LIZIZ(abstractC616910O1m2);
                    Intrinsics.checkNotNull(interfaceC616940O1pLIZIZ2, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.dynamicview.virtualview.LayoutParamFiller<android.view.ViewGroup.LayoutParams, kotlin.Any>");
                    return new FrameGroupViewElement(uniqueId, uiParam, jsonObject2, iLIZ2, interfaceC616940O1pLIZIZ2, children);
                }
            });
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CommonViewFactory.CommonViewHandler.LIZ.getClass();
        for (final String str : CommonViewFactory.LJ) {
            CommonViewFactory.CommonViewHandler.LIZ.getClass();
            linkedHashMap.put(str, new Function6<String, String, C0O1Z, JsonObject, List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>>, AbstractC616910O1m, UIViewGroup<? extends ViewGroup, ? extends ViewGroup.LayoutParams, ? extends ViewGroup.LayoutParams, ?>>() { // from class: com.bytedance.android.ec.window.base.dynamicview.provider.CommonViewFactory$CommonViewHandler$makeDynamicGroupMaker$elementCreator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(6);
                }

                @Override // kotlin.jvm.functions.Function6
                public /* bridge */ /* synthetic */ UIViewGroup<? extends ViewGroup, ? extends ViewGroup.LayoutParams, ? extends ViewGroup.LayoutParams, ?> invoke(String str2, String str3, C0O1Z c0o1z, JsonObject jsonObject, List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>> list, AbstractC616910O1m abstractC616910O1m) {
                    String uniqueId = str2;
                    String scene = str3;
                    C0O1Z uiParam = c0o1z;
                    JsonObject jsonObject2 = jsonObject;
                    List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>> children = list;
                    AbstractC616910O1m abstractC616910O1m2 = abstractC616910O1m;
                    Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(uiParam, "uiParam");
                    Intrinsics.checkNotNullParameter(children, "children");
                    String str4 = str;
                    int iHashCode = str4.hashCode();
                    if (iHashCode != -788408931) {
                        if (iHashCode != 192183597) {
                            if (iHashCode == 1512257765 && str4.equals("linear_group")) {
                                CommonViewFactory.CommonViewHandler.LIZ.getClass();
                                InterfaceC616940O1p interfaceC616940O1pLIZIZ = ViewHandler.LIZIZ(abstractC616910O1m2);
                                int iLIZ = C611810NsO.LIZ(scene, uniqueId);
                                Intrinsics.checkNotNull(interfaceC616940O1pLIZIZ, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.dynamicview.virtualview.LayoutParamFiller<android.view.ViewGroup.LayoutParams, kotlin.Any>");
                                Intrinsics.checkNotNull(children, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewElement<out android.view.View, androidx.constraintlayout.widget.ConstraintLayout.LayoutParams>>");
                                return new LinearGroupViewElement(uniqueId, uiParam, jsonObject2, iLIZ, interfaceC616940O1pLIZIZ, children);
                            }
                        } else if (str4.equals("frame_group")) {
                            CommonViewFactory.CommonViewHandler.LIZ.getClass();
                            InterfaceC616940O1p interfaceC616940O1pLIZIZ2 = ViewHandler.LIZIZ(abstractC616910O1m2);
                            int iLIZ2 = C611810NsO.LIZ(scene, uniqueId);
                            Intrinsics.checkNotNull(interfaceC616940O1pLIZIZ2, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.dynamicview.virtualview.LayoutParamFiller<android.view.ViewGroup.LayoutParams, kotlin.Any>");
                            Intrinsics.checkNotNull(children, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewElement<out android.view.View, android.widget.FrameLayout.LayoutParams>>");
                            return new FrameGroupViewElement(uniqueId, uiParam, jsonObject2, iLIZ2, interfaceC616940O1pLIZIZ2, children);
                        }
                    } else if (str4.equals("constraint_group")) {
                        CommonViewFactory.CommonViewHandler.LIZ.getClass();
                        InterfaceC616940O1p interfaceC616940O1pLIZIZ3 = ViewHandler.LIZIZ(abstractC616910O1m2);
                        int iLIZ3 = C611810NsO.LIZ(scene, uniqueId);
                        Intrinsics.checkNotNull(interfaceC616940O1pLIZIZ3, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.dynamicview.virtualview.LayoutParamFiller<android.view.ViewGroup.LayoutParams, kotlin.Any>");
                        Intrinsics.checkNotNull(children, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewElement<out android.view.View, androidx.constraintlayout.widget.ConstraintLayout.LayoutParams>>");
                        return new ConstraintGroupViewElement(uniqueId, uiParam, jsonObject2, iLIZ3, interfaceC616940O1pLIZIZ3, children);
                    }
                    CommonViewFactory.CommonViewHandler commonViewHandler = CommonViewFactory.CommonViewHandler.LIZ;
                    C0O1G c0o1g = C0O1G.LIZ;
                    commonViewHandler.getClass();
                    int iLIZ4 = C611810NsO.LIZ(scene, uniqueId);
                    Intrinsics.checkNotNull(c0o1g, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.dynamicview.virtualview.LayoutParamFiller<android.view.ViewGroup.LayoutParams, kotlin.Any>");
                    Intrinsics.checkNotNull(children, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewElement<out android.view.View, android.widget.FrameLayout.LayoutParams>>");
                    return new FrameGroupViewElement(uniqueId, uiParam, jsonObject2, iLIZ4, c0o1g, children);
                }
            });
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object shopSetting = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting = OptSettingManager.getShopSetting("ec_shop_action_events", ExperimentEntityUtiilKt.setting("ec_shop_action_events", C025E.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_action_events", C025E.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.set.ECWindowSettings$EC_SHOP_ACTION_EVENTS_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C025E) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object shopSetting = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting = OptSettingManager.getShopSetting("ec_shop_product_list_pitaya_config", ExperimentEntityUtiilKt.setting("ec_shop_product_list_pitaya_config", C600340NZt.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_product_list_pitaya_config", C600340NZt.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.set.ECWindowSettings$PRODUCT_LIST_PITAYA_CONFIG_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C600340NZt) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Lazy lazy = ECLiveDynamicLayoutHelper.LIZ;
        try {
            String strLiveListHeaderLayoutConfig = EComABUtils.liveListHeaderLayoutConfig();
            if (strLiveListHeaderLayoutConfig == null || strLiveListHeaderLayoutConfig.length() == 0) {
                ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag("ECLiveDynamicLayoutHelper"), "Can't get the layout parameters from dolphin for the list header! Use local default parameters.", null, 2, null);
                strLiveListHeaderLayoutConfig = "{\"layout_params\":[{\"elements\":[{\"name\":\"entry\",\"styles\":{\"center_y\":\"shop_info\",\"right_margin\":12,\"right_to_right\":\"parent\"}},{\"name\":\"shop_info\",\"styles\":{\"bottom_padding\":10,\"bottom_to_bottom\":\"parent\",\"height\":64,\"left_padding\":12,\"left_to_left\":\"parent\",\"right_padding\":16,\"right_to_left\":\"entry\",\"top_padding\":10,\"top_to_top\":\"parent\"}}],\"layout_height\":64,\"style\":0},{\"elements\":[{\"name\":\"entry\",\"styles\":{\"center_y\":\"parent\",\"right_margin\":16,\"right_to_right\":\"parent\"}},{\"name\":\"shop_info\",\"styles\":{\"bottom_padding\":10,\"bottom_to_bottom\":\"parent\",\"height\":60,\"left_padding\":12,\"left_to_left\":\"parent\",\"right_padding\":16,\"right_to_left\":\"entry\",\"top_padding\":10,\"top_to_top\":\"parent\"}}],\"layout_height\":60,\"style\":4},{\"elements\":[{\"name\":\"entry\",\"styles\":{\"center_y\":\"parent\",\"right_margin\":16,\"right_to_right\":\"parent\"}},{\"name\":\"shop_avatar\",\"styles\":{\"height\":40,\"left_margin\":16,\"left_to_left\":\"parent\",\"right_margin\":12,\"right_to_left\":\"search_bar\",\"top_margin\":7,\"top_to_top\":\"parent\"}},{\"name\":\"search_bar\",\"styles\":{\"center_y\":\"parent\",\"height\":32,\"left_margin\":68,\"left_to_left\":\"parent\",\"right_margin\":16,\"right_to_left\":\"entry\"}},{\"name\":\"shop_info\",\"styles\":{\"bottom_padding\":10,\"bottom_to_bottom\":\"parent\",\"height\":52,\"left_padding\":12,\"left_to_left\":\"parent\",\"right_padding\":16,\"right_to_left\":\"entry\",\"top_padding\":10,\"top_to_top\":\"parent\"}}],\"layout_height\":52,\"style\":5},{\"elements\":[{\"name\":\"entry\",\"styles\":{\"center_y\":\"parent\",\"right_margin\":16,\"right_to_right\":\"parent\"}},{\"name\":\"search_bar\",\"styles\":{\"height\":32,\"center_y\":\"parent\",\"left_margin\":16,\"left_to_left\":\"parent\",\"right_margin\":16,\"right_to_left\":\"entry\"}},{\"name\":\"shop_info\",\"styles\":{\"bottom_padding\":10,\"bottom_to_bottom\":\"parent\",\"height\":48,\"left_padding\":12,\"left_to_left\":\"parent\",\"right_padding\":16,\"right_to_left\":\"entry\",\"top_padding\":10,\"top_to_top\":\"parent\"}}],\"layout_height\":48,\"style\":6}],\"layout_type\":\"constraint\"}";
            }
            return (DynamicLayoutDTO) C19871112iA.LIZ.fromJson(strLiveListHeaderLayoutConfig, DynamicLayoutDTO.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.top5.dy.ecl25", "glihealaycon", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        HashSet hashSet = new HashSet();
        List list = (List) EComABUtils.getLiveSettingValue("ecom_live_scene_id_allow_list", new ArrayList());
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LIZIZ(4));
        ECColorUtils.INSTANCE.getClass();
        gradientDrawable.setColor(ECColorUtils.LIZ("#57FF3344", 0));
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LIZIZ(4));
        ECColorUtils.INSTANCE.getClass();
        gradientDrawable.setColor(ECColorUtils.LIZ("#4D000000", 0));
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        String str = (String) EComABUtils.getLiveSettingValue("live_shopping_degrade_config", "");
        if (str != null) {
            try {
                ECLiveDegradeConfig eCLiveDegradeConfig = (ECLiveDegradeConfig) C19871112iA.LIZ.fromJson(str, ECLiveDegradeConfig.class);
                if (eCLiveDegradeConfig != null) {
                    return eCLiveDegradeConfig;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ECLiveDegradeHelper$degradeConfig$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                return new ECLiveDegradeConfig();
            }
        }
        return new ECLiveDegradeConfig();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_disable_pad_fold_config", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_feed_disable_pad_fold_config");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C586440MsZ c586440MsZ = new C586440MsZ(null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("iesec_mall_request_filter_traffic_params", c586440MsZ)) != 0) {
            c586440MsZ = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("iesec_mall_request_filter_traffic_params");
        sb.append(", Value: ");
        sb.append(c586440MsZ);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c586440MsZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_get_card_position_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_get_card_position_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C586610Msq c586610Msq = new C586610Msq(null, null, null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_subscribed_live_status_config", c586610Msq)) != 0) {
            c586610Msq = value;
        }
        return c586610Msq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("iesec_listkitbff_check_post_back", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("iesec_listkitbff_check_post_back");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_lynx_card_memory_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 16;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_load_more_time_out", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_load_more_time_out");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Float fValueOf = Float.valueOf(1.0f);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_scroll_to_favorite_cell_speed_opt", fValueOf)) != 0) {
            fValueOf = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_scroll_to_favorite_cell_speed_opt");
        sb.append(", Value: ");
        sb.append(fValueOf);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return fValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_list_memory_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ECMallFeedLocalStorageConfig eCMallFeedLocalStorageConfig = new ECMallFeedLocalStorageConfig();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_local_storage_config", eCMallFeedLocalStorageConfig)) != 0) {
            eCMallFeedLocalStorageConfig = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_feed_local_storage_config");
        sb.append(", Value: ");
        sb.append(eCMallFeedLocalStorageConfig);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return eCMallFeedLocalStorageConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        MallSchemaSetting mallSchemaSetting = new MallSchemaSetting();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("na_mall_card_configs", mallSchemaSetting)) != 0) {
            mallSchemaSetting = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("na_mall_card_configs");
        sb.append(", Value: ");
        sb.append(mallSchemaSetting);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return mallSchemaSetting;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_saas_preload_view", linkedHashMap)) != 0) {
            linkedHashMap = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_saas_preload_view");
        sb.append(", Value: ");
        sb.append(linkedHashMap);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        HashMap map = new HashMap();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_preload_config_key_map", map)) != 0) {
            map = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_feed_preload_config_key_map");
        sb.append(", Value: ");
        sb.append(map);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        HashMap map = new HashMap();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_preload_config_key_map", map)) != 0) {
            map = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_feed_preload_config_key_map");
        sb.append(", Value: ");
        sb.append(map);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.AFLambdaS311S0000000_14 r2) {
        /*
            com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService r0 = com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService.INSTANCE
            r0.getClass()
            boolean r0 = com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService.LJIIJJI()
            if (r0 == 0) goto L32
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostService r0 = r0.obtainECHostService()
            if (r0 == 0) goto L24
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService r1 = r0.getHostAB()
            if (r1 == 0) goto L24
            java.lang.String r0 = "ec_mall_legou_builtin_resource_enable"
            java.lang.Object r0 = r1.getValue(r0, r2)
            if (r0 == 0) goto L24
            r2 = r0
        L24:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L32
            r0 = 1
        L2d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L32:
            r0 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$24(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C586130Ms4 c586130Ms4 = new C586130Ms4(null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_gyl_refresh", c586130Ms4)) != 0) {
            c586130Ms4 = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_gyl_refresh");
        sb.append(", Value: ");
        sb.append(c586130Ms4);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c586130Ms4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_open_schema_opt_page", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_open_schema_opt_page");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_open_schema_opt_scene", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_open_schema_opt_scene");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_open_schema_ensure_perf_params", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_open_schema_ensure_perf_params");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_image_request_opt", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_image_request_opt");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_live_play_opt_page", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_live_play_opt_page");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$26(kotlin.jvm.internal.AFLambdaS311S0000000_14 r2) {
        /*
            com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService r0 = com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService.INSTANCE
            r0.getClass()
            boolean r0 = com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService.LJIIJJI()
            if (r0 == 0) goto L32
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostService r0 = r0.obtainECHostService()
            if (r0 == 0) goto L24
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService r1 = r0.getHostAB()
            if (r1 == 0) goto L24
            java.lang.String r0 = "ec_mall_legou_restrict_cdn_version_enable"
            java.lang.Object r0 = r1.getValue(r0, r2)
            if (r0 == 0) goto L24
            r2 = r0
        L24:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L32
            r0 = 1
        L2d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L32:
            r0 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$26(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_get_card_position_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_get_card_position_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 3;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_goto_login_page_num", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_goto_login_page_num");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 5;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_not_login_max_load_more_continuation_fail_count", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_not_login_max_load_more_continuation_fail_count");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 5;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_not_login_max_page_num", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_not_login_max_page_num");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_visibility_strict_check_enable", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_visibility_strict_check_enable");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        Object obj = "";
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_hybrid_monitor_vid", "")) != null) {
            obj = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_hybrid_monitor_vid");
        sb.append(", Value: ");
        sb.append(obj);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        Object obj = "";
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ecom_mall_big_font_enabled", "")) != null) {
            obj = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ecom_mall_big_font_enabled");
        sb.append(", Value: ");
        sb.append(obj);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_lynx_screen_size_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_system_width_pixels_enable", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_feed_system_width_pixels_enable");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_fix_lynx_env_not_ready", num)) != 0) {
            num = value;
        }
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Integer num;
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        boolean z = false;
        if (iHybridHostABServiceAbService != null && (num = (Integer) iHybridHostABServiceAbService.getValue("ecom_mall_live_card_hide_gradient_layer", 0)) != null && num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_lynx_card_jsb_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C584080Mol c584080Mol = new C584080Mol(null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_open_seven_split_screen_condition", c584080Mol)) != 0) {
            c584080Mol = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_open_seven_split_screen_condition");
        sb.append(", Value: ");
        sb.append(c584080Mol);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c584080Mol;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_dynamic_params_use_whiteboard", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_dynamic_params_use_whiteboard");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_filter_na_save", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_filter_na_save");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_anchor_pendant_pending_show_enable", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_anchor_pendant_pending_show_enable");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_anchor_avoid_recycle_enable", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_anchor_avoid_recycle_enable");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_anchor_out_of_screen_enable", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_anchor_out_of_screen_enable");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_preload_lynx_view_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_preload_lynx_view_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_preload_lynx_view_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_preload_lynx_view_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_domain_connect_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ECMallResourcePreloadConfig eCMallResourcePreloadConfig = new ECMallResourcePreloadConfig();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_resource_preload_config", eCMallResourcePreloadConfig)) != 0) {
            eCMallResourcePreloadConfig = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_resource_preload_config");
        sb.append(", Value: ");
        sb.append(eCMallResourcePreloadConfig);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return eCMallResourcePreloadConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0MpI] */
    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Lazy<Boolean> lazy = ECHybridDataEngine.LJIJ;
        if (ECHybridDataEngine.Companion.LIZJ()) {
            Lazy lazy2 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZ(C0NFS.LIZIZ, "ECMallHostService#registerGeckoChangedListener()");
            IECMallHostService iECMallHostServiceLJIIIZ = ECMallHostService.LJIIIZ();
            if (iECMallHostServiceLJIIIZ != 0) {
                iECMallHostServiceLJIIIZ.LIZLLL(new InterfaceC584580MpZ() { // from class: X.0MpI
                    @Override // X.InterfaceC584580MpZ
                    public final void LIZ(Long l, String str) {
                        C5643021u.LIZIZ(new ALambdaS190S1100000_14(str, l, 26));
                    }

                    @Override // X.InterfaceC584580MpZ
                    public final void LIZIZ(Long l, String str) {
                        C5643021u.LIZIZ(new ALambdaS190S1100000_14(str, l, 25));
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        KevaGeckoDataLoader.a.getClass();
        Single.fromCallable(new Callable() { // from class: X.0MpJ
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C5643021u.LIZIZ(AFLambdaS311S0000000_14.get$arr$(66));
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_ai_prefetch_expired_data_reuse", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_ai_prefetch_expired_data_reuse");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C583990Moc c583990Moc = C583990Moc.LIZJ;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_domain_connect_config", c583990Moc)) != 0) {
            c583990Moc = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_domain_connect_config");
        sb.append(", Value: ");
        sb.append(c583990Moc);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c583990Moc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Integer numValueOf = Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_prefetched_image_set_max_size", numValueOf)) != 0) {
            numValueOf = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_prefetched_image_set_max_size");
        sb.append(", Value: ");
        sb.append(numValueOf);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return numValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_chunk_track_data", num)) != 0) {
            num = value;
        }
        if (num.intValue() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_filter_na_save", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_filter_na_save");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$344(kotlin.jvm.internal.AFLambdaS311S0000000_14 r2) {
        /*
            com.bytedance.android.shopping.api.mall.IECMallGeckoService r0 = com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallGeckoService.LIZJ()
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L14
            boolean r0 = r0.LIZ()
            if (r0 != r1) goto L14
        Le:
            r2 = 1
        Lf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L14:
            com.bytedance.geckox.GeckoGlobalManager r0 = com.bytedance.geckox.GeckoGlobalManager.inst()
            com.bytedance.geckox.GeckoGlobalConfig r0 = r0.getGlobalConfig()
            if (r0 == 0) goto L27
            com.bytedance.geckox.GeckoGlobalConfig$ENVType r1 = r0.getEnv()
        L22:
            com.bytedance.geckox.GeckoGlobalConfig$ENVType r0 = com.bytedance.geckox.GeckoGlobalConfig.ENVType.PROD
            if (r1 != r0) goto Lf
            goto Le
        L27:
            r1 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$344(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C01P4 c01p4 = new C01P4(null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_allow_page_card_advance", c01p4)) != 0) {
            c01p4 = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_allow_page_card_advance");
        sb.append(", Value: ");
        sb.append(c01p4);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c01p4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_async_report_event", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_async_report_event");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_async_report_event_black", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_async_report_event_black");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Long l = 0L;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_open_schema_gc_block", l)) != 0) {
            l = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_open_schema_gc_block");
        sb.append(", Value: ");
        sb.append(l);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Long l = 0L;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_open_schema_turbo", l)) != 0) {
            l = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_open_schema_turbo");
        sb.append(", Value: ");
        sb.append(l);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return l;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objCreateFailure;
        try {
            objCreateFailure = (TabKitDeeplinkPrefetchConfig) GsonHelper.get().fromJson((JsonElement) C603520Nf1.LIZLLL(), TabKitDeeplinkPrefetchConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ECMallSubsidyBootHelper$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        TabKitDeeplinkPrefetchConfig tabKitDeeplinkPrefetchConfig = (TabKitDeeplinkPrefetchConfig) objCreateFailure;
        if (tabKitDeeplinkPrefetchConfig == null) {
            return new TabKitDeeplinkPrefetchConfig(false, false, null, null);
        }
        return tabKitDeeplinkPrefetchConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C587030MtW c587030MtW = new C587030MtW(null, 0, 0);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_show_refresh_toast", c587030MtW)) != 0) {
            c587030MtW = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_show_refresh_toast");
        sb.append(", Value: ");
        sb.append(c587030MtW);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c587030MtW;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_fix_chunk_memory_leak", num)) != 0) {
            num = value;
        }
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_memory_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ECMallGeckoPreloadConfig eCMallGeckoPreloadConfig = new ECMallGeckoPreloadConfig();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_gecko_preload_config", eCMallGeckoPreloadConfig)) != 0) {
            eCMallGeckoPreloadConfig = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_gecko_preload_config");
        sb.append(", Value: ");
        sb.append(eCMallGeckoPreloadConfig);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return eCMallGeckoPreloadConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Long l = 0L;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("double_color_draw_delay_opt", l)) != 0) {
            l = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("double_color_draw_delay_opt");
        sb.append(", Value: ");
        sb.append(l);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return l;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objCreateFailure;
        try {
            objCreateFailure = (SlideHintConfig) GsonHelper.get().fromJson(ECStoreSettings.LIZLLL(), SlideHintConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.pre.ECShopProductTabSlideHintPresenter$slideHintConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (SlideHintConfig) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C371601Pr) new Gson().fromJson(ECSettingKeys.getEC_SHOP_PREVIEW_PERF_CONFIG(), new TypeToken<C371601Pr>() { // from class: X.0NdT
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.jsb5.StorePreviewPerfChecker$Companion$perfConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C371601Pr) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objCreateFailure;
        try {
            objCreateFailure = (ShopImagePreloadConfig) GsonHelper.get().fromJson((String) ECStoreSettings.LIZIZ.getValue(), ShopImagePreloadConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hyb4.pre.ECShopProductCardGroupPresenter$Companion$imageConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (ShopImagePreloadConfig) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objCreateFailure;
        try {
            objCreateFailure = (ShopImagePreloadConfig) GsonHelper.get().fromJson((String) ECStoreSettings.LIZIZ.getValue(), ShopImagePreloadConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hyb4.pre.ECShopSlcProductCardGroupPresenter$Companion$imageConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (ShopImagePreloadConfig) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C0NJ8) new Gson().fromJson(ECSettingKeys.getMALL_SHOP_MOMENT_CONFIG(), new TypeToken<C0NJ8>() { // from class: X.0NKJ
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ma.fol2.api12.FollowStoreApiDataManager$momentConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C0NJ8) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C0NJ8) new Gson().fromJson(ECSettingKeys.getMALL_SHOP_MOMENT_CONFIG(), new TypeToken<C0NJ8>() { // from class: X.0NKL
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ma.fol2.bas1.BaseFollowStoreViewModel$momentConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C0NJ8) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        List<C599220NVl> list = (List) ShopSlcTemplateManager.LJFF.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C599220NVl c599220NVl : list) {
            arrayList.add(new SlcTemplatePreloadInfo(c599220NVl.LIZ(), c599220NVl.LIZJ(), c599220NVl.LIZIZ()));
        }
        return new SlcGeckoChannelPreloadInfo(arrayList, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ecom_window_ssr_async", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ecom_window_ssr_async", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        try {
            return (C1013170cMa) GsonProtectorUtils.fromJson(com.bytedance.android.shopping.anchorv3.utils.GsonHelper.get(), String.valueOf(SettingsManager.getInstance().getValueSafely("ec_cps_tracker", JsonObject.class, null)), C1013170cMa.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.tea.tra72.TrackManager$settings$2", "inv1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return new C1013170cMa(null, null, null, false, true, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C586610Msq c586610Msq = new C586610Msq(null, null, null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_subscribed_live_status_config", c586610Msq)) != 0) {
            c586610Msq = value;
        }
        return c586610Msq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object obj = ProfileManager.VERSION;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_need_report_pitaya_info", String.class, ProfileManager.VERSION, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.ab.ecn8", "gva", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.TRUE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_visibility_strict_check_enable", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_visibility_strict_check_enable");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        Boolean bool = Boolean.FALSE;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_search_box_enhance_legou", bool)) != 0) {
            bool = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_search_box_enhance_legou");
        sb.append(", Value: ");
        sb.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return bool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        long j;
        Lazy<Integer> lazy = ECHybridDataEngine.LJIJJ;
        if (lazy.getValue().intValue() == 2) {
            j = 5;
        } else if (lazy.getValue().intValue() == 3) {
            j = 10;
        } else {
            j = 0;
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        int iIntValue = 3;
        if (C593590N9u.LIZ == null) {
            C593590N9u.LIZ = Integer.valueOf(SettingsManager.getInstance().getIntValue("ecom_mall_prefetch_max_count", 3));
        }
        Integer num = C593590N9u.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_config_load_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_config_load_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() > 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C404170FmG c404170FmG = new C404170FmG(null, null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_drainage_preload_opt", c404170FmG)) != 0) {
            c404170FmG = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_drainage_preload_opt");
        sb.append(", Value: ");
        sb.append(c404170FmG);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c404170FmG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_rebuild_opt_task", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_rebuild_opt_task");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_rebuild_preload_cache", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_rebuild_preload_cache");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_first_screen_api_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() >= 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFEBEF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCF2FBFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2F3F2FF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE5F8FE")};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_first_screen_api_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() >= 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("legou_keva_config_json_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        HybridAppInfoService.INSTANCE.getClass();
        Boolean boolValueOf = Boolean.valueOf(HybridAppInfoService.LJIIJJI());
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_network_params_ensure_opt", boolValueOf)) != 0) {
            boolValueOf = value;
        }
        return boolValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_chunk_track_data", num)) != 0) {
            num = value;
        }
        if (num.intValue() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C584690Mpk c584690Mpk = new C584690Mpk(CollectionsKt__CollectionsJVMKt.listOf("homepage"), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/aweme/v2/commerce/bff/homepage", "/aweme/v2/commerce/bff/homepage/"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"xtab_homepage", "order_homepage", "popup_mall_homepage"}));
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_chunked_api_config", c584690Mpk)) != 0) {
            c584690Mpk = value;
        }
        return c584690Mpk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("order_details_page", "payment_success_page");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_gyl_scroll0_not_allow_load_more", arrayListArrayListOf)) != 0) {
            arrayListArrayListOf = value;
        }
        return arrayListArrayListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_cached_data_reorder_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C590230Myg c590230Myg = new C590230Myg(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_feed_autoplay_config", c590230Myg)) != 0) {
            c590230Myg = value;
        }
        return c590230Myg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C586610Msq c586610Msq = new C586610Msq(null, null, null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_subscribed_live_status_config", c586610Msq)) != 0) {
            c586610Msq = value;
        }
        return c586610Msq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Integer num;
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        boolean z = false;
        if (iHybridHostABServiceAbService != null && (num = (Integer) iHybridHostABServiceAbService.getValue("mall_log_in_io", 0)) != null && num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean zBooleanValue;
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIL()) {
            zBooleanValue = false;
        } else {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.TRUE;
            }
            zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_lynx_card_jsb_opt", num)) != 0) {
            num = value;
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object shopSetting = "{\n  \"preload_image_num_first_screen\": 4,\n  \"preload_image_num_load_more\": 3\n}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_image_preload_config", String.class, "{\n  \"preload_image_num_first_screen\": 4,\n  \"preload_image_num_load_more\": 3\n}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_image_preload_config", obj, "{\n  \"preload_image_num_first_screen\": 4,\n  \"preload_image_num_load_more\": 3\n}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_image_preload_config", String.class, "{\n  \"preload_image_num_first_screen\": 4,\n  \"preload_image_num_load_more\": 3\n}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ECStoreSettings$EC_SHOP_IMAGE_PRELOAD_CONFIG_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object c596860NMj = new C596860NMj(0);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shop_load_more_config", C596860NMj.class, c596860NMj, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c596860NMj = OptSettingManager.getShopSetting("shop_load_more_config", obj, c596860NMj);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shop_load_more_config", C596860NMj.class, c596860NMj, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c596860NMj = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ECStoreSettings$SHOP_LOAD_MORE_CONFIG_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C596860NMj) c596860NMj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object c0niw = new C0NIW(null, null, null, null, null);
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("guessyoulike", c0niw, true)) == null) {
                value2 = c0niw;
            }
            c0niw = OptSettingManager.getHostSettings("guessyoulike", value2, c0niw);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("guessyoulike", c0niw, true)) != null) {
                c0niw = value;
            }
        }
        return (C0NIW) c0niw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object shopSetting = "{\n  \"preload_image_num_first_screen\": 4,\n  \"preload_image_num_load_more\": 3\n}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_image_preload_config", String.class, "{\n  \"preload_image_num_first_screen\": 4,\n  \"preload_image_num_load_more\": 3\n}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_image_preload_config", obj, "{\n  \"preload_image_num_first_screen\": 4,\n  \"preload_image_num_load_more\": 3\n}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_image_preload_config", String.class, "{\n  \"preload_image_num_first_screen\": 4,\n  \"preload_image_num_load_more\": 3\n}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.set.ECWindowSettings$EC_SHOP_IMAGE_PRELOAD_CONFIG_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object c0nog = new C0NOG(0);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shop_load_more_config", C0NOG.class, c0nog, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c0nog = OptSettingManager.getShopSetting("shop_load_more_config", obj, c0nog);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shop_load_more_config", C0NOG.class, c0nog, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c0nog = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.set.ECWindowSettings$SHOP_LOAD_MORE_CONFIG_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C0NOG) c0nog;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z;
        String str = (String) EComABUtils.getLiveSettingValue("ec_live_large_mode_config_android", "");
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str = null;
        }
        if (str != null) {
            try {
                List list = (List) C19871112iA.LIZ.fromJson(str, new TypeToken<List<? extends LargeModeConfig>>() { // from class: X.0OMn
                }.getType());
                if (list != null) {
                    return list;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.largemode.ECLiveLargeModeConfigHelper$SETTINGS_LARGE_MODE_CONFIG_VALUE$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("na_mall_straight_jsb_async", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("na_mall_straight_jsb_async");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C584360MpD c584360MpD = new C584360MpD(null, null, null, 2);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_fetch_by_user_behavior", c584360MpD)) != 0) {
            c584360MpD = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_fetch_by_user_behavior");
        sb.append(", Value: ");
        sb.append(c584360MpD);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c584360MpD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_load_more_event_with_draw", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_load_more_event_with_draw");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_dynamic_params_sync_to_native", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_dynamic_params_sync_to_native");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_prefetch_next_tab_feed", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_prefetch_next_tab_feed");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_opt_fps_by_event", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_opt_fps_by_event");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_pitaya_check_and_refresh", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_pitaya_check_and_refresh");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_feed_refresh_layout_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_feed_refresh_layout_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_rv_pre_bind_scroll_timing", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_rv_pre_bind_scroll_timing");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C586870MtG c586870MtG = new C586870MtG(false, 0L, 0, false, false, CollectionsKt__CollectionsKt.arrayListOf(51044));
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_video_preload_config", c586870MtG)) != 0) {
            c586870MtG = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_video_preload_config");
        sb.append(", Value: ");
        sb.append(c586870MtG);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c586870MtG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_opt_fps_by_event", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_opt_fps_by_event");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        arrayList.add("show_ecom_card");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_shelter_report_event", arrayList)) != 0) {
            arrayList = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_shelter_report_event");
        sb.append(", Value: ");
        sb.append(arrayList);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C584280Mp5 c584280Mp5 = new C584280Mp5(null, null, null, null, null, null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_gyl_preload", c584280Mp5)) != 0) {
            c584280Mp5 = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_gyl_preload");
        sb.append(", Value: ");
        sb.append(c584280Mp5);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c584280Mp5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_opt_fps_by_event", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_opt_fps_by_event");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_enable_check_jump_btm", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_enable_check_jump_btm");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("api_schema");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("delivery_x_popup_close_scene", arrayListArrayListOf)) != 0) {
            arrayListArrayListOf = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("delivery_x_popup_close_scene");
        sb.append(", Value: ");
        sb.append(arrayListArrayListOf);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return arrayListArrayListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_opt_fps_by_event", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_opt_fps_by_event");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        float fFloatValue = 50.0f;
        try {
            Float fValueOf = Float.valueOf(50.0f);
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_scroll_top_speed_milliseconds_inch", fValueOf)) != 0) {
                fValueOf = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C0NBR.LIZIZ, "Key : ec_mall_scroll_top_speed_milliseconds_inch, Value: " + fValueOf);
            fFloatValue = fValueOf.floatValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.f.scroller.SimpleSmoothScroller$Companion$customMillisecondsPerInch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_ai_prefetch_callback_append", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_ai_prefetch_callback_append");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_category_tab_descendant_focus", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_category_tab_descendant_focus");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_cdn_load_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_cdn_load_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_find_selected_btm_page_finder", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_find_selected_btm_page_finder");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_first_screen_image_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_first_screen_image_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_io_dispatch_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_io_dispatch_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_json_parse_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_json_parse_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        long j;
        IHybridHostABService hostAB;
        Object value;
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (!Intrinsics.areEqual(appId, "1128") && !Intrinsics.areEqual(appId, "2329")) {
            j = 0;
        } else {
            j = 16000;
        }
        Long lValueOf = Long.valueOf(j);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_lock_refresh_time", lValueOf)) != 0) {
            lValueOf = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_lock_refresh_time");
        sb.append(", Value: ");
        sb.append(lValueOf);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return lValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (appId != null && (Intrinsics.areEqual(appId, "1128") || Intrinsics.areEqual(appId, "2329"))) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_card_window_opt", num)) != 0) {
                num = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("ec_mall_card_window_opt");
            sb.append(", Value: ");
            sb.append(num);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_opt_cache_skin", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_opt_cache_skin");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_split_frame", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_split_frame");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        String str;
        IHybridHostABService hostAB;
        Object value;
        Lazy<String> lazy = ECMallLoginGuideCard.f7167t;
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI()) {
            str = "https://lf3-static.bytednsdoc.com/obj/eden-cn/ljylttvjl_lmp/ljhwZthlaukjlkulzlp/ecom_mall_card_legou/load_more_login.png";
        } else {
            str = "https://p3-piu.byteimg.com/tos-cn-i-8jisjyls3a/23cecd2c8cc64a048cf6a7de914c8028~tplv-8jisjyls3a-image.image";
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_login_guide_card_banner", str)) != 0) {
            str = value;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_login_guide_card_banner");
        sb.append(", Value: ");
        sb.append((Object) str);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C589570Mxc c589570Mxc = new C589570Mxc(300, 800, 3000);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_card_animation_duration_config", c589570Mxc)) != 0) {
            c589570Mxc = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_card_animation_duration_config");
        sb.append(", Value: ");
        sb.append(c589570Mxc);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c589570Mxc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_first_screen_image_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_first_screen_image_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_io_dispatch_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_io_dispatch_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_cms_support_skin_theme", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_cms_support_skin_theme");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        ArrayList arrayList = new ArrayList();
        HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
        String appId = hybridAppInfoService.getAppId();
        if (Intrinsics.areEqual(appId, "1128")) {
            arrayList.add("category_tab_section");
        } else if (Intrinsics.areEqual(appId, "2329")) {
            arrayList.add("favorite_section");
        }
        String appId2 = hybridAppInfoService.getAppId();
        if (appId2 != null && (Intrinsics.areEqual(appId2, "1128") || Intrinsics.areEqual(appId2, "2329"))) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_gul_pin_top_id", arrayList)) != 0) {
                arrayList = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_gul_pin_top_id");
            sb.append(", Value: ");
            sb.append(arrayList);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C038I c038i = new C038I(500L, null);
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (appId != null && (Intrinsics.areEqual(appId, "1128") || Intrinsics.areEqual(appId, "2329"))) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_native_gyl_to_top", c038i)) != 0) {
                c038i = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_native_gyl_to_top");
            sb.append(", Value: ");
            sb.append(c038i);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        }
        return c038i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_preload_cached_data_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_preload_cached_data_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_first_screen_image_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_first_screen_image_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_io_dispatch_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_io_dispatch_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_json_parse_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_json_parse_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C585890Mrg c585890Mrg = new C585890Mrg(null, null, null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_feed_impression_config", c585890Mrg)) != 0) {
            c585890Mrg = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_feed_impression_config");
        sb.append(", Value: ");
        sb.append(c585890Mrg);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c585890Mrg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C584210Moy c584210Moy = new C584210Moy(null, null, null, null, null, null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_list_engine_opt", c584210Moy)) != 0) {
            c584210Moy = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_list_engine_opt");
        sb.append(", Value: ");
        sb.append(c584210Moy);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c584210Moy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C404400Fmd c404400Fmd = new C404400Fmd(null, null, null, null, null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_frame_drop_opt", c404400Fmd)) != 0) {
            c404400Fmd = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_frame_drop_opt");
        sb.append(", Value: ");
        sb.append(c404400Fmd);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c404400Fmd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (appId != null && (Intrinsics.areEqual(appId, "1128") || Intrinsics.areEqual(appId, "2329"))) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_image_prefetch_delay", num)) != 0) {
                num = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_image_prefetch_delay");
            sb.append(", Value: ");
            sb.append(num);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        }
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_image_prefetch_thread", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_image_prefetch_thread");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C584560MpX c584560MpX = new C584560MpX(null, null, null, null);
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (appId != null && (Intrinsics.areEqual(appId, "1128") || Intrinsics.areEqual(appId, "2329"))) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_opt_enter_detail", c584560MpX)) != 0) {
                c584560MpX = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_opt_enter_detail");
            sb.append(", Value: ");
            sb.append(c584560MpX);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        }
        return c584560MpX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C590240Myh c590240Myh = new C590240Myh(0, null, null, null, null, null);
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (appId != null && (Intrinsics.areEqual(appId, "1128") || Intrinsics.areEqual(appId, "2329"))) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_fling_adjust", c590240Myh)) != 0) {
                c590240Myh = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_fling_adjust");
            sb.append(", Value: ");
            sb.append(c590240Myh);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        }
        return c590240Myh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C584320Mp9 c584320Mp9 = new C584320Mp9(null, null, null);
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (appId != null && (Intrinsics.areEqual(appId, "1128") || Intrinsics.areEqual(appId, "2329"))) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_report_drop_opt", c584320Mp9)) != 0) {
                c584320Mp9 = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_report_drop_opt");
            sb.append(", Value: ");
            sb.append(c584320Mp9);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        }
        return c584320Mp9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C584290Mp6 c584290Mp6 = new C584290Mp6(null, null, null, null, null, null);
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (appId != null && (Intrinsics.areEqual(appId, "1128") || Intrinsics.areEqual(appId, "2329"))) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_pre_bind_strategy", c584290Mp6)) != 0) {
                c584290Mp6 = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_pre_bind_strategy");
            sb.append(", Value: ");
            sb.append(c584290Mp6);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        }
        return c584290Mp6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C0NAA c0naa = new C0NAA(0, null, null, null, null, null, null, null, 0, 5000L, 10, 5);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_preload_config", c0naa)) != 0) {
            c0naa = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_preload_config");
        sb.append(", Value: ");
        sb.append(c0naa);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c0naa;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        boolean z;
        IHybridHostABService hostAB;
        Object value;
        Long l = 0L;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("preload_tab_kit_web_view_class", l)) != 0) {
            l = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("preload_tab_kit_web_view_class");
        sb.append(", Value: ");
        sb.append(l);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (l.longValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C582720MmZ c582720MmZ = new C582720MmZ();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_stability_config", c582720MmZ)) != 0) {
            c582720MmZ = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_stability_config");
        sb.append(", Value: ");
        sb.append(c582720MmZ);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        C582720MmZ c582720MmZ2 = c582720MmZ;
        C0NFR c0nfr = C0NFR.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mallStabilitySetting crash num is ");
        sb2.append(c582720MmZ2.LIZIZ());
        sb2.append(", crash time is ");
        sb2.append(c582720MmZ2.LIZJ());
        sb2.append(' ');
        ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb2));
        return c582720MmZ2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = false;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_cms_support_skin_theme", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_cms_support_skin_theme");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C586870MtG c586870MtG = new C586870MtG(false, 0L, 0, false, false, CollectionsKt__CollectionsKt.arrayListOf(51044));
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_video_preload_config", c586870MtG)) != 0) {
            c586870MtG = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_video_preload_config");
        sb.append(", Value: ");
        sb.append(c586870MtG);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c586870MtG;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Lazy lazy = ECStoreSettings.LIZ;
        Object shopSetting = ShopSlcTemplateManager.LIZ;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_slice_config", C597930NQm.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_slice_config", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_slice_config", C597930NQm.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getEC_SHOP_SLICE_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((C597930NQm) shopSetting).LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) throws NumberFormatException {
        String str;
        long j;
        Lazy lazy = SliceHelper.LIZ;
        ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
        if (!eCBaseHostService.getIECHostAppInfo().isDebug() && !eCBaseHostService.getIECHostAppInfo().isLocalTest()) {
            str = "5fb33cde3ebff01c8433ddc22aac0816";
        } else {
            str = "36723dc3e85a23e701d1697d57de07ed";
        }
        String appVersion = eCBaseHostService.getIECHostAppInfo().getAppVersion();
        String str2 = "";
        if (appVersion == null) {
            appVersion = "";
        }
        Context applicationContext = eCBaseHostService.getIECHostAppInfo().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        String str3 = "gecko.zijieapi.com";
        String appId = eCBaseHostService.getIECHostAppInfo().getAppId();
        if (appId != null) {
            j = Long.parseLong(appId);
        } else {
            j = 0;
        }
        String serverDeviceId = eCBaseHostService.getIECHostAppInfo().getServerDeviceId();
        if (serverDeviceId != null) {
            str2 = serverDeviceId;
        }
        return new Forest(application, new ForestConfig(str3, new GeckoConfig(j, str, "offlineX", appVersion, str2, "cn", true), null, 4, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        boolean z = true;
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_router_use_new", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_router_use_new");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        IHybridHostABService hostAB;
        Object value;
        C0NAA c0naa = new C0NAA(0, null, null, null, null, null, null, null, 0, 5000L, 10, 5);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_preload_config", c0naa)) != 0) {
            c0naa = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_preload_config");
        sb.append(", Value: ");
        sb.append(c0naa);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        return c0naa;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$68(kotlin.jvm.internal.AFLambdaS311S0000000_14 r3) {
        /*
            com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService r0 = com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService.INSTANCE
            r0.getClass()
            boolean r0 = com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService.LJIIJJI()
            r3 = 0
            if (r0 == 0) goto L2f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostService r0 = r0.obtainECHostService()
            if (r0 == 0) goto L27
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService r1 = r0.getHostAB()
            if (r1 == 0) goto L27
            java.lang.String r0 = "ec_mall_legou_login_state_opt"
            java.lang.Object r0 = r1.getValue(r0, r2)
            if (r0 == 0) goto L27
            r2 = r0
        L27:
            java.lang.Number r2 = (java.lang.Number) r2
            int r0 = r2.intValue()
            if (r0 > 0) goto L50
        L2f:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostService r0 = r0.obtainECHostService()
            if (r0 == 0) goto L48
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService r1 = r0.getHostAB()
            if (r1 == 0) goto L48
            java.lang.String r0 = "ec_hybrid_login_state_ensure_opt"
            java.lang.Object r0 = r1.getValue(r0, r2)
            if (r0 == 0) goto L48
            r2 = r0
        L48:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L51
        L50:
            r3 = 1
        L51:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$68(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        InterfaceC589740Mxt iHybridHostFrescoService;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        Map<String, BufferedDiskCache> mapLIZIZ = null;
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostFrescoService = iHybridHostServiceObtainECHostService.getIHybridHostFrescoService()) != null) {
            mapLIZIZ = iHybridHostFrescoService.LIZIZ();
        }
        InterfaceC589740Mxt.LIZ.getClass();
        if (Intrinsics.areEqual(mapLIZIZ, C589730Mxs.LIZIZ)) {
            return ECImageCustomDiskCacheHelper.LIZIZ().LIZIZ();
        }
        List<C02YO> listLIZIZ = ECImageCustomDiskCacheHelper.LIZIZ().LIZIZ();
        if (listLIZIZ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                C02YO c02yo = (C02YO) obj;
                if (c02yo.LIZ() != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, String> mapLIZ = c02yo.LIZ();
                    if (mapLIZ != null) {
                        for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                            if (mapLIZIZ != null && mapLIZIZ.get(entry.getValue()) != null) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    c02yo.LJ(linkedHashMap);
                }
                if (mapLIZIZ != null) {
                    String strLIZIZ = c02yo.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    if (mapLIZIZ.get(strLIZIZ) != null) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$123(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599280NVr.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r0 = X.C599280NVr.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1tit2pre24icobin1opt1"
            java.lang.String r2 = "c.b.a.e.sto.wi.ShopWindowLibraReader"
            java.lang.String r6 = "window_title_prefix_icon_bind_opt"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NVs r0 = new X.0NVs
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599280NVr.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$123(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ECBaseBridgeMethod[]{new ECBaseBridgeMethod() { // from class: X.0OMQ
            public final String a = "ecBasicLogData";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                String roomAnchorSecId;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Map<String, String> map = new AbstractC621950OKw() { // from class: X.0OMR
                }.LIZJ.LIZ;
                String str = "";
                String strOptString = params.optString("room_id", "");
                String strOptString2 = params.optString("room_unique_key", "");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0 && !Intrinsics.areEqual(strOptString, ((HashMap) map).get("room_id"))) {
                    iReturn.onFailed(0, "wrong room_id");
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                Intrinsics.checkNotNull(map);
                HashMap map2 = (HashMap) map;
                for (Map.Entry entry : map2.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry2 : map2.entrySet()) {
                    jSONObject2.put((String) entry2.getKey(), entry2.getValue());
                }
                jSONObject2.put("screen_type", C622130OLo.LJIILJJIL(strOptString, strOptString2));
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry entry3 : map2.entrySet()) {
                    jSONObject3.put((String) entry3.getKey(), entry3.getValue());
                }
                jSONObject3.put("ecom_scene_id", C0OTZ.LIZIZ());
                JSONObject jSONObject4 = new JSONObject();
                Bundle extra = null;
                ECRoomState eCRoomStateLJJJJZ = ControllerCenter.LIZLLL(null, null).LJJJJZ();
                if (eCRoomStateLJJJJZ != null && (roomAnchorSecId = eCRoomStateLJJJJZ.getRoomAnchorSecId()) != null) {
                    str = roomAnchorSecId;
                }
                jSONObject4.put("sec_author_id", str);
                ECRoomState eCRoomStateLJJJJZ2 = ControllerCenter.LIZLLL(null, null).LJJJJZ();
                if (eCRoomStateLJJJJZ2 != null) {
                    extra = eCRoomStateLJJJJZ2.getExtra();
                }
                JSONObject jSONObjectLIZ = C470860IRt.LIZ(extra);
                if (jSONObjectLIZ != null) {
                    jSONObject4.put("ecp_red_pack", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("native", jSONObject);
                jSONObject5.put("order", jSONObject2);
                jSONObject5.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                jSONObject5.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                iReturn.onSuccess(jSONObject5);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OMS
            public final String a = "ecGetCartState";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                boolean zBooleanValue;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtSl1;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                if (c2346411GmKLJIILLIIL != null && (interfaceC1162204ZtSl1 = c2346411GmKLJIILLIIL.sl1()) != null) {
                    zBooleanValue = interfaceC1162204ZtSl1.getValue().booleanValue();
                } else {
                    zBooleanValue = false;
                }
                jSONObject.put("is_show", zBooleanValue);
                iReturn.onSuccess(jSONObject);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0Dth
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecLiveLog";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                String str;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                if (params.optString("msg", null) == null) {
                    params.optString("log");
                }
                String strOptString = params.optString("level", null);
                if (strOptString != null || (strOptString = params.optString("label")) != null) {
                    int iHashCode = strOptString.hashCode();
                    if (iHashCode != 100) {
                        if (iHashCode != 101) {
                            if (iHashCode != 105) {
                                if (iHashCode != 118) {
                                    if (iHashCode == 119) {
                                        str = "w";
                                    } else {
                                        return;
                                    }
                                } else {
                                    str = "v";
                                }
                            } else {
                                str = "i";
                            }
                        } else {
                            str = "e";
                        }
                    } else {
                        str = "d";
                    }
                    strOptString.equals(str);
                }
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OMc
            public final String a = "ecOpenProductList";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(final JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken(BtmUtilsKt.LJ(PageFinder.via(getECBaseBridgeExtraParams().getHybridView()), params.optString("btm"), BcmParams.Companion.fromJSON(params.optString("bcm"))));
                Context context = getContext();
                String str = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                if (context != null) {
                    ControllerCenter.LJIIIIZZ(null, null).LLJLILLLLZIIL(context, "jsb", new InterfaceC2346751Gms() { // from class: X.0D6n
                        @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                        public final String getCouponId() {
                            return params.optString("coupon_id");
                        }

                        @Override // X.InterfaceC2346751Gms
                        public final String LIZIZ() {
                            String strOptString = params.optString("unique_index");
                            Intrinsics.checkNotNull(strOptString);
                            if (strOptString.length() <= 0) {
                                return null;
                            }
                            return strOptString;
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                        public final String entryName() {
                            String strOptString = params.optString("live_list_channel");
                            JSONObject jSONObject = params;
                            if (strOptString.length() <= 0) {
                                return jSONObject.optString("live_list_chanel");
                            }
                            return strOptString;
                        }

                        @Override // X.InterfaceC2346751Gms
                        public final String LIZ() {
                            String str2;
                            JSONObject jSONObject = params;
                            try {
                                Object objRemove = jSONObject.remove("pass_through_json");
                                Unit unit = null;
                                if (objRemove instanceof String) {
                                    str2 = (String) objRemove;
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    JSONObject jSONObject2 = new JSONObject(str2);
                                    Iterator<String> itKeys = jSONObject2.keys();
                                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        jSONObject.put(next, jSONObject2.opt(next));
                                    }
                                    unit = Unit.INSTANCE;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.hy.bri.ECOpenProductListMethod$handle$1$1", "getExtraEntranceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
                        }
                    }, new C2345541Gkv(str, false, (String) (objArr3 == true ? 1 : 0), strCreateJumpSourceBtmToken, (C622280OMd) (objArr2 == true ? 1 : 0), (JSONObject) (objArr == true ? 1 : 0), 111), false, null, null, null);
                }
                iReturn.onSuccess(null);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OMb
            public final String a = "ecInsertCartIconAnimation";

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
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(params.optString("icon"));
                if (strTakeIfNotEmpty != null) {
                    Lazy lazy = EnterRequestHandler.LIZ;
                    EnterRequestHandler.LIZLLL = (IconItem) JsonUtil.INSTANCE.fromJson(strTakeIfNotEmpty, IconItem.class);
                }
                iReturn.onSuccess(null);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OMl
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "sendECAdLog";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("tag");
                if (!TextUtils.isEmpty(strOptString)) {
                    C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("param");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    jSONObjectOptJSONObject.put("anchor_id", c0ov6LIZLLL.LJJJJI());
                    if (C624970OWm.LJ()) {
                        jSONObjectOptJSONObject.put("anchor_open_id", c0ov6LIZLLL.LJJJJI());
                    }
                    jSONObjectOptJSONObject.put("room_id", c0ov6LIZLLL.LJJJJJL());
                    boolean z = EntryController.T1;
                    InterfaceC2351731Guu interfaceC2351731GuuLJJLIIIJL = ControllerCenter.LJ(null, null).LJJLIIIJL();
                    if (interfaceC2351731GuuLJJLIIIJL != null) {
                        interfaceC2351731GuuLJJLIIIJL.onClickPromotion(strOptString, params.optString("label"), params.optString("refer"), jSONObjectOptJSONObject);
                    }
                }
            }
        }, new C0OMT(), new ECBaseBridgeMethod() { // from class: X.0OMe
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecLiveTask";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("taskId", "");
                String strOptString2 = params.optString("taskMetaId", "");
                int iOptInt = params.optInt("taskStatus", 0);
                int iOptInt2 = params.optInt("taskScene", 0);
                String strOptString3 = params.optString("taskGuideMsg", "");
                String strOptString4 = params.optString("passThroughJson", "");
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString2);
                Intrinsics.checkNotNull(strOptString3);
                Intrinsics.checkNotNull(strOptString4);
                EventBusWrapper.post(new ECShoppingCartTaskEvent(strOptString, strOptString2, iOptInt, iOptInt2, strOptString3, strOptString4));
                iReturn.onSuccess(null);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0O5y
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecLiveTaskToast";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString(MiPushMessage.KEY_TITLE, "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = params.optString("subTitle", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                Context context = getContext();
                if (context != null) {
                    C1745506lm.LIZ(context, strOptString, strOptString2);
                }
                iReturn.onSuccess(null);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OLi
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecLivePassThroughParams";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("passThroughJson", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strOptString);
                if (jSONObjectOrNull != null) {
                    Lazy<HashSet<String>> lazy = ExtraController.f6860m;
                    ControllerCenter.LJI(null, null).LJJIJIL(jSONObjectOrNull);
                }
                iReturn.onSuccess(null);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OMo
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "modifiedPromotions";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C622400OMp c622400OMpLIZ = C622400OMp.LIZ();
                c622400OMpLIZ.LIZ.onNext(new ModifiedPromotionEvent(params.optInt("promotion_num")));
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OLi
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecLivePassThroughParams";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("passThroughJson", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strOptString);
                if (jSONObjectOrNull != null) {
                    Lazy<HashSet<String>> lazy = ExtraController.f6860m;
                    ControllerCenter.LJI(null, null).LJJIJIL(jSONObjectOrNull);
                }
                iReturn.onSuccess(null);
            }
        }, new ECLiveOperateCommodityNoFilterMethod(), new ECBaseBridgeMethod() { // from class: X.0OSO
            public final String a = "ecGetRecommendProductInfo";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C0OTQ c0otqLJJIL = ControllerCenter.LIZLLL(null, null).LJJIL();
                c0otqLJJIL.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("click_info", GsonUtil.toJson(c0otqLJJIL.LIZ));
                jSONObject.put("show_info", GsonUtil.toJson(c0otqLJJIL.LIZJ));
                jSONObject.put("last_explain_product_id", c0otqLJJIL.LIZLLL);
                iReturn.onSuccess(jSONObject);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OMX
            public final String a = "getExplainProduct";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                int i;
                InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl1;
                ECUIPromotion value;
                InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl12;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                String productId = null;
                C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyHl12 = c2346411GmKLJIILLIIL.hl1()) != null && interfaceC1162704ZyHl12.getValue() != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.putOpt("status", Integer.valueOf(i));
                C2346411GmK c2346411GmKLJIILLIIL2 = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                if (c2346411GmKLJIILLIIL2 != null && (interfaceC1162704ZyHl1 = c2346411GmKLJIILLIIL2.hl1()) != null && (value = interfaceC1162704ZyHl1.getValue()) != null) {
                    productId = value.getProductId();
                }
                jSONObject.putOpt("promotion_id", productId);
                iReturn.onSuccess(jSONObject);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OKd
            public final String a = "gotoECLive";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                String strBuild;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                boolean zOptBoolean = params.optBoolean("open");
                String strOptString = params.optString("base_schema");
                String strOptString2 = params.optString("query");
                String strOptString3 = params.optString("ecom_live_params");
                ECLiveSchemaBuilder eCLiveSchemaBuilder = new ECLiveSchemaBuilder();
                Intrinsics.checkNotNull(strOptString);
                eCLiveSchemaBuilder.addBaseSchema(strOptString);
                eCLiveSchemaBuilder.addECOMLiveParams(StringExtensionsKt.toJSONObject(strOptString3));
                eCLiveSchemaBuilder.addQuery(StringExtensionsKt.toJSONObject(strOptString2));
                if (zOptBoolean) {
                    Context context = getContext();
                    if (context != null) {
                        strBuild = eCLiveSchemaBuilder.open(context);
                    } else {
                        strBuild = "";
                    }
                } else {
                    strBuild = eCLiveSchemaBuilder.build();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("schema", strBuild);
                iReturn.onSuccess(jSONObject);
            }
        }, new NativePrefetchMethod(null, 1, null), new ECOpenRecommendMall(), new ECBaseBridgeMethod() { // from class: X.0OMf
            public final String a = "ecLiveCardAction";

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
                C0OTA c0ota;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                if (params.optInt("actionType", 0) == 1) {
                    IBottomRightCardManager iBottomRightCardManagerLJJIJLIJ = ControllerCenter.LJFF(null, null).LJJIJLIJ();
                    if ((iBottomRightCardManagerLJJIJLIJ instanceof C0OTA) && (c0ota = (C0OTA) iBottomRightCardManagerLJJIJLIJ) != null) {
                        c0ota.LJIIIZ();
                        iReturn.onSuccess(null);
                        return;
                    } else {
                        iReturn.onFailed(0, "card controller not exist");
                        return;
                    }
                }
                iReturn.onFailed(0, "not support action");
            }
        }, new ECBaseBridgeMethod() { // from class: X.0D7L
            public final String a = "ecStartShowFloatInNextLifecycle";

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
                IVideoFloatWindowAdapter liveWindowService;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("request_page");
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                    Activity activity = PluginHelper.getActivity(getContext());
                    FloatExtra floatExtra = new FloatExtra();
                    Intrinsics.checkNotNull(strOptString);
                    floatExtra.setRequestPage(strOptString);
                    liveWindowService.startShowFloatInNextLifecycle(activity, floatExtra);
                }
                iReturn.onSuccess(null);
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OVb
            public final String a = "ecLiveLigoHybrid";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, final ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                boolean z;
                JSONArray jSONArrayOptJSONArray;
                String strOptString;
                Unit unit;
                Object globalProperty;
                String strOptString2;
                Pair pairZO;
                float fFloatValue;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString3 = params.optString("room_id");
                Intrinsics.checkNotNull(strOptString3);
                if (strOptString3.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    strOptString3 = null;
                }
                String strOptString4 = params.optString("biz_name");
                Intrinsics.checkNotNull(strOptString4);
                if (strOptString4.length() <= 0) {
                    strOptString4 = null;
                }
                String strOptString5 = params.optString("function");
                if (strOptString5 != null) {
                    switch (strOptString5.hashCode()) {
                        case -1413873225:
                            if (strOptString5.equals("registerEvent")) {
                                JSONObject jSONObjectOptJSONObject = params.optJSONObject("params");
                                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("events")) != null) {
                                    int length = jSONArrayOptJSONArray.length();
                                    for (int i = 0; i < length; i++) {
                                        String strOptString6 = jSONArrayOptJSONArray.optString(i);
                                        Intrinsics.checkNotNull(strOptString6);
                                        if (strOptString6.length() > 0) {
                                            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoBridge");
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("service [");
                                            sb.append(strOptString4);
                                            sb.append("] register hybrid event ");
                                            sb.append(strOptString6);
                                            eCLoggerTag.i(StringBuilderCache.release(sb));
                                            C2219541BnB<?> c2219541BnBLJJLI = ControllerCenter.LJIIIIZZ(strOptString3, null).LJJLI();
                                            if (c2219541BnBLJJLI != null) {
                                                c2219541BnBLJJLI.registerHybridEvent(strOptString6, strOptString4);
                                            }
                                        }
                                    }
                                    iReturn.onSuccess(null);
                                    return;
                                }
                                iReturn.onFailed(0, "event list is null");
                                return;
                            }
                            break;
                        case 730857226:
                            if (strOptString5.equals("executeAtomicAbility")) {
                                JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("params");
                                if (jSONObjectOptJSONObject2 != null) {
                                    String strOptString7 = jSONObjectOptJSONObject2.optString("service");
                                    Intrinsics.checkNotNull(strOptString7);
                                    if (strOptString7.length() <= 0) {
                                        strOptString7 = null;
                                    }
                                    String strOptString8 = jSONObjectOptJSONObject2.optString("action");
                                    Intrinsics.checkNotNull(strOptString8);
                                    if (strOptString8.length() <= 0) {
                                        strOptString8 = null;
                                    }
                                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("params");
                                    if (jSONObjectOptJSONObject3 != null) {
                                        jSONObjectOptJSONObject3.put("from_live_ligo_jsb_method", true);
                                    }
                                    if (strOptString8 != null) {
                                        C0OSP c0osp = new C0OSP(strOptString7, strOptString8, jSONObjectOptJSONObject3);
                                        Context context = getContext();
                                        if (context != null) {
                                            Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
                                            C623880OSh.LIZ().LIZ().LIZ(context, c0osp, null, null, new InterfaceC2346711Gmo() { // from class: X.0OVc
                                                @Override // X.InterfaceC2346711Gmo
                                                public final void onSuccess() {
                                                    iReturn.onSuccess(null);
                                                }

                                                @Override // X.InterfaceC2346711Gmo
                                                public final void onFail(int i2, String str) {
                                                    ECBaseBridgeMethod.IReturn iReturn2 = iReturn;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("ecom-live atomic ability execute failed, error msg: ");
                                                    sb2.append(str);
                                                    iReturn2.onFailed(0, StringBuilderCache.release(sb2));
                                                }
                                            });
                                            if (Unit.INSTANCE != null) {
                                                return;
                                            }
                                        }
                                    }
                                }
                                iReturn.onFailed(0, "wrong formatting of params");
                                return;
                            }
                            break;
                        case 996179031:
                            if (strOptString5.equals("setProperty")) {
                                JSONObject jSONObjectOptJSONObject4 = params.optJSONObject("params");
                                if (jSONObjectOptJSONObject4 != null) {
                                    for (Map.Entry entry : ((HashMap) StringExtensionsKt.LJFF(jSONObjectOptJSONObject4)).entrySet()) {
                                        String str = (String) entry.getKey();
                                        Object value = entry.getValue();
                                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("LigoBridge");
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("put (");
                                        sb2.append(str);
                                        sb2.append(", ");
                                        sb2.append(value);
                                        sb2.append(") into ligo property");
                                        eCLoggerTag2.i(StringBuilderCache.release(sb2));
                                        C2219541BnB<?> c2219541BnBLJJLI2 = ControllerCenter.LJIIIIZZ(strOptString3, null).LJJLI();
                                        if (c2219541BnBLJJLI2 != null) {
                                            c2219541BnBLJJLI2.putGlobalProperty(str, (String) value, "live_commerce");
                                        }
                                    }
                                    iReturn.onSuccess(null);
                                    return;
                                }
                                iReturn.onFailed(0, "params is null");
                                return;
                            }
                            break;
                        case 1084758859:
                            if (strOptString5.equals("getProperty")) {
                                JSONObject jSONObjectOptJSONObject5 = params.optJSONObject("params");
                                if (jSONObjectOptJSONObject5 != null && (strOptString = jSONObjectOptJSONObject5.optString("property")) != null && strOptString.length() > 0) {
                                    ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("LigoBridge");
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("jsb read property [");
                                    sb3.append(strOptString);
                                    sb3.append(']');
                                    eCLoggerTag3.d(StringBuilderCache.release(sb3));
                                    if (Intrinsics.areEqual(strOptString, "addon_floor_coord")) {
                                        JSONObject jSONObjectOptJSONObject6 = params.optJSONObject("params");
                                        if (jSONObjectOptJSONObject6 != null && (strOptString2 = jSONObjectOptJSONObject6.optString("product_id")) != null && strOptString2.length() > 0) {
                                            C0OWG c0owgLIZIZ = C623840OSd.LIZIZ(strOptString3, null);
                                            if (c0owgLIZIZ == null || (pairZO = c0owgLIZIZ.ZO(strOptString2)) == null) {
                                                return;
                                            }
                                            float[] fArr = (float[]) pairZO.getFirst();
                                            float[] fArr2 = (float[]) pairZO.getSecond();
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            Float orNull = ArraysKt___ArraysKt.getOrNull(fArr, 0);
                                            float fFloatValue2 = 0.0f;
                                            if (orNull != null) {
                                                fFloatValue = orNull.floatValue();
                                            } else {
                                                fFloatValue = 0.0f;
                                            }
                                            sb4.append(fFloatValue);
                                            sb4.append(',');
                                            Float orNull2 = ArraysKt___ArraysKt.getOrNull(fArr2, 1);
                                            if (orNull2 != null) {
                                                fFloatValue2 = orNull2.floatValue();
                                            }
                                            sb4.append(fFloatValue2);
                                            iReturn.onSuccess(StringBuilderCache.release(sb4));
                                            return;
                                        }
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("cannot get value of param [");
                                        sb5.append(strOptString);
                                        sb5.append(']');
                                        iReturn.onFailed(0, StringBuilderCache.release(sb5));
                                        unit = Unit.INSTANCE;
                                    } else {
                                        C2219541BnB<?> c2219541BnBLJJLI3 = ControllerCenter.LJIIIIZZ(strOptString3, null).LJJLI();
                                        if (c2219541BnBLJJLI3 != null && (globalProperty = c2219541BnBLJJLI3.getGlobalProperty(strOptString)) != null) {
                                            iReturn.onSuccess(globalProperty);
                                        } else {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("cannot get value of param [");
                                            sb6.append(strOptString);
                                            sb6.append(']');
                                            iReturn.onFailed(0, StringBuilderCache.release(sb6));
                                        }
                                        unit = Unit.INSTANCE;
                                    }
                                    if (unit != null) {
                                        return;
                                    }
                                }
                                iReturn.onFailed(0, "wrong formatting of params, no [property] passed.");
                                return;
                            }
                            break;
                    }
                }
                iReturn.onFailed(0, "unsupported func type");
            }
        }, new ECBaseBridgeMethod() { // from class: X.0OIY
            public final String a = "ecLiveGlobalInfo";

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
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("room_id", "");
                LiveRoomParams liveRoomParamsLJJJIL = ControllerCenter.LIZLLL(strOptString, StringUtilsKt.takeIfNotEmpty(params.optString("room_unique_key", ""))).LJJJIL();
                if (liveRoomParamsLJJJIL == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("don't get liveRoomParams in roomId: ");
                    sb.append(strOptString);
                    iReturn.onFailed(-1, StringBuilderCache.release(sb));
                    return;
                }
                iReturn.onSuccess(new JSONObject(liveRoomParamsLJJJIL.generaInitialData()));
            }
        }, new ECAnchorFlashUploadImage(), new ECAnchorFlashScreenShot()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object value3;
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        boolean z = false;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_live_tab_opt", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_live_tab_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_live_tab_opt", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_live_tab_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "get5liv1tab2opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_live_tab_opt", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_live_tab_opt", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_live_tab_opt", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_shop_live_tab_opt", shopSetting);
        if (((Number) shopSetting).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object value3;
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        boolean z = false;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_store_first_screen_metric", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_store_first_screen_metric", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_store_first_screen_metric", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_store_first_screen_metric", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ECShopABSettings$NEW_SHOP_FIRST_SCREEN_METRIC$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_store_first_screen_metric", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_store_first_screen_metric", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_store_first_screen_metric", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_store_first_screen_metric", shopSetting);
        if (((Number) shopSetting).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object value3;
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        boolean z = false;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_shop_api_get_to_post", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_api_get_to_post", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_api_get_to_post", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_api_get_to_post", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ECShopABSettings$SHOP_API_GET_TO_POST$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_api_get_to_post", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_shop_api_get_to_post", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_api_get_to_post", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_shop_api_get_to_post", shopSetting);
        if (((Number) shopSetting).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object value3;
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        boolean z = false;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_store_api_no_block", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_store_api_no_block", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_store_api_no_block", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_store_api_no_block", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ECShopABSettings$STORE_API_NO_BLOCK$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_store_api_no_block", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_store_api_no_block", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_store_api_no_block", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_store_api_no_block", shopSetting);
        if (((Number) shopSetting).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object value3;
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_store_async_view_bug", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_store_async_view_bug", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_store_async_view_bug", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_store_async_view_bug", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ECShopABSettings$STORE_BAN_ASYNC_VIEW$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_store_async_view_bug", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_store_async_view_bug", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_store_async_view_bug", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_store_async_view_bug", shopSetting);
        return (Integer) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object value3;
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_store_first_screen_opt", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_store_first_screen_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_store_first_screen_opt", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_store_first_screen_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ECShopABSettings$STORE_FIRST_SCREEN_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_store_first_screen_opt", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_store_first_screen_opt", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_store_first_screen_opt", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_store_first_screen_opt", shopSetting);
        return (Integer) shopSetting;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object value3;
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        boolean z = false;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_store_multi_viewpager", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_store_multi_viewpager", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_store_multi_viewpager", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_store_multi_viewpager", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ECShopABSettings$STORE_MULTI_VIEW_PAGER$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_store_multi_viewpager", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_store_multi_viewpager", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_store_multi_viewpager", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_store_multi_viewpager", shopSetting);
        if (((Number) shopSetting).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object value3;
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        boolean z = false;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_store_pre_request_fix", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_store_pre_request_fix", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_store_pre_request_fix", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_store_pre_request_fix", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ECShopABSettings$STORE_PRE_REQUEST_FIX$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_store_pre_request_fix", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_store_pre_request_fix", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_store_pre_request_fix", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_store_pre_request_fix", shopSetting);
        if (((Number) shopSetting).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Object value2;
        Object value3;
        ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
        Object shopSetting = 0;
        if (Intrinsics.areEqual("ec_store_slice_opt", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                        value3 = shopSetting;
                    }
                    shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                        shopSetting = value2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_store_slice_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_store_slice_opt", obj, shopSetting);
                } else {
                    Object value4 = ExperimentEntityUtiilKt.setting("ec_store_slice_opt", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (value4 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = value4;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ECShopABSettings$STORE_SLICE_OPT$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_store_slice_opt", shopSetting, true)) == null) {
                value = shopSetting;
            }
            shopSetting = OptSettingManager.getHostSettings("ec_store_slice_opt", value, shopSetting);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_store_slice_opt", shopSetting, true)) != null) {
                shopSetting = value4;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_store_slice_opt", shopSetting);
        return (Integer) shopSetting;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$463(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            r0 = 1098907648(0x41800000, float:16.0)
            java.lang.Float r5 = java.lang.Float.valueOf(r0)
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get36hor2edgmar8"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_header_item_horizontal_margin"
            if (r0 == 0) goto L15
            goto L6f
        L15:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L40
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L40
            r0 = 0
        L34:
            if (r0 != 0) goto L54
            X.0NVv r0 = new X.0NVv
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L42
        L40:
            r0 = 1
            goto L34
        L42:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L4b
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L4b
            if (r0 == 0) goto L54
            goto L55
        L4b:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L54:
            r0 = 0
        L55:
            if (r0 != 0) goto Lab
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L8b
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 != 0) goto L86
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lad
            goto L86
        L6f:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L9a
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 != 0) goto L86
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lad
        L86:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> Lad
            goto Lb3
        L8b:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 != 0) goto Lab
            goto La8
        L9a:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 != 0) goto Lab
        La8:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lad
        Lab:
            r5 = r0
            goto Lb3
        Lad:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Lb3:
            java.lang.Number r5 = (java.lang.Number) r5
            float r0 = r5.floatValue()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$463(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$464(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1dynren1per3opt1"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_dynamic_render_perf_opt"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NVy r0 = new X.0NVy
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$464(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$465(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1fix1lay2swi"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_tab_switch_fix"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NVz r0 = new X.0NVz
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$465(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$466(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1hea2nic1namemo1sup3"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_header_emoji_support"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NW0 r0 = new X.0NW0
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$466(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$467(kotlin.jvm.internal.AFLambdaS311S0000000_14 r9) {
        /*
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r5 = r0.availableProcessors()
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            r0 = 2147483647(0x7fffffff, float:NaN)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C599300NVt.LIZIZ
            r9 = 0
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1hyblis1use1asytra22"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r7 = "window_hybrid_list_use_async_transform_threshold"
            if (r0 == 0) goto L1f
            goto L79
        L1f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r8 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r8 == 0) goto L4a
            boolean r0 = kotlin.text.StringsKt.isBlank(r8)
            if (r0 != 0) goto L4a
            r0 = 0
        L3e:
            if (r0 != 0) goto L5e
            X.0NWF r0 = new X.0NWF
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L4c
        L4a:
            r0 = 1
            goto L3e
        L4c:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L55
            java.lang.Object r0 = r0.fromJson(r8, r1)     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L5e
            goto L5f
        L55:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L5e:
            r0 = 0
        L5f:
            if (r0 != 0) goto Lb5
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L95
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r7, r1, r6, r0)     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto L90
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lb7
            goto L90
        L79:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto La4
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r7, r1, r6, r0)     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto L90
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lb7
        L90:
            java.lang.Object r6 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r7, r0, r6)     // Catch: java.lang.Throwable -> Lb7
            goto Lbd
        L95:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r7, r1, r6, r0)     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto Lb5
            goto Lb2
        La4:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r7, r1, r6, r0)     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto Lb5
        Lb2:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lb7
        Lb5:
            r6 = r0
            goto Lbd
        Lb7:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Lbd:
            java.lang.Number r6 = (java.lang.Number) r6
            int r0 = r6.intValue()
            if (r5 < r0) goto Lc6
            r9 = 1
        Lc6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$467(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$468(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1lau1tab2pre11"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_launch_tab_precreate"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NW1 r0 = new X.0NW1
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$468(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$469(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1lau1tas3opt1"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_launch_task_opt"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NW2 r0 = new X.0NW2
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$469(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$470(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1lau1vie1pre11"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_fragment_layout_preload"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NW6 r0 = new X.0NW6
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$470(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$471(kotlin.jvm.internal.AFLambdaS311S0000000_14 r8) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            r8 = 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1lau1vie1pre11cn"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_fragment_layout_preload_cnt"
            if (r0 == 0) goto L14
            goto L6b
        L14:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L33
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L33
            r8 = 0
        L33:
            if (r8 != 0) goto L50
            X.0NVw r0 = new X.0NVw
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto La7
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Number r5 = (java.lang.Number) r5
            int r0 = r5.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$471(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$472(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1liv1dat1opt1"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_live_data_opt"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NW8 r0 = new X.0NW8
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$472(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$473(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1pri8use1dou3num4abc"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_price_use_douyin_number_abc"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NW7 r0 = new X.0NW7
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$473(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$474(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "getWINDOW_ROOT_XML_USE_SYNC_INFLATER"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_root_xml_use_sync_inflater"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NW9 r0 = new X.0NW9
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$474(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$475(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1tab2lay2smiind3"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_tab_layout_use_smile_indicator"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NWD r0 = new X.0NWD
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$475(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$476(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            r0 = 20
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1tab2req1pag2siz"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_tab_request_page_size"
            if (r0 == 0) goto L15
            goto L6f
        L15:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L40
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L40
            r0 = 0
        L34:
            if (r0 != 0) goto L54
            X.0NVx r0 = new X.0NVx
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L42
        L40:
            r0 = 1
            goto L34
        L42:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L4b
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L4b
            if (r0 == 0) goto L54
            goto L55
        L4b:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L54:
            r0 = 0
        L55:
            if (r0 != 0) goto Lab
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L8b
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 != 0) goto L86
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lad
            goto L86
        L6f:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L9a
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 != 0) goto L86
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lad
        L86:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> Lad
            goto Lb3
        L8b:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 != 0) goto Lab
            goto La8
        L9a:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lad
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 != 0) goto Lab
        La8:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lad
        Lab:
            r5 = r0
            goto Lb3
        Lad:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Lb3:
            java.lang.Number r5 = (java.lang.Number) r5
            int r0 = r5.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$476(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$477(kotlin.jvm.internal.AFLambdaS311S0000000_14 r7) {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1tit2pre24icobin1opt1"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_title_prefix_icon_bind_opt"
            if (r0 == 0) goto L11
            goto L6b
        L11:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L3c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3c
            r0 = 0
        L30:
            if (r0 != 0) goto L50
            X.0NVu r0 = new X.0NVu
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L3e
        L3c:
            r0 = 1
            goto L30
        L3e:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L50
            goto L51
        L47:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto La7
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L87
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L82
        L6b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L96
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L82
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L82:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Laf
        L87:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
            goto La4
        L96:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto La7
        La4:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        La7:
            r5 = r0
            goto Laf
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        Laf:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$477(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        PitayaCep cepCore;
        IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        if (featureCore != null && (cepCore = featureCore.getCepCore()) != null) {
            for (Map.Entry<String, ConcurrentHashMap<String, PTYCepCallback>> entry : AdCepManager.LIZ.entrySet()) {
                String key = entry.getKey();
                for (Map.Entry<String, PTYCepCallback> entry2 : entry.getValue().entrySet()) {
                    cepCore.registerCallback(key, entry2.getKey(), entry2.getValue(), PTYCepCallbackMode.SUCCESS_AND_ERROR);
                }
            }
            for (Map.Entry<String, PTYCepFunction> entry3 : AdCepManager.LIZIZ.entrySet()) {
                cepCore.registerFunction(entry3.getKey(), entry3.getValue());
            }
            AdCepManager.LIZ.clear();
            AdCepManager.LIZIZ.clear();
            return cepCore;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$66(kotlin.jvm.internal.AFLambdaS311S0000000_14 r5) {
        /*
            com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader r0 = com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader.a
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r0.getClass()
            java.lang.Class<com.bytedance.android.ec.hybrid.hostapi.IECHybridKevaService> r1 = com.bytedance.android.ec.hybrid.hostapi.IECHybridKevaService.class
            r0 = 0
            java.lang.Object r2 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r1, r0)
            if (r2 == 0) goto L4d
            com.bytedance.android.ec.hybrid.hostapi.IECHybridKevaService r2 = (com.bytedance.android.ec.hybrid.hostapi.IECHybridKevaService) r2
        L15:
            if (r2 == 0) goto L24
            com.bytedance.keva.Keva r1 = com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader.d
            java.lang.String r0 = "kevaRepo"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Map r0 = r2.LIZ(r1, r3)
            if (r0 != 0) goto L28
        L24:
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L28:
            java.util.Set r0 = r0.keySet()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L35:
            boolean r0 = r2.hasNext()
            r5 = 1
            if (r0 == 0) goto L52
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L35
            r3.add(r1)
            goto L35
        L4d:
            com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ECHybridKevaServiceImpl r2 = com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ECHybridKevaServiceImpl.LIZIZ()
            goto L15
        L52:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L96
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0NFS r2 = X.C0NFS.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "KevaGeckoDataLoader#updateAllConfigLoadResult(), count = "
            r1.append(r0)
            int r0 = r3.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ(r2, r0)
            java.util.Iterator r4 = r3.iterator()
        L77:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r3 = r4.next()
            java.lang.String r3 = (java.lang.String) r3
            com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader r0 = com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader.a
            r0.getClass()
            com.bytedance.android.ec.hybrid.data.gecko.DefaultGeckoDataLoader r2 = com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader.LIZIZ()
            X.0Mup r1 = new X.0Mup
            r1.<init>()
            r0 = 0
            r2.LIZ(r3, r5, r0, r1)
            goto L77
        L96:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$66(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object value;
        Boolean bool;
        Boolean bool2;
        List list;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        Boolean bool6;
        Boolean bool7;
        Boolean bool8;
        Boolean bool9;
        Boolean bool10;
        Boolean bool11;
        List list2;
        List list3;
        IHybridHostABService hostAB;
        int i = 0;
        try {
            Object obj = new Object();
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService == null || (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) == null || (value = hostAB.getValue("ecom_hybridkit_to_anniex", obj)) == null) {
                value = obj;
            }
            if (Intrinsics.areEqual(value, obj)) {
                Lazy lazy = ECLynxAnnieXExperiment.LIZ;
                return ECLynxAnnieXExperiment.LIZLLL(new C0NB5(i));
            }
            Gson gson = new Gson();
            Map map = (Map) gson.fromJson(gson.toJson(value), Map.class);
            Intrinsics.checkNotNull(map);
            Object obj2 = map.get("enable_anniex");
            if (obj2 instanceof Boolean) {
                bool = (Boolean) obj2;
            } else {
                bool = null;
            }
            Boolean bool12 = Boolean.TRUE;
            boolean zAreEqual = Intrinsics.areEqual(bool, bool12);
            Object obj3 = map.get("enable_allow_template");
            if (obj3 instanceof Boolean) {
                bool2 = (Boolean) obj3;
            } else {
                bool2 = null;
            }
            boolean zAreEqual2 = Intrinsics.areEqual(bool2, bool12);
            ArrayList arrayList = new ArrayList();
            Object obj4 = map.get("allow_template");
            if (obj4 instanceof List) {
                list = (List) obj4;
            } else {
                list = null;
            }
            if (list != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Boolean.valueOf(arrayList.add(String.valueOf(it.next()))));
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Object obj5 = map.get("disallow_template");
            if ((obj5 instanceof List) && (list3 = (List) obj5) != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Boolean.valueOf(arrayList3.add(String.valueOf(it2.next()))));
                }
            }
            Object obj6 = map.get("default_to_anniex");
            if (obj6 instanceof Boolean) {
                bool3 = (Boolean) obj6;
            } else {
                bool3 = null;
            }
            Boolean bool13 = Boolean.TRUE;
            boolean zAreEqual3 = Intrinsics.areEqual(bool3, bool13);
            Object obj7 = map.get("enable_async_setup_bridge");
            if (obj7 instanceof Boolean) {
                bool4 = (Boolean) obj7;
            } else {
                bool4 = null;
            }
            boolean zAreEqual4 = Intrinsics.areEqual(bool4, bool13);
            Object obj8 = map.get("enable_copy_model");
            if (obj8 instanceof Boolean) {
                bool5 = (Boolean) obj8;
            } else {
                bool5 = null;
            }
            boolean zAreEqual5 = Intrinsics.areEqual(bool5, bool13);
            Object obj9 = map.get("enable_decode_cache");
            if (obj9 instanceof Boolean) {
                bool6 = (Boolean) obj9;
            } else {
                bool6 = null;
            }
            boolean zAreEqual6 = Intrinsics.areEqual(bool6, bool13);
            Object obj10 = map.get("enable_method_finder_fix");
            if (obj10 instanceof Boolean) {
                bool7 = (Boolean) obj10;
            } else {
                bool7 = null;
            }
            boolean zAreEqual7 = Intrinsics.areEqual(bool7, bool13);
            Object obj11 = map.get("enable_sync_bridge_call");
            if (obj11 instanceof Boolean) {
                bool8 = (Boolean) obj11;
            } else {
                bool8 = null;
            }
            boolean zAreEqual8 = Intrinsics.areEqual(bool8, bool13);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object obj12 = map.get("allow_opt_item_type");
            if ((obj12 instanceof List) && (list2 = (List) obj12) != null) {
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(Boolean.valueOf(linkedHashSet.add(Integer.valueOf(Integer.parseInt(String.valueOf(it3.next()))))));
                }
            }
            Object obj13 = map.get("enable_pre_create");
            if (obj13 instanceof Boolean) {
                bool9 = (Boolean) obj13;
            } else {
                bool9 = null;
            }
            Boolean bool14 = Boolean.TRUE;
            boolean zAreEqual9 = Intrinsics.areEqual(bool9, bool14);
            Object obj14 = map.get("enable_pre_load");
            if (obj14 instanceof Boolean) {
                bool10 = (Boolean) obj14;
            } else {
                bool10 = null;
            }
            boolean zAreEqual10 = Intrinsics.areEqual(bool10, bool14);
            Object obj15 = map.get("enable_pre_load_template");
            if (obj15 instanceof Boolean) {
                bool11 = (Boolean) obj15;
            } else {
                bool11 = null;
            }
            boolean zAreEqual11 = Intrinsics.areEqual(bool11, bool14);
            Lazy lazy2 = ECLynxAnnieXExperiment.LIZ;
            return ECLynxAnnieXExperiment.LIZLLL(new C0NB5(zAreEqual, zAreEqual2, arrayList, arrayList3, zAreEqual3, zAreEqual4, zAreEqual5, zAreEqual6, zAreEqual7, zAreEqual8, linkedHashSet, zAreEqual9, zAreEqual10, zAreEqual11));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ann1.ECLynxAnnieXExperiment$settings$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy3 = ECLynxAnnieXExperiment.LIZ;
            return ECLynxAnnieXExperiment.LIZLLL(new C0NB5(i));
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        if (C01ZB.LIZJ) {
            float f = 18;
            float f2 = 16;
            return new C0NPL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 16, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), R.drawable.__res_0x7f081238, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF4F5E"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66FFFFFF"), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        float f3 = 16;
        return new C0NPL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 15, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), R.drawable.__res_0x7f081237, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        OptSetting optSetting;
        Integer num;
        Object valueByKey;
        Object objFromJson;
        Object hostSettings;
        Object objFromJson2;
        boolean z = false;
        try {
            optSetting = OptSetting.LIZ;
            num = 1;
            valueByKey = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$channelVisibleOpt$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "mall_category_channel_visible_opt error msg: " + e.getMessage());
        }
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("mall_category_channel_visible_opt")) {
                copyOnWriteArraySet.add("mall_category_channel_visible_opt");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("mall_category_channel_visible_opt")) {
                    try {
                        valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "mall_category_channel_visible_opt", num.intValue(), false));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$channelVisibleOpt$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                } else if (OptSettingKeva.LIZIZ("mall_category_channel_visible_opt")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("mall_category_channel_visible_opt")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("mall_category_channel_visible_opt", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("mall_category_channel_visible_opt");
                } else {
                    valueByKey = num;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("mall_category_channel_visible_opt", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (!(valueByKey instanceof Integer)) {
                    if (valueByKey != null) {
                        EnsureManager.ensureNotReachHere("OptSettings-zyh: mall_category_channel_visible_opt type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey = objFromJson2;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$channelVisibleOpt$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e3, "OptSettings-zyh exception: mall_category_channel_visible_opt type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                        }
                    }
                    valueByKey = num;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey = objFromJson2;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$channelVisibleOpt$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            hostSettings = OptSettingManager.getHostSettings("mall_category_channel_visible_opt", valueByKey, num);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("mall_category_channel_visible_opt")) {
                copyOnWriteArraySet2.add("mall_category_channel_visible_opt");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("mall_category_channel_visible_opt")) {
                    try {
                        valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "mall_category_channel_visible_opt", num.intValue(), false));
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$channelVisibleOpt$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    }
                } else if (OptSettingKeva.LIZIZ("mall_category_channel_visible_opt")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("mall_category_channel_visible_opt")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("mall_category_channel_visible_opt", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("mall_category_channel_visible_opt");
                } else {
                    valueByKey = num;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("mall_category_channel_visible_opt", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                hostSettings = num;
                if (valueByKey instanceof Integer) {
                    hostSettings = valueByKey;
                } else if (valueByKey != null) {
                    EnsureManager.ensureNotReachHere("OptSettings-zyh: mall_category_channel_visible_opt type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        hostSettings = objFromJson;
                    } catch (Exception e6) {
                        CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$channelVisibleOpt$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e6, "OptSettings-zyh exception: mall_category_channel_visible_opt type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                        hostSettings = num;
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    hostSettings = objFromJson;
                } catch (Exception e7) {
                    CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$channelVisibleOpt$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    hostSettings = num;
                }
            }
            return Boolean.valueOf(z);
        }
        if (((Number) hostSettings).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objFromJson;
        Object hostSettings;
        Object objFromJson2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            boolean z = false;
            try {
                OptSetting optSetting = OptSetting.LIZ;
                Integer num = 0;
                Object valueByKey = null;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
                    if (!copyOnWriteArraySet.contains("disable_multi_tab_lottie_res_control")) {
                        copyOnWriteArraySet.add("disable_multi_tab_lottie_res_control");
                    }
                    optSetting.getClass();
                    if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                        OptSettingKeva.LJ();
                    }
                    if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                        if (OptSettingKeva.LIZ("disable_multi_tab_lottie_res_control")) {
                            try {
                                valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "disable_multi_tab_lottie_res_control", num.intValue(), false));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$disableMultiTabLottieResControl$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        } else if (OptSettingKeva.LIZIZ("disable_multi_tab_lottie_res_control")) {
                            if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("disable_multi_tab_lottie_res_control")) {
                                ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("disable_multi_tab_lottie_res_control", 3));
                            }
                            valueByKey = C02EM.LJ.LJ("disable_multi_tab_lottie_res_control");
                        } else {
                            valueByKey = num;
                        }
                    } else {
                        valueByKey = ConfigCenter.getInstance().getValueByKey("disable_multi_tab_lottie_res_control", false);
                    }
                    if (!(valueByKey instanceof JsonElement)) {
                        if (!(valueByKey instanceof Integer)) {
                            if (valueByKey != null) {
                                EnsureManager.ensureNotReachHere("OptSettings-zyh: disable_multi_tab_lottie_res_control type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                                try {
                                    objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                                    Intrinsics.checkNotNull(objFromJson2);
                                    valueByKey = objFromJson2;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$disableMultiTabLottieResControl$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e2, "OptSettings-zyh exception: disable_multi_tab_lottie_res_control type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                                }
                            }
                            valueByKey = num;
                        }
                    } else {
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey = objFromJson2;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$disableMultiTabLottieResControl$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    hostSettings = OptSettingManager.getHostSettings("disable_multi_tab_lottie_res_control", valueByKey, num);
                } else {
                    CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
                    if (!copyOnWriteArraySet2.contains("disable_multi_tab_lottie_res_control")) {
                        copyOnWriteArraySet2.add("disable_multi_tab_lottie_res_control");
                    }
                    optSetting.getClass();
                    if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                        OptSettingKeva.LJ();
                    }
                    if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                        if (OptSettingKeva.LIZ("disable_multi_tab_lottie_res_control")) {
                            try {
                                valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "disable_multi_tab_lottie_res_control", num.intValue(), false));
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$disableMultiTabLottieResControl$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            }
                        } else if (OptSettingKeva.LIZIZ("disable_multi_tab_lottie_res_control")) {
                            if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("disable_multi_tab_lottie_res_control")) {
                                ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("disable_multi_tab_lottie_res_control", 3));
                            }
                            valueByKey = C02EM.LJ.LJ("disable_multi_tab_lottie_res_control");
                        } else {
                            valueByKey = num;
                        }
                    } else {
                        valueByKey = ConfigCenter.getInstance().getValueByKey("disable_multi_tab_lottie_res_control", false);
                    }
                    if (!(valueByKey instanceof JsonElement)) {
                        hostSettings = num;
                        if (valueByKey instanceof Integer) {
                            hostSettings = valueByKey;
                        } else if (valueByKey != null) {
                            EnsureManager.ensureNotReachHere("OptSettings-zyh: disable_multi_tab_lottie_res_control type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                            try {
                                objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                                Intrinsics.checkNotNull(objFromJson);
                                hostSettings = objFromJson;
                            } catch (Exception e5) {
                                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$disableMultiTabLottieResControl$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e5, "OptSettings-zyh exception: disable_multi_tab_lottie_res_control type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                                hostSettings = num;
                            }
                        }
                    } else {
                        try {
                            objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson);
                            hostSettings = objFromJson;
                        } catch (Exception e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$disableMultiTabLottieResControl$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            hostSettings = num;
                        }
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
            } catch (Exception e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$disableMultiTabLottieResControl$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e7, "disable_multi_tab_lottie_res_control error msg: " + e7.getMessage());
            }
            callResult.value = Boolean.valueOf(z);
        }
        return (Boolean) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object valueByKey;
        Object objFromJson;
        Object hostSettings;
        Object valueByKey2;
        Object objFromJson2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            boolean z = false;
            try {
                OptSetting optSetting = OptSetting.LIZ;
                Integer num = 1;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
                    if (!copyOnWriteArraySet.contains("mall_category_sticky_tab_clip_fix")) {
                        copyOnWriteArraySet.add("mall_category_sticky_tab_clip_fix");
                    }
                    optSetting.getClass();
                    if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                        OptSettingKeva.LJ();
                    }
                    if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                        if (OptSettingKeva.LIZ("mall_category_sticky_tab_clip_fix")) {
                            try {
                                valueByKey2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "mall_category_sticky_tab_clip_fix", num.intValue(), false));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$stickyTabClipRectFix$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                valueByKey2 = null;
                            }
                        } else if (OptSettingKeva.LIZIZ("mall_category_sticky_tab_clip_fix")) {
                            if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("mall_category_sticky_tab_clip_fix")) {
                                ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("mall_category_sticky_tab_clip_fix", 3));
                            }
                            valueByKey2 = C02EM.LJ.LJ("mall_category_sticky_tab_clip_fix");
                        } else {
                            valueByKey2 = num;
                        }
                    } else {
                        valueByKey2 = ConfigCenter.getInstance().getValueByKey("mall_category_sticky_tab_clip_fix", false);
                    }
                    if (!(valueByKey2 instanceof JsonElement)) {
                        if (!(valueByKey2 instanceof Integer)) {
                            if (valueByKey2 != null) {
                                EnsureManager.ensureNotReachHere("OptSettings-zyh: mall_category_sticky_tab_clip_fix type is not match, cur: " + valueByKey2.getClass() + ", defaultValue: " + num.getClass());
                                try {
                                    objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey2), (Class) num.getClass());
                                    Intrinsics.checkNotNull(objFromJson2);
                                    valueByKey2 = objFromJson2;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$stickyTabClipRectFix$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e2, "OptSettings-zyh exception: mall_category_sticky_tab_clip_fix type is not match, cur: " + valueByKey2.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                                }
                            }
                            valueByKey2 = num;
                        }
                    } else {
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey2), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey2 = objFromJson2;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$stickyTabClipRectFix$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    hostSettings = OptSettingManager.getHostSettings("mall_category_sticky_tab_clip_fix", valueByKey2, num);
                } else {
                    CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
                    if (!copyOnWriteArraySet2.contains("mall_category_sticky_tab_clip_fix")) {
                        copyOnWriteArraySet2.add("mall_category_sticky_tab_clip_fix");
                    }
                    optSetting.getClass();
                    if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                        OptSettingKeva.LJ();
                    }
                    if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                        if (OptSettingKeva.LIZ("mall_category_sticky_tab_clip_fix")) {
                            try {
                                valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "mall_category_sticky_tab_clip_fix", num.intValue(), false));
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$stickyTabClipRectFix$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                valueByKey = null;
                            }
                        } else if (OptSettingKeva.LIZIZ("mall_category_sticky_tab_clip_fix")) {
                            if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("mall_category_sticky_tab_clip_fix")) {
                                ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("mall_category_sticky_tab_clip_fix", 3));
                            }
                            valueByKey = C02EM.LJ.LJ("mall_category_sticky_tab_clip_fix");
                        } else {
                            valueByKey = num;
                        }
                    } else {
                        valueByKey = ConfigCenter.getInstance().getValueByKey("mall_category_sticky_tab_clip_fix", false);
                    }
                    if (!(valueByKey instanceof JsonElement)) {
                        hostSettings = num;
                        if (valueByKey instanceof Integer) {
                            hostSettings = valueByKey;
                        } else if (valueByKey != null) {
                            EnsureManager.ensureNotReachHere("OptSettings-zyh: mall_category_sticky_tab_clip_fix type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                            try {
                                objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                                Intrinsics.checkNotNull(objFromJson);
                                hostSettings = objFromJson;
                            } catch (Exception e5) {
                                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$stickyTabClipRectFix$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e5, "OptSettings-zyh exception: mall_category_sticky_tab_clip_fix type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                                hostSettings = num;
                            }
                        }
                    } else {
                        try {
                            objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson);
                            hostSettings = objFromJson;
                        } catch (Exception e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$stickyTabClipRectFix$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            hostSettings = num;
                        }
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
            } catch (Exception e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategorySettingCenter$stickyTabClipRectFix$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e7, "mall_category_sticky_tab_clip_fix error msg: " + e7.getMessage());
            }
            callResult.value = Boolean.valueOf(z);
        }
        return (Boolean) callScope.getCallResult().value;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x027d A[Catch: Exception -> 0x031e, TryCatch #2 {Exception -> 0x031e, blocks: (B:3:0x000a, B:6:0x001f, B:8:0x0027, B:9:0x002a, B:11:0x0033, B:13:0x0039, B:15:0x003f, B:16:0x0042, B:18:0x0048, B:20:0x004e, B:51:0x00fd, B:53:0x0101, B:58:0x010a, B:61:0x014a, B:128:0x0317, B:129:0x031b, B:65:0x0195, B:39:0x00c1, B:41:0x00d2, B:43:0x00d8, B:45:0x00dc, B:47:0x00e4, B:49:0x00ee, B:50:0x00f7, B:40:0x00c9, B:67:0x019b, B:69:0x01a3, B:70:0x01a6, B:72:0x01af, B:74:0x01b5, B:76:0x01bb, B:77:0x01be, B:79:0x01c4, B:81:0x01ca, B:112:0x0279, B:114:0x027d, B:120:0x0289, B:123:0x02c9, B:126:0x0312, B:100:0x023d, B:102:0x024e, B:104:0x0254, B:106:0x0258, B:108:0x0260, B:110:0x026a, B:111:0x0273, B:101:0x0245, B:59:0x012f, B:121:0x02ae, B:62:0x0176, B:124:0x02f5), top: B:140:0x000a, inners: #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101 A[Catch: Exception -> 0x031e, TryCatch #2 {Exception -> 0x031e, blocks: (B:3:0x000a, B:6:0x001f, B:8:0x0027, B:9:0x002a, B:11:0x0033, B:13:0x0039, B:15:0x003f, B:16:0x0042, B:18:0x0048, B:20:0x004e, B:51:0x00fd, B:53:0x0101, B:58:0x010a, B:61:0x014a, B:128:0x0317, B:129:0x031b, B:65:0x0195, B:39:0x00c1, B:41:0x00d2, B:43:0x00d8, B:45:0x00dc, B:47:0x00e4, B:49:0x00ee, B:50:0x00f7, B:40:0x00c9, B:67:0x019b, B:69:0x01a3, B:70:0x01a6, B:72:0x01af, B:74:0x01b5, B:76:0x01bb, B:77:0x01be, B:79:0x01c4, B:81:0x01ca, B:112:0x0279, B:114:0x027d, B:120:0x0289, B:123:0x02c9, B:126:0x0312, B:100:0x023d, B:102:0x024e, B:104:0x0254, B:106:0x0258, B:108:0x0260, B:110:0x026a, B:111:0x0273, B:101:0x0245, B:59:0x012f, B:121:0x02ae, B:62:0x0176, B:124:0x02f5), top: B:140:0x000a, inners: #5, #6, #7, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$554(kotlin.jvm.internal.AFLambdaS311S0000000_14 r14) {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS311S0000000_14.invoke$554(kotlin.jvm.internal.AFLambdaS311S0000000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objFromJson;
        Object objFromJson2;
        OptSetting optSetting = OptSetting.LIZ;
        Object hostSettings = Boolean.FALSE;
        Object valueByKey = null;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("ecom_mall_feed_product_card_click_prefetch")) {
                copyOnWriteArraySet.add("ecom_mall_feed_product_card_click_prefetch");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_click_prefetch")) {
                    try {
                        if (hostSettings instanceof Integer) {
                            valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_prefetch", ((Number) hostSettings).intValue(), false));
                        } else {
                            valueByKey = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_prefetch", false, false));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_click_prefetch")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_click_prefetch")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_click_prefetch", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_click_prefetch");
                } else {
                    valueByKey = hostSettings;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_click_prefetch", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (!(valueByKey instanceof Boolean)) {
                    if (valueByKey != null) {
                        EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_click_prefetch type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + hostSettings.getClass());
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) hostSettings.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey = objFromJson2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2, "OptSettings-zyh exception: ecom_mall_feed_product_card_click_prefetch type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + hostSettings.getClass() + ", and trans fail");
                        }
                    }
                    valueByKey = hostSettings;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) hostSettings.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey = objFromJson2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            hostSettings = OptSettingManager.getHostSettings("ecom_mall_feed_product_card_click_prefetch", valueByKey, hostSettings);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("ecom_mall_feed_product_card_click_prefetch")) {
                copyOnWriteArraySet2.add("ecom_mall_feed_product_card_click_prefetch");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_click_prefetch")) {
                    try {
                        if (hostSettings instanceof Integer) {
                            valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_prefetch", ((Number) hostSettings).intValue(), false));
                        } else {
                            valueByKey = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_prefetch", false, false));
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_click_prefetch")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_click_prefetch")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_click_prefetch", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_click_prefetch");
                } else {
                    valueByKey = hostSettings;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_click_prefetch", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (valueByKey instanceof Boolean) {
                    hostSettings = valueByKey;
                } else if (valueByKey != null) {
                    EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_click_prefetch type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + hostSettings.getClass());
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) hostSettings.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        hostSettings = objFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e5, "OptSettings-zyh exception: ecom_mall_feed_product_card_click_prefetch type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + hostSettings.getClass() + ", and trans fail");
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) hostSettings.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    hostSettings = objFromJson;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return (Boolean) hostSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objFromJson;
        Object hostSettings;
        Object objFromJson2;
        OptSetting optSetting = OptSetting.LIZ;
        Integer num = 0;
        Object valueByKey = null;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("ecom_mall_feed_product_card_click_prefetch_max_count")) {
                copyOnWriteArraySet.add("ecom_mall_feed_product_card_click_prefetch_max_count");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_click_prefetch_max_count")) {
                    try {
                        valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_prefetch_max_count", num.intValue(), false));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_click_prefetch_max_count")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_click_prefetch_max_count")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_click_prefetch_max_count", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_click_prefetch_max_count");
                } else {
                    valueByKey = num;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_click_prefetch_max_count", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (!(valueByKey instanceof Integer)) {
                    if (valueByKey != null) {
                        EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_click_prefetch_max_count type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey = objFromJson2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2, "OptSettings-zyh exception: ecom_mall_feed_product_card_click_prefetch_max_count type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                        }
                    }
                    valueByKey = num;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey = objFromJson2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            hostSettings = OptSettingManager.getHostSettings("ecom_mall_feed_product_card_click_prefetch_max_count", valueByKey, num);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("ecom_mall_feed_product_card_click_prefetch_max_count")) {
                copyOnWriteArraySet2.add("ecom_mall_feed_product_card_click_prefetch_max_count");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_click_prefetch_max_count")) {
                    try {
                        valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_prefetch_max_count", num.intValue(), false));
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_click_prefetch_max_count")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_click_prefetch_max_count")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_click_prefetch_max_count", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_click_prefetch_max_count");
                } else {
                    valueByKey = num;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_click_prefetch_max_count", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                hostSettings = num;
                if (valueByKey instanceof Integer) {
                    hostSettings = valueByKey;
                } else if (valueByKey != null) {
                    EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_click_prefetch_max_count type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        hostSettings = objFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e5, "OptSettings-zyh exception: ecom_mall_feed_product_card_click_prefetch_max_count type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                        hostSettings = num;
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    hostSettings = objFromJson;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    hostSettings = num;
                }
            }
        }
        return (Integer) hostSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object valueByKey;
        Object objFromJson;
        Object valueByKey2;
        Object objFromJson2;
        OptSetting optSetting = OptSetting.LIZ;
        Object arrayList = new ArrayList();
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("ecom_mall_feed_product_card_click_trans_types")) {
                copyOnWriteArraySet.add("ecom_mall_feed_product_card_click_trans_types");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_click_trans_types")) {
                    try {
                        if (arrayList instanceof Integer) {
                            valueByKey2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Number) arrayList).intValue(), false));
                        } else if (arrayList instanceof Boolean) {
                            valueByKey2 = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Boolean) arrayList).booleanValue(), false));
                        } else if (arrayList instanceof Float) {
                            valueByKey2 = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Number) arrayList).floatValue(), false));
                        } else if (arrayList instanceof Double) {
                            valueByKey2 = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Number) arrayList).doubleValue(), false));
                        } else if (arrayList instanceof String) {
                            valueByKey2 = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", (String) arrayList, false);
                        } else if (arrayList instanceof Long) {
                            valueByKey2 = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Number) arrayList).longValue(), false));
                        } else if (Intrinsics.areEqual(arrayList.getClass(), String[].class)) {
                            valueByKey2 = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_click_trans_types", false);
                        } else {
                            valueByKey2 = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_click_trans_types", false, true, JsonElement.class);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        valueByKey2 = null;
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_click_trans_types")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_click_trans_types")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_click_trans_types", 3));
                    }
                    valueByKey2 = C02EM.LJ.LJ("ecom_mall_feed_product_card_click_trans_types");
                } else {
                    valueByKey2 = arrayList;
                }
            } else {
                valueByKey2 = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_click_trans_types", false);
            }
            if (!(valueByKey2 instanceof JsonElement)) {
                if (!(valueByKey2 instanceof ArrayList)) {
                    if (valueByKey2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("OptSettings-zyh: ");
                        sb.append("ecom_mall_feed_product_card_click_trans_types");
                        sb.append(" type is not match, cur: ");
                        sb.append(valueByKey2.getClass());
                        sb.append(", defaultValue: ");
                        sb.append(arrayList.getClass());
                        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey2), (Class) arrayList.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey2 = objFromJson2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("OptSettings-zyh exception: ");
                            sb2.append("ecom_mall_feed_product_card_click_trans_types");
                            sb2.append(" type is not match, cur: ");
                            sb2.append(valueByKey2.getClass());
                            sb2.append(", defaultValue: ");
                            sb2.append(arrayList.getClass());
                            sb2.append(", and trans fail");
                            EnsureManager.ensureNotReachHere(e2, StringBuilderCache.release(sb2));
                        }
                    }
                    valueByKey2 = arrayList;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey2), (Class) arrayList.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey2 = objFromJson2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            arrayList = OptSettingManager.getHostSettings("ecom_mall_feed_product_card_click_trans_types", valueByKey2, arrayList);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("ecom_mall_feed_product_card_click_trans_types")) {
                copyOnWriteArraySet2.add("ecom_mall_feed_product_card_click_trans_types");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_click_trans_types")) {
                    try {
                        if (arrayList instanceof Integer) {
                            valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Number) arrayList).intValue(), false));
                        } else if (arrayList instanceof Boolean) {
                            valueByKey = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Boolean) arrayList).booleanValue(), false));
                        } else if (arrayList instanceof Float) {
                            valueByKey = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Number) arrayList).floatValue(), false));
                        } else if (arrayList instanceof Double) {
                            valueByKey = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Number) arrayList).doubleValue(), false));
                        } else if (arrayList instanceof String) {
                            valueByKey = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", (String) arrayList, false);
                        } else if (arrayList instanceof Long) {
                            valueByKey = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_types", ((Number) arrayList).longValue(), false));
                        } else if (Intrinsics.areEqual(arrayList.getClass(), String[].class)) {
                            valueByKey = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_click_trans_types", false);
                        } else {
                            valueByKey = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_click_trans_types", false, true, JsonElement.class);
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        valueByKey = null;
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_click_trans_types")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_click_trans_types")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_click_trans_types", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_click_trans_types");
                } else {
                    valueByKey = arrayList;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_click_trans_types", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (valueByKey instanceof ArrayList) {
                    arrayList = valueByKey;
                } else if (valueByKey != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OptSettings-zyh: ");
                    sb3.append("ecom_mall_feed_product_card_click_trans_types");
                    sb3.append(" type is not match, cur: ");
                    sb3.append(valueByKey.getClass());
                    sb3.append(", defaultValue: ");
                    sb3.append(arrayList.getClass());
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) arrayList.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        arrayList = objFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("OptSettings-zyh exception: ");
                        sb4.append("ecom_mall_feed_product_card_click_trans_types");
                        sb4.append(" type is not match, cur: ");
                        sb4.append(valueByKey.getClass());
                        sb4.append(", defaultValue: ");
                        sb4.append(arrayList.getClass());
                        sb4.append(", and trans fail");
                        EnsureManager.ensureNotReachHere(e5, StringBuilderCache.release(sb4));
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) arrayList.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    arrayList = objFromJson;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return (ArrayList) arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object valueByKey;
        Object objFromJson;
        Object valueByKey2;
        Object objFromJson2;
        OptSetting optSetting = OptSetting.LIZ;
        Object arrayList = new ArrayList();
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("ecom_mall_feed_product_card_click_trans_type_seconds")) {
                copyOnWriteArraySet.add("ecom_mall_feed_product_card_click_trans_type_seconds");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_click_trans_type_seconds")) {
                    try {
                        if (arrayList instanceof Integer) {
                            valueByKey2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Number) arrayList).intValue(), false));
                        } else if (arrayList instanceof Boolean) {
                            valueByKey2 = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Boolean) arrayList).booleanValue(), false));
                        } else if (arrayList instanceof Float) {
                            valueByKey2 = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Number) arrayList).floatValue(), false));
                        } else if (arrayList instanceof Double) {
                            valueByKey2 = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Number) arrayList).doubleValue(), false));
                        } else if (arrayList instanceof String) {
                            valueByKey2 = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", (String) arrayList, false);
                        } else if (arrayList instanceof Long) {
                            valueByKey2 = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Number) arrayList).longValue(), false));
                        } else if (Intrinsics.areEqual(arrayList.getClass(), String[].class)) {
                            valueByKey2 = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_click_trans_type_seconds", false);
                        } else {
                            valueByKey2 = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_click_trans_type_seconds", false, true, JsonElement.class);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        valueByKey2 = null;
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_click_trans_type_seconds")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_click_trans_type_seconds")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_click_trans_type_seconds", 3));
                    }
                    valueByKey2 = C02EM.LJ.LJ("ecom_mall_feed_product_card_click_trans_type_seconds");
                } else {
                    valueByKey2 = arrayList;
                }
            } else {
                valueByKey2 = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_click_trans_type_seconds", false);
            }
            if (!(valueByKey2 instanceof JsonElement)) {
                if (!(valueByKey2 instanceof ArrayList)) {
                    if (valueByKey2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("OptSettings-zyh: ");
                        sb.append("ecom_mall_feed_product_card_click_trans_type_seconds");
                        sb.append(" type is not match, cur: ");
                        sb.append(valueByKey2.getClass());
                        sb.append(", defaultValue: ");
                        sb.append(arrayList.getClass());
                        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey2), (Class) arrayList.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey2 = objFromJson2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("OptSettings-zyh exception: ");
                            sb2.append("ecom_mall_feed_product_card_click_trans_type_seconds");
                            sb2.append(" type is not match, cur: ");
                            sb2.append(valueByKey2.getClass());
                            sb2.append(", defaultValue: ");
                            sb2.append(arrayList.getClass());
                            sb2.append(", and trans fail");
                            EnsureManager.ensureNotReachHere(e2, StringBuilderCache.release(sb2));
                        }
                    }
                    valueByKey2 = arrayList;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey2), (Class) arrayList.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey2 = objFromJson2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            arrayList = OptSettingManager.getHostSettings("ecom_mall_feed_product_card_click_trans_type_seconds", valueByKey2, arrayList);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("ecom_mall_feed_product_card_click_trans_type_seconds")) {
                copyOnWriteArraySet2.add("ecom_mall_feed_product_card_click_trans_type_seconds");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_click_trans_type_seconds")) {
                    try {
                        if (arrayList instanceof Integer) {
                            valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Number) arrayList).intValue(), false));
                        } else if (arrayList instanceof Boolean) {
                            valueByKey = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Boolean) arrayList).booleanValue(), false));
                        } else if (arrayList instanceof Float) {
                            valueByKey = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Number) arrayList).floatValue(), false));
                        } else if (arrayList instanceof Double) {
                            valueByKey = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Number) arrayList).doubleValue(), false));
                        } else if (arrayList instanceof String) {
                            valueByKey = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", (String) arrayList, false);
                        } else if (arrayList instanceof Long) {
                            valueByKey = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_click_trans_type_seconds", ((Number) arrayList).longValue(), false));
                        } else if (Intrinsics.areEqual(arrayList.getClass(), String[].class)) {
                            valueByKey = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_click_trans_type_seconds", false);
                        } else {
                            valueByKey = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_click_trans_type_seconds", false, true, JsonElement.class);
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        valueByKey = null;
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_click_trans_type_seconds")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_click_trans_type_seconds")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_click_trans_type_seconds", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_click_trans_type_seconds");
                } else {
                    valueByKey = arrayList;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_click_trans_type_seconds", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (valueByKey instanceof ArrayList) {
                    arrayList = valueByKey;
                } else if (valueByKey != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OptSettings-zyh: ");
                    sb3.append("ecom_mall_feed_product_card_click_trans_type_seconds");
                    sb3.append(" type is not match, cur: ");
                    sb3.append(valueByKey.getClass());
                    sb3.append(", defaultValue: ");
                    sb3.append(arrayList.getClass());
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) arrayList.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        arrayList = objFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("OptSettings-zyh exception: ");
                        sb4.append("ecom_mall_feed_product_card_click_trans_type_seconds");
                        sb4.append(" type is not match, cur: ");
                        sb4.append(valueByKey.getClass());
                        sb4.append(", defaultValue: ");
                        sb4.append(arrayList.getClass());
                        sb4.append(", and trans fail");
                        EnsureManager.ensureNotReachHere(e5, StringBuilderCache.release(sb4));
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) arrayList.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    arrayList = objFromJson;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return (ArrayList) arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objFromJson;
        Object objFromJson2;
        OptSetting optSetting = OptSetting.LIZ;
        Object hostSettings = Boolean.FALSE;
        Object valueByKey = null;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("ecom_mall_feed_product_card_ai_prefetch")) {
                copyOnWriteArraySet.add("ecom_mall_feed_product_card_ai_prefetch");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_ai_prefetch")) {
                    try {
                        if (hostSettings instanceof Integer) {
                            valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_ai_prefetch", ((Number) hostSettings).intValue(), false));
                        } else {
                            valueByKey = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_ai_prefetch", false, false));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_ai_prefetch")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_ai_prefetch")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_ai_prefetch", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_ai_prefetch");
                } else {
                    valueByKey = hostSettings;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_ai_prefetch", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (!(valueByKey instanceof Boolean)) {
                    if (valueByKey != null) {
                        EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_ai_prefetch type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + hostSettings.getClass());
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) hostSettings.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey = objFromJson2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2, "OptSettings-zyh exception: ecom_mall_feed_product_card_ai_prefetch type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + hostSettings.getClass() + ", and trans fail");
                        }
                    }
                    valueByKey = hostSettings;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) hostSettings.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey = objFromJson2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            hostSettings = OptSettingManager.getHostSettings("ecom_mall_feed_product_card_ai_prefetch", valueByKey, hostSettings);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("ecom_mall_feed_product_card_ai_prefetch")) {
                copyOnWriteArraySet2.add("ecom_mall_feed_product_card_ai_prefetch");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_ai_prefetch")) {
                    try {
                        if (hostSettings instanceof Integer) {
                            valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_ai_prefetch", ((Number) hostSettings).intValue(), false));
                        } else {
                            valueByKey = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_ai_prefetch", false, false));
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_ai_prefetch")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_ai_prefetch")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_ai_prefetch", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_ai_prefetch");
                } else {
                    valueByKey = hostSettings;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_ai_prefetch", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (valueByKey instanceof Boolean) {
                    hostSettings = valueByKey;
                } else if (valueByKey != null) {
                    EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_ai_prefetch type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + hostSettings.getClass());
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) hostSettings.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        hostSettings = objFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e5, "OptSettings-zyh exception: ecom_mall_feed_product_card_ai_prefetch type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + hostSettings.getClass() + ", and trans fail");
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) hostSettings.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    hostSettings = objFromJson;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductCardPrefetch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return (Boolean) hostSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objFromJson;
        Object hostSettings;
        Object objFromJson2;
        OptSetting optSetting = OptSetting.LIZ;
        Integer num = 0;
        Object valueByKey = null;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("ecom_mall_feed_product_card_prefetch_max_count")) {
                copyOnWriteArraySet.add("ecom_mall_feed_product_card_prefetch_max_count");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_prefetch_max_count")) {
                    try {
                        valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_prefetch_max_count", num.intValue(), false));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_prefetch_max_count")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_prefetch_max_count")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_prefetch_max_count", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_prefetch_max_count");
                } else {
                    valueByKey = num;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_prefetch_max_count", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (!(valueByKey instanceof Integer)) {
                    if (valueByKey != null) {
                        EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_prefetch_max_count type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey = objFromJson2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2, "OptSettings-zyh exception: ecom_mall_feed_product_card_prefetch_max_count type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                        }
                    }
                    valueByKey = num;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey = objFromJson2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            hostSettings = OptSettingManager.getHostSettings("ecom_mall_feed_product_card_prefetch_max_count", valueByKey, num);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("ecom_mall_feed_product_card_prefetch_max_count")) {
                copyOnWriteArraySet2.add("ecom_mall_feed_product_card_prefetch_max_count");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_prefetch_max_count")) {
                    try {
                        valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_prefetch_max_count", num.intValue(), false));
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_prefetch_max_count")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_prefetch_max_count")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_prefetch_max_count", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_prefetch_max_count");
                } else {
                    valueByKey = num;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_prefetch_max_count", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                hostSettings = num;
                if (valueByKey instanceof Integer) {
                    hostSettings = valueByKey;
                } else if (valueByKey != null) {
                    EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_prefetch_max_count type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        hostSettings = objFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e5, "OptSettings-zyh exception: ecom_mall_feed_product_card_prefetch_max_count type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                        hostSettings = num;
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    hostSettings = objFromJson;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchMax$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    hostSettings = num;
                }
            }
        }
        return (Integer) hostSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object objFromJson;
        Object hostSettings;
        Object objFromJson2;
        OptSetting optSetting = OptSetting.LIZ;
        Integer num = 0;
        Object valueByKey = null;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("ecom_mall_feed_product_card_ctr_threshold")) {
                copyOnWriteArraySet.add("ecom_mall_feed_product_card_ctr_threshold");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_ctr_threshold")) {
                    try {
                        valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_ctr_threshold", num.intValue(), false));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchThreshold$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_ctr_threshold")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_ctr_threshold")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_ctr_threshold", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_ctr_threshold");
                } else {
                    valueByKey = num;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_ctr_threshold", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (!(valueByKey instanceof Integer)) {
                    if (valueByKey != null) {
                        EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_ctr_threshold type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey = objFromJson2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchThreshold$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2, "OptSettings-zyh exception: ecom_mall_feed_product_card_ctr_threshold type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                        }
                    }
                    valueByKey = num;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey = objFromJson2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchThreshold$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            hostSettings = OptSettingManager.getHostSettings("ecom_mall_feed_product_card_ctr_threshold", valueByKey, num);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("ecom_mall_feed_product_card_ctr_threshold")) {
                copyOnWriteArraySet2.add("ecom_mall_feed_product_card_ctr_threshold");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_ctr_threshold")) {
                    try {
                        valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_ctr_threshold", num.intValue(), false));
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchThreshold$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_ctr_threshold")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_ctr_threshold")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_ctr_threshold", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_ctr_threshold");
                } else {
                    valueByKey = num;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_ctr_threshold", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                hostSettings = num;
                if (valueByKey instanceof Integer) {
                    hostSettings = valueByKey;
                } else if (valueByKey != null) {
                    EnsureManager.ensureNotReachHere("OptSettings-zyh: ecom_mall_feed_product_card_ctr_threshold type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass());
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) num.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        hostSettings = objFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchThreshold$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e5, "OptSettings-zyh exception: ecom_mall_feed_product_card_ctr_threshold type is not match, cur: " + valueByKey.getClass() + ", defaultValue: " + num.getClass() + ", and trans fail");
                        hostSettings = num;
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) num.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    hostSettings = objFromJson;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchThreshold$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    hostSettings = num;
                }
            }
        }
        return (Integer) hostSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object valueByKey;
        Object objFromJson;
        Object valueByKey2;
        Object objFromJson2;
        OptSetting optSetting = OptSetting.LIZ;
        Object arrayList = new ArrayList();
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("ecom_mall_feed_product_card_trans_types")) {
                copyOnWriteArraySet.add("ecom_mall_feed_product_card_trans_types");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_trans_types")) {
                    try {
                        if (arrayList instanceof Integer) {
                            valueByKey2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Number) arrayList).intValue(), false));
                        } else if (arrayList instanceof Boolean) {
                            valueByKey2 = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Boolean) arrayList).booleanValue(), false));
                        } else if (arrayList instanceof Float) {
                            valueByKey2 = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Number) arrayList).floatValue(), false));
                        } else if (arrayList instanceof Double) {
                            valueByKey2 = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Number) arrayList).doubleValue(), false));
                        } else if (arrayList instanceof String) {
                            valueByKey2 = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", (String) arrayList, false);
                        } else if (arrayList instanceof Long) {
                            valueByKey2 = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Number) arrayList).longValue(), false));
                        } else if (Intrinsics.areEqual(arrayList.getClass(), String[].class)) {
                            valueByKey2 = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_trans_types", false);
                        } else {
                            valueByKey2 = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_trans_types", false, true, JsonElement.class);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        valueByKey2 = null;
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_trans_types")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_trans_types")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_trans_types", 3));
                    }
                    valueByKey2 = C02EM.LJ.LJ("ecom_mall_feed_product_card_trans_types");
                } else {
                    valueByKey2 = arrayList;
                }
            } else {
                valueByKey2 = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_trans_types", false);
            }
            if (!(valueByKey2 instanceof JsonElement)) {
                if (!(valueByKey2 instanceof ArrayList)) {
                    if (valueByKey2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("OptSettings-zyh: ");
                        sb.append("ecom_mall_feed_product_card_trans_types");
                        sb.append(" type is not match, cur: ");
                        sb.append(valueByKey2.getClass());
                        sb.append(", defaultValue: ");
                        sb.append(arrayList.getClass());
                        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey2), (Class) arrayList.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey2 = objFromJson2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("OptSettings-zyh exception: ");
                            sb2.append("ecom_mall_feed_product_card_trans_types");
                            sb2.append(" type is not match, cur: ");
                            sb2.append(valueByKey2.getClass());
                            sb2.append(", defaultValue: ");
                            sb2.append(arrayList.getClass());
                            sb2.append(", and trans fail");
                            EnsureManager.ensureNotReachHere(e2, StringBuilderCache.release(sb2));
                        }
                    }
                    valueByKey2 = arrayList;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey2), (Class) arrayList.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey2 = objFromJson2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            arrayList = OptSettingManager.getHostSettings("ecom_mall_feed_product_card_trans_types", valueByKey2, arrayList);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("ecom_mall_feed_product_card_trans_types")) {
                copyOnWriteArraySet2.add("ecom_mall_feed_product_card_trans_types");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_trans_types")) {
                    try {
                        if (arrayList instanceof Integer) {
                            valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Number) arrayList).intValue(), false));
                        } else if (arrayList instanceof Boolean) {
                            valueByKey = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Boolean) arrayList).booleanValue(), false));
                        } else if (arrayList instanceof Float) {
                            valueByKey = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Number) arrayList).floatValue(), false));
                        } else if (arrayList instanceof Double) {
                            valueByKey = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Number) arrayList).doubleValue(), false));
                        } else if (arrayList instanceof String) {
                            valueByKey = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", (String) arrayList, false);
                        } else if (arrayList instanceof Long) {
                            valueByKey = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_types", ((Number) arrayList).longValue(), false));
                        } else if (Intrinsics.areEqual(arrayList.getClass(), String[].class)) {
                            valueByKey = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_trans_types", false);
                        } else {
                            valueByKey = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_trans_types", false, true, JsonElement.class);
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        valueByKey = null;
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_trans_types")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_trans_types")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_trans_types", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_trans_types");
                } else {
                    valueByKey = arrayList;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_trans_types", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (valueByKey instanceof ArrayList) {
                    arrayList = valueByKey;
                } else if (valueByKey != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OptSettings-zyh: ");
                    sb3.append("ecom_mall_feed_product_card_trans_types");
                    sb3.append(" type is not match, cur: ");
                    sb3.append(valueByKey.getClass());
                    sb3.append(", defaultValue: ");
                    sb3.append(arrayList.getClass());
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) arrayList.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        arrayList = objFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("OptSettings-zyh exception: ");
                        sb4.append("ecom_mall_feed_product_card_trans_types");
                        sb4.append(" type is not match, cur: ");
                        sb4.append(valueByKey.getClass());
                        sb4.append(", defaultValue: ");
                        sb4.append(arrayList.getClass());
                        sb4.append(", and trans fail");
                        EnsureManager.ensureNotReachHere(e5, StringBuilderCache.release(sb4));
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) arrayList.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    arrayList = objFromJson;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return (ArrayList) arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS311S0000000_14 aFLambdaS311S0000000_14) {
        Object valueByKey;
        Object objFromJson;
        Object valueByKey2;
        Object objFromJson2;
        OptSetting optSetting = OptSetting.LIZ;
        Object arrayList = new ArrayList();
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet.contains("ecom_mall_feed_product_card_trans_type_seconds")) {
                copyOnWriteArraySet.add("ecom_mall_feed_product_card_trans_type_seconds");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_trans_type_seconds")) {
                    try {
                        if (arrayList instanceof Integer) {
                            valueByKey2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Number) arrayList).intValue(), false));
                        } else if (arrayList instanceof Boolean) {
                            valueByKey2 = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Boolean) arrayList).booleanValue(), false));
                        } else if (arrayList instanceof Float) {
                            valueByKey2 = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Number) arrayList).floatValue(), false));
                        } else if (arrayList instanceof Double) {
                            valueByKey2 = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Number) arrayList).doubleValue(), false));
                        } else if (arrayList instanceof String) {
                            valueByKey2 = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", (String) arrayList, false);
                        } else if (arrayList instanceof Long) {
                            valueByKey2 = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Number) arrayList).longValue(), false));
                        } else if (Intrinsics.areEqual(arrayList.getClass(), String[].class)) {
                            valueByKey2 = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_trans_type_seconds", false);
                        } else {
                            valueByKey2 = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_trans_type_seconds", false, true, JsonElement.class);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        valueByKey2 = null;
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_trans_type_seconds")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_trans_type_seconds")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_trans_type_seconds", 3));
                    }
                    valueByKey2 = C02EM.LJ.LJ("ecom_mall_feed_product_card_trans_type_seconds");
                } else {
                    valueByKey2 = arrayList;
                }
            } else {
                valueByKey2 = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_trans_type_seconds", false);
            }
            if (!(valueByKey2 instanceof JsonElement)) {
                if (!(valueByKey2 instanceof ArrayList)) {
                    if (valueByKey2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("OptSettings-zyh: ");
                        sb.append("ecom_mall_feed_product_card_trans_type_seconds");
                        sb.append(" type is not match, cur: ");
                        sb.append(valueByKey2.getClass());
                        sb.append(", defaultValue: ");
                        sb.append(arrayList.getClass());
                        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                        try {
                            objFromJson2 = new Gson().fromJson(new Gson().toJson(valueByKey2), (Class) arrayList.getClass());
                            Intrinsics.checkNotNull(objFromJson2);
                            valueByKey2 = objFromJson2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("OptSettings-zyh exception: ");
                            sb2.append("ecom_mall_feed_product_card_trans_type_seconds");
                            sb2.append(" type is not match, cur: ");
                            sb2.append(valueByKey2.getClass());
                            sb2.append(", defaultValue: ");
                            sb2.append(arrayList.getClass());
                            sb2.append(", and trans fail");
                            EnsureManager.ensureNotReachHere(e2, StringBuilderCache.release(sb2));
                        }
                    }
                    valueByKey2 = arrayList;
                }
            } else {
                try {
                    objFromJson2 = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey2), (Class) arrayList.getClass());
                    Intrinsics.checkNotNull(objFromJson2);
                    valueByKey2 = objFromJson2;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            arrayList = OptSettingManager.getHostSettings("ecom_mall_feed_product_card_trans_type_seconds", valueByKey2, arrayList);
        } else {
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = OptSettingKeva.LJFF;
            if (!copyOnWriteArraySet2.contains("ecom_mall_feed_product_card_trans_type_seconds")) {
                copyOnWriteArraySet2.add("ecom_mall_feed_product_card_trans_type_seconds");
            }
            optSetting.getClass();
            if (!OptSetting.LIZIZ() && C02EJ.LIZIZ() && !OptSetting.LIZ()) {
                OptSettingKeva.LJ();
            }
            if (OptSetting.LIZIZ() && !OptSettingKeva.LIZJ()) {
                if (OptSettingKeva.LIZ("ecom_mall_feed_product_card_trans_type_seconds")) {
                    try {
                        if (arrayList instanceof Integer) {
                            valueByKey = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getIntValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Number) arrayList).intValue(), false));
                        } else if (arrayList instanceof Boolean) {
                            valueByKey = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getBooleanValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Boolean) arrayList).booleanValue(), false));
                        } else if (arrayList instanceof Float) {
                            valueByKey = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getFloatValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Number) arrayList).floatValue(), false));
                        } else if (arrayList instanceof Double) {
                            valueByKey = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getDoubleValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Number) arrayList).doubleValue(), false));
                        } else if (arrayList instanceof String) {
                            valueByKey = GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getStringValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", (String) arrayList, false);
                        } else if (arrayList instanceof Long) {
                            valueByKey = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_abhook_AbTestLancet_getLongValue(ConfigCenter.getInstance(), "ecom_mall_feed_product_card_trans_type_seconds", ((Number) arrayList).longValue(), false));
                        } else if (Intrinsics.areEqual(arrayList.getClass(), String[].class)) {
                            valueByKey = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_trans_type_seconds", false);
                        } else {
                            valueByKey = ConfigCenter.getInstance().getValue("ecom_mall_feed_product_card_trans_type_seconds", false, true, JsonElement.class);
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        valueByKey = null;
                    }
                } else if (OptSettingKeva.LIZIZ("ecom_mall_feed_product_card_trans_type_seconds")) {
                    if (!OptSettingKeva.LJIIIZ && ECAppInfoService.INSTANCE.isDebugOrLocalTest() && !((HashMap) AnonymousClass0000.LIZ).containsKey("ecom_mall_feed_product_card_trans_type_seconds")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS111S1000000_14("ecom_mall_feed_product_card_trans_type_seconds", 3));
                    }
                    valueByKey = C02EM.LJ.LJ("ecom_mall_feed_product_card_trans_type_seconds");
                } else {
                    valueByKey = arrayList;
                }
            } else {
                valueByKey = ConfigCenter.getInstance().getValueByKey("ecom_mall_feed_product_card_trans_type_seconds", false);
            }
            if (!(valueByKey instanceof JsonElement)) {
                if (valueByKey instanceof ArrayList) {
                    arrayList = valueByKey;
                } else if (valueByKey != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OptSettings-zyh: ");
                    sb3.append("ecom_mall_feed_product_card_trans_type_seconds");
                    sb3.append(" type is not match, cur: ");
                    sb3.append(valueByKey.getClass());
                    sb3.append(", defaultValue: ");
                    sb3.append(arrayList.getClass());
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
                    try {
                        objFromJson = new Gson().fromJson(new Gson().toJson(valueByKey), (Class) arrayList.getClass());
                        Intrinsics.checkNotNull(objFromJson);
                        arrayList = objFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("OptSettings-zyh exception: ");
                        sb4.append("ecom_mall_feed_product_card_trans_type_seconds");
                        sb4.append(" type is not match, cur: ");
                        sb4.append(valueByKey.getClass());
                        sb4.append(", defaultValue: ");
                        sb4.append(arrayList.getClass());
                        sb4.append(", and trans fail");
                        EnsureManager.ensureNotReachHere(e5, StringBuilderCache.release(sb4));
                    }
                }
            } else {
                try {
                    objFromJson = new Gson().fromJson(new Gson().toJson((JsonElement) valueByKey), (Class) arrayList.getClass());
                    Intrinsics.checkNotNull(objFromJson);
                    arrayList = objFromJson;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$Companion$feedProductPrefetchTypeSecond$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return (ArrayList) arrayList;
    }
}
