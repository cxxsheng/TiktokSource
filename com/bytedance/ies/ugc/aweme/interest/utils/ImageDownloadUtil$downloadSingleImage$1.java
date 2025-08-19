package com.bytedance.ies.ugc.aweme.interest.utils;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil", f = "ImageDownloadUtil.kt", i = {}, l = {80}, m = "downloadSingleImage-0E7RQCE", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ImageDownloadUtil$downloadSingleImage$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImageDownloadUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDownloadUtil$downloadSingleImage$1(ImageDownloadUtil imageDownloadUtil, Continuation<? super ImageDownloadUtil$downloadSingleImage$1> continuation) {
        super(continuation);
        this.this$0 = imageDownloadUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZJ = this.this$0.LIZJ(null, null, this);
        return objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZJ : Result.m1865boximpl(objLIZJ);
    }
}
