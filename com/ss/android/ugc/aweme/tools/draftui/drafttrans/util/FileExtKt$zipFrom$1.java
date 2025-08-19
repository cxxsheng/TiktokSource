package com.ss.android.ugc.aweme.tools.draftui.drafttrans.util;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt", f = "FileExt.kt", i = {0, 1}, l = {123, 125}, m = "zipFrom", n = {"$this$zipFrom", "$this$zipFrom"}, s = {"L$0", "L$0"})
/* loaded from: classes41.dex */
public final class FileExtKt$zipFrom$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    public FileExtKt$zipFrom$1(Continuation<? super FileExtKt$zipFrom$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FileExtKt.LJIIIIZZ(null, null, this);
    }
}
