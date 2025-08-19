package com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download;

import android.net.Uri;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.MediaDownloadController$downloadListener$1$onSuccessed$1", f = "MediaDownloadController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MediaDownloadController$downloadListener$1$onSuccessed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DownloadInfo $entity;
    public final /* synthetic */ Uri $uri;
    public int label;
    public final /* synthetic */ MediaDownloadController this$0;
    public final /* synthetic */ MediaDownloadController$downloadListener$1 this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDownloadController$downloadListener$1$onSuccessed$1(MediaDownloadController mediaDownloadController, Uri uri, DownloadInfo downloadInfo, MediaDownloadController$downloadListener$1 mediaDownloadController$downloadListener$1, Continuation<? super MediaDownloadController$downloadListener$1$onSuccessed$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaDownloadController;
        this.$uri = uri;
        this.$entity = downloadInfo;
        this.this$1 = mediaDownloadController$downloadListener$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaDownloadController$downloadListener$1$onSuccessed$1(this.this$0, this.$uri, this.$entity, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0115  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.MediaDownloadController$downloadListener$1$onSuccessed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
