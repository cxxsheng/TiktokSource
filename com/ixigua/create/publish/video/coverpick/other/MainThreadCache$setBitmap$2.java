package com.ixigua.create.publish.video.coverpick.other;

import X.C548190LVe;
import X.C548210LVg;
import X.C548310LVq;
import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.other.MainThreadCache$setBitmap$2", f = "VideoFrameCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MainThreadCache$setBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ C548310LVq $key;
    public int label;
    public final /* synthetic */ C548210LVg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainThreadCache$setBitmap$2(C548210LVg c548210LVg, C548310LVq c548310LVq, Bitmap bitmap, Continuation<? super MainThreadCache$setBitmap$2> continuation) {
        super(2, continuation);
        this.this$0 = c548210LVg;
        this.$key = c548310LVq;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainThreadCache$setBitmap$2(this.this$0, this.$key, this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C548190LVe c548190LVeLIZ = this.this$0.LIZ(this.$key);
            if (c548190LVeLIZ != null) {
                c548190LVeLIZ.LIZIZ = this.$bitmap;
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
