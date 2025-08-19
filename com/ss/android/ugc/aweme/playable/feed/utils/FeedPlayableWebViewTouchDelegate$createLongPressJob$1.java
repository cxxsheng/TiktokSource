package com.ss.android.ugc.aweme.playable.feed.utils;

import X.C1556760qVL;
import X.C19I4;
import X.InterfaceC1556770qVM;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.utils.FeedPlayableWebViewTouchDelegate$createLongPressJob$1", f = "FeedPlayableWebViewTouchDelegate.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class FeedPlayableWebViewTouchDelegate$createLongPressJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1556770qVM $finalLongPressPanelCallback;
    public int label;
    public final /* synthetic */ C1556760qVL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayableWebViewTouchDelegate$createLongPressJob$1(C1556760qVL c1556760qVL, InterfaceC1556770qVM interfaceC1556770qVM, Continuation<? super FeedPlayableWebViewTouchDelegate$createLongPressJob$1> continuation) {
        super(2, continuation);
        this.this$0 = c1556760qVL;
        this.$finalLongPressPanelCallback = interfaceC1556770qVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPlayableWebViewTouchDelegate$createLongPressJob$1(this.this$0, this.$finalLongPressPanelCallback, continuation);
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
            long j = this.this$0.LJIIJJI;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$finalLongPressPanelCallback.LIZIZ(this.this$0.LIZIZ.hashCode());
        if (this.this$0.LJFF.invoke().booleanValue()) {
            C19I4.LIZ.LIZJ("long_press");
        } else {
            C19I4.LIZ.LIZIZ("long_press");
        }
        return Unit.INSTANCE;
    }
}
