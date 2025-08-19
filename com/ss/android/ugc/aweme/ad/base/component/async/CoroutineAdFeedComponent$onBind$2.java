package com.ss.android.ugc.aweme.ad.base.component.async;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent$onBind$2", f = "CoroutineAdFeedComponent.kt", i = {}, l = {115, 118, 120, 122, 125, 128, 131, 134, 137, 140, 143, 146, 149, 152, 159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class CoroutineAdFeedComponent$onBind$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CoroutineAdFeedComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineAdFeedComponent$onBind$2(CoroutineAdFeedComponent coroutineAdFeedComponent, Continuation<? super CoroutineAdFeedComponent$onBind$2> continuation) {
        super(2, continuation);
        this.this$0 = coroutineAdFeedComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoroutineAdFeedComponent$onBind$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4 A[Catch: OnUnBindCancellationException -> 0x0189, CancellationException -> 0x01a7, TryCatch #1 {CancellationException -> 0x01a7, blocks: (B:7:0x001d, B:86:0x0169, B:35:0x00a7, B:38:0x00b4, B:40:0x00b8, B:43:0x00c5, B:45:0x00c9, B:48:0x00d6, B:50:0x00da, B:53:0x00e7, B:55:0x00eb, B:58:0x00f9, B:60:0x00fd, B:63:0x010e, B:65:0x0112, B:68:0x0120, B:70:0x0124, B:73:0x0132, B:75:0x0136, B:78:0x0147, B:80:0x014b, B:83:0x015c, B:88:0x016f, B:32:0x00a1, B:9:0x0025, B:11:0x0036, B:12:0x003e, B:14:0x004c, B:15:0x0054, B:17:0x0060, B:18:0x0068, B:20:0x007c, B:28:0x0090, B:27:0x008d, B:31:0x009e), top: B:119:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016f A[Catch: OnUnBindCancellationException -> 0x0185, CancellationException -> 0x01a7, TryCatch #0 {OnUnBindCancellationException -> 0x0185, blocks: (B:86:0x0169, B:88:0x016f), top: B:117:0x0169 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b0 -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c1 -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d2 -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e3 -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00f5 -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x010b -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x011d -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x012f -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0144 -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0159 -> B:117:0x0169). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0166 -> B:117:0x0169). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent$onBind$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
