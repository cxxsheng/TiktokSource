package com.ss.android.ugc.dynamic.cklynx.nle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer", f = "TemplateVideoSynthesizer.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {218, 234}, m = "addInfoSticker", n = {"infoStickerList", "nleEditor", "nleSession", "infoSticker", "nleEditor", "nleSession", "infoSticker"}, s = {"L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$3"})
/* loaded from: classes24.dex */
public final class TemplateVideoSynthesizer$addInfoSticker$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TemplateVideoSynthesizer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoSynthesizer$addInfoSticker$1(TemplateVideoSynthesizer templateVideoSynthesizer, Continuation<? super TemplateVideoSynthesizer$addInfoSticker$1> continuation) {
        super(continuation);
        this.this$0 = templateVideoSynthesizer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
