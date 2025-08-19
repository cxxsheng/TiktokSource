package com.bytedance.ies.bullet.service.prefetch;

import X.C1143060fk5;
import X.C1161420gDh;
import X.C1224980hsD;
import X.InterfaceC1519570pXM;
import Y.ACallableS58S0300000_25;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.tools.prefetch.IPrefetchProcessor;
import com.bytedance.ies.tools.prefetch.IPrefetchResultListener;
import com.bytedance.ies.tools.prefetch.PrefetchMethodStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class PrefetchBridge extends BridgeMethod implements StatefulMethod {
    public IBridgeMethod.Access access;
    public final CopyOnWriteArraySet<IPrefetchResultListener> mStrongRefContainer;
    public final String name;
    public boolean needCallback;
    public final C1161420gDh prefetchEmptyListener;
    public final ContextProviderFactory providerFactory;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public IBridgeMethod.Access getAccess() {
        return this.access;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public String getName() {
        return this.name;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public boolean getNeedCallback() {
        return this.needCallback;
    }

    public final ContextProviderFactory getProviderFactory() {
        return this.providerFactory;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public void release() {
        this.mStrongRefContainer.clear();
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public void setNeedCallback(boolean z) {
        this.needCallback = z;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.access = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0gDh] */
    public PrefetchBridge(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.providerFactory = providerFactory;
        this.access = IBridgeMethod.Access.PRIVATE;
        this.name = "__prefetch";
        this.prefetchEmptyListener = new IPrefetchResultListener() { // from class: X.0gDh
            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener
            public final void onSucceed(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BulletLogger.INSTANCE.printLog("request success", LogLevel.I, "XPrefetch");
                this.LIZ.mStrongRefContainer.remove(this);
            }

            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request failed message = ");
                sb.append(throwable.getMessage());
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPrefetch");
                this.LIZ.mStrongRefContainer.remove(this);
            }
        };
        this.mStrongRefContainer = new CopyOnWriteArraySet<>();
    }

    private final void addXSecurityArgusHeader(JSONObject jSONObject) throws JSONException {
        Object next;
        InterfaceC1519570pXM interfaceC1519570pXM = (InterfaceC1519570pXM) getContextProviderFactory().provideInstance(InterfaceC1519570pXM.class);
        if (interfaceC1519570pXM == null) {
            return;
        }
        List<String> list = SecurityContextUtils.LIZ;
        Object objLIZJ = SecurityContextUtils.LIZJ(interfaceC1519570pXM);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("headers");
        if (jSONObjectOptJSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("x-security-argus", objLIZJ);
            jSONObject.put("headers", jSONObject2);
        } else {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "headers.keys()");
            Iterator it = SequencesKt__SequencesKt.asSequence(itKeys).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsJVMKt.equals((String) next, "x-security-argus", true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                jSONObjectOptJSONObject.remove(str);
            }
            jSONObjectOptJSONObject.put("x-security-argus", objLIZJ);
        }
        jSONObject.put("headers", jSONObjectOptJSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0gDj, com.bytedance.ies.tools.prefetch.IPrefetchResultListener, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public void handle(final JSONObject params, final IBridgeMethod.ICallback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BulletLogger.INSTANCE.printLog("__prefetch start", LogLevel.I, "XPrefetch");
        final PrefetchService prefetchService = (PrefetchService) this.providerFactory.provideInstance(PrefetchService.class);
        Object objProvideInstance = this.providerFactory.provideInstance(IPrefetchProcessor.class);
        Intrinsics.checkNotNull(objProvideInstance);
        final IPrefetchProcessor iPrefetchProcessor = (IPrefetchProcessor) objProvideInstance;
        final ?? r8 = new IPrefetchResultListener.Stub() { // from class: X.0gDj
            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener.Stub, com.bytedance.ies.tools.prefetch.IPrefetchResultListener
            public final void onSucceed(JSONObject result) throws JSONException {
                Intrinsics.checkNotNullParameter(result, "result");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put("data", result);
                callback.onComplete(jSONObject);
                this.mStrongRefContainer.remove(this);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("__prefetch success cost ");
                sb.append(jCurrentTimeMillis2);
                sb.append(" ms");
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPrefetch");
                this.reportSuccess(prefetchService, params, result, jCurrentTimeMillis2);
            }

            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener.Stub, com.bytedance.ies.tools.prefetch.IPrefetchResultListener
            public final void onFailed(Throwable throwable) throws JSONException {
                int i;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                JSONObject jSONObject = new JSONObject();
                try {
                    if (throwable instanceof HttpResponseException) {
                        jSONObject.put("status", ((HttpResponseException) throwable).getStatusCode());
                    } else if (throwable instanceof CronetIOException) {
                        jSONObject.put("status", ((CronetIOException) throwable).getStatusCode());
                    }
                    if (throwable instanceof NetworkNotAvailabeException) {
                        i = -106;
                    } else {
                        i = 1001;
                    }
                    Result.m1866constructorimpl(jSONObject.put("error_code", i));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.pre3.PrefetchBridge$handle$listener$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                IBridgeMethod.ICallback iCallback = callback;
                String message = throwable.getMessage();
                if (message == null) {
                    message = "";
                }
                iCallback.onError(4, message, jSONObject);
                this.mStrongRefContainer.remove(this);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                BulletLogger.INSTANCE.printLog("__prefetch failed cost " + jCurrentTimeMillis2 + " ms", LogLevel.I, "XPrefetch");
                this.reportFail(prefetchService, params, throwable, jCurrentTimeMillis2);
            }
        };
        this.mStrongRefContainer.add(r8);
        boolean zOptBoolean = params.optBoolean("ignore_cache", false);
        final boolean zOptBoolean2 = params.optBoolean("doRequestEvenInCache", false);
        IPrefetchProcessor iPrefetchProcessor2 = null;
        try {
            if (params.optString("business").equals("lucky_page")) {
                iPrefetchProcessor2 = (IPrefetchProcessor) ((LinkedHashMap) C1143060fk5.LIZ).get("lucky_page");
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.pre3.pre106", "gpro28bp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        BulletLogger.INSTANCE.printLog("Get Processor: " + iPrefetchProcessor2 + " For Params: " + params, LogLevel.I, "XPreRender");
        if (iPrefetchProcessor2 == null) {
            iPrefetchProcessor2 = iPrefetchProcessor;
        }
        addXSecurityArgusHeader(params);
        if (zOptBoolean) {
            new PrefetchMethodStub(iPrefetchProcessor2, r8).invokeForceFallback(params);
            return;
        }
        IPrefetchResultListener iPrefetchResultListener = new IPrefetchResultListener() { // from class: X.0gDg
            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                onFailed(throwable);
                this.mStrongRefContainer.remove(this);
            }

            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener
            public final void onSucceed(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (zOptBoolean2) {
                    Task.call(new ACallableS58S0300000_25(this, iPrefetchProcessor, params, 1), Task.BACKGROUND_EXECUTOR);
                }
                onSucceed(result);
                this.mStrongRefContainer.remove(this);
            }
        };
        this.mStrongRefContainer.add(iPrefetchResultListener);
        new PrefetchMethodStub(iPrefetchProcessor2, iPrefetchResultListener).invoke(params);
    }

    public final void reportFail(PrefetchService prefetchService, JSONObject jSONObject, Throwable th, long j) throws JSONException {
        IMonitorReportService iMonitorReportService;
        C1224980hsD uriIdentifier;
        BulletContext bulletContext;
        if (prefetchService != null && (iMonitorReportService = (IMonitorReportService) prefetchService.getService(IMonitorReportService.class)) != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_prefetch_data", null, null, null, null, Boolean.FALSE, null, null);
            IBulletContainer iBulletContainer = (IBulletContainer) this.providerFactory.provideInstance(IBulletContainer.class);
            if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null) {
                uriIdentifier = bulletContext.getUriIdentifier();
            } else {
                uriIdentifier = null;
            }
            reportInfo.setPageIdentifier(uriIdentifier);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("prefetch_api", jSONObject.optString("url"));
            jSONObject2.put("prefetch_state", "fail");
            jSONObject2.put("prefetch_from", "bridge");
            jSONObject2.put("prefetch_error", th.getMessage());
            jSONObject2.put("prefetch_type", "v1");
            reportInfo.setCategory(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("duration", j);
            reportInfo.setMetrics(jSONObject3);
            iMonitorReportService.report(reportInfo);
        }
    }

    public final void reportSuccess(PrefetchService prefetchService, JSONObject jSONObject, JSONObject jSONObject2, long j) throws JSONException {
        IMonitorReportService iMonitorReportService;
        C1224980hsD uriIdentifier;
        BulletContext bulletContext;
        if (prefetchService != null && (iMonitorReportService = (IMonitorReportService) prefetchService.getService(IMonitorReportService.class)) != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_prefetch_data", null, null, null, null, Boolean.FALSE, null, null);
            IBulletContainer iBulletContainer = (IBulletContainer) this.providerFactory.provideInstance(IBulletContainer.class);
            if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null) {
                uriIdentifier = bulletContext.getUriIdentifier();
            } else {
                uriIdentifier = null;
            }
            reportInfo.setPageIdentifier(uriIdentifier);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("prefetch_api", jSONObject.optString("url"));
            jSONObject3.put("prefetch_state", "success");
            jSONObject3.put("prefetch_from", "bridge");
            jSONObject3.put("prefetch_cached", jSONObject2.optInt("cached"));
            jSONObject3.put("prefetch_type", "v1");
            reportInfo.setCategory(jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("duration", j);
            reportInfo.setMetrics(jSONObject4);
            iMonitorReportService.report(reportInfo);
        }
    }
}
