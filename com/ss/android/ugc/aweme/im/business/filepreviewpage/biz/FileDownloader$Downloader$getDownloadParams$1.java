package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$Downloader", f = "FileDownloader.kt", i = {0}, l = {230}, m = "getDownloadParams", n = {"fileContent"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class FileDownloader$Downloader$getDownloadParams$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FileDownloader.Downloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloader$Downloader$getDownloadParams$1(FileDownloader.Downloader downloader, Continuation<? super FileDownloader$Downloader$getDownloadParams$1> continuation) {
        super(continuation);
        this.this$0 = downloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
