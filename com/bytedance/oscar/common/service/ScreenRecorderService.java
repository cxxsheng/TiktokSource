package com.bytedance.oscar.common.service;

import X.C0WE9;
import X.C0WNU;
import X.C2220921BpP;
import X.C629820OgL;
import X.C823920WDr;
import X.C857790XeA;
import X.InterfaceC857810XeC;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.Surface;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.screen.ScreenUtils;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.oscar.filecache.service.FileCacheService;
import com.bytedance.oscar.filecache.strategy.TriggerType;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes43.dex */
public final class ScreenRecorderService extends Service {
    public static final C0WE9 Companion = new Object() { // from class: X.0WE9
    };
    public static boolean isRecord;
    public static C629820OgL recorder;
    public static Intent resultData;

    /* renamed from: com_bytedance_oscar_common_service_ScreenRecorderService_-613902643_android_media_projection_MediaProjectionManager_getMediaProjection, reason: not valid java name */
    public static MediaProjection m607x3ad23046(MediaProjectionManager mediaProjectionManager, int i, Intent intent) {
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager)) {
            return mediaProjectionManager.getMediaProjection(i, intent);
        }
        Object[] objArr = {Integer.valueOf(i), intent};
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager, objArr)) {
            return mediaProjectionManager.getMediaProjection(i, intent);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
        extraInfo.setHashTokenValue(-613902643);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
        return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(i, intent);
    }

    public static void com_bytedance_oscar_common_service_ScreenRecorderService_1032716786_android_hardware_display_VirtualDisplay_release(VirtualDisplay virtualDisplay) {
        if (HeliosOptimize.shouldSkip(102103, virtualDisplay)) {
            virtualDisplay.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102103, virtualDisplay, objArr)) {
            virtualDisplay.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1032716786);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102103, "android/hardware/display/VirtualDisplay", BuildConfig.BUILD_TYPE, virtualDisplay, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        virtualDisplay.release();
    }

    public static VirtualDisplay com_bytedance_oscar_common_service_ScreenRecorderService_1032716786_android_media_projection_MediaProjection_createVirtualDisplay(MediaProjection mediaProjection, String str, int i, int i2, int i3, int i4, Surface surface, VirtualDisplay.Callback callback, Handler handler) {
        if (HeliosOptimize.shouldSkip(102107, mediaProjection)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), surface, callback, handler};
        if (HeliosOptimize.shouldSkip(102107, mediaProjection, objArr)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;IIIILandroid/view/Surface;Landroid/hardware/display/VirtualDisplay$Callback;Landroid/os/Handler;)Landroid/hardware/display/VirtualDisplay;");
        extraInfo.setHashTokenValue(1032716786);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102107, "android/media/projection/MediaProjection", "createVirtualDisplay", mediaProjection, objArr, "android.hardware.display.VirtualDisplay", extraInfo);
        return resultPreInvoke.isIntercept() ? (VirtualDisplay) resultPreInvoke.getReturnValue() : mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_oscar_common_service_ScreenRecorderService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_oscar_common_service_ScreenRecorderService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_bytedance_oscar_common_service_ScreenRecorderService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    private final void stopRecordingService() {
        C629820OgL c629820OgL = recorder;
        if (c629820OgL != null) {
            c629820OgL.LJII = true;
        }
        isRecord = false;
        LLog.LIZIZ("ScreenRecorderService", "录屏服务已停止", new Object[0]);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ");
        sb.append(ThreadMethodProxy.currentThread());
        LLog.LIZIZ("ScreenRecorderService", StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // android.app.Service
    public void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy [");
        sb.append(this);
        sb.append("] ");
        sb.append(ThreadMethodProxy.currentThread());
        LLog.LIZIZ("ScreenRecorderService", StringBuilderCache.release(sb), new Object[0]);
        stopRecordingService();
        stopForeground(true);
        super.onDestroy();
    }

    private final void createNotificationChannel() {
        Notification.Builder builder = new Notification.Builder(getApplicationContext());
        builder.setContentIntent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this, 0, new Intent(this, (Class<?>) ScreenRecorderActivity.class), 67108864)).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f084b1c)).setSmallIcon(R.drawable.__res_0x7f084b1c).setContentText("正在获取屏幕流......").setWhen(System.currentTimeMillis());
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setChannelId("notification_id");
            Object systemService = getSystemService("notification");
            if (systemService != null) {
                ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("notification_id", "notification_name", 3));
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
            }
        }
        Notification notificationBuild = builder.build();
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "builder.build()");
        notificationBuild.defaults = 1;
        LLog.LIZIZ("ScreenRecorderService", "createNotificationChannel", new Object[0]);
        startForeground(32, notificationBuild);
    }

    private final void initRunningTipNotification() {
        Notification.Builder builder = new Notification.Builder(this, "running");
        builder.setContentText("录屏运行中");
        Object systemService = getSystemService("notification");
        if (systemService != null) {
            ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("running", "显示录屏状态", 3));
            builder.setChannelId("running");
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(32, builder.build());
                return;
            } else {
                startForeground(100, builder.build());
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
    }

    private final MediaProjection getMediaProjection() {
        if (resultData == null) {
            C823920WDr.LIZ("录屏服务未初始化！");
            return null;
        }
        try {
            Object systemService = getSystemService("media_projection");
            if (systemService != null) {
                MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) systemService;
                Intent intent = resultData;
                if (intent == null) {
                    Intrinsics.throwNpe();
                }
                MediaProjection mediaProjectionM607x3ad23046 = m607x3ad23046(mediaProjectionManager, -1, intent);
                if (mediaProjectionM607x3ad23046 != null) {
                    MediaProjection.Callback callback = new MediaProjection.Callback() { // from class: X.1Be3
                        @Override // android.media.projection.MediaProjection.Callback
                        public final void onStop() {
                            super.onStop();
                            LLog.LIZIZ("ScreenRecorderService", "MediaProjectionStopCallback 录屏结束", new Object[0]);
                        }
                    };
                    Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
                    C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, true);
                    QmiHandler.setName2(c0wnu, "ScreenRecorderService_getMediaProjection");
                    mediaProjectionM607x3ad23046.registerCallback(callback, c0wnu);
                    return mediaProjectionM607x3ad23046;
                }
                return mediaProjectionM607x3ad23046;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.os.com.se.ScreenRecorderService", "getMediaProjection", "java/lang/IllegalStateException", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("ScreenRecorderService", e, "getMediaProjection raise IllegalStateException", new Object[0]);
            return null;
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.os.com.se.ScreenRecorderService", "getMediaProjection", "java/lang/NullPointerException", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("ScreenRecorderService", e2, "getMediaProjection raise NullPointerException", new Object[0]);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.se.ScreenRecorderService", "getMediaProjection", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("ScreenRecorderService", th, "getMediaProjection failed", new Object[0]);
            return null;
        }
    }

    private final void handleStartCommand() {
        File fileLIZ;
        LLog.LIZIZ("ScreenRecorderService", "处理开始命令", new Object[0]);
        InterfaceC857810XeC interfaceC857810XeCLIZ = FileCacheService.LIZ(FileCacheService.LJI, "screen_recorder", C2220921BpP.LIZIZ(TriggerType.BOTH, 1, false, 12));
        FileExtensionKt.LIZ(interfaceC857810XeCLIZ.toFile());
        StringBuilder sb = StringBuilderCache.get();
        LLog.LJIIIZ.getClass();
        sb.append(LLog.LIZJ.LIZ(System.currentTimeMillis()));
        sb.append(".mp4");
        try {
            fileLIZ = C857790XeA.LIZ(interfaceC857810XeCLIZ, StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.filecache.ext1.CacheDirExtensionKt", "safelyObtain", "java/lang/Throwable", ProfileManager.VERSION);
            FileCacheService.LJI.getClass();
            if (FileCacheService.LJFF) {
                th.getMessage();
            }
            fileLIZ = null;
        }
        if (fileLIZ == null) {
            Intrinsics.throwNpe();
        }
        String savePath = fileLIZ.getAbsolutePath();
        int[] iArrLIZLLL = ScreenUtils.LIZLLL();
        MediaProjection mediaProjection = getMediaProjection();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = iArrLIZLLL[0];
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = iArrLIZLLL[1];
        int i = intRef.element;
        if (i % 2 == 1) {
            intRef.element = i - 1;
        }
        int i2 = intRef2.element;
        if (i2 % 2 == 1) {
            intRef2.element = i2 - 1;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("w=");
        sb2.append(intRef.element);
        sb2.append(",h=");
        sb2.append(intRef2.element);
        LLog.LIZJ("ScreenRecorderService", StringBuilderCache.release(sb2), new Object[0]);
        Intrinsics.checkExpressionValueIsNotNull(savePath, "savePath");
        recorder = new C629820OgL(mediaProjection, savePath);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(intRef, intRef2, null), 3, null);
    }

    @DebugMetadata(c = "com.bytedance.oscar.common.service.ScreenRecorderService$handleStartCommand$1", f = "ScreenRecorderService.kt", i = {0, 0}, l = {178}, m = "invokeSuspend", n = {"$this$launch", "tr"}, s = {"L$0", "L$1"})
    /* renamed from: com.bytedance.oscar.common.service.ScreenRecorderService$handleStartCommand$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.IntRef $h;
        public final /* synthetic */ Ref.IntRef $w;
        public Object L$0;
        public Object L$1;
        public int label;
        public CoroutineScope p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.IntRef intRef, Ref.IntRef intRef2, Continuation continuation) {
            super(2, continuation);
            this.$w = intRef;
            this.$h = intRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$w, this.$h, continuation);
            anonymousClass1.p$ = (CoroutineScope) obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.oscar.common.service.ScreenRecorderService$handleStartCommand$1$1", f = "ScreenRecorderService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.oscar.common.service.ScreenRecorderService$handleStartCommand$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public CoroutineScope p$;

            public C01091(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01091 c01091 = new C01091(continuation);
                c01091.p$ = (CoroutineScope) obj;
                return c01091;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    C823920WDr.LIZ("录屏开启失败");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = this.p$;
                try {
                    ScreenRecorderService.isRecord = true;
                    C629820OgL c629820OgL = ScreenRecorderService.recorder;
                    if (c629820OgL != null) {
                        c629820OgL.LJ(this.$w.element, this.$h.element, 0);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.com.se.ScreenRecorderService$handleStartCommand$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    LLog.LJIIIZ.getClass();
                    LLog.LJFF("ScreenRecorderService", th, "录屏开启失败", new Object[0]);
                    C629820OgL c629820OgL2 = ScreenRecorderService.recorder;
                    if (c629820OgL2 != null) {
                        c629820OgL2.LJII = true;
                    }
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C01091 c01091 = new C01091(null);
                    this.L$0 = coroutineScope;
                    this.L$1 = th;
                    this.label = 1;
                    if (BuildersKt.withContext(main, c01091, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind ");
        sb.append(ThreadMethodProxy.currentThread());
        LLog.LIZIZ("ScreenRecorderService", StringBuilderCache.release(sb), new Object[0]);
        return null;
    }

    public static void com_bytedance_oscar_common_service_ScreenRecorderService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(ScreenRecorderService screenRecorderService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        screenRecorderService.com_bytedance_oscar_common_service_ScreenRecorderService__attachBaseContext$___twin___(context);
    }

    private final Bitmap takeScreenshot(MediaProjection mediaProjection, Point point) {
        ImageReader imageReaderNewInstance = ImageReader.newInstance(point.x, point.y, 4, 2);
        Intrinsics.checkExpressionValueIsNotNull(imageReaderNewInstance, "ImageReader.newInstance(…, ImageFormat.RGB_565, 2)");
        int i = point.x;
        int i2 = point.y;
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        Intrinsics.checkExpressionValueIsNotNull(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "Resources.getSystem()");
        VirtualDisplay virtualDisplayCom_bytedance_oscar_common_service_ScreenRecorderService_1032716786_android_media_projection_MediaProjection_createVirtualDisplay = com_bytedance_oscar_common_service_ScreenRecorderService_1032716786_android_media_projection_MediaProjection_createVirtualDisplay(mediaProjection, "screenshot", i, i2, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics().densityDpi, 16, imageReaderNewInstance.getSurface(), null, null);
        if (virtualDisplayCom_bytedance_oscar_common_service_ScreenRecorderService_1032716786_android_media_projection_MediaProjection_createVirtualDisplay == null) {
            return null;
        }
        Image image = imageReaderNewInstance.acquireLatestImage();
        Intrinsics.checkExpressionValueIsNotNull(image, "image");
        Image.Plane[] planes = image.getPlanes();
        Image.Plane plane = planes[0];
        Intrinsics.checkExpressionValueIsNotNull(plane, "planes[0]");
        ByteBuffer buffer = plane.getBuffer();
        Image.Plane plane2 = planes[0];
        Intrinsics.checkExpressionValueIsNotNull(plane2, "planes[0]");
        int pixelStride = plane2.getPixelStride();
        Image.Plane plane3 = planes[0];
        Intrinsics.checkExpressionValueIsNotNull(plane3, "planes[0]");
        int rowStride = plane3.getRowStride();
        int i3 = point.x;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3 + ((rowStride - (pixelStride * i3)) / pixelStride), point.y, Bitmap.Config.RGB_565);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(buffer);
        image.close();
        com_bytedance_oscar_common_service_ScreenRecorderService_1032716786_android_hardware_display_VirtualDisplay_release(virtualDisplayCom_bytedance_oscar_common_service_ScreenRecorderService_1032716786_android_media_projection_MediaProjection_createVirtualDisplay);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public int com_bytedance_oscar_common_service_ScreenRecorderService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        LLog lLog = LLog.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartCommand flags:");
        sb.append(i);
        sb.append(", startId:");
        sb.append(i2);
        sb.append(" [");
        sb.append(this);
        sb.append("] ");
        sb.append(ThreadMethodProxy.currentThread());
        lLog.getClass();
        LLog.LJ("ScreenRecorderService", StringBuilderCache.release(sb), new Object[0]);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "applicationContext");
        if (applicationContext.getApplicationInfo().targetSdkVersion < 34 || Build.VERSION.SDK_INT < 34 || NotificationManagerCompat.from(this).areNotificationsEnabled()) {
            createNotificationChannel();
        }
        resultData = (Intent) intent.getParcelableExtra("result_data");
        if (!isRecord) {
            handleStartCommand();
            return 2;
        }
        C823920WDr.LIZ("录制已开启");
        return 2;
    }

    public static int com_bytedance_oscar_common_service_ScreenRecorderService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(ScreenRecorderService screenRecorderService, Intent intent, int i, int i2) {
        int iCom_bytedance_oscar_common_service_ScreenRecorderService__onStartCommand$___twin___ = screenRecorderService.com_bytedance_oscar_common_service_ScreenRecorderService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(ScreenRecorderService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ScreenRecorderService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(ScreenRecorderService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_oscar_common_service_ScreenRecorderService__onStartCommand$___twin___;
    }
}
