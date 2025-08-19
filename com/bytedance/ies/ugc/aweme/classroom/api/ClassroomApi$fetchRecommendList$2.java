package com.bytedance.ies.ugc.aweme.classroom.api;

import com.bytedance.ies.ugc.aweme.classroom.api.BaseResponse;
import com.bytedance.ies.ugc.aweme.classroom.bean.RecommendListResponse;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi$fetchRecommendList$2", f = "ClassroomApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomApi$fetchRecommendList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ClassroomApiResponse<RecommendListResponse>>, Object> {
    public final /* synthetic */ RecommendListRequestParams $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomApi$fetchRecommendList$2(RecommendListRequestParams recommendListRequestParams, Continuation<? super ClassroomApi$fetchRecommendList$2> continuation) {
        super(2, continuation);
        this.$params = recommendListRequestParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClassroomApi$fetchRecommendList$2(this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ClassroomApiResponse<RecommendListResponse>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SsResponse<ClassroomApiResponse<RecommendListResponse>> ssResponseExecute = ClassroomApi.LIZIZ().fetchRecommendList(this.$params).execute();
            ClassroomApiResponse<RecommendListResponse> classroomApiResponseBody = ssResponseExecute.body();
            List<Header> listHeaders = ssResponseExecute.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
            Iterator<T> it = listHeaders.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Header) next).getName(), "x-tt-logid")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Header header = (Header) next;
            if (header != null) {
                BaseResponse.ServerTimeExtra serverTimeExtra = new BaseResponse.ServerTimeExtra();
                serverTimeExtra.setLogid(header.getValue());
                classroomApiResponseBody.setExtra(serverTimeExtra);
            }
            return classroomApiResponseBody;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
