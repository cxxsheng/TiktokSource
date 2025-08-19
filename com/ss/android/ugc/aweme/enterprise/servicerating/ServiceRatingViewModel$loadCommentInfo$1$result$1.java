package com.ss.android.ugc.aweme.enterprise.servicerating;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingViewModel$loadCommentInfo$1$result$1", f = "ServiceRatingViewModel.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ServiceRatingViewModel$loadCommentInfo$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ServiceRatingDataModel>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ String $componentId;
    public final /* synthetic */ int $currentCursor;
    public int label;
    public final /* synthetic */ ServiceRatingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceRatingViewModel$loadCommentInfo$1$result$1(ServiceRatingViewModel serviceRatingViewModel, String str, int i, String str2, Continuation<? super ServiceRatingViewModel$loadCommentInfo$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = serviceRatingViewModel;
        this.$aid = str;
        this.$currentCursor = i;
        this.$componentId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceRatingViewModel$loadCommentInfo$1$result$1(this.this$0, this.$aid, this.$currentCursor, this.$componentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ServiceRatingDataModel> continuation) {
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
            String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), CollectionsKt__CollectionsJVMKt.listOf(Boxing.boxInt(3)));
            ServiceRatingApi serviceRatingApi = (ServiceRatingApi) this.this$0.a.getValue();
            String str = this.$aid;
            int i2 = this.$currentCursor;
            String str2 = this.$componentId;
            Intrinsics.checkNotNull(json);
            this.label = 1;
            obj = serviceRatingApi.getCommentInfo(str, i2, 5, str2, 3, json, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
