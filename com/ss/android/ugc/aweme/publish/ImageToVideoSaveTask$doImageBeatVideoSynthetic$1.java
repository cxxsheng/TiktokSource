package com.ss.android.ugc.aweme.publish;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask", f = "ImageToVideoSaveTask.kt", i = {0}, l = {117}, m = "doImageBeatVideoSynthetic", n = {"model"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ImageToVideoSaveTask$doImageBeatVideoSynthetic$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImageToVideoSaveTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageToVideoSaveTask$doImageBeatVideoSynthetic$1(ImageToVideoSaveTask imageToVideoSaveTask, Continuation<? super ImageToVideoSaveTask$doImageBeatVideoSynthetic$1> continuation) {
        super(continuation);
        this.this$0 = imageToVideoSaveTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIJJLI(null, null, this);
    }
}
