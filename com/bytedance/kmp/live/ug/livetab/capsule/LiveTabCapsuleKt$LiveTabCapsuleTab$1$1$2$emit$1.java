package com.bytedance.kmp.live.ug.livetab.capsule;

import com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$1$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$1$1$2", f = "LiveTabCapsule.kt", i = {0, 0}, l = {143}, m = "emit", n = {"this", "itemStatus"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class LiveTabCapsuleKt$LiveTabCapsuleTab$1$1$2$emit$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LiveTabCapsuleKt$LiveTabCapsuleTab$1$1.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiveTabCapsuleKt$LiveTabCapsuleTab$1$1$2$emit$1(LiveTabCapsuleKt$LiveTabCapsuleTab$1$1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super LiveTabCapsuleKt$LiveTabCapsuleTab$1$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
