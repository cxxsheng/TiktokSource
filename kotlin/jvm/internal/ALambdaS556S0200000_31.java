package kotlin.jvm.internal;

import X.AbstractC1510460pIf;
import X.AbstractC1510540pIn;
import X.AbstractC1511000pJX;
import X.AbstractC1511050pJc;
import X.AbstractC1530570pp6;
import X.AbstractC1531060ppt;
import X.C02MG;
import X.C1154630g2k;
import X.C11WW;
import X.C11WX;
import X.C146D;
import X.C1510510pIk;
import X.C1510810pJE;
import X.C1510820pJF;
import X.C1511100pJh;
import X.C1511300pK1;
import X.C1511380pK9;
import X.C1511400pKB;
import X.C1515770pRE;
import X.C1517800pUV;
import X.C1519210pWm;
import X.C1519360pX1;
import X.C1528640plz;
import X.C1529630pna;
import X.C1530540pp3;
import X.C1530590pp8;
import X.C1530610ppA;
import X.C1530620ppB;
import X.C1530670ppG;
import X.C1530910ppe;
import X.C1530920ppf;
import X.C1530940pph;
import X.C1531150pq2;
import X.C1531650pqq;
import X.C1531700pqv;
import X.C1531710pqw;
import X.C1533610pu0;
import X.C1534570pvY;
import X.C1534580pvZ;
import X.C1536570pym;
import X.C1550260qKr;
import X.C1554280qRL;
import X.C1555220qSr;
import X.C1555720qTf;
import X.C1555760qTj;
import X.C1555780qTl;
import X.C1557140qVx;
import X.C1561920qdf;
import X.C1573450qwG;
import X.C1573860qwv;
import X.C1573880qwx;
import X.C1574470qxu;
import X.C1EH0;
import X.C1GSN;
import X.C2207381BKr;
import X.C2321491FnE;
import X.C2321541FnJ;
import X.C2339711GbW;
import X.C2339721GbX;
import X.C513001sT;
import X.C857530Xdk;
import X.InterfaceC1511430pKE;
import X.InterfaceC1511440pKF;
import X.InterfaceC1530650ppE;
import X.InterfaceC1561950qdi;
import X.InterfaceC1575010qym;
import X.InterfaceC1575040qyp;
import X.ViewOnAttachStateChangeListenerC2343001Ggp;
import X.ViewOnAttachStateChangeListenerC2343011Ggq;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.forest.chain.fetchers.GeckoResBytesProvider;
import com.bytedance.forest.chain.fetchers.NewlyBuiltinFetcher$fetchAsync$$inlined$apply$lambda$1;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.ForestBuffer;
import com.bytedance.forest.model.HttpResponseCache;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.DownloadDepender$Companion$fetchCache$$inlined$apply$lambda$1;
import com.bytedance.forest.pollyfill.DownloadDepender$tryLoadFromCDN$$inlined$apply$lambda$1;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.forest.preload.PreLoader;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.MemoryManager;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_component.LokiComponent;
import com.bytedance.ies.android.loki_component.locator.LokiLayoutLocator;
import com.bytedance.ies.android.loki_lynx.anniex.AnnieXLokiBridgeCallback;
import com.bytedance.ies.android.loki_lynx.bridge.LokiBridgeModule;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.PreloadFontConfig;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.preload.PreLoadService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hunter.background_js.jsb.BackgroundJSBDXBridge;
import com.bytedance.ies.ugc.aweme.hunter.background_js.jsb.XBridgeBackgroundJSModule;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.iesgurd.loader.ResLoader;
import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.interaction.game.container.InteractiveActivity;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.bytedance.locallife.live.experiment.LiveLocalLifeMultiThreadOPT;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.manager.PagedCacheManager;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.lynx.jsb.CheckLoginStatusMethod;
import com.bytedance.locallife.live.lynx.jsb.StartShopCartAnimMethod;
import com.bytedance.locallife.live.lynx.syncjsb.CloseLiveLifeShelfMethod;
import com.bytedance.locallife.live.lynx.syncjsb.OpenLiveLifeGrouponPageMethod;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.permission.idl_bridge.XRequestPermissionMethod;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.tasm.LynxBackgroundRuntimeOptions;
import com.lynx.tasm.LynxGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJBulletCardViewFactory;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCardComponent;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.views.popupwebpage.AdPopUpWebBottomSheetContainer;
import com.ss.android.ugc.aweme.crossplatform.platform.webview.SingleWebView;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.init.runnable.BCMForestLoader;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.life_service.im.ILifeServiceImService;
import com.ss.android.ugc.aweme.life_service.im.LifeServiceImProxy;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.payment.popup.PlayletAnnieXCardDialog;
import com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter;
import com.ss.android.ugc.aweme.poi.delivery.lynx.PoiShopCartServiceImpl;
import com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public class ALambdaS556S0200000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(C1530540pp3 c1530540pp3, RequestParams requestParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1530540pp3;
        this.l0 = requestParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(C1530620ppB c1530620ppB, Response response, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1530620ppB;
        this.l0 = response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(AbstractC1531060ppt abstractC1531060ppt, ForestNetAPI.HttpResponse httpResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1531060ppt;
        this.l1 = httpResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(C1550260qKr c1550260qKr, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1550260qKr;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(C1555720qTf c1555720qTf, C1555760qTj c1555760qTj, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1555720qTf;
        this.l0 = c1555760qTj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(C1557140qVx c1557140qVx, SeclinkProcessStrategy seclinkProcessStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1557140qVx;
        this.l1 = seclinkProcessStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(C1GSN c1gsn, LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1gsn;
        this.l0 = lynxBackgroundRuntimeOptions;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(Context context, ContextProviderFactory contextProviderFactory, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = contextProviderFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(Context context, HunterContainerView hunterContainerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = hunterContainerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(Context context, AdPopUpWebBottomSheetContainer adPopUpWebBottomSheetContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = adPopUpWebBottomSheetContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(Context context, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(ViewGroup viewGroup, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = viewGroup;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(IContainer iContainer, Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = iContainer;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(GeckoResBytesProvider geckoResBytesProvider, Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l1 = geckoResBytesProvider;
        this.l0 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(NewlyBuiltinFetcher$fetchAsync$$inlined$apply$lambda$1 newlyBuiltinFetcher$fetchAsync$$inlined$apply$lambda$1, Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l1 = newlyBuiltinFetcher$fetchAsync$$inlined$apply$lambda$1;
        this.l0 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(ForestBuffer forestBuffer, Response response, int i) {
        super(0);
        this.$t = i;
        this.l1 = forestBuffer;
        this.l0 = response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(Response response, AbstractC1530570pp6 abstractC1530570pp6, int i) {
        super(0);
        this.$t = i;
        this.l1 = response;
        this.l0 = abstractC1530570pp6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(Response response, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = response;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(DownloadDepender$Companion$fetchCache$$inlined$apply$lambda$1 downloadDepender$Companion$fetchCache$$inlined$apply$lambda$1, Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadDepender$Companion$fetchCache$$inlined$apply$lambda$1;
        this.l0 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(DownloadDepender$tryLoadFromCDN$$inlined$apply$lambda$1 downloadDepender$tryLoadFromCDN$$inlined$apply$lambda$1, Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadDepender$tryLoadFromCDN$$inlined$apply$lambda$1;
        this.l0 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(ForestNetAPI.HttpResponse httpResponse, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l0 = httpResponse;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(PreLoader preLoader, C1529630pna c1529630pna, int i) {
        super(0);
        this.$t = i;
        this.l1 = preLoader;
        this.l0 = c1529630pna;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(MemoryManager memoryManager, C1530940pph c1530940pph, int i) {
        super(0);
        this.$t = i;
        this.l1 = memoryManager;
        this.l0 = c1530940pph;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(LokiComponent lokiComponent, IComponentView iComponentView, int i) {
        super(0);
        this.$t = i;
        this.l1 = lokiComponent;
        this.l0 = iComponentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(LokiComponent lokiComponent, Function2 function2, int i) {
        super(0);
        this.$t = i;
        this.l1 = lokiComponent;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(AnnieXLokiBridgeCallback annieXLokiBridgeCallback, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = annieXLokiBridgeCallback;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(LokiBridgeModule.AnonymousClass3 anonymousClass3, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = anonymousClass3;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(ArgusContainerDelegate argusContainerDelegate, AspectContext aspectContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = argusContainerDelegate;
        this.l0 = aspectContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(IBulletLifeCycle iBulletLifeCycle, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l0 = iBulletLifeCycle;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(RouterOpenConfig routerOpenConfig, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l0 = routerOpenConfig;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(PreLoadService preLoadService, PreloadFontConfig preloadFontConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = preLoadService;
        this.l0 = preloadFontConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(BulletContainerView bulletContainerView, BulletContainerView bulletContainerView2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = bulletContainerView;
        this.l0 = bulletContainerView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(HunterContainerView hunterContainerView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = hunterContainerView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(ResLoader resLoader, C1531150pq2 c1531150pq2, int i) {
        super(0);
        this.$t = i;
        this.l1 = resLoader;
        this.l0 = c1531150pq2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(InteractiveActivity interactiveActivity, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactiveActivity;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(InteractiveActivity interactiveActivity, Configuration configuration, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactiveActivity;
        this.l0 = configuration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(InteractiveActivity interactiveActivity, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactiveActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine, LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2, HashMap<String, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = liveLocalLifeShelfDSLEngine;
        this.l0 = liveLocalLifeShelfDSLEngine2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(LiveGoodsShelvesViewModel liveGoodsShelvesViewModel, C1511380pK9 c1511380pK9, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveGoodsShelvesViewModel;
        this.l1 = c1511380pK9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(CheckLoginStatusMethod checkLoginStatusMethod, CheckLoginStatusMethod checkLoginStatusMethod2, Function1<? super Map<String, ? extends Object>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = checkLoginStatusMethod;
        this.l0 = checkLoginStatusMethod2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(StartShopCartAnimMethod startShopCartAnimMethod, StartShopCartAnimMethod startShopCartAnimMethod2, HashMap<String, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = startShopCartAnimMethod;
        this.l0 = startShopCartAnimMethod2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(XRequestPermissionMethod xRequestPermissionMethod, IBDXBridgeContext iBDXBridgeContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = xRequestPermissionMethod;
        this.l0 = iBDXBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions, C1GSN c1gsn, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxBackgroundRuntimeOptions;
        this.l1 = c1gsn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(AdMixCardComponent adMixCardComponent, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l1 = adMixCardComponent;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(BCMForestLoader bCMForestLoader, Response response, int i) {
        super(0);
        this.$t = i;
        this.l1 = bCMForestLoader;
        this.l0 = response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine, com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2, HashMap<String, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = liveLocalLifeShelfDSLEngine;
        this.l0 = liveLocalLifeShelfDSLEngine2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModel, C1511400pKB c1511400pKB, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveGoodsShelvesViewModel;
        this.l1 = c1511400pKB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(com.ss.android.ugc.aweme.live.lynx.jsb.CheckLoginStatusMethod checkLoginStatusMethod, com.ss.android.ugc.aweme.live.lynx.jsb.CheckLoginStatusMethod checkLoginStatusMethod2, Function1<? super Map<String, ? extends Object>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = checkLoginStatusMethod;
        this.l0 = checkLoginStatusMethod2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(com.ss.android.ugc.aweme.live.lynx.jsb.StartShopCartAnimMethod startShopCartAnimMethod, com.ss.android.ugc.aweme.live.lynx.jsb.StartShopCartAnimMethod startShopCartAnimMethod2, HashMap<String, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = startShopCartAnimMethod;
        this.l0 = startShopCartAnimMethod2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(PlayletAnnieXCardPresenter playletAnnieXCardPresenter, C1573880qwx c1573880qwx, int i) {
        super(0);
        this.$t = i;
        this.l1 = playletAnnieXCardPresenter;
        this.l0 = c1573880qwx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(HashMap map, HashMap<String, Object> map2, LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine) {
        super(0);
        this.$t = liveLocalLifeShelfDSLEngine;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(HashMap map, HashMap<String, Object> map2, PagedCacheManager pagedCacheManager) {
        super(0);
        this.$t = pagedCacheManager;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(HashMap map, HashMap<String, Object> map2, CloseLiveLifeShelfMethod closeLiveLifeShelfMethod) {
        super(0);
        this.$t = closeLiveLifeShelfMethod;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(HashMap map, HashMap<String, Object> map2, OpenLiveLifeGrouponPageMethod openLiveLifeGrouponPageMethod) {
        super(0);
        this.$t = openLiveLifeGrouponPageMethod;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(HashMap map, HashMap<String, Object> map2, com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager pagedCacheManager) {
        super(0);
        this.$t = pagedCacheManager;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(HashMap map, HashMap<String, Object> map2, com.ss.android.ugc.aweme.live.lynx.syncjsb.CloseLiveLifeShelfMethod closeLiveLifeShelfMethod) {
        super(0);
        this.$t = closeLiveLifeShelfMethod;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(HashMap map, HashMap<String, Object> map2, com.ss.android.ugc.aweme.live.lynx.syncjsb.OpenLiveLifeGrouponPageMethod openLiveLifeGrouponPageMethod) {
        super(0);
        this.$t = openLiveLifeGrouponPageMethod;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(Function1 function1, Function1<? super ContextProviderFactory, Unit> function12, Object obj) {
        super(0);
        this.$t = obj;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(ALambdaS11S1500000_31 aLambdaS11S1500000_31, Response response, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS11S1500000_31;
        this.l0 = response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(ALambdaS504S0200000_31 aLambdaS504S0200000_31, HttpResponseCache httpResponseCache, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS504S0200000_31;
        this.l0 = httpResponseCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(ALambdaS556S0200000_31 aLambdaS556S0200000_31, InterfaceC1530650ppE interfaceC1530650ppE, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS556S0200000_31;
        this.l0 = interfaceC1530650ppE;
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
            default:
                return null;
        }
    }

    public static boolean lambda$semisugar$invoke$lambda$2$lambda$0$0$1(View view) {
        view.setVisibility(8);
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((MemoryManager) aLambdaS556S0200000_31.l1).LIZ.LIZ((C1530940pph) aLambdaS556S0200000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((ResLoader) aLambdaS556S0200000_31.l1).LIZIZ(0, (C1531150pq2) aLambdaS556S0200000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((Function1) aLambdaS556S0200000_31.l1).invoke(aLambdaS556S0200000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((Set) aLambdaS556S0200000_31.l0).add((C2321541FnJ) aLambdaS556S0200000_31.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((Set) aLambdaS556S0200000_31.l0).remove((C2321541FnJ) aLambdaS556S0200000_31.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final XRequestPermissionMethod xRequestPermissionMethod = (XRequestPermissionMethod) aLambdaS556S0200000_31.l1;
        final IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS556S0200000_31.l0;
        return new GenericLifecycleObserver() { // from class: X.0pUi
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                ComponentActivity componentActivity;
                Lifecycle lifecycle;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                XRequestPermissionMethod xRequestPermissionMethod2 = xRequestPermissionMethod;
                IBDXBridgeContext iBDXBridgeContext2 = iBDXBridgeContext;
                xRequestPermissionMethod2.getClass();
                Lifecycle.Event event2 = Lifecycle.Event.ON_RESUME;
                if (event != event2 && event != Lifecycle.Event.ON_PAUSE) {
                    return;
                }
                if (xRequestPermissionMethod2.e == Lifecycle.Event.ON_PAUSE && event == event2) {
                    xRequestPermissionMethod2.e = null;
                    Activity ownerActivity = iBDXBridgeContext2.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) ownerActivity) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                        lifecycle.removeObserver(this);
                    }
                    String strLIZ = xRequestPermissionMethod2.LIZ(ownerActivity);
                    CompletionBlock<InterfaceC1517920pUh> completionBlock = xRequestPermissionMethod2.d;
                    if (completionBlock != null) {
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1517920pUh.class));
                        InterfaceC1517920pUh interfaceC1517920pUh = (InterfaceC1517920pUh) xBaseModelCreateXModel;
                        interfaceC1517920pUh.setStatus(strLIZ);
                        interfaceC1517920pUh.setLocationStatus("unknown");
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                    xRequestPermissionMethod2.d = null;
                    return;
                }
                xRequestPermissionMethod2.e = event;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        return new C1555780qTl((Context) aLambdaS556S0200000_31.l0, (AdPopUpWebBottomSheetContainer) aLambdaS556S0200000_31.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((Set) aLambdaS556S0200000_31.l0).add((C2321491FnE) aLambdaS556S0200000_31.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((Set) aLambdaS556S0200000_31.l0).remove((C2321491FnE) aLambdaS556S0200000_31.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0pRG] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        return new C11WW((Context) aLambdaS556S0200000_31.l1, new C11WX(), new C1515770pRE((ContextProviderFactory) aLambdaS556S0200000_31.l0), new Object() { // from class: X.0pRG
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((LokiComponent) aLambdaS556S0200000_31.l1).LJIIL();
        ((LokiComponent) aLambdaS556S0200000_31.l1).LJIILJJIL();
        C1517800pUV.LIZIZ(new ALambdaS862S0100000_31(aLambdaS556S0200000_31, 134));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        return ((ArgusContainerDelegate) aLambdaS556S0200000_31.l1).LIZ.LIZLLL(((AspectContext) aLambdaS556S0200000_31.l0).LIZIZ().LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((IBulletLifeCycle) aLambdaS556S0200000_31.l0).onLoadFail((Uri) aLambdaS556S0200000_31.l1, new Throwable("create lynx view fail"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((RouterOpenConfig) aLambdaS556S0200000_31.l0).getOpenListener().LIZ((Uri) aLambdaS556S0200000_31.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        AbsBulletMonitorCallback monitorCallback;
        BulletContext bulletContext = ((BulletContainerView) aLambdaS556S0200000_31.l1).getBulletContext();
        if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
            monitorCallback.LJJIIZ();
        }
        Function0 function0 = (Function0) aLambdaS556S0200000_31.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        LynxGroup lynxGroup;
        LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions = (LynxBackgroundRuntimeOptions) aLambdaS556S0200000_31.l0;
        Uri uri = ((C1GSN) aLambdaS556S0200000_31.l1).g;
        if (uri == null) {
            lynxGroup = null;
        } else {
            lynxGroup = LynxViewBuilderParams.Companion.parseUri(uri).LIZJ;
        }
        lynxBackgroundRuntimeOptions.setLynxGroup(lynxGroup);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        IGameContainer iGameContainer = ((InteractiveActivity) aLambdaS556S0200000_31.l1).a;
        if (iGameContainer != null) {
            iGameContainer.onConfigurationChanged((Configuration) aLambdaS556S0200000_31.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        IGameContainer iGameContainer = ((InteractiveActivity) aLambdaS556S0200000_31.l1).a;
        if (iGameContainer != null) {
            iGameContainer.onNewIntent((Intent) aLambdaS556S0200000_31.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        IGameContainer iGameContainer = ((InteractiveActivity) aLambdaS556S0200000_31.l1).a;
        if (iGameContainer != null) {
            iGameContainer.onPostCreate((Bundle) aLambdaS556S0200000_31.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (LiveGoodsShelvesViewModel) aLambdaS556S0200000_31.l0;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        final C1511380pK9 c1511380pK9 = (C1511380pK9) aLambdaS556S0200000_31.l1;
        return new AbstractC1511000pJX(str) { // from class: X.0pK4
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "actionButtonClicked";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                boolean zLIZ = C1511100pJh.LIZ(data, "is_support_buy", true);
                String strLJFF = C02MG.LJFF(data, "click_buy_tips");
                boolean zLIZ2 = C1511100pJh.LIZ(data, "jump_with_ticket", false);
                Map<String, Object> mapLIZLLL = C02MG.LIZLLL(data, "life_extra_info_map");
                if (!(mapLIZLLL instanceof Map)) {
                    mapLIZLLL = null;
                }
                C1511380pK9 c1511380pK92 = c1511380pK9;
                Boolean boolValueOf = Boolean.valueOf(zLIZ);
                Boolean boolValueOf2 = Boolean.valueOf(zLIZ2);
                int i = ViewOnAttachStateChangeListenerC2343011Ggq.l;
                c1511380pK92.j2(boolValueOf, strLJFF, boolValueOf2, mapLIZLLL, null);
                return new HashMap<>();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (LiveGoodsShelvesViewModel) aLambdaS556S0200000_31.l0;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        final C1511380pK9 c1511380pK9 = (C1511380pK9) aLambdaS556S0200000_31.l1;
        return new AbstractC1511000pJX(str) { // from class: X.0pK6
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "cardClicked";
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                boolean zLIZ = C1511100pJh.LIZ(data, "jump_with_ticket", false);
                Map<String, Object> mapLIZLLL = C02MG.LIZLLL(data, "life_extra_info_map");
                if (!(mapLIZLLL instanceof Map)) {
                    mapLIZLLL = null;
                }
                C1511380pK9 c1511380pK92 = c1511380pK9;
                int i = ViewOnAttachStateChangeListenerC2343011Ggq.l;
                c1511380pK92.k2(mapLIZLLL, zLIZ, null);
                return new HashMap<>();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (LiveGoodsShelvesViewModel) aLambdaS556S0200000_31.l0;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        final C1511380pK9 c1511380pK9 = (C1511380pK9) aLambdaS556S0200000_31.l1;
        return new AbstractC1511000pJX(str) { // from class: X.0pK8
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "sendButtonClickLog";
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                C1511380pK9 c1511380pK92 = c1511380pK9;
                int i = ViewOnAttachStateChangeListenerC2343011Ggq.l;
                c1511380pK92.l2(null);
                return new HashMap<>();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (LiveGoodsShelvesViewModel) aLambdaS556S0200000_31.l0;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        final C1511380pK9 c1511380pK9 = (C1511380pK9) aLambdaS556S0200000_31.l1;
        return new AbstractC1511000pJX(str) { // from class: X.0pKC
            @Override // X.AbstractC1511000pJX
            public final String LIZJ() {
                return "updateDataCompletion";
            }

            @Override // X.AbstractC1511000pJX
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Map<String, String> extraSession;
                Map<String, String> extraMap;
                Intrinsics.checkNotNullParameter(data, "data");
                Map<String, Object> mapLIZLLL = C02MG.LIZLLL(data, "log_params");
                if (mapLIZLLL != null) {
                    C1511380pK9 c1511380pK92 = c1511380pK9;
                    for (Map.Entry<String, Object> entry : mapLIZLLL.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        LiveGoodsShelvesCard liveGoodsShelvesCard = c1511380pK92.e;
                        if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != null) {
                            extraMap.put(key, value.toString());
                        }
                    }
                }
                Map<String, Object> mapLIZLLL2 = C02MG.LIZLLL(data, "session");
                if (mapLIZLLL2 != null) {
                    C1511380pK9 c1511380pK93 = c1511380pK9;
                    for (Map.Entry<String, Object> entry2 : mapLIZLLL2.entrySet()) {
                        String key2 = entry2.getKey();
                        Object value2 = entry2.getValue();
                        LiveGoodsShelvesCard liveGoodsShelvesCard2 = c1511380pK93.e;
                        if (liveGoodsShelvesCard2 != null && (extraSession = liveGoodsShelvesCard2.getExtraSession()) != null) {
                            extraSession.put(key2, value2.toString());
                        }
                    }
                }
                return new HashMap<>();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        CheckLoginStatusMethod checkLoginStatusMethod = (CheckLoginStatusMethod) aLambdaS556S0200000_31.l1;
        Function1 function1 = (Function1) aLambdaS556S0200000_31.l0;
        checkLoginStatusMethod.getClass();
        AbstractC1511050pJc.LJ(function1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        HashMap map = (HashMap) aLambdaS556S0200000_31.l0;
        if ((map instanceof Map) && map != null) {
            C2339721GbX.LIZ(((OpenLiveLifeGrouponPageMethod) aLambdaS556S0200000_31.l1).LIZ, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        ((AdMixCardComponent) aLambdaS556S0200000_31.l1).getClass();
        return C1573450qwG.LIZ(AdFeedComponentEnum.MixCard, (C146D) aLambdaS556S0200000_31.l0);
    }

    public static final Object invoke$62(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final C1555720qTf c1555720qTf = (C1555720qTf) aLambdaS556S0200000_31.l1;
        final C1555760qTj c1555760qTj = (C1555760qTj) aLambdaS556S0200000_31.l0;
        return Boolean.valueOf(TimonTransmit.android_view_View_post(c1555720qTf, new Runnable() { // from class: X.0qTq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1564600qhz c1564600qhz = c1555760qTj.LJIIJ;
                if (c1564600qhz != null) {
                    QmiHandler.removeCallbacks2(c1564600qhz.LIZJ, new RunnableC1555840qTr(c1564600qhz.LJ));
                    c1564600qhz.LIZLLL = 2;
                }
                c1555720qTf.LJI(c1555760qTj);
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        Context context = (Context) aLambdaS556S0200000_31.l0;
        final SingleWebView singleWebView = (SingleWebView) aLambdaS556S0200000_31.l1;
        GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0qUI
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                singleWebView.lastClickTime = System.currentTimeMillis();
                return super.onSingleTapUp(e);
            }
        });
        gestureDetector.setIsLongpressEnabled(true);
        return gestureDetector;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        LifeServiceImProxy.INSTANCE.getClass();
        ILifeServiceImService iLifeServiceImServiceLIZJ = LifeServiceImProxy.LIZJ();
        if (iLifeServiceImServiceLIZJ == null) {
            ((Function0) aLambdaS556S0200000_31.l0).invoke();
        } else {
            ((Function1) aLambdaS556S0200000_31.l1).invoke(iLifeServiceImServiceLIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final String str;
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel) aLambdaS556S0200000_31.l0;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        final C1511400pKB c1511400pKB = (C1511400pKB) aLambdaS556S0200000_31.l1;
        return new AbstractC1510460pIf(str) { // from class: X.0pK5
            @Override // X.AbstractC1510460pIf
            public final String LIZJ() {
                return "actionButtonClicked";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1510460pIf
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                boolean zLIZ = C1510510pIk.LIZ(data, "is_support_buy", true);
                String strLJFF = C513001sT.LJFF(data, "click_buy_tips");
                boolean zLIZ2 = C1510510pIk.LIZ(data, "jump_with_ticket", false);
                Map<String, Object> mapLIZLLL = C513001sT.LIZLLL(data, "life_extra_info_map");
                if (!(mapLIZLLL instanceof Map)) {
                    mapLIZLLL = null;
                }
                C1511400pKB c1511400pKB2 = c1511400pKB;
                Boolean boolValueOf = Boolean.valueOf(zLIZ);
                Boolean boolValueOf2 = Boolean.valueOf(zLIZ2);
                int i = ViewOnAttachStateChangeListenerC2343001Ggp.l;
                c1511400pKB2.j2(boolValueOf, strLJFF, boolValueOf2, mapLIZLLL, null);
                return new HashMap<>();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final String str;
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel) aLambdaS556S0200000_31.l0;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        final C1511400pKB c1511400pKB = (C1511400pKB) aLambdaS556S0200000_31.l1;
        return new AbstractC1510460pIf(str) { // from class: X.0pK7
            @Override // X.AbstractC1510460pIf
            public final String LIZJ() {
                return "cardClicked";
            }

            @Override // X.AbstractC1510460pIf
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                boolean zLIZ = C1510510pIk.LIZ(data, "jump_with_ticket", false);
                Map<String, Object> mapLIZLLL = C513001sT.LIZLLL(data, "life_extra_info_map");
                if (!(mapLIZLLL instanceof Map)) {
                    mapLIZLLL = null;
                }
                C1511400pKB c1511400pKB2 = c1511400pKB;
                int i = ViewOnAttachStateChangeListenerC2343001Ggp.l;
                c1511400pKB2.k2(mapLIZLLL, zLIZ, null);
                return new HashMap<>();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final String str;
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel) aLambdaS556S0200000_31.l0;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        final C1511400pKB c1511400pKB = (C1511400pKB) aLambdaS556S0200000_31.l1;
        return new AbstractC1510460pIf(str) { // from class: X.0pKA
            @Override // X.AbstractC1510460pIf
            public final String LIZJ() {
                return "sendButtonClickLog";
            }

            @Override // X.AbstractC1510460pIf
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                C1511400pKB c1511400pKB2 = c1511400pKB;
                int i = ViewOnAttachStateChangeListenerC2343001Ggp.l;
                c1511400pKB2.l2(null);
                return new HashMap<>();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final String str;
        com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel) aLambdaS556S0200000_31.l0;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        final C1511400pKB c1511400pKB = (C1511400pKB) aLambdaS556S0200000_31.l1;
        return new AbstractC1510460pIf(str) { // from class: X.0pKD
            @Override // X.AbstractC1510460pIf
            public final String LIZJ() {
                return "updateDataCompletion";
            }

            @Override // X.AbstractC1510460pIf
            public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
                Map<String, String> extraSession;
                Map<String, String> extraMap;
                Intrinsics.checkNotNullParameter(data, "data");
                Map<String, Object> mapLIZLLL = C513001sT.LIZLLL(data, "log_params");
                if (mapLIZLLL != null) {
                    C1511400pKB c1511400pKB2 = c1511400pKB;
                    for (Map.Entry<String, Object> entry : mapLIZLLL.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard = c1511400pKB2.e;
                        if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != null) {
                            extraMap.put(key, value.toString());
                        }
                    }
                }
                Map<String, Object> mapLIZLLL2 = C513001sT.LIZLLL(data, "session");
                if (mapLIZLLL2 != null) {
                    C1511400pKB c1511400pKB3 = c1511400pKB;
                    for (Map.Entry<String, Object> entry2 : mapLIZLLL2.entrySet()) {
                        String key2 = entry2.getKey();
                        Object value2 = entry2.getValue();
                        com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard2 = c1511400pKB3.e;
                        if (liveGoodsShelvesCard2 != null && (extraSession = liveGoodsShelvesCard2.getExtraSession()) != null) {
                            extraSession.put(key2, value2.toString());
                        }
                    }
                }
                return new HashMap<>();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        com.ss.android.ugc.aweme.live.lynx.jsb.CheckLoginStatusMethod checkLoginStatusMethod = (com.ss.android.ugc.aweme.live.lynx.jsb.CheckLoginStatusMethod) aLambdaS556S0200000_31.l1;
        Function1 function1 = (Function1) aLambdaS556S0200000_31.l0;
        checkLoginStatusMethod.getClass();
        AbstractC1510540pIn.LJ(function1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        HashMap map = (HashMap) aLambdaS556S0200000_31.l0;
        if ((map instanceof Map) && map != null) {
            C2339711GbW.LIZ(((com.ss.android.ugc.aweme.live.lynx.syncjsb.OpenLiveLifeGrouponPageMethod) aLambdaS556S0200000_31.l1).LIZ, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(((IContainer) aLambdaS556S0200000_31.l0).getBid(), C1536570pym.class);
        if (c1536570pym != null) {
            Context context = (Context) aLambdaS556S0200000_31.l1;
            C1534580pvZ c1534580pvZ = new C1534580pvZ();
            String currentUrl = ((IContainer) aLambdaS556S0200000_31.l0).getCurrentUrl();
            C1534570pvY c1534570pvY = c1534580pvZ.LIZ;
            c1534570pvY.LIZ = currentUrl;
            c1536570pym.LJJLIIIJLLLLLLLZ(context, c1534570pvY);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read input stream to memory failed, from=");
        if (((ForestBuffer) aLambdaS556S0200000_31.l1).exceptionHandlerHandled.get()) {
            str = "ExceptionHandler";
        } else {
            str = "Normal";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replace in-memory buffer from ");
        sb.append(((Response) aLambdaS556S0200000_31.l1).LJII);
        sb.append(" to ");
        sb.append((AbstractC1530570pp6) aLambdaS556S0200000_31.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error occurs when getting input stream from downloader, file: ");
        sb.append(((DownloadDepender$Companion$fetchCache$$inlined$apply$lambda$1) aLambdaS556S0200000_31.l1).LIZ.getPath());
        sb.append(", e:");
        sb.append(((Exception) aLambdaS556S0200000_31.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error occurs when getting input stream from downloader, file: ");
        sb.append(((DownloadDepender$tryLoadFromCDN$$inlined$apply$lambda$1) aLambdaS556S0200000_31.l1).LIZIZ.getPath());
        sb.append(", e:");
        sb.append(((Exception) aLambdaS556S0200000_31.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("net request should retry, cause by:");
        sb.append(((ForestNetAPI.HttpResponse) aLambdaS556S0200000_31.l0).LIZ);
        sb.append(". Headers:");
        sb.append(((ForestNetAPI.HttpResponse) aLambdaS556S0200000_31.l0).LIZJ);
        sb.append(". remainedCDNTryCount:");
        sb.append(((Ref.IntRef) aLambdaS556S0200000_31.l1).element);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache key collision, cached url = ");
        sb.append(((HttpResponseCache) aLambdaS556S0200000_31.l0).LJIIIIZZ);
        sb.append(", caching url = ");
        sb.append(((HttpResponseCache) ((ALambdaS504S0200000_31) aLambdaS556S0200000_31.l1).l0).LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch failed, url: ");
        sb.append(((AbstractC1531060ppt) aLambdaS556S0200000_31.l0).LIZJ);
        sb.append(", code:");
        sb.append(((ForestNetAPI.HttpResponse) aLambdaS556S0200000_31.l1).LIZ);
        sb.append(", message:");
        sb.append(((ForestNetAPI.HttpResponse) aLambdaS556S0200000_31.l1).LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        CloseableReference<CloseableBitmap> closeableReferenceLJ;
        LogUtils logUtils = LogUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("image preload finished, image:");
        Response response = ((C1530620ppB) aLambdaS556S0200000_31.l1).a;
        if (response != null) {
            closeableReferenceLJ = response.LJ();
        } else {
            closeableReferenceLJ = null;
        }
        sb.append(closeableReferenceLJ);
        String strRelease = StringBuilderCache.release(sb);
        logUtils.getClass();
        LogUtils.LJFF("PreLoader", strRelease, false, null, "", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(((IContainer) aLambdaS556S0200000_31.l0).getCurrentUrl()));
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.BROWSABLE");
        ResolveInfo resolveInfoResolveActivity = ((Context) aLambdaS556S0200000_31.l1).getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        if (resolveInfoResolveActivity != null) {
            Context context = (Context) aLambdaS556S0200000_31.l1;
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            intent.setClassName(activityInfo.packageName, activityInfo.name);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((InterfaceC1530650ppE) aLambdaS556S0200000_31.l0).getType());
        sb.append("]onFulFilled ");
        sb.append((C1530940pph) ((ALambdaS556S0200000_31) aLambdaS556S0200000_31.l1).l0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0qyO] */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        LokiLayoutLocator lokiLayoutLocatorLJI;
        final LokiComponent lokiComponent = (LokiComponent) aLambdaS556S0200000_31.l1;
        IComponentView iComponentView = (IComponentView) aLambdaS556S0200000_31.l0;
        C1574470qxu containerInfo = lokiComponent.LJIIIIZZ.getContainerInfo();
        LokiLayoutLocator lokiLayoutLocator = null;
        if (containerInfo != null && containerInfo.LIZ(iComponentView.getLokiLayoutParams().getSlotName()) != null) {
            InterfaceC1575010qym interfaceC1575010qym = (InterfaceC1575010qym) C1519210pWm.LIZ(InterfaceC1575010qym.class);
            if (interfaceC1575010qym != 0 && (lokiLayoutLocatorLJI = interfaceC1575010qym.LJI(new InterfaceC1575040qyp() { // from class: X.0qyO
                @Override // X.InterfaceC1575040qyp
                public final View Ja(String str) {
                    InterfaceC1574150qxO interfaceC1574150qxOLJII = lokiComponent.LJIIIIZZ.LJII();
                    if (interfaceC1574150qxOLJII != null) {
                        return interfaceC1574150qxOLJII.z1(str);
                    }
                    return null;
                }

                @Override // X.InterfaceC1575040qyp
                public final ViewGroup Ka(String slotName) {
                    Intrinsics.checkNotNullParameter(slotName, "slotName");
                    C1574470qxu containerInfo2 = lokiComponent.LJIIIIZZ.getContainerInfo();
                    if (containerInfo2 != null) {
                        return containerInfo2.LIZ(slotName);
                    }
                    return null;
                }
            })) != null) {
                lokiLayoutLocatorLJI.LIZIZ(iComponentView);
                lokiLayoutLocator = lokiLayoutLocatorLJI;
            }
            lokiComponent.LJI = lokiLayoutLocator;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        String str;
        ((LokiComponent) aLambdaS556S0200000_31.l1).LJIIL();
        ((LokiComponent) aLambdaS556S0200000_31.l1).LJIILJJIL();
        Function2 function2 = (Function2) aLambdaS556S0200000_31.l0;
        if (function2 != null) {
            Boolean boolValueOf = Boolean.valueOf(((LokiComponent) aLambdaS556S0200000_31.l1).LIZ);
            if (((LokiComponent) aLambdaS556S0200000_31.l1).LIZ) {
                str = null;
            } else {
                str = "failed";
            }
            function2.invoke(boolValueOf, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        AnnieXLokiBridgeCallback annieXLokiBridgeCallback = (AnnieXLokiBridgeCallback) aLambdaS556S0200000_31.l1;
        C1519360pX1.LIZ(annieXLokiBridgeCallback.LIZJ, annieXLokiBridgeCallback.LIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute success"), TuplesKt.to("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS556S0200000_31.l0))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        LokiBridgeModule.AnonymousClass3 anonymousClass3 = (LokiBridgeModule.AnonymousClass3) aLambdaS556S0200000_31.l1;
        C1519360pX1.LIZ(anonymousClass3.LIZJ, anonymousClass3.LIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute success"), TuplesKt.to("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS556S0200000_31.l0))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        C2207381BKr c2207381BKrLIZ;
        InterfaceC1561950qdi interfaceC1561950qdi = C1561920qdf.LJIIIZ;
        if (interfaceC1561950qdi != null) {
            c2207381BKrLIZ = interfaceC1561950qdi.LIZ((Context) aLambdaS556S0200000_31.l0);
        } else {
            c2207381BKrLIZ = null;
        }
        Context context = (Context) aLambdaS556S0200000_31.l0;
        HunterContainerView hunterContainerView = (HunterContainerView) aLambdaS556S0200000_31.l1;
        if (c2207381BKrLIZ != null) {
            hunterContainerView.addView(c2207381BKrLIZ.LIZJ(context), -1, -1);
        }
        return c2207381BKrLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        CopyOnWriteArrayList<InterfaceC1511430pKE> copyOnWriteArrayList = ((LiveLocalLifeShelfDSLEngine) aLambdaS556S0200000_31.l1).LJIIL;
        HashMap map = (HashMap) aLambdaS556S0200000_31.l0;
        Iterator<InterfaceC1511430pKE> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().LIZ(map.get("data"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request reused failed in fetchResourceAsync, originResp:");
        sb.append((Response) aLambdaS556S0200000_31.l0);
        sb.append(", required processor=");
        RequestParams requestParams = (RequestParams) ((ALambdaS11S1500000_31) aLambdaS556S0200000_31.l1).l4;
        Object obj = null;
        if (!(requestParams instanceof C1528640plz)) {
            requestParams = null;
        }
        C1528640plz c1528640plz = (C1528640plz) requestParams;
        if (c1528640plz != null) {
            obj = c1528640plz.LJJII;
        }
        sb.append(obj);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        C2321541FnJ c2321541FnJ = ((StartShopCartAnimMethod) aLambdaS556S0200000_31.l1).LIZJ;
        if (c2321541FnJ != null) {
            HashMap map = (HashMap) aLambdaS556S0200000_31.l0;
            Context context = c2321541FnJ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "it.context");
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if (activityLIZ != null) {
                HostServiceUtilsKt.LJJJJ().LJFF(map, activityLIZ, c2321541FnJ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$55(kotlin.jvm.internal.ALambdaS556S0200000_31 r5) {
        /*
            com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader r1 = com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader.LIZ
            java.lang.Object r0 = r5.l0
            X.0pu0 r0 = (X.C1533610pu0) r0
            java.lang.String r4 = r0.LIZ
            r1.getClass()
            kotlin.Lazy r0 = com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader.LIZLLL
            java.lang.Object r3 = r0.getValue()
            com.bytedance.forest.Forest r3 = (com.bytedance.forest.Forest) r3
            if (r3 == 0) goto L32
            java.lang.Object r0 = r5.l0
            X.0pu0 r0 = (X.C1533610pu0) r0
            java.lang.String r2 = r0.LIZ
            java.lang.Object r1 = r5.l1
            com.bytedance.forest.model.RequestParams r1 = (com.bytedance.forest.model.RequestParams) r1
            r0 = 0
            r1.setDisableCdn(r0)
            com.bytedance.forest.model.RequestOperation r0 = r3.createSyncRequest(r2, r1)
            if (r0 == 0) goto L32
            com.bytedance.forest.model.Response r0 = r0.execute()
        L2d:
            X.0ptw r0 = com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader.LJFF(r0, r4)
            return r0
        L32:
            r0 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS556S0200000_31.invoke$55(kotlin.jvm.internal.ALambdaS556S0200000_31):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        Response response;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request reused failed, resp:");
        C1530540pp3 c1530540pp3 = (C1530540pp3) aLambdaS556S0200000_31.l1;
        Object obj = null;
        if (c1530540pp3 != null) {
            response = c1530540pp3.LIZ;
        } else {
            response = null;
        }
        sb.append(response);
        sb.append(", required processor=");
        RequestParams requestParams = (RequestParams) aLambdaS556S0200000_31.l0;
        if (!(requestParams instanceof C1528640plz)) {
            requestParams = null;
        }
        C1528640plz c1528640plz = (C1528640plz) requestParams;
        if (c1528640plz != null) {
            obj = c1528640plz.LJJII;
        }
        sb.append(obj);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        CopyOnWriteArrayList<InterfaceC1511440pKF> copyOnWriteArrayList = ((com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine) aLambdaS556S0200000_31.l1).LJIIL;
        HashMap map = (HashMap) aLambdaS556S0200000_31.l0;
        Iterator<InterfaceC1511440pKF> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().LIZ(map.get("data"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        C2321491FnE c2321491FnE = ((com.ss.android.ugc.aweme.live.lynx.jsb.StartShopCartAnimMethod) aLambdaS556S0200000_31.l1).LIZJ;
        if (c2321491FnE != null) {
            HashMap<String, Object> map = (HashMap) aLambdaS556S0200000_31.l0;
            Context context = c2321491FnE.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if (activityLIZ != null) {
                PoiShopCartServiceImpl.LIZLLL().LIZJ(map, activityLIZ, c2321491FnE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error occurs when getting input stream from gecko, file: ");
        sb.append(((GeckoResBytesProvider) aLambdaS556S0200000_31.l1).LIZ.LIZLLL);
        sb.append(", useGkFS:");
        sb.append(((GeckoResBytesProvider) aLambdaS556S0200000_31.l1).LIZIZ.LJIILJJIL);
        sb.append(", e:");
        sb.append(((Exception) aLambdaS556S0200000_31.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error occurs when getting input stream from builtin file ");
        sb.append(((NewlyBuiltinFetcher$fetchAsync$$inlined$apply$lambda$1) aLambdaS556S0200000_31.l1).LIZIZ.LIZ);
        sb.append(", e:");
        sb.append(((Exception) aLambdaS556S0200000_31.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        C1530590pp8 c1530590pp8 = ((PreLoader) aLambdaS556S0200000_31.l1).LIZ;
        C1529630pna c1529630pna = (C1529630pna) aLambdaS556S0200000_31.l0;
        synchronized (c1530590pp8.LIZIZ) {
            C1530610ppA c1530610ppALIZJ = c1530590pp8.LIZJ(c1529630pna);
            ArrayList<C1530610ppA> arrayList = c1530590pp8.LIZIZ;
            if (arrayList != null) {
                TypeIntrinsics.asMutableCollection(arrayList).remove(c1530610ppALIZJ);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            }
        }
        C1530610ppA c1530610ppALIZ = ((PreLoader) aLambdaS556S0200000_31.l1).LIZ.LIZ();
        if (c1530610ppALIZ != null) {
            ((PreLoader) aLambdaS556S0200000_31.l1).LJ(c1530610ppALIZ.LIZ, c1530610ppALIZ.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        InterfaceC1530650ppE interfaceC1530650ppE = ((C1530940pph) aLambdaS556S0200000_31.l0).e;
        if (interfaceC1530650ppE == null) {
            C1530670ppG.LIZ(((Response) aLambdaS556S0200000_31.l1).LJIJJ, 5, "MemoryManager", "onFulFilled but relate pool is NULL", false, null, null, 56);
        } else {
            ((Response) aLambdaS556S0200000_31.l1).LJIJJ.LIZIZ(4, "MemoryManager", false, null, "", new ALambdaS556S0200000_31(aLambdaS556S0200000_31, interfaceC1530650ppE, 20));
            interfaceC1530650ppE.LIZ(new C1530940pph((Response) aLambdaS556S0200000_31.l1, null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        HunterConfig hunterConfig;
        C1EH0 c1eh0;
        if (C1561920qdf.LIZJ || C1561920qdf.LIZLLL) {
            HunterContext hunterContext = ((HunterContainerView) aLambdaS556S0200000_31.l1).f;
            if (hunterContext != null && (hunterConfig = hunterContext.LIZLLL) != null && (c1eh0 = hunterConfig.LIZIZ) != null && c1eh0.LJFF) {
                return null;
            }
            TextView textView = new TextView((Context) aLambdaS556S0200000_31.l0);
            Context context = (Context) aLambdaS556S0200000_31.l0;
            textView.setVisibility(8);
            textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.colorPrimary));
            textView.setPadding(12, 0, 12, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.0qrF
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return ALambdaS556S0200000_31.lambda$semisugar$invoke$lambda$2$lambda$0$0$1(view);
                }
            });
            textView.setText("Hunter");
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0601b1));
            textView.setTextSize(10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 48, 48, 0);
            layoutParams.gravity = 8388613;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            ((HunterContainerView) aLambdaS556S0200000_31.l1).addView(textView);
            return textView;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        if (!C1555220qSr.LIZ.LIZJ((Context) aLambdaS556S0200000_31.l1, (Aweme) aLambdaS556S0200000_31.l0) && !AdOpenUtilsService.LIZ().LIZIZ((Context) aLambdaS556S0200000_31.l1, (Aweme) aLambdaS556S0200000_31.l0)) {
            AdContainerServiceProvider.LIZ().LJIILIIL(new C1554280qRL((Context) aLambdaS556S0200000_31.l1, null, null, false, null, false, null, (Aweme) aLambdaS556S0200000_31.l0, 2046));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        Map<String, String> map;
        Map<String, ? extends Object> map2;
        ViewOnAttachStateChangeListenerC2343011Ggq viewOnAttachStateChangeListenerC2343011Ggq;
        boolean zLIZ = C1511100pJh.LIZ((HashMap) aLambdaS556S0200000_31.l0, "is_support_buy", true);
        String strLJFF = C02MG.LJFF((HashMap) aLambdaS556S0200000_31.l0, "click_buy_tips");
        boolean zLIZ2 = C1511100pJh.LIZ((HashMap) aLambdaS556S0200000_31.l0, "jump_with_ticket", false);
        Object obj = ((HashMap) aLambdaS556S0200000_31.l0).get("life_extra_info_map");
        if (!(obj instanceof Map) || (map = (Map) obj) == null) {
            map = null;
        }
        Object obj2 = ((HashMap) aLambdaS556S0200000_31.l0).get("tracking_params");
        if (obj2 instanceof Map) {
            map2 = (Map) obj2;
        } else {
            map2 = null;
        }
        Reference reference = (Reference) ((LinkedHashMap) ((LiveLocalLifeShelfDSLEngine) aLambdaS556S0200000_31.l1).LJIILIIL).get(((HashMap) aLambdaS556S0200000_31.l0).get("card_ref_key"));
        if (reference != null && (viewOnAttachStateChangeListenerC2343011Ggq = (ViewOnAttachStateChangeListenerC2343011Ggq) reference.get()) != null) {
            viewOnAttachStateChangeListenerC2343011Ggq.j2(Boolean.valueOf(zLIZ), strLJFF, Boolean.valueOf(zLIZ2), map, map2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        boolean zBooleanValue;
        Map map;
        ViewOnAttachStateChangeListenerC2343011Ggq viewOnAttachStateChangeListenerC2343011Ggq;
        Boolean bool;
        Object obj = ((HashMap) aLambdaS556S0200000_31.l0).get("jump_with_ticket");
        Map map2 = null;
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object obj2 = ((HashMap) aLambdaS556S0200000_31.l0).get("life_extra_info_map");
        if (!(obj2 instanceof Map) || (map = (Map) obj2) == null) {
            map = null;
        }
        Object obj3 = ((HashMap) aLambdaS556S0200000_31.l0).get("tracking_params");
        if (obj3 instanceof Map) {
            map2 = (Map) obj3;
        }
        Reference reference = (Reference) ((LinkedHashMap) ((LiveLocalLifeShelfDSLEngine) aLambdaS556S0200000_31.l1).LJIILIIL).get(((HashMap) aLambdaS556S0200000_31.l0).get("card_ref_key"));
        if (reference != null && (viewOnAttachStateChangeListenerC2343011Ggq = (ViewOnAttachStateChangeListenerC2343011Ggq) reference.get()) != null) {
            viewOnAttachStateChangeListenerC2343011Ggq.k2(map, zBooleanValue, map2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        MutableLiveData<C1510820pJF> mutableLiveData;
        String strLJFF = C02MG.LJFF((HashMap) aLambdaS556S0200000_31.l0, "valid_action_source");
        if (strLJFF != null) {
            Event event = new Event("event_live_life_valid_action", System.currentTimeMillis(), null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("source", strLJFF);
            event.setMapParams(linkedHashMap);
            EventCenter.enqueueEvent(event);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(((CloseLiveLifeShelfMethod) aLambdaS556S0200000_31.l1).LIZ);
        if (liveLocalLifeViewModelLIZ != null && (mutableLiveData = liveLocalLifeViewModelLIZ.i) != null) {
            mutableLiveData.postValue(new C1510820pJF(true, strLJFF));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        CacheItem cacheItemFetch;
        BulletContainerView bulletContainerView;
        IPreRenderService iPreRenderService;
        BulletContainerView bulletContainerView2 = new BulletContainerView(((CJBulletCardViewFactory) aLambdaS556S0200000_31.l0).a.getContext(), null, 0);
        bulletContainerView2.bind("cjpay");
        CJBulletCardViewFactory.AnonymousClass1 anonymousClass1 = (CJBulletCardViewFactory.AnonymousClass1) aLambdaS556S0200000_31.l1;
        Uri uri = ((CJBulletCardViewFactory) aLambdaS556S0200000_31.l0).b.getUri();
        View view = null;
        if (uri != null && (iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get("cjpay", IPreRenderService.class)) != null) {
            cacheItemFetch = iPreRenderService.fetch(uri, false, false, bulletContainerView2);
        } else {
            cacheItemFetch = null;
        }
        anonymousClass1.a = cacheItemFetch;
        CacheItem cacheItem = ((CJBulletCardViewFactory.AnonymousClass1) aLambdaS556S0200000_31.l1).a;
        if (cacheItem != null) {
            view = cacheItem.getView();
        }
        if ((view instanceof BulletContainerView) && (bulletContainerView = (BulletContainerView) view) != null) {
            return bulletContainerView;
        }
        return bulletContainerView2;
    }

    public static final Object invoke$64(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        Boolean boolValueOf;
        ResourceFrom from;
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch channel(");
        sb.append(((BCMForestLoader) aLambdaS556S0200000_31.l1).LIZ);
        sb.append(") result: ");
        Response response = (Response) aLambdaS556S0200000_31.l0;
        ErrorInfo errorInfo = null;
        if (response != null) {
            boolValueOf = Boolean.valueOf(response.isSucceed());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", from: ");
        Response response2 = (Response) aLambdaS556S0200000_31.l0;
        if (response2 != null) {
            from = response2.getFrom();
        } else {
            from = null;
        }
        sb.append(from);
        sb.append(", version: ");
        Response response3 = (Response) aLambdaS556S0200000_31.l0;
        if (response3 != null) {
            lValueOf = Long.valueOf(response3.getVersion());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", fail reason: ");
        Response response4 = (Response) aLambdaS556S0200000_31.l0;
        if (response4 != null) {
            errorInfo = response4.getErrorInfo();
        }
        sb.append(errorInfo);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        Map<String, String> map;
        Map<String, ? extends Object> map2;
        ViewOnAttachStateChangeListenerC2343001Ggp viewOnAttachStateChangeListenerC2343001Ggp;
        boolean zLIZ = C1510510pIk.LIZ((HashMap) aLambdaS556S0200000_31.l0, "is_support_buy", true);
        String strLJFF = C513001sT.LJFF((HashMap) aLambdaS556S0200000_31.l0, "click_buy_tips");
        boolean zLIZ2 = C1510510pIk.LIZ((HashMap) aLambdaS556S0200000_31.l0, "jump_with_ticket", false);
        Object obj = ((HashMap) aLambdaS556S0200000_31.l0).get("life_extra_info_map");
        if (!(obj instanceof Map) || (map = (Map) obj) == null) {
            map = null;
        }
        Object obj2 = ((HashMap) aLambdaS556S0200000_31.l0).get("tracking_params");
        if (obj2 instanceof Map) {
            map2 = (Map) obj2;
        } else {
            map2 = null;
        }
        Reference reference = (Reference) ((LinkedHashMap) ((com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine) aLambdaS556S0200000_31.l1).LJIILIIL).get(((HashMap) aLambdaS556S0200000_31.l0).get("card_ref_key"));
        if (reference != null && (viewOnAttachStateChangeListenerC2343001Ggp = (ViewOnAttachStateChangeListenerC2343001Ggp) reference.get()) != null) {
            viewOnAttachStateChangeListenerC2343001Ggp.j2(Boolean.valueOf(zLIZ), strLJFF, Boolean.valueOf(zLIZ2), map, map2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        boolean zBooleanValue;
        Map map;
        ViewOnAttachStateChangeListenerC2343001Ggp viewOnAttachStateChangeListenerC2343001Ggp;
        Boolean bool;
        Object obj = ((HashMap) aLambdaS556S0200000_31.l0).get("jump_with_ticket");
        Map map2 = null;
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object obj2 = ((HashMap) aLambdaS556S0200000_31.l0).get("life_extra_info_map");
        if (!(obj2 instanceof Map) || (map = (Map) obj2) == null) {
            map = null;
        }
        Object obj3 = ((HashMap) aLambdaS556S0200000_31.l0).get("tracking_params");
        if (obj3 instanceof Map) {
            map2 = (Map) obj3;
        }
        Reference reference = (Reference) ((LinkedHashMap) ((com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine) aLambdaS556S0200000_31.l1).LJIILIIL).get(((HashMap) aLambdaS556S0200000_31.l0).get("card_ref_key"));
        if (reference != null && (viewOnAttachStateChangeListenerC2343001Ggp = (ViewOnAttachStateChangeListenerC2343001Ggp) reference.get()) != null) {
            viewOnAttachStateChangeListenerC2343001Ggp.k2(map, zBooleanValue, map2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        MutableLiveData<C1510810pJE> mutableLiveData;
        String strLJFF = C513001sT.LJFF((HashMap) aLambdaS556S0200000_31.l0, "valid_action_source");
        if (strLJFF != null) {
            Event event = new Event("event_live_life_valid_action", System.currentTimeMillis(), null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("source", strLJFF);
            event.setMapParams(linkedHashMap);
            EventCenter.enqueueEvent(event);
        }
        com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(((com.ss.android.ugc.aweme.live.lynx.syncjsb.CloseLiveLifeShelfMethod) aLambdaS556S0200000_31.l1).LIZ);
        if (liveLocalLifeViewModelLIZ != null && (mutableLiveData = liveLocalLifeViewModelLIZ.i) != null) {
            mutableLiveData.postValue(new C1510810pJE(true, strLJFF));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS556S0200000_31 aLambdaS556S0200000_31) throws JSONException {
        C1531650pqq c1531650pqq;
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(((PreLoadService) aLambdaS556S0200000_31.l1).getBid(), "default_bid");
        String url = ((PreloadFontConfig) aLambdaS556S0200000_31.l0).getUrl();
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setResTag("sub_resource");
        ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync(url, taskConfig);
        if (resourceInfoLoadSync == null) {
            return null;
        }
        PreloadFontConfig preloadFontConfig = (PreloadFontConfig) aLambdaS556S0200000_31.l0;
        PreLoadService preLoadService = (PreLoadService) aLambdaS556S0200000_31.l1;
        String filePath = resourceInfoLoadSync.getFilePath();
        if (filePath != null && filePath.length() != 0 && preloadFontConfig.getEnableMemory()) {
            try {
                if (preloadFontConfig.getEnableMemory()) {
                    String filePath2 = resourceInfoLoadSync.getFilePath();
                    Intrinsics.checkNotNull(filePath2);
                    Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(new File(filePath2));
                    if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null && (c1531650pqq = preLoadService.mCache) != null) {
                        String cacheKey = preloadFontConfig.getUrl();
                        String filePath3 = resourceInfoLoadSync.getFilePath();
                        Intrinsics.checkNotNull(filePath3);
                        C1531700pqv c1531700pqv = new C1531700pqv(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile, new File(filePath3).length());
                        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                        C1531710pqw c1531710pqw = c1531650pqq.LIZ;
                        if (c1531710pqw != null) {
                            c1531710pqw.put(cacheKey, c1531700pqv);
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload font success, enableMemory: ");
                sb.append(preloadFontConfig.getEnableMemory());
                sb.append(", src: ");
                sb.append(preloadFontConfig.getUrl());
                preLoadService.printInfo(StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.pre1.PreLoadService$preloadFont$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preload font error,");
                sb2.append(e.getLocalizedMessage());
                preLoadService.printError(StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d A[PHI: r7
      0x009d: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:32:0x009a, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS556S0200000_31 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.android.anniex.base.container.IContainer r0 = (com.bytedance.android.anniex.base.container.IContainer) r0
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r0.getContextProviderFactory()
            r5 = 0
            if (r1 == 0) goto L98
            java.lang.Class<com.bytedance.ies.bullet.core.BulletContext> r0 = com.bytedance.ies.bullet.core.BulletContext.class
            java.lang.Object r0 = r1.provideInstance(r0)
            com.bytedance.ies.bullet.core.BulletContext r0 = (com.bytedance.ies.bullet.core.BulletContext) r0
            if (r0 == 0) goto L98
            com.bytedance.ies.argus.api.ArgusContainerDelegate r1 = r0.getArgusContainerDelegate()
            if (r1 == 0) goto L99
            X.0peV r0 = r1.LIZ
            if (r0 == 0) goto L99
            kotlin.Lazy r0 = r0.LIZ
            java.lang.Object r7 = r0.getValue()
            java.lang.String r7 = (java.lang.String) r7
        L27:
            X.0peV r0 = r1.LIZ
            if (r0 == 0) goto L9d
            java.lang.String r6 = r0.LJIILLIIL
        L2d:
            java.lang.Object r0 = r8.l0
            com.bytedance.android.anniex.base.container.IContainer r0 = (com.bytedance.android.anniex.base.container.IContainer) r0
            android.view.View r1 = r0.getKitView()
            boolean r0 = r1 instanceof com.bytedance.ies.bullet.kit.web.SSWebView
            if (r0 == 0) goto L53
            com.bytedance.ies.bullet.kit.web.SSWebView r1 = (com.bytedance.ies.bullet.kit.web.SSWebView) r1
            if (r1 == 0) goto L53
            com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter r0 = r1.getArgusAdapter$anniex_release()
            if (r0 == 0) goto L53
            com.bytedance.ies.argus.api.ArgusWebDelegate r0 = r0.LIZ
            if (r0 == 0) goto L53
            X.0peH r0 = r0.LIZIZ
            if (r0 == 0) goto L53
            kotlin.Lazy r0 = r0.LIZ
            java.lang.Object r5 = r0.getValue()
            java.lang.String r5 = (java.lang.String) r5
        L53:
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r2 = r0.instance()
            java.lang.Object r0 = r8.l0
            com.bytedance.android.anniex.base.container.IContainer r0 = (com.bytedance.android.anniex.base.container.IContainer) r0
            java.lang.String r1 = r0.getBid()
            java.lang.Class<X.0pym> r0 = X.C1536570pym.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r4 = r2.get(r1, r0)
            X.0pym r4 = (X.C1536570pym) r4
            if (r4 == 0) goto L95
            java.lang.Object r3 = r8.l1
            android.content.Context r3 = (android.content.Context) r3
            X.0pjW r2 = new X.0pjW
            r2.<init>()
            java.lang.Object r0 = r8.l0
            com.bytedance.android.anniex.base.container.IContainer r0 = (com.bytedance.android.anniex.base.container.IContainer) r0
            java.lang.String r1 = r0.getCurrentUrl()
            X.0pjV r0 = r2.LIZ
            r0.LIZIZ = r1
            r0.LIZLLL = r7
            r0.LJ = r5
            r0.LJFF = r6
            java.lang.Object r0 = r8.l0
            com.bytedance.android.anniex.base.container.IContainer r0 = (com.bytedance.android.anniex.base.container.IContainer) r0
            java.lang.String r1 = r0.getContainerId()
            X.0pjV r0 = r2.LIZ
            r0.LIZ = r1
            r4.LJJLJLI(r3, r0)
        L95:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L98:
            r1 = r5
        L99:
            r7 = r5
            if (r1 == 0) goto L9d
            goto L27
        L9d:
            r6 = r5
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS556S0200000_31.invoke$3(kotlin.jvm.internal.ALambdaS556S0200000_31):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        final Activity currentActivity;
        final BackgroundJSBDXBridge backgroundJSBDXBridge;
        final C1GSN c1gsn = (C1GSN) aLambdaS556S0200000_31.l1;
        c1gsn.getClass();
        Activity[] activityStack = ActivityStack.getActivityStack();
        if ((activityStack == null || (currentActivity = (Activity) ArraysKt___ArraysKt.lastOrNull(activityStack)) == null) && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            backgroundJSBDXBridge = null;
        } else {
            String str = c1gsn.b;
            if (str == null) {
                str = "";
            }
            backgroundJSBDXBridge = new BackgroundJSBDXBridge(currentActivity, str);
            final ContextProviderFactory contextProviderFactory = (ContextProviderFactory) backgroundJSBDXBridge.LJIILIIL.getService(ContextProviderFactory.class);
            if (contextProviderFactory == null) {
                contextProviderFactory = new ContextProviderFactory();
            }
            backgroundJSBDXBridge.LIZJ();
            backgroundJSBDXBridge.LJIIJJI = c1gsn;
            IContainerInstance iContainerInstance = new IContainerInstance() { // from class: X.0pZZ
                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final View view() {
                    return null;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final Context context() {
                    return currentActivity;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final String bid() {
                    return c1gsn.j;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final String sessionId() {
                    return c1gsn.b;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final Uri uri() {
                    C1GSN c1gsn2 = c1gsn;
                    Uri uri = c1gsn2.g;
                    if (uri == null) {
                        Uri uri2 = Uri.parse(c1gsn2.c);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        return uri2;
                    }
                    return uri;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final void sendEvent(String eventName, Object obj) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    c1gsn.LIZIZ(eventName, obj);
                }
            };
            C1154630g2k c1154630g2k = new C1154630g2k(contextProviderFactory, c1gsn, currentActivity) { // from class: X.0pah
                public final ContextProviderFactory b;
                public final /* synthetic */ C1GSN c;
                public final /* synthetic */ Activity d;

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final ContextProviderFactory getProviderFactory() {
                    return this.b;
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final Uri getCurrentUri() {
                    return this.c.g;
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final Uri getProcessingUri() {
                    return this.c.g;
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final String getSessionId() {
                    return this.c.b;
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final IKitViewService getKitView() {
                    final C1GSN c1gsn2 = this.c;
                    final Activity activity = this.d;
                    return new AbstractC1523510pdi(activity, c1gsn2) { // from class: X.0pai
                        public IServiceToken c;
                        public final /* synthetic */ C1GSN d;

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void destroy(boolean z) {
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final String getViewTag() {
                            return "background-js";
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void onHide() {
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void onShow() {
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final View realView() {
                            return null;
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final IServiceToken getContext() {
                            return this.c;
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final String getSessionId() {
                            return this.d.b;
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void setContext(IServiceToken iServiceToken) {
                            Intrinsics.checkNotNullParameter(iServiceToken, "<set-?>");
                            this.c = iServiceToken;
                        }

                        {
                            this.d = c1gsn2;
                            this.c = new IServiceToken(activity, c1gsn2) { // from class: X.0paj
                                public final BaseServiceContext a;
                                public final /* synthetic */ C1GSN b;

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final IServiceContext getServiceContext() {
                                    return this.a;
                                }

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final Map<Class<?>, Object> getAllDependency() {
                                    return IServiceToken.DefaultImpls.getAllDependency(this);
                                }

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final String getBid() {
                                    return this.b.j;
                                }

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final <T> T getDependency(Class<T> cls) {
                                    return (T) IServiceToken.DefaultImpls.getDependency(this, cls);
                                }

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final <T extends IBulletService> T getService(Class<T> cls) {
                                    return (T) IServiceToken.DefaultImpls.getService(this, cls);
                                }

                                {
                                    this.b = c1gsn2;
                                    this.a = new BaseServiceContext(activity, BulletEnv.Companion.getInstance().LIZ);
                                }
                            };
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void sendEvent(String eventName, Object obj) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            this.d.LIZIZ(eventName, obj);
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void sendEvent(String eventName, Object obj, boolean z) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            this.d.LIZIZ(eventName, obj);
                        }
                    };
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final BulletContext getBulletContext() {
                    BulletContext bulletContextCreateBulletContext = BulletContextManager.Companion.getInstance().createBulletContext();
                    C1GSN c1gsn2 = this.c;
                    Activity activity = this.d;
                    bulletContextCreateBulletContext.setSessionId(c1gsn2.b);
                    bulletContextCreateBulletContext.setBid(c1gsn2.j);
                    bulletContextCreateBulletContext.setContext(activity);
                    bulletContextCreateBulletContext.setSimpleCard(true);
                    return bulletContextCreateBulletContext;
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final <T extends IBulletService> T getBulletService(Class<T> clazz) {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    return (T) ServiceCenter.Companion.instance().get(this.c.j, clazz);
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public void onEvent(IEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.c.LIZIZ(event.getName(), event.getParams());
                }

                {
                    this.c = c1gsn;
                    this.d = currentActivity;
                    this.b = contextProviderFactory;
                }
            };
            IBridgeService iBridgeService = (IBridgeService) ServiceCenter.Companion.instance().get("default_bid", IBridgeService.class);
            if (iBridgeService != null) {
                contextProviderFactory.registerHolder(Context.class, currentActivity);
                contextProviderFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0pZY
                    @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
                    public final String provideContainerID() {
                        return c1gsn.b;
                    }
                });
                contextProviderFactory.registerHolder(IDLXBridgeMethod.JSEventDelegate.class, new IDLXBridgeMethod.JSEventDelegate() { // from class: X.0pZW
                    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
                    public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        backgroundJSBDXBridge.sendJSEvent(eventName, map);
                    }
                });
                contextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0pZX
                    @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
                    public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                        Map<String, ? extends Object> map;
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        BackgroundJSBDXBridge backgroundJSBDXBridge2 = backgroundJSBDXBridge;
                        if (xReadableMap != null) {
                            map = xReadableMap.toMap();
                        } else {
                            map = null;
                        }
                        backgroundJSBDXBridge2.sendJSEvent(eventName, map);
                    }
                });
                contextProviderFactory.registerHolder(IContainerInstance.class, iContainerInstance);
                contextProviderFactory.registerHolder(IBulletContainer.class, c1154630g2k);
                Iterator<T> it = iBridgeService.createMethodFinder(contextProviderFactory).iterator();
                while (it.hasNext()) {
                    backgroundJSBDXBridge.addCustomMethodFinder((MethodFinder) it.next());
                }
            }
        }
        ((LynxBackgroundRuntimeOptions) aLambdaS556S0200000_31.l0).registerModule("bridge", XBridgeBackgroundJSModule.class, backgroundJSBDXBridge);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        List list;
        Function1 function1;
        Object obj = ((HashMap) aLambdaS556S0200000_31.l0).get("data");
        if (TypeIntrinsics.isMutableMap(obj)) {
            Map map = (Map) obj;
            Object obj2 = map.get("card_list");
            if (TypeIntrinsics.isMutableList(obj2)) {
                list = (List) obj2;
            } else {
                list = null;
            }
            Object obj3 = map.get("call_id");
            if (!LiveLocalLifeMultiThreadOPT.LIZIZ() || Intrinsics.areEqual(obj3, "") || obj3 == null || ((PagedCacheManager) aLambdaS556S0200000_31.l1).LJIILJJIL.containsKey(obj3)) {
                if (list != null && !list.isEmpty()) {
                    if (Intrinsics.areEqual(TrackLoadSettingsAtom.TYPE, map.get("data_update_type")) && (function1 = (Function1) TypeIntrinsics.asMutableMap(((PagedCacheManager) aLambdaS556S0200000_31.l1).LJIILJJIL).remove(obj3)) != null) {
                        function1.invoke(list);
                    }
                } else {
                    Function1 function12 = (Function1) TypeIntrinsics.asMutableMap(((PagedCacheManager) aLambdaS556S0200000_31.l1).LJIILJJIL).remove(obj3);
                    if (function12 != null) {
                        function12.invoke(null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$57(kotlin.jvm.internal.ALambdaS556S0200000_31 r10) {
        /*
            java.lang.Object r2 = r10.l0
            X.0qKr r2 = (X.C1550260qKr) r2
            boolean r1 = r2.LIZ
            r3 = 0
            r0 = 1
            r4 = 0
            if (r1 == 0) goto L23
            r2.LIZ = r4
            java.lang.ref.WeakReference<com.bytedance.ies.bullet.service.base.IKitViewService> r1 = r2.LIZIZ
            if (r1 == 0) goto L1e
            java.lang.Object r2 = r1.get()
            com.bytedance.ies.bullet.service.base.IKitViewService r2 = (com.bytedance.ies.bullet.service.base.IKitViewService) r2
            if (r2 == 0) goto L1e
            java.lang.String r1 = "onCloseWebview"
            r2.sendEvent(r1, r3)
        L1e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L23:
            java.lang.Object r2 = r10.l1
            android.os.Bundle r2 = (android.os.Bundle) r2
            if (r2 == 0) goto Lb0
            java.lang.String r1 = "lp_dislike_seconds"
            int r1 = r2.getInt(r1, r4)
        L2f:
            int r9 = r1 * 1000
            java.lang.Object r1 = r10.l0
            X.0qKr r1 = (X.C1550260qKr) r1
            java.lang.ref.WeakReference<android.app.Activity> r1 = r1.LIZLLL
            if (r1 == 0) goto Lb3
            java.lang.Object r1 = r1.get()
            if (r1 == 0) goto Lb3
            java.lang.Object r2 = r10.l1
            android.os.Bundle r2 = (android.os.Bundle) r2
            if (r2 == 0) goto Lb3
            java.lang.String r1 = "lp_dislike"
            boolean r1 = r2.getBoolean(r1, r4)
            if (r1 != r0) goto Lb3
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.Object r6 = r10.l0
            X.0qKr r6 = (X.C1550260qKr) r6
            long r1 = r6.LJ
            long r7 = r7 - r1
            long r4 = (long) r9
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 <= 0) goto Lb3
            if (r9 <= 0) goto Lb3
            boolean r1 = r6.LIZJ
            if (r1 != 0) goto Lb3
            com.ss.android.ugc.aweme.ad.container.api.IAdContainerService r1 = com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider.LIZIZ()
            if (r1 == 0) goto Lb3
            X.0qPP r1 = r1.getDepend()
            if (r1 == 0) goto Lb3
            boolean r1 = r1.LJIIIIZZ()
            if (r1 != r0) goto Lb3
            java.lang.Object r4 = r10.l1
            android.os.Bundle r4 = (android.os.Bundle) r4
            java.lang.String r2 = "ad_id"
            r0 = 0
            long r1 = r4.getLong(r2, r0)
            com.ss.android.ugc.aweme.ad.container.api.IAdContainerService r0 = com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider.LIZIZ()
            if (r0 == 0) goto Lb3
            X.0qPP r4 = r0.getDepend()
            if (r4 == 0) goto Lb3
            java.lang.Object r0 = r10.l0
            X.0qKr r0 = (X.C1550260qKr) r0
            java.lang.ref.WeakReference<android.app.Activity> r0 = r0.LIZLLL
            if (r0 == 0) goto L9b
            java.lang.Object r3 = r0.get()
            android.app.Activity r3 = (android.app.Activity) r3
        L9b:
            java.lang.String r2 = java.lang.String.valueOf(r1)
            X.0cwe r1 = new X.0cwe
            java.lang.Object r0 = r10.l0
            X.0qKr r0 = (X.C1550260qKr) r0
            r1.<init>()
            java.lang.String r0 = ""
            boolean r0 = r4.LIZIZ(r3, r2, r1, r0)
            goto L1e
        Lb0:
            r1 = 0
            goto L2f
        Lb3:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS556S0200000_31.invoke$57(kotlin.jvm.internal.ALambdaS556S0200000_31):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        List list;
        Function1 function1;
        Object obj = ((HashMap) aLambdaS556S0200000_31.l0).get("data");
        if (TypeIntrinsics.isMutableMap(obj)) {
            Map map = (Map) obj;
            Object obj2 = map.get("card_list");
            if (TypeIntrinsics.isMutableList(obj2)) {
                list = (List) obj2;
            } else {
                list = null;
            }
            Object obj3 = map.get("call_id");
            if (!com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeMultiThreadOPT.LIZIZ() || Intrinsics.areEqual(obj3, "") || obj3 == null || ((com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager) aLambdaS556S0200000_31.l1).LJIILJJIL.containsKey(obj3)) {
                if (list != null && !list.isEmpty()) {
                    if (Intrinsics.areEqual(TrackLoadSettingsAtom.TYPE, map.get("data_update_type")) && (function1 = (Function1) TypeIntrinsics.asMutableMap(((com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager) aLambdaS556S0200000_31.l1).LJIILJJIL).remove(obj3)) != null) {
                        function1.invoke(list);
                    }
                } else {
                    Function1 function12 = (Function1) TypeIntrinsics.asMutableMap(((com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager) aLambdaS556S0200000_31.l1).LJIILJJIL).remove(obj3);
                    if (function12 != null) {
                        function12.invoke(null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS556S0200000_31 aLambdaS556S0200000_31) throws JSONException {
        Request request = ((Response) aLambdaS556S0200000_31.l1).LJIILLIIL;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("resource_url", request.getOriginUrl());
        Response response = (Response) aLambdaS556S0200000_31.l1;
        jSONObject.put("source_type", response.getSourceType(response.from));
        jSONObject.put("load_to_memory", request.getLoadToMemory());
        jSONObject.put("access_key", request.getGeckoModel().getAccessKey());
        jSONObject.put("channel", request.getGeckoModel().getChannel());
        jSONObject.put("bundle", request.getGeckoModel().getBundle());
        jSONObject.put("version", ((Response) aLambdaS556S0200000_31.l1).getVersion());
        jSONObject.put("resource_tag", request.getScene());
        String strName = request.getGeckoSource().name();
        Locale locale = Locale.ENGLISH;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ENGLISH");
        if (strName != null) {
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            jSONObject.put("config_source", lowerCase);
            jSONObject.put("group_id", request.getGroupId());
            jSONObject.put("sdk_version", "3.8.8");
            Response response2 = (Response) aLambdaS556S0200000_31.l1;
            jSONObject.put("memory_source", response2.getSourceType(response2.getOriginFrom()));
            jSONObject.put("data_type", ((Response) aLambdaS556S0200000_31.l1).LIZJ());
            JSONObject jSONObject2 = new JSONObject();
            if (((Throwable) aLambdaS556S0200000_31.l0) != null) {
                C1530920ppf c1530920ppf = C1530910ppe.LIZ;
                if (c1530920ppf.LIZIZ.get()) {
                    c1530920ppf.LIZ("forest_resource_consume_error", jSONObject, jSONObject2, null);
                }
            }
            C1530920ppf c1530920ppf2 = C1530910ppe.LIZ;
            if (c1530920ppf2.LIZIZ.get()) {
                c1530920ppf2.LIZ("forest_resource_consume", jSONObject, jSONObject2, null);
            }
            return Unit.INSTANCE;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS556S0200000_31 aLambdaS556S0200000_31) {
        String aid;
        PlayletAnnieXCardPresenter playletAnnieXCardPresenter = (PlayletAnnieXCardPresenter) aLambdaS556S0200000_31.l1;
        Map<String, AnnieXLynxModel> map = playletAnnieXCardPresenter.i;
        Aweme aweme = playletAnnieXCardPresenter.g;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        AnnieXLynxModel annieXLynxModel = (AnnieXLynxModel) ((LinkedHashMap) map).get(aid);
        if (annieXLynxModel != null) {
            C1573880qwx c1573880qwx = (C1573880qwx) aLambdaS556S0200000_31.l0;
            PlayletAnnieXCardPresenter playletAnnieXCardPresenter2 = (PlayletAnnieXCardPresenter) aLambdaS556S0200000_31.l1;
            Aweme aweme2 = c1573880qwx.LJFF;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            AutoOpenAnnieXCardMonitor.LIZIZ(aid2, AutoOpenAnnieCardStep.START_INNIT_ANNIE_VIEW);
            C1573860qwv c1573860qwv = PlayletAnnieXCardDialog.Companion;
            FragmentActivity activity = playletAnnieXCardPresenter2.getQContext().activity();
            Aweme aweme3 = playletAnnieXCardPresenter2.g;
            IDetailFeedContext<FeedParam> detailFeedContext = playletAnnieXCardPresenter2.a;
            c1573860qwv.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            if (activity.getSupportFragmentManager().findFragmentByTag("PlayletPlayGuideDialog") == null) {
                PlayletAnnieXCardDialog playletAnnieXCardDialog = new PlayletAnnieXCardDialog();
                playletAnnieXCardDialog.setFragmentActivity(activity);
                playletAnnieXCardDialog.setCurrentAweme(aweme3);
                playletAnnieXCardDialog.setAnnieXLynxModel(annieXLynxModel);
                playletAnnieXCardDialog.setDetailFeedContext(detailFeedContext);
                playletAnnieXCardDialog.show(activity.getSupportFragmentManager(), "PlayletPlayGuideDialog");
            } else {
                Fragment fragmentFindFragmentByTag = activity.getSupportFragmentManager().findFragmentByTag("PlayletPlayGuideDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                if (!dialogFragment.isVisible() && !dialogFragment.isAdded()) {
                    dialogFragment.show(activity.getSupportFragmentManager(), "PlayletPlayGuideDialog");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$81(kotlin.jvm.internal.ALambdaS556S0200000_31 r6) {
        /*
            java.lang.Object r0 = r6.l0
            X.0qVx r0 = (X.C1557140qVx) r0
            java.lang.String r0 = r0.LIZJ
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            r5 = 1
            r2 = r0 ^ 1
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy r0 = (com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy) r0
            X.1HLp r0 = r0.LIZJ
            java.lang.String r0 = r0.LJ()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L42
            if (r2 == 0) goto L2b
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy r0 = (com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy) r0
            X.1HLp r0 = r0.LIZJ
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto L44
        L2b:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy r0 = (com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy) r0
            X.1HLp r0 = r0.LIZJ
            java.lang.String r0 = r0.LJ()
            if (r0 != 0) goto L3f
            java.lang.String r0 = ""
        L3f:
            com.bytedance.common.utility.UIUtils.displayToast(r1, r0)
        L42:
            if (r2 == 0) goto L9a
        L44:
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy r0 = (com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy) r0
            X.1HLp r0 = r0.LIZJ
            boolean r0 = r0.LIZLLL()
            if (r0 != 0) goto L9a
            java.lang.String r0 = "open webview for middle page"
            com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy.LIZJ(r0)
            java.lang.Object r0 = r6.l0
            X.0qVx r0 = (X.C1557140qVx) r0
            java.lang.String r4 = r0.LIZJ
            android.app.Activity r3 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            if (r3 == 0) goto L9a
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> L81
            r2.<init>()     // Catch: java.lang.Exception -> L81
            java.lang.String r0 = "show_load_dialog"
            r2.putExtra(r0, r5)     // Catch: java.lang.Exception -> L81
            java.lang.String r1 = "hide_nav_bar"
            r0 = 0
            r2.putExtra(r1, r0)     // Catch: java.lang.Exception -> L81
            java.lang.String r0 = "use_webview_title"
            r2.putExtra(r0, r5)     // Catch: java.lang.Exception -> L81
            android.net.Uri r0 = android.net.Uri.parse(r4)     // Catch: java.lang.Exception -> L81
            r2.setData(r0)     // Catch: java.lang.Exception -> L81
            com.ss.android.newmedia.data.AppBaseUtils.LIZJ(r3, r2)     // Catch: java.lang.Exception -> L81
            goto L9a
        L81:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.qr.pre14.sec5"
            java.lang.String r0 = "opwev"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "openWebView failed, "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            com.ss.android.ugc.aweme.qrcode.preprocess.SeclinkProcessStrategy.LIZJ(r0)
        L9a:
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent r1 = new com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = r4
            r1.<init>(r2, r3, r4, r5, r6)
            r0.post(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS556S0200000_31.invoke$81(kotlin.jvm.internal.ALambdaS556S0200000_31):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$60(kotlin.jvm.internal.ALambdaS556S0200000_31 r30) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS556S0200000_31.invoke$60(kotlin.jvm.internal.ALambdaS556S0200000_31):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(C1530940pph c1530940pph, Response response, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1530940pph;
        this.l1 = response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(HashMap map, HashMap<String, Object> map2, com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine) {
        super(0);
        this.$t = liveLocalLifeShelfDSLEngine;
        this.l0 = map;
        this.l1 = map2;
    }

    public static void lambda$semisugar$invoke$lambda$0$0$0(ContextProviderFactory newProviderFactory, final String str, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(newProviderFactory, "$newProviderFactory");
        IBulletContainer iBulletContainer = (IBulletContainer) newProviderFactory.provideInstance(IBulletContainer.class);
        if (iBulletContainer != null) {
            iBulletContainer.onEvent(new IEvent(str, jSONObject) { // from class: X.0pRF
                public final String LIZ;
                public final Object LIZIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZIZ;
                }

                {
                    Intrinsics.checkNotNullExpressionValue(str, "key");
                    this.LIZ = str;
                    this.LIZIZ = jSONObject;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(C1533610pu0 c1533610pu0, RequestParams requestParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1533610pu0;
        this.l1 = requestParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(CJBulletCardViewFactory cJBulletCardViewFactory, CJBulletCardViewFactory.AnonymousClass1 anonymousClass1, int i) {
        super(0);
        this.$t = i;
        this.l0 = cJBulletCardViewFactory;
        this.l1 = anonymousClass1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS556S0200000_31(Context context, SingleWebView singleWebView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = singleWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(Function0 function0, Function0<Unit> function02, Function1<? super ILifeServiceImService, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(Set set, Set<C2321491FnE> set2, C2321491FnE c2321491FnE) {
        super(0);
        this.$t = c2321491FnE;
        this.l0 = set;
        this.l1 = set2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS556S0200000_31(Set set, Set<C2321541FnJ> set2, C2321541FnJ c2321541FnJ) {
        super(0);
        this.$t = c2321541FnJ;
        this.l0 = set;
        this.l1 = set2;
    }
}
