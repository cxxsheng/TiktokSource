package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate;

import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$onResume$2$result$1", f = "PublishTitleTemplateComponent.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PublishTitleTemplateComponent$onResume$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends Float>>, Object> {
    public int label;
    public final /* synthetic */ PublishTitleTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishTitleTemplateComponent$onResume$2$result$1(PublishTitleTemplateComponent publishTitleTemplateComponent, Continuation<? super PublishTitleTemplateComponent$onResume$2$result$1> continuation) {
        super(2, continuation);
        this.this$0 = publishTitleTemplateComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishTitleTemplateComponent$onResume$2$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends Float>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<String, Float>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, Float>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws UnsupportedBranchException {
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
            PublishTitleTemplateComponent publishTitleTemplateComponent = this.this$0;
            this.label = 1;
            obj = publishTitleTemplateComponent.t0(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
