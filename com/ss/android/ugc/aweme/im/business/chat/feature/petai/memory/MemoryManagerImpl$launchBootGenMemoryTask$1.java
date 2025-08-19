package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$launchBootGenMemoryTask$1", f = "MemoryManagerImpl.kt", i = {1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 5}, l = {225, 230, 232, 233, 237, 248}, m = "invokeSuspend", n = {"convShortId", "startTime", "startTime", "shortIdLong", "conversation", "startTime", "shortIdLong", "conversation", "startTime", "shortIdLong", "startTime"}, s = {"L$2", "J$0", "J$0", "J$1", "L$2", "J$0", "J$1", "L$2", "J$0", "J$1", "J$0"})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$launchBootGenMemoryTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $initialDelay;
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$launchBootGenMemoryTask$1(long j, MemoryManagerImpl memoryManagerImpl, Continuation<? super MemoryManagerImpl$launchBootGenMemoryTask$1> continuation) {
        super(2, continuation);
        this.$initialDelay = j;
        this.this$0 = memoryManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryManagerImpl$launchBootGenMemoryTask$1(this.$initialDelay, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:43:0x0141, B:47:0x0151], limit reached: 53 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0054 -> B:13:0x0055). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$launchBootGenMemoryTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
