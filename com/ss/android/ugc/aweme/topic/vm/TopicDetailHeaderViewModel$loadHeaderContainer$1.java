package com.ss.android.ugc.aweme.topic.vm;

import X.C898510Z6o;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.topic.network.api.TopicApi;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.topic.vm.TopicDetailHeaderViewModel$loadHeaderContainer$1", f = "TopicDetailHeaderViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_BRAKE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes15.dex */
public final class TopicDetailHeaderViewModel$loadHeaderContainer$1 extends SuspendLambda implements Function1<Continuation<? super C898510Z6o>, Object> {
    public final /* synthetic */ Map<String, String> $params;
    public int label;
    public final /* synthetic */ TopicDetailHeaderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicDetailHeaderViewModel$loadHeaderContainer$1(TopicDetailHeaderViewModel topicDetailHeaderViewModel, Map<String, String> map, Continuation<? super TopicDetailHeaderViewModel$loadHeaderContainer$1> continuation) {
        super(1, continuation);
        this.this$0 = topicDetailHeaderViewModel;
        this.$params = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TopicDetailHeaderViewModel$loadHeaderContainer$1(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C898510Z6o> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            Object value = this.this$0.c.getValue();
            Map<String, String> map = this.$params;
            this.label = 1;
            value.getClass();
            Object value2 = TopicApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            obj = ((TopicApi.RealApi) value2).loadHeaderContainer(map, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj != null) {
            ((LiveData) this.this$0.f.getValue()).setValue(obj);
        }
        return obj;
    }
}
