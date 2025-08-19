package com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf;

import X.C23535093y;
import X.C23536093z;
import android.graphics.Bitmap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf.PdfAdapter$onBindViewHolder$2$1", f = "PdfAdapter.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PdfAdapter$onBindViewHolder$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C23535093y $holder;
    public final /* synthetic */ int $position;
    public final /* synthetic */ C23536093z $this_run;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdfAdapter$onBindViewHolder$2$1(C23536093z c23536093z, int i, C23535093y c23535093y, Continuation<? super PdfAdapter$onBindViewHolder$2$1> continuation) {
        super(2, continuation);
        this.$this_run = c23536093z;
        this.$position = i;
        this.$holder = c23535093y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PdfAdapter$onBindViewHolder$2$1(this.$this_run, this.$position, this.$holder, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C23536093z c23536093z = this.$this_run;
            ExecutorCoroutineDispatcher executorCoroutineDispatcher = c23536093z.d;
            PdfAdapter$onBindViewHolder$2$1$result$1 pdfAdapter$onBindViewHolder$2$1$result$1 = new PdfAdapter$onBindViewHolder$2$1$result$1(c23536093z, this.$position, null);
            this.label = 1;
            obj = BuildersKt.withContext(executorCoroutineDispatcher, pdfAdapter$onBindViewHolder$2$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (!Result.m1872isFailureimpl(objM1875unboximpl)) {
            obj2 = objM1875unboximpl;
        }
        Bitmap bitmap = (Bitmap) obj2;
        if (bitmap != null) {
            C23535093y c23535093y = this.$holder;
            C23536093z c23536093z2 = this.$this_run;
            int i2 = this.$position;
            c23535093y.h2(bitmap);
            c23536093z2.e.put(Boxing.boxInt(i2), bitmap);
        }
        return Unit.INSTANCE;
    }
}
