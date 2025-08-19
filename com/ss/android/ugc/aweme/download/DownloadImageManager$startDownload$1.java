package com.ss.android.ugc.aweme.download;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.download.DownloadImageManager", f = "DownloadImageManager.kt", i = {0}, l = {85}, m = "startDownload", n = {"imageAlbumItems"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class DownloadImageManager$startDownload$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DownloadImageManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadImageManager$startDownload$1(DownloadImageManager downloadImageManager, Continuation<? super DownloadImageManager$startDownload$1> continuation) {
        super(continuation);
        this.this$0 = downloadImageManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
