package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.layer.IDanmakuRetainer;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine$addDanmaku$1$3", f = "DanmakuEngine.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuEngine$addDanmaku$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<Integer, IDanmakuItem> $bounds;
    public final /* synthetic */ IDanmakuItem $danmaku;
    public final /* synthetic */ long $reTypesetBegin;
    public final /* synthetic */ long $reTypesetEnd;
    public int label;
    public final /* synthetic */ DanmakuEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuEngine$addDanmaku$1$3(DanmakuEngine danmakuEngine, long j, long j2, Map<Integer, IDanmakuItem> map, IDanmakuItem iDanmakuItem, Continuation<? super DanmakuEngine$addDanmaku$1$3> continuation) {
        super(2, continuation);
        this.this$0 = danmakuEngine;
        this.$reTypesetBegin = j;
        this.$reTypesetEnd = j2;
        this.$bounds = map;
        this.$danmaku = iDanmakuItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuEngine$addDanmaku$1$3(this.this$0, this.$reTypesetBegin, this.$reTypesetEnd, this.$bounds, this.$danmaku, continuation);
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
            final DanmakuEngine danmakuEngine = this.this$0;
            final long j = this.$reTypesetBegin;
            long j2 = this.$reTypesetEnd;
            final Map<Integer, IDanmakuItem> map = this.$bounds;
            final IDanmakuItem iDanmakuItem = this.$danmaku;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.common.ultra.danmaku.core.DanmakuEngine$addDanmaku$1$3.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    danmakuEngine.getRetainer().resetBound(map);
                    IDanmakuRetainer retainer = danmakuEngine.getRetainer();
                    final long j3 = j;
                    retainer.clearBuffer(new Function1<IDanmakuItem, Boolean>() { // from class: com.bytedance.common.ultra.danmaku.core.DanmakuEngine.addDanmaku.1.3.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(IDanmakuItem it) {
                            boolean z;
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (it.getShowTime() >= j3) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                    });
                    danmakuEngine.getRetainer().addToBuffer(iDanmakuItem);
                }
            };
            this.label = 1;
            if (danmakuEngine.doPrepareDanmakus(j, j2, true, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
