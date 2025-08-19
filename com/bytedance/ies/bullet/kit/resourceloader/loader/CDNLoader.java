package com.bytedance.ies.bullet.kit.resourceloader.loader;

import X.C1530030poE;
import X.C1530060poH;
import X.C1530110poM;
import X.InterfaceC1531350pqM;
import Y.ACallableS18S1100000_31;
import Y.ACallableS29S1200000_31;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.ies.bullet.kit.resourceloader.TimeInterval;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.ResourceType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CDNLoader extends IXResourceLoader {
    public final String LIZ = "CDN";

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final String getTAG() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CDNLoader@");
        sb.append(this);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final ResourceInfo loadSync(ResourceInfo input, TaskConfig config) throws InterruptedException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        LIZIZ(input, config, true, new ALambdaS589S0200000_13(objectRef, (Ref.ObjectRef<ResourceInfo>) countDownLatch, (CountDownLatch) 2), new Function4<Integer, Throwable, ResourceInfo, Long, Unit>() { // from class: com.bytedance.ies.bullet.kit.resourceloader.loader.CDNLoader.loadSync.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.ies.bullet.service.base.ResourceInfo, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Throwable th, ResourceInfo resourceInfo, Long l) {
                num.intValue();
                ResourceInfo info = resourceInfo;
                l.longValue();
                Intrinsics.checkNotNullParameter(th, "<anonymous parameter 1>");
                Intrinsics.checkNotNullParameter(info, "info");
                objectRef.element = info;
                booleanRef.element = false;
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        });
        countDownLatch.await(config.getLoadTimeOut(), TimeUnit.MILLISECONDS);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("cdnUrl", config.getCdnUrl()), TuplesKt.to("taskConfig", config.toString()), TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("success", Boolean.valueOf(booleanRef.element)));
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        hybridLogger.i("XResourceLoader", "CDNLoader loadSync", mapMapOf, loggerContext);
        return (ResourceInfo) objectRef.element;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void loadAsync(ResourceInfo input, TaskConfig config, Function1<? super ResourceInfo, Unit> resolve, final Function1<? super Throwable, Unit> reject) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("cdnUrl", config.getCdnUrl()), TuplesKt.to("taskConfig", config.toString()), TuplesKt.to("url", input.getSrcUri().toString()));
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        hybridLogger.i("XResourceLoader", "CDNLoader loadAsync", mapMapOf, loggerContext);
        LIZIZ(input, config, false, new ALambdaS950S0100000_13(resolve, (Function1<? super ResourceInfo, Unit>) 3), new Function4<Integer, Throwable, ResourceInfo, Long, Unit>() { // from class: com.bytedance.ies.bullet.kit.resourceloader.loader.CDNLoader.loadAsync.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Throwable th, ResourceInfo resourceInfo, Long l) {
                num.intValue();
                Throwable throwable = th;
                ResourceInfo info = resourceInfo;
                l.longValue();
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(info, "info");
                reject.invoke(throwable);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZ(final String str, final boolean z, TaskConfig taskConfig, final Function1<? super C1530060poH, Unit> function1, final Function1<? super Throwable, Unit> function12) {
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CDNLoader downloadResourceFile,uri=");
        sb.append(str);
        sb.append(", syncCall=");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        rLLogger.getClass();
        RLLogger.LIZLLL(strRelease);
        getService().getResourceConfig().getDownloadDepender().downloadResourceFile(str, z, taskConfig, new InterfaceC1531350pqM() { // from class: X.0po7
            @Override // X.InterfaceC1531350pqM
            public final void LIZ(C1530080poJ infoRL) {
                Intrinsics.checkNotNullParameter(infoRL, "infoRL");
                RLLogger rLLogger2 = RLLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CDNLoader onSuccess,uri=");
                sb2.append(str);
                sb2.append(", syncCall=");
                sb2.append(z);
                sb2.append(",isCache=");
                sb2.append(infoRL.LIZIZ);
                String strRelease2 = StringBuilderCache.release(sb2);
                rLLogger2.getClass();
                RLLogger.LIZ(strRelease2);
                ACallableS29S1200000_31 aCallableS29S1200000_31 = new ACallableS29S1200000_31(function1, str, infoRL, 2);
                this.getClass();
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    aCallableS29S1200000_31.call();
                } else {
                    Task.call(aCallableS29S1200000_31, Task.UI_THREAD_EXECUTOR);
                }
            }

            @Override // X.InterfaceC1531350pqM
            public final void onFailed(String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                RLLogger rLLogger2 = RLLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CDNLoader onFailed,uri=");
                sb2.append(str);
                sb2.append(", message=");
                sb2.append(errorMessage);
                String strRelease2 = StringBuilderCache.release(sb2);
                rLLogger2.getClass();
                RLLogger.LIZ(strRelease2);
                ACallableS18S1100000_31 aCallableS18S1100000_31 = new ACallableS18S1100000_31(function12, errorMessage, 3);
                this.getClass();
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    aCallableS18S1100000_31.call();
                } else {
                    Task.call(aCallableS18S1100000_31, Task.UI_THREAD_EXECUTOR);
                }
            }
        });
    }

    public final void LIZIZ(final ResourceInfo resourceInfo, final TaskConfig taskConfig, boolean z, final Function2<? super ResourceInfo, ? super Long, Unit> function2, final Function4<? super Integer, ? super Throwable, ? super ResourceInfo, ? super Long, Unit> function4) {
        Uri uri;
        final LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", taskConfig.getResourceLoaderSession());
        setInterval(new TimeInterval());
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (taskConfig.getCdnUrl().length() == 0) {
            uri = resourceInfo.getSrcUri();
        } else {
            uri = Uri.parse(taskConfig.getCdnUrl());
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XResourceLoader", "CDNLoader realLoad", MapsKt__MapsKt.mapOf(TuplesKt.to("cdnUrl", taskConfig.getCdnUrl()), TuplesKt.to("taskConfig", taskConfig.toString()), TuplesKt.to("url", resourceInfo.getSrcUri().toString())), loggerContext);
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        final Uri uri2 = uri;
        final Uri uri3 = uri;
        Function1<C1530060poH, Unit> function1 = new Function1<C1530060poH, Unit>() { // from class: com.bytedance.ies.bullet.kit.resourceloader.loader.CDNLoader$realLoad$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1530060poH c1530060poH) throws JSONException {
                C1530030poE c1530030poE;
                C1530060poH it = c1530060poH;
                Intrinsics.checkNotNullParameter(it, "it");
                C1530110poM c1530110poM = it.LIZ;
                File file = null;
                if ((c1530110poM instanceof C1530030poE) && c1530110poM != null) {
                    c1530030poE = (C1530030poE) c1530110poM;
                    if (c1530030poE != null) {
                        file = c1530030poE.LIZ;
                    }
                } else {
                    c1530030poE = null;
                }
                JSONObject metrics = resourceInfo.getPerformanceInfo().getMetrics();
                if (metrics != null) {
                    metrics.put("cdn_total", this.getInterval().getTotalTime());
                }
                if (file != null && file.exists()) {
                    HybridLogger.INSTANCE.i("XResourceLoader", "fetch cdn successfully", MapsKt__MapsKt.mapOf(TuplesKt.to("taskConfig", taskConfig.toString()), TuplesKt.to("url", uri3.toString())), loggerContext);
                    Function2<ResourceInfo, Long, Unit> function22 = function2;
                    ResourceInfo resourceInfo2 = resourceInfo;
                    Uri uri4 = uri3;
                    resourceInfo2.setFilePath(file.getAbsolutePath());
                    resourceInfo2.setType(ResourceType.DISK);
                    resourceInfo2.setFrom(ResourceFrom.CDN);
                    resourceInfo2.setCache(c1530030poE.LIZIZ);
                    JSONArray pipelineStatus = resourceInfo2.getPipelineStatus();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", "CDN");
                    jSONObject.put("status", "success");
                    pipelineStatus.put(jSONObject);
                    resourceInfo2.setCdnSafeUrl(uri4.toString());
                    function22.invoke(resourceInfo2, Long.valueOf(jElapsedRealtime));
                } else {
                    HybridLogger.INSTANCE.i("XResourceLoader", "fetch cdn failed", MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "[cdn] resource not found on url:"), TuplesKt.to("taskConfig", taskConfig.toString()), TuplesKt.to("url", uri3)), loggerContext);
                    Function4<Integer, Throwable, ResourceInfo, Long, Unit> function42 = function4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[cdn] resource not found on url:");
                    sb.append(resourceInfo.getSrcUri());
                    function42.invoke(0, new FileNotFoundException(StringBuilderCache.release(sb)), resourceInfo, Long.valueOf(jElapsedRealtime));
                }
                return Unit.INSTANCE;
            }
        };
        Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.bytedance.ies.bullet.kit.resourceloader.loader.CDNLoader$realLoad$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable throwable = th;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                ResourceInfo resourceInfo2 = resourceInfo;
                CDNLoader cDNLoader = this;
                JSONObject metrics = resourceInfo2.getPerformanceInfo().getMetrics();
                if (metrics != null) {
                    metrics.put("cdn_total", cDNLoader.getInterval().getTotalTime());
                }
                JSONArray pipelineStatus = resourceInfo2.getPipelineStatus();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "CDN");
                jSONObject.put("status", "failed");
                jSONObject.put("message", throwable.getMessage());
                pipelineStatus.put(jSONObject);
                ResourceInfo resourceInfo3 = resourceInfo;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cdn ");
                String message = throwable.getMessage();
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                resourceInfo3.setCdnFailedMessage(StringBuilderCache.release(sb));
                HybridLogger.INSTANCE.i("XResourceLoader", "fetch cdn failed", MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, throwable.getMessage()), TuplesKt.to("taskConfig", taskConfig.toString()), TuplesKt.to("url", uri2.toString())), loggerContext);
                function4.invoke(1, throwable, resourceInfo, Long.valueOf(jElapsedRealtime));
                return Unit.INSTANCE;
            }
        };
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CDNLoader loadFromCDN,uri=");
        sb.append(uri2);
        sb.append(", syncCall=");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        rLLogger.getClass();
        RLLogger.LIZLLL(strRelease);
        String scheme = uri2.getScheme();
        if (scheme != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != -1772600516) {
                if (iHashCode != 3213448) {
                    String string = uri2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                    LIZ(string, z, taskConfig, function1, function12);
                    return;
                } else {
                    String string2 = uri2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "uri.toString()");
                    LIZ(string2, z, taskConfig, function1, function12);
                    return;
                }
            }
            if (scheme.equals("lynxview")) {
                ResourceLoaderUtils.INSTANCE.getClass();
                String strLIZIZ = ResourceLoaderUtils.LIZIZ(uri2);
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                LIZ(strLIZIZ, z, taskConfig, function1, function12);
                return;
            }
        }
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("cdnUrl", uri2.toString()), TuplesKt.to("taskConfig", taskConfig.toString()));
        LoggerContext loggerContext2 = new LoggerContext();
        loggerContext2.pushStage("resourceSession", taskConfig.getResourceLoaderSession());
        hybridLogger.i("XResourceLoader", "CDNLoader cdn Invalid URL", mapMapOf, loggerContext2);
        function12.invoke(new IllegalArgumentException("cdn Invalid URL"));
    }
}
