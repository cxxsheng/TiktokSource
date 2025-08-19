package com.bytedance.ies.bullet.kit.resourceloader;

import X.C1293000jdv;
import X.C1531530pqe;
import X.C1540640q5L;
import X.C1540780q5Z;
import X.C1560090qai;
import X.C619300OAr;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.resourceloader.model.RLChannelBundleModel;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GeckoXDepender implements ILoaderDepender {
    public static final C1531530pqe Companion = new Object() { // from class: X.0pqe
    };
    public File appFileDir;
    public final C619300OAr geckoClientManager = new C619300OAr();
    public final IStatisticMonitor mStatisticMonitor = new IStatisticMonitor() { // from class: X.07uE
        @Override // com.bytedance.geckox.statistic.IStatisticMonitor
        public final void LIZ(String str, JSONObject jSONObject) {
            TextUtils.isEmpty(str);
        }
    };
    public ResourceLoaderService service;

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public String getSdkVersion() {
        return "5.2.10.1-bugfix";
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public ResourceLoaderService getService() {
        ResourceLoaderService resourceLoaderService = this.service;
        if (resourceLoaderService != null) {
            return resourceLoaderService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("service");
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public void setService(ResourceLoaderService resourceLoaderService) {
        Intrinsics.checkNotNullParameter(resourceLoaderService, "<set-?>");
        this.service = resourceLoaderService;
    }

    private final boolean isNeedServerMonitor(String str) {
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            return getService().getConfig().getGeckoConfig(str).getServerMonitor();
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，isNeedServerMonitor未执行");
        return true;
    }

    private final boolean updateWhenInit(String str) {
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            return getService().getConfig().getGeckoConfig(str).getUpdateWhenInit();
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，updateWhenInit未执行");
        return false;
    }

    private final boolean useGeckoXV4(String str) {
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            return getService().getConfig().getGeckoConfig(str).getUseGeckoXV4();
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，useGeckoXV4未执行");
        return true;
    }

    private final String extraPrefix(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
        if (!listSplit$default.isEmpty() && listSplit$default.size() >= 6) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append((String) listSplit$default.get(1));
            sb.append('/');
            sb.append((String) listSplit$default.get(2));
            sb.append('/');
            sb.append((String) listSplit$default.get(3));
            sb.append('/');
            sb.append((String) listSplit$default.get(4));
            sb.append('/');
            sb.append((String) listSplit$default.get(5));
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    private final GeckoClient getNormalGeckoXClient(TaskConfig taskConfig) {
        GeckoClient geckoClient = null;
        if (this.service == null) {
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZIZ("RL实例未初始化，getNormalGeckoXClient未执行");
            return null;
        }
        String accessKey = taskConfig.getAccessKey();
        C619300OAr c619300OAr = this.geckoClientManager;
        String bid = getService().getBid();
        c619300OAr.getClass();
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (accessKey != null && accessKey.length() != 0) {
            synchronized (c619300OAr.LIZ) {
                Map<String, GeckoClient> map = c619300OAr.LIZ.get(bid);
                if (map != null) {
                    geckoClient = map.get(accessKey);
                }
            }
            if (geckoClient != null) {
                return geckoClient;
            }
        }
        GeckoClient geckoClientInitGeckoXMultiClient = initGeckoXMultiClient(taskConfig);
        this.geckoClientManager.LIZ(accessKey, getService().getBid(), geckoClientInitGeckoXMultiClient);
        return geckoClientInitGeckoXMultiClient;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public void deleteChannel(TaskConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            GeckoConfig geckoConfig = getService().getConfig().getGeckoConfig(config.getAccessKey());
            RLLogger rLLogger = RLLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GeckoXDepender deleteChannel:config= ");
            sb.append(config);
            String strRelease = StringBuilderCache.release(sb);
            rLLogger.getClass();
            RLLogger.LIZ(strRelease);
            ResLoadUtils.deleteChannel(getGeckoXOfflineRootDirFileWithoutAccessKey(geckoConfig.getOfflineDir(), config.getAccessKey(), geckoConfig.isRelativePath()), config.getAccessKey(), config.getChannel());
            return;
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，deleteChannel未执行");
    }

    private final GeckoClient initGeckoXMultiClient(TaskConfig taskConfig) {
        String did;
        INetWork c1293000jdv;
        C1560090qai c1560090qai;
        GeckoClient geckoClientCreate = null;
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            ResourceLoaderConfig config = getService().getConfig();
            Application application = ResourceLoader.INSTANCE.getApplication();
            if (config.getDid().length() == 0) {
                did = "000";
            } else {
                did = config.getDid();
            }
            String accessKey = taskConfig.getAccessKey();
            File geckoXOfflineRootDirFileWithoutAccessKey = getGeckoXOfflineRootDirFileWithoutAccessKey(config.getGeckoConfig(accessKey).getOfflineDir(), accessKey, config.getGeckoConfig(accessKey).isRelativePath());
            Object networkImpl = config.getGeckoConfig(accessKey).getNetworkImpl();
            if (networkImpl == null) {
                networkImpl = config.getGeckoXNetworkImpl();
            }
            if (networkImpl instanceof INetWork) {
                c1293000jdv = (INetWork) networkImpl;
            } else {
                c1293000jdv = new C1293000jdv();
            }
            TaskContext taskContext = taskConfig.getTaskContext();
            if (taskContext != null) {
                c1560090qai = (C1560090qai) taskContext.LIZ(C1560090qai.class);
            } else {
                c1560090qai = null;
            }
            try {
                Intrinsics.checkNotNull(application);
                GeckoConfig.Builder builder = new GeckoConfig.Builder(application.getApplicationContext());
                builder.host(config.getHost());
                builder.appId(Long.parseLong(config.getAppId()));
                builder.netStack(c1293000jdv);
                builder.statisticMonitor(this.mStatisticMonitor);
                builder.needServerMonitor(isNeedServerMonitor(taskConfig.getAccessKey()));
                builder.region(config.getRegion());
                builder.accessKey(accessKey);
                builder.allLocalAccessKeys(accessKey);
                builder.deviceId(did);
                builder.isLoopCheck(config.getGeckoConfig(accessKey).getLoopCheck());
                builder.resRootDir(geckoXOfflineRootDirFileWithoutAccessKey);
                if (c1560090qai != null) {
                    builder.cacheConfig(c1560090qai);
                }
                geckoClientCreate = GeckoClient.create(builder.build());
                return geckoClientCreate;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.gec1", "ingecxmulcli", "java/lang/Exception", ProfileManager.VERSION);
                RLLogger rLLogger = RLLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GeckoXDepender registerGeckoClientSpi: ");
                sb.append(Log.getStackTraceString(e));
                String strRelease = StringBuilderCache.release(sb);
                rLLogger.getClass();
                RLLogger.LIZ(strRelease);
                return geckoClientCreate;
            }
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，initGeckoXMultiClient未执行");
        return null;
    }

    private final OptionCheckUpdateParams buildChannelOptionParams(TaskConfig taskConfig, GeckoUpdateListener geckoUpdateListener) {
        boolean z;
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setListener(geckoUpdateListener);
        Integer dynamic = taskConfig.getDynamic();
        if (dynamic != null && dynamic.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        optionCheckUpdateParams.setRequestWhenHasLocalVersion(z);
        if (taskConfig.getUseInteraction() == 1) {
            optionCheckUpdateParams.setChannelUpdatePriority(3);
            optionCheckUpdateParams.setEnableThrottle(false);
        }
        return optionCheckUpdateParams;
    }

    public final void geckoUpdateHighPriority(TaskConfig config, List<String> channelList) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        GeckoUpdateListener geckoUpdateListener = new GeckoUpdateListener() { // from class: X.0pqd
        };
        GeckoClient normalGeckoXClient = getNormalGeckoXClient(config);
        if (normalGeckoXClient == null || !updateWhenInit(config.getAccessKey())) {
            return;
        }
        checkUpdateTarget(normalGeckoXClient, config.getAccessKey(), channelList, config.getGroup(), geckoUpdateListener);
        checkUpdateMultiV4(normalGeckoXClient, config.getAccessKey(), "high_priority", geckoUpdateListener);
    }

    private final RLChannelBundleModel parseChannelBundle(String str, String str2) {
        String str3 = "";
        RLChannelBundleModel rLChannelBundleModel = new RLChannelBundleModel("", "", false);
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(str) && loaderUtil.isNotNullOrEmpty(str2)) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("/(([^/]+)/([^?]*))");
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb));
                if (str == null) {
                    str = "";
                }
                Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str);
                if (matcher.find() && matcher.groupCount() == 3) {
                    String strGroup = matcher.group(2);
                    String strGroup2 = matcher.group(3);
                    if (loaderUtil.isNotNullOrEmpty(strGroup) && loaderUtil.isNotNullOrEmpty(strGroup2)) {
                        if (strGroup == null) {
                            strGroup = "";
                        }
                        rLChannelBundleModel.setChannel(strGroup);
                        if (strGroup2 != null) {
                            str3 = strGroup2;
                        }
                        rLChannelBundleModel.setBundlePath(str3);
                        rLChannelBundleModel.setValid(true);
                        return rLChannelBundleModel;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.gec1", "pacha2bun", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return rLChannelBundleModel;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public Map<String, String> getPreloadConfigs(String offlineDir, String accessKey) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(offlineDir, "offlineDir");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            File geckoXOfflineRootDirFileWithoutAccessKey = getGeckoXOfflineRootDirFileWithoutAccessKey(offlineDir, accessKey, getService().getConfig().getGeckoConfig(accessKey).isRelativePath());
            File file = new File(geckoXOfflineRootDirFileWithoutAccessKey, accessKey);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (file.isDirectory() && file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        String absolutePath = geckoXOfflineRootDirFileWithoutAccessKey.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "rootDir.absolutePath");
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "_singleChannelFile.name");
                        Long latestChannelVersion = getLatestChannelVersion(absolutePath, accessKey, name);
                        if (latestChannelVersion != null && latestChannelVersion.longValue() > 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(file2.getAbsolutePath());
                            String str = File.separator;
                            sb.append(str);
                            sb.append(latestChannelVersion);
                            sb.append(str);
                            sb.append("res");
                            sb.append(str);
                            sb.append("preload.json");
                            File file3 = new File(StringBuilderCache.release(sb));
                            if (file3.exists() && file3.canRead()) {
                                String name2 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "_singleChannelFile.name");
                                String absolutePath2 = file3.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath2, "preloadJsonFile.absolutePath");
                                linkedHashMap.put(name2, absolutePath2);
                            }
                        }
                    }
                }
            }
            return linkedHashMap;
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，getPreloadConfigs未执行");
        return new LinkedHashMap();
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public TaskConfig mergeConfig(Uri uri, TaskConfig config) {
        GlobalConfigSettings.CurrentLevelConfig config2;
        String str;
        GlobalConfigSettings.CurrentLevelConfig config3;
        GlobalConfigSettings.CurrentLevelConfig config4;
        String channel;
        String bundlePath;
        List<GlobalConfigSettings.PipelineStep> pipeline;
        GlobalConfigSettings.CDNFallBackConfig cdnFallback;
        boolean z;
        Map<String, GlobalConfigSettings.ChannelMetaInfo> channels;
        GlobalConfigSettings.ChannelMetaInfo channelMetaInfo;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            LoggerContext loggerContext = new LoggerContext();
            loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
            HybridLogger.INSTANCE.i("XResourceLoader", "start mergeConfig", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri.toString()), TuplesKt.to("cdnUri", config.getCdnUrl()), TuplesKt.to("config", config.toString())), loggerContext);
            TaskConfig taskConfig = new TaskConfig(config.getAccessKey());
            taskConfig.from(config);
            GlobalConfigSettings globalSettings = GeckoGlobalManager.inst().getGlobalSettings();
            if (globalSettings == null) {
                return taskConfig;
            }
            String queryParameter = uri.getQueryParameter("res_url");
            String strRelease = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("surl");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            if (queryParameter.length() <= 0) {
                if (LoaderUtil.INSTANCE.isNotNullOrEmpty(config.getCdnUrl())) {
                    queryParameter = config.getCdnUrl();
                } else if (queryParameter2.length() > 0) {
                    queryParameter = queryParameter2;
                } else {
                    queryParameter = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(queryParameter, "{\n                uri.toString()\n            }");
                }
            }
            if (queryParameter.length() == 0) {
                return taskConfig;
            }
            String path = Uri.parse(queryParameter).getPath();
            if (path == null) {
                path = "";
            }
            String strExtraPrefix = extraPrefix(path);
            GlobalConfigSettings.ResourceMeta resourceMeta = globalSettings.getResourceMeta();
            if (resourceMeta != null && (config2 = resourceMeta.getConfig()) != null) {
                Map<String, String> defaultPrefix2Ak = getService().getConfig().getDefaultPrefix2Ak();
                Map<String, String> prefix2AccessKey = config2.getPrefix2AccessKey();
                if (((prefix2AccessKey != null && (str = prefix2AccessKey.get(strExtraPrefix)) != null && str.length() != 0) || (str = defaultPrefix2Ak.get(strExtraPrefix)) != null) && str.length() != 0) {
                    GlobalConfigSettings.CurrentLevelConfig config5 = globalSettings.getResourceMeta().getConfig();
                    GlobalConfigSettings.AccessKeyMetaInfo accessKeyMetaInfo = globalSettings.getResourceMeta().getAccessKeys().get(str);
                    if (accessKeyMetaInfo != null) {
                        config3 = accessKeyMetaInfo.getConfig();
                    } else {
                        config3 = null;
                    }
                    RLChannelBundleModel channelBundle = parseChannelBundle(queryParameter, strExtraPrefix);
                    if (accessKeyMetaInfo != null && (channels = accessKeyMetaInfo.getChannels()) != null && (channelMetaInfo = channels.get(channelBundle.getChannel())) != null) {
                        config4 = channelMetaInfo.getConfig();
                    } else {
                        config4 = null;
                    }
                    if (channelBundle.getChannel().length() == 0) {
                        channel = config.getChannel();
                    } else {
                        channel = channelBundle.getChannel();
                    }
                    taskConfig.setChannel(channel);
                    if (channelBundle.getBundlePath().length() == 0) {
                        bundlePath = config.getBundle();
                    } else {
                        bundlePath = channelBundle.getBundlePath();
                    }
                    taskConfig.setBundle(bundlePath);
                    taskConfig.setAccessKey(str);
                    if (((config4 != null && (pipeline = config4.getPipeline()) != null) || ((config3 != null && (pipeline = config3.getPipeline()) != null) || (pipeline = config5.getPipeline()) != null)) && (!pipeline.isEmpty())) {
                        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(true);
                        customLoaderConfig.setPriorityHigh(config.getLoaderConfig().getPriorityHigh());
                        customLoaderConfig.setPriorityLow(config.getLoaderConfig().getPriorityLow());
                        customLoaderConfig.setRemovedLoader(config.getLoaderConfig().getRemovedLoader());
                        taskConfig.setLoaderConfig(customLoaderConfig);
                        List<LoaderType> loaderSequence = taskConfig.getLoaderConfig().getLoaderSequence();
                        loaderSequence.clear();
                        for (GlobalConfigSettings.PipelineStep pipelineStep : pipeline) {
                            if (pipelineStep != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease);
                                sb.append(pipelineStep.getType());
                                sb.append(',');
                                strRelease = StringBuilderCache.release(sb);
                                int type = pipelineStep.getType();
                                if (type != 1) {
                                    if (type != 2) {
                                        if (type == 3) {
                                            loaderSequence.add(LoaderType.BUILTIN);
                                        }
                                    } else {
                                        loaderSequence.add(LoaderType.CDN);
                                        if (pipelineStep.getNoCache() == 1) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        taskConfig.setCdnNoCache(z);
                                    }
                                } else {
                                    loaderSequence.add(LoaderType.GECKO);
                                    taskConfig.setDynamic(Integer.valueOf(pipelineStep.getUpdate()));
                                }
                            }
                        }
                        if (Intrinsics.areEqual(config.getResTag(), "sub_resource")) {
                            loaderSequence.remove(LoaderType.CDN);
                        }
                    }
                    if (((config4 != null && (cdnFallback = config4.getCdnFallback()) != null) || ((config3 != null && (cdnFallback = config3.getCdnFallback()) != null) || (cdnFallback = config5.getCdnFallback()) != null)) && cdnFallback.getDomains() != null) {
                        List<String> domains = cdnFallback.getDomains();
                        Intrinsics.checkNotNullExpressionValue(domains, "fallbackConfig.domains");
                        taskConfig.setFallbackDomains(domains);
                        taskConfig.setLoadRetryTimes(cdnFallback.getMaxAttempts());
                        taskConfig.setShuffle(cdnFallback.getShuffle());
                    }
                    HybridLogger.INSTANCE.i("XResourceLoader", "show mergeConfig result", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri.toString()), TuplesKt.to("ppl", strRelease), TuplesKt.to("sourceUrl", queryParameter), TuplesKt.to("prefix", strExtraPrefix), TuplesKt.to("channel", taskConfig.getChannel()), TuplesKt.to("bundle", taskConfig.getBundle()), TuplesKt.to("result", taskConfig.toString())), loggerContext);
                    taskConfig.setFromRemoteConfig(true);
                    return taskConfig;
                }
                RLLogger rLLogger = RLLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("GeckoXDepender mergeConfig:ak is Null or Empty,prefix = ");
                sb2.append(strExtraPrefix);
                String strRelease2 = StringBuilderCache.release(sb2);
                rLLogger.getClass();
                RLLogger.LIZ(strRelease2);
                return taskConfig;
            }
            return taskConfig;
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，mergeConfig未执行");
        return new TaskConfig("");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.io.File getGeckoXOfflineRootDirFileWithoutAccessKey(java.lang.String r6, java.lang.String r7, boolean r8) {
        /*
            r5 = this;
            com.bytedance.geckox.GeckoGlobalManager r0 = com.bytedance.geckox.GeckoGlobalManager.inst()
            java.util.Map r0 = r0.getAccessKeyDirs()
            java.lang.Object r2 = r0.get(r7)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L24
            int r0 = r2.length()
            if (r0 <= 0) goto L22
            r0 = 1
        L17:
            if (r0 == 0) goto L24
            r8 = 0
        L1a:
            if (r8 != 0) goto L26
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            return r0
        L22:
            r0 = 0
            goto L17
        L24:
            r2 = r6
            goto L1a
        L26:
            java.io.File r0 = r5.appFileDir
            if (r0 != 0) goto L39
            com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader r0 = com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader.INSTANCE
            android.app.Application r0 = r0.getApplication()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r0)
            r5.appFileDir = r0
        L39:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L4a
            java.io.File r0 = r5.appFileDir     // Catch: java.lang.Exception -> L4a
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L4a
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L4a
            if (r0 != 0) goto L5b
            r1.mkdirs()     // Catch: java.lang.Exception -> L4a
            return r1
        L4a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.bul.ki.res1.gec1"
            java.lang.String r0 = "ggecxoffroodirfiwitacc2k"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.io.File r1 = new java.io.File
            r1.<init>(r6)
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender.getGeckoXOfflineRootDirFileWithoutAccessKey(java.lang.String, java.lang.String, boolean):java.io.File");
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public boolean checkIsExists(String rootDir, String accessKey, String channel) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!TextUtils.isEmpty(accessKey) && !TextUtils.isEmpty(channel)) {
            if (this.service != null && getService().resourceConfigIsInitialized()) {
                if (getChannelPath(getGeckoXOfflineRootDirFileWithoutAccessKey(rootDir, accessKey, getService().getConfig().getGeckoConfig(accessKey).isRelativePath()), accessKey, channel) == null) {
                    return false;
                }
                return true;
            }
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZIZ("RL实例未初始化，checkIsExists未执行");
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public long getChannelVersion(String rootDir, String accessKey, String channel) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!TextUtils.isEmpty(accessKey) && !TextUtils.isEmpty(channel)) {
            if (this.service != null && getService().resourceConfigIsInitialized()) {
                String absolutePath = getGeckoXOfflineRootDirFileWithoutAccessKey(rootDir, accessKey, getService().getConfig().getGeckoConfig(accessKey).isRelativePath()).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getGeckoXOfflineRootDirF…           ).absolutePath");
                Long latestChannelVersion = getLatestChannelVersion(absolutePath, accessKey, channel);
                if (latestChannelVersion == null) {
                    return 0L;
                }
                return latestChannelVersion.longValue();
            }
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZIZ("RL实例未初始化，getChannelVersion未执行");
        }
        return 0L;
    }

    private final String getChannelPath(File file, String str, String str2) {
        boolean z;
        boolean z2;
        String strSubstring = str2;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (strSubstring != null && strSubstring.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                if (StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, "/", 0, false, 6, (Object) null) == 0) {
                    strSubstring = strSubstring.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                if (StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, "/", 0, false, 6, (Object) null) == strSubstring.length() - 1) {
                    strSubstring = strSubstring.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, "/", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                try {
                    File file2 = new File(file, str);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                    File file3 = new File(absolutePath, strSubstring);
                    if (!file3.exists()) {
                        file3.mkdirs();
                    }
                    String channelPath = ResLoadUtils.getChannelPath(file, str, strSubstring);
                    RLLogger rLLogger = RLLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GeckoXDepender private getChannelPath:");
                    sb.append(channelPath);
                    String strRelease = StringBuilderCache.release(sb);
                    rLLogger.getClass();
                    RLLogger.LIZ(strRelease);
                    return channelPath;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.gec1", "gcha2pat", "java/lang/Throwable", ProfileManager.VERSION);
                    RLLogger.INSTANCE.getClass();
                    RLLogger.LIZJ("getChannelPath failed", th);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    private final Long getLatestChannelVersion(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            RLLogger.INSTANCE.getClass();
            RLLogger.LIZ("GeckoXDepender getLatestChannelVersion:rootdir:" + str + ",accessKey:" + str2 + ",channel:" + str3);
            try {
                File file = new File(str, str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                File file2 = new File(absolutePath, str3);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                Long lLIZ = C1540780q5Z.LIZ(file2);
                RLLogger.LIZ("getLatestChannelVersion:" + lLIZ);
                return lLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.gec1", "glatcha2ve", "java/lang/Throwable", ProfileManager.VERSION);
                RLLogger.INSTANCE.getClass();
                RLLogger.LIZJ("getLatestChannelVersion failed", th);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public void checkUpdate(final TaskConfig config, final List<String> channelList, final OnUpdateListener onUpdateListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            GeckoUpdateListener geckoUpdateListener = new GeckoUpdateListener() { // from class: X.0pqR
                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                    String channel;
                    super.onLocalNewestVersion(localPackageModel);
                    OnUpdateListener onUpdateListener2 = onUpdateListener;
                    if (onUpdateListener2 != null) {
                        List<String> list = channelList;
                        if (localPackageModel == null || (channel = localPackageModel.getChannel()) == null) {
                            channel = config.getChannel();
                        }
                        onUpdateListener2.onUpdateSuccess(list, LJIIIZ(channel));
                    }
                }

                public final String LJIIIZ(String str) {
                    return this.LIZ.getGeckoOfflineDir(this.LIZ.getService().getConfig().getGeckoConfig(config.getAccessKey()).getOfflineDir(), config.getAccessKey(), str);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                    OnUpdateListener onUpdateListener2 = onUpdateListener;
                    if (onUpdateListener2 != null) {
                        List<String> list = channelList;
                        if (th == null) {
                            th = new Throwable("geckox update failed");
                        }
                        onUpdateListener2.onUpdateFailed(list, th);
                    }
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
                    OnUpdateListener onUpdateListener2 = onUpdateListener;
                    if (onUpdateListener2 != null) {
                        List<String> list = channelList;
                        if (th == null) {
                            th = new Throwable("geckox update failed");
                        }
                        onUpdateListener2.onUpdateFailed(list, th);
                    }
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                    OnUpdateListener onUpdateListener2 = onUpdateListener;
                    if (onUpdateListener2 != null) {
                        List<String> list = channelList;
                        if (th == null) {
                            th = new Throwable("geckox update failed");
                        }
                        onUpdateListener2.onUpdateFailed(list, th);
                    }
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateFailed(String str, Throwable th) {
                    OnUpdateListener onUpdateListener2 = onUpdateListener;
                    if (onUpdateListener2 != null) {
                        List<String> list = channelList;
                        if (th == null) {
                            th = new Throwable("geckox update failed");
                        }
                        onUpdateListener2.onUpdateFailed(list, th);
                    }
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                    String channel;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUpdateSuccess channel=");
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    sb.append(channel);
                    StringBuilderCache.release(sb);
                    if (updatePackage == null) {
                        OnUpdateListener onUpdateListener2 = onUpdateListener;
                        if (onUpdateListener2 != null) {
                            onUpdateListener2.onUpdateFailed(channelList, new IllegalStateException("onUpdateSuccess but updatePackage is NULL"));
                            return;
                        }
                        return;
                    }
                    String strLJIIIZ = LJIIIZ(updatePackage.getChannel());
                    OnUpdateListener onUpdateListener3 = onUpdateListener;
                    if (onUpdateListener3 == null) {
                        return;
                    }
                    onUpdateListener3.onUpdateSuccess(channelList, strLJIIIZ);
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
                
                    r5.add(r3);
                 */
                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCheckServerVersionSuccess(java.util.Map<java.lang.String, java.util.List<android.util.Pair<java.lang.String, java.lang.Long>>> r8, java.util.Map<java.lang.String, java.util.List<com.bytedance.geckox.model.UpdatePackage>> r9) {
                    /*
                        r7 = this;
                        super.onCheckServerVersionSuccess(r8, r9)
                        if (r9 == 0) goto L52
                        boolean r0 = r9.isEmpty()
                        if (r0 != 0) goto L52
                        r0 = 0
                    Lc:
                        if (r0 == 0) goto L73
                        java.util.List<java.lang.String> r0 = r4
                        com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r6 = r2
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r5.<init>()
                        java.util.Iterator r4 = r0.iterator()
                    L1b:
                        boolean r0 = r4.hasNext()
                        if (r0 == 0) goto L54
                        java.lang.Object r3 = r4.next()
                        if (r8 == 0) goto L1b
                        java.lang.String r0 = r6.getAccessKey()
                        java.lang.Object r0 = r8.get(r0)
                        java.util.List r0 = (java.util.List) r0
                        if (r0 == 0) goto L1b
                        java.util.Iterator r2 = r0.iterator()
                    L37:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L4e
                        java.lang.Object r1 = r2.next()
                        r0 = r1
                        android.util.Pair r0 = (android.util.Pair) r0
                        java.lang.Object r0 = r0.first
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                        if (r0 == 0) goto L37
                        if (r1 != 0) goto L1b
                    L4e:
                        r5.add(r3)
                        goto L1b
                    L52:
                        r0 = 1
                        goto Lc
                    L54:
                        com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener r4 = r3
                        java.util.List<java.lang.String> r3 = r4
                        java.util.Iterator r2 = r5.iterator()
                    L5c:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L72
                        r2.next()
                        if (r4 == 0) goto L5c
                        java.lang.Throwable r1 = new java.lang.Throwable
                        java.lang.String r0 = "invalid channel"
                        r1.<init>(r0)
                        r4.onUpdateFailed(r3, r1)
                        goto L5c
                    L72:
                        return
                    L73:
                        java.util.List<java.lang.String> r0 = r4
                        com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r6 = r2
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r5.<init>()
                        java.util.Iterator r4 = r0.iterator()
                    L80:
                        boolean r0 = r4.hasNext()
                        if (r0 == 0) goto Lb8
                        java.lang.Object r3 = r4.next()
                        java.lang.String r0 = r6.getAccessKey()
                        java.lang.Object r0 = r9.get(r0)
                        java.util.List r0 = (java.util.List) r0
                        if (r0 == 0) goto Lb4
                        java.util.Iterator r2 = r0.iterator()
                    L9a:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto Lb4
                        java.lang.Object r1 = r2.next()
                        r0 = r1
                        com.bytedance.geckox.model.UpdatePackage r0 = (com.bytedance.geckox.model.UpdatePackage) r0
                        java.lang.String r0 = r0.getChannel()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
                        if (r0 == 0) goto L9a
                        if (r1 == 0) goto Lb4
                        goto L80
                    Lb4:
                        r5.add(r3)
                        goto L80
                    Lb8:
                        com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener r3 = r3
                        java.util.List<java.lang.String> r2 = r4
                        java.util.Iterator r1 = r5.iterator()
                    Lc0:
                        boolean r0 = r1.hasNext()
                        if (r0 == 0) goto Ld6
                        java.lang.Object r0 = r1.next()
                        java.lang.String r0 = (java.lang.String) r0
                        if (r3 == 0) goto Lc0
                        java.lang.String r0 = r7.LJIIIZ(r0)
                        r3.onUpdateSuccess(r2, r0)
                        goto Lc0
                    Ld6:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1531400pqR.onCheckServerVersionSuccess(java.util.Map, java.util.Map):void");
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map, Throwable th) {
                    super.onCheckRequestIntercept(i, map, th);
                    OnUpdateListener onUpdateListener2 = onUpdateListener;
                    if (onUpdateListener2 != null) {
                        List<String> list = channelList;
                        if (th == null) {
                            th = new Throwable("geckox request intercept");
                        }
                        onUpdateListener2.onUpdateFailed(list, th);
                    }
                }
            };
            GeckoClient normalGeckoXClient = getNormalGeckoXClient(config);
            if (normalGeckoXClient != null) {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new CheckRequestBodyModel.TargetChannel(channelList.get(0)));
                map.put(config.getAccessKey(), arrayList);
                RLLogger rLLogger = RLLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GeckoXDepender checkUpdate:config= ");
                sb.append(config);
                sb.append(",channel=");
                sb.append(channelList.get(0));
                String strRelease = StringBuilderCache.release(sb);
                rLLogger.getClass();
                RLLogger.LIZ(strRelease);
                normalGeckoXClient.checkUpdateMulti((String) null, map, buildChannelOptionParams(config, geckoUpdateListener));
                return;
            }
            RLLogger rLLogger2 = RLLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GeckoXDepender checkUpdate:config= ");
            sb2.append(config);
            sb2.append(",channel=");
            sb2.append(channelList.get(0));
            sb2.append(" failed,create client fail");
            String strRelease2 = StringBuilderCache.release(sb2);
            rLLogger2.getClass();
            RLLogger.LIZ(strRelease2);
            if (onUpdateListener == null) {
                return;
            }
            onUpdateListener.onUpdateFailed(channelList, new Throwable("GeckoXClient is null"));
            return;
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，checkUpdate未执行");
        if (onUpdateListener != null) {
            onUpdateListener.onUpdateFailed(channelList, new Throwable("RL实例未初始化，checkUpdate未执行"));
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public String getGeckoOfflineDir(String offlineDir, String accessKey, String relativePath) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(offlineDir, "offlineDir");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            if (accessKey.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (relativePath.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    if (StringsKt__StringsKt.indexOf$default((CharSequence) relativePath, "/", 0, false, 6, (Object) null) != 0) {
                        return getChannelPath(getGeckoXOfflineRootDirFileWithoutAccessKey(offlineDir, accessKey, getService().getConfig().getGeckoConfig(accessKey).isRelativePath()), accessKey, relativePath);
                    }
                    StringBuilder sb = new StringBuilder();
                    String[] strArr = (String[]) new Regex("/").split(relativePath, 0).toArray(new String[0]);
                    if (strArr.length > 1) {
                        String str = strArr[1];
                        int length = strArr.length;
                        for (int i = 2; i < length; i++) {
                            sb.append(File.separator);
                            sb.append(strArr[i]);
                        }
                        if (TextUtils.isEmpty(str)) {
                            RLLogger.INSTANCE.getClass();
                            RLLogger.LIZ("GeckoXDepender getGeckoOfflineDir: channel isEmpty");
                        } else {
                            try {
                                File geckoXOfflineRootDirFileWithoutAccessKey = getGeckoXOfflineRootDirFileWithoutAccessKey(offlineDir, accessKey, getService().getConfig().getGeckoConfig(accessKey).isRelativePath());
                                if (!geckoXOfflineRootDirFileWithoutAccessKey.exists()) {
                                    geckoXOfflineRootDirFileWithoutAccessKey.mkdirs();
                                }
                                String absolutePath = new File(geckoXOfflineRootDirFileWithoutAccessKey, accessKey).getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath, "File(rootDir, accessKey).absolutePath");
                                File file = new File(absolutePath, str);
                                if (!file.exists()) {
                                    file.mkdirs();
                                }
                                String string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
                                String geckoResourcePath = getGeckoResourcePath(geckoXOfflineRootDirFileWithoutAccessKey, accessKey, str, string);
                                RLLogger rLLogger = RLLogger.INSTANCE;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("GeckoXDepender getChannelPath: rootDir=");
                                sb2.append(geckoXOfflineRootDirFileWithoutAccessKey.getAbsolutePath());
                                sb2.append(",ak=");
                                sb2.append(accessKey);
                                sb2.append(",channel=");
                                sb2.append(str);
                                sb2.append(",result=");
                                sb2.append(geckoResourcePath);
                                sb2.append(",bundle=");
                                sb2.append((Object) sb);
                                String strRelease = StringBuilderCache.release(sb2);
                                rLLogger.getClass();
                                RLLogger.LIZ(strRelease);
                                return geckoResourcePath;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.gec1", "ggecoffdir", "java/lang/Throwable", ProfileManager.VERSION);
                                RLLogger.INSTANCE.getClass();
                                RLLogger.LIZJ("getGeckoOfflineDir failed", th);
                                return null;
                            }
                        }
                    }
                    return null;
                }
            }
            RLLogger rLLogger2 = RLLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("GeckoXDepender getGeckoOfflineDir: ak=");
            sb3.append(accessKey);
            sb3.append(",bundle=");
            sb3.append(relativePath);
            String strRelease2 = StringBuilderCache.release(sb3);
            rLLogger2.getClass();
            RLLogger.LIZ(strRelease2);
            return null;
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，getGeckoOfflineDir未执行");
        return null;
    }

    private final void checkUpdateMultiV4(GeckoClient geckoClient, String str, String str2, GeckoUpdateListener geckoUpdateListener) {
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
            optionCheckUpdateParams.setListener(geckoUpdateListener);
            if (useGeckoXV4(str)) {
                HashMap map = new HashMap();
                map.put(str, new CheckRequestParamModel(str2));
                HashMap map2 = new HashMap();
                map2.put(str, getService().getConfig().getAppVersion());
                geckoClient.registerCheckUpdate(map, optionCheckUpdateParams, map2);
                return;
            }
            geckoClient.checkUpdateMulti(str2, geckoUpdateListener);
            return;
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，checkUpdateMultiV4未执行");
    }

    private final String getGeckoResourcePath(File file, String str, String str2, String str3) {
        C1540640q5L c1540640q5L;
        String channelPath;
        boolean z = false;
        if (!StringsKt__StringsJVMKt.endsWith$default(str3, "/template.js", false, 2, null)) {
            String channelPath2 = ResLoadUtils.getChannelPath(file, str, str2);
            if (str3.length() > 0) {
                z = true;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(channelPath2);
                sb.append(str3);
                return StringBuilderCache.release(sb);
            }
            return channelPath2;
        }
        try {
            c1540640q5L = new C1540640q5L(ResourceLoader.INSTANCE.getApplication(), str);
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append(File.separator);
                sb2.append(str3);
                channelPath = c1540640q5L.LIZIZ(StringBuilderCache.release(sb2));
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.gec1", "ggecres2pat", "java/lang/Throwable", ProfileManager.VERSION);
                    RLLogger.INSTANCE.getClass();
                    RLLogger.LIZJ("GeckoXDepender check file content failed", th);
                    channelPath = ResLoadUtils.getChannelPath(file, str, str2);
                    if (str3.length() > 0) {
                        z = true;
                    }
                    if (z) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(channelPath);
                        sb3.append(str3);
                        channelPath = StringBuilderCache.release(sb3);
                    }
                    return channelPath;
                } finally {
                    if (c1540640q5L != null) {
                        c1540640q5L.LIZJ();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            c1540640q5L = null;
        }
        return channelPath;
    }

    private final void checkUpdateTarget(GeckoClient geckoClient, String str, List<String> list, String str2, GeckoUpdateListener geckoUpdateListener) {
        if (this.service != null && getService().resourceConfigIsInitialized()) {
            if (list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new CheckRequestBodyModel.TargetChannel((String) it.next()));
            }
            OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
            optionCheckUpdateParams.setListener(geckoUpdateListener);
            if (useGeckoXV4(str)) {
                HashMap map = new HashMap();
                map.put(str, new CheckRequestParamModel(str2, arrayList));
                HashMap map2 = new HashMap();
                map2.put(str, getService().getConfig().getAppVersion());
                geckoClient.registerCheckUpdate(map, optionCheckUpdateParams, map2);
                return;
            }
            geckoClient.checkUpdateMulti(str2, geckoUpdateListener, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str, arrayList)));
            return;
        }
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZIZ("RL实例未初始化，checkUpdateTarget未执行");
    }
}
