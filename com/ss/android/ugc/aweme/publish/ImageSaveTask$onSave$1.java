package com.ss.android.ugc.aweme.publish;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.ImageSaveTask", f = "ImageSaveTask.kt", i = {0, 0}, l = {15, MotionEventCompat.AXIS_LTRIGGER}, m = "onSave$suspendImpl", n = {"$this", "model"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class ImageSaveTask$onSave$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImageSaveTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageSaveTask$onSave$1(ImageSaveTask imageSaveTask, Continuation<? super ImageSaveTask$onSave$1> continuation) {
        super(continuation);
        this.this$0 = imageSaveTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ImageSaveTask.LJIJJLI(this.this$0, null, this);
    }
}
