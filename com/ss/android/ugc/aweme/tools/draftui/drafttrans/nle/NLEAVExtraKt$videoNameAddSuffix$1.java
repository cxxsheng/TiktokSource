package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEAVExtraKt", f = "NLEAVExtra.kt", i = {0, 0, 0}, l = {429}, m = "videoNameAddSuffix", n = {"$this$videoNameAddSuffix", "draftDir", "absoluteVideoPath"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes11.dex */
public final class NLEAVExtraKt$videoNameAddSuffix$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;

    public NLEAVExtraKt$videoNameAddSuffix$1(Continuation<? super NLEAVExtraKt$videoNameAddSuffix$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NLEAVExtraKt.LJI(null, null, this);
    }
}
