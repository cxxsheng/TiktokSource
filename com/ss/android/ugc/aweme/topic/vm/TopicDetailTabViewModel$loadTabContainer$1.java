package com.ss.android.ugc.aweme.topic.vm;

import X.C898510Z6o;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.topic.network.api.TopicApi;
import com.ss.android.ugc.aweme.topic.network.request.TabContainerRequest;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.topic.vm.TopicDetailTabViewModel$loadTabContainer$1", f = "TopicDetailTabViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes15.dex */
public final class TopicDetailTabViewModel$loadTabContainer$1 extends SuspendLambda implements Function1<Continuation<? super C898510Z6o>, Object> {
    public final /* synthetic */ String $labelName;
    public final /* synthetic */ TabContainerRequest $request;
    public int label;
    public final /* synthetic */ TopicDetailTabViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicDetailTabViewModel$loadTabContainer$1(TopicDetailTabViewModel topicDetailTabViewModel, TabContainerRequest tabContainerRequest, String str, Continuation<? super TopicDetailTabViewModel$loadTabContainer$1> continuation) {
        super(1, continuation);
        this.this$0 = topicDetailTabViewModel;
        this.$request = tabContainerRequest;
        this.$labelName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TopicDetailTabViewModel$loadTabContainer$1(this.this$0, this.$request, this.$labelName, continuation);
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
            TopicDetailTabViewModel topicDetailTabViewModel = this.this$0;
            TabContainerRequest tabContainerRequest = this.$request;
            topicDetailTabViewModel.getClass();
            Map<String, String> mapCl1 = TopicDetailTabViewModel.cl1(tabContainerRequest);
            Object value = this.this$0.c.getValue();
            this.label = 1;
            value.getClass();
            Object value2 = TopicApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            obj = ((TopicApi.RealApi) value2).loadTabContainer(mapCl1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C898510Z6o c898510Z6o = (C898510Z6o) obj;
        if (c898510Z6o != null) {
            c898510Z6o.LJIIL();
            String str = this.$labelName;
            int iHashCode = str.hashCode();
            if (iHashCode != -80148248) {
                if (iHashCode != 103501) {
                    if (iHashCode == 108960 && str.equals("new")) {
                        ((LiveData) this.this$0.g.getValue()).setValue(c898510Z6o);
                    }
                } else if (str.equals("hot")) {
                    ((LiveData) this.this$0.h.getValue()).setValue(c898510Z6o);
                    return c898510Z6o;
                }
            } else if (str.equals("general")) {
                ((LiveData) this.this$0.f.getValue()).setValue(c898510Z6o);
                return c898510Z6o;
            }
        }
        return c898510Z6o;
    }
}
