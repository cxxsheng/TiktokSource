package com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf;

import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf.PdfPreviewFragment$showPdf$1$result$1", f = "PdfPreviewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PdfPreviewFragment$showPdf$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends PdfRenderer>>, Object> {
    public final /* synthetic */ String $filePath;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdfPreviewFragment$showPdf$1$result$1(String str, Continuation<? super PdfPreviewFragment$showPdf$1$result$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PdfPreviewFragment$showPdf$1$result$1 pdfPreviewFragment$showPdf$1$result$1 = new PdfPreviewFragment$showPdf$1$result$1(this.$filePath, continuation);
        pdfPreviewFragment$showPdf$1$result$1.L$0 = obj;
        return pdfPreviewFragment$showPdf$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends PdfRenderer>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<PdfRenderer>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<PdfRenderer>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                objCreateFailure = new PdfRenderer(ParcelFileDescriptor.open(new File(this.$filePath), 268435456));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.mat.pre2.pdf.PdfPreviewFragment$showPdf$1$result$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            return Result.m1865boximpl(objCreateFailure);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
