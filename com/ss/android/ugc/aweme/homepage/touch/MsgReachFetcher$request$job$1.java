package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1021500ca1;
import X.C1013470cN4;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$request$job$1", f = "MsgReachFetcher.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {290, 302, 360, 378}, m = "invokeSuspend", n = {"requestMetric", "mrContext", "excludedScenes", "verifiedData", "requestUid", "isFromRetry", "startTimeMillis", "requestMetric", "mrContext", "excludedScenes", "requestUid", "isFromRetry", "startTimeMillis", "requestMetric", "mrContext", "requestUid", "updateDataList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes17.dex */
public final class MsgReachFetcher$request$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1013470cN4 $data;
    public final /* synthetic */ AbstractC1021500ca1 $trigger;
    public final /* synthetic */ long $triggerStartMs;
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachFetcher$request$job$1(long j, AbstractC1021500ca1 abstractC1021500ca1, C1013470cN4 c1013470cN4, Continuation<? super MsgReachFetcher$request$job$1> continuation) {
        super(2, continuation);
        this.$triggerStartMs = j;
        this.$trigger = abstractC1021500ca1;
        this.$data = c1013470cN4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgReachFetcher$request$job$1(this.$triggerStartMs, this.$trigger, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x059c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x078b A[Catch: all -> 0x0803, TryCatch #3 {all -> 0x0803, blocks: (B:255:0x074e, B:257:0x078b, B:258:0x0795, B:263:0x07b8, B:264:0x07c2, B:268:0x07cf), top: B:295:0x074e }] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x07b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0402 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v33, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v34, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.util.Collection, java.util.List<X.0cAy>] */
    /* JADX WARN: Type inference failed for: r14v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0cZt] */
    /* JADX WARN: Type inference failed for: r4v82, types: [boolean] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2169
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$request$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
