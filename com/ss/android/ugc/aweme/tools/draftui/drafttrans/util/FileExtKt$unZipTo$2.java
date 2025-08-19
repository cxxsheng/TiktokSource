package com.ss.android.ugc.aweme.tools.draftui.drafttrans.util;

import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt", f = "FileExt.kt", i = {0, 0}, l = {107}, m = "unZipTo", n = {"$this$unZipTo", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH}, s = {"L$0", "L$1"})
/* loaded from: classes41.dex */
public final class FileExtKt$unZipTo$2 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;

    public FileExtKt$unZipTo$2(Continuation<? super FileExtKt$unZipTo$2> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FileExtKt.LJFF(null, null, this);
    }
}
