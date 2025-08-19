package com.ss.android.ugc.aweme.im.streak.fake.process;

import X.C15NO;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor$fakeInfoSaveTask$2", f = "FakeProcessor.kt", i = {1, 1, 1, 2, 2, 2, 3, 3, 4}, l = {99, 106, 108, 110, 114, 115, 116, 116, 117, 118, 119}, m = "invokeSuspend", n = {"conversation", "startDelayTimeS", "delayMs", "conversation", "startDelayTimeS", "delayMs", "startDelayTimeS", "delayMs", "nextDelayMs"}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "J$0", "J$1", "J$0"})
/* loaded from: classes38.dex */
public final class FakeProcessor$fakeInfoSaveTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $cid;
    public final /* synthetic */ List<C15NO> $promotedInfo;
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ FakeProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeProcessor$fakeInfoSaveTask$2(String str, List<C15NO> list, FakeProcessor fakeProcessor, Continuation<? super FakeProcessor$fakeInfoSaveTask$2> continuation) {
        super(2, continuation);
        this.$cid = str;
        this.$promotedInfo = list;
        this.this$0 = fakeProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FakeProcessor$fakeInfoSaveTask$2(this.$cid, this.$promotedInfo, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0132 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0169 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0185 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cd A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor$fakeInfoSaveTask$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
