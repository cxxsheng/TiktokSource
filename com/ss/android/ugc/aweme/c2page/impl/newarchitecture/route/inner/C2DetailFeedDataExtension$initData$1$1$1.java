package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension$initData$1$1$1", f = "C2DetailFeedDataExtension.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class C2DetailFeedDataExtension$initData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2DetailFeedDataExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2DetailFeedDataExtension$initData$1$1$1(C2DetailFeedDataExtension c2DetailFeedDataExtension, Continuation<? super C2DetailFeedDataExtension$initData$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c2DetailFeedDataExtension;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2DetailFeedDataExtension$initData$1$1$1(this.this$0, continuation);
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
            C2DetailFeedDataExtension c2DetailFeedDataExtension = this.this$0;
            c2DetailFeedDataExtension.hasMore = true;
            MutableSharedFlow<List<Aweme>> mutableSharedFlow = c2DetailFeedDataExtension.loadMoreResult;
            List<Aweme> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            this.label = 1;
            if (mutableSharedFlow.emit(listEmptyList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
