package com.bytedance.caijing.sdk.infra.base.impl.gecko;

import X.C1531570pqi;
import X.C1540570q5E;
import X.C1540650q5M;
import X.C1554810qSC;
import X.InterfaceC1510450pIe;
import X.InterfaceC1540610q5I;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService;
import com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService;
import com.bytedance.caijing.sdk.infra.base.api.gecko.IRequestIntercept;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GeckoServiceImpl implements GeckoService {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void forceUpdateChannel(com.android.ttcjpaysdk.base.service.IUpdateConfig r9, com.bytedance.caijing.sdk.infra.base.api.gecko.OnGeckoUpdateReportListener r10) {
        /*
            r8 = this;
            java.lang.String r0 = "updateConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "reportListener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.geckox.GeckoClientManager r1 = com.bytedance.geckox.GeckoClientManager.INSTANCE
            java.lang.String r0 = r9.getAk()
            com.bytedance.geckox.GeckoClient r4 = r1.getGeckoClientFromRegister(r0)
            com.bytedance.geckox.OptionCheckUpdateParams r3 = new com.bytedance.geckox.OptionCheckUpdateParams
            r3.<init>()
            int r0 = r9.getUpdateLevel()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r1 = 1
            if (r2 == 0) goto L86
            int r0 = r2.intValue()
            if (r0 != 0) goto L6e
            r0 = 0
        L2b:
            r3.setChannelUpdatePriority(r0)
            boolean r0 = r9.disableThrottle()
            r0 = r0 ^ 1
            r3.setEnableThrottle(r0)
            com.bytedance.caijing.sdk.infra.base.impl.gecko.CJGeckoUpdateListener r0 = new com.bytedance.caijing.sdk.infra.base.impl.gecko.CJGeckoUpdateListener
            r0.<init>(r9, r10)
            r3.setListener(r0)
            java.lang.String r7 = r9.getAk()
            java.util.List r1 = r9.getChannelList()
            r6 = 0
            if (r1 == 0) goto L88
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r5.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L59:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            com.bytedance.geckox.model.CheckRequestBodyModel$TargetChannel r0 = new com.bytedance.geckox.model.CheckRequestBodyModel$TargetChannel
            r0.<init>(r1)
            r5.add(r0)
            goto L59
        L6e:
            int r0 = r2.intValue()
            if (r0 == r1) goto L86
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L7d
            r0 = 2
            goto L2b
        L7d:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L86
            r0 = 3
            goto L2b
        L86:
            r0 = 1
            goto L2b
        L88:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L8c:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r5)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            if (r4 == 0) goto L99
            r4.checkUpdateMulti(r6, r0, r3)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.gecko.GeckoServiceImpl.forceUpdateChannel(com.android.ttcjpaysdk.base.service.IUpdateConfig, com.bytedance.caijing.sdk.infra.base.api.gecko.OnGeckoUpdateReportListener):void");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final WebResourceResponse shouldInterceptRequest(Object obj, WebView webView, String str) {
        C1554810qSC c1554810qSC;
        if (!(obj instanceof C1554810qSC) || (c1554810qSC = (C1554810qSC) obj) == null) {
            return null;
        }
        return c1554810qSC.LIZ(webView, str);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final boolean checkChannelUseful(String str, File rootDir, String accessKey) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        if (str != null && StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return ResLoadUtils.checkExist(rootDir, accessKey, str);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final boolean checkExist(File file, String str, String str2) {
        try {
            return ResLoadUtils.checkExist(file, str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.ge.gec15", "checkExist", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final long getLatestChannelVersion(File file, String str, String str2) {
        Intrinsics.checkNotNullParameter(file, "file");
        Long latestChannelVersion = ResLoadUtils.getLatestChannelVersion(file, str, str2);
        Intrinsics.checkNotNullExpressionValue(latestChannelVersion, "getLatestChannelVersion(...)");
        return latestChannelVersion.longValue();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final WebResourceResponse getWebResourceResponse(String mimeType, String encode, InputStream inputStream) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(encode, "encode");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        return C1531570pqi.LIZ(inputStream, mimeType, encode);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final String getChannelVersion(String str, File rootDir, String accessKey) {
        boolean z;
        Long latestChannelVersion;
        String string;
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        String str2 = null;
        if (z) {
            str2 = str;
        }
        if (str2 != null || (latestChannelVersion = ResLoadUtils.getLatestChannelVersion(rootDir, accessKey, str)) == null || (string = latestChannelVersion.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final void initGeckoRegister(String accessKey, String path, final String version) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(version, "version");
        GeckoGlobalManager.inst().registerAccessKey2Dir(accessKey, path);
        HashMap map = new HashMap();
        map.put("business_version", new OptionCheckUpdateParams.CustomValue() { // from class: com.bytedance.caijing.sdk.infra.base.impl.gecko.GeckoServiceImpl.initGeckoRegister.1
            @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
            public final Object getValue() {
                return version;
            }
        });
        GeckoGlobalManager.inst().registerCustomParams(accessKey, map);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final boolean checkExistFile(File file, String str, String str2, String str3) {
        try {
            return ResLoadUtils.checkChannelFileExist(file, str, str2, str3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.ge.gec15", "checkExistFile", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final InputStream getFileFromGecko(Context context, File rootDir, String accessKey, String channel, String path) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            if (context != null) {
                C1540650q5M c1540650q5M = new C1540650q5M(context, rootDir, accessKey);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(channel);
                sb.append('/');
                sb.append(path);
                return c1540650q5M.LIZ(StringBuilderCache.release(sb));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.ge.gec15", "gfifgec", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final Object initFalcon(Context context, String accessKey, String str, String host, List<Pattern> list, List<? extends Uri> cacheDir, final IRequestIntercept intercept) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        C1540570q5E c1540570q5E = new C1540570q5E(context.getApplicationContext());
        c1540570q5E.LIZIZ = accessKey;
        c1540570q5E.LJIIJ = "CN";
        c1540570q5E.LJI = list;
        c1540570q5E.LJII = cacheDir;
        c1540570q5E.LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1510450pIe() { // from class: com.bytedance.caijing.sdk.infra.base.impl.gecko.GeckoServiceImpl$initFalcon$falconWebOffline$1$1
            @Override // X.InterfaceC1510450pIe
            public final WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                return intercept.shouldInterceptRequest(webView, str2);
            }
        });
        c1540570q5E.LJFF = false;
        c1540570q5E.LJ = new InterfaceC1540610q5I() { // from class: com.bytedance.caijing.sdk.infra.base.impl.gecko.GeckoServiceImpl$initFalcon$falconWebOffline$1$2
        };
        c1540570q5E.LJIIIZ = host;
        c1540570q5E.LJIIIIZZ = str;
        return new C1554810qSC(c1540570q5E.LIZ());
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService
    public final Object initGeckoClient(long j, String did, Context context, String str, String host, String version, File file, String group) {
        GeckoClient geckoClientCreate;
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(group, "group");
        GeckoConfig.Builder builder = new GeckoConfig.Builder(context.getApplicationContext());
        builder.accessKey(str);
        builder.appId(j);
        builder.deviceId(did);
        builder.host(host);
        builder.appVersion(version);
        builder.needServerMonitor(false);
        builder.statisticMonitor((IStatisticMonitor) new IStatisticMonitor() { // from class: com.bytedance.caijing.sdk.infra.base.impl.gecko.GeckoServiceImpl$initGeckoClient$geckoClient$1$1
            @Override // com.bytedance.geckox.statistic.IStatisticMonitor
            public final void LIZ(String str2, JSONObject jSONObject) {
                AppLogService appLogService = (AppLogService) CJServiceManager.INSTANCE.getService(AppLogService.class);
                if (appLogService != null) {
                    appLogService.onEventV3(str2, jSONObject);
                }
            }
        });
        builder.setEnableSync(true);
        builder.allLocalAccessKeys(str);
        builder.resRootDir(file);
        GeckoConfig geckoConfigBuild = builder.build();
        if (geckoConfigBuild != null) {
            geckoClientCreate = GeckoClient.create(geckoConfigBuild);
        } else {
            geckoClientCreate = null;
        }
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setEnableThrottle(false);
        optionCheckUpdateParams.setEnableRetry(true);
        Map<String, CheckRequestParamModel> mapMapOf = MapsKt__MapsJVMKt.mapOf(new Pair(str, new CheckRequestParamModel(group)));
        Map<String, String> mapMapOf2 = MapsKt__MapsJVMKt.mapOf(new Pair(str, version));
        if (geckoClientCreate != null) {
            geckoClientCreate.registerCheckUpdate(mapMapOf, optionCheckUpdateParams, mapMapOf2);
        }
        return geckoClientCreate;
    }
}
