package com.bytedance.forest.chain.fetchers;

import X.C1530550pp4;
import X.C1531150pq2;
import X.C1531160pq3;
import X.C1540640q5L;
import X.C1557450qWS;
import X.InterfaceC1557390qWM;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.DynamicType;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.ForestEnvData;
import com.bytedance.forest.model.ForestEnvType;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.GeckoSource;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.iesgurd.IESGurdKit;
import com.bytedance.iesgurd.IESGurdResFrom;
import com.bytedance.iesgurd.core.ResCdnCode;
import com.bytedance.iesgurd.core.ResOfflineCode;
import com.bytedance.iesgurd.loader.ResLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GeckoXAdapter {
    public static Map<String, String> CDNMultiVersionCommonParamsDelegate = null;
    public static final String DEFAULT_BUCKET_ID = "9";
    public static final String TAG = "GeckoXAdapter";

    /* renamed from: app, reason: collision with root package name */
    public final Application f7526app;
    public File appFileDir;
    public final Forest forest;
    public final ForestConfig forestConfig;
    public final HashMap<String, GeckoClient> geckoClients = new HashMap<>();
    public final IStatisticMonitor mStatisticMonitor = new IStatisticMonitor() { // from class: X.0pqc
        @Override // com.bytedance.geckox.statistic.IStatisticMonitor
        public final void LIZ(String str, JSONObject jSONObject) {
            if (!TextUtils.isEmpty(str) && jSONObject != null) {
                LogUtils logUtils = LogUtils.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event:");
                sb.append(str);
                sb.append(",data:");
                sb.append(jSONObject);
                String strRelease = StringBuilderCache.release(sb);
                logUtils.getClass();
                LogUtils.LJFF(GeckoXAdapter.TAG, strRelease, false, null, "", null);
            }
        }
    };
    public static final Companion Companion = new Companion();
    public static final List<String> fallbackCDNMultiVersionDomains = new ArrayList();
    public static final String INVALID_BUCKET_ID = "-1";
    public static String geckoBucketId = INVALID_BUCKET_ID;

    public final Application getApp() {
        return this.f7526app;
    }

    public static final class Companion {
        public final Map<String, String> getCDNMultiVersionCommonParams() {
            String appVersion;
            String strValueOf;
            Companion companion = GeckoXAdapter.Companion;
            if (access$getCDNMultiVersionCommonParamsDelegate$li(companion) != null) {
                Map<String, String> map = GeckoXAdapter.CDNMultiVersionCommonParamsDelegate;
                if (map == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("CDNMultiVersionCommonParamsDelegate");
                }
                return map;
            }
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            if (geckoGlobalManagerInst.getGlobalConfig() != null) {
                Pair[] pairArr = new Pair[5];
                GeckoGlobalManager geckoGlobalManagerInst2 = GeckoGlobalManager.inst();
                Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst2, "GeckoGlobalManager.inst()");
                GeckoGlobalConfig globalConfig = geckoGlobalManagerInst2.getGlobalConfig();
                if (globalConfig != null) {
                    appVersion = globalConfig.getAppVersion();
                } else {
                    appVersion = null;
                }
                pairArr[0] = TuplesKt.to("version_name", appVersion);
                pairArr[1] = TuplesKt.to("device_platform", "android");
                pairArr[2] = TuplesKt.to("os", "android");
                GeckoGlobalManager geckoGlobalManagerInst3 = GeckoGlobalManager.inst();
                Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst3, "GeckoGlobalManager.inst()");
                GeckoGlobalConfig globalConfig2 = geckoGlobalManagerInst3.getGlobalConfig();
                if (globalConfig2 != null) {
                    strValueOf = String.valueOf(globalConfig2.getAppId());
                } else {
                    strValueOf = null;
                }
                pairArr[3] = TuplesKt.to("aid", strValueOf);
                pairArr[4] = TuplesKt.to("gecko_bkt", companion.getGeckoBucketId(null));
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                GeckoXAdapter.CDNMultiVersionCommonParamsDelegate = mapMapOf;
                if (mapMapOf == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("CDNMultiVersionCommonParamsDelegate");
                }
                return mapMapOf;
            }
            return MapsKt__MapsKt.mapOf(TuplesKt.to("version_name", ""), TuplesKt.to("device_platform", "android"), TuplesKt.to("os", "android"), TuplesKt.to("aid", ""), TuplesKt.to("gecko_bkt", GeckoXAdapter.DEFAULT_BUCKET_ID));
        }

        public static final /* synthetic */ Map access$getCDNMultiVersionCommonParamsDelegate$li(Companion companion) {
            return GeckoXAdapter.CDNMultiVersionCommonParamsDelegate;
        }

        public final void addDefaultCDNMultiVersionDomains(List<String> list) {
            GeckoXAdapter.fallbackCDNMultiVersionDomains.addAll(list);
        }

        private final String dealWithBoeDomainIfNeed(String str) {
            ForestEnvType type;
            ForestEnvData envData$forest_release = Forest.Companion.getEnvData$forest_release();
            if (envData$forest_release != null) {
                type = envData$forest_release.getType();
            } else {
                type = null;
            }
            if (type == ForestEnvType.BOE && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".boe-gateway.byted.org", false, 2, (Object) null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(".boe-gateway.byted.org");
                return StringBuilderCache.release(sb);
            }
            return str;
        }

        public final boolean canParsed(String str) {
            Object objCreateFailure;
            if (str.length() == 0) {
                return false;
            }
            try {
                objCreateFailure = Uri.parse(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.cha5.fetchers.GeckoXAdapter$Companion", "canParsed", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Uri uri = (Uri) objCreateFailure;
            if (uri == null) {
                return false;
            }
            return canParsed(uri);
        }

        public final boolean canParsed(Uri uri) {
            GlobalConfigSettings.ResourceMeta resourceMeta;
            if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
                return false;
            }
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            GlobalConfigSettings globalSettings = geckoGlobalManagerInst.getGlobalSettings();
            String str = null;
            if (globalSettings != null && (resourceMeta = globalSettings.getResourceMeta()) != null) {
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                String prefixAsGeckoCDN = getPrefixAsGeckoCDN(path);
                if (prefixAsGeckoCDN.length() == 0) {
                    return false;
                }
                GlobalConfigSettings.CurrentLevelConfig config = resourceMeta.getConfig();
                if (config == null) {
                    LogUtils.INSTANCE.e(null, "could not get any valid config", null);
                    return false;
                }
                LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
                Map<String, String> prefix2AccessKey = config.getPrefix2AccessKey();
                if (prefix2AccessKey != null) {
                    str = prefix2AccessKey.get(prefixAsGeckoCDN);
                }
                return loaderUtils.isNotNullOrEmpty(str);
            }
            LogUtils.INSTANCE.e(null, "could not get any valid resource meta", null);
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String getGeckoBucketId(java.lang.Long r6) {
            /*
                r5 = this;
                java.lang.String r1 = com.bytedance.forest.chain.fetchers.GeckoXAdapter.geckoBucketId
                java.lang.String r0 = "-1"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                r4 = 1
                r0 = r0 ^ 1
                if (r0 == 0) goto L10
                java.lang.String r0 = com.bytedance.forest.chain.fetchers.GeckoXAdapter.geckoBucketId
                return r0
            L10:
                if (r6 != 0) goto L2d
                com.bytedance.geckox.GeckoGlobalManager r1 = com.bytedance.geckox.GeckoGlobalManager.inst()
                java.lang.String r0 = "GeckoGlobalManager.inst()"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                com.bytedance.geckox.GeckoGlobalConfig r0 = r1.getGlobalConfig()
                if (r0 == 0) goto L53
                java.lang.String r0 = r0.getDeviceId()
                if (r0 == 0) goto L53
                java.lang.Long r6 = kotlin.text.StringsKt.toLongOrNull(r0)
                if (r6 == 0) goto L53
            L2d:
                long r2 = r6.longValue()
                r0 = 100
                long r0 = (long) r0
                long r2 = r2 % r0
                int r1 = (int) r2
                if (r1 != 0) goto L3d
                java.lang.String r0 = "s01"
            L3a:
                com.bytedance.forest.chain.fetchers.GeckoXAdapter.geckoBucketId = r0
                return r0
            L3d:
                if (r4 > r1) goto L4c
                r0 = 4
                if (r0 < r1) goto L45
                java.lang.String r0 = "s05"
                goto L3a
            L45:
                r0 = 9
                if (r0 < r1) goto L4c
                java.lang.String r0 = "0"
                goto L3a
            L4c:
                int r0 = r1 / 10
                java.lang.String r0 = java.lang.String.valueOf(r0)
                goto L3a
            L53:
                java.lang.String r0 = "9"
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.chain.fetchers.GeckoXAdapter.Companion.getGeckoBucketId(java.lang.Long):java.lang.String");
        }

        public final String getPrefixAsGeckoCDN(String str) {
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

        public final boolean isCDNMultiVersionResource(String str) {
            List<String> domains;
            GlobalConfigSettings.ResourceMeta resourceMeta;
            GlobalConfigSettings.CurrentLevelConfig config;
            GlobalConfigSettings.CDNMultiVersion cDNMultiVersion;
            if (str == null || StringsKt__StringsKt.isBlank(str)) {
                return false;
            }
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            GlobalConfigSettings globalSettings = geckoGlobalManagerInst.getGlobalSettings();
            if (globalSettings == null || (resourceMeta = globalSettings.getResourceMeta()) == null || (config = resourceMeta.getConfig()) == null || (cDNMultiVersion = config.getCDNMultiVersion()) == null || (domains = cDNMultiVersion.getDomains()) == null) {
                domains = GeckoXAdapter.fallbackCDNMultiVersionDomains;
            }
            if (domains.isEmpty()) {
                return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "gr-sourcecdn.bytegecko.com", false, 2, (Object) null);
            }
            for (Object obj : domains) {
                String it = (String) obj;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it, false, 2, (Object) null)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }

        public final String addCommonParamsForCDNMultiVersionURL(String str) {
            String str2;
            if (!isCDNMultiVersionResource(str)) {
                LogUtils logUtils = LogUtils.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" is not a cdn-multiple-version url");
                String strRelease = StringBuilderCache.release(sb);
                logUtils.getClass();
                LogUtils.LJFF(GeckoXAdapter.TAG, strRelease, false, null, "", null);
                return str;
            }
            Map<String, String> cDNMultiVersionCommonParams = getCDNMultiVersionCommonParams();
            if (cDNMultiVersionCommonParams.isEmpty()) {
                LogUtils logUtils2 = LogUtils.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("no cdn-multiple-version params need to add on ");
                sb2.append(str);
                String strRelease2 = StringBuilderCache.release(sb2);
                logUtils2.getClass();
                LogUtils.LJFF(GeckoXAdapter.TAG, strRelease2, false, null, "", null);
            }
            try {
                Uri uri = Uri.parse(str);
                Uri.Builder builderBuildUpon = uri.buildUpon();
                for (Map.Entry<String, String> entry : cDNMultiVersionCommonParams.entrySet()) {
                    if (uri.getQueryParameter(entry.getKey()) == null) {
                        builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    } else {
                        LogUtils logUtils3 = LogUtils.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Parameter ");
                        sb3.append(entry.getKey());
                        sb3.append(" of cdn-multiple-version already exists, value is:");
                        sb3.append(entry.getValue());
                        sb3.append('.');
                        String strRelease3 = StringBuilderCache.release(sb3);
                        logUtils3.getClass();
                        LogUtils.LJFF(GeckoXAdapter.TAG, strRelease3, false, null, "", null);
                    }
                }
                ForestEnvData envData$forest_release = Forest.Companion.getEnvData$forest_release();
                if (envData$forest_release != null) {
                    Pair[] pairArr = new Pair[2];
                    if (envData$forest_release.getType() == ForestEnvType.PPE) {
                        str2 = "x-use-ppe";
                    } else {
                        str2 = "x-use-boe";
                    }
                    pairArr[0] = TuplesKt.to(str2, ProfileManager.VERSION);
                    pairArr[1] = TuplesKt.to("x-tt-env", envData$forest_release.getName());
                    for (Map.Entry entry2 : MapsKt__MapsKt.mapOf(pairArr).entrySet()) {
                        if (uri.getQueryParameter((String) entry2.getKey()) == null) {
                            builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
                        } else {
                            LogUtils logUtils4 = LogUtils.INSTANCE;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Parameter ");
                            sb4.append((String) entry2.getKey());
                            sb4.append(" of cdn-multiple-version already exists for ");
                            sb4.append(str);
                            sb4.append(", except:");
                            sb4.append((String) entry2.getValue());
                            sb4.append(", current:");
                            sb4.append(uri.getQueryParameter((String) entry2.getKey()));
                            sb4.append('.');
                            String strRelease4 = StringBuilderCache.release(sb4);
                            logUtils4.getClass();
                            LogUtils.LJFF(GeckoXAdapter.TAG, strRelease4, false, null, "", null);
                        }
                    }
                }
                String host = uri.getHost();
                if (host == null) {
                    Intrinsics.throwNpe();
                }
                String strDealWithBoeDomainIfNeed = dealWithBoeDomainIfNeed(host);
                if (Intrinsics.areEqual(strDealWithBoeDomainIfNeed, host)) {
                    String string = builderBuildUpon.build().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "builder.build().toString()");
                    return StringsKt__StringsJVMKt.replace$default(string, host, strDealWithBoeDomainIfNeed, false, 4, (Object) null);
                }
                String string2 = builderBuildUpon.build().toString();
                Intrinsics.checkExpressionValueIsNotNull(string2, "builder.build().toString()");
                return string2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.cha5.fetchers.GeckoXAdapter$Companion", "addCommonParamsForCDNMultiVersionURL", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtils logUtils5 = LogUtils.INSTANCE;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("build cdn-multiple-version for ");
                sb5.append(str);
                sb5.append(" failed, error: ");
                sb5.append(th.getMessage());
                logUtils5.e(GeckoXAdapter.TAG, StringBuilderCache.release(sb5), null);
                return str;
            }
        }
    }

    public final GeckoClient getNormalGeckoXClient$forest_release(String str) {
        GeckoClient geckoClient = this.geckoClients.get(str);
        if (geckoClient == null) {
            GeckoClient geckoClientInitGeckoXMultiClient = initGeckoXMultiClient(str);
            this.geckoClients.put(str, geckoClientInitGeckoXMultiClient);
            return geckoClientInitGeckoXMultiClient;
        }
        return geckoClient;
    }

    public final Map<String, Map<String, String>> getCustomParams$forest_release(String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            str2 = str;
        } else {
            str2 = "";
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        GeckoConfig geckoConfigLIZ = this.forestConfig.LIZ(str);
        if (geckoConfigLIZ != null) {
            linkedHashMap2.put("business_version", geckoConfigLIZ.LJ);
        }
        linkedHashMap.put(str2, linkedHashMap2);
        return linkedHashMap;
    }

    private final GeckoClient initGeckoXMultiClient(String str) {
        GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(str);
        if (geckoClientFromRegister != null) {
            return geckoClientFromRegister;
        }
        GeckoConfig geckoConfigLIZ = this.forestConfig.LIZ(str);
        GeckoClient geckoClientCreate = null;
        if (geckoConfigLIZ != null) {
            String str2 = geckoConfigLIZ.LJFF;
            File fileLIZ = geckoConfigLIZ.LIZ(this.f7526app);
            try {
                GeckoConfig.Builder builder = new GeckoConfig.Builder(this.f7526app);
                builder.host(this.forestConfig.LJII);
                builder.appId(geckoConfigLIZ.LIZLLL);
                builder.appVersion(geckoConfigLIZ.LJ);
                builder.netStack((INetWork) null);
                builder.cacheConfig(null);
                builder.statisticMonitor(this.mStatisticMonitor);
                builder.region(geckoConfigLIZ.LJI);
                builder.accessKey(str);
                builder.allLocalAccessKeys(str);
                builder.deviceId(str2);
                builder.resRootDir(fileLIZ);
                geckoClientCreate = GeckoClient.create(builder.build());
                return geckoClientCreate;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.for2.cha5.fetchers.GeckoXAdapter", "ingecxmulcli", "java/lang/Exception", ProfileManager.VERSION);
                LogUtils.INSTANCE.e(TAG, "GeckoClient.create error", e);
            }
        }
        return geckoClientCreate;
    }

    public GeckoXAdapter(Application application, Forest forest) {
        this.f7526app = application;
        this.forest = forest;
        this.forestConfig = forest.getConfig();
    }

    public final boolean checkChannelExists(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && IESGurdKit.LIZIZ(str, str2) > 0) {
            return true;
        }
        return false;
    }

    public final long getChannelVersion(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return IESGurdKit.LIZIZ(str, str2);
        }
        return 0L;
    }

    public final boolean isGeckoCDNAndMergeConfig(Uri uri, String str, Request request) {
        GlobalConfigSettings.ResourceMeta resourceMeta;
        String str2;
        GlobalConfigSettings.CurrentLevelConfig config;
        List<GlobalConfigSettings.PipelineStep> pipeline;
        GlobalConfigSettings.CDNFallBackConfig cdnFallback;
        boolean z;
        Map<String, GlobalConfigSettings.ChannelMetaInfo> channels;
        GlobalConfigSettings.ChannelMetaInfo channelMetaInfo;
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GlobalConfigSettings globalSettings = geckoGlobalManagerInst.getGlobalSettings();
        GlobalConfigSettings.CurrentLevelConfig config2 = null;
        if (globalSettings != null) {
            resourceMeta = globalSettings.getResourceMeta();
        } else {
            resourceMeta = null;
        }
        boolean z2 = false;
        if (resourceMeta == null) {
            LogUtils.INSTANCE.e(null, "could not get any valid resource meta", null);
            return false;
        }
        Companion companion = Companion;
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String prefixAsGeckoCDN = companion.getPrefixAsGeckoCDN(path);
        GlobalConfigSettings.CurrentLevelConfig config3 = resourceMeta.getConfig();
        if (config3 == null) {
            LogUtils.INSTANCE.e(null, "could not get any valid config", null);
            return false;
        }
        Map<String, String> prefix2AccessKey = config3.getPrefix2AccessKey();
        if (prefix2AccessKey != null && (str2 = prefix2AccessKey.get(prefixAsGeckoCDN)) != null && str2.length() != 0) {
            request.getGeckoModel().LIZ = str2;
            GlobalConfigSettings.AccessKeyMetaInfo accessKeyMetaInfo = resourceMeta.getAccessKeys().get(str2);
            if (accessKeyMetaInfo != null) {
                config = accessKeyMetaInfo.getConfig();
            } else {
                config = null;
            }
            GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(str, prefixAsGeckoCDN);
            if (channelBundleByPrefix != null && !channelBundleByPrefix.LIZIZ()) {
                request.setGeckoSource(GeckoSource.REMOTE_SETTING);
                request.getGeckoModel().LIZIZ = channelBundleByPrefix.getChannel();
                request.getGeckoModel().LIZJ = channelBundleByPrefix.getBundle();
            }
            GlobalConfigSettings.AccessKeyMetaInfo accessKeyMetaInfo2 = resourceMeta.getAccessKeys().get(str2);
            if (((accessKeyMetaInfo2 != null && (channels = accessKeyMetaInfo2.getChannels()) != null && (channelMetaInfo = channels.get(request.getGeckoModel().getChannel())) != null && (config2 = channelMetaInfo.getConfig()) != null && (pipeline = config2.getPipeline()) != null) || ((config != null && (pipeline = config.getPipeline()) != null) || (pipeline = config3.getPipeline()) != null)) && (!pipeline.isEmpty())) {
                List<FetcherType> fetcherSequence = request.getFetcherSequence();
                fetcherSequence.clear();
                for (GlobalConfigSettings.PipelineStep pipelineStep : pipeline) {
                    if (pipelineStep != null) {
                        int type = pipelineStep.getType();
                        if (type != 1) {
                            if (type != 2) {
                                if (type == 3) {
                                    fetcherSequence.add(FetcherType.BUILTIN);
                                }
                            } else {
                                fetcherSequence.add(FetcherType.CDN);
                                if (pipelineStep.getNoCache() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                request.setEnableCDNCache(z);
                            }
                        } else {
                            fetcherSequence.add(FetcherType.GECKO);
                            request.setWaitGeckoUpdate(DynamicType.INSTANCE.asWaitGeckoUpdate(pipelineStep.getUpdate()));
                        }
                    }
                }
            }
            if (((config2 != null && (cdnFallback = config2.getCdnFallback()) != null) || ((config != null && (cdnFallback = config.getCdnFallback()) != null) || (cdnFallback = config3.getCdnFallback()) != null)) && cdnFallback.getDomains() != null) {
                List<String> domains = cdnFallback.getDomains();
                Iterator<String> it = domains.iterator();
                while (it.hasNext()) {
                    request.getRemainedFallbackDomains$forest_release().add(it.next());
                }
                request.setFallbackDomains(domains);
                request.setLoadRetryTimes(RangesKt___RangesKt.coerceAtLeast(cdnFallback.getMaxAttempts(), 1) - 1);
                if (cdnFallback.getShuffle() == 1) {
                    z2 = true;
                }
                request.setSupportShuffle(z2);
            }
            return true;
        }
        LogUtils.INSTANCE.e(null, "could not get any valid access key from remote settings", null);
        return false;
    }

    public final void getGeckoResourceData(Response response, String str, String str2, com.bytedance.forest.model.GeckoConfig geckoConfig, Function1<? super C1531150pq2, Unit> function1) {
        getGeckoResourceData(response, str, str2, null, geckoConfig, function1);
    }

    public final void getGeckoResourceData(Response response, String str, String str2, Long l, com.bytedance.forest.model.GeckoConfig geckoConfig, Function1<? super C1531150pq2, Unit> function1) {
        boolean z;
        C1531150pq2 c1531150pq2;
        C1540640q5L c1540640q5L;
        C1531150pq2 c1531150pq22;
        String strLIZIZ;
        long jLongValue;
        Long l2 = l;
        String accessKey = geckoConfig.getAccessKey();
        if (accessKey.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && str.length() != 0 && str2.length() != 0) {
            File fileLIZ = geckoConfig.LIZ(this.f7526app);
            Request request = response.LJIILLIIL;
            String sessionId = request.getSessionId();
            if (sessionId != null && sessionId.length() != 0) {
                C1530550pp4 sessionManager$forest_release = this.forest.getSessionManager$forest_release();
                sessionManager$forest_release.getClass();
                Pair pair = TuplesKt.to(sessionId, accessKey);
                synchronized (sessionManager$forest_release.LIZ) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) sessionManager$forest_release.LIZ;
                    c1540640q5L = (C1540640q5L) linkedHashMap.get(pair);
                    if (c1540640q5L == null) {
                        c1540640q5L = new C1540640q5L(sessionManager$forest_release.LIZIZ, fileLIZ, accessKey);
                        linkedHashMap.put(pair, c1540640q5L);
                    }
                }
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(File.separator);
                    sb.append(str2);
                    strLIZIZ = c1540640q5L.LIZIZ(StringBuilderCache.release(sb));
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.for2.cha5.fetchers.GeckoXAdapter", "getGeckoResourceData", "java/lang/Throwable", ProfileManager.VERSION);
                        LogUtils.INSTANCE.e(TAG, "get file data for " + accessKey + '/' + str + '/' + str2 + " from gecko failed", th);
                        c1531150pq22 = new C1531150pq2(new C1531160pq3(Integer.MIN_VALUE, th.getMessage(), 12), IESGurdResFrom.NONE, 0L, (String) null, 28);
                        c1540640q5L.LIZJ();
                    } finally {
                        c1540640q5L.LIZJ();
                    }
                }
                if (strLIZIZ != null) {
                    IESGurdResFrom iESGurdResFrom = IESGurdResFrom.OFFLINE;
                    if (l2 == null && (l2 = (Long) ((HashMap) c1540640q5L.LIZ.LIZLLL()).get(str)) == null) {
                        jLongValue = 0;
                    } else {
                        jLongValue = l2.longValue();
                    }
                    c1531150pq22 = new C1531150pq2((C1531160pq3) null, iESGurdResFrom, jLongValue, strLIZIZ, 17);
                    function1.invoke(c1531150pq22);
                    return;
                }
                throw new IllegalStateException("can not get file path from gecko");
            }
            String accessKey2 = geckoConfig.getAccessKey();
            String absolutePath = fileLIZ.getAbsolutePath();
            C1557450qWS c1557450qWS = new C1557450qWS(GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG, accessKey2, str, str2, absolutePath, false, false);
            if (request.getLoadToMemory() && !request.getNeedLocalFile() && !request.getOnlyLocal() && !request.getDisableCdn()) {
                Map<String, InterfaceC1557390qWM> map = IESGurdKit.LIZ;
                new ResLoader(c1557450qWS, function1).LIZLLL();
                return;
            }
            Map<String, InterfaceC1557390qWM> map2 = IESGurdKit.LIZ;
            C1557450qWS c1557450qWS2 = new C1557450qWS(GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG, accessKey2, str, str2, absolutePath, true, false);
            ResLoader resLoader = new ResLoader(c1557450qWS2, function1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getPath: ");
            sb2.append(c1557450qWS2);
            GeckoLogger.LIZ(StringBuilderCache.release(sb2));
            if (resLoader.LIZ.length() != 0 && resLoader.LIZIZ.length() != 0 && resLoader.LIZJ.length() != 0 && resLoader.LIZLLL.length() != 0) {
                c1531150pq2 = resLoader.LJ(false);
                C1531160pq3 c1531160pq3 = c1531150pq2.LIZ;
                if (c1531160pq3 != null) {
                    c1531160pq3.LIZJ = ResCdnCode.ONLY_OFFLINE.getType();
                    c1531160pq3.LIZLLL = "only offline";
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("invalid params: ");
                sb3.append(resLoader.LIZ);
                sb3.append('-');
                sb3.append(resLoader.LIZIZ);
                sb3.append('-');
                sb3.append(resLoader.LIZJ);
                sb3.append('-');
                sb3.append(resLoader.LIZLLL);
                c1531150pq2 = new C1531150pq2(new C1531160pq3(ResOfflineCode.INVALID_PARAMS.getType(), StringBuilderCache.release(sb3), 12), (IESGurdResFrom) null, 0L, (String) null, 30);
            }
            C1531160pq3 c1531160pq32 = c1531150pq2.LIZ;
            if (c1531160pq32 == null || c1531160pq32.LIZ != ResOfflineCode.INVALID_PARAMS.getType()) {
                resLoader.LJFF("getPath", c1531150pq2);
            }
            resLoader.LIZJ(c1531150pq2);
            return;
        }
        function1.invoke(new C1531150pq2(new C1531160pq3(Integer.MIN_VALUE, "ak/channel/bundle is empty", 12), IESGurdResFrom.NONE, 0L, (String) null, 28));
    }
}
