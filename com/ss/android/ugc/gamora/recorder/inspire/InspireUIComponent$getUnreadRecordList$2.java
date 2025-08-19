package com.ss.android.ugc.gamora.recorder.inspire;

import X.C0GP8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent$getUnreadRecordList$2", f = "InspireUIStateComponent.kt", i = {}, l = {316, 346, 368}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InspireUIComponent$getUnreadRecordList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $queryConfig;
    public final /* synthetic */ C0GP8 $recordKevaService;
    public int label;
    public final /* synthetic */ InspireUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireUIComponent$getUnreadRecordList$2(C0GP8 c0gp8, InspireUIComponent inspireUIComponent, long j, Continuation<? super InspireUIComponent$getUnreadRecordList$2> continuation) {
        super(2, continuation);
        this.$recordKevaService = c0gp8;
        this.this$0 = inspireUIComponent;
        this.$queryConfig = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InspireUIComponent$getUnreadRecordList$2(this.$recordKevaService, this.this$0, this.$queryConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:25:0x0053, B:42:0x00bc], limit reached: 78 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036 A[Catch: all -> 0x0199, TryCatch #0 {all -> 0x0199, blocks: (B:15:0x0030, B:17:0x0036, B:19:0x003e, B:20:0x0043, B:23:0x004f, B:25:0x0053, B:27:0x0059, B:29:0x0067, B:30:0x006b, B:32:0x0077, B:34:0x007d, B:35:0x0081, B:41:0x0096, B:61:0x018b, B:38:0x008e, B:42:0x00bc, B:59:0x017d, B:60:0x0181, B:46:0x00cc, B:48:0x00d4, B:49:0x00d9, B:50:0x00f4, B:52:0x00fa, B:53:0x0119, B:55:0x0139, B:58:0x0160), top: B:74:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc A[Catch: all -> 0x0199, TryCatch #0 {all -> 0x0199, blocks: (B:15:0x0030, B:17:0x0036, B:19:0x003e, B:20:0x0043, B:23:0x004f, B:25:0x0053, B:27:0x0059, B:29:0x0067, B:30:0x006b, B:32:0x0077, B:34:0x007d, B:35:0x0081, B:41:0x0096, B:61:0x018b, B:38:0x008e, B:42:0x00bc, B:59:0x017d, B:60:0x0181, B:46:0x00cc, B:48:0x00d4, B:49:0x00d9, B:50:0x00f4, B:52:0x00fa, B:53:0x0119, B:55:0x0139, B:58:0x0160), top: B:74:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a8 A[LOOP:1: B:69:0x01a2->B:71:0x01a8, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0193 -> B:74:0x0030). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent$getUnreadRecordList$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
