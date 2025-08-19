package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl", f = "PixelPlasticServiceImpl.kt", i = {0, 0}, l = {422}, m = "loadPortraitCover", n = {"aiPortraitModel", "creationId"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class PixelPlasticServiceImpl$loadPortraitCover$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PixelPlasticServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelPlasticServiceImpl$loadPortraitCover$1(PixelPlasticServiceImpl pixelPlasticServiceImpl, Continuation<? super PixelPlasticServiceImpl$loadPortraitCover$1> continuation) {
        super(continuation);
        this.this$0 = pixelPlasticServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(null, null, this);
    }
}
