package com.bytedance.ies.bullet.service.preload;

import X.C024B;
import X.C1531650pqq;
import X.C1531720pqx;
import Y.ACallableS16S1300000_31;
import Y.ACallableS18S1100000_31;
import Y.ACallableS30S0400000_31;
import Y.ACallableS418S0100000_31;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.RLReportController;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.model.RLChannelBundleModel;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IPreLoadService;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.PreDownloadConfig;
import com.bytedance.ies.bullet.service.base.PreLoadResult;
import com.bytedance.ies.bullet.service.base.PreloadConfig;
import com.bytedance.ies.bullet.service.base.PreloadFontConfig;
import com.bytedance.ies.bullet.service.base.PreloadGeckoChannelConfig;
import com.bytedance.ies.bullet.service.base.PreloadImageConfig;
import com.bytedance.ies.bullet.service.base.PreloadJsConfig;
import com.bytedance.ies.bullet.service.base.PreloadResourceInfo;
import com.bytedance.ies.bullet.service.base.PreloadSourceType;
import com.bytedance.ies.bullet.service.base.PreloadStrategy;
import com.bytedance.ies.bullet.service.base.PreloadVideoConfig;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.preload.PreLoadService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS150S0400000_31;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.ALambdaS37S1101000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PreLoadService implements IPreLoadService {
    public static final C1531720pqx Companion = new Object() { // from class: X.0pqx
    };
    public final Application application;
    public final String bid;
    public BulletSettings bulletSettings;
    public C1531650pqq mCache;
    public volatile boolean mInitSuccess;
    public final Object mLock;
    public final ConcurrentHashMap<String, PreloadConfig> mPreloadConfigs;
    public final ThreadPoolExecutor mSerialExecutorService;
    public ConcurrentHashMap<String, String> mUrlMap;

    public final Application getApplication() {
        return this.application;
    }

    public final String getBid() {
        return this.bid;
    }

    private final boolean frescoHasBeenInitialized() {
        return Fresco.hasBeenInitialized();
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreLoadService
    public void onLowMemory() {
        C1531650pqq c1531650pqq = this.mCache;
        if (c1531650pqq != null) {
            c1531650pqq.LIZIZ();
        }
        this.mUrlMap.clear();
    }

    private final void initWithConfig() {
        if (this.mInitSuccess) {
            printError("preload config init success");
        } else {
            this.mInitSuccess = true;
            C024B.a.execute(new Runnable() { // from class: X.0pqo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    System.currentTimeMillis();
                    PreLoadService preLoadService = this.a;
                    synchronized (preLoadService.mLock) {
                        Map<String, String> preloadConfigs = ResourceLoader.INSTANCE.with(preLoadService.getBid(), "default_bid").getPreloadConfigs();
                        if (preloadConfigs != null && !preloadConfigs.isEmpty()) {
                            for (Map.Entry<String, String> entry : preloadConfigs.entrySet()) {
                                File file = new File(entry.getValue());
                                if (file.exists() && file.canRead() && file.length() > 0) {
                                    preLoadService.mPreloadConfigs.put(entry.getKey(), IPreLoadServiceKt.toPreloadConfig(new JSONObject(FilesKt__FileReadWriteKt.readText$default(file, null, 1, null))));
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("read preload config success: size: ");
                            sb.append(preloadConfigs.size());
                            preLoadService.printInfo(StringBuilderCache.release(sb));
                        } else {
                            preLoadService.printError("no configs from gecko");
                        }
                        RLReportController.INSTANCE.initRLConfig(preLoadService.getBid());
                    }
                }
            });
        }
    }

    private final int generateMaxCacheSize() {
        int maxMemCache;
        int i;
        ActivityManager activityManager;
        BulletSettings bulletSettings = this.bulletSettings;
        int memoryClass = 2097152;
        if (bulletSettings != null) {
            maxMemCache = bulletSettings.getMaxMemCache();
        } else {
            maxMemCache = 2097152;
        }
        try {
            Application application = BulletEnv.Companion.getInstance().getApplication();
            Object systemService = null;
            if (application != null) {
                systemService = application.getSystemService("activity");
            }
            if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null) {
                memoryClass = activityManager.getMemoryClass();
            }
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(memoryClass, UserPublishActiveness.INVALID_VALUE);
            if (iCoerceAtMost < 33554432) {
                i = 4194304;
            } else if (iCoerceAtMost < 67108864) {
                i = 6291456;
            } else {
                i = iCoerceAtMost / 4;
            }
            maxMemCache = i / 2;
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload config init, maxCacheSize = ");
            sb.append(maxMemCache);
            bulletLogger.onLog(StringBuilderCache.release(sb), LogLevel.I);
            return maxMemCache;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.pre1.pre63", "gemaxcasi", "java/lang/Throwable", ProfileManager.VERSION);
            BulletLogger.INSTANCE.onReject(th, "preload config failed");
            return maxMemCache;
        }
    }

    public final void printError(String str) {
        printLog(str, LogLevel.E, "PreLoadService");
    }

    public final void printInfo(String str) {
        printLog(str, LogLevel.I, "PreLoadService");
    }

    private final void preloadChannel(PreloadGeckoChannelConfig preloadGeckoChannelConfig) {
        realLoadChannel(preloadGeckoChannelConfig.getSerial(), preloadGeckoChannelConfig.getChannel(), null);
    }

    private final void preloadFont(PreloadFontConfig preloadFontConfig) {
        executeWithService(preloadFontConfig.getSerial(), new ALambdaS556S0200000_31(this, preloadFontConfig, 29));
    }

    private final void preloadVideo(PreloadVideoConfig preloadVideoConfig) {
        executeWithService(preloadVideoConfig.getSerial(), new ALambdaS854S0100000_23(preloadVideoConfig, 17));
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreLoadService
    public void forceClean(String str) {
        Task.call(new ACallableS18S1100000_31(this, str, 4), Task.BACKGROUND_EXECUTOR);
    }

    public final <T extends IBulletService> T getService(Class<T> cls) {
        return (T) ServiceCenter.Companion.instance().get(this.bid, cls);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.net.Uri] */
    private final void preloadImage(PreloadImageConfig preloadImageConfig) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Uri.parse(preloadImageConfig.getUrl());
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        executeWithService(preloadImageConfig.getSerial(), new ALambdaS150S0400000_31(this, (PreLoadService) preloadImageConfig, (PreloadImageConfig) objectRef2, (Ref.ObjectRef<String>) objectRef, (Ref.ObjectRef<Uri>) 6));
    }

    public final String getChannelFromSchema(String str) {
        RLChannelBundleModel channelBundle;
        String channel;
        Uri getChannelFromSchema$lambda$15 = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(getChannelFromSchema$lambda$15, "getChannelFromSchema$lambda$15");
        String cdn = ExtKt.getCDN(getChannelFromSchema$lambda$15, "default_bid");
        if (cdn == null || (channelBundle = ResourceLoader.INSTANCE.with(this.bid, "default_bid").parseChannelBundle(cdn)) == null || (channel = channelBundle.getChannel()) == null) {
            return getChannelFromSchema$lambda$15.getQueryParameter("channel");
        }
        return channel;
    }

    public final boolean requireLowQuality(Uri uri) {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(uri.getQueryParameter("quality"), "0"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.pre1.pre63", "req2lowqua", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public final void preloadJs(PreloadJsConfig preloadJsConfig) {
        String url;
        if (Intrinsics.areEqual("high", preloadJsConfig.getMemoryPriority())) {
            url = Uri.parse(preloadJsConfig.getUrl()).buildUpon().appendQueryParameter("memory_cache_priority", "high").build().toString();
        } else {
            url = preloadJsConfig.getUrl();
        }
        Intrinsics.checkNotNullExpressionValue(url, "if (MEMORY_PRIORITY_HIGH…     config.url\n        }");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadJs == ");
        sb.append(url);
        printInfo(StringBuilderCache.release(sb));
        executeWithService(preloadJsConfig.getSerial(), new ALambdaS159S1200000_31(this, url, preloadJsConfig, 9));
    }

    private final void reportHitPreloadCache(String str, int i) {
        executeWithService(false, new ALambdaS37S1101000_31(str, this, i, 0));
    }

    public final void preloadTemplate(String str, PreloadStrategy preloadStrategy) {
        executeWithService(false, new ALambdaS159S1200000_31(str, this, preloadStrategy, 10));
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreLoadService
    public void putUrl(String redirectUrl, String url) {
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        Intrinsics.checkNotNullParameter(url, "url");
        this.mUrlMap.put(redirectUrl, url);
    }

    private final <TResult> void executeWithService(boolean z, Function0<? extends TResult> function0) {
        ACallableS418S0100000_31 aCallableS418S0100000_31 = new ACallableS418S0100000_31(function0, 9);
        if (z) {
            Task.call(aCallableS418S0100000_31);
        } else {
            Task.call(aCallableS418S0100000_31, this.mSerialExecutorService);
        }
    }

    public PreLoadService(Application application, String bid) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.application = application;
        this.bid = bid;
        this.mPreloadConfigs = new ConcurrentHashMap<>();
        this.mLock = new Object();
        this.mUrlMap = new ConcurrentHashMap<>();
        this.mSerialExecutorService = new TransmitThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        application.registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0pqu
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                this.a.onLowMemory();
            }
        });
        initWithConfig();
    }

    public final boolean downloadCDN(PreDownloadConfig preDownloadConfig, List<PreloadResourceInfo> list) {
        if (preDownloadConfig.getLoaderType() != PreloadSourceType.CDN) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try download CDN with ");
            sb.append(preDownloadConfig.getLoaderType());
            printInfo(StringBuilderCache.release(sb));
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = preDownloadConfig.getUrl().iterator();
        while (it.hasNext()) {
            Uri uri = Uri.parse((String) it.next());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
            String cdn = ExtKt.getCDN(uri, this.bid);
            if (cdn != null) {
                linkedHashSet.add(cdn);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return false;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            executeWithService(preDownloadConfig.getSerial(), new ALambdaS159S1200000_31(this, (PreLoadService) it2.next(), (String) list, (List<PreloadResourceInfo>) 8));
        }
        return true;
    }

    public final boolean downloadGecko(PreDownloadConfig preDownloadConfig, List<PreloadResourceInfo> list) {
        if (preDownloadConfig.getLoaderType() != PreloadSourceType.GECKO) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try download Gecko with ");
            sb.append(preDownloadConfig.getLoaderType());
            printInfo(StringBuilderCache.release(sb));
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = preDownloadConfig.getUrl().iterator();
        while (it.hasNext()) {
            Uri uri = Uri.parse((String) it.next());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
            String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "channel");
            if (strSafeGetQueryParameter != null) {
                linkedHashSet.add(strSafeGetQueryParameter);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return false;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            realLoadChannel(preDownloadConfig.getSerial(), (String) it2.next(), list);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad A[Catch: all -> 0x00c8, TryCatch #0 {, blocks: (B:16:0x001a, B:17:0x0021, B:18:0x0028, B:19:0x002f, B:21:0x0033, B:22:0x0037, B:24:0x003b, B:26:0x0042, B:28:0x005f, B:29:0x0073, B:31:0x0077, B:32:0x007b, B:34:0x007f, B:36:0x0086, B:40:0x0092, B:41:0x00ad, B:42:0x00c1), top: B:48:0x0009 }] */
    @Override // com.bytedance.ies.bullet.service.base.IPreLoadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getCache(java.lang.String r6, int r7) {
        /*
            r5 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r2 = r5.mLock
            monitor-enter(r2)
            r4 = 0
            if (r7 == 0) goto Lc1
            r0 = 1
            if (r7 == r0) goto L73
            r0 = 2
            if (r7 == r0) goto L2f
            r0 = 3
            if (r7 == r0) goto L28
            r0 = 4
            if (r7 == r0) goto L21
            r0 = 5
            if (r7 != r0) goto Lc6
            java.lang.String r0 = "cannot get channel cache from PreloadService"
            r5.printError(r0)     // Catch: java.lang.Throwable -> Lc8
            goto Lc6
        L21:
            java.lang.String r0 = "cannot get video cache from PreloadService"
            r5.printError(r0)     // Catch: java.lang.Throwable -> Lc8
            goto Lc6
        L28:
            java.lang.String r0 = "cannot get video cache from PreloadService"
            r5.printError(r0)     // Catch: java.lang.Throwable -> Lc8
            goto Lc6
        L2f:
            X.0pqq r0 = r5.mCache     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto L5d
            X.0pqy r3 = r0.LIZ(r6)     // Catch: java.lang.Throwable -> Lc8
        L37:
            boolean r0 = r3 instanceof X.C1531700pqv     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto L5f
            r0 = r3
            X.0pqv r0 = (X.C1531700pqv) r0     // Catch: java.lang.Throwable -> Lc8
            android.graphics.Typeface r0 = r0.LIZ     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto L5f
            r5.reportHitPreloadCache(r6, r7)     // Catch: java.lang.Throwable -> Lc8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r0 = "get cache typeface success from PreloadService, url is "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc8
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc8
            r5.printInfo(r0)     // Catch: java.lang.Throwable -> Lc8
            X.0pqv r3 = (X.C1531700pqv) r3     // Catch: java.lang.Throwable -> Lc8
            android.graphics.Typeface r4 = r3.LIZ     // Catch: java.lang.Throwable -> Lc8
            goto Lc6
        L5d:
            r3 = r4
            goto L37
        L5f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r0 = "cannot get cache typeface from PreloadService, url is "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc8
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc8
            r5.printError(r0)     // Catch: java.lang.Throwable -> Lc8
            goto Lc6
        L73:
            X.0pqq r0 = r5.mCache     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto L8d
            X.0pqy r3 = r0.LIZ(r6)     // Catch: java.lang.Throwable -> Lc8
        L7b:
            boolean r0 = r3 instanceof X.C1531660pqr     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto Lad
            r0 = r3
            X.0pqr r0 = (X.C1531660pqr) r0     // Catch: java.lang.Throwable -> Lc8
            com.facebook.common.references.CloseableReference<android.graphics.Bitmap> r0 = r0.LIZ     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> Lc8
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: java.lang.Throwable -> Lc8
            goto L90
        L8d:
            r3 = r4
            goto L7b
        L8f:
            r0 = r4
        L90:
            if (r0 == 0) goto Lad
            r5.reportHitPreloadCache(r6, r7)     // Catch: java.lang.Throwable -> Lc8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r0 = "get cache image success from PreloadService, url is "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc8
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc8
            r5.printInfo(r0)     // Catch: java.lang.Throwable -> Lc8
            X.0pqr r3 = (X.C1531660pqr) r3     // Catch: java.lang.Throwable -> Lc8
            com.facebook.common.references.CloseableReference<android.graphics.Bitmap> r4 = r3.LIZ     // Catch: java.lang.Throwable -> Lc8
            goto Lc6
        Lad:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r0 = "cannot get cache image from PreloadService， url is "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc8
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc8
            r5.printError(r0)     // Catch: java.lang.Throwable -> Lc8
            goto Lc6
        Lc1:
            java.lang.String r0 = "cannot get template cache from PreloadService, if has cache, use cache on load "
            r5.printError(r0)     // Catch: java.lang.Throwable -> Lc8
        Lc6:
            monitor-exit(r2)
            return r4
        Lc8:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.preload.PreLoadService.getCache(java.lang.String, int):java.lang.Object");
    }

    public final void preloadWithConfig(PreloadConfig config, PreloadStrategy preloadStrategy) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(preloadStrategy, "preloadStrategy");
        List<PreloadImageConfig> image = config.getImage();
        if (image != null) {
            if (frescoHasBeenInitialized()) {
                for (PreloadImageConfig preloadImageConfig : image) {
                    if (preloadImageConfig.getPriority() >= preloadStrategy.getPriority()) {
                        preloadImage(preloadImageConfig);
                    }
                }
            } else {
                printError("fresco not init when preload");
            }
        }
        List<PreloadFontConfig> font = config.getFont();
        if (font != null) {
            for (PreloadFontConfig preloadFontConfig : font) {
                if (preloadFontConfig.getPriority() >= preloadStrategy.getPriority()) {
                    preloadFont(preloadFontConfig);
                }
            }
        }
        List<PreloadVideoConfig> video = config.getVideo();
        if (video != null) {
            for (PreloadVideoConfig preloadVideoConfig : video) {
                if (preloadVideoConfig.getPriority() >= preloadStrategy.getPriority()) {
                    preloadVideo(preloadVideoConfig);
                }
            }
        }
        List<PreloadGeckoChannelConfig> geckoChannel = config.getGeckoChannel();
        if (geckoChannel != null) {
            for (PreloadGeckoChannelConfig preloadGeckoChannelConfig : geckoChannel) {
                if (preloadGeckoChannelConfig.getPriority() >= preloadStrategy.getPriority()) {
                    preloadChannel(preloadGeckoChannelConfig);
                }
            }
        }
    }

    private final void printLog(String str, LogLevel logLevel, String str2) {
        BulletLogger.INSTANCE.printLog(str, logLevel, str2);
    }

    private final void realLoadChannel(boolean z, String str, List<PreloadResourceInfo> list) {
        executeWithService(z, new ALambdaS159S1200000_31(this, (PreLoadService) str, (String) list, (List<PreloadResourceInfo>) 11));
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreLoadService
    public void preDownloadResource(PreDownloadConfig config, List<PreloadResourceInfo> list, Function2<? super Boolean, ? super PreLoadResult, Unit> function2) {
        BulletSettings bulletSettingsProvideBulletSettings;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!this.mInitSuccess) {
            initWithConfig();
        }
        if (this.bulletSettings == null) {
            ISettingService iSettingService = (ISettingService) getService(ISettingService.class);
            if (iSettingService != null) {
                bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
            } else {
                bulletSettingsProvideBulletSettings = null;
            }
            this.bulletSettings = bulletSettingsProvideBulletSettings;
        }
        Task.call(new ACallableS30S0400000_31(this, config, list, function2, 2), Task.BACKGROUND_EXECUTOR);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreLoadService
    public void preload(PreloadConfig preloadConfig, PreloadStrategy preloadStrategy, Function2<? super Boolean, ? super PreLoadResult, Unit> function2) {
        BulletSettings bulletSettingsProvideBulletSettings;
        Intrinsics.checkNotNullParameter(preloadConfig, "preloadConfig");
        Intrinsics.checkNotNullParameter(preloadStrategy, "preloadStrategy");
        if (!this.mInitSuccess) {
            initWithConfig();
        }
        if (this.bulletSettings == null) {
            ISettingService iSettingService = (ISettingService) getService(ISettingService.class);
            if (iSettingService != null) {
                bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
            } else {
                bulletSettingsProvideBulletSettings = null;
            }
            this.bulletSettings = bulletSettingsProvideBulletSettings;
        }
        if (this.mCache == null) {
            this.mCache = new C1531650pqq(generateMaxCacheSize());
        }
        Task.call(new ACallableS30S0400000_31(this, preloadConfig, preloadStrategy, function2, 3), Task.BACKGROUND_EXECUTOR);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreLoadService
    public void preload(String schema, PreloadStrategy preloadStrategy, Function2<? super Boolean, ? super PreLoadResult, Unit> function2) {
        BulletSettings bulletSettingsProvideBulletSettings;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(preloadStrategy, "preloadStrategy");
        if (!this.mInitSuccess) {
            initWithConfig();
        }
        if (this.bulletSettings == null) {
            ISettingService iSettingService = (ISettingService) getService(ISettingService.class);
            if (iSettingService != null) {
                bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
            } else {
                bulletSettingsProvideBulletSettings = null;
            }
            this.bulletSettings = bulletSettingsProvideBulletSettings;
        }
        if (this.mCache == null) {
            this.mCache = new C1531650pqq(generateMaxCacheSize());
        }
        Task.call(new ACallableS16S1300000_31(this, function2, preloadStrategy, schema, 3), Task.BACKGROUND_EXECUTOR);
    }
}
