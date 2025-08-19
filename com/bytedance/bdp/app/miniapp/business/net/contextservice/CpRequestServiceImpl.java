package com.bytedance.bdp.app.miniapp.business.net.contextservice;

import X.C086Z;
import X.C2228561C4d;
import X.C2228571C4e;
import X.C2228621C4j;
import X.C2228631C4k;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieJar;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.IBdpNetCall;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchDetail;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchSettings;
import com.tt.miniapp.preload.PreloadInfoRecorder;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS119S1300000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CpRequestServiceImpl extends CpRequestService {
    public static final C2228631C4k Companion = new Object() { // from class: X.1C4k
    };
    public final Lazy a;
    public final ConcurrentHashMap<String, C2228571C4e> b;
    public final ArrayList<C086Z> c;
    public boolean d;
    public final ConcurrentHashMap<Integer, HttpRequestTask> mRequestTaskCache;
    public final HashSet<String> mWorkerPrefetchRequesting;

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpRequestService
    public void asyncRequest(HttpRequestTask requestTask, HttpRequestCallback httpRequestCallback) {
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
    }

    public final RemoteDebugManager getMRemoteDebugManager() {
        return (RemoteDebugManager) this.a.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        MiniAppCookieJar miniAppCookieJarWith = MiniAppCookieJar.Companion.with(getAppContext());
        if (miniAppCookieJarWith != null) {
            MiniAppCookieJar.LIZJ.remove(miniAppCookieJarWith.LIZ);
            miniAppCookieJarWith.LIZIZ().LIZ.close();
        }
        this.b.clear();
        this.mWorkerPrefetchRequesting.clear();
        this.c.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpRequestServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.mRequestTaskCache = new ConcurrentHashMap<>();
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 28));
        this.b = new ConcurrentHashMap<>();
        this.c = new ArrayList<>();
        this.mWorkerPrefetchRequesting = new HashSet<>();
    }

    public final void cancel(int i) {
        BdpLogger.i("CpRequestService", "cancel", Integer.valueOf(i));
        HttpRequestTask httpRequestTask = this.mRequestTaskCache.get(Integer.valueOf(i));
        if (httpRequestTask != null) {
            httpRequestTask.cancel();
        }
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpRequestService
    public Chain<HttpRequestResult> asyncRequest(final HttpRequestTask requestTask) {
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
        final String shortId = getAppContext().getLog().getShortId();
        Intrinsics.checkNotNullExpressionValue(shortId, "appContext.log.shortId");
        final String appId = getAppContext().getAppInfo().getAppId();
        String str = requestTask.url;
        Intrinsics.checkNotNullExpressionValue(str, "requestTask.url");
        String str2 = requestTask.reqRuntimeType;
        Intrinsics.checkNotNullExpressionValue(str2, "requestTask.reqRuntimeType");
        String str3 = requestTask.prefetchId;
        boolean z = requestTask.isPrefetchRequest;
        requestTask.getExtraParam();
        C086Z c086z = new C086Z(z, str, str2, str3, requestTask.getExtraParam().usePrefetchCache);
        synchronized (this.c) {
            this.c.add(c086z);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        return chainCreate.join(new ALambdaS119S1300000_47(this, requestTask, c086z, shortId, 0)).certain(new Function3<Flow, HttpRequestResult, Throwable, HttpRequestResult>() { // from class: com.bytedance.bdp.app.miniapp.business.net.contextservice.CpRequestServiceImpl.asyncRequest.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ HttpRequestResult invoke(Flow flow, HttpRequestResult httpRequestResult, Throwable th) throws Throwable {
                Flow certain = flow;
                HttpRequestResult httpRequestResult2 = httpRequestResult;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                CpRequestServiceImpl.this.mRequestTaskCache.remove(Integer.valueOf(requestTask.taskId));
                if (!(th2 instanceof CancelEvent)) {
                    if (httpRequestResult2 == null) {
                        CpRequestServiceImpl cpRequestServiceImpl = CpRequestServiceImpl.this;
                        String str4 = shortId;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("#asyncRequest (catch error) taskId=");
                        sb.append(requestTask.taskId);
                        cpRequestServiceImpl.logError(str4, StringBuilderCache.release(sb), th2);
                        String message = null;
                        JSONObject jSONObjectLIZLLL = CpRequestHelper.LIZLLL(CpRequestServiceImpl.this.getAppContext().getApplicationContext(), CpRequestHelper.LJI(appId, requestTask.getExtraParam().useTTNetWithHostParams, requestTask.getExtraParam().withRequestEncrypt).getValue(), null);
                        if (th2 instanceof Event) {
                            message = th2.getMessage();
                        }
                        CpRequestService.Companion companion = CpRequestService.Companion;
                        int i = requestTask.taskId;
                        HttpRequestResult.ExtraParam DEFAULT = HttpRequestResult.ExtraParam.DEFAULT;
                        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
                        return companion.innerError(i, message, th2, DEFAULT, jSONObjectLIZLLL);
                    }
                    return httpRequestResult2;
                }
                throw th2;
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpRequestService
    public void clearPrefetchCache(List<String> prefetchIds) {
        Intrinsics.checkNotNullParameter(prefetchIds, "prefetchIds");
        boolean zIsEmpty = prefetchIds.isEmpty();
        for (Map.Entry<String, C2228571C4e> entry : this.b.entrySet()) {
            if (zIsEmpty) {
                entry.getValue().LJI = true;
            } else {
                Iterator<String> it = prefetchIds.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), it.next(), false, 2, null)) {
                            entry.getValue().LJI = true;
                            break;
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpRequestService
    public JSONObject getPrefetchStatistics(long j) throws JSONException {
        ArrayList arrayList;
        JSONObject jSONObjectPut;
        Object next;
        C2228571C4e c2228571C4e;
        Object next2;
        boolean z;
        PrefetchDetail detail;
        int i;
        int i2;
        C2228571C4e c2228571C4e2;
        synchronized (this.c) {
            arrayList = new ArrayList(this.c);
        }
        C2228561C4d c2228561C4d = new C2228561C4d();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean z2 = false;
            jSONObjectPut = null;
            c2228571C4e = null;
            c2228571C4e = null;
            C2228571C4e c2228571C4e3 = null;
            if (!it.hasNext()) {
                break;
            }
            C086Z c086z = (C086Z) it.next();
            if (c086z.LIZLLL) {
                c2228561C4d.LIZ++;
                Object value = c086z.LJI.getValue();
                if (value != null && (c2228571C4e2 = this.b.get(value)) != null && c2228571C4e2.LIZ) {
                    c2228571C4e3 = c2228571C4e2;
                }
                if (c2228571C4e3 != null) {
                    i = c2228571C4e3.LIZLLL;
                } else {
                    i = 0;
                }
                if (c2228571C4e3 != null) {
                    i2 = c2228571C4e3.LJ;
                } else {
                    i2 = 0;
                }
                if (i > 0) {
                    if (c2228571C4e3 != null && !c2228571C4e3.LJFF) {
                        z2 = true;
                    }
                    if (z2) {
                        c2228571C4e3.LJFF = true;
                        c2228561C4d.LIZIZ++;
                        if (i2 > 0) {
                            c2228561C4d.LIZJ++;
                        }
                    }
                } else {
                    arrayList2.add(c086z);
                }
            } else {
                arrayList3.add(c086z);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C086Z c086z2 = (C086Z) it2.next();
            if (c086z2.LIZJ == null) {
                c2228561C4d.LIZLLL++;
                C2228621C4j c2228621C4j = new C2228621C4j();
                c2228621C4j.LIZ = c086z2.LIZ();
                c2228621C4j.LIZLLL = c086z2.LIZIZ;
                c2228621C4j.LIZIZ = c086z2.LIZJ;
                c2228621C4j.LIZJ = "prefetch request no id";
                c2228561C4d.LJIIJJI.add(c2228621C4j);
            } else {
                Iterator it3 = arrayList3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (Intrinsics.areEqual(((C086Z) next).LIZJ, c086z2.LIZJ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C086Z c086z3 = (C086Z) next;
                if (c086z3 != null && !c086z3.LJ) {
                    c2228561C4d.LJIIIIZZ++;
                    C2228621C4j c2228621C4j2 = new C2228621C4j();
                    c2228621C4j2.LIZ = c086z3.LIZ();
                    c2228621C4j2.LIZLLL = c086z3.LIZIZ;
                    c2228621C4j2.LIZIZ = c086z3.LIZJ;
                    c2228621C4j2.LIZJ = "normal request usePrefetchCache=false";
                    c2228561C4d.LJIIJJI.add(c2228621C4j2);
                } else if (c086z3 != null && c086z3.LJFF < c086z2.LJFF) {
                    c2228561C4d.LJFF++;
                    C2228621C4j c2228621C4j3 = new C2228621C4j();
                    c2228621C4j3.LIZ = c086z3.LIZ();
                    c2228621C4j3.LIZLLL = c086z3.LIZIZ;
                    c2228621C4j3.LIZIZ = c086z3.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("normal request send before worker offsetMs:");
                    sb.append(c086z3.LJFF - c086z2.LJFF);
                    c2228621C4j3.LIZJ = StringBuilderCache.release(sb);
                    c2228561C4d.LJIIJJI.add(c2228621C4j3);
                } else {
                    if (c086z3 != null) {
                        PreTTRequestManager.PrefetchResult prefetchResult = c086z3.LJIIIIZZ;
                        if (prefetchResult != null) {
                            detail = prefetchResult.getDetail();
                        } else {
                            detail = null;
                        }
                        if (detail == PrefetchDetail.PREFETCH_EXPIRED) {
                            c2228561C4d.LJIIJ++;
                            C2228621C4j c2228621C4j4 = new C2228621C4j();
                            c2228621C4j4.LIZ = c086z3.LIZ();
                            c2228621C4j4.LIZLLL = c086z3.LIZIZ;
                            c2228621C4j4.LIZIZ = c086z3.LIZJ;
                            c2228621C4j4.LIZJ = "prefetch response timeout";
                            c2228561C4d.LJIIJJI.add(c2228621C4j4);
                        }
                    }
                    Object value2 = c086z2.LJI.getValue();
                    if (value2 == null || (c2228571C4e = this.b.get(value2)) == null || !c2228571C4e.LIZ) {
                        c2228571C4e = null;
                    }
                    if (c086z3 != null) {
                        if (c2228571C4e != null && c2228571C4e.LJI) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            C2228621C4j c2228621C4j5 = new C2228621C4j();
                            c2228621C4j5.LIZ = c086z3.LIZ();
                            c2228621C4j5.LIZLLL = c086z3.LIZIZ;
                            c2228621C4j5.LIZIZ = c086z3.LIZJ;
                            c2228621C4j5.LIZJ = "prefetch response cleaned";
                            c2228561C4d.LJIIJJI.add(c2228621C4j5);
                        }
                    }
                    if (c086z3 == null) {
                        Iterator it4 = arrayList3.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next2 = it4.next();
                                if (Intrinsics.areEqual(((C086Z) next2).LIZ(), c086z2.LIZ())) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        C086Z c086z4 = (C086Z) next2;
                        if (c086z4 != null) {
                            c2228561C4d.LJII++;
                            C2228621C4j c2228621C4j6 = new C2228621C4j();
                            c2228621C4j6.LIZ = c086z4.LIZ();
                            c2228621C4j6.LIZLLL = c086z4.LIZIZ;
                            c2228621C4j6.LIZIZ = c086z4.LIZJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("jsc request id error,current:");
                            sb2.append(c086z4.LIZJ);
                            sb2.append(" expect:");
                            sb2.append(c086z2.LIZJ);
                            c2228621C4j6.LIZJ = StringBuilderCache.release(sb2);
                            c2228561C4d.LJIIJJI.add(c2228621C4j6);
                        } else {
                            c2228561C4d.LJI++;
                            C2228621C4j c2228621C4j7 = new C2228621C4j();
                            c2228621C4j7.LIZ = c086z2.LIZ();
                            c2228621C4j7.LIZLLL = c086z2.LIZIZ;
                            c2228621C4j7.LIZIZ = c086z2.LIZJ;
                            c2228621C4j7.LIZJ = "worker request never been used";
                            c2228561C4d.LJIIJJI.add(c2228621C4j7);
                        }
                    } else if (c086z2.LJIIIZ == 0) {
                        c2228561C4d.LJ++;
                        C2228621C4j c2228621C4j8 = new C2228621C4j();
                        c2228621C4j8.LIZ = c086z2.LIZ();
                        c2228621C4j8.LIZLLL = c086z2.LIZIZ;
                        c2228621C4j8.LIZIZ = c086z2.LIZJ;
                        c2228621C4j8.LIZJ = "worker request not finish";
                        c2228561C4d.LJIIJJI.add(c2228621C4j8);
                    } else if (Intrinsics.areEqual(c086z2.LJIIJ, Boolean.FALSE)) {
                        c2228561C4d.LJIIIZ++;
                        C2228621C4j c2228621C4j9 = new C2228621C4j();
                        c2228621C4j9.LIZ = c086z2.LIZ();
                        c2228621C4j9.LIZLLL = c086z2.LIZIZ;
                        c2228621C4j9.LIZIZ = c086z2.LIZJ;
                        c2228621C4j9.LIZJ = "worker response failed";
                        c2228561C4d.LJIIJJI.add(c2228621C4j9);
                    }
                }
            }
        }
        if (c2228561C4d.LIZ != 0) {
            jSONObjectPut = new JSONObject().put("w_prefetch_request_count", c2228561C4d.LIZ).put("w_prefetch_hit_count", c2228561C4d.LIZIZ).put("w_prefetch_wait_hit_count", c2228561C4d.LIZJ).put("w_worker_no_id_count", c2228561C4d.LIZLLL).put("w_jsc_disable_error_count", c2228561C4d.LJIIIIZZ).put("w_jsc_before_worker_count", c2228561C4d.LJFF).put("w_jsc_resp_timeout_count", c2228561C4d.LJIIJ).put("w_jsc_id_error_count", c2228561C4d.LJII).put("w_jsc_not_use_cache", c2228561C4d.LJI).put("w_worker_resp_not_finish_count", c2228561C4d.LJ).put("w_worker_resp_failed_count", c2228561C4d.LJIIIZ);
            JSONArray jSONArray = new JSONArray();
            jSONObjectPut.put("w_prefetch_miss_list", jSONArray);
            Iterator<C2228621C4j> it5 = c2228561C4d.LJIIJJI.iterator();
            while (it5.hasNext()) {
                C2228621C4j next3 = it5.next();
                jSONArray.put(new JSONObject().put("baseUrl", next3.LIZ).put("prefetchId", next3.LIZIZ).put(MiPushCommandMessage.KEY_REASON, next3.LIZJ).put("from", next3.LIZLLL));
            }
        }
        return jSONObjectPut;
    }

    public final void putWorkerPrefetchResult(String str, C2228571C4e c2228571C4e) {
        this.b.put(str, c2228571C4e);
    }

    public final void logInfo(String appContextId, String msg) {
        Intrinsics.checkNotNullParameter(appContextId, "appContextId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpLogger.i("CpRequestService", appContextId, msg);
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpRequestService
    public void operateRequest(int i, String operateType) {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        if (Intrinsics.areEqual(operateType, "abort")) {
            cancel(i);
        }
    }

    public final BdpNetResponse executeNetRequest(HttpRequestTask httpRequestTask, BdpNetRequest bdpNetRequest) {
        IBdpNetCall iBdpNetCallNewCall = BdpNetworkManager.Companion.with(getAppContext().getApplicationContext()).newCall(bdpNetRequest);
        httpRequestTask.setCall(iBdpNetCallNewCall);
        BdpNetResponse bdpNetResponseExecute = iBdpNetCallNewCall.execute();
        if (bdpNetRequest.getFrom() == BdpFromSource.cp) {
            String str = NetInfoCollector.LIZ;
            NetInfoCollector.NetType netType = NetInfoCollector.NetType.API;
            String str2 = httpRequestTask.url;
            Intrinsics.checkNotNullExpressionValue(str2, "requestTask.url");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request");
            sb.append(bdpNetResponseExecute.contentLength());
            NetInfoCollector.LIZ(netType, str2, StringBuilderCache.release(sb));
        }
        return bdpNetResponseExecute;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.network.BdpNetRequest buildRequest(final com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask r20, X.C20304414Qd r21) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.net.contextservice.CpRequestServiceImpl.buildRequest(com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask, X.14Qd):com.bytedance.bdp.appbase.network.BdpNetRequest");
    }

    public final void logError(String appContextId, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(appContextId, "appContextId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th == null) {
            BdpLogger.e("CpRequestService", appContextId, msg);
        } else {
            BdpLogger.e("CpRequestService", appContextId, msg, th);
        }
    }

    public final PreTTRequestManager.PrefetchResult getWorkerPrefetchResult(String str, HttpRequestTask httpRequestTask, boolean z) {
        String appId = getAppContext().getAppInfo().getAppId();
        boolean z2 = false;
        if (!httpRequestTask.getExtraParam().usePrefetchCache) {
            PrefetchDetail prefetchDetail = PrefetchDetail.DEFAULT;
            prefetchDetail.setMismatchReason("usePrefetchCache' is false");
            prefetchDetail.setActualValue(httpRequestTask.url);
            return new PreTTRequestManager.PrefetchResult(prefetchDetail, false, false, null);
        }
        String appId2 = getAppContext().getAppInfo().getAppId();
        if (appId2 == null) {
            appId2 = "";
        }
        if (!WorkerPrefetchSetting.isRequestEnable(appId2)) {
            PrefetchDetail prefetchDetail2 = PrefetchDetail.DEFAULT;
            prefetchDetail2.setMismatchReason("this miniapp not enable workerPrefetch");
            prefetchDetail2.setActualValue(appId);
            return new PreTTRequestManager.PrefetchResult(prefetchDetail2, false, false, null);
        }
        C2228571C4e c2228571C4e = this.b.get(str);
        if (c2228571C4e == null) {
            PrefetchDetail prefetchDetail3 = PrefetchDetail.NO_PREFETCH;
            prefetchDetail3.setMismatchReason("prefetchResponse is null");
            return new PreTTRequestManager.PrefetchResult(prefetchDetail3, false, false, null);
        }
        if (!c2228571C4e.LIZJ.isSuccessful()) {
            PrefetchDetail prefetchDetail4 = PrefetchDetail.PREFETCH_FAIL;
            prefetchDetail4.setMismatchReason("prefetchResponse is failed");
            return new PreTTRequestManager.PrefetchResult(prefetchDetail4, false, false, null);
        }
        if (SystemClock.elapsedRealtime() - c2228571C4e.LIZIZ > PrefetchSettings.INSTANCE.getExpiredTime()) {
            PrefetchDetail prefetchDetail5 = PrefetchDetail.PREFETCH_EXPIRED;
            prefetchDetail5.setMismatchReason("prefetchResponse is expired");
            return new PreTTRequestManager.PrefetchResult(prefetchDetail5, false, false, null);
        }
        if (c2228571C4e.LJI) {
            PrefetchDetail prefetchDetail6 = PrefetchDetail.NO_PREFETCH_CACHE;
            prefetchDetail6.setMismatchReason("prefetchResponse is cleaned");
            return new PreTTRequestManager.PrefetchResult(prefetchDetail6, false, false, null);
        }
        int i = c2228571C4e.LIZLLL;
        c2228571C4e.LIZLLL = i + 1;
        if (z) {
            c2228571C4e.LJ++;
            PrefetchDetail prefetchDetail7 = PrefetchDetail.WAIT_RESPONSE_SUCCESS;
            if (i == 0) {
                z2 = true;
            }
            return new PreTTRequestManager.PrefetchResult(prefetchDetail7, true, z2, c2228571C4e.LIZJ);
        }
        PrefetchDetail prefetchDetail8 = PrefetchDetail.SUCCESS;
        if (i == 0) {
            z2 = true;
        }
        return new PreTTRequestManager.PrefetchResult(prefetchDetail8, true, z2, c2228571C4e.LIZJ);
    }

    public final PreTTRequestManager.PrefetchResult tryPrefetchResult(long j, HttpRequestTask httpRequestTask, BdpNetRequest bdpNetRequest) {
        boolean z;
        BdpNetworkMetric metric;
        boolean z2 = false;
        if (!httpRequestTask.getExtraParam().usePrefetchCache) {
            return new PreTTRequestManager.PrefetchResult(PrefetchDetail.DEFAULT, false, false, null);
        }
        PreTTRequestManager.PrefetchResult prefetchResultQueryPrefetchResult = PreTTRequestManager.INSTANCE.queryPrefetchResult(getAppContext(), httpRequestTask, bdpNetRequest);
        BdpNetResponse response = prefetchResultQueryPrefetchResult.getResponse();
        if (response != null && (metric = response.getMetric()) != null) {
            metric.exeDuration = (int) (SystemClock.elapsedRealtime() - j);
        }
        if (prefetchResultQueryPrefetchResult.getDetail() != PrefetchDetail.DEFAULT && prefetchResultQueryPrefetchResult.getDetail() != PrefetchDetail.NO_PREFETCH_CACHE) {
            z = true;
        } else {
            z = false;
        }
        if (!prefetchResultQueryPrefetchResult.getHitPrefetchCache()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#tryPrefetchResult fail url=");
            sb.append(httpRequestTask.url);
            sb.append(" reason=");
            sb.append(prefetchResultQueryPrefetchResult.getDetail().getInfoOrNull());
            BdpLogger.w("CpRequestService", StringBuilderCache.release(sb));
        }
        if (z) {
            final boolean hitPrefetchCache = prefetchResultQueryPrefetchResult.getHitPrefetchCache();
            final boolean prefetchCacheFirstHit = prefetchResultQueryPrefetchResult.getPrefetchCacheFirstHit();
            final int i = prefetchResultQueryPrefetchResult.getDetail().detail;
            if (PreloadInfoRecorder.INSTANCE.enableRecord(getAppContext().getApplicationContext())) {
                Event.Builder builder = com.tt.miniapp.event.Event.builder("mp_prefetch_request_hit", getAppContext(), null, null);
                builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0JT0
                    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                    public final void lazyParams() {
                        kv("prefetch_detail", Integer.valueOf(i));
                        kv("prefetch_hit", Integer.valueOf(hitPrefetchCache ? 1 : 0));
                        kv("prefetch_first_hit", Integer.valueOf(prefetchCacheFirstHit ? 1 : 0));
                    }
                });
                builder.flush();
            }
            if (prefetchResultQueryPrefetchResult.getHitPrefetchCache() && prefetchResultQueryPrefetchResult.getPrefetchCacheFirstHit()) {
                PageTimeline pageTimeline = (PageTimeline) getAppContext().getService(PageTimeline.class);
                String str = httpRequestTask.url;
                Intrinsics.checkNotNullExpressionValue(str, "requestTask.url");
                if (prefetchResultQueryPrefetchResult.getDetail() == PrefetchDetail.WAIT_RESPONSE_SUCCESS) {
                    z2 = true;
                }
                pageTimeline.prefetchFirstHit(str, z2);
            }
        }
        return prefetchResultQueryPrefetchResult;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult onProcessResult$miniapp_basic_release(com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager.PrefetchResult r22, com.bytedance.bdp.appbase.network.BdpNetResponse r23, X.C086Z r24, com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask r25, com.bytedance.bdp.appbase.network.BdpNetRequest r26, X.C20304414Qd r27, long r28, java.lang.String r30) throws com.bytedance.bdp.appbase.chain.CancelEvent, org.json.JSONException {
        /*
            Method dump skipped, instructions count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.net.contextservice.CpRequestServiceImpl.onProcessResult$miniapp_basic_release(com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager$PrefetchResult, com.bytedance.bdp.appbase.network.BdpNetResponse, X.086Z, com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask, com.bytedance.bdp.appbase.network.BdpNetRequest, X.14Qd, long, java.lang.String):com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult");
    }
}
