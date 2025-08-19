package com.bytedance.ies.bullet.kit.resourceloader;

import X.C1527090pjU;
import X.C1527440pk3;
import X.C1529780pnp;
import X.C1529800pnr;
import X.C1529820pnt;
import X.C1529850pnw;
import X.C1529860pnx;
import X.C1529890po0;
import X.C1529900po1;
import X.C1529940po5;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.forest.ForestResourceInfo;
import com.bytedance.ies.bullet.kit.resourceloader.loader.AssetsLoader;
import com.bytedance.ies.bullet.kit.resourceloader.loader.CDNLoader;
import com.bytedance.ies.bullet.kit.resourceloader.loader.GeckoLoader;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.resourceloader.model.RLChannelBundleModel;
import com.bytedance.ies.bullet.kit.resourceloader.monitor.RLReportInfo;
import com.bytedance.ies.bullet.kit.resourceloader.pipeline.ResourceLoaderChain;
import com.bytedance.ies.bullet.secure.HybridSecureUtil;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S1500000_31;
import kotlin.jvm.internal.ALambdaS2S1600000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ResourceLoaderService {
    public static final C1529940po5 Companion = new Object() { // from class: X.0po5
    };
    public String bid;
    public ResourceLoaderConfig config;
    public int perfFrequency;
    public final List<Class<? extends IXResourceLoader>> priorityHighLoader = new ArrayList();
    public final List<Class<? extends IXResourceLoader>> priorityLowLoader = new ArrayList();
    public final List<LoaderType> defaultSequence = CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO, LoaderType.BUILTIN, LoaderType.CDN);
    public final Map<LoadTask, ResourceLoaderChain> taskMap = new LinkedHashMap();

    public final ResourceLoaderConfig getResourceConfig() {
        return getConfig();
    }

    public final boolean resourceConfigIsInitialized() {
        if (this.config != null) {
            return true;
        }
        return false;
    }

    public final String getBid() {
        String str = this.bid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bid");
        return null;
    }

    public final ResourceLoaderConfig getConfig() {
        ResourceLoaderConfig resourceLoaderConfig = this.config;
        if (resourceLoaderConfig != null) {
            return resourceLoaderConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    public final Map<String, String> getPreloadConfigs() {
        if (!resourceConfigIsInitialized()) {
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZIZ("ResourceLoaderConfig 实例未初始化，getPreloadConfigs未执行");
            return new LinkedHashMap();
        }
        String accessKey = getResourceConfig().getDftGeckoCfg().getAccessKey();
        GeckoConfig geckoConfig = getResourceConfig().getGeckoConfig(accessKey);
        return geckoConfig.getLoaderDepender().getPreloadConfigs(geckoConfig.getOfflineDir(), accessKey);
    }

    public final void setBid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bid = str;
    }

    public final void setConfig(ResourceLoaderConfig resourceLoaderConfig) {
        Intrinsics.checkNotNullParameter(resourceLoaderConfig, "<set-?>");
        this.config = resourceLoaderConfig;
    }

    public final void cancel(LoadTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ResourceLoaderChain resourceLoaderChain = this.taskMap.get(task);
        if (resourceLoaderChain != null) {
            resourceLoaderChain.LJ = true;
            IXResourceLoader iXResourceLoader = resourceLoaderChain.LJI;
            if (iXResourceLoader != null) {
                iXResourceLoader.cancelLoad();
            }
        }
        this.taskMap.remove(task);
    }

    private final String dealPrefix(String str) {
        if (StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null) != str.length() - 1) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final RLChannelBundleModel parseChannelBundle(String str) {
        if (str == null) {
            return null;
        }
        if (!Uri.parse(str).isHierarchical()) {
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZ("parseChannelBundle: is notHierarchical");
            return null;
        }
        C1527440pk3 c1527440pk3 = C1527440pk3.LIZ;
        ResourceLoaderConfig resourceConfig = getResourceConfig();
        String bid = getBid();
        TaskConfig taskConfig = new TaskConfig("");
        c1527440pk3.getClass();
        return C1527440pk3.LIZLLL(str, resourceConfig, bid, true, taskConfig);
    }

    public final void unRegisterGeckoConfig(String ak) {
        Intrinsics.checkNotNullParameter(ak, "ak");
        if (!resourceConfigIsInitialized()) {
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZIZ("ResourceLoaderConfig 实例未初始化，unRegisterGeckoConfig未执行");
        } else {
            getResourceConfig().getGeckoConfigs().remove(ak);
        }
    }

    public void deleteResource(ResourceInfo info) {
        ResourceFrom from;
        Intrinsics.checkNotNullParameter(info, "info");
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZ("deleteResource " + info);
        if (IConditionCallKt.enableLynx100ErrorFix() && (info instanceof ForestResourceInfo)) {
            from = ((ForestResourceInfo) info).LIZIZ;
        } else {
            from = info.getFrom();
        }
        if (from == ResourceFrom.GECKO) {
            try {
                RLLogger.LIZ("deleteResource gecko");
                C1529780pnp.LJ.getClass();
                C1529800pnr.LIZ().LIZ(info);
                ILoaderDepender loaderDepender = getResourceConfig().getGeckoConfig(info.getAccessKey()).getLoaderDepender();
                TaskConfig taskConfig = new TaskConfig(info.getAccessKey());
                taskConfig.setChannel(info.getChannel());
                loaderDepender.deleteChannel(taskConfig);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.res22", "delres2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        if (from == ResourceFrom.CDN) {
            RLLogger.LIZ("deleteResource cdn");
            try {
                String filePath = info.getFilePath();
                if (filePath != null) {
                    File file = new File(filePath);
                    RLLogger.LIZ("deleteResource gecko " + info.getFilePath());
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ki.res1.res22", "delres2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }

    private final boolean enableMemoryCache(Uri uri, TaskConfig taskConfig) {
        String queryParameter = uri.getQueryParameter("__dev");
        if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) || ((queryParameter == null || queryParameter.length() == 0) && ResourceLoader.INSTANCE.isDebug())) {
            return false;
        }
        ResourceLoaderUtils.INSTANCE.getClass();
        String strLJ = ResourceLoaderUtils.LJ(uri, "enable_memory_cache");
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strLJ)) {
            return Intrinsics.areEqual(strLJ, ProfileManager.VERSION);
        }
        return getResourceConfig().getEnableMemCache();
    }

    public final void registerGeckoConfig(String ak, GeckoConfig config) {
        Intrinsics.checkNotNullParameter(ak, "ak");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!resourceConfigIsInitialized()) {
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZIZ("ResourceLoaderConfig 实例未初始化，registerGeckoConfig未执行");
            return;
        }
        config.getLoaderDepender().setService(this);
        getResourceConfig().getGeckoConfigs().put(ak, config);
        if (config.getNetworkImpl() == null) {
            if (config.getLocalInfo().length() > 0) {
                config.setNetworkImpl(getResourceConfig().getGeckoNetworkImpl());
            } else {
                config.setNetworkImpl(getResourceConfig().getGeckoXNetworkImpl());
            }
        }
    }

    private final ResourceLoaderChain createLoaderChain(Uri uri, TaskConfig taskConfig) {
        int size;
        ArrayList arrayList = new ArrayList();
        C1529820pnt c1529820pnt = C1529820pnt.LIZ;
        c1529820pnt.getClass();
        List<Class<? extends IXResourceLoader>> list = C1529820pnt.LIZIZ;
        if (!list.isEmpty()) {
            c1529820pnt.getClass();
            arrayList.addAll(list);
        }
        List<Class<? extends IXResourceLoader>> priorityHigh = taskConfig.getLoaderConfig().getPriorityHigh();
        if (priorityHigh != null) {
            arrayList.addAll(priorityHigh);
        }
        arrayList.addAll(this.priorityHighLoader);
        int size2 = arrayList.size();
        if (taskConfig.getLoaderConfig().getLoaderSequence().isEmpty() && !taskConfig.getLoaderConfig().getDisableDefaultLoader()) {
            taskConfig.getLoaderConfig().setLoaderSequence(this.defaultSequence);
        }
        if (enableMemoryCache(uri, taskConfig)) {
            arrayList.add(C1529890po0.class);
        }
        IXResourceLoader preloadLoader = ResourceLoader.INSTANCE.getPreloadLoader();
        if (preloadLoader != null) {
            arrayList.add(preloadLoader.getClass());
        }
        Iterator<LoaderType> it = taskConfig.getLoaderConfig().getLoaderSequence().iterator();
        while (it.hasNext()) {
            int i = C1527090pjU.LIZ[it.next().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        arrayList.add(CDNLoader.class);
                    }
                } else {
                    arrayList.add(AssetsLoader.class);
                }
            } else {
                arrayList.add(GeckoLoader.class);
            }
        }
        arrayList.addAll(this.priorityLowLoader);
        List<Class<? extends IXResourceLoader>> priorityLow = taskConfig.getLoaderConfig().getPriorityLow();
        if (priorityLow != null) {
            size = arrayList.size();
            arrayList.addAll(priorityLow);
        } else {
            size = -1;
        }
        List<Class<? extends IXResourceLoader>> removedLoader = taskConfig.getLoaderConfig().getRemovedLoader();
        if (removedLoader != null) {
            arrayList.removeAll(removedLoader);
        }
        ResourceLoaderChain resourceLoaderChain = new ResourceLoaderChain(arrayList, this);
        resourceLoaderChain.LIZJ = size2;
        resourceLoaderChain.LIZLLL = size;
        return resourceLoaderChain;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResourceInfo loadSync(String uri, TaskConfig config) throws JSONException {
        Object objCreateFailure;
        TaskConfig taskConfigMergeConfig;
        int i;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(config, "config");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        config.setResourceLoaderSession(string);
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        HybridLogger.INSTANCE.i("XResourceLoader", "ResourceLoader start load", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri), TuplesKt.to("config", config.toString()), TuplesKt.to("type", SyncSampleEntry.TYPE)), loggerContext);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TimeInterval timeInterval = new TimeInterval();
        if (getResourceConfig().getCaptureFrequency() > 0) {
            this.perfFrequency = (this.perfFrequency + 1) % getResourceConfig().getCaptureFrequency();
        }
        config.setBid(getBid());
        if (ResourceLoader.INSTANCE.getApplication() == null) {
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZIZ("ResourceLoader_sync did not init yet");
            return null;
        }
        Uri uri2 = Uri.parse(uri);
        if (!uri2.isHierarchical()) {
            return null;
        }
        if (config.getAccessKey().length() == 0) {
            try {
                objCreateFailure = uri2.getQueryParameter("accessKey");
                if (objCreateFailure == null) {
                    objCreateFailure = "";
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.res22", "losy", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String accessKey = getResourceConfig().getDftGeckoCfg().getAccessKey();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = accessKey;
            }
            config.setAccessKey((String) objCreateFailure);
            if (config.getAccessKey().length() == 0) {
                config.setAccessKey(getResourceConfig().getDftGeckoCfg().getAccessKey());
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1529820pnt.LIZ.getClass();
        Uri uriLIZ = C1529820pnt.LIZ(uri, config);
        if (uriLIZ == null) {
            uriLIZ = uri2;
        }
        ResourceInfo resourceInfo = new ResourceInfo(uriLIZ, null, null, null, false, 0L, true, null, null, "", jElapsedRealtime, null);
        if (this.perfFrequency != 0 && C1529900po1.LIZ(uri, getResourceConfig())) {
            resourceInfo.getPerformanceInfo().LIZ(null);
        } else {
            resourceInfo.getPerformanceInfo().LIZ(new JSONObject());
        }
        resourceInfo.setResTag(config.getResTag());
        dealConfigAndResourceInfo$anniex_release$default(this, uri, resourceInfo, config, timeInterval, false, 16, null);
        GeckoConfig geckoConfig = getResourceConfig().getGeckoConfig(config.getAccessKey());
        if (getResourceConfig().getEnableRemoteConfig()) {
            taskConfigMergeConfig = geckoConfig.getLoaderDepender().mergeConfig(uri2, config);
        } else {
            taskConfigMergeConfig = config;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XResourceLoader", "show channel/bundle before load", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri), TuplesKt.to("channel", taskConfigMergeConfig.getChannel()), TuplesKt.to("bundle", taskConfigMergeConfig.getBundle()), TuplesKt.to("config", config.toString())), loggerContext);
        resourceInfo.setEnableMemory(enableMemoryCache(resourceInfo.getSrcUri(), taskConfigMergeConfig));
        ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
        Uri srcUri = resourceInfo.getSrcUri();
        resourceLoaderUtils.getClass();
        resourceInfo.setMemoryCachePriority(ResourceLoaderUtils.LJ(srcUri, "memory_cache_priority"));
        resourceInfo.setCacheKey(ResourceLoaderUtils.LIZ(resourceInfo, taskConfigMergeConfig));
        JSONObject metrics = resourceInfo.getPerformanceInfo().getMetrics();
        if (metrics != null) {
            metrics.put("find_config", timeInterval.LIZ());
        }
        ResourceLoaderChain resourceLoaderChainCreateLoaderChain = createLoaderChain(resourceInfo.getSrcUri(), taskConfigMergeConfig);
        hybridLogger.i("XResourceLoader", "loadSync create loader chain", MapsKt__MapsKt.mapOf(TuplesKt.to("loaderChain", resourceLoaderChainCreateLoaderChain.LIZJ()), TuplesKt.to("url", uri)), loggerContext);
        resourceInfo.setLoaders(resourceLoaderChainCreateLoaderChain.LIZJ());
        JSONObject metrics2 = resourceInfo.getPerformanceInfo().getMetrics();
        if (metrics2 != null) {
            metrics2.put("create_pipeline", timeInterval.LIZ());
            i = 2;
        } else {
            i = 2;
        }
        Pair[] pairArr = new Pair[i];
        pairArr[0] = TuplesKt.to("resInfo", resourceInfo.toString());
        pairArr[1] = TuplesKt.to("url", uri);
        hybridLogger.i("XResourceLoader", "loadSync start load", MapsKt__MapsKt.mapOf(pairArr), loggerContext);
        C1529820pnt.LIZLLL(resourceInfo, taskConfigMergeConfig);
        C1529850pnw c1529850pnw = new C1529850pnw(resourceInfo, taskConfigMergeConfig);
        c1529850pnw.LIZJ = false;
        resourceLoaderChainCreateLoaderChain.LIZ(c1529850pnw, new ALambdaS2S1600000_31(objectRef, (Ref.ObjectRef<ResourceInfo>) resourceInfo, (ResourceInfo) timeInterval, (TimeInterval) taskConfigMergeConfig, (TaskConfig) uri, (String) loggerContext, (LoggerContext) this, (ResourceLoaderService) 0), new ALambdaS11S1500000_31(uri, resourceInfo, taskConfigMergeConfig, loggerContext, timeInterval, this, 2));
        String string2 = resourceInfo.getPipelineStatus().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "resInfo.pipelineStatus.toString()");
        config.setPipelineInfo(string2);
        return (ResourceInfo) objectRef.element;
    }

    public LoadTask loadAsync(final String uri, final TaskConfig config, final Function1<? super ResourceInfo, Unit> resolve, final Function1<? super Throwable, Unit> reject) {
        TaskConfig taskConfigMergeConfig;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        config.setResourceLoaderSession(string);
        final LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XResourceLoader", "ResourceLoader start load", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri), TuplesKt.to("config", config.toString()), TuplesKt.to("type", "async")), loggerContext);
        ResourceLoaderConfig resourceConfig = getResourceConfig();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Uri uri2 = Uri.parse(uri);
        final TimeInterval timeInterval = new TimeInterval();
        config.setBid(getBid());
        final LoadTask loadTask = new LoadTask(uri2, 0, null);
        if (ResourceLoader.INSTANCE.getApplication() == null) {
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZIZ("ResourceLoader_Async service not init ");
            reject.invoke(new Throwable("resource loader service not init"));
            return loadTask;
        }
        if (!uri2.isHierarchical()) {
            RLLogger rLLogger = RLLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResourceLoader_Async url: ");
            sb.append(uri2);
            sb.append(" is not hierarchical url ");
            String strRelease = StringBuilderCache.release(sb);
            rLLogger.getClass();
            RLLogger.LIZIZ(strRelease);
            reject.invoke(new Throwable("is not hierarchical url"));
            return loadTask;
        }
        hybridLogger.i("XResourceLoader", "start async fetch", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri), TuplesKt.to("taskConfig", config.toString())), loggerContext);
        if (resourceConfig.getCaptureFrequency() > 0) {
            this.perfFrequency = (this.perfFrequency + 1) % resourceConfig.getCaptureFrequency();
        }
        C1529820pnt.LIZ.getClass();
        Uri uriLIZ = C1529820pnt.LIZ(uri, config);
        if (uriLIZ == null) {
            uriLIZ = uri2;
        }
        final ResourceInfo resourceInfo = new ResourceInfo(uriLIZ, null, null, null, false, 0L, true, null, null, "", jElapsedRealtime, null);
        if (this.perfFrequency != 0 && C1529900po1.LIZ(uri, resourceConfig)) {
            resourceInfo.getPerformanceInfo().LIZ(null);
        } else {
            resourceInfo.getPerformanceInfo().LIZ(new JSONObject());
        }
        resourceInfo.setResTag(config.getResTag());
        dealConfigAndResourceInfo$anniex_release$default(this, uri, resourceInfo, config, timeInterval, false, 16, null);
        GeckoConfig geckoConfig = resourceConfig.getGeckoConfig(config.getAccessKey());
        if (resourceConfig.getEnableRemoteConfig()) {
            taskConfigMergeConfig = geckoConfig.getLoaderDepender().mergeConfig(uri2, config);
        } else {
            taskConfigMergeConfig = config;
        }
        resourceInfo.setEnableMemory(enableMemoryCache(resourceInfo.getSrcUri(), taskConfigMergeConfig));
        ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
        Uri srcUri = resourceInfo.getSrcUri();
        resourceLoaderUtils.getClass();
        resourceInfo.setMemoryCachePriority(ResourceLoaderUtils.LJ(srcUri, "memory_cache_priority"));
        JSONObject metrics = resourceInfo.getPerformanceInfo().getMetrics();
        if (metrics != null) {
            metrics.put("parse", timeInterval.LIZ());
        }
        ResourceLoaderChain resourceLoaderChainCreateLoaderChain = createLoaderChain(resourceInfo.getSrcUri(), taskConfigMergeConfig);
        hybridLogger.i("XResourceLoader", "loadAsync create loader chain", MapsKt__MapsKt.mapOf(TuplesKt.to("loaderChain", resourceLoaderChainCreateLoaderChain.LIZJ()), TuplesKt.to("url", uri)), loggerContext);
        resourceInfo.setLoaders(resourceLoaderChainCreateLoaderChain.LIZJ());
        JSONObject metrics2 = resourceInfo.getPerformanceInfo().getMetrics();
        if (metrics2 != null) {
            metrics2.put("create_pipeline", timeInterval.LIZ());
        }
        resourceInfo.setCacheKey(ResourceLoaderUtils.LIZ(resourceInfo, taskConfigMergeConfig));
        JSONObject metrics3 = resourceInfo.getPerformanceInfo().getMetrics();
        if (metrics3 != null) {
            metrics3.put("find_config", timeInterval.LIZ());
        }
        hybridLogger.i("XResourceLoader", "loadAsync start load", MapsKt__MapsKt.mapOf(TuplesKt.to("resInfo", resourceInfo.toString()), TuplesKt.to("url", uri), TuplesKt.to("taskConfig", config.toString())), loggerContext);
        C1529820pnt.LIZLLL(resourceInfo, taskConfigMergeConfig);
        C1529850pnw c1529850pnw = new C1529850pnw(resourceInfo, taskConfigMergeConfig);
        c1529850pnw.LIZJ = true;
        final TaskConfig taskConfig = taskConfigMergeConfig;
        final TaskConfig taskConfig2 = taskConfigMergeConfig;
        resourceLoaderChainCreateLoaderChain.LIZ(c1529850pnw, new Function1<C1529850pnw, Unit>() { // from class: com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService.loadAsync.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1529850pnw c1529850pnw2) throws JSONException {
                C1529850pnw it = c1529850pnw2;
                Intrinsics.checkNotNullParameter(it, "it");
                ResourceLoaderService.this.taskMap.remove(loadTask);
                timeInterval.LIZ();
                TaskConfig taskConfig3 = config;
                String string2 = resourceInfo.getPipelineStatus().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "resInfo.pipelineStatus.toString()");
                taskConfig3.setPipelineInfo(string2);
                C1529820pnt c1529820pnt = C1529820pnt.LIZ;
                ResourceInfo resourceInfo2 = it.LIZ;
                TaskConfig taskConfig4 = taskConfig;
                c1529820pnt.getClass();
                C1529820pnt.LIZJ(resourceInfo2, taskConfig4);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - resourceInfo.getStartLoadTime();
                JSONObject metrics4 = resourceInfo.getPerformanceInfo().getMetrics();
                if (metrics4 != null) {
                    metrics4.put("memory_resolve", timeInterval.LIZ());
                }
                JSONObject metrics5 = resourceInfo.getPerformanceInfo().getMetrics();
                if (metrics5 != null) {
                    metrics5.put("total", timeInterval.getTotalTime());
                }
                HybridLogger.INSTANCE.i("XResourceLoader", "async fetch successfully", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri), TuplesKt.to("ppl", it.LIZ.getPipelineStatus().toString())), loggerContext);
                resolve.invoke(it.LIZ);
                SharedPreferences sharedPreferences = C1529860pnx.LIZ;
                C1529860pnx.LJ(ResourceLoaderService.this.getResourceConfig(), it.LIZ, taskConfig, jElapsedRealtime2);
                C1529860pnx.LIZLLL(resourceInfo, ResourceLoaderService.this.getResourceConfig(), taskConfig, "success");
                if (resourceInfo.getCacheKey() != null && config.getEnableCached() && (Intrinsics.areEqual(resourceInfo.getResTag(), "template") || Intrinsics.areEqual(resourceInfo.getResTag(), "external_js"))) {
                    C1529780pnp.LJ.getClass();
                    C1529780pnp c1529780pnpLIZ = C1529800pnr.LIZ();
                    ResourceLoaderUtils resourceLoaderUtils2 = ResourceLoaderUtils.INSTANCE;
                    ResourceInfo resourceInfo3 = it.LIZ;
                    TaskConfig taskConfig5 = taskConfig;
                    resourceLoaderUtils2.getClass();
                    c1529780pnpLIZ.LIZLLL(ResourceLoaderUtils.LIZ(resourceInfo3, taskConfig5), resourceInfo);
                }
                return Unit.INSTANCE;
            }
        }, new Function1<Throwable, Unit>() { // from class: com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService.loadAsync.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                JSONObject metrics4 = resourceInfo.getPerformanceInfo().getMetrics();
                if (metrics4 != null) {
                    metrics4.put("total", timeInterval.getTotalTime());
                }
                this.taskMap.remove(loadTask);
                TaskConfig taskConfig3 = config;
                String string2 = resourceInfo.getPipelineStatus().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "resInfo.pipelineStatus.toString()");
                taskConfig3.setPipelineInfo(string2);
                C1529820pnt c1529820pnt = C1529820pnt.LIZ;
                ResourceInfo resourceInfo2 = resourceInfo;
                TaskConfig taskConfig4 = taskConfig2;
                c1529820pnt.getClass();
                C1529820pnt.LIZIZ(resourceInfo2, taskConfig4, it);
                HybridLogger.INSTANCE.i("XResourceLoader", "async fetch failed", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri), TuplesKt.to("ppl", resourceInfo.getPipelineStatus().toString()), TuplesKt.to("taskConfig", taskConfig2.toString()), TuplesKt.to("error", it.getMessage())), loggerContext);
                reject.invoke(it);
                SharedPreferences sharedPreferences = C1529860pnx.LIZ;
                ResourceLoaderConfig resourceConfig2 = this.getResourceConfig();
                ResourceInfo resourceInfo3 = resourceInfo;
                TaskConfig taskConfig5 = taskConfig2;
                String message = it.getMessage();
                if (message == null) {
                    message = "";
                }
                C1529860pnx.LIZIZ(resourceInfo3, resourceConfig2, taskConfig5, message);
                C1529860pnx.LIZLLL(resourceInfo, this.getResourceConfig(), taskConfig2, "fail");
                return Unit.INSTANCE;
            }
        });
        this.taskMap.put(loadTask, resourceLoaderChainCreateLoaderChain);
        return loadTask;
    }

    public final void dealConfigAndResourceInfo$anniex_release(String uri, ResourceInfo resInfo, TaskConfig config, TimeInterval interval, boolean z) throws JSONException {
        boolean z2;
        String strProvideChannel;
        String strProviderBundlePath;
        String strLIZLLL;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(resInfo, "resInfo");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(interval, "interval");
        Uri srcUri = resInfo.getSrcUri();
        if (!srcUri.isHierarchical()) {
            srcUri = null;
        }
        boolean z3 = true;
        if (srcUri != null) {
            if (srcUri.getQueryParameter("disable_builtin") != null) {
                config.setUseAssetsLoader(!Intrinsics.areEqual(r0, ProfileManager.VERSION));
            }
            if (srcUri.getQueryParameter("disable_offline") != null) {
                config.setUseGeckoLoader(!Intrinsics.areEqual(r0, ProfileManager.VERSION));
            } else {
                if (srcUri.getQueryParameter("disable_gecko") != null) {
                    config.setUseGeckoLoader(!Intrinsics.areEqual(r0, ProfileManager.VERSION));
                }
            }
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(config.getCdnUrl())) {
            ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
            Uri srcUri2 = resInfo.getSrcUri();
            resourceLoaderUtils.getClass();
            String strLJ = ResourceLoaderUtils.LJ(srcUri2, "need_common_params");
            RLLogger rLLogger = RLLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needCommonParams ");
            sb.append(strLJ);
            String strRelease = StringBuilderCache.release(sb);
            rLLogger.getClass();
            RLLogger.LIZ(strRelease);
            if (strLJ != null) {
                Lazy lazy = HybridSecureUtil.LIZ;
                if (HybridSecureUtil.LIZ(Uri.parse(config.getCdnUrl()))) {
                    String string = Uri.parse(config.getCdnUrl()).buildUpon().appendQueryParameter("need_common_params", strLJ).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "config.cdnUrl.toUri().bu…              .toString()");
                    config.setCdnUrl(string);
                } else {
                    String string2 = SchemaUtilsKt.removeQueryParameterSafely(Uri.parse(config.getCdnUrl()), "need_common_params").buildUpon().appendQueryParameter("need_common_params", "0").build().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "config.cdnUrl.toUri()\n  …              .toString()");
                    config.setCdnUrl(string2);
                }
            } else {
                String string3 = Uri.parse(config.getCdnUrl()).buildUpon().appendQueryParameter("need_common_params", "0").build().toString();
                Intrinsics.checkNotNullExpressionValue(string3, "config.cdnUrl.toUri().bu…              .toString()");
                config.setCdnUrl(string3);
            }
        }
        if (config.getAccessKey().length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str = "";
        if (z2 && !z) {
            try {
                objCreateFailure = resInfo.getSrcUri().getQueryParameter("accessKey");
                if (objCreateFailure == null) {
                    objCreateFailure = "";
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.res22", "dealConfigAndResourceInfo$anniex_release", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            config.setAccessKey((String) objCreateFailure);
            if (config.getAccessKey().length() == 0) {
                config.setAccessKey(getResourceConfig().getDftGeckoCfg().getAccessKey());
            }
        }
        if ((config.getChannel().length() == 0 || config.getBundle().length() == 0) && !z) {
            C1527440pk3 c1527440pk3 = C1527440pk3.LIZ;
            if (config.getCdnUrl().length() > 0) {
                uri = config.getCdnUrl();
            }
            ResourceLoaderConfig resourceConfig = getResourceConfig();
            String bid = config.getBid();
            c1527440pk3.getClass();
            RLChannelBundleModel rLChannelBundleModelLIZLLL = C1527440pk3.LIZLLL(uri, resourceConfig, bid, false, config);
            if (rLChannelBundleModelLIZLLL == null || (strProvideChannel = rLChannelBundleModelLIZLLL.provideChannel()) == null) {
                strProvideChannel = "";
            }
            config.setChannel(strProvideChannel);
            if (rLChannelBundleModelLIZLLL != null && (strProviderBundlePath = rLChannelBundleModelLIZLLL.providerBundlePath()) != null) {
                str = strProviderBundlePath;
            }
            config.setBundle(str);
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("channel", config.getChannel()), TuplesKt.to("bundle", config.getBundle()), TuplesKt.to("skipGeckoInfo", Boolean.valueOf(z)));
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        hybridLogger.i("XResourceLoader", "show channel bundle", mapMapOf, loggerContext);
        if (!Intrinsics.areEqual(resInfo.getSrcUri().getQueryParameter("onlyLocal"), ProfileManager.VERSION) && !config.getOnlyLocal()) {
            z3 = false;
        }
        config.setOnlyLocal(z3);
        config.setEnableNegotiation(getResourceConfig().getEnableNegotiation());
        JSONObject metrics = resInfo.getPerformanceInfo().getMetrics();
        if (metrics != null) {
            metrics.put("parse", interval.LIZ());
        }
        RLReportInfo performanceInfo = resInfo.getPerformanceInfo();
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(config.getCdnUrl())) {
            strLIZLLL = config.getCdnUrl();
        } else {
            strLIZLLL = LoaderUtil.LIZLLL(resInfo.getSrcUri());
        }
        performanceInfo.LIZIZ = strLIZLLL;
    }

    public static /* synthetic */ void dealConfigAndResourceInfo$anniex_release$default(ResourceLoaderService resourceLoaderService, String str, ResourceInfo resourceInfo, TaskConfig taskConfig, TimeInterval timeInterval, boolean z, int i, Object obj) throws JSONException {
        if (obj == null) {
            if ((i & 16) != 0) {
                z = false;
            }
            resourceLoaderService.dealConfigAndResourceInfo$anniex_release(str, resourceInfo, taskConfig, timeInterval, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dealConfigAndResourceInfo");
    }
}
