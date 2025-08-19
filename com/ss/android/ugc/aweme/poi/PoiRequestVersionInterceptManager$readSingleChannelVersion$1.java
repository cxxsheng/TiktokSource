package com.ss.android.ugc.aweme.poi;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.PoiRequestVersionInterceptManager$readSingleChannelVersion$1", f = "PoiRequestVersionInterceptManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PoiRequestVersionInterceptManager$readSingleChannelVersion$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $channel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRequestVersionInterceptManager$readSingleChannelVersion$1(String str, Continuation<? super PoiRequestVersionInterceptManager$readSingleChannelVersion$1> continuation) {
        super(2, continuation);
        this.$channel = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiRequestVersionInterceptManager$readSingleChannelVersion$1(this.$channel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0168 A[Catch: all -> 0x0277, TRY_ENTER, TryCatch #7 {all -> 0x0277, blocks: (B:29:0x0133, B:38:0x0156, B:39:0x0160, B:42:0x0168, B:45:0x016f, B:47:0x019e, B:49:0x01b4), top: B:82:0x0133 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0227 A[Catch: all -> 0x0275, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x0275, blocks: (B:5:0x0025, B:7:0x003c, B:9:0x0044, B:11:0x008d, B:14:0x00a2, B:16:0x00aa, B:62:0x0227), top: B:89:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x028a  */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.PoiRequestVersionInterceptManager$readSingleChannelVersion$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
