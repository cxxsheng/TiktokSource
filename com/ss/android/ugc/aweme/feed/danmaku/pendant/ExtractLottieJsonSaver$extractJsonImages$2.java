package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver$extractJsonImages$2", f = "ExtractLottieJsonSaver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ExtractLottieJsonSaver$extractJsonImages$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ File $file;
    public int label;
    public final /* synthetic */ ExtractLottieJsonSaver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractLottieJsonSaver$extractJsonImages$2(File file, ExtractLottieJsonSaver extractLottieJsonSaver, Continuation<? super ExtractLottieJsonSaver$extractJsonImages$2> continuation) {
        super(2, continuation);
        this.$file = file;
        this.this$0 = extractLottieJsonSaver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExtractLottieJsonSaver$extractJsonImages$2(this.$file, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver$extractJsonImages$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
