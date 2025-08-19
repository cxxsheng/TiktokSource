package com.ss.android.ugc.aweme.tools.infini.effect.control;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2", f = "PixelTemplateApplyTaskV2.kt", i = {}, l = {230}, m = "checkAIGCImage", n = {}, s = {})
/* loaded from: classes11.dex */
public final class PixelTemplateApplyTaskV2$checkAIGCImage$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PixelTemplateApplyTaskV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelTemplateApplyTaskV2$checkAIGCImage$1(PixelTemplateApplyTaskV2 pixelTemplateApplyTaskV2, Continuation<? super PixelTemplateApplyTaskV2$checkAIGCImage$1> continuation) {
        super(continuation);
        this.this$0 = pixelTemplateApplyTaskV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
