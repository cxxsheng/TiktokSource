package com.ss.android.ugc.aweme.lvideo.theater.repository.sub;

import X.C09I3;
import X.C09I5;
import X.C2388009Hf;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendResp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.sub.RecommendRepository$getRecommend$1", f = "RecommendRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RecommendRepository$getRecommend$1 extends SuspendLambda implements Function2<C09I5<? extends RecommendResp>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LoadType $loadType;
    public final /* synthetic */ long $startTimeMills;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C09I3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendRepository$getRecommend$1(long j, LoadType loadType, C09I3 c09i3, Continuation<? super RecommendRepository$getRecommend$1> continuation) {
        super(2, continuation);
        this.$startTimeMills = j;
        this.$loadType = loadType;
        this.this$0 = c09i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendRepository$getRecommend$1 recommendRepository$getRecommend$1 = new RecommendRepository$getRecommend$1(this.$startTimeMills, this.$loadType, this.this$0, continuation);
        recommendRepository$getRecommend$1.L$0 = obj;
        return recommendRepository$getRecommend$1;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(C09I5<RecommendResp> c09i5, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c09i5, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(C09I5<? extends RecommendResp> c09i5, Continuation<? super Unit> continuation) {
        return invoke2((C09I5<RecommendResp>) c09i5, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C09I5 c09i5 = (C09I5) this.L$0;
            LVTBaseResponse lVTBaseResponse = (LVTBaseResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(c09i5);
            com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZLLL(c09i5);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTimeMills;
            if (this.$loadType == LoadType.REFRESH) {
                i = 1;
            } else {
                i = 2;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("loop", this.this$0.LJ);
            C2388009Hf.LJ("lvideo_recommend_load_result", lVTBaseResponse, jCurrentTimeMillis, i, jSONObject);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
