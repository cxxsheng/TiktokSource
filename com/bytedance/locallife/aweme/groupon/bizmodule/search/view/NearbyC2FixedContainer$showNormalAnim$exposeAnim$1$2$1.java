package com.bytedance.locallife.aweme.groupon.bizmodule.search.view;

import X.C990600bmB;
import android.animation.ValueAnimator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.search.view.NearbyC2FixedContainer$showNormalAnim$exposeAnim$1$2$1", f = "NearbyC2FixedContainer.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class NearbyC2FixedContainer$showNormalAnim$exposeAnim$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ValueAnimator $hideAnim;
    public int label;
    public final /* synthetic */ C990600bmB this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2FixedContainer$showNormalAnim$exposeAnim$1$2$1(ValueAnimator valueAnimator, C990600bmB c990600bmB, Continuation<? super NearbyC2FixedContainer$showNormalAnim$exposeAnim$1$2$1> continuation) {
        super(2, continuation);
        this.$hideAnim = valueAnimator;
        this.this$0 = c990600bmB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2FixedContainer$showNormalAnim$exposeAnim$1$2$1(this.$hideAnim, this.this$0, continuation);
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
            this.label = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$hideAnim.start();
        this.this$0.f2770t = null;
        return Unit.INSTANCE;
    }
}
