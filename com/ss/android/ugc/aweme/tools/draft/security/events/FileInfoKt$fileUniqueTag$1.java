package com.ss.android.ugc.aweme.tools.draft.security.events;

import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt", f = "FileInfo.kt", i = {0, 0, 0}, l = {234}, m = "fileUniqueTag", n = {AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "fileMetadata", "loopTimes"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes32.dex */
public final class FileInfoKt$fileUniqueTag$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    public FileInfoKt$fileUniqueTag$1(Continuation<? super FileInfoKt$fileUniqueTag$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FileInfoKt.LIZIZ(null, this);
    }
}
