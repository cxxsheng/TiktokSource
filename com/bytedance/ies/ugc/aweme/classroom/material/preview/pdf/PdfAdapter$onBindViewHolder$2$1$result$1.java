package com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf;

import X.C23536093z;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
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

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf.PdfAdapter$onBindViewHolder$2$1$result$1", f = "PdfAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PdfAdapter$onBindViewHolder$2$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Bitmap>>, Object> {
    public final /* synthetic */ int $position;
    public final /* synthetic */ C23536093z $this_run;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdfAdapter$onBindViewHolder$2$1$result$1(C23536093z c23536093z, int i, Continuation<? super PdfAdapter$onBindViewHolder$2$1$result$1> continuation) {
        super(2, continuation);
        this.$this_run = c23536093z;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PdfAdapter$onBindViewHolder$2$1$result$1 pdfAdapter$onBindViewHolder$2$1$result$1 = new PdfAdapter$onBindViewHolder$2$1$result$1(this.$this_run, this.$position, continuation);
        pdfAdapter$onBindViewHolder$2$1$result$1.L$0 = obj;
        return pdfAdapter$onBindViewHolder$2$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Bitmap>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Bitmap>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Bitmap>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C23536093z c23536093z = this.$this_run;
            try {
                PdfRenderer.Page pageOpenPage = c23536093z.a.openPage(this.$position);
                Intrinsics.checkNotNullExpressionValue(pageOpenPage, "openPage(...)");
                objCreateFailure = C23536093z.LLLLIL(pageOpenPage, c23536093z.b);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.mat.pre2.pdf.PdfAdapter$onBindViewHolder$2$1$result$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            return Result.m1865boximpl(objCreateFailure);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
