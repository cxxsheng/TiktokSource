package com.bytedance.ies.bullet.lynx.impl;

import O.O;
import X.AbstractC1526600pih;
import X.AbstractC1526910pjC;
import X.AbstractC1559250qZM;
import X.C0UW2;
import X.C1224980hsD;
import X.C1509930pHo;
import X.C1516850pSy;
import X.C1521220pa1;
import X.C1521940pbB;
import X.C1522480pc3;
import X.C1522710pcQ;
import X.C1524450pfE;
import X.C1524880pfv;
import X.C1524910pfy;
import X.C1524930pg0;
import X.C1525930phc;
import X.C1526220pi5;
import X.C1526530pia;
import X.C1526540pib;
import X.C1526580pif;
import X.C1527030pjO;
import X.C1527310pjq;
import X.C1527340pjt;
import X.C1528870pmM;
import X.C1559240qZL;
import X.InterfaceC1506120pBf;
import X.InterfaceC522390KTy;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextKt;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.BulletSchemeContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.IEngineGlobalConfig;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.device.PropsUtilsKt;
import com.bytedance.ies.bullet.core.kit.bridge.Callback;
import com.bytedance.ies.bullet.core.kit.bridge.IBridge3Registry;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.lynx.LynxClientDelegateChain;
import com.bytedance.ies.bullet.lynx.bridge.LynxBridgeModule;
import com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate;
import com.bytedance.ies.bullet.lynx.util.JsonConvertHelper;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletPageUrl;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.ICommonConfigService;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IEventHandler;
import com.bytedance.ies.bullet.service.base.IGlobalPropsInjectService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPrefetchService;
import com.bytedance.ies.bullet.service.base.IPrefetchV2Service;
import com.bytedance.ies.bullet.service.base.IPrefetchV2ServiceKt;
import com.bytedance.ies.bullet.service.base.IPreloadV2Service;
import com.bytedance.ies.bullet.service.base.IPreloadV2ServiceKt;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.ITestService;
import com.bytedance.ies.bullet.service.base.PrefetchV2Data;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.deviceperf.ScrollInfo;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelTransformer;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class DefaultLynxDelegate extends AbstractC1526910pjC {
    public static final C1526540pib Companion = new Object() { // from class: X.0pib
    };
    public static volatile boolean globalColdStart = true;
    public final C1522710pcQ annieProSupport;
    public String annieXContainerSessionId;
    public final Lazy argusAdapter$delegate;
    public BulletContext bulletContext;
    public final IServiceToken context;
    public String debugInitialData;
    public final C1526530pia eventHandler;
    public C1526580pif innerLynxKitInitParams;
    public boolean isColdStart;
    public LynxBDXBridge lynxBDXBridge;
    public final C1525930phc lynxRenderCallback;
    public ResourceInfo resourceInfo;
    public Map<String, Object> rootPageGlobalProps;
    public boolean useXBridge3;

    @Override // X.AbstractC1526910pjC
    public IEventHandler createEventHandler() {
        return this.eventHandler;
    }

    public final BulletContext getBulletContext() {
        return this.bulletContext;
    }

    /* renamed from: getContext, reason: collision with other method in class */
    public final IServiceToken m414getContext() {
        return this.context;
    }

    public LynxBDXBridge getLynxBDXBridge() {
        return this.lynxBDXBridge;
    }

    @Override // X.AbstractC1526910pjC
    public C1527310pjq provideRenderCallback() {
        return this.lynxRenderCallback;
    }

    private final LynxViewClient createLynxClientDelegate() {
        return new LynxViewClient() { // from class: com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate.createLynxClientDelegate.1
            public Uri a;

            @Override // com.lynx.tasm.LynxViewClient
            public final void onDataUpdated() {
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                try {
                    C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onDataUpdated(defaultLynxDelegate.getKitView());
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "odupd", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onPageUpdate() {
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                try {
                    C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onPageUpdate(defaultLynxDelegate.getKitView());
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "opagu", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onFirstScreen() {
                String sessionId;
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                try {
                    C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onFirstScreen(defaultLynxDelegate.getKitView());
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "ofirscr", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
                ITestService iTestService = (ITestService) DefaultLynxDelegate.this.getService().getService(ITestService.class);
                if (iTestService != null) {
                    iTestService.onEvent(new C0UW2("LynxFirstScreen"));
                }
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                BulletContext bulletContext = DefaultLynxDelegate.this.getBulletContext();
                if (bulletContext != null) {
                    sessionId = bulletContext.getSessionId();
                } else {
                    sessionId = null;
                }
                bulletLogger.printCoreLog(sessionId, "first screen", "XLynxKit", LogLevel.I);
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onLoadSuccess() {
                String sessionId;
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                try {
                    C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onLoadSuccess(defaultLynxDelegate.getKitView());
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "olosu", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                BulletContext bulletContext = DefaultLynxDelegate.this.getBulletContext();
                if (bulletContext != null) {
                    sessionId = bulletContext.getSessionId();
                } else {
                    sessionId = null;
                }
                bulletLogger.printCoreLog(sessionId, "load success", "XLynxKit", LogLevel.I);
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onLynxViewAndJSRuntimeDestroy() {
                String sessionId;
                IBridge3Registry bridge3Registry;
                InterfaceC1506120pBf bridgeRegistry;
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                BulletContext bulletContext = DefaultLynxDelegate.this.getBulletContext();
                if (bulletContext != null) {
                    sessionId = bulletContext.getSessionId();
                } else {
                    sessionId = null;
                }
                bulletLogger.printCoreLog(sessionId, "onLynxViewAndJSRuntimeDestroy", "XLynxKit", LogLevel.I);
                BulletContext bulletContext2 = DefaultLynxDelegate.this.getBulletContext();
                if (bulletContext2 != null && (bridgeRegistry = bulletContext2.getBridgeRegistry()) != null) {
                    bridgeRegistry.release();
                }
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                if (defaultLynxDelegate.useXBridge3) {
                    LynxBDXBridge lynxBDXBridge = defaultLynxDelegate.getLynxBDXBridge();
                    if (lynxBDXBridge != null) {
                        lynxBDXBridge.release();
                    }
                    BulletContext bulletContext3 = DefaultLynxDelegate.this.getBulletContext();
                    if (bulletContext3 != null && (bridge3Registry = bulletContext3.getBridge3Registry()) != null) {
                        bridge3Registry.release();
                    }
                }
                if (IConditionCallKt.enableJsbBridgeReleaseOpt()) {
                    DefaultLynxDelegate.this.setLynxBDXBridge(null);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onRuntimeReady() {
                String sessionId;
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                try {
                    C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onRuntimeReady(defaultLynxDelegate.getKitView());
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "orunrea2", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                BulletContext bulletContext = DefaultLynxDelegate.this.getBulletContext();
                if (bulletContext != null) {
                    sessionId = bulletContext.getSessionId();
                } else {
                    sessionId = null;
                }
                bulletLogger.printCoreLog(sessionId, "js runtime ready", "XLynxKit", LogLevel.I);
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onFirstLoadPerfReady(LynxPerfMetric metric) {
                Intrinsics.checkNotNullParameter(metric, "metric");
                JSONObject jSONObject = metric.toJSONObject();
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                try {
                    C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onFirstLoadPerfReady(defaultLynxDelegate.getKitView(), jSONObject);
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "ofirloper2rea2", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onLoadFailed(String str) {
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                try {
                    C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onLoadFailed(defaultLynxDelegate.getKitView(), str);
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "olofai", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
                BulletContext bulletContext = DefaultLynxDelegate.this.getBulletContext();
                if (bulletContext != null) {
                    bulletContext.getLynxContext();
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onTimingSetup(Map<String, Object> map) {
                try {
                    C1521220pa1 lynxEngineConfig = DefaultLynxDelegate.this.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onTimingSetup(map);
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "otimset3", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onUpdatePerfReady(LynxPerfMetric metric) {
                Intrinsics.checkNotNullParameter(metric, "metric");
                JSONObject jSONObject = metric.toJSONObject();
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                try {
                    C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onUpdatePerfReady(defaultLynxDelegate.getKitView(), jSONObject);
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "ouper2rea2", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
            public final String shouldRedirectImageUrl(String str) {
                String strShouldRedirectImageUrl = null;
                try {
                    C1521220pa1 lynxEngineConfig = DefaultLynxDelegate.this.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            strShouldRedirectImageUrl = it.next().shouldRedirectImageUrl(str);
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "shored1imur", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
                return strShouldRedirectImageUrl;
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                String string;
                ScrollInfo scrollInfo2;
                Uri uri = this.a;
                if (uri != null) {
                    string = uri.toString();
                } else {
                    string = null;
                }
                if (scrollInfo != null) {
                    try {
                        C1521220pa1 lynxEngineConfig = DefaultLynxDelegate.this.getLynxEngineConfig();
                        if (lynxEngineConfig != null) {
                            for (ILynxClientDelegate iLynxClientDelegate : lynxEngineConfig.LJ) {
                                if (string != null) {
                                    View view = scrollInfo.mView;
                                    Intrinsics.checkNotNullExpressionValue(view, "info.mView");
                                    String str = scrollInfo.mTagName;
                                    Intrinsics.checkNotNullExpressionValue(str, "info.mTagName");
                                    scrollInfo2 = new ScrollInfo(view, str, scrollInfo.mScrollMonitorTag, string);
                                } else {
                                    scrollInfo2 = null;
                                }
                                iLynxClientDelegate.onScrollStart(scrollInfo2);
                            }
                        }
                    } catch (YieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "onScrollStart", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                    }
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                String string;
                ScrollInfo scrollInfo2;
                Uri uri = this.a;
                if (uri != null) {
                    string = uri.toString();
                } else {
                    string = null;
                }
                if (scrollInfo != null) {
                    try {
                        C1521220pa1 lynxEngineConfig = DefaultLynxDelegate.this.getLynxEngineConfig();
                        if (lynxEngineConfig != null) {
                            for (ILynxClientDelegate iLynxClientDelegate : lynxEngineConfig.LJ) {
                                if (string != null) {
                                    View view = scrollInfo.mView;
                                    Intrinsics.checkNotNullExpressionValue(view, "info.mView");
                                    String str = scrollInfo.mTagName;
                                    Intrinsics.checkNotNullExpressionValue(str, "info.mTagName");
                                    scrollInfo2 = new ScrollInfo(view, str, scrollInfo.mScrollMonitorTag, string);
                                } else {
                                    scrollInfo2 = null;
                                }
                                iLynxClientDelegate.onScrollStop(scrollInfo2);
                            }
                        }
                    } catch (YieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "onScrollStop", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                    }
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onPageStart(String str) {
                Uri uri;
                ISchemaData schemaData;
                DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                try {
                    C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator it = ((ArrayList) lynxEngineConfig.LJ).iterator();
                        while (it.hasNext()) {
                            ((ILynxClientDelegate) it.next()).onPageStart(defaultLynxDelegate.getKitView(), str);
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "opagst", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
                String sessionId = null;
                if (str != null) {
                    uri = Uri.parse(str);
                } else {
                    uri = null;
                }
                this.a = uri;
                BulletContext bulletContext = DefaultLynxDelegate.this.getBulletContext();
                if (bulletContext != null) {
                    sessionId = bulletContext.getSessionId();
                }
                ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(sessionId);
                BulletContext bulletContext2 = DefaultLynxDelegate.this.getBulletContext();
                if (bulletContext2 != null && (schemaData = bulletContext2.getSchemaData()) != null) {
                    String string = schemaData.getOriginUrl().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "it.originUrl.toString()");
                    contextProviderFactoryLIZ.registerHolder(BulletPageUrl.class, new BulletPageUrl(string));
                    BulletLogger.INSTANCE.printLog(O.C("onPageStart url: ", string), LogLevel.I, "XLynxKit");
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                contextProviderFactoryLIZ.removeProvider(BulletPageUrl.class);
            }

            @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
            public final void onReceivedError(LynxError lynxError) {
                List<String> arrayList;
                String sessionId;
                BulletContext bulletContext;
                IBulletLoadLifeCycle bulletLoadLifeCycleListener;
                Uri srcUri;
                BulletSettings bulletSettingsProvideBulletSettings;
                if (lynxError != null) {
                    DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                    try {
                        C1521220pa1 lynxEngineConfig = defaultLynxDelegate.getLynxEngineConfig();
                        if (lynxEngineConfig != null) {
                            Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                            while (it.hasNext()) {
                                it.next().onReceivedError(defaultLynxDelegate.getKitView(), new com.bytedance.ies.bullet.service.base.lynx.LynxError(lynxError.getMsg(), lynxError.getErrorCode()));
                            }
                        }
                    } catch (YieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "orec3er", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                    }
                    ISettingService iSettingService = (ISettingService) defaultLynxDelegate.getService().getService(ISettingService.class);
                    if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || (arrayList = bulletSettingsProvideBulletSettings.getDeleteWhen100ErrorList()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    boolean zIsEmpty = arrayList.isEmpty();
                    Iterator<String> it2 = arrayList.iterator();
                    while (true) {
                        sessionId = null;
                        if (!it2.hasNext()) {
                            break;
                        }
                        String next = it2.next();
                        ResourceInfo resourceInfo = defaultLynxDelegate.resourceInfo;
                        if (resourceInfo != null) {
                            srcUri = resourceInfo.getSrcUri();
                        } else {
                            srcUri = null;
                        }
                        if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(srcUri), (CharSequence) next, false, 2, (Object) null)) {
                            zIsEmpty = true;
                            break;
                        }
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    BulletContext bulletContext2 = defaultLynxDelegate.getBulletContext();
                    if (bulletContext2 != null) {
                        sessionId = bulletContext2.getSessionId();
                    }
                    bulletLogger.printCoreLog(sessionId, "receive error. error_code: " + lynxError.getErrorCode() + ", error_message: " + lynxError + ", deleteWhen100Error: " + zIsEmpty, "XLynxKit", LogLevel.E);
                    if (lynxError.getErrorCode() == 107 && (bulletContext = defaultLynxDelegate.getBulletContext()) != null && (bulletLoadLifeCycleListener = bulletContext.getBulletLoadLifeCycleListener()) != null) {
                        Uri uri = Uri.parse("");
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(\"\")");
                        bulletLoadLifeCycleListener.onLoadFail(uri, new Throwable(lynxError.getMsg()));
                    }
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                try {
                    C1521220pa1 lynxEngineConfig = DefaultLynxDelegate.this.getLynxEngineConfig();
                    if (lynxEngineConfig != null) {
                        Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().onTimingUpdate(map, map2, str);
                        }
                    }
                } catch (YieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.DefaultLynxDelegate$createLynxClientDelegate$1", "otimu", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
            public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
                C1521220pa1 lynxEngineConfig;
                List<ILynxClientDelegate> list;
                String bid;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(handler, "handler");
                List<ILynxClientDelegate> list2 = null;
                if (str2 != null) {
                    DefaultLynxDelegate defaultLynxDelegate = DefaultLynxDelegate.this;
                    IPreloadV2Service preloadV2Service = IPreloadV2ServiceKt.getPreloadV2Service();
                    if (preloadV2Service != null) {
                        BulletContext bulletContext = defaultLynxDelegate.getBulletContext();
                        if (bulletContext == null || (bid = bulletContext.getBid()) == null) {
                            bid = "default_bid";
                        }
                        Object cacheImage = preloadV2Service.getCacheImage(bid, str2);
                        if (cacheImage != null) {
                            handler.imageLoadCompletion(cacheImage, null);
                            return;
                        }
                    }
                }
                if (DefaultLynxDelegate.this.getLynxEngineConfig() == null || ((lynxEngineConfig = DefaultLynxDelegate.this.getLynxEngineConfig()) != null && (list = lynxEngineConfig.LJ) != null && ((ArrayList) list).isEmpty())) {
                    super.loadImage(context, str, str2, f, f2, transformer, handler);
                    return;
                }
                ILynxKitViewService kitView = DefaultLynxDelegate.this.getKitView();
                C1521220pa1 lynxEngineConfig2 = DefaultLynxDelegate.this.getLynxEngineConfig();
                if (lynxEngineConfig2 != null) {
                    list2 = lynxEngineConfig2.LJ;
                }
                Intrinsics.checkNotNull(list2);
                LynxClientDelegateChain lynxClientDelegateChain = new LynxClientDelegateChain(kitView, list2);
                C1528870pmM c1528870pmM = new C1528870pmM(context, str, str2, f, f2, transformer);
                ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(handler, 75);
                ALambdaS915S0100000_31 aLambdaS915S0100000_312 = new ALambdaS915S0100000_31(handler, 76);
                Iterator<ILynxClientDelegate> it = lynxClientDelegateChain.LIZIZ.iterator();
                if (!it.hasNext()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("None of ILynxClientDelegate processor for image ");
                    sb.append(c1528870pmM.LIZJ);
                    aLambdaS915S0100000_312.invoke(new Throwable(StringBuilderCache.release(sb)));
                    return;
                }
                lynxClientDelegateChain.LIZ(it, c1528870pmM, aLambdaS915S0100000_31, aLambdaS915S0100000_312);
            }
        };
    }

    private final C1526580pif getLynxInitParams() {
        return createInitParamsMiddle();
    }

    @Override // X.AbstractC1526910pjC
    public BulletContext getContext() {
        return this.bulletContext;
    }

    public final LynxBDXBridge getLynxBDXBridgeApi() {
        return getLynxBDXBridge();
    }

    @Override // X.AbstractC1526910pjC
    public C1526580pif provideLynxInitParams() {
        return getLynxInitParams();
    }

    public final C1524880pfv getArgusAdapter() {
        return (C1524880pfv) this.argusAdapter$delegate.getValue();
    }

    public final C1524880pfv initSecureDelegate() {
        return C1524910pfy.LIZ(new C1524930pg0(this), null);
    }

    private final BDXContainerModel getContainerModel() {
        ISchemaModel iSchemaModel;
        SchemaModelUnion schemaModelUnion;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null) {
            iSchemaModel = schemaModelUnion.LIZIZ;
        } else {
            iSchemaModel = null;
        }
        if (!(iSchemaModel instanceof BDXContainerModel)) {
            return null;
        }
        return (BDXContainerModel) iSchemaModel;
    }

    private final DynamicComponentFetcher getDynamicComponentFetcher() {
        String sessionId;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        return (DynamicComponentFetcher) C1509930pHo.LIZ(sessionId).provideInstance(DynamicComponentFetcher.class);
    }

    private final String getNamespace() {
        String bid;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            bid = bulletContext.getBid();
        } else {
            bid = null;
        }
        if (Intrinsics.areEqual(bid, "webcast")) {
            return "webcast";
        }
        return "";
    }

    @Override // X.AbstractC1526910pjC
    public Map<String, C1527340pjt> createLynxModule() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!this.useXBridge3) {
            linkedHashMap.put("bridge", new C1527340pjt(LynxBridgeModule.class, this.bulletContext));
        }
        return linkedHashMap;
    }

    public final BDXLynxKitModel getKitModel() {
        ISchemaModel kitModel;
        SchemaModelUnion schemaModelUnion;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null) {
            kitModel = schemaModelUnion.getKitModel();
        } else {
            kitModel = null;
        }
        if (!(kitModel instanceof BDXLynxKitModel)) {
            return null;
        }
        return (BDXLynxKitModel) kitModel;
    }

    public final C1526580pif createInitParamsMiddle() {
        String bid;
        if (IConditionCallKt.enableAnnieXLiveLynxInitDataFix()) {
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                bid = bulletContext.getBid();
            } else {
                bid = null;
            }
            if (Intrinsics.areEqual(bid, "webcast")) {
                return createInitParams();
            }
        }
        C1526580pif c1526580pif = this.innerLynxKitInitParams;
        if (c1526580pif != null) {
            Intrinsics.checkNotNull(c1526580pif);
            return c1526580pif;
        }
        C1526580pif c1526580pifCreateInitParams = createInitParams();
        this.innerLynxKitInitParams = c1526580pifCreateInitParams;
        Intrinsics.checkNotNull(c1526580pifCreateInitParams);
        return c1526580pifCreateInitParams;
    }

    @Override // X.AbstractC1526910pjC
    public String getDebugUrl() {
        BDXLynxKitModel kitModel;
        if (!BulletEnv.Companion.getInstance().LIZ || (kitModel = getKitModel()) == null) {
            return null;
        }
        UrlParam urlParam = kitModel.LJI;
        if (urlParam != null) {
            Uri value = urlParam.getValue();
            if (value == null) {
                return null;
            }
            return value.toString();
        }
        Intrinsics.throwUninitializedPropertyAccessException("durl");
        return null;
    }

    public final C1521220pa1 getLynxEngineConfig() {
        IEngineGlobalConfig iEngineGlobalConfig;
        C1526220pi5 lynxContext;
        C1526220pi5 lynxContext2;
        BulletContext bulletContext = this.bulletContext;
        IEngineGlobalConfig iEngineGlobalConfig2 = null;
        if (bulletContext != null && (lynxContext2 = bulletContext.getLynxContext()) != null) {
            iEngineGlobalConfig = lynxContext2.LIZ;
        } else {
            iEngineGlobalConfig = null;
        }
        if (!(iEngineGlobalConfig instanceof C1521220pa1)) {
            return null;
        }
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (lynxContext = bulletContext2.getLynxContext()) != null) {
            iEngineGlobalConfig2 = lynxContext.LIZ;
        }
        Intrinsics.checkNotNull(iEngineGlobalConfig2, "null cannot be cast to non-null type com.bytedance.ies.bullet.lynx.impl.LynxEngineGlobalConfig");
        return (C1521220pa1) iEngineGlobalConfig2;
    }

    @Override // X.AbstractC1526910pjC
    public boolean onBackPressed() {
        Uri loadUri = null;
        try {
            BDXLynxKitModel kitModel = getKitModel();
            if (kitModel != null) {
                BooleanParam booleanParam = kitModel.LIZLLL;
                if (booleanParam != null) {
                    if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.FALSE)) {
                        return true;
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("closeByBack");
                    return false;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.def5", "obacpre6", "java/lang/Exception", ProfileManager.VERSION);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" on uri ");
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                loadUri = bulletContext.getLoadUri();
            }
            sb.append(loadUri);
            bulletLogger.printReject(e, StringBuilderCache.release(sb), "XLynxKit");
        }
        return false;
    }

    @Override // X.AbstractC1526910pjC
    public List<Behavior> provideBehavior() {
        List<Object> list;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C1521220pa1 lynxEngineConfig = getLynxEngineConfig();
        if (lynxEngineConfig != null && (list = lynxEngineConfig.LIZJ) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof Behavior) {
                    arrayList.add(next);
                } else if (next instanceof AbstractC1559250qZM) {
                    C1559240qZL.LIZ.getClass();
                    arrayList.add(C1559240qZL.LIZ((AbstractC1559250qZM) next));
                } else {
                    arrayList2.add(String.valueOf(next));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00de  */
    @Override // X.AbstractC1526910pjC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.lynx.tasm.TemplateData provideTemplateData() throws org.json.JSONException {
        /*
            r6 = this;
            com.bytedance.ies.bullet.core.BulletContext r0 = r6.bulletContext
            r4 = 0
            if (r0 == 0) goto Le7
            X.0pi5 r0 = r0.getLynxContext()
            if (r0 == 0) goto Le7
            com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper r0 = r0.LIZIZ
            if (r0 == 0) goto Le7
            com.lynx.tasm.TemplateData r5 = X.C1516800pSt.LIZLLL(r0)
            if (r5 != 0) goto L41
        L15:
            com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel r0 = r6.getKitModel()
            if (r0 == 0) goto L33
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r0.LJIILL
            if (r0 == 0) goto Le0
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L33
            com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper$Companion r0 = com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper.Companion
            com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper r0 = r0.fromString(r1)
            com.lynx.tasm.TemplateData r5 = X.C1516800pSt.LIZLLL(r0)
            if (r5 != 0) goto L41
        L33:
            java.lang.String r1 = r6.debugInitialData
            if (r1 == 0) goto L41
            com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper$Companion r0 = com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper.Companion
            com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper r0 = r0.fromString(r1)
            com.lynx.tasm.TemplateData r5 = X.C1516800pSt.LIZLLL(r0)
        L41:
            com.bytedance.ies.bullet.core.BulletContext r0 = r6.bulletContext
            if (r0 == 0) goto Lde
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r3 = new com.bytedance.ies.bullet.service.sdk.param.BooleanParam
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r0.getSchemaModelUnion()
            com.bytedance.ies.bullet.service.schema.ISchemaData r2 = r0.LIZ
            java.lang.String r1 = "enable_prefetch"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.<init>(r2, r1, r0)
            java.lang.Object r0 = r3.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lde
            boolean r0 = r0.booleanValue()
        L60:
            r0 = r0 ^ 1
            if (r5 != 0) goto Ldd
            if (r0 == 0) goto Ldd
            com.bytedance.ies.bullet.service.base.impl.BaseBulletService r1 = r6.getService()
            java.lang.Class<com.bytedance.ies.bullet.service.base.IPrefetchService> r0 = com.bytedance.ies.bullet.service.base.IPrefetchService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r2 = r1.getService(r0)
            com.bytedance.ies.bullet.service.base.IPrefetchService r2 = (com.bytedance.ies.bullet.service.base.IPrefetchService) r2
            if (r2 == 0) goto L89
            com.bytedance.ies.bullet.core.BulletContext r0 = r6.bulletContext
            if (r0 == 0) goto L7e
            android.net.Uri r1 = r0.getLoadUri()
            if (r1 != 0) goto L80
        L7e:
            android.net.Uri r1 = android.net.Uri.EMPTY
        L80:
            java.lang.String r0 = "bulletContext?.loadUri ?: Uri.EMPTY"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            org.json.JSONObject r4 = r2.getCacheByScheme(r1)
        L89:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            if (r4 == 0) goto L95
            java.lang.String r0 = "prefetchInitData"
            r5.put(r0, r4)
        L95:
            com.bytedance.ies.bullet.core.BulletContext r0 = r6.bulletContext
            if (r0 == 0) goto Lcf
            X.0hsD r0 = r0.getUriIdentifier()
            if (r0 == 0) goto Lcf
            java.lang.String r0 = r0.LIZIZ()
            android.net.Uri r2 = android.net.Uri.parse(r0)
            com.bytedance.ies.bullet.service.base.impl.BaseBulletService r1 = r6.getService()
            java.lang.Class<com.bytedance.ies.bullet.service.base.IPrefetchService> r0 = com.bytedance.ies.bullet.service.base.IPrefetchService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r1 = r1.getService(r0)
            com.bytedance.ies.bullet.service.base.IPrefetchService r1 = (com.bytedance.ies.bullet.service.base.IPrefetchService) r1
            if (r1 == 0) goto Lcf
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            org.json.JSONObject r4 = r1.getCacheByScheme(r2)
            if (r4 == 0) goto Lcf
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.String r2 = "using localInitData"
            com.bytedance.ies.bullet.service.base.api.LogLevel r1 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            java.lang.String r0 = ""
            r3.printLog(r2, r1, r0)
            r0 = 0
            com.bytedance.ies.bullet.service.base.utils.ExtKt.merge(r5, r4, r0)
        Lcf:
            com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper$Companion r1 = com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper.Companion
            java.lang.String r0 = java.lang.String.valueOf(r5)
            com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper r0 = r1.fromString(r0)
            com.lynx.tasm.TemplateData r5 = X.C1516800pSt.LIZLLL(r0)
        Ldd:
            return r5
        Lde:
            r0 = 0
            goto L60
        Le0:
            java.lang.String r0 = "initData"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L33
        Le7:
            r5 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate.provideTemplateData():com.lynx.tasm.TemplateData");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1526910pjC
    public Map<String, Object> generateGlobalProps() {
        Context context;
        Map<String, Object> mapEmptyMap;
        boolean zLIZIZ;
        AbsBulletMonitorCallback monitorCallback;
        BulletRLContext resourceContext;
        BulletContainerContext containerContext;
        Map<String, Object> globalProps;
        BulletContainerContext containerContext2;
        String sessionId;
        BulletContext bulletContext;
        Uri prefetchUri;
        String strLIZIZ;
        C1224980hsD uriIdentifier;
        Uri value;
        Context context2;
        String sessionId2;
        boolean z;
        String sessionId3;
        C1526220pi5 lynxContext;
        IEngineGlobalConfig iEngineGlobalConfig;
        AbsBulletMonitorCallback monitorCallback2;
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (monitorCallback2 = bulletContext2.getMonitorCallback()) != null) {
            monitorCallback2.LJIL();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BulletContext bulletContext3 = this.bulletContext;
        C1527030pjO c1527030pjO = null;
        if (bulletContext3 != null) {
            context = bulletContext3.getContext();
        } else {
            context = null;
        }
        linkedHashMap.putAll(PropsUtilsKt.getPageCommonProps(context, IConditionCallKt.enableSafeAreaHeight()));
        this.rootPageGlobalProps = linkedHashMap;
        linkedHashMap.put("containerVersion", "9.2.0");
        linkedHashMap.put("containerType", "bullet");
        C1521220pa1 lynxEngineConfig = getLynxEngineConfig();
        if (lynxEngineConfig != null) {
            lynxEngineConfig.updateGlobalProps();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 == null || (lynxContext = bulletContext4.getLynxContext()) == null || (iEngineGlobalConfig = lynxContext.LIZ) == null || (mapEmptyMap = iEngineGlobalConfig.getGlobalProps()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap2.putAll(mapEmptyMap);
        linkedHashMap2.put("protocolVersion", "1.0");
        BulletContext bulletContext5 = this.bulletContext;
        int iAreEqual = 0;
        iAreEqual = 0;
        if (bulletContext5 != null && (sessionId2 = bulletContext5.getSessionId()) != null) {
            if (sessionId2.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                sessionId2 = null;
            }
            if (sessionId2 != null) {
                BulletContext bulletContext6 = this.bulletContext;
                if (bulletContext6 == null || (sessionId3 = bulletContext6.getSessionId()) == null) {
                    sessionId3 = "";
                }
                C1516850pSy c1516850pSy = new C1516850pSy(sessionId3);
                linkedHashMap.put("containerID", c1516850pSy.LIZ);
                linkedHashMap.put("protocolVersion", c1516850pSy.LIZIZ);
            }
        }
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel != null) {
            UrlParam urlParam = containerModel.LIZJ;
            if (urlParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("url");
                urlParam = null;
            }
            if (urlParam != null && (value = urlParam.getValue()) != null) {
                putQueryItems(linkedHashMap, value);
                BulletContext bulletContext7 = this.bulletContext;
                if (bulletContext7 != null) {
                    context2 = bulletContext7.getContext();
                } else {
                    context2 = null;
                }
                putStorageGlobalProps(linkedHashMap, value, context2);
            }
        }
        for (Map.Entry entry : MapsKt__MapsKt.toMap(linkedHashMap2).entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        IPrefetchV2Service prefetchV2Service = IPrefetchV2ServiceKt.getPrefetchV2Service();
        if (prefetchV2Service != null && (bulletContext = this.bulletContext) != null && (prefetchUri = bulletContext.getPrefetchUri()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            BulletContext bulletContext8 = this.bulletContext;
            if (bulletContext8 != null && (uriIdentifier = bulletContext8.getUriIdentifier()) != null) {
                strLIZIZ = uriIdentifier.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            Collection<PrefetchV2Data> cacheBySchemeV2 = prefetchV2Service.getCacheBySchemeV2(prefetchUri, strLIZIZ, true, bulletContext);
            if (true ^ cacheBySchemeV2.isEmpty()) {
                for (PrefetchV2Data prefetchV2Data : cacheBySchemeV2) {
                    String globalPropsName = prefetchV2Data.getGlobalPropsName();
                    if (globalPropsName != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(globalPropsName) && prefetchV2Data.getBody() != null) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(prefetchV2Data.getBody());
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "item.body.toString()");
                        linkedHashMap.put(globalPropsName, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Prefetch数据注入props耗时");
            sb.append(jCurrentTimeMillis2);
            sb.append(" ms, uri: ");
            sb.append(prefetchUri);
            sb.append(", Props数量: ");
            sb.append(cacheBySchemeV2.size());
            prefetchV2Service.log(StringBuilderCache.release(sb));
        }
        try {
            if (BulletEnv.Companion.getInstance().LIZ) {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                BulletContext bulletContext9 = this.bulletContext;
                if (bulletContext9 != null) {
                    sessionId = bulletContext9.getSessionId();
                } else {
                    sessionId = null;
                }
                bulletLogger.printCoreLog(sessionId, "inject global props: " + new Gson().toJson(linkedHashMap), "XLynxKit", LogLevel.I);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.im.def5", "geglpro7", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ResourceInfo resourceInfo = this.resourceInfo;
        if (resourceInfo != null) {
            linkedHashMap.put("geckoId", String.valueOf(resourceInfo.getVersion()));
            linkedHashMap.put("geckoChannel", resourceInfo.getChannel());
        }
        BDXContainerModel containerModel2 = getContainerModel();
        if (containerModel2 != null) {
            C1527030pjO c1527030pjO2 = containerModel2.LJIIL;
            if (c1527030pjO2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fontScale");
                c1527030pjO2 = null;
            }
            Float value2 = c1527030pjO2.getValue();
            if (value2 != null) {
                float fFloatValue = value2.floatValue();
                C1527030pjO c1527030pjO3 = containerModel2.LJIIL;
                if (c1527030pjO3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontScale");
                    c1527030pjO3 = null;
                }
                if (c1527030pjO3.isSet()) {
                    linkedHashMap.put("fontScale", Float.valueOf(fFloatValue));
                    linkedHashMap.put("font_scale", Float.valueOf(fFloatValue));
                }
            }
            C1527030pjO c1527030pjO4 = containerModel2.LJIILLIIL;
            if (c1527030pjO4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewZoom");
                c1527030pjO4 = null;
            }
            Float value3 = c1527030pjO4.getValue();
            if (value3 != null) {
                float fFloatValue2 = value3.floatValue();
                C1527030pjO c1527030pjO5 = containerModel2.LJIILLIIL;
                if (c1527030pjO5 != null) {
                    c1527030pjO = c1527030pjO5;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("viewZoom");
                }
                if (c1527030pjO.isSet()) {
                    linkedHashMap.put("viewZoom", Float.valueOf(fFloatValue2));
                }
            }
        }
        linkedHashMap.put("isColdStart", Boolean.valueOf(this.isColdStart));
        linkedHashMap.put("useXBridge3", Boolean.valueOf(this.useXBridge3));
        BulletContext bulletContext10 = this.bulletContext;
        if (bulletContext10 != null) {
            zLIZIZ = BulletContextKt.LIZIZ(bulletContext10);
        } else {
            zLIZIZ = false;
        }
        linkedHashMap.put("usePiperData", Boolean.valueOf(zLIZIZ));
        if (IConditionCallKt.enableBulletPrerenderLynxPropsFix()) {
            BulletContext bulletContext11 = this.bulletContext;
            if (bulletContext11 != null && (containerContext2 = bulletContext11.getContainerContext()) != null) {
                iAreEqual = Intrinsics.areEqual(containerContext2.isPreload(), Boolean.TRUE);
            }
            linkedHashMap.put("isPreload", Integer.valueOf(iAreEqual));
        }
        BulletContext bulletContext12 = this.bulletContext;
        if (bulletContext12 != null && (containerContext = bulletContext12.getContainerContext()) != null && (globalProps = containerContext.getGlobalProps()) != null) {
            linkedHashMap.putAll(globalProps);
        }
        BulletContext bulletContext13 = this.bulletContext;
        if (bulletContext13 != null && (resourceContext = bulletContext13.getResourceContext()) != null) {
            linkedHashMap.put("res_from", resourceContext.LIZ);
        }
        BulletContext bulletContext14 = this.bulletContext;
        if (bulletContext14 != null && (monitorCallback = bulletContext14.getMonitorCallback()) != null) {
            monitorCallback.LJJ();
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x069a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.C1526580pif createInitParams() {
        /*
            Method dump skipped, instructions count: 1737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate.createInitParams():X.0pif");
    }

    public final void setBulletContext(BulletContext bulletContext) {
        this.bulletContext = bulletContext;
    }

    public void setLynxBDXBridge(LynxBDXBridge lynxBDXBridge) {
        this.lynxBDXBridge = lynxBDXBridge;
    }

    @Override // X.AbstractC1526910pjC
    public void setDebugInitialData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.debugInitialData = data;
    }

    @Override // X.AbstractC1526910pjC
    public void registerSecureService(AbstractC1526600pih service) {
        C1524450pfE c1524450pfE;
        Intrinsics.checkNotNullParameter(service, "service");
        C1524880pfv argusAdapter = getArgusAdapter();
        if (argusAdapter != null && (c1524450pfE = argusAdapter.LIZ) != null) {
            c1524450pfE.LIZIZ.LJI(service.LIZ(), "biz service");
        }
    }

    private final void lynxClientRunSafe(Function1<? super ILynxClientDelegate, Unit> function1) {
        try {
            C1521220pa1 lynxEngineConfig = getLynxEngineConfig();
            if (lynxEngineConfig != null) {
                Iterator<ILynxClientDelegate> it = lynxEngineConfig.LJ.iterator();
                while (it.hasNext()) {
                    function1.invoke(it.next());
                }
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.im.def5", "lyclirusaf", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
    }

    private final void updateGlobalPropsByDiff(Map<?, ?> map) {
        String str;
        Map<String, Object> map2 = this.rootPageGlobalProps;
        if (map2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                Object key = entry.getKey();
                if (key != null && (key instanceof String) && (str = (String) key) != null && str.length() > 0 && entry.getValue() != null) {
                    linkedHashMap.put("key", MapsKt__MapsKt.mapOf(TuplesKt.to("old_value", String.valueOf(map2.get(str))), TuplesKt.to("new_value", String.valueOf(entry.getValue()))));
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value);
                    map2.put(str, value);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028 A[PHI: r0
      0x0028: PHI (r0v8 android.net.Uri) = (r0v15 android.net.Uri), (r0v17 android.net.Uri), (r0v19 android.net.Uri) binds: [B:15:0x0026, B:10:0x0018, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getSourceUrl(com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L2e
            com.bytedance.ies.bullet.service.sdk.param.UrlParam r0 = r3.LJJII
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r0.getValue()
            android.net.Uri r0 = (android.net.Uri) r0
            if (r0 != 0) goto L28
        Le:
            com.bytedance.ies.bullet.service.sdk.param.UrlParam r0 = r3.LIZ
            if (r0 == 0) goto L55
            java.lang.Object r0 = r0.getValue()
            android.net.Uri r0 = (android.net.Uri) r0
            if (r0 != 0) goto L28
            if (r3 == 0) goto L2e
        L1c:
            com.bytedance.ies.bullet.service.sdk.param.UrlParam r0 = r3.LJJIIJ
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r0.getValue()
            android.net.Uri r0 = (android.net.Uri) r0
            if (r0 == 0) goto L2e
        L28:
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L4a
        L2e:
            com.bytedance.ies.bullet.service.schema.model.BDXContainerModel r0 = r2.getContainerModel()
            if (r0 == 0) goto L48
            com.bytedance.ies.bullet.service.sdk.param.UrlParam r0 = r0.LIZJ
            java.lang.String r1 = "url"
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r0.getValue()
            android.net.Uri r0 = (android.net.Uri) r0
            if (r0 == 0) goto L48
            java.lang.String r0 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r0, r1)
            if (r0 != 0) goto L4a
        L48:
            java.lang.String r0 = ""
        L4a:
            return r0
        L4b:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L48
        L4f:
            java.lang.String r0 = "surl"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L2e
        L55:
            java.lang.String r0 = "aSurl"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L1c
        L5b:
            java.lang.String r0 = "resUrl"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate.getSourceUrl(com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel):java.lang.String");
    }

    @Override // X.AbstractC1526910pjC
    public void release(IKitViewService kitViewService) {
        Uri loadUri;
        IBulletLoadLifeCycle bulletLoadLifeCycleListener;
        Uri loadUri2;
        Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynxview was destroy, currentUri: ");
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            loadUri = bulletContext.getLoadUri();
        } else {
            loadUri = null;
        }
        sb.append(loadUri);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XLynxKit");
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (bulletLoadLifeCycleListener = bulletContext2.getBulletLoadLifeCycleListener()) != null) {
            BulletContext bulletContext3 = this.bulletContext;
            if (bulletContext3 == null || (loadUri2 = bulletContext3.getLoadUri()) == null) {
                loadUri2 = Uri.EMPTY;
            }
            Intrinsics.checkNotNullExpressionValue(loadUri2, "bulletContext?.loadUri ?: Uri.EMPTY");
            bulletLoadLifeCycleListener.onKitViewDestroy(loadUri2, kitViewService, null);
        }
        C1524880pfv argusAdapter = getArgusAdapter();
        if (argusAdapter != null) {
            argusAdapter.LIZIZ();
        }
    }

    public final void generateSchemaModelOpt(ISchemaData iSchemaData) {
        String str;
        Class<? extends ISchemaModel> modelType;
        boolean zLIZJ;
        BulletSchemeContext schemeContext;
        BulletSchemeContext schemeContext2;
        List<String> list;
        List<Class<? extends ISchemaModel>> extraModelType;
        SchemaModelUnion schemaModelUnion;
        BulletSchemeContext schemeContext3;
        List<String> list2;
        ArrayList arrayList = new ArrayList();
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            SchemaModelTransformer.INSTANCE.getClass();
            SchemaModelTransformer.LIZ(bulletContext, iSchemaData);
            SchemaModelTransformer.LIZIZ(bulletContext, iSchemaData);
        }
        IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 == null || (schemeContext3 = bulletContext2.getSchemeContext()) == null || (list2 = schemeContext3.LIZIZ) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null) {
            str = "default_bid";
        }
        ICommonConfigService iCommonConfigService = (ICommonConfigService) iServiceCenterInstance.get(str, ILynxGlobalConfigService.class);
        if (iCommonConfigService == null || (modelType = iCommonConfigService.getModelType()) == null) {
            modelType = BDXLynxKitModel.class;
        }
        ISchemaModel iSchemaModelGenerateSchemaModel = SchemaService.Companion.getInstance().generateSchemaModel(iSchemaData, modelType);
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && (schemaModelUnion = bulletContext3.getSchemaModelUnion()) != null) {
            schemaModelUnion.LIZLLL = iSchemaModelGenerateSchemaModel;
        }
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null && (schemeContext2 = bulletContext4.getSchemeContext()) != null && (list = schemeContext2.LIZIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ICommonConfigService iCommonConfigService2 = (ICommonConfigService) ServiceCenter.Companion.instance().get((String) it.next(), ILynxGlobalConfigService.class);
                if (iCommonConfigService2 != null && (extraModelType = iCommonConfigService2.getExtraModelType()) != null) {
                    Iterator<T> it2 = extraModelType.iterator();
                    while (it2.hasNext()) {
                        ISchemaModel iSchemaModelGenerateSchemaModel2 = SchemaService.Companion.getInstance().generateSchemaModel(iSchemaData, (Class) it2.next());
                        if (iSchemaModelGenerateSchemaModel2 != null) {
                            arrayList.add(iSchemaModelGenerateSchemaModel2);
                        }
                    }
                }
            }
        }
        BulletContext bulletContext5 = this.bulletContext;
        if (bulletContext5 != null && (schemeContext = bulletContext5.getSchemeContext()) != null) {
            schemeContext.LIZJ = arrayList;
        }
        BulletContext bulletContext6 = this.bulletContext;
        if (bulletContext6 != null) {
            zLIZJ = BulletContextKt.LIZJ(bulletContext6);
        } else {
            zLIZJ = false;
        }
        this.useXBridge3 = zLIZJ;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultLynxDelegate.generateSchemaModel, useXBridge3=");
        sb.append(this.useXBridge3);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
    }

    @Override // X.AbstractC1526910pjC
    public void onLoadStart(String sessionId) {
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        Uri loadUri;
        Object bulletLoadLifeCycleListener;
        IBulletLoadLifeCycle bulletLoadLifeCycleListener2;
        ILynxClientDelegate lynxClient;
        C1521220pa1 lynxEngineConfig;
        List<ILynxClientDelegate> list;
        C1521220pa1 lynxEngineConfig2;
        List<ILynxClientDelegate> list2;
        IBulletLoadLifeCycle bulletLoadLifeCycleListener3;
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (globalColdStart) {
            HybridLogger.INSTANCE.i("XLynxKit", "cold start this time", null, null);
            this.isColdStart = true;
            globalColdStart = false;
        }
        BulletContext context = BulletContextManager.Companion.getInstance().getContext(sessionId);
        this.bulletContext = context;
        if (context == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (bulletGlobalLifeCycleListenerList2 = bulletContext.getBulletGlobalLifeCycleListenerList()) != null) {
            arrayList.addAll(bulletGlobalLifeCycleListenerList2);
        }
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (bulletLoadLifeCycleListener3 = bulletContext2.getBulletLoadLifeCycleListener()) != null) {
            arrayList.add(bulletLoadLifeCycleListener3);
        }
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null) {
            C1526220pi5 lynxContext = bulletContext3.getLynxContext();
            C1521220pa1 c1521220pa1 = new C1521220pa1();
            List<String> arrayList2 = bulletContext3.getSchemeContext().LIZIZ;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            c1521220pa1.config(bulletContext3, arrayList2);
            lynxContext.LIZ = c1521220pa1;
        }
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null && (bulletLoadLifeCycleListener2 = bulletContext4.getBulletLoadLifeCycleListener()) != null && (lynxClient = bulletLoadLifeCycleListener2.getLynxClient()) != null && (lynxEngineConfig = getLynxEngineConfig()) != null && (list = lynxEngineConfig.LJ) != null && !((ArrayList) list).contains(lynxClient) && (lynxEngineConfig2 = getLynxEngineConfig()) != null && (list2 = lynxEngineConfig2.LJ) != null) {
            ((ArrayList) list2).add(lynxClient);
        }
        BulletContext bulletContext5 = this.bulletContext;
        if (bulletContext5 != null && (bulletGlobalLifeCycleListenerList = bulletContext5.getBulletGlobalLifeCycleListenerList()) != null) {
            for (IBulletLoadLifeCycle iBulletLoadLifeCycle : bulletGlobalLifeCycleListenerList) {
                try {
                    BulletContext bulletContext6 = this.bulletContext;
                    if (bulletContext6 == null || (loadUri = bulletContext6.getLoadUri()) == null) {
                        loadUri = Uri.parse("");
                    }
                    Intrinsics.checkNotNullExpressionValue(loadUri, "this@DefaultLynxDelegate….loadUri ?: Uri.parse(\"\")");
                    BulletContext bulletContext7 = this.bulletContext;
                    IBulletContainer iBulletContainer = null;
                    if (bulletContext7 != null) {
                        bulletLoadLifeCycleListener = bulletContext7.getBulletLoadLifeCycleListener();
                    } else {
                        bulletLoadLifeCycleListener = null;
                    }
                    if (bulletLoadLifeCycleListener instanceof IBulletContainer) {
                        iBulletContainer = (IBulletContainer) bulletLoadLifeCycleListener;
                    }
                    iBulletLoadLifeCycle.onLoadStart(loadUri, iBulletContainer);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.im.def5", "olost", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public final void generateSchemaModel(ISchemaData data) {
        String str;
        Class<? extends ISchemaModel> modelType;
        boolean zLIZJ;
        BulletSchemeContext schemeContext;
        BulletSchemeContext schemeContext2;
        List<String> list;
        List<Class<? extends ISchemaModel>> extraModelType;
        SchemaModelUnion schemaModelUnion;
        SchemaModelUnion schemaModelUnion2;
        SchemaModelUnion schemaModelUnion3;
        BulletSchemeContext schemeContext3;
        List<String> list2;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        SchemaService.Companion companion = SchemaService.Companion;
        BDXContainerModel bDXContainerModel = (BDXContainerModel) companion.getInstance().generateSchemaModel(data, BDXContainerModel.class);
        if (bDXContainerModel != null) {
            SchemaModelTransformer.INSTANCE.transform(bDXContainerModel);
        }
        BDXPageModel bDXPageModel = (BDXPageModel) companion.getInstance().generateSchemaModel(data, BDXPageModel.class);
        if (bDXPageModel != null) {
            SchemaModelTransformer.INSTANCE.transform(bDXPageModel);
        }
        IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext == null || (schemeContext3 = bulletContext.getSchemeContext()) == null || (list2 = schemeContext3.LIZIZ) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null) {
            str = "default_bid";
        }
        ICommonConfigService iCommonConfigService = (ICommonConfigService) iServiceCenterInstance.get(str, ILynxGlobalConfigService.class);
        if (iCommonConfigService == null || (modelType = iCommonConfigService.getModelType()) == null) {
            modelType = BDXLynxKitModel.class;
        }
        ISchemaModel iSchemaModelGenerateSchemaModel = companion.getInstance().generateSchemaModel(data, modelType);
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null) {
            bulletContext2.setSchemaModelUnion(new SchemaModelUnion(data));
        }
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && (schemaModelUnion3 = bulletContext3.getSchemaModelUnion()) != null) {
            schemaModelUnion3.LIZIZ = bDXContainerModel;
        }
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null && (schemaModelUnion2 = bulletContext4.getSchemaModelUnion()) != null) {
            schemaModelUnion2.LIZJ = bDXPageModel;
        }
        BulletContext bulletContext5 = this.bulletContext;
        if (bulletContext5 != null && (schemaModelUnion = bulletContext5.getSchemaModelUnion()) != null) {
            schemaModelUnion.LIZLLL = iSchemaModelGenerateSchemaModel;
        }
        BulletContext bulletContext6 = this.bulletContext;
        if (bulletContext6 != null && (schemeContext2 = bulletContext6.getSchemeContext()) != null && (list = schemeContext2.LIZIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ICommonConfigService iCommonConfigService2 = (ICommonConfigService) ServiceCenter.Companion.instance().get((String) it.next(), ILynxGlobalConfigService.class);
                if (iCommonConfigService2 != null && (extraModelType = iCommonConfigService2.getExtraModelType()) != null) {
                    Iterator<T> it2 = extraModelType.iterator();
                    while (it2.hasNext()) {
                        ISchemaModel iSchemaModelGenerateSchemaModel2 = SchemaService.Companion.getInstance().generateSchemaModel(data, (Class) it2.next());
                        if (iSchemaModelGenerateSchemaModel2 != null) {
                            arrayList.add(iSchemaModelGenerateSchemaModel2);
                        }
                    }
                }
            }
        }
        BulletContext bulletContext7 = this.bulletContext;
        if (bulletContext7 != null && (schemeContext = bulletContext7.getSchemeContext()) != null) {
            schemeContext.LIZJ = arrayList;
        }
        BulletContext bulletContext8 = this.bulletContext;
        if (bulletContext8 != null) {
            zLIZJ = BulletContextKt.LIZJ(bulletContext8);
        } else {
            zLIZJ = false;
        }
        this.useXBridge3 = zLIZJ;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultLynxDelegate.generateSchemaModel, useXBridge3=");
        sb.append(this.useXBridge3);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
    }

    @Override // X.AbstractC1526910pjC
    public void onLynxViewCreated(View view) {
        String sessionId;
        String bid;
        String bid2;
        AbsBulletMonitorCallback monitorCallback;
        LynxBDXBridge lynxBDXBridge;
        IBulletService iBulletService;
        ISchemaData schemaData;
        Uri originUrl;
        BaseBridgeService baseBridgeService;
        List<IDLXBridgeMethod> listCreateStatefulBridges;
        BaseBridgeService baseBridgeService2;
        MethodFinder methodFinderCreateFirstFinder;
        LynxBDXBridge lynxBDXBridge2;
        AbsBulletMonitorCallback monitorCallback2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.useXBridge3 && (view instanceof LynxView)) {
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (monitorCallback2 = bulletContext.getMonitorCallback()) != null) {
                monitorCallback2.LJIILIIL();
            }
            BulletContext bulletContext2 = this.bulletContext;
            String queryParameter = null;
            if (bulletContext2 != null) {
                sessionId = bulletContext2.getSessionId();
            } else {
                sessionId = null;
            }
            ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(sessionId);
            IBridgeService iBridgeService = (IBridgeService) ServiceCenter.Companion.instance().get("default_bid", IBridgeService.class);
            if (iBridgeService != null) {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DefaultLynxDelegate.onLynxViewCreated, createMethodFinder from ");
                sb.append(iBridgeService.getClass().getName());
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                for (MethodFinder methodFinder : iBridgeService.createMethodFinder(contextProviderFactoryLIZ)) {
                    LynxBDXBridge lynxBDXBridge3 = getLynxBDXBridge();
                    if (lynxBDXBridge3 != null) {
                        lynxBDXBridge3.addCustomMethodFinder(methodFinder);
                    }
                }
                if ((iBridgeService instanceof BaseBridgeService) && (methodFinderCreateFirstFinder = ((BaseBridgeService) iBridgeService).createFirstFinder(contextProviderFactoryLIZ)) != null && (lynxBDXBridge2 = getLynxBDXBridge()) != null) {
                    lynxBDXBridge2.addCustomMethodFinder(methodFinderCreateFirstFinder, 0);
                }
            }
            ServiceCenter.Companion companion = ServiceCenter.Companion;
            IServiceCenter iServiceCenterInstance = companion.instance();
            BulletContext bulletContext3 = this.bulletContext;
            if (bulletContext3 == null || (bid = bulletContext3.getBid()) == null) {
                bid = "default_bid";
            }
            IBridgeService iBridgeService2 = (IBridgeService) iServiceCenterInstance.get(bid, IBridgeService.class);
            if ((iBridgeService2 instanceof BaseBridgeService) && (baseBridgeService2 = (BaseBridgeService) iBridgeService2) != null) {
                baseBridgeService2.beforePageRender(contextProviderFactoryLIZ);
            }
            IServiceCenter iServiceCenterInstance2 = companion.instance();
            BulletContext bulletContext4 = this.bulletContext;
            if (bulletContext4 == null || (bid2 = bulletContext4.getBid()) == null) {
                bid2 = "default_bid";
            }
            IBridgeService iBridgeService3 = (IBridgeService) iServiceCenterInstance2.get(bid2, IBridgeService.class);
            if ((iBridgeService3 instanceof BaseBridgeService) && (baseBridgeService = (BaseBridgeService) iBridgeService3) != null && (listCreateStatefulBridges = baseBridgeService.createStatefulBridges(contextProviderFactoryLIZ)) != null) {
                for (IDLXBridgeMethod iDLXBridgeMethod : listCreateStatefulBridges) {
                    LynxBDXBridge lynxBDXBridge4 = getLynxBDXBridge();
                    if (lynxBDXBridge4 != null) {
                        lynxBDXBridge4.registerStatefulMethod(iDLXBridgeMethod);
                    }
                }
            }
            contextProviderFactoryLIZ.registerWeakHolder(LynxView.class, view);
            LynxBDXBridge lynxBDXBridge5 = getLynxBDXBridge();
            if (lynxBDXBridge5 != null) {
                lynxBDXBridge5.LIZLLL((LynxView) view);
            }
            BulletContext bulletContext5 = this.bulletContext;
            if (bulletContext5 != null && (schemaData = bulletContext5.getSchemaData()) != null && (originUrl = schemaData.getOriginUrl()) != null) {
                queryParameter = originUrl.getQueryParameter("enable_annie_jsb_for_common");
            }
            if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && (iBulletService = ServiceCenter.Companion.instance().get("default_bid", IBridgeService.class)) != null && (iBulletService instanceof BaseBridgeService)) {
                C1521940pbB c1521940pbB = new C1521940pbB();
                BulletContext bulletContext6 = this.bulletContext;
                Intrinsics.checkNotNull(bulletContext6);
                LynxBDXBridge lynxBDXBridge6 = getLynxBDXBridge();
                Intrinsics.checkNotNull(lynxBDXBridge6);
                c1521940pbB.LIZLLL(bulletContext6, view, lynxBDXBridge6, contextProviderFactoryLIZ, this.eventHandler);
            }
            LynxBDXBridge lynxBDXBridge7 = getLynxBDXBridge();
            if (lynxBDXBridge7 != null) {
                lynxBDXBridge7.registerService(ContextProviderFactory.class, contextProviderFactoryLIZ);
            }
            BulletContext bulletContext7 = this.bulletContext;
            if (bulletContext7 != null && (lynxBDXBridge = getLynxBDXBridge()) != null) {
                lynxBDXBridge.registerService(BulletContext.class, bulletContext7);
            }
            LynxBDXBridge lynxBDXBridge8 = getLynxBDXBridge();
            if (lynxBDXBridge8 != null) {
                lynxBDXBridge8.registerService(InterfaceC522390KTy.class, this.annieProSupport);
            }
            BulletContext bulletContext8 = this.bulletContext;
            if (bulletContext8 != null) {
                bulletContext8.setBridge3Registry(new IBridge3Registry() { // from class: X.0pW2
                    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                    public final void release() {
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IBridge3Registry
                    public final void handle(String methodName, JSONObject jSONObject, final Callback callback) throws JSONException {
                        String templateUrl;
                        Intrinsics.checkNotNullParameter(methodName, "methodName");
                        LynxBDXBridge lynxBDXBridge9 = this.a.getLynxBDXBridge();
                        if (lynxBDXBridge9 != null) {
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            JavaOnlyMap javaOnlyMapLJFF = LynxConvertUtils.LJFF(0, jSONObject);
                            LynxView lynxView = lynxBDXBridge9.LIZJ().getLynxView();
                            if (lynxView == null || (templateUrl = lynxView.getTemplateUrl()) == null) {
                                templateUrl = "";
                            }
                            C1508310pFC c1508310pFC = new C1508310pFC(methodName, javaOnlyMapLJFF, templateUrl);
                            lynxBDXBridge9.handleCall(c1508310pFC, new C1518830pWA(new com.lynx.react.bridge.Callback() { // from class: X.0pTl
                                @Override // com.lynx.react.bridge.Callback
                                public final void invoke(Object... args) {
                                    Intrinsics.checkNotNullParameter(args, "args");
                                    Callback callback2 = callback;
                                    if (callback2 != null) {
                                        callback2.invoke(args);
                                    }
                                }
                            }, c1508310pFC, lynxBDXBridge9.LIZJ()));
                        }
                    }
                });
            }
            initSecureDep((LynxView) view, getLynxBDXBridge());
            BulletContext bulletContext9 = this.bulletContext;
            if (bulletContext9 != null && (monitorCallback = bulletContext9.getMonitorCallback()) != null) {
                monitorCallback.LJIILJJIL();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e2  */
    @Override // X.AbstractC1526910pjC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void injectLynxBuilder(com.lynx.tasm.LynxViewBuilder r14) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate.injectLynxBuilder(com.lynx.tasm.LynxViewBuilder):void");
    }

    private final void initSecureDep(LynxView view, LynxBDXBridge lynxBDXBridge) {
        C1524880pfv argusAdapter = getArgusAdapter();
        if (argusAdapter != null) {
            Intrinsics.checkNotNullParameter(view, "view");
            argusAdapter.LIZ.LIZ(view);
            C1524450pfE c1524450pfE = argusAdapter.LIZ;
            if (c1524450pfE != null && lynxBDXBridge != null) {
                lynxBDXBridge.addAuthenticator(new C1522480pc3(c1524450pfE), AuthPriority.LOW);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0pia] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0pcQ] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0phc] */
    public DefaultLynxDelegate(final BaseBulletService service, IServiceToken context) {
        super(service);
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.eventHandler = new IEventHandler() { // from class: X.0pia
            @Override // com.bytedance.ies.bullet.service.base.IEventHandler
            public final void sendEvent(final String eventName, final Object obj, View view) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (!(view instanceof LynxView)) {
                    return;
                }
                this.LIZ.onEvent((LynxView) view, new IEvent(eventName, obj) { // from class: X.0pic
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
                        this.LIZ = eventName;
                        this.LIZIZ = obj;
                    }
                });
            }
        };
        this.annieProSupport = new InterfaceC522390KTy() { // from class: X.0pcQ
            @Override // X.InterfaceC522390KTy
            public final String LIZ() {
                String value;
                BulletContext bulletContext = this.LIZ.getBulletContext();
                if (bulletContext == null || (value = new StringParam(bulletContext.getSchemaModelUnion().LIZ, Constants.APP_ID, "").getValue()) == null) {
                    return "";
                }
                return value;
            }
        };
        this.argusAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 182));
        this.lynxRenderCallback = new C1527310pjq() { // from class: X.0phc
            @Override // X.C1527310pjq
            public final void afterRender() {
                AbsBulletMonitorCallback monitorCallback;
                BulletContext bulletContext = this.LIZ.getBulletContext();
                if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
                    monitorCallback.LJIJJLI();
                }
            }

            @Override // X.C1527310pjq
            public final void beforeLoadTemplate() {
                AbsBulletMonitorCallback monitorCallback;
                BulletContext bulletContext = this.LIZ.getBulletContext();
                if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
                    monitorCallback.onPrepareTemplateBegin();
                }
            }

            @Override // X.C1527310pjq
            public final void beforeReadTemplate() {
                AbsBulletMonitorCallback monitorCallback;
                BulletContext bulletContext = this.LIZ.getBulletContext();
                if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
                    monitorCallback.LJIJ();
                }
            }

            @Override // X.C1527310pjq
            public final void beforeRender() {
                AbsBulletMonitorCallback monitorCallback;
                BulletContext bulletContext = this.LIZ.getBulletContext();
                if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
                    monitorCallback.LJIJJ();
                }
            }

            @Override // X.C1527310pjq
            public final TaskConfig provideTaskConfig() {
                String value;
                Integer value2;
                String bid;
                StringParam channel;
                BulletRLContext resourceContext;
                CustomLoaderConfig customLoaderConfig = null;
                TaskConfig taskConfig = new TaskConfig("");
                DefaultLynxDelegate defaultLynxDelegate = this.LIZ;
                CustomLoaderConfig.Companion companion = CustomLoaderConfig.Companion;
                BulletContext bulletContext = defaultLynxDelegate.getBulletContext();
                if (bulletContext != null && (resourceContext = bulletContext.getResourceContext()) != null) {
                    customLoaderConfig = resourceContext.getCustomLoaderConfig();
                }
                CustomLoaderConfig customLoaderConfigFrom = companion.from(customLoaderConfig);
                if (customLoaderConfigFrom == null) {
                    customLoaderConfigFrom = new CustomLoaderConfig(false);
                }
                taskConfig.setLoaderConfig(customLoaderConfigFrom);
                BDXLynxKitModel kitModel = defaultLynxDelegate.getKitModel();
                String str = "";
                if (kitModel == null || (channel = kitModel.getChannel()) == null || (value = channel.getValue()) == null) {
                    value = "";
                }
                taskConfig.setChannel(value);
                BDXLynxKitModel kitModel2 = defaultLynxDelegate.getKitModel();
                if (kitModel2 != null) {
                    StringParam stringParam = kitModel2.LIZIZ;
                    if (stringParam != null) {
                        String value3 = stringParam.getValue();
                        if (value3 != null) {
                            str = value3;
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("bundlePath");
                    }
                }
                taskConfig.setBundle(str);
                taskConfig.setCdnUrl(defaultLynxDelegate.getSourceUrl(defaultLynxDelegate.getKitModel()));
                taskConfig.setTaskContext(TaskContext.Companion.from(defaultLynxDelegate.m414getContext().getAllDependency()));
                BDXLynxKitModel kitModel3 = defaultLynxDelegate.getKitModel();
                if (kitModel3 != null) {
                    IntegerParam integerParam = kitModel3.LJIIIIZZ;
                    if (integerParam != null) {
                        value2 = integerParam.getValue();
                        if (value2 == null) {
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("dynamic");
                    }
                    value2 = 0;
                } else {
                    value2 = 0;
                }
                taskConfig.setDynamic(value2);
                BulletContext bulletContext2 = defaultLynxDelegate.getBulletContext();
                if (bulletContext2 == null || (bid = bulletContext2.getBid()) == null) {
                    bid = "default_bid";
                }
                taskConfig.setMonitorBid(bid);
                taskConfig.setResTag("template");
                return taskConfig;
            }

            @Override // X.C1527310pjq
            public final void beforeLoadTemplateWithUrl(String url) {
                String sessionId;
                IBulletLifeCycleV2 iBulletLifeCycleV2;
                Intrinsics.checkNotNullParameter(url, "url");
                super.beforeLoadTemplateWithUrl(url);
                BulletContext bulletContext = this.LIZ.getBulletContext();
                if (bulletContext != null) {
                    sessionId = bulletContext.getSessionId();
                } else {
                    sessionId = null;
                }
                IContextProvider provider = C1509930pHo.LIZ(sessionId).getProvider(IBulletLifeCycleV2.class);
                if (provider != null && (iBulletLifeCycleV2 = (IBulletLifeCycleV2) provider.provideInstance()) != null) {
                    iBulletLifeCycleV2.beforeLoadTemplateWithUrl(url);
                }
            }

            @Override // X.C1527310pjq
            public final void loadTemplateError(Throwable th) {
                String sessionId;
                Uri loadUri;
                BulletContext bulletContext;
                IBulletLoadLifeCycle bulletLoadLifeCycleListener;
                IBulletLifeCycleV2 iBulletLifeCycleV2;
                BulletContext bulletContext2 = this.LIZ.getBulletContext();
                if (bulletContext2 != null) {
                    sessionId = bulletContext2.getSessionId();
                } else {
                    sessionId = null;
                }
                IContextProvider provider = C1509930pHo.LIZ(sessionId).getProvider(IBulletLifeCycleV2.class);
                if (provider != null && (iBulletLifeCycleV2 = (IBulletLifeCycleV2) provider.provideInstance()) != null) {
                    iBulletLifeCycleV2.loadTemplateError(th);
                }
                BulletContext bulletContext3 = this.LIZ.getBulletContext();
                if (bulletContext3 != null && (loadUri = bulletContext3.getLoadUri()) != null && (bulletContext = this.LIZ.getBulletContext()) != null && (bulletLoadLifeCycleListener = bulletContext.getBulletLoadLifeCycleListener()) != null) {
                    if (th == null) {
                        th = new Throwable("loadTemplateError");
                    }
                    bulletLoadLifeCycleListener.onLoadFail(loadUri, th);
                }
            }

            @Override // X.C1527310pjq
            public final void loadTemplateReady(ResourceInfo resourceInfo) {
                String sessionId;
                String sessionId2;
                InterfaceC1506120pBf bridgeRegistry;
                InterfaceC1506120pBf bridgeRegistry2;
                IBulletLifeCycleV2 iBulletLifeCycleV2;
                AbsBulletMonitorCallback monitorCallback;
                BulletRLContext resourceContext;
                BulletRLContext resourceContext2;
                BulletContext bulletContext;
                BulletRLContext resourceContext3;
                BulletRLContext resourceContext4;
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                BulletContext bulletContext2 = this.LIZ.getBulletContext();
                if (bulletContext2 != null && (resourceContext4 = bulletContext2.getResourceContext()) != null) {
                    resourceContext4.setResFrom(resourceInfo.getStatisticFrom());
                }
                if (LoaderUtil.INSTANCE.isNotNullOrEmpty(resourceInfo.getFilePath()) && (bulletContext = this.LIZ.getBulletContext()) != null && (resourceContext3 = bulletContext.getResourceContext()) != null) {
                    String filePath = resourceInfo.getFilePath();
                    Intrinsics.checkNotNull(filePath);
                    resourceContext3.LIZIZ = LoaderUtil.LIZJ(new File(filePath)) / 1024.0f;
                }
                BulletContext bulletContext3 = this.LIZ.getBulletContext();
                if (bulletContext3 != null && (resourceContext2 = bulletContext3.getResourceContext()) != null) {
                    resourceContext2.LIZJ = resourceInfo.getVersion();
                }
                BulletContext bulletContext4 = this.LIZ.getBulletContext();
                if (bulletContext4 != null && (resourceContext = bulletContext4.getResourceContext()) != null) {
                    resourceContext.LIZLLL = resourceInfo.isFromMemory();
                }
                BulletContext bulletContext5 = this.LIZ.getBulletContext();
                if (bulletContext5 != null && (monitorCallback = bulletContext5.getMonitorCallback()) != null) {
                    monitorCallback.onPrepareTemplateEnd();
                }
                BulletContext bulletContext6 = this.LIZ.getBulletContext();
                if (bulletContext6 != null) {
                    sessionId = bulletContext6.getSessionId();
                } else {
                    sessionId = null;
                }
                IContextProvider provider = C1509930pHo.LIZ(sessionId).getProvider(IBulletLifeCycleV2.class);
                if (provider != null && (iBulletLifeCycleV2 = (IBulletLifeCycleV2) provider.provideInstance()) != null) {
                    iBulletLifeCycleV2.loadTemplateReady(resourceInfo);
                }
                DefaultLynxDelegate defaultLynxDelegate = this.LIZ;
                defaultLynxDelegate.resourceInfo = resourceInfo;
                BulletContext bulletContext7 = defaultLynxDelegate.getBulletContext();
                if (bulletContext7 != null) {
                    sessionId2 = bulletContext7.getSessionId();
                } else {
                    sessionId2 = null;
                }
                ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(sessionId2);
                IPrefetchService iPrefetchService = (IPrefetchService) service.getService(IPrefetchService.class);
                if (iPrefetchService != null) {
                    DefaultLynxDelegate defaultLynxDelegate2 = this.LIZ;
                    Object objProvidePrefetchBridge$default = IPrefetchService.DefaultImpls.providePrefetchBridge$default(iPrefetchService, contextProviderFactoryLIZ, null, 2, null);
                    Intrinsics.checkNotNull(objProvidePrefetchBridge$default, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod");
                    IGenericBridgeMethod iGenericBridgeMethod = (IGenericBridgeMethod) objProvidePrefetchBridge$default;
                    if (!BulletContextKt.LIZJ(defaultLynxDelegate2.getBulletContext())) {
                        BulletContext bulletContext8 = defaultLynxDelegate2.getBulletContext();
                        if (bulletContext8 != null && (bridgeRegistry2 = bulletContext8.getBridgeRegistry()) != null) {
                            bridgeRegistry2.fQ(iGenericBridgeMethod);
                        }
                        BulletContext bulletContext9 = defaultLynxDelegate2.getBulletContext();
                        if (bulletContext9 != null && (bridgeRegistry = bulletContext9.getBridgeRegistry()) != null) {
                            Object objProvidePrefetchBridge = iPrefetchService.providePrefetchBridge(contextProviderFactoryLIZ, "bullet.prefetch");
                            Intrinsics.checkNotNull(objProvidePrefetchBridge, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod");
                            bridgeRegistry.fQ((IGenericBridgeMethod) objProvidePrefetchBridge);
                        }
                    }
                }
            }

            @Override // X.C1527310pjq
            public final void loadTemplateError(String url, Throwable th) {
                String sessionId;
                IBulletLifeCycleV2 iBulletLifeCycleV2;
                Intrinsics.checkNotNullParameter(url, "url");
                super.loadTemplateError(url, th);
                BulletContext bulletContext = this.LIZ.getBulletContext();
                if (bulletContext != null) {
                    sessionId = bulletContext.getSessionId();
                } else {
                    sessionId = null;
                }
                IContextProvider provider = C1509930pHo.LIZ(sessionId).getProvider(IBulletLifeCycleV2.class);
                if (provider != null && (iBulletLifeCycleV2 = (IBulletLifeCycleV2) provider.provideInstance()) != null) {
                    iBulletLifeCycleV2.loadTemplateError(th);
                }
            }

            @Override // X.C1527310pjq
            public final void afterReadTemplate(String url, byte[] lynxFile, IBulletLifeCycle listener) {
                AbsBulletMonitorCallback monitorCallback;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(lynxFile, "lynxFile");
                Intrinsics.checkNotNullParameter(listener, "listener");
                BulletContext bulletContext = this.LIZ.getBulletContext();
                if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
                    monitorCallback.LJIJI();
                }
                C1524880pfv argusAdapter = this.LIZ.getArgusAdapter();
                if (argusAdapter != null) {
                    argusAdapter.LIZ(this.LIZ.resourceInfo, "default");
                }
            }
        };
    }

    private final void putQueryItems(Map<String, Object> map, Uri uri) {
        Map<? extends String, ? extends Object> linkedHashMap;
        AbsBulletMonitorCallback monitorCallback;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext == null || (monitorCallback = bulletContext.getMonitorCallback()) == null || (linkedHashMap = monitorCallback.LIZ()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        String strValueOf = String.valueOf(linkedHashMap.get("containerInitTime"));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "input.queryParameterNames");
        for (String key : queryParameterNames) {
            Intrinsics.checkNotNullExpressionValue(key, "key");
            linkedHashMap2.put(key, uri.getQueryParameter(key));
        }
        linkedHashMap2.put("containerInitTime", strValueOf);
        map.put("queryItems", linkedHashMap2);
        map.putAll(linkedHashMap);
    }

    @Override // X.AbstractC1526910pjC
    public SchemaModelUnion parseSchema(String url, String sessionId) {
        ISchemaData iSchemaDataGenerateSchemaData;
        SchemaModelUnion schemaModelUnion;
        SchemaModelUnion schemaModelUnion2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext == null || (schemaModelUnion2 = bulletContext.getSchemaModelUnion()) == null || (iSchemaDataGenerateSchemaData = schemaModelUnion2.LIZ) == null) {
            SchemaService companion = SchemaService.Companion.getInstance();
            String bid = getService().getBid();
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
            iSchemaDataGenerateSchemaData = companion.generateSchemaData(bid, uri);
        }
        if (IConditionCallKt.enableMixLogic()) {
            generateSchemaModelOpt(iSchemaDataGenerateSchemaData);
        } else {
            generateSchemaModel(iSchemaDataGenerateSchemaData);
        }
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 == null || (schemaModelUnion = bulletContext2.getSchemaModelUnion()) == null) {
            SchemaService companion2 = SchemaService.Companion.getInstance();
            String bid2 = getService().getBid();
            Uri uri2 = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(url)");
            return new SchemaModelUnion(companion2.generateSchemaData(bid2, uri2));
        }
        return schemaModelUnion;
    }

    public final void onEvent(LynxView view, IEvent event) {
        String sessionId;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        String strValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        String bid = null;
        templateDataFromMap = null;
        TemplateData templateDataFromMap = null;
        if (Intrinsics.areEqual(event.getName(), "__updateData")) {
            Object params = event.getParams();
            if (params != null) {
                if (params instanceof CharSequence) {
                    strValueOf = String.valueOf(params);
                } else if (params instanceof JSONObject) {
                    strValueOf = String.valueOf(((JSONObject) params).put("bullet_update_type", 1));
                } else if (params instanceof JSONArray) {
                    strValueOf = String.valueOf(params);
                } else if (params instanceof ReadableMap) {
                    JsonConvertHelper.INSTANCE.getClass();
                    strValueOf = String.valueOf(JsonConvertHelper.LIZJ((ReadableMap) params).put("bullet_update_type", 1));
                } else {
                    if (!(params instanceof ReadableArray)) {
                        return;
                    }
                    JsonConvertHelper.INSTANCE.getClass();
                    strValueOf = String.valueOf(JsonConvertHelper.LIZIZ((ReadableArray) params));
                }
                if (strValueOf != null) {
                    view.updateData(strValueOf);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(event.getName(), "__updateGlobalProps") && this.rootPageGlobalProps != null) {
            Object params2 = event.getParams();
            if (params2 == null || !(params2 instanceof Map)) {
                return;
            }
            Map<?, ?> map = (Map) params2;
            if (map.isEmpty()) {
                return;
            }
            updateGlobalPropsByDiff(map);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> map2 = this.rootPageGlobalProps;
            Intrinsics.checkNotNull(map2);
            linkedHashMap.put("__globalProps", map2);
            linkedHashMap.put("bullet_update_type", 1);
            view.updateData(linkedHashMap);
            return;
        }
        if (Intrinsics.areEqual("__updateTemplateData", event.getName())) {
            Object params3 = event.getParams();
            if (params3 != null && (params3 instanceof LynxInitDataWrapper)) {
                LynxInitDataWrapper lynxInitDataWrapper = (LynxInitDataWrapper) params3;
                String str = lynxInitDataWrapper.LIZIZ;
                if (str != null) {
                    templateDataFromMap = TemplateData.fromString(str);
                    for (Map.Entry<String, Object> entry : lynxInitDataWrapper.getDataProxy().entrySet()) {
                        if (templateDataFromMap != null) {
                            templateDataFromMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else {
                    templateDataFromMap = TemplateData.fromMap(lynxInitDataWrapper.getDataProxy());
                }
                if (lynxInitDataWrapper.LIZ() && templateDataFromMap != null) {
                    templateDataFromMap.markReadOnly();
                }
                if (templateDataFromMap != null) {
                    templateDataFromMap.put("bullet_update_type", 1);
                }
            }
            view.updateData(templateDataFromMap);
            return;
        }
        String name = event.getName();
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        JSONObject jSONObject = new JSONObject();
        Object params4 = event.getParams();
        if (params4 != null) {
            if (!(params4 instanceof CharSequence) && !(params4 instanceof JSONObject) && !(params4 instanceof JSONArray)) {
                if (params4 instanceof JsonObject) {
                    try {
                        objCreateFailure2 = jSONObject.put("data", new JSONObject(params4.toString()));
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.im.def5", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("error", "JsonObject convert JSONObject error");
                        jSONObject.put("data", jSONObject2);
                    }
                    Result.m1865boximpl(objCreateFailure2);
                } else if (params4 instanceof JsonArray) {
                    try {
                        objCreateFailure3 = jSONObject.put("data", new JSONArray(params4.toString()));
                        Result.m1866constructorimpl(objCreateFailure3);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ly.im.def5", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure3 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure3);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure3) != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("error", "JsonArray convert JSONObject error");
                        jSONObject.put("data", jSONObject3);
                    }
                    Result.m1865boximpl(objCreateFailure3);
                } else if (params4 instanceof Map) {
                    try {
                        objCreateFailure4 = jSONObject.put("data", new JSONObject((Map) params4));
                        Result.m1866constructorimpl(objCreateFailure4);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.ie.bul.ly.im.def5", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure4 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure4);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure4) != null) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("error", "Map convert JSONObject error");
                        jSONObject.put("data", jSONObject4);
                    }
                    Result.m1865boximpl(objCreateFailure4);
                } else if (params4 instanceof ReadableMap) {
                    JsonConvertHelper.INSTANCE.getClass();
                    jSONObject.put("data", JsonConvertHelper.LIZJ((ReadableMap) params4));
                } else if (params4 instanceof ReadableArray) {
                    JsonConvertHelper.INSTANCE.getClass();
                    jSONObject.put("data", JsonConvertHelper.LIZIZ((ReadableArray) params4));
                } else {
                    jSONObject.put("data", new JSONObject());
                }
            } else {
                jSONObject.put("data", params4);
            }
        }
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext == null || (sessionId = bulletContext.getSessionId()) == null) {
            sessionId = "";
        }
        C1516850pSy c1516850pSy = new C1516850pSy(sessionId);
        jSONObject.put("containerID", c1516850pSy.LIZ);
        jSONObject.put("protocolVersion", c1516850pSy.LIZIZ);
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null) {
            bid = bulletContext2.getBid();
        }
        if (Intrinsics.areEqual(bid, "webcast")) {
            jSONObject.put("code", 1);
        }
        try {
            javaOnlyArray.pushMap(JsonConvertHelper.INSTANCE.jsonToReact(jSONObject));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.ie.bul.ly.im.def5", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error===>");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger.e("DefaultLynxDelegate", StringBuilderCache.release(sb), null, null);
        }
        view.sendGlobalEvent(name, javaOnlyArray);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultLynxDelegate(BaseBulletService service, IServiceToken context, String sessionId) {
        boolean zLIZJ;
        this(service, context);
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.annieXContainerSessionId = sessionId;
        BulletContext context2 = BulletContextManager.Companion.getInstance().getContext(sessionId);
        this.bulletContext = context2;
        if (context2 != null) {
            zLIZJ = BulletContextKt.LIZJ(context2);
        } else {
            zLIZJ = false;
        }
        this.useXBridge3 = zLIZJ;
    }

    private final void putStorageGlobalProps(Map<String, Object> map, Uri uri, Context context) {
        IGlobalPropsInjectService iGlobalPropsInjectService;
        Map map2;
        Map map3;
        if (context != null && (iGlobalPropsInjectService = (IGlobalPropsInjectService) StandardServiceManager.INSTANCE.get(IGlobalPropsInjectService.class)) != null) {
            Map<String, Object> storageValues = iGlobalPropsInjectService.getStorageValues(uri, context);
            if (storageValues != null && (map3 = MapsKt__MapsKt.toMap(storageValues)) != null) {
                map.put("bulletStorageValues", map3);
            }
            Map<String, Object> userDomainStorageValues = iGlobalPropsInjectService.getUserDomainStorageValues(uri, context);
            if (userDomainStorageValues != null && (map2 = MapsKt__MapsKt.toMap(userDomainStorageValues)) != null) {
                map.put("userDomainStorageValues", map2);
            }
        }
    }
}
