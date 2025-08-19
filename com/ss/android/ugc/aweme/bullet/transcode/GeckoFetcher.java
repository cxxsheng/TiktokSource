package com.ss.android.ugc.aweme.bullet.transcode;

import X.C1532150pre;
import X.C2218181Bkz;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeGecko;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeRenderGecko;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GeckoFetcher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(266));

    public static final class Video {
        public static final String LIZ = VideoTranscodeGecko.LIZIZ();
        public static final String LIZIZ = VideoTranscodeGecko.LIZ();
        public static final String LIZJ;

        static {
            VideoTranscodeRenderGecko.LIZIZ();
            VideoTranscodeRenderGecko.LIZ();
            LIZJ = C2218181Bkz.LIZ();
            C2218181Bkz.LIZIZ();
        }

        public static void LIZ(Function2 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(callback, (Function2<? super Response, ? super String, Unit>) 73);
            Forest forest = (Forest) GeckoFetcher.LIZ.getValue();
            String str = LIZJ;
            RequestParams requestParams = new RequestParams(null, 1, null);
            requestParams.setChannel(LIZ);
            requestParams.setBundle(LIZIZ);
            RequestOperation requestOperationFetchResourceAsync = forest.fetchResourceAsync(str, requestParams, aLambdaS931S0100000_47);
            if (requestOperationFetchResourceAsync != null) {
                requestOperationFetchResourceAsync.execute();
            }
        }
    }

    public static final class Normal {
        public static final /* synthetic */ int LIZ = 0;

        /* JADX WARN: Multi-variable type inference failed */
        public static String LIZIZ() {
            T t2;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (C1532150pre.LJII()) {
                    t2 = "https://tosv.byted.org/obj/gecko-internal/1324/gecko/resource/search_web_optimization_common/common_script/dist/index.js";
                } else {
                    t2 = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/search_web_optimization_common/common_script/dist/index.js";
                }
                callResult.value = t2;
            }
            return (String) callScope.getCallResult().value;
        }

        public static void LIZ(Function2 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(callback, (Function2<? super Response, ? super String, Unit>) 71);
            Forest forest = (Forest) GeckoFetcher.LIZ.getValue();
            String strLIZIZ = LIZIZ();
            RequestParams requestParams = new RequestParams(null, 1, null);
            requestParams.setChannel("search_web_optimization_common");
            requestParams.setBundle("common_script/dist/index.js");
            RequestOperation requestOperationFetchResourceAsync = forest.fetchResourceAsync(strLIZIZ, requestParams, aLambdaS931S0100000_47);
            if (requestOperationFetchResourceAsync != null) {
                requestOperationFetchResourceAsync.execute();
            }
        }
    }

    public static final class Novel {
        public static final /* synthetic */ int LIZ = 0;

        /* JADX WARN: Multi-variable type inference failed */
        public static String LIZIZ() {
            T t2;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (C1532150pre.LJII()) {
                    t2 = "https://tosv.byted.org/obj/gecko-internal/1324/gecko/resource/search_web_optimization_novel/index.js";
                } else {
                    t2 = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/search_web_optimization_novel/index.js";
                }
                callResult.value = t2;
            }
            return (String) callScope.getCallResult().value;
        }

        public static void LIZ(Function2 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(callback, (Function2<? super Response, ? super String, Unit>) 72);
            Forest forest = (Forest) GeckoFetcher.LIZ.getValue();
            String strLIZIZ = LIZIZ();
            RequestParams requestParams = new RequestParams(null, 1, null);
            requestParams.setChannel("search_web_optimization_novel");
            requestParams.setBundle("index.js");
            RequestOperation requestOperationFetchResourceAsync = forest.fetchResourceAsync(strLIZIZ, requestParams, aLambdaS931S0100000_47);
            if (requestOperationFetchResourceAsync != null) {
                requestOperationFetchResourceAsync.execute();
            }
        }
    }
}
