package com.ss.android.ugc.aweme.sticker.types.upload_image;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl", f = "StickerUploadImageProcessorImpl.kt", i = {0, 0, 0}, l = {94}, m = "zipImagePath", n = {"callback", "photoPath", "taskId"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes5.dex */
public final class StickerUploadImageProcessorImpl$zipImagePath$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ StickerUploadImageProcessorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerUploadImageProcessorImpl$zipImagePath$1(StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl, Continuation<? super StickerUploadImageProcessorImpl$zipImagePath$1> continuation) {
        super(continuation);
        this.this$0 = stickerUploadImageProcessorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(0, null, null, this);
    }
}
