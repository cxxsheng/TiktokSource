package com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod;

import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader$performOnlyCoverPreload$1", f = "C2FeedPreloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class C2FeedPreloader$performOnlyCoverPreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $lastVisible;
    public final /* synthetic */ List<C2Model> $list;
    public int label;
    public final /* synthetic */ C2FeedPreloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2FeedPreloader$performOnlyCoverPreload$1(C2FeedPreloader c2FeedPreloader, List<? extends C2Model> list, int i, Continuation<? super C2FeedPreloader$performOnlyCoverPreload$1> continuation) {
        super(2, continuation);
        this.this$0 = c2FeedPreloader;
        this.$list = list;
        this.$lastVisible = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2FeedPreloader$performOnlyCoverPreload$1(this.this$0, this.$list, this.$lastVisible, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2FeedPreloader c2FeedPreloader = this.this$0;
            List<C2Model> list = this.$list;
            int i = this.$lastVisible;
            int size = list.size();
            c2FeedPreloader.getClass();
            this.this$0.LJIIIZ(C2FeedPreloader.LJIJ(i, size, list));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
