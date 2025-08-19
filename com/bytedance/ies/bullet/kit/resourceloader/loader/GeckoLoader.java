package com.bytedance.ies.bullet.kit.resourceloader.loader;

import X.C1529860pnx;
import X.C1529950po6;
import X.C1530020poD;
import X.C1530030poE;
import X.C1530060poH;
import X.C1530110poM;
import android.content.SharedPreferences;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.TimeInterval;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.resourceloader.monitor.RLReportInfo;
import com.bytedance.ies.bullet.secure.GeckoLoaderSecureManager;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.ResourceType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GeckoLoader extends IXResourceLoader {
    public final String LIZ = "GECKO";

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final String getTAG() {
        return this.LIZ;
    }

    static {
        new Object() { // from class: X.0poI
        };
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoLoader@");
        sb.append(this);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(TaskConfig taskConfig) {
        return ResourceLoader.INSTANCE.with(taskConfig.getBid(), "default_bid").getResourceConfig().getGeckoConfig(taskConfig.getAccessKey()).getLoaderDepender().getSdkVersion();
    }

    public static File LIZJ(String str, TaskConfig taskConfig) {
        String accessKey = taskConfig.getAccessKey();
        GeckoConfig geckoConfig = ResourceLoader.INSTANCE.with(taskConfig.getBid(), "default_bid").getResourceConfig().getGeckoConfig(taskConfig.getAccessKey());
        String geckoOfflineDir = geckoConfig.getLoaderDepender().getGeckoOfflineDir(geckoConfig.getOfflineDir(), accessKey, str);
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoLoader using gecko info [accessKey=");
        sb.append(accessKey);
        sb.append(",filePath=");
        sb.append(geckoOfflineDir);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        rLLogger.getClass();
        RLLogger.LIZ(strRelease);
        if (geckoOfflineDir == null || geckoOfflineDir.length() == 0) {
            return null;
        }
        return new File(geckoOfflineDir);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final ResourceInfo loadSync(ResourceInfo input, TaskConfig config) throws InterruptedException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        loadAsync(input, config, new ALambdaS486S0200000_13(objectRef, (Ref.ObjectRef<ResourceInfo>) countDownLatch, (CountDownLatch) 16), new Function1<Throwable, Unit>() { // from class: com.bytedance.ies.bullet.kit.resourceloader.loader.GeckoLoader.loadSync.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                booleanRef.element = false;
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        });
        countDownLatch.await(config.getLoadTimeOut(), TimeUnit.MILLISECONDS);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("loadSuccess", Boolean.valueOf(booleanRef.element)));
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        hybridLogger.i("XResourceLoader", "GeckoLoader sync load", mapMapOf, loggerContext);
        return (ResourceInfo) objectRef.element;
    }

    public static C1530030poE LJFF(ResourceInfo resourceInfo, final TaskConfig taskConfig) throws JSONException, FileNotFoundException {
        C1530030poE c1530030poE;
        Object objCreateFailure;
        String geckoFailMessage;
        TimeInterval timeInterval = new TimeInterval();
        final String channel = taskConfig.getChannel();
        final String bundle = taskConfig.getBundle();
        Lazy<GeckoLoaderSecureManager> lazy = GeckoLoaderSecureManager.LIZIZ;
        int i = lazy.getValue().LIZ;
        if (i != 0 && (StringsKt__StringsKt.contains$default((CharSequence) channel, (CharSequence) "../", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) bundle, (CharSequence) "../", false, 2, (Object) null))) {
            final ResourceLoaderConfig config = ResourceLoader.INSTANCE.with(taskConfig.getBid(), "default_bid").getResourceConfig();
            SharedPreferences sharedPreferences = C1529860pnx.LIZ;
            final int i2 = lazy.getValue().LIZ;
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Task.callInBackground(new Callable() { // from class: X.0po2
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    InterfaceC1529930po4 commonService = config.getCommonService();
                    TaskConfig taskConfig2 = taskConfig;
                    RLReportInfo rLReportInfo = new RLReportInfo("res_gecko_loader_secure");
                    String str = channel;
                    String str2 = bundle;
                    int i3 = i2;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("channel", str);
                    jSONObject.put("bundle", str2);
                    jSONObject.put("loader", "ResourceLoader");
                    jSONObject.put("mode", i3);
                    rLReportInfo.LIZLLL = jSONObject;
                    rLReportInfo.LJ = Boolean.TRUE;
                    commonService.LIZ(taskConfig2, rLReportInfo);
                    return Unit.INSTANCE;
                }
            });
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("security check failed: gecko loader path traversal, mode: ");
            sb.append(i);
            sb.append(", channel: ");
            sb.append(channel);
            sb.append(", bundle: ");
            sb.append(bundle);
            hybridLogger.e("XResourceLoader", StringBuilderCache.release(sb), null, null);
            if (i == 2) {
                resourceInfo.setGeckoFailMessage("security check failed: gecko loader path traversal");
                resourceInfo.setCache(false);
                return null;
            }
        }
        LoaderUtil.INSTANCE.getClass();
        C1530060poH c1530060poHLJ = LJ(C1530020poD.LIZIZ(LoaderUtil.LIZ(channel, bundle)), taskConfig, channel);
        if (c1530060poHLJ != null) {
            C1530110poM c1530110poM = c1530060poHLJ.LIZ;
            if ((c1530110poM instanceof C1530030poE) && c1530110poM != null) {
                c1530030poE = (C1530030poE) c1530110poM;
            } else {
                c1530030poE = null;
            }
        } else {
            c1530030poE = null;
        }
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("GeckoLoader async load uri: ");
        sb2.append(resourceInfo.getSrcUri());
        sb2.append(" gecko only local");
        String strRelease = StringBuilderCache.release(sb2);
        rLLogger.getClass();
        RLLogger.LIZ(strRelease);
        JSONObject metrics = resourceInfo.getPerformanceInfo().getMetrics();
        if (metrics != null) {
            try {
                objCreateFailure = Long.valueOf(JSONObjectProtectorUtils.getLong(metrics, "gecko_local"));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.loa.GeckoLoader", "loadGeckoFile", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0L;
            }
            metrics.put("gecko_local", ((Number) objCreateFailure).longValue() + timeInterval.LIZ());
        }
        if (c1530030poE != null && c1530030poE.LIZ.exists()) {
            try {
                if (Intrinsics.areEqual(taskConfig.getResTag(), "template")) {
                    FileInputStream fileInputStream = new FileInputStream(c1530030poE.LIZ);
                    if (fileInputStream.available() == 0) {
                        resourceInfo.setGeckoFailMessage("gecko size 0");
                        fileInputStream.close();
                        resourceInfo.setCache(false);
                        return null;
                    }
                    fileInputStream.close();
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return c1530030poE;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ki.res1.loa.GeckoLoader", "loadGeckoFile", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                return c1530030poE;
            }
        }
        if (taskConfig.getAccessKey().length() == 0 && ((geckoFailMessage = resourceInfo.getGeckoFailMessage()) == null || geckoFailMessage.length() == 0)) {
            resourceInfo.setGeckoFailMessage("gecko accessKey invalid");
        } else {
            resourceInfo.setGeckoFailMessage("gecko File Not Found");
        }
        resourceInfo.setCache(false);
        return null;
    }

    public final void LJII(ResourceInfo resourceInfo, TaskConfig taskConfig, C1529950po6 c1529950po6) throws JSONException {
        if (taskConfig.getOnlyLocal()) {
            resourceInfo.setGeckoFailMessage("gecko only local");
            JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", this.LIZ);
            jSONObject.put("status", "failed");
            jSONObject.put("detail", resourceInfo);
            pipelineStatus.put(jSONObject);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "gecko only local"));
            LoggerContext loggerContext = new LoggerContext();
            loggerContext.pushStage("resourceSession", taskConfig.getResourceLoaderSession());
            hybridLogger.i("XResourceLoader", "GeckoLoader pull Gecko package sync failed", mapMapOf, loggerContext);
            c1529950po6.onUpdateFailed(CollectionsKt__CollectionsKt.mutableListOf(taskConfig.getChannel()), new Exception("gecko only local"));
        }
        Uri uriLIZIZ = C1530020poD.LIZIZ(taskConfig.getChannel());
        taskConfig.setUseInteraction(1);
        LIZ(uriLIZIZ, taskConfig, c1529950po6);
    }

    public static void LIZ(Uri uri, TaskConfig taskConfig, OnUpdateListener onUpdateListener) {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("taskConfig", taskConfig.toString()), TuplesKt.to("url", uri.toString()));
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", taskConfig.getResourceLoaderSession());
        hybridLogger.i("XResourceLoader", "trigger gecko update", mapMapOf, loggerContext);
        if (Intrinsics.areEqual(uri.getScheme(), "local_file") && Intrinsics.areEqual(uri.getAuthority(), "relative")) {
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            if (path.length() > 1 && StringsKt__StringsJVMKt.startsWith$default(path, "/", false, 2, null)) {
                String strSubstring = path.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                ArrayList arrayList = new ArrayList();
                arrayList.add(strSubstring);
                ResourceLoader.INSTANCE.with(taskConfig.getBid(), "default_bid").getResourceConfig().getGeckoConfig(taskConfig.getAccessKey()).getLoaderDepender().checkUpdate(taskConfig, arrayList, onUpdateListener);
                return;
            }
            onUpdateListener.onUpdateFailed(new ArrayList(), new Exception("update failed because channel is null"));
        }
    }

    public static C1530060poH LJ(Uri uri, TaskConfig taskConfig, String str) throws FileNotFoundException {
        File fileLIZJ;
        try {
            String scheme = uri.getScheme();
            if (scheme != null && scheme.hashCode() == 1303296464 && scheme.equals("local_file")) {
                String authority = uri.getAuthority();
                if (authority != null) {
                    int iHashCode = authority.hashCode();
                    String str2 = "";
                    if (iHashCode != -554435892) {
                        if (iHashCode == 1728122231 && authority.equals("absolute")) {
                            String path = uri.getPath();
                            if (path != null) {
                                str2 = path;
                            }
                            fileLIZJ = new File(str2);
                            C1530060poH c1530060poH = new C1530060poH(uri);
                            RLLogger.INSTANCE.getClass();
                            RLLogger.LIZ("load from gecko success");
                            C1530030poE c1530030poE = new C1530030poE(fileLIZJ);
                            GeckoConfig geckoConfig = ResourceLoader.INSTANCE.with(taskConfig.getBid(), "default_bid").getResourceConfig().getGeckoConfig(taskConfig.getAccessKey());
                            c1530030poE.LIZJ = Long.valueOf(geckoConfig.getLoaderDepender().getChannelVersion(geckoConfig.getOfflineDir(), taskConfig.getAccessKey(), str));
                            c1530060poH.LIZ = c1530030poE;
                            return c1530060poH;
                        }
                    } else if (authority.equals("relative")) {
                        String path2 = uri.getPath();
                        if (path2 != null) {
                            str2 = path2;
                        }
                        fileLIZJ = LIZJ(str2, taskConfig);
                        if (fileLIZJ == null) {
                            return null;
                        }
                        C1530060poH c1530060poH2 = new C1530060poH(uri);
                        RLLogger.INSTANCE.getClass();
                        RLLogger.LIZ("load from gecko success");
                        C1530030poE c1530030poE2 = new C1530030poE(fileLIZJ);
                        GeckoConfig geckoConfig2 = ResourceLoader.INSTANCE.with(taskConfig.getBid(), "default_bid").getResourceConfig().getGeckoConfig(taskConfig.getAccessKey());
                        c1530030poE2.LIZJ = Long.valueOf(geckoConfig2.getLoaderDepender().getChannelVersion(geckoConfig2.getOfflineDir(), taskConfig.getAccessKey(), str));
                        c1530060poH2.LIZ = c1530030poE2;
                        return c1530060poH2;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri);
                sb.append(" not found");
                throw new FileNotFoundException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(uri);
            sb2.append(" not found");
            throw new FileNotFoundException(StringBuilderCache.release(sb2));
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.loa.GeckoLoader", "innerLoadFromGeckoFile", "java/io/FileNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }

    public final boolean LJI(ResourceInfo resourceInfo, boolean z, TaskConfig taskConfig, C1530030poE c1530030poE) throws JSONException {
        long jLongValue;
        if (c1530030poE == null) {
            return false;
        }
        resourceInfo.setCache(z);
        resourceInfo.setFilePath(c1530030poE.LIZ.getAbsolutePath());
        resourceInfo.setType(ResourceType.DISK);
        resourceInfo.setFrom(ResourceFrom.GECKO);
        Long l = c1530030poE.LIZJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        resourceInfo.setVersion(jLongValue);
        JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.LIZ);
        jSONObject.put("status", "success");
        pipelineStatus.put(jSONObject);
        resourceInfo.setSdkVersion(LIZLLL(taskConfig));
        resourceInfo.setChannel(taskConfig.getChannel());
        resourceInfo.setBundle(taskConfig.getBundle());
        resourceInfo.setAccessKey(taskConfig.getAccessKey());
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void loadAsync(ResourceInfo input, TaskConfig config, Function1<? super ResourceInfo, Unit> resolve, Function1<? super Throwable, Unit> reject) throws JSONException, FileNotFoundException {
        boolean z;
        int iIntValue;
        C1530030poE c1530030poE;
        long jLongValue;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        setInterval(new TimeInterval());
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XResourceLoader", "GeckoLoader start to async load from gecko", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", config.getChannel()), TuplesKt.to("bundle", config.getBundle()), TuplesKt.to("ak", config.getAccessKey()), TuplesKt.to("url", input.getSrcUri().toString())), loggerContext);
        input.setGeckoFailMessage("");
        if (!config.getUseGeckoLoader()) {
            input.setGeckoFailMessage("gecko disable");
            JSONArray pipelineStatus = input.getPipelineStatus();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", this.LIZ);
            jSONObject.put("status", "failed");
            jSONObject.put("detail", input.getGeckoFailMessage());
            pipelineStatus.put(jSONObject);
            JSONObject metrics = input.getPerformanceInfo().getMetrics();
            if (metrics != null) {
                metrics.put("gecko_total", getInterval().getTotalTime());
            }
            hybridLogger.i("XResourceLoader", "GeckoLoader async load gecko disable", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("useGeckoLoader", Boolean.valueOf(config.getUseGeckoLoader()))), loggerContext);
            reject.invoke(new Throwable("gecko disable"));
            return;
        }
        if (config.getChannel().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Object objCreateFailure = null;
        resourceFrom = null;
        resourceFrom = null;
        resourceFrom = null;
        ResourceFrom resourceFrom = null;
        if (z) {
            C1530060poH c1530060poHLJ = LJ(input.getSrcUri(), config, config.getChannel());
            if (c1530060poHLJ != null) {
                C1530110poM c1530110poM = c1530060poHLJ.LIZ;
                if ((c1530110poM instanceof C1530030poE) && c1530110poM != null && (c1530030poE = (C1530030poE) c1530110poM) != null && c1530030poE.LIZ.exists()) {
                    input.setFilePath(c1530030poE.LIZ.getAbsolutePath());
                    input.setType(ResourceType.DISK);
                    input.setCache(true);
                    String authority = input.getSrcUri().getAuthority();
                    if (authority != null) {
                        int iHashCode = authority.hashCode();
                        if (iHashCode != -554435892) {
                            if (iHashCode == 1728122231 && authority.equals("absolute")) {
                                resourceFrom = ResourceFrom.LOCAL_FILE;
                            }
                        } else if (authority.equals("relative")) {
                            resourceFrom = ResourceFrom.GECKO;
                        }
                    }
                    input.setFrom(resourceFrom);
                    JSONArray pipelineStatus2 = input.getPipelineStatus();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", this.LIZ);
                    jSONObject2.put("status", "success");
                    pipelineStatus2.put(jSONObject2);
                    Long l = c1530030poE.LIZJ;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    input.setVersion(jLongValue);
                    input.setSdkVersion(LIZLLL(config));
                    hybridLogger.i("XResourceLoader", "GeckoLoader async load url success", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("resourceInfo", input.toString())), loggerContext);
                    JSONObject metrics2 = input.getPerformanceInfo().getMetrics();
                    if (metrics2 != null) {
                        metrics2.put("gecko_total", getInterval().getTotalTime());
                    }
                    resolve.invoke(input);
                    return;
                }
            }
            input.setGeckoFailMessage("GFM:Channel/Bundle invalid");
            JSONArray pipelineStatus3 = input.getPipelineStatus();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", this.LIZ);
            jSONObject3.put("status", "failed");
            jSONObject3.put("detail", input.getGeckoFailMessage());
            pipelineStatus3.put(jSONObject3);
            JSONObject metrics3 = input.getPerformanceInfo().getMetrics();
            if (metrics3 != null) {
                metrics3.put("gecko_total", getInterval().getTotalTime());
            }
            hybridLogger.i("XResourceLoader", "GeckoLoader async load url failed,channel is empty for gecko", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString())), loggerContext);
            reject.invoke(new IllegalArgumentException("channel is empty for gecko"));
            return;
        }
        String accessKey = config.getAccessKey();
        if (config.getAccessKey().length() == 0) {
            hybridLogger.i("XResourceLoader", "GeckoLoader config accessKey not found, using default", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString())), loggerContext);
        }
        GeckoConfig geckoConfig = ResourceLoader.INSTANCE.with(config.getBid(), "default_bid").getResourceConfig().getGeckoConfig(accessKey);
        if (accessKey.length() == 0) {
            accessKey = geckoConfig.getAccessKey();
        }
        try {
            String queryParameter = input.getSrcUri().getQueryParameter("dynamic");
            if (queryParameter != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(queryParameter));
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.loa.GeckoLoader", "loas", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        Integer dynamic = config.getDynamic();
        if (dynamic != null) {
            iIntValue = dynamic.intValue();
        } else if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        hybridLogger2.i("XResourceLoader", "GeckoLoader load detail", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("accessKey", accessKey), TuplesKt.to("channel", config.getChannel()), TuplesKt.to("bundle", config.getBundle()), TuplesKt.to("dynamic", Integer.valueOf(iIntValue)), TuplesKt.to("config", config.toString())), loggerContext);
        C1529950po6 c1529950po6 = new C1529950po6(input, this, config, loggerContext, resolve, reject);
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (LJI(input, true, config, LJFF(input, config))) {
                            JSONObject metrics4 = input.getPerformanceInfo().getMetrics();
                            if (metrics4 != null) {
                                metrics4.put("gecko_total", getInterval().getTotalTime());
                            }
                            hybridLogger2.i("XResourceLoader", "GeckoLoader async load uri gecko success", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("dynamic", String.valueOf(iIntValue))), loggerContext);
                            resolve.invoke(input);
                            return;
                        }
                        JSONObject metrics5 = input.getPerformanceInfo().getMetrics();
                        if (metrics5 != null) {
                            metrics5.put("gecko_total", getInterval().getTotalTime());
                        }
                        hybridLogger2.i("XResourceLoader", "GeckoLoader async load uri gecko file not found", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("dynamic", String.valueOf(iIntValue))), loggerContext);
                        reject.invoke(new Throwable("Gecko File not found"));
                        return;
                    }
                } else {
                    input.setCache(false);
                    if (config.getOnlyLocal()) {
                        JSONObject metrics6 = input.getPerformanceInfo().getMetrics();
                        if (metrics6 != null) {
                            metrics6.put("gecko_total", getInterval().getTotalTime());
                        }
                        hybridLogger2.i("XResourceLoader", "GeckoLoader pull sync,but onlyLocal", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("dynamic", String.valueOf(iIntValue)), TuplesKt.to("onlyLocal", Boolean.valueOf(config.getOnlyLocal()))), loggerContext);
                        reject.invoke(new Throwable("GeckoLoader pull sync but onlyLocal，reject"));
                    }
                    LJII(input, config, c1529950po6);
                    return;
                }
            }
            boolean zCheckIsExists = geckoConfig.getLoaderDepender().checkIsExists(geckoConfig.getOfflineDir(), accessKey, config.getChannel());
            Uri uriLIZIZ = C1530020poD.LIZIZ(config.getChannel());
            if (!zCheckIsExists && iIntValue != 3) {
                input.setCache(false);
                if (config.getOnlyLocal()) {
                    hybridLogger2.i("XResourceLoader", "GeckoLoader pull sync,but onlyLocal", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("dynamic", String.valueOf(iIntValue)), TuplesKt.to("onlyLocal", Boolean.valueOf(config.getOnlyLocal()))), loggerContext);
                    JSONObject metrics7 = input.getPerformanceInfo().getMetrics();
                    if (metrics7 != null) {
                        metrics7.put("gecko_total", getInterval().getTotalTime());
                    }
                    reject.invoke(new Throwable("GeckoLoader pull sync but onlyLocal，reject"));
                }
                LJII(input, config, c1529950po6);
                return;
            }
            input.setCache(true);
            hybridLogger2.i("XResourceLoader", "GeckoLoader load from cache", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("dynamic", String.valueOf(iIntValue)), TuplesKt.to("isCache", Boolean.TRUE)), loggerContext);
            LIZIZ(zCheckIsExists, input, config, null, resolve, reject);
            LIZ(uriLIZIZ, config, new OnUpdateListener() { // from class: X.0poF
                @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener
                public final void onUpdateFailed(List<String> channelList, Throwable th2) {
                    Intrinsics.checkNotNullParameter(channelList, "channelList");
                }

                @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener
                public final void onUpdateSuccess(List<String> channelList, String str) {
                    Intrinsics.checkNotNullParameter(channelList, "channelList");
                }
            });
            return;
        }
        if (LJI(input, true, config, LJFF(input, config))) {
            JSONObject metrics8 = input.getPerformanceInfo().getMetrics();
            if (metrics8 != null) {
                metrics8.put("gecko_total", getInterval().getTotalTime());
            }
            hybridLogger2.i("XResourceLoader", "GeckoLoader async load uri no update load success", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("dynamic", String.valueOf(iIntValue))), loggerContext);
            resolve.invoke(input);
            return;
        }
        JSONObject metrics9 = input.getPerformanceInfo().getMetrics();
        if (metrics9 != null) {
            metrics9.put("gecko_total", getInterval().getTotalTime());
        }
        hybridLogger2.i("XResourceLoader", "GeckoLoader async load uri no update load failed", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("dynamic", String.valueOf(iIntValue))), loggerContext);
        reject.invoke(new Throwable("Gecko File not found"));
    }

    public final void LIZIZ(boolean z, ResourceInfo resourceInfo, TaskConfig taskConfig, Throwable th, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) throws JSONException {
        String message;
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", taskConfig.getResourceLoaderSession());
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoLoader#dealResult: input=");
        sb.append(resourceInfo);
        sb.append(",throwable=");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        rLLogger.getClass();
        RLLogger.LIZ(strRelease);
        if (th != null) {
            JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", this.LIZ);
            jSONObject.put("status", "failed");
            jSONObject.put("detail", th.getMessage());
            pipelineStatus.put(jSONObject);
            JSONObject metrics = resourceInfo.getPerformanceInfo().getMetrics();
            if (metrics != null) {
                metrics.put("gecko_total", getInterval().getTotalTime());
            }
            HybridLogger.INSTANCE.i("XResourceLoader", "fetch gecko failed", MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, th.getMessage()), TuplesKt.to("taskConfig", taskConfig.toString()), TuplesKt.to("url", resourceInfo.getSrcUri().toString())), loggerContext);
            function12.invoke(th);
            return;
        }
        boolean zLJI = LJI(resourceInfo, z, taskConfig, LJFF(resourceInfo, taskConfig));
        JSONArray pipelineStatus2 = resourceInfo.getPipelineStatus();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("name", this.LIZ);
        if (zLJI) {
            jSONObject2.put("status", "success");
        } else {
            jSONObject2.put("status", "failed");
            jSONObject2.put("detail", "Gecko File not found");
        }
        pipelineStatus2.put(jSONObject2);
        if (zLJI) {
            JSONObject metrics2 = resourceInfo.getPerformanceInfo().getMetrics();
            if (metrics2 != null) {
                metrics2.put("gecko_total", getInterval().getTotalTime());
            }
            HybridLogger.INSTANCE.i("XResourceLoader", "fetch gecko successfully", MapsKt__MapsKt.mapOf(TuplesKt.to("taskConfig", taskConfig.toString()), TuplesKt.to("url", resourceInfo.getSrcUri().toString()), TuplesKt.to("isCache", Boolean.valueOf(z))), loggerContext);
            function1.invoke(resourceInfo);
            return;
        }
        JSONObject metrics3 = resourceInfo.getPerformanceInfo().getMetrics();
        if (metrics3 != null) {
            metrics3.put("gecko_total", getInterval().getTotalTime());
        }
        HybridLogger.INSTANCE.i("XResourceLoader", "fetch gecko failed", MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "Gecko File not found"), TuplesKt.to("taskConfig", taskConfig.toString()), TuplesKt.to("url", resourceInfo.getSrcUri().toString()), TuplesKt.to("isCache", Boolean.valueOf(z))), loggerContext);
        function12.invoke(new Throwable("Gecko File not found"));
    }
}
