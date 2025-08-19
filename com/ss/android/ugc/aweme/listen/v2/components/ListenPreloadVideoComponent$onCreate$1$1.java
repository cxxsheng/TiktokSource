package com.ss.android.ugc.aweme.listen.v2.components;

import X.C20140813kZ;
import X.C554370Lhw;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.components.ListenPreloadVideoComponent$onCreate$1$1", f = "ListenPreloadVideoComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ListenPreloadVideoComponent$onCreate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C554370Lhw<C20140813kZ> $it;
    public int label;
    public final /* synthetic */ ListenPreloadVideoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenPreloadVideoComponent$onCreate$1$1(ListenPreloadVideoComponent listenPreloadVideoComponent, C554370Lhw<C20140813kZ> c554370Lhw, Continuation<? super ListenPreloadVideoComponent$onCreate$1$1> continuation) {
        super(2, continuation);
        this.this$0 = listenPreloadVideoComponent;
        this.$it = c554370Lhw;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListenPreloadVideoComponent$onCreate$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[Catch: all -> 0x0115, TryCatch #0 {, blocks: (B:6:0x0011, B:7:0x0030, B:9:0x0036, B:11:0x003e, B:12:0x0041, B:14:0x0049, B:16:0x0052, B:18:0x005c, B:19:0x0060, B:21:0x0066, B:22:0x006a, B:24:0x0070, B:29:0x0087, B:31:0x0090, B:33:0x0098, B:34:0x009b, B:36:0x00a3, B:38:0x00a9, B:40:0x00bb, B:41:0x00bf, B:43:0x00c5, B:44:0x00c7, B:46:0x00cd, B:47:0x00d1, B:49:0x00d7, B:27:0x007d, B:51:0x00df, B:53:0x00e7, B:56:0x00eb, B:58:0x00ef, B:60:0x00f5, B:63:0x00f9, B:65:0x0101, B:71:0x010c), top: B:80:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087 A[Catch: all -> 0x0115, TryCatch #0 {, blocks: (B:6:0x0011, B:7:0x0030, B:9:0x0036, B:11:0x003e, B:12:0x0041, B:14:0x0049, B:16:0x0052, B:18:0x005c, B:19:0x0060, B:21:0x0066, B:22:0x006a, B:24:0x0070, B:29:0x0087, B:31:0x0090, B:33:0x0098, B:34:0x009b, B:36:0x00a3, B:38:0x00a9, B:40:0x00bb, B:41:0x00bf, B:43:0x00c5, B:44:0x00c7, B:46:0x00cd, B:47:0x00d1, B:49:0x00d7, B:27:0x007d, B:51:0x00df, B:53:0x00e7, B:56:0x00eb, B:58:0x00ef, B:60:0x00f5, B:63:0x00f9, B:65:0x0101, B:71:0x010c), top: B:80:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, com.ss.android.ugc.aweme.listen.v2.components.OpeMode] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.listen.v2.components.OpeMode] */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, com.ss.android.ugc.aweme.listen.v2.components.OpeMode] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.components.ListenPreloadVideoComponent$onCreate$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
