package com.ss.android.ugc.aweme.homepage.touch;

import X.C1021060cZJ;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNotice$2$1", f = "MsgReachHandler.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 4, 5, 5, 5, 5, 6, 6, 6}, l = {548, 574, 633, 638, 667, 701, 706}, m = "invokeSuspend", n = {"oldState", "newState", "oldState", "newState", "newState", "showSuccessRunnable", "showFailedRunnable", "bubbleDismissCallback", "showSuccessRunnable", "showFailedRunnable", "result", "newState", "newState", "showSuccessRunnable", "showFailedRunnable", "bubbleDismissCallback", "showSuccessRunnable", "showFailedRunnable", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* loaded from: classes17.dex */
public final class MsgReachHandler$showNotice$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1021060cZJ $entity;
    public final /* synthetic */ MsgReachHandler.MsgReachNextSignal $from;
    public final /* synthetic */ int $id;
    public final /* synthetic */ ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> $triggerNext;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ MsgReachHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandler$showNotice$2$1(MsgReachHandler msgReachHandler, C1021060cZJ c1021060cZJ, MsgReachHandler.MsgReachNextSignal msgReachNextSignal, int i, ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus, Continuation<? super MsgReachHandler$showNotice$2$1> continuation) {
        super(2, continuation);
        this.this$0 = msgReachHandler;
        this.$entity = c1021060cZJ;
        this.$from = msgReachNextSignal;
        this.$id = i;
        this.$triggerNext = conflatedEventBus;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgReachHandler$showNotice$2$1(this.this$0, this.$entity, this.$from, this.$id, this.$triggerNext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0440 A[Catch: Exception -> 0x0458, TryCatch #4 {Exception -> 0x0458, blocks: (B:152:0x043a, B:154:0x0440, B:155:0x0445, B:157:0x0449, B:159:0x044d, B:160:0x0452, B:161:0x0453, B:149:0x040c), top: B:231:0x040c }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0445 A[Catch: Exception -> 0x0458, TryCatch #4 {Exception -> 0x0458, blocks: (B:152:0x043a, B:154:0x0440, B:155:0x0445, B:157:0x0449, B:159:0x044d, B:160:0x0452, B:161:0x0453, B:149:0x040c), top: B:231:0x040c }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0544 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05b3 A[Catch: Exception -> 0x05cb, TryCatch #2 {Exception -> 0x05cb, blocks: (B:203:0x05ad, B:205:0x05b3, B:206:0x05b8, B:208:0x05bc, B:210:0x05c0, B:211:0x05c5, B:212:0x05c6), top: B:228:0x05ad }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05b8 A[Catch: Exception -> 0x05cb, TryCatch #2 {Exception -> 0x05cb, blocks: (B:203:0x05ad, B:205:0x05b3, B:206:0x05b8, B:208:0x05bc, B:210:0x05c0, B:211:0x05c5, B:212:0x05c6), top: B:228:0x05ad }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0124 A[LOOP:1: B:58:0x011e->B:60:0x0124, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01eb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 1682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNotice$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
