package com.ss.android.ugc.aweme.memories.utils;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.utils.MemoriesDownloaderExtKt", f = "MemoriesDownloaderExt.kt", i = {}, l = {BaseNotice.CREATOR}, m = "downloadMemories", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MemoriesDownloaderExtKt$downloadMemories$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public MemoriesDownloaderExtKt$downloadMemories$1(Continuation<? super MemoriesDownloaderExtKt$downloadMemories$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MemoriesDownloaderExtKt.LIZ(null, null, this);
    }
}
