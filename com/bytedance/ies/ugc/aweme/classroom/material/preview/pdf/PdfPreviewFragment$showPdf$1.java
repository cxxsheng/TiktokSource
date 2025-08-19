package com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf;

import X.C0X05;
import X.C23536093z;
import X.C844080Wx9;
import android.content.Context;
import android.graphics.pdf.PdfRenderer;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.ugc.aweme.classroom.material.preview.view.PinchRecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf.PdfPreviewFragment$showPdf$1", f = "PdfPreviewFragment.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class PdfPreviewFragment$showPdf$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $filePath;
    public int label;
    public final /* synthetic */ C0X05 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdfPreviewFragment$showPdf$1(C0X05 c0x05, String str, Continuation<? super PdfPreviewFragment$showPdf$1> continuation) {
        super(2, continuation);
        this.this$0 = c0x05;
        this.$filePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PdfPreviewFragment$showPdf$1(this.this$0, this.$filePath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        PinchRecyclerView pinchRecyclerView = null;
        DuxVacantView duxVacantView = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            PdfPreviewFragment$showPdf$1$result$1 pdfPreviewFragment$showPdf$1$result$1 = new PdfPreviewFragment$showPdf$1$result$1(this.$filePath, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, pdfPreviewFragment$showPdf$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PdfPreviewFragment.showPdf -> Create PdfRenderer failed: ");
            sb.append(Log.getStackTraceString(Result.m1869exceptionOrNullimpl(objM1875unboximpl)));
            C844080Wx9.LIZIZ("PdfPreviewFragment", StringBuilderCache.release(sb));
            DuxVacantView duxVacantView2 = this.this$0.f;
            if (duxVacantView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vacantView");
            } else {
                duxVacantView = duxVacantView2;
            }
            C0X05 c0x05 = this.this$0;
            Context context = duxVacantView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            duxVacantView.setStatusImage(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0816fe));
            String string = c0x05.getString(R.string.__res_0x7f111437);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duxVacantView.setDesc(string);
            ViewExtensionsKt.LJIIIIZZ(duxVacantView);
            return Unit.INSTANCE;
        }
        C0X05 c0x052 = this.this$0;
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            objM1875unboximpl = null;
        }
        PdfRenderer pdfRenderer = (PdfRenderer) objM1875unboximpl;
        if (pdfRenderer == null) {
            return Unit.INSTANCE;
        }
        c0x052.d = pdfRenderer;
        C0X05 c0x053 = this.this$0;
        PdfRenderer pdfRenderer2 = c0x053.d;
        Intrinsics.checkNotNull(pdfRenderer2);
        c0x053.c = new C23536093z(pdfRenderer2, DeviceUtils.getScreenWidth(this.this$0.getContext()));
        PinchRecyclerView pinchRecyclerView2 = this.this$0.e;
        if (pinchRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            pinchRecyclerView = pinchRecyclerView2;
        }
        pinchRecyclerView.setAdapter(this.this$0.c);
        return Unit.INSTANCE;
    }
}
