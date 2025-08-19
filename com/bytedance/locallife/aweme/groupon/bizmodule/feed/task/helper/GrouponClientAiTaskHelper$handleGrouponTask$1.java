package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper;

import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponClientAiTaskHelper$handleGrouponTask$1", f = "GrouponClientAiTaskHelper.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class GrouponClientAiTaskHelper$handleGrouponTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ JSONObject $msg;
    public int label;
    public final /* synthetic */ GrouponClientAiTaskHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponClientAiTaskHelper$handleGrouponTask$1(GrouponClientAiTaskHelper grouponClientAiTaskHelper, JSONObject jSONObject, Continuation<? super GrouponClientAiTaskHelper$handleGrouponTask$1> continuation) {
        super(2, continuation);
        this.this$0 = grouponClientAiTaskHelper;
        this.$msg = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponClientAiTaskHelper$handleGrouponTask$1(this.this$0, this.$msg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            GrouponClientAiTaskHelper grouponClientAiTaskHelper = this.this$0;
            JSONObject jSONObject = this.$msg;
            this.label = 1;
            if (grouponClientAiTaskHelper.LIZJ(jSONObject, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
