package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.InterfaceC679930Qey;
import X.InterfaceC683340QkT;
import android.app.Activity;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$safeResult$6", f = "MemoriesPublishServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MemoriesPublishServiceImpl$toPublishMemories$1$safeResult$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC683340QkT>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ AtomicBoolean $cancelTag;
    public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $dialog;
    public int label;
    public final /* synthetic */ MemoriesPublishServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesPublishServiceImpl$toPublishMemories$1$safeResult$6(Activity activity, MemoriesPublishServiceImpl memoriesPublishServiceImpl, AtomicBoolean atomicBoolean, Ref.ObjectRef<InterfaceC679930Qey> objectRef, Continuation<? super MemoriesPublishServiceImpl$toPublishMemories$1$safeResult$6> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.this$0 = memoriesPublishServiceImpl;
        this.$cancelTag = atomicBoolean;
        this.$dialog = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesPublishServiceImpl$toPublishMemories$1$safeResult$6(this.$activity, this.this$0, this.$cancelTag, this.$dialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC683340QkT> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MemoriesPublishServiceImpl.AnonymousClass1.invokeSuspend$dismissDialog(this.this$0, this.$cancelTag, this.$activity, this.$dialog);
            return CreativeStyleToastFactory.LIZJ(this.$activity, "所有资源下载失败");
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
