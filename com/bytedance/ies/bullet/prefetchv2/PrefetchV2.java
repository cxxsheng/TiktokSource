package com.bytedance.ies.bullet.prefetchv2;

import X.C1224980hsD;
import X.C1528620plx;
import X.C1530300pof;
import X.C1532070prW;
import X.C1563930qgu;
import X.C1563960qgx;
import X.C1563980qgz;
import X.C1563990qh0;
import X.C523520KYh;
import X.InterfaceC1530320poh;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS150S0400000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PrefetchV2 {
    public static final PrefetchV2 INSTANCE = new PrefetchV2();
    public static final ExecutorService LIZ;
    public static final ExecutorService LIZIZ;
    public static C1563960qgx LIZJ;
    public static volatile boolean LIZLLL;

    public final C1563960qgx getPrefetchCache$anniex_release() {
        return LIZJ;
    }

    static {
        final String str = "PrefetchV2";
        LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new ThreadFactory(str) { // from class: X.0Gut
            public final String a;
            public final AtomicInteger b;

            {
                Intrinsics.checkNotNullParameter(str, "name");
                this.a = str;
                this.b = new AtomicInteger();
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                int iIncrementAndGet = this.b.incrementAndGet();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append('-');
                sb.append(iIncrementAndGet);
                return new TransmitThread(runnable, StringBuilderCache.release(sb));
            }
        });
        final String str2 = "PrefetchV2Worker";
        LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(4, new ThreadFactory(str2) { // from class: X.0Gut
            public final String a;
            public final AtomicInteger b;

            {
                Intrinsics.checkNotNullParameter(str2, "name");
                this.a = str2;
                this.b = new AtomicInteger();
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                int iIncrementAndGet = this.b.incrementAndGet();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append('-');
                sb.append(iIncrementAndGet);
                return new TransmitThread(runnable, StringBuilderCache.release(sb));
            }
        });
    }

    public final void deleteCache$anniex_release(PrefetchRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C1563960qgx c1563960qgx = LIZJ;
        if (c1563960qgx != null) {
            c1563960qgx.LIZ(request);
        }
    }

    public final void executeInWorker$anniex_release(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        LIZIZ.execute(runnable);
    }

    public final void initialize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZLLL) {
            LIZLLL = true;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            LIZJ = new C1563960qgx(applicationContext);
        }
    }

    public final PrefetchResult getCacheByRequest(PrefetchRequest request) {
        PrefetchResult prefetchResultLIZIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        C1563960qgx c1563960qgx = LIZJ;
        if (c1563960qgx != null) {
            prefetchResultLIZIZ = c1563960qgx.LIZIZ(request);
            if (prefetchResultLIZIZ == null) {
            }
            return prefetchResultLIZIZ;
        }
        prefetchResultLIZIZ = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("内存缓存查找失败: ");
        sb.append(request.LJIIJJI);
        C1530300pof.LIZJ(StringBuilderCache.release(sb));
        return prefetchResultLIZIZ;
    }

    public final PrefetchTask getRunningPrefetchTask(PrefetchRequest request) {
        PrefetchTask prefetchTask;
        Intrinsics.checkNotNullParameter(request, "request");
        synchronized (C1563980qgz.LIZIZ) {
            ConcurrentHashMap<String, PrefetchTask> concurrentHashMap = C1563980qgz.LIZ;
            if (!concurrentHashMap.containsKey(request.LJIIJJI)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Prefetch任务查找失败，");
                sb.append(request.LJIIJJI);
                sb.append(", runningTask: ");
                sb.append(concurrentHashMap);
                C1530300pof.LIZ(StringBuilderCache.release(sb));
            }
            prefetchTask = concurrentHashMap.get(request.LJIIJJI);
        }
        return prefetchTask;
    }

    public final Map<String, Object> getPrefetchData(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<PrefetchResult> cacheBySchemaUri = getCacheBySchemaUri(uri, false);
        if (cacheBySchemaUri != null && (!cacheBySchemaUri.isEmpty())) {
            for (PrefetchResult prefetchResult : cacheBySchemaUri) {
                String str = prefetchResult.LJI;
                if (str != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(str) && prefetchResult.getBody() != null) {
                    linkedHashMap.put(str, String.valueOf(prefetchResult.getBody()));
                }
            }
        }
        return linkedHashMap;
    }

    public final void initialize(Context context, PrefetchProcessor defaultProcessor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultProcessor, "defaultProcessor");
        initialize(context);
        C1563990qh0.LIZIZ = defaultProcessor;
    }

    public final void registerPrefetchProcessor(String business, PrefetchProcessor processor) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(processor, "processor");
        C1563990qh0.LIZ.put(business, processor);
    }

    public final List<PrefetchResult> getCacheBySchemaUri(Uri uri, boolean z) {
        PrefetchResult prefetchResultLIZIZ;
        Intrinsics.checkNotNullParameter(uri, "uri");
        SchemaModel schemaModel = C1563930qgu.LIZ.get(uri);
        if (schemaModel == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (!schemaModel.LIZ) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        PrefetchConfig bySchemaUri = ConfigCache.INSTANCE.getBySchemaUri(uri);
        if (bySchemaUri != null && !bySchemaUri.getApis().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (PrefetchRequestConfig prefetchRequestConfig : bySchemaUri.getApis()) {
                PrefetchRequest prefetchRequestFrom = PrefetchRequest.Companion.from(prefetchRequestConfig, schemaModel, bySchemaUri);
                if (prefetchRequestFrom != null) {
                    C1563960qgx c1563960qgx = LIZJ;
                    if (c1563960qgx != null && (prefetchResultLIZIZ = c1563960qgx.LIZIZ(prefetchRequestFrom)) != null) {
                        prefetchResultLIZIZ.LJI = prefetchRequestConfig.LJIIIIZZ;
                        arrayList.add(prefetchResultLIZIZ);
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PrefetchRequest创建失败: ");
                    sb.append(prefetchRequestConfig.getUrl());
                    C1530300pof.LIZIZ(StringBuilderCache.release(sb));
                }
            }
            return arrayList;
        }
        C1530300pof.LIZIZ("未获取到prefetch配置，无法进行globalProps注入");
        return null;
    }

    public final void prefetchBySchemaUri(Uri uri, PrefetchConfig prefetchConfig, String bid) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        prefetchBySchemaUriInternal$anniex_release(uri, prefetchConfig, null, null, bid, null);
    }

    public final List<PrefetchResult> getCacheBySchemaUri(Uri uri, String str, boolean z, ISchemaData schemaData, String bid) {
        PrefetchResult prefetchResultLIZIZ;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Intrinsics.checkNotNullParameter(bid, "bid");
        SchemaModel schemaModelLIZ = C1563930qgu.LIZ(schemaData);
        if (!schemaModelLIZ.LIZ) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (str != null) {
            ConfigCache configCache = ConfigCache.INSTANCE;
            configCache.getClass();
            PrefetchConfig prefetchConfigLIZ = ConfigCache.LIZ(str);
            if ((prefetchConfigLIZ != null || (prefetchConfigLIZ = configCache.getBySchemaUri(uri)) != null) && !prefetchConfigLIZ.getApis().isEmpty()) {
                prefetchConfigLIZ.LIZLLL = bid;
                ArrayList arrayList = new ArrayList();
                for (PrefetchRequestConfig prefetchRequestConfig : prefetchConfigLIZ.getApis()) {
                    PrefetchRequest prefetchRequestFrom = PrefetchRequest.Companion.from(prefetchRequestConfig, schemaModelLIZ, prefetchConfigLIZ);
                    if (prefetchRequestFrom != null) {
                        C1563960qgx c1563960qgx = LIZJ;
                        if (c1563960qgx != null && (prefetchResultLIZIZ = c1563960qgx.LIZIZ(prefetchRequestFrom)) != null) {
                            prefetchResultLIZIZ.LJI = prefetchRequestConfig.LJIIIIZZ;
                            arrayList.add(prefetchResultLIZIZ);
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PrefetchRequest创建失败: ");
                        sb.append(prefetchRequestConfig.getUrl());
                        C1530300pof.LIZIZ(StringBuilderCache.release(sb));
                    }
                }
                return arrayList;
            }
        }
        C1530300pof.LIZIZ("未获取到prefetch配置，无法进行globalprops注入");
        return null;
    }

    public final void prefetchBySchemaUriInternal$anniex_release(final Uri uri, final PrefetchConfig prefetchConfig, final C1224980hsD c1224980hsD, final ISchemaData iSchemaData, final String bid, final String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        LIZ.execute(new Runnable() { // from class: com.bytedance.ies.bullet.prefetchv2.PrefetchV2$prefetchBySchemaUriInternal$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SchemaModel schemaModelLIZ;
                PrefetchProcessor prefetchProcessor;
                InterfaceC1530320poh interfaceC1530320pohProvideConfigLoader;
                C1528620plx c1528620plx;
                boolean zLIZIZ;
                try {
                    IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
                    if (iBulletSettingsService != null && (c1528620plx = (C1528620plx) iBulletSettingsService.obtainSettings(C1528620plx.class)) != null && (zLIZIZ = c1528620plx.LIZIZ())) {
                        BulletLogger bulletLogger = BulletLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BulletOptimize PrefetchV2 disable by settings ");
                        sb.append(zLIZIZ);
                        bulletLogger.printXDBLog(StringBuilderCache.release(sb), LogLevel.I, "");
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("开始执行Prefetch: ");
                    sb2.append(uri);
                    String strRelease = StringBuilderCache.release(sb2);
                    if (strRelease != null) {
                        HybridLogger.INSTANCE.i("XPrefetch", strRelease, null, null);
                    }
                    C1563960qgx prefetchCache$anniex_release = PrefetchV2.INSTANCE.getPrefetchCache$anniex_release();
                    if (prefetchCache$anniex_release != null) {
                        prefetchCache$anniex_release.LIZLLL();
                    }
                    ISchemaData iSchemaData2 = iSchemaData;
                    if (iSchemaData2 == null) {
                        Uri uri2 = uri;
                        String bid2 = bid;
                        Intrinsics.checkNotNullParameter(uri2, "<this>");
                        Intrinsics.checkNotNullParameter(bid2, "bid");
                        ConcurrentHashMap<Uri, SchemaModel> concurrentHashMap = C1563930qgu.LIZ;
                        schemaModelLIZ = concurrentHashMap.get(uri2);
                        if (schemaModelLIZ == null) {
                            schemaModelLIZ = C1563930qgu.LIZ(SchemaService.Companion.getInstance().generateSchemaData(bid2, uri2));
                            concurrentHashMap.put(uri2, schemaModelLIZ);
                        }
                    } else {
                        schemaModelLIZ = C1563930qgu.LIZ(iSchemaData2);
                    }
                    if (!schemaModelLIZ.LIZ) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("未添加enable_prefetch参数，不发起预取请求: ");
                        sb3.append(uri);
                        C1530300pof.LIZJ(StringBuilderCache.release(sb3));
                        return;
                    }
                    C1532070prW.LIZ(new ALambdaS862S0100000_31(schemaModelLIZ, 183));
                    PrefetchConfig prefetchConfigLIZ = prefetchConfig;
                    String strLIZIZ = null;
                    if (prefetchConfigLIZ == null) {
                        Uri uri3 = uri;
                        String str2 = schemaModelLIZ.LIZIZ;
                        String bid3 = bid;
                        C1224980hsD c1224980hsD2 = c1224980hsD;
                        if (c1224980hsD2 != null) {
                            strLIZIZ = c1224980hsD2.LIZIZ();
                        }
                        Intrinsics.checkNotNullParameter(uri3, "uri");
                        Intrinsics.checkNotNullParameter(bid3, "bid");
                        if (str2 == null || str2.length() == 0 || (prefetchProcessor = C1563990qh0.LIZ.get(str2)) == null || (interfaceC1530320pohProvideConfigLoader = prefetchProcessor.provideConfigLoader()) == null || (prefetchConfigLIZ = ((InternalConfigLoader) interfaceC1530320pohProvideConfigLoader).LIZ(uri3, bid3, strLIZIZ)) == null) {
                            prefetchConfigLIZ = InternalConfigLoader.LIZ.LIZ(uri3, bid3, strLIZIZ);
                        }
                        if (prefetchConfigLIZ == null) {
                            return;
                        }
                    }
                    String str3 = bid;
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    prefetchConfigLIZ.LIZLLL = str3;
                    String str4 = str;
                    if (str4 != null) {
                        C523520KYh.LIZ(str4).LIZ = prefetchConfigLIZ;
                    }
                    C1532070prW.LIZ(new ALambdaS862S0100000_31(prefetchConfigLIZ, 184));
                    if (prefetchConfigLIZ.getApis().isEmpty()) {
                        C1530300pof.LIZIZ("Prefetch请求配置为空");
                        return;
                    }
                    for (PrefetchRequestConfig prefetchRequestConfig : prefetchConfigLIZ.getApis()) {
                        PrefetchRequest prefetchRequestFrom = PrefetchRequest.Companion.from(prefetchRequestConfig, schemaModelLIZ, prefetchConfigLIZ);
                        if (prefetchRequestFrom != null) {
                            ALambdaS150S0400000_31 aLambdaS150S0400000_31 = new ALambdaS150S0400000_31(prefetchRequestConfig, prefetchRequestFrom, schemaModelLIZ, prefetchConfigLIZ, 5);
                            if (prefetchRequestConfig.LJIIJ) {
                                aLambdaS150S0400000_31.invoke();
                            } else {
                                C1563960qgx prefetchCache$anniex_release2 = PrefetchV2.INSTANCE.getPrefetchCache$anniex_release();
                                if (prefetchCache$anniex_release2 != null && prefetchCache$anniex_release2.LIZIZ(prefetchRequestFrom) != null) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("缓存未过期，不进行prefetch: ");
                                    sb4.append(prefetchRequestFrom.LIZ);
                                    C1530300pof.LIZJ(StringBuilderCache.release(sb4));
                                } else {
                                    aLambdaS150S0400000_31.invoke();
                                }
                            }
                        } else {
                            C1530300pof.LIZIZ("PrefetchRequest生成失败, url: " + prefetchRequestConfig.getUrl());
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre19.PrefetchV2$prefetchBySchemaUriInternal$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    C1530300pof.LIZIZ(th.getMessage());
                }
            }
        });
    }
}
