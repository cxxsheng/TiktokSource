package com.bytedance.ies.bullet.service.prefetch;

import X.C1143060fk5;
import X.C1161380gDd;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IPrefetchService;
import com.bytedance.ies.bullet.service.base.PrefetchV2Data;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.IPrefetchProcessor;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class PrefetchService extends BaseBulletService implements IPrefetchService {
    public static final C1161380gDd Companion = new Object() { // from class: X.0gDd
    };
    public final String bridgeName;
    public LocalCacheProcessor localCacheProcessor;
    public final IPrefetchProcessor prefetchProcessor;
    public final HashSet<Uri> routerUriSet;

    public interface LocalCacheProcessor {
        JSONObject handleKey(String str);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPrefetchService
    @Deprecated(message = "已废弃")
    public boolean shouldInjectProps(Uri uri) {
        return false;
    }

    public final LocalCacheProcessor getLocalCacheProcessor() {
        return this.localCacheProcessor;
    }

    public final void setLocalCacheProcessor(LocalCacheProcessor localCacheProcessor) {
        this.localCacheProcessor = localCacheProcessor;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPrefetchService
    public Collection<PrefetchV2Data> getCacheBySchemeV2(Uri scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.ies.bullet.service.base.IPrefetchService
    public void prefetchForRouter(Uri schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.routerUriSet.add(schema);
        prefetch(schema);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPrefetchService
    public JSONObject getCacheByScheme(Uri url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject cacheFromPrefetch = getCacheFromPrefetch(url);
        if (cacheFromPrefetch != null) {
            return cacheFromPrefetch;
        }
        return getLocalCacheByUrl(String.valueOf(url));
    }

    public final JSONObject getLocalCacheByUrl(String url) {
        boolean z;
        LocalCacheProcessor localCacheProcessor;
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || (localCacheProcessor = this.localCacheProcessor) == null) {
            return null;
        }
        return localCacheProcessor.handleKey(url);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPrefetchService
    public void prefetchForView(Uri schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (this.routerUriSet.remove(schema)) {
            return;
        }
        prefetch(schema);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPrefetchService
    public void prefetch(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsKt.isBlank(url)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IPrefetchProcessor iPrefetchProcessorLIZ = C1143060fk5.LIZ(url);
            if (iPrefetchProcessorLIZ == null) {
                iPrefetchProcessorLIZ = this.prefetchProcessor;
            }
            iPrefetchProcessorLIZ.prefetch(url);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start prefetch:");
            sb.append(url);
            sb.append(", with time cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.pre3.pre56", "pre3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final JSONObject getCacheFromPrefetch(Uri url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject jSONObject = null;
        if (!Intrinsics.areEqual(url.getScheme(), "lynxview")) {
            return null;
        }
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAuthority = builder.scheme("lynxview").authority("prefetch");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(url.getAuthority());
        sb.append(url.getPath());
        builderAuthority.path(StringBuilderCache.release(sb));
        Set<String> queryParameterNames = url.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "url.queryParameterNames");
        for (String str : queryParameterNames) {
            builder.appendQueryParameter(str, url.getQueryParameter(str));
        }
        String string = builder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "Builder().apply {\n      …   }\n        }.toString()");
        IPrefetchProcessor iPrefetchProcessorLIZ = C1143060fk5.LIZ(string);
        if (iPrefetchProcessorLIZ == null) {
            iPrefetchProcessorLIZ = this.prefetchProcessor;
        }
        List<PrefetchProcess> cacheByScheme = iPrefetchProcessorLIZ.getCacheByScheme(string);
        if (cacheByScheme != null) {
            for (PrefetchProcess prefetchProcess : cacheByScheme) {
                if (prefetchProcess.getResponse() != null) {
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    String url2 = prefetchProcess.getRequest().getUrl();
                    INetworkExecutor.HttpResponse response = prefetchProcess.getResponse();
                    Intrinsics.checkNotNull(response);
                    jSONObject.put(url2, JSONObjectProtectorUtils.getJSONObject(response.getFormattedJSONObject(false), "raw"));
                }
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.ies.bullet.service.base.IPrefetchService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void prefetch(android.net.Uri r15) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.prefetch.PrefetchService.prefetch(android.net.Uri):void");
    }

    public PrefetchService(IPrefetchProcessor prefetchProcessor, String bridgeName) {
        Intrinsics.checkNotNullParameter(prefetchProcessor, "prefetchProcessor");
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        this.prefetchProcessor = prefetchProcessor;
        this.bridgeName = bridgeName;
        this.routerUriSet = new HashSet<>();
    }

    @Override // com.bytedance.ies.bullet.service.base.IPrefetchService
    public Object providePrefetchBridge(Object providerFactory, String str) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) providerFactory;
        contextProviderFactory.registerHolder(PrefetchService.class, this);
        contextProviderFactory.registerHolder(IPrefetchProcessor.class, this.prefetchProcessor);
        return new PrefetchBridge(contextProviderFactory);
    }
}
