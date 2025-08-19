package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C0KLG;
import android.os.SystemClock;
import com.bytedance.im.core.model.Conversation;
import com.ss.ttm.player.MediaPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$startEnterChatAggrCheck$1", f = "MemoryManagerImpl.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_RESPONSE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$startEnterChatAggrCheck$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conversation;
    public final /* synthetic */ int $delayCheckTime;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$startEnterChatAggrCheck$1(int i, MemoryManagerImpl memoryManagerImpl, Conversation conversation, Continuation<? super MemoryManagerImpl$startEnterChatAggrCheck$1> continuation) {
        super(2, continuation);
        this.$delayCheckTime = i;
        this.this$0 = memoryManagerImpl;
        this.$conversation = conversation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryManagerImpl$startEnterChatAggrCheck$1(this.$delayCheckTime, this.this$0, this.$conversation, continuation);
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
            long j = this.$delayCheckTime;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.LJJIFFI(this.$conversation);
        C0KLG c0klg = this.this$0.LJIIIIZZ;
        if (c0klg != null) {
            c0klg.LIZIZ = null;
            Boxing.boxLong(SystemClock.elapsedRealtime());
        }
        return Unit.INSTANCE;
    }
}
