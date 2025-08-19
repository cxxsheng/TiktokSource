package com.ss.android.ugc.aweme.album.api.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl", f = "ExtractMusicChosenResultImpl.kt", i = {}, l = {69}, m = "getFileName", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ExtractMusicChosenResultImpl$getFileName$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ExtractMusicChosenResultImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractMusicChosenResultImpl$getFileName$1(ExtractMusicChosenResultImpl extractMusicChosenResultImpl, Continuation<? super ExtractMusicChosenResultImpl$getFileName$1> continuation) {
        super(continuation);
        this.this$0 = extractMusicChosenResultImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
