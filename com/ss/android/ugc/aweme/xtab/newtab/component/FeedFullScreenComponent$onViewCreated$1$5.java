package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C932530aGW;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.FeedFullScreenComponent$onViewCreated$1$5", f = "FeedFullScreenComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FeedFullScreenComponent$onViewCreated$1$5 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ FeedFullScreenComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFullScreenComponent$onViewCreated$1$5(FeedFullScreenComponent feedFullScreenComponent, Continuation<? super FeedFullScreenComponent$onViewCreated$1$5> continuation) {
        super(2, continuation);
        this.this$0 = feedFullScreenComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedFullScreenComponent$onViewCreated$1$5 feedFullScreenComponent$onViewCreated$1$5 = new FeedFullScreenComponent$onViewCreated$1$5(this.this$0, continuation);
        feedFullScreenComponent$onViewCreated$1$5.Z$0 = ((Boolean) obj).booleanValue();
        return feedFullScreenComponent$onViewCreated$1$5;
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
            boolean z = this.Z$0;
            FeedFullScreenComponent feedFullScreenComponent = this.this$0;
            feedFullScreenComponent.h = z;
            String str = feedFullScreenComponent.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeStateProperty isFeedLoaded ");
            sb.append(this.this$0.h);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
