package com.bytedance.kmp.live.commonui.feed;

import X.AnonymousClass0974;
import com.bytedance.kmp.live.commonui.feed.utils.UtilKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.FlexStatusViewKt$FlexStatusView$3$1", f = "FlexStatusView.kt", i = {}, l = {94, 94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FlexStatusViewKt$FlexStatusView$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnonymousClass0974<Integer> $marginTop$delegate;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexStatusViewKt$FlexStatusView$3$1(AnonymousClass0974<Integer> anonymousClass0974, Continuation<? super FlexStatusViewKt$FlexStatusView$3$1> continuation) {
        super(2, continuation);
        this.$marginTop$delegate = anonymousClass0974;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlexStatusViewKt$FlexStatusView$3$1(this.$marginTop$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnonymousClass0974<Integer> anonymousClass0974;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    anonymousClass0974 = (AnonymousClass0974) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    anonymousClass0974.setValue(Integer.valueOf(((Number) obj).intValue()));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anonymousClass0974 = (AnonymousClass0974) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            anonymousClass0974 = this.$marginTop$delegate;
            this.L$0 = anonymousClass0974;
            this.label = 1;
            obj = UtilKt.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iDoubleValue = (int) (((Number) obj).doubleValue() * 0.2d);
        this.L$0 = anonymousClass0974;
        this.label = 2;
        obj = UtilKt.LIZIZ(iDoubleValue, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        anonymousClass0974.setValue(Integer.valueOf(((Number) obj).intValue()));
        return Unit.INSTANCE;
    }
}
