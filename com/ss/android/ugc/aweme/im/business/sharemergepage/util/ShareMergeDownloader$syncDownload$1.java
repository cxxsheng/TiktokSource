package com.ss.android.ugc.aweme.im.business.sharemergepage.util;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader", f = "ShareMergeDownloader.kt", i = {0}, l = {157}, m = "syncDownload", n = {"destination$iv$iv"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ShareMergeDownloader$syncDownload$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareMergeDownloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMergeDownloader$syncDownload$1(ShareMergeDownloader shareMergeDownloader, Continuation<? super ShareMergeDownloader$syncDownload$1> continuation) {
        super(continuation);
        this.this$0 = shareMergeDownloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, this);
    }
}
