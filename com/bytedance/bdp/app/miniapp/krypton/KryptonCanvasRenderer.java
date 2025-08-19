package com.bytedance.bdp.app.miniapp.krypton;

import X.C1792160wd1;
import X.C1792250wdA;
import X.C1792990weM;
import X.InterfaceC1778670wHG;
import X.InterfaceC1792430wdS;
import X.SurfaceHolderC1792190wd4;
import X.TextureViewSurfaceTextureListenerC1778620wHB;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.logger.UnisusLoggerService;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonCamera;
import com.lynx.canvas.KryptonCameraService;
import com.lynx.canvas.KryptonDownStreamManager;
import com.lynx.canvas.KryptonEffectConfigService;
import com.lynx.canvas.KryptonFrameService;
import com.lynx.canvas.KryptonLoaderService;
import com.lynx.canvas.KryptonMediaRecorderService;
import com.lynx.canvas.KryptonPermissionService;
import com.lynx.canvas.KryptonService;
import com.lynx.canvas.KryptonSettingsService;
import com.lynx.canvas.KryptonVideoPlayer;
import com.lynx.canvas.KryptonVideoPlayerService;
import com.lynx.canvas.KryptonViewAdaptor;
import com.lynx.canvas.SurfaceScaleMode;
import com.module.effect_resource_downloader.EffectResourceDownloader;
import com.ss.android.agilelogger.ALog;
import com.tt.miniapp.business.ui.CanvasRenderEngineType;
import com.tt.miniapp.card.MiniAppCardService;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.component.nativeview.canvas.Canvas;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS23S0300100_35;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.ALambdaS9S0400100_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class KryptonCanvasRenderer extends AbsCanvasRenderer implements InterfaceC1792430wdS {
    public static final C1792250wdA LJIILLIIL = new C1792250wdA();
    public static final AtomicLong LJIIZILJ = new AtomicLong(233);
    public static volatile int LJIJ;
    public final BdpAppContext LIZ;
    public KryptonApp LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final Object LJ;
    public AbsCanvasRenderer.FirstFrameListener LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final ConcurrentHashMap<View, Long> LJIIIIZZ;
    public final ConcurrentHashMap<Long, Long> LJIIIZ;
    public final ConcurrentHashMap<View, View.OnTouchListener> LJIIJ;
    public final ConcurrentHashMap<View, KryptonViewAdaptor> LJIIJJI;
    public final ConcurrentHashMap<View, C1792160wd1> LJIIL;
    public final ConcurrentHashMap<View, Pair<Integer, Integer>> LJIILIIL;
    public final float LJIILJJIL;
    public boolean LJIILL;

    @Override // X.InterfaceC1792430wdS
    public final void doFrame() {
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void setCastScreenPreferredFPS(View relatedView, int i) {
        Intrinsics.checkNotNullParameter(relatedView, "relatedView");
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final CanvasRenderEngineType engineType() {
        return CanvasRenderEngineType.KRYPTON;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final boolean isEngineReady() {
        return this.LIZLLL;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void destroy() {
        KryptonApp kryptonApp = this.LIZIZ;
        if (kryptonApp != null) {
            kryptonApp.destroy();
        }
        this.LIZLLL = false;
        this.LIZIZ = null;
        getMAllCamera().clear();
        this.LJFF = null;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void resume() {
        ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).postOnJsc("MiniAppCard pause", new ALambdaS919S0100000_35(this, 91));
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void registerExtraService() {
        if (this.LJIILL) {
            try {
                EffectResourceDownloader.init(this.LIZ.getApplicationContext());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.kr.kry1", "registerExtraService", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EffectResourceDownloader init failed: ");
                sb.append(th);
                sb.append('.');
                BdpLogger.w("KryptonCanvas", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZJ() {
        Krypton.inst().registerLogger("miniApp", new Krypton.IKryptonJavaLogger() { // from class: X.0w2T
            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void d(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.d(str, str2);
                }
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void e(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.e(str, str2);
                }
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void i(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.i(str, str2);
                }
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void v(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.i(str, str2);
                }
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void w(String str, String str2) {
                if (str2 != null) {
                    BdpLogger.w(str, str2);
                }
            }
        });
        long aLogSimpleWriteFuncAddr = ALog.getALogSimpleWriteFuncAddr();
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusLoggerService.class);
        if (iUnisusService != null) {
            Krypton.inst().nativeRegisterLogger("miniApp", ((UnisusLoggerService) iUnisusService).getLoggerFuncPtr(aLogSimpleWriteFuncAddr));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UnisusLoggerService.class.getName());
            sb.append(" must register service before");
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void pause() {
        if (this.LIZ.getAppInfo().isLiveInteractTool() && (!((ForeBackgroundService) this.LIZ.getService(ForeBackgroundService.class)).isBackground() || ((MiniAppCardService) this.LIZ.getService(MiniAppCardService.class)).hasResumedCard())) {
            return;
        }
        ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).postOnJsc("MiniAppCard pause", new ALambdaS919S0100000_35(this, 90));
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void registerDefaultService() {
        KryptonApp kryptonApp = this.LIZIZ;
        if (kryptonApp != null) {
            kryptonApp.registerService(KryptonFrameService.class, (KryptonService) this.LJII.getValue());
        }
        KryptonApp kryptonApp2 = this.LIZIZ;
        if (kryptonApp2 != null) {
            final BdpAppContext bdpAppContext = this.LIZ;
            kryptonApp2.registerService(KryptonCameraService.class, new KryptonCameraService(bdpAppContext) { // from class: X.0wMU
                public final BdpAppContext LIZ;

                @Override // com.lynx.canvas.KryptonCameraService
                public final KryptonCamera createCamera() {
                    return new C1781890wMS(this.LIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
                    this.LIZ = bdpAppContext;
                }
            });
        }
        KryptonApp kryptonApp3 = this.LIZIZ;
        if (kryptonApp3 != null) {
            kryptonApp3.registerService(KryptonLoaderService.class, new KryptonLoaderServiceImpl(this.LIZ));
        }
        KryptonApp kryptonApp4 = this.LIZIZ;
        if (kryptonApp4 != null) {
            final BdpAppContext bdpAppContext2 = this.LIZ;
            kryptonApp4.registerService(KryptonPermissionService.class, new KryptonPermissionService(bdpAppContext2) { // from class: X.0wMW
                public final BdpAppContext LIZ;

                {
                    Intrinsics.checkNotNullParameter(bdpAppContext2, "appContext");
                    this.LIZ = bdpAppContext2;
                }

                @Override // com.lynx.canvas.KryptonPermissionService
                public final boolean requestGranted(List<KryptonPermissionService.PermissionType> list) {
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            int i = C1781940wMX.LIZ[((KryptonPermissionService.PermissionType) it.next()).ordinal()];
                            if (i != 1) {
                                if (i == 2 && !((AuthorizationService) this.LIZ.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.RECORD_AUDIO)) {
                                    return false;
                                }
                            } else if (!((AuthorizationService) this.LIZ.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.CAMERA)) {
                                return false;
                            }
                        }
                    }
                    return true;
                }

                @Override // com.lynx.canvas.KryptonPermissionService
                public final void requestPermission(List<KryptonPermissionService.PermissionType> list, final KryptonPermissionService.Responder responder) {
                    ArrayList arrayList = new ArrayList();
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            int i = C1781940wMX.LIZ[((KryptonPermissionService.PermissionType) it.next()).ordinal()];
                            if (i != 1) {
                                if (i == 2) {
                                    arrayList.add(MiniGamePermissions.RECORD_AUDIO);
                                }
                            } else {
                                arrayList.add(MiniGamePermissions.CAMERA);
                            }
                        }
                    }
                    AuthorizationService authorizationService = (AuthorizationService) this.LIZ.getService(AuthorizationService.class);
                    final AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
                    final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
                    authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, null), new AppAuthorizeCallback() { // from class: X.0JSh
                        @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                        public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            KryptonPermissionService.Responder responder2 = responder;
                            if (responder2 != null) {
                                responder2.onResponse(false);
                            }
                            AppPermissionResult data = result.getData();
                            if (data != null) {
                                AuthorizeEventManager authorizeEventManager2 = authorizeEventManager;
                                for (AppPermissionResult.ResultEntity resultEntity : data.authResult) {
                                    if (resultEntity.appAuthResult.isFirstAuth) {
                                        authorizeEventManager2.reportAppPermissionAuthDeny(resultEntity.permission.getPermissionId());
                                    }
                                }
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                        public final void onDenied(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            KryptonPermissionService.Responder responder2 = responder;
                            if (responder2 != null) {
                                responder2.onResponse(false);
                            }
                            List<AppPermissionResult.ResultEntity> list2 = result.authResult;
                            if (list2.isEmpty()) {
                                BdpLogger.logOrThrow("AppAuthorizeCallback", "authorize result is null");
                            }
                            AuthorizeEventManager authorizeEventManager2 = authorizeEventManager;
                            for (AppPermissionResult.ResultEntity resultEntity : list2) {
                                AppPermissionResult.AppAuthResult appAuthResult = resultEntity.appAuthResult;
                                if (appAuthResult.isFirstAuth) {
                                    if (appAuthResult.isGranted && !resultEntity.isGranted()) {
                                        authorizeEventManager2.reportAppPermissionSystemAuthDeny(resultEntity.permission.getPermissionId());
                                    } else {
                                        authorizeEventManager2.reportAppPermissionAuthDeny(resultEntity.permission.getPermissionId());
                                    }
                                }
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                        public final void onGranted(final AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator<T> it2 = result.authResult.iterator();
                            while (it2.hasNext()) {
                                String[] systemPermission = ((AppPermissionResult.ResultEntity) it2.next()).permission.getSystemPermission();
                                if (systemPermission != null) {
                                    CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, systemPermission);
                                }
                            }
                            if (linkedHashSet.isEmpty()) {
                                KryptonPermissionService.Responder responder2 = responder;
                                if (responder2 != null) {
                                    responder2.onResponse(true);
                                }
                                List<AppPermissionResult.ResultEntity> list2 = result.authResult;
                                AuthorizeEventManager authorizeEventManager2 = authorizeEventManager;
                                for (AppPermissionResult.ResultEntity resultEntity : list2) {
                                    if (resultEntity.appAuthResult.isFirstAuth) {
                                        authorizeEventManager2.reportAppPermissionSuccess(resultEntity.permission.getPermissionId());
                                    }
                                }
                                return;
                            }
                            AuthorizeManager authorizeManager2 = authorizeManager;
                            String permitToken = PrivacyTokenUtil.INSTANCE.getPermitToken("pe.a_c.engine");
                            final KryptonPermissionService.Responder responder3 = responder;
                            final AuthorizeEventManager authorizeEventManager3 = authorizeEventManager;
                            authorizeManager2.requestSystemPermission(permitToken, linkedHashSet, new AbsPermitListener() { // from class: X.0JSi
                                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                                public final void onGranted() {
                                    KryptonPermissionService.Responder responder4 = responder3;
                                    if (responder4 != null) {
                                        responder4.onResponse(true);
                                    }
                                    List<AppPermissionResult.ResultEntity> list3 = result.authResult;
                                    AuthorizeEventManager authorizeEventManager4 = authorizeEventManager3;
                                    for (AppPermissionResult.ResultEntity resultEntity2 : list3) {
                                        if (resultEntity2.appAuthResult.isFirstAuth) {
                                            authorizeEventManager4.reportAppPermissionSuccess(resultEntity2.permission.getPermissionId());
                                        }
                                    }
                                }

                                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                                public final void onDenied(List<PermitResult> permissions) {
                                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                                    KryptonPermissionService.Responder responder4 = responder3;
                                    if (responder4 != null) {
                                        responder4.onResponse(false);
                                    }
                                    List<AppPermissionResult.ResultEntity> list3 = result.authResult;
                                    AuthorizeEventManager authorizeEventManager4 = authorizeEventManager3;
                                    for (AppPermissionResult.ResultEntity resultEntity2 : list3) {
                                        if (resultEntity2.appAuthResult.isFirstAuth) {
                                            authorizeEventManager4.reportAppPermissionSystemAuthDeny(resultEntity2.permission.getPermissionId());
                                        }
                                    }
                                }
                            });
                        }
                    }, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.a_c.engine"));
                }
            });
        }
        KryptonApp kryptonApp5 = this.LIZIZ;
        if (kryptonApp5 != null) {
            final BdpAppContext bdpAppContext3 = this.LIZ;
            kryptonApp5.registerService(KryptonVideoPlayerService.class, new KryptonVideoPlayerService(bdpAppContext3) { // from class: X.0wd7
                public final BdpAppContext LIZ;

                @Override // com.lynx.canvas.KryptonVideoPlayerService
                public final KryptonVideoPlayer createVideoPlayer(Map<String, String> map) {
                    return new C1795580wiX(this.LIZ, map);
                }

                {
                    Intrinsics.checkNotNullParameter(bdpAppContext3, "appContext");
                    this.LIZ = bdpAppContext3;
                }
            });
        }
        KryptonApp kryptonApp6 = this.LIZIZ;
        if (kryptonApp6 != null) {
            final BdpAppContext bdpAppContext4 = this.LIZ;
            kryptonApp6.registerService(KryptonEffectConfigService.class, new KryptonEffectConfigService(bdpAppContext4) { // from class: X.0wd2
                public final BdpAppContext LIZ;

                @Override // com.lynx.canvas.KryptonEffectConfigService
                public final String accessKey() {
                    return "68d32050064f11e891efe7cc07299bc5";
                }

                @Override // com.lynx.canvas.KryptonEffectConfigService
                public final String effectHost() {
                    return "https://effect.snssdk.com/";
                }

                @Override // com.lynx.canvas.KryptonEffectConfigService
                public final String effectResourcePath() {
                    return "https://lf3-developer.bytemastatic.com/obj/developer/misc/EffectFaceResource.zip";
                }

                @Override // com.lynx.canvas.KryptonEffectConfigService
                public final String appID() {
                    String appId = this.LIZ.getAppInfo().getAppId();
                    if (appId == null) {
                        return "";
                    }
                    return appId;
                }

                {
                    Intrinsics.checkNotNullParameter(bdpAppContext4, "appContext");
                    this.LIZ = bdpAppContext4;
                }
            });
        }
        KryptonApp kryptonApp7 = this.LIZIZ;
        if (kryptonApp7 != null) {
            kryptonApp7.registerService(KryptonMediaRecorderService.class, new C1792990weM(this.LIZ));
        }
        KryptonApp kryptonApp8 = this.LIZIZ;
        if (kryptonApp8 != null) {
            final BdpAppContext bdpAppContext5 = this.LIZ;
            kryptonApp8.registerService(KryptonSettingsService.class, new KryptonSettingsService(bdpAppContext5) { // from class: X.0I2b
                public final BdpAppContext LIZ;

                @Override // com.lynx.canvas.KryptonSettingsService
                public final boolean booleanValueForKey(String str, boolean z) {
                    return z;
                }

                @Override // com.lynx.canvas.KryptonSettingsService
                public final double doubleValueForKey(String str, double d) {
                    return d;
                }

                @Override // com.lynx.canvas.KryptonSettingsService
                public final int integerValueForKey(String str, int i) {
                    return i;
                }

                @Override // com.lynx.canvas.KryptonSettingsService
                public final String stringValueForKey(String str, String str2) {
                    return str2 == null ? "" : str2;
                }

                {
                    Intrinsics.checkNotNullParameter(bdpAppContext5, "appContext");
                    this.LIZ = bdpAppContext5;
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
                @Override // com.lynx.canvas.KryptonSettingsService
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object objectValueForKey(java.lang.String r16, java.lang.Object r17) {
                    /*
                        Method dump skipped, instructions count: 252
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C464180I2b.objectValueForKey(java.lang.String, java.lang.Object):java.lang.Object");
                }
            });
        }
    }

    public final synchronized void LIZIZ() {
        if (this.LIZJ) {
            BdpLogger.i("KryptonCanvas", "Libraries has already been loaded before. Success is not guaranteed.");
            return;
        }
        this.LIZJ = true;
        BdpLogger.i("KryptonCanvas", "loadKryptonSo start");
        try {
            Krypton.inst().loadLibrary("lynx", true);
            Krypton.inst().loadLibrary("krypton", true);
            Krypton.inst().loadLibrary("krypton_aurum", true);
            Krypton.inst().loadLibrary("krypton_audioeffect", true);
            Krypton.inst().loadLibrary("krypton_ogg", true);
            Krypton.inst().loadLibrary("krypton_live", true);
            BdpLogger.i("KryptonCanvas", "After load all libraries. Success is not guaranteed.");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.kr.kry1", "lolibifnee", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load library failed ");
            sb.append(th);
            sb.append('.');
            BdpLogger.e("KryptonCanvas", StringBuilderCache.release(sb));
        }
        try {
            Krypton.inst().loadLibrary("krypton_vecamera", true);
            BdpLogger.i("KryptonCanvas", "After load VECamera related libraries.");
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.kr.kry1", "lolibifnee", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Load VECamera related libraries failed ");
            sb2.append(th2);
            sb2.append('.');
            BdpLogger.w("KryptonCanvas", StringBuilderCache.release(sb2));
        }
        try {
            Krypton.inst().loadLibrary("effect", true);
            Krypton.inst().loadLibrary("efder", true);
            Krypton.inst().loadLibrary("bytenn_napi", true);
            this.LJIILL = true;
            BdpLogger.i("KryptonCanvas", "After load byteNN related libraries.");
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.bd.ap.m.kr.kry1", "lolibifnee", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Load byteNN related libraries failed ");
            sb3.append(th3);
            sb3.append('.');
            BdpLogger.w("KryptonCanvas", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final TextureView createEmbedModeView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new TextureView(context);
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final TextureView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ();
        TextureViewSurfaceTextureListenerC1778620wHB textureViewSurfaceTextureListenerC1778620wHB = new TextureViewSurfaceTextureListenerC1778620wHB(context);
        BdpLogger.i("KryptonCanvas", "call create UICanvasView");
        return textureViewSurfaceTextureListenerC1778620wHB;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void onSurfaceCreated(View view) {
        SurfaceHolderC1792190wd4 surfaceHolderC1792190wd4;
        SurfaceHolder.Callback callback;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onSurfaceCreated(view);
        C1792160wd1 c1792160wd1 = this.LJIIL.get(view);
        if (c1792160wd1 != null && (callback = (surfaceHolderC1792190wd4 = c1792160wd1.LJFF).LIZ) != null) {
            callback.surfaceCreated(surfaceHolderC1792190wd4);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void init(AbsCanvasRenderer.OnInitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ();
        Chain<N> map = ((JsRuntimeService) this.LJI.getValue()).loadJsRuntime().map(new ALambdaS611S0200000_35(this, listener, 2));
        final ALambdaS972S0100000_35 aLambdaS972S0100000_35 = new ALambdaS972S0100000_35(listener, 5);
        map.catchJava(Exception.class, new ICnCall() { // from class: X.0Ho9
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS972S0100000_35;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void onSurfaceDestroyed(View view) {
        SurfaceHolderC1792190wd4 surfaceHolderC1792190wd4;
        SurfaceHolder.Callback callback;
        Intrinsics.checkNotNullParameter(view, "view");
        BdpLogger.i("KryptonCanvas", "onSurfaceDestroyed, notify to krypton");
        super.onSurfaceDestroyed(view);
        C1792160wd1 c1792160wd1 = this.LJIIL.get(view);
        if (c1792160wd1 != null && (callback = (surfaceHolderC1792190wd4 = c1792160wd1.LJFF).LIZ) != null) {
            callback.surfaceDestroyed(surfaceHolderC1792190wd4);
        }
    }

    public KryptonCanvasRenderer(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LJ = new Object();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 88));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 87));
        this.LJIIIIZZ = new ConcurrentHashMap<>();
        this.LJIIIZ = new ConcurrentHashMap<>();
        this.LJIIJ = new ConcurrentHashMap<>();
        this.LJIIJJI = new ConcurrentHashMap<>();
        this.LJIIL = new ConcurrentHashMap<>();
        this.LJIILIIL = new ConcurrentHashMap<>();
        Object systemService = appContext.getApplicationContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        this.LJIILJJIL = displayMetrics.density;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void removeExtraSurface(View relatedView) {
        Intrinsics.checkNotNullParameter(relatedView, "relatedView");
        Long l = this.LJIIIIZZ.get(relatedView);
        if (l == null) {
            BdpLogger.e("KryptonCanvas", "Invalid view for removeExtraSurface");
            return;
        }
        Long l2 = this.LJIIIZ.get(l);
        if (l2 == null) {
            return;
        }
        long jLongValue = l2.longValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeExtraSurface surfaceId=");
        sb.append(jLongValue);
        BdpLogger.i("KryptonCanvas", StringBuilderCache.release(sb));
        KryptonApp kryptonApp = this.LIZIZ;
        if (kryptonApp != null) {
            this.LJIIIZ.remove(l);
            KryptonDownStreamManager.getInstance().removeDownStreamSurface(kryptonApp, l.toString(), jLongValue);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void setFirstFrameListener(View view, AbsCanvasRenderer.FirstFrameListener firstFrameListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJFF = firstFrameListener;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void dispatchTouch(View view, MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        View.OnTouchListener onTouchListener2 = this.LJIIJ.get(view);
        if (onTouchListener2 != null) {
            onTouchListener2.onTouch(view, motionEvent);
        }
        C1792160wd1 c1792160wd1 = this.LJIIL.get(view);
        if (c1792160wd1 != null && (onTouchListener = c1792160wd1.LIZJ) != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0wd1, java.lang.Object] */
    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void addView(final TextureView view, final Canvas.AddViewResultListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (view instanceof TextureViewSurfaceTextureListenerC1778620wHB) {
            BdpLogger.i("KryptonCanvas", "call addView with UICanvasView");
        } else {
            ?? c1792160wd1 = new C1792160wd1(this.LJIILJJIL, view);
            objectRef.element = c1792160wd1;
            this.LJIIL.put(view, c1792160wd1);
            view.setOpaque(false);
            view.setClickable(true);
        }
        final long jIncrementAndGet = LJIIZILJ.incrementAndGet();
        this.LJIIIIZZ.put(view, Long.valueOf(jIncrementAndGet));
        BdpLogger.i("KryptonCanvas", "Call addView");
        if (this.LIZLLL) {
            ((JsRuntimeService) this.LJI.getValue()).postOnJsc("createKryptonViewCanvas 1", new ALambdaS9S0400100_35(jIncrementAndGet, view, this, objectRef, listener, 0));
        } else {
            init(new AbsCanvasRenderer.OnInitListener() { // from class: com.bytedance.bdp.app.miniapp.krypton.KryptonCanvasRenderer.addView.2
                @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
                public final void onSuccess() {
                    ((JsRuntimeService) this.LJI.getValue()).postOnJsc("createKryptonViewCanvas 2", new ALambdaS9S0400100_35(jIncrementAndGet, view, this, objectRef, listener, 1));
                }

                @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
                public final void onFail(Exception reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    listener.onFailed(reason);
                }
            });
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void removeView(View view, AbsCanvasRenderer.RemoveResultListener removeResultListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        onSurfaceDestroyed(view);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call removeView with view = ");
        sb.append(view);
        BdpLogger.i("KryptonCanvas", StringBuilderCache.release(sb));
        this.LJIIIIZZ.remove(view);
        this.LJIIJ.remove(view);
        KryptonViewAdaptor kryptonViewAdaptor = this.LJIIJJI.get(view);
        if (kryptonViewAdaptor != null) {
            kryptonViewAdaptor.LIZJ.LIZIZ();
        }
        this.LJIIJJI.remove(view);
        this.LJIIL.remove(view);
        this.LJIIJ.remove(view);
        this.LJIILIIL.remove(view);
        if (view instanceof TextureViewSurfaceTextureListenerC1778620wHB) {
            ((TextureViewSurfaceTextureListenerC1778620wHB) view).LIZ();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void onSurfaceChanged(View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onSurfaceChanged(view, i, i2);
        C1792160wd1 c1792160wd1 = this.LJIIL.get(view);
        if (c1792160wd1 != null) {
            c1792160wd1.LIZLLL = i;
            c1792160wd1.LJ = i2;
            SurfaceHolderC1792190wd4 surfaceHolderC1792190wd4 = c1792160wd1.LJFF;
            SurfaceHolder.Callback callback = surfaceHolderC1792190wd4.LIZ;
            if (callback != null) {
                callback.surfaceChanged(surfaceHolderC1792190wd4, 1, i, i2);
            }
        }
    }

    public final KryptonViewAdaptor LIZ(final View view, int i, int i2, final SurfaceHolder surfaceHolder, final float f) {
        this.LJIILIIL.put(view, new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
        KryptonViewAdaptor kryptonViewAdaptor = KryptonViewAdaptor.LIZ(new InterfaceC1778670wHG() { // from class: X.0ZSS
            @Override // X.InterfaceC1778670wHG
            public final float getDensity() {
                return f;
            }

            @Override // X.InterfaceC1778670wHG
            public final SurfaceHolder getHolder() {
                return surfaceHolder;
            }

            @Override // X.InterfaceC1778670wHG
            public final int getHeight() {
                Pair<Integer, Integer> pair = this.LIZ.LJIILIIL.get(view);
                if (pair != null) {
                    return pair.getSecond().intValue();
                }
                return 0;
            }

            @Override // X.InterfaceC1778670wHG
            public final int getWidth() {
                Pair<Integer, Integer> pair = this.LIZ.LJIILIIL.get(view);
                if (pair != null) {
                    return pair.getFirst().intValue();
                }
                return 0;
            }

            @Override // X.InterfaceC1778670wHG
            public final void LIZ(ViewOnTouchListenerC1778660wHF viewOnTouchListenerC1778660wHF) {
                this.LIZ.LJIIJ.put(view, viewOnTouchListenerC1778660wHF);
            }
        }, SurfaceScaleMode.SCALE_TO_CENTER);
        this.LJIIJJI.put(view, kryptonViewAdaptor);
        Intrinsics.checkNotNullExpressionValue(kryptonViewAdaptor, "kryptonViewAdaptor");
        return kryptonViewAdaptor;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final View addViewWithSurfaceHolder(final SurfaceHolder holder, final int i, final int i2, final float f, final Canvas.AddViewResultListener listener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final View view = new View(BdpBaseApp.getApplication());
        final long jIncrementAndGet = LJIIZILJ.incrementAndGet();
        this.LJIIIIZZ.put(view, Long.valueOf(jIncrementAndGet));
        if (this.LIZLLL) {
            ((JsRuntimeService) this.LJI.getValue()).postOnJsc("createKryptonViewCanvas 1", new ALambdaS23S0300100_35(jIncrementAndGet, this, listener, LIZ(view, i, i2, holder, f), 0));
            return view;
        }
        init(new AbsCanvasRenderer.OnInitListener() { // from class: com.bytedance.bdp.app.miniapp.krypton.KryptonCanvasRenderer.addViewWithSurfaceHolder.2
            @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
            public final void onSuccess() {
                ((JsRuntimeService) KryptonCanvasRenderer.this.LJI.getValue()).postOnJsc("createKryptonViewCanvas 2", new ALambdaS23S0300100_35(jIncrementAndGet, KryptonCanvasRenderer.this, listener, KryptonCanvasRenderer.this.LIZ(view, i, i2, holder, f), 1));
            }

            @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
            public final void onFail(Exception reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                listener.onFailed(reason);
            }
        });
        return view;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void notifyLayoutUpdate(View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#notifyLayoutUpdate width = ");
        sb.append(i3);
        sb.append(", height = ");
        sb.append(i4);
        BdpLogger.i("KryptonCanvas", StringBuilderCache.release(sb));
        this.LJIILIIL.put(view, new Pair<>(Integer.valueOf(i3 - i), Integer.valueOf(i4 - i2)));
        KryptonViewAdaptor kryptonViewAdaptor = this.LJIIJJI.get(view);
        if (kryptonViewAdaptor != null) {
            kryptonViewAdaptor.notifyLayoutUpdate(new Rect(i, i2, i3, i4));
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public final void addExtraSurfaceToBlit(View relatedView, Surface surface, int i, int i2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(relatedView, "relatedView");
        Intrinsics.checkNotNullParameter(surface, "surface");
        Long l = this.LJIIIIZZ.get(relatedView);
        if (l == null) {
            BdpLogger.e("KryptonCanvas", "Invalid view for addExtraSurfaceToBlit");
            return;
        }
        KryptonApp kryptonApp = this.LIZIZ;
        if (kryptonApp != null) {
            Long l2 = this.LJIIIZ.get(l);
            if (l2 != null) {
                KryptonDownStreamManager.getInstance().removeDownStreamSurface(kryptonApp, l.toString(), l2.longValue());
            }
            if (i3 > 0) {
                i4 = i3;
            } else {
                i4 = 0;
            }
            KryptonDownStreamManager kryptonDownStreamManager = KryptonDownStreamManager.getInstance();
            String string = l.toString();
            SurfaceScaleMode surfaceScaleMode = SurfaceScaleMode.SCALE_TO_CENTER;
            kryptonDownStreamManager.getClass();
            long jLIZ = KryptonDownStreamManager.LIZ(kryptonApp, string, surface, i, i2, surfaceScaleMode, null, i3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addExtraSurfaceToBlit addedSurfaceId=");
            sb.append(jLIZ);
            sb.append(" surface=");
            sb.append(surface);
            sb.append(", targetFps=");
            sb.append(i4);
            BdpLogger.i("KryptonCanvas", StringBuilderCache.release(sb));
            this.LJIIIZ.put(l, Long.valueOf(jLIZ));
        }
    }
}
