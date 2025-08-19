package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver", f = "ExtractLottieJsonSaver.kt", i = {0, 0}, l = {40}, m = "savePackageInternal", n = {"this", "targetDir"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class ExtractLottieJsonSaver$savePackageInternal$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ExtractLottieJsonSaver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractLottieJsonSaver$savePackageInternal$1(ExtractLottieJsonSaver extractLottieJsonSaver, Continuation<? super ExtractLottieJsonSaver$savePackageInternal$1> continuation) {
        super(continuation);
        this.this$0 = extractLottieJsonSaver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, null, this);
    }
}
