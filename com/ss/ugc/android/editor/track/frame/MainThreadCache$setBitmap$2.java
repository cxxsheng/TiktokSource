package com.ss.ugc.android.editor.track.frame;

import X.C0LVN;
import X.C0LVO;
import X.C548150LVa;
import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.ugc.android.editor.track.frame.MainThreadCache$setBitmap$2", f = "VideoFrameCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MainThreadCache$setBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ C548150LVa $key;
    public int label;
    public final /* synthetic */ C0LVN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainThreadCache$setBitmap$2(C0LVN c0lvn, C548150LVa c548150LVa, Bitmap bitmap, Continuation<? super MainThreadCache$setBitmap$2> continuation) {
        super(2, continuation);
        this.this$0 = c0lvn;
        this.$key = c548150LVa;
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
            C0LVN c0lvn = this.this$0;
            C548150LVa key = this.$key;
            c0lvn.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            C0LVO c0lvo = (C0LVO) ((LinkedHashMap) c0lvn.LIZ).get(key);
            if (c0lvo != null) {
                c0lvo.LIZIZ = this.$bitmap;
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
