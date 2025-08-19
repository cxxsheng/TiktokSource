package com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader", f = "DirectPictureUploader.kt", i = {0, 0, 1, 1}, l = {100, 103, 169}, m = "doUpload", n = {"this", "progressFlow", "this", "apiException"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes17.dex */
public final class DirectPictureUploader$doUpload$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DirectPictureUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectPictureUploader$doUpload$1(DirectPictureUploader directPictureUploader, Continuation<? super DirectPictureUploader$doUpload$1> continuation) {
        super(continuation);
        this.this$0 = directPictureUploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
