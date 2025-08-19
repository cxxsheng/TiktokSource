package com.ss.android.ugc.aweme.tools.beauty.impl.view;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView$updateExclusiveData$1$check$1", f = "InternalBeautyListView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class InternalBeautyListView$updateExclusiveData$1$check$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InternalBeautyListView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalBeautyListView$updateExclusiveData$1$check$1(InternalBeautyListView internalBeautyListView, Continuation<? super InternalBeautyListView$updateExclusiveData$1$check$1> continuation) {
        super(2, continuation);
        this.this$0 = internalBeautyListView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InternalBeautyListView$updateExclusiveData$1$check$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0 A[Catch: all -> 0x0107, TryCatch #0 {, blocks: (B:6:0x0011, B:7:0x001d, B:9:0x0023, B:10:0x0033, B:12:0x0039, B:14:0x0049, B:15:0x0064, B:17:0x006b, B:19:0x0073, B:20:0x0077, B:22:0x007d, B:23:0x009e, B:25:0x00a5, B:26:0x00a9, B:28:0x00af, B:30:0x00bc, B:33:0x00c6, B:35:0x00cc, B:36:0x00d0, B:38:0x00d6, B:40:0x00e3, B:42:0x00e9, B:47:0x00fa, B:49:0x00fe, B:32:0x00c0), top: B:58:0x0011 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView$updateExclusiveData$1$check$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
