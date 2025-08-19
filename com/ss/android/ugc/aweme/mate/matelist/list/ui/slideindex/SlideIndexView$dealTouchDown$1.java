package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import X.C370730EYq;
import X.C370820EYz;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView$dealTouchDown$1", f = "SlideIndexView.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SlideIndexView$dealTouchDown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C370820EYz $touchSlideIndexEntity;
    public int label;
    public final /* synthetic */ SlideIndexView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideIndexView$dealTouchDown$1(SlideIndexView slideIndexView, C370820EYz c370820EYz, Continuation<? super SlideIndexView$dealTouchDown$1> continuation) {
        super(2, continuation);
        this.this$0 = slideIndexView;
        this.$touchSlideIndexEntity = c370820EYz;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SlideIndexView$dealTouchDown$1(this.this$0, this.$touchSlideIndexEntity, continuation);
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
            MutableStateFlow<C370730EYq> mutableStateFlow = this.this$0.d;
            C370730EYq c370730EYq = new C370730EYq(this.$touchSlideIndexEntity, true);
            this.label = 1;
            if (mutableStateFlow.emit(c370730EYq, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
