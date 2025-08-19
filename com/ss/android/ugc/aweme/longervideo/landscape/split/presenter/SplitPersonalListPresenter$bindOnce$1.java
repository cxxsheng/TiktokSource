package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitPersonalListPresenter$bindOnce$1", f = "SplitPersonalListPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SplitPersonalListPresenter$bindOnce$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ SplitPersonalListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitPersonalListPresenter$bindOnce$1(SplitPersonalListPresenter splitPersonalListPresenter, Continuation<? super SplitPersonalListPresenter$bindOnce$1> continuation) {
        super(2, continuation);
        this.this$0 = splitPersonalListPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplitPersonalListPresenter$bindOnce$1 splitPersonalListPresenter$bindOnce$1 = new SplitPersonalListPresenter$bindOnce$1(this.this$0, continuation);
        splitPersonalListPresenter$bindOnce$1.Z$0 = ((Boolean) obj).booleanValue();
        return splitPersonalListPresenter$bindOnce$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0) {
                this.this$0.getView().setVisibility(8);
            } else {
                this.this$0.getView().setVisibility(0);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
