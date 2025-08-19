package com.bytedance.android.shopping.mall.feed.opt;

import X.C587160Mtj;
import X.C587720Mud;
import X.C589700Mxp;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS36S2100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.mall.feed.opt.ECMallSaasPrefetchService$startPrefetch$scope$1", f = "ECMallSaasPrefetchService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ECMallSaasPrefetchService$startPrefetch$scope$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C587720Mud $extraParams;
    public final /* synthetic */ String $fetchId;
    public final /* synthetic */ String $schema;
    public int label;
    public final /* synthetic */ ECMallSaasPrefetchService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallSaasPrefetchService$startPrefetch$scope$1(ECMallSaasPrefetchService eCMallSaasPrefetchService, String str, String str2, C587720Mud c587720Mud, Continuation<? super ECMallSaasPrefetchService$startPrefetch$scope$1> continuation) {
        super(2, continuation);
        this.this$0 = eCMallSaasPrefetchService;
        this.$fetchId = str;
        this.$schema = str2;
        this.$extraParams = c587720Mud;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECMallSaasPrefetchService$startPrefetch$scope$1(this.this$0, this.$fetchId, this.$schema, this.$extraParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Forest liveForest;
        String strLJIIJJI;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final ECMallSaasPrefetchService eCMallSaasPrefetchService = this.this$0;
            final String uuid = this.$fetchId;
            String str = this.$schema;
            C587720Mud c587720Mud = this.$extraParams;
            try {
                eCMallSaasPrefetchService.LIZJ.remove(uuid);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (str != null && (strLJIIJJI = C589700Mxp.LJIIJJI(str)) != null) {
                    Uri uri = Uri.parse(strLJIIJJI);
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                    for (String str2 : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str2);
                        if (queryParameter != null) {
                            linkedHashMap.put(str2, queryParameter);
                        }
                    }
                }
                ECMallSaasPrefetchService.LIZJ(c587720Mud.LIZ, linkedHashMap);
                SaasHomepagePrefetch saasHomepagePrefetch = new SaasHomepagePrefetch(new C587160Mtj(c587720Mud.LIZ, linkedHashMap));
                eCMallSaasPrefetchService.LIZJ.put(uuid, saasHomepagePrefetch);
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                String strLJ = NativeMallGeckoHelper.LIZ.LJ(saasHomepagePrefetch.LIZ.LIZ);
                if (strLJ.length() != 0 && (liveForest = HybridForestLoader.INSTANCE.getLiveForest()) != null) {
                    liveForest.fetchResourceAsync(strLJ, new RequestParams(null, 1, null), new ALambdaS36S2100000_14(saasHomepagePrefetch, uuid, str, 3));
                }
                Double d = eCMallSaasPrefetchService.LIZ.get(c587720Mud.LIZ);
                if (d != null) {
                    long jDoubleValue = (long) d.doubleValue();
                    if (jDoubleValue > 0) {
                        eCMallSaasPrefetchService.LIZIZ.postDelayed(new Runnable() { // from class: X.0MvZ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                eCMallSaasPrefetchService.LIZJ.remove(uuid);
                            }
                        }, jDoubleValue);
                    }
                }
                Result.m1866constructorimpl(saasHomepagePrefetch);
                obj2 = saasHomepagePrefetch;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.op.ECMallSaasPrefetchService$startPrefetch$scope$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj2 = objCreateFailure;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj2);
            if (thM1869exceptionOrNullimpl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
