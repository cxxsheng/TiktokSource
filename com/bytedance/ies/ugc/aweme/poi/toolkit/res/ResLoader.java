package com.bytedance.ies.ugc.aweme.poi.toolkit.res;

import X.C1002310c54;
import X.C1528330plU;
import X.C1528750pmA;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS55S0210000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ResLoader {
    public final String LIZ;
    public final String LIZIZ;
    public RequestOperation LIZJ;

    public final Response LIZ() {
        boolean z;
        if (this.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        Response responseExecute = null;
        if (z) {
            return null;
        }
        Forest forestLIZ = C1528750pmA.LIZ.LIZ();
        if (forestLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(this.LIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            RequestParams requestParams = new RequestParams(null, 1, null);
            requestParams.setDisableCdn(true);
            requestParams.setDisableBuiltin(true);
            requestParams.setDisableOffline(false);
            requestParams.setWaitGeckoUpdate(false);
            requestParams.setCheckGeckoFileAvailable(false);
            RequestOperation requestOperationCreateSyncRequest = forestLIZ.createSyncRequest(strRelease, requestParams);
            if (requestOperationCreateSyncRequest != null) {
                responseExecute = requestOperationCreateSyncRequest.execute();
            }
        }
        LJ(responseExecute, this.LIZIZ);
        return responseExecute;
    }

    public final void LIZIZ(Function1<? super Response, Unit> callback) {
        Forest forestLIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZJ == null && (forestLIZ = C1528750pmA.LIZ.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(this.LIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            RequestParams requestParams = new RequestParams(null, 1, null);
            requestParams.setDisableCdn(true);
            requestParams.setDisableBuiltin(true);
            requestParams.setDisableOffline(false);
            requestParams.setWaitGeckoUpdate(false);
            requestParams.LJI = true;
            requestParams.setCheckGeckoFileAvailable(false);
            forestLIZ.fetchResourceAsync(strRelease, requestParams, new ALambdaS504S0200000_31(this, (ResLoader) callback, (Function1<? super Response, Unit>) 46));
        }
    }

    public ResLoader(String cdnUrl, String resPath) {
        Intrinsics.checkNotNullParameter(cdnUrl, "cdnUrl");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.LIZ = cdnUrl;
        this.LIZIZ = resPath;
    }

    public final void LIZJ(final Function1 callback, final boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZJ != null) {
            return;
        }
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.bytedance.ies.ugc.aweme.poi.toolkit.res.ResLoader$loadAsync$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ResLoader resLoader = this.a;
                Forest forestLIZ = C1528750pmA.LIZ.LIZ();
                RequestOperation requestOperationFetchResourceAsync = null;
                if (forestLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.a.LIZ);
                    sb.append(this.a.LIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    this.a.getClass();
                    RequestParams requestParams = new RequestParams(null, 1, null);
                    requestParams.setDisableBuiltin(true);
                    requestParams.setLoadRetryTimes(3);
                    requestParams.setEnableCDNCache(Boolean.TRUE);
                    requestOperationFetchResourceAsync = forestLIZ.fetchResourceAsync(strRelease, requestParams, new ALambdaS55S0210000_31(this.a, z, callback, 0));
                }
                resLoader.LIZJ = requestOperationFetchResourceAsync;
            }
        });
    }

    public static void LIZLLL(ResLoader resLoader, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Forest forestLIZ = C1528750pmA.LIZ.LIZ();
        if (forestLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(resLoader.LIZ);
            sb.append(resLoader.LIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            RequestParams requestParams = new RequestParams(null, 1, null);
            requestParams.setDisableCdn(true);
            requestParams.setDisableBuiltin(true);
            requestParams.setDisableOffline(false);
            requestParams.setWaitGeckoUpdate(false);
            requestParams.setCheckGeckoFileAvailable(false);
            requestParams.setEnableMemoryCache(Boolean.TRUE);
            requestParams.LIZLLL = true;
            forestLIZ.fetchResourceAsync(strRelease, requestParams, new ALambdaS55S0210000_31(resLoader, false, callback, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public static void LJ(Response response, String resName) {
        ?? r3;
        long version;
        ResourceFrom from;
        int i;
        String str;
        if (response != null) {
            boolean zIsSucceed = response.isSucceed();
            version = response.getVersion();
            r3 = zIsSucceed;
        } else {
            r3 = 0;
            version = -1;
        }
        ResourceFrom from2 = null;
        if (response != null) {
            from = response.getFrom();
        } else {
            from = null;
        }
        if (from == ResourceFrom.MEMORY) {
            from2 = response.getOriginFrom();
        } else if (response != null) {
            from2 = response.getFrom();
        }
        Intrinsics.checkNotNullParameter(resName, "resName");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("res_name", resName);
        pairArr[1] = TuplesKt.to("result", String.valueOf((int) r3));
        pairArr[2] = TuplesKt.to("gecko_id", String.valueOf(version));
        if (from2 == null) {
            i = -1;
        } else {
            i = C1528330plU.LIZ[from2.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "memory";
                    }
                } else {
                    str = "cdn";
                }
            } else {
                str = "builtin";
            }
        } else {
            str = "gecko";
        }
        pairArr[3] = TuplesKt.to("type", str);
        C1002310c54.LIZJ("poi_local_res_load_result", MapsKt__MapsKt.hashMapOf(pairArr));
    }
}
