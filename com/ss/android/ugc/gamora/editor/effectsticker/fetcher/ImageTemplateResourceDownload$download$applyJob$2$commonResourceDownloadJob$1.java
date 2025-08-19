package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import X.AbstractC772000U9z;
import X.InterfaceC378960Emh;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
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
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.effectsticker.fetcher.ImageTemplateResourceDownload$download$applyJob$2$commonResourceDownloadJob$1", f = "ImageTemplateResourceDownload.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ImageTemplateResourceDownload$download$applyJob$2$commonResourceDownloadJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Map<String, String>, ? extends Boolean>>, Object> {
    public final /* synthetic */ InterfaceC378960Emh<AbstractC772000U9z> $callback;
    public final /* synthetic */ String $mediaId;
    public final /* synthetic */ TemplateItem $template;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImageTemplateResourceDownload this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageTemplateResourceDownload$download$applyJob$2$commonResourceDownloadJob$1(ImageTemplateResourceDownload imageTemplateResourceDownload, String str, TemplateItem templateItem, InterfaceC378960Emh<AbstractC772000U9z> interfaceC378960Emh, Continuation<? super ImageTemplateResourceDownload$download$applyJob$2$commonResourceDownloadJob$1> continuation) {
        super(2, continuation);
        this.this$0 = imageTemplateResourceDownload;
        this.$mediaId = str;
        this.$template = templateItem;
        this.$callback = interfaceC378960Emh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageTemplateResourceDownload$download$applyJob$2$commonResourceDownloadJob$1 imageTemplateResourceDownload$download$applyJob$2$commonResourceDownloadJob$1 = new ImageTemplateResourceDownload$download$applyJob$2$commonResourceDownloadJob$1(this.this$0, this.$mediaId, this.$template, this.$callback, continuation);
        imageTemplateResourceDownload$download$applyJob$2$commonResourceDownloadJob$1.L$0 = obj;
        return imageTemplateResourceDownload$download$applyJob$2$commonResourceDownloadJob$1;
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
            String str = this.$mediaId;
            String strLIZIZ = this.$template.LIZIZ();
            ALambdaS945S0100000_8 aLambdaS945S0100000_8 = new ALambdaS945S0100000_8(this.$callback, (InterfaceC378960Emh<AbstractC772000U9z>) 87);
            this.label = 1;
            obj = imageTemplateResourceDownload.LIZJ(str, strLIZIZ, aLambdaS945S0100000_8, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
