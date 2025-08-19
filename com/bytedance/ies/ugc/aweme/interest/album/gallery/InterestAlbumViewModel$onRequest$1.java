package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel", f = "InterestAlbumViewModel.kt", i = {}, l = {164}, m = "onRequest-gIAlu-s", n = {}, s = {})
/* loaded from: classes6.dex */
public final class InterestAlbumViewModel$onRequest$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InterestAlbumViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestAlbumViewModel$onRequest$1(InterestAlbumViewModel interestAlbumViewModel, Continuation<? super InterestAlbumViewModel$onRequest$1> continuation) {
        super(continuation);
        this.this$0 = interestAlbumViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objEl1 = this.this$0.el1(0L, this);
        return objEl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEl1 : Result.m1865boximpl(objEl1);
    }
}
