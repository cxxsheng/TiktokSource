package com.ss.android.ugc.aweme.publish;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask", f = "ImageToVideoSaveTask.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 3, 3, 4, 4}, l = {31, MotionEventCompat.AXIS_GENERIC_3, MotionEventCompat.AXIS_GENERIC_15, 48, 51, 54}, m = "onSave", n = {"this", "model", "this", "model", "this", "model", "videoSyntheticModel", "needWaterMask", "this", "model", "this", "model"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class ImageToVideoSaveTask$onSave$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImageToVideoSaveTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageToVideoSaveTask$onSave$1(ImageToVideoSaveTask imageToVideoSaveTask, Continuation<? super ImageToVideoSaveTask$onSave$1> continuation) {
        super(continuation);
        this.this$0 = imageToVideoSaveTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIZILJ(null, this);
    }
}
