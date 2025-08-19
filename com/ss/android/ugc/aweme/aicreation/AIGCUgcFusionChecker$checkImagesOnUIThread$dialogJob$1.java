package com.ss.android.ugc.aweme.aicreation;

import X.InterfaceC679930Qey;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker$checkImagesOnUIThread$dialogJob$1", f = "AIGCUgcFusionChecker.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AIGCUgcFusionChecker$checkImagesOnUIThread$dialogJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $needLoading;
    public final /* synthetic */ InterfaceC679930Qey $uploadingProgressDialog;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionChecker$checkImagesOnUIThread$dialogJob$1(boolean z, InterfaceC679930Qey interfaceC679930Qey, Continuation<? super AIGCUgcFusionChecker$checkImagesOnUIThread$dialogJob$1> continuation) {
        super(2, continuation);
        this.$needLoading = z;
        this.$uploadingProgressDialog = interfaceC679930Qey;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionChecker$checkImagesOnUIThread$dialogJob$1(this.$needLoading, this.$uploadingProgressDialog, continuation);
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
            if (this.$needLoading) {
                this.label = 1;
                if (DelayKt.delay(800L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        this.$uploadingProgressDialog.show();
        this.$uploadingProgressDialog.T1(5);
        return Unit.INSTANCE;
    }
}
