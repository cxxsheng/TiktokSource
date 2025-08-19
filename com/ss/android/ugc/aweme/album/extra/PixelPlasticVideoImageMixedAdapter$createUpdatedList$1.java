package com.ss.android.ugc.aweme.album.extra;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter", f = "PixelPlasticVideoImageMixedAdapter.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {266}, m = "createUpdatedList", n = {"this", "portraitCoverLocalPath", "aiPortraitModel", "currentList", "destination$iv$iv", "index$iv$iv", "index"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes9.dex */
public final class PixelPlasticVideoImageMixedAdapter$createUpdatedList$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PixelPlasticVideoImageMixedAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelPlasticVideoImageMixedAdapter$createUpdatedList$1(PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter, Continuation<? super PixelPlasticVideoImageMixedAdapter$createUpdatedList$1> continuation) {
        super(continuation);
        this.this$0 = pixelPlasticVideoImageMixedAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LLLZ(null, null, this);
    }
}
