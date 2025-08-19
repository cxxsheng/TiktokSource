package com.bytedance.ies.bullet.kit.resourceloader;

import X.C1531300pqH;
import X.C1531360pqN;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.resourceloader.model.ResourceLoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ICdnDownloadDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DownloaderDepend implements ICdnDownloadDepender {
    public static final C1531360pqN Companion = new Object() { // from class: X.0pqN
    };
    public static final Method methodSetCacheLifeMaxTime;
    public final long cacheMaxTime;

    private final boolean isMainThread() {
        return Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0pqN] */
    static {
        Object objCreateFailure;
        try {
            objCreateFailure = DownloadTask.class.getDeclaredMethod("setCacheLifeTimeMax", Long.TYPE);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.dow13", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        methodSetCacheLifeMaxTime = (Method) objCreateFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DownloaderDepend() {
        /*
            r4 = this;
            r4.<init>()
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r1 = r0.instance()
            java.lang.Class<com.bytedance.ies.bullet.service.base.ISettingService> r0 = com.bytedance.ies.bullet.service.base.ISettingService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r0 = r1.get(r0)
            com.bytedance.ies.bullet.service.base.ISettingService r0 = (com.bytedance.ies.bullet.service.base.ISettingService) r0
            if (r0 == 0) goto L36
            com.bytedance.ies.bullet.service.base.BulletSettings r0 = r0.provideBulletSettings()
            if (r0 == 0) goto L36
            int r0 = r0.getCdnCacheMaxAge()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L36
            int r0 = r1.intValue()
        L2b:
            int r0 = r0 * 24
            int r0 = r0 * 60
            long r2 = (long) r0
            r0 = 60
            long r2 = r2 * r0
            r4.cacheMaxTime = r2
            return
        L36:
            r0 = 14
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.resourceloader.DownloaderDepend.<init>():void");
    }

    private final List<HttpHeader> getExtraHeaders(TaskConfig taskConfig) {
        Map<String, String> injectedHttpHeaders = taskConfig.getInjectedHttpHeaders();
        if (injectedHttpHeaders != null) {
            ArrayList arrayList = new ArrayList(injectedHttpHeaders.size());
            for (Map.Entry<String, String> entry : injectedHttpHeaders.entrySet()) {
                arrayList.add(new HttpHeader(entry.getKey(), entry.getValue()));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    private final boolean checkExpired(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.getCacheExpiredTime() > 0) {
            if (System.currentTimeMillis() > downloadInfo.getCacheExpiredTime()) {
                RLLogger rLLogger = RLLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DownloaderDepend checkExpired was expired url == ");
                sb.append(downloadInfo.getUrl());
                String strRelease = StringBuilderCache.release(sb);
                rLLogger.getClass();
                RLLogger.LIZLLL(strRelease);
            }
            if (System.currentTimeMillis() <= downloadInfo.getCacheExpiredTime()) {
                return false;
            }
            return true;
        }
        return true;
    }

    private final String getMutableCdnURL(C1531300pqH c1531300pqH, String str, String str2) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        if (c1531300pqH == null) {
            return null;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.forest.model.ForestEnvType");
            Intrinsics.checkNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "null cannot be cast to non-null type java.lang.Class<out kotlin.Enum<*>>");
            ResourceLoaderType resourceLoaderType = c1531300pqH.LIZ;
            if (resourceLoaderType == ResourceLoaderType.PPE) {
                Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("valueOf", String.class);
                method.setAccessible(true);
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{"PPE"});
            } else if (resourceLoaderType == ResourceLoaderType.BOE) {
                Method method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("valueOf", String.class);
                method2.setAccessible(true);
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{"BOE"});
            } else {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.forest.model.ForestEnvData");
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getConstructor(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass(), String.class).newInstance(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, c1531300pqH.LIZIZ);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.forest.Forest$Companion");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3.getDeclaredMethod("injectEnv", objNewInstance.getClass()), GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.forest.Forest").getField("Companion").get(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3.getClass()), new Object[]{objNewInstance});
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.forest.chain.fetchers.GeckoXAdapter");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName5 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.forest.chain.fetchers.GeckoXAdapter$Companion");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName5.getDeclaredMethod("addCommonParamsForCDNMultiVersionURL", String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4.getField("Companion").get(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName5.getClass()), new Object[]{str});
            if (!(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 instanceof String)) {
                return null;
            }
            return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.dow13", "gmut1cdurl", "java/lang/Exception", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error", e.getMessage()));
            LoggerContext loggerContext = new LoggerContext();
            loggerContext.pushStage("resourceSession", str2);
            hybridLogger.getClass();
            HybridLogger.LJIIIIZZ("XResourceLoader", "getMutableCdnURL error", mapMapOf, loggerContext);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0181  */
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ICdnDownloadDepender
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void downloadResourceFile(java.lang.String r26, boolean r27, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r28, X.InterfaceC1531350pqM r29) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.resourceloader.DownloaderDepend.downloadResourceFile(java.lang.String, boolean, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig, X.0pqM):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(4:4|(1:6)(1:32)|7|(1:9))(1:33)|10|(1:12)(1:31)|13|(13:15|(1:17)(1:28)|18|(1:20)(1:27)|21|(0)|26|43|34|(1:36)(1:38)|37|41|42)(1:29)|30|26|43|34|(0)(0)|37|41|42) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01cc, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x01cd, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.b.ie.bul.ki.res1.dow13", "dowwdow4", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r3));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b7 A[Catch: all -> 0x01cc, TryCatch #0 {all -> 0x01cc, blocks: (B:34:0x01b3, B:36:0x01b7, B:37:0x01c6), top: B:43:0x01b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ca  */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void downloadWithDownloader(final android.app.Application r28, final java.lang.String r29, final com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r30, final java.lang.String r31, final java.lang.String r32, final boolean r33, final java.io.File r34, final int r35, final X.InterfaceC1531350pqM r36) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.resourceloader.DownloaderDepend.downloadWithDownloader(android.app.Application, java.lang.String, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig, java.lang.String, java.lang.String, boolean, java.io.File, int, X.0pqM):void");
    }
}
