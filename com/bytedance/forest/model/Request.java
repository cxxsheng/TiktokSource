package com.bytedance.forest.model;

import X.C1529550pnS;
import X.C1529630pna;
import X.InterfaceC1530750ppO;
import android.net.Uri;
import com.bytedance.forest.Forest;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class Request {
    public boolean allowIOOnMainThread;
    public final Lazy cacheKey$delegate;
    public final Set<String> cacheKeySensitiveQueries;
    public boolean cacheKeyUASensitive;
    public boolean cdnRegionRedirect;
    public boolean checkGeckoFileAvailable;
    public int customHttpMaxAge;
    public Map<String, Object> customParams;
    public boolean disableBuiltin;
    public boolean disableCdn;
    public boolean disableGeckoUpdate;
    public boolean disableOffline;
    public boolean enableCDNCache;
    public boolean enableMemoryCache;
    public boolean enableNegotiation;
    public boolean enableRequestReuse;
    public List<String> fallbackDomains;
    public List<FetcherType> fetcherSequence;
    public final Forest forest;
    public final GeckoModel geckoModel;
    public GeckoSource geckoSource;
    public String groupId;
    public boolean ignoreWaitReusedRequest;
    public final Map<String, String> injectedHttpHeaders;
    public boolean isASync;
    public boolean isPreload;
    public int loadRetryTimes;
    public boolean loadToMemory;
    public boolean needLocalFile;
    public InterfaceC1530750ppO netDepender;
    public boolean onlyLocal;
    public boolean onlyOnline;
    public final Uri originUri;
    public final String originUrl;
    public List<String> redirectRegions;
    public LinkedList<String> remainedFallbackDomains;
    public Scene scene;
    public String sessionId;
    public boolean streamingLoad;
    public boolean supportShuffle;
    public Uri uri;
    public String url;
    public boolean useConcurrentBuffer;
    public boolean useGeckoNewlyBuiltin;
    public boolean useInteraction;
    public boolean waitGeckoUpdate;
    public Object webResourceRequest;

    public final C1529630pna getCacheKey$forest_release() {
        return (C1529630pna) this.cacheKey$delegate.getValue();
    }

    public final boolean getAllowIOOnMainThread() {
        return this.allowIOOnMainThread;
    }

    public final Set<String> getCacheKeySensitiveQueries$forest_release() {
        return this.cacheKeySensitiveQueries;
    }

    public final boolean getCacheKeyUASensitive$forest_release() {
        return this.cacheKeyUASensitive;
    }

    public final boolean getCdnRegionRedirect() {
        return this.cdnRegionRedirect;
    }

    public final boolean getCheckGeckoFileAvailable() {
        return this.checkGeckoFileAvailable;
    }

    public final int getCustomHttpMaxAge() {
        return this.customHttpMaxAge;
    }

    public final Map<String, Object> getCustomParams() {
        return this.customParams;
    }

    public final boolean getDisableBuiltin() {
        return this.disableBuiltin;
    }

    public final boolean getDisableCdn() {
        return this.disableCdn;
    }

    public final boolean getDisableGeckoUpdate() {
        return this.disableGeckoUpdate;
    }

    public final boolean getDisableOffline() {
        return this.disableOffline;
    }

    public final boolean getEnableCDNCache() {
        return this.enableCDNCache;
    }

    public final boolean getEnableMemoryCache() {
        return this.enableMemoryCache;
    }

    public final boolean getEnableNegotiation() {
        return this.enableNegotiation;
    }

    public final boolean getEnableRequestReuse() {
        return this.enableRequestReuse;
    }

    public final List<String> getFallbackDomains() {
        return this.fallbackDomains;
    }

    public final List<FetcherType> getFetcherSequence() {
        return this.fetcherSequence;
    }

    public final Forest getForest() {
        return this.forest;
    }

    public final GeckoModel getGeckoModel() {
        return this.geckoModel;
    }

    public final GeckoSource getGeckoSource() {
        return this.geckoSource;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final boolean getIgnoreWaitReusedRequest() {
        return this.ignoreWaitReusedRequest;
    }

    public final Map<String, String> getInjectedHttpHeaders() {
        return this.injectedHttpHeaders;
    }

    public final int getLoadRetryTimes() {
        return this.loadRetryTimes;
    }

    public final boolean getLoadToMemory() {
        return this.loadToMemory;
    }

    public final boolean getNeedLocalFile() {
        return this.needLocalFile;
    }

    public final boolean getOnlyLocal() {
        return this.onlyLocal;
    }

    public final boolean getOnlyOnline() {
        return this.onlyOnline;
    }

    public final Uri getOriginUri() {
        return this.originUri;
    }

    public final String getOriginUrl() {
        return this.originUrl;
    }

    public final List<String> getRedirectRegions() {
        return this.redirectRegions;
    }

    public final LinkedList<String> getRemainedFallbackDomains$forest_release() {
        return this.remainedFallbackDomains;
    }

    public final Scene getScene() {
        return this.scene;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final boolean getStreamingLoad() {
        return this.streamingLoad;
    }

    public final boolean getSupportShuffle() {
        return this.supportShuffle;
    }

    public final Uri getUri$forest_release() {
        return this.uri;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getUseConcurrentBuffer() {
        return this.useConcurrentBuffer;
    }

    public final boolean getUseGeckoNewlyBuiltin() {
        return this.useGeckoNewlyBuiltin;
    }

    public final boolean getUseInteraction() {
        return this.useInteraction;
    }

    public final boolean getWaitGeckoUpdate() {
        return this.waitGeckoUpdate;
    }

    public final Object getWebResourceRequest() {
        return this.webResourceRequest;
    }

    public final boolean isASync() {
        return this.isASync;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public final String getInjectedUserAgent() {
        Object obj = this.customParams.get("x-forest-injected-ua");
        if (!(obj instanceof String)) {
            obj = null;
        }
        return (String) obj;
    }

    public final InterfaceC1530750ppO getNetDepender$forest_release() {
        InterfaceC1530750ppO interfaceC1530750ppO = this.netDepender;
        if (interfaceC1530750ppO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("netDepender");
        }
        return interfaceC1530750ppO;
    }

    public final String getPreloadFrom() {
        Object obj = this.customParams.get("x-forest-preload-from");
        if (!(obj instanceof String)) {
            obj = null;
        }
        return (String) obj;
    }

    public final boolean isWebRequest() {
        Scene scene;
        if (this.webResourceRequest == null && (scene = this.scene) != Scene.WEB_CHILD_RESOURCE && scene != Scene.WEB_MAIN_DOCUMENT) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("(geckoModel=");
        sb.append(this.geckoModel);
        sb.append(',');
        sb.append(" waitGeckoUpdate=");
        sb.append(this.waitGeckoUpdate);
        sb.append(", disableGeckoUpdate=");
        sb.append(this.disableGeckoUpdate);
        sb.append(", ");
        sb.append(" onlyLocal=");
        sb.append(this.onlyLocal);
        sb.append(", disableCdn=");
        sb.append(this.disableCdn);
        sb.append(", disableBuiltin=");
        sb.append(this.disableBuiltin);
        sb.append(", disableOffline=");
        sb.append(this.disableOffline);
        sb.append(',');
        sb.append(" loadToMemory=");
        sb.append(this.loadToMemory);
        sb.append(", ioConcurrency=");
        sb.append(this.useConcurrentBuffer);
        sb.append(", allowIOOnMainThread=");
        sb.append(this.allowIOOnMainThread);
        sb.append(", checkGeckoFileAvailable=");
        sb.append(this.checkGeckoFileAvailable);
        sb.append(',');
        sb.append(" loadRetryTimes=");
        sb.append(this.loadRetryTimes);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", isASync=");
        sb.append(this.isASync);
        sb.append(", groupId='");
        sb.append(this.groupId);
        sb.append("',");
        sb.append(" enableNegotiation=");
        sb.append(this.enableNegotiation);
        sb.append(", enableMemoryCache=");
        sb.append(this.enableMemoryCache);
        sb.append(", enableCDNCache=");
        sb.append(this.enableCDNCache);
        sb.append(',');
        sb.append(" fetcherSequence=");
        sb.append(this.fetcherSequence);
        sb.append(", isPreload=");
        sb.append(this.isPreload);
        sb.append(", enableRequestReuse=");
        sb.append(this.enableRequestReuse);
        sb.append(", ignoreWaitReusedRequest=");
        sb.append(this.ignoreWaitReusedRequest);
        sb.append(",sessionId=");
        sb.append(this.sessionId);
        sb.append(',');
        sb.append(" geckoSource=");
        sb.append(this.geckoSource);
        sb.append(", useInteraction=");
        sb.append(this.useInteraction);
        sb.append(", onlyOnline=");
        sb.append(this.onlyOnline);
        sb.append(", customHttpMaxAge=");
        sb.append(this.customHttpMaxAge);
        sb.append(", useGeckoNewlyBuiltin=");
        sb.append(this.useGeckoNewlyBuiltin);
        sb.append(", requestHeaders=");
        sb.append(this.injectedHttpHeaders);
        sb.append(',');
        sb.append(" cacheKeyUASensitive=");
        sb.append(this.cacheKeyUASensitive);
        sb.append(", cacheKeySensitiveQueries=");
        sb.append(this.cacheKeySensitiveQueries);
        sb.append(" originUrl='");
        sb.append(this.originUrl);
        sb.append("', customParams=");
        sb.append(this.customParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setASync(boolean z) {
        this.isASync = z;
    }

    public final void setAllowIOOnMainThread(boolean z) {
        this.allowIOOnMainThread = z;
    }

    public final void setCacheKeyUASensitive$forest_release(boolean z) {
        this.cacheKeyUASensitive = z;
    }

    public final void setCdnRegionRedirect(boolean z) {
        this.cdnRegionRedirect = z;
    }

    public final void setCheckGeckoFileAvailable(boolean z) {
        this.checkGeckoFileAvailable = z;
    }

    public final void setCustomHttpMaxAge(int i) {
        this.customHttpMaxAge = i;
    }

    public final void setCustomParams(Map<String, Object> map) {
        this.customParams = map;
    }

    public final void setDisableBuiltin(boolean z) {
        this.disableBuiltin = z;
    }

    public final void setDisableCdn(boolean z) {
        this.disableCdn = z;
    }

    public final void setDisableGeckoUpdate(boolean z) {
        this.disableGeckoUpdate = z;
    }

    public final void setDisableOffline(boolean z) {
        this.disableOffline = z;
    }

    public final void setEnableCDNCache(boolean z) {
        this.enableCDNCache = z;
    }

    public final void setEnableMemoryCache(boolean z) {
        this.enableMemoryCache = z;
    }

    public final void setEnableNegotiation(boolean z) {
        this.enableNegotiation = z;
    }

    public final void setEnableRequestReuse(boolean z) {
        this.enableRequestReuse = z;
    }

    public final void setFallbackDomains(List<String> list) {
        this.fallbackDomains = list;
    }

    public final void setFetcherSequence(List<FetcherType> list) {
        this.fetcherSequence = list;
    }

    public final void setGeckoSource(GeckoSource geckoSource) {
        this.geckoSource = geckoSource;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setIgnoreWaitReusedRequest(boolean z) {
        this.ignoreWaitReusedRequest = z;
    }

    public final void setLoadRetryTimes(int i) {
        this.loadRetryTimes = i;
    }

    public final void setLoadToMemory(boolean z) {
        this.loadToMemory = z;
    }

    public final void setNeedLocalFile(boolean z) {
        this.needLocalFile = z;
    }

    public final void setNetDepender$forest_release(InterfaceC1530750ppO interfaceC1530750ppO) {
        this.netDepender = interfaceC1530750ppO;
    }

    public final void setOnlyLocal(boolean z) {
        this.onlyLocal = z;
    }

    public final void setOnlyOnline(boolean z) {
        this.onlyOnline = z;
    }

    public final void setPreload(boolean z) {
        this.isPreload = z;
    }

    public final void setRedirectRegions(List<String> list) {
        this.redirectRegions = list;
    }

    public final void setRemainedFallbackDomains$forest_release(LinkedList<String> linkedList) {
        this.remainedFallbackDomains = linkedList;
    }

    public final void setScene(Scene scene) {
        this.scene = scene;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setStreamingLoad(boolean z) {
        this.streamingLoad = z;
    }

    public final void setSupportShuffle(boolean z) {
        this.supportShuffle = z;
    }

    public final void setUri$forest_release(Uri uri) {
        this.uri = uri;
    }

    public final void setUseConcurrentBuffer(boolean z) {
        this.useConcurrentBuffer = z;
    }

    public final void setUseGeckoNewlyBuiltin(boolean z) {
        this.useGeckoNewlyBuiltin = z;
    }

    public final void setUseInteraction(boolean z) {
        this.useInteraction = z;
    }

    public final void setWaitGeckoUpdate(boolean z) {
        this.waitGeckoUpdate = z;
    }

    public final void setWebResourceRequest(Object obj) {
        this.webResourceRequest = obj;
    }

    public final void setInjectedUserAgent(String str) {
        if (str == null) {
            str = "";
        }
        this.customParams.put("x-forest-injected-ua", str);
    }

    public final void setPreloadFrom(String str) {
        if (str == null) {
            str = "";
        }
        this.customParams.put("x-forest-preload-from", str);
    }

    public final void setUrl(String str) {
        if (Intrinsics.areEqual(this.url, str)) {
            return;
        }
        this.url = str;
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(value)");
        this.uri = uri;
    }

    public Request(Request request) {
        this(request.originUrl, request.forest, request.customParams, request.geckoModel, request.waitGeckoUpdate, request.onlyLocal, request.disableCdn, request.disableBuiltin, request.disableOffline, request.disableGeckoUpdate, request.loadToMemory, request.useConcurrentBuffer, request.allowIOOnMainThread, request.checkGeckoFileAvailable, request.loadRetryTimes, request.scene, request.isASync, request.groupId, request.enableNegotiation, request.enableMemoryCache, request.enableCDNCache, request.fetcherSequence, request.isPreload, request.enableRequestReuse, request.ignoreWaitReusedRequest, request.sessionId, request.webResourceRequest, request.needLocalFile, request.streamingLoad, request.customHttpMaxAge, request.useGeckoNewlyBuiltin, request.injectedHttpHeaders, request.cacheKeySensitiveQueries, request.cacheKeyUASensitive, request.cdnRegionRedirect, request.redirectRegions);
        this.geckoSource = request.geckoSource;
        this.useInteraction = request.useInteraction;
        this.onlyOnline = request.onlyOnline;
        InterfaceC1530750ppO interfaceC1530750ppO = request.netDepender;
        if (interfaceC1530750ppO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("netDepender");
        }
        this.netDepender = interfaceC1530750ppO;
        this.fallbackDomains = request.fallbackDomains;
        this.supportShuffle = request.supportShuffle;
        this.remainedFallbackDomains.addAll(request.remainedFallbackDomains);
    }

    public Request(String str, Forest forest, Map<String, Object> map, GeckoModel geckoModel, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i, Scene scene, boolean z11, String str2, boolean z12, boolean z13, boolean z14, List<FetcherType> list, boolean z15, boolean z16, boolean z17, String str3, Object obj, boolean z18, boolean z19, int i2, boolean z20, Map<String, String> map2, Set<String> set, boolean z21, boolean z22, List<String> list2) {
        this.originUrl = str;
        this.forest = forest;
        this.customParams = map;
        this.geckoModel = geckoModel;
        this.waitGeckoUpdate = z;
        this.onlyLocal = z2;
        this.disableCdn = z3;
        this.disableBuiltin = z4;
        this.disableOffline = z5;
        this.disableGeckoUpdate = z6;
        this.loadToMemory = z7;
        this.useConcurrentBuffer = z8;
        this.allowIOOnMainThread = z9;
        this.checkGeckoFileAvailable = z10;
        this.loadRetryTimes = i;
        this.scene = scene;
        this.isASync = z11;
        this.groupId = str2;
        this.enableNegotiation = z12;
        this.enableMemoryCache = z13;
        this.enableCDNCache = z14;
        this.fetcherSequence = list;
        this.isPreload = z15;
        this.enableRequestReuse = z16;
        this.ignoreWaitReusedRequest = z17;
        this.sessionId = str3;
        this.webResourceRequest = obj;
        this.needLocalFile = z18;
        this.streamingLoad = z19;
        this.customHttpMaxAge = i2;
        this.useGeckoNewlyBuiltin = z20;
        this.injectedHttpHeaders = map2;
        this.cacheKeySensitiveQueries = set;
        this.cacheKeyUASensitive = z21;
        this.cdnRegionRedirect = z22;
        this.redirectRegions = list2;
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(originUrl)");
        this.originUri = uri;
        this.geckoSource = GeckoSource.CLIENT_CONFIG;
        this.fallbackDomains = CollectionsKt__CollectionsKt.emptyList();
        this.remainedFallbackDomains = new LinkedList<>();
        this.url = str;
        this.uri = uri;
        this.cacheKey$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 109));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Request(String str, Forest forest, Map map, GeckoModel geckoModel, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i, Scene scene, boolean z11, String str2, boolean z12, boolean z13, boolean z14, List list, boolean z15, boolean z16, boolean z17, String str3, Object obj, boolean z18, boolean z19, int i2, boolean z20, Map map2, Set set, boolean z21, boolean z22, List list2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z23 = z22;
        boolean z24 = z21;
        Set set2 = set;
        boolean z25 = z20;
        int i5 = i2;
        boolean z26 = z19;
        Map map3 = map2;
        boolean z27 = z18;
        Object obj2 = obj;
        String str4 = str3;
        boolean z28 = z17;
        boolean z29 = z16;
        boolean z30 = z15;
        List list3 = list;
        boolean z31 = z13;
        boolean z32 = z14;
        boolean z33 = z11;
        Scene scene2 = scene;
        int i6 = i;
        boolean z34 = z10;
        boolean z35 = z9;
        boolean z36 = z8;
        boolean z37 = z7;
        boolean z38 = z6;
        boolean z39 = z4;
        boolean z40 = z2;
        boolean z41 = z;
        boolean z42 = z3;
        boolean z43 = z5;
        boolean z44 = z12;
        GeckoModel geckoModel2 = (i3 & 8) != 0 ? new GeckoModel("", "", "") : geckoModel;
        z41 = (i3 & 16) != 0 ? false : z41;
        z40 = (i3 & 32) != 0 ? false : z40;
        z42 = (i3 & 64) != 0 ? false : z42;
        z39 = (i3 & 128) != 0 ? false : z39;
        z43 = (i3 & 256) != 0 ? false : z43;
        z38 = (i3 & 512) != 0 ? false : z38;
        z37 = (i3 & 1024) != 0 ? false : z37;
        z36 = (i3 & 2048) != 0 ? false : z36;
        z35 = (i3 & 4096) != 0 ? false : z35;
        z34 = (i3 & 8192) != 0 ? true : z34;
        i6 = (i3 & 16384) != 0 ? 0 : i6;
        scene2 = (32768 & i3) != 0 ? Scene.OTHER : scene2;
        z33 = (65536 & i3) != 0 ? false : z33;
        String str5 = (131072 & i3) == 0 ? str2 : "";
        z44 = (262144 & i3) != 0 ? false : z44;
        if ((524288 & i3) != 0) {
            NetWorker netWorker = C1529550pnS.LIZ;
            z31 = false;
        }
        if ((1048576 & i3) != 0) {
            NetWorker netWorker2 = C1529550pnS.LIZ;
            z32 = C1529550pnS.LIZIZ;
        }
        this(str, forest, map, geckoModel2, z41, z40, z42, z39, z43, z38, z37, z36, z35, z34, i6, scene2, z33, str5, z44, z31, z32, (2097152 & i3) != 0 ? new ArrayList() : list3, (4194304 & i3) != 0 ? false : z30, (8388608 & i3) != 0 ? false : z29, (16777216 & i3) != 0 ? false : z28, (33554432 & i3) != 0 ? null : str4, (67108864 & i3) != 0 ? null : obj2, (134217728 & i3) != 0 ? false : z27, (268435456 & i3) != 0 ? false : z26, (536870912 & i3) != 0 ? 0 : i5, (1073741824 & i3) != 0 ? false : z25, (i3 & Integer.MIN_VALUE) != 0 ? new LinkedHashMap() : map3, (i4 & 1) != 0 ? null : set2, (i4 & 2) != 0 ? false : z24, (i4 & 4) != 0 ? false : z23, (i4 & 8) == 0 ? list2 : null);
    }
}
