package com.ss.android.ugc.aweme.face2face.v2;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FFavoriteModel$getFavoriteList$1", f = "F2FFavoriteModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class F2FFavoriteModel$getFavoriteList$1 extends SuspendLambda implements Function2<FlowCollector<? super FeedItemList>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, String> $queryMap;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ F2FFavoriteModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FFavoriteModel$getFavoriteList$1(F2FFavoriteModel f2FFavoriteModel, Map<String, String> map, Continuation<? super F2FFavoriteModel$getFavoriteList$1> continuation) {
        super(2, continuation);
        this.this$0 = f2FFavoriteModel;
        this.$queryMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        F2FFavoriteModel$getFavoriteList$1 f2FFavoriteModel$getFavoriteList$1 = new F2FFavoriteModel$getFavoriteList$1(this.this$0, this.$queryMap, continuation);
        f2FFavoriteModel$getFavoriteList$1.L$0 = obj;
        return f2FFavoriteModel$getFavoriteList$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super FeedItemList> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = this.L$1;
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = obj3;
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            F2FFavoriteModel f2FFavoriteModel = this.this$0;
            FavoriteListApi favoriteListApi = (FavoriteListApi) f2FFavoriteModel.LIZ.getValue();
            Map<String, String> map = this.$queryMap;
            this.L$0 = flowCollector;
            this.L$1 = f2FFavoriteModel;
            this.label = 1;
            obj = favoriteListApi.fetchFavoriteList(map, this);
            obj2 = f2FFavoriteModel;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FeedItemList feedItemList = (FeedItemList) obj;
        obj2.getClass();
        if (feedItemList.status_code == 0) {
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (flowCollector.emit(feedItemList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        ApiServerException apiServerException = new ApiServerException(feedItemList.getStatusCode());
        apiServerException.setErrorMsg(feedItemList.getStatusMsg());
        apiServerException.setResponse(feedItemList);
        throw apiServerException;
    }
}
