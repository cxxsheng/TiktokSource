package com.ss.android.ugc.gamora.editor.image.adapter;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper", f = "ImageEditHelper.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {322, 374}, m = "exportBitmap", n = {"this", "$this$exportBitmap", "imageBean", "width", "height", "start", "this", "imageBean", "start", "layerReady", "restored"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "L$0", "L$1", "J$0", "J$1", "J$2"})
/* loaded from: classes6.dex */
public final class ImageEditHelper$exportBitmap$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public long J$1;
    public long J$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImageEditHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$exportBitmap$1(ImageEditHelper imageEditHelper, Continuation<? super ImageEditHelper$exportBitmap$1> continuation) {
        super(continuation);
        this.this$0 = imageEditHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, 0, 0, this);
    }
}
