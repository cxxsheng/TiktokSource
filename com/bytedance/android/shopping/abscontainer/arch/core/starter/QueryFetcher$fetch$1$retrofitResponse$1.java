package com.bytedance.android.shopping.abscontainer.arch.core.starter;

import X.C02MT;
import X.C356550Dre;
import X.C356560Drf;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.shopping.abscontainer.arch.platform.net.PlatformHttpRequestAPI;
import com.bytedance.retrofit2.SsResponse;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.arch.core.starter.QueryFetcher$fetch$1$retrofitResponse$1", f = "QueryFetcher.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_3}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class QueryFetcher$fetch$1$retrofitResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SsResponse<C02MT>>, Object> {
    public final /* synthetic */ Map<String, Object> $params;
    public int label;
    public final /* synthetic */ QueryFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueryFetcher$fetch$1$retrofitResponse$1(QueryFetcher queryFetcher, Map<String, ? extends Object> map, Continuation<? super QueryFetcher$fetch$1$retrofitResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = queryFetcher;
        this.$params = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QueryFetcher$fetch$1$retrofitResponse$1(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SsResponse<C02MT>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            PlatformHttpRequestAPI platformHttpRequestAPI = C356560Drf.LIZ;
            QueryMethod queryMethodLIZLLL = this.this$0.LIZ.LIZLLL();
            String strLIZJ = this.this$0.LIZ.LIZJ();
            Map<String, Object> map = this.$params;
            this.label = 1;
            int i2 = C356550Dre.LIZ[queryMethodLIZLLL.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    obj = C356560Drf.LIZ.post(strLIZJ, map, this);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                obj = C356560Drf.LIZ.get(strLIZJ, map, this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
