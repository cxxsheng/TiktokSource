package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.effectsticker.fetcher.ImageTemplateResourceDownload$download$applyJob$1$templateDownloadJob$1", f = "ImageTemplateResourceDownload.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ImageTemplateResourceDownload$download$applyJob$1$templateDownloadJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends String, ? extends String, ? extends Boolean>>, Object> {
    public final /* synthetic */ long $mediaId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImageTemplateResourceDownload this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageTemplateResourceDownload$download$applyJob$1$templateDownloadJob$1(ImageTemplateResourceDownload imageTemplateResourceDownload, long j, Continuation<? super ImageTemplateResourceDownload$download$applyJob$1$templateDownloadJob$1> continuation) {
        super(2, continuation);
        this.this$0 = imageTemplateResourceDownload;
        this.$mediaId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageTemplateResourceDownload$download$applyJob$1$templateDownloadJob$1 imageTemplateResourceDownload$download$applyJob$1$templateDownloadJob$1 = new ImageTemplateResourceDownload$download$applyJob$1$templateDownloadJob$1(this.this$0, this.$mediaId, continuation);
        imageTemplateResourceDownload$download$applyJob$1$templateDownloadJob$1.L$0 = obj;
        return imageTemplateResourceDownload$download$applyJob$1$templateDownloadJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends String, ? extends String, ? extends Boolean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<String, String, Boolean>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<String, String, Boolean>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ImageTemplateResourceDownload imageTemplateResourceDownload = this.this$0;
            String strValueOf = String.valueOf(this.$mediaId);
            this.label = 1;
            obj = imageTemplateResourceDownload.LIZIZ(strValueOf, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
