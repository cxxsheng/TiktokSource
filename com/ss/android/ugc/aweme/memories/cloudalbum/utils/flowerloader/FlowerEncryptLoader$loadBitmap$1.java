package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerEncryptLoader", f = "FlowerEncryptLoader.kt", i = {0, 0, 1, 1, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_14, 51}, m = "loadBitmap", n = {"this", "flower", "this", "flower", "this", "flower"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class FlowerEncryptLoader$loadBitmap$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FlowerEncryptLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowerEncryptLoader$loadBitmap$1(FlowerEncryptLoader flowerEncryptLoader, Continuation<? super FlowerEncryptLoader$loadBitmap$1> continuation) {
        super(continuation);
        this.this$0 = flowerEncryptLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
