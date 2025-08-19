package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.TheFirstRefreshComponent$tryRefresh$1", f = "TheFirstRefreshComponent.kt", i = {}, l = {170, 180}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class TheFirstRefreshComponent$tryRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ TheFirstRefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheFirstRefreshComponent$tryRefresh$1(TheFirstRefreshComponent theFirstRefreshComponent, Continuation<? super TheFirstRefreshComponent$tryRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = theFirstRefreshComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TheFirstRefreshComponent$tryRefresh$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008c A[Catch: all -> 0x00af, TryCatch #0 {all -> 0x00af, blocks: (B:23:0x0081, B:24:0x0084, B:26:0x008c, B:28:0x0098, B:29:0x009b, B:17:0x006c, B:30:0x00a2, B:14:0x004e, B:15:0x0051, B:18:0x0072, B:20:0x0076, B:11:0x002f), top: B:39:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2 A[Catch: all -> 0x00af, TryCatch #0 {all -> 0x00af, blocks: (B:23:0x0081, B:24:0x0084, B:26:0x008c, B:28:0x0098, B:29:0x009b, B:17:0x006c, B:30:0x00a2, B:14:0x004e, B:15:0x0051, B:18:0x0072, B:20:0x0076, B:11:0x002f), top: B:39:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.1B8J] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.TheFirstRefreshComponent$tryRefresh$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
