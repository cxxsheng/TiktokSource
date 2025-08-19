package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import X.InterfaceC378960Emh;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.effectsticker.fetcher.ImageTemplateResourceDownload$download$applyJob$1", f = "ImageTemplateResourceDownload.kt", i = {0, 0, 1, 2, 2, 2}, l = {73, 74, 75}, m = "invokeSuspend", n = {"templateDownloadJob", "commonResourceDownloadJob", "commonResourceDownloadJob", "resourceFile", "templateJson", "zipCache"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1", "Z$0"})
/* loaded from: classes54.dex */
public final class ImageTemplateResourceDownload$download$applyJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC378960Emh<ResourceInfo> $callback;
    public final /* synthetic */ String $extra;
    public final /* synthetic */ long $mediaId;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ ImageTemplateResourceDownload this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageTemplateResourceDownload$download$applyJob$1(InterfaceC378960Emh<ResourceInfo> interfaceC378960Emh, ImageTemplateResourceDownload imageTemplateResourceDownload, long j, String str, Continuation<? super ImageTemplateResourceDownload$download$applyJob$1> continuation) {
        super(2, continuation);
        this.$callback = interfaceC378960Emh;
        this.this$0 = imageTemplateResourceDownload;
        this.$mediaId = j;
        this.$extra = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageTemplateResourceDownload$download$applyJob$1 imageTemplateResourceDownload$download$applyJob$1 = new ImageTemplateResourceDownload$download$applyJob$1(this.$callback, this.this$0, this.$mediaId, this.$extra, continuation);
        imageTemplateResourceDownload$download$applyJob$1.L$0 = obj;
        return imageTemplateResourceDownload$download$applyJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.fetcher.ImageTemplateResourceDownload$download$applyJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
