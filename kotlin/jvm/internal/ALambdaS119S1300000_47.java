package kotlin.jvm.internal;

import X.C086Z;
import X.C20304414Qd;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.business.net.contextservice.CpRequestServiceImpl;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.cpapi.impl.handler.net.CreateRequestTaskApiHandler;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.tt.miniapp.jsworker.preload.EmptySink;
import com.tt.miniapp.jsworker.preload.EmptySinkHelper;
import com.tt.miniapp.jsworker.preload.ImageRecordCache;
import com.tt.miniapp.jsworker.preload.ImageReqRecord;
import com.tt.miniapp.jsworker.preload.PreloadImageConfig;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import com.tt.miniapp.net.NetBusFlavor;
import java.util.HashSet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okio.BufferedSource;

/* loaded from: classes43.dex */
public class ALambdaS119S1300000_47 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS119S1300000_47 aLambdaS119S1300000_47, Object obj, Object obj2) throws CancelEvent {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tt.request cancel ");
            sb.append(((ApiInvokeInfo) aLambdaS119S1300000_47.l1).getApiName());
            sb.append(" from:");
            sb.append(((ApiInvokeInfo) aLambdaS119S1300000_47.l1).getApiRuntime().getType());
            sb.append(" url=");
            sb.append(aLambdaS119S1300000_47.s0);
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        CreateRequestTaskApiHandler createRequestTaskApiHandler = (CreateRequestTaskApiHandler) aLambdaS119S1300000_47.l3;
        ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS119S1300000_47.l1;
        int i = ((HttpRequestTask) aLambdaS119S1300000_47.l2).taskId;
        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(createRequestTaskApiHandler.getApiName(), "abort", 21101, 22, "U").build();
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildRequestTaskAborted()");
        createRequestTaskApiHandler.onRequestTaskStateFail(apiInvokeInfo, i, apiCallbackDataBuild);
        throw it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS119S1300000_47 aLambdaS119S1300000_47, Object obj, Object obj2) throws CancelEvent, Event {
        Chain chainCertain;
        BdpNetworkMetric metric;
        BdpNetResponse bdpNetResponseExecuteNetRequest;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        ((CpRequestServiceImpl) aLambdaS119S1300000_47.l3).mRequestTaskCache.put(Integer.valueOf(((HttpRequestTask) aLambdaS119S1300000_47.l2).taskId), (HttpRequestTask) aLambdaS119S1300000_47.l2);
        if (!((HttpRequestTask) aLambdaS119S1300000_47.l2).isCancel()) {
            if (!((HttpRequestTask) aLambdaS119S1300000_47.l2).getExtraParam().isDeveloperRequest && NetUtil.checkDomain(((HttpRequestTask) aLambdaS119S1300000_47.l2).getUri(), CpRequestHelper.INSTANCE.getInnerDomains(), false) && NetUtil.checkInBlackPath(((HttpRequestTask) aLambdaS119S1300000_47.l2).getUri(), NetBusFlavor.getInnerBlackPathList())) {
                BdpNetworkEventHelper.INSTANCE.mpNetPathBlackMonitor((HttpRequestTask) aLambdaS119S1300000_47.l2, ((CpRequestServiceImpl) aLambdaS119S1300000_47.l3).getAppContext());
                throw new CancelEvent("path is not valid");
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C20304414Qd c20304414Qd = new C20304414Qd();
            BdpNetRequest bdpNetRequestBuildRequest = ((CpRequestServiceImpl) aLambdaS119S1300000_47.l3).buildRequest((HttpRequestTask) aLambdaS119S1300000_47.l2, c20304414Qd);
            if (((HttpRequestTask) aLambdaS119S1300000_47.l2).getExtraParam().isDeveloperRequest) {
                RemoteDebugManager.startMonitorRequest$default(((CpRequestServiceImpl) aLambdaS119S1300000_47.l3).getMRemoteDebugManager(), ((HttpRequestTask) aLambdaS119S1300000_47.l2).taskId, bdpNetRequestBuildRequest, (String) null, 4, (Object) null);
            }
            ((HttpRequestTask) aLambdaS119S1300000_47.l2).networkStart = System.currentTimeMillis();
            final String str = (String) ((C086Z) aLambdaS119S1300000_47.l1).LJI.getValue();
            if (str == null) {
                if (Intrinsics.areEqual(((HttpRequestTask) aLambdaS119S1300000_47.l2).reqRuntimeType, "WORKER")) {
                    throw new Event("worker request missing id");
                }
            } else {
                if (WorkerPrefetchSetting.isRequestEnable()) {
                    PreTTRequestManager.PrefetchResult workerPrefetchResult = ((CpRequestServiceImpl) aLambdaS119S1300000_47.l3).getWorkerPrefetchResult(str, (HttpRequestTask) aLambdaS119S1300000_47.l2, false);
                    BdpNetResponse response = workerPrefetchResult.getResponse();
                    if (response != null && (metric = response.getMetric()) != null) {
                        metric.exeDuration = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }
                    if (workerPrefetchResult.getResponse() != null) {
                        chainCertain = Chain.Companion.simple(TuplesKt.to(workerPrefetchResult, workerPrefetchResult.getResponse()));
                    } else {
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        CpRequestServiceImpl cpRequestServiceImpl = (CpRequestServiceImpl) aLambdaS119S1300000_47.l3;
                        HashSet<String> hashSet = cpRequestServiceImpl.mWorkerPrefetchRequesting;
                        HttpRequestTask httpRequestTask = (HttpRequestTask) aLambdaS119S1300000_47.l2;
                        synchronized (hashSet) {
                            booleanRef.element = cpRequestServiceImpl.mWorkerPrefetchRequesting.contains(str);
                            if (Intrinsics.areEqual(httpRequestTask.reqRuntimeType, "WORKER")) {
                                cpRequestServiceImpl.mWorkerPrefetchRequesting.add(str);
                            }
                        }
                        Chain<Object> chainCreate = Chain.Companion.create();
                        chainCreate.runOnIO();
                        chainCreate.lock(str);
                        Chain<N> map = chainCreate.map(new ALambdaS3S1500100_47((CpRequestServiceImpl) aLambdaS119S1300000_47.l3, str, (HttpRequestTask) aLambdaS119S1300000_47.l2, booleanRef, jElapsedRealtime, bdpNetRequestBuildRequest, workerPrefetchResult, 1));
                        map.unlock(str);
                        final HttpRequestTask httpRequestTask2 = (HttpRequestTask) aLambdaS119S1300000_47.l2;
                        final CpRequestServiceImpl cpRequestServiceImpl2 = (CpRequestServiceImpl) aLambdaS119S1300000_47.l3;
                        chainCertain = map.certain(new Function3<Flow, Pair<? extends PreTTRequestManager.PrefetchResult, ? extends BdpNetResponse>, Throwable, Pair<? extends PreTTRequestManager.PrefetchResult, ? extends BdpNetResponse>>() { // from class: com.bytedance.bdp.app.miniapp.business.net.contextservice.CpRequestServiceImpl$asyncRequest$2$takeResultCn$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Pair<? extends PreTTRequestManager.PrefetchResult, ? extends BdpNetResponse> invoke(Flow flow, Pair<? extends PreTTRequestManager.PrefetchResult, ? extends BdpNetResponse> pair, Throwable th) throws Throwable {
                                Flow certain = flow;
                                Pair<? extends PreTTRequestManager.PrefetchResult, ? extends BdpNetResponse> pair2 = pair;
                                Throwable th2 = th;
                                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                                if (Intrinsics.areEqual(httpRequestTask2.reqRuntimeType, "WORKER")) {
                                    CpRequestServiceImpl cpRequestServiceImpl3 = cpRequestServiceImpl2;
                                    HashSet<String> hashSet2 = cpRequestServiceImpl3.mWorkerPrefetchRequesting;
                                    String str2 = str;
                                    synchronized (hashSet2) {
                                        cpRequestServiceImpl3.mWorkerPrefetchRequesting.remove(str2);
                                    }
                                }
                                if (th2 == null) {
                                    Intrinsics.checkNotNull(pair2);
                                    return pair2;
                                }
                                throw th2;
                            }
                        });
                    }
                }
                return chainCertain.map(new ALambdaS3S1500100_47((CpRequestServiceImpl) aLambdaS119S1300000_47.l3, (C086Z) aLambdaS119S1300000_47.l1, (HttpRequestTask) aLambdaS119S1300000_47.l2, bdpNetRequestBuildRequest, c20304414Qd, jElapsedRealtime, aLambdaS119S1300000_47.s0, 0));
            }
            PreTTRequestManager.PrefetchResult prefetchResultTryPrefetchResult = ((CpRequestServiceImpl) aLambdaS119S1300000_47.l3).tryPrefetchResult(jElapsedRealtime, (HttpRequestTask) aLambdaS119S1300000_47.l2, bdpNetRequestBuildRequest);
            boolean zIsSuccess = prefetchResultTryPrefetchResult.getDetail().isSuccess();
            if (prefetchResultTryPrefetchResult.getResponse() != null && zIsSuccess) {
                bdpNetResponseExecuteNetRequest = prefetchResultTryPrefetchResult.getResponse();
            } else {
                bdpNetResponseExecuteNetRequest = ((CpRequestServiceImpl) aLambdaS119S1300000_47.l3).executeNetRequest((HttpRequestTask) aLambdaS119S1300000_47.l2, bdpNetRequestBuildRequest);
            }
            chainCertain = Chain.Companion.simple(TuplesKt.to(prefetchResultTryPrefetchResult, bdpNetResponseExecuteNetRequest));
            return chainCertain.map(new ALambdaS3S1500100_47((CpRequestServiceImpl) aLambdaS119S1300000_47.l3, (C086Z) aLambdaS119S1300000_47.l1, (HttpRequestTask) aLambdaS119S1300000_47.l2, bdpNetRequestBuildRequest, c20304414Qd, jElapsedRealtime, aLambdaS119S1300000_47.s0, 0));
        }
        throw new CancelEvent("task canceled");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS119S1300000_47 aLambdaS119S1300000_47, Object obj, Object obj2) {
        BufferedSource bufferedSourceSource;
        HashSet<Integer> hashSet;
        HashSet<Integer> hashSet2;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        long jCurrentTimeMillis = System.currentTimeMillis();
        WebImageCachePool webImageCachePool = WebImageCachePool.INSTANCE;
        boolean z = true;
        if (webImageCachePool.getUseTTNetOkHttp()) {
            IBdpHostNetCall iBdpHostNetCallNewCall = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).newCall(webImageCachePool.newRequestWithOk(aLambdaS119S1300000_47.s0, true, null));
            BdpHostResponse bdpHostResponseExecute = iBdpHostNetCallNewCall.execute();
            ((ImageReqRecord) aLambdaS119S1300000_47.l2).reqSuccess = Boolean.valueOf(bdpHostResponseExecute.isSuccessful());
            if (bdpHostResponseExecute.isSuccessful()) {
                ImageRecordCache imageRecordCache = (ImageRecordCache) aLambdaS119S1300000_47.l1;
                if (imageRecordCache != null && (hashSet2 = imageRecordCache.reqFinImgCacheUrlCode) != null) {
                    PreloadImageConfig preloadImageConfig = (PreloadImageConfig) aLambdaS119S1300000_47.l3;
                    synchronized (hashSet2) {
                        hashSet2.add(Integer.valueOf(preloadImageConfig.cacheUrl.hashCode()));
                    }
                }
                if (!bdpHostResponseExecute.getFromCache()) {
                    new EmptySinkHelper().readEmptySinkALL(bdpHostResponseExecute);
                } else {
                    ImageReqRecord imageReqRecord = (ImageReqRecord) aLambdaS119S1300000_47.l2;
                    imageReqRecord.hitCache = true;
                    imageReqRecord.hitCacheTTOkHttp = true;
                }
                BdpResponseBody body = bdpHostResponseExecute.getBody();
                if (body != null) {
                    body.safeClose();
                }
                iBdpHostNetCallNewCall.cancel();
            }
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadImage-tt-okhttp url:");
                sb.append(((PreloadImageConfig) aLambdaS119S1300000_47.l3).url);
                sb.append(" success fromCache:");
                sb.append(bdpHostResponseExecute.getFromCache());
                sb.append(" cost ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                BdpLogger.d("WebImageCachePool", StringBuilderCache.release(sb));
            }
            return Boolean.TRUE;
        }
        Request.Builder builder = new Request.Builder();
        builder.get();
        builder.url(((PreloadImageConfig) aLambdaS119S1300000_47.l3).url);
        builder.tag((PreloadImageConfig) aLambdaS119S1300000_47.l3);
        Response responseExecute = WebImageCachePool.getMClient().newCall(builder.build()).execute();
        ((ImageReqRecord) aLambdaS119S1300000_47.l2).reqSuccess = Boolean.valueOf(responseExecute.isSuccessful());
        if (responseExecute.isSuccessful()) {
            ImageRecordCache imageRecordCache2 = (ImageRecordCache) aLambdaS119S1300000_47.l1;
            if (imageRecordCache2 != null && (hashSet = imageRecordCache2.reqFinImgCacheUrlCode) != null) {
                PreloadImageConfig preloadImageConfig2 = (PreloadImageConfig) aLambdaS119S1300000_47.l3;
                synchronized (hashSet) {
                    hashSet.add(Integer.valueOf(preloadImageConfig2.cacheUrl.hashCode()));
                }
            }
            if (responseExecute.networkResponse() != null) {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody != null && (bufferedSourceSource = responseBodyBody.source()) != null) {
                    bufferedSourceSource.readAll(new EmptySink());
                }
            } else {
                ((ImageReqRecord) aLambdaS119S1300000_47.l2).hitCache = true;
            }
            Util.closeQuietly(responseExecute);
        }
        if (DebugUtil.DEBUG) {
            Object[] objArr = new Object[1];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("downloadImage url:");
            sb2.append(((PreloadImageConfig) aLambdaS119S1300000_47.l3).url);
            sb2.append(" success fromCache:");
            if (responseExecute.cacheResponse() == null) {
                z = false;
            }
            sb2.append(z);
            sb2.append(" cost ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            objArr[0] = StringBuilderCache.release(sb2);
            BdpLogger.d("WebImageCachePool", objArr);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1300000_47(String str, ImageReqRecord imageReqRecord, ImageRecordCache imageRecordCache, PreloadImageConfig preloadImageConfig, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = imageReqRecord;
        this.l1 = imageRecordCache;
        this.l3 = preloadImageConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1300000_47(CpRequestServiceImpl cpRequestServiceImpl, HttpRequestTask httpRequestTask, C086Z c086z, String str, int i) {
        super(2);
        this.$t = i;
        this.l3 = cpRequestServiceImpl;
        this.l2 = httpRequestTask;
        this.l1 = c086z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1300000_47(ApiInvokeInfo apiInvokeInfo, String str, CreateRequestTaskApiHandler createRequestTaskApiHandler, HttpRequestTask httpRequestTask, int i) {
        super(2);
        this.$t = i;
        this.l1 = apiInvokeInfo;
        this.s0 = str;
        this.l3 = createRequestTaskApiHandler;
        this.l2 = httpRequestTask;
    }
}
