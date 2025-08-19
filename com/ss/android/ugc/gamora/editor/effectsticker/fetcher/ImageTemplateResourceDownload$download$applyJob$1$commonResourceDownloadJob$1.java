package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.effectsticker.fetcher.ImageTemplateResourceDownload$download$applyJob$1$commonResourceDownloadJob$1", f = "ImageTemplateResourceDownload.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ImageTemplateResourceDownload$download$applyJob$1$commonResourceDownloadJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Map<String, String>, ? extends Boolean>>, Object> {
    public final /* synthetic */ String $extra;
    public final /* synthetic */ long $mediaId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImageTemplateResourceDownload this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageTemplateResourceDownload$download$applyJob$1$commonResourceDownloadJob$1(ImageTemplateResourceDownload imageTemplateResourceDownload, long j, String str, Continuation<? super ImageTemplateResourceDownload$download$applyJob$1$commonResourceDownloadJob$1> continuation) {
        super(2, continuation);
        this.this$0 = imageTemplateResourceDownload;
        this.$mediaId = j;
        this.$extra = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageTemplateResourceDownload$download$applyJob$1$commonResourceDownloadJob$1 imageTemplateResourceDownload$download$applyJob$1$commonResourceDownloadJob$1 = new ImageTemplateResourceDownload$download$applyJob$1$commonResourceDownloadJob$1(this.this$0, this.$mediaId, this.$extra, continuation);
        imageTemplateResourceDownload$download$applyJob$1$commonResourceDownloadJob$1.L$0 = obj;
        return imageTemplateResourceDownload$download$applyJob$1$commonResourceDownloadJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Map<String, String>, ? extends Boolean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<? extends Map<String, String>, Boolean>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Map<String, String>, Boolean>> continuation) {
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
            String str = this.$extra;
            this.label = 1;
            obj = imageTemplateResourceDownload.LIZJ(strValueOf, str, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
