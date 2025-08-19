package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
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

@DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine$dataChangedObserver$1$onDanmakuInvalid$1", f = "DanmakuEngine.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuEngine$dataChangedObserver$1$onDanmakuInvalid$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isHard;
    public final /* synthetic */ List<IDanmakuItem> $originList;
    public int label;
    public final /* synthetic */ DanmakuEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DanmakuEngine$dataChangedObserver$1$onDanmakuInvalid$1(DanmakuEngine danmakuEngine, List<? extends IDanmakuItem> list, boolean z, Continuation<? super DanmakuEngine$dataChangedObserver$1$onDanmakuInvalid$1> continuation) {
        super(2, continuation);
        this.this$0 = danmakuEngine;
        this.$originList = list;
        this.$isHard = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuEngine$dataChangedObserver$1$onDanmakuInvalid$1(this.this$0, this.$originList, this.$isHard, continuation);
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
            DanmakuEngine danmakuEngine = this.this$0;
            List<IDanmakuItem> list = this.$originList;
            boolean z = this.$isHard;
            this.label = 1;
            if (danmakuEngine.sourceChanged(list, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
