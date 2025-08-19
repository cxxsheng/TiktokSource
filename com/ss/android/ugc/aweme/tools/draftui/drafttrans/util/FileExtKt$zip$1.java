package com.ss.android.ugc.aweme.tools.draftui.drafttrans.util;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt", f = "FileExt.kt", i = {0, 0, 0, 1, 1, 1}, l = {142, 145}, m = "zip", n = {"$this$zip", "prefix", "$this$forEach$iv", "$this$zip", "prefix", "$this$forEach$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes41.dex */
public final class FileExtKt$zip$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;

    public FileExtKt$zip$1(Continuation<? super FileExtKt$zip$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FileExtKt.LJII(null, null, null, this);
    }
}
