package com.ss.android.ugc.aweme.c2recommend.service.preloadtask;

import X.C0G9N;
import com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2CustomDiskCacheEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.service.preloadtask.C2RecPreloadApiSaveDiskTask$preload$1", f = "C2RecPreloadApiSaveDiskTask.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class C2RecPreloadApiSaveDiskTask$preload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FeedItemList $feedList;
    public int label;
    public final /* synthetic */ C2RecPreloadApiSaveDiskTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecPreloadApiSaveDiskTask$preload$1(C2RecPreloadApiSaveDiskTask c2RecPreloadApiSaveDiskTask, FeedItemList feedItemList, Continuation<? super C2RecPreloadApiSaveDiskTask$preload$1> continuation) {
        super(2, continuation);
        this.this$0 = c2RecPreloadApiSaveDiskTask;
        this.$feedList = feedItemList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2RecPreloadApiSaveDiskTask$preload$1(this.this$0, this.$feedList, continuation);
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
            C0G9N c0g9n = (C0G9N) this.this$0.LIZLLL.getValue();
            if (c0g9n != null) {
                List<Aweme> items = this.$feedList.getItems();
                Intrinsics.checkNotNull(items);
                Deferred<C2CustomDiskCacheEvent> deferredLIZIZ = c0g9n.LIZIZ("homepage_square", items);
                if (deferredLIZIZ != null) {
                    this.label = 1;
                    if (deferredLIZIZ.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
