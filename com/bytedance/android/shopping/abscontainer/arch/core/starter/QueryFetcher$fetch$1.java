package com.bytedance.android.shopping.abscontainer.arch.core.starter;

import X.C02MT;
import X.C355940Dqf;
import X.C356100Dqv;
import X.C356880DsB;
import X.C357760Dtb;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.abscontainer.arch.core.data.ResponseType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.ttnet.http.HttpRequestInfo;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.arch.core.starter.QueryFetcher$fetch$1", f = "QueryFetcher.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class QueryFetcher$fetch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C356100Dqv, Unit> $failureCallback;
    public final /* synthetic */ Function1<C355940Dqf, Unit> $successCallback;
    public int label;
    public final /* synthetic */ QueryFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public QueryFetcher$fetch$1(QueryFetcher queryFetcher, Function1<? super C355940Dqf, Unit> function1, Function1<? super C356100Dqv, Unit> function12, Continuation<? super QueryFetcher$fetch$1> continuation) {
        super(2, continuation);
        this.this$0 = queryFetcher;
        this.$successCallback = function1;
        this.$failureCallback = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QueryFetcher$fetch$1(this.this$0, this.$successCallback, this.$failureCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpRequestInfo httpRequestInfo;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C356880DsB c356880DsB = this.this$0.LIZIZ.LIZ;
                if (c356880DsB.LJ == null) {
                    c356880DsB.LJ = Boxing.boxLong(System.currentTimeMillis());
                }
                Map<String, Object> mapLIZ = this.this$0.LIZ.LIZ();
                C356880DsB c356880DsB2 = this.this$0.LIZIZ.LIZ;
                if (c356880DsB2.LJFF == null) {
                    c356880DsB2.LJFF = Boxing.boxLong(System.currentTimeMillis());
                }
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                QueryFetcher$fetch$1$retrofitResponse$1 queryFetcher$fetch$1$retrofitResponse$1 = new QueryFetcher$fetch$1$retrofitResponse$1(this.this$0, mapLIZ, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, queryFetcher$fetch$1$retrofitResponse$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SsResponse ssResponse = (SsResponse) obj;
            C02MT c02mt = (C02MT) ssResponse.body();
            QueryFetcher queryFetcher = this.this$0;
            Intrinsics.checkNotNull(c02mt);
            queryFetcher.getClass();
            Integer numLIZ = c02mt.LIZ();
            if (numLIZ == null || numLIZ.intValue() != 0 || c02mt.LJ() == null) {
                z = false;
            }
            if (z) {
                C355940Dqf c355940Dqf = new C355940Dqf(c02mt, C357760Dtb.LIZ(ssResponse), ResponseType.QUERY);
                Object extraInfo = ssResponse.raw().getExtraInfo();
                if (extraInfo instanceof HttpRequestInfo) {
                    httpRequestInfo = (HttpRequestInfo) extraInfo;
                } else {
                    httpRequestInfo = null;
                }
                c355940Dqf.LIZJ = httpRequestInfo;
                this.$successCallback.invoke(c355940Dqf);
            } else {
                C357760Dtb.LIZ(ssResponse);
                this.$failureCallback.invoke(new C356100Dqv(c02mt, ResponseType.QUERY));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.abscontainer.arc.co.sta17.QueryFetcher$fetch$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.$failureCallback.invoke(new C356100Dqv(null, ResponseType.QUERY));
        }
        return Unit.INSTANCE;
    }
}
