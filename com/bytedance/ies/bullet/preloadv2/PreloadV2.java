package com.bytedance.ies.bullet.preloadv2;

import X.C1528610plw;
import X.C1530230poY;
import X.C1530250poa;
import X.C1530260pob;
import X.C1530400pop;
import X.C1530410poq;
import X.C1530450pou;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.preloadv2.cache.ByteArrayPreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadCache;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadErrorCode;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType;
import com.bytedance.ies.bullet.preloadv2.cache.TemplateMemCache;
import com.bytedance.ies.bullet.preloadv2.cache.TemplatePreloadItem;
import com.bytedance.ies.bullet.preloadv2.redirect.RedirectManager;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS57S0100100_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PreloadV2 {
    public static final PreloadV2 LIZ = new PreloadV2();
    public static boolean LIZIZ = true;
    public static int LIZJ = 10;
    public static int LIZLLL = 10485760;
    public static double LJ = 0.1d;
    public static final int LJFF;
    public static final int LJI;
    public static final TransmitThreadPoolExecutor LJII;
    public static final Lazy LJIIIIZZ;

    public static void LJIIIZ() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate");
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.bullet.lynx.LynxKitView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.bullet.lynx.impl.DefaultLynxViewClient");
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.bullet.lynx.impl.LynxEngineGlobalConfig");
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.bullet.lynx.init.LynxKit");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.pre29", "war1cla", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(2, RangesKt___RangesKt.coerceAtMost(iAvailableProcessors - 1, 4));
        LJFF = iCoerceAtLeast;
        int i = (iAvailableProcessors * 2) + 1;
        LJI = i;
        LJII = new TransmitThreadPoolExecutor(iCoerceAtLeast, i, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0poo
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bullet_preload_");
                sb.append(runnable.hashCode());
                TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
                PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("generate preload thread, coreSize ");
                sb2.append(PreloadV2.LJFF);
                sb2.append(", maxSize ");
                sb2.append(PreloadV2.LJI);
                String strRelease = StringBuilderCache.release(sb2);
                preloadLogger.getClass();
                PreloadLogger.LIZ(strRelease);
                return transmitThread;
            }
        });
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(67));
    }

    public static void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView").getDeclaredConstructor(Context.class).newInstance(context);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.pre29", "pre1war1ly", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static boolean LIZ(long j) {
        long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        long j2 = jMaxMemory - jFreeMemory;
        if (j2 + j < jMaxMemory * LJ) {
            PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAppMemWarning, leftMem ");
            sb.append(j2);
            sb.append(", maxMemory ");
            sb.append(jMaxMemory);
            sb.append(", size ");
            sb.append(j);
            preloadLogger.i(StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public static void LJFF(String schema, String targetBid) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(targetBid, "targetBid");
        LJI(schema, targetBid, false, false);
    }

    public static void LIZIZ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearCache because of ");
        sb.append(reason);
        preloadLogger.i(StringBuilderCache.release(sb));
        TemplateMemCache.INSTANCE.LJ(LIZJ);
        C1530410poq.LIZLLL.LJ(LIZLLL);
        if (z) {
            C1530400pop.LIZLLL.LJ(LIZLLL);
        }
    }

    public static void LJ(final C1530230poY config, final String targetBid) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(targetBid, "targetBid");
        if (!LIZIZ) {
            return;
        }
        Iterator it = ((ArrayList) config.LIZIZ).iterator();
        while (it.hasNext()) {
            final PreloadItem preloadItem = (PreloadItem) it.next();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Task.call(new Callable() { // from class: X.0pnm
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    Object objCreateFailure;
                    PreloadItem preloadItem2 = preloadItem;
                    long j = jCurrentTimeMillis;
                    String str = targetBid;
                    C1530230poY c1530230poY = config;
                    try {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(preloadItem2);
                        sb.append(" thread switch to rlThread cost ");
                        sb.append(jCurrentTimeMillis2 - j);
                        String strRelease = StringBuilderCache.release(sb);
                        preloadLogger.getClass();
                        PreloadLogger.LIZ(strRelease);
                        PreloadV2 preloadV2 = PreloadV2.LIZ;
                        boolean z = c1530230poY.LIZLLL;
                        boolean z2 = c1530230poY.LJ;
                        ALambdaS57S0100100_31 aLambdaS57S0100100_31 = new ALambdaS57S0100100_31(preloadItem2, j, 0);
                        preloadV2.getClass();
                        PreloadV2.LJII(preloadItem2, str, z, z2, aLambdaS57S0100100_31);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.PreloadV2$preload$2", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    PreloadItem preloadItem3 = preloadItem;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
                        String str2 = preloadItem3 + " callback Crash, " + thM1869exceptionOrNullimpl.getMessage();
                        preloadLogger2.getClass();
                        PreloadLogger.LIZIZ(str2);
                        PreloadV2 preloadV22 = PreloadV2.LIZ;
                        String str3 = preloadItem3.LIZIZ;
                        String message = thM1869exceptionOrNullimpl.getMessage();
                        preloadV22.getClass();
                        PreloadV2.LJIIIIZZ(str3, message);
                    }
                    return Result.m1865boximpl(objCreateFailure);
                }
            }, LJII);
        }
    }

    public static void LJIIIIZZ(String str, String str2) throws JSONException {
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_preload_crash", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("resUrl", str);
            if (str2 != null) {
                jSONObject.put("message", str2);
            }
            reportInfo.setCategory(jSONObject);
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LIZJ(PreloadItem preloadItem, PreloadCache preloadCache, Function1 function1) throws InterruptedException {
        Object objCreateFailure;
        InputStream inputStreamProvideInputStream;
        byte[] bytes;
        ByteArrayPreloadItem byteArrayPreloadItem;
        C1530260pob c1530260pob;
        switch (C1530250poa.LIZ[preloadItem.LIZJ.ordinal()]) {
            case 1:
            case 7:
            case 8:
            case 9:
                function1.invoke(null);
                break;
            case 2:
                C1530450pou c1530450pou = new Object() { // from class: X.0pou
                };
                String filePath = preloadItem.LJIIL;
                Intrinsics.checkNotNull(filePath);
                c1530450pou.getClass();
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath, options);
                long j = options.outWidth * options.outHeight * 4;
                PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreloadImageHelper.getImageSize ");
                sb.append(j);
                sb.append(", width ");
                sb.append(options.outWidth);
                sb.append(", height ");
                sb.append(options.outHeight);
                sb.append(", ");
                sb.append(filePath);
                preloadLogger.i(StringBuilderCache.release(sb));
                if (j != 0 && preloadCache.LIZ(j)) {
                    if (Build.VERSION.SDK_INT < 26 && LIZ(j)) {
                        function1.invoke(null);
                        break;
                    } else {
                        String resUrl = preloadItem.LJIILIIL;
                        Intrinsics.checkNotNull(resUrl);
                        ALambdaS504S0200000_31 aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(preloadItem, (PreloadItem) function1, (Function1<? super PreloadItem, Unit>) 41);
                        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
                        if (!Fresco.hasBeenInitialized()) {
                            aLambdaS504S0200000_31.invoke(null);
                            break;
                        } else {
                            final CountDownLatch countDownLatch = new CountDownLatch(1);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("PreloadImageHelper, request begin ");
                            sb2.append(resUrl);
                            PreloadLogger.LIZ(StringBuilderCache.release(sb2));
                            Uri imageUri = Uri.parse(resUrl);
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            Intrinsics.checkNotNullExpressionValue(imageUri, "imageUri");
                            try {
                                objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(imageUri.getQueryParameter("quality"), "0"));
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.ut.pre168", "req2lowqua", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Boolean bool = Boolean.FALSE;
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = bool;
                            }
                            boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
                            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(imageUri);
                            imageRequestBuilderNewBuilderWithSource.disableMemoryCache();
                            if (zBooleanValue) {
                                imageRequestBuilderNewBuilderWithSource.setPostprocessor(new BasePostprocessor() { // from class: X.0wDl
                                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                                    public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
                                        CloseableReference<Bitmap> closeableReferenceCreateBitmapInternal;
                                        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                                        Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                                        try {
                                            closeableReferenceCreateBitmapInternal = bitmapFactory.createBitmapInternal(sourceBitmap.getWidth(), sourceBitmap.getHeight(), Bitmap.Config.RGB_565);
                                            try {
                                                new Canvas(closeableReferenceCreateBitmapInternal.get()).drawBitmap(sourceBitmap, 0.0f, 0.0f, (Paint) null);
                                                return CloseableReference.cloneOrNull(closeableReferenceCreateBitmapInternal);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                try {
                                                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.ut.PreloadImageHelper$makeDefaultRequest$1$1", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                                                    PreloadLogger.INSTANCE.getClass();
                                                    PreloadLogger.LIZIZ("preload fail when makeDefaultRequest");
                                                    CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                                                    return super.process(sourceBitmap, bitmapFactory);
                                                } finally {
                                                    CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            closeableReferenceCreateBitmapInternal = null;
                                        }
                                    }
                                });
                            }
                            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                            Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "newBuilderWithSource(uri…      }\n        }.build()");
                            Fresco.getImagePipeline().getDataSourceSupplier(imageRequestBuild, null, ImageRequest.RequestLevel.FULL_FETCH).get().subscribe(new BaseBitmapDataSubscriber() { // from class: X.0pqt
                                @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
                                public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                    objectRef.element = null;
                                    countDownLatch.countDown();
                                }

                                @Override // com.facebook.datasource.BaseDataSubscriber
                                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                    objectRef.element = null;
                                    countDownLatch.countDown();
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                                public final void onNewResultImpl(Bitmap bitmap) {
                                    T tCreateBitmap;
                                    Ref.ObjectRef<CloseableReference<Bitmap>> objectRef2 = objectRef;
                                    if (bitmap != null) {
                                        tCreateBitmap = Fresco.getImagePipelineFactory().getPlatformBitmapFactory().createBitmap(bitmap);
                                    } else {
                                        tCreateBitmap = 0;
                                    }
                                    objectRef2.element = tCreateBitmap;
                                    countDownLatch.countDown();
                                    if (booleanRef.element) {
                                        PreloadLogger.INSTANCE.getClass();
                                        PreloadLogger.LIZ("PreloadImageHelper, timeout, release closeable image");
                                        CloseableReference<Bitmap> closeableReference = objectRef.element;
                                        if (closeableReference != null) {
                                            closeableReference.close();
                                        }
                                    }
                                }
                            }, new Executor() { // from class: X.0pot
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            });
                            countDownLatch.await(10L, TimeUnit.SECONDS);
                            PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("PreloadImageHelper, request end ");
                            sb3.append(resUrl);
                            sb3.append(", cost ");
                            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            String strRelease = StringBuilderCache.release(sb3);
                            preloadLogger2.getClass();
                            PreloadLogger.LIZ(strRelease);
                            aLambdaS504S0200000_31.invoke(objectRef.element);
                            booleanRef.element = true;
                            break;
                        }
                    }
                } else {
                    function1.invoke(null);
                    break;
                }
                break;
            case 3:
                String str = preloadItem.LJIIL;
                Intrinsics.checkNotNull(str);
                long length = new File(str).length();
                if (!LIZ(length) && preloadCache.LIZ(length)) {
                    String str2 = preloadItem.LJIIL;
                    Intrinsics.checkNotNull(str2);
                    Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(new File(str2));
                    if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                        if ((preloadItem instanceof C1530260pob) && (c1530260pob = (C1530260pob) preloadItem) != null) {
                            c1530260pob.LJIL = typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
                        }
                        function1.invoke(preloadItem);
                        break;
                    }
                } else {
                    function1.invoke(null);
                    break;
                }
                break;
            case 4:
            case 5:
                String str3 = preloadItem.LJIIL;
                Intrinsics.checkNotNull(str3);
                long length2 = new File(str3).length();
                if (!LIZ(length2) && preloadCache.LIZ(length2)) {
                    ResourceInfo resourceInfo = preloadItem.LJIIJJI;
                    if (resourceInfo != null && (inputStreamProvideInputStream = resourceInfo.provideInputStream()) != null && (bytes = ByteStreamsKt.readBytes(inputStreamProvideInputStream)) != null) {
                        if ((preloadItem instanceof ByteArrayPreloadItem) && (byteArrayPreloadItem = (ByteArrayPreloadItem) preloadItem) != null) {
                            byteArrayPreloadItem.LJIL = bytes;
                        }
                        function1.invoke(preloadItem);
                        break;
                    }
                } else {
                    function1.invoke(null);
                    break;
                }
                break;
            case 6:
                function1.invoke(preloadItem);
                break;
        }
    }

    public static void LJI(final String schema, final String targetBid, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(targetBid, "targetBid");
        if (!LIZIZ) {
            PreloadLogger.INSTANCE.i("enablePreload is false");
        } else {
            Task.call(new Callable() { // from class: X.0poX
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object objCreateFailure;
                    boolean z3;
                    String str = schema;
                    boolean z4 = z;
                    boolean z5 = z2;
                    String str2 = targetBid;
                    try {
                        Uri uri = Uri.parse(str);
                        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
                        preloadLogger.i("decodeTemplate:" + z4 + ", preCodeCache:" + z5);
                        boolean z6 = true;
                        if (!z4 && !uri.getBooleanQueryParameter("decodeTemplate", false)) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!z5 && !uri.getBooleanQueryParameter("preCodeCache", false)) {
                            z6 = false;
                        }
                        preloadLogger.i("preload schema " + str + ",bid " + str2 + ", decodeTemplate:" + z3 + ", preCodeCache:" + z6);
                        C1530230poY c1530230poYLIZ = C1530230poY.LJFF.LIZ(str, str2);
                        if (!c1530230poYLIZ.LIZLLL && z3) {
                            preloadLogger.i("force set decodeTemplate to true");
                            c1530230poYLIZ.LIZLLL = z3;
                        }
                        if (!c1530230poYLIZ.LJ && z6) {
                            preloadLogger.i("force set preCodeCache to true");
                            c1530230poYLIZ.LJ = z6;
                        }
                        PreloadV2.LIZ.getClass();
                        PreloadV2.LJ(c1530230poYLIZ, str2);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.PreloadV2$preload$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
                        String str3 = "preload failure " + thM1869exceptionOrNullimpl.getMessage();
                        preloadLogger2.getClass();
                        PreloadLogger.LIZIZ(str3);
                    }
                    return Result.m1865boximpl(objCreateFailure);
                }
            }, LJII);
        }
    }

    public static void LJII(final PreloadItem preloadItem, final String str, final boolean z, final boolean z2, final Function1 function1) throws JSONException {
        Object objCreateFailure;
        String filePath;
        final boolean z3;
        PreloadCache preloadCache;
        String strLIZLLL;
        Object objCreateFailure2;
        String pipelineInfo = null;
        if (C1530250poa.LIZ[preloadItem.LIZJ.ordinal()] == 1) {
            Intrinsics.checkNotNull(preloadItem, "null cannot be cast to non-null type com.bytedance.ies.bullet.preloadv2.cache.TemplatePreloadItem");
            final TemplatePreloadItem templatePreloadItem = (TemplatePreloadItem) preloadItem;
            try {
                objCreateFailure2 = Uri.parse(templatePreloadItem.LIZIZ);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.pre29", "prelytem", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            final Uri uri = (Uri) objCreateFailure2;
            if (uri == null) {
                templatePreloadItem.LJFF(PreloadErrorCode.UriInvalid, "resource schema in wrong format: " + uri);
                function1.invoke(templatePreloadItem);
                return;
            }
            PreloadLogger.INSTANCE.getClass();
            PreloadLogger.LIZ(templatePreloadItem + " 模版资源 " + uri);
            long jCurrentTimeMillis = System.currentTimeMillis();
            TaskConfig taskConfigLIZJ = C1528610plw.LIZJ(templatePreloadItem, uri, str);
            taskConfigLIZJ.setLoadTimeOut(3500L);
            templatePreloadItem.LJIIIZ = taskConfigLIZJ;
            TaskConfig taskConfig = new TaskConfig("");
            TaskConfig taskConfig2 = templatePreloadItem.LJIIIZ;
            Intrinsics.checkNotNull(taskConfig2);
            taskConfig.from(taskConfig2);
            ResourceLoaderUtils.INSTANCE.getClass();
            String strLJ = ResourceLoaderUtils.LJ(uri, "channel");
            if (strLJ != null) {
                taskConfig.setChannel(strLJ);
            }
            String strLJ2 = ResourceLoaderUtils.LJ(uri, "bundle");
            if (strLJ2 != null) {
                taskConfig.setBundle(strLJ2);
            }
            templatePreloadItem.LJIIJ = taskConfig;
            ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(str, "default_bid");
            TaskConfig taskConfig3 = templatePreloadItem.LJIIIZ;
            Intrinsics.checkNotNull(taskConfig3);
            final ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync("", taskConfig3);
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            templatePreloadItem.LJIIZILJ = jCurrentTimeMillis2 - jCurrentTimeMillis;
            if (resourceInfoLoadSync != null && resourceInfoLoadSync.getFilePath() != null) {
                try {
                    if (!Intrinsics.areEqual(uri.getQueryParameter("__dev"), ProfileManager.VERSION)) {
                        resourceInfoLoadSync.setMemoryCachePriority("high");
                        templatePreloadItem.LJIIJJI = resourceInfoLoadSync;
                        templatePreloadItem.LJIIL = resourceInfoLoadSync.getFilePath();
                        PreloadLogger.INSTANCE.i("enableMemory: " + templatePreloadItem.LIZLLL + ", decodeTemplate: " + z + ", preCodeCache: " + z2);
                        if (!templatePreloadItem.LIZLLL && !z) {
                            function1.invoke(templatePreloadItem);
                            return;
                        } else {
                            ((Handler) LJIIIIZZ.getValue()).post(new Runnable() { // from class: X.0pom
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte[] bytes;
                                    TemplatePreloadItem templatePreloadItem2 = templatePreloadItem;
                                    long j = jCurrentTimeMillis2;
                                    Function1<PreloadItem, Unit> function12 = function1;
                                    ResourceInfo resourceInfo = resourceInfoLoadSync;
                                    boolean z4 = z;
                                    boolean z5 = z2;
                                    String str2 = str;
                                    Uri uri2 = uri;
                                    try {
                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(templatePreloadItem2);
                                        sb.append(" thread switch to memReadThread cost ");
                                        sb.append(jCurrentTimeMillis3 - j);
                                        String strRelease = StringBuilderCache.release(sb);
                                        preloadLogger.getClass();
                                        PreloadLogger.LIZ(strRelease);
                                        String str3 = templatePreloadItem2.LJIIL;
                                        Intrinsics.checkNotNull(str3);
                                        long length = new File(str3).length();
                                        PreloadV2.LIZ.getClass();
                                        if (!PreloadV2.LIZ(length)) {
                                            TemplateMemCache templateMemCache = TemplateMemCache.INSTANCE;
                                            if (templateMemCache.LIZ(1L)) {
                                                InputStream inputStreamProvideInputStream = resourceInfo.provideInputStream();
                                                if (inputStreamProvideInputStream != null && (bytes = ByteStreamsKt.readBytes(inputStreamProvideInputStream)) != null) {
                                                    if (z4) {
                                                        TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(bytes);
                                                        preloadLogger.i("decodeTemplate stand alone");
                                                        if (z5 && !C1528610plw.LIZ(str2)) {
                                                            Uri value = new UrlParam(SchemaService.Companion.getInstance().generateSchemaData(str2, uri2), "url").getValue();
                                                            if (value != null) {
                                                                uri2 = value;
                                                            }
                                                            String strLIZIZ = new C1224980hsD(uri2).LIZIZ();
                                                            templateBundleFromTemplate.postJsCacheGenerationTask(strLIZIZ, false);
                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                            sb2.append("PreCodeCache: ");
                                                            sb2.append(strLIZIZ);
                                                            preloadLogger.i(StringBuilderCache.release(sb2));
                                                        }
                                                        templatePreloadItem2.LJJ = templateBundleFromTemplate;
                                                    } else {
                                                        templatePreloadItem2.LJIL = bytes;
                                                    }
                                                    if (templateMemCache.LIZJ(templatePreloadItem2, false)) {
                                                        preloadLogger.i("add item into memory cache successfully");
                                                        templatePreloadItem2.LJIJ = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                        function12.invoke(templatePreloadItem2);
                                                        return;
                                                    }
                                                }
                                                PreloadErrorCode preloadErrorCode = PreloadErrorCode.MemFail;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("nowSize ");
                                                sb3.append(templateMemCache.LIZ.size());
                                                sb3.append(", maxSize ");
                                                sb3.append(templateMemCache.LIZ.maxSize());
                                                sb3.append(", cacheSize ");
                                                sb3.append(templatePreloadItem2.LJJII);
                                                templatePreloadItem2.LJFF(preloadErrorCode, StringBuilderCache.release(sb3));
                                                function12.invoke(templatePreloadItem2);
                                                return;
                                            }
                                        }
                                        PreloadErrorCode preloadErrorCode2 = PreloadErrorCode.CacheFull;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("template cache now size ");
                                        TemplateMemCache templateMemCache2 = TemplateMemCache.INSTANCE;
                                        sb4.append(templateMemCache2.LIZ.size());
                                        sb4.append(", max size ");
                                        sb4.append(templateMemCache2.LIZ.maxSize());
                                        sb4.append(", cacheSize 1");
                                        templatePreloadItem2.LJFF(preloadErrorCode2, StringBuilderCache.release(sb4));
                                        function12.invoke(templatePreloadItem2);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.pre12.PreloadV2$preloadLynxTemplate$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        Object objCreateFailure3 = ResultKt.createFailure(th2);
                                        Result.m1866constructorimpl(objCreateFailure3);
                                        Function1<PreloadItem, Unit> function13 = function1;
                                        TemplatePreloadItem templatePreloadItem3 = templatePreloadItem;
                                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                                        if (thM1869exceptionOrNullimpl != null) {
                                            templatePreloadItem3.LJFF(PreloadErrorCode.Crash, thM1869exceptionOrNullimpl.getMessage());
                                            function13.invoke(templatePreloadItem3);
                                        }
                                    }
                                }
                            });
                            return;
                        }
                    }
                    PreloadLogger.LIZIZ("uri invalid " + uri);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.pre12.ut.PreloadHelper", "checkUriValid", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            PreloadErrorCode preloadErrorCode = PreloadErrorCode.RLFail;
            TaskConfig taskConfig4 = templatePreloadItem.LJIIIZ;
            if (taskConfig4 != null) {
                pipelineInfo = taskConfig4.getPipelineInfo();
            }
            templatePreloadItem.LJFF(preloadErrorCode, String.valueOf(pipelineInfo));
            function1.invoke(templatePreloadItem);
            return;
        }
        try {
            objCreateFailure = Uri.parse(preloadItem.LIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.bul.pre12.pre29", "presubres2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri2 = (Uri) objCreateFailure;
        if (uri2 == null) {
            preloadItem.LJFF(PreloadErrorCode.UriInvalid, "resource schema in wrong format: " + uri2);
            function1.invoke(preloadItem);
            return;
        }
        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
        String str2 = preloadItem + " 子资源 " + preloadItem.LIZIZ;
        preloadLogger.getClass();
        PreloadLogger.LIZ(str2);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        preloadItem.LJIIIZ = C1528610plw.LIZJ(preloadItem, uri2, str);
        TaskConfig taskConfig5 = new TaskConfig("");
        TaskConfig taskConfig6 = preloadItem.LJIIIZ;
        Intrinsics.checkNotNull(taskConfig6);
        taskConfig5.from(taskConfig6);
        ResourceLoaderUtils.INSTANCE.getClass();
        String strLJ3 = ResourceLoaderUtils.LJ(uri2, "channel");
        if (strLJ3 != null) {
            taskConfig5.setChannel(strLJ3);
        }
        String strLJ4 = ResourceLoaderUtils.LJ(uri2, "bundle");
        if (strLJ4 != null) {
            taskConfig5.setBundle(strLJ4);
        }
        preloadItem.LJIIJ = taskConfig5;
        ResourceLoaderService resourceLoaderServiceWith2 = ResourceLoader.INSTANCE.with(str, "default_bid");
        String str3 = preloadItem.LIZIZ;
        TaskConfig taskConfig7 = preloadItem.LJIIIZ;
        Intrinsics.checkNotNull(taskConfig7);
        ResourceInfo resourceInfoLoadSync2 = resourceLoaderServiceWith2.loadSync(str3, taskConfig7);
        final long jCurrentTimeMillis4 = System.currentTimeMillis();
        preloadItem.LJIIZILJ = jCurrentTimeMillis4 - jCurrentTimeMillis3;
        if (resourceInfoLoadSync2 != null && (filePath = resourceInfoLoadSync2.getFilePath()) != null && filePath.length() != 0) {
            preloadItem.LJIIJJI = resourceInfoLoadSync2;
            preloadItem.LJIIL = resourceInfoLoadSync2.getFilePath();
            PreloadResourceType preloadResourceType = preloadItem.LIZJ;
            if (preloadResourceType != PreloadResourceType.Image && preloadResourceType != PreloadResourceType.Redirect) {
                z3 = false;
                preloadItem.LJIILIIL = resourceInfoLoadSync2.getFilePath();
            } else {
                z3 = true;
                preloadItem.LJIILIIL = preloadItem.LIZIZ;
                RedirectManager redirectManager = RedirectManager.INSTANCE;
                String filePath2 = resourceInfoLoadSync2.getFilePath();
                Intrinsics.checkNotNull(filePath2);
                String strWrapRedirectPath = redirectManager.wrapRedirectPath(filePath2, resourceInfoLoadSync2.getType());
                if (strWrapRedirectPath != null) {
                    preloadItem.LJIILIIL = strWrapRedirectPath;
                }
                if (resourceInfoLoadSync2.getFrom() == ResourceFrom.CDN) {
                    preloadItem.LJIILIIL = preloadItem.LIZIZ;
                }
                redirectManager.putRedirectPath(preloadItem.LIZIZ, preloadItem.LJIILIIL);
            }
            if (preloadItem.LIZLLL) {
                if (preloadItem.LJ) {
                    preloadCache = C1530400pop.LIZLLL;
                } else {
                    preloadCache = C1530410poq.LIZLLL;
                }
                if (z3) {
                    strLIZLLL = preloadItem.LJIILIIL;
                } else {
                    strLIZLLL = preloadItem.LIZLLL();
                }
                Intrinsics.checkNotNull(strLIZLLL);
                if (preloadCache.getCache(strLIZLLL) != null) {
                    preloadItem.LJFF(PreloadErrorCode.CacheDuplicate, "duplicate cache, key " + strLIZLLL + " in " + preloadCache.LIZIZ);
                    function1.invoke(preloadItem);
                    return;
                }
                final PreloadCache preloadCache2 = preloadCache;
                ((Handler) LJIIIIZZ.getValue()).post(new Runnable() { // from class: com.bytedance.ies.bullet.preloadv2.PreloadV2$preloadSubResource$3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objCreateFailure3;
                        final PreloadItem preloadItem2 = preloadItem;
                        long j = jCurrentTimeMillis4;
                        final PreloadCache preloadCache3 = preloadCache2;
                        final Function1<PreloadItem, Unit> function12 = function1;
                        final boolean z4 = z3;
                        try {
                            final long jCurrentTimeMillis5 = System.currentTimeMillis();
                            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                            PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(preloadItem2);
                            sb.append(" thread switch to memThread ");
                            sb.append(threadCurrentThread.getName());
                            sb.append(", priority ");
                            sb.append(threadCurrentThread.getPriority());
                            sb.append(", id ");
                            sb.append(threadCurrentThread.getId());
                            sb.append(", cost ");
                            sb.append(jCurrentTimeMillis5 - j);
                            String strRelease = StringBuilderCache.release(sb);
                            preloadLogger2.getClass();
                            PreloadLogger.LIZ(strRelease);
                            PreloadV2 preloadV2 = PreloadV2.LIZ;
                            Function1<PreloadItem, Unit> function13 = new Function1<PreloadItem, Unit>() { // from class: com.bytedance.ies.bullet.preloadv2.PreloadV2$preloadSubResource$3$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                /* JADX WARN: Removed duplicated region for block: B:9:0x0049  */
                                @Override // kotlin.jvm.functions.Function1
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.ies.bullet.preloadv2.cache.PreloadItem r10) {
                                    /*
                                        r9 = this;
                                        com.bytedance.ies.bullet.preloadv2.cache.PreloadItem r10 = (com.bytedance.ies.bullet.preloadv2.cache.PreloadItem) r10
                                        if (r10 == 0) goto L49
                                        com.bytedance.ies.bullet.preloadv2.cache.PreloadItem r6 = r3
                                        com.bytedance.ies.bullet.preloadv2.cache.PreloadCache r8 = r4
                                        boolean r7 = r5
                                        long r2 = r6
                                        kotlin.jvm.functions.Function1<com.bytedance.ies.bullet.preloadv2.cache.PreloadItem, kotlin.Unit> r5 = r2
                                        com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger r4 = com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger.INSTANCE
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        r1.append(r6)
                                        java.lang.String r0 = " 缓存大小 size "
                                        r1.append(r0)
                                        int r0 = r10.LJ()
                                        r1.append(r0)
                                        java.lang.String r0 = ", "
                                        r1.append(r0)
                                        java.lang.String r0 = r10.LIZLLL()
                                        r1.append(r0)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                        r4.i(r0)
                                        boolean r0 = r8.LIZJ(r10, r7)
                                        if (r0 == 0) goto L49
                                        long r0 = java.lang.System.currentTimeMillis()
                                        long r0 = r0 - r2
                                        r6.LJIJ = r0
                                        r5.invoke(r6)
                                    L46:
                                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                        return r0
                                    L49:
                                        kotlin.jvm.functions.Function1<com.bytedance.ies.bullet.preloadv2.cache.PreloadItem, kotlin.Unit> r3 = r2
                                        com.bytedance.ies.bullet.preloadv2.cache.PreloadItem r2 = r3
                                        com.bytedance.ies.bullet.preloadv2.cache.PreloadErrorCode r1 = com.bytedance.ies.bullet.preloadv2.cache.PreloadErrorCode.MemFail
                                        java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
                                        java.lang.String r0 = "high nowSize "
                                        r4.append(r0)
                                        com.bytedance.ies.bullet.preloadv2.cache.PreloadCache r0 = r4
                                        X.0pon r0 = r0.LIZ
                                        int r0 = r0.size()
                                        r4.append(r0)
                                        java.lang.String r0 = ", maxSize "
                                        r4.append(r0)
                                        com.bytedance.ies.bullet.preloadv2.cache.PreloadCache r0 = r4
                                        X.0pon r0 = r0.LIZ
                                        int r0 = r0.maxSize()
                                        r4.append(r0)
                                        java.lang.String r0 = ", cacheSize "
                                        r4.append(r0)
                                        com.bytedance.ies.bullet.preloadv2.cache.PreloadItem r0 = r3
                                        int r0 = r0.LJ()
                                        r4.append(r0)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
                                        r2.LJFF(r1, r0)
                                        r3.invoke(r2)
                                        goto L46
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.preloadv2.PreloadV2$preloadSubResource$3$1$1.invoke(java.lang.Object):java.lang.Object");
                                }
                            };
                            preloadV2.getClass();
                            PreloadV2.LIZJ(preloadItem2, preloadCache3, function13);
                            objCreateFailure3 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.ie.bul.pre12.PreloadV2$preloadSubResource$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        Function1<PreloadItem, Unit> function14 = function1;
                        PreloadItem preloadItem3 = preloadItem;
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                        if (thM1869exceptionOrNullimpl != null) {
                            preloadItem3.LJFF(PreloadErrorCode.Crash, thM1869exceptionOrNullimpl.getMessage());
                            function14.invoke(preloadItem3);
                        }
                    }
                });
                return;
            }
            function1.invoke(preloadItem);
            return;
        }
        PreloadErrorCode preloadErrorCode2 = PreloadErrorCode.RLFail;
        TaskConfig taskConfig8 = preloadItem.LJIIIZ;
        if (taskConfig8 != null) {
            pipelineInfo = taskConfig8.getPipelineInfo();
        }
        preloadItem.LJFF(preloadErrorCode2, String.valueOf(pipelineInfo));
        function1.invoke(preloadItem);
    }
}
