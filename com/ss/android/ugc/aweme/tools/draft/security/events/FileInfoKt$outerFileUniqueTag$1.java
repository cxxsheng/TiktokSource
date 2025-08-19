package com.ss.android.ugc.aweme.tools.draft.security.events;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt", f = "FileInfo.kt", i = {0}, l = {173}, m = "outerFileUniqueTag", n = {"fileMetadata"}, s = {"L$0"})
/* loaded from: classes32.dex */
public final class FileInfoKt$outerFileUniqueTag$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public FileInfoKt$outerFileUniqueTag$1(Continuation<? super FileInfoKt$outerFileUniqueTag$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FileInfoKt.LJFF(null, this);
    }
}
