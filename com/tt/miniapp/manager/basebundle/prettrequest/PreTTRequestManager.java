package com.tt.miniapp.manager.basebundle.prettrequest;

import O.O;
import X.C0IXY;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieJar;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.mime.ByteArrayRequestBody;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestData;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRuleList;
import com.tt.miniapp.manager.basebundle.prettrequest.RequestTask;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.preload.PreloadInfoRecorder;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.process.HostProcessBridge;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS17S1500000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PreTTRequestManager {
    public static final PreTTRequestManager INSTANCE = new PreTTRequestManager();
    public static final HashSet<String> isPrefetchingOnPreload = new HashSet<>();

    public static final class PrefetchResult {
        public final PrefetchDetail detail;
        public final boolean hitPrefetchCache;
        public final boolean prefetchCacheFirstHit;
        public final BdpNetResponse response;

        public final PrefetchResult copy(PrefetchDetail detail, boolean z, boolean z2, BdpNetResponse bdpNetResponse) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new PrefetchResult(detail, z, z2, bdpNetResponse);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrefetchResult)) {
                return false;
            }
            PrefetchResult prefetchResult = (PrefetchResult) obj;
            return this.detail == prefetchResult.detail && this.hitPrefetchCache == prefetchResult.hitPrefetchCache && this.prefetchCacheFirstHit == prefetchResult.prefetchCacheFirstHit && Intrinsics.areEqual(this.response, prefetchResult.response);
        }

        public int hashCode() {
            int iHashCode = ((((this.detail.hashCode() * 31) + (this.hitPrefetchCache ? 1231 : 1237)) * 31) + (this.prefetchCacheFirstHit ? 1231 : 1237)) * 31;
            BdpNetResponse bdpNetResponse = this.response;
            return iHashCode + (bdpNetResponse == null ? 0 : bdpNetResponse.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PrefetchResult(detail=");
            sb.append(this.detail);
            sb.append(", hitPrefetchCache=");
            sb.append(this.hitPrefetchCache);
            sb.append(", prefetchCacheFirstHit=");
            sb.append(this.prefetchCacheFirstHit);
            sb.append(", response=");
            sb.append(this.response);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final PrefetchDetail getDetail() {
            return this.detail;
        }

        public final boolean getHitPrefetchCache() {
            return this.hitPrefetchCache;
        }

        public final boolean getPrefetchCacheFirstHit() {
            return this.prefetchCacheFirstHit;
        }

        public final BdpNetResponse getResponse() {
            return this.response;
        }

        public PrefetchResult(PrefetchDetail detail, boolean z, boolean z2, BdpNetResponse bdpNetResponse) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
            this.hitPrefetchCache = z;
            this.prefetchCacheFirstHit = z2;
            this.response = bdpNetResponse;
        }
    }

    /* loaded from: classes4.dex */
    public static final class PrefetchTask implements Runnable {
        public CallbackRunnable _d_p;
        public final WeakReference<BdpAppContext> appContextRef;
        public final String appId;
        public final boolean appendDomainCookie;
        public final PrefetchRule prefetchRule;
        public final BdpNetRequest request;

        public final String getAppId() {
            return this.appId;
        }

        public final boolean getAppendDomainCookie() {
            return this.appendDomainCookie;
        }

        public final PrefetchRule getPrefetchRule() {
            return this.prefetchRule;
        }

        public final BdpNetRequest getRequest() {
            return this.request;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            BdpAppContext bdpAppContext = this.appContextRef.get();
            if (bdpAppContext == null) {
                BdpLogger.w("PreTTRequestManager", "appContext destroyed...");
                PrefetchResponse respWarp = this.prefetchRule.getRespWarp();
                if (respWarp != null) {
                    respWarp.unlock();
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start prefetch...");
            sb.append(this.request.getUrl());
            console(bdpAppContext, StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", this.request.getUrl());
            jSONObject.put("prefetch", this.prefetchRule);
            jSONObject.put("timeStamp", System.currentTimeMillis());
            onResponse(bdpAppContext, jSONObject, PreTTRequestManager.INSTANCE.executeRequest(bdpAppContext.getApplicationContext(), this.appId, this.appendDomainCookie, this.request));
        }

        public final void console(BdpAppContext appContext, Object data) throws JSONException {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(data, "data");
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("method", "log");
                jSONObject.put("msg", data);
                jSONArray.put(jSONObject);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PreTTRequestManager", jSONArray);
                }
                ((JscCoreService) appContext.getService(JscCoreService.class)).sendVConsole(jSONArray);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre36", "con39", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("PreTTRequestManager", e);
            }
        }

        public final void onResponse(BdpAppContext appContext, JSONObject msg, BdpNetResponse response) throws JSONException {
            String message;
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                response.bytes();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.man.bas3.pre5.pre36", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            this.prefetchRule.onNetworkResponse(new PrefetchResponse(response));
            try {
                if (response.getThrowable() == null && response.bytes() != null) {
                    byte[] bArrBytes = response.bytes();
                    Intrinsics.checkNotNull(bArrBytes);
                    if (bArrBytes.length <= 262144) {
                        msg.put("data", response.stringBody());
                    } else {
                        msg.put("data", "max length data");
                    }
                } else {
                    msg.put("data", O.C("error:", Log.getStackTraceString(response.getThrowable())));
                }
                SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
                if (schemeInfo != null) {
                    if (response.getThrowable() != null) {
                        message = Log.getStackTraceString(response.getThrowable());
                    } else {
                        message = response.getMessage();
                        if (message == null) {
                            message = "";
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(message, "if (response.throwable !…y()\n                    }");
                    PreTTRequestManager.INSTANCE.reportPrefetchEvent(appContext.getApplicationContext(), "launch", schemeInfo, response.getCode(), message);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.tt.m.man.bas3.pre5.pre36", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("PreTTRequestManager", th2);
            }
            console(appContext, msg);
        }

        public PrefetchTask(BdpAppContext appContext, BdpNetRequest request, String appId, boolean z, PrefetchRule prefetchRule) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(prefetchRule, "prefetchRule");
            this.request = request;
            this.appId = appId;
            this.appendDomainCookie = z;
            this.prefetchRule = prefetchRule;
            this.appContextRef = new WeakReference<>(appContext);
            prefetchRule.setRespWarp(new PrefetchResponse(new BdpNetResponse(-100, "", request.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, null, request.getRequestLibType(), new BdpNetworkMetric(), MapsKt__MapsKt.emptyMap())));
        }
    }

    public final boolean isNullOrEmpty$miniapp_basic_release(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            return false;
        }
        return true;
    }

    public final void preload(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PrefetchSettings.INSTANCE.isEnable("");
    }

    private final BdpRequestBody buildRequestBody(PrefetchRule prefetchRule) {
        Object next;
        String str;
        byte[] bArrConvertToBytes;
        BdpRequestHelper bdpRequestHelper = BdpRequestHelper.INSTANCE;
        String method = prefetchRule.getMethod();
        if (method == null) {
            method = "GET";
        }
        if (!bdpRequestHelper.permitsRequestBody(method)) {
            return null;
        }
        Iterator<T> it = prefetchRule.getHeaders().entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals((String) ((Map.Entry) next).getKey(), "content-type", true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            str = (String) entry.getValue();
        } else {
            str = null;
        }
        if (prefetchRule.getData() != null) {
            BdpRequestHelper bdpRequestHelper2 = BdpRequestHelper.INSTANCE;
            String data = prefetchRule.getData();
            Intrinsics.checkNotNull(data);
            bArrConvertToBytes = bdpRequestHelper2.convertToBytes(data);
        } else {
            bArrConvertToBytes = new byte[0];
        }
        return new ByteArrayRequestBody(str, bArrConvertToBytes, null);
    }

    private final void updatePrefetchData(BdpAppContext bdpAppContext) {
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        if (TextUtils.isEmpty(appId)) {
            return;
        }
        synchronized (bdpAppContext.getUniqueId()) {
            File[] fileArrListAllPrefetchFilesByAppId = PrefetchFileUtil.INSTANCE.listAllPrefetchFilesByAppId(appId);
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListAllPrefetchFilesByAppId) {
                if (System.currentTimeMillis() - file.lastModified() <= PrefetchSettings.INSTANCE.getExpiredTime()) {
                    arrayList.add(file);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                PrefetchRuleList fromFile = PrefetchRuleList.Companion.readFromFile((File) it.next());
                if (fromFile != null) {
                    PrefetchCache.runtime.addPrefetchRuleList(fromFile, true);
                }
            }
            for (File file2 : fileArrListAllPrefetchFilesByAppId) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
    }

    private final boolean addHostDomainCookie(BdpRequestType bdpRequestType, String str) {
        if (bdpRequestType == BdpRequestType.HOST && NetBus.isWhiteUrl(str)) {
            return true;
        }
        return false;
    }

    private final boolean appendHostCommonParams(boolean z, PrefetchRule prefetchRule) {
        if (!PrefetchSettings.INSTANCE.isEnableHostCommonParam() || !z || !prefetchRule.useTTNetWithHostParams()) {
            return false;
        }
        return true;
    }

    public final void doPrefetchOnLaunch$miniapp_basic_release(BdpAppContext appContext, SchemaInfo schemaInfo, PrefetchRuleList prefetchRuleList) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(prefetchRuleList, "prefetchRuleList");
        String appId = appContext.getAppInfo().getAppId();
        if (appId == null) {
            return;
        }
        PrefetchService prefetchService = (PrefetchService) appContext.getService(PrefetchService.class);
        boolean zIsEnable = PrefetchSettings.INSTANCE.isEnable(appId);
        if (!prefetchService.isPrefetched() && zIsEnable) {
            synchronized (appContext.getUniqueId()) {
                if (prefetchService.isPrefetched()) {
                    return;
                }
                prefetchService.setPrefetched(true);
                INSTANCE.updatePrefetchData(appContext);
                PrefetchCache prefetchCache = PrefetchCache.runtime;
                prefetchCache.clearIfNeed();
                ArrayList arrayList = new ArrayList(prefetchRuleList.getPrefetchRules());
                prefetchRuleList.getPrefetchRules().clear();
                prefetchRuleList.beginRequest();
                prefetchCache.addPrefetchRuleList(prefetchRuleList, true);
                String version = appContext.getAppInfo().getVersion();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    PrefetchRule prefetchRule = (PrefetchRule) it.next();
                    boolean appendDomainCookie = prefetchRuleList.getAppendDomainCookie();
                    PreTTRequestManager preTTRequestManager = INSTANCE;
                    PrefetchCache prefetchCache2 = PrefetchCache.runtime;
                    Intrinsics.checkNotNullExpressionValue(prefetchRule, "prefetchRule");
                    BdpNetRequest bdpNetRequestBuildRequest = preTTRequestManager.buildRequest(appContext, prefetchCache2, appendDomainCookie, prefetchRule, schemaInfo, version);
                    if (bdpNetRequestBuildRequest != null) {
                        prefetchRuleList.getPrefetchRules().add(prefetchRule);
                        BdpPool.executeQuickly(new PrefetchTask(appContext, bdpNetRequestBuildRequest, schemaInfo.getAppId(), appendDomainCookie, prefetchRule));
                    }
                }
                prefetchRuleList.endRequest();
                return;
            }
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PreTTRequestManager", "Already prefetched in current process ", Boolean.valueOf(prefetchService.isPrefetched()), " / prefetch enable ", Boolean.valueOf(zIsEnable));
        }
    }

    public final void prefetchOnLaunch(BdpAppContext appContext, AppConfig appConfig, String startPagePath) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        Intrinsics.checkNotNullParameter(startPagePath, "startPagePath");
        JSONObject jSONObject = (JSONObject) appConfig.LJJIIZI.getValue();
        JSONObject prefetchRules = appConfig.getPrefetchRules();
        if (isNullOrEmpty$miniapp_basic_release(jSONObject) && isNullOrEmpty$miniapp_basic_release(prefetchRules)) {
            return;
        }
        String appId = appContext.getAppInfo().getAppId();
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        if (appId != null && schemeInfo != null) {
            if (((PrefetchService) appContext.getService(PrefetchService.class)).isPrefetched()) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PreTTRequestManager", "#prefetchOnLaunch", "[return]", "已做过预取");
                    return;
                }
                return;
            } else {
                if (!PrefetchSettings.INSTANCE.isEnable(appId)) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("配置不支持该appId: ");
                        sb.append(appId);
                        BdpLogger.d("PreTTRequestManager", "#prefetchOnLaunch", "[return]", StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                BdpPool.executeQuickly(new ALambdaS17S1500000_11(appContext, schemeInfo, startPagePath, appConfig, jSONObject, prefetchRules, 1));
                return;
            }
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PreTTRequestManager", "#prefetchOnLaunch", "[return]", "appId或schemaInfo为空");
        }
    }

    public final PrefetchResult queryPrefetchResult(BdpAppContext appContext, HttpRequestTask requestTask, BdpNetRequest bdpRequest) {
        String str;
        String str2;
        PrefetchRule next;
        boolean z;
        String localizedMessage;
        byte[] bArrBytes;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
        Intrinsics.checkNotNullParameter(bdpRequest, "bdpRequest");
        String appId = appContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        BdpNetResponse bdpNetResponseWaitResponseIfNecessary = null;
        boolean z2 = false;
        if (!TextUtils.isEmpty(appId) && PrefetchSettings.INSTANCE.isEnable(appId)) {
            C0IXY startPageVerifyResult = ((LaunchScheduler) appContext.getService(LaunchScheduler.class)).getStartPageVerifyResult();
            if (startPageVerifyResult != null && (str = startPageVerifyResult.LIZ) != null && str.length() != 0) {
                updatePrefetchData(appContext);
                List<PrefetchRuleList> prefetchRuleLists = PrefetchCache.runtime.getPrefetchRuleLists(appId);
                if (prefetchRuleLists == null) {
                    PrefetchDetail prefetchDetail = PrefetchDetail.NO_PREFETCH_CACHE;
                    prefetchDetail.setMismatchReason("this miniapp has not cache");
                    return new PrefetchResult(prefetchDetail, false, false, null);
                }
                RequestTask.Builder builder = new RequestTask.Builder(requestTask.url, requestTask.method);
                builder.headers(bdpRequest.getHeaders().toMap(false, false));
                RequestData requestData = requestTask.requestData;
                if (requestData != null) {
                    str2 = requestData.stringData;
                } else {
                    str2 = null;
                }
                builder.data(str2);
                builder.responseType(requestTask.responseType);
                RequestTask.ExtraParam.Builder builderCreate = RequestTask.ExtraParam.Builder.create();
                builderCreate.usePrefetchCache(requestTask.getExtraParam().usePrefetchCache);
                builderCreate.appendHostCookie(requestTask.getExtraParam().appendHostCookie);
                builderCreate.appendHostCommonParams(requestTask.getExtraParam().useTTNetWithHostParams);
                builder.extraParam(builderCreate.build());
                RequestTask requestTaskBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(requestTaskBuild, "Builder(requestTask.url,…d())\n            .build()");
                PrefetchDetail prefetchDetailMaxOf = PrefetchDetail.NO_PREFETCH_CACHE;
                synchronized (prefetchRuleLists) {
                    Iterator<PrefetchRuleList> it = prefetchRuleLists.iterator();
                    loop0: while (true) {
                        if (it.hasNext()) {
                            PrefetchRuleList next2 = it.next();
                            boolean zIsExpired = next2.isExpired();
                            List<PrefetchRule> prefetchRules = next2.getPrefetchRules();
                            synchronized (prefetchRules) {
                                if (!str.equals(next2.getPagePath())) {
                                    prefetchDetailMaxOf = PrefetchDetail.NO_PREFETCH_CACHE;
                                    prefetchDetailMaxOf.setMismatchReason("start page path mismatch");
                                    prefetchDetailMaxOf.setActualValue(str);
                                    prefetchDetailMaxOf.setConfigurationValue(next2.getPagePath());
                                } else {
                                    Iterator<PrefetchRule> it2 = prefetchRules.iterator();
                                    while (it2.hasNext()) {
                                        next = it2.next();
                                        if (Intrinsics.areEqual(next.getHost(), requestTaskBuild.getHost()) && Intrinsics.areEqual(next.getPath(), requestTaskBuild.getPath())) {
                                            PrefetchResponse respWarp = next.getRespWarp();
                                            if (respWarp == null) {
                                                prefetchDetailMaxOf = PrefetchDetail.NO_PREFETCH;
                                                prefetchDetailMaxOf.setMismatchReason("response is null");
                                            } else if (zIsExpired) {
                                                if (respWarp.isConsumed()) {
                                                    prefetchDetailMaxOf = PrefetchDetail.maxOf(PrefetchMatcher.INSTANCE.isMatched(next, requestTaskBuild), prefetchDetailMaxOf);
                                                } else {
                                                    prefetchDetailMaxOf = PrefetchDetail.NO_PREFETCH;
                                                    prefetchDetailMaxOf.setMismatchReason("response is expired");
                                                }
                                                Intrinsics.checkNotNullExpressionValue(prefetchDetailMaxOf, "{\n                      …                        }");
                                            } else {
                                                prefetchDetailMaxOf = PrefetchDetail.maxOf(PrefetchMatcher.INSTANCE.isMatched(next, requestTaskBuild), prefetchDetailMaxOf);
                                                Intrinsics.checkNotNullExpressionValue(prefetchDetailMaxOf, "{\n                      …                        }");
                                            }
                                            if (prefetchDetailMaxOf.isSuccess()) {
                                            }
                                        }
                                    }
                                }
                            }
                            break loop0;
                        }
                        next = null;
                        break;
                    }
                }
                if (next != null) {
                    PrefetchResponse respWarp2 = next.getRespWarp();
                    if (respWarp2 == null) {
                        prefetchDetailMaxOf = PrefetchDetail.PREFETCH_NO_REQUEST;
                        z = false;
                    } else {
                        BdpNetResponse resp = respWarp2.getResp();
                        if (resp.getCode() == -100) {
                            bdpNetResponseWaitResponseIfNecessary = respWarp2.waitResponseIfNecessary();
                            if (bdpNetResponseWaitResponseIfNecessary != null && bdpNetResponseWaitResponseIfNecessary.isSuccessful()) {
                                next.getConsumedCount().getAndIncrement();
                                respWarp2.onConsumed();
                                prefetchDetailMaxOf = PrefetchDetail.WAIT_RESPONSE_SUCCESS;
                                z = true;
                            } else {
                                prefetchDetailMaxOf = PrefetchDetail.WAIT_RESPONSE_FAIL;
                                z = false;
                            }
                        } else if (resp.isSuccessful() && (bArrBytes = resp.bytes()) != null && bArrBytes.length != 0) {
                            prefetchDetailMaxOf = PrefetchDetail.SUCCESS;
                            next.getConsumedCount().getAndIncrement();
                            respWarp2.onConsumed();
                            bdpNetResponseWaitResponseIfNecessary = resp;
                            z = true;
                        } else {
                            prefetchDetailMaxOf = PrefetchDetail.PREFETCH_FAIL;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("prefetch net error: ");
                            Throwable throwable = resp.getThrowable();
                            if (throwable != null) {
                                localizedMessage = throwable.getLocalizedMessage();
                            } else {
                                localizedMessage = null;
                            }
                            sb.append(localizedMessage);
                            prefetchDetailMaxOf.setMismatchReason(StringBuilderCache.release(sb));
                            z = false;
                        }
                        int consumedCount = respWarp2.getConsumedCount();
                        if (z && consumedCount == 1) {
                            z2 = true;
                        }
                    }
                } else {
                    z = false;
                }
                return new PrefetchResult(prefetchDetailMaxOf, z, z2, bdpNetResponseWaitResponseIfNecessary);
            }
            PrefetchDetail prefetchDetail2 = PrefetchDetail.DEFAULT;
            prefetchDetail2.setMismatchReason("start page path is empty");
            return new PrefetchResult(prefetchDetail2, false, false, null);
        }
        PrefetchDetail prefetchDetail3 = PrefetchDetail.DEFAULT;
        prefetchDetail3.setMismatchReason("this miniapp not enable prefetch");
        prefetchDetail3.setActualValue(appId);
        return new PrefetchResult(prefetchDetail3, false, false, null);
    }

    public final BdpNetResponse executeRequest(Context context, String str, boolean z, BdpNetRequest bdpNetRequest) {
        BdpNetResponse bdpNetResponseExecute = BdpNetworkManager.Companion.with(context).newCall(bdpNetRequest).execute();
        updateCookie(context, str, bdpNetRequest, z, bdpNetResponseExecute);
        String str2 = NetInfoCollector.LIZ;
        NetInfoCollector.NetType netType = NetInfoCollector.NetType.API;
        String url = bdpNetRequest.getUrl();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request");
        sb.append(bdpNetResponseExecute.contentLength());
        NetInfoCollector.LIZ(netType, url, StringBuilderCache.release(sb));
        return bdpNetResponseExecute;
    }

    public final void prefetchOnPreloadPkg(Context context, SchemaInfo schemaInfo, PrefetchRuleList prefetchRuleList, String str) throws IOException {
        String message;
        String canonicalPath = prefetchRuleList.getFile().getCanonicalPath();
        HashSet<String> hashSet = isPrefetchingOnPreload;
        synchronized (hashSet) {
            if (hashSet.contains(canonicalPath)) {
                return;
            }
            hashSet.add(canonicalPath);
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start preloadPrefetch, size: ");
                sb.append(prefetchRuleList.getPrefetchRules().size());
                BdpLogger.d("PreTTRequestManager", StringBuilderCache.release(sb));
            }
            PrefetchCache.disk.clearIfNeed();
            SchemaInfo schemaInfo2 = schemaInfo;
            String appId = schemaInfo2.getAppId();
            prefetchRuleList.beginRequest();
            synchronized (prefetchRuleList.getPrefetchRules()) {
                for (PrefetchRule prefetchRule : prefetchRuleList.getPrefetchRules()) {
                    PreTTRequestManager preTTRequestManager = INSTANCE;
                    BdpNetRequest bdpNetRequestBuildRequest = preTTRequestManager.buildRequest(null, PrefetchCache.disk, prefetchRuleList.getAppendDomainCookie(), prefetchRule, schemaInfo2, str);
                    if (bdpNetRequestBuildRequest != null) {
                        BdpNetResponse bdpNetResponseExecuteRequest = preTTRequestManager.executeRequest(context, appId, prefetchRuleList.getAppendDomainCookie(), bdpNetRequestBuildRequest);
                        prefetchRule.setRespWarp(new PrefetchResponse(bdpNetResponseExecuteRequest));
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("download a prefetch entity success, page is:");
                            sb2.append(prefetchRuleList.getPagePath());
                            sb2.append(", appId=");
                            sb2.append(appId);
                            BdpLogger.d(StringBuilderCache.release(sb2), new Object[0]);
                        }
                        if (bdpNetResponseExecuteRequest.getThrowable() != null) {
                            message = Log.getStackTraceString(bdpNetResponseExecuteRequest.getThrowable());
                        } else {
                            message = bdpNetResponseExecuteRequest.getMessage();
                            if (message == null) {
                                message = "";
                            }
                        }
                        Intrinsics.checkNotNullExpressionValue(message, "if (bdpResponse.throwabl…Empty()\n                }");
                        schemaInfo2 = schemaInfo2;
                        preTTRequestManager.reportPrefetchEvent(context, "preload", schemaInfo2, bdpNetResponseExecuteRequest.getCode(), message);
                    }
                }
            }
            prefetchRuleList.endRequest();
            prefetchRuleList.clearNullResponse();
            if (AppContextManager.getAppContextByAppId(appId) != null) {
                PrefetchCache.runtime.addPrefetchRuleList(prefetchRuleList, true);
                PrefetchCache.disk.addPrefetchRuleList(prefetchRuleList, false);
            } else {
                PrefetchCache.disk.addPrefetchRuleList(prefetchRuleList, true);
            }
            HashSet<String> hashSet2 = isPrefetchingOnPreload;
            synchronized (hashSet2) {
                hashSet2.remove(canonicalPath);
            }
        }
    }

    public final void reportPrefetchEvent(Context context, final String str, SchemaInfo schemaInfo, final int i, final String str2) {
        if (!PreloadInfoRecorder.INSTANCE.enableRecord(context)) {
            return;
        }
        Event.Builder builder = Event.builder("mp_prefetch_request", null, schemaInfo, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager.reportPrefetchEvent.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("prefetch_type", str);
                kv("prefetch_status_code", Integer.valueOf(i));
                kv("prefetch_error", str2);
            }
        });
        builder.flush();
    }

    private final void updateCookie(Context context, String str, BdpNetRequest bdpNetRequest, boolean z, BdpNetResponse bdpNetResponse) {
        String url = bdpNetRequest.getUrl();
        if (addHostDomainCookie(bdpNetRequest.getRequestLibType(), url)) {
            HostProcessBridge.updateDomainCookie(url, bdpNetResponse.getHeaders().getSetCookies());
        }
        if (z) {
            MiniAppCookieJar.Companion.getClass();
            MiniAppCookieJar.Companion.LIZ(context, str).LIZLLL(null, url, bdpNetResponse.getHeaders().getSetCookies());
        }
    }

    public final void prefetchOnPreloadPkg(final Context context, final SchemaInfo schemaInfo, final PkgReader pkgLoader, final int i, final String version) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(pkgLoader, "pkgLoader");
        Intrinsics.checkNotNullParameter(version, "version");
        if (!PrefetchSettings.INSTANCE.isEnable(schemaInfo.getAppId()) || !ProcessUtils.isMainProcess(context)) {
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.join(new ALambdaS948S0100000_11(pkgLoader, 591)).map(new Function2<Flow, Exception, Unit>() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager.prefetchOnPreloadPkg.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Exception exc) throws Exception {
                byte[] fileData;
                boolean zOptBoolean;
                Flow map2 = flow;
                Exception exc2 = exc;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                if (exc2 == null) {
                    if (PrefetchSettings.INSTANCE.isWhiteSchema(schemaInfo) && (fileData = pkgLoader.getFileData("app-config.json")) != null) {
                        JSONObject jSONObject = new JSONObject(new String(fileData, Charsets.UTF_8));
                        String entryPath = jSONObject.optString("entryPagePath");
                        if (!TextUtils.isEmpty(entryPath)) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cookie");
                            if (jSONObjectOptJSONObject != null) {
                                zOptBoolean = jSONObjectOptJSONObject.optBoolean("enableStore");
                            } else {
                                zOptBoolean = false;
                            }
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("prefetches");
                            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("prefetchRules");
                            PreTTRequestManager preTTRequestManager = PreTTRequestManager.INSTANCE;
                            if (!preTTRequestManager.isNullOrEmpty$miniapp_basic_release(jSONObjectOptJSONObject2) || !preTTRequestManager.isNullOrEmpty$miniapp_basic_release(jSONObjectOptJSONObject3)) {
                                PrefetchRuleList.Companion companion = PrefetchRuleList.Companion;
                                SchemaInfo schemaInfo2 = schemaInfo;
                                Intrinsics.checkNotNullExpressionValue(entryPath, "entryPath");
                                boolean z = true;
                                if (i != 1) {
                                    z = false;
                                }
                                final Context context2 = context;
                                final SchemaInfo schemaInfo3 = schemaInfo;
                                final String str = version;
                                companion.create(null, schemaInfo2, entryPath, zOptBoolean, jSONObjectOptJSONObject2, jSONObjectOptJSONObject3, z, new ValueCallback() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager.prefetchOnPreloadPkg.2.2
                                    @Override // android.webkit.ValueCallback
                                    public final void onReceiveValue(PrefetchRuleList prefetchRuleList) throws IOException {
                                        if (prefetchRuleList == null) {
                                            return;
                                        }
                                        PreTTRequestManager.INSTANCE.prefetchOnPreloadPkg(context2, schemaInfo3, prefetchRuleList, str);
                                    }
                                });
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw exc2;
            }
        });
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(208);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager$prefetchOnPreloadPkg$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    private final BdpNetRequest buildRequest(BdpAppContext bdpAppContext, PrefetchCache prefetchCache, boolean z, PrefetchRule prefetchRule, SchemaInfo schemaInfo, String str) {
        Application context;
        boolean z2;
        IAppInfo appInfo;
        if (!prefetchRule.getCanPrefetch()) {
            return null;
        }
        String url = prefetchRule.getUrl();
        String method = prefetchRule.getMethod();
        Intrinsics.checkNotNull(method);
        RequestTask.Builder builder = new RequestTask.Builder(url, method);
        builder.headers(prefetchRule.getHeaders());
        builder.data(prefetchRule.getData());
        builder.responseType(prefetchRule.getResponseType());
        RequestTask.ExtraParam.Builder builderCreate = RequestTask.ExtraParam.Builder.create();
        builderCreate.usePrefetchCache(true);
        builderCreate.appendHostCookie(prefetchRule.appendHostCookie());
        builderCreate.appendHostCommonParams(prefetchRule.useTTNetWithHostParams());
        builder.extraParam(builderCreate.build());
        RequestTask requestTaskBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(requestTaskBuild, "Builder(prefetchRule.url…   )\n            .build()");
        List<PrefetchRuleList> prefetchRuleLists = prefetchCache.getPrefetchRuleLists(schemaInfo.getAppId());
        if (prefetchRuleLists != null) {
            synchronized (prefetchRuleLists) {
                for (PrefetchRuleList prefetchRuleList : prefetchRuleLists) {
                    synchronized (prefetchRuleList.getPrefetchRules()) {
                        Iterator<T> it = prefetchRuleList.getPrefetchRules().iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(prefetchRule.getKey(), ((PrefetchRule) it.next()).getKey()) && PrefetchMatcher.INSTANCE.isMatched(prefetchRule, requestTaskBuild).isSuccess()) {
                                return null;
                            }
                        }
                    }
                }
            }
        }
        if (bdpAppContext == null || (context = bdpAppContext.getApplicationContext()) == null) {
            context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        }
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && !appInfo.isInnerApp()) {
            z2 = true;
        } else {
            z2 = false;
        }
        BdpRequestType bdpRequestTypeLJI = CpRequestHelper.LJI(schemaInfo.getAppId(), prefetchRule.useTTNetWithHostParams(), false);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        BdpNetHeaders bdpNetHeadersBuildRequestHeader = buildRequestHeader(context, bdpAppContext, bdpRequestTypeLJI, prefetchRule, z, schemaInfo.getAppId(), str);
        BdpRequestBody bdpRequestBodyBuildRequestBody = buildRequestBody(prefetchRule);
        BdpNetRequest.Builder builder2 = new BdpNetRequest.Builder(bdpAppContext, prefetchRule.getUrl(), BdpFromSource.prefetch);
        builder2.appId(schemaInfo.getAppId());
        builder2.requestLibType(bdpRequestTypeLJI);
        builder2.setHeaders(bdpNetHeadersBuildRequestHeader);
        builder2.httpDns(true);
        CpRequestHelper.INSTANCE.getClass();
        builder2.enableHttp2(CpRequestHelper.LJIIIIZZ());
        builder2.addHostCommonParams(appendHostCommonParams(!z2, prefetchRule));
        String method2 = prefetchRule.getMethod();
        if (method2 == null) {
            method2 = "GET";
        }
        builder2.method(method2, bdpRequestBodyBuildRequestBody);
        return builder2.build();
    }

    private final BdpNetHeaders buildRequestHeader(Context context, BdpAppContext bdpAppContext, BdpRequestType bdpRequestType, PrefetchRule prefetchRule, boolean z, String str, String str2) {
        boolean z2;
        String value;
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        for (Map.Entry<String, String> entry : prefetchRule.getHeaders().entrySet()) {
            if (entry.getKey().length() != 0 && (value = entry.getValue()) != null && value.length() != 0) {
                String key = entry.getKey();
                String value2 = entry.getValue();
                Intrinsics.checkNotNull(value2);
                builder.addHeader(key, value2);
            }
        }
        List<String> header = builder.getHeader("Cookie");
        boolean zAddHostDomainCookie = addHostDomainCookie(bdpRequestType, prefetchRule.getUrl());
        if (prefetchRule.getHostCookie().length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        CpRequestHelper cpRequestHelper = CpRequestHelper.INSTANCE;
        String url = prefetchRule.getUrl();
        cpRequestHelper.getClass();
        String strLJIIIZ = CpRequestHelper.LJIIIZ(context, str, url, header, zAddHostDomainCookie, z, z2, null);
        if (strLJIIIZ != null && strLJIIIZ.length() > 0) {
            prefetchRule.getHeaders().put("Cookie", strLJIIIZ);
            builder.addHeader("Cookie", strLJIIIZ);
        }
        String strLJFF = CpRequestHelper.LJFF(str, str2);
        String strBuildRequestUserAgent = CpRequestHelper.buildRequestUserAgent(bdpAppContext);
        builder.replaceHeader("referer", strLJFF);
        builder.replaceHeader("User-Agent", strBuildRequestUserAgent);
        prefetchRule.getHeaders().put("referer", strLJFF);
        prefetchRule.getHeaders().put("User-Agent", strBuildRequestUserAgent);
        return builder.build();
    }
}
