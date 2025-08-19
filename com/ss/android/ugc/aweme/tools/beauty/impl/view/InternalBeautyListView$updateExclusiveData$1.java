package com.ss.android.ugc.aweme.tools.beauty.impl.view;

import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView$updateExclusiveData$1", f = "InternalBeautyListView.kt", i = {}, l = {459}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class InternalBeautyListView$updateExclusiveData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InternalBeautyListView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalBeautyListView$updateExclusiveData$1(InternalBeautyListView internalBeautyListView, Continuation<? super InternalBeautyListView$updateExclusiveData$1> continuation) {
        super(2, continuation);
        this.this$0 = internalBeautyListView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InternalBeautyListView$updateExclusiveData$1 internalBeautyListView$updateExclusiveData$1 = new InternalBeautyListView$updateExclusiveData$1(this.this$0, continuation);
        internalBeautyListView$updateExclusiveData$1.L$0 = obj;
        return internalBeautyListView$updateExclusiveData$1;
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
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InternalBeautyListView$updateExclusiveData$1$check$1(this.this$0, null), 2, null);
            this.label = 1;
            if (deferredAsync$default.await(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InternalBeautyListView internalBeautyListView = this.this$0;
        if (internalBeautyListView.LJIILJJIL) {
            internalBeautyListView.LJIIZILJ.notifyDataSetChanged();
        } else {
            internalBeautyListView.LJIIJ().notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }
}
