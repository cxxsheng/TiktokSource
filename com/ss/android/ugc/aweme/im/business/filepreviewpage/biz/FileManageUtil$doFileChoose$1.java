package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil", f = "FileManageUtil.kt", i = {0, 0, 1, 1}, l = {150, 151}, m = "doFileChoose", n = {"this", "activity", "this", "activity"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class FileManageUtil$doFileChoose$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FileManageUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileManageUtil$doFileChoose$1(FileManageUtil fileManageUtil, Continuation<? super FileManageUtil$doFileChoose$1> continuation) {
        super(continuation);
        this.this$0 = fileManageUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
